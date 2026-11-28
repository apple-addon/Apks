package F;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class L<E> extends F.X<E> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3504e;

    public L() {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            return
    }

    public L(int r1) {
            r0 = this;
            r0.<init>()
            if (r1 < 0) goto Ld
            int r1 = F.W.e(r1)
            r0.h(r1)
            return
        Ld:
            java.lang.String r0 = "Capacity must be a positive value."
            E.a.l(r0)
            r0 = 0
            throw r0
    }

    public /* synthetic */ L(java.lang.Object r1) {
            r0 = this;
            r1 = 6
            r0.<init>(r1)
            return
    }

    public final boolean d(E r4) {
            r3 = this;
            int r0 = r3.f3557d
            int r1 = r3.f(r4)
            java.lang.Object[] r2 = r3.f3555b
            r2[r1] = r4
            int r3 = r3.f3557d
            if (r3 == r0) goto L10
            r3 = 1
            return r3
        L10:
            r3 = 0
            return r3
    }

    public final void e() {
            r10 = this;
            r0 = 0
            r10.f3557d = r0
            long[] r1 = r10.f3554a
            long[] r2 = F.W.f3552a
            if (r1 == r2) goto L25
            r2 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            p242la.C5335f0.x(r1, r2)
            long[] r1 = r10.f3554a
            int r2 = r10.f3556c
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
            java.lang.Object[] r1 = r10.f3555b
            r2 = 0
            int r3 = r10.f3556c
            p242la.C5335f0.v(r1, r2, r0, r3)
            int r0 = r10.f3556c
            int r0 = F.W.a(r0)
            int r1 = r10.f3557d
            int r0 = r0 - r1
            r10.f3504e = r0
            return
    }

    public final int f(E r35) {
            r34 = this;
            r0 = r34
            r1 = r35
            if (r1 == 0) goto Lb
            int r3 = r1.hashCode()
            goto Lc
        Lb:
            r3 = 0
        Lc:
            r4 = -862048943(0xffffffffcc9e2d51, float:-8.293031E7)
            int r3 = r3 * r4
            int r5 = r3 << 16
            r3 = r3 ^ r5
            int r5 = r3 >>> 7
            r3 = r3 & 127(0x7f, float:1.78E-43)
            int r6 = r0.f3556c
            r7 = r5 & r6
            r8 = 0
        L1c:
            long[] r9 = r0.f3554a
            int r10 = r7 >> 3
            r11 = r7 & 7
            int r11 = r11 << 3
            r12 = r9[r10]
            long r12 = r12 >>> r11
            r14 = 1
            int r10 = r10 + r14
            r9 = r9[r10]
            int r15 = 64 - r11
            long r9 = r9 << r15
            r16 = r14
            long r14 = (long) r11
            long r14 = -r14
            r11 = 63
            long r14 = r14 >> r11
            long r9 = r9 & r14
            long r9 = r9 | r12
            long r11 = (long) r3
            r13 = 72340172838076673(0x101010101010101, double:7.748604185489348E-304)
            long r17 = r11 * r13
            r19 = r3
            r15 = 0
            long r2 = r9 ^ r17
            long r13 = r2 - r13
            long r2 = ~r2
            long r2 = r2 & r13
            r13 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r2 = r2 & r13
        L4e:
            r17 = 0
            int r20 = (r2 > r17 ? 1 : (r2 == r17 ? 0 : -1))
            if (r20 == 0) goto L74
            int r17 = java.lang.Long.numberOfTrailingZeros(r2)
            int r17 = r17 >> 3
            int r17 = r7 + r17
            r17 = r17 & r6
            r20 = r4
            java.lang.Object[] r4 = r0.f3555b
            r4 = r4[r17]
            boolean r4 = kotlin.jvm.internal.l.c(r4, r1)
            if (r4 == 0) goto L6b
            return r17
        L6b:
            r17 = 1
            long r17 = r2 - r17
            long r2 = r2 & r17
            r4 = r20
            goto L4e
        L74:
            r20 = r4
            long r2 = ~r9
            r4 = 6
            long r2 = r2 << r4
            long r2 = r2 & r9
            long r2 = r2 & r13
            int r2 = (r2 > r17 ? 1 : (r2 == r17 ? 0 : -1))
            r3 = 8
            if (r2 == 0) goto L28e
            int r1 = r0.g(r5)
            int r2 = r0.f3504e
            r8 = 255(0xff, double:1.26E-321)
            if (r2 != 0) goto L9f
            long[] r2 = r0.f3554a
            int r10 = r1 >> 3
            r17 = r2[r10]
            r2 = r1 & 7
            int r2 = r2 << 3
            long r17 = r17 >> r2
            long r17 = r17 & r8
            r21 = 254(0xfe, double:1.255E-321)
            int r2 = (r17 > r21 ? 1 : (r17 == r21 ? 0 : -1))
            if (r2 != 0) goto La9
        L9f:
            r25 = r8
            r23 = r11
            r35 = 7
            r17 = 128(0x80, double:6.3E-322)
            goto L259
        La9:
            int r1 = r0.f3556c
            if (r1 <= r3) goto L1e6
            int r2 = r0.f3557d
            r10 = r3
            r35 = 7
            long r3 = (long) r2
            r17 = 32
            long r3 = r3 * r17
            long r1 = (long) r1
            r17 = 25
            long r1 = r1 * r17
            int r1 = java.lang.Long.compareUnsigned(r3, r1)
            if (r1 > 0) goto L1df
            long[] r1 = r0.f3554a
            int r2 = r0.f3556c
            java.lang.Object[] r3 = r0.f3555b
            int r4 = r2 + 7
            int r4 = r4 >> 3
            r6 = r15
            r17 = 128(0x80, double:6.3E-322)
        Lcf:
            if (r6 >= r4) goto Lee
            r23 = r1[r6]
            r25 = r8
            long r8 = r23 & r13
            r23 = r11
            r12 = r10
            long r10 = ~r8
            long r7 = r8 >>> r35
            long r10 = r10 + r7
            r7 = -72340172838076674(0xfefefefefefefefe, double:-5.3140103725178076E303)
            long r7 = r7 & r10
            r1[r6] = r7
            int r6 = r6 + 1
            r10 = r12
            r11 = r23
            r8 = r25
            goto Lcf
        Lee:
            r25 = r8
            r23 = r11
            r12 = r10
            int r4 = p042bi.n.U(r1)
            int r6 = r4 + (-1)
            r7 = r1[r6]
            r9 = 72057594037927935(0xffffffffffffff, double:7.291122019556397E-304)
            long r7 = r7 & r9
            r13 = -72057594037927936(0xff00000000000000, double:-5.486124068793689E303)
            long r7 = r7 | r13
            r1[r6] = r7
            r6 = r1[r15]
            r1[r4] = r6
            r4 = r15
        L10b:
            if (r4 == r2) goto L1d2
            int r6 = r4 >> 3
            r7 = r1[r6]
            r11 = r4 & 7
            int r11 = r11 << 3
            long r7 = r7 >> r11
            long r7 = r7 & r25
            int r13 = (r7 > r17 ? 1 : (r7 == r17 ? 0 : -1))
            if (r13 != 0) goto L11f
        L11c:
            int r4 = r4 + 1
            goto L10b
        L11f:
            int r7 = (r7 > r21 ? 1 : (r7 == r21 ? 0 : -1))
            if (r7 == 0) goto L124
            goto L11c
        L124:
            r7 = r3[r4]
            if (r7 == 0) goto L12d
            int r7 = r7.hashCode()
            goto L12e
        L12d:
            r7 = r15
        L12e:
            int r7 = r7 * r20
            int r8 = r7 << 16
            r7 = r7 ^ r8
            int r8 = r7 >>> 7
            int r13 = r0.g(r8)
            r8 = r8 & r2
            int r14 = r13 - r8
            r14 = r14 & r2
            int r14 = r14 / r12
            int r8 = r4 - r8
            r8 = r8 & r2
            int r8 = r8 / r12
            r27 = -9223372036854775808
            if (r14 != r8) goto L165
            r7 = r7 & 127(0x7f, float:1.78E-43)
            long r7 = (long) r7
            r13 = r1[r6]
            r29 = r9
            long r9 = r25 << r11
            long r9 = ~r9
            long r9 = r9 & r13
            long r7 = r7 << r11
            long r7 = r7 | r9
            r1[r6] = r7
            int r6 = r1.length
            int r6 = r6 + (-1)
            r7 = r1[r15]
            long r7 = r7 & r29
            long r7 = r7 | r27
            r1[r6] = r7
            int r4 = r4 + 1
            r9 = r29
            goto L10b
        L165:
            r29 = r9
            int r8 = r13 >> 3
            r9 = r1[r8]
            r14 = r13 & 7
            int r14 = r14 << 3
            long r31 = r9 >> r14
            long r31 = r31 & r25
            int r19 = (r31 > r17 ? 1 : (r31 == r17 ? 0 : -1))
            if (r19 != 0) goto L19e
            r7 = r7 & 127(0x7f, float:1.78E-43)
            r31 = r12
            r19 = r13
            long r12 = (long) r7
            r32 = r2
            r33 = r3
            long r2 = r25 << r14
            long r2 = ~r2
            long r2 = r2 & r9
            long r9 = r12 << r14
            long r2 = r2 | r9
            r1[r8] = r2
            r2 = r1[r6]
            long r7 = r25 << r11
            long r7 = ~r7
            long r2 = r2 & r7
            long r7 = r17 << r11
            long r2 = r2 | r7
            r1[r6] = r2
            r2 = r33[r4]
            r33[r19] = r2
            r2 = 0
            r33[r4] = r2
            goto L1bb
        L19e:
            r32 = r2
            r33 = r3
            r31 = r12
            r19 = r13
            r2 = r7 & 127(0x7f, float:1.78E-43)
            long r2 = (long) r2
            long r6 = r25 << r14
            long r6 = ~r6
            long r6 = r6 & r9
            long r2 = r2 << r14
            long r2 = r2 | r6
            r1[r8] = r2
            r2 = r33[r19]
            r3 = r33[r4]
            r33[r19] = r3
            r33[r4] = r2
            int r4 = r4 + (-1)
        L1bb:
            int r2 = r1.length
            int r2 = r2 + (-1)
            r6 = r1[r15]
            long r6 = r6 & r29
            long r6 = r6 | r27
            r1[r2] = r6
            int r4 = r4 + 1
            r9 = r29
            r12 = r31
            r2 = r32
            r3 = r33
            goto L10b
        L1d2:
            int r1 = r0.f3556c
            int r1 = F.W.a(r1)
            int r2 = r0.f3557d
            int r1 = r1 - r2
            r0.f3504e = r1
            goto L255
        L1df:
            r25 = r8
            r23 = r11
            r17 = 128(0x80, double:6.3E-322)
            goto L1e9
        L1e6:
            r35 = 7
            goto L1df
        L1e9:
            int r1 = r0.f3556c
            int r1 = F.W.c(r1)
            long[] r2 = r0.f3554a
            java.lang.Object[] r3 = r0.f3555b
            int r4 = r0.f3556c
            r0.h(r1)
            long[] r1 = r0.f3554a
            java.lang.Object[] r6 = r0.f3555b
            int r7 = r0.f3556c
            r8 = r15
        L1ff:
            if (r8 >= r4) goto L255
            int r9 = r8 >> 3
            r9 = r2[r9]
            r11 = r8 & 7
            int r11 = r11 << 3
            long r9 = r9 >> r11
            long r9 = r9 & r25
            int r9 = (r9 > r17 ? 1 : (r9 == r17 ? 0 : -1))
            if (r9 >= 0) goto L24a
            r9 = r3[r8]
            if (r9 == 0) goto L219
            int r10 = r9.hashCode()
            goto L21a
        L219:
            r10 = r15
        L21a:
            int r10 = r10 * r20
            int r11 = r10 << 16
            r10 = r10 ^ r11
            int r11 = r10 >>> 7
            int r11 = r0.g(r11)
            r10 = r10 & 127(0x7f, float:1.78E-43)
            long r12 = (long) r10
            int r10 = r11 >> 3
            r14 = r11 & 7
            int r14 = r14 << 3
            r21 = r1[r10]
            r27 = r1
            r19 = r2
            long r1 = r25 << r14
            long r1 = ~r1
            long r1 = r21 & r1
            long r12 = r12 << r14
            long r1 = r1 | r12
            r27[r10] = r1
            int r10 = r11 + (-7)
            r10 = r10 & r7
            r12 = r7 & 7
            int r10 = r10 + r12
            int r10 = r10 >> 3
            r27[r10] = r1
            r6[r11] = r9
            goto L24e
        L24a:
            r27 = r1
            r19 = r2
        L24e:
            int r8 = r8 + 1
            r2 = r19
            r1 = r27
            goto L1ff
        L255:
            int r1 = r0.g(r5)
        L259:
            int r2 = r0.f3557d
            int r2 = r2 + 1
            r0.f3557d = r2
            int r2 = r0.f3504e
            long[] r3 = r0.f3554a
            int r4 = r1 >> 3
            r5 = r3[r4]
            r7 = r1 & 7
            int r7 = r7 << 3
            long r8 = r5 >> r7
            long r8 = r8 & r25
            int r8 = (r8 > r17 ? 1 : (r8 == r17 ? 0 : -1))
            if (r8 != 0) goto L275
            r15 = r16
        L275:
            int r2 = r2 - r15
            r0.f3504e = r2
            int r0 = r0.f3556c
            long r8 = r25 << r7
            long r8 = ~r8
            long r5 = r5 & r8
            long r7 = r23 << r7
            long r5 = r5 | r7
            r3[r4] = r5
            int r2 = r1 + (-7)
            r2 = r2 & r0
            r0 = r0 & 7
            int r2 = r2 + r0
            int r0 = r2 >> 3
            r3[r0] = r5
            return r1
        L28e:
            r31 = r3
            int r8 = r8 + 8
            int r7 = r7 + r8
            r7 = r7 & r6
            r3 = r19
            r4 = r20
            goto L1c
    }

    public final int g(int r10) {
            r9 = this;
            int r0 = r9.f3556c
            r10 = r10 & r0
            r1 = 0
        L4:
            long[] r2 = r9.f3554a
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

    public final void h(int r10) {
            r9 = this;
            if (r10 <= 0) goto Lc
            int r10 = F.W.d(r10)
            r0 = 7
            int r10 = java.lang.Math.max(r0, r10)
            goto Ld
        Lc:
            r10 = 0
        Ld:
            r9.f3556c = r10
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
            r9.f3554a = r0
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
            int r0 = r9.f3556c
            int r0 = F.W.a(r0)
            int r1 = r9.f3557d
            int r0 = r0 - r1
            r9.f3504e = r0
            if (r10 != 0) goto L47
            java.lang.Object[] r10 = G.a.f4527c
            goto L49
        L47:
            java.lang.Object[] r10 = new java.lang.Object[r10]
        L49:
            r9.f3555b = r10
            return
    }

    public final void i(E r14) {
            r13 = this;
            r0 = 0
            if (r14 == 0) goto L8
            int r1 = r14.hashCode()
            goto L9
        L8:
            r1 = r0
        L9:
            r2 = -862048943(0xffffffffcc9e2d51, float:-8.293031E7)
            int r1 = r1 * r2
            int r2 = r1 << 16
            r1 = r1 ^ r2
            r2 = r1 & 127(0x7f, float:1.78E-43)
            int r3 = r13.f3556c
            int r1 = r1 >>> 7
        L16:
            r1 = r1 & r3
            long[] r4 = r13.f3554a
            int r5 = r1 >> 3
            r6 = r1 & 7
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
            long r6 = (long) r2
            r8 = 72340172838076673(0x101010101010101, double:7.748604185489348E-304)
            long r6 = r6 * r8
            long r6 = r6 ^ r4
            long r8 = r6 - r8
            long r6 = ~r6
            long r6 = r6 & r8
            r8 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r6 = r6 & r8
        L42:
            r10 = 0
            int r12 = (r6 > r10 ? 1 : (r6 == r10 ? 0 : -1))
            if (r12 == 0) goto L61
            int r10 = java.lang.Long.numberOfTrailingZeros(r6)
            int r10 = r10 >> 3
            int r10 = r10 + r1
            r10 = r10 & r3
            java.lang.Object[] r11 = r13.f3555b
            r11 = r11[r10]
            boolean r11 = kotlin.jvm.internal.l.c(r11, r14)
            if (r11 == 0) goto L5b
            goto L6b
        L5b:
            r10 = 1
            long r10 = r6 - r10
            long r6 = r6 & r10
            goto L42
        L61:
            long r6 = ~r4
            r12 = 6
            long r6 = r6 << r12
            long r4 = r4 & r6
            long r4 = r4 & r8
            int r4 = (r4 > r10 ? 1 : (r4 == r10 ? 0 : -1))
            if (r4 == 0) goto L71
            r10 = -1
        L6b:
            if (r10 < 0) goto L70
            r13.m(r10)
        L70:
            return
        L71:
            int r0 = r0 + 8
            int r1 = r1 + r0
            goto L16
    }

    public final void j(F.X<E> r14) {
            r13 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.l.g(r14, r0)
            java.lang.Object[] r0 = r14.f3555b
            long[] r14 = r14.f3554a
            int r1 = r14.length
            int r1 = r1 + (-2)
            if (r1 < 0) goto L48
            r2 = 0
            r3 = r2
        L10:
            r4 = r14[r3]
            long r6 = ~r4
            r8 = 7
            long r6 = r6 << r8
            long r6 = r6 & r4
            r8 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r6 = r6 & r8
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 == 0) goto L43
            int r6 = r3 - r1
            int r6 = ~r6
            int r6 = r6 >>> 31
            r7 = 8
            int r6 = 8 - r6
            r8 = r2
        L2a:
            if (r8 >= r6) goto L41
            r9 = 255(0xff, double:1.26E-321)
            long r9 = r9 & r4
            r11 = 128(0x80, double:6.3E-322)
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 >= 0) goto L3d
            int r9 = r3 << 3
            int r9 = r9 + r8
            r9 = r0[r9]
            r13.k(r9)
        L3d:
            long r4 = r4 >> r7
            int r8 = r8 + 1
            goto L2a
        L41:
            if (r6 != r7) goto L48
        L43:
            if (r3 == r1) goto L48
            int r3 = r3 + 1
            goto L10
        L48:
            return
    }

    public final void k(E r2) {
            r1 = this;
            int r0 = r1.f(r2)
            java.lang.Object[] r1 = r1.f3555b
            r1[r0] = r2
            return
    }

    public final boolean l(E r18) {
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = 0
            if (r1 == 0) goto Lc
            int r3 = r1.hashCode()
            goto Ld
        Lc:
            r3 = r2
        Ld:
            r4 = -862048943(0xffffffffcc9e2d51, float:-8.293031E7)
            int r3 = r3 * r4
            int r4 = r3 << 16
            r3 = r3 ^ r4
            r4 = r3 & 127(0x7f, float:1.78E-43)
            int r5 = r0.f3556c
            int r3 = r3 >>> 7
            r3 = r3 & r5
            r6 = r2
        L1c:
            long[] r7 = r0.f3554a
            int r8 = r3 >> 3
            r9 = r3 & 7
            int r9 = r9 << 3
            r10 = r7[r8]
            long r10 = r10 >>> r9
            r12 = 1
            int r8 = r8 + r12
            r7 = r7[r8]
            int r13 = 64 - r9
            long r7 = r7 << r13
            long r13 = (long) r9
            long r13 = -r13
            r9 = 63
            long r13 = r13 >> r9
            long r7 = r7 & r13
            long r7 = r7 | r10
            long r9 = (long) r4
            r13 = 72340172838076673(0x101010101010101, double:7.748604185489348E-304)
            long r9 = r9 * r13
            long r9 = r9 ^ r7
            long r13 = r9 - r13
            long r9 = ~r9
            long r9 = r9 & r13
            r13 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r9 = r9 & r13
        L47:
            r15 = 0
            int r11 = (r9 > r15 ? 1 : (r9 == r15 ? 0 : -1))
            if (r11 == 0) goto L66
            int r11 = java.lang.Long.numberOfTrailingZeros(r9)
            int r11 = r11 >> 3
            int r11 = r11 + r3
            r11 = r11 & r5
            java.lang.Object[] r15 = r0.f3555b
            r15 = r15[r11]
            boolean r15 = kotlin.jvm.internal.l.c(r15, r1)
            if (r15 == 0) goto L60
            goto L70
        L60:
            r15 = 1
            long r15 = r9 - r15
            long r9 = r9 & r15
            goto L47
        L66:
            long r9 = ~r7
            r11 = 6
            long r9 = r9 << r11
            long r7 = r7 & r9
            long r7 = r7 & r13
            int r7 = (r7 > r15 ? 1 : (r7 == r15 ? 0 : -1))
            if (r7 == 0) goto L79
            r11 = -1
        L70:
            if (r11 < 0) goto L73
            r2 = r12
        L73:
            if (r2 == 0) goto L78
            r0.m(r11)
        L78:
            return r2
        L79:
            int r6 = r6 + 8
            int r3 = r3 + r6
            r3 = r3 & r5
            goto L1c
    }

    public final void m(int r9) {
            r8 = this;
            int r0 = r8.f3557d
            int r0 = r0 + (-1)
            r8.f3557d = r0
            long[] r0 = r8.f3554a
            int r1 = r8.f3556c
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
            java.lang.Object[] r8 = r8.f3555b
            r0 = 0
            r8[r9] = r0
            return
    }
}
