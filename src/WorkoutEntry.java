public class WorkoutEntry {
    Exercise exercise;
    int sets;
    int reps;
    double weight;

    public WorkoutEntry(Exercise exercise, int sets, int reps, double weight) {
        this.exercise = exercise;
        this.sets = sets;
        this.reps = reps;
        this.weight = weight;
    }

    public String getText() {
        return exercise.name + " - Sets: " + sets + ", Reps: " + reps + ", Weight: " + weight + " kg";
    }

    public double getVolume() {
        return sets * reps * weight;
    }

    @Override
    public String toString() {
        return getText();
    }
}