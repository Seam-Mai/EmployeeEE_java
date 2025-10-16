import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;

public class App extends JFrame {

  EmployeeImpl service = new EmployeeImpl(); // Service instance for employee operations

  public App() {
    setTitle("Employee Management System");
    setSize(600, 400);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setLayout(new BorderLayout());
    setLocationRelativeTo(null); // Center the window

    // Use Nimbus Look & Feel for a modern appearance
    try {
      UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
    } catch (Exception e) {
      e.printStackTrace(); // Use default L&F if Nimbus is unavailable
    }

    // Title Label
    JLabel titleLabel = new JLabel(
      "Employee Management System",
      SwingConstants.CENTER
    );
    titleLabel.setFont(new Font("Arial", Font.BOLD, 28));
    titleLabel.setForeground(new Color(33, 150, 243)); // Blue color
    titleLabel.setBorder(new EmptyBorder(20, 10, 20, 10));
    add(titleLabel, BorderLayout.NORTH);

    // Button Panel (Center)
    JPanel buttonPanel = new JPanel(new GridLayout(5, 1, 10, 10));
    buttonPanel.setBorder(new EmptyBorder(20, 40, 20, 40)); // Padding around buttons
    buttonPanel.setBackground(Color.WHITE);

    // Create buttons with icons and tooltips
    JButton addEmployeeButton = createButton(
      "Add Employee",
      "Add new employee"
    );
    JButton viewEmployeeButton = createButton(
      "View Employee",
      "View employee by ID"
    );
    JButton deleteEmployeeButton = createButton(
      "Delete Employee",
      "Delete employee by ID"
    );
    JButton viewAllEmployeeButton = createButton(
      "View All Employees",
      "Display all employees"
    );
    JButton exitButton = createButton("Exit", "Close the application");

    buttonPanel.add(addEmployeeButton);
    buttonPanel.add(viewEmployeeButton);
    buttonPanel.add(deleteEmployeeButton);
    buttonPanel.add(viewAllEmployeeButton);
    buttonPanel.add(exitButton);

    add(buttonPanel, BorderLayout.CENTER);

    // Add button actions
    addEmployeeButton.addActionListener(e -> openAddEmployeeDialog());
    viewEmployeeButton.addActionListener(e -> openViewEmployeeDialog());
    deleteEmployeeButton.addActionListener(e -> openDeleteEmployeeDialog());
    viewAllEmployeeButton.addActionListener(e -> openViewAllEmployeesTable());
    exitButton.addActionListener(e -> {
      JOptionPane.showMessageDialog(this, "Thank you for using the system!");
      System.exit(0);
    });

    setVisible(true);
  }

  // Create custom JButton with styles, icons, and tooltips
  private JButton createButton(String text, String tooltip) {
    JButton button = new JButton(text);
    button.setFont(new Font("Arial", Font.PLAIN, 18));
    button.setFocusPainted(false);
    button.setBackground(new Color(76, 175, 80)); // Green background
    button.setForeground(Color.WHITE);
    button.setToolTipText(tooltip);
    button.setBorder(new RoundedBorder(10)); // Rounded corners
    return button;
  }

  // Rounded border class for custom button styles
  private static class RoundedBorder extends AbstractBorder {

    private final int radius;

    RoundedBorder(int radius) {
      this.radius = radius;
    }

    @Override
    public void paintBorder(
      Component c,
      Graphics g,
      int x,
      int y,
      int width,
      int height
    ) {
      g.setColor(Color.GRAY);
      g.drawRoundRect(x, y, width - 1, height - 1, radius, radius);
    }
  }

  // Method to open a larger, enhanced dialog for adding an employee
  private void openAddEmployeeDialog() {
    // Create the main panel with more rows and columns for a spacious layout
    JPanel panel = new JPanel(new GridBagLayout());
    panel.setBorder(new EmptyBorder(20, 20, 20, 20)); // Add more padding for better spacing

    // Configure GridBagConstraints for alignment and spacing
    GridBagConstraints gbc = new GridBagConstraints();
    gbc.insets = new Insets(10, 10, 10, 10); // Margin around components
    gbc.anchor = GridBagConstraints.WEST; // Align labels and fields to the left
    gbc.fill = GridBagConstraints.HORIZONTAL; // Fields should stretch to fill the row
    gbc.gridwidth = 1; // Default column span

    // Fields and Labels with Larger Fonts
    JLabel idLabel = new JLabel("ID:");
    idLabel.setFont(new Font("Arial", Font.BOLD, 18));
    JTextField idField = new JTextField(20); // Wider input field
    idField.setFont(new Font("Arial", Font.PLAIN, 18));
    idField.setToolTipText("Enter the employee's unique ID.");

    JLabel nameLabel = new JLabel("Name:");
    nameLabel.setFont(new Font("Arial", Font.BOLD, 18));
    JTextField nameField = new JTextField(20);
    nameField.setFont(new Font("Arial", Font.PLAIN, 18));
    nameField.setToolTipText("Enter the employee's full name.");

    JLabel ageLabel = new JLabel("Age:");
    ageLabel.setFont(new Font("Arial", Font.BOLD, 18));
    JTextField ageField = new JTextField(20);
    ageField.setFont(new Font("Arial", Font.PLAIN, 18));
    ageField.setToolTipText("Enter the employee's age.");

    JLabel departmentLabel = new JLabel("Department:");
    departmentLabel.setFont(new Font("Arial", Font.BOLD, 18));
    JTextField departmentField = new JTextField(20);
    departmentField.setFont(new Font("Arial", Font.PLAIN, 18));
    departmentField.setToolTipText("Enter the employee's department.");

    JLabel salaryLabel = new JLabel("Salary:");
    salaryLabel.setFont(new Font("Arial", Font.BOLD, 18));
    JTextField salaryField = new JTextField(20);
    salaryField.setFont(new Font("Arial", Font.PLAIN, 18));
    salaryField.setToolTipText("Enter the employee's salary (e.g., 50000.00).");

    // Add components to the panel using GridBagLayout
    gbc.gridx = 0; // First column
    gbc.gridy = 0; // First row
    panel.add(idLabel, gbc);

    gbc.gridx = 1; // Second column
    panel.add(idField, gbc);

    gbc.gridx = 0;
    gbc.gridy = 1;
    panel.add(nameLabel, gbc);

    gbc.gridx = 1;
    panel.add(nameField, gbc);

    gbc.gridx = 0;
    gbc.gridy = 2;
    panel.add(ageLabel, gbc);

    gbc.gridx = 1;
    panel.add(ageField, gbc);

    gbc.gridx = 0;
    gbc.gridy = 3;
    panel.add(departmentLabel, gbc);

    gbc.gridx = 1;
    panel.add(departmentField, gbc);

    gbc.gridx = 0;
    gbc.gridy = 4;
    panel.add(salaryLabel, gbc);

    gbc.gridx = 1;
    panel.add(salaryField, gbc);

    // Display the dialog with the panel
    int result = JOptionPane.showConfirmDialog(
      this,
      panel,
      "Add Employee",
      JOptionPane.OK_CANCEL_OPTION,
      JOptionPane.PLAIN_MESSAGE // Use plain message type for a cleaner dialog
    );

    // Handle the result of the dialog
    if (result == JOptionPane.OK_OPTION) {
      try {
        int id = Integer.parseInt(idField.getText());
        String name = nameField.getText();
        int age = Integer.parseInt(ageField.getText());
        String department = departmentField.getText();
        double salary = Double.parseDouble(salaryField.getText());

        // Call service to add employee
        service.addEmployee(id, name, age, department, salary);
        JOptionPane.showMessageDialog(this, "Employee added successfully!");
      } catch (NumberFormatException ex) {
        JOptionPane.showMessageDialog(this, "Invalid input. Please try again.");
      }
    }
  }

  // Method to open dialog for viewing an employee by ID
  private void openViewEmployeeDialog() {
    String idStr = JOptionPane.showInputDialog(this, "Enter Employee ID:");
    if (idStr != null) {
      try {
        int id = Integer.parseInt(idStr);
        String employee = service.viewEmployee(id);
        if (employee != null) {
          JOptionPane.showMessageDialog(this, employee);
        } else {
          JOptionPane.showMessageDialog(this, "Employee not found.");
        }
      } catch (NumberFormatException ex) {
        JOptionPane.showMessageDialog(this, "Invalid ID format.");
      }
    }
  }

  // Method to open dialog for deleting an employee by ID
  private void openDeleteEmployeeDialog() {
    String idStr = JOptionPane.showInputDialog(
      this,
      "Enter Employee ID to Delete:"
    );
    if (idStr != null) {
      try {
        int id = Integer.parseInt(idStr);
        boolean deleted = service.deleteEmployee(id);
        if (deleted) {
          JOptionPane.showMessageDialog(this, "Employee deleted successfully.");
        } else {
          JOptionPane.showMessageDialog(this, "Employee not found.");
        }
      } catch (NumberFormatException ex) {
        JOptionPane.showMessageDialog(this, "Invalid ID format.");
      }
    }
  }

  // Method to display all employees in a table with striped rows
  private void openViewAllEmployeesTable() {
    String[] columnNames = { "ID", "Name", "Age", "Department", "Salary" };
    Object[][] data = service.getAllEmployees();

    JTable table = new JTable(data, columnNames);
    table.setFillsViewportHeight(true);

    // Add striped row colors
    table.setDefaultRenderer(
      Object.class,
      new DefaultTableCellRenderer() {
        @Override
        public Component getTableCellRendererComponent(
          JTable table,
          Object value,
          boolean isSelected,
          boolean hasFocus,
          int row,
          int column
        ) {
          Component comp = super.getTableCellRendererComponent(
            table,
            value,
            isSelected,
            hasFocus,
            row,
            column
          );
          if (!isSelected) {
            comp.setBackground(
              row % 2 == 0 ? Color.WHITE : new Color(240, 240, 240)
            );
          }
          return comp;
        }
      }
    );

    JScrollPane scrollPane = new JScrollPane(table);
    JOptionPane.showMessageDialog(
      this,
      scrollPane,
      "All Employees",
      JOptionPane.INFORMATION_MESSAGE
    );
  }

  // Main method to launch the application
  public static void main(String[] args) {
    SwingUtilities.invokeLater(() -> new App());
  }
}
