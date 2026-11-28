package p371Re;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import java.lang.reflect.InvocationTargetException;
import ne.C20856m;
import p899ue.C23514c;

/* JADX INFO: renamed from: Re.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5296j extends C5364u1 {

    /* JADX INFO: renamed from: b */
    public Boolean f18128b;

    /* JADX INFO: renamed from: c */
    public String f18129c;

    /* JADX INFO: renamed from: d */
    public InterfaceC5308l f18130d;

    /* JADX INFO: renamed from: e */
    public Boolean f18131e;

    /* JADX INFO: renamed from: h */
    public final double m7737h(String str, C5202S<Double> c5202s) {
        if (TextUtils.isEmpty(str)) {
            return c5202s.m7600a(null).doubleValue();
        }
        String strMo7444c = this.f18130d.mo7444c(str, c5202s.f17846a);
        if (TextUtils.isEmpty(strMo7444c)) {
            return c5202s.m7600a(null).doubleValue();
        }
        try {
            return c5202s.m7600a(Double.valueOf(Double.parseDouble(strMo7444c))).doubleValue();
        } catch (NumberFormatException unused) {
            return c5202s.m7600a(null).doubleValue();
        }
    }

    /* JADX INFO: renamed from: i */
    public final String m7738i(String str) {
        try {
            String str2 = (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, str, "");
            C20856m.m27427h(str2);
            return str2;
        } catch (ClassNotFoundException e10) {
            mo7589j().f18224f.m7867a(e10, "Could not find SystemProperties class");
            return "";
        } catch (IllegalAccessException e11) {
            mo7589j().f18224f.m7867a(e11, "Could not access SystemProperties.get()");
            return "";
        } catch (NoSuchMethodException e12) {
            mo7589j().f18224f.m7867a(e12, "Could not find SystemProperties.get() method");
            return "";
        } catch (InvocationTargetException e13) {
            mo7589j().f18224f.m7867a(e13, "SystemProperties.get() threw an exception");
            return "";
        }
    }

    /* JADX INFO: renamed from: l */
    public final Bundle m7739l() {
        C5198R0 c5198r0 = this.f18376a;
        try {
            if (c5198r0.f17811a.getPackageManager() == null) {
                mo7589j().f18224f.m7868b("Failed to load metadata: PackageManager is null");
                return null;
            }
            ApplicationInfo applicationInfoM29835a = C23514c.m29838a(c5198r0.f17811a).m29835a(128, c5198r0.f17811a.getPackageName());
            if (applicationInfoM29835a != null) {
                return applicationInfoM29835a.metaData;
            }
            mo7589j().f18224f.m7868b("Failed to load metadata: ApplicationInfo is null");
            return null;
        } catch (PackageManager.NameNotFoundException e10) {
            mo7589j().f18224f.m7867a(e10, "Failed to load metadata: Package name not found");
            return null;
        }
    }

    /* JADX INFO: renamed from: m */
    public final int m7740m(String str, C5202S<Integer> c5202s) {
        if (TextUtils.isEmpty(str)) {
            return c5202s.m7600a(null).intValue();
        }
        String strMo7444c = this.f18130d.mo7444c(str, c5202s.f17846a);
        if (TextUtils.isEmpty(strMo7444c)) {
            return c5202s.m7600a(null).intValue();
        }
        try {
            return c5202s.m7600a(Integer.valueOf(Integer.parseInt(strMo7444c))).intValue();
        } catch (NumberFormatException unused) {
            return c5202s.m7600a(null).intValue();
        }
    }

    /* JADX INFO: renamed from: n */
    public final long m7741n(String str, C5202S<Long> c5202s) {
        if (TextUtils.isEmpty(str)) {
            return c5202s.m7600a(null).longValue();
        }
        String strMo7444c = this.f18130d.mo7444c(str, c5202s.f17846a);
        if (TextUtils.isEmpty(strMo7444c)) {
            return c5202s.m7600a(null).longValue();
        }
        try {
            return c5202s.m7600a(Long.valueOf(Long.parseLong(strMo7444c))).longValue();
        } catch (NumberFormatException unused) {
            return c5202s.m7600a(null).longValue();
        }
    }

    /* JADX INFO: renamed from: o */
    public final EnumC5115A1 m7742o(String str, boolean z10) {
        Object obj;
        C20856m.m27424e(str);
        Bundle bundleM7739l = m7739l();
        if (bundleM7739l == null) {
            mo7589j().f18224f.m7868b("Failed to load metadata: Metadata bundle is null");
            obj = null;
        } else {
            obj = bundleM7739l.get(str);
        }
        if (obj == null) {
            return EnumC5115A1.UNINITIALIZED;
        }
        if (Boolean.TRUE.equals(obj)) {
            return EnumC5115A1.GRANTED;
        }
        if (Boolean.FALSE.equals(obj)) {
            return EnumC5115A1.DENIED;
        }
        if (z10 && "eu_consent_policy".equals(obj)) {
            return EnumC5115A1.POLICY;
        }
        mo7589j().f18227j.m7867a(str, "Invalid manifest metadata for");
        return EnumC5115A1.UNINITIALIZED;
    }

    /* JADX INFO: renamed from: p */
    public final String m7743p(String str, C5202S<String> c5202s) {
        return TextUtils.isEmpty(str) ? c5202s.m7600a(null) : c5202s.m7600a(this.f18130d.mo7444c(str, c5202s.f17846a));
    }

    /* JADX INFO: renamed from: q */
    public final Boolean m7744q(String str) {
        C20856m.m27424e(str);
        Bundle bundleM7739l = m7739l();
        if (bundleM7739l == null) {
            mo7589j().f18224f.m7868b("Failed to load metadata: Metadata bundle is null");
            return null;
        }
        if (bundleM7739l.containsKey(str)) {
            return Boolean.valueOf(bundleM7739l.getBoolean(str));
        }
        return null;
    }

    /* JADX INFO: renamed from: r */
    public final boolean m7745r(String str, C5202S<Boolean> c5202s) {
        if (TextUtils.isEmpty(str)) {
            return c5202s.m7600a(null).booleanValue();
        }
        String strMo7444c = this.f18130d.mo7444c(str, c5202s.f17846a);
        return TextUtils.isEmpty(strMo7444c) ? c5202s.m7600a(null).booleanValue() : c5202s.m7600a(Boolean.valueOf("1".equals(strMo7444c))).booleanValue();
    }

    /* JADX INFO: renamed from: s */
    public final boolean m7746s(String str) {
        return "1".equals(this.f18130d.mo7444c(str, "measurement.event_sampling_enabled"));
    }

    /* JADX INFO: renamed from: t */
    public final boolean m7747t() {
        Boolean boolM7744q = m7744q("google_analytics_automatic_screen_reporting_enabled");
        return boolM7744q == null || boolM7744q.booleanValue();
    }

    /* JADX INFO: renamed from: u */
    public final boolean m7748u() {
        if (this.f18128b == null) {
            Boolean boolM7744q = m7744q("app_measurement_lite");
            this.f18128b = boolM7744q;
            if (boolM7744q == null) {
                this.f18128b = Boolean.FALSE;
            }
        }
        return this.f18128b.booleanValue() || !this.f18376a.f17819e;
    }
}
