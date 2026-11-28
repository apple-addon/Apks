package S;

/* JADX INFO: renamed from: S.o0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LS/o0;", "Lo1/Y;", "LS/p0;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class C2083o0 extends p291o1.Y<S.C2085p0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final S.EnumC2088r0 f18828a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f18829b;

    public C2083o0(S.EnumC2088r0 r1, p1.G0.a r2) {
            r0 = this;
            r0.<init>()
            r0.f18828a = r1
            r1 = 1
            r0.f18829b = r1
            return
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
            r2 = this;
            S.p0 r0 = new S.p0
            r0.<init>()
            S.r0 r1 = r2.f18828a
            r0.f18832L = r1
            boolean r2 = r2.f18829b
            r0.f18833M = r2
            return r0
    }

    @Override // p291o1.Y
    public final void c(O0.i.c r2) {
            r1 = this;
            S.p0 r2 = (S.C2085p0) r2
            S.r0 r0 = r1.f18828a
            r2.f18832L = r0
            boolean r1 = r1.f18829b
            r2.f18833M = r1
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L1a
        L3:
            boolean r0 = r3 instanceof S.C2083o0
            if (r0 == 0) goto La
            S.o0 r3 = (S.C2083o0) r3
            goto Lb
        La:
            r3 = 0
        Lb:
            if (r3 != 0) goto Le
            goto L1c
        Le:
            S.r0 r0 = r2.f18828a
            S.r0 r1 = r3.f18828a
            if (r0 != r1) goto L1c
            boolean r2 = r2.f18829b
            boolean r3 = r3.f18829b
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
            S.r0 r0 = r1.f18828a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            boolean r1 = r1.f18829b
            int r1 = java.lang.Boolean.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }
}
