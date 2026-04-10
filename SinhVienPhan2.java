import java.util.ArrayList;
import java.util.Scanner;
public class SinhVienPhan2 {
    private String maSV;
    private String ten;
    private int tuoi;
    private String queQuan;
    public SinhVienPhan2(String maSV, String ten, int tuoi, String queQuan){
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
        ArrayList<SinhVienPhan2> ds=new ArrayList<>();
        Scanner sc=new Scanner(System.in);
        System.out.println("Nhap so luong sinh vien:");
        int n=sc.nextInt();
        sc.nextLine();
        for(int i=0;i<n;i++){
            System.out.println("---Sinh vien thu "+(i+1)+"---");

            System.out.println("Nhap ma sinh vien: ");
            String maSV=sc.nextLine();

            System.out.println("Nhap ten Sinh Vien: ");
            String ten=sc.nextLine();

            System.out.println("Nhap tuoi Sinh Vien: ");
            int tuoi=sc.nextInt();
            sc.nextLine();

            System.out.println("Nhap que quan Sinh Vien:");
            String queQuan=sc.nextLine();

            ds.add(new SinhVienPhan2(maSV, ten, tuoi, queQuan));
        }
        for(SinhVienPhan2 sv : ds){
            System.out.println(sv.getMaSV()+" - "+sv.getTen()+" - "+sv.getTuoi()+" - "+sv.getQueQuan());
        }
        }
    }

