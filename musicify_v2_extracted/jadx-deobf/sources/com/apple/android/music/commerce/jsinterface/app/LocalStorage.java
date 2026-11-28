package com.apple.android.music.commerce.jsinterface.app;

import android.content.Context;
import android.webkit.JavascriptInterface;
import com.apple.android.music.AppleMusicApplication;
import kotlin.jvm.internal.C19981l;
import p296O2.AbstractC4310e;
import p296O2.C4313h;
import p712ja.C19382I0;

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
        C19382I0 c19382i0 = C19382I0.f62053a;
        C19981l.m26525g(name, "name");
        return C19382I0.m25685b(C4313h.m6545d(name));
    }

    @JavascriptInterface
    public void setItem(String name, String str) {
        C19382I0 c19382i0 = C19382I0.f62053a;
        C19981l.m26525g(name, "name");
        AbstractC4310e.a<String> aVarM6545d = C4313h.m6545d(name);
        C19382I0.f62053a.getClass();
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        AppleMusicApplication.C10541a.m15195c().m15187e().m25683h(aVarM6545d, str);
    }
}
