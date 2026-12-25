/*public class string_builder{
    public static void main(String[]args){
        StringBuilder sb = new StringBuilder("hello");
        System.out.println(sb);
        //charAt() function
        System.out.println(sb.charAt(2));
        //set CharAt() function
    sb.setCharAt(0,'M');
    System.out.println(sb);
    //sb.insert() function
    sb.insert(2,'l');
    System.out.println(sb);
    //sb.delete() function
    sb.delete(2,4);
    System.out.println(sb);
    //sb.append() function
    sb.append(" "+"muskan");
    System.out.println(sb);
    //sb.length() functions
    System.out.println(sb.length());
    }
}*/

//reverse string
public class string_builder{
    public static void main(String[]args){
        StringBuilder sb = new StringBuilder("hello");
       for(int i=0;i<sb.length()/2;i++){
        int front=i;
        int back=sb.length()-1-i;

        char frontChar=sb.charAt(front);
        char backChar=sb.charAt(back);

        sb.setCharAt(front,backChar);
        sb.setCharAt(back,frontChar);
        }
    System.out.println(sb);
    }
}