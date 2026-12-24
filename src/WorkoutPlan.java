import java.util.ArrayList;

public class WorkoutPlan {
    String dayName;
    ArrayList<WorkoutEntry> entries;

    public WorkoutPlan(String dayName) {
        this.dayName = dayName;
        this.entries = new ArrayList<>();
    }

    public void addEntry(WorkoutEntry entry) {
        entries.add(entry);
    }

    public String getText() {
        String text = "=== " + dayName + " ===\n";

        if (entries.size() == 0) {
            text += "No exercises added yet.\n";
            return text;
        }

        for (int i = 0; i < entries.size(); i++) {
            text += (i + 1) + ". " + entries.get(i).getText() + "\n";
        }

        return text;
    }

    public String getAnalysisText() {
        if (entries.size() == 0) {
            return dayName + " Analysis\n\nNo exercises added yet.";
        }

        int chestScore = 0;
        int backScore = 0;
        int shouldersScore = 0;
        int bicepsScore = 0;
        int tricepsScore = 0;
        int quadsScore = 0;
        int hamstringsScore = 0;
        int glutesScore = 0;
        int calvesScore = 0;
        int absScore = 0;

        int totalSets = 0;
        double totalVolume = 0;

        for (int i = 0; i < entries.size(); i++) {
            WorkoutEntry entry = entries.get(i);

            totalSets += entry.sets;
            totalVolume += entry.getVolume();

            chestScore += entry.sets * entry.exercise.chest;
            backScore += entry.sets * entry.exercise.back;
            shouldersScore += entry.sets * entry.exercise.shoulders;
            bicepsScore += entry.sets * entry.exercise.biceps;
            tricepsScore += entry.sets * entry.exercise.triceps;
            quadsScore += entry.sets * entry.exercise.quads;
            hamstringsScore += entry.sets * entry.exercise.hamstrings;
            glutesScore += entry.sets * entry.exercise.glutes;
            calvesScore += entry.sets * entry.exercise.calves;
            absScore += entry.sets * entry.exercise.abs;
        }

        String text = "DAY ANALYSIS: " + dayName + "\n";
        text += "====================================\n";
        text += "Exercises: " + entries.size() + "\n";
        text += "Total Sets: " + totalSets + "\n";
        text += "Total Volume: " + String.format("%.1f", totalVolume) + " kg\n\n";

        text += buildMuscleLine("Chest", chestScore);
        text += buildMuscleLine("Back", backScore);
        text += buildMuscleLine("Shoulders", shouldersScore);
        text += buildMuscleLine("Biceps", bicepsScore);
        text += buildMuscleLine("Triceps", tricepsScore);
        text += buildMuscleLine("Quads", quadsScore);
        text += buildMuscleLine("Hamstrings", hamstringsScore);
        text += buildMuscleLine("Glutes", glutesScore);
        text += buildMuscleLine("Calves", calvesScore);
        text += buildMuscleLine("Abs", absScore);

        int max = chestScore;
        String mainFocus = "Chest";

        if (backScore > max) { max = backScore; mainFocus = "Back"; }
        if (shouldersScore > max) { max = shouldersScore; mainFocus = "Shoulders"; }
        if (bicepsScore > max) { max = bicepsScore; mainFocus = "Biceps"; }
        if (tricepsScore > max) { max = tricepsScore; mainFocus = "Triceps"; }
        if (quadsScore > max) { max = quadsScore; mainFocus = "Quads"; }
        if (hamstringsScore > max) { max = hamstringsScore; mainFocus = "Hamstrings"; }
        if (glutesScore > max) { max = glutesScore; mainFocus = "Glutes"; }
        if (calvesScore > max) { max = calvesScore; mainFocus = "Calves"; }
        if (absScore > max) { max = absScore; mainFocus = "Abs"; }

        text += "\nMain Focus: " + mainFocus + "\n";

        return text;
    }

    private String buildMuscleLine(String muscleName, int score) {
        return muscleName + ": " + score + " stimulus points - " + getStimulusLevel(score) + "\n";
    }

    private String getStimulusLevel(int score) {
        if (score == 0) return "None";
        if (score <= 4) return "Very Low";
        if (score <= 8) return "Low";
        if (score <= 14) return "Moderate";
        if (score <= 22) return "High";
        return "Very High";
    }

    @Override
    public String toString() {
        return dayName;
    }
}