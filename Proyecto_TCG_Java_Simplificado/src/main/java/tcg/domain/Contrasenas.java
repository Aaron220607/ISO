package tcg.domain;

public class Contrasenas {
    public static String crear(String clave) {
        try {
            byte[] salt = new byte[16];
            new java.security.SecureRandom().nextBytes(salt);
            return "pbkdf2$" + java.util.Base64.getEncoder().encodeToString(salt) + "$" + hash(clave, salt);
        } catch (Exception e) {
            throw new IllegalStateException(e);
        }
    }

    private static String hash(String c, byte[] s) throws Exception {
        return java.util.Base64.getEncoder()
                .encodeToString(javax.crypto.SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256")
                        .generateSecret(new javax.crypto.spec.PBEKeySpec(c.toCharArray(), s, 600000, 256))
                        .getEncoded());
    }

    public static boolean comprobar(String c, String g) {
        if (!g.startsWith("pbkdf2$"))
            return c.equals(g);
        try {
            String[] a = g.split("\\$");
            return java.security.MessageDigest.isEqual(hash(c, java.util.Base64.getDecoder().decode(a[1])).getBytes(),
                    a[2].getBytes());
        } catch (Exception e) {
            return false;
        }
    }
}