package com.niru.gymconcierge.data.plan

import java.time.DayOfWeek

/**
 * The static training block. This is the v1 data source: the PRD's generator
 * (section 2) is deliberately not wired up yet, so the plan below is the single
 * source of truth for what gets queued each day.
 */
data class Exercise(
    val id: String,            // stable key, also used for logging
    val pictogram: String,     // key into Pictograms.byKey
    val name: String,
    val muscle: String,
    val sets: Int,
    val reps: String,
    val restSeconds: Int,
    val note: String? = null   // e.g. maintenance flag
) {
    /**
     * Tutorial target. A search URL rather than a hardcoded video id: it never
     * rots, and it avoids shipping links to videos nobody has vetted.
     */
    val tutorialUrl: String
        get() = "https://www.youtube.com/results?search_query=" +
            "how+to+" + name.lowercase().replace(" ", "+").replace("-", "+")
}

data class TrainingDay(
    val index: Int,
    val label: String,          // "Push A"
    val split: String,          // "Push"
    val emphasis: String,       // "Vertical"
    val anchor: String,
    val dayOfWeek: DayOfWeek,
    val note: String,
    val exercises: List<Exercise>
) {
    val totalSets: Int get() = exercises.sumOf { it.sets }

    /** Working time estimate: ~40s under load per set, plus prescribed rest. */
    val estimatedMinutes: Int
        get() = exercises.sumOf { it.sets * (40 + it.restSeconds) } / 60
}

object Plan {

    const val BLOCK_NAME = "Upper Hypertrophy - 4 Day Push/Pull"
    const val WEEKLY_TARGET = 4

    val days: List<TrainingDay> = listOf(
        TrainingDay(
            index = 0, label = "Push A", split = "Push", emphasis = "Vertical",
            anchor = "Standing Barbell Overhead Press",
            dayOfWeek = DayOfWeek.MONDAY,
            note = "Strict press, no leg drive. If the low back protests under 4-6 rep loads, " +
                "move to a seated 85-degree pad rather than dropping the lift.",
            exercises = listOf(
                Exercise("d1e1", "ohp", "Standing Barbell Overhead Press", "Front delts / Triceps", 4, "4-6", 180),
                Exercise("d1e2", "inclinedb", "Incline Dumbbell Press", "Upper chest", 3, "8-10", 120),
                Exercise("d1e3", "machpress", "Machine Chest Press", "Mid chest", 3, "10-12", 90),
                Exercise("d1e4", "cablelat", "Single-Arm Cable Lateral Raise", "Side delts", 3, "12-15", 60),
                Exercise("d1e5", "ohtri", "Overhead Cable Triceps Extension", "Triceps, long head", 3, "10-12", 75),
                Exercise("d1e6", "pressdown", "Triceps Pressdown", "Triceps, lateral head", 2, "12-15", 60)
            )
        ),
        TrainingDay(
            index = 1, label = "Pull A", split = "Pull", emphasis = "Vertical",
            anchor = "Weighted Pull-Up",
            dayOfWeek = DayOfWeek.TUESDAY,
            note = "Load with a dip belt. If you cannot hit 5 clean reps loaded, run bodyweight " +
                "to 8-10 first, then add weight.",
            exercises = listOf(
                Exercise("d2e1", "pullup", "Weighted Pull-Up", "Lats / Upper back", 4, "5-8", 180),
                Exercise("d2e2", "csrow", "Chest-Supported Dumbbell Row", "Mid back / Rear delts", 3, "8-10", 120),
                Exercise("d2e3", "pulldown", "Neutral-Grip Lat Pulldown", "Lats", 3, "10-12", 90),
                Exercise("d2e4", "revpec", "Reverse Pec Deck", "Rear delts", 3, "15-20", 60),
                Exercise("d2e5", "inclinecurl", "Incline Dumbbell Curl", "Biceps, long head", 3, "8-12", 75),
                Exercise("d2e6", "hammercurl", "Cable Hammer Curl", "Brachialis", 2, "12-15", 60)
            )
        ),
        TrainingDay(
            index = 2, label = "Push B", split = "Push", emphasis = "Horizontal",
            anchor = "Barbell Bench Press",
            dayOfWeek = DayOfWeek.THURSDAY,
            note = "The leg press is deliberately submaximal. Two sets left well short of failure " +
                "hold lower-body mass at almost no recovery cost.",
            exercises = listOf(
                Exercise("d3e1", "bench", "Barbell Bench Press", "Chest / Triceps", 4, "5-7", 180),
                Exercise("d3e2", "dbpress", "Seated Dumbbell Shoulder Press", "Front delts", 3, "8-10", 120),
                Exercise("d3e3", "fly", "Cable Fly", "Chest, stretch bias", 3, "12-15", 75),
                Exercise("d3e4", "lateral", "Dumbbell Lateral Raise", "Side delts", 4, "12-15", 60),
                Exercise("d3e5", "skull", "Dumbbell Skullcrusher", "Triceps", 3, "8-12", 90),
                Exercise("d3e6", "legpress", "Leg Press", "Quads / Glutes", 2, "10-12", 90, "Maintenance - RPE 6-7")
            )
        ),
        TrainingDay(
            index = 3, label = "Pull B", split = "Pull", emphasis = "Horizontal",
            anchor = "Barbell Row",
            dayOfWeek = DayOfWeek.FRIDAY,
            note = "The barbell row is the only lift here that loads hamstrings and erectors " +
                "isometrically. If it bleeds into recovery, swap to a Seal Row or chest-supported T-bar.",
            exercises = listOf(
                Exercise("d4e1", "row", "Barbell Row", "Mid back / Lats", 4, "6-8", 150),
                Exercise("d4e2", "chinup", "Chin-Up", "Lats / Biceps", 3, "8-10", 120),
                Exercise("d4e3", "cablerow", "Single-Arm Cable Row", "Lats / Mid back", 3, "10-12", 90),
                Exercise("d4e4", "sapulldown", "Straight-Arm Pulldown", "Lats, isolated", 3, "12-15", 60),
                Exercise("d4e5", "cablecurl", "Cable Curl", "Biceps", 3, "10-12", 60),
                Exercise("d4e6", "cablecrunch", "Cable Crunch", "Abs", 3, "12-15", 60),
                Exercise("d4e7", "legcurl", "Seated Leg Curl", "Hamstrings", 2, "12-15", 75, "Maintenance - RPE 6-7")
            )
        )
    )

    const val PROGRESSION =
        "Double progression. Work the bottom of the rep range, add reps weekly until every set " +
        "hits the top, then add load and reset. Anchor lifts: +2.5-5 lb every 2-3 weeks. " +
        "Weeks 1-2 at 3 RIR, weeks 3-4 at 1-2 RIR, week 5 at 0-1 RIR, week 6 deload at half sets."

    fun forDayOfWeek(dow: DayOfWeek): TrainingDay? = days.firstOrNull { it.dayOfWeek == dow }

    fun byIndex(i: Int): TrainingDay = days[i.coerceIn(days.indices)]
}
