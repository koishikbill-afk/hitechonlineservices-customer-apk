package com.hitechonlineservic.customer;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.webkit.CookieManager;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.ProgressBar;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    private WebView webView;
    private ProgressBar progressBar;
    private Button btnCustomer;
    private Button btnStaff;

    @SuppressLint("SetJavaScriptEnabled")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        webView = findViewById(R.id.webView);
        progressBar = findViewById(R.id.progressBar);
        btnCustomer = findViewById(R.id.btnCustomerPortal);
        btnStaff = findViewById(R.id.btnStaffPortal);

        WebSettings s = webView.getSettings();
        s.setJavaScriptEnabled(true);
        s.setDomStorageEnabled(true);
        s.setDatabaseEnabled(true);
        s.setUseWideViewPort(true);
        s.setLoadWithOverviewMode(true);
        s.setSupportZoom(false);

        CookieManager.getInstance().setAcceptCookie(true);
        CookieManager.getInstance().setAcceptThirdPartyCookies(webView, true);

        webView.setWebChromeClient(new WebChromeClient() {
            @Override
            public void onProgressChanged(WebView view, int newProgress) {
                if (newProgress < 100) {
                    progressBar.setVisibility(View.VISIBLE);
                    progressBar.setProgress(newProgress);
                } else {
                    progressBar.setVisibility(View.GONE);
                }
            }
        });

        webView.setWebViewClient(new WebViewClient() {
            @Override
            public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
                Uri uri = request.getUrl();
                String scheme = uri.getScheme() != null ? uri.getScheme() : "";
                if (scheme.equals("tel") || scheme.equals("mailto") || scheme.equals("intent")) {
                    startActivity(new Intent(Intent.ACTION_VIEW, uri));
                    return true;
                }
                return false;
            }
        });

        final String custUrl = getString(R.string.customer_url);
        final String staffUrl = getString(R.string.staff_url);
        final String defMode = getString(R.string.default_mode);

        btnCustomer.setOnClickListener(v -> {
            setActiveTab(true);
            webView.loadUrl(custUrl);
        });

        btnStaff.setOnClickListener(v -> {
            setActiveTab(false);
            webView.loadUrl(staffUrl);
        });

        if ("staff".equals(defMode)) {
            setActiveTab(false);
            webView.loadUrl(staffUrl);
        } else {
            setActiveTab(true);
            webView.loadUrl(custUrl);
        }
    }

    private void setActiveTab(boolean isCustomer) {
        if (isCustomer) {
            btnCustomer.setBackgroundColor(Color.parseColor("#059669"));
            btnCustomer.setTextColor(Color.WHITE);
            btnStaff.setBackgroundColor(Color.parseColor("#E2E8F0"));
            btnStaff.setTextColor(Color.parseColor("#1E293B"));
        } else {
            btnStaff.setBackgroundColor(Color.parseColor("#4F46E5"));
            btnStaff.setTextColor(Color.WHITE);
            btnCustomer.setBackgroundColor(Color.parseColor("#E2E8F0"));
            btnCustomer.setTextColor(Color.parseColor("#1E293B"));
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