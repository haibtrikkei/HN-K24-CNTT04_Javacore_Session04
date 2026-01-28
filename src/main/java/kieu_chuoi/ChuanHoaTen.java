package kieu_chuoi;

import java.util.StringTokenizer;

public class ChuanHoaTen {
    public static void main(String[] args) {
        String fullName = "NGuyễN   ĐỨC cƯờNG";

        //Chuẩn hoá thành: Nguyễn Đức Cường
        //1. Chuyển hết về chữ thường
        fullName = fullName.toLowerCase();

        //2. Tách chuỗi thaành các từ
        StringTokenizer stk = new  StringTokenizer(fullName);

        //3. Duyệt qua các từ tách được để viết hoa chữ cái đầu
        fullName = "";
        while(stk.hasMoreTokens()){
            String word = stk.nextToken();
            String upper = word.toUpperCase();
            word = word.replaceFirst(word.charAt(0)+"",upper.charAt(0)+"");
            fullName += word+" ";
        }
        fullName = fullName.trim();
        System.out.println("Họ tên đã được chuẩn hoá: "+fullName);
    }
}
