package Z3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class u implements Z3.F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Z3.v f28122a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f28123b;

    public u(Z3.v r1, long r2) {
            r0 = this;
            r0.<init>()
            r0.f28122a = r1
            r0.f28123b = r2
            return
    }

    @Override // Z3.F
    public final long getDurationUs() {
            r2 = this;
            Z3.v r2 = r2.f28122a
            long r0 = r2.b()
            return r0
    }

    @Override // Z3.F
    public final Z3.F.a getSeekPoints(long r14) {
            r13 = this;
            Z3.v r0 = r13.f28122a
            Z3.v$a r1 = r0.f28134k
            r1.getClass()
            Z3.v$a r1 = r0.f28134k
            long[] r2 = r1.f28135a
            int r3 = r0.f28128e
            long r3 = (long) r3
            long r3 = r3 * r14
            r5 = 1000000(0xf4240, double:4.940656E-318)
            long r7 = r3 / r5
            long r3 = r0.f28133j
            r9 = 1
            long r11 = r3 - r9
            r9 = 0
            long r3 = C3.d0.k(r7, r9, r11)
            r7 = 0
            int r3 = C3.d0.f(r2, r3, r7)
            r7 = 0
            r4 = -1
            if (r3 != r4) goto L2c
            r9 = r7
            goto L2e
        L2c:
            r9 = r2[r3]
        L2e:
            long[] r1 = r1.f28136b
            if (r3 != r4) goto L33
            goto L35
        L33:
            r7 = r1[r3]
        L35:
            long r9 = r9 * r5
            int r0 = r0.f28128e
            long r11 = (long) r0
            long r9 = r9 / r11
            long r11 = r13.f28123b
            long r7 = r7 + r11
            Z3.G r13 = new Z3.G
            r13.<init>(r9, r7)
            int r14 = (r9 > r14 ? 1 : (r9 == r14 ? 0 : -1))
            if (r14 == 0) goto L61
            int r14 = r2.length
            int r14 = r14 + (-1)
            if (r3 != r14) goto L4c
            goto L61
        L4c:
            int r3 = r3 + 1
            r14 = r2[r3]
            r1 = r1[r3]
            long r14 = r14 * r5
            long r3 = (long) r0
            long r14 = r14 / r3
            long r11 = r11 + r1
            Z3.G r0 = new Z3.G
            r0.<init>(r14, r11)
            Z3.F$a r14 = new Z3.F$a
            r14.<init>(r13, r0)
            return r14
        L61:
            Z3.F$a r14 = new Z3.F$a
            r14.<init>(r13, r13)
            return r14
    }

    @Override // Z3.F
    public final boolean isSeekable() {
            r0 = this;
            r0 = 1
            return r0
    }
}
