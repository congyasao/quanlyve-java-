import java.util.Scanner;
public class Bai1{
public static void main(String[]args){
    int a,b;
    Scanner sc =new Scanner(System.in);
    System.out.println("Nhap a:");
    a=sc.nextInt();
    System.out.println("Nhap b: ");
    b=sc.nextInt();
    try{
        int c=a/b;
        System.out.println("Ket qua:"+c);
    }catch(ArithmeticException e){
        System.out.println("Loi: khong the chia cho 0");
    }

}
}