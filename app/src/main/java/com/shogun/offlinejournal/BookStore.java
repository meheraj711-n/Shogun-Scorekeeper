package com.shogun.offlinejournal;

import android.content.SharedPreferences;
import android.webkit.JavascriptInterface;

public final class BookStore {
    private final BookActivity activity;
    private final SharedPreferences prefs;
    public BookStore(BookActivity activity) {
        this.activity = activity;
        this.prefs = activity.getSharedPreferences("offline_series", 0);
    }
    @JavascriptInterface public String read() { return prefs.getString("book", ""); }
    @JavascriptInterface public boolean write(String value) { return prefs.edit().putString("book", value).commit(); }
    @JavascriptInterface public void root(boolean atRoot) { activity.atRoot = atRoot; }
}
