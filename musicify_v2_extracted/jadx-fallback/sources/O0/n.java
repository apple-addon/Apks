package O0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LO0/n;", "Lo1/Y;", "LO0/o;", "ui"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class n extends p291o1.Y<O0.o> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f14387a;

    public n() {
            r1 = this;
            r1.<init>()
            r0 = 1065353216(0x3f800000, float:1.0)
            r1.f14387a = r0
            return
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
            r1 = this;
            O0.o r0 = new O0.o
            r0.<init>()
            float r1 = r1.f14387a
            r0.f14388L = r1
            return r0
    }

    @Override // p291o1.Y
    public final void c(O0.i.c r1) {
            r0 = this;
            O0.o r1 = (O0.o) r1
            float r0 = r0.f14387a
            r1.f14388L = r0
            return
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof O0.n
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            O0.n r4 = (O0.n) r4
            float r3 = r3.f14387a
            float r4 = r4.f14387a
            int r3 = java.lang.Float.compare(r3, r4)
            if (r3 == 0) goto L17
            return r2
        L17:
            return r0
    }

    public final int hashCode() {
            r0 = this;
            float r0 = r0.f14387a
            int r0 = java.lang.Float.hashCode(r0)
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ZIndexElement(zIndex="
            r0.<init>(r1)
            float r2 = r2.f14387a
            r1 = 41
            java.lang.String r2 = H.C1151a.e(r0, r2, r1)
            return r2
    }
}
