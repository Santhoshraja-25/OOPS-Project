import java.util.ArrayList;
import java.util.List;

public class FitnessPlanner {
    private User user;
    private List<Exercise> workoutPlan;
    private List<Meal> mealPlan;

    public FitnessPlanner(User user) {
        this.user = user;
        this.workoutPlan = new ArrayList<>();
        this.mealPlan = new ArrayList<>();
    }

    public void addExercise(Exercise exercise) {
        exercise.calculateCaloriesBurned(user);
        workoutPlan.add(exercise);
    }

    public void addMeal(Meal meal) {
        mealPlan.add(meal);
    }

    public double getTotalCaloriesBurned() {
        double total = 0;
        for (Exercise exercise : workoutPlan) {
            total += exercise.getCaloriesBurned();
        }
        return total;
    }

    public double getTotalCaloriesConsumed() {
        double total = 0;
        for (Meal meal : mealPlan) {
            total += meal.getTotalCalories();
        }
        return total;
    }

    public String generateFitnessReport() {
        StringBuilder report = new StringBuilder();
        report.append("Fitness Report for ").append(user.getName()).append("\n");
        report.append("BMI: ").append(String.format("%.2f", user.getBMI())).append("\n");
        report.append("Daily Calorie Needs: ").append(String.format("%.2f", user.getDailyCalorieNeeds())).append("\n\n");
        // If user provided average daily calories, include it and advice
        if (user.getAverageDailyCalories() > 0) {
            report.append("Reported Average Daily Intake: ")
                  .append(String.format("%.2f", user.getAverageDailyCalories())).append(" kcal\n\n");
            report.append("Calorie Advice:\n");
            report.append(user.getCalorieAdvice()).append("\n");
        } else {
            report.append("Calorie Advice:\n");
            report.append(user.getCalorieAdvice()).append("\n");
        }

        report.append("Workout Plan:\n");
        for (Exercise exercise : workoutPlan) {
            report.append("- ").append(exercise.getName())
                  .append(" (").append(exercise.getDurationInMinutes()).append(" minutes")
                  .append(", ").append(exercise.getCaloriesBurned()).append(" calories)\n");
        }
        report.append("Total Calories Burned: ").append(String.format("%.2f", getTotalCaloriesBurned())).append("\n\n");

        report.append("Meal Plan:\n");
        for (Meal meal : mealPlan) {
            report.append(meal.getName()).append(":\n");
            for (FoodItem item : meal.getFoodItems()) {
                report.append("- ").append(item.getName())
                      .append(" (").append(item.getServingSize())
                      .append(" ").append(item.getServingUnit())
                      .append(", ").append(item.getCalories()).append(" calories)\n");
            }
        }
        report.append("Total Calories Consumed: ").append(String.format("%.2f", getTotalCaloriesConsumed())).append("\n");

        return report.toString();
    }

    // Getters
    public User getUser() { return user; }
    public List<Exercise> getWorkoutPlan() { return workoutPlan; }
    public List<Meal> getMealPlan() { return mealPlan; }
}