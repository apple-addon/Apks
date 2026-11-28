package S;

/* JADX INFO: renamed from: S.j0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LS/j0;", "Lo1/Y;", "LS/l0;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class C2073j0 extends p291o1.Y<S.C2077l0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final S.t1 f18789a;

    public C2073j0(S.t1 r1, p1.G0.a r2) {
            r0 = this;
            r0.<init>()
            r0.f18789a = r1
            return
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
            r1 = this;
            S.l0 r0 = new S.l0
            S.t1 r1 = r1.f18789a
            r0.<init>(r1)
            return r0
    }

    @Override // p291o1.Y
    public final void c(O0.i.c r2) {
            r1 = this;
            S.l0 r2 = (S.C2077l0) r2
            S.t1 r0 = r2.f18803Q
            S.t1 r1 = r1.f18789a
            boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
            if (r0 != 0) goto L11
            r2.f18803Q = r1
            r2.s2()
        L11:
            return
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r1 != r2) goto L4
            r1 = 1
            return r1
        L4:
            boolean r0 = r2 instanceof S.C2073j0
            if (r0 != 0) goto La
            r1 = 0
            return r1
        La:
            S.j0 r2 = (S.C2073j0) r2
            S.t1 r2 = r2.f18789a
            S.t1 r1 = r1.f18789a
            boolean r1 = kotlin.jvm.internal.l.c(r2, r1)
            return r1
    }

    public final int hashCode() {
            r0 = this;
            S.t1 r0 = r0.f18789a
            int r0 = r0.hashCode()
            return r0
    }
}
