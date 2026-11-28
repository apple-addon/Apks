package Uf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i0<K> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient java.lang.Object[] f22793a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient int[] f22794b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public transient int f22795c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public transient int f22796d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public transient int[] f22797e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public transient long[] f22798f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public transient float f22799g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public transient int f22800h;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends Uf.g0.a<K> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final K f22801a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f22802b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Uf.i0 f22803c;

        public a(Uf.i0 r1, int r2) {
                r0 = this;
                r0.<init>()
                r0.f22803c = r1
                java.lang.Object[] r1 = r1.f22793a
                r1 = r1[r2]
                r0.f22801a = r1
                r0.f22802b = r2
                return
        }

        @Override // Uf.f0.a
        public final K a() {
                r0 = this;
                K r0 = r0.f22801a
                return r0
        }

        @Override // Uf.f0.a
        public final int getCount() {
                r5 = this;
                int r0 = r5.f22802b
                Uf.i0 r1 = r5.f22803c
                r2 = -1
                K r3 = r5.f22801a
                if (r0 == r2) goto L17
                int r4 = r1.f22795c
                if (r0 >= r4) goto L17
                java.lang.Object[] r4 = r1.f22793a
                r0 = r4[r0]
                boolean r0 = p242la.C5335f0.r(r3, r0)
                if (r0 != 0) goto L1d
            L17:
                int r0 = r1.d(r3)
                r5.f22802b = r0
            L1d:
                int r5 = r5.f22802b
                if (r5 != r2) goto L23
                r5 = 0
                return r5
            L23:
                int[] r0 = r1.f22794b
                r5 = r0[r5]
                return r5
        }
    }

    public final void a(int r2) {
            r1 = this;
            long[] r0 = r1.f22798f
            int r0 = r0.length
            if (r2 <= r0) goto L8
            r1.h(r2)
        L8:
            int r0 = r1.f22800h
            if (r2 < r0) goto L1c
            int r2 = r2 + (-1)
            int r2 = java.lang.Integer.highestOneBit(r2)
            int r2 = r2 << 1
            r0 = 2
            int r2 = java.lang.Math.max(r0, r2)
            r1.i(r2)
        L1c:
            return
    }

    public final int b(java.lang.Object r2) {
            r1 = this;
            int r2 = r1.d(r2)
            r0 = -1
            if (r2 != r0) goto L9
            r1 = 0
            return r1
        L9:
            int[] r1 = r1.f22794b
            r1 = r1[r2]
            return r1
    }

    public final int c(int r2) {
            r1 = this;
            int r0 = r1.f22795c
            F3.m.s(r2, r0)
            int[] r1 = r1.f22794b
            r1 = r1[r2]
            return r1
    }

    public final int d(java.lang.Object r7) {
            r6 = this;
            int r0 = Bd.c.o(r7)
            int[] r1 = r6.f22797e
            int r2 = r1.length
            int r2 = r2 + (-1)
            r2 = r2 & r0
            r1 = r1[r2]
        Lc:
            r2 = -1
            if (r1 == r2) goto L27
            long[] r2 = r6.f22798f
            r2 = r2[r1]
            r4 = 32
            long r4 = r2 >>> r4
            int r4 = (int) r4
            if (r4 != r0) goto L25
            java.lang.Object[] r4 = r6.f22793a
            r4 = r4[r1]
            boolean r4 = p242la.C5335f0.r(r7, r4)
            if (r4 == 0) goto L25
            return r1
        L25:
            int r1 = (int) r2
            goto Lc
        L27:
            return r2
    }

    public final void e(int r9) {
            r8 = this;
            r0 = 1
            if (r9 < 0) goto L5
            r1 = r0
            goto L6
        L5:
            r1 = 0
        L6:
            java.lang.String r2 = "Initial capacity must be non-negative"
            F3.m.m(r2, r1)
            r1 = 1065353216(0x3f800000, float:1.0)
            double r2 = (double) r1
            r4 = 2
            int r4 = java.lang.Math.max(r9, r4)
            int r5 = java.lang.Integer.highestOneBit(r4)
            double r6 = (double) r5
            double r2 = r2 * r6
            int r2 = (int) r2
            if (r4 <= r2) goto L23
            int r5 = r5 << 1
            if (r5 <= 0) goto L21
            goto L23
        L21:
            r5 = 1073741824(0x40000000, float:2.0)
        L23:
            int[] r2 = new int[r5]
            r3 = -1
            java.util.Arrays.fill(r2, r3)
            r8.f22797e = r2
            r8.f22799g = r1
            java.lang.Object[] r2 = new java.lang.Object[r9]
            r8.f22793a = r2
            int[] r2 = new int[r9]
            r8.f22794b = r2
            long[] r9 = new long[r9]
            r2 = -1
            java.util.Arrays.fill(r9, r2)
            r8.f22798f = r9
            float r9 = (float) r5
            float r9 = r9 * r1
            int r9 = (int) r9
            int r9 = java.lang.Math.max(r0, r9)
            r8.f22800h = r9
            return
    }

    public final void f(int r19, java.lang.Object r20) {
            r18 = this;
            r0 = r18
            r1 = r19
            r2 = r20
            if (r1 <= 0) goto L9b
            long[] r3 = r0.f22798f
            java.lang.Object[] r4 = r0.f22793a
            int[] r5 = r0.f22794b
            int r6 = Bd.c.o(r2)
            int[] r7 = r0.f22797e
            int r8 = r7.length
            r9 = 1
            int r8 = r8 - r9
            r8 = r8 & r6
            int r10 = r0.f22795c
            r11 = r7[r8]
            r14 = 32
            r15 = -1
            if (r11 != r15) goto L29
            r7[r8] = r10
            r16 = 4294967295(0xffffffff, double:2.1219957905E-314)
            goto L51
        L29:
            r7 = r3[r11]
            r16 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r12 = r7 >>> r14
            int r12 = (int) r12
            if (r12 != r6) goto L42
            r12 = r4[r11]
            boolean r12 = p242la.C5335f0.r(r2, r12)
            if (r12 == 0) goto L42
            r0 = r5[r11]
            r5[r11] = r1
            return
        L42:
            int r12 = (int) r7
            if (r12 != r15) goto L99
            r4 = -4294967296(0xffffffff00000000, double:NaN)
            long r4 = r4 & r7
            long r7 = (long) r10
            long r7 = r7 & r16
            long r4 = r4 | r7
            r3[r11] = r4
        L51:
            r3 = 2147483647(0x7fffffff, float:NaN)
            if (r10 == r3) goto L91
            int r4 = r10 + 1
            long[] r5 = r0.f22798f
            int r5 = r5.length
            if (r4 <= r5) goto L6d
            int r7 = r5 >>> 1
            int r7 = java.lang.Math.max(r9, r7)
            int r7 = r7 + r5
            if (r7 >= 0) goto L67
            goto L68
        L67:
            r3 = r7
        L68:
            if (r3 == r5) goto L6d
            r0.h(r3)
        L6d:
            long[] r3 = r0.f22798f
            long r5 = (long) r6
            long r5 = r5 << r14
            long r5 = r5 | r16
            r3[r10] = r5
            java.lang.Object[] r3 = r0.f22793a
            r3[r10] = r2
            int[] r2 = r0.f22794b
            r2[r10] = r1
            r0.f22795c = r4
            int r1 = r0.f22800h
            if (r10 < r1) goto L8b
            int[] r1 = r0.f22797e
            int r1 = r1.length
            int r1 = r1 * 2
            r0.i(r1)
        L8b:
            int r1 = r0.f22796d
            int r1 = r1 + r9
            r0.f22796d = r1
            return
        L91:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Cannot contain more than Integer.MAX_VALUE elements!"
            r0.<init>(r1)
            throw r0
        L99:
            r11 = r12
            goto L29
        L9b:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r2 = 43
            java.lang.String r3 = "count must be positive but was: "
            java.lang.String r1 = J3.C1358q.b(r2, r1, r3)
            r0.<init>(r1)
            throw r0
    }

    public final int g(int r15) {
            r14 = this;
            java.lang.Object[] r0 = r14.f22793a
            r0 = r0[r15]
            long[] r1 = r14.f22798f
            r1 = r1[r15]
            r3 = 32
            long r1 = r1 >>> r3
            int r1 = (int) r1
            int[] r2 = r14.f22797e
            int r4 = r2.length
            int r4 = r4 + (-1)
            r4 = r4 & r1
            r2 = r2[r4]
            r5 = 0
            r6 = -1
            if (r2 != r6) goto L1a
            goto Lb6
        L1a:
            r7 = r6
        L1b:
            long[] r8 = r14.f22798f
            r8 = r8[r2]
            long r8 = r8 >>> r3
            int r8 = (int) r8
            if (r8 != r1) goto Lae
            java.lang.Object[] r8 = r14.f22793a
            r8 = r8[r2]
            boolean r8 = p242la.C5335f0.r(r0, r8)
            if (r8 == 0) goto Lae
            int[] r0 = r14.f22794b
            r1 = r0[r2]
            r8 = 4294967295(0xffffffff, double:2.1219957905E-314)
            r10 = -4294967296(0xffffffff00000000, double:NaN)
            if (r7 != r6) goto L48
            int[] r6 = r14.f22797e
            long[] r7 = r14.f22798f
            r12 = r7[r2]
            int r7 = (int) r12
            r6[r4] = r7
            r15 = r3
            goto L57
        L48:
            long[] r4 = r14.f22798f
            r12 = r4[r7]
            r15 = r3
            r6 = r4
            r3 = r6[r2]
            int r3 = (int) r3
            long r12 = r12 & r10
            long r3 = (long) r3
            long r3 = r3 & r8
            long r3 = r3 | r12
            r6[r7] = r3
        L57:
            int r3 = r14.f22795c
            int r3 = r3 + (-1)
            r6 = -1
            r4 = 0
            if (r2 >= r3) goto L97
            java.lang.Object[] r12 = r14.f22793a
            r13 = r12[r3]
            r12[r2] = r13
            r13 = r0[r3]
            r0[r2] = r13
            r12[r3] = r4
            r0[r3] = r5
            long[] r0 = r14.f22798f
            r4 = r0[r3]
            r0[r2] = r4
            r0[r3] = r6
            long r4 = r4 >>> r15
            int r0 = (int) r4
            int[] r4 = r14.f22797e
            int r5 = r4.length
            int r5 = r5 + (-1)
            r0 = r0 & r5
            r5 = r4[r0]
            if (r5 != r3) goto L85
            r4[r0] = r2
            goto La1
        L85:
            long[] r0 = r14.f22798f
            r6 = r0[r5]
            int r4 = (int) r6
            if (r4 != r3) goto L95
            long r3 = r6 & r10
            long r6 = (long) r2
            long r6 = r6 & r8
            long r2 = r3 | r6
            r0[r5] = r2
            goto La1
        L95:
            r5 = r4
            goto L85
        L97:
            java.lang.Object[] r3 = r14.f22793a
            r3[r2] = r4
            r0[r2] = r5
            long[] r0 = r14.f22798f
            r0[r2] = r6
        La1:
            int r0 = r14.f22795c
            int r0 = r0 + (-1)
            r14.f22795c = r0
            int r0 = r14.f22796d
            int r0 = r0 + 1
            r14.f22796d = r0
            return r1
        Lae:
            r15 = r3
            long[] r3 = r14.f22798f
            r7 = r3[r2]
            int r3 = (int) r7
            if (r3 != r6) goto Lb7
        Lb6:
            return r5
        Lb7:
            r7 = r2
            r2 = r3
            r3 = r15
            goto L1b
    }

    public final void h(int r5) {
            r4 = this;
            java.lang.Object[] r0 = r4.f22793a
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r5)
            r4.f22793a = r0
            int[] r0 = r4.f22794b
            int[] r0 = java.util.Arrays.copyOf(r0, r5)
            r4.f22794b = r0
            long[] r0 = r4.f22798f
            int r1 = r0.length
            long[] r0 = java.util.Arrays.copyOf(r0, r5)
            if (r5 <= r1) goto L1e
            r2 = -1
            java.util.Arrays.fill(r0, r1, r5, r2)
        L1e:
            r4.f22798f = r0
            return
    }

    public final void i(int r11) {
            r10 = this;
            int[] r0 = r10.f22797e
            int r0 = r0.length
            r1 = 1073741824(0x40000000, float:2.0)
            if (r0 < r1) goto Ld
            r11 = 2147483647(0x7fffffff, float:NaN)
            r10.f22800h = r11
            return
        Ld:
            float r0 = (float) r11
            float r1 = r10.f22799g
            float r0 = r0 * r1
            int r0 = (int) r0
            int r0 = r0 + 1
            int[] r1 = new int[r11]
            r2 = -1
            java.util.Arrays.fill(r1, r2)
            long[] r2 = r10.f22798f
            int r11 = r11 + (-1)
            r3 = 0
        L1f:
            int r4 = r10.f22795c
            if (r3 >= r4) goto L3e
            r4 = r2[r3]
            r6 = 32
            long r4 = r4 >>> r6
            int r4 = (int) r4
            r5 = r4 & r11
            r7 = r1[r5]
            r1[r5] = r3
            long r4 = (long) r4
            long r4 = r4 << r6
            r8 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r6 = (long) r7
            long r6 = r6 & r8
            long r4 = r4 | r6
            r2[r3] = r4
            int r3 = r3 + 1
            goto L1f
        L3e:
            r10.f22800h = r0
            r10.f22797e = r1
            return
    }
}
