package S;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LS/G1;", "Lo1/Y;", "LS/I1;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class G1 extends p291o1.Y<S.I1> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final S.G f18577a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f18578b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p308oi.p<O1.l, O1.n, O1.j> f18579c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.Object f18580d;

    public G1(S.G r1, boolean r2, p308oi.p r3, java.lang.Object r4) {
            r0 = this;
            r0.<init>()
            r0.f18577a = r1
            r0.f18578b = r2
            r0.f18579c = r3
            r0.f18580d = r4
            return
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
            r2 = this;
            S.I1 r0 = new S.I1
            r0.<init>()
            S.G r1 = r2.f18577a
            r0.f18595L = r1
            boolean r1 = r2.f18578b
            r0.f18596M = r1
            oi.p<O1.l, O1.n, O1.j> r2 = r2.f18579c
            r0.f18597Q = r2
            return r0
    }

    @Override // p291o1.Y
    public final void c(O0.i.c r2) {
            r1 = this;
            S.I1 r2 = (S.I1) r2
            S.G r0 = r1.f18577a
            r2.f18595L = r0
            boolean r0 = r1.f18578b
            r2.f18596M = r0
            oi.p<O1.l, O1.n, O1.j> r1 = r1.f18579c
            r2.f18597Q = r1
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            r1 = 0
            if (r5 != 0) goto L8
            return r1
        L8:
            java.lang.Class r2 = r5.getClass()
            java.lang.Class<S.G1> r3 = S.G1.class
            if (r3 == r2) goto L11
            return r1
        L11:
            S.G1 r5 = (S.G1) r5
            S.G r2 = r4.f18577a
            S.G r3 = r5.f18577a
            if (r2 == r3) goto L1a
            return r1
        L1a:
            boolean r2 = r4.f18578b
            boolean r3 = r5.f18578b
            if (r2 == r3) goto L21
            return r1
        L21:
            java.lang.Object r4 = r4.f18580d
            java.lang.Object r5 = r5.f18580d
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L2c
            return r1
        L2c:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            S.G r0 = r3.f18577a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            boolean r2 = r3.f18578b
            int r0 = F9.j.b(r0, r1, r2)
            java.lang.Object r3 = r3.f18580d
            int r3 = r3.hashCode()
            int r3 = r3 + r0
            return r3
    }
}
