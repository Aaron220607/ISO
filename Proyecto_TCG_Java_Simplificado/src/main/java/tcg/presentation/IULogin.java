package tcg.presentation;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import tcg.domain.*;

public class IULogin extends Ventana {
    public Usuario usuarioActual;
    public Revisor revisorActual;

    public IULogin(Window o) {
        super(o, "Iniciar sesión", 410, 205);
        label("Email", 20, 25, 120);
        JTextField email = add(new JTextField(), 145, 25, 240, 25);
        label("Contraseña", 20, 65, 120);
        JPasswordField clave = add(new JPasswordField(), 145, 65, 240, 25);
        label("Tipo de cuenta", 20, 105, 120);
        JComboBox<String> tipo = add(new JComboBox<>(new String[] { "Usuario", "Revisor" }), 145, 105, 240, 28);
        JButton entrar = button("Entrar", 145, 155, 110, 32, () -> run(() -> {
            if (tipo.getSelectedIndex() == 0)
                usuarioActual = new GestorUsuarios().iniciarSesion(email.getText(), new String(clave.getPassword()));
            else
                revisorActual = new GestorRevisiones().iniciarSesion(email.getText(), new String(clave.getPassword()));
            if (usuarioActual == null && revisorActual == null) {
                msg("Credenciales incorrectas o cuenta no activa.");
                return;
            }
            dispose();
        }));
        getRootPane().setDefaultButton(entrar);
        button("Cancelar", 265, 155, 110, 32, this::dispose);
    }
}