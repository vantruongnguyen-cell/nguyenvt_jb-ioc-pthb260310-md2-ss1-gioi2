package BaiTapVeNhaSession1;

import java.util.Scanner;

public class BaiGioi2 {
    static void main() {
        float width, height;
        Scanner sc = new Scanner(System.in);
        System.out.println("width = ");
        width = Float.parseFloat(sc.nextLine());
        System.out.println("height = ");
        height = Float.parseFloat(sc.nextLine());

        float chuvi = (width+height)*2;
        float dientich = width*height;
        System.out.println("Diện tích = "+dientich);
        System.out.println("Chu vi = "+chuvi);
    }
}
