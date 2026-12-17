package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class KhachHangServiceTest {
    private KhachHangService sv;
    @BeforeEach
    void setUp(){
        sv = new KhachHangService();
    }
    @Test
    public void Test1(){
        KhachHang khachHang = new KhachHang("KH01","NVA",18,1, "Dong");
        assertTrue(sv.ThemKH(khachHang));
    }
    @Test
    public void Test2(){
        KhachHang khachHang = new KhachHang("KH01","NVA",18,9999, "Dong");
        assertTrue(sv.ThemKH(khachHang));
    }
    @Test
    public void Test3(){
        KhachHang khachHang = new KhachHang("KH01","NVA",18,-10, "Dong");
        assertThrows(IllegalArgumentException.class,()->sv.ThemKH(khachHang));
    }
    @Test
    public void Test4(){
        KhachHang khachHang = new KhachHang("KH01","NVA",18,100000, "Dong");
        assertThrows(IllegalArgumentException.class,()->sv.ThemKH(khachHang));
    }
    @Test
    public void Test5(){
        KhachHang khachHang = new KhachHang("KH01","NVA",18,100, "Dong");
        assertTrue(sv.ThemKH(khachHang));
    }
}