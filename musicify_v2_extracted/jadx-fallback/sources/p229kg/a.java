package p229kg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends p229kg.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f62886a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f62887b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f62888c;

    public a(long r1, long r3, long r5) {
            r0 = this;
            r0.<init>()
            r0.f62886a = r1
            r0.f62887b = r3
            r0.f62888c = r5
            return
    }

    @Override // p229kg.h
    public final long a() {
            r2 = this;
            long r0 = r2.f62887b
            return r0
    }

    @Override // p229kg.h
    public final long b() {
            r2 = this;
            long r0 = r2.f62886a
            return r0
    }

    @Override // p229kg.h
    public final long c() {
            r2 = this;
            long r0 = r2.f62888c
            return r0
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            if (r5 != r4) goto L3
            goto L27
        L3:
            boolean r0 = r5 instanceof p229kg.h
            if (r0 == 0) goto L29
            kg.h r5 = (p229kg.h) r5
            long r0 = r5.b()
            long r2 = r4.f62886a
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 != 0) goto L29
            long r0 = r4.f62887b
            long r2 = r5.a()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L29
            long r0 = r4.f62888c
            long r4 = r5.c()
            int r4 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r4 != 0) goto L29
        L27:
            r4 = 1
            return r4
        L29:
            r4 = 0
            return r4
    }

    public final int hashCode() {
            r7 = this;
            long r0 = r7.f62886a
            r2 = 32
            long r3 = r0 >>> r2
            long r0 = r0 ^ r3
            int r0 = (int) r0
            r1 = 1000003(0xf4243, float:1.401303E-39)
            r0 = r0 ^ r1
            int r0 = r0 * r1
            long r3 = r7.f62887b
            long r5 = r3 >>> r2
            long r3 = r3 ^ r5
            int r3 = (int) r3
            r0 = r0 ^ r3
            int r0 = r0 * r1
            long r3 = r7.f62888c
            long r1 = r3 >>> r2
            long r1 = r1 ^ r3
            int r7 = (int) r1
            r7 = r7 ^ r0
            return r7
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "StartupTime{epochMillis="
            r0.<init>(r1)
            long r1 = r3.f62886a
            r0.append(r1)
            java.lang.String r1 = ", elapsedRealtime="
            r0.append(r1)
            long r1 = r3.f62887b
            r0.append(r1)
            java.lang.String r1 = ", uptimeMillis="
            r0.append(r1)
            long r1 = r3.f62888c
            java.lang.String r3 = "}"
            java.lang.String r3 = F9.k.b(r1, r3, r0)
            return r3
    }
}
