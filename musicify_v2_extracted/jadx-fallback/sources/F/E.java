package F;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class E<V> extends F.AbstractC1109q<V> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3480f;

    public E(int r1) {
            r0 = this;
            r0.<init>()
            if (r1 < 0) goto Ld
            int r1 = F.W.e(r1)
            r0.e(r1)
            return
        Ld:
            java.lang.String r0 = "Capacity must be a positive value."
            E.a.l(r0)
            r0 = 0
            throw r0
    }

    public final void c() {
            r10 = this;
            r0 = 0
            r10.f3667e = r0
            long[] r1 = r10.f3663a
            long[] r2 = F.W.f3552a
            if (r1 == r2) goto L25
            r2 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            p242la.C5335f0.x(r1, r2)
            long[] r1 = r10.f3663a
            int r2 = r10.f3666d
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
            java.lang.Object[] r1 = r10.f3665c
            r2 = 0
            int r3 = r10.f3666d
            p242la.C5335f0.v(r1, r2, r0, r3)
            int r0 = r10.f3666d
            int r0 = F.W.a(r0)
            int r1 = r10.f3667e
            int r0 = r0 - r1
            r10.f3480f = r0
            return
    }

    public final int d(int r10) {
            r9 = this;
            int r0 = r9.f3666d
            r10 = r10 & r0
            r1 = 0
        L4:
            long[] r2 = r9.f3663a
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

    public final void e(int r10) {
            r9 = this;
            if (r10 <= 0) goto Lc
            int r10 = F.W.d(r10)
            r0 = 7
            int r10 = java.lang.Math.max(r0, r10)
            goto Ld
        Lc:
            r10 = 0
        Ld:
            r9.f3666d = r10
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
            r9.f3663a = r0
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
            int r0 = r9.f3666d
            int r0 = F.W.a(r0)
            int r1 = r9.f3667e
            int r0 = r0 - r1
            r9.f3480f = r0
            long[] r0 = new long[r10]
            r9.f3664b = r0
            java.lang.Object[] r10 = new java.lang.Object[r10]
            r9.f3665c = r10
            return
    }

    public final V f(long r14) {
            r13 = this;
            int r0 = java.lang.Long.hashCode(r14)
            r1 = -862048943(0xffffffffcc9e2d51, float:-8.293031E7)
            int r0 = r0 * r1
            int r1 = r0 << 16
            r0 = r0 ^ r1
            r1 = r0 & 127(0x7f, float:1.78E-43)
            int r2 = r13.f3666d
            int r0 = r0 >>> 7
            r0 = r0 & r2
            r3 = 0
        L13:
            long[] r4 = r13.f3663a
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
            if (r12 == 0) goto L5b
            int r10 = java.lang.Long.numberOfTrailingZeros(r6)
            int r10 = r10 >> 3
            int r10 = r10 + r0
            r10 = r10 & r2
            long[] r11 = r13.f3664b
            r11 = r11[r10]
            int r11 = (r11 > r14 ? 1 : (r11 == r14 ? 0 : -1))
            if (r11 != 0) goto L55
            goto L65
        L55:
            r10 = 1
            long r10 = r6 - r10
            long r6 = r6 & r10
            goto L3e
        L5b:
            long r6 = ~r4
            r12 = 6
            long r6 = r6 << r12
            long r4 = r4 & r6
            long r4 = r4 & r8
            int r4 = (r4 > r10 ? 1 : (r4 == r10 ? 0 : -1))
            if (r4 == 0) goto L98
            r10 = -1
        L65:
            r14 = 0
            if (r10 < 0) goto L97
            int r15 = r13.f3667e
            int r15 = r15 + (-1)
            r13.f3667e = r15
            long[] r15 = r13.f3663a
            int r0 = r13.f3666d
            int r1 = r10 >> 3
            r2 = r10 & 7
            int r2 = r2 << 3
            r3 = r15[r1]
            r5 = 255(0xff, double:1.26E-321)
            long r5 = r5 << r2
            long r5 = ~r5
            long r3 = r3 & r5
            r5 = 254(0xfe, double:1.255E-321)
            long r5 = r5 << r2
            long r2 = r3 | r5
            r15[r1] = r2
            int r1 = r10 + (-7)
            r1 = r1 & r0
            r0 = r0 & 7
            int r1 = r1 + r0
            int r0 = r1 >> 3
            r15[r0] = r2
            java.lang.Object[] r13 = r13.f3665c
            r15 = r13[r10]
            r13[r10] = r14
            return r15
        L97:
            return r14
        L98:
            int r3 = r3 + 8
            int r0 = r0 + r3
            r0 = r0 & r2
            goto L13
    }

    public final void g(long r39, V r41) {
            r38 = this;
            r0 = r38
            int r1 = java.lang.Long.hashCode(r39)
            r2 = -862048943(0xffffffffcc9e2d51, float:-8.293031E7)
            int r1 = r1 * r2
            int r3 = r1 << 16
            r1 = r1 ^ r3
            int r3 = r1 >>> 7
            r1 = r1 & 127(0x7f, float:1.78E-43)
            int r4 = r0.f3666d
            r5 = r3 & r4
            r7 = 0
        L16:
            long[] r8 = r0.f3663a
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
            if (r19 == 0) goto L6b
            int r16 = java.lang.Long.numberOfTrailingZeros(r6)
            int r16 = r16 >> 3
            int r16 = r5 + r16
            r16 = r16 & r4
            r19 = r2
            long[] r2 = r0.f3664b
            r20 = r2[r16]
            int r2 = (r20 > r39 ? 1 : (r20 == r39 ? 0 : -1))
            if (r2 != 0) goto L62
            goto L2b0
        L62:
            r16 = 1
            long r16 = r6 - r16
            long r6 = r6 & r16
            r2 = r19
            goto L46
        L6b:
            r19 = r2
            long r6 = ~r8
            r2 = 6
            long r6 = r6 << r2
            long r6 = r6 & r8
            long r6 = r6 & r14
            int r2 = (r6 > r16 ? 1 : (r6 == r16 ? 0 : -1))
            r6 = 8
            if (r2 == 0) goto L2b9
            int r1 = r0.d(r3)
            int r2 = r0.f3480f
            r20 = 255(0xff, double:1.26E-321)
            if (r2 != 0) goto L96
            long[] r2 = r0.f3663a
            int r5 = r1 >> 3
            r22 = r2[r5]
            r2 = r1 & 7
            int r2 = r2 << 3
            long r22 = r22 >> r2
            long r22 = r22 & r20
            r24 = 254(0xfe, double:1.255E-321)
            int r2 = (r22 > r24 ? 1 : (r22 == r24 ? 0 : -1))
            if (r2 != 0) goto La2
        L96:
            r30 = r10
            r23 = r12
            r18 = r13
            r26 = 128(0x80, double:6.3E-322)
            r28 = 7
            goto L278
        La2:
            int r1 = r0.f3666d
            if (r1 <= r6) goto L1fe
            int r2 = r0.f3667e
            r9 = 7
            long r4 = (long) r2
            r22 = 32
            long r4 = r4 * r22
            long r1 = (long) r1
            r22 = 25
            long r1 = r1 * r22
            int r1 = java.lang.Long.compareUnsigned(r4, r1)
            if (r1 > 0) goto L1f3
            long[] r1 = r0.f3663a
            int r2 = r0.f3666d
            long[] r4 = r0.f3664b
            java.lang.Object[] r5 = r0.f3665c
            int r18 = r2 + 7
            r22 = r6
            int r6 = r18 >> 3
            r7 = r12
            r26 = 128(0x80, double:6.3E-322)
        Lca:
            if (r7 >= r6) goto Lea
            r28 = r1[r7]
            r8 = r9
            r30 = r10
            long r9 = r28 & r14
            r23 = r12
            r11 = r13
            long r12 = ~r9
            long r9 = r9 >>> r8
            long r12 = r12 + r9
            r9 = -72340172838076674(0xfefefefefefefefe, double:-5.3140103725178076E303)
            long r9 = r9 & r12
            r1[r7] = r9
            int r7 = r7 + 1
            r9 = r8
            r13 = r11
            r12 = r23
            r10 = r30
            goto Lca
        Lea:
            r8 = r9
            r30 = r10
            r23 = r12
            r11 = r13
            int r6 = p042bi.n.U(r1)
            int r7 = r6 + (-1)
            r9 = r1[r7]
            r12 = 72057594037927935(0xffffffffffffff, double:7.291122019556397E-304)
            long r9 = r9 & r12
            r14 = -72057594037927936(0xff00000000000000, double:-5.486124068793689E303)
            long r9 = r9 | r14
            r1[r7] = r9
            r9 = r1[r23]
            r1[r6] = r9
            r6 = r23
        L109:
            if (r6 == r2) goto L1e2
            int r7 = r6 >> 3
            r9 = r1[r7]
            r14 = r6 & 7
            int r14 = r14 << 3
            long r9 = r9 >> r14
            long r9 = r9 & r20
            int r15 = (r9 > r26 ? 1 : (r9 == r26 ? 0 : -1))
            if (r15 != 0) goto L11d
        L11a:
            int r6 = r6 + 1
            goto L109
        L11d:
            int r9 = (r9 > r24 ? 1 : (r9 == r24 ? 0 : -1))
            if (r9 == 0) goto L122
            goto L11a
        L122:
            r9 = r4[r6]
            int r9 = java.lang.Long.hashCode(r9)
            int r9 = r9 * r19
            int r10 = r9 << 16
            r9 = r9 ^ r10
            int r10 = r9 >>> 7
            int r15 = r0.d(r10)
            r10 = r10 & r2
            int r18 = r15 - r10
            r18 = r18 & r2
            r28 = r8
            int r8 = r18 / 8
            int r10 = r6 - r10
            r10 = r10 & r2
            int r10 = r10 / 8
            r32 = -9223372036854775808
            if (r8 != r10) goto L168
            r8 = r9 & 127(0x7f, float:1.78E-43)
            long r8 = (long) r8
            r34 = r1[r7]
            r10 = r11
            r36 = r12
            long r11 = r20 << r14
            long r11 = ~r11
            long r11 = r34 & r11
            long r8 = r8 << r14
            long r8 = r8 | r11
            r1[r7] = r8
            int r7 = r1.length
            int r7 = r7 - r10
            r8 = r1[r23]
            long r8 = r8 & r36
            long r8 = r8 | r32
            r1[r7] = r8
            int r6 = r6 + 1
            r11 = r10
            r8 = r28
        L165:
            r12 = r36
            goto L109
        L168:
            r10 = r11
            r36 = r12
            int r8 = r15 >> 3
            r11 = r1[r8]
            r13 = r15 & 7
            int r13 = r13 << 3
            long r34 = r11 >> r13
            long r34 = r34 & r20
            int r18 = (r34 > r26 ? 1 : (r34 == r26 ? 0 : -1))
            if (r18 != 0) goto L1a8
            r9 = r9 & 127(0x7f, float:1.78E-43)
            r18 = r10
            r34 = r11
            long r10 = (long) r9
            r12 = r4
            r29 = r5
            long r4 = r20 << r13
            long r4 = ~r4
            long r4 = r34 & r4
            long r9 = r10 << r13
            long r4 = r4 | r9
            r1[r8] = r4
            r4 = r1[r7]
            long r8 = r20 << r14
            long r8 = ~r8
            long r4 = r4 & r8
            long r8 = r26 << r14
            long r4 = r4 | r8
            r1[r7] = r4
            r4 = r12[r6]
            r12[r15] = r4
            r12[r6] = r16
            r4 = r29[r6]
            r29[r15] = r4
            r4 = 0
            r29[r6] = r4
            goto L1cd
        L1a8:
            r29 = r5
            r18 = r10
            r34 = r11
            r12 = r4
            r4 = r9 & 127(0x7f, float:1.78E-43)
            long r4 = (long) r4
            long r9 = r20 << r13
            long r9 = ~r9
            long r9 = r34 & r9
            long r4 = r4 << r13
            long r4 = r4 | r9
            r1[r8] = r4
            r4 = r12[r15]
            r7 = r12[r6]
            r12[r15] = r7
            r12[r6] = r4
            r4 = r29[r15]
            r5 = r29[r6]
            r29[r15] = r5
            r29[r6] = r4
            int r6 = r6 + (-1)
        L1cd:
            int r4 = r1.length
            int r4 = r4 + (-1)
            r7 = r1[r23]
            long r7 = r7 & r36
            long r7 = r7 | r32
            r1[r4] = r7
            int r6 = r6 + 1
            r4 = r12
            r11 = r18
            r8 = r28
            r5 = r29
            goto L165
        L1e2:
            r28 = r8
            r18 = r11
            int r1 = r0.f3666d
            int r1 = F.W.a(r1)
            int r2 = r0.f3667e
            int r1 = r1 - r2
            r0.f3480f = r1
            goto L274
        L1f3:
            r28 = r9
        L1f5:
            r30 = r10
            r23 = r12
            r18 = r13
            r26 = 128(0x80, double:6.3E-322)
            goto L201
        L1fe:
            r28 = 7
            goto L1f5
        L201:
            int r1 = r0.f3666d
            int r1 = F.W.c(r1)
            long[] r2 = r0.f3663a
            long[] r4 = r0.f3664b
            java.lang.Object[] r5 = r0.f3665c
            int r6 = r0.f3666d
            r0.e(r1)
            long[] r1 = r0.f3663a
            long[] r7 = r0.f3664b
            java.lang.Object[] r8 = r0.f3665c
            int r9 = r0.f3666d
            r10 = r23
        L21c:
            if (r10 >= r6) goto L274
            int r11 = r10 >> 3
            r11 = r2[r11]
            r13 = r10 & 7
            int r13 = r13 << 3
            long r11 = r11 >> r13
            long r11 = r11 & r20
            int r11 = (r11 > r26 ? 1 : (r11 == r26 ? 0 : -1))
            if (r11 >= 0) goto L26b
            r11 = r4[r10]
            int r13 = java.lang.Long.hashCode(r11)
            int r13 = r13 * r19
            int r14 = r13 << 16
            r13 = r13 ^ r14
            int r14 = r13 >>> 7
            int r14 = r0.d(r14)
            r13 = r13 & 127(0x7f, float:1.78E-43)
            r16 = r1
            r15 = r2
            long r1 = (long) r13
            int r13 = r14 >> 3
            r17 = r14 & 7
            int r17 = r17 << 3
            r24 = r16[r13]
            r32 = r1
            long r1 = r20 << r17
            long r1 = ~r1
            long r1 = r24 & r1
            long r24 = r32 << r17
            long r1 = r1 | r24
            r16[r13] = r1
            int r13 = r14 + (-7)
            r13 = r13 & r9
            r17 = r9 & 7
            int r13 = r13 + r17
            int r13 = r13 >> 3
            r16[r13] = r1
            r7[r14] = r11
            r1 = r5[r10]
            r8[r14] = r1
            goto L26e
        L26b:
            r16 = r1
            r15 = r2
        L26e:
            int r10 = r10 + 1
            r2 = r15
            r1 = r16
            goto L21c
        L274:
            int r1 = r0.d(r3)
        L278:
            r16 = r1
            int r1 = r0.f3667e
            int r1 = r1 + 1
            r0.f3667e = r1
            int r1 = r0.f3480f
            long[] r2 = r0.f3663a
            int r3 = r16 >> 3
            r4 = r2[r3]
            r6 = r16 & 7
            int r6 = r6 << 3
            long r7 = r4 >> r6
            long r7 = r7 & r20
            int r7 = (r7 > r26 ? 1 : (r7 == r26 ? 0 : -1))
            if (r7 != 0) goto L295
            goto L297
        L295:
            r18 = r23
        L297:
            int r1 = r1 - r18
            r0.f3480f = r1
            int r1 = r0.f3666d
            long r7 = r20 << r6
            long r7 = ~r7
            long r4 = r4 & r7
            long r6 = r30 << r6
            long r4 = r4 | r6
            r2[r3] = r4
            int r3 = r16 + (-7)
            r3 = r3 & r1
            r1 = r1 & 7
            int r3 = r3 + r1
            int r1 = r3 >> 3
            r2[r1] = r4
        L2b0:
            long[] r1 = r0.f3664b
            r1[r16] = r39
            java.lang.Object[] r0 = r0.f3665c
            r0[r16] = r41
            return
        L2b9:
            r22 = r6
            r23 = r12
            int r7 = r18 + 8
            int r5 = r5 + r7
            r5 = r5 & r4
            r2 = r19
            goto L16
    }
}
