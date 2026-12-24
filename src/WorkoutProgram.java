import java.util.ArrayList;
import java.io.FileWriter;
import java.io.IOException;

public class WorkoutProgram {
    String programName;
    ArrayList<WorkoutPlan> plans;

    public WorkoutProgram(String programName) {
        this.programName = programName;
        this.plans = new ArrayList<>();
    }

    public void addPlan(WorkoutPlan plan) {
        plans.add(plan);
    }

    public WorkoutPlan findPlanByName(String dayName) {
        for (int i = 0; i < plans.size(); i++) {
            if (plans.get(i).dayName.equalsIgnoreCase(dayName)) {
                return plans.get(i);
            }
        }
        return null;
    }

    public String getText() {
        String text = "Workout Program: " + programName + "\n";
        text += "==============================\n\n";

        if (plans.size() == 0) {
            text += "No workout days created yet.\n";
            return text;
        }

        for (int i = 0; i < plans.size(); i++) {
            text += plans.get(i).getText() + "\n";
        }

        return text;
    }

    public void saveToFile() throws IOException {
        String fileName = programName.replace(" ", "_") + ".txt";
        FileWriter writer = new FileWriter(fileName);
        writer.write(getText());
        writer.close();
    }
}