import java.util.List;

public class BalancingTeams {

    /**
     * Completes the function equalTeamSkill.
     * The function is expected to return an INTEGER.
     * The function accepts following parameters:
     * 1. List<Integer> teamA
     * 2. List<Integer> teamB
     */
    public static int equalTeamSkill(List<Integer> teamA, List<Integer> teamB) {
        long sumA = 0;
        int zerosA = 0;
        for (int skill : teamA) {
            if (skill == 0) {
                zerosA++;
            } else {
                sumA += skill;
            }
        }

        long sumB = 0;
        int zerosB = 0;
        for (int skill : teamB) {
            if (skill == 0) {
                zerosB++;
            } else {
                sumB += skill;
            }
        }

        // The minimum possible skill for a player is 1 (since skill >= 1).
        // The maximum possible skill for a player is 10000 (based on constraints and code logic).
        final int MAX_SKILL = 10000;

        // Calculate the minimum and maximum possible total skill for each team
        long minA = sumA + zerosA;
        long maxA = sumA + (long)zerosA * MAX_SKILL;

        long minB = sumB + zerosB;
        long maxB = sumB + (long)zerosB * MAX_SKILL;

        // Check if the possible ranges of sums overlap.
        // If the max of one is less than the min of the other, no common sum is possible.
        if (maxA < minB || maxB < minA) {
            return -1; // impossible
        }

        // If the minimum possible sums are equal, that's the answer.
        if (minA == minB) {
            return (int) minA;
        }

        // The image logic focuses on which team has the larger minimum sum (minA > minB or minB > minA)
        // and checks if the other team's maximum sum can reach that minimum.
        
        if (minA > minB) {
            // Team A has the larger minimum possible sum.
            // Check if Team B (the one with the smaller minimum) can grow to meet or exceed minA.
            // maxB >= minA is already checked by the initial overlap check (maxB < minA), but is repeated for completeness.
            // If the max sum of the smaller team (B) can meet or exceed the min sum of the larger team (A),
            // the answer is the minimum value in the intersection, which is minA.
            if (maxB >= minA) {
                 return (int) minA;
            }
        } else { // minB > minA
            // Team B has the larger minimum possible sum.
            // Check if Team A (the one with the smaller minimum) can grow to meet or exceed minB.
            // maxA >= minB is already checked by the initial overlap check (maxA < minB), but is repeated for completeness.
            // If the max sum of the smaller team (A) can meet or exceed the min sum of the larger team (B),
            // the answer is the minimum value in the intersection, which is minB.
            if (maxA >= minB) {
                 return (int) minB;
            }
        }

        // This line should ideally not be reached if the initial overlap check is done correctly, 
        // as the minimum possible common sum must be the larger of the two minimums (minA or minB) 
        // if the ranges overlap.
        return -1; 
    }

    // The main method shown in the image is for I/O handling, which is typically separate
    // from the core logic function in coding challenges.
    // The provided solution focuses only on the equalTeamSkill function as per the prompt.
}