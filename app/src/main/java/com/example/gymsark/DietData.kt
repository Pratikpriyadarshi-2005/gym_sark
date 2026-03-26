package com.example.gymsark

data class Meal(val name: String, val items: List<String>)

data class DietPlan(val meals: List<Meal>, val notes: List<String>)

object DietRepo {

    private val commonNotes = listOf("Take a pre-workout meal before workout", "Consume a protein shake daily")

    // --- Vegetarian Diet Plans ---
    private val vegDietPlans = mapOf(
        "Monday" to DietPlan(listOf(
            Meal("Breakfast", listOf("Steamed idli with sambhar")),
            Meal("Lunch", listOf("Quinoa bowl", "Sprouts", "Lentil soup")),
            Meal("Dinner", listOf("Lentil soup", "Paneer stir-fry"))
        ), commonNotes),
        "Tuesday" to DietPlan(listOf(
            Meal("Breakfast", listOf("Scrambled tofu", "Toast")),
            Meal("Lunch", listOf("Chickpea rice bowl", "Cucumber salad")),
            Meal("Dinner", listOf("Methi dal with roti"))
        ), commonNotes),
        "Wednesday" to DietPlan(listOf(
            Meal("Breakfast", listOf("Oats with peanut butter & milk")),
            Meal("Lunch", listOf("Paneer tikka (no oil)", "Dal", "Rice")),
            Meal("Dinner", listOf("Tofu curry", "Spinach"))
        ), commonNotes),
        "Thursday" to DietPlan(listOf(
            Meal("Breakfast", listOf("Moong dal dosa", "Coconut chutney")),
            Meal("Lunch", listOf("Brown rice", "Chana dal", "Veggies")),
            Meal("Dinner", listOf("Dal soup", "Roti", "Salad"))
        ), commonNotes),
        "Friday" to DietPlan(listOf(
            Meal("Breakfast", listOf("Besan cheela", "Mint chutney")),
            Meal("Lunch", listOf("Mixed lentil curry", "Brown rice")),
            Meal("Dinner", listOf("Soya chunks", "Soup"))
        ), commonNotes),
        "Saturday" to DietPlan(listOf(
            Meal("Breakfast", listOf("Steamed oats with milk")),
            Meal("Lunch", listOf("Chickpeas", "Rice", "Curd")),
            Meal("Dinner", listOf("Grilled tofu", "Brown rice"))
        ), commonNotes),
        "Sunday" to DietPlan(listOf(
            Meal("Breakfast", listOf("Moong chilla with mint chutney")),
            Meal("Lunch", listOf("Brown rice", "Rajma", "Salad")),
            Meal("Dinner", listOf("Tofu bhurji", "Steamed broccoli"))
        ), commonNotes)
    )

    // --- Non-Vegetarian Diet Plans ---
    private val nonVegDietPlans = mapOf(
        "Monday" to DietPlan(listOf(
            Meal("Breakfast", listOf("Egg whites omelette", "Toast")),
            Meal("Lunch", listOf("Chicken breast", "Steamed veggies")),
            Meal("Dinner", listOf("Baked chicken", "Spinach soup"))
        ), commonNotes),
        "Tuesday" to DietPlan(listOf(
            Meal("Breakfast", listOf("Protein pancake", "Banana")),
            Meal("Lunch", listOf("Steamed chicken rice bowl")),
            Meal("Dinner", listOf("Grilled chicken", "Veggies"))
        ), commonNotes),
        "Wednesday" to DietPlan(listOf(
            Meal("Breakfast", listOf("Boiled eggs", "Smoothie")),
            Meal("Lunch", listOf("Chicken", "Brown rice")),
            Meal("Dinner", listOf("Fish", "Green salad"))
        ), commonNotes),
        "Thursday" to DietPlan(listOf(
            Meal("Breakfast", listOf("Oats", "Egg whites")),
            Meal("Lunch", listOf("Chicken curry (boiled, no oil)", "Rice")),
            Meal("Dinner", listOf("Boiled egg curry"))
        ), commonNotes),
        "Friday" to DietPlan(listOf(
            Meal("Breakfast", listOf("Protein smoothie")),
            Meal("Lunch", listOf("Chicken breast", "Vegetables")),
            Meal("Dinner", listOf("Fish", "Soup"))
        ), commonNotes),
        "Saturday" to DietPlan(listOf(
            Meal("Breakfast", listOf("Scrambled eggs with spinach")),
            Meal("Lunch", listOf("Brown rice", "Eggs")),
            Meal("Dinner", listOf("Tuna bowl"))
        ), commonNotes),
        "Sunday" to DietPlan(listOf(
            Meal("Breakfast", listOf("Scrambled eggs with spinach")),
            Meal("Lunch", listOf("Grilled chicken", "Quinoa", "Salad")),
            Meal("Dinner", listOf("Fish curry (no oil)", "Rice"))
        ), commonNotes)
    )

    fun getVegDiet(day: String): DietPlan {
        return vegDietPlans[day] ?: DietPlan(emptyList(), emptyList())
    }

    fun getNonVegDiet(day: String): DietPlan {
        return nonVegDietPlans[day] ?: DietPlan(emptyList(), emptyList())
    }
}
