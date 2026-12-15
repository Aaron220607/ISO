package tcg.domain;

public class Publicacion {
    private int idPublicacion;
    private String nombre;
    private TCG juego;
    private java.math.BigDecimal precio;
    private EstadoPublicacion estado;

    public Publicacion(int idPublicacion,String nombre,TCG juego,java.math.BigDecimal precio,EstadoPublicacion estado) {
        this.idPublicacion = idPublicacion;
        this.nombre = nombre;
        this.juego = juego;
        this.precio = precio;
        this.estado = estado;
    }

    public int getIdPublicacion() {
        return idPublicacion;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public TCG getJuego() {
        return juego;
    }

    public void setJuego(TCG juego) {
        this.juego = juego;
    }

    public java.math.BigDecimal getPrecio() {
        return precio;
    }

    public void setPrecio(java.math.BigDecimal precio) {
        this.precio = precio;
    }

    public EstadoPublicacion getEstado() {
        return estado;
    }

    public void setEstado(EstadoPublicacion estado) {
        this.estado = estado;
    }
}
