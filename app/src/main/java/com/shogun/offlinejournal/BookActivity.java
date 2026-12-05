package com.shogun.offlinejournal;

import android.app.Activity;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.webkit.WebSettings;
import android.widget.FrameLayout;
import java.io.InputStream;
import java.util.Scanner;

public class BookActivity extends Activity {
    boolean atRoot = true;
    private FrameLayout layout;
    private WebView web;
    private static final int PAPER = 0xfff7f4ed;
    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        atRoot = true;
        layout = new FrameLayout(this);
        layout.setFitsSystemWindows(true);
        layout.setBackgroundColor(PAPER);
        getWindow().setStatusBarColor(PAPER);
        getWindow().setSoftInputMode(16);
        int flags = View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR;
        if (Build.VERSION.SDK_INT >= 26) {
            getWindow().setNavigationBarColor(PAPER);
            flags |= View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR;
        }
        getWindow().getDecorView().setSystemUiVisibility(flags);
        web = new WebView(this);
        web.setBackgroundColor(PAPER);
        layout.addView(web);
        setContentView(layout);
        WebSettings settings = web.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setBlockNetworkLoads(true);
        settings.setAllowContentAccess(false);
        settings.setAllowFileAccess(false);
        web.setWebChromeClient(new WebChromeClient());
        web.setWebViewClient(new WebViewClient());
        web.addJavascriptInterface(new BookStore(this), "ShogunDevice");
        if (Build.VERSION.SDK_INT >= 33) ModernBack.register(this);
        try (InputStream in = getAssets().open("scorekeeper.html"); Scanner scanner = new Scanner(in, "UTF-8")) {
            String html = scanner.useDelimiter("\\A").next();
            web.loadDataWithBaseURL("https://appassets.androidplatform.net/", html, "text/html", "UTF-8", null);
        } catch (java.io.IOException e) {
            throw new IllegalStateException("Missing scorekeeper asset", e);
        }
    }
    @Override public void onBackPressed() {
        if (atRoot) finish();
        else if (web != null) web.evaluateJavascript("window.shogunBack && window.shogunBack()", null);
    }
    @Override protected void onDestroy() {
        if (web != null) {
            web.removeJavascriptInterface("ShogunDevice");
            layout.removeView(web);
            web.destroy();
            web = null;
        }
        super.onDestroy();
    }
}
