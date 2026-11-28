package I3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final R3.InterfaceC1871v.b f7045a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f7046b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f7047c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f7048d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f7049e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f7050f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f7051g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f7052h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f7053i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f7054j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f7055k;

    public e0(R3.InterfaceC1871v.b r8, long r9, long r11, long r13, long r15, long r17, boolean r19, boolean r20, boolean r21, boolean r22, boolean r23) {
            r7 = this;
            r0 = r20
            r1 = r21
            r2 = r22
            r3 = r23
            r7.<init>()
            r4 = 1
            r5 = 0
            if (r3 == 0) goto L14
            if (r1 == 0) goto L12
            goto L14
        L12:
            r6 = r5
            goto L15
        L14:
            r6 = r4
        L15:
            F3.m.n(r6)
            if (r2 == 0) goto L1f
            if (r1 == 0) goto L1d
            goto L1f
        L1d:
            r6 = r5
            goto L20
        L1f:
            r6 = r4
        L20:
            F3.m.n(r6)
            if (r0 == 0) goto L2d
            if (r1 != 0) goto L2c
            if (r2 != 0) goto L2c
            if (r3 != 0) goto L2c
            goto L2d
        L2c:
            r4 = r5
        L2d:
            F3.m.n(r4)
            r7.f7045a = r8
            r7.f7046b = r9
            r7.f7047c = r11
            r7.f7048d = r13
            r8 = r15
            r7.f7049e = r8
            r8 = r17
            r7.f7050f = r8
            r8 = r19
            r7.f7051g = r8
            r7.f7052h = r0
            r7.f7053i = r1
            r7.f7054j = r2
            r7.f7055k = r3
            return
    }

    public final I3.e0 a(long r20) {
            r19 = this;
            r0 = r19
            long r1 = r0.f7048d
            int r1 = (r20 > r1 ? 1 : (r20 == r1 ? 0 : -1))
            if (r1 != 0) goto L9
            return r0
        L9:
            I3.e0 r2 = new I3.e0
            boolean r1 = r0.f7054j
            boolean r3 = r0.f7055k
            r18 = r3
            R3.v$b r3 = r0.f7045a
            long r4 = r0.f7046b
            long r6 = r0.f7047c
            long r10 = r0.f7049e
            long r12 = r0.f7050f
            boolean r14 = r0.f7051g
            boolean r15 = r0.f7052h
            boolean r0 = r0.f7053i
            r8 = r20
            r16 = r0
            r17 = r1
            r2.<init>(r3, r4, r6, r8, r10, r12, r14, r15, r16, r17, r18)
            return r2
    }

    public final I3.e0 b(long r20, long r22) {
            r19 = this;
            r0 = r19
            long r1 = r0.f7046b
            int r1 = (r20 > r1 ? 1 : (r20 == r1 ? 0 : -1))
            if (r1 != 0) goto Lf
            long r1 = r0.f7047c
            int r1 = (r22 > r1 ? 1 : (r22 == r1 ? 0 : -1))
            if (r1 != 0) goto Lf
            return r0
        Lf:
            I3.e0 r2 = new I3.e0
            boolean r1 = r0.f7054j
            boolean r3 = r0.f7055k
            r18 = r3
            R3.v$b r3 = r0.f7045a
            long r8 = r0.f7048d
            long r10 = r0.f7049e
            long r12 = r0.f7050f
            boolean r14 = r0.f7051g
            boolean r15 = r0.f7052h
            boolean r0 = r0.f7053i
            r4 = r20
            r6 = r22
            r16 = r0
            r17 = r1
            r2.<init>(r3, r4, r6, r8, r10, r12, r14, r15, r16, r17, r18)
            return r2
    }

    public final boolean equals(java.lang.Object r7) {
            r6 = this;
            r0 = 1
            if (r6 != r7) goto L4
            return r0
        L4:
            r1 = 0
            if (r7 == 0) goto L5b
            java.lang.Class r2 = r7.getClass()
            java.lang.Class<I3.e0> r3 = I3.e0.class
            if (r3 == r2) goto L10
            goto L5b
        L10:
            I3.e0 r7 = (I3.e0) r7
            long r2 = r6.f7046b
            long r4 = r7.f7046b
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 != 0) goto L5b
            long r2 = r6.f7048d
            long r4 = r7.f7048d
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 != 0) goto L5b
            long r2 = r6.f7049e
            long r4 = r7.f7049e
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 != 0) goto L5b
            long r2 = r6.f7050f
            long r4 = r7.f7050f
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 != 0) goto L5b
            boolean r2 = r6.f7051g
            boolean r3 = r7.f7051g
            if (r2 != r3) goto L5b
            boolean r2 = r6.f7052h
            boolean r3 = r7.f7052h
            if (r2 != r3) goto L5b
            boolean r2 = r6.f7053i
            boolean r3 = r7.f7053i
            if (r2 != r3) goto L5b
            boolean r2 = r6.f7054j
            boolean r3 = r7.f7054j
            if (r2 != r3) goto L5b
            boolean r2 = r6.f7055k
            boolean r3 = r7.f7055k
            if (r2 != r3) goto L5b
            R3.v$b r6 = r6.f7045a
            R3.v$b r7 = r7.f7045a
            boolean r6 = java.util.Objects.equals(r6, r7)
            if (r6 == 0) goto L5b
            return r0
        L5b:
            return r1
    }

    public final int hashCode() {
            r3 = this;
            R3.v$b r0 = r3.f7045a
            int r0 = r0.hashCode()
            int r0 = r0 + 527
            int r0 = r0 * 31
            long r1 = r3.f7046b
            int r1 = (int) r1
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.f7048d
            int r1 = (int) r1
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.f7049e
            int r1 = (int) r1
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.f7050f
            int r1 = (int) r1
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r3.f7051g
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r3.f7052h
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r3.f7053i
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r3.f7054j
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r3 = r3.f7055k
            int r0 = r0 + r3
            return r0
    }
}
