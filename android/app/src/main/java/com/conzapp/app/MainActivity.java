package com.conzapp.app;

import android.annotation.SuppressLint;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ProgressBar;

import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.splashscreen.SplashScreen;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.webkit.WebViewAssetLoader;
import android.webkit.WebResourceResponse;

public class MainActivity extends AppCompatActivity {

    private static final String SITE = BuildConfig.LIVE_URL.isEmpty() ? BuildConfig.SITE_URL : BuildConfig.LIVE_URL;
    private static final String HOST = Uri.parse(SITE).getHost();
    private static final String DOMAIN = "cztl.in";
    private WebViewAssetLoader assets;
    private static final String OFFLINE = "https://appassets.androidplatform.net/assets/offline.html";

    private WebView web;
    private SwipeRefreshLayout swipe;
    private ProgressBar progress;
    private boolean ready = false;

    @SuppressLint("SetJavaScriptEnabled")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        SplashScreen splash = SplashScreen.installSplashScreen(this);
        super.onCreate(savedInstanceState);
        splash.setKeepOnScreenCondition(() -> !ready);
        setContentView(R.layout.activity_main);

        web = findViewById(R.id.web);
        swipe = findViewById(R.id.swipe);
        progress = findViewById(R.id.progress);

        assets = new WebViewAssetLoader.Builder()
                .addPathHandler("/assets/", new WebViewAssetLoader.AssetsPathHandler(this))
                .build();

        WebSettings s = web.getSettings();
        s.setJavaScriptEnabled(true);
        s.setDomStorageEnabled(true);
        s.setLoadWithOverviewMode(true);
        s.setUseWideViewPort(true);
        s.setAllowFileAccess(false);
        s.setAllowContentAccess(false);
        s.setCacheMode(isOnline() ? WebSettings.LOAD_DEFAULT : WebSettings.LOAD_CACHE_ELSE_NETWORK);
        s.setUserAgentString(s.getUserAgentString() + " ConzappApp/" + BuildConfig.VERSION_NAME);
        s.setSupportMultipleWindows(false);
        s.setJavaScriptCanOpenWindowsAutomatically(true);

        web.setWebViewClient(new WebViewClient() {
            @Override
            public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest req) {
                return assets.shouldInterceptRequest(req.getUrl());
            }
            @Override
            public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest req) {
                return handle(req.getUrl());
            }
            @Override
            public void onPageStarted(WebView view, String url, Bitmap favicon) {
                progress.setVisibility(View.VISIBLE);
            }
            @Override
            public void onPageFinished(WebView view, String url) {
                progress.setVisibility(View.GONE);
                swipe.setRefreshing(false);
                ready = true;
            }
            @Override
            public void onReceivedError(WebView view, WebResourceRequest req, WebResourceError err) {
                if (req.isForMainFrame()) {
                    ready = true;
                    view.loadUrl(OFFLINE);
                }
            }
        });
        web.setWebChromeClient(new WebChromeClient() {
            @Override
            public void onProgressChanged(WebView view, int p) { progress.setProgress(p); }
        });

        swipe.setColorSchemeResources(R.color.teal);
        swipe.setOnRefreshListener(() -> {
            String cur = web.getUrl();
            if (cur == null || cur.startsWith("file:")) web.loadUrl(SITE); else web.reload();
        });
        // Only allow pull to refresh when page is scrolled to top
        web.getViewTreeObserver().addOnScrollChangedListener(() -> swipe.setEnabled(web.getScrollY() == 0));

        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                if (web.canGoBack()) web.goBack();
                else { setEnabled(false); getOnBackPressedDispatcher().onBackPressed(); }
            }
        });

        Uri deep = getIntent() != null ? getIntent().getData() : null;
        if (savedInstanceState != null) web.restoreState(savedInstanceState);
        else if (deep != null && deep.getFragment() != null) web.loadUrl(SITE + "#" + deep.getFragment());
        else web.loadUrl(SITE);
    }

    /** Opens own site in the app; WhatsApp, phone, email and other sites in their own apps. */
    private boolean handle(Uri uri) {
        String scheme = uri.getScheme() == null ? "" : uri.getScheme();
        String host = uri.getHost() == null ? "" : uri.getHost();
        if (uri.toString().startsWith(OFFLINE)) return false;
        if (scheme.equals("retry")) { web.loadUrl(SITE); return true; }
        if ((scheme.equals("https") || scheme.equals("http")) && (host.equals(HOST) || host.equals("www." + HOST))) {
            return false;
        }
        if (host.equals(DOMAIN) || host.equals("www." + DOMAIN)) {
            String frag = uri.getFragment();
            web.loadUrl(SITE + (frag != null ? "#" + frag : ""));
            return true;
        }
        try {
            Intent i;
            if (scheme.equals("tel")) i = new Intent(Intent.ACTION_DIAL, uri);
            else if (scheme.equals("mailto")) i = new Intent(Intent.ACTION_SENDTO, uri);
            else i = new Intent(Intent.ACTION_VIEW, uri);
            startActivity(i);
        } catch (ActivityNotFoundException ignored) { }
        return true;
    }

    private boolean isOnline() {
        ConnectivityManager cm = getSystemService(ConnectivityManager.class);
        if (cm == null) return false;
        NetworkCapabilities nc = cm.getNetworkCapabilities(cm.getActiveNetwork());
        return nc != null && nc.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET);
    }

    @Override
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        Uri d = intent.getData();
        if (d != null) web.loadUrl(SITE + (d.getFragment() != null ? "#" + d.getFragment() : ""));
    }

    @Override
    protected void onSaveInstanceState(Bundle out) {
        super.onSaveInstanceState(out);
        web.saveState(out);
    }
}
