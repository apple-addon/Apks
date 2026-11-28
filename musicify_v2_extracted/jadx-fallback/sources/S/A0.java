package S;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LS/A0;", "Lo1/Y;", "LS/F0;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class A0 extends p291o1.Y<S.F0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f18546a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f18547b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f18548c;

    public A0() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public A0(float r1, float r2, S.C0 r3) {
            r0 = this;
            r0.<init>()
            r0.f18546a = r1
            r0.f18547b = r2
            r1 = 1
            r0.f18548c = r1
            return
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
            r2 = this;
            S.F0 r0 = new S.F0
            r0.<init>()
            float r1 = r2.f18546a
            r0.f18571L = r1
            float r1 = r2.f18547b
            r0.f18572M = r1
            boolean r2 = r2.f18548c
            r0.f18573Q = r2
            return r0
    }

    @Override // p291o1.Y
    public final void c(O0.i.c r5) {
            r4 = this;
            S.F0 r5 = (S.F0) r5
            float r0 = r5.f18571L
            float r1 = r4.f18546a
            boolean r0 = O1.f.e(r0, r1)
            float r2 = r4.f18547b
            boolean r4 = r4.f18548c
            if (r0 == 0) goto L1c
            float r0 = r5.f18572M
            boolean r0 = O1.f.e(r0, r2)
            if (r0 == 0) goto L1c
            boolean r0 = r5.f18573Q
            if (r0 == r4) goto L26
        L1c:
            o1.E r0 = p291o1.C5571k.g(r5)
            o1.E$c r3 = p291o1.E.f66463u0
            r3 = 0
            r0.f0(r3)
        L26:
            r5.f18571L = r1
            r5.f18572M = r2
            r5.f18573Q = r4
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L28
        L3:
            boolean r0 = r3 instanceof S.A0
            if (r0 == 0) goto La
            S.A0 r3 = (S.A0) r3
            goto Lb
        La:
            r3 = 0
        Lb:
            if (r3 != 0) goto Le
            goto L2a
        Le:
            float r0 = r2.f18546a
            float r1 = r3.f18546a
            boolean r0 = O1.f.e(r0, r1)
            if (r0 == 0) goto L2a
            float r0 = r2.f18547b
            float r1 = r3.f18547b
            boolean r0 = O1.f.e(r0, r1)
            if (r0 == 0) goto L2a
            boolean r2 = r2.f18548c
            boolean r3 = r3.f18548c
            if (r2 != r3) goto L2a
        L28:
            r2 = 1
            return r2
        L2a:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r3 = this;
            float r0 = r3.f18546a
            int r0 = java.lang.Float.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            float r2 = r3.f18547b
            int r0 = F9.g.b(r2, r0, r1)
            boolean r3 = r3.f18548c
            int r3 = java.lang.Boolean.hashCode(r3)
            int r3 = r3 + r0
            return r3
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "OffsetModifierElement(x="
            r0.<init>(r1)
            float r1 = r3.f18546a
            java.lang.String r2 = ", y="
            J3.C1358q.e(r1, r2, r0)
            float r1 = r3.f18547b
            java.lang.String r2 = ", rtlAware="
            J3.C1358q.e(r1, r2, r0)
            boolean r3 = r3.f18548c
            r1 = 41
            java.lang.String r3 = I8.a.a(r0, r3, r1)
            return r3
    }
}
