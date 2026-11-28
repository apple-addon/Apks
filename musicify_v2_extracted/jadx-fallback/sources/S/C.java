package S;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LS/C;", "Lo1/Y;", "LS/D;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class C extends p291o1.Y<S.D> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p308oi.l<S.t1, kotlin.Unit> f18558a;

    public C(p308oi.l r1, p1.G0.a r2) {
            r0 = this;
            r0.<init>()
            r0.f18558a = r1
            return
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
            r1 = this;
            S.D r0 = new S.D
            r0.<init>()
            oi.l<S.t1, kotlin.Unit> r1 = r1.f18558a
            r0.f18561Q = r1
            return r0
    }

    @Override // p291o1.Y
    public final void c(O0.i.c r2) {
            r1 = this;
            S.D r2 = (S.D) r2
            oi.l<? super S.t1, kotlin.Unit> r0 = r2.f18561Q
            oi.l<S.t1, kotlin.Unit> r1 = r1.f18558a
            if (r1 == r0) goto La
            r2.f18561Q = r1
        La:
            return
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof S.C
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            S.C r4 = (S.C) r4
            oi.l<S.t1, kotlin.Unit> r4 = r4.f18558a
            oi.l<S.t1, kotlin.Unit> r3 = r3.f18558a
            if (r4 != r3) goto L13
            return r0
        L13:
            return r2
    }

    public final int hashCode() {
            r0 = this;
            oi.l<S.t1, kotlin.Unit> r0 = r0.f18558a
            int r0 = r0.hashCode()
            return r0
    }
}
