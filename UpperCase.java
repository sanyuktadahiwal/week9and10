import java.util.Scanner;
public class UpperCase{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        String uppStrr = str.toUpperCase();	
        System.out.println(uppStrr);
        System.out.println(str);
        if(str.equals(uppStrr)){
            System.out.println("The string is already in uppercase.");
        } else {
            System.out.println("The string has been converted to uppercase.");
        }
    }
}