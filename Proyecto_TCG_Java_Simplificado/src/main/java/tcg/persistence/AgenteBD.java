package tcg.persistence;
import java.sql.*;
import java.util.*;
import java.nio.file.*;
public final class AgenteBD {
    private static final AgenteBD instancia=new AgenteBD();
    private AgenteBD() {
    }
    public static AgenteBD getAgente() {
        return instancia;
    }
    public Connection conectar()throws SQLException {
        Properties p=new Properties();
        try(java.io.InputStream in=Files.newInputStream(Path.of("conexion.properties"))) {
            p.load(in);
        }
        catch(Exception e) {
            throw new SQLException("Revisa conexion.properties",e);
        }
        return DriverManager.getConnection(p.getProperty("url"),p.getProperty("user"),p.getProperty("password"));
    }
    public PreparedStatement preparar(Connection c,String sql,Object... a)throws SQLException {
        PreparedStatement q=c.prepareStatement(sql,Statement.RETURN_GENERATED_KEYS);
        for(int i=0;i<a.length;i++)q.setObject(i+1,a[i]);
        return q;
    }
    public int ejecutar(Connection c,String sql,Object... a)throws SQLException {
        try(PreparedStatement q=preparar(c,sql,a)) {
            return q.executeUpdate();
        }
    }
    public int insertarId(Connection c,String sql,Object... a)throws SQLException {
        try(PreparedStatement q=preparar(c,sql,a)) {
            q.executeUpdate();
            try(ResultSet r=q.getGeneratedKeys()) {
                if(r.next())return r.getInt(1);
                throw new SQLException("Sin ID generado");
            }
        }
    }
    public int insert(String sql,Object... a)throws SQLException {
        try(Connection c=conectar()) {
            return ejecutar(c,sql,a);
        }
    }
    public int update(String sql,Object... a)throws SQLException {
        return insert(sql,a);
    }
    public int delete(String sql,Object... a)throws SQLException {
        return insert(sql,a);
    }
    public interface Mapper<T> {
        T map(ResultSet r)throws SQLException;
    }
    public <T> List<T> select(String sql,Mapper<T> m,Object... a)throws SQLException {
        try(Connection c=conectar();PreparedStatement q=preparar(c,sql,a);ResultSet r=q.executeQuery()) {
            List<T> l=new ArrayList<>();
            while(r.next())l.add(m.map(r));
            return l;
        }
    }
}
