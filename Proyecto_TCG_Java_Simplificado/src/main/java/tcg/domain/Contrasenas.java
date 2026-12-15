
package tcg.domain;

public class Contrasenas {

    public static String crear(String clave) {
        return clave;
    }

    public static boolean comprobar(String c, String g) {
        return c != null && c.equals(g);
    }
}
