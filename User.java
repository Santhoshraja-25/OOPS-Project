public class User {
    private String name;
    private int age;
    private double weight;
    private double height;
    private String gender;
    private double bmi;
    private double dailyCalorieNeeds;
    private double averageDailyCalories = -1; // optional user-reported average

    public User(String name, int age, double weight, double height, String gender) {
        this.name = name;
        this.age = age;
        this.weight = weight;
        this.height = height;
        this.gender = gender;
        calculateBMI();
        calculateDailyCalorieNeeds();
    }

    private void calculateBMI() {
        // BMI = weight(kg) / (height(m))²
        double heightInMeters = height / 100;
        this.bmi = weight / (heightInMeters * heightInMeters);
    }

    private void calculateDailyCalorieNeeds() {
        // Basic BMR calculation using Harris-Benedict equation
        if (gender.equalsIgnoreCase("male")) {
            dailyCalorieNeeds = 88.362 + (13.397 * weight) + (4.799 * height) - (5.677 * age);
        } else {
            dailyCalorieNeeds = 447.593 + (9.247 * weight) + (3.098 * height) - (4.330 * age);
        }
    }

    // Getters and setters
    public String getName() { return name; }
    public double getBMI() { return bmi; }
    public double getDailyCalorieNeeds() { return dailyCalorieNeeds; }
    public void setAverageDailyCalories(double avg) { this.averageDailyCalories = avg; }
    public double getAverageDailyCalories() { return averageDailyCalories; }
    public double getWeight() { return weight; }
    public double getHeight() { return height; }
    public int getAge() { return age; }
    public String getGender() { return gender; }

    /**
     * Provide simple calorie advice comparing reported intake (if provided)
     * with calculated daily calorie needs. Gives maintenance, and simple
     * +/-500 kcal suggestions for safe weight change guidance.
     */
    public String getCalorieAdvice() {
        StringBuilder sb = new StringBuilder();
        double maintenance = this.dailyCalorieNeeds;
        sb.append(String.format("Maintenance calories (estimate): %.0f kcal/day.\n", maintenance));
        if (averageDailyCalories > 0) {
            sb.append(String.format("Reported average intake: %.0f kcal/day.\n", averageDailyCalories));
            double diff = averageDailyCalories - maintenance;
            if (Math.abs(diff) < 100) {
                sb.append("Your intake is close to maintenance; you are likely to maintain weight.\n");
            } else if (diff > 0) {
                sb.append(String.format("You are eating %.0f kcal/day more than estimated maintenance — this may lead to weight gain over time.\n", diff));
            } else {
                sb.append(String.format("You are eating %.0f kcal/day less than estimated maintenance — this may lead to weight loss over time.\n", Math.abs(diff)));
            }
        }
        sb.append("For gradual weight loss, consider ~500 kcal/day deficit (\u2248 0.5 kg/week).\n");
        sb.append("For gradual weight gain, consider ~500 kcal/day surplus.\n");
        return sb.toString();
    }
}