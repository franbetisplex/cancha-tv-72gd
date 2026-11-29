package com.canchatv.app;

import android.app.Activity;
import android.graphics.Color;
import android.os.Bundle;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;

public class MainActivity extends Activity {
    private static final String START_URL = "https://canchatv.base44.app/";
    private static final String CUSTOM_CSS = "#root { display: block !important; visibility: visible !important; height: 100vh !important; width: 100% !important; } .match-list, .signal-container, [class*='list'], [class*='grid'] { display: flex !important; flex-direction: column !important; width: 100% !important; } * { outline: none !important; }";
    private WebView web;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        FrameLayout root = new FrameLayout(this);
        root.setBackgroundColor(Color.parseColor("#1A1A1A"));
        web = new WebView(this);
        WebSettings settings = web.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setUseWideViewPort(true);
        settings.setLoadWithOverviewMode(true);
        settings.setMediaPlaybackRequiresUserGesture(false);
        web.setWebViewClient(new WebViewClient() {
            @Override
            public void onPageFinished(WebView view, String url) {
                if (CUSTOM_CSS.isEmpty()) return;
                String js = "var s=document.createElement('style');s.textContent="
                        + org.json.JSONObject.quote(CUSTOM_CSS)
                        + ";document.head.appendChild(s);";
                view.evaluateJavascript(js, null);
            }
        });
        web.loadUrl(START_URL);
        root.addView(web, new FrameLayout.LayoutParams(-1, -1));
        setContentView(root);
    }

    @Override
    public void onBackPressed() {
        if (web != null && web.canGoBack()) {
            web.goBack();
            return;
        }
        super.onBackPressed();
    }
}
