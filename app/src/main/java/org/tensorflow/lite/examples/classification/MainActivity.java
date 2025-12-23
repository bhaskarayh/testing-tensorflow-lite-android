package org.tensorflow.lite.examples.classification;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        //Ke scan
        Button btnScan = findViewById(R.id.btn_scan);
        btnScan.setOnClickListener(this);

        //About
        Button btnAbout = findViewById(R.id.btn_about);
        btnAbout.setOnClickListener(this);

        //Exit
        Button btnExit = findViewById(R.id.btn_exit);
        btnExit.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        int id = v.getId();

        if (id == R.id.btn_scan) {
            Intent scanIntent = new Intent(MainActivity.this, ClassifierActivity.class);
            startActivity(scanIntent);
        } else if (id == R.id.btn_about) {
            Intent aboutIntent = new Intent(MainActivity.this, activity_about.class);
            startActivity(aboutIntent);
        } else if (id == R.id.btn_exit) {
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setCancelable(false);
            builder.setMessage("Apakah kamu ingin keluar?");
            builder.setPositiveButton("Iya", (dialog, which) -> {
                //Kalau tekan yes berarti keluar
                finish();
            });
            builder.setNegativeButton("Tidak", (dialog, which) -> {
                //Kalau tekan no berarti lanjut
                dialog.cancel();
            });
            AlertDialog alert = builder.create();
            alert.show();
        }
    }
}
