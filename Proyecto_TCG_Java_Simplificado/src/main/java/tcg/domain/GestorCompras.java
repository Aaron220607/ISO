package tcg.domain;
import java.sql.*;
import java.util.*;
import java.time.*;
import tcg.persistence.AgenteBD;
public class GestorCompras {
    private final AgenteBD a=AgenteBD.getAgente();
    public List<Publicacion> listarDisponibles()throws SQLException {
        return leerDisponibles();
    }
    public boolean estaDisponible(int idPublicacion) throws SQLException {
        return !a.select("SELECT id_publicacion FROM publicacion WHERE id_publicacion=? AND estado='PUBLICADA'", r -> r.getInt(1), idPublicacion).isEmpty();
    }
    public Compra comprar(int u,int p)throws SQLException {
        try(Connection c=a.conectar()) {
            c.setAutoCommit(false);
            try {
                try(PreparedStatement q=a.preparar(c,"SELECT id_usuario FROM usuario WHERE id_usuario=? AND rol='COMPRADOR' AND estado='ACTIVO' FOR UPDATE",u);ResultSet r=q.executeQuery()) {
                    if(!r.next())throw new IllegalStateException("Comprador no autorizado.");
                }
                if(!marcarVendida(c,p))throw new IllegalStateException("El artículo ya no está disponible.");
                Compra x=insertarCompra(c,u,p);
                c.commit();
                return x;
            }
            catch(SQLException|RuntimeException e) {
                c.rollback();
                throw e;
            }
        }
    }
    private List<Publicacion> leerDisponibles()throws SQLException {
        return a.select("SELECT id_publicacion,nombre,juego,precio,estado FROM publicacion WHERE estado='PUBLICADA' ORDER BY id_publicacion",r->new Publicacion(r.getInt(1),r.getString(2),TCG.valueOf(r.getString(3)),r.getBigDecimal(4),EstadoPublicacion.valueOf(r.getString(5))));
    }
    private boolean marcarVendida(Connection c,int id)throws SQLException {
        return a.ejecutar(c,"UPDATE publicacion SET estado='VENDIDA' WHERE id_publicacion=? AND estado='PUBLICADA'",id)==1;
    }
    private Compra insertarCompra(Connection c,int comprador,int publicacion)throws SQLException {
        return new Compra(a.insertarId(c,"INSERT INTO compra(id_comprador,id_publicacion) VALUES(?,?)",comprador,publicacion),comprador,publicacion,LocalDateTime.now(),EstadoCompra.REGISTRADA);
    }
}
