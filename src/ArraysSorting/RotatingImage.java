package ArraysSorting;

public class RotatingImage {
    public static void main(String[] args) {
        int[][] matrix={
                {1,2,3},
                {4,5,6},
                {7,8,9}
        };
        rotate(matrix);
        for (int[] row : matrix) {
            for (int val : row) {
                System.out.print(val + " ");
            }
            System.out.println();
        }
    }
    public static void rotate(int[][] matrix) {

        int rows=matrix.length;
        int cols=matrix[0].length;
        for(int i=0;i<rows;i++){
            for(int j=i;j<cols;j++){
                int temp=matrix[i][j];
                matrix[i][j]=matrix[j][i];
                matrix[j][i]=temp;
            }
        }
        for(int k=0;k<rows;k++){
            for(int m=0;m<rows/2;m++){
                int temp=matrix[k][m];
                matrix[k][m]=matrix[k][rows-1-m];
                matrix[k][rows-1-m]=temp;
            }
        }
    }
}
