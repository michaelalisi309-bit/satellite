import java.io.*;
import java.util.*;

public class Satellite {
    public static void main(String[] args) throws Exception {
        Scanner sc = args.length>0 ? new Scanner(new File(args[0])) : new Scanner(System.in);
        int N = sc.nextInt(), M = sc.nextInt();
        int[][] A = new int[N][M], B = new int[N][M];
        readImage(sc, N, M, A); readImage(sc, N, M, B);
        int[] rect = findBounds(A, B, N, M); // {r1,c1,r2,c2} 1-based, or {0,0,0,0} if identical
        printResult(rect);
    }

    // one method to read either the old or the new image into the supplied array
    static void readImage(Scanner sc, int n, int m, int[][] img) {
        for (int i = 0; i < n; ++i)
            for (int j = 0; j < m; ++j) img[i][j] = sc.nextInt();
    }

    // single method to determine x1,x2,y1,y2 (row1,col1,row2,col2) with parameters
    static int[] findBounds(int[][] a, int[][] b, int n, int m) {
        int r1 = n, c1 = m, r2 = -1, c2 = -1;
        for (int i = 0; i < n; ++i)
            for (int j = 0; j < m; ++j)
                if (a[i][j] != b[i][j]) { r1 = Math.min(r1,i); c1 = Math.min(c1,j); r2 = Math.max(r2,i); c2 = Math.max(c2,j); }
        if (r2==-1) return new int[]{0,0,0,0}; // identical
        // convert to 1-based coordinates for output (row col)
        return new int[]{r1+1,c1+1,r2+1,c2+1};
    }

    static void printResult(int[] r) {
        if (r[0]==0 && r[1]==0) System.out.println("0 0 0 0"); else System.out.printf("%d %d %d %d%n", r[0], r[1], r[2], r[3]);
    }
}
