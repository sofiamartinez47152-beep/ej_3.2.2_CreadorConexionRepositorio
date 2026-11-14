public abstract class GestorAlmacenamiento {
    public abstract Almacenamiento crearAlmacenamiento(); //Metodo fábrica: Las subclases deciden el conector
    //Lógica de negocio central que gestiona los archivos de forma desacoplada
    public void procesarOperacion(String nombreArchivo){
        Almacenamiento almacenamiento = crearAlmacenamiento(); //Pide el conector a la fábrica
        System.out.println("Verificando permisos y cuota de espacio...");
        almacenamiento.guardarArchivo(nombreArchivo); //Usa el almacenamiento de forma genérica
        almacenamiento.recuperarArchivo(nombreArchivo);
    }
}