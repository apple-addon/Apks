package com.google.android.gms.internal.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class F1 implements p060ce.InterfaceC3211k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.internal.cast.C4395f2 f52900a;

    public F1(com.google.android.gms.internal.cast.C4395f2 r1) {
            r0 = this;
            r0.<init>()
            r0.f52900a = r1
            return
    }

    @Override // p060ce.InterfaceC3211k
    public final /* synthetic */ void onSessionEnded(p060ce.AbstractC3209i r1, int r2) {
            r0 = this;
            ce.e r1 = (p060ce.C3205e) r1
            com.google.android.gms.internal.cast.f2 r0 = r0.f52900a
            r0.f53132h = r1
            r0.b(r2)
            return
    }

    @Override // p060ce.InterfaceC3211k
    public final /* synthetic */ void onSessionEnding(p060ce.AbstractC3209i r1) {
            r0 = this;
            ce.e r1 = (p060ce.C3205e) r1
            com.google.android.gms.internal.cast.f2 r0 = r0.f52900a
            r0.f53132h = r1
            return
    }

    @Override // p060ce.InterfaceC3211k
    public final /* synthetic */ void onSessionResumeFailed(p060ce.AbstractC3209i r1, int r2) {
            r0 = this;
            ce.e r1 = (p060ce.C3205e) r1
            com.google.android.gms.internal.cast.f2 r0 = r0.f52900a
            r0.f53132h = r1
            r0.b(r2)
            return
    }

    @Override // p060ce.InterfaceC3211k
    public final void onSessionResumed(p060ce.AbstractC3209i r4, boolean r5) {
            r3 = this;
            ce.e r4 = (p060ce.C3205e) r4
            ge.b r0 = com.google.android.gms.internal.cast.C4395f2.f53124j
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r5)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            ge.b r1 = com.google.android.gms.internal.cast.C4395f2.f53124j
            java.lang.String r2 = "onSessionResumed with wasSuspended = %b"
            r1.a(r2, r0)
            com.google.android.gms.internal.cast.f2 r3 = r3.f52900a
            r3.f53132h = r4
            r3.e()
            com.google.android.gms.internal.cast.t2 r4 = r3.f53131g
            p283ne.C5538m.h(r4)
            com.google.android.gms.internal.cast.t2 r4 = r3.f53131g
            com.google.android.gms.internal.cast.G2 r0 = r3.f53127c
            com.google.android.gms.internal.cast.j3 r4 = r0.b(r4)
            com.google.android.gms.internal.cast.c3 r0 = r4.h()
            com.google.android.gms.internal.cast.b3 r0 = com.google.android.gms.internal.cast.C4372c3.q(r0)
            r0.e()
            com.google.android.gms.internal.cast.K6 r1 = r0.f52922b
            com.google.android.gms.internal.cast.c3 r1 = (com.google.android.gms.internal.cast.C4372c3) r1
            r1.t(r5)
            r4.e()
            com.google.android.gms.internal.cast.K6 r5 = r4.f52922b
            com.google.android.gms.internal.cast.k3 r5 = (com.google.android.gms.internal.cast.C4436k3) r5
            com.google.android.gms.internal.cast.K6 r0 = r0.g()
            com.google.android.gms.internal.cast.c3 r0 = (com.google.android.gms.internal.cast.C4372c3) r0
            r5.z(r0)
            com.google.android.gms.internal.cast.K6 r4 = r4.g()
            com.google.android.gms.internal.cast.k3 r4 = (com.google.android.gms.internal.cast.C4436k3) r4
            com.google.android.gms.internal.cast.v1 r5 = r3.f53125a
            r0 = 227(0xe3, float:3.18E-43)
            r5.a(r4, r0)
            r3.a()
            r3.c()
            return
    }

    @Override // p060ce.InterfaceC3211k
    public final void onSessionResuming(p060ce.AbstractC3209i r10, java.lang.String r11) {
            r9 = this;
            ce.e r10 = (p060ce.C3205e) r10
            java.lang.Object[] r0 = new java.lang.Object[]{r11}
            ge.b r1 = com.google.android.gms.internal.cast.C4395f2.f53124j
            java.lang.String r2 = "onSessionResuming with sessionId = %s"
            r1.a(r2, r0)
            com.google.android.gms.internal.cast.f2 r9 = r9.f52900a
            r9.f53132h = r10
            boolean r10 = r9.h(r11)
            r0 = 1
            r2 = 0
            if (r10 == 0) goto L27
            java.lang.Object[] r10 = new java.lang.Object[r2]
            java.lang.String r11 = "Use the existing ApplicationAnalyticsSession if it is available and valid."
            r1.a(r11, r10)
            com.google.android.gms.internal.cast.t2 r10 = r9.f53131g
            p283ne.C5538m.h(r10)
            goto L133
        L27:
            android.content.SharedPreferences r10 = r9.f53130f
            com.google.android.gms.internal.cast.F r3 = r9.f53126b
            if (r10 != 0) goto L31
            ge.b r10 = com.google.android.gms.internal.cast.C4506t2.f53292q
            goto Ld1
        L31:
            com.google.android.gms.internal.cast.t2 r4 = new com.google.android.gms.internal.cast.t2
            r4.<init>(r3)
            java.lang.String r5 = "is_output_switcher_enabled"
            boolean r5 = r10.getBoolean(r5, r2)
            r4.f53307o = r5
            java.lang.String r5 = "application_id"
            boolean r6 = r10.contains(r5)
            if (r6 == 0) goto Ld1
            java.lang.String r6 = ""
            java.lang.String r5 = r10.getString(r5, r6)
            r4.f53295b = r5
            java.lang.String r5 = "receiver_metrics_id"
            boolean r7 = r10.contains(r5)
            if (r7 == 0) goto Ld1
            java.lang.String r5 = r10.getString(r5, r6)
            r4.f53296c = r5
            java.lang.String r5 = "analytics_session_id"
            boolean r7 = r10.contains(r5)
            if (r7 == 0) goto Ld1
            r7 = 0
            long r7 = r10.getLong(r5, r7)
            r4.f53297d = r7
            java.lang.String r5 = "event_sequence_number"
            boolean r7 = r10.contains(r5)
            if (r7 == 0) goto Ld1
            int r5 = r10.getInt(r5, r2)
            r4.f53298e = r5
            java.lang.String r5 = "receiver_session_id"
            boolean r7 = r10.contains(r5)
            if (r7 == 0) goto Ld1
            java.lang.String r5 = r10.getString(r5, r6)
            r4.f53299f = r5
            java.lang.String r5 = "device_capabilities"
            int r5 = r10.getInt(r5, r2)
            r4.f53300g = r5
            java.lang.String r5 = "device_model_name"
            java.lang.String r5 = r10.getString(r5, r6)
            r4.f53301h = r5
            java.lang.String r5 = "manufacturer"
            java.lang.String r5 = r10.getString(r5, r6)
            r4.f53302i = r5
            java.lang.String r5 = "product_name"
            java.lang.String r5 = r10.getString(r5, r6)
            r4.f53303j = r5
            java.lang.String r5 = "build_type"
            java.lang.String r5 = r10.getString(r5, r6)
            r4.f53304k = r5
            java.lang.String r5 = "cast_build_version"
            java.lang.String r5 = r10.getString(r5, r6)
            r4.l = r5
            java.lang.String r5 = "system_build_number"
            java.lang.String r5 = r10.getString(r5, r6)
            r4.f53305m = r5
            java.lang.String r5 = "device_category"
            int r5 = r10.getInt(r5, r2)
            r4.f53306n = r5
            java.lang.String r5 = "analytics_session_start_type"
            int r10 = r10.getInt(r5, r2)
            r4.f53308p = r10
            goto Ld2
        Ld1:
            r4 = 0
        Ld2:
            r9.f53131g = r4
            boolean r10 = r9.h(r11)
            r4 = 1
            if (r10 == 0) goto Lf0
            java.lang.Object[] r10 = new java.lang.Object[r2]
            java.lang.String r11 = "Use the restored ApplicationAnalyticsSession if it is valid."
            r1.a(r11, r10)
            com.google.android.gms.internal.cast.t2 r10 = r9.f53131g
            p283ne.C5538m.h(r10)
            com.google.android.gms.internal.cast.t2 r10 = r9.f53131g
            long r10 = r10.f53297d
            long r10 = r10 + r4
            com.google.android.gms.internal.cast.C4506t2.f53293r = r10
            goto L133
        Lf0:
            java.lang.Object[] r10 = new java.lang.Object[r2]
            java.lang.String r6 = "The restored ApplicationAnalyticsSession is not valid, create a new one."
            r1.a(r6, r10)
            com.google.android.gms.internal.cast.t2 r10 = new com.google.android.gms.internal.cast.t2
            r10.<init>(r3)
            long r6 = com.google.android.gms.internal.cast.C4506t2.f53293r
            long r6 = r6 + r4
            com.google.android.gms.internal.cast.C4506t2.f53293r = r6
            r9.f53131g = r10
            ce.e r1 = r9.f53132h
            if (r1 == 0) goto L110
            com.google.android.gms.internal.cast.Z r1 = r1.f37262g
            boolean r1 = r1.A()
            if (r1 == 0) goto L110
            r2 = r0
        L110:
            r10.f53307o = r2
            com.google.android.gms.internal.cast.t2 r10 = r9.f53131g
            p283ne.C5538m.h(r10)
            ge.b r1 = p060ce.C3202b.f37221n
            java.lang.String r1 = "Must be called from the main thread."
            p283ne.C5538m.d(r1)
            ce.b r2 = p060ce.C3202b.f37223p
            p283ne.C5538m.h(r2)
            p283ne.C5538m.d(r1)
            ce.c r1 = r2.f37228e
            java.lang.String r1 = r1.f37244a
            r10.f53295b = r1
            com.google.android.gms.internal.cast.t2 r10 = r9.f53131g
            p283ne.C5538m.h(r10)
            r10.f53299f = r11
        L133:
            com.google.android.gms.internal.cast.t2 r10 = r9.f53131g
            p283ne.C5538m.h(r10)
            com.google.android.gms.internal.cast.t2 r10 = r9.f53131g
            com.google.android.gms.internal.cast.G2 r11 = r9.f53127c
            com.google.android.gms.internal.cast.j3 r10 = r11.b(r10)
            com.google.android.gms.internal.cast.c3 r11 = r10.h()
            com.google.android.gms.internal.cast.b3 r11 = com.google.android.gms.internal.cast.C4372c3.q(r11)
            r11.e()
            com.google.android.gms.internal.cast.K6 r1 = r11.f52922b
            com.google.android.gms.internal.cast.c3 r1 = (com.google.android.gms.internal.cast.C4372c3) r1
            r2 = 10
            r1.v(r2)
            com.google.android.gms.internal.cast.K6 r11 = r11.g()
            com.google.android.gms.internal.cast.c3 r11 = (com.google.android.gms.internal.cast.C4372c3) r11
            r10.i(r11)
            com.google.android.gms.internal.cast.c3 r11 = r10.h()
            com.google.android.gms.internal.cast.b3 r11 = com.google.android.gms.internal.cast.C4372c3.q(r11)
            r11.e()
            com.google.android.gms.internal.cast.K6 r1 = r11.f52922b
            com.google.android.gms.internal.cast.c3 r1 = (com.google.android.gms.internal.cast.C4372c3) r1
            r1.t(r0)
            r10.e()
            com.google.android.gms.internal.cast.K6 r0 = r10.f52922b
            com.google.android.gms.internal.cast.k3 r0 = (com.google.android.gms.internal.cast.C4436k3) r0
            com.google.android.gms.internal.cast.K6 r11 = r11.g()
            com.google.android.gms.internal.cast.c3 r11 = (com.google.android.gms.internal.cast.C4372c3) r11
            r0.z(r11)
            com.google.android.gms.internal.cast.K6 r10 = r10.g()
            com.google.android.gms.internal.cast.k3 r10 = (com.google.android.gms.internal.cast.C4436k3) r10
            com.google.android.gms.internal.cast.v1 r9 = r9.f53125a
            r11 = 226(0xe2, float:3.17E-43)
            r9.a(r10, r11)
            return
    }

    @Override // p060ce.InterfaceC3211k
    public final /* synthetic */ void onSessionStartFailed(p060ce.AbstractC3209i r1, int r2) {
            r0 = this;
            ce.e r1 = (p060ce.C3205e) r1
            com.google.android.gms.internal.cast.f2 r0 = r0.f52900a
            r0.f53132h = r1
            r0.b(r2)
            return
    }

    @Override // p060ce.InterfaceC3211k
    public final void onSessionStarted(p060ce.AbstractC3209i r4, java.lang.String r5) {
            r3 = this;
            ce.e r4 = (p060ce.C3205e) r4
            java.lang.Object[] r0 = new java.lang.Object[]{r5}
            ge.b r1 = com.google.android.gms.internal.cast.C4395f2.f53124j
            java.lang.String r2 = "onSessionStarted with sessionId = %s"
            r1.a(r2, r0)
            com.google.android.gms.internal.cast.f2 r3 = r3.f52900a
            r3.f53132h = r4
            r3.e()
            com.google.android.gms.internal.cast.t2 r4 = r3.f53131g
            r4.f53299f = r5
            com.google.android.gms.internal.cast.G2 r5 = r3.f53127c
            com.google.android.gms.internal.cast.j3 r4 = r5.b(r4)
            com.google.android.gms.internal.cast.K6 r4 = r4.g()
            com.google.android.gms.internal.cast.k3 r4 = (com.google.android.gms.internal.cast.C4436k3) r4
            com.google.android.gms.internal.cast.v1 r5 = r3.f53125a
            r0 = 222(0xde, float:3.11E-43)
            r5.a(r4, r0)
            r3.a()
            r3.c()
            return
    }

    @Override // p060ce.InterfaceC3211k
    public final void onSessionStarting(p060ce.AbstractC3209i r5) {
            r4 = this;
            ce.e r5 = (p060ce.C3205e) r5
            ge.b r0 = com.google.android.gms.internal.cast.C4395f2.f53124j
            r1 = 0
            java.lang.Object[] r2 = new java.lang.Object[r1]
            java.lang.String r3 = "onSessionStarting"
            r0.a(r3, r2)
            com.google.android.gms.internal.cast.f2 r4 = r4.f52900a
            r4.f53132h = r5
            com.google.android.gms.internal.cast.t2 r5 = r4.f53131g
            if (r5 == 0) goto L1b
            java.lang.Object[] r5 = new java.lang.Object[r1]
            java.lang.String r1 = "Start a session while there's already an active session. Create a new one."
            r0.c(r1, r5)
        L1b:
            r4.d()
            com.google.android.gms.internal.cast.t2 r5 = r4.f53131g
            com.google.android.gms.internal.cast.G2 r0 = r4.f53127c
            com.google.android.gms.internal.cast.j3 r0 = r0.b(r5)
            int r5 = r5.f53308p
            r1 = 1
            if (r5 != r1) goto L48
            com.google.android.gms.internal.cast.c3 r5 = r0.h()
            com.google.android.gms.internal.cast.b3 r5 = com.google.android.gms.internal.cast.C4372c3.q(r5)
            r5.e()
            com.google.android.gms.internal.cast.K6 r1 = r5.f52922b
            com.google.android.gms.internal.cast.c3 r1 = (com.google.android.gms.internal.cast.C4372c3) r1
            r2 = 17
            r1.v(r2)
            com.google.android.gms.internal.cast.K6 r5 = r5.g()
            com.google.android.gms.internal.cast.c3 r5 = (com.google.android.gms.internal.cast.C4372c3) r5
            r0.i(r5)
        L48:
            com.google.android.gms.internal.cast.K6 r5 = r0.g()
            com.google.android.gms.internal.cast.k3 r5 = (com.google.android.gms.internal.cast.C4436k3) r5
            com.google.android.gms.internal.cast.v1 r4 = r4.f53125a
            r0 = 221(0xdd, float:3.1E-43)
            r4.a(r5, r0)
            return
    }

    @Override // p060ce.InterfaceC3211k
    public final void onSessionSuspended(p060ce.AbstractC3209i r4, int r5) {
            r3 = this;
            ce.e r4 = (p060ce.C3205e) r4
            ge.b r0 = com.google.android.gms.internal.cast.C4395f2.f53124j
            java.lang.Integer r0 = java.lang.Integer.valueOf(r5)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            ge.b r1 = com.google.android.gms.internal.cast.C4395f2.f53124j
            java.lang.String r2 = "onSessionSuspended with reason = %d"
            r1.a(r2, r0)
            com.google.android.gms.internal.cast.f2 r3 = r3.f52900a
            r3.f53132h = r4
            r3.e()
            com.google.android.gms.internal.cast.t2 r4 = r3.f53131g
            p283ne.C5538m.h(r4)
            com.google.android.gms.internal.cast.t2 r4 = r3.f53131g
            com.google.android.gms.internal.cast.G2 r0 = r3.f53127c
            com.google.android.gms.internal.cast.k3 r4 = r0.a(r4, r5)
            com.google.android.gms.internal.cast.v1 r5 = r3.f53125a
            r0 = 225(0xe1, float:3.15E-43)
            r5.a(r4, r0)
            r3.a()
            com.google.android.gms.internal.cast.s0 r4 = r3.f53129e
            Re.u0 r3 = r3.f53128d
            r4.removeCallbacks(r3)
            return
    }
}
