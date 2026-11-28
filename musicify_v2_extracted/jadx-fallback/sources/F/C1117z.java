package F;

/* JADX INFO: renamed from: F.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1117z extends F.AbstractC1098f {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3691f;

    public /* synthetic */ C1117z() {
            r1 = this;
            r0 = 6
            r1.<init>(r0)
            return
    }

    public C1117z(int r1) {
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
            r9 = this;
            r0 = 0
            r9.f3620e = r0
            long[] r0 = r9.f3616a
            long[] r1 = F.W.f3552a
            if (r0 == r1) goto L25
            r1 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            p242la.C5335f0.x(r0, r1)
            long[] r0 = r9.f3616a
            int r1 = r9.f3619d
            int r2 = r1 >> 3
            r1 = r1 & 7
            int r1 = r1 << 3
            r3 = r0[r2]
            r5 = 255(0xff, double:1.26E-321)
            long r5 = r5 << r1
            long r7 = ~r5
            long r3 = r3 & r7
            long r3 = r3 | r5
            r0[r2] = r3
        L25:
            int r0 = r9.f3619d
            int r0 = F.W.a(r0)
            int r1 = r9.f3620e
            int r0 = r0 - r1
            r9.f3691f = r0
            return
    }

    public final int d(int r10) {
            r9 = this;
            int r0 = r9.f3619d
            r10 = r10 & r0
            r1 = 0
        L4:
            long[] r2 = r9.f3616a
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
            r9.f3619d = r10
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
            r9.f3616a = r0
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
            int r0 = r9.f3619d
            int r0 = F.W.a(r0)
            int r1 = r9.f3620e
            int r0 = r0 - r1
            r9.f3691f = r0
            int[] r0 = new int[r10]
            r9.f3617b = r0
            int[] r10 = new int[r10]
            r9.f3618c = r10
            return
    }

    public final void f(int r38, int r39) {
            r37 = this;
            r0 = r37
            r1 = r38
            int r2 = java.lang.Integer.hashCode(r1)
            r3 = -862048943(0xffffffffcc9e2d51, float:-8.293031E7)
            int r2 = r2 * r3
            int r4 = r2 << 16
            r2 = r2 ^ r4
            int r4 = r2 >>> 7
            r2 = r2 & 127(0x7f, float:1.78E-43)
            int r5 = r0.f3619d
            r6 = r4 & r5
            r8 = 0
        L18:
            long[] r9 = r0.f3616a
            int r10 = r6 >> 3
            r11 = r6 & 7
            int r11 = r11 << 3
            r12 = r9[r10]
            long r12 = r12 >>> r11
            r14 = 1
            int r10 = r10 + r14
            r9 = r9[r10]
            int r15 = 64 - r11
            long r9 = r9 << r15
            r16 = r8
            r15 = 0
            long r7 = (long) r11
            long r7 = -r7
            r11 = 63
            long r7 = r7 >> r11
            long r7 = r7 & r9
            long r7 = r7 | r12
            long r9 = (long) r2
            r11 = 72340172838076673(0x101010101010101, double:7.748604185489348E-304)
            long r17 = r9 * r11
            r19 = r11
            long r11 = r7 ^ r17
            long r17 = r11 - r19
            long r11 = ~r11
            long r11 = r17 & r11
            r17 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r11 = r11 & r17
        L4c:
            r19 = 0
            int r13 = (r11 > r19 ? 1 : (r11 == r19 ? 0 : -1))
            if (r13 == 0) goto L6d
            int r13 = java.lang.Long.numberOfTrailingZeros(r11)
            int r13 = r13 >> 3
            int r13 = r13 + r6
            r13 = r13 & r5
            r21 = r3
            int[] r3 = r0.f3617b
            r3 = r3[r13]
            if (r3 != r1) goto L64
            goto L2aa
        L64:
            r19 = 1
            long r19 = r11 - r19
            long r11 = r11 & r19
            r3 = r21
            goto L4c
        L6d:
            r21 = r3
            long r11 = ~r7
            r3 = 6
            long r11 = r11 << r3
            long r7 = r7 & r11
            long r7 = r7 & r17
            int r3 = (r7 > r19 ? 1 : (r7 == r19 ? 0 : -1))
            r7 = 8
            if (r3 == 0) goto L2b6
            int r2 = r0.d(r4)
            int r3 = r0.f3691f
            r19 = 255(0xff, double:1.26E-321)
            if (r3 != 0) goto L99
            long[] r3 = r0.f3616a
            int r6 = r2 >> 3
            r22 = r3[r6]
            r3 = r2 & 7
            int r3 = r3 << 3
            long r22 = r22 >> r3
            long r22 = r22 & r19
            r24 = 254(0xfe, double:1.255E-321)
            int r3 = (r22 > r24 ? 1 : (r22 == r24 ? 0 : -1))
            if (r3 != 0) goto La5
        L99:
            r28 = r9
            r18 = r14
            r32 = r15
            r23 = 7
            r26 = 128(0x80, double:6.3E-322)
            goto L274
        La5:
            int r2 = r0.f3619d
            if (r2 <= r7) goto L1fe
            int r3 = r0.f3620e
            r8 = 7
            long r5 = (long) r3
            r22 = 32
            long r5 = r5 * r22
            long r2 = (long) r2
            r22 = 25
            long r2 = r2 * r22
            int r2 = java.lang.Long.compareUnsigned(r5, r2)
            if (r2 > 0) goto L1f3
            long[] r2 = r0.f3616a
            int r3 = r0.f3619d
            int[] r5 = r0.f3617b
            int[] r6 = r0.f3618c
            int r13 = r3 + 7
            int r13 = r13 >> 3
            r22 = r7
            r7 = r15
        Lcb:
            if (r7 >= r13) goto Le8
            r26 = r2[r7]
            r28 = r9
            r10 = r8
            long r8 = r26 & r17
            r12 = r10
            r26 = 128(0x80, double:6.3E-322)
            long r10 = ~r8
            long r8 = r8 >>> r12
            long r10 = r10 + r8
            r8 = -72340172838076674(0xfefefefefefefefe, double:-5.3140103725178076E303)
            long r8 = r8 & r10
            r2[r7] = r8
            int r7 = r7 + 1
            r8 = r12
            r9 = r28
            goto Lcb
        Le8:
            r12 = r8
            r28 = r9
            r26 = 128(0x80, double:6.3E-322)
            int r7 = p042bi.n.U(r2)
            int r8 = r7 + (-1)
            r9 = r2[r8]
            r16 = 72057594037927935(0xffffffffffffff, double:7.291122019556397E-304)
            long r9 = r9 & r16
            r30 = -72057594037927936(0xff00000000000000, double:-5.486124068793689E303)
            long r9 = r9 | r30
            r2[r8] = r9
            r8 = r2[r15]
            r2[r7] = r8
            r7 = r15
        L107:
            if (r7 == r3) goto L1e0
            int r8 = r7 >> 3
            r9 = r2[r8]
            r11 = r7 & 7
            int r11 = r11 << 3
            long r9 = r9 >> r11
            long r9 = r9 & r19
            int r13 = (r9 > r26 ? 1 : (r9 == r26 ? 0 : -1))
            if (r13 != 0) goto L11b
        L118:
            int r7 = r7 + 1
            goto L107
        L11b:
            int r9 = (r9 > r24 ? 1 : (r9 == r24 ? 0 : -1))
            if (r9 == 0) goto L120
            goto L118
        L120:
            r9 = r5[r7]
            int r9 = java.lang.Integer.hashCode(r9)
            int r9 = r9 * r21
            int r10 = r9 << 16
            r9 = r9 ^ r10
            int r10 = r9 >>> 7
            int r13 = r0.d(r10)
            r10 = r10 & r3
            int r18 = r13 - r10
            r18 = r18 & r3
            r23 = r12
            int r12 = r18 / 8
            int r10 = r7 - r10
            r10 = r10 & r3
            int r10 = r10 / 8
            r30 = -9223372036854775808
            if (r12 != r10) goto L168
            r9 = r9 & 127(0x7f, float:1.78E-43)
            long r9 = (long) r9
            r12 = r2[r8]
            r18 = r14
            r32 = r15
            long r14 = r19 << r11
            long r14 = ~r14
            long r12 = r12 & r14
            long r9 = r9 << r11
            long r9 = r9 | r12
            r2[r8] = r9
            int r8 = r2.length
            int r8 = r8 + (-1)
            r9 = r2[r32]
            long r9 = r9 & r16
            long r9 = r9 | r30
            r2[r8] = r9
            int r7 = r7 + 1
            r14 = r18
            r12 = r23
            r15 = r32
            goto L107
        L168:
            r18 = r14
            r32 = r15
            int r10 = r13 >> 3
            r14 = r2[r10]
            r12 = r13 & 7
            int r12 = r12 << 3
            long r33 = r14 >> r12
            long r33 = r33 & r19
            int r33 = (r33 > r26 ? 1 : (r33 == r26 ? 0 : -1))
            if (r33 != 0) goto L1a6
            r9 = r9 & 127(0x7f, float:1.78E-43)
            r33 = r5
            r34 = r6
            long r5 = (long) r9
            r35 = r5
            long r5 = r19 << r12
            long r5 = ~r5
            long r5 = r5 & r14
            long r14 = r35 << r12
            long r5 = r5 | r14
            r2[r10] = r5
            r5 = r2[r8]
            long r9 = r19 << r11
            long r9 = ~r9
            long r5 = r5 & r9
            long r9 = r26 << r11
            long r5 = r5 | r9
            r2[r8] = r5
            r5 = r33[r7]
            r33[r13] = r5
            r33[r7] = r32
            r5 = r34[r7]
            r34[r13] = r5
            r34[r7] = r32
            goto L1c7
        L1a6:
            r33 = r5
            r34 = r6
            r5 = r9 & 127(0x7f, float:1.78E-43)
            long r5 = (long) r5
            long r8 = r19 << r12
            long r8 = ~r8
            long r8 = r8 & r14
            long r5 = r5 << r12
            long r5 = r5 | r8
            r2[r10] = r5
            r5 = r33[r13]
            r6 = r33[r7]
            r33[r13] = r6
            r33[r7] = r5
            r5 = r34[r13]
            r6 = r34[r7]
            r34[r13] = r6
            r34[r7] = r5
            int r7 = r7 + (-1)
        L1c7:
            int r5 = r2.length
            int r5 = r5 + (-1)
            r8 = r2[r32]
            long r8 = r8 & r16
            long r8 = r8 | r30
            r2[r5] = r8
            int r7 = r7 + 1
            r14 = r18
            r12 = r23
            r15 = r32
            r5 = r33
            r6 = r34
            goto L107
        L1e0:
            r23 = r12
            r18 = r14
            r32 = r15
            int r2 = r0.f3619d
            int r2 = F.W.a(r2)
            int r3 = r0.f3620e
            int r2 = r2 - r3
            r0.f3691f = r2
            goto L270
        L1f3:
            r23 = r8
        L1f5:
            r28 = r9
            r18 = r14
            r32 = r15
            r26 = 128(0x80, double:6.3E-322)
            goto L201
        L1fe:
            r23 = 7
            goto L1f5
        L201:
            int r2 = r0.f3619d
            int r2 = F.W.c(r2)
            long[] r3 = r0.f3616a
            int[] r5 = r0.f3617b
            int[] r6 = r0.f3618c
            int r7 = r0.f3619d
            r0.e(r2)
            long[] r2 = r0.f3616a
            int[] r8 = r0.f3617b
            int[] r9 = r0.f3618c
            int r10 = r0.f3619d
            r11 = r32
        L21c:
            if (r11 >= r7) goto L270
            int r12 = r11 >> 3
            r12 = r3[r12]
            r14 = r11 & 7
            int r14 = r14 << 3
            long r12 = r12 >> r14
            long r12 = r12 & r19
            int r12 = (r12 > r26 ? 1 : (r12 == r26 ? 0 : -1))
            if (r12 >= 0) goto L269
            r12 = r5[r11]
            int r13 = java.lang.Integer.hashCode(r12)
            int r13 = r13 * r21
            int r14 = r13 << 16
            r13 = r13 ^ r14
            int r14 = r13 >>> 7
            int r14 = r0.d(r14)
            r13 = r13 & 127(0x7f, float:1.78E-43)
            r15 = r2
            long r1 = (long) r13
            int r13 = r14 >> 3
            r16 = r14 & 7
            int r16 = r16 << 3
            r24 = r15[r13]
            r30 = r1
            long r1 = r19 << r16
            long r1 = ~r1
            long r1 = r24 & r1
            long r16 = r30 << r16
            long r1 = r1 | r16
            r15[r13] = r1
            int r13 = r14 + (-7)
            r13 = r13 & r10
            r16 = r10 & 7
            int r13 = r13 + r16
            int r13 = r13 >> 3
            r15[r13] = r1
            r8[r14] = r12
            r1 = r6[r11]
            r9[r14] = r1
            goto L26a
        L269:
            r15 = r2
        L26a:
            int r11 = r11 + 1
            r1 = r38
            r2 = r15
            goto L21c
        L270:
            int r2 = r0.d(r4)
        L274:
            int r1 = r0.f3620e
            int r1 = r1 + 1
            r0.f3620e = r1
            int r1 = r0.f3691f
            long[] r3 = r0.f3616a
            int r4 = r2 >> 3
            r5 = r3[r4]
            r7 = r2 & 7
            int r7 = r7 << 3
            long r8 = r5 >> r7
            long r8 = r8 & r19
            int r8 = (r8 > r26 ? 1 : (r8 == r26 ? 0 : -1))
            if (r8 != 0) goto L290
            r32 = r18
        L290:
            int r1 = r1 - r32
            r0.f3691f = r1
            int r1 = r0.f3619d
            long r8 = r19 << r7
            long r8 = ~r8
            long r5 = r5 & r8
            long r7 = r28 << r7
            long r5 = r5 | r7
            r3[r4] = r5
            int r4 = r2 + (-7)
            r4 = r4 & r1
            r1 = r1 & 7
            int r4 = r4 + r1
            int r1 = r4 >> 3
            r3[r1] = r5
            int r13 = ~r2
        L2aa:
            if (r13 >= 0) goto L2ad
            int r13 = ~r13
        L2ad:
            int[] r1 = r0.f3617b
            r1[r13] = r38
            int[] r0 = r0.f3618c
            r0[r13] = r39
            return
        L2b6:
            r22 = r7
            r32 = r15
            int r8 = r16 + 8
            int r6 = r6 + r8
            r6 = r6 & r5
            r1 = r38
            r3 = r21
            goto L18
    }
}
