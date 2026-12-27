package ui;

import storage.DataStore;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.Enumeration;

/** Common layout of every record form: title, input card, buttons, JTable. */
public abstract class BaseForm extends JPanel {
    protected final DataStore data;
    protected final DefaultTableModel model;
    protected final JTable table;
    protected final JPanel inputs = new JPanel(new GridBagLayout());
    protected final JPanel actions = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
    private int cell = 0;

    protected BaseForm(DataStore data, String title, String... columns) {
        super(new BorderLayout(0, 16));
        this.data = data;
        setBackground(Theme.BG);
        setBorder(new EmptyBorder(22, 26, 22, 26));
        model = new DefaultTableModel(columns, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        table = Theme.table(model);

        JLabel heading = new JLabel(title);
        heading.setFont(Theme.TITLE);
        heading.setForeground(Theme.DARK);
        inputs.setOpaque(false);
        actions.setOpaque(false);

        JPanel card = new JPanel(new BorderLayout(0, 12));
        card.setBackground(Color.WHITE);
        card.setBorder(new CompoundBorder(new MatteBorder(4, 0, 0, 0, Theme.ACCENT), new EmptyBorder(14, 16, 14, 16)));
        card.add(inputs);
        card.add(actions, BorderLayout.SOUTH);

        JPanel top = new JPanel(new BorderLayout(0, 12));
        top.setOpaque(false);
        top.add(heading, BorderLayout.NORTH);
        top.add(card);
        add(top, BorderLayout.NORTH);

        JScrollPane scroll = new JScrollPane(table);
        scroll.getViewport().setBackground(Color.WHITE);
        scroll.setBorder(new LineBorder(Theme.SOFT));
        add(scroll);
    }
    /** Adds a labelled component, two per row. */
    protected void input(String label, JComponent c) {
        GridBagConstraints g = new GridBagConstraints();
        g.gridy = cell / 2;
        g.gridx = (cell % 2) * 2;
        g.insets = new Insets(5, 6, 5, 12);
        g.anchor = GridBagConstraints.WEST;
        JLabel l = new JLabel(label);
        l.setFont(Theme.BOLD);
        l.setForeground(Theme.TEXT);
        inputs.add(l, g);
        g.gridx++;
        g.weightx = 1;
        g.fill = GridBagConstraints.HORIZONTAL;
        inputs.add(c, g);
        cell++;
    }
    /** Radio button group for any enum type. */
    protected static <E extends Enum<E>> ButtonGroup radios(JPanel panel, E[] values) {
        ButtonGroup group = new ButtonGroup();
        panel.setOpaque(false);
        for (E v : values) {
            JRadioButton r = new JRadioButton(v.name());
            r.setActionCommand(v.name());
            r.setOpaque(false);
            r.setFont(Theme.BODY);
            r.setSelected(group.getButtonCount() == 0);
            group.add(r);
            panel.add(r);
        }
        return group;
    }
    protected static void reset(ButtonGroup group) {
        Enumeration<AbstractButton> e = group.getElements();
        e.nextElement().setSelected(true);
    }
    protected void action(String text, Color color, Runnable task) {
        JButton b = Theme.button(text, color);
        b.addActionListener(e -> task.run());
        actions.add(b);
    }
    /** ID (column 0) of the selected row, or null after warning the user. */
    protected String selectedId() {
        int row = table.getSelectedRow();
        if (row < 0) { message("Please select a row in the table first."); return null; }
        return model.getValueAt(table.convertRowIndexToModel(row), 0).toString();
    }
    protected boolean confirm(String text) {
        return JOptionPane.showConfirmDialog(this, text, "Confirm", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION;
    }
    protected void message(String text) { JOptionPane.showMessageDialog(this, text); }
    public abstract void refresh();
}
