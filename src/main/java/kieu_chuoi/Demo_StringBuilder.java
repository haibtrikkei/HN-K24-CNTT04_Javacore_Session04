package kieu_chuoi;

public class Demo_StringBuilder {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder();

        sb.append("Hello students");
        sb.append(" in class HN-K24-CNTT04");

        String data = sb.toString();
        System.out.println(data);

        sb.reverse();
        System.out.println("Dữ liệu đảo ngược: "+sb.toString());
    }
}
