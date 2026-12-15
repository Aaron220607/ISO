package tcg.presentation;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import tcg.domain.*;

public class IURevision extends Ventana {
    private final GestorRevisiones gestor = new GestorRevisiones();
    private final DefaultTableModel m = modelo("Id", "Tipo", "Motivo", "Autor", "Publicación", "Valoración", "Fecha",
            "Estado");
    private final JTable tabla = new JTable(m);
    private final JTextArea causa = new JTextArea();
    private final JComboBox<String> sancion = new JComboBox<>(
            new String[] { "Sin sanción", "AVISO", "SUSPENSION", "EXPULSION" });
    private final JComboBox<Opcion> usuario = new JComboBox<>();
    private java.util.List<Incidencia> lista = java.util.List.of();

    public IURevision(Window o, int id) {
        super(o, "Revisar incidencia", 760, 515);
        add(new JScrollPane(tabla), 15, 15, 730, 230);
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        label("Informar causa:", 15, 260, 130);
        add(new JScrollPane(causa), 145, 255, 600, 85);
        label("Sanción opcional:", 15, 355, 130);
        add(sancion, 145, 350, 240, 28);
        label("Usuario a sancionar:", 15, 395, 130);
        add(usuario, 145, 390, 600, 28);
        usuario.setEnabled(false);
        sancion.addActionListener(e -> usuario.setEnabled(sancion.getSelectedIndex() > 0));
        button("Resolver incidencia", 80, 460, 180, 35, () -> run(() -> {
            int i = tabla.getSelectedRow();
            if (i < 0) {
                msg("Selecciona una incidencia.");
                return;
            }
            TipoSancion t = sancion.getSelectedIndex() > 0 ? TipoSancion.valueOf((String) sancion.getSelectedItem())
                    : null;
            Opcion u = (Opcion) usuario.getSelectedItem();
            gestor.revisarIncidencia(lista.get(i).getIdIncidencia(), id, causa.getText(), u == null ? null : u.getId(),
                    t);
            msg("Incidencia resuelta.");
            causa.setText("");
            sancion.setSelectedIndex(0);
            cargar();
        }));
        button("Actualizar", 290, 460, 180, 35, this::cargar);
        button("Volver", 500, 460, 180, 35, this::dispose);
        cargar();
    }

    private void cargar() {
        run(() -> {
            lista = gestor.listarPendientes();
            m.setRowCount(0);
            for (Incidencia i : lista)
                m.addRow(new Object[] { i.getIdIncidencia(), i.getTipo(), i.getMotivo(), i.getIdAutor(),
                        i.getIdPublicacion(), i.getIdValoracion(), i.getFecha(), i.getEstado() });
            usuario.removeAllItems();
            for (Opcion u : gestor.listarUsuarios())
                usuario.addItem(u);
            usuario.setSelectedIndex(-1);
        });
    }
}