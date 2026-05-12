package Practise;

public class murthalprantha {


        // Function to check if we can cook P paranthas in given time
        static boolean canCook(int[] ranks, int P, long time) {
            int total = 0;

            for (int R : ranks) {
                long timeUsed = 0;
                int j = 1;

                // count paranthas by this cook
                while (true) {
                    timeUsed += (long) R * j;
                    if (timeUsed > time) break;
                    total++;
                    j++;

                    if (total >= P) return true; // early stop
                }
            }
            return false;
        }

        // Main function to find minimum time
        static long minTime(int[] ranks, int P) {
            int maxRank = 0;
            for (int r : ranks) maxRank = Math.max(maxRank, r);

            long low = 0;
            long high = (long) maxRank * P * (P + 1) / 2; // worst case
            long answer = high;

            while (low <= high) {
                long mid = low + (high - low) / 2;

                if (canCook(ranks, P, mid)) {
                    answer = mid;
                    high = mid - 1;   // try smaller time
                } else {
                    low = mid + 1;    // need more time
                }
            }

            return answer;
        }

        // Driver
        public static void main(String[] args) {
            int[] ranks = {1, 2, 3, 4};
            int P = 10;

            System.out.println(minTime(ranks, P)); // expected: 12
        }
    }

