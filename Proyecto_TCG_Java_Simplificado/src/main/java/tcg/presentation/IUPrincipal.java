package tcg.presentation;

import javax.swing.*;
import java.awt.*;
import tcg.domain.*;

public class IUPrincipal extends JFrame {
    private Usuario usuario;
    private Revisor revisor;
    private final JLabel sesion = new JLabel("Sin sesión", SwingConstants.CENTER);
    private final JButton login = new JButton("Iniciar sesión");
    private final JButton registro = new JButton("Registrar usuario");
    private final JButton comprar = new JButton("Comprar artículo");
    private final JButton revisar = new JButton("Revisar incidencia");
    private final JButton cerrar = new JButton("Cerrar sesión");

    public IUPrincipal() {
        super("TCG Management");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new GridLayout(7, 1, 8, 8));
        add(sesion); add(login); add(registro); add(comprar); add(revisar); add(cerrar);
        JButton salir = new JButton("Salir"); add(salir);
        login.addActionListener(e -> iniciarSesion());
        registro.addActionListener(e -> new IURegistro(this).abrir());
        comprar.addActionListener(e -> new IUCatalogo(this, usuario.getIdUsuario()).abrir());
        revisar.addActionListener(e -> new IURevision(this, revisor.getIdRevisor()).abrir());
        cerrar.addActionListener(e -> cerrarSesion());
        salir.addActionListener(e -> dispose());
        actualizar();
        setSize(380, 420);
        setLocationRelativeTo(null);
    }

    private void iniciarSesion() {
        IULogin ventana = new IULogin(this);
        ventana.abrir();
        usuario = ventana.usuarioActual;
        revisor = ventana.revisorActual;
        actualizar();
    }

    private void cerrarSesion() {
        usuario = null;
        revisor = null;
        actualizar();
    }

    private void actualizar() {
        boolean libre = usuario == null && revisor == null;
        if (libre) sesion.setText("Sin sesión");
        else if (usuario != null) sesion.setText(usuario.getNombre());
        else sesion.setText(revisor.getNombre());
        login.setEnabled(libre);
        registro.setEnabled(libre);
        comprar.setEnabled(usuario instanceof Comprador);
        revisar.setEnabled(revisor != null);
        cerrar.setEnabled(!libre);
    }
}
