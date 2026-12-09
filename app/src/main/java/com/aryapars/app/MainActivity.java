
package com.aryapars.app;

import android.app.Activity;
import android.os.Bundle;
import android.webkit.WebView;
import android.webkit.WebSettings;
import android.webkit.WebViewClient;
import android.webkit.WebResourceRequest;
import android.content.Intent;
import android.net.Uri;
import android.view.Window;
import android.view.WindowManager;

public class MainActivity extends Activity {

    private WebView webView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        requestWindowFeature(Window.FEATURE_NO_TITLE);

        getWindow().setFlags(
            WindowManager.LayoutParams.FLAG_FULLSCREEN,
            WindowManager.LayoutParams.FLAG_FULLSCREEN
        );

        webView = new WebView(this);

        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setAllowFileAccess(true);

        webView.setWebViewClient(new WebViewClient() {

            @Override
            public boolean shouldOverrideUrlLoading(
                WebView view, WebResourceRequest request) {
                return handleLink(request.getUrl().toString());
            }

            @Override
            public boolean shouldOverrideUrlLoading(
                WebView view, String url) {
                return handleLink(url);
            }
        });

        setContentView(webView);

        webView.loadUrl("file:///android_asset/index.html");
    }

    private boolean handleLink(String url) {

        Uri uri = Uri.parse(url);
        String scheme = uri.getScheme();

        if (scheme == null ||
            scheme.equals("file") ||
            scheme.equals("about") ||
            scheme.equals("javascript") ||
            scheme.equals("data")) {
            return false;
        }

        try {
            Intent intent;

            if (scheme.equals("mailto")) {
                intent = new Intent(Intent.ACTION_SENDTO, uri);
            } else {
                intent = new Intent(Intent.ACTION_VIEW, uri);
            }

            startActivity(intent);
            return true;

        } catch (Exception e) {
            return true;
        }
    }

    @Override
    public void onBackPressed() {
        if (webView.canGoBack()) {
            webView.goBack();
        } else {
            super.onBackPressed();
        }
    }
}
