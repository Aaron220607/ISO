package tcg.presentation;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import tcg.domain.*;

public class Ventana extends JDialog {
    public Ventana(Window owner, String title, int w, int h) {
        super(owner, title, ModalityType.APPLICATION_MODAL);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        getContentPane().setLayout(null);
        getContentPane().setPreferredSize(new Dimension(w, h));
        setResizable(false);
    }

    protected <T extends JComponent> T add(T c, int x, int y, int w, int h) {
        c.setBounds(x, y, w, h);
        getContentPane().add(c);
        return c;
    }

    protected void label(String t, int x, int y, int w) {
        add(new JLabel(t), x, y, w, 24);
    }

    protected JButton button(String t, int x, int y, int w, int h, Runnable r) {
        JButton b = add(new JButton(t), x, y, w, h);
        b.addActionListener(e -> r.run());
        return b;
    }

    protected void msg(String t) {
        JOptionPane.showMessageDialog(this, t);
    }

    protected void run(Accion a) {
        try {
            a.run();
        } catch (Exception e) {
            msg(e.getMessage());
        }
    }

    protected interface Accion {
        void run() throws Exception;
    }

    public void abrir() {
        pack();
        setLocationRelativeTo(getOwner());
        setVisible(true);
    }

    protected DefaultTableModel modelo(String... cols) {
        return new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };
    }
}