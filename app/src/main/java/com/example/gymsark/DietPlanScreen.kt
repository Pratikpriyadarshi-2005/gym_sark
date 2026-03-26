package com.example.gymsark

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DietPlanScreen() {
    val daysOfWeek = listOf("Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday")

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Diet Plan") },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier.padding(paddingValues),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            itemsIndexed(daysOfWeek) { index, day ->
                ExpandableDayCard(day = day, index = index)
            }
        }
    }
}

@Composable
fun ExpandableDayCard(day: String, index: Int) {
    var isExpanded by remember { mutableStateOf(false) }
    var selectedDiet by remember { mutableStateOf<DietPlan?>(null) }

    var isVisible by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) {
        isVisible = true
    }

    AnimatedVisibility(
        visible = isVisible,
        enter = slideInVertically(animationSpec = tween(500, index * 100)) { it / 2 } + fadeIn(tween(500, index * 100))
    ) {
        Card(
            modifier = Modifier.fillMaxWidth().clickable { isExpanded = !isExpanded },
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(day, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)

                AnimatedVisibility(visible = isExpanded) {
                    Column {
                        Spacer(modifier = Modifier.height(16.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Button(onClick = { selectedDiet = DietRepo.getVegDiet(day) }) {
                                Text("Vegetarian")
                            }
                            Button(onClick = { selectedDiet = DietRepo.getNonVegDiet(day) }) {
                                Text("Non-Vegetarian")
                            }
                        }
                        AnimatedVisibility(visible = selectedDiet != null, enter = fadeIn(), exit = fadeOut()) {
                            selectedDiet?.let { diet ->
                                DietDetailView(diet = diet)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun DietDetailView(diet: DietPlan) {
    Column(modifier = Modifier.padding(top = 16.dp)) {
        diet.meals.forEach { meal ->
            Text(meal.name, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
            Spacer(modifier = Modifier.height(4.dp))
            meal.items.forEach { item ->
                Text("  • $item", style = MaterialTheme.typography.bodyMedium)
            }
            Spacer(modifier = Modifier.height(8.dp))
        }

        // Display the notes at the end of the meal plan
        if (diet.notes.isNotEmpty()) {
            Spacer(modifier = Modifier.height(12.dp))
            Text("Notes:", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
            Spacer(modifier = Modifier.height(4.dp))
            diet.notes.forEach { note ->
                Text("  • $note", style = MaterialTheme.typography.bodyMedium)
            }
        }
    }
}
