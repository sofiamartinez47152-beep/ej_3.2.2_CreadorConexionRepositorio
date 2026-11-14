public class GestorNube extends GestorAlmacenamiento {
    @Override
    public Almacenamiento crearAlmacenamiento(){
        return new AlmacenamientoNube(); //Fábrica especializada en almacenamiento en la nube
    }
}