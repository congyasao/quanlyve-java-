package QuanLyVe;
public class VeVip extends Ve{
    public VeVip(String maVe,String tenPhim,double giaVe,String thoiGian,String viTriGhe){
        super(maVe,tenPhim,giaVe,thoiGian,viTriGhe);
    }
    @Override
    public double tinhTien(){
        return getGiaVe()*1.5;
    }
    @Override
    public String toString(){
        return super.toString() + " | Loai Ve Vip | Thanh Tien: " + tinhTien();
    }
}