package com.jhonff.painel;

import android.app.Activity;
import android.os.Bundle;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.webkit.WebSettings;
import android.webkit.JavascriptInterface;
import android.content.Intent;
import android.widget.Toast;

public class MainActivity extends Activity {

    private WebView navegador;

    public class AndroidBridge {

        @JavascriptInterface
        public void abrirFreeFire() {
            runOnUiThread(() -> {
                Intent intent = getPackageManager()
                    .getLaunchIntentForPackage("com.dts.freefireth");

                if (intent != null) {
                    startActivity(intent);
                } else {
                    Toast.makeText(
                        MainActivity.this,
                        "Free Fire não encontrado!",
                        Toast.LENGTH_LONG
                    ).show();
                }
            });
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        navegador = new WebView(this);

        WebSettings configuracoes = navegador.getSettings();
        configuracoes.setJavaScriptEnabled(true);
        configuracoes.setDomStorageEnabled(true);

        navegador.addJavascriptInterface(
            new AndroidBridge(), "Android"
        );

        navegador.setWebViewClient(new WebViewClient());
        navegador.loadUrl("file:///android_asset/index.html");

        setContentView(navegador);
    }

    @Override
    public void onBackPressed() {
        if (navegador.canGoBack()) {
            navegador.goBack();
        } else {
            super.onBackPressed();
        }
    }
}
