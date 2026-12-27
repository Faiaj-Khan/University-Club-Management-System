package ui;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.plaf.basic.BasicButtonUI;
import javax.swing.table.*;
import java.awt.*;

public final class Theme {
    public static final Color DARK = new Color(6, 59, 45), PRIMARY = new Color(16, 124, 88),
            ACCENT = new Color(52, 190, 130), SOFT = new Color(224, 244, 234),
            BG = new Color(243, 249, 246), TEXT = new Color(24, 48, 40), DANGER = new Color(176, 62, 62);
    public static final Font BODY = new Font("Segoe UI", Font.PLAIN, 14),
            BOLD = new Font("Segoe UI", Font.BOLD, 14), TITLE = new Font("Segoe UI", Font.BOLD, 24);

    private Theme() { }

    public static JButton button(String text, Color color) {
        JButton b = new JButton(text) {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getModel().isRollover() ? color.darker() : color);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 12, 12);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        b.setUI(new BasicButtonUI());
        b.setOpaque(false);
        b.setForeground(Color.WHITE);
        b.setFont(BOLD);
        b.setBorder(new EmptyBorder(9, 18, 9, 18));
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return b;
    }
    public static JTextField field() {
        JTextField f = new JTextField(14);
        f.setFont(BODY);
        f.setBorder(new CompoundBorder(new LineBorder(new Color(180, 215, 200)), new EmptyBorder(6, 8, 6, 8)));
        return f;
    }
    public static JTable table(DefaultTableModel model) {
        JTable t = new JTable(model);
        t.setFont(BODY);
        t.setRowHeight(32);
        t.setShowVerticalLines(false);
        t.setGridColor(SOFT);
        t.setSelectionBackground(SOFT);
        t.setSelectionForeground(TEXT);
        t.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        t.setAutoCreateRowSorter(true);
        DefaultTableCellRenderer head = new DefaultTableCellRenderer();
        head.setBackground(PRIMARY);
        head.setForeground(Color.WHITE);
        head.setFont(BOLD);
        head.setBorder(new EmptyBorder(10, 8, 10, 8));
        t.getTableHeader().setDefaultRenderer(head);
        return t;
    }
}
