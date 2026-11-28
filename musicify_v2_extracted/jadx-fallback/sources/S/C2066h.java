package S;

/* JADX INFO: renamed from: S.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LS/h;", "Lo1/Y;", "LS/i;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class C2066h extends p291o1.Y<S.C2069i> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final O0.e f18775a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f18776b;

    public C2066h(O0.e r1, boolean r2, p1.G0.a r3) {
            r0 = this;
            r0.<init>()
            r0.f18775a = r1
            r0.f18776b = r2
            return
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
            r2 = this;
            S.i r0 = new S.i
            r0.<init>()
            O0.e r1 = r2.f18775a
            r0.f18780L = r1
            boolean r2 = r2.f18776b
            r0.f18781M = r2
            return r0
    }

    @Override // p291o1.Y
    public final void c(O0.i.c r2) {
            r1 = this;
            S.i r2 = (S.C2069i) r2
            O0.e r0 = r1.f18775a
            r2.f18780L = r0
            boolean r1 = r1.f18776b
            r2.f18781M = r1
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L1e
        L3:
            boolean r0 = r3 instanceof S.C2066h
            if (r0 == 0) goto La
            S.h r3 = (S.C2066h) r3
            goto Lb
        La:
            r3 = 0
        Lb:
            if (r3 != 0) goto Le
            goto L20
        Le:
            O0.e r0 = r2.f18775a
            O0.e r1 = r3.f18775a
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto L20
            boolean r2 = r2.f18776b
            boolean r3 = r3.f18776b
            if (r2 != r3) goto L20
        L1e:
            r2 = 1
            return r2
        L20:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r1 = this;
            O0.e r0 = r1.f18775a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            boolean r1 = r1.f18776b
            int r1 = java.lang.Boolean.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }
}
