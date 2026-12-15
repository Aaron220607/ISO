package tcg.domain;

public class Sancion {
    private int idSancion;
    private int idInforme;
    private int idUsuario;
    private TipoSancion tipo;

    public Sancion(int idSancion,int idInforme,int idUsuario,TipoSancion tipo) {
        this.idSancion = idSancion;
        this.idInforme = idInforme;
        this.idUsuario = idUsuario;
        this.tipo = tipo;
    }

    public int getIdSancion() {
        return idSancion;
    }

    public int getIdInforme() {
        return idInforme;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public TipoSancion getTipo() {
        return tipo;
    }

    public void setTipo(TipoSancion tipo) {
        this.tipo = tipo;
    }
}
