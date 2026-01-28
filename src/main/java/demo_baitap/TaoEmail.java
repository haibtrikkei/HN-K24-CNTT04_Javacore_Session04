package demo_baitap;

import java.text.Normalizer;
import java.util.Scanner;
import java.util.StringTokenizer;
import java.util.regex.Pattern;

public class TaoEmail {
    public static void main(String[] args) {
        String fullName;
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhập vào họ tên đầy đủ: ");
        fullName = sc.nextLine();

        //Chuyển có dấu thành không dấu
        // 1. Chuẩn hóa chuỗi về dạng NFD
        String temp = Normalizer.normalize(fullName, Normalizer.Form.NFD);

        // 2. Sử dụng Regex để loại bỏ các ký tự thuộc nhóm Mark (dấu)
        Pattern pattern = Pattern.compile("\\p{InCombiningDiacriticalMarks}+");

        // 3. Thay thế các ký tự dấu bằng chuỗi rỗng và xử lý chữ 'đ' thủ công
        temp =  pattern.matcher(temp).replaceAll("")
                .replace('đ', 'd')
                .replace('Đ', 'D');

        //Chuyển hết về chữ thường
        temp = temp.trim().toLowerCase();
        //Lấy tên để bắt đầu tạo email
        String email = temp.substring(temp.lastIndexOf(" ")+1);
        email += ".";

        //Loại bỏ tên khỏi họ tên
        temp = temp.substring(0, temp.lastIndexOf(" "));

        //Tách chuỗi
        StringTokenizer stk = new StringTokenizer(temp, " ");
        //Duyệt để lấy kí tự đầu của mỗi từ
        while(stk.hasMoreTokens()){
            email += stk.nextToken().charAt(0);
        }
        email += "@gmail.com";
        System.out.println("Chào bạn: "+fullName);
        System.out.println("Email của bạn là: "+email);
    }
}
