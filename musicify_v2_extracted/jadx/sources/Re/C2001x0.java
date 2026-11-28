package Re;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Pair;
import android.util.SparseArray;
import p283ne.C5538m;

/* JADX INFO: renamed from: Re.x0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2001x0 extends AbstractC2002x1 {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final Pair<String, Long> f18183c0 = new Pair<>("", 0L);

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final A0 f18184H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final C2011z0 f18185L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final C1996w0 f18186M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final C2006y0 f18187Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final C2006y0 f18188T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public boolean f18189U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final C1996w0 f18190V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final C1996w0 f18191W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final C2006y0 f18192X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final A0 f18193Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final A0 f18194Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final C2006y0 f18195a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final C2011z0 f18196b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public SharedPreferences f18197c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f18198d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public SharedPreferences f18199e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public B0 f18200f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C2006y0 f18201g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final A0 f18202h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f18203j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f18204k;
    public long l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final C2006y0 f18205x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final C1996w0 f18206y;

    public C2001x0(R0 r10) {
        super(r10);
        this.f18198d = new Object();
        this.f18205x = new C2006y0(this, "session_timeout", 1800000L);
        this.f18206y = new C1996w0(this, "start_new_session", true);
        this.f18187Q = new C2006y0(this, "last_pause_time", 0L);
        this.f18188T = new C2006y0(this, "session_id", 0L);
        this.f18184H = new A0(this, "non_personalized_ads");
        this.f18185L = new C2011z0(this, "last_received_uri_timestamps_by_source");
        this.f18186M = new C1996w0(this, "allow_remote_dynamite", false);
        this.f18201g = new C2006y0(this, "first_open_time", 0L);
        C5538m.e("app_install_time");
        this.f18202h = new A0(this, "app_instance_id");
        this.f18190V = new C1996w0(this, "app_backgrounded", false);
        this.f18191W = new C1996w0(this, "deep_link_retrieval_complete", false);
        this.f18192X = new C2006y0(this, "deep_link_retrieval_attempts", 0L);
        this.f18193Y = new A0(this, "firebase_feature_rollouts");
        this.f18194Z = new A0(this, "deferred_attribution_cache");
        this.f18195a0 = new C2006y0(this, "deferred_attribution_cache_timestamp", 0L);
        this.f18196b0 = new C2011z0(this, "default_event_parameters");
    }

    @Override // Re.AbstractC2002x1
    public final boolean l() {
        return true;
    }

    public final boolean m(long j10) {
        return j10 - this.f18205x.a() > this.f18187Q.a();
    }

    public final boolean n(I3 i10) {
        g();
        String string = q().getString("stored_tcf_param", "");
        String strC = i10.c();
        if (strC.equals(string)) {
            return false;
        }
        SharedPreferences.Editor editorEdit = q().edit();
        editorEdit.putString("stored_tcf_param", strC);
        editorEdit.apply();
        return true;
    }

    public final void o(boolean z10) {
        g();
        C1947m0 c1947m0J = j();
        c1947m0J.f17987H.a(Boolean.valueOf(z10), "App measurement setting deferred collection");
        SharedPreferences.Editor editorEdit = q().edit();
        editorEdit.putBoolean("deferred_analytics_collection", z10);
        editorEdit.apply();
    }

    public final SharedPreferences p() {
        g();
        h();
        if (this.f18199e == null) {
            synchronized (this.f18198d) {
                try {
                    if (this.f18199e == null) {
                        String str = this.f18141a.f17583a.getPackageName() + "_preferences";
                        j().f17987H.a(str, "Default prefs file");
                        this.f18199e = this.f18141a.f17583a.getSharedPreferences(str, 0);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return this.f18199e;
    }

    public final SharedPreferences q() {
        g();
        h();
        C5538m.h(this.f18197c);
        return this.f18197c;
    }

    public final SparseArray<Long> r() {
        Bundle bundleA = this.f18185L.a();
        int[] intArray = bundleA.getIntArray("uriSources");
        long[] longArray = bundleA.getLongArray("uriTimestamps");
        if (intArray == null || longArray == null) {
            return new SparseArray<>();
        }
        if (intArray.length != longArray.length) {
            j().f17991f.b("Trigger URI source and timestamp array lengths do not match");
            return new SparseArray<>();
        }
        SparseArray<Long> sparseArray = new SparseArray<>();
        for (int i10 = 0; i10 < intArray.length; i10++) {
            sparseArray.put(intArray[i10], Long.valueOf(longArray[i10]));
        }
        return sparseArray;
    }

    public final C2007y1 s() {
        g();
        return C2007y1.c(q().getInt("consent_source", 100), q().getString("consent_settings", "G1"));
    }
}
