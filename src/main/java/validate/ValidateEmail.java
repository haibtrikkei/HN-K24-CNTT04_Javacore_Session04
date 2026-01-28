package validate;

import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ValidateEmail {
    public static void main(String[] args) {
        Pattern p;
        Matcher m;

        p = Pattern.compile("^[a-zA-Z][\\w._$]*[@][a-zA-Z]\\w{3,}[.][a-zA-Z]\\w{1,2}$");
        System.out.println("Nhập vào 1 email để kiểm tra: ");
        Scanner sc = new Scanner(System.in);
        String email = sc.nextLine();

        m = p.matcher(email);
        if(m.find()){
            System.out.println("Email này hợp lệ");
        }else{
            System.out.println("Email này không hợp lệ");
        }
    }
}
