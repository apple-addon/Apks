package p315p4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g extends p315p4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f68093a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f68094b;

    public g(long r1, long r3) {
            r0 = this;
            r0.<init>()
            r0.f68093a = r1
            r0.f68094b = r3
            return
    }

    public static long b(long r6, C3.K r8) {
            int r0 = r8.A()
            long r0 = (long) r0
            r2 = 128(0x80, double:6.3E-322)
            long r2 = r2 & r0
            r4 = 0
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 == 0) goto L21
            r2 = 1
            long r0 = r0 & r2
            r2 = 32
            long r0 = r0 << r2
            long r2 = r8.C()
            long r0 = r0 | r2
            long r0 = r0 + r6
            r6 = 8589934591(0x1ffffffff, double:4.2439915814E-314)
            long r6 = r6 & r0
            return r6
        L21:
            r6 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            return r6
    }

    @Override // p315p4.b
    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "SCTE-35 TimeSignalCommand { ptsTime="
            r0.<init>(r1)
            long r1 = r3.f68093a
            r0.append(r1)
            java.lang.String r1 = ", playbackPositionUs= "
            r0.append(r1)
            long r1 = r3.f68094b
            java.lang.String r3 = " }"
            java.lang.String r3 = F9.k.b(r1, r3, r0)
            return r3
    }
}
