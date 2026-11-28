package p082Dg;

import android.text.TextUtils;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import java.io.Serializable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import p016Ag.C0133a;
import p268Mf.C3725e;
import vg.C23784c;

/* JADX INFO: renamed from: Dg.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0859c {

    /* JADX INFO: renamed from: a */
    public final Serializable f2868a;

    public C0859c(String str, C3725e c3725e) {
        if (str == null) {
            throw new IllegalArgumentException("url must not be null.");
        }
        this.f2868a = str;
    }

    /* JADX INFO: renamed from: a */
    public static void m1520a(C0133a c0133a, C0867k c0867k) {
        String str = c0867k.f2892a;
        if (str != null) {
            c0133a.m309c("X-CRASHLYTICS-GOOGLE-APP-ID", str);
        }
        c0133a.m309c("X-CRASHLYTICS-API-CLIENT-TYPE", "android");
        c0133a.m309c("X-CRASHLYTICS-API-CLIENT-VERSION", "19.4.1");
        c0133a.m309c("Accept", AppleHeaderName.ContentTypeApplicationJson);
        String str2 = c0867k.f2893b;
        if (str2 != null) {
            c0133a.m309c("X-CRASHLYTICS-DEVICE-MODEL", str2);
        }
        String str3 = c0867k.f2894c;
        if (str3 != null) {
            c0133a.m309c("X-CRASHLYTICS-OS-BUILD-VERSION", str3);
        }
        String str4 = c0867k.f2895d;
        if (str4 != null) {
            c0133a.m309c("X-CRASHLYTICS-OS-DISPLAY-VERSION", str4);
        }
        String str5 = ((C23784c) c0867k.f2896e.m30133c()).f79567a;
        if (str5 != null) {
            c0133a.m309c("X-CRASHLYTICS-INSTALLATION-ID", str5);
        }
    }

    /* JADX INFO: renamed from: b */
    public static HashMap m1521b(C0867k c0867k) {
        HashMap map = new HashMap();
        map.put("build_version", c0867k.f2899h);
        map.put("display_version", c0867k.f2898g);
        map.put("source", Integer.toString(c0867k.f2900i));
        String str = c0867k.f2897f;
        if (!TextUtils.isEmpty(str)) {
            map.put("instance", str);
        }
        return map;
    }

    /* JADX INFO: renamed from: c */
    public static String m1522c(int i10, int i11, String str) {
        return i10 + '-' + i11 + '-' + str;
    }

    public C0859c() {
        this.f2868a = new LinkedHashMap();
    }
}
