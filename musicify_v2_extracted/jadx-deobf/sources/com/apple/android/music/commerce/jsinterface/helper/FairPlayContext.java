package com.apple.android.music.commerce.jsinterface.helper;

import android.util.Base64;
import android.webkit.JavascriptInterface;
import p067D1.C0767v;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class FairPlayContext {
    private static final String TAG = "FairPlayContext";

    @JavascriptInterface
    public String signData(String str) {
        return (str == null || str.isEmpty()) ? "" : Base64.encodeToString(C0767v.m1394e().m26796h().f65953b.m16354i(str.getBytes()), 2);
    }

    @JavascriptInterface
    public void close() {
    }
}
