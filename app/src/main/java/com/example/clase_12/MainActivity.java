package com.example.clase_12;

import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.clase_12.R;

public class MainActivity extends AppCompatActivity {

    private ProgressBar progressBarDescarga;
    private Button btnIniciarDescarga;
    private TextView tvEstadoDescarga;
    private Handler handler = new Handler();
    private boolean estado = false; // Evita múltiples clics

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Referencias a UI
        progressBarDescarga = findViewById(R.id.progBarArchivo);
        btnIniciarDescarga = findViewById(R.id.btnDescarga);
        tvEstadoDescarga = findViewById(R.id.tvDescripcion);

        // Inicializa la barra al 50%
        progressBarDescarga.setProgress(50);

        // Botón para iniciar descarga
        btnIniciarDescarga.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (estado) return; // Ya está descargando
                estado = true;

                progressBarDescarga.setProgress(50);
                tvEstadoDescarga.setText("Iniciando descarga...");

                Thread thread = new Thread() {
                    @Override
                    public void run() {
                        try {
                            // Simula descarga del 50% al 100%
                            for (int progress = 1; progress <= 100; progress++) {
                                Thread.sleep(100); // velocidad de descarga
                                final int valor = progress;

                                // Actualiza la UI
                                handler.post(new Runnable() {
                                    @Override
                                    public void run() {
                                        progressBarDescarga.setProgress(valor);
                                        tvEstadoDescarga.setText("Descargando... " + valor + "%");
                                    }
                                });
                            }

                            // Cuando termina la descarga
                            handler.post(new Runnable() {
                                @Override
                                public void run() {
                                    tvEstadoDescarga.setText("Descarga completada");
                                    progressBarDescarga.setProgress(100);
                                    estado = false;
                                }
                            });

                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                    }
                };
                thread.start();
            }
        });
    }
}