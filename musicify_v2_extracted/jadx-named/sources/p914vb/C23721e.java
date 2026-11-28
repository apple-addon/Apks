package p914vb;

import ai.C8541r;
import android.os.Build;
import android.util.Base64;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.util.Locale;
import kotlin.jvm.internal.C19981l;
import p067D1.C0767v;
import p149Gj.C1708A;
import p149Gj.C1711b;
import p149Gj.C1732w;
import p195J3.C2495e;
import p195J3.C2505j;
import p306Oc.C4446c;
import p883tb.AbstractC23310c;

/* JADX INFO: renamed from: vb.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C23721e {
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX INFO: renamed from: a */
    public static final Object m30074a(AbstractC23310c.a aVar, String str, String str2, AbstractC18775c abstractC18775c) {
        C23720d c23720d;
        if (abstractC18775c instanceof C23720d) {
            c23720d = (C23720d) abstractC18775c;
            int i10 = c23720d.f79359d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c23720d.f79359d = i10 - Integer.MIN_VALUE;
            } else {
                c23720d = new C23720d(abstractC18775c);
            }
        } else {
            c23720d = new C23720d(abstractC18775c);
        }
        Object objM30073b = c23720d.f79358c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c23720d.f79359d;
        if (i11 == 0) {
            C8541r.m11034b(objM30073b);
            C23719c c23719c = C23719c.f79351a;
            c23720d.f79356a = aVar;
            c23720d.f79357b = str2;
            c23720d.f79359d = 1;
            objM30073b = c23719c.m30073b(str, c23720d);
            if (objM30073b == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = c23720d.f79357b;
            aVar = c23720d.f79356a;
            C8541r.m11034b(objM30073b);
        }
        String strM3980a = (String) objM30073b;
        if (str2 != null) {
            strM3980a = C2495e.m3980a(strM3980a != null ? C1708A.m2881l0(strM3980a, '/') : null, "/", str2);
        }
        if (strM3980a != null) {
            aVar.m29623f(strM3980a);
        }
        aVar.f77935b = false;
        aVar.f77936c = false;
        aVar.f77937d = false;
        aVar.m29620c("X-MMe-Client-Info", m30075b());
        String country = Locale.getDefault().getCountry();
        if (country == null || country.length() == 0) {
            country = "US";
        }
        aVar.m29620c("X-MMe-Country", country);
        aVar.m29620c(AppleHeaderName.AcceptLanguage, m30076c());
        return aVar;
    }

    /* JADX INFO: renamed from: b */
    public static final String m30075b() {
        String strM26779d = C4446c.m6770h().m26779d();
        if (strM26779d == null) {
            strM26779d = "";
        }
        return C2505j.m3999e("<", strM26779d, "><Android; ", Build.VERSION.RELEASE, ";441323.1><com.apple.android.music>");
    }

    /* JADX INFO: renamed from: c */
    public static final String m30076c() {
        String string = Locale.getDefault().toString();
        C19981l.m26524f(string, "toString(...)");
        String lowerCase = string.toLowerCase(Locale.ROOT);
        C19981l.m26524f(lowerCase, "toLowerCase(...)");
        return C1732w.m2970B(lowerCase, "_", "-");
    }

    /* JADX INFO: renamed from: d */
    public static final void m30077d(AbstractC23310c.a aVar, String authToken) {
        C19981l.m26525g(aVar, "<this>");
        C19981l.m26525g(authToken, "authToken");
        long jDsid = C0767v.m1394e().m26791a().dsid();
        if (jDsid != 0) {
            byte[] bytes = (jDsid + ":" + authToken).getBytes(C1711b.f5563b);
            C19981l.m26524f(bytes, "getBytes(...)");
            aVar.m29620c("Authorization", "Basic " + Base64.encodeToString(bytes, 2));
        }
    }
}
