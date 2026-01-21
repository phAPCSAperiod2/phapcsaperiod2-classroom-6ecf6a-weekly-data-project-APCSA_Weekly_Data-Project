/**
 * IshData stores and analyzes the number of comic issues
 * read over a 7-day week. All data is stored privately and
 * deep-copied to preserve encapsulation.
 */
public class WeeklyData {

    // 🔒 Instance Variables
    private int[] issues;   // internal deep copy of 7 days of data

    /**
     * Constructor: accepts an external array and deep-copies it.
     * @param data an array of 7 integers representing issues read each day
     */
    public WeeklyData(int[] data) {
        issues = new int[data.length];
        for (int i = 0; i < data.length; i++) {
            issues[i] = data[i];   // deep copy
        }
    }

    /**
     * Calculates the total number of issues read in the week.
     * @return total issues
     */
    public int getTotal() {
        int total = 0;
        for (int n : issues) {
            total += n;
        }
        return total;
    }

    /**
     * Calculates the average number of issues read per day.
     * @return average as a double
     */
    public double getAverage() {
        return (double) getTotal() / issues.length;
    }

    /**
     * Finds the highest number of issues read in a single day.
     * @return maximum value
     */
    public int getHighest() {
        int max = issues[0];
        for (int n : issues) {
            if (n > max) {
                max = n;
            }
        }
        return max;
    }

    /**
     * Finds the lowest number of issues read in a single day.
     * @return minimum value
     */
    public int getLowest() {
        int min = issues[0];
        for (int n : issues) {
            if (n < min) {
                min = n;
            }
        }
        return min;
    }

    /**
     * Returns a formatted multi-line string of all 7 days of data.
     * @return formatted weekly summary
     */
    public String toString() {
        String result = "Issues Read Each Day:\n";
        for (int i = 0; i < issues.length; i++) {
            result += "Day " + (i + 1) + ": " + issues[i] + " issue(s)\n";
        }
        return result;
    }
}

