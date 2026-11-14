public interface Almacenamiento{
    void guardarArchivo(String nombre); //Contrato para guardar archivos
    void recuperarArchivo(String nombre); //Contrato para recuperar archivos
}