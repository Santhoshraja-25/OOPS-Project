import java.util.ArrayList;
import java.util.List;

public class Meal {
    private String name;
    private List<FoodItem> foodItems;
    private double totalCalories;
    private double totalProtein;
    private double totalCarbs;
    private double totalFat;

    public Meal(String name) {
        this.name = name;
        this.foodItems = new ArrayList<>();
        this.totalCalories = 0;
        this.totalProtein = 0;
        this.totalCarbs = 0;
        this.totalFat = 0;
    }

    public void addFoodItem(FoodItem item) {
        foodItems.add(item);
        updateNutritionTotals();
    }

    private void updateNutritionTotals() {
        totalCalories = 0;
        totalProtein = 0;
        totalCarbs = 0;
        totalFat = 0;

        for (FoodItem item : foodItems) {
            totalCalories += item.getCalories();
            totalProtein += item.getProtein();
            totalCarbs += item.getCarbs();
            totalFat += item.getFat();
        }
    }

    // Getters
    public String getName() { return name; }
    public List<FoodItem> getFoodItems() { return foodItems; }
    public double getTotalCalories() { return totalCalories; }
    public double getTotalProtein() { return totalProtein; }
    public double getTotalCarbs() { return totalCarbs; }
    public double getTotalFat() { return totalFat; }
}