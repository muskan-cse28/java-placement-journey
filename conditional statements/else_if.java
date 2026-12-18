import java.util.*;
public class else_if{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter number a");
        int a = sc.nextInt();
        System.out.println("enter number b");
        int b = sc.nextInt();
        if (a==b){
            System.out.println("equal");
        }
        else if (a>b){
            System.out.println("a is bigger");
        }
        else{
            System.out.println("a is lesser");
        }
    }
}