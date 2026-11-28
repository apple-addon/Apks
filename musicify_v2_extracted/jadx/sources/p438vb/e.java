package p438vb;

import D1.v;
import Gj.A;
import Gj.C1150b;
import Gj.w;
import J3.C1334e;
import J3.C1344j;
import android.os.Build;
import android.util.Base64;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import java.util.Locale;
import kotlin.jvm.internal.l;
import p020ai.r;
import p129fi.a;
import p400tb.c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class e {
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public static final Object a(c.a aVar, String str, String str2, p150gi.c cVar) {
        d dVar;
        if (cVar instanceof d) {
            dVar = (d) cVar;
            int i10 = dVar.f77600d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar.f77600d = i10 - Integer.MIN_VALUE;
            } else {
                dVar = new d(cVar);
            }
        } else {
            dVar = new d(cVar);
        }
        Object objB = dVar.f77599c;
        a aVar2 = a.COROUTINE_SUSPENDED;
        int i11 = dVar.f77600d;
        if (i11 == 0) {
            r.b(objB);
            c cVar2 = c.f77592a;
            dVar.f77597a = aVar;
            dVar.f77598b = str2;
            dVar.f77600d = 1;
            objB = cVar2.b(str, dVar);
            if (objB == aVar2) {
                return aVar2;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = dVar.f77598b;
            aVar = dVar.f77597a;
            r.b(objB);
        }
        String strA = (String) objB;
        if (str2 != null) {
            strA = C1334e.a(strA != null ? A.l0(strA, '/') : null, "/", str2);
        }
        if (strA != null) {
            aVar.f(strA);
        }
        aVar.f76190b = false;
        aVar.f76191c = false;
        aVar.f76192d = false;
        aVar.c("X-MMe-Client-Info", b());
        String country = Locale.getDefault().getCountry();
        if (country == null || country.length() == 0) {
            country = "US";
        }
        aVar.c("X-MMe-Country", country);
        aVar.c(AppleHeaderName.AcceptLanguage, c());
        return aVar;
    }

    public static final String b() {
        String strD = Oc.c.h().d();
        if (strD == null) {
            strD = "";
        }
        return C1344j.e("<", strD, "><Android; ", Build.VERSION.RELEASE, ";441323.1><com.apple.android.music>");
    }

    public static final String c() {
        String string = Locale.getDefault().toString();
        l.f(string, "toString(...)");
        String lowerCase = string.toLowerCase(Locale.ROOT);
        l.f(lowerCase, "toLowerCase(...)");
        return w.B(lowerCase, "_", "-");
    }

    public static final void d(c.a aVar, String authToken) {
        l.g(aVar, "<this>");
        l.g(authToken, "authToken");
        long jDsid = v.e().a().dsid();
        if (jDsid != 0) {
            byte[] bytes = (jDsid + ":" + authToken).getBytes(C1150b.f5517b);
            l.f(bytes, "getBytes(...)");
            aVar.c("Authorization", "Basic " + Base64.encodeToString(bytes, 2));
        }
    }
}
