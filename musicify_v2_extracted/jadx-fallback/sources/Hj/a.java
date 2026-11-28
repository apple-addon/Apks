package Hj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@p287ni.b
public final class a implements java.lang.Comparable<Hj.a> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f6549b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long f6550c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f6551d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f6552a;

    static {
            int r0 = Hj.b.f6553a
            r0 = 4611686018427387903(0x3fffffffffffffff, double:1.9999999999999998)
            long r0 = Gj.C1149a.i(r0)
            Hj.a.f6549b = r0
            r0 = -4611686018427387903(0xc000000000000001, double:-2.0000000000000004)
            long r0 = Gj.C1149a.i(r0)
            Hj.a.f6550c = r0
            return
    }

    public /* synthetic */ a(long r1) {
            r0 = this;
            r0.<init>()
            r0.f6552a = r1
            return
    }

    public static final long a(long r10, long r12) {
            r0 = 1000000(0xf4240, float:1.401298E-39)
            long r0 = (long) r0
            long r2 = r12 / r0
            long r4 = r10 + r2
            r10 = -4611686018426(0xfffffbce4217d286, double:NaN)
            int r10 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            if (r10 > 0) goto L23
            r10 = 4611686018427(0x431bde82d7b, double:2.278475631111E-311)
            int r10 = (r4 > r10 ? 1 : (r4 == r10 ? 0 : -1))
            if (r10 >= 0) goto L23
            long r2 = r2 * r0
            long r12 = r12 - r2
            long r4 = r4 * r0
            long r4 = r4 + r12
            long r10 = Gj.C1149a.k(r4)
            return r10
        L23:
            r6 = -4611686018427387903(0xc000000000000001, double:-2.0000000000000004)
            r8 = 4611686018427387903(0x3fffffffffffffff, double:1.9999999999999998)
            long r10 = p425ui.j.j(r4, r6, r8)
            long r10 = Gj.C1149a.i(r10)
            return r10
    }

    public static final void e(java.lang.StringBuilder r3, int r4, int r5, int r6, java.lang.String r7, boolean r8) {
            r3.append(r4)
            if (r5 == 0) goto L3d
            r4 = 46
            r3.append(r4)
            java.lang.String r4 = java.lang.String.valueOf(r5)
            r5 = 48
            java.lang.String r4 = Gj.A.T(r4, r6, r5)
            int r6 = r4.length()
            r0 = -1
            int r6 = r6 + r0
            if (r6 < 0) goto L2b
        L1c:
            int r1 = r6 + (-1)
            char r2 = r4.charAt(r6)
            if (r2 == r5) goto L26
            r0 = r6
            goto L2b
        L26:
            if (r1 >= 0) goto L29
            goto L2b
        L29:
            r6 = r1
            goto L1c
        L2b:
            int r5 = r0 + 1
            r6 = 0
            r1 = 3
            if (r8 != 0) goto L37
            if (r5 >= r1) goto L37
            r3.append(r4, r6, r5)
            goto L3d
        L37:
            int r0 = r0 + r1
            int r0 = r0 / r1
            int r0 = r0 * r1
            r3.append(r4, r6, r0)
        L3d:
            r3.append(r7)
            return
    }

    public static int g(long r5, long r7) {
            long r0 = r5 ^ r7
            r2 = 0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 < 0) goto L1c
            int r0 = (int) r0
            r0 = r0 & 1
            if (r0 != 0) goto Le
            goto L1c
        Le:
            int r0 = (int) r5
            r0 = r0 & 1
            int r7 = (int) r7
            r7 = r7 & 1
            int r0 = r0 - r7
            int r5 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r5 >= 0) goto L1b
            int r5 = -r0
            return r5
        L1b:
            return r0
        L1c:
            int r5 = kotlin.jvm.internal.l.i(r5, r7)
            return r5
    }

    public static final long n(long r2) {
            int r0 = (int) r2
            r1 = 1
            r0 = r0 & r1
            if (r0 != r1) goto Ld
            boolean r0 = r(r2)
            if (r0 != 0) goto Ld
            long r2 = r2 >> r1
            return r2
        Ld:
            Hj.c r0 = Hj.c.MILLISECONDS
            long r2 = t(r2, r0)
            return r2
    }

    public static final int o(long r2) {
            boolean r0 = r(r2)
            if (r0 == 0) goto L8
            r2 = 0
            return r2
        L8:
            Hj.c r0 = Hj.c.MINUTES
            long r2 = t(r2, r0)
            r0 = 60
            long r0 = (long) r0
            long r2 = r2 % r0
            int r2 = (int) r2
            return r2
    }

    public static final int p(long r3) {
            boolean r0 = r(r3)
            r1 = 0
            if (r0 == 0) goto L8
            return r1
        L8:
            int r0 = (int) r3
            r2 = 1
            r0 = r0 & r2
            if (r0 != r2) goto Le
            r1 = r2
        Le:
            if (r1 == 0) goto L1c
            long r3 = r3 >> r2
            r0 = 1000(0x3e8, float:1.401E-42)
            long r0 = (long) r0
            long r3 = r3 % r0
            r0 = 1000000(0xf4240, float:1.401298E-39)
            long r0 = (long) r0
            long r3 = r3 * r0
            int r3 = (int) r3
            return r3
        L1c:
            long r3 = r3 >> r2
            r0 = 1000000000(0x3b9aca00, float:0.0047237873)
            long r0 = (long) r0
            long r3 = r3 % r0
            int r3 = (int) r3
            return r3
    }

    public static final int q(long r2) {
            boolean r0 = r(r2)
            if (r0 == 0) goto L8
            r2 = 0
            return r2
        L8:
            Hj.c r0 = Hj.c.SECONDS
            long r2 = t(r2, r0)
            r0 = 60
            long r0 = (long) r0
            long r2 = r2 % r0
            int r2 = (int) r2
            return r2
    }

    public static final boolean r(long r2) {
            long r0 = Hj.a.f6549b
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 == 0) goto Lf
            long r0 = Hj.a.f6550c
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r2 != 0) goto Ld
            goto Lf
        Ld:
            r2 = 0
            return r2
        Lf:
            r2 = 1
            return r2
    }

    public static final long s(long r3, long r5) {
            boolean r0 = r(r3)
            if (r0 == 0) goto L1d
            boolean r0 = r(r5)
            if (r0 == 0) goto L1c
            long r5 = r5 ^ r3
            r0 = 0
            int r5 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r5 < 0) goto L14
            goto L1c
        L14:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "Summing infinite durations of different signs yields an undefined result."
            r3.<init>(r4)
            throw r3
        L1c:
            return r3
        L1d:
            boolean r0 = r(r5)
            if (r0 == 0) goto L24
            return r5
        L24:
            int r0 = (int) r3
            r1 = 1
            r0 = r0 & r1
            int r2 = (int) r5
            r2 = r2 & r1
            if (r0 != r2) goto L56
            long r3 = r3 >> r1
            long r5 = r5 >> r1
            long r3 = r3 + r5
            if (r0 != 0) goto L51
            r5 = -4611686018426999999(0xc00000000005eb41, double:-2.0000000001722644)
            int r5 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r5 > 0) goto L47
            r5 = 4611686018427000000(0x3ffffffffffa14c0, double:1.999999999913868)
            int r5 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r5 >= 0) goto L47
            long r3 = Gj.C1149a.k(r3)
            return r3
        L47:
            r5 = 1000000(0xf4240, float:1.401298E-39)
            long r5 = (long) r5
            long r3 = r3 / r5
            long r3 = Gj.C1149a.i(r3)
            return r3
        L51:
            long r3 = Gj.C1149a.j(r3)
            return r3
        L56:
            if (r0 != r1) goto L5f
            long r3 = r3 >> r1
            long r5 = r5 >> r1
            long r3 = a(r3, r5)
            return r3
        L5f:
            long r5 = r5 >> r1
            long r3 = r3 >> r1
            long r3 = a(r5, r3)
            return r3
    }

    public static final long t(long r3, Hj.c r5) {
            java.lang.String r0 = "unit"
            kotlin.jvm.internal.l.g(r5, r0)
            long r0 = Hj.a.f6549b
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 != 0) goto L11
            r3 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            return r3
        L11:
            long r0 = Hj.a.f6550c
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 != 0) goto L1a
            r3 = -9223372036854775808
            return r3
        L1a:
            r0 = 1
            long r1 = r3 >> r0
            int r3 = (int) r3
            r3 = r3 & r0
            if (r3 != 0) goto L24
            Hj.c r3 = Hj.c.NANOSECONDS
            goto L26
        L24:
            Hj.c r3 = Hj.c.MILLISECONDS
        L26:
            long r3 = Gj.f.g(r1, r3, r5)
            return r3
    }

    public static java.lang.String u(long r13) {
            r0 = 0
            int r2 = (r13 > r0 ? 1 : (r13 == r0 ? 0 : -1))
            if (r2 != 0) goto L9
            java.lang.String r13 = "0s"
            return r13
        L9:
            long r3 = Hj.a.f6549b
            int r3 = (r13 > r3 ? 1 : (r13 == r3 ? 0 : -1))
            if (r3 != 0) goto L12
            java.lang.String r13 = "Infinity"
            return r13
        L12:
            long r3 = Hj.a.f6550c
            int r3 = (r13 > r3 ? 1 : (r13 == r3 ? 0 : -1))
            if (r3 != 0) goto L1b
            java.lang.String r13 = "-Infinity"
            return r13
        L1b:
            r3 = 0
            r4 = 1
            if (r2 >= 0) goto L21
            r5 = r4
            goto L22
        L21:
            r5 = r3
        L22:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            if (r5 == 0) goto L2e
            r7 = 45
            r6.append(r7)
        L2e:
            if (r2 >= 0) goto L34
            long r13 = v(r13)
        L34:
            Hj.c r2 = Hj.c.DAYS
            long r7 = t(r13, r2)
            boolean r2 = r(r13)
            if (r2 == 0) goto L42
            r2 = r3
            goto L4d
        L42:
            Hj.c r2 = Hj.c.HOURS
            long r9 = t(r13, r2)
            r2 = 24
            long r11 = (long) r2
            long r9 = r9 % r11
            int r2 = (int) r9
        L4d:
            int r9 = o(r13)
            r10 = r7
            int r7 = q(r13)
            int r8 = p(r13)
            int r13 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r13 == 0) goto L60
            r13 = r4
            goto L61
        L60:
            r13 = r3
        L61:
            if (r2 == 0) goto L65
            r14 = r4
            goto L66
        L65:
            r14 = r3
        L66:
            if (r9 == 0) goto L6a
            r0 = r4
            goto L6b
        L6a:
            r0 = r3
        L6b:
            if (r7 != 0) goto L72
            if (r8 == 0) goto L70
            goto L72
        L70:
            r1 = r3
            goto L73
        L72:
            r1 = r4
        L73:
            if (r13 == 0) goto L7e
            r6.append(r10)
            r3 = 100
            r6.append(r3)
            r3 = r4
        L7e:
            r10 = 32
            if (r14 != 0) goto L88
            if (r13 == 0) goto L98
            if (r0 != 0) goto L88
            if (r1 == 0) goto L98
        L88:
            int r11 = r3 + 1
            if (r3 <= 0) goto L8f
            r6.append(r10)
        L8f:
            r6.append(r2)
            r2 = 104(0x68, float:1.46E-43)
            r6.append(r2)
            r3 = r11
        L98:
            if (r0 != 0) goto La0
            if (r1 == 0) goto Lb0
            if (r14 != 0) goto La0
            if (r13 == 0) goto Lb0
        La0:
            int r2 = r3 + 1
            if (r3 <= 0) goto La7
            r6.append(r10)
        La7:
            r6.append(r9)
            r3 = 109(0x6d, float:1.53E-43)
            r6.append(r3)
            r3 = r2
        Lb0:
            if (r1 == 0) goto Lf3
            int r1 = r3 + 1
            if (r3 <= 0) goto Lb9
            r6.append(r10)
        Lb9:
            if (r7 != 0) goto Lea
            if (r13 != 0) goto Lea
            if (r14 != 0) goto Lea
            if (r0 == 0) goto Lc2
            goto Lea
        Lc2:
            r13 = 1000000(0xf4240, float:1.401298E-39)
            if (r8 < r13) goto Ld2
            int r7 = r8 / r13
            int r8 = r8 % r13
            r11 = 0
            r9 = 6
            java.lang.String r10 = "ms"
            e(r6, r7, r8, r9, r10, r11)
            goto Lf2
        Ld2:
            r13 = 1000(0x3e8, float:1.401E-42)
            if (r8 < r13) goto Le1
            int r7 = r8 / 1000
            int r8 = r8 % r13
            r11 = 0
            r9 = 3
            java.lang.String r10 = "us"
            e(r6, r7, r8, r9, r10, r11)
            goto Lf2
        Le1:
            r6.append(r8)
            java.lang.String r13 = "ns"
            r6.append(r13)
            goto Lf2
        Lea:
            r11 = 0
            r9 = 9
            java.lang.String r10 = "s"
            e(r6, r7, r8, r9, r10, r11)
        Lf2:
            r3 = r1
        Lf3:
            if (r5 == 0) goto L102
            if (r3 <= r4) goto L102
            r13 = 40
            java.lang.StringBuilder r13 = r6.insert(r4, r13)
            r14 = 41
            r13.append(r14)
        L102:
            java.lang.String r13 = r6.toString()
            return r13
    }

    public static final long v(long r3) {
            r0 = 1
            long r1 = r3 >> r0
            long r1 = -r1
            int r3 = (int) r3
            r3 = r3 & r0
            long r0 = r1 << r0
            long r3 = (long) r3
            long r0 = r0 + r3
            int r3 = Hj.b.f6553a
            return r0
    }

    @Override // java.lang.Comparable
    public final int compareTo(Hj.a r3) {
            r2 = this;
            Hj.a r3 = (Hj.a) r3
            long r0 = r3.f6552a
            long r2 = r2.f6552a
            int r2 = g(r2, r0)
            return r2
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof Hj.a
            if (r0 != 0) goto L5
            goto Lf
        L5:
            Hj.a r3 = (Hj.a) r3
            long r0 = r3.f6552a
            long r2 = r2.f6552a
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r2 == 0) goto L11
        Lf:
            r2 = 0
            return r2
        L11:
            r2 = 1
            return r2
    }

    public final int hashCode() {
            r2 = this;
            long r0 = r2.f6552a
            int r2 = java.lang.Long.hashCode(r0)
            return r2
    }

    public final java.lang.String toString() {
            r2 = this;
            long r0 = r2.f6552a
            java.lang.String r2 = u(r0)
            return r2
    }
}
