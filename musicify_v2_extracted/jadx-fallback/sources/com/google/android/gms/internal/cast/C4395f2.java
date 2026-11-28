package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.f2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4395f2 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final p146ge.C4993b f53124j = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.gms.internal.cast.C4521v1 f53125a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.gms.internal.cast.F f53126b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.gms.internal.cast.G2 f53127c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Re.RunnableC1986u0 f53128d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.gms.internal.cast.HandlerC4496s0 f53129e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final android.content.SharedPreferences f53130f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.google.android.gms.internal.cast.C4506t2 f53131g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public p060ce.C3205e f53132h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f53133i;

    static {
            ge.b r0 = new ge.b
            r1 = 0
            java.lang.String r2 = "ApplicationAnalytics"
            r0.<init>(r2, r1)
            com.google.android.gms.internal.cast.C4395f2.f53124j = r0
            return
    }

    public C4395f2(android.content.SharedPreferences r1, com.google.android.gms.internal.cast.C4521v1 r2, com.google.android.gms.internal.cast.F r3, android.os.Bundle r4, java.lang.String r5) {
            r0 = this;
            r0.<init>()
            r0.f53130f = r1
            r0.f53125a = r2
            r0.f53126b = r3
            com.google.android.gms.internal.cast.G2 r1 = new com.google.android.gms.internal.cast.G2
            r1.<init>(r5, r4)
            r0.f53127c = r1
            com.google.android.gms.internal.cast.s0 r1 = new com.google.android.gms.internal.cast.s0
            android.os.Looper r2 = android.os.Looper.getMainLooper()
            r1.<init>(r2)
            r0.f53129e = r1
            Re.u0 r1 = new Re.u0
            r2 = 2
            r1.<init>(r0, r2)
            r0.f53128d = r1
            return
    }

    public final void a() {
            r4 = this;
            com.google.android.gms.internal.cast.t2 r0 = r4.f53131g
            r0.getClass()
            android.content.SharedPreferences r4 = r4.f53130f
            if (r4 != 0) goto La
            return
        La:
            java.lang.Object[] r1 = new java.lang.Object[]{r4}
            java.lang.String r2 = "Save the ApplicationAnalyticsSession to SharedPreferences %s"
            ge.b r3 = com.google.android.gms.internal.cast.C4506t2.f53292q
            r3.a(r2, r1)
            android.content.SharedPreferences$Editor r4 = r4.edit()
            java.lang.String r1 = r0.f53295b
            java.lang.String r2 = "application_id"
            r4.putString(r2, r1)
            java.lang.String r1 = r0.f53296c
            java.lang.String r2 = "receiver_metrics_id"
            r4.putString(r2, r1)
            long r1 = r0.f53297d
            java.lang.String r3 = "analytics_session_id"
            r4.putLong(r3, r1)
            int r1 = r0.f53298e
            java.lang.String r2 = "event_sequence_number"
            r4.putInt(r2, r1)
            java.lang.String r1 = r0.f53299f
            java.lang.String r2 = "receiver_session_id"
            r4.putString(r2, r1)
            int r1 = r0.f53300g
            java.lang.String r2 = "device_capabilities"
            r4.putInt(r2, r1)
            java.lang.String r1 = r0.f53301h
            java.lang.String r2 = "device_model_name"
            r4.putString(r2, r1)
            java.lang.String r1 = r0.f53302i
            java.lang.String r2 = "manufacturer"
            r4.putString(r2, r1)
            java.lang.String r1 = r0.f53303j
            java.lang.String r2 = "product_name"
            r4.putString(r2, r1)
            java.lang.String r1 = r0.f53304k
            java.lang.String r2 = "build_type"
            r4.putString(r2, r1)
            java.lang.String r1 = r0.l
            java.lang.String r2 = "cast_build_version"
            r4.putString(r2, r1)
            java.lang.String r1 = r0.f53305m
            java.lang.String r2 = "system_build_number"
            r4.putString(r2, r1)
            int r1 = r0.f53306n
            java.lang.String r2 = "device_category"
            r4.putInt(r2, r1)
            int r1 = r0.f53308p
            java.lang.String r2 = "analytics_session_start_type"
            r4.putInt(r2, r1)
            boolean r0 = r0.f53307o
            java.lang.String r1 = "is_output_switcher_enabled"
            r4.putBoolean(r1, r0)
            r4.apply()
            return
    }

    public final void b(int r4) {
            r3 = this;
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r1 = "log session ended with error = %d"
            ge.b r2 = com.google.android.gms.internal.cast.C4395f2.f53124j
            r2.a(r1, r0)
            r3.e()
            com.google.android.gms.internal.cast.G2 r0 = r3.f53127c
            com.google.android.gms.internal.cast.t2 r1 = r3.f53131g
            com.google.android.gms.internal.cast.k3 r4 = r0.a(r1, r4)
            com.google.android.gms.internal.cast.v1 r0 = r3.f53125a
            r1 = 228(0xe4, float:3.2E-43)
            r0.a(r4, r1)
            com.google.android.gms.internal.cast.s0 r4 = r3.f53129e
            Re.u0 r0 = r3.f53128d
            r4.removeCallbacks(r0)
            boolean r4 = r3.f53133i
            if (r4 != 0) goto L2f
            r4 = 0
            r3.f53131g = r4
        L2f:
            return
    }

    public final void c() {
            r3 = this;
            com.google.android.gms.internal.cast.s0 r0 = r3.f53129e
            p283ne.C5538m.h(r0)
            Re.u0 r3 = r3.f53128d
            p283ne.C5538m.h(r3)
            r1 = 300000(0x493e0, double:1.482197E-318)
            r0.postDelayed(r3, r1)
            return
    }

    public final void d() {
            r7 = this;
            r0 = 0
            java.lang.Object[] r1 = new java.lang.Object[r0]
            ge.b r2 = com.google.android.gms.internal.cast.C4395f2.f53124j
            java.lang.String r3 = "Create a new ApplicationAnalyticsSession based on CastSession"
            r2.a(r3, r1)
            com.google.android.gms.internal.cast.F r1 = r7.f53126b
            com.google.android.gms.internal.cast.t2 r2 = new com.google.android.gms.internal.cast.t2
            r2.<init>(r1)
            long r3 = com.google.android.gms.internal.cast.C4506t2.f53293r
            r5 = 1
            long r3 = r3 + r5
            com.google.android.gms.internal.cast.C4506t2.f53293r = r3
            r7.f53131g = r2
            ce.e r1 = r7.f53132h
            if (r1 == 0) goto L28
            com.google.android.gms.internal.cast.Z r1 = r1.f37262g
            boolean r1 = r1.A()
            if (r1 == 0) goto L28
            r1 = 1
            goto L29
        L28:
            r1 = r0
        L29:
            r2.f53307o = r1
            com.google.android.gms.internal.cast.t2 r1 = r7.f53131g
            p283ne.C5538m.h(r1)
            ge.b r2 = p060ce.C3202b.f37221n
            java.lang.String r2 = "Must be called from the main thread."
            p283ne.C5538m.d(r2)
            ce.b r3 = p060ce.C3202b.f37223p
            p283ne.C5538m.h(r3)
            p283ne.C5538m.d(r2)
            ce.c r2 = r3.f37228e
            java.lang.String r2 = r2.f37244a
            r1.f53295b = r2
            ce.e r1 = r7.f53132h
            if (r1 != 0) goto L4b
            r1 = 0
            goto L4f
        L4b:
            com.google.android.gms.cast.CastDevice r1 = r1.j()
        L4f:
            if (r1 == 0) goto L54
            r7.f(r1)
        L54:
            com.google.android.gms.internal.cast.t2 r1 = r7.f53131g
            p283ne.C5538m.h(r1)
            ce.e r2 = r7.f53132h
            if (r2 != 0) goto L5e
            goto L62
        L5e:
            int r0 = r2.i()
        L62:
            r1.f53308p = r0
            com.google.android.gms.internal.cast.t2 r7 = r7.f53131g
            p283ne.C5538m.h(r7)
            return
    }

    public final void e() {
            r3 = this;
            boolean r0 = r3.g()
            if (r0 == 0) goto L27
            ce.e r0 = r3.f53132h
            if (r0 == 0) goto Lf
            com.google.android.gms.cast.CastDevice r0 = r0.j()
            goto L10
        Lf:
            r0 = 0
        L10:
            if (r0 == 0) goto L21
            com.google.android.gms.internal.cast.t2 r1 = r3.f53131g
            java.lang.String r1 = r1.f53296c
            java.lang.String r2 = r0.f52759x
            boolean r1 = android.text.TextUtils.equals(r1, r2)
            if (r1 != 0) goto L21
            r3.f(r0)
        L21:
            com.google.android.gms.internal.cast.t2 r3 = r3.f53131g
            p283ne.C5538m.h(r3)
            return
        L27:
            r0 = 0
            java.lang.Object[] r0 = new java.lang.Object[r0]
            ge.b r1 = com.google.android.gms.internal.cast.C4395f2.f53124j
            java.lang.String r2 = "The analyticsSession should not be null for logging. Create a dummy one."
            r1.c(r2, r0)
            r3.d()
            return
    }

    public final void f(com.google.android.gms.cast.CastDevice r2) {
            r1 = this;
            com.google.android.gms.internal.cast.t2 r1 = r1.f53131g
            if (r1 != 0) goto L5
            goto L3d
        L5:
            java.lang.String r0 = r2.f52759x
            r1.f53296c = r0
            ge.D r0 = r2.f52757j
            int r0 = r0.f58725a
            r1.f53300g = r0
            java.lang.String r0 = r2.f52753e
            r1.f53301h = r0
            int r0 = r2.d0()
            r1.f53306n = r0
            ge.d r2 = r2.b0()
            if (r2 == 0) goto L3d
            java.lang.String r0 = r2.f58777d
            if (r0 == 0) goto L25
            r1.f53302i = r0
        L25:
            java.lang.String r0 = r2.f58778e
            if (r0 == 0) goto L2b
            r1.f53303j = r0
        L2b:
            java.lang.String r0 = r2.f58779f
            if (r0 == 0) goto L31
            r1.f53304k = r0
        L31:
            java.lang.String r0 = r2.f58780g
            if (r0 == 0) goto L37
            r1.l = r0
        L37:
            java.lang.String r2 = r2.f58781h
            if (r2 == 0) goto L3d
            r1.f53305m = r2
        L3d:
            return
    }

    public final boolean g() {
            r4 = this;
            com.google.android.gms.internal.cast.t2 r0 = r4.f53131g
            ge.b r1 = com.google.android.gms.internal.cast.C4395f2.f53124j
            r2 = 0
            if (r0 != 0) goto Lf
            java.lang.Object[] r4 = new java.lang.Object[r2]
            java.lang.String r0 = "The analytics session is null when matching with application ID."
            r1.a(r0, r4)
            return r2
        Lf:
            ge.b r0 = p060ce.C3202b.f37221n
            java.lang.String r0 = "Must be called from the main thread."
            p283ne.C5538m.d(r0)
            ce.b r3 = p060ce.C3202b.f37223p
            p283ne.C5538m.h(r3)
            p283ne.C5538m.d(r0)
            ce.c r0 = r3.f37228e
            java.lang.String r0 = r0.f37244a
            if (r0 == 0) goto L38
            com.google.android.gms.internal.cast.t2 r3 = r4.f53131g
            java.lang.String r3 = r3.f53295b
            if (r3 == 0) goto L38
            boolean r3 = android.text.TextUtils.equals(r3, r0)
            if (r3 != 0) goto L31
            goto L38
        L31:
            com.google.android.gms.internal.cast.t2 r4 = r4.f53131g
            p283ne.C5538m.h(r4)
            r4 = 1
            return r4
        L38:
            java.lang.Object[] r4 = new java.lang.Object[]{r0}
            java.lang.String r0 = "The analytics session doesn't match the application ID %s"
            r1.a(r0, r4)
            return r2
    }

    public final boolean h(java.lang.String r3) {
            r2 = this;
            boolean r0 = r2.g()
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            com.google.android.gms.internal.cast.t2 r0 = r2.f53131g
            p283ne.C5538m.h(r0)
            if (r3 == 0) goto L1e
            com.google.android.gms.internal.cast.t2 r2 = r2.f53131g
            java.lang.String r2 = r2.f53299f
            if (r2 == 0) goto L1e
            boolean r2 = android.text.TextUtils.equals(r2, r3)
            if (r2 != 0) goto L1c
            goto L1e
        L1c:
            r2 = 1
            return r2
        L1e:
            java.lang.Object[] r2 = new java.lang.Object[]{r3}
            java.lang.String r3 = "The analytics session doesn't match the receiver session ID %s."
            ge.b r0 = com.google.android.gms.internal.cast.C4395f2.f53124j
            r0.a(r3, r2)
            return r1
    }
}
