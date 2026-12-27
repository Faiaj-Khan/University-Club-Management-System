package ui;

import model.Date;
import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.YearMonth;

/** Calendar popup date picker written with core Swing. */
public class DatePicker extends JPanel {
    private Date value = Date.today();
    private final JButton display = Theme.button("", Theme.PRIMARY);
    private final JPopupMenu popup = new JPopupMenu();
    private YearMonth month;

    public DatePicker() {
        super(new BorderLayout());
        setOpaque(false);
        add(display);
        setValue(value);
        display.addActionListener(e -> {
            month = YearMonth.of(value.getYear(), value.getMonth());
            draw();
            popup.show(display, 0, display.getHeight());
        });
    }
    public Date getValue() { return value; }
    public void setValue(Date d) { value = d; display.setText(d + "  \u25BE"); }

    private void draw() {
        popup.removeAll();
        JPanel top = new JPanel(new FlowLayout());
        top.setBackground(Theme.SOFT);
        JLabel name = new JLabel(month.getMonth() + " " + month.getYear());
        name.setFont(Theme.BOLD);
        top.add(nav("<<", -12)); top.add(nav("<", -1)); top.add(name); top.add(nav(">", 1)); top.add(nav(">>", 12));

        JPanel grid = new JPanel(new GridLayout(0, 7, 2, 2));
        grid.setBackground(Color.WHITE);
        for (String d : new String[]{"Su", "Mo", "Tu", "We", "Th", "Fr", "Sa"})
            grid.add(new JLabel(d, SwingConstants.CENTER));
        LocalDate first = month.atDay(1);
        for (int i = 0; i < first.getDayOfWeek().getValue() % 7; i++) grid.add(new JLabel());
        for (int day = 1; day <= month.lengthOfMonth(); day++) {
            int picked = day;
            JButton b = new JButton(String.valueOf(day));
            b.setMargin(new Insets(2, 2, 2, 2));
            b.setBackground(Color.WHITE);
            b.addActionListener(e -> {
                setValue(new Date(picked, month.getMonthValue(), month.getYear()));
                popup.setVisible(false);
            });
            grid.add(b);
        }
        popup.add(top);
        popup.add(grid);
        popup.pack();
    }
    private JButton nav(String text, int months) {
        JButton b = new JButton(text);
        b.setMargin(new Insets(2, 6, 2, 6));
        b.addActionListener(e -> {
            month = month.plusMonths(months);
            draw();
            popup.revalidate();
            popup.repaint();
        });
        return b;
    }
}
