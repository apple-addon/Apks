package com.apple.android.music.commerce.jsinterface.helper;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class FairPlayContext {
    private static final java.lang.String TAG = "FairPlayContext";

    public FairPlayContext() {
            r0 = this;
            r0.<init>()
            return
    }

    @android.webkit.JavascriptInterface
    public void close() {
            r0 = this;
            return
    }

    @android.webkit.JavascriptInterface
    public java.lang.String signData(java.lang.String r1) {
            r0 = this;
            if (r1 == 0) goto L21
            boolean r0 = r1.isEmpty()
            if (r0 == 0) goto L9
            goto L21
        L9:
            lb.b r0 = D1.v.e()
            lb.b$b r0 = r0.h()
            com.apple.android.music.foothill.impl.e r0 = r0.f64311b
            byte[] r1 = r1.getBytes()
            byte[] r0 = r0.i(r1)
            r1 = 2
            java.lang.String r0 = android.util.Base64.encodeToString(r0, r1)
            return r0
        L21:
            java.lang.String r0 = ""
            return r0
    }
}
