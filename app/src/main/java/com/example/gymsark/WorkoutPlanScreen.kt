package com.example.gymsark

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.scaleIn
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.gymsark.R

@Composable
fun WorkoutPlanScreen() {
    val workoutDays = WorkoutRepo.workoutPlan
    val allDays = workoutDays.map { it.day } + "Sunday"
    var isVisible by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        isVisible = true
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(bottom = 16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // 1. The header card with a pure "pop" animation
        item {
            AnimatedVisibility(
                visible = isVisible,
                enter = scaleIn(animationSpec = tween(500), initialScale = 0.8f) + fadeIn(tween(500))
            ) {
                HeaderCard()
            }
            Spacer(modifier = Modifier.height(16.dp))
        }

        // 2. The list of expandable day cards
        itemsIndexed(allDays) { index, day ->
            val workout = workoutDays.find { it.day == day }
            Box(modifier = Modifier.padding(horizontal = 16.dp)) {
                 ExpandableWorkoutCard(day = day, workout = workout, index = index)
            }
        }
    }
}

@Composable
fun HeaderCard() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium,
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Box(contentAlignment = Alignment.BottomStart) {
            Image(
                painter = painterResource(id = R.drawable.workout),
                contentDescription = "Workout Plan Header",
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxWidth().height(200.dp)
            )
            Text(
                text = "Workout Plan",
                style = MaterialTheme.typography.headlineLarge,
                color = Color.White,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(16.dp)
            )
        }
    }
}

@Composable
fun ExpandableWorkoutCard(day: String, workout: WorkoutDay?, index: Int) {
    var isExpanded by remember { mutableStateOf(false) }
    var isVisible by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        isVisible = true
    }

    AnimatedVisibility(
        visible = isVisible,
        enter = scaleIn(animationSpec = tween(500, delayMillis = 200 + index * 100), initialScale = 0.8f) + fadeIn(tween(500, delayMillis = 200 + index * 100))
    ) {
        Card(
            modifier = Modifier.fillMaxWidth().clickable { isExpanded = !isExpanded },
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(day, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                if (workout != null) {
                    Text(workout.muscleGroups, style = MaterialTheme.typography.bodyMedium)
                } else {
                    Text("Rest Day", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.primary)
                }

                AnimatedVisibility(visible = isExpanded && workout != null) {
                    workout?.let { WorkoutDetailView(workout = it) }
                }
            }
        }
    }
}

@Composable
fun WorkoutDetailView(workout: WorkoutDay) {
    Column(modifier = Modifier.padding(top = 16.dp)) {
        workout.exercises.forEach { exercise ->
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text(exercise.name, style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.SemiBold)
                Text(exercise.sets, style = MaterialTheme.typography.bodyMedium)
            }
            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}
