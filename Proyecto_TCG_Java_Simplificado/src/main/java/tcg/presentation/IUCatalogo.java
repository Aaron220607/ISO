package tcg.presentation;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import tcg.domain.*;

public class IUCatalogo extends Ventana {
    private final GestorPublicaciones publicaciones = new GestorPublicaciones();
    private Double min, max;
    private Integer nota;
    private final GestorCompras gestor = new GestorCompras();
    private final DefaultTableModel m = modelo("IdPublicacion", "Nombre", "Juego", "Precio", "Estado");
    private final JTable tabla = new JTable(m);
    private java.util.List<Publicacion> lista = java.util.List.of();

    public IUCatalogo(Window o, int id) {
        super(o, "Comprar artículo", 650, 410);
        add(new JScrollPane(tabla), 15, 15, 620, 275);
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        button("Comprar", 75, 305, 150, 35, () -> {
            int i = tabla.getSelectedRow();
            if (i < 0) {
                msg("Selecciona un artículo.");
                return;
            }
            Publicacion p = lista.get(i);
            try {
                if (!gestor.estaDisponible(p.getIdPublicacion())) {
                    msg("El artículo ya no está disponible.");
                    cargar();
                    return;
                }
            } catch (java.sql.SQLException e) {
                msg(e.getMessage());
                return;
            }
            if (JOptionPane.showConfirmDialog(this, "¿Comprar " + p.getNombre() + " por " + p.getPrecio() + " €?",
                    "Confirmar", JOptionPane.YES_NO_OPTION) != JOptionPane.YES_OPTION)
                return;
            run(() -> {
                gestor.comprar(id, p.getIdPublicacion());
                msg("Compra registrada.");
            });
            cargar();
        });
        button("Actualizar", 250, 305, 150, 35, this::cargar);
        button("Volver", 425, 305, 150, 35, this::dispose);
        button("Filtrar precio", 75, 350, 150, 35, () -> run(() -> {
            String a = JOptionPane.showInputDialog(this, "Precio mínimo (vacío = sin filtro)");
            if (a == null)
                return;
            String b = JOptionPane.showInputDialog(this, "Precio máximo (vacío = sin filtro)");
            if (b == null)
                return;
            min = a.isBlank() ? null : Double.valueOf(a);
            max = b.isBlank() ? null : Double.valueOf(b);
            cargar();
        }));
        button("Filtrar nota", 250, 350, 150, 35, () -> run(() -> {
            String n = JOptionPane.showInputDialog(this, "Nota (vacío = sin filtro)");
            if (n == null)
                return;
            nota = n.isBlank() ? null : Integer.valueOf(n);
            cargar();
        }));
        button("Quitar filtros", 425, 350, 150, 35, () -> {
            min = null;
            max = null;
            nota = null;
            cargar();
        });
        cargar();
    }

    private void cargar() {
        run(() -> {
            lista = publicaciones.buscar(min, max, nota);
            m.setRowCount(0);
            for (Publicacion p : lista)
                m.addRow(new Object[] { p.getIdPublicacion(), p.getNombre(), p.getJuego(), p.getPrecio(),
                        p.getEstado() });
        });
    }
}