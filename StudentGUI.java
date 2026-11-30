
import javax.swing.*;
import java.awt.*;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;

public class StudentGUI extends JFrame {

    JTextField nameField, rollField;
    JTextField[] markFields = new JTextField[5];

    JLabel resultLabel;
    JTextArea resultArea;

    ArrayList<Student> students = new ArrayList<>();

    String[] subjects = {
        "Java", "DBMS", "Operating System",
        "Mathematics", "Computer Networks"
    };

    Student currentStudent;

    public StudentGUI() {
        setTitle("Student Result Processing System");
        setSize(700, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBackground(new Color(240, 245, 250));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel title = new JLabel("STUDENT RESULT PROCESSING SYSTEM",
                JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setForeground(new Color(30, 70, 130));

        mainPanel.add(title, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridLayout(7, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createTitledBorder(
                "Enter Student Details"));
        formPanel.setBackground(Color.WHITE);

        nameField = new JTextField();
        rollField = new JTextField();

        formPanel.add(new JLabel("Student Name:"));
        formPanel.add(nameField);

        formPanel.add(new JLabel("Roll Number:"));
        formPanel.add(rollField);

        for (int i = 0; i < 5; i++) {
            formPanel.add(new JLabel(subjects[i] + " Marks:"));
            markFields[i] = new JTextField();
            formPanel.add(markFields[i]);
        }

        JButton calculateButton = new JButton("Calculate Result");
        JButton saveButton = new JButton("Save Report");
        JButton clearButton = new JButton("Clear");

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(calculateButton);
        buttonPanel.add(saveButton);
        buttonPanel.add(clearButton);

        resultLabel = new JLabel("Result will appear here.");
        resultLabel.setFont(new Font("Arial", Font.BOLD, 15));

        resultArea = new JTextArea(10, 40);
        resultArea.setEditable(false);
        resultArea.setFont(new Font("Monospaced", Font.PLAIN, 14));

        JPanel bottomPanel = new JPanel(new BorderLayout(10, 10));
        bottomPanel.add(buttonPanel, BorderLayout.NORTH);
        bottomPanel.add(resultLabel, BorderLayout.CENTER);
        bottomPanel.add(new JScrollPane(resultArea), BorderLayout.SOUTH);

        mainPanel.add(formPanel, BorderLayout.CENTER);
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        add(mainPanel);

        calculateButton.addActionListener(e -> calculateResult());
        saveButton.addActionListener(e -> saveReport());
        clearButton.addActionListener(e -> clearForm());
    }

    private void calculateResult() {
        try {
            String name = nameField.getText().trim();
            String roll = rollField.getText().trim();

            if (name.isEmpty() || roll.isEmpty()) {
                throw new Exception("Enter name and roll number!");
            }

            int[] marks = new int[5];

            for (int i = 0; i < 5; i++) {
                String value = markFields[i].getText().trim();

                if (value.isEmpty()) {
                    throw new Exception(
                            "Enter marks for " + subjects[i]);
                }

                marks[i] = Integer.parseInt(value);

                if (marks[i] < 0 || marks[i] > 100) {
                    throw new Exception(
                            "Marks must be between 0 and 100!");
                }
            }

            // Avoid duplicate roll numbers
            for (Student s : students) {
                if (s.rollNo.equalsIgnoreCase(roll)) {
                    throw new Exception(
                            "Roll number already exists!");
                }
            }

            currentStudent = new Student(name, roll, marks);

            ResultProcessor.calculate(currentStudent);

            students.add(currentStudent);

            // Calculate rank
            students.sort(
                Comparator.comparingInt((Student s) -> s.total)
                          .reversed()
            );

            for (int i = 0; i < students.size(); i++) {
                students.get(i).rank = i + 1;
            }

            displayResult(currentStudent);

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                    "Please enter numeric marks only!",
                    "Invalid Input",
                    JOptionPane.ERROR_MESSAGE);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void displayResult(Student s) {
        StringBuilder report = new StringBuilder();

        report.append("STUDENT REPORT CARD\n");
        report.append("==============================\n");
        report.append("Name: ").append(s.name).append("\n");
        report.append("Roll Number: ").append(s.rollNo).append("\n\n");

        for (int i = 0; i < 5; i++) {
            report.append(subjects[i])
                  .append(": ")
                  .append(s.marks[i])
                  .append("/100\n");
        }

        report.append("\nTotal: ").append(s.total).append("/500\n");
        report.append(String.format("Percentage: %.2f%%\n",
                s.percentage));
        report.append("Grade: ").append(s.grade).append("\n");
        report.append(String.format("CGPA: %.2f\n", s.cgpa));
        report.append("Rank: ").append(s.rank).append("\n");

        resultArea.setText(report.toString());

        resultLabel.setText("Result calculated successfully!");
    }

    private void saveReport() {
        if (currentStudent == null) {
            JOptionPane.showMessageDialog(this,
                    "Calculate the result first!");
            return;
        }

        try (FileWriter writer =
                new FileWriter("ReportCards.txt", true)) {

            writer.write(resultArea.getText());
            writer.write("\n------------------------------\n\n");

            JOptionPane.showMessageDialog(this,
                    "Report saved successfully in ReportCards.txt!");

        } catch (IOException e) {
            JOptionPane.showMessageDialog(this,
                    "Error saving report: " + e.getMessage());
        }
    }

    private void clearForm() {
        nameField.setText("");
        rollField.setText("");

        for (JTextField field : markFields) {
            field.setText("");
        }

        resultArea.setText("");
        resultLabel.setText("Result will appear here.");

        currentStudent = null;
    }
}
