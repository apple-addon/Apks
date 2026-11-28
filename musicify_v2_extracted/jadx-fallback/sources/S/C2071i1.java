package S;

/* JADX INFO: renamed from: S.i1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LS/i1;", "Lo1/Y;", "LS/j1;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class C2071i1 extends p291o1.Y<S.j1> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p308oi.l<S.w1, S.t1> f18786a;

    public C2071i1(p308oi.l r1, p1.G0.a r2) {
            r0 = this;
            r0.<init>()
            r0.f18786a = r1
            return
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
            r2 = this;
            S.j1 r0 = new S.j1
            S.L r1 = S.x1.f18891a
            r0.<init>(r1)
            oi.l<S.w1, S.t1> r2 = r2.f18786a
            r0.f18790T = r2
            return r0
    }

    @Override // p291o1.Y
    public final void c(O0.i.c r2) {
            r1 = this;
            S.j1 r2 = (S.j1) r2
            oi.l<? super S.w1, ? extends S.t1> r0 = r2.f18790T
            oi.l<S.w1, S.t1> r1 = r1.f18786a
            if (r0 == r1) goto L21
            r2.f18790T = r1
            S.w1 r0 = r2.f18791U
            if (r0 == 0) goto L21
            java.lang.Object r1 = r1.invoke(r0)
            S.t1 r1 = (S.t1) r1
            S.t1 r0 = r2.f18803Q
            boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
            if (r0 != 0) goto L21
            r2.f18803Q = r1
            r2.s2()
        L21:
            return
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof S.C2071i1
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            S.i1 r4 = (S.C2071i1) r4
            oi.l<S.w1, S.t1> r4 = r4.f18786a
            oi.l<S.w1, S.t1> r3 = r3.f18786a
            if (r3 != r4) goto L13
            return r0
        L13:
            return r2
    }

    public final int hashCode() {
            r0 = this;
            oi.l<S.w1, S.t1> r0 = r0.f18786a
            int r0 = r0.hashCode()
            return r0
    }
}
