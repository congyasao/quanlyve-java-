package QuanLyVe;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.Collections;
import java.util.stream.Collectors;
public class RapPhim implements QuanlyVe{
    private ArrayList<Ve> ds=new ArrayList<>();
    @Override
    public void themVe(Ve ve){
        ds.add(ve);
        System.out.println("Da them ve: " +ve.getTenPhim());
    }
    @Override
    public void xoaVe(String maVe){
        Ve veCanXoa=ds.stream()
        .filter(v->v.getMaVe().equals(maVe))
        .findFirst()
        .orElse(null);
        if(veCanXoa==null){
            System.out.println("Khong tim thay phim hay ve can xoa "+maVe);
        }else{
            ds.remove(veCanXoa);
            System.out.println("Da xoa ve: "+veCanXoa.getTenPhim());
        }
    }
    @Override
    public void inDanhSach(){
        if(ds.isEmpty()){
            System.out.println("Chua co ve nao trong danh sach");
            return;
        }else{
            for(int i=0;i<ds.size();i++){
                System.out.println((i+1)+". "+ds.get(i));
            }
        }
    }
    @Override
    public void timKiem(String tenPhim){
        ArrayList<Ve> ketQua=ds.stream()
        .filter(v->v.getTenPhim().equals(tenPhim))
        .collect(Collectors.toCollection(ArrayList::new));
        if(ketQua.isEmpty()){
            System.out.println("Khong tim thay phim"+tenPhim);
        }else{
            for(Ve v: ketQua){
                System.out.println(v);
            }
        }
    }
    @Override
    public void sapXep(){
        Collections.sort(ds,(v1,v2)->Double.compare(v1.tinhTien(),v2.tinhTien()));
        System.out.println("Da xep them gia tang dan: ");
    }


}
