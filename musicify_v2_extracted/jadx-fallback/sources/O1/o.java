package O1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class o implements P1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f14407a;

    public o(float r1) {
            r0 = this;
            r0.<init>()
            r0.f14407a = r1
            return
    }

    @Override // P1.a
    public final float a(float r1) {
            r0 = this;
            float r0 = r0.f14407a
            float r1 = r1 / r0
            return r1
    }

    @Override // P1.a
    public final float b(float r1) {
            r0 = this;
            float r0 = r0.f14407a
            float r1 = r1 * r0
            return r1
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof O1.o
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            O1.o r4 = (O1.o) r4
            float r3 = r3.f14407a
            float r4 = r4.f14407a
            int r3 = java.lang.Float.compare(r3, r4)
            if (r3 == 0) goto L17
            return r2
        L17:
            return r0
    }

    public final int hashCode() {
            r0 = this;
            float r0 = r0.f14407a
            int r0 = java.lang.Float.hashCode(r0)
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "LinearFontScaleConverter(fontScale="
            r0.<init>(r1)
            float r2 = r2.f14407a
            r1 = 41
            java.lang.String r2 = H.C1151a.e(r0, r2, r1)
            return r2
    }
}
