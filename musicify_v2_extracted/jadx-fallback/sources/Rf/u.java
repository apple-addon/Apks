package Rf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class u extends Rf.v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f18293a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f18294b;

    public u(int r1, long r2) {
            r0 = this;
            r0.<init>()
            r0.f18293a = r1
            r0.f18294b = r2
            return
    }

    @Override // Rf.v
    public final int a() {
            r0 = this;
            int r0 = r0.f18293a
            return r0
    }

    @Override // Rf.v
    public final long b() {
            r2 = this;
            long r0 = r2.f18294b
            return r0
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r3 != r2) goto L3
            goto L1b
        L3:
            boolean r0 = r3 instanceof Rf.v
            if (r0 == 0) goto L1d
            Rf.v r3 = (Rf.v) r3
            int r0 = r3.a()
            int r1 = r2.f18293a
            if (r1 != r0) goto L1d
            long r0 = r2.f18294b
            long r2 = r3.b()
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 != 0) goto L1d
        L1b:
            r2 = 1
            return r2
        L1d:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r4 = this;
            long r0 = r4.f18294b
            r2 = 32
            long r2 = r0 >>> r2
            long r0 = r0 ^ r2
            int r4 = r4.f18293a
            r2 = 1000003(0xf4243, float:1.401303E-39)
            r4 = r4 ^ r2
            int r4 = r4 * r2
            int r0 = (int) r0
            r4 = r4 ^ r0
            return r4
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "EventRecord{eventType="
            r0.<init>(r1)
            int r1 = r3.f18293a
            r0.append(r1)
            java.lang.String r1 = ", eventTimestamp="
            r0.append(r1)
            long r1 = r3.f18294b
            java.lang.String r3 = "}"
            java.lang.String r3 = F9.k.b(r1, r3, r0)
            return r3
    }
}
