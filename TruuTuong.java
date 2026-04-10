import java.util.Scanner;
abstract class Ve{
    private String tenPhim;
    private double giaVe;
    public Ve(String tenPhim, double giaVe){
        this.tenPhim=tenPhim;
        this.giaVe=giaVe;
    }
    public String getTenPhim(){
        return tenPhim;
    }
    public double getGiaVe(){
        return giaVe;
    }
    public abstract double tinhGia();
    public String toString(){
        return "Phim : "+ tenPhim + " | Gia ve: " + giaVe;
    }

}
class VeThuong extends Ve{
    public VeThuong(String tenPhim,double giaVe){
        super(tenPhim,giaVe);
    }
    @Override
    public double tinhGia(){
        return getGiaVe();
    }
    public String toString(){
        return super.toString() + " | Loai Ve Thuong | Thanh Tien: " + tinhGia();
    }
}
class VeVip extends Ve{
    public VeVip(String tenPhim, double giaVe){
        super(tenPhim,giaVe);
    }
    @Override
    public double tinhGia(){
        return getGiaVe()*1.5;
    }
    public String toString(){
        return super.toString() + " | Loai Ve Vip | Thanh Tien: " + tinhGia();
    }
}
public class TruuTuong{
    public static void main(String [] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Nhap ten phim: ");
        String tenPhim=sc.nextLine();
        System.out.print("Nhap gia ve: ");
        double giaVe=sc.nextDouble();
        Ve v1=new VeThuong(tenPhim,giaVe);
        Ve v2=new VeVip(tenPhim,giaVe);
        System.out.println(v1);
        System.out.println(v2);
    }
}