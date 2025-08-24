package com.asphcalc.myapplication.model;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.asphcalc.myapplication.R;

/**
 * Created by carlo on 20/01/2015.
 */
public class dialogo_impostazioni extends AppCompatActivity implements View.OnClickListener {
    private Button btnvota;
    private Button btn_materiale;
    private Button esci;
    private Button btn_unita;
    private Button btn_trasporto;
    private Button button_sitech;
    private WebView webView;
    private Button button_terracalc;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setTitle("Setting");
        setContentView(R.layout.fragment_dialogo_impostazioni);

        btn_materiale = findViewById(R.id.btn_materiale);
        btn_unita = findViewById(R.id.btn_unita);
        btn_trasporto = findViewById(R.id.btn_trasporto);
        esci = findViewById(R.id.esci);

        esci.setOnClickListener(this);
        btn_trasporto.setOnClickListener(this);
        btn_unita.setOnClickListener(this);
        btn_materiale.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        if (v.getId() == R.id.btn_materiale) {
            startActivity(new Intent(this, PreferencesFromXml.class));
        } else if (v.getId() == R.id.btn_unita) {
            startActivity(new Intent(this, PreferencesFromXml_unita.class));
        } else if (v.getId() == R.id.btn_trasporto) {
            startActivity(new Intent(this, PreferencesFromXml_trasporto.class));
        } else if (v.getId() == R.id.esci) {
            finish();
        }
    }
}