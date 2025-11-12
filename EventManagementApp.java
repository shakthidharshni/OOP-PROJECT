import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class EventManagementApp extends JFrame implements ActionListener {

    JTextField nameField, typeField, dateField, venueField;
    JButton addButton, viewButton, clearButton;
    JTextArea displayArea;

    public EventManagementApp() {
        setTitle("College Event Management System");
        setSize(500, 500);
        setLayout(new FlowLayout());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        add(new JLabel("Event Name:"));
        nameField = new JTextField(20);
        add(nameField);

        add(new JLabel("Type:"));
        typeField = new JTextField(20);
        add(typeField);

        add(new JLabel("Date:"));
        dateField = new JTextField(20);
        add(dateField);

        add(new JLabel("Venue:"));
        venueField = new JTextField(20);
        add(venueField);

        addButton = new JButton("Add Event");
        viewButton = new JButton("View Events");
        clearButton = new JButton("Clear");
        add(addButton);
        add(viewButton);
        add(clearButton);

        displayArea = new JTextArea(15, 40);
        add(new JScrollPane(displayArea));

        addButton.addActionListener(this);
        viewButton.addActionListener(this);
        clearButton.addActionListener(this);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try (Connection con = DatabaseConnection.getConnection()) {
            if (e.getSource() == addButton) {
                String query = "INSERT INTO events(name, type, date, venue) VALUES (?, ?, ?, ?)";
                PreparedStatement ps = con.prepareStatement(query);
                ps.setString(1, nameField.getText());
                ps.setString(2, typeField.getText());
                ps.setString(3, dateField.getText());
                ps.setString(4, venueField.getText());
                ps.executeUpdate();
                displayArea.setText("✅ Event added successfully!");
            } 
            else if (e.getSource() == viewButton) {
                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery("SELECT * FROM events");
                displayArea.setText("Event ID | Name | Type | Date | Venue\n");
                displayArea.append("------------------------------------------\n");
                while (rs.next()) {
                    displayArea.append(rs.getInt("event_id") + " | " +
                                       rs.getString("name") + " | " +
                                       rs.getString("type") + " | " +
                                       rs.getString("date") + " | " +
                                       rs.getString("venue") + "\n");
                }
            } 
            else if (e.getSource() == clearButton) {
                nameField.setText("");
                typeField.setText("");
                dateField.setText("");
                venueField.setText("");
                displayArea.setText("");
            }
        } 
        catch (Exception ex) {
            displayArea.setText("❌ Error: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        new EventManagementApp();
    }
}
