
package dsa.day12;

public class FindHighestAltitude {

    public static int largestAltitude(int[] gain) {

        int change = 0;
        int temp = 0;

        for (int i = 0; i < gain.length; i++) {
            change = gain[i] + change;

            if (change > temp) {
                temp = change;
            }
        }

        return temp;
    }

    public static void main(String[] args) {

        int[] gain = {-4, 3, 2, -1, -5};

        int result = largestAltitude(gain);

        System.out.println("Highest Altitude: " + result);
    }
}
