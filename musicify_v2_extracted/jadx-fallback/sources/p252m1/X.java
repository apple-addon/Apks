package p252m1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class X extends m1.y0.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p291o1.L f64937b;

    public X(p291o1.L r1) {
            r0 = this;
            r0.<init>()
            r0.f64937b = r1
            return
    }

    @Override // m1.y0.a
    public final float d(p252m1.F0 r5) {
            r4 = this;
            kotlin.jvm.internal.n r0 = r5.f64831a
            r1 = 2143289344(0x7fc00000, float:NaN)
            if (r0 == 0) goto L15
            java.lang.Float r5 = java.lang.Float.valueOf(r1)
            java.lang.Object r4 = r0.invoke(r4, r5)
            java.lang.Number r4 = (java.lang.Number) r4
            float r4 = r4.floatValue()
            return r4
        L15:
            o1.L r4 = r4.f64937b
            boolean r0 = r4.l
            if (r0 == 0) goto L1c
            return r1
        L1c:
            r0 = r4
        L1d:
            o1.F0 r2 = r0.f66555y
            if (r2 == 0) goto L2f
            m1.F0[] r3 = r2.f66517b
            int r3 = p042bi.n.Y(r3, r5)
            if (r3 >= 0) goto L2a
            goto L2f
        L2a:
            float[] r2 = r2.f66518c
            r2 = r2[r3]
            goto L30
        L2f:
            r2 = r1
        L30:
            boolean r3 = java.lang.Float.isNaN(r2)
            if (r3 != 0) goto L4a
            o1.E r1 = r4.T1()
            r0.c0(r1, r5)
            m1.A r0 = r0.e1()
            m1.A r4 = r4.e1()
            float r4 = r5.a(r2, r0, r4)
            return r4
        L4a:
            o1.L r2 = r0.A0()
            if (r2 != 0) goto L58
            o1.E r4 = r4.T1()
            r0.c0(r4, r5)
            return r1
        L58:
            r0 = r2
            goto L1d
    }

    @Override // m1.y0.a
    public final O1.n f() {
            r0 = this;
            o1.L r0 = r0.f64937b
            O1.n r0 = r0.getLayoutDirection()
            return r0
    }

    @Override // m1.y0.a
    public final int g() {
            r0 = this;
            o1.L r0 = r0.f64937b
            int r0 = r0.T()
            return r0
    }

    @Override // m1.y0.a, O1.c
    public final float getDensity() {
            r0 = this;
            o1.L r0 = r0.f64937b
            float r0 = r0.getDensity()
            return r0
    }

    @Override // m1.y0.a, O1.c
    public final float y1() {
            r0 = this;
            o1.L r0 = r0.f64937b
            float r0 = r0.y1()
            return r0
    }
}
