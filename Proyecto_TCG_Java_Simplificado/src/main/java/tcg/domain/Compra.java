package tcg.domain;

public class Compra {
    private int idCompra;
    private int idComprador;
    private int idPublicacion;
    private java.time.LocalDateTime fecha;
    private EstadoCompra estado;

    public Compra(int idCompra,int idComprador,int idPublicacion,java.time.LocalDateTime fecha,EstadoCompra estado) {
        this.idCompra = idCompra;
        this.idComprador = idComprador;
        this.idPublicacion = idPublicacion;
        this.fecha = fecha;
        this.estado = estado;
    }

    public int getIdCompra() {
        return idCompra;
    }

    public int getIdComprador() {
        return idComprador;
    }

    public int getIdPublicacion() {
        return idPublicacion;
    }

    public java.time.LocalDateTime getFecha() {
        return fecha;
    }

    public void setFecha(java.time.LocalDateTime fecha) {
        this.fecha = fecha;
    }

    public EstadoCompra getEstado() {
        return estado;
    }

    public void setEstado(EstadoCompra estado) {
        this.estado = estado;
    }
}
