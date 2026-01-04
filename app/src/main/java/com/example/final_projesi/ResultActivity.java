package com.example.final_projesi;

import android.graphics.Color;
import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ResultActivity extends AppCompatActivity {

    TextView sonucText, aciklamaText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_result);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        sonucText = findViewById(R.id.sonucText);
        aciklamaText = findViewById(R.id.aciklamaText);


        String ad = getIntent().getStringExtra("ad");
        String soyad = getIntent().getStringExtra("soyad");
        String sonuc = getIntent().getStringExtra("sonuc");

        sonucText.setText(ad + " " + soyad + " " + "\n\n" + sonuc);

        if(sonuc.toLowerCase().contains("yuksek")) {
            sonucText.setTextColor(Color.RED);
            aciklamaText.setText("Diyabet riski yüksek görünüyor. \n" + " Bir sağlık kuruluşuna başvurmanız önerilir.");

        }else {
            sonucText.setTextColor(Color.GREEN);
            aciklamaText.setText("Diyabet riski düşük görünüyor.\n" + "Sağlıklı yaşam alışkanlıklarını sürdürünüz.");

        }
    }
}