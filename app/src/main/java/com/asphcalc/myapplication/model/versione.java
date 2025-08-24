package com.asphcalc.myapplication.model;

import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.asphcalc.myapplication.R;

/**
 * Created by carlo on 20/01/2015.
 */
public class versione extends AppCompatActivity implements View.OnClickListener {
    private Button btnvota;
    private Button esci;
    private Button button_sitech;
    private WebView webView;
    private Button button_terracalc;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setTitle("Info");
        setContentView(R.layout.dialogo2);

        button_sitech = findViewById(R.id.button_sitech);
        btnvota = findViewById(R.id.btnvota);
        esci = findViewById(R.id.esci);
        button_terracalc = findViewById(R.id.button_terracalc);
        webView = findViewById(R.id.webView);

        button_terracalc.setOnClickListener(this);
        button_sitech.setOnClickListener(this);
        btnvota.setOnClickListener(this);
        esci.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        if (v.getId() == R.id.btnvota) {
            Toast.makeText(getApplicationContext(), R.string.ToastInternet, Toast.LENGTH_LONG).show();
            webView.loadUrl("http://play.google.com/store/apps/details?id=com.asphcalc.myapplication");
        } else if (v.getId() == R.id.button_sitech) {
            Toast.makeText(getApplicationContext(), R.string.ToastInternet, Toast.LENGTH_LONG).show();
            webView.loadUrl("http://sitech-italia.it");
        } else if (v.getId() == R.id.button_terracalc) {
            Toast.makeText(getApplicationContext(), R.string.ToastInternet, Toast.LENGTH_LONG).show();
            webView.loadUrl("http://play.google.com/store/apps/details?id=com.asphcalc.terracalc");
        } else if (v.getId() == R.id.esci) {
            finish();
        }
    }
}