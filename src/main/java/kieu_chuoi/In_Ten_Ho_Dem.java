package kieu_chuoi;

import java.util.Scanner;

public class In_Ten_Ho_Dem {
    public static void main(String[] args) {
        String fullName;

        Scanner sc = new Scanner(System.in);
        System.out.println("Nhập vào họ tên đầy đủ: ");
        fullName = sc.nextLine();

        fullName = fullName.trim(); //Xoá các dấu cách 2 đầu
        //Lấy ra vị trí xuất hiện đầu tiên của dấu cách
        int first = fullName.indexOf(' ');
        //Lấy ra vị trí xuất hiện cuối cùng của dấu cách
        int last = fullName.lastIndexOf(' ');

        System.out.println("Chào bạn: "+fullName.substring(last+1));
        System.out.println("Họ của bạn: "+fullName.substring(0,first));
        System.out.println("Đệm của bạn: "+fullName.substring(first+1, last));
    }
}
