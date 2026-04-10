import java.util.Scanner;
import java.util.ArrayList;
public class Nhap{
public static void main(String [] args){
ArrayList<String> ds= new ArrayList<>();
Scanner sc =new Scanner(System.in);
System.out.print("Nhap so luong: ");
int soluong=sc.nextInt(); sc.nextLine();
for(int i=0; i<soluong;i++){
System.out.print("Nhap ten: ");
String ten=sc.nextLine();
ds.add(ten);
}
System.out.println("Danh sach da nhap: ");
for(String s: ds ){
System.out.println(s);
}
}
}
