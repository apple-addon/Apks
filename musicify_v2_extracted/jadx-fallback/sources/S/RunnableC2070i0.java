package S;

/* JADX INFO: renamed from: S.i0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC2070i0 extends x2.U.b implements java.lang.Runnable, p468x2.InterfaceC6773q, android.view.View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final S.w1 f18782b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f18783c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f18784d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public p468x2.V f18785e;

    public RunnableC2070i0(S.w1 r2) {
            r1 = this;
            boolean r0 = r2.f18886u
            r0 = r0 ^ 1
            r1.<init>(r0)
            r1.f18782b = r2
            return
    }

    @Override // x2.U.b
    public final void a(p468x2.U r6) {
            r5 = this;
            r0 = 0
            r5.f18783c = r0
            r5.f18784d = r0
            x2.V r0 = r5.f18785e
            x2.U$c r6 = r6.f82808a
            android.view.WindowInsetsAnimation r6 = r6.f82812a
            long r1 = r6.getDurationMillis()
            r3 = 0
            int r6 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r6 <= 0) goto L3d
            if (r0 == 0) goto L3d
            S.w1 r6 = r5.f18782b
            r6.getClass()
            x2.V$k r1 = r0.f82818a
            r2 = 8
            n2.b r3 = r1.g(r2)
            S.n0 r3 = S.C1.a(r3)
            S.q1 r4 = r6.f18885t
            r4.f(r3)
            n2.b r1 = r1.g(r2)
            S.n0 r1 = S.C1.a(r1)
            S.q1 r2 = r6.f18884s
            r2.f(r1)
            S.w1.b(r6, r0)
        L3d:
            r6 = 0
            r5.f18785e = r6
            return
    }

    @Override // x2.U.b
    public final void b() {
            r1 = this;
            r0 = 1
            r1.f18783c = r0
            r1.f18784d = r0
            return
    }

    @Override // x2.U.b
    public final p468x2.V c(p468x2.V r1, java.util.List<p468x2.U> r2) {
            r0 = this;
            S.w1 r0 = r0.f18782b
            S.w1.b(r0, r1)
            boolean r0 = r0.f18886u
            if (r0 == 0) goto Lc
            x2.V r0 = p468x2.V.f82817b
            return r0
        Lc:
            return r1
    }

    @Override // x2.U.b
    public final x2.U.a d(p468x2.U r1, x2.U.a r2) {
            r0 = this;
            r1 = 0
            r0.f18783c = r1
            return r2
    }

    @Override // p468x2.InterfaceC6773q
    public final p468x2.V f(android.view.View r6, p468x2.V r7) {
            r5 = this;
            r5.f18785e = r7
            S.w1 r0 = r5.f18782b
            r0.getClass()
            x2.V$k r1 = r7.f82818a
            r2 = 8
            n2.b r3 = r1.g(r2)
            S.n0 r3 = S.C1.a(r3)
            S.q1 r4 = r0.f18884s
            r4.f(r3)
            boolean r3 = r5.f18783c
            if (r3 == 0) goto L26
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 30
            if (r1 != r2) goto L3a
            r6.post(r5)
            goto L3a
        L26:
            boolean r5 = r5.f18784d
            if (r5 != 0) goto L3a
            n2.b r5 = r1.g(r2)
            S.n0 r5 = S.C1.a(r5)
            S.q1 r6 = r0.f18885t
            r6.f(r5)
            S.w1.b(r0, r7)
        L3a:
            boolean r5 = r0.f18886u
            if (r5 == 0) goto L41
            x2.V r5 = p468x2.V.f82817b
            return r5
        L41:
            return r7
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(android.view.View r1) {
            r0 = this;
            r1.requestApplyInsets()
            return
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(android.view.View r1) {
            r0 = this;
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r4 = this;
            boolean r0 = r4.f18783c
            if (r0 == 0) goto L29
            r0 = 0
            r4.f18783c = r0
            r4.f18784d = r0
            x2.V r0 = r4.f18785e
            if (r0 == 0) goto L29
            S.w1 r1 = r4.f18782b
            r1.getClass()
            x2.V$k r2 = r0.f82818a
            r3 = 8
            n2.b r2 = r2.g(r3)
            S.n0 r2 = S.C1.a(r2)
            S.q1 r3 = r1.f18885t
            r3.f(r2)
            S.w1.b(r1, r0)
            r0 = 0
            r4.f18785e = r0
        L29:
            return
    }
}
