package p509z3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class E {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final p509z3.E f86451d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final java.lang.String f86452e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final java.lang.String f86453f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f86454a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f86455b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f86456c;

    static {
            z3.E r0 = new z3.E
            r1 = 1065353216(0x3f800000, float:1.0)
            r0.<init>(r1)
            p509z3.E.f86451d = r0
            int r0 = C3.d0.f1720a
            r0 = 0
            r1 = 36
            java.lang.String r0 = java.lang.Integer.toString(r0, r1)
            p509z3.E.f86452e = r0
            r0 = 1
            java.lang.String r0 = java.lang.Integer.toString(r0, r1)
            p509z3.E.f86453f = r0
            return
    }

    public E(float r2) {
            r1 = this;
            r0 = 1065353216(0x3f800000, float:1.0)
            r1.<init>(r2, r0)
            return
    }

    public E(float r5, float r6) {
            r4 = this;
            r4.<init>()
            r0 = 0
            int r1 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            r2 = 0
            r3 = 1
            if (r1 <= 0) goto Lc
            r1 = r3
            goto Ld
        Lc:
            r1 = r2
        Ld:
            F3.m.n(r1)
            int r0 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r0 <= 0) goto L15
            r2 = r3
        L15:
            F3.m.n(r2)
            r4.f86454a = r5
            r4.f86455b = r6
            r6 = 1148846080(0x447a0000, float:1000.0)
            float r5 = r5 * r6
            int r5 = java.lang.Math.round(r5)
            r4.f86456c = r5
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            r1 = 0
            if (r5 == 0) goto L23
            java.lang.Class r2 = r5.getClass()
            java.lang.Class<z3.E> r3 = p509z3.E.class
            if (r3 == r2) goto L10
            goto L23
        L10:
            z3.E r5 = (p509z3.E) r5
            float r2 = r4.f86454a
            float r3 = r5.f86454a
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 != 0) goto L23
            float r4 = r4.f86455b
            float r5 = r5.f86455b
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 != 0) goto L23
            return r0
        L23:
            return r1
    }

    public final int hashCode() {
            r1 = this;
            float r0 = r1.f86454a
            int r0 = java.lang.Float.floatToRawIntBits(r0)
            int r0 = r0 + 527
            int r0 = r0 * 31
            float r1 = r1.f86455b
            int r1 = java.lang.Float.floatToRawIntBits(r1)
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            float r0 = r2.f86454a
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            float r2 = r2.f86455b
            java.lang.Float r2 = java.lang.Float.valueOf(r2)
            java.lang.Object[] r2 = new java.lang.Object[]{r0, r2}
            int r0 = C3.d0.f1720a
            java.util.Locale r0 = java.util.Locale.US
            java.lang.String r1 = "PlaybackParameters(speed=%.2f, pitch=%.2f)"
            java.lang.String r2 = java.lang.String.format(r0, r1, r2)
            return r2
    }
}
