package com.google.android.gms.internal.cast;

import android.content.SharedPreferences;
import com.apple.android.music.playback.C13449BR;
import ge.C18732b;
import ne.C20856m;
import p582ce.AbstractC10316i;
import p582ce.C10309b;
import p582ce.C10312e;
import p582ce.InterfaceC10318k;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.F1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16533F1 implements InterfaceC10318k {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C16746f2 f54336a;

    public C16533F1(C16746f2 c16746f2) {
        this.f54336a = c16746f2;
    }

    @Override // p582ce.InterfaceC10318k
    public final /* synthetic */ void onSessionEnded(AbstractC10316i abstractC10316i, int i10) {
        C16746f2 c16746f2 = this.f54336a;
        c16746f2.f54571h = (C10312e) abstractC10316i;
        c16746f2.m20536b(i10);
    }

    @Override // p582ce.InterfaceC10318k
    public final /* synthetic */ void onSessionEnding(AbstractC10316i abstractC10316i) {
        this.f54336a.f54571h = (C10312e) abstractC10316i;
    }

    @Override // p582ce.InterfaceC10318k
    public final /* synthetic */ void onSessionResumeFailed(AbstractC10316i abstractC10316i, int i10) {
        C16746f2 c16746f2 = this.f54336a;
        c16746f2.f54571h = (C10312e) abstractC10316i;
        c16746f2.m20536b(i10);
    }

    @Override // p582ce.InterfaceC10318k
    public final void onSessionResumed(AbstractC10316i abstractC10316i, boolean z10) {
        C18732b c18732b = C16746f2.f54563j;
        C16746f2.f54563j.m24856a("onSessionResumed with wasSuspended = %b", Boolean.valueOf(z10));
        C16746f2 c16746f2 = this.f54336a;
        c16746f2.f54571h = (C10312e) abstractC10316i;
        c16746f2.m20539e();
        C20856m.m27427h(c16746f2.f54570g);
        C16783j3 c16783j3M20389b = c16746f2.f54566c.m20389b(c16746f2.f54570g);
        C16711b3 c16711b3M20503q = C16720c3.m20503q(c16783j3M20389b.m20572h());
        c16711b3M20503q.m20396e();
        ((C16720c3) c16711b3M20503q.f54358b).m20508t(z10);
        c16783j3M20389b.m20396e();
        ((C16792k3) c16783j3M20389b.f54358b).m20591z((C16720c3) c16711b3M20503q.m20398g());
        c16746f2.f54564a.m20706a((C16792k3) c16783j3M20389b.m20398g(), C13449BR.isFollowButtonInactive);
        c16746f2.m20535a();
        c16746f2.m20537c();
    }

    /* JADX WARN: Code duplicated, block: B:22:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:23:0x00f0  */
    @Override // p582ce.InterfaceC10318k
    public final void onSessionResuming(AbstractC10316i abstractC10316i, String str) {
        C16872t2 c16872t2;
        C10312e c10312e;
        C18732b c18732b = C16746f2.f54563j;
        c18732b.m24856a("onSessionResuming with sessionId = %s", str);
        C16746f2 c16746f2 = this.f54336a;
        c16746f2.f54571h = (C10312e) abstractC10316i;
        boolean z10 = false;
        if (c16746f2.m20542h(str)) {
            c18732b.m24856a("Use the existing ApplicationAnalyticsSession if it is available and valid.", new Object[0]);
            C20856m.m27427h(c16746f2.f54570g);
        } else {
            SharedPreferences sharedPreferences = c16746f2.f54569f;
            BinderC16531F binderC16531F = c16746f2.f54565b;
            if (sharedPreferences == null) {
                C18732b c18732b2 = C16872t2.f54732q;
            } else {
                c16872t2 = new C16872t2(binderC16531F);
                c16872t2.f54748o = sharedPreferences.getBoolean("is_output_switcher_enabled", false);
                if (sharedPreferences.contains("application_id")) {
                    c16872t2.f54735b = sharedPreferences.getString("application_id", "");
                    if (sharedPreferences.contains("receiver_metrics_id")) {
                        c16872t2.f54736c = sharedPreferences.getString("receiver_metrics_id", "");
                        if (sharedPreferences.contains("analytics_session_id")) {
                            c16872t2.f54737d = sharedPreferences.getLong("analytics_session_id", 0L);
                            if (sharedPreferences.contains("event_sequence_number")) {
                                c16872t2.f54738e = sharedPreferences.getInt("event_sequence_number", 0);
                                if (sharedPreferences.contains("receiver_session_id")) {
                                    c16872t2.f54739f = sharedPreferences.getString("receiver_session_id", "");
                                    c16872t2.f54740g = sharedPreferences.getInt("device_capabilities", 0);
                                    c16872t2.f54741h = sharedPreferences.getString("device_model_name", "");
                                    c16872t2.f54742i = sharedPreferences.getString("manufacturer", "");
                                    c16872t2.f54743j = sharedPreferences.getString("product_name", "");
                                    c16872t2.f54744k = sharedPreferences.getString("build_type", "");
                                    c16872t2.f54745l = sharedPreferences.getString("cast_build_version", "");
                                    c16872t2.f54746m = sharedPreferences.getString("system_build_number", "");
                                    c16872t2.f54747n = sharedPreferences.getInt("device_category", 0);
                                    c16872t2.f54749p = sharedPreferences.getInt("analytics_session_start_type", 0);
                                }
                            }
                        }
                    }
                }
                c16746f2.f54570g = c16872t2;
                if (c16746f2.m20542h(str)) {
                    c18732b.m24856a("Use the restored ApplicationAnalyticsSession if it is valid.", new Object[0]);
                    C20856m.m27427h(c16746f2.f54570g);
                    C16872t2.f54733r = c16746f2.f54570g.f54737d + 1;
                } else {
                    c18732b.m24856a("The restored ApplicationAnalyticsSession is not valid, create a new one.", new Object[0]);
                    C16872t2 c16872t3 = new C16872t2(binderC16531F);
                    C16872t2.f54733r++;
                    c16746f2.f54570g = c16872t3;
                    c10312e = c16746f2.f54571h;
                    if (c10312e != null && c10312e.f37843g.m20474A()) {
                        z10 = true;
                    }
                    c16872t3.f54748o = z10;
                    C16872t2 c16872t4 = c16746f2.f54570g;
                    C20856m.m27427h(c16872t4);
                    C18732b c18732b3 = C10309b.f37800n;
                    C20856m.m27423d("Must be called from the main thread.");
                    C10309b c10309b = C10309b.f37802p;
                    C20856m.m27427h(c10309b);
                    C20856m.m27423d("Must be called from the main thread.");
                    c16872t4.f54735b = c10309b.f37807e.f37824a;
                    C16872t2 c16872t5 = c16746f2.f54570g;
                    C20856m.m27427h(c16872t5);
                    c16872t5.f54739f = str;
                }
            }
            c16872t2 = null;
            c16746f2.f54570g = c16872t2;
            if (c16746f2.m20542h(str)) {
                c18732b.m24856a("Use the restored ApplicationAnalyticsSession if it is valid.", new Object[0]);
                C20856m.m27427h(c16746f2.f54570g);
                C16872t2.f54733r = c16746f2.f54570g.f54737d + 1;
            } else {
                c18732b.m24856a("The restored ApplicationAnalyticsSession is not valid, create a new one.", new Object[0]);
                C16872t2 c16872t6 = new C16872t2(binderC16531F);
                C16872t2.f54733r++;
                c16746f2.f54570g = c16872t6;
                c10312e = c16746f2.f54571h;
                if (c10312e != null) {
                    z10 = true;
                }
                c16872t6.f54748o = z10;
                C16872t2 c16872t7 = c16746f2.f54570g;
                C20856m.m27427h(c16872t7);
                C18732b c18732b4 = C10309b.f37800n;
                C20856m.m27423d("Must be called from the main thread.");
                C10309b c10309b2 = C10309b.f37802p;
                C20856m.m27427h(c10309b2);
                C20856m.m27423d("Must be called from the main thread.");
                c16872t7.f54735b = c10309b2.f37807e.f37824a;
                C16872t2 c16872t8 = c16746f2.f54570g;
                C20856m.m27427h(c16872t8);
                c16872t8.f54739f = str;
            }
        }
        C20856m.m27427h(c16746f2.f54570g);
        C16783j3 c16783j3M20389b = c16746f2.f54566c.m20389b(c16746f2.f54570g);
        C16711b3 c16711b3M20503q = C16720c3.m20503q(c16783j3M20389b.m20572h());
        c16711b3M20503q.m20396e();
        ((C16720c3) c16711b3M20503q.f54358b).m20510v(10);
        c16783j3M20389b.m20573i((C16720c3) c16711b3M20503q.m20398g());
        C16711b3 c16711b3M20503q2 = C16720c3.m20503q(c16783j3M20389b.m20572h());
        c16711b3M20503q2.m20396e();
        ((C16720c3) c16711b3M20503q2.f54358b).m20508t(true);
        c16783j3M20389b.m20396e();
        ((C16792k3) c16783j3M20389b.f54358b).m20591z((C16720c3) c16711b3M20503q2.m20398g());
        c16746f2.f54564a.m20706a((C16792k3) c16783j3M20389b.m20398g(), C13449BR.isFloatingSearchBarHidden);
    }

    @Override // p582ce.InterfaceC10318k
    public final /* synthetic */ void onSessionStartFailed(AbstractC10316i abstractC10316i, int i10) {
        C16746f2 c16746f2 = this.f54336a;
        c16746f2.f54571h = (C10312e) abstractC10316i;
        c16746f2.m20536b(i10);
    }

    @Override // p582ce.InterfaceC10318k
    public final void onSessionStarted(AbstractC10316i abstractC10316i, String str) {
        C16746f2.f54563j.m24856a("onSessionStarted with sessionId = %s", str);
        C16746f2 c16746f2 = this.f54336a;
        c16746f2.f54571h = (C10312e) abstractC10316i;
        c16746f2.m20539e();
        C16872t2 c16872t2 = c16746f2.f54570g;
        c16872t2.f54739f = str;
        c16746f2.f54564a.m20706a((C16792k3) c16746f2.f54566c.m20389b(c16872t2).m20398g(), C13449BR.isExplanationVisible);
        c16746f2.m20535a();
        c16746f2.m20537c();
    }

    @Override // p582ce.InterfaceC10318k
    public final void onSessionStarting(AbstractC10316i abstractC10316i) {
        C18732b c18732b = C16746f2.f54563j;
        c18732b.m24856a("onSessionStarting", new Object[0]);
        C16746f2 c16746f2 = this.f54336a;
        c16746f2.f54571h = (C10312e) abstractC10316i;
        if (c16746f2.f54570g != null) {
            c18732b.m24858c("Start a session while there's already an active session. Create a new one.", new Object[0]);
        }
        c16746f2.m20538d();
        C16872t2 c16872t2 = c16746f2.f54570g;
        C16783j3 c16783j3M20389b = c16746f2.f54566c.m20389b(c16872t2);
        if (c16872t2.f54749p == 1) {
            C16711b3 c16711b3M20503q = C16720c3.m20503q(c16783j3M20389b.m20572h());
            c16711b3M20503q.m20396e();
            ((C16720c3) c16711b3M20503q.f54358b).m20510v(17);
            c16783j3M20389b.m20573i((C16720c3) c16711b3M20503q.m20398g());
        }
        c16746f2.f54564a.m20706a((C16792k3) c16783j3M20389b.m20398g(), C13449BR.isExpanded);
    }

    @Override // p582ce.InterfaceC10318k
    public final void onSessionSuspended(AbstractC10316i abstractC10316i, int i10) {
        C18732b c18732b = C16746f2.f54563j;
        C16746f2.f54563j.m24856a("onSessionSuspended with reason = %d", Integer.valueOf(i10));
        C16746f2 c16746f2 = this.f54336a;
        c16746f2.f54571h = (C10312e) abstractC10316i;
        c16746f2.m20539e();
        C20856m.m27427h(c16746f2.f54570g);
        c16746f2.f54564a.m20706a(c16746f2.f54566c.m20388a(c16746f2.f54570g, i10), C13449BR.isFirst);
        c16746f2.m20535a();
        c16746f2.f54568e.removeCallbacks(c16746f2.f54567d);
    }
}
