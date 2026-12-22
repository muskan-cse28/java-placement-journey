/*import java.util.*;
public class array{
    public static void main(String[]args){
        int[] marks = new int[4];
        marks[0]=22;
        marks[1]=23;
        marks[2]=30;
        marks[3]=29;    
        for(int i=0;i<4;i++){
    System.out.println(marks [i]);
    }
}
}*/



/*import java.util.*;
public class array{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int arr[] = new int[size];
        for(int i=0;i<size;i++){
            arr[i]= sc.nextInt();
        }

        for(int i=0;i<size;i++){
            System.out.println(arr[i]);
        }
    }
}*/



/*import java.util.*;
public class array{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        int size=sc.nextInt();
        int number[]= new int[size]; 

        for(int i=0;i<size;i++){
           number[i]=sc.nextInt();

        }
        int x = sc.nextInt();
        for(int i=0;i<size;i++){
            if(i==x){
                System.out.println(i);
            }
        }
    }
}*/


/*import java.util.*;
public class array{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        int size=sc.nextInt();
        String names[]= new String[size];
        for(int i =0;i<size;i++){
            names[i] = sc.next();
        }
   for(int i=0;i<size;i++){
    System.out.println(names[i]);
   }
    }
}*/


/*import java.util.*;
public class array {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        String name[] = new String[size];
        for(int i =0; i<size;i++){
            name[i] = sc.next();
        }
    for(int i =0;i<size;i++){
        System.out.println(name[i]);
    }
    }
}*/

/*import java.util.*;
public class array{
    public static void main(String[]args){
    Scanner sc = new Scanner(System.in);
    int size = sc.nextInt();
    int[] number = new int[size];
    for(int i=0;i<size;i++){
        number[i]=sc.nextInt();

    }
   int max = Integer.MIN_VALUE;
   int min = Integer.MAX_VALUE;
   for(int i=0;i<size;i++){
    if(number[i]<min){
     min = number[i];
    }
   if(number[i]>max){
    max = number[i];
   }  
}
System.out.println("min number is:"+min);
System.out.println("max number is:"+max);
}
}*/

import java.util.*;
public class array{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int []number = new int[size];
        for(int i=0;i<size;i++){
            number[i]=sc.nextInt();
        }
        boolean ascending=true;
        for(int i=0;i<size-1;i++){
            if(number[i] > number[i+1]){
                ascending = false;
                break;
            }
        }
       if (ascending){
        System.out.println("array is sorted");
       }
    else{
        System.out.println("array is not sorted");
    }   
    }   
    }

