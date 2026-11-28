package S;

/* JADX INFO: renamed from: S.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LS/f;", "Lo1/Y;", "LS/g;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class C2060f extends p291o1.Y<S.C2063g> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f18754a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f18755b;

    public C2060f(float r1, boolean r2, p1.G0.a r3) {
            r0 = this;
            r0.<init>()
            r0.f18754a = r1
            r0.f18755b = r2
            r0 = 0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 <= 0) goto Ld
            return
        Ld:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "aspectRatio "
            r0.<init>(r2)
            r0.append(r1)
            java.lang.String r1 = " must be > 0"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            T.a.a(r0)
            return
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
            r2 = this;
            S.g r0 = new S.g
            r0.<init>()
            float r1 = r2.f18754a
            r0.f18766L = r1
            boolean r2 = r2.f18755b
            r0.f18767M = r2
            return r0
    }

    @Override // p291o1.Y
    public final void c(O0.i.c r2) {
            r1 = this;
            S.g r2 = (S.C2063g) r2
            float r0 = r1.f18754a
            r2.f18766L = r0
            boolean r1 = r1.f18755b
            r2.f18767M = r1
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L1f
        L3:
            boolean r0 = r3 instanceof S.C2060f
            if (r0 == 0) goto Lb
            r0 = r3
            S.f r0 = (S.C2060f) r0
            goto Lc
        Lb:
            r0 = 0
        Lc:
            if (r0 != 0) goto Lf
            goto L21
        Lf:
            float r1 = r2.f18754a
            float r0 = r0.f18754a
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 != 0) goto L21
            S.f r3 = (S.C2060f) r3
            boolean r3 = r3.f18755b
            boolean r2 = r2.f18755b
            if (r2 != r3) goto L21
        L1f:
            r2 = 1
            return r2
        L21:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r1 = this;
            float r0 = r1.f18754a
            int r0 = java.lang.Float.hashCode(r0)
            int r0 = r0 * 31
            boolean r1 = r1.f18755b
            int r1 = java.lang.Boolean.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }
}
