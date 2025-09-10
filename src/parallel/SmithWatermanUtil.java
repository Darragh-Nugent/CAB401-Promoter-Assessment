package parallel;

import jaligner.Cell;
import jaligner.Directions;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

public class SmithWatermanUtil {
//    public static void createScoreTalble(float[] g, float[] v)
//    {
//        ExecutorService executorService = Executors.newFixedThreadPool(4);
//        for (int i = 0; i < g.length; i++) {
//            executorService.submit(SmithWaterManContstructionArrays2(g, v, i));
//        }
//        executorService.shutdown();
}


class SmithWaterManContstructionScoreTable implements Runnable {
    float[] best_scores;
    float [] g;
    float[][] matrix;
    char[] a1, a2;
    byte[] pointers;
    short[] sizesOfVerticalGaps, sizesOfHorizontalGaps;
    float o, e;
    int i;
    int k;

    public SmithWaterManContstructionScoreTable(float[] best_scores, float[] g, float[][] matrix, char[] a1,
                                                char[] a2, byte[] pointers, short[] sizesOfVerticalGaps,
                                                short[] sizesOfHorizontalGaps, float o, float e, int i, int k) {
        this.best_scores = best_scores;
        this.g = g;
        this.matrix = matrix;
        this.a1 = a1;
        this.a2 = a2;
        this.pointers = pointers;
        this.sizesOfVerticalGaps = sizesOfVerticalGaps;
        this.sizesOfHorizontalGaps = sizesOfHorizontalGaps;
        this.o = o;
        this.e = e;
        this.i = i;
        this.k = k;
    }


    public void run()
    {
        float similarityScore, f, g1, g2, h1, h2;
        float vDiagonal;
        float bestScore = Float.NEGATIVE_INFINITY;
        float h = Float.NEGATIVE_INFINITY;


        Cell cell = new Cell();

        int m = a1.length + 1;
        int n = a2.length + 1;
        vDiagonal = best_scores[0];

        for (int j = 1, l = k + 1; j < n; j++, l++) {
            similarityScore = matrix[a1[i - 1]][a2[j - 1]];

            // Fill the matrices
            f = vDiagonal + similarityScore;

            g1 = g[j] - e;
            g2 = best_scores[j] - o;
            if (g1 > g2) {
                g[j] = g1;
                sizesOfVerticalGaps[l] = (short) (sizesOfVerticalGaps[l - n] + 1);
            } else {
                g[j] = g2;
            }

            h1 = h - e;
            h2 = best_scores[j - 1] - o;
            if (h1 > h2) {
                h = h1;
                sizesOfHorizontalGaps[l] = (short) (sizesOfHorizontalGaps[l - 1] + 1);
            } else {
                h = h2;
            }

            vDiagonal = best_scores[j];
            best_scores[j] = maximum(f, g[j], h, 0);

            // Determine the traceback direction
            if (best_scores[j] == 0) {
                pointers[l] = Directions.STOP;
            } else if (best_scores[j] == f) {
                pointers[l] = Directions.DIAGONAL;
            } else if (best_scores[j] == g[j]) {
                pointers[l] = Directions.UP;
            } else {
                pointers[l] = Directions.LEFT;
            }

            // Set the traceback start at the current cell i, j and score
            if (best_scores[j] > cell.getScore()) {
                cell.set(i, j, best_scores[j]);
            }
        }
    }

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
    private static float maximum(float a, float b, float c, float d) {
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



