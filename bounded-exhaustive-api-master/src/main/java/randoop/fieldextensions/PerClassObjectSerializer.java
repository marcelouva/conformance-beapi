package randoop.fieldextensions;

import java.io.File;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/**
 * Writes each object to one .ser file per class under test, inside a folder.
 *
 * <p>An object goes to the file of every listed class it is an instance of (its own class,
 * superclasses and interfaces), so with Adam extends Man extends Person an Adam object is written
 * to Adam.ser, Man.ser and Person.ser. File names are the binary class name plus ".ser".
 */
public class PerClassObjectSerializer {

  private final Map<String, ObjectSerializer> serializers = new LinkedHashMap<>();

  /** Opens one file per class, so every class gets its file even if no object is written. */
  public PerClassObjectSerializer(File folder, Collection<String> classNames) {
    if (!folder.isDirectory() && !folder.mkdirs()) {
      throw new Error("Can't create folder for serialized objects: " + folder);
    }
    for (String className : classNames) {
      ObjectSerializer serializer =
          new ObjectSerializer(new File(folder, className + ".ser").getPath());
      serializer.open();
      serializers.put(className, serializer);
    }
  }

  public void serialize(Object o) {
    for (String typeName : typeNames(o.getClass())) {
      ObjectSerializer serializer = serializers.get(typeName);
      if (serializer != null) {
        serializer.serialize(o);
      }
    }
  }

  public void close() {
    for (ObjectSerializer serializer : serializers.values()) {
      serializer.close();
    }
  }

  /** Names of the class, all its superclasses and all the interfaces it implements. */
  private static Set<String> typeNames(Class<?> cls) {
    Set<String> names = new LinkedHashSet<>();
    addTypeNames(cls, names);
    return names;
  }

  private static void addTypeNames(Class<?> cls, Set<String> names) {
    if (cls == null || !names.add(cls.getName())) {
      return;
    }
    addTypeNames(cls.getSuperclass(), names);
    for (Class<?> iface : cls.getInterfaces()) {
      addTypeNames(iface, names);
    }
  }
}
