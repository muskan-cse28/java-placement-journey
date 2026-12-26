//get bit
/*import java.util.*;
public class bit_manipulation{
    public static void main(String[]args){
        int n =5;
        int pos =3;
        int bitMask = 1<<2;
        if((bitMask & n) ==0){
            System.out.println("bit was zero");
        }
            else{
                System.out.println("bit was one");
            }
        }

    }*/
//set bit
       /*public class bit_manipulation{
            public static void main(String[]args){
                int n = 5;
                int pos = 1;
                int bitMask = 1<<1;
                int result = bitMask | n ;
                System.out.println(result);
            }
        }*/

  //clear bit  
  /* public class bit_manipulation{
    public static void main(String[]args){
        int n = 5;
        int pos = 2;
        int bitMask = 1<<pos;
        int result = (~(bitMask)) | n;
        System.out.println(result);
    }
  }*/

//update bit
import java.util.*;
public class bit_manipulation{
    public static void main(String[]args){
       Scanner sc = new Scanner(System.in);
       int oper = sc.nextInt();
        int n = 5;
        int pos =1;

        if(oper ==1){
            int bitMask = 1<<pos;
            int result = bitMask | n;
            System.out.println(result);
        }
        else{
            int bitMask = 1<<pos;
            int result = n &(~(bitMask));
            System.out.println(result);
        }
       

        


    }
}