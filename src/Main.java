import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Exercise[] exercises = {
                new Exercise("Bench Press", 3, 0, 1, 0, 2, 0, 0, 0, 0, 0),
                new Exercise("Incline Bench Press", 3, 0, 2, 0, 2, 0, 0, 0, 0, 0),
                new Exercise("Decline Bench Press", 3, 0, 1, 0, 2, 0, 0, 0, 0, 0),
                new Exercise("Dumbbell Bench Press", 3, 0, 1, 0, 2, 0, 0, 0, 0, 0),
                new Exercise("Push Up", 3, 0, 1, 0, 2, 0, 0, 0, 0, 1),
                new Exercise("Chest Fly", 3, 0, 0, 0, 0, 0, 0, 0, 0, 0),
                new Exercise("Cable Fly", 3, 0, 0, 0, 0, 0, 0, 0, 0, 0),
                new Exercise("Incline Dumbbell Press", 3, 0, 2, 0, 2, 0, 0, 0, 0, 0),

                new Exercise("Shoulder Press", 0, 0, 3, 0, 2, 0, 0, 0, 0, 1),
                new Exercise("Dumbbell Shoulder Press", 0, 0, 3, 0, 2, 0, 0, 0, 0, 1),
                new Exercise("Arnold Press", 0, 0, 3, 0, 2, 0, 0, 0, 0, 1),
                new Exercise("Lateral Raise", 0, 0, 3, 0, 0, 0, 0, 0, 0, 0),
                new Exercise("Front Raise", 0, 0, 2, 0, 0, 0, 0, 0, 0, 0),
                new Exercise("Rear Deltoid Fly", 0, 1, 3, 0, 0, 0, 0, 0, 0, 0),
                new Exercise("Face Pull", 0, 2, 2, 0, 0, 0, 0, 0, 0, 0),
                new Exercise("Upright Row", 0, 0, 3, 1, 0, 0, 0, 0, 0, 0),

                new Exercise("Triceps Pushdown", 0, 0, 0, 0, 3, 0, 0, 0, 0, 0),
                new Exercise("Overhead Triceps Extension", 0, 0, 0, 0, 3, 0, 0, 0, 0, 0),
                new Exercise("Skull Crusher", 0, 0, 0, 0, 3, 0, 0, 0, 0, 0),
                new Exercise("Close Grip Bench Press", 2, 0, 1, 0, 3, 0, 0, 0, 0, 0),

                new Exercise("Lat Pulldown", 0, 3, 0, 1, 0, 0, 0, 0, 0, 0),
                new Exercise("Pull Up", 0, 3, 0, 1, 0, 0, 0, 0, 0, 1),
                new Exercise("Chin Up", 0, 2, 0, 3, 0, 0, 0, 0, 0, 1),
                new Exercise("Seated Row", 0, 3, 1, 1, 0, 0, 0, 0, 0, 0),
                new Exercise("Barbell Row", 0, 3, 1, 1, 0, 0, 0, 0, 0, 1),
                new Exercise("Dumbbell Row", 0, 3, 1, 1, 0, 0, 0, 0, 0, 0),
                new Exercise("T-Bar Row", 0, 3, 1, 1, 0, 0, 0, 0, 0, 0),
                new Exercise("Deadlift", 0, 2, 1, 0, 0, 2, 3, 2, 0, 1),
                new Exercise("Romanian Deadlift", 0, 0, 0, 0, 0, 1, 3, 2, 0, 0),
                new Exercise("Shrug", 0, 1, 2, 0, 0, 0, 0, 0, 0, 0),
                new Exercise("Back Extension", 0, 1, 0, 0, 0, 0, 2, 2, 0, 1),

                new Exercise("Bicep Curl", 0, 0, 0, 3, 0, 0, 0, 0, 0, 0),
                new Exercise("Barbell Curl", 0, 0, 0, 3, 0, 0, 0, 0, 0, 0),
                new Exercise("Dumbbell Curl", 0, 0, 0, 3, 0, 0, 0, 0, 0, 0),
                new Exercise("Hammer Curl", 0, 0, 0, 3, 0, 0, 0, 0, 0, 0),
                new Exercise("Preacher Curl", 0, 0, 0, 3, 0, 0, 0, 0, 0, 0),
                new Exercise("Concentration Curl", 0, 0, 0, 3, 0, 0, 0, 0, 0, 0),
                new Exercise("Reverse Curl", 0, 0, 0, 2, 0, 0, 0, 0, 0, 0),

                new Exercise("Squat", 0, 0, 0, 0, 0, 3, 2, 2, 0, 1),
                new Exercise("Leg Press", 0, 0, 0, 0, 0, 3, 1, 2, 0, 0),
                new Exercise("Lunge", 0, 0, 0, 0, 0, 2, 1, 2, 0, 1),
                new Exercise("Bulgarian Split Squat", 0, 0, 0, 0, 0, 3, 1, 2, 0, 1),
                new Exercise("Leg Extension", 0, 0, 0, 0, 0, 3, 0, 0, 0, 0),
                new Exercise("Leg Curl", 0, 0, 0, 0, 0, 0, 3, 0, 0, 0),
                new Exercise("Hip Thrust", 0, 0, 0, 0, 0, 0, 1, 3, 0, 0),
                new Exercise("Glute Bridge", 0, 0, 0, 0, 0, 0, 1, 3, 0, 1),
                new Exercise("Calf Raise", 0, 0, 0, 0, 0, 0, 0, 0, 3, 0),
                new Exercise("Seated Calf Raise", 0, 0, 0, 0, 0, 0, 0, 0, 3, 0),
                new Exercise("Goblet Squat", 0, 0, 0, 0, 0, 2, 1, 1, 0, 1),
                new Exercise("Hack Squat", 0, 0, 0, 0, 0, 3, 1, 1, 0, 0),

                new Exercise("Crunch", 0, 0, 0, 0, 0, 0, 0, 0, 0, 3),
                new Exercise("Sit Up", 0, 0, 0, 0, 0, 0, 0, 0, 0, 3),
                new Exercise("Leg Raise", 0, 0, 0, 0, 0, 0, 0, 0, 0, 3),
                new Exercise("Hanging Leg Raise", 0, 0, 0, 0, 0, 0, 0, 0, 0, 3),
                new Exercise("Plank", 0, 0, 0, 0, 0, 0, 0, 0, 0, 2),
                new Exercise("Russian Twist", 0, 0, 0, 0, 0, 0, 0, 0, 0, 2),
                new Exercise("Cable Crunch", 0, 0, 0, 0, 0, 0, 0, 0, 0, 3),
                new Exercise("Mountain Climbers", 0, 0, 0, 0, 0, 1, 0, 0, 0, 2)
        };

        System.out.print("Enter your workout program name: ");
        String programName = scanner.nextLine();

        WorkoutProgram program = new WorkoutProgram(programName);

        boolean running = true;

        while (running) {
            System.out.println("\n===== MENU =====");
            System.out.println("1 - Add new workout day");
            System.out.println("2 - Add exercise to a workout day");
            System.out.println("3 - View current program");
            System.out.println("4 - Analyze a workout day");
            System.out.println("5 - Save program as text file");
            System.out.println("6 - Exit");
            System.out.print("Choose: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 1) {
                System.out.print("Enter workout day name (example: Push Day): ");
                String dayName = scanner.nextLine();

                WorkoutPlan existingPlan = program.findPlanByName(dayName);

                if (existingPlan != null) {
                    System.out.println("This workout day already exists.");
                } else {
                    WorkoutPlan newPlan = new WorkoutPlan(dayName);
                    program.addPlan(newPlan);
                    System.out.println(dayName + " added successfully.");
                }
            }
            else if (choice == 2) {
                System.out.print("Enter workout day name to add exercise to: ");
                String dayName = scanner.nextLine();

                WorkoutPlan selectedPlan = program.findPlanByName(dayName);

                if (selectedPlan == null) {
                    System.out.println("Workout day not found. Create it first.");
                } else {
                    boolean addingExercises = true;

                    while (addingExercises) {
                        System.out.println("\nChoose an exercise:");
                        for (int i = 0; i < exercises.length; i++) {
                            System.out.println(i + " - " + exercises[i].name);
                        }

                        System.out.print("Enter exercise number: ");
                        int exerciseChoice = scanner.nextInt();

                        if (exerciseChoice < 0 || exerciseChoice >= exercises.length) {
                            System.out.println("Invalid exercise number.");
                            scanner.nextLine();
                            continue;
                        }

                        Exercise selectedExercise = exercises[exerciseChoice];

                        System.out.print("Enter sets: ");
                        int sets = scanner.nextInt();

                        System.out.print("Enter reps: ");
                        int reps = scanner.nextInt();

                        System.out.print("Enter weight (kg): ");
                        double weight = scanner.nextDouble();
                        scanner.nextLine();

                        WorkoutEntry entry = new WorkoutEntry(selectedExercise, sets, reps, weight);
                        selectedPlan.addEntry(entry);

                        System.out.println("Exercise added successfully.");

                        System.out.print("Do you want to add another exercise to this day? (yes/no): ");
                        String answer = scanner.nextLine();

                        if (!answer.equalsIgnoreCase("yes")) {
                            addingExercises = false;
                        }
                    }
                }
            }
            else if (choice == 3) {
                System.out.println(program.getText());
            }
            else if (choice == 4) {
                System.out.print("Enter workout day name to analyze: ");
                String dayName = scanner.nextLine();

                WorkoutPlan selectedPlan = program.findPlanByName(dayName);

                if (selectedPlan == null) {
                    System.out.println("Workout day not found.");
                } else {
                    System.out.println(selectedPlan.getAnalysisText());
                }
            }
            else if (choice == 5) {
                try {
                    program.saveToFile();
                    System.out.println("Program saved successfully.");
                } catch (IOException e) {
                    System.out.println("Error while saving file.");
                }
            }
            else if (choice == 6) {
                running = false;
                System.out.println("Program closed.");
            }
            else {
                System.out.println("Invalid choice.");
            }
        }

        scanner.close();
    }
}