package O1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e implements O1.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f14394a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f14395b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final P1.a f14396c;

    public e(float r1, float r2, P1.a r3) {
            r0 = this;
            r0.<init>()
            r0.f14394a = r1
            r0.f14395b = r2
            r0.f14396c = r3
            return
    }

    @Override // O1.c
    public final long B(float r3) {
            r2 = this;
            P1.a r2 = r2.f14396c
            float r2 = r2.a(r3)
            r0 = 4294967296(0x100000000, double:2.121995791E-314)
            long r2 = O1.q.p(r0, r2)
            return r2
    }

    @Override // O1.c
    public final float K(long r5) {
            r4 = this;
            long r0 = O1.p.b(r5)
            r2 = 4294967296(0x100000000, double:2.121995791E-314)
            boolean r0 = O1.r.a(r0, r2)
            if (r0 == 0) goto L1a
            P1.a r4 = r4.f14396c
            float r5 = O1.p.c(r5)
            float r4 = r4.b(r5)
            return r4
        L1a:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "Only Sp can convert to Px"
            r4.<init>(r5)
            throw r4
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof O1.e
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            O1.e r5 = (O1.e) r5
            float r1 = r5.f14394a
            float r3 = r4.f14394a
            int r1 = java.lang.Float.compare(r3, r1)
            if (r1 == 0) goto L17
            return r2
        L17:
            float r1 = r4.f14395b
            float r3 = r5.f14395b
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto L22
            return r2
        L22:
            P1.a r4 = r4.f14396c
            P1.a r5 = r5.f14396c
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L2d
            return r2
        L2d:
            return r0
    }

    @Override // O1.c
    public final float getDensity() {
            r0 = this;
            float r0 = r0.f14394a
            return r0
    }

    public final int hashCode() {
            r3 = this;
            float r0 = r3.f14394a
            int r0 = java.lang.Float.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            float r2 = r3.f14395b
            int r0 = F9.g.b(r2, r0, r1)
            P1.a r3 = r3.f14396c
            int r3 = r3.hashCode()
            int r3 = r3 + r0
            return r3
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "DensityWithConverter(density="
            r0.<init>(r1)
            float r1 = r2.f14394a
            r0.append(r1)
            java.lang.String r1 = ", fontScale="
            r0.append(r1)
            float r1 = r2.f14395b
            r0.append(r1)
            java.lang.String r1 = ", converter="
            r0.append(r1)
            P1.a r2 = r2.f14396c
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }

    @Override // O1.c
    public final float y1() {
            r0 = this;
            float r0 = r0.f14395b
            return r0
    }
}
