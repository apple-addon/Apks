package com.apple.android.music.commerce.jsinterface.app;

import O2.e;
import O2.h;
import android.content.Context;
import android.webkit.JavascriptInterface;
import com.apple.android.music.AppleMusicApplication;
import kotlin.jvm.internal.l;
import p202ja.I0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class LocalStorage {
    private static LocalStorage instance;
    private final Context context;

    private LocalStorage(Context context) {
        this.context = context;
    }

    public static LocalStorage newInstance(Context context) {
        if (instance == null) {
            instance = new LocalStorage(context);
        }
        return instance;
    }

    @JavascriptInterface
    public String getItem(String name) {
        I0 i10 = I0.f60480a;
        l.g(name, "name");
        return I0.b(h.d(name));
    }

    @JavascriptInterface
    public void setItem(String name, String str) {
        I0 i10 = I0.f60480a;
        l.g(name, "name");
        e.a<String> aVarD = h.d(name);
        I0.f60480a.getClass();
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        AppleMusicApplication.a.c().e().h(aVarD, str);
    }
}
