package tcg.domain;

public class Revisor {
    private int idRevisor;
    private String nombre;
    private String email;

    public Revisor(int idRevisor,String nombre,String email) {
        this.idRevisor = idRevisor;
        this.nombre = nombre;
        this.email = email;
    }

    public int getIdRevisor() {
        return idRevisor;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
