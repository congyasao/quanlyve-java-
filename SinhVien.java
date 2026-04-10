import java.util.ArrayList;
class SinhVien {
    private String maSV;
    private String ten;
    private int tuoi;
    private String queQuan;
    public SinhVien(String maSV, String ten, int tuoi, String queQuan){
        this.maSV=maSV;
        this.ten=ten;
        this.tuoi=tuoi;
        this.queQuan=queQuan;
    }
    public String getMaSV(){return maSV;}
    public String getTen(){return ten;}
    public int getTuoi(){return tuoi;}
    public String getQueQuan(){return queQuan;}
    public static void main(String[]args){
        ArrayList<SinhVien> ds=new ArrayList<>();
        ds.add(new SinhVien("001","Nguyen Huy Cong",20,"Ha Noi"));
        ds.add(new SinhVien("002","Nguyen Huy Quang",25,"Hai Phong"));
        ds.add(new SinhVien("003","Nguyen Quoc Cong",19,"Ninh Binh"));
        for(SinhVien sv:ds){
            System.out.println(sv.getMaSV()+" - "+sv.getTen()+" - "+sv.getTuoi()+" - "+sv.getQueQuan());
        }
    }
}