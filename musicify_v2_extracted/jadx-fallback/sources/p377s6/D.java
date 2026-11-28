package p377s6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class D implements android.content.ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p377s6.InterfaceC6260d f75235a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.gms.internal.play_billing.C4815t f75236b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.gms.internal.play_billing.C4815t f75237c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.android.billingclient.api.b f75238d;

    public D(com.android.billingclient.api.b r2, p377s6.InterfaceC6260d r3) {
            r1 = this;
            r1.<init>()
            java.util.Objects.requireNonNull(r2)
            r1.f75238d = r2
            com.google.android.gms.internal.play_billing.t r0 = new com.google.android.gms.internal.play_billing.t
            com.google.android.gms.internal.play_billing.w r2 = r2.f37632H
            r0.<init>(r2)
            r1.f75236b = r0
            com.google.android.gms.internal.play_billing.t r0 = new com.google.android.gms.internal.play_billing.t
            r0.<init>(r2)
            r1.f75237c = r0
            r1.f75235a = r3
            return
    }

    public final java.lang.Long a(boolean r9) {
            r8 = this;
            r0 = 0
            r1 = 0
            if (r9 == 0) goto L3f
            com.android.billingclient.api.b r9 = r8.f75238d     // Catch: java.lang.Throwable -> L7a
            java.lang.Object r9 = r9.f37633a     // Catch: java.lang.Throwable -> L7a
            monitor-enter(r9)     // Catch: java.lang.Throwable -> L7a
            com.google.android.gms.internal.play_billing.t r8 = r8.f75236b     // Catch: java.lang.Throwable -> L31
            boolean r2 = r8.f54168b     // Catch: java.lang.Throwable -> L31
            if (r2 == 0) goto L3b
            com.google.android.gms.internal.play_billing.w r2 = r8.f54167a     // Catch: java.lang.Throwable -> L31
            long r2 = r2.a()     // Catch: java.lang.Throwable -> L31
            boolean r4 = r8.f54168b     // Catch: java.lang.Throwable -> L31
            if (r4 == 0) goto L33
            r8.f54168b = r0     // Catch: java.lang.Throwable -> L31
            long r4 = r8.f54169c     // Catch: java.lang.Throwable -> L31
            long r6 = r8.f54170d     // Catch: java.lang.Throwable -> L31
            long r2 = r2 - r6
            long r2 = r2 + r4
            r8.f54169c = r2     // Catch: java.lang.Throwable -> L31
            java.util.concurrent.TimeUnit r8 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch: java.lang.Throwable -> L31
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.NANOSECONDS     // Catch: java.lang.Throwable -> L31
            long r2 = r8.convert(r2, r0)     // Catch: java.lang.Throwable -> L31
            java.lang.Long r8 = java.lang.Long.valueOf(r2)     // Catch: java.lang.Throwable -> L31
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L31
            return r8
        L31:
            r8 = move-exception
            goto L3d
        L33:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L31
            java.lang.String r0 = "This stopwatch is already stopped."
            r8.<init>(r0)     // Catch: java.lang.Throwable -> L31
            throw r8     // Catch: java.lang.Throwable -> L31
        L3b:
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L31
            return r1
        L3d:
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L31
            throw r8     // Catch: java.lang.Throwable -> L7a
        L3f:
            com.android.billingclient.api.b r9 = r8.f75238d     // Catch: java.lang.Throwable -> L7a
            java.lang.Object r9 = r9.f37633a     // Catch: java.lang.Throwable -> L7a
            monitor-enter(r9)     // Catch: java.lang.Throwable -> L7a
            com.google.android.gms.internal.play_billing.t r8 = r8.f75237c     // Catch: java.lang.Throwable -> L6c
            boolean r2 = r8.f54168b     // Catch: java.lang.Throwable -> L6c
            if (r2 == 0) goto L76
            com.google.android.gms.internal.play_billing.w r2 = r8.f54167a     // Catch: java.lang.Throwable -> L6c
            long r2 = r2.a()     // Catch: java.lang.Throwable -> L6c
            boolean r4 = r8.f54168b     // Catch: java.lang.Throwable -> L6c
            if (r4 == 0) goto L6e
            r8.f54168b = r0     // Catch: java.lang.Throwable -> L6c
            long r4 = r8.f54169c     // Catch: java.lang.Throwable -> L6c
            long r6 = r8.f54170d     // Catch: java.lang.Throwable -> L6c
            long r2 = r2 - r6
            long r2 = r2 + r4
            r8.f54169c = r2     // Catch: java.lang.Throwable -> L6c
            java.util.concurrent.TimeUnit r8 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch: java.lang.Throwable -> L6c
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.NANOSECONDS     // Catch: java.lang.Throwable -> L6c
            long r2 = r8.convert(r2, r0)     // Catch: java.lang.Throwable -> L6c
            java.lang.Long r8 = java.lang.Long.valueOf(r2)     // Catch: java.lang.Throwable -> L6c
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L6c
            return r8
        L6c:
            r8 = move-exception
            goto L78
        L6e:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L6c
            java.lang.String r0 = "This stopwatch is already stopped."
            r8.<init>(r0)     // Catch: java.lang.Throwable -> L6c
            throw r8     // Catch: java.lang.Throwable -> L6c
        L76:
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L6c
            return r1
        L78:
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L6c
            throw r8     // Catch: java.lang.Throwable -> L7a
        L7a:
            java.lang.String r8 = "BillingClient"
            com.google.android.gms.internal.play_billing.C.h(r8)
            return r1
    }

    public final void b(com.android.billingclient.api.d r3, com.google.android.gms.internal.play_billing.A2 r4, java.lang.String r5, boolean r6, int r7) {
            r2 = this;
            com.google.android.gms.internal.play_billing.y2 r0 = com.google.android.gms.internal.play_billing.B2.u()     // Catch: java.lang.Throwable -> La3
            int r1 = r3.f37672a     // Catch: java.lang.Throwable -> La3
            r0.h(r1)     // Catch: java.lang.Throwable -> La3
            java.lang.String r3 = r3.f37674c     // Catch: java.lang.Throwable -> La3
            r0.e()     // Catch: java.lang.Throwable -> La3
            com.google.android.gms.internal.play_billing.p1 r1 = r0.f54127b     // Catch: java.lang.Throwable -> La3
            com.google.android.gms.internal.play_billing.B2 r1 = (com.google.android.gms.internal.play_billing.B2) r1     // Catch: java.lang.Throwable -> La3
            com.google.android.gms.internal.play_billing.B2.w(r1, r3)     // Catch: java.lang.Throwable -> La3
            r0.g(r4)     // Catch: java.lang.Throwable -> La3
            r0.e()     // Catch: java.lang.Throwable -> La3
            com.google.android.gms.internal.play_billing.p1 r3 = r0.f54127b     // Catch: java.lang.Throwable -> La3
            com.google.android.gms.internal.play_billing.B2 r3 = (com.google.android.gms.internal.play_billing.B2) r3     // Catch: java.lang.Throwable -> La3
            com.google.android.gms.internal.play_billing.B2.x(r3, r7)     // Catch: java.lang.Throwable -> La3
            if (r5 == 0) goto L2e
            r0.e()     // Catch: java.lang.Throwable -> La3
            com.google.android.gms.internal.play_billing.p1 r3 = r0.f54127b     // Catch: java.lang.Throwable -> La3
            com.google.android.gms.internal.play_billing.B2 r3 = (com.google.android.gms.internal.play_billing.B2) r3     // Catch: java.lang.Throwable -> La3
            com.google.android.gms.internal.play_billing.B2.v(r3, r5)     // Catch: java.lang.Throwable -> La3
        L2e:
            java.lang.Long r3 = r2.a(r6)     // Catch: java.lang.Throwable -> La3
            com.android.billingclient.api.b r2 = r2.f75238d
            if (r6 == 0) goto L73
            com.google.android.gms.internal.play_billing.j3 r4 = com.google.android.gms.internal.play_billing.k3.t()     // Catch: java.lang.Throwable -> La3
            r5 = 0
            r4.g(r5)     // Catch: java.lang.Throwable -> La3
            r4.h()     // Catch: java.lang.Throwable -> La3
            r4.e()     // Catch: java.lang.Throwable -> La3
            com.google.android.gms.internal.play_billing.p1 r5 = r4.f54127b     // Catch: java.lang.Throwable -> La3
            com.google.android.gms.internal.play_billing.k3 r5 = (com.google.android.gms.internal.play_billing.k3) r5     // Catch: java.lang.Throwable -> La3
            com.google.android.gms.internal.play_billing.k3.x(r5, r7)     // Catch: java.lang.Throwable -> La3
            if (r3 == 0) goto L5b
            long r5 = r3.longValue()     // Catch: java.lang.Throwable -> La3
            r4.e()     // Catch: java.lang.Throwable -> La3
            com.google.android.gms.internal.play_billing.p1 r3 = r4.f54127b     // Catch: java.lang.Throwable -> La3
            com.google.android.gms.internal.play_billing.k3 r3 = (com.google.android.gms.internal.play_billing.k3) r3     // Catch: java.lang.Throwable -> La3
            com.google.android.gms.internal.play_billing.k3.w(r3, r5)     // Catch: java.lang.Throwable -> La3
        L5b:
            com.google.android.gms.internal.play_billing.t2 r3 = com.google.android.gms.internal.play_billing.C4822u2.w()     // Catch: java.lang.Throwable -> La3
            r3.g(r0)     // Catch: java.lang.Throwable -> La3
            r5 = 6
            r3.i(r5)     // Catch: java.lang.Throwable -> La3
            r3.h(r4)     // Catch: java.lang.Throwable -> La3
            com.google.android.gms.internal.play_billing.p1 r3 = r3.b()     // Catch: java.lang.Throwable -> La3
            com.google.android.gms.internal.play_billing.u2 r3 = (com.google.android.gms.internal.play_billing.C4822u2) r3     // Catch: java.lang.Throwable -> La3
            r2.B(r3)     // Catch: java.lang.Throwable -> La3
            return
        L73:
            com.google.android.gms.internal.play_billing.e3 r4 = com.google.android.gms.internal.play_billing.f3.t()     // Catch: java.lang.Throwable -> La3
            r4.e()     // Catch: java.lang.Throwable -> La3
            com.google.android.gms.internal.play_billing.p1 r5 = r4.f54127b     // Catch: java.lang.Throwable -> La3
            com.google.android.gms.internal.play_billing.f3 r5 = (com.google.android.gms.internal.play_billing.f3) r5     // Catch: java.lang.Throwable -> La3
            com.google.android.gms.internal.play_billing.p1 r6 = r0.b()     // Catch: java.lang.Throwable -> La3
            com.google.android.gms.internal.play_billing.B2 r6 = (com.google.android.gms.internal.play_billing.B2) r6     // Catch: java.lang.Throwable -> La3
            com.google.android.gms.internal.play_billing.f3.u(r5, r6)     // Catch: java.lang.Throwable -> La3
            if (r3 == 0) goto L97
            long r5 = r3.longValue()     // Catch: java.lang.Throwable -> La3
            r4.e()     // Catch: java.lang.Throwable -> La3
            com.google.android.gms.internal.play_billing.p1 r3 = r4.f54127b     // Catch: java.lang.Throwable -> La3
            com.google.android.gms.internal.play_billing.f3 r3 = (com.google.android.gms.internal.play_billing.f3) r3     // Catch: java.lang.Throwable -> La3
            com.google.android.gms.internal.play_billing.f3.v(r3, r5)     // Catch: java.lang.Throwable -> La3
        L97:
            s6.T r2 = r2.f37640h     // Catch: java.lang.Throwable -> La3
            com.google.android.gms.internal.play_billing.p1 r3 = r4.b()     // Catch: java.lang.Throwable -> La3
            com.google.android.gms.internal.play_billing.f3 r3 = (com.google.android.gms.internal.play_billing.f3) r3     // Catch: java.lang.Throwable -> La3
            r2.h(r3)     // Catch: java.lang.Throwable -> La3
            return
        La3:
            java.lang.String r2 = "BillingClient"
            com.google.android.gms.internal.play_billing.C.h(r2)
            return
    }

    public final void c(int r5, boolean r6) {
            r4 = this;
            java.lang.Long r0 = r4.a(r6)     // Catch: java.lang.Throwable -> L97
            r1 = 0
            com.android.billingclient.api.b r4 = r4.f75238d
            if (r6 == 0) goto L56
            com.google.android.gms.internal.play_billing.w2 r6 = com.google.android.gms.internal.play_billing.C4834x2.u()     // Catch: java.lang.Throwable -> L97
            r6.e()     // Catch: java.lang.Throwable -> L97
            com.google.android.gms.internal.play_billing.p1 r2 = r6.f54127b     // Catch: java.lang.Throwable -> L97
            com.google.android.gms.internal.play_billing.x2 r2 = (com.google.android.gms.internal.play_billing.C4834x2) r2     // Catch: java.lang.Throwable -> L97
            r3 = 6
            com.google.android.gms.internal.play_billing.C4834x2.t(r2, r3)     // Catch: java.lang.Throwable -> L97
            com.google.android.gms.internal.play_billing.j3 r2 = com.google.android.gms.internal.play_billing.k3.t()     // Catch: java.lang.Throwable -> L97
            r2.g(r1)     // Catch: java.lang.Throwable -> L97
            r2.h()     // Catch: java.lang.Throwable -> L97
            r2.e()     // Catch: java.lang.Throwable -> L97
            com.google.android.gms.internal.play_billing.p1 r1 = r2.f54127b     // Catch: java.lang.Throwable -> L97
            com.google.android.gms.internal.play_billing.k3 r1 = (com.google.android.gms.internal.play_billing.k3) r1     // Catch: java.lang.Throwable -> L97
            com.google.android.gms.internal.play_billing.k3.x(r1, r5)     // Catch: java.lang.Throwable -> L97
            if (r0 == 0) goto L3c
            long r0 = r0.longValue()     // Catch: java.lang.Throwable -> L97
            r2.e()     // Catch: java.lang.Throwable -> L97
            com.google.android.gms.internal.play_billing.p1 r5 = r2.f54127b     // Catch: java.lang.Throwable -> L97
            com.google.android.gms.internal.play_billing.k3 r5 = (com.google.android.gms.internal.play_billing.k3) r5     // Catch: java.lang.Throwable -> L97
            com.google.android.gms.internal.play_billing.k3.w(r5, r0)     // Catch: java.lang.Throwable -> L97
        L3c:
            r6.e()     // Catch: java.lang.Throwable -> L97
            com.google.android.gms.internal.play_billing.p1 r5 = r6.f54127b     // Catch: java.lang.Throwable -> L97
            com.google.android.gms.internal.play_billing.x2 r5 = (com.google.android.gms.internal.play_billing.C4834x2) r5     // Catch: java.lang.Throwable -> L97
            com.google.android.gms.internal.play_billing.p1 r0 = r2.b()     // Catch: java.lang.Throwable -> L97
            com.google.android.gms.internal.play_billing.k3 r0 = (com.google.android.gms.internal.play_billing.k3) r0     // Catch: java.lang.Throwable -> L97
            com.google.android.gms.internal.play_billing.C4834x2.z(r5, r0)     // Catch: java.lang.Throwable -> L97
            com.google.android.gms.internal.play_billing.p1 r5 = r6.b()     // Catch: java.lang.Throwable -> L97
            com.google.android.gms.internal.play_billing.x2 r5 = (com.google.android.gms.internal.play_billing.C4834x2) r5     // Catch: java.lang.Throwable -> L97
            r4.C(r5)     // Catch: java.lang.Throwable -> L97
            return
        L56:
            com.google.android.gms.internal.play_billing.e3 r6 = com.google.android.gms.internal.play_billing.f3.t()     // Catch: java.lang.Throwable -> L97
            com.google.android.gms.internal.play_billing.y2 r2 = com.google.android.gms.internal.play_billing.B2.u()     // Catch: java.lang.Throwable -> L97
            r2.h(r1)     // Catch: java.lang.Throwable -> L97
            r2.e()     // Catch: java.lang.Throwable -> L97
            com.google.android.gms.internal.play_billing.p1 r1 = r2.f54127b     // Catch: java.lang.Throwable -> L97
            com.google.android.gms.internal.play_billing.B2 r1 = (com.google.android.gms.internal.play_billing.B2) r1     // Catch: java.lang.Throwable -> L97
            com.google.android.gms.internal.play_billing.B2.x(r1, r5)     // Catch: java.lang.Throwable -> L97
            r6.e()     // Catch: java.lang.Throwable -> L97
            com.google.android.gms.internal.play_billing.p1 r5 = r6.f54127b     // Catch: java.lang.Throwable -> L97
            com.google.android.gms.internal.play_billing.f3 r5 = (com.google.android.gms.internal.play_billing.f3) r5     // Catch: java.lang.Throwable -> L97
            com.google.android.gms.internal.play_billing.p1 r1 = r2.b()     // Catch: java.lang.Throwable -> L97
            com.google.android.gms.internal.play_billing.B2 r1 = (com.google.android.gms.internal.play_billing.B2) r1     // Catch: java.lang.Throwable -> L97
            com.google.android.gms.internal.play_billing.f3.u(r5, r1)     // Catch: java.lang.Throwable -> L97
            if (r0 == 0) goto L8b
            long r0 = r0.longValue()     // Catch: java.lang.Throwable -> L97
            r6.e()     // Catch: java.lang.Throwable -> L97
            com.google.android.gms.internal.play_billing.p1 r5 = r6.f54127b     // Catch: java.lang.Throwable -> L97
            com.google.android.gms.internal.play_billing.f3 r5 = (com.google.android.gms.internal.play_billing.f3) r5     // Catch: java.lang.Throwable -> L97
            com.google.android.gms.internal.play_billing.f3.v(r5, r0)     // Catch: java.lang.Throwable -> L97
        L8b:
            s6.T r4 = r4.f37640h     // Catch: java.lang.Throwable -> L97
            com.google.android.gms.internal.play_billing.p1 r5 = r6.b()     // Catch: java.lang.Throwable -> L97
            com.google.android.gms.internal.play_billing.f3 r5 = (com.google.android.gms.internal.play_billing.f3) r5     // Catch: java.lang.Throwable -> L97
            r4.h(r5)     // Catch: java.lang.Throwable -> L97
            return
        L97:
            java.lang.String r4 = "BillingClient"
            com.google.android.gms.internal.play_billing.C.h(r4)
            return
    }

    public final void d(com.android.billingclient.api.d r4) {
            r3 = this;
            com.android.billingclient.api.b r0 = r3.f75238d
            java.lang.Object r1 = r0.f37633a
            monitor-enter(r1)
            int r0 = r0.f37634b     // Catch: java.lang.Throwable -> Lc
            r2 = 3
            if (r0 != r2) goto Le
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lc
            return
        Lc:
            r3 = move-exception
            goto L1b
        Le:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lc
            s6.d r3 = r3.f75235a     // Catch: java.lang.Throwable -> L15
            r3.onBillingSetupFinished(r4)     // Catch: java.lang.Throwable -> L15
            return
        L15:
            java.lang.String r3 = "BillingClient"
            com.google.android.gms.internal.play_billing.C.h(r3)
            return
        L1b:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lc
            throw r3
    }

    public final void e(java.lang.Exception r9, boolean r10, int r11) {
            r8 = this;
            java.lang.String r0 = "BillingClient"
            com.google.android.gms.internal.play_billing.C.h(r0)
            boolean r0 = r9 instanceof android.os.DeadObjectException
            if (r0 == 0) goto Ld
            com.google.android.gms.internal.play_billing.A2 r1 = com.google.android.gms.internal.play_billing.A2.zzbB
        Lb:
            r4 = r1
            goto L1e
        Ld:
            boolean r1 = r9 instanceof android.os.RemoteException
            if (r1 == 0) goto L14
            com.google.android.gms.internal.play_billing.A2 r1 = com.google.android.gms.internal.play_billing.A2.zzbD
            goto Lb
        L14:
            boolean r1 = r9 instanceof java.lang.SecurityException
            if (r1 == 0) goto L1b
            com.google.android.gms.internal.play_billing.A2 r1 = com.google.android.gms.internal.play_billing.A2.zzbC
            goto Lb
        L1b:
            com.google.android.gms.internal.play_billing.A2 r1 = com.google.android.gms.internal.play_billing.A2.zzbA
            goto Lb
        L1e:
            java.lang.String r5 = p377s6.O.a(r9)
            r9 = 0
            com.android.billingclient.api.b r1 = r8.f75238d
            r1.E(r9)
            if (r0 == 0) goto L31
            com.android.billingclient.api.d r9 = com.android.billingclient.api.i.f37737j
        L2c:
            r2 = r8
            r3 = r9
            r6 = r10
            r7 = r11
            goto L34
        L31:
            com.android.billingclient.api.d r9 = com.android.billingclient.api.i.f37735h
            goto L2c
        L34:
            r2.b(r3, r4, r5, r6, r7)
            if (r0 == 0) goto L3c
            com.android.billingclient.api.d r8 = com.android.billingclient.api.i.f37737j
            goto L3e
        L3c:
            com.android.billingclient.api.d r8 = com.android.billingclient.api.i.f37735h
        L3e:
            r2.d(r8)
            return
    }

    public final void f(java.lang.Exception r9, boolean r10) {
            r8 = this;
            java.lang.String r0 = "BillingClient"
            com.google.android.gms.internal.play_billing.C.h(r0)
            boolean r0 = r9 instanceof android.os.DeadObjectException
            if (r0 == 0) goto Ld
            com.google.android.gms.internal.play_billing.A2 r1 = com.google.android.gms.internal.play_billing.A2.zzaM
        Lb:
            r4 = r1
            goto L1e
        Ld:
            boolean r1 = r9 instanceof android.os.RemoteException
            if (r1 == 0) goto L14
            com.google.android.gms.internal.play_billing.A2 r1 = com.google.android.gms.internal.play_billing.A2.zzaL
            goto Lb
        L14:
            boolean r1 = r9 instanceof java.lang.SecurityException
            if (r1 == 0) goto L1b
            com.google.android.gms.internal.play_billing.A2 r1 = com.google.android.gms.internal.play_billing.A2.zzaN
            goto Lb
        L1b:
            com.google.android.gms.internal.play_billing.A2 r1 = com.google.android.gms.internal.play_billing.A2.zzP
            goto Lb
        L1e:
            com.google.android.gms.internal.play_billing.A2 r1 = com.google.android.gms.internal.play_billing.A2.zzP
            boolean r1 = r4.equals(r1)
            if (r1 == 0) goto L2c
            java.lang.String r9 = p377s6.O.a(r9)
        L2a:
            r5 = r9
            goto L2e
        L2c:
            r9 = 0
            goto L2a
        L2e:
            r9 = 0
            com.android.billingclient.api.b r1 = r8.f75238d
            r1.E(r9)
            if (r0 == 0) goto L3a
            com.android.billingclient.api.d r9 = com.android.billingclient.api.i.f37737j
        L38:
            r3 = r9
            goto L3d
        L3a:
            com.android.billingclient.api.d r9 = com.android.billingclient.api.i.f37735h
            goto L38
        L3d:
            r7 = 0
            r2 = r8
            r6 = r10
            r2.b(r3, r4, r5, r6, r7)
            if (r0 == 0) goto L48
            com.android.billingclient.api.d r8 = com.android.billingclient.api.i.f37737j
            goto L4a
        L48:
            com.android.billingclient.api.d r8 = com.android.billingclient.api.i.f37735h
        L4a:
            r2.d(r8)
            return
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(android.content.ComponentName r5) {
            r4 = this;
            java.lang.String r5 = "BillingClient"
            int r0 = com.google.android.gms.internal.play_billing.C.f53942a
            r0 = 5
            android.util.Log.isLoggable(r5, r0)
            r5 = 0
            com.android.billingclient.api.b r0 = r4.f75238d     // Catch: java.lang.Throwable -> L76
            java.lang.Object r1 = r0.f37633a     // Catch: java.lang.Throwable -> L76
            monitor-enter(r1)     // Catch: java.lang.Throwable -> L76
            int r2 = r0.f37634b     // Catch: java.lang.Throwable -> L73
            r3 = 1
            if (r2 != r3) goto L14
            goto L15
        L14:
            r3 = r5
        L15:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L73
            if (r3 == 0) goto L45
            s6.T r0 = r0.f37640h     // Catch: java.lang.Throwable -> L76
            com.google.android.gms.internal.play_billing.t2 r1 = com.google.android.gms.internal.play_billing.C4822u2.w()     // Catch: java.lang.Throwable -> L76
            r2 = 6
            r1.i(r2)     // Catch: java.lang.Throwable -> L76
            com.google.android.gms.internal.play_billing.y2 r2 = com.google.android.gms.internal.play_billing.B2.u()     // Catch: java.lang.Throwable -> L76
            com.google.android.gms.internal.play_billing.A2 r3 = com.google.android.gms.internal.play_billing.A2.zzbf     // Catch: java.lang.Throwable -> L76
            r2.g(r3)     // Catch: java.lang.Throwable -> L76
            r1.g(r2)     // Catch: java.lang.Throwable -> L76
            com.google.android.gms.internal.play_billing.j3 r2 = com.google.android.gms.internal.play_billing.k3.t()     // Catch: java.lang.Throwable -> L76
            r2.g(r5)     // Catch: java.lang.Throwable -> L76
            r2.h()     // Catch: java.lang.Throwable -> L76
            r1.h(r2)     // Catch: java.lang.Throwable -> L76
            com.google.android.gms.internal.play_billing.p1 r1 = r1.b()     // Catch: java.lang.Throwable -> L76
            com.google.android.gms.internal.play_billing.u2 r1 = (com.google.android.gms.internal.play_billing.C4822u2) r1     // Catch: java.lang.Throwable -> L76
            r0.a(r1)     // Catch: java.lang.Throwable -> L76
            goto L7b
        L45:
            s6.T r0 = r0.f37640h     // Catch: java.lang.Throwable -> L76
            com.google.android.gms.internal.play_billing.D2 r1 = com.google.android.gms.internal.play_billing.D2.t()     // Catch: java.lang.Throwable -> L76
            r0.getClass()     // Catch: java.lang.Throwable -> L76
            com.google.android.gms.internal.play_billing.W2 r2 = com.google.android.gms.internal.play_billing.X2.v()     // Catch: java.lang.Throwable -> L6d
            com.google.android.gms.internal.play_billing.L2 r3 = r0.f75264b     // Catch: java.lang.Throwable -> L6d
            r2.g(r3)     // Catch: java.lang.Throwable -> L6d
            r2.e()     // Catch: java.lang.Throwable -> L6d
            com.google.android.gms.internal.play_billing.p1 r3 = r2.f54127b     // Catch: java.lang.Throwable -> L6d
            com.google.android.gms.internal.play_billing.X2 r3 = (com.google.android.gms.internal.play_billing.X2) r3     // Catch: java.lang.Throwable -> L6d
            com.google.android.gms.internal.play_billing.X2.y(r3, r1)     // Catch: java.lang.Throwable -> L6d
            com.google.android.gms.internal.play_billing.p1 r1 = r2.b()     // Catch: java.lang.Throwable -> L6d
            com.google.android.gms.internal.play_billing.X2 r1 = (com.google.android.gms.internal.play_billing.X2) r1     // Catch: java.lang.Throwable -> L6d
            s6.U r0 = r0.f75265c     // Catch: java.lang.Throwable -> L6d
            r0.a(r1)     // Catch: java.lang.Throwable -> L6d
            goto L7b
        L6d:
            java.lang.String r0 = "BillingLogger"
            com.google.android.gms.internal.play_billing.C.h(r0)     // Catch: java.lang.Throwable -> L76
            goto L7b
        L73:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L73
            throw r0     // Catch: java.lang.Throwable -> L76
        L76:
            java.lang.String r0 = "BillingClient"
            com.google.android.gms.internal.play_billing.C.h(r0)
        L7b:
            com.android.billingclient.api.b r0 = r4.f75238d
            java.lang.Object r1 = r0.f37633a
            monitor-enter(r1)
            int r2 = r0.f37634b     // Catch: java.lang.Throwable -> L9d
            r3 = 3
            if (r2 == r3) goto L9f
            int r2 = r0.f37634b     // Catch: java.lang.Throwable -> L9d
            if (r2 != 0) goto L8a
            goto L9f
        L8a:
            r0.E(r5)     // Catch: java.lang.Throwable -> L9d
            r0.G()     // Catch: java.lang.Throwable -> L9d
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L9d
            s6.d r4 = r4.f75235a     // Catch: java.lang.Throwable -> L97
            r4.onBillingServiceDisconnected()     // Catch: java.lang.Throwable -> L97
            goto La0
        L97:
            java.lang.String r4 = "BillingClient"
            com.google.android.gms.internal.play_billing.C.h(r4)
            return
        L9d:
            r4 = move-exception
            goto La1
        L9f:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L9d
        La0:
            return
        La1:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L9d
            throw r4
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(android.content.ComponentName r9, android.os.IBinder r10) {
            r8 = this;
            java.lang.String r9 = "BillingClient"
            java.lang.String r0 = "Billing service connected."
            com.google.android.gms.internal.play_billing.C.g(r9, r0)
            com.android.billingclient.api.b r9 = r8.f75238d
            java.lang.Object r1 = r9.f37633a
            monitor-enter(r1)
            int r0 = r9.f37634b     // Catch: java.lang.Throwable -> L13
            r2 = 3
            if (r0 != r2) goto L16
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L13
            return
        L13:
            r0 = move-exception
            r8 = r0
            goto L5a
        L16:
            int r0 = com.google.android.gms.internal.play_billing.AbstractBinderC4756e.f54092f     // Catch: java.lang.Throwable -> L13
            if (r10 != 0) goto L1c
            r10 = 0
            goto L30
        L1c:
            java.lang.String r0 = "com.android.vending.billing.IInAppBillingService"
            android.os.IInterface r2 = r10.queryLocalInterface(r0)     // Catch: java.lang.Throwable -> L13
            boolean r3 = r2 instanceof com.google.android.gms.internal.play_billing.InterfaceC4760f     // Catch: java.lang.Throwable -> L13
            if (r3 == 0) goto L2a
            r10 = r2
            com.google.android.gms.internal.play_billing.f r10 = (com.google.android.gms.internal.play_billing.InterfaceC4760f) r10     // Catch: java.lang.Throwable -> L13
            goto L30
        L2a:
            com.google.android.gms.internal.play_billing.d r2 = new com.google.android.gms.internal.play_billing.d     // Catch: java.lang.Throwable -> L13
            r2.<init>(r10, r0)     // Catch: java.lang.Throwable -> L13
            r10 = r2
        L30:
            r9.f37641i = r10     // Catch: java.lang.Throwable -> L13
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L13
            s6.B r2 = new s6.B
            r2.<init>(r8)
            s6.C r5 = new s6.C
            r5.<init>(r8)
            android.os.Handler r6 = r9.i()
            java.util.concurrent.ExecutorService r7 = r9.g()
            r3 = 30000(0x7530, double:1.4822E-319)
            java.util.concurrent.Future r10 = com.android.billingclient.api.b.h(r2, r3, r5, r6, r7)
            if (r10 != 0) goto L59
            com.android.billingclient.api.d r10 = r9.l()
            com.google.android.gms.internal.play_billing.A2 r0 = com.google.android.gms.internal.play_billing.A2.zzy
            r9.D(r10, r0)
            r8.d(r10)
        L59:
            return
        L5a:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L13
            throw r8
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(android.content.ComponentName r7) {
            r6 = this;
            java.lang.String r7 = "BillingClient"
            int r0 = com.google.android.gms.internal.play_billing.C.f53942a
            r0 = 5
            android.util.Log.isLoggable(r7, r0)
            r7 = 0
            com.android.billingclient.api.b r0 = r6.f75238d     // Catch: java.lang.Throwable -> L79
            java.lang.Object r1 = r0.f37633a     // Catch: java.lang.Throwable -> L79
            monitor-enter(r1)     // Catch: java.lang.Throwable -> L79
            int r2 = r0.f37634b     // Catch: java.lang.Throwable -> L76
            r3 = 1
            if (r2 != r3) goto L14
            goto L15
        L14:
            r3 = r7
        L15:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L76
            if (r3 == 0) goto L45
            s6.T r0 = r0.f37640h     // Catch: java.lang.Throwable -> L79
            com.google.android.gms.internal.play_billing.t2 r1 = com.google.android.gms.internal.play_billing.C4822u2.w()     // Catch: java.lang.Throwable -> L79
            r2 = 6
            r1.i(r2)     // Catch: java.lang.Throwable -> L79
            com.google.android.gms.internal.play_billing.y2 r2 = com.google.android.gms.internal.play_billing.B2.u()     // Catch: java.lang.Throwable -> L79
            com.google.android.gms.internal.play_billing.A2 r3 = com.google.android.gms.internal.play_billing.A2.zzbe     // Catch: java.lang.Throwable -> L79
            r2.g(r3)     // Catch: java.lang.Throwable -> L79
            r1.g(r2)     // Catch: java.lang.Throwable -> L79
            com.google.android.gms.internal.play_billing.j3 r2 = com.google.android.gms.internal.play_billing.k3.t()     // Catch: java.lang.Throwable -> L79
            r2.g(r7)     // Catch: java.lang.Throwable -> L79
            r2.h()     // Catch: java.lang.Throwable -> L79
            r1.h(r2)     // Catch: java.lang.Throwable -> L79
            com.google.android.gms.internal.play_billing.p1 r1 = r1.b()     // Catch: java.lang.Throwable -> L79
            com.google.android.gms.internal.play_billing.u2 r1 = (com.google.android.gms.internal.play_billing.C4822u2) r1     // Catch: java.lang.Throwable -> L79
            r0.a(r1)     // Catch: java.lang.Throwable -> L79
            goto L7e
        L45:
            s6.T r0 = r0.f37640h     // Catch: java.lang.Throwable -> L79
            com.google.android.gms.internal.play_billing.i3 r1 = com.google.android.gms.internal.play_billing.i3.t()     // Catch: java.lang.Throwable -> L79
            r0.getClass()     // Catch: java.lang.Throwable -> L79
            if (r1 != 0) goto L51
            goto L7e
        L51:
            com.google.android.gms.internal.play_billing.W2 r2 = com.google.android.gms.internal.play_billing.X2.v()     // Catch: java.lang.Throwable -> L70
            com.google.android.gms.internal.play_billing.L2 r3 = r0.f75264b     // Catch: java.lang.Throwable -> L70
            r2.g(r3)     // Catch: java.lang.Throwable -> L70
            r2.e()     // Catch: java.lang.Throwable -> L70
            com.google.android.gms.internal.play_billing.p1 r3 = r2.f54127b     // Catch: java.lang.Throwable -> L70
            com.google.android.gms.internal.play_billing.X2 r3 = (com.google.android.gms.internal.play_billing.X2) r3     // Catch: java.lang.Throwable -> L70
            com.google.android.gms.internal.play_billing.X2.u(r3, r1)     // Catch: java.lang.Throwable -> L70
            s6.U r0 = r0.f75265c     // Catch: java.lang.Throwable -> L70
            com.google.android.gms.internal.play_billing.p1 r1 = r2.b()     // Catch: java.lang.Throwable -> L70
            com.google.android.gms.internal.play_billing.X2 r1 = (com.google.android.gms.internal.play_billing.X2) r1     // Catch: java.lang.Throwable -> L70
            r0.a(r1)     // Catch: java.lang.Throwable -> L70
            goto L7e
        L70:
            java.lang.String r0 = "BillingLogger"
            com.google.android.gms.internal.play_billing.C.h(r0)     // Catch: java.lang.Throwable -> L79
            goto L7e
        L76:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L76
            throw r0     // Catch: java.lang.Throwable -> L79
        L79:
            java.lang.String r0 = "BillingClient"
            com.google.android.gms.internal.play_billing.C.h(r0)
        L7e:
            com.android.billingclient.api.b r0 = r6.f75238d
            java.lang.Object r1 = r0.f37633a
            monitor-enter(r1)
            boolean r2 = Gj.C1149a.f5514e     // Catch: java.lang.Throwable -> L9d
            r3 = 0
            r5 = 3
            if (r2 == 0) goto La1
            int r2 = r0.f37634b     // Catch: java.lang.Throwable -> L9d
            if (r2 == r5) goto L9f
            int r2 = r0.f37634b     // Catch: java.lang.Throwable -> L9d
            if (r2 != 0) goto L93
            goto L9f
        L93:
            com.google.android.gms.internal.play_billing.t r2 = r6.f75237c     // Catch: java.lang.Throwable -> L9d
            r2.f54169c = r3     // Catch: java.lang.Throwable -> L9d
            r2.f54168b = r7     // Catch: java.lang.Throwable -> L9d
            r2.a()     // Catch: java.lang.Throwable -> L9d
            goto Lb0
        L9d:
            r6 = move-exception
            goto Lc0
        L9f:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L9d
            goto Lb9
        La1:
            com.google.android.gms.internal.play_billing.t r2 = r6.f75237c     // Catch: java.lang.Throwable -> L9d
            r2.f54169c = r3     // Catch: java.lang.Throwable -> L9d
            r2.f54168b = r7     // Catch: java.lang.Throwable -> L9d
            r2.a()     // Catch: java.lang.Throwable -> L9d
            int r2 = r0.f37634b     // Catch: java.lang.Throwable -> L9d
            if (r2 != r5) goto Lb0
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L9d
            goto Lb9
        Lb0:
            r0.E(r7)     // Catch: java.lang.Throwable -> L9d
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L9d
            s6.d r6 = r6.f75235a     // Catch: java.lang.Throwable -> Lba
            r6.onBillingServiceDisconnected()     // Catch: java.lang.Throwable -> Lba
        Lb9:
            return
        Lba:
            java.lang.String r6 = "BillingClient"
            com.google.android.gms.internal.play_billing.C.h(r6)
            return
        Lc0:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L9d
            throw r6
    }
}
