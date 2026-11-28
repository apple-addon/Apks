package S;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LS/I;", "Lo1/Y;", "LS/J;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class I extends p291o1.Y<S.J> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final S.G f18591a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f18592b;

    public I(S.G r1, float r2) {
            r0 = this;
            r0.<init>()
            r0.f18591a = r1
            r0.f18592b = r2
            return
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
            r2 = this;
            S.J r0 = new S.J
            r0.<init>()
            S.G r1 = r2.f18591a
            r0.f18598L = r1
            float r2 = r2.f18592b
            r0.f18599M = r2
            return r0
    }

    @Override // p291o1.Y
    public final void c(O0.i.c r2) {
            r1 = this;
            S.J r2 = (S.J) r2
            S.G r0 = r1.f18591a
            r2.f18598L = r0
            float r1 = r1.f18592b
            r2.f18599M = r1
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof S.I
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            S.I r5 = (S.I) r5
            S.G r1 = r5.f18591a
            S.G r3 = r4.f18591a
            if (r3 == r1) goto L13
            return r2
        L13:
            float r4 = r4.f18592b
            float r5 = r5.f18592b
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 != 0) goto L1c
            return r0
        L1c:
            return r2
    }

    public final int hashCode() {
            r1 = this;
            S.G r0 = r1.f18591a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            float r1 = r1.f18592b
            int r1 = java.lang.Float.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }
}
