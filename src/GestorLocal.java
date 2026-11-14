public class GestorLocal extends GestorAlmacenamiento {
    @Override
    public Almacenamiento crearAlmacenamiento(){
        return new AlmacenamientoLocal(); //Fábrica especializada en almacenamiento local
    }
}