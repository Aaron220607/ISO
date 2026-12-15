package tcg.domain;

import java.sql.*;
import java.util.*;
import tcg.persistence.AgenteBD;

public class GestorPublicaciones {
    private final AgenteBD agente = AgenteBD.getAgente();

    public List<Publicacion> buscar(Double min, Double max, Integer nota) throws SQLException {
        List<Publicacion> lista = new ArrayList<Publicacion>();
        String sql = "SELECT p.* FROM publicacion p LEFT JOIN valoracion v ON v.id_publicacion=p.id_publicacion WHERE p.estado='PUBLICADA' AND (? IS NULL OR p.precio>=?) AND (? IS NULL OR p.precio<=?) AND (? IS NULL OR v.nota=?)";
        try (Connection c = agente.conectar(); PreparedStatement q = agente.preparar(c, sql, min,min,max,max,nota,nota); ResultSet r = q.executeQuery()) {
            while (r.next()) {
                lista.add(new Publicacion(r.getInt("id_publicacion"), r.getString("nombre"), TCG.valueOf(r.getString("juego")), r.getBigDecimal("precio"), EstadoPublicacion.valueOf(r.getString("estado"))));
            }
        }
        return lista;
    }
}
