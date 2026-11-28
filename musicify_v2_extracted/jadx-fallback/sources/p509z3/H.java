package p509z3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class H extends p509z3.G {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final java.lang.String f86479d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final java.lang.String f86480e = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f86481b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f86482c;

    static {
            int r0 = C3.d0.f1720a
            r0 = 1
            r1 = 36
            java.lang.String r0 = java.lang.Integer.toString(r0, r1)
            p509z3.H.f86479d = r0
            r0 = 2
            java.lang.String r0 = java.lang.Integer.toString(r0, r1)
            p509z3.H.f86480e = r0
            return
    }

    public H(int r3) {
            r2 = this;
            r2.<init>()
            if (r3 <= 0) goto L7
            r0 = 1
            goto L8
        L7:
            r0 = 0
        L8:
            java.lang.String r1 = "maxStars must be a positive integer"
            F3.m.m(r1, r0)
            r2.f86481b = r3
            r3 = -1082130432(0xffffffffbf800000, float:-1.0)
            r2.f86482c = r3
            return
    }

    public H(int r5, float r6) {
            r4 = this;
            r4.<init>()
            r0 = 0
            r1 = 1
            if (r5 <= 0) goto L9
            r2 = r1
            goto La
        L9:
            r2 = r0
        La:
            java.lang.String r3 = "maxStars must be a positive integer"
            F3.m.m(r3, r2)
            r2 = 0
            int r2 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r2 < 0) goto L1a
            float r2 = (float) r5
            int r2 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r2 > 0) goto L1a
            r0 = r1
        L1a:
            java.lang.String r1 = "starRating is out of range [0, maxStars]"
            F3.m.m(r1, r0)
            r4.f86481b = r5
            r4.f86482c = r6
            return
    }

    @Override // p509z3.G
    public final boolean b() {
            r1 = this;
            float r1 = r1.f86482c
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
            r2 = 2
            r0.putInt(r1, r2)
            java.lang.String r1 = p509z3.H.f86479d
            int r2 = r3.f86481b
            r0.putInt(r1, r2)
            java.lang.String r1 = p509z3.H.f86480e
            float r3 = r3.f86482c
            r0.putFloat(r1, r3)
            return r0
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            boolean r0 = r4 instanceof p509z3.H
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            z3.H r4 = (p509z3.H) r4
            int r0 = r4.f86481b
            int r2 = r3.f86481b
            if (r2 != r0) goto L18
            float r3 = r3.f86482c
            float r4 = r4.f86482c
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 != 0) goto L18
            r3 = 1
            return r3
        L18:
            return r1
    }

    public final int hashCode() {
            r1 = this;
            int r0 = r1.f86481b
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            float r1 = r1.f86482c
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            java.lang.Object[] r1 = new java.lang.Object[]{r0, r1}
            int r1 = java.util.Objects.hash(r1)
            return r1
    }
}
