package p243lb;

import Ck.b0;
import I.C1260q0;
import Ob.c;
import android.content.Context;
import com.apple.android.music.metrics.f;
import com.apple.applemediaservices.onboardingkit.ui.BuildConfig;
import java.io.File;
import java.io.IOException;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.internal.G;
import p020ai.l;
import p020ai.t;
import p139g7.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static a f64288f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b0 f64289a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public b f64290b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public f f64291c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p262mb.b f64292d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final t f64293e = l.b(new C1260q0(this, 12));

    public a() {
        System.loadLibrary("storeapi");
    }

    public static String j() {
        c aVar;
        Oc.c.h().b();
        String lowerCase = "Music".toLowerCase(Locale.ROOT);
        kotlin.jvm.internal.l.f(lowerCase, "toLowerCase(...)");
        if (lowerCase.equals(BuildConfig.FLAVOR)) {
            aVar = new Ob.b();
        } else {
            if (!lowerCase.equals("music")) {
                Oc.c.h().b();
                throw new RuntimeException("Unknown client identifier Music");
            }
            aVar = new Ob.a();
        }
        synchronized (G.f62970a.b(a.class)) {
            try {
                if (f64288f == null) {
                    f64288f = new a();
                }
                Unit unit = Unit.f62964a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        a aVar2 = f64288f;
        if (aVar2 != null) {
            return aVar.a(aVar2);
        }
        kotlin.jvm.internal.l.m("sEnvironmentInstance");
        throw null;
    }

    public final b0 a() {
        b0 b0Var = this.f64289a;
        if (b0Var != null) {
            return b0Var;
        }
        kotlin.jvm.internal.l.m("applicationConnector");
        throw null;
    }

    public final String b() {
        if (this.f64289a != null) {
            return "Music";
        }
        kotlin.jvm.internal.l.m("applicationConnector");
        throw null;
    }

    public final String c() throws IOException {
        String strD = d();
        kotlin.jvm.internal.l.d(strD);
        StringBuilder sb2 = new StringBuilder();
        int length = strD.length();
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = strD.charAt(i10);
            if (Character.isLetterOrDigit(cCharAt)) {
                sb2.append(cCharAt);
            }
        }
        return sb2.toString();
    }

    public final String d() {
        b0 b0Var = this.f64289a;
        if (b0Var != null) {
            return b0Var.J0();
        }
        kotlin.jvm.internal.l.m("applicationConnector");
        throw null;
    }

    public final p280nb.a e() {
        b bVar = this.f64290b;
        if (bVar != null) {
            return bVar;
        }
        kotlin.jvm.internal.l.m("dialogConnector");
        throw null;
    }

    public final p262mb.a f() {
        p262mb.b bVar = this.f64292d;
        if (bVar != null) {
            return bVar;
        }
        kotlin.jvm.internal.l.m("internetConnectivityHelper");
        throw null;
    }

    public final String g() {
        b0 b0Var = this.f64289a;
        if (b0Var == null) {
            kotlin.jvm.internal.l.m("applicationConnector");
            throw null;
        }
        Locale locale = ((Context) b0Var.f2301a).getResources().getConfiguration().getLocales().get(0);
        kotlin.jvm.internal.l.d(locale);
        String languageTag = locale.toLanguageTag();
        kotlin.jvm.internal.l.f(languageTag, "toLanguageTag(...)");
        return languageTag;
    }

    public final String h() {
        if (this.f64289a != null) {
            return "Android";
        }
        kotlin.jvm.internal.l.m("applicationConnector");
        throw null;
    }

    public final File i() {
        b0 b0Var = this.f64289a;
        if (b0Var == null) {
            kotlin.jvm.internal.l.m("applicationConnector");
            throw null;
        }
        File filesDir = ((Context) b0Var.f2301a).getFilesDir();
        kotlin.jvm.internal.l.f(filesDir, "getFilesDir(...)");
        return filesDir;
    }

    public final String k() {
        if (this.f64289a != null) {
            return "1626";
        }
        kotlin.jvm.internal.l.m("applicationConnector");
        throw null;
    }

    public final String l() {
        if (this.f64289a != null) {
            return "7.0.3";
        }
        kotlin.jvm.internal.l.m("applicationConnector");
        throw null;
    }

    public final boolean m() {
        b0 b0Var = this.f64289a;
        if (b0Var != null) {
            return ((Context) b0Var.f2301a).getPackageManager().hasSystemFeature("android.hardware.type.automotive");
        }
        kotlin.jvm.internal.l.m("applicationConnector");
        throw null;
    }

    public final boolean n() {
        if (this.f64289a != null) {
            return false;
        }
        kotlin.jvm.internal.l.m("applicationConnector");
        throw null;
    }
}
