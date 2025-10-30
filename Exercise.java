public abstract class Exercise {
    protected String name;
    protected int durationInMinutes;
    protected int caloriesBurned;

    public Exercise(String name, int durationInMinutes) {
        this.name = name;
        this.durationInMinutes = durationInMinutes;
    }

    public abstract void calculateCaloriesBurned(User user);

    public String getName() { return name; }
    public int getDurationInMinutes() { return durationInMinutes; }
    public int getCaloriesBurned() { return caloriesBurned; }
}