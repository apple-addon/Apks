package S;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LS/S0;", "Lo1/Y;", "LS/V0;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class S0 extends p291o1.Y<S.V0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final S.R0 f18667a;

    public S0(S.R0 r1, S.M0 r2) {
            r0 = this;
            r0.<init>()
            r0.f18667a = r1
            return
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
            r1 = this;
            S.V0 r0 = new S.V0
            r0.<init>()
            S.R0 r1 = r1.f18667a
            r0.f18682L = r1
            return r0
    }

    @Override // p291o1.Y
    public final void c(O0.i.c r1) {
            r0 = this;
            S.V0 r1 = (S.V0) r1
            S.R0 r0 = r0.f18667a
            r1.f18682L = r0
            return
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof S.S0
            if (r0 == 0) goto L7
            S.S0 r2 = (S.S0) r2
            goto L8
        L7:
            r2 = 0
        L8:
            if (r2 != 0) goto Lc
            r1 = 0
            return r1
        Lc:
            S.R0 r1 = r1.f18667a
            S.R0 r2 = r2.f18667a
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            return r1
    }

    public final int hashCode() {
            r0 = this;
            S.R0 r0 = r0.f18667a
            int r0 = r0.hashCode()
            return r0
    }
}
