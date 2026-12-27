package ui;

import enums.RequestStatus;
import storage.DataStore;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class Dashboard extends JPanel {
    private final DataStore data;
    private final JLabel[] values = new JLabel[4];

    public Dashboard(DataStore data) {
        super(new BorderLayout(0, 20));
        this.data = data;
        setBackground(Theme.BG);
        setBorder(new EmptyBorder(22, 26, 22, 26));

        JPanel banner = new JPanel(new GridLayout(2, 1)) {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setPaint(new GradientPaint(0, 0, Theme.DARK, getWidth(), getHeight(), Theme.ACCENT));
                g2.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        banner.setBorder(new EmptyBorder(28, 28, 28, 28));
        banner.add(label("Welcome to the University Club Portal", 28, Color.WHITE));
        banner.add(label("Discover clubs, send join requests and manage members.", 15, Theme.SOFT));
        add(banner, BorderLayout.NORTH);

        String[] names = {"Students", "Clubs", "Approved Members", "Pending Requests"};
        JPanel cards = new JPanel(new GridLayout(1, 4, 14, 0));
        cards.setOpaque(false);
        for (int i = 0; i < 4; i++) {
            JPanel card = new JPanel(new GridLayout(2, 1));
            card.setBackground(Color.WHITE);
            card.setBorder(new EmptyBorder(18, 20, 18, 20));
            values[i] = label("0", 36, Theme.PRIMARY);
            card.add(values[i]);
            card.add(label(names[i], 14, Theme.TEXT));
            cards.add(card);
        }
        JPanel holder = new JPanel(new BorderLayout());
        holder.setOpaque(false);
        holder.add(cards, BorderLayout.NORTH);
        add(holder);
        refresh();
    }
    private static JLabel label(String text, int size, Color color) {
        JLabel l = new JLabel(text);
        l.setFont(new Font("Segoe UI", Font.BOLD, size));
        l.setForeground(color);
        return l;
    }
    public void refresh() {
        values[0].setText(String.valueOf(data.students.size()));
        values[1].setText(String.valueOf(data.clubs.size()));
        values[2].setText(String.valueOf(data.memberships.stream().filter(m -> m.getStatus() == RequestStatus.APPROVED).count()));
        values[3].setText(String.valueOf(data.memberships.stream().filter(m -> m.getStatus() == RequestStatus.PENDING).count()));
    }
}
