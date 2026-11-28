package S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LS0/m;", "Lo1/Y;", "LS0/d;", "ui"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class m extends p291o1.Y<S0.d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p308oi.l<S0.f, p248lh.f> f18933a;

    public m(p308oi.l<? super S0.f, p248lh.f> r1) {
            r0 = this;
            r0.<init>()
            r0.f18933a = r1
            return
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
            r2 = this;
            S0.d r0 = new S0.d
            S0.f r1 = new S0.f
            r1.<init>()
            oi.l<S0.f, lh.f> r2 = r2.f18933a
            r0.<init>(r1, r2)
            return r0
    }

    @Override // p291o1.Y
    public final void c(O0.i.c r1) {
            r0 = this;
            S0.d r1 = (S0.d) r1
            oi.l<S0.f, lh.f> r0 = r0.f18933a
            r1.f18916T = r0
            r1.W0()
            return
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof S0.m
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            S0.m r4 = (S0.m) r4
            oi.l<S0.f, lh.f> r4 = r4.f18933a
            oi.l<S0.f, lh.f> r3 = r3.f18933a
            if (r3 == r4) goto L13
            return r2
        L13:
            return r0
    }

    public final int hashCode() {
            r0 = this;
            oi.l<S0.f, lh.f> r0 = r0.f18933a
            int r0 = r0.hashCode()
            return r0
    }
}
