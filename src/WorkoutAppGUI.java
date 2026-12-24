import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.io.IOException;

public class WorkoutAppGUI extends JFrame {

    private WorkoutProgram program;

    private JTextField programNameField;
    private JComboBox<String> dayComboBox;
    private JComboBox<Exercise> exerciseComboBox;
    private JTextField setsField;
    private JTextField repsField;
    private JTextField weightField;

    private JTextArea outputArea;
    private JTextArea analysisArea;
    private JLabel statusLabel;

    private final String[] weekDays = {
            "Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"
    };

    private Exercise[] exercises = {
            new Exercise("Bench Press", 3, 0, 1, 0, 2, 0, 0, 0, 0, 0),
            new Exercise("Incline Bench Press", 3, 0, 2, 0, 2, 0, 0, 0, 0, 0),
            new Exercise("Decline Bench Press", 3, 0, 1, 0, 2, 0, 0, 0, 0, 0),
            new Exercise("Dumbbell Bench Press", 3, 0, 1, 0, 2, 0, 0, 0, 0, 0),
            new Exercise("Push Up", 3, 0, 1, 0, 2, 0, 0, 0, 0, 1),
            new Exercise("Chest Fly", 3, 0, 0, 0, 0, 0, 0, 0, 0, 0),
            new Exercise("Cable Fly", 3, 0, 0, 0, 0, 0, 0, 0, 0, 0),
            new Exercise("Incline Dumbbell Press", 3, 0, 2, 0, 2, 0, 0, 0, 0, 0),

            new Exercise("Shoulder Press", 0, 0, 3, 0, 2, 0, 0, 0, 0, 1),
            new Exercise("Dumbbell Shoulder Press", 0, 0, 3, 0, 2, 0, 0, 0, 0, 1),
            new Exercise("Arnold Press", 0, 0, 3, 0, 2, 0, 0, 0, 0, 1),
            new Exercise("Lateral Raise", 0, 0, 3, 0, 0, 0, 0, 0, 0, 0),
            new Exercise("Front Raise", 0, 0, 2, 0, 0, 0, 0, 0, 0, 0),
            new Exercise("Rear Deltoid Fly", 0, 1, 3, 0, 0, 0, 0, 0, 0, 0),
            new Exercise("Face Pull", 0, 2, 2, 0, 0, 0, 0, 0, 0, 0),
            new Exercise("Upright Row", 0, 0, 3, 1, 0, 0, 0, 0, 0, 0),

            new Exercise("Triceps Pushdown", 0, 0, 0, 0, 3, 0, 0, 0, 0, 0),
            new Exercise("Overhead Triceps Extension", 0, 0, 0, 0, 3, 0, 0, 0, 0, 0),
            new Exercise("Skull Crusher", 0, 0, 0, 0, 3, 0, 0, 0, 0, 0),
            new Exercise("Close Grip Bench Press", 2, 0, 1, 0, 3, 0, 0, 0, 0, 0),

            new Exercise("Lat Pulldown", 0, 3, 0, 1, 0, 0, 0, 0, 0, 0),
            new Exercise("Pull Up", 0, 3, 0, 1, 0, 0, 0, 0, 0, 1),
            new Exercise("Chin Up", 0, 2, 0, 3, 0, 0, 0, 0, 0, 1),
            new Exercise("Seated Row", 0, 3, 1, 1, 0, 0, 0, 0, 0, 0),
            new Exercise("Barbell Row", 0, 3, 1, 1, 0, 0, 0, 0, 0, 1),
            new Exercise("Dumbbell Row", 0, 3, 1, 1, 0, 0, 0, 0, 0, 0),
            new Exercise("T-Bar Row", 0, 3, 1, 1, 0, 0, 0, 0, 0, 0),
            new Exercise("Deadlift", 0, 2, 1, 0, 0, 2, 3, 2, 0, 1),
            new Exercise("Romanian Deadlift", 0, 0, 0, 0, 0, 1, 3, 2, 0, 0),
            new Exercise("Shrug", 0, 1, 2, 0, 0, 0, 0, 0, 0, 0),
            new Exercise("Back Extension", 0, 1, 0, 0, 0, 0, 2, 2, 0, 1),

            new Exercise("Bicep Curl", 0, 0, 0, 3, 0, 0, 0, 0, 0, 0),
            new Exercise("Barbell Curl", 0, 0, 0, 3, 0, 0, 0, 0, 0, 0),
            new Exercise("Dumbbell Curl", 0, 0, 0, 3, 0, 0, 0, 0, 0, 0),
            new Exercise("Hammer Curl", 0, 0, 0, 3, 0, 0, 0, 0, 0, 0),
            new Exercise("Preacher Curl", 0, 0, 0, 3, 0, 0, 0, 0, 0, 0),
            new Exercise("Concentration Curl", 0, 0, 0, 3, 0, 0, 0, 0, 0, 0),
            new Exercise("Reverse Curl", 0, 0, 0, 2, 0, 0, 0, 0, 0, 0),

            new Exercise("Squat", 0, 0, 0, 0, 0, 3, 2, 2, 0, 1),
            new Exercise("Leg Press", 0, 0, 0, 0, 0, 3, 1, 2, 0, 0),
            new Exercise("Lunge", 0, 0, 0, 0, 0, 2, 1, 2, 0, 1),
            new Exercise("Bulgarian Split Squat", 0, 0, 0, 0, 0, 3, 1, 2, 0, 1),
            new Exercise("Leg Extension", 0, 0, 0, 0, 0, 3, 0, 0, 0, 0),
            new Exercise("Leg Curl", 0, 0, 0, 0, 0, 0, 3, 0, 0, 0),
            new Exercise("Hip Thrust", 0, 0, 0, 0, 0, 0, 1, 3, 0, 0),
            new Exercise("Glute Bridge", 0, 0, 0, 0, 0, 0, 1, 3, 0, 1),
            new Exercise("Calf Raise", 0, 0, 0, 0, 0, 0, 0, 0, 3, 0),
            new Exercise("Seated Calf Raise", 0, 0, 0, 0, 0, 0, 0, 0, 3, 0),
            new Exercise("Goblet Squat", 0, 0, 0, 0, 0, 2, 1, 1, 0, 1),
            new Exercise("Hack Squat", 0, 0, 0, 0, 0, 3, 1, 1, 0, 0),

            new Exercise("Crunch", 0, 0, 0, 0, 0, 0, 0, 0, 0, 3),
            new Exercise("Sit Up", 0, 0, 0, 0, 0, 0, 0, 0, 0, 3),
            new Exercise("Leg Raise", 0, 0, 0, 0, 0, 0, 0, 0, 0, 3),
            new Exercise("Hanging Leg Raise", 0, 0, 0, 0, 0, 0, 0, 0, 0, 3),
            new Exercise("Plank", 0, 0, 0, 0, 0, 0, 0, 0, 0, 2),
            new Exercise("Russian Twist", 0, 0, 0, 0, 0, 0, 0, 0, 0, 2),
            new Exercise("Cable Crunch", 0, 0, 0, 0, 0, 0, 0, 0, 0, 3),
            new Exercise("Mountain Climbers", 0, 0, 0, 0, 0, 1, 0, 0, 0, 2)
    };

    public WorkoutAppGUI() {
        setTitle("Workout Program Builder");
        setSize(1380, 820);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        Color bg = new Color(12, 12, 12);
        Color panel = new Color(20, 20, 20);
        Color panel2 = new Color(30, 30, 30);
        Color border = new Color(55, 55, 55);
        Color text = new Color(245, 245, 245);
        Color subText = new Color(170, 170, 170);
        Color accent = new Color(235, 235, 235);
        Color buttonGray = new Color(45, 45, 45);

        getContentPane().setBackground(bg);
        setLayout(new BorderLayout());

        JPanel root = new JPanel(new BorderLayout(16, 16));
        root.setBackground(bg);
        root.setBorder(new EmptyBorder(16, 16, 16, 16));
        add(root);

        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(panel);
        headerPanel.setBorder(new EmptyBorder(22, 22, 22, 22));

        JLabel titleLabel = new JLabel("WORKOUT BUILDER");
        titleLabel.setForeground(text);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 30));

        JLabel subtitleLabel = new JLabel("Build your weekly split. Track muscle stimulus.");
        subtitleLabel.setForeground(subText);
        subtitleLabel.setFont(new Font("Arial", Font.PLAIN, 14));

        JPanel titleWrap = new JPanel();
        titleWrap.setLayout(new BoxLayout(titleWrap, BoxLayout.Y_AXIS));
        titleWrap.setBackground(panel);
        titleWrap.add(titleLabel);
        titleWrap.add(Box.createVerticalStrut(6));
        titleWrap.add(subtitleLabel);

        JPanel topRight = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        topRight.setBackground(panel);

        JLabel programNameLabel = new JLabel("Program Name:");
        programNameLabel.setForeground(text);
        programNameLabel.setFont(new Font("Arial", Font.BOLD, 15));

        programNameField = createTextField();
        programNameField.setPreferredSize(new Dimension(240, 36));

        JButton createProgramButton = createButton("Create Program", buttonGray, text);

        topRight.add(programNameLabel);
        topRight.add(programNameField);
        topRight.add(createProgramButton);

        headerPanel.add(titleWrap, BorderLayout.WEST);
        headerPanel.add(topRight, BorderLayout.EAST);

        root.add(headerPanel, BorderLayout.NORTH);

        JPanel leftPanel = new JPanel();
        leftPanel.setBackground(bg);
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));
        leftPanel.setPreferredSize(new Dimension(390, 0));

        JPanel dayPanel = createCardPanel("Choose Workout Day", panel, border, text);
        dayPanel.setLayout(new GridLayout(3, 1, 10, 10));

        dayComboBox = new JComboBox<>(weekDays);
        styleComboBox(dayComboBox, panel2, text);

        JButton loadDaysButton = createButton("Load Week Days", buttonGray, text);
        JButton analyzeDayButton = createButton("Analyze Selected Day", buttonGray, text);

        dayPanel.add(dayComboBox);
        dayPanel.add(loadDaysButton);
        dayPanel.add(analyzeDayButton);

        JPanel exercisePanel = createCardPanel("Add Exercise", panel, border, text);
        exercisePanel.setLayout(new GridLayout(8, 1, 10, 10));

        exerciseComboBox = new JComboBox<>(exercises);
        styleComboBox(exerciseComboBox, panel2, text);

        setsField = createTextField();
        repsField = createTextField();
        weightField = createTextField();

        exercisePanel.add(createLabeledField("Exercise", exerciseComboBox, panel, text));
        exercisePanel.add(createLabeledField("Sets", setsField, panel, text));
        exercisePanel.add(createLabeledField("Reps", repsField, panel, text));
        exercisePanel.add(createLabeledField("Weight (kg)", weightField, panel, text));

        JButton addExerciseButton = createButton("Add Exercise", buttonGray, text);
        JButton saveButton = createButton("Save as TXT", buttonGray, text);

        exercisePanel.add(addExerciseButton);
        exercisePanel.add(saveButton);

        statusLabel = new JLabel("Create a program to begin.");
        statusLabel.setForeground(subText);
        statusLabel.setFont(new Font("Arial", Font.PLAIN, 13));

        leftPanel.add(dayPanel);
        leftPanel.add(Box.createVerticalStrut(16));
        leftPanel.add(exercisePanel);
        leftPanel.add(Box.createVerticalStrut(10));
        leftPanel.add(statusLabel);

        root.add(leftPanel, BorderLayout.WEST);

        JPanel rightPanel = new JPanel(new GridLayout(2, 1, 16, 16));
        rightPanel.setBackground(bg);

        JPanel previewPanel = createPreviewPanel("LIVE PROGRAM PREVIEW", panel, text);
        outputArea = createTextArea();
        previewPanel.add(new JScrollPane(outputArea), BorderLayout.CENTER);

        JPanel analysisPanel = createPreviewPanel("DAY MUSCLE ANALYSIS", panel, text);
        analysisArea = createTextArea();
        analysisArea.setText("Select a day and press 'Analyze Selected Day'.");
        analysisPanel.add(new JScrollPane(analysisArea), BorderLayout.CENTER);

        rightPanel.add(previewPanel);
        rightPanel.add(analysisPanel);

        root.add(rightPanel, BorderLayout.CENTER);

        createProgramButton.addActionListener(e -> createProgram());
        loadDaysButton.addActionListener(e -> initializeWeekDays());
        addExerciseButton.addActionListener(e -> addExercise());
        saveButton.addActionListener(e -> saveProgram());
        analyzeDayButton.addActionListener(e -> analyzeSelectedDay());

        setVisible(true);
    }

    private JPanel createCardPanel(String title, Color bgColor, Color borderColor, Color textColor) {
        JPanel outer = new JPanel(new BorderLayout());
        outer.setBackground(bgColor);
        outer.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(borderColor),
                new EmptyBorder(14, 14, 14, 14)
        ));

        JLabel titleLabel = new JLabel(title);
        titleLabel.setForeground(textColor);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));

        JPanel content = new JPanel();
        content.setBackground(bgColor);

        outer.add(titleLabel, BorderLayout.NORTH);
        outer.add(content, BorderLayout.CENTER);

        return outer;
    }

    private JPanel createPreviewPanel(String title, Color bgColor, Color textColor) {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(bgColor);
        panel.setBorder(new EmptyBorder(16, 16, 16, 16));

        JLabel label = new JLabel(title);
        label.setForeground(textColor);
        label.setFont(new Font("Arial", Font.BOLD, 19));

        panel.add(label, BorderLayout.NORTH);
        return panel;
    }

    private JPanel createLabeledField(String labelText, JComponent field, Color bgColor, Color textColor) {
        JPanel panel = new JPanel(new BorderLayout(5, 5));
        panel.setBackground(bgColor);

        JLabel label = new JLabel(labelText);
        label.setForeground(textColor);
        label.setFont(new Font("Arial", Font.BOLD, 13));

        panel.add(label, BorderLayout.NORTH);
        panel.add(field, BorderLayout.CENTER);

        return panel;
    }

    private JTextField createTextField() {
        JTextField field = new JTextField();
        field.setBackground(new Color(34, 34, 34));
        field.setForeground(new Color(245, 245, 245));
        field.setCaretColor(Color.WHITE);
        field.setFont(new Font("Arial", Font.PLAIN, 14));
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(70, 70, 70)),
                new EmptyBorder(9, 10, 9, 10)
        ));
        return field;
    }

    private JTextArea createTextArea() {
        JTextArea area = new JTextArea();
        area.setEditable(false);
        area.setBackground(new Color(14, 14, 14));
        area.setForeground(new Color(245, 245, 245));
        area.setCaretColor(Color.WHITE);
        area.setFont(new Font("Monospaced", Font.PLAIN, 16));
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setBorder(new EmptyBorder(14, 14, 14, 14));
        return area;
    }

    private JButton createButton(String text, Color bgColor, Color fgColor) {
        JButton button = new JButton(text);
        button.setBackground(bgColor);
        button.setForeground(fgColor);
        button.setFocusPainted(false);
        button.setFont(new Font("Arial", Font.BOLD, 13));
        button.setBorder(BorderFactory.createEmptyBorder(11, 12, 11, 12));
        return button;
    }

    private void styleComboBox(JComboBox<?> comboBox, Color bgColor, Color fgColor) {
        comboBox.setBackground(bgColor);
        comboBox.setForeground(fgColor);
        comboBox.setFont(new Font("Arial", Font.PLAIN, 14));
        comboBox.setMaximumRowCount(12);

        comboBox.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index,
                                                          boolean isSelected, boolean cellHasFocus) {
                JLabel label = (JLabel) super.getListCellRendererComponent(
                        list, value, index, isSelected, cellHasFocus
                );

                label.setOpaque(true);
                label.setText(value == null ? "" : value.toString());

                if (isSelected) {
                    label.setBackground(new Color(80, 80, 80));
                    label.setForeground(Color.WHITE);
                } else {
                    label.setBackground(bgColor);
                    label.setForeground(fgColor);
                }

                label.setBorder(new EmptyBorder(6, 10, 6, 10));
                return label;
            }
        });
    }

    private void createProgram() {
        String name = programNameField.getText().trim();

        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a program name.");
            return;
        }

        program = new WorkoutProgram(name);
        initializeWeekDays();
        refreshOutput();
        analysisArea.setText("Select a day and press 'Analyze Selected Day'.");
        statusLabel.setText("Program created: " + name);
    }

    private void initializeWeekDays() {
        if (program == null) {
            JOptionPane.showMessageDialog(this, "Please create a program first.");
            return;
        }

        for (String day : weekDays) {
            if (program.findPlanByName(day) == null) {
                program.addPlan(new WorkoutPlan(day));
            }
        }

        refreshOutput();
        statusLabel.setText("Week days loaded.");
    }

    private void addExercise() {
        if (program == null) {
            JOptionPane.showMessageDialog(this, "Please create a program first.");
            return;
        }

        String selectedDay = (String) dayComboBox.getSelectedItem();
        Exercise selectedExercise = (Exercise) exerciseComboBox.getSelectedItem();

        WorkoutPlan selectedPlan = program.findPlanByName(selectedDay);

        if (selectedPlan == null) {
            JOptionPane.showMessageDialog(this, "Selected day was not found.");
            return;
        }

        try {
            int sets = Integer.parseInt(setsField.getText().trim());
            int reps = Integer.parseInt(repsField.getText().trim());
            double weight = Double.parseDouble(weightField.getText().trim());

            if (sets <= 0 || reps <= 0 || weight < 0) {
                JOptionPane.showMessageDialog(this, "Sets and reps must be above 0. Weight cannot be negative.");
                return;
            }

            WorkoutEntry entry = new WorkoutEntry(selectedExercise, sets, reps, weight);
            selectedPlan.addEntry(entry);

            setsField.setText("");
            repsField.setText("");
            weightField.setText("");

            refreshOutput();
            statusLabel.setText(selectedExercise.name + " added to " + selectedDay + ".");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Sets, reps and weight must be valid numbers.");
        }
    }

    private void analyzeSelectedDay() {
        if (program == null) {
            JOptionPane.showMessageDialog(this, "Please create a program first.");
            return;
        }

        String selectedDay = (String) dayComboBox.getSelectedItem();
        WorkoutPlan selectedPlan = program.findPlanByName(selectedDay);

        if (selectedPlan == null) {
            JOptionPane.showMessageDialog(this, "Selected day was not found.");
            return;
        }

        analysisArea.setText(selectedPlan.getAnalysisText());
        statusLabel.setText("Analysis generated for " + selectedDay + ".");
    }

    private void saveProgram() {
        if (program == null) {
            JOptionPane.showMessageDialog(this, "Please create a program first.");
            return;
        }

        try {
            program.saveToFile();
            statusLabel.setText("Program saved successfully.");
            JOptionPane.showMessageDialog(this, "Program saved successfully as txt file.");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error while saving file.");
        }
    }

    private void refreshOutput() {
        if (program == null) {
            outputArea.setText("No program created yet.");
        } else {
            outputArea.setText(program.getText());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(WorkoutAppGUI::new);
    }
}