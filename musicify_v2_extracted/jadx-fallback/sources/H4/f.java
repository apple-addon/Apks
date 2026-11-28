package H4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f implements Z3.F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final H4.d f6125a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6126b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f6127c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f6128d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f6129e;

    public f(H4.d r1, int r2, long r3, long r5) {
            r0 = this;
            r0.<init>()
            r0.f6125a = r1
            r0.f6126b = r2
            r0.f6127c = r3
            long r5 = r5 - r3
            int r1 = r1.f6118c
            long r1 = (long) r1
            long r5 = r5 / r1
            r0.f6128d = r5
            long r1 = r0.c(r5)
            r0.f6129e = r1
            return
    }

    public final long c(long r10) {
            r9 = this;
            int r0 = r9.f6126b
            long r0 = (long) r0
            long r2 = r10 * r0
            H4.d r9 = r9.f6125a
            int r9 = r9.f6117b
            long r6 = (long) r9
            int r9 = C3.d0.f1720a
            java.math.RoundingMode r8 = java.math.RoundingMode.DOWN
            r4 = 1000000(0xf4240, double:4.940656E-318)
            long r9 = C3.d0.V(r2, r4, r6, r8)
            return r9
    }

    @Override // Z3.F
    public final long getDurationUs() {
            r2 = this;
            long r0 = r2.f6129e
            return r0
    }

    @Override // Z3.F
    public final Z3.F.a getSeekPoints(long r15) {
            r14 = this;
            H4.d r0 = r14.f6125a
            int r1 = r0.f6117b
            long r1 = (long) r1
            long r1 = r1 * r15
            int r3 = r14.f6126b
            long r3 = (long) r3
            r5 = 1000000(0xf4240, double:4.940656E-318)
            long r3 = r3 * r5
            long r5 = r1 / r3
            long r1 = r14.f6128d
            r3 = 1
            long r9 = r1 - r3
            r7 = 0
            long r5 = C3.d0.k(r5, r7, r9)
            int r7 = r0.f6118c
            long r7 = (long) r7
            long r7 = r7 * r5
            long r9 = r14.f6127c
            long r7 = r7 + r9
            long r11 = r14.c(r5)
            Z3.G r13 = new Z3.G
            r13.<init>(r11, r7)
            int r7 = (r11 > r15 ? 1 : (r11 == r15 ? 0 : -1))
            if (r7 >= 0) goto L4a
            long r1 = r1 - r3
            int r1 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r1 != 0) goto L35
            goto L4a
        L35:
            long r5 = r5 + r3
            int r0 = r0.f6118c
            long r0 = (long) r0
            long r0 = r0 * r5
            long r0 = r0 + r9
            long r2 = r14.c(r5)
            Z3.G r14 = new Z3.G
            r14.<init>(r2, r0)
            Z3.F$a r0 = new Z3.F$a
            r0.<init>(r13, r14)
            return r0
        L4a:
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
