package S;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LS/l1;", "Lo1/Y;", "LS/m1;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class l1 extends p291o1.Y<S.m1> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final S.L f18804a;

    public l1(S.L r1, p1.G0.a r2) {
            r0 = this;
            r0.<init>()
            r0.f18804a = r1
            return
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
            r1 = this;
            S.m1 r0 = new S.m1
            r0.<init>()
            S.L r1 = r1.f18804a
            r0.f18813Q = r1
            return r0
    }

    @Override // p291o1.Y
    public final void c(O0.i.c r2) {
            r1 = this;
            S.m1 r2 = (S.m1) r2
            S.L r0 = r2.f18813Q
            S.L r1 = r1.f18804a
            boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
            if (r0 != 0) goto L11
            r2.f18813Q = r1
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
            boolean r0 = r2 instanceof S.l1
            if (r0 != 0) goto La
            r1 = 0
            return r1
        La:
            S.l1 r2 = (S.l1) r2
            S.L r2 = r2.f18804a
            S.L r1 = r1.f18804a
            boolean r1 = kotlin.jvm.internal.l.c(r2, r1)
            return r1
    }

    public final int hashCode() {
            r0 = this;
            S.L r0 = r0.f18804a
            int r0 = r0.hashCode()
            return r0
    }
}
