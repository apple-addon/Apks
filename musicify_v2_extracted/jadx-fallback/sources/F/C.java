package F;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C extends F.AbstractC1105m {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3479e;

    public C(int r2) {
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
            r1.d(r2)
            return
        L12:
            java.lang.String r1 = "Capacity must be a positive value."
            E.a.l(r1)
            r1 = 0
            throw r1
    }

    public /* synthetic */ C(java.lang.Object r1) {
            r0 = this;
            r1 = 6
            r0.<init>(r1)
            return
    }

    public final boolean b(int r38) {
            r37 = this;
            r0 = r37
            r1 = r38
            int r2 = r0.f3648d
            int r3 = java.lang.Integer.hashCode(r1)
            r4 = -862048943(0xffffffffcc9e2d51, float:-8.293031E7)
            int r3 = r3 * r4
            int r5 = r3 << 16
            r3 = r3 ^ r5
            int r5 = r3 >>> 7
            r3 = r3 & 127(0x7f, float:1.78E-43)
            int r6 = r0.f3647c
            r7 = r5 & r6
            r9 = 0
        L1a:
            long[] r10 = r0.f3645a
            int r11 = r7 >> 3
            r12 = r7 & 7
            int r12 = r12 << 3
            r13 = r10[r11]
            long r13 = r13 >>> r12
            r15 = 1
            int r11 = r11 + r15
            r10 = r10[r11]
            int r16 = 64 - r12
            long r10 = r10 << r16
            r17 = r9
            r16 = 0
            long r8 = (long) r12
            long r8 = -r8
            r12 = 63
            long r8 = r8 >> r12
            long r8 = r8 & r10
            long r8 = r8 | r13
            long r10 = (long) r3
            r12 = 72340172838076673(0x101010101010101, double:7.748604185489348E-304)
            long r18 = r10 * r12
            r20 = r12
            long r12 = r8 ^ r18
            long r18 = r12 - r20
            long r12 = ~r12
            long r12 = r18 & r12
            r18 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r12 = r12 & r18
        L50:
            r20 = 0
            int r14 = (r12 > r20 ? 1 : (r12 == r20 ? 0 : -1))
            if (r14 == 0) goto L73
            int r14 = java.lang.Long.numberOfTrailingZeros(r12)
            int r14 = r14 >> 3
            int r14 = r14 + r7
            r14 = r14 & r6
            r22 = r4
            int[] r4 = r0.f3646b
            r4 = r4[r14]
            if (r4 != r1) goto L6a
            r29 = r15
            goto L28c
        L6a:
            r20 = 1
            long r20 = r12 - r20
            long r12 = r12 & r20
            r4 = r22
            goto L50
        L73:
            r22 = r4
            long r12 = ~r8
            r4 = 6
            long r12 = r12 << r4
            long r8 = r8 & r12
            long r8 = r8 & r18
            int r4 = (r8 > r20 ? 1 : (r8 == r20 ? 0 : -1))
            r8 = 8
            if (r4 == 0) goto L296
            int r3 = r0.c(r5)
            int r4 = r0.f3479e
            r20 = 255(0xff, double:1.26E-321)
            if (r4 != 0) goto L9f
            long[] r4 = r0.f3645a
            int r7 = r3 >> 3
            r23 = r4[r7]
            r4 = r3 & 7
            int r4 = r4 << 3
            long r23 = r23 >> r4
            long r23 = r23 & r20
            r25 = 254(0xfe, double:1.255E-321)
            int r4 = (r23 > r25 ? 1 : (r23 == r25 ? 0 : -1))
            if (r4 != 0) goto La7
        L9f:
            r29 = r15
            r17 = 7
            r23 = 128(0x80, double:6.3E-322)
            goto L254
        La7:
            int r3 = r0.f3647c
            if (r3 <= r8) goto L1df
            int r4 = r0.f3648d
            r9 = 7
            long r6 = (long) r4
            r23 = 32
            long r6 = r6 * r23
            long r3 = (long) r3
            r23 = 25
            long r3 = r3 * r23
            int r3 = java.lang.Long.compareUnsigned(r6, r3)
            if (r3 > 0) goto L1d8
            long[] r3 = r0.f3645a
            int r4 = r0.f3647c
            int[] r6 = r0.f3646b
            int r7 = r4 + 7
            int r7 = r7 >> 3
            r14 = r16
        Lca:
            if (r14 >= r7) goto Le9
            r23 = r3[r14]
            r27 = r8
            r17 = r9
            long r8 = r23 & r18
            r23 = 128(0x80, double:6.3E-322)
            long r12 = ~r8
            long r8 = r8 >>> r17
            long r12 = r12 + r8
            r8 = -72340172838076674(0xfefefefefefefefe, double:-5.3140103725178076E303)
            long r8 = r8 & r12
            r3[r14] = r8
            int r14 = r14 + 1
            r9 = r17
            r8 = r27
            goto Lca
        Le9:
            r27 = r8
            r17 = r9
            r23 = 128(0x80, double:6.3E-322)
            int r7 = p042bi.n.U(r3)
            int r8 = r7 + (-1)
            r12 = r3[r8]
            r18 = 72057594037927935(0xffffffffffffff, double:7.291122019556397E-304)
            long r12 = r12 & r18
            r28 = -72057594037927936(0xff00000000000000, double:-5.486124068793689E303)
            long r12 = r12 | r28
            r3[r8] = r12
            r8 = r3[r16]
            r3[r7] = r8
            r7 = r16
        L10a:
            if (r7 == r4) goto L1c9
            int r8 = r7 >> 3
            r12 = r3[r8]
            r9 = r7 & 7
            int r9 = r9 << 3
            long r12 = r12 >> r9
            long r12 = r12 & r20
            int r14 = (r12 > r23 ? 1 : (r12 == r23 ? 0 : -1))
            if (r14 != 0) goto L11e
        L11b:
            int r7 = r7 + 1
            goto L10a
        L11e:
            int r12 = (r12 > r25 ? 1 : (r12 == r25 ? 0 : -1))
            if (r12 == 0) goto L123
            goto L11b
        L123:
            r12 = r6[r7]
            int r12 = java.lang.Integer.hashCode(r12)
            int r12 = r12 * r22
            int r13 = r12 << 16
            r12 = r12 ^ r13
            int r13 = r12 >>> 7
            int r14 = r0.c(r13)
            r13 = r13 & r4
            int r28 = r14 - r13
            r28 = r28 & r4
            r29 = r15
            int r15 = r28 / 8
            int r13 = r7 - r13
            r13 = r13 & r4
            int r13 = r13 / 8
            r30 = -9223372036854775808
            if (r15 != r13) goto L169
            r12 = r12 & 127(0x7f, float:1.78E-43)
            long r12 = (long) r12
            r14 = r3[r8]
            r28 = r6
            r32 = r7
            long r6 = r20 << r9
            long r6 = ~r6
            long r6 = r6 & r14
            long r12 = r12 << r9
            long r6 = r6 | r12
            r3[r8] = r6
            int r6 = r3.length
            int r6 = r6 + (-1)
            r7 = r3[r16]
            long r7 = r7 & r18
            long r7 = r7 | r30
            r3[r6] = r7
            int r7 = r32 + 1
        L164:
            r6 = r28
            r15 = r29
            goto L10a
        L169:
            r28 = r6
            r32 = r7
            int r6 = r14 >> 3
            r33 = r3[r6]
            r7 = r14 & 7
            int r7 = r7 << 3
            long r35 = r33 >> r7
            long r35 = r35 & r20
            int r13 = (r35 > r23 ? 1 : (r35 == r23 ? 0 : -1))
            if (r13 != 0) goto L1a1
            r12 = r12 & 127(0x7f, float:1.78E-43)
            long r12 = (long) r12
            r15 = r6
            r35 = r7
            long r6 = r20 << r35
            long r6 = ~r6
            long r6 = r33 & r6
            long r12 = r12 << r35
            long r6 = r6 | r12
            r3[r15] = r6
            r6 = r3[r8]
            long r12 = r20 << r9
            long r12 = ~r12
            long r6 = r6 & r12
            long r12 = r23 << r9
            long r6 = r6 | r12
            r3[r8] = r6
            r6 = r28[r32]
            r28[r14] = r6
            r28[r32] = r16
            r7 = r32
            goto L1bb
        L1a1:
            r15 = r6
            r35 = r7
            r6 = r12 & 127(0x7f, float:1.78E-43)
            long r6 = (long) r6
            long r8 = r20 << r35
            long r8 = ~r8
            long r8 = r33 & r8
            long r6 = r6 << r35
            long r6 = r6 | r8
            r3[r15] = r6
            r6 = r28[r14]
            r7 = r28[r32]
            r28[r14] = r7
            r28[r32] = r6
            int r7 = r32 + (-1)
        L1bb:
            int r6 = r3.length
            int r6 = r6 + (-1)
            r8 = r3[r16]
            long r8 = r8 & r18
            long r8 = r8 | r30
            r3[r6] = r8
            int r7 = r7 + 1
            goto L164
        L1c9:
            r29 = r15
            int r3 = r0.f3647c
            int r3 = F.W.a(r3)
            int r4 = r0.f3648d
            int r3 = r3 - r4
            r0.f3479e = r3
            goto L250
        L1d8:
            r17 = r9
        L1da:
            r29 = r15
            r23 = 128(0x80, double:6.3E-322)
            goto L1e2
        L1df:
            r17 = 7
            goto L1da
        L1e2:
            int r3 = r0.f3647c
            int r3 = F.W.c(r3)
            long[] r4 = r0.f3645a
            int[] r6 = r0.f3646b
            int r7 = r0.f3647c
            r0.d(r3)
            long[] r3 = r0.f3645a
            int[] r8 = r0.f3646b
            int r9 = r0.f3647c
            r12 = r16
        L1f9:
            if (r12 >= r7) goto L250
            int r13 = r12 >> 3
            r13 = r4[r13]
            r15 = r12 & 7
            int r15 = r15 << 3
            long r13 = r13 >> r15
            long r13 = r13 & r20
            int r13 = (r13 > r23 ? 1 : (r13 == r23 ? 0 : -1))
            if (r13 >= 0) goto L245
            r13 = r6[r12]
            int r14 = java.lang.Integer.hashCode(r13)
            int r14 = r14 * r22
            int r15 = r14 << 16
            r14 = r14 ^ r15
            int r15 = r14 >>> 7
            int r15 = r0.c(r15)
            r14 = r14 & 127(0x7f, float:1.78E-43)
            r19 = r3
            r18 = r4
            long r3 = (long) r14
            int r14 = r15 >> 3
            r25 = r15 & 7
            int r25 = r25 << 3
            r26 = r19[r14]
            r30 = r3
            long r3 = r20 << r25
            long r3 = ~r3
            long r3 = r26 & r3
            long r25 = r30 << r25
            long r3 = r3 | r25
            r19[r14] = r3
            int r14 = r15 + (-7)
            r14 = r14 & r9
            r25 = r9 & 7
            int r14 = r14 + r25
            int r14 = r14 >> 3
            r19[r14] = r3
            r8[r15] = r13
            goto L249
        L245:
            r19 = r3
            r18 = r4
        L249:
            int r12 = r12 + 1
            r4 = r18
            r3 = r19
            goto L1f9
        L250:
            int r3 = r0.c(r5)
        L254:
            r14 = r3
            int r3 = r0.f3648d
            int r3 = r3 + 1
            r0.f3648d = r3
            int r3 = r0.f3479e
            long[] r4 = r0.f3645a
            int r5 = r14 >> 3
            r6 = r4[r5]
            r8 = r14 & 7
            int r8 = r8 << 3
            long r12 = r6 >> r8
            long r12 = r12 & r20
            int r9 = (r12 > r23 ? 1 : (r12 == r23 ? 0 : -1))
            if (r9 != 0) goto L272
            r9 = r29
            goto L274
        L272:
            r9 = r16
        L274:
            int r3 = r3 - r9
            r0.f3479e = r3
            int r3 = r0.f3647c
            long r12 = r20 << r8
            long r12 = ~r12
            long r6 = r6 & r12
            long r8 = r10 << r8
            long r6 = r6 | r8
            r4[r5] = r6
            int r5 = r14 + (-7)
            r5 = r5 & r3
            r3 = r3 & 7
            int r5 = r5 + r3
            int r3 = r5 >> 3
            r4[r3] = r6
        L28c:
            int[] r3 = r0.f3646b
            r3[r14] = r1
            int r0 = r0.f3648d
            if (r0 == r2) goto L295
            return r29
        L295:
            return r16
        L296:
            r27 = r8
            int r9 = r17 + 8
            int r7 = r7 + r9
            r7 = r7 & r6
            r4 = r22
            goto L1a
    }

    public final int c(int r10) {
            r9 = this;
            int r0 = r9.f3647c
            r10 = r10 & r0
            r1 = 0
        L4:
            long[] r2 = r9.f3645a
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

    public final void d(int r10) {
            r9 = this;
            if (r10 <= 0) goto Lc
            int r10 = F.W.d(r10)
            r0 = 7
            int r10 = java.lang.Math.max(r0, r10)
            goto Ld
        Lc:
            r10 = 0
        Ld:
            r9.f3647c = r10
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
            r9.f3645a = r0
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
            int r0 = r9.f3647c
            int r0 = F.W.a(r0)
            int r1 = r9.f3648d
            int r0 = r0 - r1
            r9.f3479e = r0
            int[] r10 = new int[r10]
            r9.f3646b = r10
            return
    }

    public final boolean e(int r19) {
            r18 = this;
            r0 = r18
            int r1 = java.lang.Integer.hashCode(r19)
            r2 = -862048943(0xffffffffcc9e2d51, float:-8.293031E7)
            int r1 = r1 * r2
            int r2 = r1 << 16
            r1 = r1 ^ r2
            r2 = r1 & 127(0x7f, float:1.78E-43)
            int r3 = r0.f3647c
            int r1 = r1 >>> 7
            r1 = r1 & r3
            r4 = 0
            r5 = r4
        L16:
            long[] r6 = r0.f3645a
            int r7 = r1 >> 3
            r8 = r1 & 7
            int r8 = r8 << 3
            r9 = r6[r7]
            long r9 = r9 >>> r8
            r11 = 1
            int r7 = r7 + r11
            r6 = r6[r7]
            int r12 = 64 - r8
            long r6 = r6 << r12
            long r12 = (long) r8
            long r12 = -r12
            r8 = 63
            long r12 = r12 >> r8
            long r6 = r6 & r12
            long r6 = r6 | r9
            long r8 = (long) r2
            r12 = 72340172838076673(0x101010101010101, double:7.748604185489348E-304)
            long r8 = r8 * r12
            long r8 = r8 ^ r6
            long r12 = r8 - r12
            long r8 = ~r8
            long r8 = r8 & r12
            r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r8 = r8 & r12
        L41:
            r14 = 0
            int r10 = (r8 > r14 ? 1 : (r8 == r14 ? 0 : -1))
            if (r10 == 0) goto L5f
            int r10 = java.lang.Long.numberOfTrailingZeros(r8)
            int r10 = r10 >> 3
            int r10 = r10 + r1
            r10 = r10 & r3
            int[] r14 = r0.f3646b
            r14 = r14[r10]
            r15 = r19
            if (r14 != r15) goto L58
            goto L69
        L58:
            r16 = 1
            long r16 = r8 - r16
            long r8 = r8 & r16
            goto L41
        L5f:
            long r8 = ~r6
            r10 = 6
            long r8 = r8 << r10
            long r6 = r6 & r8
            long r6 = r6 & r12
            int r6 = (r6 > r14 ? 1 : (r6 == r14 ? 0 : -1))
            if (r6 == 0) goto L72
            r10 = -1
        L69:
            if (r10 < 0) goto L6c
            r4 = r11
        L6c:
            if (r4 == 0) goto L71
            r0.f(r10)
        L71:
            return r4
        L72:
            int r5 = r5 + 8
            int r1 = r1 + r5
            r1 = r1 & r3
            goto L16
    }

    public final void f(int r8) {
            r7 = this;
            int r0 = r7.f3648d
            int r0 = r0 + (-1)
            r7.f3648d = r0
            long[] r0 = r7.f3645a
            int r7 = r7.f3647c
            int r1 = r8 >> 3
            r2 = r8 & 7
            int r2 = r2 << 3
            r3 = r0[r1]
            r5 = 255(0xff, double:1.26E-321)
            long r5 = r5 << r2
            long r5 = ~r5
            long r3 = r3 & r5
            r5 = 254(0xfe, double:1.255E-321)
            long r5 = r5 << r2
            long r2 = r3 | r5
            r0[r1] = r2
            int r8 = r8 + (-7)
            r8 = r8 & r7
            r7 = r7 & 7
            int r8 = r8 + r7
            int r7 = r8 >> 3
            r0[r7] = r2
            return
    }
}
