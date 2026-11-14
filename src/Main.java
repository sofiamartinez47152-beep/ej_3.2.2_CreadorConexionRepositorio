public class Main {
    public static void main(String[] args){
        System.out.println("\nUsando Almacenamiento Local:");
        GestorAlmacenamiento gestorLocal = new GestorLocal();
        gestorLocal.procesarOperacion("video_vacaciones.mp4");

        System.out.println("\nUsando Almacenamiento en la Nube:");
        GestorAlmacenamiento gestorNube = new GestorNube();
        gestorNube.procesarOperacion("foto_perfil.png");
    }
}