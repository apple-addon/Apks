package com.google.android.gms.internal.cast;

import android.content.SharedPreferences;
import com.apple.android.music.playback.BR;
import p060ce.AbstractC3209i;
import p060ce.C3202b;
import p060ce.C3205e;
import p060ce.InterfaceC3211k;
import p146ge.C4993b;
import p283ne.C5538m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class F1 implements InterfaceC3211k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C4395f2 f52900a;

    public F1(C4395f2 c4395f2) {
        this.f52900a = c4395f2;
    }

    @Override // p060ce.InterfaceC3211k
    public final /* synthetic */ void onSessionEnded(AbstractC3209i abstractC3209i, int i10) {
        C4395f2 c4395f2 = this.f52900a;
        c4395f2.f53132h = (C3205e) abstractC3209i;
        c4395f2.b(i10);
    }

    @Override // p060ce.InterfaceC3211k
    public final /* synthetic */ void onSessionEnding(AbstractC3209i abstractC3209i) {
        this.f52900a.f53132h = (C3205e) abstractC3209i;
    }

    @Override // p060ce.InterfaceC3211k
    public final /* synthetic */ void onSessionResumeFailed(AbstractC3209i abstractC3209i, int i10) {
        C4395f2 c4395f2 = this.f52900a;
        c4395f2.f53132h = (C3205e) abstractC3209i;
        c4395f2.b(i10);
    }

    @Override // p060ce.InterfaceC3211k
    public final void onSessionResumed(AbstractC3209i abstractC3209i, boolean z10) {
        C4993b c4993b = C4395f2.f53124j;
        C4395f2.f53124j.a("onSessionResumed with wasSuspended = %b", Boolean.valueOf(z10));
        C4395f2 c4395f2 = this.f52900a;
        c4395f2.f53132h = (C3205e) abstractC3209i;
        c4395f2.e();
        C5538m.h(c4395f2.f53131g);
        C4428j3 c4428j3B = c4395f2.f53127c.b(c4395f2.f53131g);
        C4364b3 c4364b3Q = C4372c3.q(c4428j3B.h());
        c4364b3Q.e();
        ((C4372c3) c4364b3Q.f52922b).t(z10);
        c4428j3B.e();
        ((C4436k3) c4428j3B.f52922b).z((C4372c3) c4364b3Q.g());
        c4395f2.f53125a.a((C4436k3) c4428j3B.g(), BR.isFollowButtonInactive);
        c4395f2.a();
        c4395f2.c();
    }

    /* JADX WARN: Code duplicated, block: B:22:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:23:0x00f0  */
    @Override // p060ce.InterfaceC3211k
    public final void onSessionResuming(AbstractC3209i abstractC3209i, String str) {
        C4506t2 c4506t2;
        C3205e c3205e;
        C4993b c4993b = C4395f2.f53124j;
        c4993b.a("onSessionResuming with sessionId = %s", str);
        C4395f2 c4395f2 = this.f52900a;
        c4395f2.f53132h = (C3205e) abstractC3209i;
        boolean z10 = false;
        if (c4395f2.h(str)) {
            c4993b.a("Use the existing ApplicationAnalyticsSession if it is available and valid.", new Object[0]);
            C5538m.h(c4395f2.f53131g);
        } else {
            SharedPreferences sharedPreferences = c4395f2.f53130f;
            F f10 = c4395f2.f53126b;
            if (sharedPreferences == null) {
                C4993b c4993b2 = C4506t2.f53292q;
            } else {
                c4506t2 = new C4506t2(f10);
                c4506t2.f53307o = sharedPreferences.getBoolean("is_output_switcher_enabled", false);
                if (sharedPreferences.contains("application_id")) {
                    c4506t2.f53295b = sharedPreferences.getString("application_id", "");
                    if (sharedPreferences.contains("receiver_metrics_id")) {
                        c4506t2.f53296c = sharedPreferences.getString("receiver_metrics_id", "");
                        if (sharedPreferences.contains("analytics_session_id")) {
                            c4506t2.f53297d = sharedPreferences.getLong("analytics_session_id", 0L);
                            if (sharedPreferences.contains("event_sequence_number")) {
                                c4506t2.f53298e = sharedPreferences.getInt("event_sequence_number", 0);
                                if (sharedPreferences.contains("receiver_session_id")) {
                                    c4506t2.f53299f = sharedPreferences.getString("receiver_session_id", "");
                                    c4506t2.f53300g = sharedPreferences.getInt("device_capabilities", 0);
                                    c4506t2.f53301h = sharedPreferences.getString("device_model_name", "");
                                    c4506t2.f53302i = sharedPreferences.getString("manufacturer", "");
                                    c4506t2.f53303j = sharedPreferences.getString("product_name", "");
                                    c4506t2.f53304k = sharedPreferences.getString("build_type", "");
                                    c4506t2.l = sharedPreferences.getString("cast_build_version", "");
                                    c4506t2.f53305m = sharedPreferences.getString("system_build_number", "");
                                    c4506t2.f53306n = sharedPreferences.getInt("device_category", 0);
                                    c4506t2.f53308p = sharedPreferences.getInt("analytics_session_start_type", 0);
                                }
                            }
                        }
                    }
                }
                c4395f2.f53131g = c4506t2;
                if (c4395f2.h(str)) {
                    c4993b.a("Use the restored ApplicationAnalyticsSession if it is valid.", new Object[0]);
                    C5538m.h(c4395f2.f53131g);
                    C4506t2.f53293r = c4395f2.f53131g.f53297d + 1;
                } else {
                    c4993b.a("The restored ApplicationAnalyticsSession is not valid, create a new one.", new Object[0]);
                    C4506t2 c4506t3 = new C4506t2(f10);
                    C4506t2.f53293r++;
                    c4395f2.f53131g = c4506t3;
                    c3205e = c4395f2.f53132h;
                    if (c3205e != null && c3205e.f37262g.A()) {
                        z10 = true;
                    }
                    c4506t3.f53307o = z10;
                    C4506t2 c4506t4 = c4395f2.f53131g;
                    C5538m.h(c4506t4);
                    C4993b c4993b3 = C3202b.f37221n;
                    C5538m.d("Must be called from the main thread.");
                    C3202b c3202b = C3202b.f37223p;
                    C5538m.h(c3202b);
                    C5538m.d("Must be called from the main thread.");
                    c4506t4.f53295b = c3202b.f37228e.f37244a;
                    C4506t2 c4506t5 = c4395f2.f53131g;
                    C5538m.h(c4506t5);
                    c4506t5.f53299f = str;
                }
            }
            c4506t2 = null;
            c4395f2.f53131g = c4506t2;
            if (c4395f2.h(str)) {
                c4993b.a("Use the restored ApplicationAnalyticsSession if it is valid.", new Object[0]);
                C5538m.h(c4395f2.f53131g);
                C4506t2.f53293r = c4395f2.f53131g.f53297d + 1;
            } else {
                c4993b.a("The restored ApplicationAnalyticsSession is not valid, create a new one.", new Object[0]);
                C4506t2 c4506t6 = new C4506t2(f10);
                C4506t2.f53293r++;
                c4395f2.f53131g = c4506t6;
                c3205e = c4395f2.f53132h;
                if (c3205e != null) {
                    z10 = true;
                }
                c4506t6.f53307o = z10;
                C4506t2 c4506t7 = c4395f2.f53131g;
                C5538m.h(c4506t7);
                C4993b c4993b4 = C3202b.f37221n;
                C5538m.d("Must be called from the main thread.");
                C3202b c3202b2 = C3202b.f37223p;
                C5538m.h(c3202b2);
                C5538m.d("Must be called from the main thread.");
                c4506t7.f53295b = c3202b2.f37228e.f37244a;
                C4506t2 c4506t8 = c4395f2.f53131g;
                C5538m.h(c4506t8);
                c4506t8.f53299f = str;
            }
        }
        C5538m.h(c4395f2.f53131g);
        C4428j3 c4428j3B = c4395f2.f53127c.b(c4395f2.f53131g);
        C4364b3 c4364b3Q = C4372c3.q(c4428j3B.h());
        c4364b3Q.e();
        ((C4372c3) c4364b3Q.f52922b).v(10);
        c4428j3B.i((C4372c3) c4364b3Q.g());
        C4364b3 c4364b3Q2 = C4372c3.q(c4428j3B.h());
        c4364b3Q2.e();
        ((C4372c3) c4364b3Q2.f52922b).t(true);
        c4428j3B.e();
        ((C4436k3) c4428j3B.f52922b).z((C4372c3) c4364b3Q2.g());
        c4395f2.f53125a.a((C4436k3) c4428j3B.g(), BR.isFloatingSearchBarHidden);
    }

    @Override // p060ce.InterfaceC3211k
    public final /* synthetic */ void onSessionStartFailed(AbstractC3209i abstractC3209i, int i10) {
        C4395f2 c4395f2 = this.f52900a;
        c4395f2.f53132h = (C3205e) abstractC3209i;
        c4395f2.b(i10);
    }

    @Override // p060ce.InterfaceC3211k
    public final void onSessionStarted(AbstractC3209i abstractC3209i, String str) {
        C4395f2.f53124j.a("onSessionStarted with sessionId = %s", str);
        C4395f2 c4395f2 = this.f52900a;
        c4395f2.f53132h = (C3205e) abstractC3209i;
        c4395f2.e();
        C4506t2 c4506t2 = c4395f2.f53131g;
        c4506t2.f53299f = str;
        c4395f2.f53125a.a((C4436k3) c4395f2.f53127c.b(c4506t2).g(), BR.isExplanationVisible);
        c4395f2.a();
        c4395f2.c();
    }

    @Override // p060ce.InterfaceC3211k
    public final void onSessionStarting(AbstractC3209i abstractC3209i) {
        C4993b c4993b = C4395f2.f53124j;
        c4993b.a("onSessionStarting", new Object[0]);
        C4395f2 c4395f2 = this.f52900a;
        c4395f2.f53132h = (C3205e) abstractC3209i;
        if (c4395f2.f53131g != null) {
            c4993b.c("Start a session while there's already an active session. Create a new one.", new Object[0]);
        }
        c4395f2.d();
        C4506t2 c4506t2 = c4395f2.f53131g;
        C4428j3 c4428j3B = c4395f2.f53127c.b(c4506t2);
        if (c4506t2.f53308p == 1) {
            C4364b3 c4364b3Q = C4372c3.q(c4428j3B.h());
            c4364b3Q.e();
            ((C4372c3) c4364b3Q.f52922b).v(17);
            c4428j3B.i((C4372c3) c4364b3Q.g());
        }
        c4395f2.f53125a.a((C4436k3) c4428j3B.g(), BR.isExpanded);
    }

    @Override // p060ce.InterfaceC3211k
    public final void onSessionSuspended(AbstractC3209i abstractC3209i, int i10) {
        C4993b c4993b = C4395f2.f53124j;
        C4395f2.f53124j.a("onSessionSuspended with reason = %d", Integer.valueOf(i10));
        C4395f2 c4395f2 = this.f52900a;
        c4395f2.f53132h = (C3205e) abstractC3209i;
        c4395f2.e();
        C5538m.h(c4395f2.f53131g);
        c4395f2.f53125a.a(c4395f2.f53127c.a(c4395f2.f53131g, i10), BR.isFirst);
        c4395f2.a();
        c4395f2.f53129e.removeCallbacks(c4395f2.f53128d);
    }
}
