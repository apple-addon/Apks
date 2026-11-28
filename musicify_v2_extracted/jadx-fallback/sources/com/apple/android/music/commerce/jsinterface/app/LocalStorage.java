package com.apple.android.music.commerce.jsinterface.app;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class LocalStorage {
    private static com.apple.android.music.commerce.jsinterface.app.LocalStorage instance;
    private final android.content.Context context;

    private LocalStorage(android.content.Context r1) {
            r0 = this;
            r0.<init>()
            r0.context = r1
            return
    }

    public static com.apple.android.music.commerce.jsinterface.app.LocalStorage newInstance(android.content.Context r1) {
            com.apple.android.music.commerce.jsinterface.app.LocalStorage r0 = com.apple.android.music.commerce.jsinterface.app.LocalStorage.instance
            if (r0 != 0) goto Lb
            com.apple.android.music.commerce.jsinterface.app.LocalStorage r0 = new com.apple.android.music.commerce.jsinterface.app.LocalStorage
            r0.<init>(r1)
            com.apple.android.music.commerce.jsinterface.app.LocalStorage.instance = r0
        Lb:
            com.apple.android.music.commerce.jsinterface.app.LocalStorage r1 = com.apple.android.music.commerce.jsinterface.app.LocalStorage.instance
            return r1
    }

    @android.webkit.JavascriptInterface
    public java.lang.String getItem(java.lang.String r1) {
            r0 = this;
            ja.I0 r0 = p202ja.I0.f60480a
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r1, r0)
            O2.e$a r0 = O2.h.d(r1)
            java.lang.String r0 = p202ja.I0.b(r0)
            return r0
    }

    @android.webkit.JavascriptInterface
    public void setItem(java.lang.String r1, java.lang.String r2) {
            r0 = this;
            ja.I0 r0 = p202ja.I0.f60480a
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r1, r0)
            O2.e$a r0 = O2.h.d(r1)
            ja.I0 r1 = p202ja.I0.f60480a
            r1.getClass()
            com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.f37873Q
            com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.a.c()
            ja.E0 r1 = r1.e()
            r1.h(r0, r2)
            return
    }
}
