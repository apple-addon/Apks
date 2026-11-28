package com.google.android.gms.common.api.internal;

import p227ke.k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@com.google.android.gms.common.annotation.KeepName
public abstract class BasePendingResult<R extends p227ke.k> extends p227ke.h<R> {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final p245le.d0 f52831m = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object f52832a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.gms.common.api.internal.BasePendingResult.a f52833b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.concurrent.CountDownLatch f52834c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.ArrayList f52835d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public p227ke.l f52836e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicReference f52837f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public p227ke.k f52838g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.google.android.gms.common.api.Status f52839h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile boolean f52840i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f52841j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f52842k;
    public boolean l;

    @com.google.android.gms.common.annotation.KeepName
    private p245le.e0 resultGuardian;

    /* JADX INFO: compiled from: MusicApp */
    public static class a<R extends p227ke.k> extends Ge.f {
        @Override // android.os.Handler
        public final void handleMessage(android.os.Message r2) {
                r1 = this;
                int r1 = r2.what
                r0 = 1
                if (r1 == r0) goto L27
                r0 = 2
                if (r1 == r0) goto L1d
                java.lang.String r1 = java.lang.String.valueOf(r1)
                int r1 = r1.length()
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                int r1 = r1 + 34
                r2.<init>(r1)
                java.lang.Exception r1 = new java.lang.Exception
                r1.<init>()
                return
            L1d:
                java.lang.Object r1 = r2.obj
                com.google.android.gms.common.api.internal.BasePendingResult r1 = (com.google.android.gms.common.api.internal.BasePendingResult) r1
                com.google.android.gms.common.api.Status r2 = com.google.android.gms.common.api.Status.f52825h
                r1.e(r2)
                return
            L27:
                java.lang.Object r1 = r2.obj
                android.util.Pair r1 = (android.util.Pair) r1
                java.lang.Object r2 = r1.first
                ke.l r2 = (p227ke.l) r2
                java.lang.Object r1 = r1.second
                ke.k r1 = (p227ke.k) r1
                r2.a(r1)     // Catch: java.lang.RuntimeException -> L37
                return
            L37:
                r2 = move-exception
                com.google.android.gms.common.api.internal.BasePendingResult.k(r1)
                throw r2
        }
    }

    static {
            le.d0 r0 = new le.d0
            r0.<init>()
            com.google.android.gms.common.api.internal.BasePendingResult.f52831m = r0
            return
    }

    @java.lang.Deprecated
    public BasePendingResult() {
            r2 = this;
            r2.<init>()
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            r2.f52832a = r0
            java.util.concurrent.CountDownLatch r0 = new java.util.concurrent.CountDownLatch
            r1 = 1
            r0.<init>(r1)
            r2.f52834c = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r2.f52835d = r0
            java.util.concurrent.atomic.AtomicReference r0 = new java.util.concurrent.atomic.AtomicReference
            r0.<init>()
            r2.f52837f = r0
            r0 = 0
            r2.l = r0
            com.google.android.gms.common.api.internal.BasePendingResult$a r0 = new com.google.android.gms.common.api.internal.BasePendingResult$a
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            r0.<init>(r1)
            r2.f52833b = r0
            java.lang.ref.WeakReference r2 = new java.lang.ref.WeakReference
            r0 = 0
            r2.<init>(r0)
            return
    }

    @java.lang.Deprecated
    public BasePendingResult(android.os.Looper r3) {
            r2 = this;
            r2.<init>()
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            r2.f52832a = r0
            java.util.concurrent.CountDownLatch r0 = new java.util.concurrent.CountDownLatch
            r1 = 1
            r0.<init>(r1)
            r2.f52834c = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r2.f52835d = r0
            java.util.concurrent.atomic.AtomicReference r0 = new java.util.concurrent.atomic.AtomicReference
            r0.<init>()
            r2.f52837f = r0
            r0 = 0
            r2.l = r0
            com.google.android.gms.common.api.internal.BasePendingResult$a r0 = new com.google.android.gms.common.api.internal.BasePendingResult$a
            r0.<init>(r3)
            r2.f52833b = r0
            java.lang.ref.WeakReference r2 = new java.lang.ref.WeakReference
            r3 = 0
            r2.<init>(r3)
            return
    }

    public BasePendingResult(p245le.D r3) {
            r2 = this;
            r2.<init>()
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            r2.f52832a = r0
            java.util.concurrent.CountDownLatch r0 = new java.util.concurrent.CountDownLatch
            r1 = 1
            r0.<init>(r1)
            r2.f52834c = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r2.f52835d = r0
            java.util.concurrent.atomic.AtomicReference r0 = new java.util.concurrent.atomic.AtomicReference
            r0.<init>()
            r2.f52837f = r0
            r0 = 0
            r2.l = r0
            if (r3 == 0) goto L2a
            ke.f r0 = r3.f64344b
            android.os.Looper r0 = r0.f62873g
            goto L2e
        L2a:
            android.os.Looper r0 = android.os.Looper.getMainLooper()
        L2e:
            com.google.android.gms.common.api.internal.BasePendingResult$a r1 = new com.google.android.gms.common.api.internal.BasePendingResult$a
            r1.<init>(r0)
            r2.f52833b = r1
            java.lang.ref.WeakReference r2 = new java.lang.ref.WeakReference
            r2.<init>(r3)
            return
    }

    public static void k(p227ke.k r1) {
            boolean r0 = r1 instanceof p227ke.i
            if (r0 == 0) goto L14
            r0 = r1
            ke.i r0 = (p227ke.i) r0     // Catch: java.lang.RuntimeException -> Lb
            r0.release()     // Catch: java.lang.RuntimeException -> Lb
            return
        Lb:
            java.lang.String r1 = java.lang.String.valueOf(r1)
            java.lang.String r0 = "Unable to release "
            r0.concat(r1)
        L14:
            return
    }

    public /* bridge */ /* synthetic */ void a(p227ke.k r1) {
            r0 = this;
            r0.g(r1)
            return
    }

    public final void b(ke.h.a r3) {
            r2 = this;
            java.lang.Object r0 = r2.f52832a
            monitor-enter(r0)
            boolean r1 = r2.f()     // Catch: java.lang.Throwable -> Lf
            if (r1 == 0) goto L11
            com.google.android.gms.common.api.Status r2 = r2.f52839h     // Catch: java.lang.Throwable -> Lf
            r3.a(r2)     // Catch: java.lang.Throwable -> Lf
            goto L16
        Lf:
            r2 = move-exception
            goto L18
        L11:
            java.util.ArrayList r2 = r2.f52835d     // Catch: java.lang.Throwable -> Lf
            r2.add(r3)     // Catch: java.lang.Throwable -> Lf
        L16:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
            return
        L18:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
            throw r2
    }

    public final void c() {
            r2 = this;
            java.lang.Object r0 = r2.f52832a
            monitor-enter(r0)
            boolean r1 = r2.f52841j     // Catch: java.lang.Throwable -> L1f
            if (r1 != 0) goto L21
            boolean r1 = r2.f52840i     // Catch: java.lang.Throwable -> L1f
            if (r1 == 0) goto Lc
            goto L21
        Lc:
            ke.k r1 = r2.f52838g     // Catch: java.lang.Throwable -> L1f
            k(r1)     // Catch: java.lang.Throwable -> L1f
            r1 = 1
            r2.f52841j = r1     // Catch: java.lang.Throwable -> L1f
            com.google.android.gms.common.api.Status r1 = com.google.android.gms.common.api.Status.f52826j     // Catch: java.lang.Throwable -> L1f
            ke.k r1 = r2.d(r1)     // Catch: java.lang.Throwable -> L1f
            r2.j(r1)     // Catch: java.lang.Throwable -> L1f
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1f
            return
        L1f:
            r2 = move-exception
            goto L23
        L21:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1f
            return
        L23:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1f
            throw r2
    }

    public abstract R d(com.google.android.gms.common.api.Status r1);

    @java.lang.Deprecated
    public final void e(com.google.android.gms.common.api.Status r3) {
            r2 = this;
            java.lang.Object r0 = r2.f52832a
            monitor-enter(r0)
            boolean r1 = r2.f()     // Catch: java.lang.Throwable -> L14
            if (r1 != 0) goto L16
            ke.k r3 = r2.d(r3)     // Catch: java.lang.Throwable -> L14
            r2.g(r3)     // Catch: java.lang.Throwable -> L14
            r3 = 1
            r2.f52842k = r3     // Catch: java.lang.Throwable -> L14
            goto L16
        L14:
            r2 = move-exception
            goto L18
        L16:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L14
            return
        L18:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L14
            throw r2
    }

    public final boolean f() {
            r4 = this;
            java.util.concurrent.CountDownLatch r4 = r4.f52834c
            long r0 = r4.getCount()
            r2 = 0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 != 0) goto Le
            r4 = 1
            return r4
        Le:
            r4 = 0
            return r4
    }

    public final void g(R r4) {
            r3 = this;
            java.lang.Object r0 = r3.f52832a
            monitor-enter(r0)
            boolean r1 = r3.f52842k     // Catch: java.lang.Throwable -> L27
            if (r1 != 0) goto L29
            boolean r1 = r3.f52841j     // Catch: java.lang.Throwable -> L27
            if (r1 != 0) goto L29
            r3.f()     // Catch: java.lang.Throwable -> L27
            boolean r1 = r3.f()     // Catch: java.lang.Throwable -> L27
            r1 = r1 ^ 1
            java.lang.String r2 = "Results have already been set"
            p283ne.C5538m.j(r2, r1)     // Catch: java.lang.Throwable -> L27
            boolean r1 = r3.f52840i     // Catch: java.lang.Throwable -> L27
            r1 = r1 ^ 1
            java.lang.String r2 = "Result has already been consumed"
            p283ne.C5538m.j(r2, r1)     // Catch: java.lang.Throwable -> L27
            r3.j(r4)     // Catch: java.lang.Throwable -> L27
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L27
            return
        L27:
            r3 = move-exception
            goto L2e
        L29:
            k(r4)     // Catch: java.lang.Throwable -> L27
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L27
            return
        L2e:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L27
            throw r3
    }

    public final void h(p227ke.l<? super R> r5) {
            r4 = this;
            java.lang.Object r0 = r4.f52832a
            monitor-enter(r0)
            boolean r1 = r4.f52840i     // Catch: java.lang.Throwable -> L16
            r2 = 1
            r1 = r1 ^ r2
            java.lang.String r3 = "Result has already been consumed."
            p283ne.C5538m.j(r3, r1)     // Catch: java.lang.Throwable -> L16
            java.lang.Object r1 = r4.f52832a     // Catch: java.lang.Throwable -> L16
            monitor-enter(r1)     // Catch: java.lang.Throwable -> L16
            boolean r3 = r4.f52841j     // Catch: java.lang.Throwable -> L38
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L38
            if (r3 == 0) goto L18
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L16
            return
        L16:
            r4 = move-exception
            goto L3b
        L18:
            boolean r1 = r4.f()     // Catch: java.lang.Throwable -> L16
            if (r1 == 0) goto L34
            com.google.android.gms.common.api.internal.BasePendingResult$a r1 = r4.f52833b     // Catch: java.lang.Throwable -> L16
            ke.k r4 = r4.i()     // Catch: java.lang.Throwable -> L16
            r1.getClass()     // Catch: java.lang.Throwable -> L16
            android.util.Pair r3 = new android.util.Pair     // Catch: java.lang.Throwable -> L16
            r3.<init>(r5, r4)     // Catch: java.lang.Throwable -> L16
            android.os.Message r4 = r1.obtainMessage(r2, r3)     // Catch: java.lang.Throwable -> L16
            r1.sendMessage(r4)     // Catch: java.lang.Throwable -> L16
            goto L36
        L34:
            r4.f52836e = r5     // Catch: java.lang.Throwable -> L16
        L36:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L16
            return
        L38:
            r4 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L38
            throw r4     // Catch: java.lang.Throwable -> L16
        L3b:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L16
            throw r4
    }

    public final p227ke.k i() {
            r4 = this;
            java.lang.Object r0 = r4.f52832a
            monitor-enter(r0)
            boolean r1 = r4.f52840i     // Catch: java.lang.Throwable -> L2e
            r2 = 1
            r1 = r1 ^ r2
            java.lang.String r3 = "Result has already been consumed."
            p283ne.C5538m.j(r3, r1)     // Catch: java.lang.Throwable -> L2e
            boolean r1 = r4.f()     // Catch: java.lang.Throwable -> L2e
            java.lang.String r3 = "Result is not ready."
            p283ne.C5538m.j(r3, r1)     // Catch: java.lang.Throwable -> L2e
            ke.k r1 = r4.f52838g     // Catch: java.lang.Throwable -> L2e
            r3 = 0
            r4.f52838g = r3     // Catch: java.lang.Throwable -> L2e
            r4.f52836e = r3     // Catch: java.lang.Throwable -> L2e
            r4.f52840i = r2     // Catch: java.lang.Throwable -> L2e
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L2e
            java.util.concurrent.atomic.AtomicReference r4 = r4.f52837f
            java.lang.Object r4 = r4.getAndSet(r3)
            le.S r4 = (p245le.S) r4
            if (r4 != 0) goto L2d
            p283ne.C5538m.h(r1)
            return r1
        L2d:
            throw r3
        L2e:
            r4 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L2e
            throw r4
    }

    public final void j(p227ke.k r5) {
            r4 = this;
            r4.f52838g = r5
            com.google.android.gms.common.api.Status r5 = r5.d()
            r4.f52839h = r5
            java.util.concurrent.CountDownLatch r5 = r4.f52834c
            r5.countDown()
            boolean r5 = r4.f52841j
            if (r5 == 0) goto L15
            r5 = 0
            r4.f52836e = r5
            goto L3e
        L15:
            ke.l r5 = r4.f52836e
            if (r5 != 0) goto L27
            ke.k r5 = r4.f52838g
            boolean r5 = r5 instanceof p227ke.i
            if (r5 == 0) goto L3e
            le.e0 r5 = new le.e0
            r5.<init>(r4)
            r4.resultGuardian = r5
            goto L3e
        L27:
            com.google.android.gms.common.api.internal.BasePendingResult$a r0 = r4.f52833b
            r1 = 2
            r0.removeMessages(r1)
            ke.k r1 = r4.i()
            android.util.Pair r2 = new android.util.Pair
            r2.<init>(r5, r1)
            r5 = 1
            android.os.Message r5 = r0.obtainMessage(r5, r2)
            r0.sendMessage(r5)
        L3e:
            java.util.ArrayList r5 = r4.f52835d
            int r0 = r5.size()
            r1 = 0
        L45:
            if (r1 >= r0) goto L55
            java.lang.Object r2 = r5.get(r1)
            ke.h$a r2 = (ke.h.a) r2
            com.google.android.gms.common.api.Status r3 = r4.f52839h
            r2.a(r3)
            int r1 = r1 + 1
            goto L45
        L55:
            r5.clear()
            return
    }
}
