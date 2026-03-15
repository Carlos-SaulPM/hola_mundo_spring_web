package mx.unam.fesa.ico.mvc.models;

public class ComidaMascota {
    private String nombre;
    private float precio;
    private String imagen;


    public ComidaMascota() {
    }

    public ComidaMascota(String nombre, float precio, String imagen) {
        this.nombre = nombre;
        this.precio = precio;
        this.imagen = imagen;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public float getPrecio() {
        return precio;
    }

    public void setPrecio(float precio) {
        this.precio = precio;
    }

    public String getImagen() {
        return imagen;
    }

    public void setImagen(String imagen) {
        this.imagen = imagen;
    }

    @Override
    public String toString() {
        return "ComidaMascota{" +
                "nombre='" + nombre + '\'' +
                ", precio=" + precio +
                ", foto='" + imagen + '\'' +
                '}';
    }
}
