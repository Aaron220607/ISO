package tcg.domain;

public class Incidencia {
    private int idIncidencia;
    private TipoIncidencia tipo;
    private String motivo;
    private int idAutor;
    private Integer idPublicacion;
    private Integer idValoracion;
    private java.time.LocalDateTime fecha;
    private EstadoIncidencia estado;

    public Incidencia(int idIncidencia,TipoIncidencia tipo,String motivo,int idAutor,Integer idPublicacion,Integer idValoracion,java.time.LocalDateTime fecha,EstadoIncidencia estado) {
        this.idIncidencia = idIncidencia;
        this.tipo = tipo;
        this.motivo = motivo;
        this.idAutor = idAutor;
        this.idPublicacion = idPublicacion;
        this.idValoracion = idValoracion;
        this.fecha = fecha;
        this.estado = estado;
    }

    public int getIdIncidencia() {
        return idIncidencia;
    }

    public TipoIncidencia getTipo() {
        return tipo;
    }

    public void setTipo(TipoIncidencia tipo) {
        this.tipo = tipo;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public int getIdAutor() {
        return idAutor;
    }

    public Integer getIdPublicacion() {
        return idPublicacion;
    }

    public Integer getIdValoracion() {
        return idValoracion;
    }

    public java.time.LocalDateTime getFecha() {
        return fecha;
    }

    public void setFecha(java.time.LocalDateTime fecha) {
        this.fecha = fecha;
    }

    public EstadoIncidencia getEstado() {
        return estado;
    }

    public void setEstado(EstadoIncidencia estado) {
        this.estado = estado;
    }
}
