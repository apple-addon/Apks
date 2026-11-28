package p509z3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class W {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final p509z3.W f86688d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final java.lang.String f86689e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final java.lang.String f86690f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final java.lang.String f86691g = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f86692a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f86693b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f86694c;

    static {
            z3.W r0 = new z3.W
            r1 = 0
            r0.<init>(r1, r1)
            p509z3.W.f86688d = r0
            int r0 = C3.d0.f1720a
            r0 = 36
            java.lang.String r1 = java.lang.Integer.toString(r1, r0)
            p509z3.W.f86689e = r1
            r1 = 1
            java.lang.String r1 = java.lang.Integer.toString(r1, r0)
            p509z3.W.f86690f = r1
            r1 = 3
            java.lang.String r0 = java.lang.Integer.toString(r1, r0)
            p509z3.W.f86691g = r0
            return
    }

    public W(float r1, int r2, int r3) {
            r0 = this;
            r0.<init>()
            r0.f86692a = r2
            r0.f86693b = r3
            r0.f86694c = r1
            return
    }

    public W(int r2, int r3) {
            r1 = this;
            r0 = 1065353216(0x3f800000, float:1.0)
            r1.<init>(r0, r2, r3)
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof p509z3.W
            r2 = 0
            if (r1 == 0) goto L20
            z3.W r5 = (p509z3.W) r5
            int r1 = r5.f86692a
            int r3 = r4.f86692a
            if (r3 != r1) goto L20
            int r1 = r4.f86693b
            int r3 = r5.f86693b
            if (r1 != r3) goto L20
            float r4 = r4.f86694c
            float r5 = r5.f86694c
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 != 0) goto L20
            return r0
        L20:
            return r2
    }

    public final int hashCode() {
            r2 = this;
            r0 = 217(0xd9, float:3.04E-43)
            int r1 = r2.f86692a
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r2.f86693b
            int r0 = r0 + r1
            int r0 = r0 * 31
            float r2 = r2.f86694c
            int r2 = java.lang.Float.floatToRawIntBits(r2)
            int r2 = r2 + r0
            return r2
    }
}
