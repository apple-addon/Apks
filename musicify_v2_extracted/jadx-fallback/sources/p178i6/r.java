package p178i6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class r implements p178i6.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final X5.n f59667a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p178i6.g f59668b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p219k6.b<?> f59669c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.lifecycle.AbstractC2922u f59670d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Nj.InterfaceC1721r0 f59671e;

    public r(X5.n r1, p178i6.g r2, p219k6.b r3, androidx.lifecycle.AbstractC2922u r4, Nj.InterfaceC1721r0 r5) {
            r0 = this;
            r0.<init>()
            r0.f59667a = r1
            r0.f59668b = r2
            r0.f59669c = r3
            r0.f59670d = r4
            r0.f59671e = r5
            return
    }

    @Override // p178i6.m
    public final void m() {
            r5 = this;
            k6.b<?> r0 = r5.f59669c
            android.view.View r1 = r0.getView()
            boolean r1 = r1.isAttachedToWindow()
            if (r1 == 0) goto Ld
            return
        Ld:
            android.view.View r0 = r0.getView()
            i6.t r0 = p276n6.g.c(r0)
            i6.r r1 = r0.f59676d
            if (r1 == 0) goto L2f
            Nj.r0 r2 = r1.f59671e
            r3 = 0
            r2.a(r3)
            k6.b<?> r2 = r1.f59669c
            boolean r3 = r2 instanceof androidx.lifecycle.B
            androidx.lifecycle.u r4 = r1.f59670d
            if (r3 == 0) goto L2c
            androidx.lifecycle.B r2 = (androidx.lifecycle.B) r2
            r4.d(r2)
        L2c:
            r4.d(r1)
        L2f:
            r0.f59676d = r5
            java.util.concurrent.CancellationException r5 = new java.util.concurrent.CancellationException
            java.lang.String r0 = "'ViewTarget.view' must be attached to a window."
            r5.<init>(r0)
            throw r5
    }

    @Override // androidx.lifecycle.InterfaceC2910h
    public final void onDestroy(androidx.lifecycle.C r5) {
            r4 = this;
            k6.b<?> r4 = r4.f59669c
            android.view.View r4 = r4.getView()
            i6.t r4 = p276n6.g.c(r4)
            monitor-enter(r4)
            Nj.r0 r5 = r4.f59675c     // Catch: java.lang.Throwable -> L2d
            r0 = 0
            if (r5 == 0) goto L13
            r5.a(r0)     // Catch: java.lang.Throwable -> L2d
        L13:
            Nj.k0 r5 = Nj.C1708k0.f13636a     // Catch: java.lang.Throwable -> L2d
            Xj.c r1 = Nj.Y.f13596a     // Catch: java.lang.Throwable -> L2d
            Oj.e r1 = Uj.q.f22955a     // Catch: java.lang.Throwable -> L2d
            Oj.e r1 = r1.z0()     // Catch: java.lang.Throwable -> L2d
            i6.s r2 = new i6.s     // Catch: java.lang.Throwable -> L2d
            r2.<init>(r4, r0)     // Catch: java.lang.Throwable -> L2d
            r3 = 2
            Nj.J0 r5 = Nj.C1699g.c(r5, r1, r0, r2, r3)     // Catch: java.lang.Throwable -> L2d
            r4.f59675c = r5     // Catch: java.lang.Throwable -> L2d
            r4.f59674b = r0     // Catch: java.lang.Throwable -> L2d
            monitor-exit(r4)
            return
        L2d:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L2d
            throw r5
    }

    @Override // p178i6.m
    public final void start() {
            r5 = this;
            androidx.lifecycle.u r0 = r5.f59670d
            r0.a(r5)
            k6.b<?> r1 = r5.f59669c
            boolean r2 = r1 instanceof androidx.lifecycle.B
            if (r2 == 0) goto L14
            r2 = r1
            androidx.lifecycle.B r2 = (androidx.lifecycle.B) r2
            r0.d(r2)
            r0.a(r2)
        L14:
            android.view.View r0 = r1.getView()
            i6.t r0 = p276n6.g.c(r0)
            i6.r r1 = r0.f59676d
            if (r1 == 0) goto L36
            Nj.r0 r2 = r1.f59671e
            r3 = 0
            r2.a(r3)
            k6.b<?> r2 = r1.f59669c
            boolean r3 = r2 instanceof androidx.lifecycle.B
            androidx.lifecycle.u r4 = r1.f59670d
            if (r3 == 0) goto L33
            androidx.lifecycle.B r2 = (androidx.lifecycle.B) r2
            r4.d(r2)
        L33:
            r4.d(r1)
        L36:
            r0.f59676d = r5
            return
    }
}
