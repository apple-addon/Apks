package p509z3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C extends p509z3.G {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final java.lang.String f86440c = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f86441b;

    static {
            int r0 = C3.d0.f1720a
            r0 = 36
            r1 = 1
            java.lang.String r0 = java.lang.Integer.toString(r1, r0)
            p509z3.C.f86440c = r0
            return
    }

    public C() {
            r1 = this;
            r1.<init>()
            r0 = -1082130432(0xffffffffbf800000, float:-1.0)
            r1.f86441b = r0
            return
    }

    public C(float r3) {
            r2 = this;
            r2.<init>()
            r0 = 0
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 < 0) goto L10
            r0 = 1120403456(0x42c80000, float:100.0)
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 > 0) goto L10
            r0 = 1
            goto L11
        L10:
            r0 = 0
        L11:
            java.lang.String r1 = "percent must be in the range of [0, 100]"
            F3.m.m(r1, r0)
            r2.f86441b = r3
            return
    }

    @Override // p509z3.G
    public final boolean b() {
            r1 = this;
            float r1 = r1.f86441b
            r0 = -1082130432(0xffffffffbf800000, float:-1.0)
            int r1 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r1 == 0) goto La
            r1 = 1
            return r1
        La:
            r1 = 0
            return r1
    }

    @Override // p509z3.G
    public final android.os.Bundle c() {
            r3 = this;
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r1 = p509z3.G.f86478a
            r2 = 1
            r0.putInt(r1, r2)
            java.lang.String r1 = p509z3.C.f86440c
            float r3 = r3.f86441b
            r0.putFloat(r1, r3)
            return r0
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof p509z3.C
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            z3.C r3 = (p509z3.C) r3
            float r3 = r3.f86441b
            float r2 = r2.f86441b
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 != 0) goto L12
            r2 = 1
            return r2
        L12:
            return r1
    }

    public final int hashCode() {
            r0 = this;
            float r0 = r0.f86441b
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            int r0 = java.util.Objects.hash(r0)
            return r0
    }
}
