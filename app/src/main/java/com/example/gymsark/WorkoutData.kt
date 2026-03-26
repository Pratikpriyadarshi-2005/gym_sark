package com.example.gymsark

data class Exercise(val name: String, val sets: String)
data class WorkoutDay(val day: String, val muscleGroups: String, val exercises: List<Exercise>)

object WorkoutRepo {
    val workoutPlan = listOf(
        WorkoutDay("Monday", "Chest & Triceps", listOf(
            Exercise("Bench Press", "4 sets of 8-12 reps"),
            Exercise("Incline Dumbbell Press", "3 sets of 10-15 reps"),
            Exercise("Dumbbell Flyes", "3 sets of 12-15 reps"),
            Exercise("Push-ups", "3 sets to failure"),
            Exercise("Tricep Dips", "4 sets of 10-15 reps"),
            Exercise("Skull Crushers", "3 sets of 10-12 reps"),
            Exercise("Tricep Pushdowns", "3 sets of 12-15 reps"),
            Exercise("Overhead Tricep Extension", "3 sets of 12-15 reps")
        )),
        WorkoutDay("Tuesday", "Back & Biceps", listOf(
            Exercise("Pull-ups", "4 sets to failure"),
            Exercise("Bent Over Rows", "4 sets of 8-12 reps"),
            Exercise("Lat Pulldowns", "3 sets of 10-15 reps"),
            Exercise("Seated Cable Rows", "3 sets of 10-15 reps"),
            Exercise("Barbell Curls", "4 sets of 10-12 reps"),
            Exercise("Hammer Curls", "3 sets of 12-15 reps"),
            Exercise("Preacher Curls", "3 sets of 10-12 reps"),
            Exercise("Concentration Curls", "3 sets of 15 reps")
        )),
        WorkoutDay("Wednesday", "Legs & Abs", listOf(
            Exercise("Squats", "4 sets of 8-12 reps"),
            Exercise("Leg Press", "4 sets of 10-15 reps"),
            Exercise("Lunges", "3 sets of 12 reps per leg"),
            Exercise("Leg Curls", "3 sets of 12-15 reps"),
            Exercise("Calf Raises", "5 sets of 15-20 reps"),
            Exercise("Crunches", "4 sets of 20 reps"),
            Exercise("Plank", "4 sets, 60 seconds hold"),
            Exercise("Leg Raises", "4 sets of 15 reps")
        )),
        WorkoutDay("Thursday", "Shoulders & Forearms", listOf(
            Exercise("Overhead Press", "4 sets of 8-12 reps"),
            Exercise("Arnold Press", "3 sets of 10-15 reps"),
            Exercise("Lateral Raises", "4 sets of 12-15 reps"),
            Exercise("Front Raises", "3 sets of 12-15 reps"),
            Exercise("Face Pulls", "4 sets of 15-20 reps"),
            Exercise("Wrist Curls", "4 sets of 15-20 reps"),
            Exercise("Reverse Wrist Curls", "4 sets of 15-20 reps"),
            Exercise("Farmer's Walk", "3 sets, 50 meters")
        )),
        WorkoutDay("Friday", "Full Body Strength", listOf(
            Exercise("Deadlifts", "4 sets of 5-8 reps"),
            Exercise("Squats", "3 sets of 8-12 reps"),
            Exercise("Pull-ups", "3 sets to failure"),
            Exercise("Bench Press", "3 sets of 8-12 reps"),
            Exercise("Overhead Press", "3 sets of 10-12 reps"),
            Exercise("Barbell Rows", "3 sets of 8-12 reps"),
            Exercise("Dips", "3 sets to failure"),
            Exercise("Kettlebell Swings", "3 sets of 20 reps")
        )),
        WorkoutDay("Saturday", "Cardio & Core", listOf(
            Exercise("Running/Jogging", "30 minutes"),
            Exercise("Cycling", "20 minutes"),
            Exercise("Jumping Rope", "15 minutes"),
            Exercise("HIIT Sprints", "10 sets of 100m"),
            Exercise("Crunches", "4 sets of 25 reps"),
            Exercise("Russian Twists", "4 sets of 20 reps"),
            Exercise("Hanging Knee Raises", "4 sets of 15 reps"),
            Exercise("Plank", "4 sets, 90 seconds hold")
        ))
    )
}
