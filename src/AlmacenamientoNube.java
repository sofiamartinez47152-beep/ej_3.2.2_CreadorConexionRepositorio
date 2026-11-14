public class AlmacenamientoNube implements Almacenamiento {
    @Override
    public void guardarArchivo(String nombre){
        System.out.println("Subiendo archivo '" +nombre+ "' al servidor en la nube.");
    }
    @Override
    public void recuperarArchivo(String nombre){
        System.out.println("Descargando archivo '" +nombre+ "' desde el servidor en la nube.");
    }
}