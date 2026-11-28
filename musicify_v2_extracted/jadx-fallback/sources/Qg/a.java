package Qg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends Qg.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f15825a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f15826b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f15827c;

    public a(java.lang.String r1, long r2, long r4) {
            r0 = this;
            r0.<init>()
            r0.f15825a = r1
            r0.f15826b = r2
            r0.f15827c = r4
            return
    }

    @Override // Qg.k
    public final java.lang.String a() {
            r0 = this;
            java.lang.String r0 = r0.f15825a
            return r0
    }

    @Override // Qg.k
    public final long b() {
            r2 = this;
            long r0 = r2.f15827c
            return r0
    }

    @Override // Qg.k
    public final long c() {
            r2 = this;
            long r0 = r2.f15826b
            return r0
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            if (r5 != r4) goto L3
            goto L29
        L3:
            boolean r0 = r5 instanceof Qg.k
            if (r0 == 0) goto L2b
            Qg.k r5 = (Qg.k) r5
            java.lang.String r0 = r5.a()
            java.lang.String r1 = r4.f15825a
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L2b
            long r0 = r4.f15826b
            long r2 = r5.c()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L2b
            long r0 = r4.f15827c
            long r4 = r5.b()
            int r4 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r4 != 0) goto L2b
        L29:
            r4 = 1
            return r4
        L2b:
            r4 = 0
            return r4
    }

    public final int hashCode() {
            r7 = this;
            java.lang.String r0 = r7.f15825a
            int r0 = r0.hashCode()
            r1 = 1000003(0xf4243, float:1.401303E-39)
            r0 = r0 ^ r1
            int r0 = r0 * r1
            long r2 = r7.f15826b
            r4 = 32
            long r5 = r2 >>> r4
            long r2 = r2 ^ r5
            int r2 = (int) r2
            r0 = r0 ^ r2
            int r0 = r0 * r1
            long r1 = r7.f15827c
            long r3 = r1 >>> r4
            long r1 = r1 ^ r3
            int r7 = (int) r1
            r7 = r7 ^ r0
            return r7
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "InstallationTokenResult{token="
            r0.<init>(r1)
            java.lang.String r1 = r3.f15825a
            r0.append(r1)
            java.lang.String r1 = ", tokenExpirationTimestamp="
            r0.append(r1)
            long r1 = r3.f15826b
            r0.append(r1)
            java.lang.String r1 = ", tokenCreationTimestamp="
            r0.append(r1)
            long r1 = r3.f15827c
            java.lang.String r3 = "}"
            java.lang.String r3 = F9.k.b(r1, r3, r0)
            return r3
    }
}
