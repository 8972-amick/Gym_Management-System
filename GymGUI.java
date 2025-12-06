

/**
 * Write a description of class GymGUI here.
 *
 * @author (Amick Khadka)
 * @version (a version number or a date)
 */
import java.awt.*;
import java.awt.event.*;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

public class GymGUI {

    private JFrame frame;
    private DefaultTableModel tableModel;
    private JTable table;
    private List<GymMember> members = new ArrayList<>();
    private JTextField searchField;

    public GymGUI() {
        initSampleData();
        initialize();
    }

    private void initSampleData() {
        // Add a couple of sample members for demonstration
        members.add(new RegularMember(1, "Alice Johnson", "Downtown", "555-1234", "alice@example.com", "F", "1990-02-15", "2024-01-01", "Friend"));
        members.add(new PremiumMember(2, "Bob Smith", "Uptown", "555-5678", "bob@example.com", "M", "1985-07-30", "2023-09-10", "Coach Mike"));
    }

    private void initialize() {
        frame = new JFrame("Gym Manager");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(900, 600);
        frame.setLocationRelativeTo(null);

        JPanel root = new JPanel(new BorderLayout(12, 12));
        root.setBorder(new EmptyBorder(12, 12, 12, 12));
        frame.setContentPane(root);

        // Header
        JLabel header = new JLabel("Gym Member Manager");
        header.setFont(new Font("Segoe UI", Font.BOLD, 22));
        header.setForeground(new Color(34, 34, 59));
        root.add(header, BorderLayout.NORTH);

        // Center - table
        String[] cols = {"ID", "Name", "Type", "Plan/Trainer", "Phone", "Email", "Active"};
        tableModel = new DefaultTableModel(cols, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table = new JTable(tableModel);
        table.setFillsViewportHeight(true);
        table.setRowHeight(26);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        updateTable();

        JScrollPane scroll = new JScrollPane(table);
        root.add(scroll, BorderLayout.CENTER);

        // Right controls
        JPanel controls = new JPanel();
        controls.setLayout(new BoxLayout(controls, BoxLayout.Y_AXIS));
        controls.setBorder(new EmptyBorder(4, 8, 4, 4));

        JButton addReg = new JButton("Add Regular");
        addReg.setAlignmentX(Component.CENTER_ALIGNMENT);
        addReg.addActionListener(e -> showAddRegularDialog());

        JButton addPrem = new JButton("Add Premium");
        addPrem.setAlignmentX(Component.CENTER_ALIGNMENT);
        addPrem.addActionListener(e -> showAddPremiumDialog());

        JButton remove = new JButton("Remove");
        remove.setAlignmentX(Component.CENTER_ALIGNMENT);
        remove.addActionListener(e -> removeSelectedMember());

        JButton attend = new JButton("Mark Attendance");
        attend.setAlignmentX(Component.CENTER_ALIGNMENT);
        attend.addActionListener(e -> markAttendanceSelected());

        JButton export = new JButton("Export CSV");
        export.setAlignmentX(Component.CENTER_ALIGNMENT);
        export.addActionListener(e -> exportCSV());

        searchField = new JTextField();
        searchField.setMaximumSize(new Dimension(200, 28));
        searchField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                filterTable(searchField.getText());
            }
        });

        controls.add(Box.createVerticalStrut(8));
        controls.add(addReg);
        controls.add(Box.createVerticalStrut(6));
        controls.add(addPrem);
        controls.add(Box.createVerticalStrut(6));
        controls.add(remove);
        controls.add(Box.createVerticalStrut(6));
        controls.add(attend);
        controls.add(Box.createVerticalStrut(12));
        controls.add(new JLabel("Search:"));
        controls.add(searchField);
        controls.add(Box.createVerticalGlue());
        controls.add(export);

        root.add(controls, BorderLayout.EAST);

        // Footer / status
        JLabel footer = new JLabel("Tip: Select a member and click 'Mark Attendance' or 'Remove'.");
        footer.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        footer.setForeground(new Color(80, 80, 90));
        root.add(footer, BorderLayout.SOUTH);

        frame.setVisible(true);
    }

    private void updateTable() {
        tableModel.setRowCount(0);
        for (GymMember m : members) {
            String type = (m instanceof PremiumMember) ? "Premium" : "Regular";
            String planOrTrainer = "";
            if (m instanceof RegularMember) {
                RegularMember r = (RegularMember) m;
                planOrTrainer = r.getPlan();
            } else if (m instanceof PremiumMember) {
                PremiumMember p = (PremiumMember) m;
                planOrTrainer = p.getPersonalTrainer();
            }
            tableModel.addRow(new Object[]{m.getId(), m.getName(), type, planOrTrainer, m.getPhone(), m.getEmail(), m.isActiveStatus() ? "Yes" : "No"});
        }
    }

    private void showAddRegularDialog() {
        JTextField id = new JTextField();
        JTextField name = new JTextField();
        JTextField phone = new JTextField();
        JTextField email = new JTextField();
        JTextField location = new JTextField();
        JTextField dob = new JTextField();
        JTextField start = new JTextField();
        JTextField referral = new JTextField();

        Object[] fields = {
                "ID:", id,
                "Name:", name,
                "Phone:", phone,
                "Email:", email,
                "Location:", location,
                "DOB:", dob,
                "Membership Start Date:", start,
                "Referral Source:", referral
        };

        int result = JOptionPane.showConfirmDialog(frame, fields, "Add Regular Member", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            try {
                int rid = Integer.parseInt(id.getText().trim());
                RegularMember m = new RegularMember(rid, name.getText().trim(), location.getText().trim(), phone.getText().trim(), email.getText().trim(), "U", dob.getText().trim(), start.getText().trim(), referral.getText().trim());
                members.add(m);
                updateTable();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Invalid ID. Please enter a number.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void showAddPremiumDialog() {
        JTextField id = new JTextField();
        JTextField name = new JTextField();
        JTextField phone = new JTextField();
        JTextField email = new JTextField();
        JTextField location = new JTextField();
        JTextField dob = new JTextField();
        JTextField start = new JTextField();
        JTextField trainer = new JTextField();

        Object[] fields = {
                "ID:", id,
                "Name:", name,
                "Phone:", phone,
                "Email:", email,
                "Location:", location,
                "DOB:", dob,
                "Membership Start Date:", start,
                "Personal Trainer:", trainer
        };

        int result = JOptionPane.showConfirmDialog(frame, fields, "Add Premium Member", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            try {
                int pid = Integer.parseInt(id.getText().trim());
                PremiumMember p = new PremiumMember(pid, name.getText().trim(), location.getText().trim(), phone.getText().trim(), email.getText().trim(), "U", dob.getText().trim(), start.getText().trim(), trainer.getText().trim());
                members.add(p);
                updateTable();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Invalid ID. Please enter a number.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void removeSelectedMember() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(frame, "Please select a member to remove.", "Info", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        int id = (int) tableModel.getValueAt(row, 0);
        members.removeIf(m -> m.getId() == id);
        updateTable();
    }

    private void markAttendanceSelected() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(frame, "Please select a member to mark attendance.", "Info", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        int id = (int) tableModel.getValueAt(row, 0);
        for (GymMember m : members) {
            if (m.getId() == id) {
                m.markAttendance();
                JOptionPane.showMessageDialog(frame, m.getName() + " attendance marked. Loyalty: " + m.getLoyaltyPoints(), "Attendance", JOptionPane.INFORMATION_MESSAGE);
                break;
            }
        }
        updateTable();
    }

    private void filterTable(String q) {
        String qq = q.trim().toLowerCase();
        tableModel.setRowCount(0);
        for (GymMember m : members) {
            if (qq.isEmpty() || m.getName().toLowerCase().contains(qq) || m.getEmail().toLowerCase().contains(qq) || m.getPhone().toLowerCase().contains(qq)) {
                String type = (m instanceof PremiumMember) ? "Premium" : "Regular";
                String planOrTrainer = "";
                if (m instanceof RegularMember) planOrTrainer = ((RegularMember) m).getPlan();
                if (m instanceof PremiumMember) planOrTrainer = ((PremiumMember) m).getPersonalTrainer();
                tableModel.addRow(new Object[]{m.getId(), m.getName(), type, planOrTrainer, m.getPhone(), m.getEmail(), m.isActiveStatus() ? "Yes" : "No"});
            }
        }
    }

    private void exportCSV() {
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Save CSV");
        int res = chooser.showSaveDialog(frame);
        if (res == JFileChooser.APPROVE_OPTION) {
            try (FileWriter fw = new FileWriter(chooser.getSelectedFile())) {
                fw.append("ID,Name,Type,PlanOrTrainer,Phone,Email,Active\n");
                for (GymMember m : members) {
                    String type = (m instanceof PremiumMember) ? "Premium" : "Regular";
                    String pot = (m instanceof RegularMember) ? ((RegularMember) m).getPlan() : ((PremiumMember) m).getPersonalTrainer();
                    fw.append(String.format("%d,%s,%s,%s,%s,%s,%s\n", m.getId(), escapeCsv(m.getName()), type, escapeCsv(pot), escapeCsv(m.getPhone()), escapeCsv(m.getEmail()), m.isActiveStatus() ? "Yes" : "No"));
                }
                fw.flush();
                JOptionPane.showMessageDialog(frame, "Exported successfully.", "Export", JOptionPane.INFORMATION_MESSAGE);
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(frame, "Failed to export: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private String escapeCsv(String s) {
        if (s == null) return "";
        return s.replace("\"", "\"\"");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new GymGUI());
    }

}
