package com.example.laundryapp2.view.ironing;

import com.example.laundryapp2.view.base.BaseLaundryActivity;

public class IroningActivity extends BaseLaundryActivity {

    @Override
    protected void setupPricesAndInfo() {
        hargaKaos = 3000;
        hargaCelana = 4000;
        hargaJaket = 5000;
        hargaSprei = 15000;
        hargaKarpet = 70000;

        tvInfo.setText("Setrika pakaian agar tampak rapi dan wangi.");
    }
}
