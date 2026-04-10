import java.util.Collections;
import java.util.ArrayList;
import java.util.stream.Collectors;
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
public class SapXep{
public static void main(String [] args){
    ArrayList<Ve> ds=new ArrayList<>();
    ds.add(new VeThuong("Avengers",50000));
    ds.add(new VeVip("Avatar",60000));
    ds.add(new VeThuong("Avatar",60000));
    ds.add(new VeVip("Avengers",50000));
    Collections.sort(ds,(v1,v2) -> Double.compare(v1.tinhGia(),v2.tinhGia()));
    for(Ve v: ds){
        System.out.println(v);
    }
    ArrayList<Ve> timKiem=ds.stream()
    .filter(v -> v.getTenPhim().contains("Avatar"))
    .collect(Collectors.toCollection(ArrayList::new));
    System.out.println("\nKet qua tim kiem (Avatar): ");
    for(Ve v: timKiem){
        System.out.println(v);
    }
}
}