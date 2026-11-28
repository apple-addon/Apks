package S;

/* JADX INFO: renamed from: S.x0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LS/x0;", "Lo1/Y;", "LS/y0;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class C2100x0 extends p291o1.Y<S.C2102y0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f18889a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f18890b;

    public C2100x0(float r1, boolean r2) {
            r0 = this;
            r0.<init>()
            r0.f18889a = r1
            r0.f18890b = r2
            return
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
            r2 = this;
            S.y0 r0 = new S.y0
            r0.<init>()
            float r1 = r2.f18889a
            r0.f18898L = r1
            boolean r2 = r2.f18890b
            r0.f18899M = r2
            return r0
    }

    @Override // p291o1.Y
    public final void c(O0.i.c r2) {
            r1 = this;
            S.y0 r2 = (S.C2102y0) r2
            float r0 = r1.f18889a
            r2.f18898L = r0
            boolean r1 = r1.f18890b
            r2.f18899M = r1
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof S.C2100x0
            if (r1 == 0) goto Lb
            S.x0 r5 = (S.C2100x0) r5
            goto Lc
        Lb:
            r5 = 0
        Lc:
            r1 = 0
            if (r5 != 0) goto L10
            return r1
        L10:
            float r2 = r4.f18889a
            float r3 = r5.f18889a
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 != 0) goto L1f
            boolean r4 = r4.f18890b
            boolean r5 = r5.f18890b
            if (r4 != r5) goto L1f
            return r0
        L1f:
            return r1
    }

    public final int hashCode() {
            r1 = this;
            float r0 = r1.f18889a
            int r0 = java.lang.Float.hashCode(r0)
            int r0 = r0 * 31
            boolean r1 = r1.f18890b
            int r1 = java.lang.Boolean.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }
}
