import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.border.*;


public class Main {
    private static FitnessPlanner planner;
    private static JFrame mainFrame;
    private static JPanel cardPanel;
    private static CardLayout cardLayout;
    private static JLabel progressLabel;
    private static int currentStep = 1;

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        SwingUtilities.invokeLater(() -> createAndShowGUI());
    }

    private static void createAndShowGUI() {
        mainFrame = new JFrame("Virtual Fitness Coach and Diet Planner");
        mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        mainFrame.setSize(800, 700);
        mainFrame.setLocationRelativeTo(null);
        mainFrame.getContentPane().setBackground(new Color(236, 240, 241));

        // Create main container with progress bar at top
        JPanel mainContainer = new JPanel(new BorderLayout());
        mainContainer.setBackground(new Color(236, 240, 241));
        
        // Progress panel at top
        JPanel progressPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        progressPanel.setBackground(new Color(236, 240, 241));
        progressLabel = new JLabel("Step 1 of 4: Personal Information");
        progressLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        progressLabel.setForeground(new Color(44, 62, 80));
        progressPanel.add(progressLabel);
        
        // Card panel for main content
        cardPanel = new JPanel();
        cardLayout = new CardLayout();
        cardPanel.setLayout(cardLayout);

        // Add different panels
        cardPanel.add(createUserInfoPanel(), "UserInfo");
        cardPanel.add(createExercisePanel(), "Exercise");
        cardPanel.add(createMealPanel(), "Meal");
        cardPanel.add(createReportPanel(), "Report");

        mainContainer.add(progressPanel, BorderLayout.NORTH);
        mainContainer.add(cardPanel, BorderLayout.CENTER);

        mainFrame.add(mainContainer);
        mainFrame.setVisible(true);
    }

    private static JPanel createUserInfoPanel() {
        JPanel mainPanel = CustomComponents.createFormPanel();

        // Welcome message
        JLabel titleLabel = CustomComponents.createTitle("Welcome to Virtual Fitness Coach!");
        mainPanel.add(titleLabel);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 30)));

        // Create card for personal information
        JPanel infoCard = CustomComponents.createCard("Personal Information");
        
        // Create form fields with modern styling
        final JTextField nameField = CustomComponents.createTextField();
        final JTextField ageField = CustomComponents.createTextField();
        final JTextField weightField = CustomComponents.createTextField();
        final JTextField heightField = CustomComponents.createTextField();
        final JTextField avgCaloriesField = CustomComponents.createTextField();
        final JComboBox<String> genderBox = CustomComponents.createComboBox(new String[]{"Male", "Female"});

        // Add form fields to card
        infoCard.add(CustomComponents.createInputGroup("Name:", nameField));
        infoCard.add(CustomComponents.createInputGroup("Age:", ageField));
        infoCard.add(CustomComponents.createInputGroup("Weight (kg):", weightField));
        infoCard.add(CustomComponents.createInputGroup("Height (cm):", heightField));
        infoCard.add(CustomComponents.createInputGroup("Gender:", genderBox));
        infoCard.add(CustomComponents.createInputGroup("Avg daily calories:", avgCaloriesField));
        infoCard.add(Box.createRigidArea(new Dimension(0, 20)));

        // Create and add the next button
        JButton nextButton = CustomComponents.createButton("Next");
        nextButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        nextButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent event) {
                try {
                    String name = nameField.getText().trim();
                    if (name.isEmpty()) {
                        throw new IllegalArgumentException("Please enter your name");
                    }
                    int age = Integer.parseInt(ageField.getText());
                    double weight = Double.parseDouble(weightField.getText());
                    double height = Double.parseDouble(heightField.getText());
                    String gender = genderBox.getSelectedItem().toString().toLowerCase();

                    User user = new User(name, age, weight, height, gender);
                    // parse optional average daily calories
                    String avgText = avgCaloriesField.getText().trim();
                    if (!avgText.isEmpty()) {
                        double avg = Double.parseDouble(avgText);
                        user.setAverageDailyCalories(avg);
                    }
                    planner = new FitnessPlanner(user);
                    
                    progressLabel.setText("Step 2 of 4: Exercise Planning");
                    currentStep = 2;
                    cardLayout.show(cardPanel, "Exercise");
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(mainFrame, 
                        "Please enter valid numbers for age, weight, height and average calories",
                        "Invalid Input",
                        JOptionPane.ERROR_MESSAGE);
                } catch (IllegalArgumentException ex) {
                    JOptionPane.showMessageDialog(mainFrame, 
                        ex.getMessage(),
                        "Invalid Input",
                        JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        infoCard.add(nextButton);

        // Add card to main panel
        mainPanel.add(infoCard);
        
        return mainPanel;
    }

    private static JPanel createExercisePanel() {
        JPanel mainPanel = CustomComponents.createFormPanel();

        // Title
        JLabel titleLabel = CustomComponents.createTitle("Exercise Planning");
        mainPanel.add(titleLabel);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 30)));

        // Create card for cardio exercise
        JPanel cardioCard = CustomComponents.createCard("Cardio Exercise");
        
        JTextField cardioNameField = CustomComponents.createTextField();
        JTextField cardioDurationField = CustomComponents.createTextField();
        JComboBox<String> intensityBox = CustomComponents.createComboBox(
            new String[]{"Low", "Medium", "High"}
        );

        cardioCard.add(CustomComponents.createInputGroup("Exercise Name:", cardioNameField));
        cardioCard.add(CustomComponents.createInputGroup("Duration (min):", cardioDurationField));
        cardioCard.add(CustomComponents.createInputGroup("Intensity:", intensityBox));

        mainPanel.add(cardioCard);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 20)));

        // Create card for strength exercise
        JPanel strengthCard = CustomComponents.createCard("Strength Exercise");
        
        JTextField strengthNameField = CustomComponents.createTextField();
        JTextField strengthDurationField = CustomComponents.createTextField();
        JTextField setsField = CustomComponents.createTextField();
        JTextField repsField = CustomComponents.createTextField();
        JTextField weightField = CustomComponents.createTextField();

        strengthCard.add(CustomComponents.createInputGroup("Exercise Name:", strengthNameField));
        strengthCard.add(CustomComponents.createInputGroup("Duration (min):", strengthDurationField));
        strengthCard.add(CustomComponents.createInputGroup("Sets:", setsField));
        strengthCard.add(CustomComponents.createInputGroup("Reps:", repsField));
        strengthCard.add(CustomComponents.createInputGroup("Weight (kg):", weightField));

        // Add next button
        JButton nextButton = CustomComponents.createButton("Next");
        nextButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        nextButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent event) {
                try {
                    // Validate cardio exercise
                    String cardioName = cardioNameField.getText().trim();
                    if (cardioName.isEmpty()) {
                        throw new IllegalArgumentException("Please enter cardio exercise name");
                    }
                    
                    // Add cardio exercise
                    CardioExercise cardio = new CardioExercise(
                        cardioName,
                        Integer.parseInt(cardioDurationField.getText()),
                        intensityBox.getSelectedItem().toString().toLowerCase()
                    );
                    planner.addExercise(cardio);

                    // Validate strength exercise
                    String strengthName = strengthNameField.getText().trim();
                    if (strengthName.isEmpty()) {
                        throw new IllegalArgumentException("Please enter strength exercise name");
                    }

                    // Add strength exercise
                    StrengthExercise strength = new StrengthExercise(
                        strengthName,
                        Integer.parseInt(strengthDurationField.getText()),
                        Integer.parseInt(setsField.getText()),
                        Integer.parseInt(repsField.getText()),
                        Double.parseDouble(weightField.getText())
                    );
                    planner.addExercise(strength);

                    progressLabel.setText("Step 3 of 4: Meal Planning");
                    currentStep = 3;
                    cardLayout.show(cardPanel, "Meal");
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(mainFrame, 
                        "Please enter valid numbers for all fields",
                        "Invalid Input",
                        JOptionPane.ERROR_MESSAGE);
                } catch (IllegalArgumentException ex) {
                    JOptionPane.showMessageDialog(mainFrame,
                        ex.getMessage(),
                        "Invalid Input",
                        JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        strengthCard.add(Box.createRigidArea(new Dimension(0, 20)));
        strengthCard.add(nextButton);

        mainPanel.add(strengthCard);
        return mainPanel;
    }

    private static JPanel createMealPanel() {
        JPanel mainPanel = CustomComponents.createFormPanel();

        // Title
        JLabel titleLabel = CustomComponents.createTitle("Meal Planning");
        mainPanel.add(titleLabel);
        mainPanel.add(Box.createRigidArea(new Dimension(0, 30)));

        Meal breakfast = new Meal("Breakfast");
        Meal lunch = new Meal("Lunch");

    // Create meal input cards and wrap them in scroll panes so fields aren't clipped
    JPanel breakfastCard = CustomComponents.createCard("Breakfast");
    breakfastCard.add(createMealInputPanel(breakfast));
    JScrollPane breakfastScroll = CustomComponents.createScrollPane(breakfastCard);
    breakfastScroll.setPreferredSize(new Dimension(740, 260));
    mainPanel.add(breakfastScroll);
        
    mainPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        
    JPanel lunchCard = CustomComponents.createCard("Lunch");
    lunchCard.add(createMealInputPanel(lunch));
    JScrollPane lunchScroll = CustomComponents.createScrollPane(lunchCard);
    lunchScroll.setPreferredSize(new Dimension(740, 260));
    mainPanel.add(lunchScroll);

        // Generate Report button
        JButton nextButton = CustomComponents.createButton("Generate Report");
        nextButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        nextButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent event) {
                planner.addMeal(breakfast);
                planner.addMeal(lunch);
                progressLabel.setText("Step 4 of 4: Fitness Report");
                currentStep = 4;
                updateReportPanel();
                cardLayout.show(cardPanel, "Report");
            }
        });

        mainPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        mainPanel.add(nextButton);

        return mainPanel;
    }

    private static JPanel createMealInputPanel(Meal meal) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(Color.WHITE);

        // Create styled form fields
        JTextField nameField = CustomComponents.createTextField();
        JTextField servingSizeField = CustomComponents.createTextField();
        JTextField servingUnitField = CustomComponents.createTextField();
        JTextField caloriesField = CustomComponents.createTextField();
        JTextField proteinField = CustomComponents.createTextField();
        JTextField carbsField = CustomComponents.createTextField();
        JTextField fatField = CustomComponents.createTextField();

        panel.add(CustomComponents.createInputGroup("Food Name:", nameField));
        panel.add(CustomComponents.createInputGroup("Serving Size:", servingSizeField));
        panel.add(CustomComponents.createInputGroup("Serving Unit:", servingUnitField));
        panel.add(CustomComponents.createInputGroup("Calories:", caloriesField));
        panel.add(CustomComponents.createInputGroup("Protein (g):", proteinField));
        panel.add(CustomComponents.createInputGroup("Carbs (g):", carbsField));
        panel.add(CustomComponents.createInputGroup("Fat (g):", fatField));

        // Add Food Item button
        JButton addButton = CustomComponents.createButton("Add Food Item");
        addButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent event) {
                try {
                    String foodName = nameField.getText().trim();
                    String servingUnit = servingUnitField.getText().trim();
                    
                    if (foodName.isEmpty()) {
                        throw new IllegalArgumentException("Please enter food name");
                    }
                    if (servingUnit.isEmpty()) {
                        throw new IllegalArgumentException("Please enter serving unit");
                    }

                    FoodItem foodItem = new FoodItem(
                        foodName,
                        Double.parseDouble(servingSizeField.getText()),
                        servingUnit,
                        Double.parseDouble(caloriesField.getText()),
                        Double.parseDouble(proteinField.getText()),
                        Double.parseDouble(carbsField.getText()),
                        Double.parseDouble(fatField.getText())
                    );
                    meal.addFoodItem(foodItem);

                    // Clear fields after adding
                    nameField.setText("");
                    servingSizeField.setText("");
                    servingUnitField.setText("");
                    caloriesField.setText("");
                    proteinField.setText("");
                    carbsField.setText("");
                    fatField.setText("");

                    JOptionPane.showMessageDialog(mainFrame, 
                        "Food item added successfully to " + meal.getName() + "!",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(mainFrame, 
                        "Please enter valid numbers for all numeric fields",
                        "Invalid Input",
                        JOptionPane.ERROR_MESSAGE);
                } catch (IllegalArgumentException ex) {
                    JOptionPane.showMessageDialog(mainFrame,
                        ex.getMessage(),
                        "Invalid Input",
                        JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        panel.add(Box.createRigidArea(new Dimension(0, 15)));
        panel.add(addButton);

        return panel;
    }

    private static JPanel createReportPanel() {
        JPanel mainPanel = CustomComponents.createFormPanel();

        // Title will be added in updateReportPanel
        return mainPanel;
    }

    private static void updateReportPanel() {
        JPanel reportPanel = (JPanel) cardPanel.getComponent(3);
        reportPanel.removeAll();

        // Add title
        JLabel titleLabel = CustomComponents.createTitle("Your Fitness Report");
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        reportPanel.add(titleLabel);
        reportPanel.add(Box.createRigidArea(new Dimension(0, 30)));

        // Create report card
        JPanel reportCard = CustomComponents.createCard(null);
        
        // Style the report text
        String reportText = planner.generateFitnessReport();
        JTextArea reportArea = new JTextArea(reportText);
        reportArea.setEditable(false);
        reportArea.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        reportArea.setLineWrap(true);
        reportArea.setWrapStyleWord(true);
        reportArea.setBackground(Color.WHITE);
        reportArea.setBorder(new EmptyBorder(10, 10, 10, 10));
        
        // Add scrolling with styled scrollpane
        JScrollPane scrollPane = CustomComponents.createScrollPane(reportArea);
        scrollPane.setPreferredSize(new Dimension(500, 400));
        reportCard.add(scrollPane);

        // Add the card to the main panel
        reportPanel.add(reportCard);
        
        // Add space before button
        reportPanel.add(Box.createRigidArea(new Dimension(0, 20)));

        // Add styled new plan button
        JButton newPlanButton = CustomComponents.createButton("Create New Plan");
        newPlanButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        newPlanButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent event) {
                progressLabel.setText("Step 1 of 4: Personal Information");
                currentStep = 1;
                cardLayout.first(cardPanel);
                planner = null;
            }
        });
        reportPanel.add(newPlanButton);

        reportPanel.revalidate();
        reportPanel.repaint();
    }


}