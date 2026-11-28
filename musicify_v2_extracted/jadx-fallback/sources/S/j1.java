package S;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j1 extends S.C2077l0 {

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public p308oi.l<? super S.w1, ? extends S.t1> f18790T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public S.w1 f18791U;

    public j1() {
            r0 = this;
            r0 = 0
            throw r0
    }

    @Override // S.AbstractC2067h0, O0.i.c
    public final void j2() {
            r3 = this;
            android.view.View r0 = p291o1.C5573l.a(r3)
            java.util.WeakHashMap<android.view.View, S.w1> r1 = S.w1.f18866x
            S.w1 r1 = S.w1.a.d(r0)
            r1.a(r0)
            oi.l<? super S.w1, ? extends S.t1> r0 = r3.f18790T
            java.lang.Object r0 = r0.invoke(r1)
            S.t1 r0 = (S.t1) r0
            S.t1 r2 = r3.f18803Q
            boolean r2 = kotlin.jvm.internal.l.c(r0, r2)
            if (r2 != 0) goto L22
            r3.f18803Q = r0
            r3.s2()
        L22:
            r3.f18791U = r1
            super.j2()
            return
    }

    @Override // S.AbstractC2067h0, O0.i.c
    public final void k2() {
            r3 = this;
            android.view.View r0 = p291o1.C5573l.a(r3)
            S.w1 r1 = r3.f18791U
            if (r1 == 0) goto L1e
            int r2 = r1.f18887v
            int r2 = r2 + (-1)
            r1.f18887v = r2
            if (r2 != 0) goto L1e
            java.util.WeakHashMap<android.view.View, x2.Q> r2 = p468x2.E.f82782a
            r2 = 0
            x2.E.d.m(r0, r2)
            r0.setWindowInsetsAnimationCallback(r2)
            S.i0 r1 = r1.w
            r0.removeOnAttachStateChangeListener(r1)
        L1e:
            super.k2()
            return
    }
}
