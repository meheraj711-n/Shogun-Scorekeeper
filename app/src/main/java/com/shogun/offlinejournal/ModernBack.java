package com.shogun.offlinejournal;

import android.annotation.TargetApi;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;

@TargetApi(33)
public final class ModernBack implements OnBackInvokedCallback {
    private final BookActivity owner;
    private ModernBack(BookActivity owner) { this.owner = owner; }
    public static void register(BookActivity owner) {
        owner.getOnBackInvokedDispatcher().registerOnBackInvokedCallback(OnBackInvokedDispatcher.PRIORITY_DEFAULT, new ModernBack(owner));
    }
    @Override public void onBackInvoked() { owner.onBackPressed(); }
}
