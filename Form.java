import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.*;
import org.json.JSONArray;
import org.json.JSONObject;

public class Form {
    public static void Structure() {
        JFrame frame = new JFrame("Form");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 500);

        JPanel inputPanel = new JPanel(new GridLayout(3, 2));
        JLabel nameLabel = new JLabel("Name:");
        JTextField namefield = new JTextField();
        JLabel emailLabel = new JLabel("Email:");
        JTextField emailField = new JTextField();
        JButton submitButton = new JButton("Submit");
        JButton viewAllButton = new JButton("See All Users");

        inputPanel.add(nameLabel);
        inputPanel.add(namefield);
        inputPanel.add(emailLabel);
        inputPanel.add(emailField);
        inputPanel.add(submitButton);
        inputPanel.add(viewAllButton);

        JTextArea responseArea = new JTextArea(3, 50);
        responseArea.setEditable(false);

        // Table setup
        String[] columnNames = {"ID", "Name", "Email"};
        DefaultTableModel tableModel = new DefaultTableModel(columnNames, 0);
        JTable userTable = new JTable(tableModel);
        JScrollPane tableScrollPane = new JScrollPane(userTable);

        // Submit action
        submitButton.addActionListener(e -> {
            String name = namefield.getText().trim();
            String email = emailField.getText().trim();

            if (name.isEmpty() || email.isEmpty()) {
                responseArea.setText("Please enter both name and email.");
                return;
            }

            String response = ApiService.sendUserData(name, email);
            responseArea.setText(response);
        });

        // View All Users action
        viewAllButton.addActionListener(e -> {
            tableModel.setRowCount(0); // Clear previous rows
            String json = ApiService.getUsersData();
            try {
                JSONArray usersArray = new JSONArray(json);

                for (int i = 0; i < usersArray.length(); i++) {
                    JSONObject user = usersArray.getJSONObject(i);
                    Object[] row = {
                        user.opt("id"),
                        user.opt("name"),
                        user.opt("email")
                    };
                    tableModel.addRow(row);
                }
                responseArea.setText("Fetched " + usersArray.length() + " users.");
            } catch (Exception ex) {
                responseArea.setText("Error parsing user data: " + ex.getMessage());
            }
        });

        // Layout
        frame.setLayout(new BorderLayout());
        frame.add(inputPanel, BorderLayout.NORTH);
        frame.add(new JScrollPane(responseArea), BorderLayout.CENTER);
        frame.add(tableScrollPane, BorderLayout.SOUTH);

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    public static void main(String[] args) throws Exception {
        SwingUtilities.invokeLater(() -> {
            Form.Structure();
        });
    }
}