package Ob;

import D1.v;
import J3.C1334e;
import android.os.Build;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements c {
    @Override // Ob.c
    public final String a(p243lb.a aVar) {
        String strA;
        aVar.b();
        aVar.l();
        aVar.h();
        String RELEASE = Build.VERSION.RELEASE;
        l.f(RELEASE, "RELEASE");
        if (RELEASE.length() > 0) {
            aVar.h();
            l.f(RELEASE, "RELEASE");
            strA = "Music/7.0.3 Android/".concat(RELEASE);
        } else {
            strA = "Music/7.0.3";
        }
        if (aVar.c().length() > 0) {
            strA = C1334e.a(strA, " model/", aVar.c());
        }
        if (aVar.m()) {
            String str = Build.BRAND;
            String str2 = Build.MANUFACTURER;
            if (str == null) {
                l.d(str2);
                str = str2;
            }
            strA = C1334e.a(strA, " brand/", str);
        }
        aVar.k();
        String str3 = strA + " build/1626";
        int iA = v.e().h().f64310a.a();
        if (iA == 0) {
            return str3;
        }
        return str3 + " (dt:" + iA + ")";
    }
}
