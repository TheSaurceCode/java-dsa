package multidimentionalarrays2Darrys;

public class rotatematrixby90 {
    public static void main(String[] args) {
        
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
