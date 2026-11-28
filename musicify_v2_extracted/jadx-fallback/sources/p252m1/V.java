package p252m1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class V implements m1.M0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p252m1.P f64928a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f64929b;

    public V(p252m1.P r1, java.lang.Object r2) {
            r0 = this;
            r0.<init>()
            r0.f64928a = r1
            r0.f64929b = r2
            return
    }

    @Override // m1.M0.a
    public final boolean a() {
            r0 = this;
            m1.P$b r0 = r0.c()
            if (r0 == 0) goto Lf
            z0.F0 r0 = r0.f64885f
            if (r0 == 0) goto Lf
            boolean r0 = r0.a()
            return r0
        Lf:
            r0 = 1
            return r0
    }

    @Override // m1.M0.a
    public final m1.M0.b apply() {
            r3 = this;
            m1.P$b r0 = r3.c()
            m1.P r1 = r3.f64928a
            if (r0 == 0) goto Lc
            r2 = 0
            r1.c(r0, r2)
        Lc:
            java.lang.Object r3 = r3.f64929b
            m1.M0$b r3 = r1.f(r3)
            return r3
    }

    @Override // m1.M0.a
    public final boolean b(W.C0 r7) {
            r6 = this;
            m1.P$b r0 = r6.c()
            r1 = 0
            if (r0 == 0) goto La
            z0.F0 r2 = r0.f64885f
            goto Lb
        La:
            r2 = r1
        Lb:
            r3 = 1
            if (r2 == 0) goto L3d
            boolean r4 = r2.a()
            if (r4 != 0) goto L3d
            m1.P r6 = r6.f64928a
            M0.g r4 = M0.g.a.a()
            if (r4 == 0) goto L20
            oi.l r1 = r4.e()
        L20:
            M0.g r5 = M0.g.a.b(r4)
            o1.E r6 = r6.f64866a     // Catch: java.lang.Throwable -> L38
            r6.f66471T = r3     // Catch: java.lang.Throwable -> L38
            boolean r7 = r2.b(r7)     // Catch: java.lang.Throwable -> L33
            r0 = 0
            r6.f66471T = r0     // Catch: java.lang.Throwable -> L38
            M0.g.a.d(r4, r5, r1)
            return r7
        L33:
            r6 = move-exception
            r0.getClass()     // Catch: java.lang.Throwable -> L38
            throw r6     // Catch: java.lang.Throwable -> L38
        L38:
            r6 = move-exception
            M0.g.a.d(r4, r5, r1)
            throw r6
        L3d:
            return r3
    }

    public final m1.P.b c() {
            r2 = this;
            m1.P r0 = r2.f64928a
            F.K<java.lang.Object, o1.E> r1 = r0.f64875k
            java.lang.Object r2 = r2.f64929b
            java.lang.Object r2 = r1.d(r2)
            o1.E r2 = (p291o1.E) r2
            if (r2 == 0) goto L17
            F.K<o1.E, m1.P$b> r0 = r0.f64871f
            java.lang.Object r2 = r0.d(r2)
            m1.P$b r2 = (m1.P.b) r2
            return r2
        L17:
            r2 = 0
            return r2
    }

    @Override // m1.M0.a
    public final void cancel() {
            r1 = this;
            m1.P$b r0 = r1.c()
            if (r0 == 0) goto L9
            z0.F0 r0 = r0.f64885f
            goto La
        L9:
            r0 = 0
        La:
            if (r0 == 0) goto L13
            m1.P r0 = r1.f64928a
            java.lang.Object r1 = r1.f64929b
            p252m1.P.b(r0, r1)
        L13:
            return
    }
}
