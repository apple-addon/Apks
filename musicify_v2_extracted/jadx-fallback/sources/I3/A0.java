package I3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class A0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final I3.A0 f6965c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final I3.A0 f6966d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f6967a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f6968b;

    static {
            I3.A0 r0 = new I3.A0
            r1 = 0
            r0.<init>(r1, r1)
            I3.A0 r3 = new I3.A0
            r4 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r3.<init>(r4, r4)
            I3.A0 r3 = new I3.A0
            r3.<init>(r4, r1)
            I3.A0.f6965c = r3
            I3.A0 r3 = new I3.A0
            r3.<init>(r1, r4)
            I3.A0.f6966d = r0
            return
    }

    public A0(long r6, long r8) {
            r5 = this;
            r5.<init>()
            r0 = 0
            int r2 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            r3 = 0
            r4 = 1
            if (r2 < 0) goto Ld
            r2 = r4
            goto Le
        Ld:
            r2 = r3
        Le:
            F3.m.n(r2)
            int r0 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r0 < 0) goto L16
            r3 = r4
        L16:
            F3.m.n(r3)
            r5.f6967a = r6
            r5.f6968b = r8
            return
    }

    public final long a(long r17, long r19, long r21) {
            r16 = this;
            r0 = r16
            r1 = r17
            long r3 = r0.f6967a
            r5 = 0
            int r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            long r8 = r0.f6968b
            if (r7 != 0) goto L13
            int r0 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
            if (r0 != 0) goto L13
            return r1
        L13:
            int r0 = C3.d0.f1720a
            long r10 = r1 - r3
            long r3 = r3 ^ r1
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            r3 = 1
            r4 = 0
            if (r0 < 0) goto L20
            r0 = r3
            goto L21
        L20:
            r0 = r4
        L21:
            long r12 = r1 ^ r10
            int r5 = (r12 > r5 ? 1 : (r12 == r5 ? 0 : -1))
            if (r5 < 0) goto L29
            r5 = r3
            goto L2a
        L29:
            r5 = r4
        L2a:
            r0 = r0 | r5
            r5 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            if (r0 == 0) goto L34
            r12 = r10
            goto L3c
        L34:
            r0 = 63
            long r12 = r10 >>> r0
            r14 = 1
            long r12 = r12 ^ r14
            long r12 = r12 + r5
        L3c:
            r14 = -9223372036854775808
            int r0 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r0 != 0) goto L46
            int r0 = (r10 > r14 ? 1 : (r10 == r14 ? 0 : -1))
            if (r0 != 0) goto L4e
        L46:
            int r0 = (r12 > r5 ? 1 : (r12 == r5 ? 0 : -1))
            if (r0 != 0) goto L4f
            int r0 = (r10 > r5 ? 1 : (r10 == r5 ? 0 : -1))
            if (r0 == 0) goto L4f
        L4e:
            r12 = r14
        L4f:
            long r5 = C3.d0.a(r1, r8)
            int r0 = (r12 > r19 ? 1 : (r12 == r19 ? 0 : -1))
            if (r0 > 0) goto L5d
            int r0 = (r19 > r5 ? 1 : (r19 == r5 ? 0 : -1))
            if (r0 > 0) goto L5d
            r0 = r3
            goto L5e
        L5d:
            r0 = r4
        L5e:
            int r7 = (r12 > r21 ? 1 : (r12 == r21 ? 0 : -1))
            if (r7 > 0) goto L67
            int r5 = (r21 > r5 ? 1 : (r21 == r5 ? 0 : -1))
            if (r5 > 0) goto L67
            goto L68
        L67:
            r3 = r4
        L68:
            if (r0 == 0) goto L7d
            if (r3 == 0) goto L7d
            long r3 = r19 - r1
            long r3 = java.lang.Math.abs(r3)
            long r0 = r21 - r1
            long r0 = java.lang.Math.abs(r0)
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 > 0) goto L82
            goto L7f
        L7d:
            if (r0 == 0) goto L80
        L7f:
            return r19
        L80:
            if (r3 == 0) goto L83
        L82:
            return r21
        L83:
            return r12
    }

    public final boolean equals(java.lang.Object r7) {
            r6 = this;
            r0 = 1
            if (r6 != r7) goto L4
            return r0
        L4:
            r1 = 0
            if (r7 == 0) goto L23
            java.lang.Class r2 = r7.getClass()
            java.lang.Class<I3.A0> r3 = I3.A0.class
            if (r3 == r2) goto L10
            goto L23
        L10:
            I3.A0 r7 = (I3.A0) r7
            long r2 = r6.f6967a
            long r4 = r7.f6967a
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 != 0) goto L23
            long r2 = r6.f6968b
            long r6 = r7.f6968b
            int r6 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r6 != 0) goto L23
            return r0
        L23:
            return r1
    }

    public final int hashCode() {
            r3 = this;
            long r0 = r3.f6967a
            int r0 = (int) r0
            int r0 = r0 * 31
            long r1 = r3.f6968b
            int r3 = (int) r1
            int r0 = r0 + r3
            return r0
    }
}
