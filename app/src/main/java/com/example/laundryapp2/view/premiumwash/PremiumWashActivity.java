package com.example.laundryapp2.view.premiumwash;

import com.example.laundryapp2.view.base.BaseLaundryActivity;

public class PremiumWashActivity extends BaseLaundryActivity {

    @Override
    protected void setupPricesAndInfo() {
        hargaKaos = 10000;
        hargaCelana = 8000;
        hargaJaket = 12000;
        hargaSprei = 70000;
        hargaKarpet = 250000;

        tvInfo.setText("Premium Wash adalah layanan eksklusif dengan bahan berkualitas dan proses khusus.");
    }
}
