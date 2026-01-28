package kieu_chuoi;

public class TachChuoiBangSplit {
    public static void main(String[] args) {
        String name = "Tách   chuỗi bằng     phương thức split()";

        String[] arr = name.split("\s+");
        System.out.println("Các từ tách được: ");
        for(String val : arr){
            System.out.println(val);
        }
    }
}
