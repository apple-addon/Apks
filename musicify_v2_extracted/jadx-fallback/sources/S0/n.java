package S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LS0/n;", "Lo1/Y;", "LS0/o;", "ui"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class n extends p291o1.Y<S0.o> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p308oi.l<X0.c, kotlin.Unit> f18934a;

    public n(p308oi.l<? super X0.c, kotlin.Unit> r1) {
            r0 = this;
            r0.<init>()
            r0.f18934a = r1
            return
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
            r1 = this;
            S0.o r0 = new S0.o
            r0.<init>()
            oi.l<X0.c, kotlin.Unit> r1 = r1.f18934a
            r0.f18935L = r1
            return r0
    }

    @Override // p291o1.Y
    public final void c(O0.i.c r1) {
            r0 = this;
            S0.o r1 = (S0.o) r1
            oi.l<X0.c, kotlin.Unit> r0 = r0.f18934a
            r1.f18935L = r0
            return
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof S0.n
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            S0.n r4 = (S0.n) r4
            oi.l<X0.c, kotlin.Unit> r4 = r4.f18934a
            oi.l<X0.c, kotlin.Unit> r3 = r3.f18934a
            if (r3 == r4) goto L13
            return r2
        L13:
            return r0
    }

    public final int hashCode() {
            r0 = this;
            oi.l<X0.c, kotlin.Unit> r0 = r0.f18934a
            int r0 = r0.hashCode()
            return r0
    }
}
