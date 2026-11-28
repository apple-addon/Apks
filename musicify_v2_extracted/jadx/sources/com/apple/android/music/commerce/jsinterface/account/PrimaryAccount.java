package com.apple.android.music.commerce.jsinterface.account;

import A.b;
import D1.v;
import android.content.Context;
import android.webkit.JavascriptInterface;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class PrimaryAccount {
    private static final String TAG = "PrimaryAccount";

    public PrimaryAccount(Context context) {
    }

    @JavascriptInterface
    public String getAppleId() {
        return b.g() ? v.e().a().userEmail() : "";
    }

    @JavascriptInterface
    public String getDsId() {
        return b.g() ? String.valueOf(Long.valueOf(v.e().a().dsid())) : "0";
    }

    @JavascriptInterface
    public String getFirstName() {
        return b.g() ? String.valueOf(v.e().a().userFirstName()) : "";
    }

    @JavascriptInterface
    public String getLastName() {
        return b.g() ? String.valueOf(v.e().a().userLastName()) : "";
    }

    @JavascriptInterface
    public String getUserName() {
        return b.g() ? String.valueOf(v.e().a().userName(v.e().k())) : "";
    }
}
