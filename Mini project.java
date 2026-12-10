import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.util.*;

public class StudentResult extends JFrame {
    JTextField nameField;
    JTextField[] marksFields = new JTextField[5];
    JTextArea resultArea;

    ArrayList<Double> totals = new ArrayList<>();

    StudentResult() {
        setTitle("Student Result Processing System");
        setSize(500, 600);
        setLayout(new FlowLayout());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        add(new JLabel("Student Name:"));
        nameField = new JTextField(20);
        add(nameField);

        for (int i = 0; i < 5; i++) {
            add(new JLabel("Subject " + (i + 1) + " Marks:"));
            marksFields[i] = new JTextField(20);
            add(marksFields[i]);
        }

        JButton calculateButton = new JButton("Calculate Result");
        add(calculateButton);

        resultArea = new JTextArea(15, 40);
        add(new JScrollPane(resultArea));

        calculateButton.addActionListener(e -> calculateResult());

        setVisible(true);
    }

    void calculateResult() {
        try {
            String name = nameField.getText();

            if (name.trim().isEmpty()) {
                throw new IllegalArgumentException("Enter student name");
            }

            int total = 0;

            for (int i = 0; i < 5; i++) {
                int marks = Integer.parseInt(marksFields[i].getText());

                if (marks < 0 || marks > 100) {
                    throw new IllegalArgumentException("Marks must be between 0 and 100");
                }

                total += marks;
            }

            double percentage = total / 5.0;
            double cgpa = percentage / 10.0;

            String grade;

            if (percentage >= 90)
                grade = "A+";
            else if (percentage >= 80)
                grade = "A";
            else if (percentage >= 70)
                grade = "B";
            else if (percentage >= 60)
                grade = "C";
            else if (percentage >= 40)
                grade = "D";
            else
                grade = "Fail";

            totals.add((double) total);

            ArrayList<Double> sorted = new ArrayList<>(totals);
            sorted.sort(Collections.reverseOrder());

            int rank = sorted.indexOf((double) total) + 1;

            String report = "Student Name: " + name +
                    "\nTotal Marks: " + total + "/500" +
                    "\nPercentage: " + percentage + "%" +
                    "\nGrade: " + grade +
                    "\nCGPA: " + cgpa +
                    "\nRank: " + rank +
                    "\n-----------------------------\n";

            resultArea.setText(report);

            FileWriter writer = new FileWriter("StudentReport.txt", true);
            writer.write(report);
            writer.close();

            JOptionPane.showMessageDialog(this,
                    "Result calculated and saved successfully");

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                    "Please enter valid marks");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    public static void main(String[] args) {
        new StudentResult();
    }
}
