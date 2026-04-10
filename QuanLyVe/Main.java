package QuanLyVe;
import java.util.Scanner;
public class Main {
    public static void main(String [] args){
        Scanner sc=new Scanner(System.in);
        RapPhim rap=new RapPhim();
        User currentUser= null;
        while(currentUser ==null){
            System.out.println("Username: ");
            String u=sc.nextLine();
            System.out.println("Password: ");
            String p=sc.nextLine();
            if(u.equals("admin")&& p.equals("admin123")){
                currentUser=new User(u,p,"ADMIN");
            }else if(u.equals("user")&& p.equals("user123")){
                currentUser=new User(u,p,"USER");
            }else{
                System.out.println("Sai thong tin dang nhap, vui long thu lai!!");
            }
        }
        int luaChon;
        do{
            System.out.println("1.Them ve");
            System.out.println("2.Xoa ve");
            System.out.println("3.In danh sach");
            System.out.println("4.Tim kiem phim");
            System.out.println("0.Thoat");
            System.out.print("Lua chon");
            luaChon=sc.nextInt(); sc.nextLine();
            switch(luaChon){
                case 1:
                System.out.println("Ten Phim: ");
                String tenPhim=sc.nextLine();
                System.out.println("Ma ve: ");
                String maVe=sc.nextLine();
                System.out.println("Gia ve: ");
                double giaVe=sc.nextDouble(); sc.nextLine();
                System.out.println("Thoi gian chieu: ");
                String thoiGian=sc.nextLine();
                System.out.println("Vi tri ghe: ");
                String viTriGhe=sc.nextLine();
                System.out.println("Loai ve (1.Thuong 2.Vip): ");
                int loaiVe=sc.nextInt(); sc.nextLine();
                if(loaiVe==1){
                    rap.themVe(new VeThuong(maVe,tenPhim,giaVe,thoiGian,viTriGhe));
                }else if(loaiVe==2){
                    rap.themVe(new VeVip(maVe,tenPhim,giaVe,thoiGian,viTriGhe));
                }else{
                    System.out.println("Lua chon khong hop le !!");
                }break;
                case 2:
                if(!currentUser.getRole().equals("ADMIN")){
                    System.out.println("Ban khong co quyen xoa !");
                    break;
                }    
                System.out.println("Nhap ma ve muon xoa: ");
                String maXoa=sc.nextLine();
                rap.xoaVe(maXoa);
                break;
                case 3:
                rap.sapXep();
                rap.inDanhSach();
                break;
                case 4:
                System.out.println("Nhap ten phim can tim: ");
                String ten=sc.nextLine();
                rap.timKiem(ten);
                break;
                case 0:
                System.out.println("Tam biet !!");
                break;
                default:
                System.out.println("Lua chon khong hop le!!");

            }
            


        }while (luaChon!=0);

    }
}
