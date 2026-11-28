package K1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements K1.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final V0.d0 f9857a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f9858b;

    public b(V0.d0 r1, float r2) {
            r0 = this;
            r0.<init>()
            r0.f9857a = r1
            r0.f9858b = r2
            return
    }

    @Override // K1.k
    public final long a() {
            r2 = this;
            int r2 = V0.C2558y.f23312j
            long r0 = V0.C2558y.f23311i
            return r0
    }

    @Override // K1.k
    public final V0.AbstractC2555v d() {
            r0 = this;
            V0.d0 r0 = r0.f9857a
            return r0
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof K1.b
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            K1.b r5 = (K1.b) r5
            V0.d0 r1 = r5.f9857a
            V0.d0 r3 = r4.f9857a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            float r4 = r4.f9858b
            float r5 = r5.f9858b
            int r4 = java.lang.Float.compare(r4, r5)
            if (r4 == 0) goto L22
            return r2
        L22:
            return r0
    }

    @Override // K1.k
    public final float getAlpha() {
            r0 = this;
            float r0 = r0.f9858b
            return r0
    }

    public final int hashCode() {
            r1 = this;
            V0.d0 r0 = r1.f9857a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            float r1 = r1.f9858b
            int r1 = java.lang.Float.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "BrushStyle(value="
            r0.<init>(r1)
            V0.d0 r1 = r2.f9857a
            r0.append(r1)
            java.lang.String r1 = ", alpha="
            r0.append(r1)
            float r2 = r2.f9858b
            r1 = 41
            java.lang.String r2 = H.C1151a.e(r0, r2, r1)
            return r2
    }
}
