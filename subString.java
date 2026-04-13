import java.util.Scanner;
public class subString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the string:");
        String str = sc.nextLine();
        System.out.println("Enter the starting index:");
        int startIndex = sc.nextInt();
        System.out.println("Enter the ending index:");
        int endIndex = sc.nextInt();
        String subStr = str.substring(startIndex, endIndex);
        System.out.println("The substring is: " + subStr);

        boolean isSubString = true;
        
        if (charAt(str)==charAt(subStr)){
            isSubString = true;
        } else {
            isSubString = false;
        }
        if (isSubString) {
            System.out.println("The substring is a part of the original string.");
        } else {
            System.out.println("The substring is not a part of the original string.");
        }
    }
}