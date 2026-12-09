class SerDumpError(Exception):
    """Error que se informa al usuario. cli.main lo imprime como 'error: <mensaje>' y termina con código 1.

    El resto del paquete nunca termina el programa: lanza esta excepción y deja que decida la CLI."""
