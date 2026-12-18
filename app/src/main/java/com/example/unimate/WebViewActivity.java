package com.example.unimate;

import android.os.Bundle;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

import androidx.appcompat.app.AppCompatActivity;

public class WebViewActivity extends AppCompatActivity {

    WebView webView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_web_view);

        webView = findViewById(R.id.webView);

        WebSettings settings =
                webView.getSettings();

        settings.setJavaScriptEnabled(true);

        webView.setWebViewClient(
                new WebViewClient());

        webView.loadUrl(
                "https://www.arid.edu.pk");
    }
}