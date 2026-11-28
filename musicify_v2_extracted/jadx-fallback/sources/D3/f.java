package D3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f implements z3.z.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f2554a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f2555b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f2556c;

    public f(long r1, long r3, long r5) {
            r0 = this;
            r0.<init>()
            r0.f2554a = r1
            r0.f2555b = r3
            r0.f2556c = r5
            return
    }

    public final boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof D3.f
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            D3.f r8 = (D3.f) r8
            long r3 = r8.f2554a
            long r5 = r7.f2554a
            int r1 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r1 != 0) goto L25
            long r3 = r7.f2555b
            long r5 = r8.f2555b
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 != 0) goto L25
            long r3 = r7.f2556c
            long r7 = r8.f2556c
            int r7 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r7 != 0) goto L25
            return r0
        L25:
            return r2
    }

    public final int hashCode() {
            r4 = this;
            long r0 = r4.f2554a
            int r0 = Yf.c.b(r0)
            int r0 = r0 + 527
            int r0 = r0 * 31
            long r1 = r4.f2555b
            int r1 = Yf.c.b(r1)
            int r1 = r1 + r0
            int r1 = r1 * 31
            long r2 = r4.f2556c
            int r4 = Yf.c.b(r2)
            int r4 = r4 + r1
            return r4
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Mp4Timestamp: creation time="
            r0.<init>(r1)
            long r1 = r3.f2554a
            r0.append(r1)
            java.lang.String r1 = ", modification time="
            r0.append(r1)
            long r1 = r3.f2555b
            r0.append(r1)
            java.lang.String r1 = ", timescale="
            r0.append(r1)
            long r1 = r3.f2556c
            r0.append(r1)
            java.lang.String r3 = r0.toString()
            return r3
    }
}
