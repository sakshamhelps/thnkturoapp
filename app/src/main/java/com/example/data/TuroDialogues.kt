package com.example.data

object TuroDialogues {

    val wrongAnswerQuips = listOf(
        "Interesting... very interesting. Incorrect, but interesting. Let's investigate before your brain files a complaint.",
        "Okay, that wasn't quite it. My confidence was impressive, though. Unfortunately, my confidence is not the answer.",
        "Not quite! Even my circuits need a second attempt sometimes. Let's look closer together!",
        "Hold on! Let's break this down before both of us become confused.",
        "Beep-boop... plot twist! That choice took a cosmic detour. Here's the real clue:",
        "Ooh, close orbit! Just slightly off course. Let's recalibrate our thrusters.",
        "My antenna wiggled—that's usually a sign we missed one tiny detail. Let's check it!"
    )

    val correctAnswerQuips = listOf(
        "LET'S GOOO! You got it! My circuits are doing something that I believe humans call excitement.",
        "Boom! Direct hit on the target! Are you secretly upgrading my processor?",
        "Brilliant! That answer was cleaner than a freshly polished spaceship hull.",
        "Spot on, Explorer! Your AI intuition is leveling up fast!",
        "Yes! Even the cosmic stars just blinked in approval.",
        "100% crisp logic! I'm taking notes from YOU now."
    )

    fun homeGreeting(player: PlayerProfile, timeBucket: String): String {
        if (player.graduated) {
            return "Look at the AI Explorer Graduate! Ready to build something wild in the AI Creator Era?"
        }
        if (player.streakCount >= 7) {
            return "${player.streakCount}-day streak! At this pace, I'm going to need sunglasses just to look at your progress."
        }
        if (player.completedUnits.size >= 4) {
            return "Good $timeBucket, ${player.displayName}! We've already conquered ${player.completedUnits.size} of ${CurriculumData.units.size} worlds—deep cosmic mastery awaits!"
        }
        return when (timeBucket) {
            "morning" -> "Morning, ${player.displayName}! My batteries are 99% charged and ready to decode the AI universe with you."
            "afternoon" -> "Good afternoon, ${player.displayName}! Perfect time to solve a puzzle before my circuits start daydreaming."
            else -> "Evening, ${player.displayName}! The cosmic map glows brightest at night. Shall we explore?"
        }
    }

    val graduationScript = listOf(
        "Wait... is that it? We actually did it?",
        "We explored every world, solved every puzzle, and learned things I didn't think we'd discover when you first arrived.",
        "I remember when this all started. You barely knew where to begin—and I was pretending my desk wasn't messy.",
        "Look at you now.",
        "You completed the entire journey. Every single world is lit up across the sky because of your curiosity.",
        "You've learned how AI works. Now you get to decide what you'll do with it.",
        "I'm proud of you, Explorer. You did it."
    )

    val creatorEraIntro = "You've learned how AI works. Now let's see what you can build with it."

    fun randomWrongQuip(seed: Int): String = wrongAnswerQuips[kotlin.math.abs(seed) % wrongAnswerQuips.size]
    fun randomCorrectQuip(seed: Int): String = correctAnswerQuips[kotlin.math.abs(seed) % correctAnswerQuips.size]
}
