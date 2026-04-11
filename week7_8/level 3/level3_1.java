import java.util.Random;

public class level3_1 {

    public static int sum(int[] heights) {
        int s = 0;
        for (int h : heights) {
            s += h;
        }
        return s;
    }

    public static double mean(int[] heights) {
        return (double) sum(heights) / heights.length;
    }

    public static int shortest(int[] heights) {
        int min = heights[0];
        for (int h : heights) {
            if (h < min) {
                min = h;
            }
        }
        return min;
    }

    public static int tallest(int[] heights) {
        int max = heights[0];
        for (int h : heights) {
            if (h > max) {
                max = h;
            }
        }
        return max;
    }

    public static void main(String[] args) {
        int[] heights = new int[11];
        Random r = new Random();

        for (int i = 0; i < heights.length; i++) {
            heights[i] = r.nextInt(101) + 150;
        }

        for (int h : heights) {
            System.out.print(h + " ");
        }

        System.out.println();
        System.out.println(sum(heights));
        System.out.println(mean(heights));
        System.out.println(shortest(heights));
        System.out.println(tallest(heights));
    }
}