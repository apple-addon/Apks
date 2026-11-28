package Re;

/* JADX INFO: renamed from: Re.x0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2001x0 extends Re.AbstractC2002x1 {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final android.util.Pair<java.lang.String, java.lang.Long> f18183c0 = null;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final Re.A0 f18184H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final Re.C2011z0 f18185L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final Re.C1996w0 f18186M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final Re.C2006y0 f18187Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final Re.C2006y0 f18188T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public boolean f18189U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final Re.C1996w0 f18190V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final Re.C1996w0 f18191W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final Re.C2006y0 f18192X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final Re.A0 f18193Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final Re.A0 f18194Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final Re.C2006y0 f18195a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final Re.C2011z0 f18196b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public android.content.SharedPreferences f18197c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.Object f18198d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public android.content.SharedPreferences f18199e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Re.B0 f18200f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Re.C2006y0 f18201g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Re.A0 f18202h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public java.lang.String f18203j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f18204k;
    public long l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final Re.C2006y0 f18205x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final Re.C1996w0 f18206y;

    static {
            android.util.Pair r0 = new android.util.Pair
            r1 = 0
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            java.lang.String r2 = ""
            r0.<init>(r2, r1)
            Re.C2001x0.f18183c0 = r0
            return
    }

    public C2001x0(Re.R0 r5) {
            r4 = this;
            r4.<init>(r5)
            java.lang.Object r5 = new java.lang.Object
            r5.<init>()
            r4.f18198d = r5
            Re.y0 r5 = new Re.y0
            java.lang.String r0 = "session_timeout"
            r1 = 1800000(0x1b7740, double:8.89318E-318)
            r5.<init>(r4, r0, r1)
            r4.f18205x = r5
            Re.w0 r5 = new Re.w0
            java.lang.String r0 = "start_new_session"
            r1 = 1
            r5.<init>(r4, r0, r1)
            r4.f18206y = r5
            Re.y0 r5 = new Re.y0
            java.lang.String r0 = "last_pause_time"
            r1 = 0
            r5.<init>(r4, r0, r1)
            r4.f18187Q = r5
            Re.y0 r5 = new Re.y0
            java.lang.String r0 = "session_id"
            r5.<init>(r4, r0, r1)
            r4.f18188T = r5
            Re.A0 r5 = new Re.A0
            java.lang.String r0 = "non_personalized_ads"
            r5.<init>(r4, r0)
            r4.f18184H = r5
            Re.z0 r5 = new Re.z0
            java.lang.String r0 = "last_received_uri_timestamps_by_source"
            r5.<init>(r4, r0)
            r4.f18185L = r5
            Re.w0 r5 = new Re.w0
            java.lang.String r0 = "allow_remote_dynamite"
            r3 = 0
            r5.<init>(r4, r0, r3)
            r4.f18186M = r5
            Re.y0 r5 = new Re.y0
            java.lang.String r0 = "first_open_time"
            r5.<init>(r4, r0, r1)
            r4.f18201g = r5
            java.lang.String r5 = "app_install_time"
            p283ne.C5538m.e(r5)
            Re.A0 r5 = new Re.A0
            java.lang.String r0 = "app_instance_id"
            r5.<init>(r4, r0)
            r4.f18202h = r5
            Re.w0 r5 = new Re.w0
            java.lang.String r0 = "app_backgrounded"
            r5.<init>(r4, r0, r3)
            r4.f18190V = r5
            Re.w0 r5 = new Re.w0
            java.lang.String r0 = "deep_link_retrieval_complete"
            r5.<init>(r4, r0, r3)
            r4.f18191W = r5
            Re.y0 r5 = new Re.y0
            java.lang.String r0 = "deep_link_retrieval_attempts"
            r5.<init>(r4, r0, r1)
            r4.f18192X = r5
            Re.A0 r5 = new Re.A0
            java.lang.String r0 = "firebase_feature_rollouts"
            r5.<init>(r4, r0)
            r4.f18193Y = r5
            Re.A0 r5 = new Re.A0
            java.lang.String r0 = "deferred_attribution_cache"
            r5.<init>(r4, r0)
            r4.f18194Z = r5
            Re.y0 r5 = new Re.y0
            java.lang.String r0 = "deferred_attribution_cache_timestamp"
            r5.<init>(r4, r0, r1)
            r4.f18195a0 = r5
            Re.z0 r5 = new Re.z0
            java.lang.String r0 = "default_event_parameters"
            r5.<init>(r4, r0)
            r4.f18196b0 = r5
            return
    }

    @Override // Re.AbstractC2002x1
    public final boolean l() {
            r0 = this;
            r0 = 1
            return r0
    }

    public final boolean m(long r3) {
            r2 = this;
            Re.y0 r0 = r2.f18205x
            long r0 = r0.a()
            long r3 = r3 - r0
            Re.y0 r2 = r2.f18187Q
            long r0 = r2.a()
            int r2 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r2 <= 0) goto L13
            r2 = 1
            return r2
        L13:
            r2 = 0
            return r2
    }

    public final boolean n(Re.I3 r4) {
            r3 = this;
            r3.g()
            android.content.SharedPreferences r0 = r3.q()
            java.lang.String r1 = "stored_tcf_param"
            java.lang.String r2 = ""
            java.lang.String r0 = r0.getString(r1, r2)
            java.lang.String r4 = r4.c()
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L29
            android.content.SharedPreferences r3 = r3.q()
            android.content.SharedPreferences$Editor r3 = r3.edit()
            r3.putString(r1, r4)
            r3.apply()
            r3 = 1
            return r3
        L29:
            r3 = 0
            return r3
    }

    public final void o(boolean r4) {
            r3 = this;
            r3.g()
            Re.m0 r0 = r3.j()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r4)
            Re.o0 r0 = r0.f17987H
            java.lang.String r2 = "App measurement setting deferred collection"
            r0.a(r1, r2)
            android.content.SharedPreferences r3 = r3.q()
            android.content.SharedPreferences$Editor r3 = r3.edit()
            java.lang.String r0 = "deferred_analytics_collection"
            r3.putBoolean(r0, r4)
            r3.apply()
            return
    }

    public final android.content.SharedPreferences p() {
            r4 = this;
            r4.g()
            r4.h()
            android.content.SharedPreferences r0 = r4.f18199e
            if (r0 != 0) goto L47
            java.lang.Object r0 = r4.f18198d
            monitor-enter(r0)
            android.content.SharedPreferences r1 = r4.f18199e     // Catch: java.lang.Throwable -> L41
            if (r1 != 0) goto L43
            Re.R0 r1 = r4.f18141a     // Catch: java.lang.Throwable -> L41
            android.content.Context r1 = r1.f17583a     // Catch: java.lang.Throwable -> L41
            java.lang.String r1 = r1.getPackageName()     // Catch: java.lang.Throwable -> L41
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L41
            r2.<init>()     // Catch: java.lang.Throwable -> L41
            r2.append(r1)     // Catch: java.lang.Throwable -> L41
            java.lang.String r1 = "_preferences"
            r2.append(r1)     // Catch: java.lang.Throwable -> L41
            java.lang.String r1 = r2.toString()     // Catch: java.lang.Throwable -> L41
            Re.m0 r2 = r4.j()     // Catch: java.lang.Throwable -> L41
            Re.o0 r2 = r2.f17987H     // Catch: java.lang.Throwable -> L41
            java.lang.String r3 = "Default prefs file"
            r2.a(r1, r3)     // Catch: java.lang.Throwable -> L41
            Re.R0 r2 = r4.f18141a     // Catch: java.lang.Throwable -> L41
            android.content.Context r2 = r2.f17583a     // Catch: java.lang.Throwable -> L41
            r3 = 0
            android.content.SharedPreferences r1 = r2.getSharedPreferences(r1, r3)     // Catch: java.lang.Throwable -> L41
            r4.f18199e = r1     // Catch: java.lang.Throwable -> L41
            goto L43
        L41:
            r4 = move-exception
            goto L45
        L43:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L41
            goto L47
        L45:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L41
            throw r4
        L47:
            android.content.SharedPreferences r4 = r4.f18199e
            return r4
    }

    public final android.content.SharedPreferences q() {
            r1 = this;
            r1.g()
            r1.h()
            android.content.SharedPreferences r0 = r1.f18197c
            p283ne.C5538m.h(r0)
            android.content.SharedPreferences r1 = r1.f18197c
            return r1
    }

    public final android.util.SparseArray<java.lang.Long> r() {
            r6 = this;
            Re.z0 r0 = r6.f18185L
            android.os.Bundle r0 = r0.a()
            java.lang.String r1 = "uriSources"
            int[] r1 = r0.getIntArray(r1)
            java.lang.String r2 = "uriTimestamps"
            long[] r0 = r0.getLongArray(r2)
            if (r1 == 0) goto L44
            if (r0 != 0) goto L17
            goto L44
        L17:
            int r2 = r1.length
            int r3 = r0.length
            if (r2 == r3) goto L2c
            Re.m0 r6 = r6.j()
            java.lang.String r0 = "Trigger URI source and timestamp array lengths do not match"
            Re.o0 r6 = r6.f17991f
            r6.b(r0)
            android.util.SparseArray r6 = new android.util.SparseArray
            r6.<init>()
            return r6
        L2c:
            android.util.SparseArray r6 = new android.util.SparseArray
            r6.<init>()
            r2 = 0
        L32:
            int r3 = r1.length
            if (r2 >= r3) goto L43
            r3 = r1[r2]
            r4 = r0[r2]
            java.lang.Long r4 = java.lang.Long.valueOf(r4)
            r6.put(r3, r4)
            int r2 = r2 + 1
            goto L32
        L43:
            return r6
        L44:
            android.util.SparseArray r6 = new android.util.SparseArray
            r6.<init>()
            return r6
    }

    public final Re.C2007y1 s() {
            r3 = this;
            r3.g()
            android.content.SharedPreferences r0 = r3.q()
            java.lang.String r1 = "consent_settings"
            java.lang.String r2 = "G1"
            java.lang.String r0 = r0.getString(r1, r2)
            android.content.SharedPreferences r3 = r3.q()
            java.lang.String r1 = "consent_source"
            r2 = 100
            int r3 = r3.getInt(r1, r2)
            Re.y1 r3 = Re.C2007y1.c(r3, r0)
            return r3
    }
}
