public class Exercise {
    String name;

    int chest;
    int back;
    int shoulders;
    int biceps;
    int triceps;
    int quads;
    int hamstrings;
    int glutes;
    int calves;
    int abs;

    public Exercise(String name, int chest, int back, int shoulders, int biceps, int triceps,
                    int quads, int hamstrings, int glutes, int calves, int abs) {
        this.name = name;
        this.chest = chest;
        this.back = back;
        this.shoulders = shoulders;
        this.biceps = biceps;
        this.triceps = triceps;
        this.quads = quads;
        this.hamstrings = hamstrings;
        this.glutes = glutes;
        this.calves = calves;
        this.abs = abs;
    }

    @Override
    public String toString() {
        return name;
    }
}