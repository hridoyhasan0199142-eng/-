
package com.hridoytv.androidtv;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.view.Gravity;
import android.view.WindowManager;
import android.graphics.Color;
import android.webkit.WebView;
import android.webkit.WebSettings;
import android.webkit.WebViewClient;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.widget.FrameLayout;
import android.widget.TextView;

public class MainActivity extends Activity {

    private static final String HOME_URL =
            "http://192.168.1.101:8080/";

    private WebView webView;
    private TextView status;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        getWindow().setFlags(
                WindowManager.LayoutParams.FLAG_FULLSCREEN,
                WindowManager.LayoutParams.FLAG_FULLSCREEN
        );

        FrameLayout root = new FrameLayout(this);
        root.setBackgroundColor(Color.BLACK);

        status = new TextView(this);
        status.setText("HRIDOY TV চালু হচ্ছে...");
        status.setTextColor(Color.WHITE);
        status.setTextSize(20);
        status.setGravity(Gravity.CENTER);
        status.setBackgroundColor(Color.BLACK);

        root.addView(status,
                new FrameLayout.LayoutParams(
                        -1, -1
                ));

        setContentView(root);

        try {
            webView = new WebView(this);

            WebSettings settings = webView.getSettings();
            settings.setJavaScriptEnabled(true);
            settings.setDomStorageEnabled(true);
            settings.setMediaPlaybackRequiresUserGesture(false);
            settings.setLoadsImagesAutomatically(true);
            settings.setSupportZoom(false);
            settings.setUseWideViewPort(true);
            settings.setLoadWithOverviewMode(true);

            webView.setFocusable(true);
            webView.setFocusableInTouchMode(true);

            webView.setWebChromeClient(new WebChromeClient());

            webView.setWebViewClient(new WebViewClient() {

                @Override
                public boolean shouldOverrideUrlLoading(
                        WebView view,
                        WebResourceRequest request) {
                    return false;
                }

                @Override
                public void onPageFinished(
                        WebView view, String url) {
                    status.setVisibility(View.GONE);
                }

                @Override
                public void onReceivedError(
                        WebView view,
                        WebResourceRequest request,
                        android.webkit.WebResourceError error) {

                    if (request.isForMainFrame()) {
                        status.setText(
                                "ওয়েবসাইট চালু হচ্ছে না।\n"
                                + "সার্ভার ও ইন্টারনেট পরীক্ষা করুন।"
                        );
                        status.setVisibility(View.VISIBLE);
                    }
                }
            });

            root.addView(webView,
                    new FrameLayout.LayoutParams(
                            -1, -1
                    ));

            webView.loadUrl(HOME_URL);

        } catch (Exception e) {
            status.setVisibility(View.VISIBLE);
            status.setText(
                    "HRIDOY TV চালু করতে সমস্যা হয়েছে:\n"
                    + e.toString()
            );
        }
    }

    @Override
    public void onBackPressed() {
        if (webView != null && webView.canGoBack()) {
            webView.goBack();
        } else {
            super.onBackPressed();
        }
    }

    @Override
    protected void onDestroy() {
        if (webView != null) {
            webView.stopLoading();
            webView.destroy();
            webView = null;
        }
        super.onDestroy();
    }
}
