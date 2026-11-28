package p242la;

/* JADX INFO: renamed from: la.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5325c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f63875a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f63876b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f63877c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f63878d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f63879e;

    public C5325c(float r1, float r2, float r3, float r4, float r5) {
            r0 = this;
            r0.<init>()
            r0.f63875a = r1
            r0.f63876b = r2
            r0.f63877c = r3
            r0.f63878d = r4
            r0.f63879e = r5
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L42
        L3:
            boolean r0 = r3 instanceof p242la.C5325c
            if (r0 != 0) goto L8
            goto L40
        L8:
            la.c r3 = (p242la.C5325c) r3
            float r0 = r3.f63875a
            float r1 = r2.f63875a
            boolean r0 = O1.f.e(r1, r0)
            if (r0 != 0) goto L15
            goto L40
        L15:
            float r0 = r2.f63876b
            float r1 = r3.f63876b
            boolean r0 = O1.f.e(r0, r1)
            if (r0 != 0) goto L20
            goto L40
        L20:
            float r0 = r2.f63877c
            float r1 = r3.f63877c
            boolean r0 = O1.f.e(r0, r1)
            if (r0 != 0) goto L2b
            goto L40
        L2b:
            float r0 = r2.f63878d
            float r1 = r3.f63878d
            boolean r0 = O1.f.e(r0, r1)
            if (r0 != 0) goto L36
            goto L40
        L36:
            float r2 = r2.f63879e
            float r3 = r3.f63879e
            boolean r2 = O1.f.e(r2, r3)
            if (r2 != 0) goto L42
        L40:
            r2 = 0
            return r2
        L42:
            r2 = 1
            return r2
    }

    public final int hashCode() {
            r3 = this;
            float r0 = r3.f63875a
            int r0 = java.lang.Float.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            float r2 = r3.f63876b
            int r0 = F9.g.b(r2, r0, r1)
            float r2 = r3.f63877c
            int r0 = F9.g.b(r2, r0, r1)
            float r2 = r3.f63878d
            int r0 = F9.g.b(r2, r0, r1)
            float r3 = r3.f63879e
            int r3 = java.lang.Float.hashCode(r3)
            int r3 = r3 + r0
            return r3
    }

    public final java.lang.String toString() {
            r7 = this;
            float r0 = r7.f63875a
            java.lang.String r0 = O1.f.g(r0)
            float r1 = r7.f63876b
            java.lang.String r1 = O1.f.g(r1)
            float r2 = r7.f63877c
            java.lang.String r2 = O1.f.g(r2)
            float r3 = r7.f63878d
            java.lang.String r3 = O1.f.g(r3)
            float r7 = r7.f63879e
            java.lang.String r7 = O1.f.g(r7)
            java.lang.String r4 = "ArtistBlurGeometry(artworkHeight="
            java.lang.String r5 = ", totalHeight="
            java.lang.String r6 = ", contentWidth="
            java.lang.StringBuilder r0 = A6.m.b(r4, r0, r5, r1, r6)
            java.lang.String r1 = ", fadeSolidY="
            java.lang.String r4 = ", visibleHeight="
            G4.A.c(r0, r2, r1, r3, r4)
            java.lang.String r1 = ")"
            java.lang.String r7 = J3.B.a(r0, r7, r1)
            return r7
    }
}
