package p375s4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c implements p375s4.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long[] f75186a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long[] f75187b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f75188c;

    public c(long r3, long[] r5, long[] r6) {
            r2 = this;
            r2.<init>()
            r2.f75186a = r5
            r2.f75187b = r6
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r5 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r5 == 0) goto L11
            goto L1a
        L11:
            int r3 = r6.length
            int r3 = r3 + (-1)
            r3 = r6[r3]
            long r3 = C3.d0.N(r3)
        L1a:
            r2.f75188c = r3
            return
    }

    public static android.util.Pair<java.lang.Long, java.lang.Long> c(long r10, long[] r12, long[] r13) {
            r0 = 1
            int r1 = C3.d0.f(r12, r10, r0)
            r2 = r12[r1]
            r4 = r13[r1]
            int r1 = r1 + r0
            int r0 = r12.length
            if (r1 != r0) goto L1a
            java.lang.Long r10 = java.lang.Long.valueOf(r2)
            java.lang.Long r11 = java.lang.Long.valueOf(r4)
            android.util.Pair r10 = android.util.Pair.create(r10, r11)
            return r10
        L1a:
            r6 = r12[r1]
            r12 = r13[r1]
            int r0 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r0 != 0) goto L25
            r0 = 0
            goto L2b
        L25:
            double r0 = (double) r10
            double r8 = (double) r2
            double r0 = r0 - r8
            long r6 = r6 - r2
            double r2 = (double) r6
            double r0 = r0 / r2
        L2b:
            long r12 = r12 - r4
            double r12 = (double) r12
            double r0 = r0 * r12
            long r12 = (long) r0
            long r12 = r12 + r4
            java.lang.Long r10 = java.lang.Long.valueOf(r10)
            java.lang.Long r11 = java.lang.Long.valueOf(r12)
            android.util.Pair r10 = android.util.Pair.create(r10, r11)
            return r10
    }

    @Override // p375s4.f
    public final int b() {
            r0 = this;
            r0 = -2147483647(0xffffffff80000001, float:-1.4E-45)
            return r0
    }

    @Override // p375s4.f
    public final long getDataEndPosition() {
            r2 = this;
            r0 = -1
            return r0
    }

    @Override // Z3.F
    public final long getDurationUs() {
            r2 = this;
            long r0 = r2.f75188c
            return r0
    }

    @Override // Z3.F
    public final Z3.F.a getSeekPoints(long r7) {
            r6 = this;
            r2 = 0
            long r4 = r6.f75188c
            r0 = r7
            long r7 = C3.d0.k(r0, r2, r4)
            long r7 = C3.d0.e0(r7)
            long[] r0 = r6.f75187b
            long[] r6 = r6.f75186a
            android.util.Pair r6 = c(r7, r0, r6)
            java.lang.Object r7 = r6.first
            java.lang.Long r7 = (java.lang.Long) r7
            long r7 = r7.longValue()
            long r7 = C3.d0.N(r7)
            java.lang.Object r6 = r6.second
            java.lang.Long r6 = (java.lang.Long) r6
            long r0 = r6.longValue()
            Z3.F$a r6 = new Z3.F$a
            Z3.G r2 = new Z3.G
            r2.<init>(r7, r0)
            r6.<init>(r2, r2)
            return r6
    }

    @Override // p375s4.f
    public final long getTimeUs(long r2) {
            r1 = this;
            long[] r0 = r1.f75186a
            long[] r1 = r1.f75187b
            android.util.Pair r1 = c(r2, r0, r1)
            java.lang.Object r1 = r1.second
            java.lang.Long r1 = (java.lang.Long) r1
            long r1 = r1.longValue()
            long r1 = C3.d0.N(r1)
            return r1
    }

    @Override // Z3.F
    public final boolean isSeekable() {
            r0 = this;
            r0 = 1
            return r0
    }
}
