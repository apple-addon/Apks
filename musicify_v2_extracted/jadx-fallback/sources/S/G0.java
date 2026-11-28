package S;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LS/G0;", "Lo1/Y;", "LS/I0;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class G0 extends p291o1.Y<S.I0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p308oi.l<O1.c, O1.j> f18575a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f18576b;

    public G0(p308oi.l r1, S.B0 r2) {
            r0 = this;
            r0.<init>()
            r0.f18575a = r1
            r1 = 1
            r0.f18576b = r1
            return
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
            r2 = this;
            S.I0 r0 = new S.I0
            r0.<init>()
            oi.l<O1.c, O1.j> r1 = r2.f18575a
            r0.f18593L = r1
            boolean r2 = r2.f18576b
            r0.f18594M = r2
            return r0
    }

    @Override // p291o1.Y
    public final void c(O0.i.c r4) {
            r3 = this;
            S.I0 r4 = (S.I0) r4
            oi.l<? super O1.c, O1.j> r0 = r4.f18593L
            oi.l<O1.c, O1.j> r1 = r3.f18575a
            boolean r3 = r3.f18576b
            if (r0 != r1) goto Le
            boolean r0 = r4.f18594M
            if (r0 == r3) goto L18
        Le:
            o1.E r0 = p291o1.C5571k.g(r4)
            o1.E$c r2 = p291o1.E.f66463u0
            r2 = 0
            r0.f0(r2)
        L18:
            r4.f18593L = r1
            r4.f18594M = r3
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L1a
        L3:
            boolean r0 = r3 instanceof S.G0
            if (r0 == 0) goto La
            S.G0 r3 = (S.G0) r3
            goto Lb
        La:
            r3 = 0
        Lb:
            if (r3 != 0) goto Le
            goto L1c
        Le:
            oi.l<O1.c, O1.j> r0 = r2.f18575a
            oi.l<O1.c, O1.j> r1 = r3.f18575a
            if (r0 != r1) goto L1c
            boolean r2 = r2.f18576b
            boolean r3 = r3.f18576b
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
            oi.l<O1.c, O1.j> r0 = r1.f18575a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            boolean r1 = r1.f18576b
            int r1 = java.lang.Boolean.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "OffsetPxModifier(offset="
            r0.<init>(r1)
            oi.l<O1.c, O1.j> r1 = r2.f18575a
            r0.append(r1)
            java.lang.String r1 = ", rtlAware="
            r0.append(r1)
            boolean r2 = r2.f18576b
            r1 = 41
            java.lang.String r2 = I8.a.a(r0, r2, r1)
            return r2
    }
}
