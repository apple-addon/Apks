package p375s4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h implements p375s4.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f75220a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f75221b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f75222c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f75223d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f75224e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f75225f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long[] f75226g;

    public h(long r1, int r3, long r4, int r6, long r7, long[] r9) {
            r0 = this;
            r0.<init>()
            r0.f75220a = r1
            r0.f75221b = r3
            r0.f75222c = r4
            r0.f75223d = r6
            r0.f75224e = r7
            r0.f75226g = r9
            r3 = -1
            int r5 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r5 != 0) goto L16
            goto L18
        L16:
            long r3 = r1 + r7
        L18:
            r0.f75225f = r3
            return
    }

    @Override // p375s4.f
    public final int b() {
            r0 = this;
            int r0 = r0.f75223d
            return r0
    }

    @Override // p375s4.f
    public final long getDataEndPosition() {
            r2 = this;
            long r0 = r2.f75225f
            return r0
    }

    @Override // Z3.F
    public final long getDurationUs() {
            r2 = this;
            long r0 = r2.f75222c
            return r0
    }

    @Override // Z3.F
    public final Z3.F.a getSeekPoints(long r20) {
            r19 = this;
            r0 = r19
            boolean r1 = r0.isSeekable()
            int r2 = r0.f75221b
            long r3 = r0.f75220a
            if (r1 != 0) goto L1b
            Z3.F$a r0 = new Z3.F$a
            Z3.G r1 = new Z3.G
            long r5 = (long) r2
            long r3 = r3 + r5
            r5 = 0
            r1.<init>(r5, r3)
            r0.<init>(r1, r1)
            return r0
        L1b:
            r9 = 0
            long r11 = r0.f75222c
            r7 = r20
            long r5 = C3.d0.k(r7, r9, r11)
            double r7 = (double) r5
            r9 = 4636737291354636288(0x4059000000000000, double:100.0)
            double r7 = r7 * r9
            long r11 = r0.f75222c
            double r11 = (double) r11
            double r7 = r7 / r11
            r11 = 0
            int r1 = (r7 > r11 ? 1 : (r7 == r11 ? 0 : -1))
            if (r1 > 0) goto L36
            r20 = 4643211215818981376(0x4070000000000000, double:256.0)
            goto L5e
        L36:
            int r1 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r1 < 0) goto L3f
            r20 = 4643211215818981376(0x4070000000000000, double:256.0)
            r11 = 4643211215818981376(0x4070000000000000, double:256.0)
            goto L5e
        L3f:
            int r1 = (int) r7
            long[] r9 = r0.f75226g
            r9.getClass()
            r10 = r9[r1]
            double r10 = (double) r10
            r12 = 99
            if (r1 != r12) goto L51
            r20 = 4643211215818981376(0x4070000000000000, double:256.0)
            r12 = 4643211215818981376(0x4070000000000000, double:256.0)
            goto L58
        L51:
            int r12 = r1 + 1
            r20 = 4643211215818981376(0x4070000000000000, double:256.0)
            r13 = r9[r12]
            double r12 = (double) r13
        L58:
            double r14 = (double) r1
            double r7 = r7 - r14
            double r12 = r12 - r10
            double r12 = r12 * r7
            double r11 = r12 + r10
        L5e:
            double r11 = r11 / r20
            long r0 = r0.f75224e
            double r7 = (double) r0
            double r11 = r11 * r7
            long r13 = java.lang.Math.round(r11)
            long r7 = (long) r2
            r9 = 1
            long r17 = r0 - r9
            r15 = r7
            long r0 = C3.d0.k(r13, r15, r17)
            Z3.F$a r2 = new Z3.F$a
            Z3.G r7 = new Z3.G
            long r3 = r3 + r0
            r7.<init>(r5, r3)
            r2.<init>(r7, r7)
            return r2
    }

    @Override // p375s4.f
    public final long getTimeUs(long r13) {
            r12 = this;
            long r0 = r12.f75220a
            long r13 = r13 - r0
            boolean r0 = r12.isSeekable()
            if (r0 == 0) goto L51
            int r0 = r12.f75221b
            long r0 = (long) r0
            int r0 = (r13 > r0 ? 1 : (r13 == r0 ? 0 : -1))
            if (r0 > 0) goto L11
            goto L51
        L11:
            long[] r0 = r12.f75226g
            r0.getClass()
            double r13 = (double) r13
            r1 = 4643211215818981376(0x4070000000000000, double:256.0)
            double r13 = r13 * r1
            long r1 = r12.f75224e
            double r1 = (double) r1
            double r13 = r13 / r1
            long r1 = (long) r13
            r3 = 1
            int r1 = C3.d0.f(r0, r1, r3)
            long r2 = (long) r1
            long r4 = r12.f75222c
            long r2 = r2 * r4
            r6 = 100
            long r2 = r2 / r6
            r8 = r0[r1]
            int r12 = r1 + 1
            long r10 = (long) r12
            long r4 = r4 * r10
            long r4 = r4 / r6
            r6 = 99
            if (r1 != r6) goto L39
            r0 = 256(0x100, double:1.265E-321)
            goto L3b
        L39:
            r0 = r0[r12]
        L3b:
            int r12 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r12 != 0) goto L42
            r12 = 0
            goto L48
        L42:
            double r6 = (double) r8
            double r13 = r13 - r6
            long r0 = r0 - r8
            double r0 = (double) r0
            double r12 = r13 / r0
        L48:
            long r4 = r4 - r2
            double r0 = (double) r4
            double r12 = r12 * r0
            long r12 = java.lang.Math.round(r12)
            long r12 = r12 + r2
            return r12
        L51:
            r12 = 0
            return r12
    }

    @Override // Z3.F
    public final boolean isSeekable() {
            r0 = this;
            long[] r0 = r0.f75226g
            if (r0 == 0) goto L6
            r0 = 1
            return r0
        L6:
            r0 = 0
            return r0
    }
}
