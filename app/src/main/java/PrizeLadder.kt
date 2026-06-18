package com.hetanshis.whowantstobeamillionaire

// Holds all the prize amounts and payout logic for the game
object PrizeLadder {

    // Prize money for each question stored as a list.
    // Index 0 = Q1, index 9 = Q10.
    val PRIZES = listOf(
        100,        // Q1
        200,        // Q2
        300,        // Q3
        500,        // Q4
        1_000,      // Q5
        2_000,      // Q6
        4_000,      // Q7
        8_000,      // Q8
        16_000,     // Q9
        1_000_000   // Q10 (final)
    )

    // Old milestone system (not used right now, but kept in case)
    // These are the safe levels at Q5 and Q10.
    private val MILESTONES = setOf(4, 9)

    /**
     * Returns the amount the player should take home based on the last correctly answered question.

     * @param lastCorrectIndex - index of the last correct question (0-based).

     *
     * @param guaranteedOnly - if true, return the milestone value.
     */
    fun earnedByLastCorrect(lastCorrectIndex: Int, guaranteedOnly: Boolean = false): Int {

        // If the player got Q1 wrong, their "last correct" becomes -1, so they earn nothing.
        if (lastCorrectIndex < 0) return 0

        return if (!guaranteedOnly) {
            // Normal mode → simply return the prize of the last correct question
            PRIZES[lastCorrectIndex]

        } else {
            // Milestone mode → walk through the milestones and keep the highest one reached
            var earned = 0
            for (i in MILESTONES) {
                if (i <= lastCorrectIndex) {
                    earned = PRIZES[i]
                }
            }
            earned
        }
    }
}




