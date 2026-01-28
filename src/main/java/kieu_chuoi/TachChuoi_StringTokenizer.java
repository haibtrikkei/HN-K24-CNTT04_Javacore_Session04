package kieu_chuoi;

import java.util.StringTokenizer;

public class TachChuoi_StringTokenizer {
    public static void main(String[] args) {
        String name = "Tách   chuỗi bằng     phương thức split()";

        StringTokenizer stk = new StringTokenizer(name);

        System.out.println("Các từ tách được :");
        while(stk.hasMoreElements()){
            System.out.println(stk.nextToken());
        }
    }
}
