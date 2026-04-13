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

        boolean isSubString;
        
        if (charAt(str, startIndex) == charAt(subStr, 0) && charAt(str, endIndex - 1) == charAt(subStr, subStr.length() - 1)) {
            isSubString = true;
            System.out.println("The substring is a valid substring of the original string.");
        } else {
            isSubString = false;
            System.out.println("The substring is not a valid substring of the original string.");
        }
    }
}