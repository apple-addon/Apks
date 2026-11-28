package lb;

import ai.C8535l;
import ai.C8543t;
import android.content.Context;
import com.apple.android.music.metrics.C13335f;
import com.apple.applemediaservices.onboardingkit.p587ui.BuildConfig;
import java.io.File;
import java.io.IOException;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p064Ck.C0681b0;
import p170I.C2141q0;
import p305Ob.C4439a;
import p305Ob.C4440b;
import p305Ob.InterfaceC4441c;
import p306Oc.C4446c;
import p655g7.C18684b;
import p766mb.C20602b;
import p766mb.InterfaceC20601a;
import p779nb.AbstractC20779a;

/* JADX INFO: renamed from: lb.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C20306a {

    /* JADX INFO: renamed from: f */
    public static C20306a f65929f;

    /* JADX INFO: renamed from: a */
    public C0681b0 f65930a;

    /* JADX INFO: renamed from: b */
    public C18684b f65931b;

    /* JADX INFO: renamed from: c */
    public C13335f f65932c;

    /* JADX INFO: renamed from: d */
    public C20602b f65933d;

    /* JADX INFO: renamed from: e */
    public final C8543t f65934e = C8535l.m11031b(new C2141q0(this, 12));

    public C20306a() {
        System.loadLibrary("storeapi");
    }

    /* JADX INFO: renamed from: j */
    public static String m26775j() {
        InterfaceC4441c c4439a;
        C4446c.m6770h().m26777b();
        String lowerCase = "Music".toLowerCase(Locale.ROOT);
        C19981l.m26524f(lowerCase, "toLowerCase(...)");
        if (lowerCase.equals(BuildConfig.FLAVOR)) {
            c4439a = new C4440b();
        } else {
            if (!lowerCase.equals("music")) {
                C4446c.m6770h().m26777b();
                throw new RuntimeException("Unknown client identifier Music");
            }
            c4439a = new C4439a();
        }
        synchronized (C19965G.f64588a.mo26494b(C20306a.class)) {
            try {
                if (f65929f == null) {
                    f65929f = new C20306a();
                }
                Unit unit = Unit.f64582a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        C20306a c20306a = f65929f;
        if (c20306a != null) {
            return c4439a.mo6758a(c20306a);
        }
        C19981l.m26531m("sEnvironmentInstance");
        throw null;
    }

    /* JADX INFO: renamed from: a */
    public final C0681b0 m26776a() {
        C0681b0 c0681b0 = this.f65930a;
        if (c0681b0 != null) {
            return c0681b0;
        }
        C19981l.m26531m("applicationConnector");
        throw null;
    }

    /* JADX INFO: renamed from: b */
    public final String m26777b() {
        if (this.f65930a != null) {
            return "Music";
        }
        C19981l.m26531m("applicationConnector");
        throw null;
    }

    /* JADX INFO: renamed from: c */
    public final String m26778c() throws IOException {
        String strM26779d = m26779d();
        C19981l.m26522d(strM26779d);
        StringBuilder sb2 = new StringBuilder();
        int length = strM26779d.length();
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = strM26779d.charAt(i10);
            if (Character.isLetterOrDigit(cCharAt)) {
                sb2.append(cCharAt);
            }
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: d */
    public final String m26779d() {
        C0681b0 c0681b0 = this.f65930a;
        if (c0681b0 != null) {
            return c0681b0.m1277J0();
        }
        C19981l.m26531m("applicationConnector");
        throw null;
    }

    /* JADX INFO: renamed from: e */
    public final AbstractC20779a m26780e() {
        C18684b c18684b = this.f65931b;
        if (c18684b != null) {
            return c18684b;
        }
        C19981l.m26531m("dialogConnector");
        throw null;
    }

    /* JADX INFO: renamed from: f */
    public final InterfaceC20601a m26781f() {
        C20602b c20602b = this.f65933d;
        if (c20602b != null) {
            return c20602b;
        }
        C19981l.m26531m("internetConnectivityHelper");
        throw null;
    }

    /* JADX INFO: renamed from: g */
    public final String m26782g() {
        C0681b0 c0681b0 = this.f65930a;
        if (c0681b0 == null) {
            C19981l.m26531m("applicationConnector");
            throw null;
        }
        Locale locale = ((Context) c0681b0.f2300a).getResources().getConfiguration().getLocales().get(0);
        C19981l.m26522d(locale);
        String languageTag = locale.toLanguageTag();
        C19981l.m26524f(languageTag, "toLanguageTag(...)");
        return languageTag;
    }

    /* JADX INFO: renamed from: h */
    public final String m26783h() {
        if (this.f65930a != null) {
            return "Android";
        }
        C19981l.m26531m("applicationConnector");
        throw null;
    }

    /* JADX INFO: renamed from: i */
    public final File m26784i() {
        C0681b0 c0681b0 = this.f65930a;
        if (c0681b0 == null) {
            C19981l.m26531m("applicationConnector");
            throw null;
        }
        File filesDir = ((Context) c0681b0.f2300a).getFilesDir();
        C19981l.m26524f(filesDir, "getFilesDir(...)");
        return filesDir;
    }

    /* JADX INFO: renamed from: k */
    public final String m26785k() {
        if (this.f65930a != null) {
            return "1626";
        }
        C19981l.m26531m("applicationConnector");
        throw null;
    }

    /* JADX INFO: renamed from: l */
    public final String m26786l() {
        if (this.f65930a != null) {
            return "7.0.3";
        }
        C19981l.m26531m("applicationConnector");
        throw null;
    }

    /* JADX INFO: renamed from: m */
    public final boolean m26787m() {
        C0681b0 c0681b0 = this.f65930a;
        if (c0681b0 != null) {
            return ((Context) c0681b0.f2300a).getPackageManager().hasSystemFeature("android.hardware.type.automotive");
        }
        C19981l.m26531m("applicationConnector");
        throw null;
    }

    /* JADX INFO: renamed from: n */
    public final boolean m26788n() {
        if (this.f65930a != null) {
            return false;
        }
        C19981l.m26531m("applicationConnector");
        throw null;
    }
}
