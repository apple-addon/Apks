package U;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LU/P;", "Lo1/Y;", "LU/Q;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class P extends p291o1.Y<U.Q> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f21636a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p506z0.D1<java.lang.Integer> f21637b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p506z0.D1<java.lang.Integer> f21638c;

    public P() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public P(p506z0.A0 r3, p506z0.A0 r4, int r5) {
            r2 = this;
            r0 = r5 & 2
            r1 = 0
            if (r0 == 0) goto L6
            r3 = r1
        L6:
            r5 = r5 & 4
            if (r5 == 0) goto Lb
            r4 = r1
        Lb:
            r2.<init>()
            r5 = 1065353216(0x3f800000, float:1.0)
            r2.f21636a = r5
            r2.f21637b = r3
            r2.f21638c = r4
            return
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
            r2 = this;
            U.Q r0 = new U.Q
            r0.<init>()
            float r1 = r2.f21636a
            r0.f21639L = r1
            z0.D1<java.lang.Integer> r1 = r2.f21637b
            r0.f21640M = r1
            z0.D1<java.lang.Integer> r2 = r2.f21638c
            r0.f21641Q = r2
            return r0
    }

    @Override // p291o1.Y
    public final void c(O0.i.c r2) {
            r1 = this;
            U.Q r2 = (U.Q) r2
            float r0 = r1.f21636a
            r2.f21639L = r0
            z0.D1<java.lang.Integer> r0 = r1.f21637b
            r2.f21640M = r0
            z0.D1<java.lang.Integer> r1 = r1.f21638c
            r2.f21641Q = r1
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof U.P
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            U.P r5 = (U.P) r5
            float r1 = r5.f21636a
            float r3 = r4.f21636a
            int r1 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r1 != 0) goto L29
            z0.D1<java.lang.Integer> r1 = r4.f21637b
            z0.D1<java.lang.Integer> r3 = r5.f21637b
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 == 0) goto L29
            z0.D1<java.lang.Integer> r4 = r4.f21638c
            z0.D1<java.lang.Integer> r5 = r5.f21638c
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 == 0) goto L29
            return r0
        L29:
            return r2
    }

    public final int hashCode() {
            r3 = this;
            r0 = 0
            z0.D1<java.lang.Integer> r1 = r3.f21637b
            if (r1 == 0) goto La
            int r1 = r1.hashCode()
            goto Lb
        La:
            r1 = r0
        Lb:
            int r1 = r1 * 31
            z0.D1<java.lang.Integer> r2 = r3.f21638c
            if (r2 == 0) goto L15
            int r0 = r2.hashCode()
        L15:
            int r1 = r1 + r0
            int r1 = r1 * 31
            float r3 = r3.f21636a
            int r3 = java.lang.Float.hashCode(r3)
            int r3 = r3 + r1
            return r3
    }
}
