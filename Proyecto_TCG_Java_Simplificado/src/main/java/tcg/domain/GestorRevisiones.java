package tcg.domain;
import java.sql.*;
import java.util.*;
import java.time.*;
import tcg.persistence.AgenteBD;
public class GestorRevisiones {
    private final AgenteBD a=AgenteBD.getAgente();
    public Revisor iniciarSesion(String e,String c)throws SQLException {
        return leerRevisor(e.trim(),c);
    }
    public List<Incidencia> listarPendientes()throws SQLException {
        return leerPendientes();
    }
    public List<Opcion> listarUsuarios()throws SQLException {
        return listarUsuariosBD();
    }
    public Informe revisarIncidencia(int i,int r,String causa,Integer u,TipoSancion t)throws SQLException {
        if(causa.isBlank())throw new IllegalArgumentException("Debes informar la causa.");
        if(t!=null&&u==null)throw new IllegalArgumentException("Selecciona un usuario.");
        try(Connection c=a.conectar()) {
            c.setAutoCommit(false);
            try {
                if(!marcarResuelta(c,i))throw new IllegalStateException("La incidencia ya no está pendiente.");
                Informe x=insertarInforme(c,i,r,causa.trim());
                if(t!=null)insertarSancion(c,x.getIdInforme(),u,t);
                c.commit();
                return x;
            }
            catch(SQLException|RuntimeException e) {
                c.rollback();
                throw e;
            }
        }
    }
    private List<Incidencia> leerPendientes()throws SQLException {
        return a.select("SELECT id_incidencia,tipo,motivo,id_autor,id_publicacion,id_valoracion,fecha,estado FROM incidencia WHERE estado='PENDIENTE' ORDER BY id_incidencia",r->new Incidencia(r.getInt(1),TipoIncidencia.valueOf(r.getString(2)),r.getString(3),r.getInt(4),r.getObject(5,Integer.class),r.getObject(6,Integer.class),r.getTimestamp(7).toLocalDateTime(),EstadoIncidencia.valueOf(r.getString(8))));
    }
    private boolean marcarResuelta(Connection c,int id)throws SQLException {
        return a.ejecutar(c,"UPDATE incidencia SET estado='RESUELTA' WHERE id_incidencia=? AND estado='PENDIENTE'",id)==1;
    }
    private Revisor leerRevisor(String e,String c)throws SQLException {
        try (Connection conexion = a.conectar(); PreparedStatement consulta = a.preparar(conexion, "SELECT * FROM revisor WHERE email=?", e); ResultSet resultado = consulta.executeQuery()) {
            if (resultado.next() && Contrasenas.comprobar(c, resultado.getString("contrasena"))) {
                return new Revisor(resultado.getInt("id_revisor"), resultado.getString("nombre"), e);
            }
        }
        return null;
    }
    private List<Opcion> listarUsuariosBD()throws SQLException {
        return a.select("SELECT id_usuario, CONCAT(nombre,' (',email,')') FROM usuario ORDER BY nombre",r->new Opcion(r.getInt(1),r.getString(2)));
    }
    private Informe insertarInforme(Connection c,int i,int r,String causa)throws SQLException {
        return new Informe(a.insertarId(c,"INSERT INTO informe(id_incidencia,id_revisor,causa) VALUES(?,?,?)",i,r,causa),i,r,causa);
    }
    private Sancion insertarSancion(Connection c,int i,int u,TipoSancion t)throws SQLException {
        int id=a.insertarId(c,"INSERT INTO sancion(id_informe,id_usuario,tipo) VALUES(?,?,?)",i,u,t.name());
        if(t!=TipoSancion.AVISO)a.ejecutar(c,"UPDATE usuario SET estado=? WHERE id_usuario=? AND estado<>'EXPULSADO'",t==TipoSancion.SUSPENSION?"SUSPENDIDO":"EXPULSADO",u);
        return new Sancion(id,i,u,t);
    }
}
