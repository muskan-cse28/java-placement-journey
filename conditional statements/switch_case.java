/*import java.util.*;
public class switch_case{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        int button = sc.nextInt();
        switch (button){
            case 1 : System.out.println("hello");
            break;
            case 2: System.out.println("namaste");
            break;
            case 3 : System.out.println("bonjour");
            break;
            default: System.out.println("invalid input");
        }
    }
}*/


import java.util.*;
public class switch_case{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter numner a");
        int a = sc.nextInt();
        System.out.println("enter number b");
        int b = sc.nextInt();
        System.out.println("1.addition");
        System.out.println("2.substraction");
        System.out.println("3.multiplication");
        System.out.println("4.division");
        System.out.println("enter the operation");
        int operation = sc.nextInt();
        switch (operation){
            case 1: System.out.println("addition is:"+(a+b));
            break;
            case 2: System.out.println("substraction is:"+(a-b));
            break;
            case 3:System.out.println("multiplication is:"+(a*b));
            break;
            case 4: System.out.println("division is:"+(a/b));
            break;
        }
        sc.close();
    }
}