package org.example;

import java.util.ArrayList;
import java.util.List;

public class KhachHangService {
    List<KhachHang> dskh = new ArrayList<>();
    public boolean ThemKH(KhachHang kh){
        if(kh == null){
            throw new IllegalArgumentException("Ko de trong");
        }
        if(kh.getMaKH() == null || kh.getMaKH().trim().isEmpty() || kh.getHangThanhVien() == null || kh.getHangThanhVien().trim().isEmpty() || kh.getHoTen() == null || kh.getHoTen().trim().isEmpty()){
            throw new IllegalArgumentException("Ko de trong");
        }
        if(kh.getDiemTichLuy() < 0 || kh.getDiemTichLuy() > 10000){
            throw new IllegalArgumentException("Ko hop le");
        }
        for (KhachHang cux : dskh){
            if(cux.getMaKH().equals(kh.getMaKH())){
                throw new IllegalArgumentException("Ko hop le");
            }
        }
        return true;
    }
}
