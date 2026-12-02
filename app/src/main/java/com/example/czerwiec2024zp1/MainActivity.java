package com.example.czerwiec2024zp1;

import android.app.Activity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.Random;

public class MainActivity extends Activity {

    private ImageView[] kosci;
    private TextView wynikLosowania;
    private TextView wynikGry;

    private int sumaGry = 0;

    private final Random random = new Random();

    private final int[] obrazyKosci = {
            R.drawable.k1,
            R.drawable.k2,
            R.drawable.k3,
            R.drawable.k4,
            R.drawable.k5,
            R.drawable.k6
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        kosci = new ImageView[]{
                findViewById(R.id.kosc1),
                findViewById(R.id.kosc2),
                findViewById(R.id.kosc3),
                findViewById(R.id.kosc4),
                findViewById(R.id.kosc5)
        };

        wynikLosowania = findViewById(R.id.wynikLosowania);
        wynikGry = findViewById(R.id.wynikGry);

        Button rzuc = findViewById(R.id.rzuc);
        Button reset = findViewById(R.id.reset);

        rzuc.setOnClickListener(v -> rzucKosci());
        reset.setOnClickListener(v -> resetujGre());
    }

    private void rzucKosci() {

        int[] wyniki = new int[5];
        int[] ilosc = new int[7];

        for (int i = 0; i < 5; i++) {

            wyniki[i] = random.nextInt(6) + 1;

            ilosc[wyniki[i]]++;

            kosci[i].setImageResource(
                    obrazyKosci[wyniki[i] - 1]
            );
        }

        int punkty = 0;

        for (int i = 1; i <= 6; i++) {

            if (ilosc[i] >= 2) {
                punkty += i * ilosc[i];
            }
        }

        sumaGry += punkty;

        wynikLosowania.setText(
                "Wynik tego losowania: " + punkty
        );

        wynikGry.setText(
                "Wynik gry: " + sumaGry
        );
    }

    private void resetujGre() {

        for (ImageView kosc : kosci) {
            kosc.setImageResource(R.drawable.question);
        }

        sumaGry = 0;

        wynikLosowania.setText(
                "Wynik tego losowania: 0"
        );

        wynikGry.setText(
                "Wynik gry: 0"
        );
    }
}
