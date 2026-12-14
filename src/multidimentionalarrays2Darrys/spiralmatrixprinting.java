package multidimentionalarrays2Darrys;

public class spiralmatrixprinting {
    public static  void print(int[][]arr){
        for (int[] is : arr) {
            for (int is2 : is) {
                System.out.print(is2+" ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        int [][]arr = {{1,2,3,4,5},{6,7,8,9,10},{11,12,13,14,15}};

        print(arr);
        

        int m = arr.length;
        int n = arr[0].length;

        int minr=0, maxr=m-1;
        int minc=0 , maxc=n-1;


        while (minr<=maxr&&minc<=maxc) {
            
            //top -> left to right
            for (int j = minc; j <= maxc; j++) {
                System.out.print(arr[minr][j]+" ");
            }
            minr++;
            if (minr>maxr || minc>maxc) break;



            //right -> top to bottom
            for (int i = minr; i <= maxr; i++) {
                System.out.print(arr[i][maxc]+" ");
            }
            maxc--;
            if (minr>maxr || minc>maxc) break;


            //bottom -> right to left
            for (int j = maxc; j>=minc; j--) {
                System.out.print(arr[maxr][j]+" ");
            }
            maxr--;
            if (minr>maxr || minc>maxc) break;


            //left -> bottom to top
            for (int i =maxr; i >=minr; i--) {
                System.out.print(arr[i][minc]+" ");
            }
            minc++;
            if (minr>maxr || minc>maxc) break;
        }
    }
}
