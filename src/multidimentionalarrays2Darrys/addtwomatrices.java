package multidimentionalarrays2Darrys;

public class addtwomatrices {
    public static void main(String[] args) {
        int[][] a = { { 1, 9, 2 }, { 3, 7, 9 }, { 8, 5, 7 } };
        int[][] b = { { 9, 3, 7 }, { 3, 7, 4 }, { 8, 5, 6 } };

        int m = a.length;
        int n = b[0].length;

        int [][] res = new int[m][n];

        for (int i = 0; i <m; i++) {
            for (int j = 0; j < n; j++) {
                 res[i][j] = a[i][j]+b[i][j];
            }
        }

        for (int[] ele : res) {
            for (int eles: ele) {
                System.out.print(eles+" ");
            }
            System.out.println();
        }
    }
}
