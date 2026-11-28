package com.apple.android.music.commerce.jsinterface.account;

import android.content.Context;
import android.webkit.JavascriptInterface;
import p000A.C0001b;
import p067D1.C0767v;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class PrimaryAccount {
    private static final String TAG = "PrimaryAccount";

    public PrimaryAccount(Context context) {
    }

    @JavascriptInterface
    public String getAppleId() {
        return C0001b.m7g() ? C0767v.m1394e().m26791a().userEmail() : "";
    }

    @JavascriptInterface
    public String getDsId() {
        return C0001b.m7g() ? String.valueOf(Long.valueOf(C0767v.m1394e().m26791a().dsid())) : "0";
    }

    @JavascriptInterface
    public String getFirstName() {
        return C0001b.m7g() ? String.valueOf(C0767v.m1394e().m26791a().userFirstName()) : "";
    }

    @JavascriptInterface
    public String getLastName() {
        return C0001b.m7g() ? String.valueOf(C0767v.m1394e().m26791a().userLastName()) : "";
    }

    @JavascriptInterface
    public String getUserName() {
        return C0001b.m7g() ? String.valueOf(C0767v.m1394e().m26791a().userName(C0767v.m1394e().m26799k())) : "";
    }
}
