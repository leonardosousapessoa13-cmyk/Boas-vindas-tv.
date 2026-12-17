package com.boasvindas.tv;

import android.app.Activity;
import android.os.Bundle;
import android.widget.TextView;
import android.graphics.Color;
import android.view.Gravity;
import android.speech.tts.TextToSpeech;
import java.util.Locale;

public class MainActivity extends Activity {

    TextToSpeech voz;
    TextView texto;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        texto = new TextView(this);
        texto.setText("Bem-vindo, Senhor!");
        texto.setTextSize(40);
        texto.setTextColor(Color.WHITE);
        texto.setGravity(Gravity.CENTER);
        texto.setBackgroundColor(Color.BLACK);

        setContentView(texto);

        voz = new TextToSpeech(this, status -> {
            if (status == TextToSpeech.SUCCESS) {
                voz.setLanguage(new Locale("pt", "BR"));
                voz.speak("Bem-vindo, Senhor!",
                    TextToSpeech.QUEUE_FLUSH, null, "boasvindas");
            }
        });
    }

    @Override
    protected void onDestroy() {
        if (voz != null) {
            voz.shutdown();
        }
        super.onDestroy();
    }
}
