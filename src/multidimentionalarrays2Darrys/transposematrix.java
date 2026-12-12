package multidimentionalarrays2Darrys;

public class transposematrix {
    public static void main(String[] args) {
        // int [][] arr = {{40,50,60},{70,80,90},{10,11,12}};
        // int m = arr.length;
        // int n = arr[0].length;

        // for (int i = 0; i < m; i++) {
        //     for (int j = 0; j <n ; j++) {
        //         System.out.print(arr[i][j]+" ");
        //     }
        //     System.out.println();
        // }

        // System.out.println();
        // // int [][] transpose = arr[j][i];

        // int[][] transpose = new int[n][m];

        // for (int i = 0; i < n; i++) {
        //     for (int j = 0; j <m ; j++) {
        //         transpose[i][j]=arr[j][i];
        //     }
        // }
        // for (int[] is : transpose) {
        //     for (int is2 : is) {
        //         System.out.print(is2+" ");
        //     }
        //     System.out.println();
        // }


        // another efficient method to do this 

         
        int [][] arr = {{10,20,30},{40,50,60},{70,80,90}};
        int m = arr.length;
       

        for (int i = 0; i <m; i++) {
            for (int j = 0; j <=i; j++) {
                int temp = arr[i][j];
                arr[i][j] = arr[j][i];
                arr[j][i]= temp;
            }
        }


        for (int[] is : arr) {
            for (int is2 : is) {
                System.out.print(is2+" ");
            }
            System.out.println();
        }
    }
}
