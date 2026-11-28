package S;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LS/n1;", "Lo1/Y;", "LS/p1;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class n1 extends p291o1.Y<S.p1> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f18824a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f18825b;

    public n1(float r1, float r2) {
            r0 = this;
            r0.<init>()
            r0.f18824a = r1
            r0.f18825b = r2
            return
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
            r2 = this;
            S.p1 r0 = new S.p1
            r0.<init>()
            float r1 = r2.f18824a
            r0.f18834L = r1
            float r2 = r2.f18825b
            r0.f18835M = r2
            return r0
    }

    @Override // p291o1.Y
    public final void c(O0.i.c r2) {
            r1 = this;
            S.p1 r2 = (S.p1) r2
            float r0 = r1.f18824a
            r2.f18834L = r0
            float r1 = r1.f18825b
            r2.f18835M = r1
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof S.n1
            if (r0 != 0) goto L5
            goto L1d
        L5:
            S.n1 r3 = (S.n1) r3
            float r0 = r3.f18824a
            float r1 = r2.f18824a
            boolean r0 = O1.f.e(r1, r0)
            if (r0 == 0) goto L1d
            float r2 = r2.f18825b
            float r3 = r3.f18825b
            boolean r2 = O1.f.e(r2, r3)
            if (r2 == 0) goto L1d
            r2 = 1
            return r2
        L1d:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r1 = this;
            float r0 = r1.f18824a
            int r0 = java.lang.Float.hashCode(r0)
            int r0 = r0 * 31
            float r1 = r1.f18825b
            int r1 = java.lang.Float.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }
}
