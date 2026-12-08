import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;

import javax.swing.*;

public class CourseApp extends JFrame implements ActionListener {

    JTextField nameField, creditField;

    JRadioButton labButton, theoryButton, projectButton;
    ButtonGroup typeGroup;

    JButton saveButton, loadButton;

    JTextArea outputArea;

    public CourseApp() {

        setTitle("Course Information Form");
        setSize(500, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        // Course Name
        add(new JLabel("Course Name:"));
        nameField = new JTextField(20);
        add(nameField);

        // Course Credit
        add(new JLabel("Course Credit:"));
        creditField = new JTextField(20);
        add(creditField);

        // Course Type
        add(new JLabel("Course Type:"));

        labButton = new JRadioButton("LAB");
        theoryButton = new JRadioButton("THEORY");
        projectButton = new JRadioButton("PROJECT");

        typeGroup = new ButtonGroup();
        typeGroup.add(labButton);
        typeGroup.add(theoryButton);
        typeGroup.add(projectButton);

        add(labButton);
        add(theoryButton);
        add(projectButton);

        theoryButton.setSelected(true);

        // Buttons
        saveButton = new JButton("Save Course");
        loadButton = new JButton("Load Course");

        add(saveButton);
        add(loadButton);

        // Output Area
        outputArea = new JTextArea(10, 35);
        outputArea.setEditable(false);

        add(new JScrollPane(outputArea));

        // Register Listeners
        saveButton.addActionListener(this);
        loadButton.addActionListener(this);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        // SAVE
        if (e.getSource() == saveButton) {

            try {

                String name = nameField.getText();

                if (name.trim().isEmpty()) {
                    JOptionPane.showMessageDialog(this,
                            "Please enter course name!");
                    return;
                }

                float credit =
                        Float.parseFloat(creditField.getText());

                CourseType type;

                if (labButton.isSelected()) {
                    type = CourseType.LAB;
                } else if (theoryButton.isSelected()) {
                    type = CourseType.THEORY;
                } else {
                    type = CourseType.PROJECT;
                }

                Course course = new Course(name);
                course.setCredit(credit);
                course.setType(type);

                ObjectOutputStream out =
                        new ObjectOutputStream(
                                new FileOutputStream("course.ser"));

                out.writeObject(course);
                out.close();

                JOptionPane.showMessageDialog(this,
                        "Course saved successfully!");

            } catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(this,
                        "Enter a valid credit value!");

            } catch (IOException ex) {

                JOptionPane.showMessageDialog(this,
                        "Error saving course: "
                                + ex.getMessage());
            }
        }

        // LOAD
        else if (e.getSource() == loadButton) {

            try {

                ObjectInputStream in =
                        new ObjectInputStream(
                                new FileInputStream("course.ser"));

                Course course = (Course) in.readObject();

                in.close();

                String info =
                        "Course Name: " + course.getName()
                                + "\nCourse Credit: "
                                + course.getCredit()
                                + "\nCourse Type: "
                                + course.getType();

                outputArea.setText(info);

                JOptionPane.showMessageDialog(this,
                        info,
                        "Loaded Course",
                        JOptionPane.INFORMATION_MESSAGE);

                nameField.setText(course.getName());
                creditField.setText(
                        String.valueOf(course.getCredit()));

                if (course.getType() == CourseType.LAB) {
                    labButton.setSelected(true);
                } else if (course.getType()
                        == CourseType.THEORY) {
                    theoryButton.setSelected(true);
                } else {
                    projectButton.setSelected(true);
                }

            } catch (FileNotFoundException ex) {

                JOptionPane.showMessageDialog(this,
                        "No saved course found!");

            } catch (IOException | ClassNotFoundException ex) {

                JOptionPane.showMessageDialog(this,
                        "Error loading course: "
                                + ex.getMessage());
            }
        }
    }

    public static void main(String[] args) {
        new CourseApp();
    }
}