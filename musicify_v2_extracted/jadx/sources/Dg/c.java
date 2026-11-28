package Dg;

import android.text.TextUtils;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import java.io.Serializable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import p443vg.C6348c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Serializable f2866a;

    public c(String str, Mf.e eVar) {
        if (str == null) {
            throw new IllegalArgumentException("url must not be null.");
        }
        this.f2866a = str;
    }

    public static void a(Ag.a aVar, k kVar) {
        String str = kVar.f2890a;
        if (str != null) {
            aVar.c("X-CRASHLYTICS-GOOGLE-APP-ID", str);
        }
        aVar.c("X-CRASHLYTICS-API-CLIENT-TYPE", "android");
        aVar.c("X-CRASHLYTICS-API-CLIENT-VERSION", "19.4.1");
        aVar.c("Accept", AppleHeaderName.ContentTypeApplicationJson);
        String str2 = kVar.f2891b;
        if (str2 != null) {
            aVar.c("X-CRASHLYTICS-DEVICE-MODEL", str2);
        }
        String str3 = kVar.f2892c;
        if (str3 != null) {
            aVar.c("X-CRASHLYTICS-OS-BUILD-VERSION", str3);
        }
        String str4 = kVar.f2893d;
        if (str4 != null) {
            aVar.c("X-CRASHLYTICS-OS-DISPLAY-VERSION", str4);
        }
        String str5 = ((C6348c) kVar.f2894e.c()).f77805a;
        if (str5 != null) {
            aVar.c("X-CRASHLYTICS-INSTALLATION-ID", str5);
        }
    }

    public static HashMap b(k kVar) {
        HashMap map = new HashMap();
        map.put("build_version", kVar.f2897h);
        map.put("display_version", kVar.f2896g);
        map.put("source", Integer.toString(kVar.f2898i));
        String str = kVar.f2895f;
        if (!TextUtils.isEmpty(str)) {
            map.put("instance", str);
        }
        return map;
    }

    public static String c(int i10, int i11, String str) {
        return i10 + '-' + i11 + '-' + str;
    }

    public c() {
        this.f2866a = new LinkedHashMap();
    }
}
