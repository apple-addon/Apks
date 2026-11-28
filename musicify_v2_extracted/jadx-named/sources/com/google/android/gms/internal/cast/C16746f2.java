package com.google.android.gms.internal.cast;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import com.apple.android.music.playback.C13449BR;
import com.google.android.gms.cast.CastDevice;
import ge.C18732b;
import ge.C18734d;
import ne.C20856m;
import p371Re.RunnableC5363u0;
import p582ce.C10309b;
import p582ce.C10312e;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.f2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16746f2 {

    /* JADX INFO: renamed from: j */
    public static final C18732b f54563j = new C18732b("ApplicationAnalytics", null);

    /* JADX INFO: renamed from: a */
    public final C16889v1 f54564a;

    /* JADX INFO: renamed from: b */
    public final BinderC16531F f54565b;

    /* JADX INFO: renamed from: c */
    public final C16542G2 f54566c;

    /* JADX INFO: renamed from: f */
    public final SharedPreferences f54569f;

    /* JADX INFO: renamed from: g */
    public C16872t2 f54570g;

    /* JADX INFO: renamed from: h */
    public C10312e f54571h;

    /* JADX INFO: renamed from: i */
    public boolean f54572i;

    /* JADX INFO: renamed from: e */
    public final HandlerC16861s0 f54568e = new HandlerC16861s0(Looper.getMainLooper());

    /* JADX INFO: renamed from: d */
    public final RunnableC5363u0 f54567d = new RunnableC5363u0(this, 2);

    public C16746f2(SharedPreferences sharedPreferences, C16889v1 c16889v1, BinderC16531F binderC16531F, Bundle bundle, String str) {
        this.f54569f = sharedPreferences;
        this.f54564a = c16889v1;
        this.f54565b = binderC16531F;
        this.f54566c = new C16542G2(str, bundle);
    }

    /* JADX INFO: renamed from: a */
    public final void m20535a() {
        C16872t2 c16872t2 = this.f54570g;
        c16872t2.getClass();
        SharedPreferences sharedPreferences = this.f54569f;
        if (sharedPreferences == null) {
            return;
        }
        C16872t2.f54732q.m24856a("Save the ApplicationAnalyticsSession to SharedPreferences %s", sharedPreferences);
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putString("application_id", c16872t2.f54735b);
        editorEdit.putString("receiver_metrics_id", c16872t2.f54736c);
        editorEdit.putLong("analytics_session_id", c16872t2.f54737d);
        editorEdit.putInt("event_sequence_number", c16872t2.f54738e);
        editorEdit.putString("receiver_session_id", c16872t2.f54739f);
        editorEdit.putInt("device_capabilities", c16872t2.f54740g);
        editorEdit.putString("device_model_name", c16872t2.f54741h);
        editorEdit.putString("manufacturer", c16872t2.f54742i);
        editorEdit.putString("product_name", c16872t2.f54743j);
        editorEdit.putString("build_type", c16872t2.f54744k);
        editorEdit.putString("cast_build_version", c16872t2.f54745l);
        editorEdit.putString("system_build_number", c16872t2.f54746m);
        editorEdit.putInt("device_category", c16872t2.f54747n);
        editorEdit.putInt("analytics_session_start_type", c16872t2.f54749p);
        editorEdit.putBoolean("is_output_switcher_enabled", c16872t2.f54748o);
        editorEdit.apply();
    }

    /* JADX INFO: renamed from: b */
    public final void m20536b(int i10) {
        f54563j.m24856a("log session ended with error = %d", Integer.valueOf(i10));
        m20539e();
        this.f54564a.m20706a(this.f54566c.m20388a(this.f54570g, i10), C13449BR.isGreyedOut);
        this.f54568e.removeCallbacks(this.f54567d);
        if (this.f54572i) {
            return;
        }
        this.f54570g = null;
    }

    /* JADX INFO: renamed from: c */
    public final void m20537c() {
        HandlerC16861s0 handlerC16861s0 = this.f54568e;
        C20856m.m27427h(handlerC16861s0);
        RunnableC5363u0 runnableC5363u0 = this.f54567d;
        C20856m.m27427h(runnableC5363u0);
        handlerC16861s0.postDelayed(runnableC5363u0, 300000L);
    }

    /* JADX INFO: renamed from: d */
    public final void m20538d() {
        f54563j.m24856a("Create a new ApplicationAnalyticsSession based on CastSession", new Object[0]);
        C16872t2 c16872t2 = new C16872t2(this.f54565b);
        C16872t2.f54733r++;
        this.f54570g = c16872t2;
        C10312e c10312e = this.f54571h;
        c16872t2.f54748o = c10312e != null && c10312e.f37843g.m20474A();
        C16872t2 c16872t3 = this.f54570g;
        C20856m.m27427h(c16872t3);
        C18732b c18732b = C10309b.f37800n;
        C20856m.m27423d("Must be called from the main thread.");
        C10309b c10309b = C10309b.f37802p;
        C20856m.m27427h(c10309b);
        C20856m.m27423d("Must be called from the main thread.");
        c16872t3.f54735b = c10309b.f37807e.f37824a;
        C10312e c10312e2 = this.f54571h;
        CastDevice castDeviceM14792j = c10312e2 == null ? null : c10312e2.m14792j();
        if (castDeviceM14792j != null) {
            m20540f(castDeviceM14792j);
        }
        C16872t2 c16872t4 = this.f54570g;
        C20856m.m27427h(c16872t4);
        C10312e c10312e3 = this.f54571h;
        c16872t4.f54749p = c10312e3 != null ? c10312e3.m14801i() : 0;
        C20856m.m27427h(this.f54570g);
    }

    /* JADX INFO: renamed from: e */
    public final void m20539e() {
        if (!m20541g()) {
            f54563j.m24858c("The analyticsSession should not be null for logging. Create a dummy one.", new Object[0]);
            m20538d();
            return;
        }
        C10312e c10312e = this.f54571h;
        CastDevice castDeviceM14792j = c10312e != null ? c10312e.m14792j() : null;
        if (castDeviceM14792j != null && !TextUtils.equals(this.f54570g.f54736c, castDeviceM14792j.f54192x)) {
            m20540f(castDeviceM14792j);
        }
        C20856m.m27427h(this.f54570g);
    }

    /* JADX INFO: renamed from: f */
    public final void m20540f(CastDevice castDevice) {
        C16872t2 c16872t2 = this.f54570g;
        if (c16872t2 == null) {
            return;
        }
        c16872t2.f54736c = castDevice.f54192x;
        c16872t2.f54740g = castDevice.f54189j.f60283a;
        c16872t2.f54741h = castDevice.f54185e;
        c16872t2.f54747n = castDevice.m20335d0();
        C18734d c18734dM20334b0 = castDevice.m20334b0();
        if (c18734dM20334b0 != null) {
            String str = c18734dM20334b0.f60335d;
            if (str != null) {
                c16872t2.f54742i = str;
            }
            String str2 = c18734dM20334b0.f60336e;
            if (str2 != null) {
                c16872t2.f54743j = str2;
            }
            String str3 = c18734dM20334b0.f60337f;
            if (str3 != null) {
                c16872t2.f54744k = str3;
            }
            String str4 = c18734dM20334b0.f60338g;
            if (str4 != null) {
                c16872t2.f54745l = str4;
            }
            String str5 = c18734dM20334b0.f60339h;
            if (str5 != null) {
                c16872t2.f54746m = str5;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final boolean m20541g() {
        String str;
        C16872t2 c16872t2 = this.f54570g;
        C18732b c18732b = f54563j;
        if (c16872t2 == null) {
            c18732b.m24856a("The analytics session is null when matching with application ID.", new Object[0]);
            return false;
        }
        C18732b c18732b2 = C10309b.f37800n;
        C20856m.m27423d("Must be called from the main thread.");
        C10309b c10309b = C10309b.f37802p;
        C20856m.m27427h(c10309b);
        C20856m.m27423d("Must be called from the main thread.");
        String str2 = c10309b.f37807e.f37824a;
        if (str2 == null || (str = this.f54570g.f54735b) == null || !TextUtils.equals(str, str2)) {
            c18732b.m24856a("The analytics session doesn't match the application ID %s", str2);
            return false;
        }
        C20856m.m27427h(this.f54570g);
        return true;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m20542h(String str) {
        String str2;
        if (!m20541g()) {
            return false;
        }
        C20856m.m27427h(this.f54570g);
        if (str != null && (str2 = this.f54570g.f54739f) != null && TextUtils.equals(str2, str)) {
            return true;
        }
        f54563j.m24856a("The analytics session doesn't match the receiver session ID %s.", str);
        return false;
    }
}
