import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        double r;
        double pi = 3.14;

        do{
            System.out.print("Nhap ban kinh : ");
            r = sc.nextDouble();
            if(r <= 0 || r >= 1000){
                System.out.println("Khong hop le hay nhap lai !!");
            }
        }while(r <= 0||r >= 1000);
        double Chuvi = 2*pi*r;
        double Dientich = pi * Math.pow(r,2);
        System.out.printf("%.3f %.3f", Chuvi, Dientich);
    }
}