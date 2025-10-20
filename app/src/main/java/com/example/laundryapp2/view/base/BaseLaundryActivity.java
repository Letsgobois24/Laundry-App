package com.example.laundryapp2.view.base;

import android.app.Activity;
import android.graphics.Color;
import android.location.Address;
import android.location.Geocoder;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.example.laundryapp2.R;
import com.example.laundryapp2.utils.FunctionHelper;
import com.example.laundryapp2.viewmodel.AddDataViewModel;

import java.io.IOException;
import java.util.List;
import java.util.Locale;

import im.delight.android.location.SimpleLocation;

public abstract class BaseLaundryActivity extends AppCompatActivity {

    public static final String DATA_TITLE = "TITLE"; // Key untuk intent

    // Harga per jenis barang
    protected int hargaKaos, hargaCelana, hargaJaket, hargaSprei, hargaKarpet;

    // Jumlah per barang
    protected int countKaos, countCelana, countJaket, countSprei, countKarpet;

    // Total keseluruhan
    protected int totalItems, totalPrice;

    // Lokasi & judul
    protected String strTitle, strCurrentLocation, strCurrentLatLong;
    protected double strCurrentLatitude, strCurrentLongitude;

    protected SimpleLocation simpleLocation; // Ambil lokasi GPS
    protected AddDataViewModel addDataViewModel; // Untuk simpan data

    // Komponen UI
    protected Button btnCheckout;
    protected ImageView imageAdd1, imageAdd2, imageAdd3, imageAdd4, imageAdd5,
            imageMinus1, imageMinus2, imageMinus3, imageMinus4, imageMinus5;
    protected TextView tvTitle, tvInfo, tvJumlahBarang, tvTotalPrice,
            tvKaos, tvCelana, tvJaket, tvSprei, tvKarpet,
            tvPriceKaos, tvPriceCelana, tvPriceJaket, tvPriceSprei, tvPriceKarpet;

    // Set harga & deskripsi (tiap activity turunan wajib override)
    protected abstract void setupPricesAndInfo();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_laundry);

        setStatusbar(); // atur status bar
        setLocation(); // ambil lokasi GPS
        initLayout(); // hubungkan layout
        setupPricesAndInfo(); // set harga & info dari turunan
        setupCounters(); // tombol + dan -
        setupCheckout(); // tombol checkout
        getCurrentLocation(); // ubah latlong ke nama kota
    }

    private void setLocation() {
        simpleLocation = new SimpleLocation(this);
        if (!simpleLocation.hasLocationEnabled()) SimpleLocation.openSettings(this); // aktifkan GPS
        strCurrentLatitude = simpleLocation.getLatitude();
        strCurrentLongitude = simpleLocation.getLongitude();
        strCurrentLatLong = strCurrentLatitude + "," + strCurrentLongitude; // gabungkan
    }

    private void setStatusbar() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            getWindow().getDecorView().setSystemUiVisibility(
                    View.SYSTEM_UI_FLAG_LAYOUT_STABLE | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN | View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR
            );
        }
        if (Build.VERSION.SDK_INT >= 21) {
            setWindowFlag(this, WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS, false);
            getWindow().setStatusBarColor(Color.TRANSPARENT); // transparan
        }
    }

    private void initLayout() {
        // Hubungkan variabel dengan komponen UI
        tvTitle = findViewById(R.id.tvTitle);
        tvInfo = findViewById(R.id.tvInfo);
        tvJumlahBarang = findViewById(R.id.tvJumlahBarang);
        tvTotalPrice = findViewById(R.id.tvTotalPrice);

        tvKaos = findViewById(R.id.tvKaos);
        tvCelana = findViewById(R.id.tvCelana);
        tvJaket = findViewById(R.id.tvJaket);
        tvSprei = findViewById(R.id.tvSprei);
        tvKarpet = findViewById(R.id.tvKarpet);

        tvPriceKaos = findViewById(R.id.tvPriceKaos);
        tvPriceCelana = findViewById(R.id.tvPriceCelana);
        tvPriceJaket = findViewById(R.id.tvPriceJaket);
        tvPriceSprei = findViewById(R.id.tvPriceSprei);
        tvPriceKarpet = findViewById(R.id.tvPriceKarpet);

        imageAdd1 = findViewById(R.id.imageAdd1);
        imageAdd2 = findViewById(R.id.imageAdd2);
        imageAdd3 = findViewById(R.id.imageAdd3);
        imageAdd4 = findViewById(R.id.imageAdd4);
        imageAdd5 = findViewById(R.id.imageAdd5);

        imageMinus1 = findViewById(R.id.imageMinus1);
        imageMinus2 = findViewById(R.id.imageMinus2);
        imageMinus3 = findViewById(R.id.imageMinus3);
        imageMinus4 = findViewById(R.id.imageMinus4);
        imageMinus5 = findViewById(R.id.imageMinus5);

        btnCheckout = findViewById(R.id.btnCheckout);

        strTitle = getIntent().getStringExtra(DATA_TITLE); // ambil judul dari intent
        if (strTitle != null) tvTitle.setText(strTitle);

        addDataViewModel = new ViewModelProvider(this,
                ViewModelProvider.AndroidViewModelFactory.getInstance(getApplication()))
                .get(AddDataViewModel.class); // init viewmodel

        tvJumlahBarang.setText("0 items"); // default
        tvTotalPrice.setText("Rp 0");
    }

    private void setupCounters() {
        // tampilkan harga di UI
        tvKaos.setText(FunctionHelper.rupiahFormat(hargaKaos));
        tvCelana.setText(FunctionHelper.rupiahFormat(hargaCelana));
        tvJaket.setText(FunctionHelper.rupiahFormat(hargaJaket));
        tvSprei.setText(FunctionHelper.rupiahFormat(hargaSprei));
        tvKarpet.setText(FunctionHelper.rupiahFormat(hargaKarpet));

        // pasang listener tambah/kurang
        setupCounter(imageAdd1, imageMinus1, tvPriceKaos, () -> hargaKaos, c -> countKaos = c);
        setupCounter(imageAdd2, imageMinus2, tvPriceCelana, () -> hargaCelana, c -> countCelana = c);
        setupCounter(imageAdd3, imageMinus3, tvPriceJaket, () -> hargaJaket, c -> countJaket = c);
        setupCounter(imageAdd4, imageMinus4, tvPriceSprei, () -> hargaSprei, c -> countSprei = c);
        setupCounter(imageAdd5, imageMinus5, tvPriceKarpet, () -> hargaKarpet, c -> countKarpet = c);
    }

    // Fungsi umum untuk tambah/kurang item
    private void setupCounter(ImageView add, ImageView minus, TextView counterView,
                              PriceProvider priceProvider, CountUpdater countUpdater) {
        final int[] count = {0}; // jumlah awal
        add.setOnClickListener(v -> { count[0]++; counterView.setText(String.valueOf(count[0]));
            countUpdater.updateCount(count[0]); updateTotalPrice(); }); // tambah item
        minus.setOnClickListener(v -> { if (count[0] > 0) count[0]--;
            counterView.setText(String.valueOf(count[0]));
            countUpdater.updateCount(count[0]); updateTotalPrice(); }); // kurang item
    }

    private void updateTotalPrice() {
        // Hitung total
        totalItems = countKaos + countCelana + countJaket + countSprei + countKarpet;
        totalPrice = (countKaos * hargaKaos)
                + (countCelana * hargaCelana)
                + (countJaket * hargaJaket)
                + (countSprei * hargaSprei)
                + (countKarpet * hargaKarpet);
        tvJumlahBarang.setText(totalItems + " items");
        tvTotalPrice.setText(FunctionHelper.rupiahFormat(totalPrice)); // tampilkan total
    }

    private void setupCheckout() {
        btnCheckout.setOnClickListener(v -> {
            if (totalItems == 0 || totalPrice == 0) {
                Toast.makeText(this, "Harap pilih jenis barang!", Toast.LENGTH_SHORT).show();
            } else {
                addDataViewModel.addDataLaundry(strTitle, totalItems, strCurrentLocation, totalPrice);
                Toast.makeText(this, "Pesanan Anda sedang diproses, cek di menu riwayat", Toast.LENGTH_SHORT).show();
                finish(); // tutup activity
            }
        });
    }

    private void getCurrentLocation() {
        Geocoder geocoder = new Geocoder(this, Locale.getDefault());
        try {
            List<Address> addressList = geocoder.getFromLocation(strCurrentLatitude, strCurrentLongitude, 1);
            if (addressList != null && !addressList.isEmpty())
                strCurrentLocation = addressList.get(0).getLocality(); // ambil nama kota
        } catch (IOException e) { e.printStackTrace(); }
    }

    public static void setWindowFlag(Activity activity, final int bits, boolean on) {
        Window window = activity.getWindow();
        WindowManager.LayoutParams params = window.getAttributes();
        if (on) params.flags |= bits; else params.flags &= ~bits;
        window.setAttributes(params);
    }

    interface PriceProvider { int getPrice(); } // ambil harga item
    interface CountUpdater { void updateCount(int newCount); } // update jumlah
}
