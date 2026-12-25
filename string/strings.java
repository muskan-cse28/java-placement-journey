/*import java.util.*;
public class strings{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        String name = sc.next();
        System.out.println(name);
    }
}*/

/*import java.util.*;
public class strings{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        String name = sc.next();
        String surname = sc.next();
        String fullname = name+" "+surname;
        System.out.println(fullname);
        System.out.println(fullname.length());
    }
}*/

/*import java.util.*;
public class strings{
    public static void main(String[]args){
        String name ="muskan";
        String surname="kachwaha";
        String fullname=name+" "+surname;
        System.out.println(fullname.length());

        for(int i=0;i<fullname.length();i++){
            System.out.println(fullname.charAt(i));
        }
    }
}*/

/*public class strings{
    public static void main(String[]args){
        String name1="muskan";
        String name2="khushi";
        if(name1.compareTo(name2)==0){
            System.out.println("both are equal");
        }
    else{
        System.out.println("not equal");
    }
    }
}*/

public class strings{
    public static void main(String[]args){
        String sentence ="my name is muskan";
        String name=sentence.substring(11,sentence.length());
        System.out.println(name);
    }
}