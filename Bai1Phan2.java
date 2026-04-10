public class Bai1Phan2 {
    public static int chia(int a,int b){
        if(b==0){
            throw new ArithmeticException("Loi: khong the chia cho 0");
        }
        return a/b;
    }
    public static void main(String[] args){
        int [] danhSachA={10,5,8};
        int [] danhSachB={0,0,4};
        for(int i=0;i<danhSachA.length;i++){
            try{
                System.out.println("Ket qua: "+chia(danhSachA[i],danhSachB[i]));
            }catch(ArithmeticException e){
                System.out.println(e.getMessage());
            }
        }
    }
}
