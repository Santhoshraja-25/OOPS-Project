public class FoodItem {
    private String name;
    private double servingSize;
    private String servingUnit;
    private double calories;
    private double protein;
    private double carbs;
    private double fat;

    public FoodItem(String name, double servingSize, String servingUnit, 
                   double calories, double protein, double carbs, double fat) {
        this.name = name;
        this.servingSize = servingSize;
        this.servingUnit = servingUnit;
        this.calories = calories;
        this.protein = protein;
        this.carbs = carbs;
        this.fat = fat;
    }

    // Getters
    public String getName() { return name; }
    public double getServingSize() { return servingSize; }
    public String getServingUnit() { return servingUnit; }
    public double getCalories() { return calories; }
    public double getProtein() { return protein; }
    public double getCarbs() { return carbs; }
    public double getFat() { return fat; }
}