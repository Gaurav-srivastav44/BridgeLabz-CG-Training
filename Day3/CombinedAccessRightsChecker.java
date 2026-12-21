import java.util.Scanner;

public class CombinedAccessRightsChecker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Permission Code: ");
        int code = sc.nextInt();

        int view = (code & 1) != 0 ? 1 : 0;
        int edit = (code & 2) != 0 ? 1 : 0;
        int delete = (code & 4) != 0 ? 1 : 0;

        System.out.println("Code" + code + "->");
        System.out.println("View: " + (view == 1 ? "Yes" : "No"));
        System.out.println("Edit: " + (edit == 1 ? "Yes" : "No"));
        System.out.println("Delete: " + (delete == 1 ? "Yes" : "No"));
    }
}
