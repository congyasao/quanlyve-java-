package QuanLyVe;
public class VeThuong extends Ve{
    public VeThuong(String maVe,String tenPhim,double giaVe,String thoiGian, String viTriGhe){
        super(maVe,tenPhim,giaVe,thoiGian,viTriGhe);
    }
    @Override
    public double tinhTien(){
        return getGiaVe();
    }
    @Override
    public String toString(){
        return super.toString() + " | Loai Ve Thuong | Thanh Tien: " + tinhTien();
    }
}