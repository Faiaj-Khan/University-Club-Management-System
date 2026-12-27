import storage.DataStore;
import ui.Theme;
import ui.BaseForm;
import ui.StudentForm;
import ui.ClubForm;
import ui.RequestForm;
import ui.Dashboard;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class Main extends JFrame {
    private final CardLayout cards = new CardLayout();
    private final JPanel content = new JPanel(cards);
    private final DataStore data = new DataStore();
    private final Dashboard dashboard = new Dashboard(data);
    private final BaseForm[] forms = {new StudentForm(data), new ClubForm(data), new RequestForm(data)};
    private static final String[] PAGES = {"Dashboard", "Students", "Clubs", "Join Requests"};

    public Main() {
        super("University Club Management System");
        content.add(dashboard, PAGES[0]);
        for (int i = 0; i < forms.length; i++) content.add(forms[i], PAGES[i + 1]);

        JPanel side = new JPanel(new BorderLayout());
        side.setBackground(Theme.DARK);
        side.setBorder(new EmptyBorder(24, 14, 24, 14));
        JPanel nav = new JPanel(new GridLayout(0, 1, 0, 10));
        nav.setOpaque(false);
        JLabel brand = new JLabel("UniClub", SwingConstants.CENTER);
        brand.setFont(Theme.TITLE);
        brand.setForeground(Color.WHITE);
        nav.add(brand);

        JMenuBar bar = new JMenuBar();
        JMenu file = new JMenu("File"), explore = new JMenu("Explore");
        JMenuItem exit = new JMenuItem("Exit");
        exit.addActionListener(e -> dispose());
        file.add(exit);
        for (String page : PAGES) {
            JButton b = Theme.button(page, Theme.PRIMARY);
            b.addActionListener(e -> open(page));
            nav.add(b);
            JMenuItem item = new JMenuItem(page);
            item.addActionListener(e -> open(page));
            explore.add(item);
        }
        bar.add(file);
        bar.add(explore);
        bar.setOpaque(true);
        bar.setBackground(Theme.SOFT);
        for (JMenu m : new JMenu[]{file, explore}) m.setForeground(Theme.DARK);
        setJMenuBar(bar);
        side.add(nav, BorderLayout.NORTH);
        side.setPreferredSize(new Dimension(200, 0));

        add(side, BorderLayout.WEST);
        add(content);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(1150, 720);
        setLocationRelativeTo(null);
    }
    private void open(String page) {
        dashboard.refresh();
        for (BaseForm f : forms) f.refresh();
        cards.show(content, page);
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
                UIManager.put("MenuItem.selectionBackground", Theme.ACCENT);
                UIManager.put("Menu.selectionBackground", Theme.ACCENT);
                UIManager.put("ComboBox.selectionBackground", Theme.SOFT);
                UIManager.put("ComboBox.background", java.awt.Color.WHITE);
                UIManager.put("RadioButton.focus", Theme.BG);
                new Main().setVisible(true);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, e.getMessage());
            }
        });
    }
}
