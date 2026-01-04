package com.example.final_projesi;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity2 extends AppCompatActivity {


    TextView karsilama;
    EditText yas, glukoz, bmi;
    Button hesapla;

    String ad, soyad;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main2);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        karsilama = findViewById(R.id.karsilama);
        yas = findViewById(R.id.yas);
        glukoz = findViewById(R.id.glukoz);
        bmi = findViewById(R.id.bmi);
        hesapla = findViewById(R.id.hesapla);


        String ad = getIntent().getStringExtra("ad");
        String soyad = getIntent().getStringExtra("soyad");

        karsilama.setText("Hosgeldin" + " " + ad + " " + soyad);

        hesapla.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (yas.getText().toString().isEmpty() || glukoz.getText().toString().isEmpty() || bmi.getText().toString().isEmpty()) {
                    Toast.makeText(MainActivity2.this, "Lütfen tüm alanları doldurunuz", Toast.LENGTH_LONG).show();

                    return;
                }

                int yasDeger = Integer.parseInt(yas.getText().toString());
                int glukozDeger = Integer.parseInt(glukoz.getText().toString());
                int bmiDeger = Integer.parseInt(bmi.getText().toString());

                String sonuc;

                if(glukozDeger > 140 && bmiDeger > 30 && yasDeger > 45) {
                    sonuc = "Diyabet riski yuksek";
                }else {
                    sonuc = "Diyabet riski düşük";
                }


                Intent intent = new Intent(MainActivity2.this, ResultActivity.class);
                intent.putExtra("ad", ad);
                intent.putExtra("soyad", soyad);
                intent.putExtra("sonuc", sonuc);

                startActivity(intent);



            }

        });

    }
}