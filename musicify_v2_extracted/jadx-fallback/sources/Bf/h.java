package Bf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class h implements Bf.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f1346a;

    public h(float r1) {
            r0 = this;
            r0.<init>()
            r0.f1346a = r1
            return
    }

    @Override // Bf.c
    public final float a(android.graphics.RectF r2) {
            r1 = this;
            float r0 = r2.width()
            float r2 = r2.height()
            float r2 = java.lang.Math.min(r0, r2)
            float r1 = r1.f1346a
            float r2 = r2 * r1
            return r2
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof Bf.h
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            Bf.h r4 = (Bf.h) r4
            float r3 = r3.f1346a
            float r4 = r4.f1346a
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 != 0) goto L15
            return r0
        L15:
            return r2
    }

    public final int hashCode() {
            r0 = this;
            float r0 = r0.f1346a
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            int r0 = java.util.Arrays.hashCode(r0)
            return r0
    }
}
