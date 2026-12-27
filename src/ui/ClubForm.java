package ui;

import enums.ClubCategory;
import enums.RequestStatus;
import model.Date;
import model.Club;
import storage.DataStore;
import javax.swing.*;

public class ClubForm extends BaseForm {
    private final JTextField id = Theme.field(), name = Theme.field(), advisor = Theme.field();
    private final JPanel categoryPanel = new JPanel();
    private final ButtonGroup category = radios(categoryPanel, ClubCategory.values());
    private final DatePicker founded = new DatePicker();

    public ClubForm(DataStore data) {
        super(data, "Club Records", "Club ID", "Club Name", "Advisor", "Category", "Founded", "Members");
        input("Club ID", id); input("Club Name", name);
        input("Advisor", advisor); input("Founded", founded);
        input("Category", categoryPanel);
        action("Add Club", Theme.PRIMARY, this::addClub);
        action("Delete", Theme.DANGER, this::deleteClub);
        action("Clear", Theme.DARK, this::clear);
        refresh();
    }
    private void addClub() {
        String cid = id.getText().trim(), n = name.getText().trim(), a = advisor.getText().trim();
        if (cid.isEmpty() || n.isEmpty() || a.isEmpty()) { message("Please fill in all fields."); return; }
        if (data.findClub(cid) != null) { message("This Club ID already exists."); return; }
        if (founded.getValue().compareTo(Date.today()) > 0) { message("Founded date cannot be in the future."); return; }
        data.clubs.add(new Club(cid, n, a,
                ClubCategory.valueOf(category.getSelection().getActionCommand()), founded.getValue()));
        data.saveClubs();
        clear();
        refresh();
    }
    private void deleteClub() {
        String cid = selectedId();
        if (cid == null || !confirm("Delete this club and its memberships?")) return;
        data.clubs.removeIf(c -> c.getClubId().equals(cid));
        data.memberships.removeIf(m -> m.getClubId().equals(cid));
        data.saveClubs();
        data.saveMemberships();
        refresh();
    }
    private void clear() {
        for (JTextField f : new JTextField[]{id, name, advisor}) f.setText("");
        reset(category);
        founded.setValue(Date.today());
    }
    @Override public void refresh() {
        model.setRowCount(0);
        for (Club c : data.clubs) {
            long members = data.memberships.stream().filter(m -> m.getClubId().equals(c.getClubId())
                    && m.getStatus() == RequestStatus.APPROVED).count();
            model.addRow(new Object[]{c.getClubId(), c.getName(), c.getAdvisor(), c.getCategory(),
                    c.getFoundedDate(), members});
        }
    }
}
