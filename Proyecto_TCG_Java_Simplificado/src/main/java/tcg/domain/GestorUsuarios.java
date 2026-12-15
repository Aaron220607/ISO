package tcg.domain;
import java.sql.*;
import java.util.*;
import java.time.*;
import tcg.persistence.AgenteBD;
public class GestorUsuarios {
    private final AgenteBD a=AgenteBD.getAgente();
    public void registrar(String n,String e,String c,String r)throws SQLException {
        if(n.trim().isEmpty()||!e.trim().matches("[^@\\s]+@[^@\\s]+\\.[^@\\s]+")||c.length()<6)throw new IllegalArgumentException("Introduce nombre, email válido y contraseña de al menos 6 caracteres.");
        if(!List.of("COMPRADOR","VENDEDOR").contains(r))throw new IllegalArgumentException("Rol no válido.");
        try {
            insertarUsuario(n.trim(),e.trim(),c,r);
        } catch (SQLIntegrityConstraintViolationException ex) {
            throw new IllegalArgumentException("El email ya está registrado.");
        }
    }
    public Usuario iniciarSesion(String e,String c)throws SQLException {
        return leerUsuario(e,c);
    }
    private void insertarUsuario(String n,String e,String c,String r)throws SQLException {
        a.insert("INSERT INTO usuario(nombre,email,contrasena,rol) VALUES(?,?,?,?)",n,e,Contrasenas.crear(c),r);
    }
    private Usuario leerUsuario(String e,String c)throws SQLException {
        try (Connection conexion = a.conectar();
             PreparedStatement consulta = a.preparar(conexion, "SELECT * FROM usuario WHERE email=? AND estado='ACTIVO'", e.trim());
             ResultSet resultado = consulta.executeQuery()) {
            if (resultado.next() && Contrasenas.comprobar(c, resultado.getString("contrasena"))) {
                int id = resultado.getInt("id_usuario");
                String nombre = resultado.getString("nombre");
                if (resultado.getString("rol").equals("COMPRADOR")) {
                    return new Comprador(id, nombre, e);
                }
                return new Vendedor(id, nombre, e);
            }
        }
        return null;
    }
}
