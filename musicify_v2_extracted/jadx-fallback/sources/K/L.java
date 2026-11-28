package K;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LK/L;", "Lo1/Y;", "LK/K;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class L extends p291o1.Y<K.K> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f9479a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final V0.i0 f9480b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final V0.f0 f9481c;

    public L(float r1, V0.i0 r2, V0.f0 r3) {
            r0 = this;
            r0.<init>()
            r0.f9479a = r1
            r0.f9480b = r2
            r0.f9481c = r3
            return
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
            r3 = this;
            K.K r0 = new K.K
            V0.i0 r1 = r3.f9480b
            V0.f0 r2 = r3.f9481c
            float r3 = r3.f9479a
            r0.<init>(r3, r1, r2)
            return r0
    }

    @Override // p291o1.Y
    public final void c(O0.i.c r4) {
            r3 = this;
            K.K r4 = (K.K) r4
            float r0 = r4.f9473T
            float r1 = r3.f9479a
            boolean r0 = O1.f.e(r0, r1)
            S0.c r2 = r4.f9476W
            if (r0 != 0) goto L13
            r4.f9473T = r1
            r2.W0()
        L13:
            V0.i0 r0 = r4.f9474U
            V0.i0 r1 = r3.f9480b
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L22
            r4.f9474U = r1
            r2.W0()
        L22:
            V0.f0 r0 = r4.f9475V
            V0.f0 r3 = r3.f9481c
            boolean r0 = kotlin.jvm.internal.l.c(r0, r3)
            if (r0 != 0) goto L38
            r4.f9475V = r3
            r2.W0()
            o1.E r3 = p291o1.C5571k.g(r4)
            r3.Q()
        L38:
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L2c
        L3:
            boolean r0 = r3 instanceof K.L
            if (r0 != 0) goto L8
            goto L2a
        L8:
            K.L r3 = (K.L) r3
            float r0 = r3.f9479a
            float r1 = r2.f9479a
            boolean r0 = O1.f.e(r1, r0)
            if (r0 != 0) goto L15
            goto L2a
        L15:
            V0.i0 r0 = r2.f9480b
            V0.i0 r1 = r3.f9480b
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L20
            goto L2a
        L20:
            V0.f0 r2 = r2.f9481c
            V0.f0 r3 = r3.f9481c
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 != 0) goto L2c
        L2a:
            r2 = 0
            return r2
        L2c:
            r2 = 1
            return r2
    }

    public final int hashCode() {
            r2 = this;
            float r0 = r2.f9479a
            int r0 = java.lang.Float.hashCode(r0)
            int r0 = r0 * 31
            V0.i0 r1 = r2.f9480b
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * 31
            V0.f0 r2 = r2.f9481c
            int r2 = r2.hashCode()
            int r2 = r2 + r1
            return r2
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "BorderModifierNodeElement(width="
            r0.<init>(r1)
            float r1 = r3.f9479a
            java.lang.String r2 = ", brush="
            J3.C1358q.e(r1, r2, r0)
            V0.i0 r1 = r3.f9480b
            r0.append(r1)
            java.lang.String r1 = ", shape="
            r0.append(r1)
            V0.f0 r3 = r3.f9481c
            r0.append(r3)
            r3 = 41
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }
}
