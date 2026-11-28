package F;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class B<V> extends F.AbstractC1103k<V> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3478f;

    public /* synthetic */ B() {
            r1 = this;
            r0 = 6
            r1.<init>(r0)
            return
    }

    public B(int r2) {
            r1 = this;
            r1.<init>()
            if (r2 < 0) goto L7
            r0 = 1
            goto L8
        L7:
            r0 = 0
        L8:
            if (r0 == 0) goto L12
            int r2 = F.W.e(r2)
            r1.f(r2)
            return
        L12:
            java.lang.String r1 = "Capacity must be a positive value."
            E.a.l(r1)
            r1 = 0
            throw r1
    }

    public final void c() {
            r10 = this;
            r0 = 0
            r10.f3643e = r0
            long[] r1 = r10.f3639a
            long[] r2 = F.W.f3552a
            if (r1 == r2) goto L25
            r2 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            p242la.C5335f0.x(r1, r2)
            long[] r1 = r10.f3639a
            int r2 = r10.f3642d
            int r3 = r2 >> 3
            r2 = r2 & 7
            int r2 = r2 << 3
            r4 = r1[r3]
            r6 = 255(0xff, double:1.26E-321)
            long r6 = r6 << r2
            long r8 = ~r6
            long r4 = r4 & r8
            long r4 = r4 | r6
            r1[r3] = r4
        L25:
            java.lang.Object[] r1 = r10.f3641c
            r2 = 0
            int r3 = r10.f3642d
            p242la.C5335f0.v(r1, r2, r0, r3)
            int r0 = r10.f3642d
            int r0 = F.W.a(r0)
            int r1 = r10.f3643e
            int r0 = r0 - r1
            r10.f3478f = r0
            return
    }

    public final int d(int r37) {
            r36 = this;
            r0 = r36
            int r1 = java.lang.Integer.hashCode(r37)
            r2 = -862048943(0xffffffffcc9e2d51, float:-8.293031E7)
            int r1 = r1 * r2
            int r3 = r1 << 16
            r1 = r1 ^ r3
            int r3 = r1 >>> 7
            r1 = r1 & 127(0x7f, float:1.78E-43)
            int r4 = r0.f3642d
            r5 = r3 & r4
            r7 = 0
        L16:
            long[] r8 = r0.f3639a
            int r9 = r5 >> 3
            r10 = r5 & 7
            int r10 = r10 << 3
            r11 = r8[r9]
            long r11 = r11 >>> r10
            r13 = 1
            int r9 = r9 + r13
            r8 = r8[r9]
            int r14 = 64 - r10
            long r8 = r8 << r14
            long r14 = (long) r10
            long r14 = -r14
            r10 = 63
            long r14 = r14 >> r10
            long r8 = r8 & r14
            long r8 = r8 | r11
            long r10 = (long) r1
            r14 = 72340172838076673(0x101010101010101, double:7.748604185489348E-304)
            long r16 = r10 * r14
            r18 = r7
            r12 = 0
            long r6 = r8 ^ r16
            long r14 = r6 - r14
            long r6 = ~r6
            long r6 = r6 & r14
            r14 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r6 = r6 & r14
        L46:
            r16 = 0
            int r19 = (r6 > r16 ? 1 : (r6 == r16 ? 0 : -1))
            if (r19 == 0) goto L6e
            int r16 = java.lang.Long.numberOfTrailingZeros(r6)
            int r16 = r16 >> 3
            int r16 = r5 + r16
            r16 = r16 & r4
            r19 = r2
            int[] r2 = r0.f3640b
            r2 = r2[r16]
            r20 = r12
            r12 = r37
            if (r2 != r12) goto L63
            return r16
        L63:
            r16 = 1
            long r16 = r6 - r16
            long r6 = r6 & r16
            r2 = r19
            r12 = r20
            goto L46
        L6e:
            r19 = r2
            r20 = r12
            r12 = r37
            long r6 = ~r8
            r2 = 6
            long r6 = r6 << r2
            long r6 = r6 & r8
            long r6 = r6 & r14
            int r2 = (r6 > r16 ? 1 : (r6 == r16 ? 0 : -1))
            r6 = 8
            if (r2 == 0) goto L2a7
            int r1 = r0.e(r3)
            int r2 = r0.f3478f
            r16 = 255(0xff, double:1.26E-321)
            if (r2 != 0) goto L9d
            long[] r2 = r0.f3639a
            int r5 = r1 >> 3
            r21 = r2[r5]
            r2 = r1 & 7
            int r2 = r2 << 3
            long r21 = r21 >> r2
            long r21 = r21 & r16
            r23 = 254(0xfe, double:1.255E-321)
            int r2 = (r21 > r23 ? 1 : (r21 == r23 ? 0 : -1))
            if (r2 != 0) goto La5
        L9d:
            r22 = r13
            r37 = 7
            r26 = 128(0x80, double:6.3E-322)
            goto L271
        La5:
            int r1 = r0.f3642d
            if (r1 <= r6) goto L1f4
            int r2 = r0.f3643e
            r37 = 7
            long r4 = (long) r2
            r21 = 32
            long r4 = r4 * r21
            long r1 = (long) r1
            r21 = 25
            long r1 = r1 * r21
            int r1 = java.lang.Long.compareUnsigned(r4, r1)
            if (r1 > 0) goto L1ef
            long[] r1 = r0.f3639a
            int r2 = r0.f3642d
            int[] r4 = r0.f3640b
            java.lang.Object[] r5 = r0.f3641c
            int r9 = r2 + 7
            int r9 = r9 >> 3
            r12 = r20
        Lcb:
            if (r12 >= r9) goto Led
            r21 = r1[r12]
            r25 = r6
            r26 = 128(0x80, double:6.3E-322)
            long r6 = r21 & r14
            r8 = r13
            long r13 = ~r6
            long r6 = r6 >>> r37
            long r13 = r13 + r6
            r6 = -72340172838076674(0xfefefefefefefefe, double:-5.3140103725178076E303)
            long r6 = r6 & r13
            r1[r12] = r6
            int r12 = r12 + 1
            r13 = r8
            r6 = r25
            r14 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            goto Lcb
        Led:
            r25 = r6
            r8 = r13
            r26 = 128(0x80, double:6.3E-322)
            int r6 = p042bi.n.U(r1)
            int r7 = r6 + (-1)
            r12 = r1[r7]
            r14 = 72057594037927935(0xffffffffffffff, double:7.291122019556397E-304)
            long r12 = r12 & r14
            r21 = -72057594037927936(0xff00000000000000, double:-5.486124068793689E303)
            long r12 = r12 | r21
            r1[r7] = r12
            r12 = r1[r20]
            r1[r6] = r12
            r6 = r20
        L10c:
            if (r6 == r2) goto L1e0
            int r7 = r6 >> 3
            r12 = r1[r7]
            r9 = r6 & 7
            int r9 = r9 << 3
            long r12 = r12 >> r9
            long r12 = r12 & r16
            int r18 = (r12 > r26 ? 1 : (r12 == r26 ? 0 : -1))
            if (r18 != 0) goto L120
        L11d:
            int r6 = r6 + 1
            goto L10c
        L120:
            int r12 = (r12 > r23 ? 1 : (r12 == r23 ? 0 : -1))
            if (r12 == 0) goto L125
            goto L11d
        L125:
            r12 = r4[r6]
            int r12 = java.lang.Integer.hashCode(r12)
            int r12 = r12 * r19
            int r13 = r12 << 16
            r12 = r12 ^ r13
            int r13 = r12 >>> 7
            int r18 = r0.e(r13)
            r13 = r13 & r2
            int r21 = r18 - r13
            r21 = r21 & r2
            r22 = r8
            int r8 = r21 / 8
            int r13 = r6 - r13
            r13 = r13 & r2
            int r13 = r13 / 8
            r28 = -9223372036854775808
            if (r8 != r13) goto L16b
            r8 = r12 & 127(0x7f, float:1.78E-43)
            long r12 = (long) r8
            r30 = r1[r7]
            r32 = r14
            long r14 = r16 << r9
            long r14 = ~r14
            long r14 = r30 & r14
            long r8 = r12 << r9
            long r8 = r8 | r14
            r1[r7] = r8
            int r7 = r1.length
            int r7 = r7 + (-1)
            r8 = r1[r20]
            long r8 = r8 & r32
            long r8 = r8 | r28
            r1[r7] = r8
            int r6 = r6 + 1
            r8 = r22
        L168:
            r14 = r32
            goto L10c
        L16b:
            r32 = r14
            int r8 = r18 >> 3
            r13 = r1[r8]
            r15 = r18 & 7
            int r15 = r15 << 3
            long r30 = r13 >> r15
            long r30 = r30 & r16
            int r21 = (r30 > r26 ? 1 : (r30 == r26 ? 0 : -1))
            if (r21 != 0) goto L1a8
            r12 = r12 & 127(0x7f, float:1.78E-43)
            r21 = r4
            r30 = r5
            long r4 = (long) r12
            r34 = r4
            long r4 = r16 << r15
            long r4 = ~r4
            long r4 = r4 & r13
            long r12 = r34 << r15
            long r4 = r4 | r12
            r1[r8] = r4
            r4 = r1[r7]
            long r12 = r16 << r9
            long r12 = ~r12
            long r4 = r4 & r12
            long r8 = r26 << r9
            long r4 = r4 | r8
            r1[r7] = r4
            r4 = r21[r6]
            r21[r18] = r4
            r21[r6] = r20
            r4 = r30[r6]
            r30[r18] = r4
            r4 = 0
            r30[r6] = r4
            goto L1cc
        L1a8:
            r21 = r4
            r30 = r5
            r4 = r12 & 127(0x7f, float:1.78E-43)
            long r4 = (long) r4
            r34 = r4
            long r4 = r16 << r15
            long r4 = ~r4
            long r4 = r4 & r13
            long r12 = r34 << r15
            long r4 = r4 | r12
            r1[r8] = r4
            r4 = r21[r18]
            r5 = r21[r6]
            r21[r18] = r5
            r21[r6] = r4
            r4 = r30[r18]
            r5 = r30[r6]
            r30[r18] = r5
            r30[r6] = r4
            int r6 = r6 + (-1)
        L1cc:
            int r4 = r1.length
            int r4 = r4 + (-1)
            r7 = r1[r20]
            long r7 = r7 & r32
            long r7 = r7 | r28
            r1[r4] = r7
            int r6 = r6 + 1
            r4 = r21
            r8 = r22
            r5 = r30
            goto L168
        L1e0:
            r22 = r8
            int r1 = r0.f3642d
            int r1 = F.W.a(r1)
            int r2 = r0.f3643e
            int r1 = r1 - r2
            r0.f3478f = r1
            goto L26d
        L1ef:
            r22 = r13
            r26 = 128(0x80, double:6.3E-322)
            goto L1f7
        L1f4:
            r37 = 7
            goto L1ef
        L1f7:
            int r1 = r0.f3642d
            int r1 = F.W.c(r1)
            long[] r2 = r0.f3639a
            int[] r4 = r0.f3640b
            java.lang.Object[] r5 = r0.f3641c
            int r6 = r0.f3642d
            r0.f(r1)
            long[] r1 = r0.f3639a
            int[] r7 = r0.f3640b
            java.lang.Object[] r8 = r0.f3641c
            int r9 = r0.f3642d
            r12 = r20
        L212:
            if (r12 >= r6) goto L26d
            int r13 = r12 >> 3
            r13 = r2[r13]
            r15 = r12 & 7
            int r15 = r15 << 3
            long r13 = r13 >> r15
            long r13 = r13 & r16
            int r13 = (r13 > r26 ? 1 : (r13 == r26 ? 0 : -1))
            if (r13 >= 0) goto L262
            r13 = r4[r12]
            int r14 = java.lang.Integer.hashCode(r13)
            int r14 = r14 * r19
            int r15 = r14 << 16
            r14 = r14 ^ r15
            int r15 = r14 >>> 7
            int r15 = r0.e(r15)
            r14 = r14 & 127(0x7f, float:1.78E-43)
            r21 = r1
            r18 = r2
            long r1 = (long) r14
            int r14 = r15 >> 3
            r23 = r15 & 7
            int r23 = r23 << 3
            r24 = r21[r14]
            r28 = r1
            long r1 = r16 << r23
            long r1 = ~r1
            long r1 = r24 & r1
            long r23 = r28 << r23
            long r1 = r1 | r23
            r21[r14] = r1
            int r14 = r15 + (-7)
            r14 = r14 & r9
            r23 = r9 & 7
            int r14 = r14 + r23
            int r14 = r14 >> 3
            r21[r14] = r1
            r7[r15] = r13
            r1 = r5[r12]
            r8[r15] = r1
            goto L266
        L262:
            r21 = r1
            r18 = r2
        L266:
            int r12 = r12 + 1
            r2 = r18
            r1 = r21
            goto L212
        L26d:
            int r1 = r0.e(r3)
        L271:
            int r2 = r0.f3643e
            int r2 = r2 + 1
            r0.f3643e = r2
            int r2 = r0.f3478f
            long[] r3 = r0.f3639a
            int r4 = r1 >> 3
            r5 = r3[r4]
            r7 = r1 & 7
            int r7 = r7 << 3
            long r8 = r5 >> r7
            long r8 = r8 & r16
            int r8 = (r8 > r26 ? 1 : (r8 == r26 ? 0 : -1))
            if (r8 != 0) goto L28d
            r20 = r22
        L28d:
            int r2 = r2 - r20
            r0.f3478f = r2
            int r0 = r0.f3642d
            long r8 = r16 << r7
            long r8 = ~r8
            long r5 = r5 & r8
            long r7 = r10 << r7
            long r5 = r5 | r7
            r3[r4] = r5
            int r2 = r1 + (-7)
            r2 = r2 & r0
            r0 = r0 & 7
            int r2 = r2 + r0
            int r0 = r2 >> 3
            r3[r0] = r5
            return r1
        L2a7:
            r25 = r6
            int r7 = r18 + 8
            int r5 = r5 + r7
            r5 = r5 & r4
            r2 = r19
            goto L16
    }

    public final int e(int r10) {
            r9 = this;
            int r0 = r9.f3642d
            r10 = r10 & r0
            r1 = 0
        L4:
            long[] r2 = r9.f3639a
            int r3 = r10 >> 3
            r4 = r10 & 7
            int r4 = r4 << 3
            r5 = r2[r3]
            long r5 = r5 >>> r4
            int r3 = r3 + 1
            r2 = r2[r3]
            int r7 = 64 - r4
            long r2 = r2 << r7
            long r7 = (long) r4
            long r7 = -r7
            r4 = 63
            long r7 = r7 >> r4
            long r2 = r2 & r7
            long r2 = r2 | r5
            long r4 = ~r2
            r6 = 7
            long r4 = r4 << r6
            long r2 = r2 & r4
            r4 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r2 = r2 & r4
            r4 = 0
            int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r4 == 0) goto L37
            int r9 = java.lang.Long.numberOfTrailingZeros(r2)
            int r9 = r9 >> 3
            int r10 = r10 + r9
            r9 = r10 & r0
            return r9
        L37:
            int r1 = r1 + 8
            int r10 = r10 + r1
            r10 = r10 & r0
            goto L4
    }

    public final void f(int r10) {
            r9 = this;
            if (r10 <= 0) goto Lc
            int r10 = F.W.d(r10)
            r0 = 7
            int r10 = java.lang.Math.max(r0, r10)
            goto Ld
        Lc:
            r10 = 0
        Ld:
            r9.f3642d = r10
            if (r10 != 0) goto L14
            long[] r0 = F.W.f3552a
            goto L24
        L14:
            int r0 = r10 + 15
            r0 = r0 & (-8)
            int r0 = r0 >> 3
            long[] r0 = new long[r0]
            r1 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            p242la.C5335f0.x(r0, r1)
        L24:
            r9.f3639a = r0
            int r1 = r10 >> 3
            r2 = r10 & 7
            int r2 = r2 << 3
            r3 = r0[r1]
            r5 = 255(0xff, double:1.26E-321)
            long r5 = r5 << r2
            long r7 = ~r5
            long r2 = r3 & r7
            long r2 = r2 | r5
            r0[r1] = r2
            int r0 = r9.f3642d
            int r0 = F.W.a(r0)
            int r1 = r9.f3643e
            int r0 = r0 - r1
            r9.f3478f = r0
            int[] r0 = new int[r10]
            r9.f3640b = r0
            java.lang.Object[] r10 = new java.lang.Object[r10]
            r9.f3641c = r10
            return
    }

    public final V g(int r14) {
            r13 = this;
            int r0 = java.lang.Integer.hashCode(r14)
            r1 = -862048943(0xffffffffcc9e2d51, float:-8.293031E7)
            int r0 = r0 * r1
            int r1 = r0 << 16
            r0 = r0 ^ r1
            r1 = r0 & 127(0x7f, float:1.78E-43)
            int r2 = r13.f3642d
            int r0 = r0 >>> 7
            r0 = r0 & r2
            r3 = 0
        L13:
            long[] r4 = r13.f3639a
            int r5 = r0 >> 3
            r6 = r0 & 7
            int r6 = r6 << 3
            r7 = r4[r5]
            long r7 = r7 >>> r6
            int r5 = r5 + 1
            r4 = r4[r5]
            int r9 = 64 - r6
            long r4 = r4 << r9
            long r9 = (long) r6
            long r9 = -r9
            r6 = 63
            long r9 = r9 >> r6
            long r4 = r4 & r9
            long r4 = r4 | r7
            long r6 = (long) r1
            r8 = 72340172838076673(0x101010101010101, double:7.748604185489348E-304)
            long r6 = r6 * r8
            long r6 = r6 ^ r4
            long r8 = r6 - r8
            long r6 = ~r6
            long r6 = r6 & r8
            r8 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r6 = r6 & r8
        L3e:
            r10 = 0
            int r12 = (r6 > r10 ? 1 : (r6 == r10 ? 0 : -1))
            if (r12 == 0) goto L59
            int r10 = java.lang.Long.numberOfTrailingZeros(r6)
            int r10 = r10 >> 3
            int r10 = r10 + r0
            r10 = r10 & r2
            int[] r11 = r13.f3640b
            r11 = r11[r10]
            if (r11 != r14) goto L53
            goto L63
        L53:
            r10 = 1
            long r10 = r6 - r10
            long r6 = r6 & r10
            goto L3e
        L59:
            long r6 = ~r4
            r12 = 6
            long r6 = r6 << r12
            long r4 = r4 & r6
            long r4 = r4 & r8
            int r4 = (r4 > r10 ? 1 : (r4 == r10 ? 0 : -1))
            if (r4 == 0) goto L6c
            r10 = -1
        L63:
            if (r10 < 0) goto L6a
            java.lang.Object r13 = r13.h(r10)
            return r13
        L6a:
            r13 = 0
            return r13
        L6c:
            int r3 = r3 + 8
            int r0 = r0 + r3
            r0 = r0 & r2
            goto L13
    }

    public final V h(int r9) {
            r8 = this;
            int r0 = r8.f3643e
            int r0 = r0 + (-1)
            r8.f3643e = r0
            long[] r0 = r8.f3639a
            int r1 = r8.f3642d
            int r2 = r9 >> 3
            r3 = r9 & 7
            int r3 = r3 << 3
            r4 = r0[r2]
            r6 = 255(0xff, double:1.26E-321)
            long r6 = r6 << r3
            long r6 = ~r6
            long r4 = r4 & r6
            r6 = 254(0xfe, double:1.255E-321)
            long r6 = r6 << r3
            long r3 = r4 | r6
            r0[r2] = r3
            int r2 = r9 + (-7)
            r2 = r2 & r1
            r1 = r1 & 7
            int r2 = r2 + r1
            int r1 = r2 >> 3
            r0[r1] = r3
            java.lang.Object[] r8 = r8.f3641c
            r0 = r8[r9]
            r1 = 0
            r8[r9] = r1
            return r0
    }

    public final void i(int r3, V r4) {
            r2 = this;
            int r0 = r2.d(r3)
            int[] r1 = r2.f3640b
            r1[r0] = r3
            java.lang.Object[] r2 = r2.f3641c
            r2[r0] = r4
            return
    }
}
