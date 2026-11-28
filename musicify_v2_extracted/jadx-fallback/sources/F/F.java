package F;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class F extends F.AbstractC1110s {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3481e;

    public F(int r1) {
            r0 = this;
            r0.<init>()
            if (r1 < 0) goto Ld
            int r1 = F.W.e(r1)
            r0.c(r1)
            return
        Ld:
            java.lang.String r0 = "Capacity must be a positive value."
            E.a.l(r0)
            r0 = 0
            throw r0
    }

    public final int b(int r10) {
            r9 = this;
            int r0 = r9.f3671c
            r10 = r10 & r0
            r1 = 0
        L4:
            long[] r2 = r9.f3669a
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

    public final void c(int r10) {
            r9 = this;
            if (r10 <= 0) goto Lc
            int r10 = F.W.d(r10)
            r0 = 7
            int r10 = java.lang.Math.max(r0, r10)
            goto Ld
        Lc:
            r10 = 0
        Ld:
            r9.f3671c = r10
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
            r9.f3669a = r0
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
            int r0 = r9.f3671c
            int r0 = F.W.a(r0)
            int r1 = r9.f3672d
            int r0 = r0 - r1
            r9.f3481e = r0
            long[] r10 = new long[r10]
            r9.f3670b = r10
            return
    }

    public final void d(long r39) {
            r38 = this;
            r0 = r38
            int r1 = java.lang.Long.hashCode(r39)
            r2 = -862048943(0xffffffffcc9e2d51, float:-8.293031E7)
            int r1 = r1 * r2
            int r3 = r1 << 16
            r1 = r1 ^ r3
            int r3 = r1 >>> 7
            r1 = r1 & 127(0x7f, float:1.78E-43)
            int r4 = r0.f3671c
            r5 = r3 & r4
            r7 = 0
        L16:
            long[] r8 = r0.f3669a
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
            long[] r2 = r0.f3670b
            r20 = r2[r16]
            int r2 = (r20 > r39 ? 1 : (r20 == r39 ? 0 : -1))
            if (r2 != 0) goto L62
            goto L28c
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
            if (r2 == 0) goto L291
            int r1 = r0.b(r3)
            int r2 = r0.f3481e
            r20 = 255(0xff, double:1.26E-321)
            if (r2 != 0) goto L96
            long[] r2 = r0.f3669a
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
            r26 = r10
            r23 = r12
            r35 = r13
            r18 = 7
            r28 = 128(0x80, double:6.3E-322)
            goto L254
        La2:
            int r1 = r0.f3671c
            if (r1 <= r6) goto L1e4
            int r2 = r0.f3672d
            r9 = 7
            long r4 = (long) r2
            r22 = 32
            long r4 = r4 * r22
            long r1 = (long) r1
            r22 = 25
            long r1 = r1 * r22
            int r1 = java.lang.Long.compareUnsigned(r4, r1)
            if (r1 > 0) goto L1d9
            long[] r1 = r0.f3669a
            int r2 = r0.f3671c
            long[] r4 = r0.f3670b
            int r5 = r2 + 7
            int r5 = r5 >> 3
            r22 = r6
            r6 = r12
        Lc6:
            if (r6 >= r5) goto Le2
            r26 = r1[r6]
            r28 = 128(0x80, double:6.3E-322)
            long r7 = r26 & r14
            r26 = r10
            r11 = r9
            long r9 = ~r7
            long r7 = r7 >>> r11
            long r9 = r9 + r7
            r7 = -72340172838076674(0xfefefefefefefefe, double:-5.3140103725178076E303)
            long r7 = r7 & r9
            r1[r6] = r7
            int r6 = r6 + 1
            r9 = r11
            r10 = r26
            goto Lc6
        Le2:
            r26 = r10
            r28 = 128(0x80, double:6.3E-322)
            r11 = r9
            int r5 = p042bi.n.U(r1)
            int r6 = r5 + (-1)
            r7 = r1[r6]
            r9 = 72057594037927935(0xffffffffffffff, double:7.291122019556397E-304)
            long r7 = r7 & r9
            r14 = -72057594037927936(0xff00000000000000, double:-5.486124068793689E303)
            long r7 = r7 | r14
            r1[r6] = r7
            r6 = r1[r12]
            r1[r5] = r6
            r5 = r12
        Lff:
            if (r5 == r2) goto L1c6
            int r6 = r5 >> 3
            r7 = r1[r6]
            r14 = r5 & 7
            int r14 = r14 << 3
            long r7 = r7 >> r14
            long r7 = r7 & r20
            int r15 = (r7 > r28 ? 1 : (r7 == r28 ? 0 : -1))
            if (r15 != 0) goto L113
        L110:
            int r5 = r5 + 1
            goto Lff
        L113:
            int r7 = (r7 > r24 ? 1 : (r7 == r24 ? 0 : -1))
            if (r7 == 0) goto L118
            goto L110
        L118:
            r7 = r4[r5]
            int r7 = java.lang.Long.hashCode(r7)
            int r7 = r7 * r19
            int r8 = r7 << 16
            r7 = r7 ^ r8
            int r8 = r7 >>> 7
            int r15 = r0.b(r8)
            r8 = r8 & r2
            int r18 = r15 - r8
            r18 = r18 & r2
            r30 = r9
            int r9 = r18 / 8
            int r8 = r5 - r8
            r8 = r8 & r2
            int r8 = r8 / 8
            r32 = -9223372036854775808
            if (r9 != r8) goto L15f
            r7 = r7 & 127(0x7f, float:1.78E-43)
            long r7 = (long) r7
            r9 = r1[r6]
            r18 = r11
            r23 = r12
            long r11 = r20 << r14
            long r11 = ~r11
            long r9 = r9 & r11
            long r7 = r7 << r14
            long r7 = r7 | r9
            r1[r6] = r7
            int r6 = r1.length
            int r6 = r6 - r13
            r7 = r1[r23]
            long r7 = r7 & r30
            long r7 = r7 | r32
            r1[r6] = r7
            int r5 = r5 + 1
            r11 = r18
            r12 = r23
            r9 = r30
            goto Lff
        L15f:
            r18 = r11
            r23 = r12
            int r8 = r15 >> 3
            r9 = r1[r8]
            r11 = r15 & 7
            int r11 = r11 << 3
            long r34 = r9 >> r11
            long r34 = r34 & r20
            int r12 = (r34 > r28 ? 1 : (r34 == r28 ? 0 : -1))
            if (r12 != 0) goto L198
            r7 = r7 & 127(0x7f, float:1.78E-43)
            r12 = r13
            r34 = r14
            long r13 = (long) r7
            r35 = r12
            r36 = r13
            long r12 = r20 << r11
            long r12 = ~r12
            long r9 = r9 & r12
            long r11 = r36 << r11
            long r9 = r9 | r11
            r1[r8] = r9
            r7 = r1[r6]
            long r9 = r20 << r34
            long r9 = ~r9
            long r7 = r7 & r9
            long r9 = r28 << r34
            long r7 = r7 | r9
            r1[r6] = r7
            r6 = r4[r5]
            r4[r15] = r6
            r4[r5] = r16
            goto L1af
        L198:
            r35 = r13
            r6 = r7 & 127(0x7f, float:1.78E-43)
            long r6 = (long) r6
            long r12 = r20 << r11
            long r12 = ~r12
            long r9 = r9 & r12
            long r6 = r6 << r11
            long r6 = r6 | r9
            r1[r8] = r6
            r6 = r4[r15]
            r8 = r4[r5]
            r4[r15] = r8
            r4[r5] = r6
            int r5 = r5 + (-1)
        L1af:
            int r6 = r1.length
            int r6 = r6 + (-1)
            r7 = r1[r23]
            long r7 = r7 & r30
            long r7 = r7 | r32
            r1[r6] = r7
            int r5 = r5 + 1
            r11 = r18
            r12 = r23
            r9 = r30
            r13 = r35
            goto Lff
        L1c6:
            r18 = r11
            r23 = r12
            r35 = r13
            int r1 = r0.f3671c
            int r1 = F.W.a(r1)
            int r2 = r0.f3672d
            int r1 = r1 - r2
            r0.f3481e = r1
            goto L250
        L1d9:
            r18 = r9
        L1db:
            r26 = r10
            r23 = r12
            r35 = r13
            r28 = 128(0x80, double:6.3E-322)
            goto L1e7
        L1e4:
            r18 = 7
            goto L1db
        L1e7:
            int r1 = r0.f3671c
            int r1 = F.W.c(r1)
            long[] r2 = r0.f3669a
            long[] r4 = r0.f3670b
            int r5 = r0.f3671c
            r0.c(r1)
            long[] r1 = r0.f3669a
            long[] r6 = r0.f3670b
            int r7 = r0.f3671c
            r8 = r23
        L1fe:
            if (r8 >= r5) goto L250
            int r9 = r8 >> 3
            r9 = r2[r9]
            r11 = r8 & 7
            int r11 = r11 << 3
            long r9 = r9 >> r11
            long r9 = r9 & r20
            int r9 = (r9 > r28 ? 1 : (r9 == r28 ? 0 : -1))
            if (r9 >= 0) goto L245
            r9 = r4[r8]
            int r11 = java.lang.Long.hashCode(r9)
            int r11 = r11 * r19
            int r12 = r11 << 16
            r11 = r11 ^ r12
            int r12 = r11 >>> 7
            int r12 = r0.b(r12)
            r11 = r11 & 127(0x7f, float:1.78E-43)
            long r13 = (long) r11
            int r11 = r12 >> 3
            r15 = r12 & 7
            int r15 = r15 << 3
            r16 = r1[r11]
            r24 = r1
            r22 = r2
            long r1 = r20 << r15
            long r1 = ~r1
            long r1 = r16 & r1
            long r13 = r13 << r15
            long r1 = r1 | r13
            r24[r11] = r1
            int r11 = r12 + (-7)
            r11 = r11 & r7
            r13 = r7 & 7
            int r11 = r11 + r13
            int r11 = r11 >> 3
            r24[r11] = r1
            r6[r12] = r9
            goto L249
        L245:
            r24 = r1
            r22 = r2
        L249:
            int r8 = r8 + 1
            r2 = r22
            r1 = r24
            goto L1fe
        L250:
            int r1 = r0.b(r3)
        L254:
            r16 = r1
            int r1 = r0.f3672d
            int r1 = r1 + 1
            r0.f3672d = r1
            int r1 = r0.f3481e
            long[] r2 = r0.f3669a
            int r3 = r16 >> 3
            r4 = r2[r3]
            r6 = r16 & 7
            int r6 = r6 << 3
            long r7 = r4 >> r6
            long r7 = r7 & r20
            int r7 = (r7 > r28 ? 1 : (r7 == r28 ? 0 : -1))
            if (r7 != 0) goto L271
            goto L273
        L271:
            r35 = r23
        L273:
            int r1 = r1 - r35
            r0.f3481e = r1
            int r1 = r0.f3671c
            long r7 = r20 << r6
            long r7 = ~r7
            long r4 = r4 & r7
            long r6 = r26 << r6
            long r4 = r4 | r6
            r2[r3] = r4
            int r3 = r16 + (-7)
            r3 = r3 & r1
            r1 = r1 & 7
            int r3 = r3 + r1
            int r1 = r3 >> 3
            r2[r1] = r4
        L28c:
            long[] r0 = r0.f3670b
            r0[r16] = r39
            return
        L291:
            r22 = r6
            r23 = r12
            int r7 = r18 + 8
            int r5 = r5 + r7
            r5 = r5 & r4
            r2 = r19
            goto L16
    }

    public final void e(long r14) {
            r13 = this;
            int r0 = java.lang.Long.hashCode(r14)
            r1 = -862048943(0xffffffffcc9e2d51, float:-8.293031E7)
            int r0 = r0 * r1
            int r1 = r0 << 16
            r0 = r0 ^ r1
            r1 = r0 & 127(0x7f, float:1.78E-43)
            int r2 = r13.f3671c
            int r0 = r0 >>> 7
            r0 = r0 & r2
            r3 = 0
        L13:
            long[] r4 = r13.f3669a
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
            long[] r11 = r13.f3670b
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
            if (r4 == 0) goto L91
            r10 = -1
        L65:
            if (r10 < 0) goto L90
            int r14 = r13.f3672d
            int r14 = r14 + (-1)
            r13.f3672d = r14
            long[] r14 = r13.f3669a
            int r13 = r13.f3671c
            int r15 = r10 >> 3
            r0 = r10 & 7
            int r0 = r0 << 3
            r1 = r14[r15]
            r3 = 255(0xff, double:1.26E-321)
            long r3 = r3 << r0
            long r3 = ~r3
            long r1 = r1 & r3
            r3 = 254(0xfe, double:1.255E-321)
            long r3 = r3 << r0
            long r0 = r1 | r3
            r14[r15] = r0
            int r10 = r10 + (-7)
            r15 = r10 & r13
            r13 = r13 & 7
            int r15 = r15 + r13
            int r13 = r15 >> 3
            r14[r13] = r0
        L90:
            return
        L91:
            int r3 = r3 + 8
            int r0 = r0 + r3
            r0 = r0 & r2
            goto L13
    }
}
