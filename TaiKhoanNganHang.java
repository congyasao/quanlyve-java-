public class TaiKhoanNganHang {
        private String soTaiKhoan;
        private double soDu;
        public String getSoTaiKhoan(){
            return soTaiKhoan;
        }
        public double getSoDu( ){
            return soDu;
        }
        public void setSoTaiKhoan(String soTaiKhoan ){
            if(soTaiKhoan.trim().isEmpty()){
                System.out.println("So tai khoan khong duoc de trong");
            }else if(soTaiKhoan.length()!=10){
                System.out.println("So tai khoan phai co 10 chu so");
            }else{
                
                this.soTaiKhoan = soTaiKhoan;
            }
        }
        public void setSoDu(double soDu){
            if(soDu>=0){
                this.soDu = soDu;
            }else{
                System.out.println("So du phai lon hon hoac bang 0");
            }
        }
    public static void main(String[]args){
        TaiKhoanNganHang gh=new TaiKhoanNganHang();
        gh.setSoTaiKhoan("  ");
        gh.setSoTaiKhoan("123");
        gh.setSoTaiKhoan("1233455678");
        gh.setSoDu(-100);
        gh.setSoDu(40000);
        System.out.println("So tai khoan: "+gh.getSoTaiKhoan());
        System.out.println("So du: "+gh.getSoDu());

    }
}
