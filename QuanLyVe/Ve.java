package QuanLyVe;
public abstract class Ve {
    private String tenPhim;
    private double giaVe;
    private String thoiGian;
    private String viTriGhe;
    private String maVe;
    public Ve(String maVe,String tenPhim,double giaVe,String thoiGian,String viTriGhe){
        this.maVe=maVe;
        this.tenPhim=tenPhim;
        this.giaVe=giaVe;
        this.thoiGian=thoiGian;
        this.viTriGhe=viTriGhe;
    }
    public String getTenPhim(){
        return tenPhim;
    }
    public double getGiaVe(){
        return giaVe;
    }
    public String getThoiGian(){
        return thoiGian;
    }
    public String getViTriGhe(){
        return viTriGhe;
    }
    public String getMaVe(){
        return maVe;
    }
    public abstract double tinhTien();
    public String toString(){
        return "Phim: " + tenPhim + " | Gia ve: " + giaVe + " | Thoi gian: " + thoiGian + " | Vi tri ghe: " + viTriGhe;
    }
}