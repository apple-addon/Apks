package S;

/* JADX INFO: renamed from: S.u0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LS/u0;", "Lo1/Y;", "LS/v0;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class C2094u0 extends p291o1.Y<S.C2096v0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final S.EnumC2088r0 f18855a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f18856b;

    public C2094u0(S.EnumC2088r0 r1, p1.G0.a r2) {
            r0 = this;
            r0.<init>()
            r0.f18855a = r1
            r1 = 1
            r0.f18856b = r1
            return
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
            r2 = this;
            S.v0 r0 = new S.v0
            r0.<init>()
            S.r0 r1 = r2.f18855a
            r0.f18860L = r1
            boolean r2 = r2.f18856b
            r0.f18861M = r2
            return r0
    }

    @Override // p291o1.Y
    public final void c(O0.i.c r2) {
            r1 = this;
            S.v0 r2 = (S.C2096v0) r2
            S.r0 r0 = r1.f18855a
            r2.f18860L = r0
            boolean r1 = r1.f18856b
            r2.f18861M = r1
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L1a
        L3:
            boolean r0 = r3 instanceof S.C2094u0
            if (r0 == 0) goto La
            S.u0 r3 = (S.C2094u0) r3
            goto Lb
        La:
            r3 = 0
        Lb:
            if (r3 != 0) goto Le
            goto L1c
        Le:
            S.r0 r0 = r2.f18855a
            S.r0 r1 = r3.f18855a
            if (r0 != r1) goto L1c
            boolean r2 = r2.f18856b
            boolean r3 = r3.f18856b
            if (r2 != r3) goto L1c
        L1a:
            r2 = 1
            return r2
        L1c:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r1 = this;
            S.r0 r0 = r1.f18855a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            boolean r1 = r1.f18856b
            int r1 = java.lang.Boolean.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }
}
