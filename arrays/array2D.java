/*import java.util.*;
public class array2D{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        int rows = sc.nextInt();
        int cols = sc.nextInt();
        int[][]number = new int[rows][cols];
        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                number[i][j]=sc.nextInt();
            }
        }
       for(int i =0;i<rows;i++){
        for(int j=0;j<cols;j++){
            System.out.print(number[i][j]+" ");
        }
    System.out.println();  
    }    
    
    }
}*/


/*import java.util.*;
public class array2D{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        int rows =sc.nextInt();
        int cols=sc.nextInt();
        int[][]number = new int[rows][cols];
        for(int i =0;i<rows;i++){
            for(int j=0;j<cols;j++){
                number[i][j]=sc.nextInt();
            }
        }
    int x = sc.nextInt();
    for(int i =0;i<rows;i++){
        for(int j=0;j<cols;j++){
            if(number[i][j]==x){
                System.out.print("x found at location("+ i +", "+ j+")");
            }
        }
    }    
    }
}*/


//spiral order matrix
import java.util.*;
public class array2D{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        int rows = sc.nextInt();
        int cols = sc.nextInt();
        int[][]number = new int[rows][cols];
        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                number[i][j]=sc.nextInt();
            }
        }
        int top =0;
        int bottom=rows -1;
        int left =0;
        int right =cols -1;
        while(top<=bottom && left<=right){
        for(int j=left;j<=right;j++){
            System.out.print(number[top][j]);
        }
        top++;
        for(int i=top;i<=bottom;i++){
            System.out.print(number[i][right]);
        }
            right--;
       if(top<=bottom){
        for(int j=right;j<=left;j--){
            System.out.print(number[bottom][j]);
        }
        bottom--;
       }
    if(left<=right){
        for(int i=bottom;i<=top;i--){
            System.out.print(number[left][i]);
        }
    left++;
    }

    }
}
}