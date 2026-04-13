import java.util.Scanner;
public class compareStrings {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        String str1 = sc.nextLine();
        String str2 = sc.nextLine();
        boolean areSame = true;
        if (str1.length() != str2.length()) {
            areSame = false;
        } else {
            for (int i = 0; i < str1.length(); i++) {
                if (str1.charAt(i) != str2.charAt(i)) {
                    areSame = false;
                    break;
                }
            }
        }
        System.out.println("Result using charAt(): " + areSame);
        boolean equalsResult = str1.equals(str2);
        System.out.println("Result using equals(): " + equalsResult);
        if (areSame == equalsResult) {
            System.out.println("Verification Successful: Both methods agree.");
        } else {
            System.out.println("Verification Failed: Results differ.");
        }
    }
}