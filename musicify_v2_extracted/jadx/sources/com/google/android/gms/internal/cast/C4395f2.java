package com.google.android.gms.internal.cast;

import Re.RunnableC1986u0;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import com.apple.android.music.playback.BR;
import com.google.android.gms.cast.CastDevice;
import p060ce.C3202b;
import p060ce.C3205e;
import p146ge.C4993b;
import p146ge.C4995d;
import p283ne.C5538m;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.f2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4395f2 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final C4993b f53124j = new C4993b("ApplicationAnalytics", null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C4521v1 f53125a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final F f53126b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final G2 f53127c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final SharedPreferences f53130f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public C4506t2 f53131g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public C3205e f53132h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f53133i;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HandlerC4496s0 f53129e = new HandlerC4496s0(Looper.getMainLooper());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final RunnableC1986u0 f53128d = new RunnableC1986u0(this, 2);

    public C4395f2(SharedPreferences sharedPreferences, C4521v1 c4521v1, F f10, Bundle bundle, String str) {
        this.f53130f = sharedPreferences;
        this.f53125a = c4521v1;
        this.f53126b = f10;
        this.f53127c = new G2(str, bundle);
    }

    public final void a() {
        C4506t2 c4506t2 = this.f53131g;
        c4506t2.getClass();
        SharedPreferences sharedPreferences = this.f53130f;
        if (sharedPreferences == null) {
            return;
        }
        C4506t2.f53292q.a("Save the ApplicationAnalyticsSession to SharedPreferences %s", sharedPreferences);
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putString("application_id", c4506t2.f53295b);
        editorEdit.putString("receiver_metrics_id", c4506t2.f53296c);
        editorEdit.putLong("analytics_session_id", c4506t2.f53297d);
        editorEdit.putInt("event_sequence_number", c4506t2.f53298e);
        editorEdit.putString("receiver_session_id", c4506t2.f53299f);
        editorEdit.putInt("device_capabilities", c4506t2.f53300g);
        editorEdit.putString("device_model_name", c4506t2.f53301h);
        editorEdit.putString("manufacturer", c4506t2.f53302i);
        editorEdit.putString("product_name", c4506t2.f53303j);
        editorEdit.putString("build_type", c4506t2.f53304k);
        editorEdit.putString("cast_build_version", c4506t2.l);
        editorEdit.putString("system_build_number", c4506t2.f53305m);
        editorEdit.putInt("device_category", c4506t2.f53306n);
        editorEdit.putInt("analytics_session_start_type", c4506t2.f53308p);
        editorEdit.putBoolean("is_output_switcher_enabled", c4506t2.f53307o);
        editorEdit.apply();
    }

    public final void b(int i10) {
        f53124j.a("log session ended with error = %d", Integer.valueOf(i10));
        e();
        this.f53125a.a(this.f53127c.a(this.f53131g, i10), BR.isGreyedOut);
        this.f53129e.removeCallbacks(this.f53128d);
        if (this.f53133i) {
            return;
        }
        this.f53131g = null;
    }

    public final void c() {
        HandlerC4496s0 handlerC4496s0 = this.f53129e;
        C5538m.h(handlerC4496s0);
        RunnableC1986u0 runnableC1986u0 = this.f53128d;
        C5538m.h(runnableC1986u0);
        handlerC4496s0.postDelayed(runnableC1986u0, 300000L);
    }

    public final void d() {
        f53124j.a("Create a new ApplicationAnalyticsSession based on CastSession", new Object[0]);
        C4506t2 c4506t2 = new C4506t2(this.f53126b);
        C4506t2.f53293r++;
        this.f53131g = c4506t2;
        C3205e c3205e = this.f53132h;
        c4506t2.f53307o = c3205e != null && c3205e.f37262g.A();
        C4506t2 c4506t3 = this.f53131g;
        C5538m.h(c4506t3);
        C4993b c4993b = C3202b.f37221n;
        C5538m.d("Must be called from the main thread.");
        C3202b c3202b = C3202b.f37223p;
        C5538m.h(c3202b);
        C5538m.d("Must be called from the main thread.");
        c4506t3.f53295b = c3202b.f37228e.f37244a;
        C3205e c3205e2 = this.f53132h;
        CastDevice castDeviceJ = c3205e2 == null ? null : c3205e2.j();
        if (castDeviceJ != null) {
            f(castDeviceJ);
        }
        C4506t2 c4506t4 = this.f53131g;
        C5538m.h(c4506t4);
        C3205e c3205e3 = this.f53132h;
        c4506t4.f53308p = c3205e3 != null ? c3205e3.i() : 0;
        C5538m.h(this.f53131g);
    }

    public final void e() {
        if (!g()) {
            f53124j.c("The analyticsSession should not be null for logging. Create a dummy one.", new Object[0]);
            d();
            return;
        }
        C3205e c3205e = this.f53132h;
        CastDevice castDeviceJ = c3205e != null ? c3205e.j() : null;
        if (castDeviceJ != null && !TextUtils.equals(this.f53131g.f53296c, castDeviceJ.f52759x)) {
            f(castDeviceJ);
        }
        C5538m.h(this.f53131g);
    }

    public final void f(CastDevice castDevice) {
        C4506t2 c4506t2 = this.f53131g;
        if (c4506t2 == null) {
            return;
        }
        c4506t2.f53296c = castDevice.f52759x;
        c4506t2.f53300g = castDevice.f52757j.f58725a;
        c4506t2.f53301h = castDevice.f52753e;
        c4506t2.f53306n = castDevice.d0();
        C4995d c4995dB0 = castDevice.b0();
        if (c4995dB0 != null) {
            String str = c4995dB0.f58777d;
            if (str != null) {
                c4506t2.f53302i = str;
            }
            String str2 = c4995dB0.f58778e;
            if (str2 != null) {
                c4506t2.f53303j = str2;
            }
            String str3 = c4995dB0.f58779f;
            if (str3 != null) {
                c4506t2.f53304k = str3;
            }
            String str4 = c4995dB0.f58780g;
            if (str4 != null) {
                c4506t2.l = str4;
            }
            String str5 = c4995dB0.f58781h;
            if (str5 != null) {
                c4506t2.f53305m = str5;
            }
        }
    }

    public final boolean g() {
        String str;
        C4506t2 c4506t2 = this.f53131g;
        C4993b c4993b = f53124j;
        if (c4506t2 == null) {
            c4993b.a("The analytics session is null when matching with application ID.", new Object[0]);
            return false;
        }
        C4993b c4993b2 = C3202b.f37221n;
        C5538m.d("Must be called from the main thread.");
        C3202b c3202b = C3202b.f37223p;
        C5538m.h(c3202b);
        C5538m.d("Must be called from the main thread.");
        String str2 = c3202b.f37228e.f37244a;
        if (str2 == null || (str = this.f53131g.f53295b) == null || !TextUtils.equals(str, str2)) {
            c4993b.a("The analytics session doesn't match the application ID %s", str2);
            return false;
        }
        C5538m.h(this.f53131g);
        return true;
    }

    public final boolean h(String str) {
        String str2;
        if (!g()) {
            return false;
        }
        C5538m.h(this.f53131g);
        if (str != null && (str2 = this.f53131g.f53299f) != null && TextUtils.equals(str2, str)) {
            return true;
        }
        f53124j.a("The analytics session doesn't match the receiver session ID %s.", str);
        return false;
    }
}
