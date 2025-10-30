public class StrengthExercise extends Exercise {
    private int sets;
    private int reps;
    private double weight;

    public StrengthExercise(String name, int durationInMinutes, int sets, int reps, double weight) {
        super(name, durationInMinutes);
        this.sets = sets;
        this.reps = reps;
        this.weight = weight;
    }

    @Override
    public void calculateCaloriesBurned(User user) {
        // Basic calorie calculation for strength training
        this.caloriesBurned = (int)(sets * reps * weight * 0.1);
    }

    public int getSets() { return sets; }
    public int getReps() { return reps; }
    public double getWeight() { return weight; }
}