package Od;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class a extends Od.e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f15011b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f15012c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f15013d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f15014e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f15015f;

    public a(long r1, int r3, int r4, long r5, int r7) {
            r0 = this;
            r0.<init>()
            r0.f15011b = r1
            r0.f15012c = r3
            r0.f15013d = r4
            r0.f15014e = r5
            r0.f15015f = r7
            return
    }

    @Override // Od.e
    public final int a() {
            r0 = this;
            int r0 = r0.f15013d
            return r0
    }

    @Override // Od.e
    public final long b() {
            r2 = this;
            long r0 = r2.f15014e
            return r0
    }

    @Override // Od.e
    public final int c() {
            r0 = this;
            int r0 = r0.f15012c
            return r0
    }

    @Override // Od.e
    public final int d() {
            r0 = this;
            int r0 = r0.f15015f
            return r0
    }

    @Override // Od.e
    public final long e() {
            r2 = this;
            long r0 = r2.f15011b
            return r0
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            if (r5 != r4) goto L3
            goto L35
        L3:
            boolean r0 = r5 instanceof Od.e
            if (r0 == 0) goto L37
            Od.e r5 = (Od.e) r5
            long r0 = r5.e()
            long r2 = r4.f15011b
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 != 0) goto L37
            int r0 = r4.f15012c
            int r1 = r5.c()
            if (r0 != r1) goto L37
            int r0 = r4.f15013d
            int r1 = r5.a()
            if (r0 != r1) goto L37
            long r0 = r4.f15014e
            long r2 = r5.b()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L37
            int r4 = r4.f15015f
            int r5 = r5.d()
            if (r4 != r5) goto L37
        L35:
            r4 = 1
            return r4
        L37:
            r4 = 0
            return r4
    }

    public final int hashCode() {
            r7 = this;
            long r0 = r7.f15011b
            r2 = 32
            long r3 = r0 >>> r2
            long r0 = r0 ^ r3
            int r0 = (int) r0
            r1 = 1000003(0xf4243, float:1.401303E-39)
            r0 = r0 ^ r1
            int r0 = r0 * r1
            int r3 = r7.f15012c
            r0 = r0 ^ r3
            int r0 = r0 * r1
            int r3 = r7.f15013d
            r0 = r0 ^ r3
            int r0 = r0 * r1
            long r3 = r7.f15014e
            long r5 = r3 >>> r2
            long r2 = r5 ^ r3
            int r2 = (int) r2
            r0 = r0 ^ r2
            int r0 = r0 * r1
            int r7 = r7.f15015f
            r7 = r7 ^ r0
            return r7
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "EventStoreConfig{maxStorageSizeInBytes="
            r0.<init>(r1)
            long r1 = r3.f15011b
            r0.append(r1)
            java.lang.String r1 = ", loadBatchSize="
            r0.append(r1)
            int r1 = r3.f15012c
            r0.append(r1)
            java.lang.String r1 = ", criticalSectionEnterTimeoutMs="
            r0.append(r1)
            int r1 = r3.f15013d
            r0.append(r1)
            java.lang.String r1 = ", eventCleanUpAge="
            r0.append(r1)
            long r1 = r3.f15014e
            r0.append(r1)
            java.lang.String r1 = ", maxBlobByteSizePerRow="
            r0.append(r1)
            int r3 = r3.f15015f
            java.lang.String r1 = "}"
            java.lang.String r3 = G8.m.b(r3, r1, r0)
            return r3
    }
}
