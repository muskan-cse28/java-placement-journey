//half pyramid of number
/*public class pattern1{
    public static void main(String[]args){
        for(int i=1;i<=5;i++){
            for(int j=1;j<=i;j++){
                System.out.print(j);
            }
        System.out.println();
        }
    }
}*/

//inverted half pyramid with number
/*public class pattern1{
    public static void main(String[]args){
        for(int i=5;i>=1;i--){
            for(int j=1;j<=i;j++){
                System.out.print(j);
            }
       System.out.println();
        }
    }
}*/

//floyd's triangle
/*public class pattern1{
    public static void main(String[]args){
        int number=1;
        for(int i =1;i<=5;i++){
            for(int j=1;j<=i;j++){
                System.out.print(number+" ");
                number++;
            }
        System.out.println();
        }
    }
}*/


//0 1 triangle
public class pattern1{
    public static void main(String[]args){
        
        for(int i=1;i<=5;i++){
            for(int j=1;j<=i;j++){
                int sum=i+j;
                if(sum%2==0){
                    System.out.print("1");
                }
            else{
                System.out.print("0");
            }
            }
        System.out.println();
        }
    }
}
