package Bf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements Bf.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bf.c f1303a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f1304b;

    public b(float r2, Bf.c r3) {
            r1 = this;
            r1.<init>()
        L3:
            boolean r0 = r3 instanceof Bf.b
            if (r0 == 0) goto L12
            Bf.b r3 = (Bf.b) r3
            Bf.c r3 = r3.f1303a
            r0 = r3
            Bf.b r0 = (Bf.b) r0
            float r0 = r0.f1304b
            float r2 = r2 + r0
            goto L3
        L12:
            r1.f1303a = r3
            r1.f1304b = r2
            return
    }

    @Override // Bf.c
    public final float a(android.graphics.RectF r2) {
            r1 = this;
            Bf.c r0 = r1.f1303a
            float r2 = r0.a(r2)
            float r1 = r1.f1304b
            float r2 = r2 + r1
            r1 = 0
            float r1 = java.lang.Math.max(r1, r2)
            return r1
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof Bf.b
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            Bf.b r5 = (Bf.b) r5
            Bf.c r1 = r5.f1303a
            Bf.c r3 = r4.f1303a
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto L1f
            float r4 = r4.f1304b
            float r5 = r5.f1304b
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 != 0) goto L1f
            return r0
        L1f:
            return r2
    }

    public final int hashCode() {
            r1 = this;
            float r0 = r1.f1304b
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            Bf.c r1 = r1.f1303a
            java.lang.Object[] r1 = new java.lang.Object[]{r1, r0}
            int r1 = java.util.Arrays.hashCode(r1)
            return r1
    }
}
