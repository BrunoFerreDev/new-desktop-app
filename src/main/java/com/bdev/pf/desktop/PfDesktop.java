package com.bdev.pf.desktop;

import com.bdev.pf.desktop.vista.FrmNewProductos;
import com.bdev.pf.desktop.vista.FrmProductos;
import com.bdev.pf.desktop.vista.Login;
import com.bdev.pf.desktop.vista.Sistema;


public class PfDesktop {

    public static void main(String[] args) {
        System.out.println("Hello World!");
        Sistema sis = new Sistema();
        sis.setVisible(true);
    }
}
