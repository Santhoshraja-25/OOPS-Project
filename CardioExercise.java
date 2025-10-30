public class CardioExercise extends Exercise {
    private String intensity;

    public CardioExercise(String name, int durationInMinutes, String intensity) {
        super(name, durationInMinutes);
        this.intensity = intensity;
    }

    @Override
    public void calculateCaloriesBurned(User user) {
        // Basic calorie calculation based on intensity and user's weight
        double multiplier;
        switch(intensity.toLowerCase()) {
            case "high":
                multiplier = 10;
                break;
            case "medium":
                multiplier = 7;
                break;
            default:
                multiplier = 4;
        }
        this.caloriesBurned = (int)(user.getWeight() * multiplier * (durationInMinutes / 30.0));
    }

    public String getIntensity() { return intensity; }
}