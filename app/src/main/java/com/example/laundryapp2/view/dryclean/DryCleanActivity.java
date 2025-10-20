package com.example.laundryapp2.view.dryclean;

import com.example.laundryapp2.view.base.BaseLaundryActivity;

public class DryCleanActivity extends BaseLaundryActivity {

    @Override
    protected void setupPricesAndInfo() {
        hargaKaos = 8000;
        hargaCelana = 6000;
        hargaJaket = 9000;
        hargaSprei = 65000;
        hargaKarpet = 200000;

        tvInfo.setText("Cuci kering adalah proses pencucian pakaian menggunakan bahan kimia tanpa air.");
    }
}
