//question.1
/*import java.util.*;
public class questions{
    public static double calculateAverage(int a,int b,int c){
        double average = (a+b+c)/3.0;
        return average;

    }
public static void main(String[]args){
    Scanner sc = new Scanner(System.in);
    int a = sc.nextInt();
    int b = sc.nextInt();
    int c = sc.nextInt();
    double result = calculateAverage(a,b,c);
    System.out.println(result);
}
}*/


//question.2
/*import java.util.*;
public static void oddNumber(int n){
    int sum=0;
    for(int i=1;i<=n;i++){
        if(i%2 !=0){
         sum+=i;
        }
    }
    System.out.println(sum);
}
public static void main(String[]args){
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    oddNumber(n);

}*/

//question.3
/*import java.util.*;
public class questions{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
       double result= greaterNumber(a,b);
       System.out.println(result);
    }
    public static double greaterNumber(int a, int b){
        if(a>b){
            return(a);
        }
    else{
        return(b);

    }
   
}
}*/

//questions.4

/*import java.util.*;
public class questions{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        double radius = sc.nextDouble();
        double result = calculateCircumference(radius);
        System.out.println(result);
    }
public static double calculateCircumference(double radius){
    double circumference = 2 * 3.14 * radius;
    return circumference;
}
}*/


//question.5

/*import java.util.*;
public class questions{
public static void main(String[]args){
    Scanner sc = new Scanner(System.in);
    int age = sc.nextInt();
    boolean result = calculateEligibility(age);
    System.out.println(result);
}
public static boolean calculateEligibility(int age){
  return age>18;
}
}*/

//question.6
/*import java.util.*;
public class questions{
    public static void main(String[]args){
       int positive=0;
       int negative=0;
       int zero=0;
       char choice;
       int num;
       do{
        System.out.println("enter a number");
        Scanner sc = new Scanner(System.in);
         num = sc.nextInt();
        if(num>0){
            positive++;
       }
       else if(num<0){
        negative++;
       }
       else{
        zero++;
       }
    
    System.out.println("do you want to type another number type y or Y");
    choice = sc.next().charAt(0);
    }while(choice == 'y' || choice == 'Y');
    System.out.println("positive number is:"+positive);
    System.out.println("negative number is:"+negative);
    System.out.println("zeros are:"+zero);
}
}*/

//question.7


/*import java.util.*;
public class questions{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        int n = sc.nextInt();
       int  result = calculateNumber(x,n);
        System.out.println(result);
    }
public static int calculateNumber(int x,int n){
    int result=1;
    for(int i=1;i<=n;i++){
     result = result*n;
    }
    return result;
}
}*/

//question.8
/*import java.util.*;
public class questions{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int result = calculate(a,b);
        System.out.println(result);
    }
public static int calculate(int a, int b){
    int gcd=1;
    for(int i=1;i<=b;i++){
        if(a%i==0 && b%i==0){
            gcd=i;
        }
    }
    return gcd;
    
}
}*/

//question.9

import java.util.*;
public class questions{
public static void main(String[]args){
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    int a=0;
    int b=1;
    for(int i=1;i<=n;i++){
        System.out.print(a+" ");
        int c = a+b;
        a=b;
        b=c;
        
    }
}
}