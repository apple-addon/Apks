package S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LS0/i;", "Lo1/Y;", "LS0/h;", "ui"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class i extends p291o1.Y<S0.h> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p308oi.l<X0.e, kotlin.Unit> f18932a;

    public i(p308oi.l<? super X0.e, kotlin.Unit> r1) {
            r0 = this;
            r0.<init>()
            r0.f18932a = r1
            return
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
            r1 = this;
            S0.h r0 = new S0.h
            r0.<init>()
            oi.l<X0.e, kotlin.Unit> r1 = r1.f18932a
            r0.f18931L = r1
            return r0
    }

    @Override // p291o1.Y
    public final void c(O0.i.c r1) {
            r0 = this;
            S0.h r1 = (S0.h) r1
            oi.l<X0.e, kotlin.Unit> r0 = r0.f18932a
            r1.f18931L = r0
            return
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof S0.i
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            S0.i r4 = (S0.i) r4
            oi.l<X0.e, kotlin.Unit> r4 = r4.f18932a
            oi.l<X0.e, kotlin.Unit> r3 = r3.f18932a
            if (r3 == r4) goto L13
            return r2
        L13:
            return r0
    }

    public final int hashCode() {
            r0 = this;
            oi.l<X0.e, kotlin.Unit> r0 = r0.f18932a
            int r0 = r0.hashCode()
            return r0
    }
}
