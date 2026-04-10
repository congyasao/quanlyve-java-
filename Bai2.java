import java.util.Scanner;
public class Bai2 {
    public static class MatKhauException extends Exception{
        public MatKhauException(String message){
            super(message);
        }
    }
    public static String kiemTraMatKhau(String matkhau) throws MatKhauException{
        if(matkhau.length()<6){
            throw new MatKhauException("Mat khau phai co it nhat 6 ky tu");
        }else if(!matkhau.matches(".*[0-9].*")){
            throw new MatKhauException("mat khau phai co it nhat 1 so");

        }else if(matkhau.contains(" ")){
            throw new MatKhauException("Mat khau khong duoc co khoang trang");
        }else {
            return "Mat khau hop le";
        }
    }
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Nhap mat khau:");
        try{
            String matkhau=sc.nextLine();
            String ketqua=kiemTraMatKhau(matkhau);
            System.out.println(ketqua);

        }catch(MatKhauException e){
            System.out.println("Loi"+e.getMessage());
        }

    }
    
}
