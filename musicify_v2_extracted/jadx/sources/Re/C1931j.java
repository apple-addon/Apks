package Re;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import java.lang.reflect.InvocationTargetException;
import p283ne.C5538m;

/* JADX INFO: renamed from: Re.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1931j extends C1987u1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Boolean f17896b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f17897c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public InterfaceC1941l f17898d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Boolean f17899e;

    public final double h(String str, S<Double> s10) {
        if (TextUtils.isEmpty(str)) {
            return s10.a(null).doubleValue();
        }
        String strC = this.f17898d.c(str, s10.f17617a);
        if (TextUtils.isEmpty(strC)) {
            return s10.a(null).doubleValue();
        }
        try {
            return s10.a(Double.valueOf(Double.parseDouble(strC))).doubleValue();
        } catch (NumberFormatException unused) {
            return s10.a(null).doubleValue();
        }
    }

    public final String i(String str) {
        try {
            String str2 = (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, str, "");
            C5538m.h(str2);
            return str2;
        } catch (ClassNotFoundException e10) {
            j().f17991f.a(e10, "Could not find SystemProperties class");
            return "";
        } catch (IllegalAccessException e11) {
            j().f17991f.a(e11, "Could not access SystemProperties.get()");
            return "";
        } catch (NoSuchMethodException e12) {
            j().f17991f.a(e12, "Could not find SystemProperties.get() method");
            return "";
        } catch (InvocationTargetException e13) {
            j().f17991f.a(e13, "SystemProperties.get() threw an exception");
            return "";
        }
    }

    public final Bundle l() {
        R0 r10 = this.f18141a;
        try {
            if (r10.f17583a.getPackageManager() == null) {
                j().f17991f.b("Failed to load metadata: PackageManager is null");
                return null;
            }
            ApplicationInfo applicationInfoA = p423ue.c.a(r10.f17583a).a(128, r10.f17583a.getPackageName());
            if (applicationInfoA != null) {
                return applicationInfoA.metaData;
            }
            j().f17991f.b("Failed to load metadata: ApplicationInfo is null");
            return null;
        } catch (PackageManager.NameNotFoundException e10) {
            j().f17991f.a(e10, "Failed to load metadata: Package name not found");
            return null;
        }
    }

    public final int m(String str, S<Integer> s10) {
        if (TextUtils.isEmpty(str)) {
            return s10.a(null).intValue();
        }
        String strC = this.f17898d.c(str, s10.f17617a);
        if (TextUtils.isEmpty(strC)) {
            return s10.a(null).intValue();
        }
        try {
            return s10.a(Integer.valueOf(Integer.parseInt(strC))).intValue();
        } catch (NumberFormatException unused) {
            return s10.a(null).intValue();
        }
    }

    public final long n(String str, S<Long> s10) {
        if (TextUtils.isEmpty(str)) {
            return s10.a(null).longValue();
        }
        String strC = this.f17898d.c(str, s10.f17617a);
        if (TextUtils.isEmpty(strC)) {
            return s10.a(null).longValue();
        }
        try {
            return s10.a(Long.valueOf(Long.parseLong(strC))).longValue();
        } catch (NumberFormatException unused) {
            return s10.a(null).longValue();
        }
    }

    public final A1 o(String str, boolean z10) {
        Object obj;
        C5538m.e(str);
        Bundle bundleL = l();
        if (bundleL == null) {
            j().f17991f.b("Failed to load metadata: Metadata bundle is null");
            obj = null;
        } else {
            obj = bundleL.get(str);
        }
        if (obj == null) {
            return A1.UNINITIALIZED;
        }
        if (Boolean.TRUE.equals(obj)) {
            return A1.GRANTED;
        }
        if (Boolean.FALSE.equals(obj)) {
            return A1.DENIED;
        }
        if (z10 && "eu_consent_policy".equals(obj)) {
            return A1.POLICY;
        }
        j().f17994j.a(str, "Invalid manifest metadata for");
        return A1.UNINITIALIZED;
    }

    public final String p(String str, S<String> s10) {
        return TextUtils.isEmpty(str) ? s10.a(null) : s10.a(this.f17898d.c(str, s10.f17617a));
    }

    public final Boolean q(String str) {
        C5538m.e(str);
        Bundle bundleL = l();
        if (bundleL == null) {
            j().f17991f.b("Failed to load metadata: Metadata bundle is null");
            return null;
        }
        if (bundleL.containsKey(str)) {
            return Boolean.valueOf(bundleL.getBoolean(str));
        }
        return null;
    }

    public final boolean r(String str, S<Boolean> s10) {
        if (TextUtils.isEmpty(str)) {
            return s10.a(null).booleanValue();
        }
        String strC = this.f17898d.c(str, s10.f17617a);
        return TextUtils.isEmpty(strC) ? s10.a(null).booleanValue() : s10.a(Boolean.valueOf("1".equals(strC))).booleanValue();
    }

    public final boolean s(String str) {
        return "1".equals(this.f17898d.c(str, "measurement.event_sampling_enabled"));
    }

    public final boolean t() {
        Boolean boolQ = q("google_analytics_automatic_screen_reporting_enabled");
        return boolQ == null || boolQ.booleanValue();
    }

    public final boolean u() {
        if (this.f17896b == null) {
            Boolean boolQ = q("app_measurement_lite");
            this.f17896b = boolQ;
            if (boolQ == null) {
                this.f17896b = Boolean.FALSE;
            }
        }
        return this.f17896b.booleanValue() || !this.f18141a.f17591e;
    }
}
