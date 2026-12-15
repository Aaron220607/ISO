package tcg.presentation;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import tcg.domain.*;

public class IURegistro extends Ventana {
    public IURegistro(Window o) {
        super(o, "Registrar usuario", 410, 245);
        label("Nombre", 20, 25, 120);
        JTextField nombre = add(new JTextField(), 145, 25, 240, 25);
        label("Email", 20, 65, 120);
        JTextField email = add(new JTextField(), 145, 65, 240, 25);
        label("Contraseña", 20, 105, 120);
        JPasswordField clave = add(new JPasswordField(), 145, 105, 240, 25);
        label("Rol", 20, 145, 120);
        JComboBox<String> rol = add(new JComboBox<>(new String[] { "COMPRADOR", "VENDEDOR" }), 145, 145, 240, 28);
        button("Registrar", 145, 195, 110, 32, () -> run(() -> {
            new GestorUsuarios().registrar(nombre.getText(), email.getText(), new String(clave.getPassword()),
                    (String) rol.getSelectedItem());
            msg("Usuario registrado.");
            dispose();
        }));
        button("Cancelar", 265, 195, 110, 32, this::dispose);
    }
}