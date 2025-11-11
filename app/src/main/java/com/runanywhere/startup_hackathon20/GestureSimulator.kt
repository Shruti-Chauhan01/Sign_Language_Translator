package com.runanywhere.startup_hackathon20

import kotlin.random.Random

/**
 * Gesture Simulator for demonstration purposes.
 * In a production app, this would be replaced with real hand tracking using ML Kit or MediaPipe.
 */
object GestureSimulator {

    // Common ASL alphabet letters and words
    private val aslGestures = listOf(
        "Hello",
        "Thank you",
        "Please",
        "Yes",
        "No",
        "Help",
        "Food",
        "Water",
        "Good",
        "Bad",
        "Friend",
        "Love",
        "Family",
        "Happy",
        "Sad",
        "Hungry",
        "Tired",
        "A",
        "B",
        "C",
        "D",
        "E"
    )

    /**
     * Simulates gesture detection by randomly selecting from common ASL gestures.
     * This is for demonstration only.
     *
     * In a real implementation, you would:
     * 1. Process camera frames
     * 2. Detect hand landmarks using ML Kit or MediaPipe
     * 3. Classify hand shapes and movements
     * 4. Return detected gestures
     */
    fun detectGesturesFromFrame(): List<String> {
        // Simulate detection with some randomness
        return if (Random.nextFloat() > 0.3f) {
            // 70% chance of detecting a gesture
            listOf(aslGestures.random())
        } else {
            // 30% chance of no detection
            emptyList()
        }
    }

    /**
     * Get a random gesture for testing purposes
     */
    fun getRandomGesture(): String {
        return aslGestures.random()
    }

    /**
     * Get example description for a gesture
     */
    fun getGestureDescription(gesture: String): String {
        return when (gesture.lowercase()) {
            "hello" -> "Wave your hand with palm facing forward, moving side to side"
            "thank you" -> "Touch your chin with fingertips, then move hand forward and down"
            "please" -> "Place open palm on chest and move in circular motion"
            "yes" -> "Make a fist and nod it up and down like a head nodding"
            "no" -> "Extend index and middle fingers, snap them together repeatedly"
            "help" -> "Place flat hand under raised fist, lift both hands together"
            "food" -> "Bring fingertips to mouth repeatedly"
            "water" -> "Form 'W' with three fingers, tap chin twice"
            "good" -> "Touch chin with flat hand, move forward and down"
            "bad" -> "Touch chin with flat hand, rotate palm down"
            "friend" -> "Hook index fingers together, reverse positions"
            "love" -> "Cross arms over chest with hands in fists"
            "family" -> "Form 'F' with both hands, circle outward from center"
            "happy" -> "Brush chest upward with open palms repeatedly"
            "sad" -> "Move open hands down in front of face"
            "hungry" -> "Form 'C' shape, move down chest once"
            "tired" -> "Bend fingers on chest, let them droop down"
            else -> "Standard hand gesture for: $gesture"
        }
    }

    /**
     * Get all available gestures (for reference or learning mode)
     */
    fun getAllGestures(): List<String> = aslGestures.toList()
}
