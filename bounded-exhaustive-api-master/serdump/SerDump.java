import java.io.*;
import java.lang.reflect.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;

/** Ayudante de ser_dump.py (lo compila y ejecuta serdump/java_reader.py).
 *
 *  Uso: java SerDump spec.tsv archivo.ser
 *
 *  spec.tsv: la función de abstracción reducida, una línea por dato separado con tabuladores:
 *      C  Clase                    la clase existe
 *      A  Clase  atributo  getter  el atributo se lee con ese getter
 *      L  Clase  rol       getter  el extremo de asociación se lee con ese getter
 *
 *  Deserializa el .ser y, para cada objeto raíz, recorre el grafo (BFS) llamando a los getters por
 *  reflection. Escribe una línea JSON por objeto raíz:
 *      {"index":1,"root":"Booking_1","objects":[{"id":"Booking_1","class":"Booking","spec":"Booking",
 *        "attributes":{"id":1,...},"links":{"rooms":["Room_1"],...}}, ...]}
 *  Sin dependencias: compila con cualquier JDK 8 o posterior. */
public class SerDump {
    static final Map<String, List<String[]>> ATTRS = new HashMap<String, List<String[]>>();
    static final Map<String, List<String[]>> LINKS = new HashMap<String, List<String[]>>();
    static final Set<String> CLASSES = new HashSet<String>();
    static final Set<String> WARNED = new HashSet<String>();

    public static void main(String[] args) throws Exception {
        for (String line : Files.readAllLines(Paths.get(args[0]), StandardCharsets.UTF_8)) {
            String[] p = line.split("\t");
            CLASSES.add(p[1]);
            if (p[0].equals("A")) list(ATTRS, p[1]).add(new String[] {p[2], p[3]});
            else if (p[0].equals("L")) list(LINKS, p[1]).add(new String[] {p[2], p[3]});
        }
        PrintStream out = new PrintStream(new BufferedOutputStream(new FileOutputStream(FileDescriptor.out)),
                                          false, "UTF-8");
        ObjectInputStream in = new ObjectInputStream(new BufferedInputStream(new FileInputStream(args[1])));
        int index = 0;
        while (true) {
            Object root;
            try {
                root = in.readObject();
            } catch (EOFException e) {
                break;
            }
            out.println(dump(++index, root));
            if (index % 50 == 0) out.flush();
        }
        in.close();
        out.flush();
    }

    static List<String[]> list(Map<String, List<String[]>> map, String key) {
        List<String[]> l = map.get(key);
        if (l == null) map.put(key, l = new ArrayList<String[]>());
        return l;
    }

    /** Nombre de la clase de la especificación que describe a c: la propia o el ancestro más cercano. */
    static String specClass(Class<?> c) {
        for (Class<?> k = c; k != null; k = k.getSuperclass())
            if (CLASSES.contains(k.getSimpleName())) return k.getSimpleName();
        return null;
    }

    static String dump(int index, Object root) {
        final IdentityHashMap<Object, String> ids = new IdentityHashMap<Object, String>();
        final Map<String, Integer> counters = new HashMap<String, Integer>();
        final ArrayDeque<Object> pending = new ArrayDeque<Object>();
        StringBuilder sb = new StringBuilder();
        sb.append("{\"index\":").append(index).append(",\"root\":");
        str(sb, id(root, ids, counters, pending));
        sb.append(",\"objects\":[");
        boolean first = true;
        while (!pending.isEmpty()) {
            Object o = pending.poll();
            if (!first) sb.append(',');
            first = false;
            String spec = specClass(o.getClass());
            sb.append("{\"id\":");
            str(sb, ids.get(o));
            sb.append(",\"class\":");
            str(sb, o.getClass().getSimpleName());
            sb.append(",\"spec\":");          // clase de la abstracción que lo describe, o null
            if (spec == null) sb.append("null");
            else str(sb, spec);
            if (spec == null && WARNED.add(o.getClass().getName()))
                System.err.println("aviso: la clase " + o.getClass().getName()
                                   + " no está en la función de abstracción");
            sb.append(",\"attributes\":{");
            boolean f = true;
            for (String[] a : spec == null ? Collections.<String[]>emptyList() : list(ATTRS, spec)) {
                if (!f) sb.append(',');
                f = false;
                str(sb, a[0]);
                sb.append(':');
                try {
                    value(sb, call(o, a[1]));
                } catch (Throwable t) {
                    error(sb, t);
                }
            }
            sb.append("},\"links\":{");
            f = true;
            for (String[] l : spec == null ? Collections.<String[]>emptyList() : list(LINKS, spec)) {
                if (!f) sb.append(',');
                f = false;
                str(sb, l[0]);
                sb.append(':');
                Object v;
                try {
                    v = call(o, l[1]);
                } catch (Throwable t) {
                    error(sb, t);
                    continue;
                }
                sb.append('[');
                Collection<?> targets = v == null ? Collections.emptyList()
                        : v instanceof Collection ? (Collection<?>) v : Collections.singletonList(v);
                boolean ft = true;
                for (Object t : targets) {
                    if (t == null) continue;
                    if (!ft) sb.append(',');
                    ft = false;
                    str(sb, id(t, ids, counters, pending));
                }
                sb.append(']');
            }
            sb.append("}}");
        }
        return sb.append("]}").toString();
    }

    static String id(Object o, IdentityHashMap<Object, String> ids, Map<String, Integer> counters,
                     ArrayDeque<Object> pending) {
        String id = ids.get(o);
        if (id == null) {
            String name = o.getClass().getSimpleName();
            Integer n = counters.get(name);
            n = n == null ? 1 : n + 1;
            counters.put(name, n);
            ids.put(o, id = name + "_" + n);
            pending.add(o);
        }
        return id;
    }

    static Object call(Object o, String getter) throws Throwable {
        Method m;
        try {
            m = o.getClass().getMethod(getter);
        } catch (NoSuchMethodException e) {
            throw new RuntimeException("no existe el getter " + o.getClass().getSimpleName() + "." + getter + "()");
        }
        try {
            return m.invoke(o);
        } catch (InvocationTargetException e) {
            throw e.getCause();
        }
    }

    static void error(StringBuilder sb, Throwable t) {
        sb.append("{\"error\":");
        str(sb, t.getMessage() != null && t instanceof RuntimeException && t.getClass() == RuntimeException.class
                ? t.getMessage() : t.toString());
        sb.append('}');
    }

    static void value(StringBuilder sb, Object v) {
        if (v == null) {
            sb.append("null");
        } else if (v instanceof String || v instanceof Character) {
            str(sb, v.toString());
        } else if (v instanceof Boolean || v instanceof Integer || v instanceof Long
                   || v instanceof Short || v instanceof Byte) {
            sb.append(v);
        } else if (v instanceof Float || v instanceof Double) {
            double d = ((Number) v).doubleValue();
            if (Double.isNaN(d) || Double.isInfinite(d)) {
                sb.append("{\"special\":");
                str(sb, v.toString());
                sb.append('}');
            } else {
                sb.append(v);
            }
        } else if (v instanceof Enum) {
            sb.append("{\"enum\":");
            str(sb, ((Enum<?>) v).getDeclaringClass().getSimpleName());
            sb.append(",\"literal\":");
            str(sb, ((Enum<?>) v).name());
            sb.append('}');
        } else if (v.getClass().getName().startsWith("java.time.")) {
            sb.append("{\"temporal\":");
            str(sb, v.getClass().getSimpleName());
            sb.append(",\"text\":");
            str(sb, v.toString());
            sb.append('}');
        } else {
            sb.append("{\"other\":");
            str(sb, v.getClass().getName());
            sb.append(",\"text\":");
            str(sb, String.valueOf(v));
            sb.append('}');
        }
    }

    static void str(StringBuilder sb, String s) {
        sb.append('"');
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '"' || c == '\\') sb.append('\\').append(c);
            else if (c < 0x20) sb.append(String.format("\\u%04x", (int) c));
            else sb.append(c);
        }
        sb.append('"');
    }
}
