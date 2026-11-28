package a2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b extends Z1.d {

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public float f28681n0;

    @Override // Z1.d, Z1.a, Z1.e
    public final void apply() {
            r5 = this;
            java.util.ArrayList<java.lang.Object> r0 = r5.f27594m0
            java.util.Iterator r0 = r0.iterator()
        L6:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L59
            java.lang.Object r1 = r0.next()
            Z1.f r2 = r5.f27592k0
            Z1.a r1 = r2.b(r1)
            r1.h()
            java.lang.Object r2 = r5.f27526R
            r3 = 0
            if (r2 == 0) goto L22
            r1.p(r2)
            goto L34
        L22:
            java.lang.Object r2 = r5.f27527S
            if (r2 == 0) goto L2d
            Z1.f$b r4 = Z1.f.b.TOP_TO_BOTTOM
            r1.f27542d0 = r4
            r1.f27527S = r2
            goto L34
        L2d:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r3)
            r1.p(r2)
        L34:
            java.lang.Object r2 = r5.f27529U
            if (r2 == 0) goto L3f
            Z1.f$b r3 = Z1.f.b.BOTTOM_TO_TOP
            r1.f27542d0 = r3
            r1.f27529U = r2
            goto L4e
        L3f:
            java.lang.Object r2 = r5.f27530V
            if (r2 == 0) goto L47
            r1.e(r2)
            goto L4e
        L47:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r3)
            r1.e(r2)
        L4e:
            float r2 = r5.f28681n0
            r3 = 1056964608(0x3f000000, float:0.5)
            int r3 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r3 == 0) goto L6
            r1.f27551i = r2
            goto L6
        L59:
            return
    }
}
