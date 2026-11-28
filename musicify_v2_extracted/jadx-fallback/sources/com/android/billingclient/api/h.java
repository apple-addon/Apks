package com.android.billingclient.api;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h extends com.android.billingclient.api.b {

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final android.content.Context f37717I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public volatile int f37718J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public volatile com.google.android.gms.internal.play_billing.InterfaceC4792n f37719K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public volatile p377s6.N f37720L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public volatile java.util.concurrent.ScheduledExecutorService f37721M;

    public h(Bh.b r1, android.content.Context r2, com.android.billingclient.api.a.C0456a r3) {
            r0 = this;
            r0.<init>(r1, r2, r3)
            r1 = 0
            r0.f37718J = r1
            r0.f37717I = r2
            return
    }

    public h(Bh.b r1, android.content.Context r2, p377s6.InterfaceC6270n r3, com.android.billingclient.api.a.C0456a r4) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4)
            r1 = 0
            r0.f37718J = r1
            r0.f37717I = r2
            return
    }

    public static /* synthetic */ void L(com.android.billingclient.api.h r0, p377s6.C6258b r1, p377s6.InterfaceC6259c r2) {
            super.a(r1, r2)
            return
    }

    public static /* synthetic */ void M(com.android.billingclient.api.h r0, com.android.billingclient.api.f r1, p377s6.InterfaceC6266j r2) {
            super.d(r1, r2)
            return
    }

    public final synchronized boolean N() {
            r2 = this;
            monitor-enter(r2)
            int r0 = r2.f37718J     // Catch: java.lang.Throwable -> L11
            r1 = 2
            if (r0 != r1) goto L13
            com.google.android.gms.internal.play_billing.n r0 = r2.f37719K     // Catch: java.lang.Throwable -> L11
            if (r0 == 0) goto L13
            s6.N r0 = r2.f37720L     // Catch: java.lang.Throwable -> L11
            if (r0 == 0) goto L13
            monitor-exit(r2)
            r2 = 1
            return r2
        L11:
            r0 = move-exception
            goto L16
        L13:
            monitor-exit(r2)
            r2 = 0
            return r2
        L16:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L11
            throw r0
    }

    public final com.google.android.gms.internal.play_billing.InterfaceFutureC4801p0 O(int r4) {
            r3 = this;
            boolean r0 = r3.N()
            if (r0 != 0) goto L27
            int r4 = com.google.android.gms.internal.play_billing.C.f53942a
            r4 = 5
            java.lang.String r0 = "BillingClientTesting"
            android.util.Log.isLoggable(r0, r4)
            com.google.android.gms.internal.play_billing.A2 r4 = com.google.android.gms.internal.play_billing.A2.zzaP
            r0 = -1
            java.lang.String r1 = "Billing Override Service connection is disconnected."
            com.android.billingclient.api.d r0 = com.android.billingclient.api.i.a(r0, r1)
            r1 = 28
            r3.P(r1, r0, r4)
            r3 = 0
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            com.google.android.gms.internal.play_billing.n0 r4 = new com.google.android.gms.internal.play_billing.n0
            r4.<init>(r3)
            return r4
        L27:
            s6.J r0 = new s6.J
            r0.<init>(r3, r4)
            com.google.android.gms.internal.play_billing.n3 r3 = new com.google.android.gms.internal.play_billing.n3
            r3.<init>()
            com.google.android.gms.internal.play_billing.q3 r4 = new com.google.android.gms.internal.play_billing.q3
            r4.<init>(r3)
            r3.f54148b = r4
            java.lang.Class<s6.J> r1 = p377s6.J.class
            r3.f54147a = r1
            r0.a(r3)     // Catch: java.lang.Exception -> L44
            java.lang.String r0 = "billingOverrideService.getBillingOverride"
            r3.f54147a = r0     // Catch: java.lang.Exception -> L44
            return r4
        L44:
            r3 = move-exception
            com.google.android.gms.internal.play_billing.a1 r0 = new com.google.android.gms.internal.play_billing.a1
            r0.<init>(r3)
            com.google.android.gms.internal.play_billing.i0 r3 = com.google.android.gms.internal.play_billing.m3.f54140f
            r1 = 0
            com.google.android.gms.internal.play_billing.p3 r2 = r4.f54163b
            boolean r3 = r3.d(r2, r1, r0)
            if (r3 == 0) goto L58
            com.google.android.gms.internal.play_billing.m3.b(r2)
        L58:
            return r4
    }

    public final void P(int r3, com.android.billingclient.api.d r4, com.google.android.gms.internal.play_billing.A2 r5) {
            r2 = this;
            int r0 = p377s6.O.f75262a
            r0 = 0
            com.google.android.gms.internal.play_billing.F2 r1 = com.google.android.gms.internal.play_billing.F2.zza
            com.google.android.gms.internal.play_billing.u2 r3 = p377s6.O.b(r5, r3, r4, r0, r1)
            java.lang.String r4 = "ApiFailure should not be null"
            java.util.Objects.requireNonNull(r3, r4)
            s6.T r2 = r2.f37640h
            r2.a(r3)
            return
    }

    public final void Q(int r2) {
            r1 = this;
            int r0 = p377s6.O.f75262a
            com.google.android.gms.internal.play_billing.F2 r0 = com.google.android.gms.internal.play_billing.F2.zza
            com.google.android.gms.internal.play_billing.x2 r2 = p377s6.O.c(r2, r0)
            java.lang.String r0 = "ApiSuccess should not be null"
            java.util.Objects.requireNonNull(r2, r0)
            s6.T r1 = r1.f37640h
            r1.getClass()
            com.google.android.gms.internal.play_billing.L2 r0 = r1.f75264b     // Catch: java.lang.Throwable -> L18
            r1.j(r2, r0)     // Catch: java.lang.Throwable -> L18
            return
        L18:
            java.lang.String r1 = "BillingLogger"
            com.google.android.gms.internal.play_billing.C.h(r1)
            return
    }

    public final void R(int r8, p448w2.a r9, java.lang.Runnable r10) {
            r7 = this;
            com.google.android.gms.internal.play_billing.p0 r0 = r7.O(r8)
            java.util.concurrent.TimeUnit r1 = java.util.concurrent.TimeUnit.MILLISECONDS
            monitor-enter(r7)
            java.util.concurrent.ScheduledExecutorService r2 = r7.f37721M     // Catch: java.lang.Throwable -> L12
            if (r2 != 0) goto L14
            java.util.concurrent.ScheduledExecutorService r2 = java.util.concurrent.Executors.newSingleThreadScheduledExecutor()     // Catch: java.lang.Throwable -> L12
            r7.f37721M = r2     // Catch: java.lang.Throwable -> L12
            goto L14
        L12:
            r8 = move-exception
            goto L4c
        L14:
            java.util.concurrent.ScheduledExecutorService r2 = r7.f37721M     // Catch: java.lang.Throwable -> L12
            monitor-exit(r7)
            boolean r3 = r0.isDone()
            if (r3 == 0) goto L1e
            goto L3a
        L1e:
            com.google.android.gms.internal.play_billing.s0 r3 = new com.google.android.gms.internal.play_billing.s0
            r3.<init>()
            r3.f54165h = r0
            com.google.android.gms.internal.play_billing.q0 r4 = new com.google.android.gms.internal.play_billing.q0
            r4.<init>()
            r4.f54157a = r3
            r5 = 28500(0x6f54, double:1.4081E-319)
            java.util.concurrent.ScheduledFuture r1 = r2.schedule(r4, r5, r1)
            r3.f54166j = r1
            com.google.android.gms.internal.play_billing.j0 r1 = com.google.android.gms.internal.play_billing.EnumC4777j0.zza
            r0.p(r4, r1)
            r0 = r3
        L3a:
            s6.L r1 = new s6.L
            r1.<init>(r7, r8, r9, r10)
            java.util.concurrent.ExecutorService r7 = r7.g()
            com.google.android.gms.internal.play_billing.m0 r8 = new com.google.android.gms.internal.play_billing.m0
            r8.<init>(r0, r1)
            r0.p(r8, r7)
            return
        L4c:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L12
            throw r8
    }

    @Override // com.android.billingclient.api.b, com.android.billingclient.api.a
    public final void a(p377s6.C6258b r4, p377s6.InterfaceC6259c r5) {
            r3 = this;
            s6.K r0 = new s6.K
            r0.<init>(r5)
            ie.n r1 = new ie.n
            r2 = 1
            r1.<init>(r3, r4, r5, r2)
            r4 = 3
            r3.R(r4, r0, r1)
            return
    }

    @Override // com.android.billingclient.api.b, com.android.billingclient.api.a
    public final void b() {
            r3 = this;
            monitor-enter(r3)
            r0 = 27
            r3.Q(r0)     // Catch: java.lang.Throwable -> L42
            r0 = 3
            s6.N r1 = r3.f37720L     // Catch: java.lang.Throwable -> L25 java.lang.RuntimeException -> L36
            if (r1 == 0) goto L27
            com.google.android.gms.internal.play_billing.n r1 = r3.f37719K     // Catch: java.lang.Throwable -> L25 java.lang.RuntimeException -> L36
            if (r1 == 0) goto L27
            java.lang.String r1 = "BillingClientTesting"
            java.lang.String r2 = "Unbinding from Billing Override Service."
            com.google.android.gms.internal.play_billing.C.g(r1, r2)     // Catch: java.lang.Throwable -> L25 java.lang.RuntimeException -> L36
            android.content.Context r1 = r3.f37717I     // Catch: java.lang.Throwable -> L25 java.lang.RuntimeException -> L36
            s6.N r2 = r3.f37720L     // Catch: java.lang.Throwable -> L25 java.lang.RuntimeException -> L36
            r1.unbindService(r2)     // Catch: java.lang.Throwable -> L25 java.lang.RuntimeException -> L36
            s6.N r1 = new s6.N     // Catch: java.lang.Throwable -> L25 java.lang.RuntimeException -> L36
            r1.<init>(r3)     // Catch: java.lang.Throwable -> L25 java.lang.RuntimeException -> L36
            r3.f37720L = r1     // Catch: java.lang.Throwable -> L25 java.lang.RuntimeException -> L36
            goto L27
        L25:
            r1 = move-exception
            goto L44
        L27:
            r1 = 0
            r3.f37719K = r1     // Catch: java.lang.Throwable -> L25 java.lang.RuntimeException -> L36
            java.util.concurrent.ScheduledExecutorService r2 = r3.f37721M     // Catch: java.lang.Throwable -> L25 java.lang.RuntimeException -> L36
            if (r2 == 0) goto L3b
            java.util.concurrent.ScheduledExecutorService r2 = r3.f37721M     // Catch: java.lang.Throwable -> L25 java.lang.RuntimeException -> L36
            r2.shutdownNow()     // Catch: java.lang.Throwable -> L25 java.lang.RuntimeException -> L36
            r3.f37721M = r1     // Catch: java.lang.Throwable -> L25 java.lang.RuntimeException -> L36
            goto L3b
        L36:
            java.lang.String r1 = "BillingClientTesting"
            com.google.android.gms.internal.play_billing.C.h(r1)     // Catch: java.lang.Throwable -> L25
        L3b:
            r3.f37718J = r0     // Catch: java.lang.Throwable -> L42
            monitor-exit(r3)
            super.b()
            return
        L42:
            r0 = move-exception
            goto L47
        L44:
            r3.f37718J = r0     // Catch: java.lang.Throwable -> L42
            throw r1     // Catch: java.lang.Throwable -> L42
        L47:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L42
            throw r0
    }

    @Override // com.android.billingclient.api.b, com.android.billingclient.api.a
    public final com.android.billingclient.api.d c(android.app.Activity r9, com.android.billingclient.api.c r10) {
            r8 = this;
            java.lang.String r0 = "BillingClientTesting"
            r1 = 2
            com.google.android.gms.internal.play_billing.p0 r2 = r8.O(r1)
            r3 = 0
            r4 = 28
            java.util.concurrent.TimeUnit r5 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch: java.lang.Exception -> L19 java.util.concurrent.TimeoutException -> L30
            r6 = 28500(0x6f54, double:1.4081E-319)
            java.lang.Object r2 = r2.get(r6, r5)     // Catch: java.lang.Exception -> L19 java.util.concurrent.TimeoutException -> L30
            java.lang.Integer r2 = (java.lang.Integer) r2     // Catch: java.lang.Exception -> L19 java.util.concurrent.TimeoutException -> L30
            int r3 = r2.intValue()     // Catch: java.lang.Exception -> L19 java.util.concurrent.TimeoutException -> L30
            goto L3a
        L19:
            r2 = move-exception
            boolean r2 = r2 instanceof java.lang.InterruptedException
            if (r2 == 0) goto L25
            java.lang.Thread r2 = java.lang.Thread.currentThread()
            r2.interrupt()
        L25:
            com.google.android.gms.internal.play_billing.A2 r2 = com.google.android.gms.internal.play_billing.A2.zzaQ
            com.android.billingclient.api.d r5 = com.android.billingclient.api.i.f37727F
            r8.P(r4, r5, r2)
            com.google.android.gms.internal.play_billing.C.h(r0)
            goto L3a
        L30:
            com.google.android.gms.internal.play_billing.A2 r2 = com.google.android.gms.internal.play_billing.A2.zzaX
            com.android.billingclient.api.d r5 = com.android.billingclient.api.i.f37727F
            r8.P(r4, r5, r2)
            com.google.android.gms.internal.play_billing.C.h(r0)
        L3a:
            if (r3 <= 0) goto L4b
            java.lang.String r9 = "Billing override value was set by a license tester."
            com.android.billingclient.api.d r9 = com.android.billingclient.api.i.a(r3, r9)
            com.google.android.gms.internal.play_billing.A2 r10 = com.google.android.gms.internal.play_billing.A2.zzaO
            r8.P(r1, r9, r10)
            r8.K(r9)
            goto L5b
        L4b:
            com.android.billingclient.api.d r9 = super.c(r9, r10)     // Catch: java.lang.Exception -> L50
            goto L5b
        L50:
            com.google.android.gms.internal.play_billing.A2 r9 = com.google.android.gms.internal.play_billing.A2.zzaY
            com.android.billingclient.api.d r10 = com.android.billingclient.api.i.f37735h
            r8.P(r1, r10, r9)
            com.google.android.gms.internal.play_billing.C.h(r0)
            r9 = r10
        L5b:
            return r9
    }

    @Override // com.android.billingclient.api.b, com.android.billingclient.api.a
    public final void d(com.android.billingclient.api.f r3, p377s6.InterfaceC6266j r4) {
            r2 = this;
            s6.H r0 = new s6.H
            r0.<init>(r4)
            s6.I r1 = new s6.I
            r1.<init>(r2, r3, r4)
            r3 = 7
            r2.R(r3, r0, r1)
            return
    }

    @Override // com.android.billingclient.api.b, com.android.billingclient.api.a
    public final void f(p377s6.InterfaceC6260d r10) {
            r9 = this;
            monitor-enter(r9)
            boolean r0 = r9.N()     // Catch: java.lang.Throwable -> L16
            r1 = 26
            if (r0 == 0) goto L19
            java.lang.String r0 = "BillingClientTesting"
            java.lang.String r2 = "Billing Override Service connection is valid. No need to re-initialize."
            com.google.android.gms.internal.play_billing.C.g(r0, r2)     // Catch: java.lang.Throwable -> L16
            r9.Q(r1)     // Catch: java.lang.Throwable -> L16
            monitor-exit(r9)
            goto Ld1
        L16:
            r10 = move-exception
            goto Ld5
        L19:
            int r0 = r9.f37718J     // Catch: java.lang.Throwable -> L16
            r2 = 1
            r3 = 5
            if (r0 != r2) goto L29
            java.lang.String r0 = "BillingClientTesting"
            int r1 = com.google.android.gms.internal.play_billing.C.f53942a     // Catch: java.lang.Throwable -> L16
            android.util.Log.isLoggable(r0, r3)     // Catch: java.lang.Throwable -> L16
            monitor-exit(r9)
            goto Ld1
        L29:
            int r0 = r9.f37718J     // Catch: java.lang.Throwable -> L16
            r4 = 3
            if (r0 != r4) goto L44
            java.lang.String r0 = "BillingClientTesting"
            int r2 = com.google.android.gms.internal.play_billing.C.f53942a     // Catch: java.lang.Throwable -> L16
            android.util.Log.isLoggable(r0, r3)     // Catch: java.lang.Throwable -> L16
            java.lang.String r0 = "Billing Override Service connection is disconnected."
            com.google.android.gms.internal.play_billing.A2 r2 = com.google.android.gms.internal.play_billing.A2.zzL     // Catch: java.lang.Throwable -> L16
            r3 = -1
            com.android.billingclient.api.d r0 = com.android.billingclient.api.i.a(r3, r0)     // Catch: java.lang.Throwable -> L16
            r9.P(r1, r0, r2)     // Catch: java.lang.Throwable -> L16
            monitor-exit(r9)
            goto Ld1
        L44:
            r9.f37718J = r2     // Catch: java.lang.Throwable -> L16
            java.lang.String r0 = "BillingClientTesting"
            java.lang.String r4 = "Starting Billing Override Service setup."
            com.google.android.gms.internal.play_billing.C.g(r0, r4)     // Catch: java.lang.Throwable -> L16
            s6.N r0 = new s6.N     // Catch: java.lang.Throwable -> L16
            r0.<init>(r9)     // Catch: java.lang.Throwable -> L16
            r9.f37720L = r0     // Catch: java.lang.Throwable -> L16
            android.content.Intent r0 = new android.content.Intent     // Catch: java.lang.Throwable -> L16
            java.lang.String r4 = "com.google.android.apps.play.billingtestcompanion.BillingOverrideService.BIND"
            r0.<init>(r4)     // Catch: java.lang.Throwable -> L16
            java.lang.String r4 = "com.google.android.apps.play.billingtestcompanion"
            r0.setPackage(r4)     // Catch: java.lang.Throwable -> L16
            android.content.Context r4 = r9.f37717I     // Catch: java.lang.Throwable -> L16
            android.content.pm.PackageManager r5 = r4.getPackageManager()     // Catch: java.lang.Throwable -> L16
            r6 = 0
            java.util.List r5 = r5.queryIntentServices(r0, r6)     // Catch: java.lang.Throwable -> L16
            com.google.android.gms.internal.play_billing.A2 r7 = com.google.android.gms.internal.play_billing.A2.zza     // Catch: java.lang.Throwable -> L16
            if (r5 == 0) goto Lbb
            boolean r8 = r5.isEmpty()     // Catch: java.lang.Throwable -> L16
            if (r8 != 0) goto Lbb
            java.lang.Object r5 = r5.get(r6)     // Catch: java.lang.Throwable -> L16
            android.content.pm.ResolveInfo r5 = (android.content.pm.ResolveInfo) r5     // Catch: java.lang.Throwable -> L16
            android.content.pm.ServiceInfo r5 = r5.serviceInfo     // Catch: java.lang.Throwable -> L16
            if (r5 == 0) goto Lbd
            java.lang.String r7 = r5.packageName     // Catch: java.lang.Throwable -> L16
            java.lang.String r5 = r5.name     // Catch: java.lang.Throwable -> L16
            java.lang.String r8 = "com.google.android.apps.play.billingtestcompanion"
            boolean r8 = java.util.Objects.equals(r7, r8)     // Catch: java.lang.Throwable -> L16
            if (r8 == 0) goto Lb3
            if (r5 == 0) goto Lb3
            android.content.ComponentName r8 = new android.content.ComponentName     // Catch: java.lang.Throwable -> L16
            r8.<init>(r7, r5)     // Catch: java.lang.Throwable -> L16
            android.content.Intent r5 = new android.content.Intent     // Catch: java.lang.Throwable -> L16
            r5.<init>(r0)     // Catch: java.lang.Throwable -> L16
            r5.setComponent(r8)     // Catch: java.lang.Throwable -> L16
            s6.N r0 = r9.f37720L     // Catch: java.lang.Throwable -> L16
            boolean r0 = r4.bindService(r5, r0, r2)     // Catch: java.lang.Throwable -> L16
            if (r0 == 0) goto Lab
            java.lang.String r0 = "BillingClientTesting"
            java.lang.String r1 = "Billing Override Service was bonded successfully."
            com.google.android.gms.internal.play_billing.C.g(r0, r1)     // Catch: java.lang.Throwable -> L16
            monitor-exit(r9)
            goto Ld1
        Lab:
            java.lang.String r0 = "BillingClientTesting"
            com.google.android.gms.internal.play_billing.A2 r7 = com.google.android.gms.internal.play_billing.A2.zzM     // Catch: java.lang.Throwable -> L16
            android.util.Log.isLoggable(r0, r3)     // Catch: java.lang.Throwable -> L16
            goto Lbd
        Lb3:
            java.lang.String r0 = "BillingClientTesting"
            com.google.android.gms.internal.play_billing.A2 r7 = com.google.android.gms.internal.play_billing.A2.zzM     // Catch: java.lang.Throwable -> L16
            android.util.Log.isLoggable(r0, r3)     // Catch: java.lang.Throwable -> L16
            goto Lbd
        Lbb:
            com.google.android.gms.internal.play_billing.A2 r7 = com.google.android.gms.internal.play_billing.A2.zzO     // Catch: java.lang.Throwable -> L16
        Lbd:
            r9.f37718J = r6     // Catch: java.lang.Throwable -> L16
            java.lang.String r0 = "BillingClientTesting"
            java.lang.String r2 = "Billing Override Service unavailable on device."
            com.google.android.gms.internal.play_billing.C.g(r0, r2)     // Catch: java.lang.Throwable -> L16
            java.lang.String r0 = "Billing Override Service unavailable on device."
            r2 = 2
            com.android.billingclient.api.d r0 = com.android.billingclient.api.i.a(r2, r0)     // Catch: java.lang.Throwable -> L16
            r9.P(r1, r0, r7)     // Catch: java.lang.Throwable -> L16
            monitor-exit(r9)
        Ld1:
            r9.F(r10)
            return
        Ld5:
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L16
            throw r10
    }
}
