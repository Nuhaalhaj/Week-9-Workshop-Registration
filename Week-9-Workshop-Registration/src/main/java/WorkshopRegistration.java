import javax.swing.*;
import java.awt.*;

public class WorkshopRegistration {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Workshop Registration");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(650, 420);
        frame.setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(7, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JTextField name = new JTextField();
        JComboBox<String> workshop = new JComboBox<>(new String[]{"Select workshop", "Robotics", "Design", "Coding"});
        JRadioButton morning = new JRadioButton("Morning");
        JRadioButton afternoon = new JRadioButton("Afternoon");
        ButtonGroup sessions = new ButtonGroup();
        sessions.add(morning);
        sessions.add(afternoon);
        JPanel sessionPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        sessionPanel.add(morning);
        sessionPanel.add(afternoon);
        JCheckBox kit = new JCheckBox("Materials kit (+30 TL)");
        JLabel total = new JLabel("0 TL");
        JLabel warning = new JLabel(" ");
        warning.setForeground(Color.RED);
        JTextArea summary = new JTextArea();
        summary.setEditable(false);
        JButton confirm = new JButton("Confirm");
        JButton clear = new JButton("Clear");

       
        Runnable updateTotal = () -> {
            int price = 0;
            String selected = (String) workshop.getSelectedItem();
            if ("Robotics".equals(selected)) price = 150;
            if ("Design".equals(selected)) price = 100;
            if ("Coding".equals(selected)) price = 120;
            if (price > 0 && kit.isSelected()) price += 30;
            total.setText(price + " TL");
        };
        workshop.addActionListener(e -> updateTotal.run());
        kit.addActionListener(e -> updateTotal.run());

        confirm.addActionListener(e -> {
            if (name.getText().trim().isEmpty()) {
                warning.setText("Enter participant name.");
                return;
            }
            if (workshop.getSelectedIndex() == 0) {
                warning.setText("Select a workshop.");
                return;
            }
            if (!morning.isSelected() && !afternoon.isSelected()) {
                warning.setText("Select a session.");
                return;
            }
            warning.setText(" ");
            String session = morning.isSelected() ? "Morning" : "Afternoon";
            summary.setText("Name: " + name.getText().trim()
                    + "\nWorkshop: " + workshop.getSelectedItem()
                    + "\nSession: " + session
                    + "\nMaterials kit: " + (kit.isSelected() ? "Yes" : "No")
                    + "\nTotal fee: " + total.getText());
        });

        clear.addActionListener(e -> {
            name.setText("");
            workshop.setSelectedIndex(0);
            sessions.clearSelection();
            kit.setSelected(false);
            warning.setText(" ");
            summary.setText("");
            updateTotal.run();
        });

        panel.add(new JLabel("Participant name:")); panel.add(name);
        panel.add(new JLabel("Workshop:")); panel.add(workshop);
        panel.add(new JLabel("Session:")); panel.add(sessionPanel);
        panel.add(new JLabel("Optional materials:")); panel.add(kit);
        panel.add(new JLabel("Total fee:")); panel.add(total);
        panel.add(confirm); panel.add(clear);
        panel.add(new JLabel("Warning:")); panel.add(warning);

        frame.add(panel, BorderLayout.CENTER);
        JPanel summaryPanel = new JPanel(new BorderLayout());
        summaryPanel.setBorder(BorderFactory.createTitledBorder("Registration summary"));
        summaryPanel.add(new JScrollPane(summary), BorderLayout.CENTER);
        summaryPanel.setPreferredSize(new Dimension(220, 0));
        frame.add(summaryPanel, BorderLayout.EAST);
        frame.setVisible(true);
    }
}
