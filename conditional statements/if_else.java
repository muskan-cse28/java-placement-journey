/*import java.util.*;
public class if_else{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter your age");
        int age = sc.nextInt();
        if(age>=18){
            System.out.println("adult");
        }
    else{
        System.out.println("not adult");
    }
}
}*/

import java.util.*;
public class if_else{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a number");
        int a= sc.nextInt();
        if(a%2==0){
            System.out.println("even");
        }
        else{
            System.out.println("odd");
        }
    }
}