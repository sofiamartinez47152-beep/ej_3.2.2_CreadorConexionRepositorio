public class AlmacenamientoLocal implements Almacenamiento {
    @Override
    public void guardarArchivo(String nombre){
        System.out.println("Guardando archivo '" +nombre+ "' en el disco duro local (Ruta: C:/Multimedia).");
    }
    @Override
    public void recuperarArchivo(String nombre) {
        System.out.println("Recuperando archivo '" +nombre+ "' desde el almacenamiento local.");
    }
}