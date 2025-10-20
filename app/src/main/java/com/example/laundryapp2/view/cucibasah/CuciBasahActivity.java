package com.example.laundryapp2.view.cucibasah;

import com.example.laundryapp2.view.base.BaseLaundryActivity;

public class CuciBasahActivity extends BaseLaundryActivity {

    @Override
    protected void setupPricesAndInfo() {
        hargaKaos = 5000;
        hargaCelana = 4000;
        hargaJaket = 6000;
        hargaSprei = 20000;
        hargaKarpet = 80000;

        tvInfo.setText("Cuci basah menggunakan air dan deterjen, tanpa pengeringan penuh.");
    }
}
