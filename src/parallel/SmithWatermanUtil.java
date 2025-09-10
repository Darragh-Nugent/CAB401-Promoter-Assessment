package parallel;

import jaligner.Cell;
import jaligner.Directions;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

public class SmithWatermanUtil {
//    public static void createScoreTalble(float[] g, float[] v) {
//        ExecutorService executorService = Executors.newFixedThreadPool(4);
//        for (int i = 0; i < g.length; i++) {
//            executorService.submit(SmithWaterManContstructionArrays2(g, v, i));
//        }
//        executorService.shutdown();
//    }

    /**
     * Returns the maximum of 4 float numbers.
     *
     * @param a
     *            float #1
     * @param b
     *            float #2
     * @param c
     *            float #3
     * @param d
     *            float #4
     * @return The maximum of a, b, c and d.
     */
    public static float maximum(float a, float b, float c, float d) {
        if (a > b) {
            if (a > c) {
                return a > d ? a : d;
            } else {
                return c > d ? c : d;
            }
        } else if (b > c) {
            return b > d ? b : d;
        } else {
            return c > d ? c : d;
        }
    }
}






