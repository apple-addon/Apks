package F;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class G<K> extends F.N<K> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3482f;

    public G() {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            return
    }

    public G(int r2) {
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

    public /* synthetic */ G(java.lang.Object r1) {
            r0 = this;
            r1 = 6
            r0.<init>(r1)
            return
    }

    public final void c() {
            r10 = this;
            r0 = 0
            r10.f3524e = r0
            long[] r1 = r10.f3520a
            long[] r2 = F.W.f3552a
            if (r1 == r2) goto L25
            r2 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            p242la.C5335f0.x(r1, r2)
            long[] r1 = r10.f3520a
            int r2 = r10.f3523d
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
            java.lang.Object[] r1 = r10.f3521b
            r2 = 0
            int r3 = r10.f3523d
            p242la.C5335f0.v(r1, r2, r0, r3)
            int r0 = r10.f3523d
            int r0 = F.W.a(r0)
            int r1 = r10.f3524e
            int r0 = r0 - r1
            r10.f3482f = r0
            return
    }

    public final int d(int r10) {
            r9 = this;
            int r0 = r9.f3523d
            r10 = r10 & r0
            r1 = 0
        L4:
            long[] r2 = r9.f3520a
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

    public final int e(K r36) {
            r35 = this;
            r0 = r35
            r1 = r36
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
            int r6 = r0.f3523d
            r7 = r5 & r6
            r8 = 0
        L1c:
            long[] r9 = r0.f3520a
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
            java.lang.Object[] r4 = r0.f3521b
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
            if (r2 == 0) goto L2ab
            int r1 = r0.d(r5)
            int r2 = r0.f3482f
            r8 = 255(0xff, double:1.26E-321)
            if (r2 != 0) goto L9f
            long[] r2 = r0.f3520a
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
            r36 = 7
            r18 = 128(0x80, double:6.3E-322)
            goto L275
        La9:
            int r1 = r0.f3523d
            if (r1 <= r3) goto L1f8
            int r2 = r0.f3524e
            r10 = r3
            r36 = 7
            long r3 = (long) r2
            r17 = 32
            long r3 = r3 * r17
            long r1 = (long) r1
            r17 = 25
            long r1 = r1 * r17
            int r1 = java.lang.Long.compareUnsigned(r3, r1)
            if (r1 > 0) goto L1f1
            long[] r1 = r0.f3520a
            int r2 = r0.f3523d
            java.lang.Object[] r3 = r0.f3521b
            int[] r4 = r0.f3522c
            int r17 = r2 + 7
            r18 = 128(0x80, double:6.3E-322)
            int r6 = r17 >> 3
            r7 = r15
        Ld1:
            if (r7 >= r6) goto Lf0
            r23 = r1[r7]
            r25 = r8
            long r8 = r23 & r13
            r23 = r11
            r12 = r10
            long r10 = ~r8
            long r8 = r8 >>> r36
            long r10 = r10 + r8
            r8 = -72340172838076674(0xfefefefefefefefe, double:-5.3140103725178076E303)
            long r8 = r8 & r10
            r1[r7] = r8
            int r7 = r7 + 1
            r10 = r12
            r11 = r23
            r8 = r25
            goto Ld1
        Lf0:
            r25 = r8
            r23 = r11
            r12 = r10
            int r6 = p042bi.n.U(r1)
            int r7 = r6 + (-1)
            r8 = r1[r7]
            r10 = 72057594037927935(0xffffffffffffff, double:7.291122019556397E-304)
            long r8 = r8 & r10
            r13 = -72057594037927936(0xff00000000000000, double:-5.486124068793689E303)
            long r8 = r8 | r13
            r1[r7] = r8
            r7 = r1[r15]
            r1[r6] = r7
            r6 = r15
        L10d:
            if (r6 == r2) goto L1e4
            int r7 = r6 >> 3
            r8 = r1[r7]
            r13 = r6 & 7
            int r13 = r13 << 3
            long r8 = r8 >> r13
            long r8 = r8 & r25
            int r14 = (r8 > r18 ? 1 : (r8 == r18 ? 0 : -1))
            if (r14 != 0) goto L121
        L11e:
            int r6 = r6 + 1
            goto L10d
        L121:
            int r8 = (r8 > r21 ? 1 : (r8 == r21 ? 0 : -1))
            if (r8 == 0) goto L126
            goto L11e
        L126:
            r8 = r3[r6]
            if (r8 == 0) goto L12f
            int r8 = r8.hashCode()
            goto L130
        L12f:
            r8 = r15
        L130:
            int r8 = r8 * r20
            int r9 = r8 << 16
            r8 = r8 ^ r9
            int r9 = r8 >>> 7
            int r14 = r0.d(r9)
            r9 = r9 & r2
            int r17 = r14 - r9
            r17 = r17 & r2
            r27 = r10
            int r10 = r17 / 8
            int r9 = r6 - r9
            r9 = r9 & r2
            int r9 = r9 / r12
            r29 = -9223372036854775808
            if (r10 != r9) goto L170
            r8 = r8 & 127(0x7f, float:1.78E-43)
            long r8 = (long) r8
            r10 = r1[r7]
            r17 = r12
            r31 = r13
            long r12 = r25 << r31
            long r12 = ~r12
            long r10 = r10 & r12
            long r8 = r8 << r31
            long r8 = r8 | r10
            r1[r7] = r8
            int r7 = r1.length
            int r7 = r7 + (-1)
            r8 = r1[r15]
            long r8 = r8 & r27
            long r8 = r8 | r29
            r1[r7] = r8
            int r6 = r6 + 1
            r12 = r17
            r10 = r27
            goto L10d
        L170:
            r17 = r12
            r31 = r13
            int r9 = r14 >> 3
            r10 = r1[r9]
            r12 = r14 & 7
            int r12 = r12 << 3
            long r32 = r10 >> r12
            long r32 = r32 & r25
            int r13 = (r32 > r18 ? 1 : (r32 == r18 ? 0 : -1))
            if (r13 != 0) goto L1ae
            r8 = r8 & 127(0x7f, float:1.78E-43)
            r13 = r2
            r32 = r3
            long r2 = (long) r8
            r33 = r2
            long r2 = r25 << r12
            long r2 = ~r2
            long r2 = r2 & r10
            long r10 = r33 << r12
            long r2 = r2 | r10
            r1[r9] = r2
            r2 = r1[r7]
            long r8 = r25 << r31
            long r8 = ~r8
            long r2 = r2 & r8
            long r8 = r18 << r31
            long r2 = r2 | r8
            r1[r7] = r2
            r2 = r32[r6]
            r32[r14] = r2
            r2 = 0
            r32[r6] = r2
            r2 = r4[r6]
            r4[r14] = r2
            r4[r6] = r15
            goto L1ce
        L1ae:
            r13 = r2
            r32 = r3
            r2 = r8 & 127(0x7f, float:1.78E-43)
            long r2 = (long) r2
            long r7 = r25 << r12
            long r7 = ~r7
            long r7 = r7 & r10
            long r2 = r2 << r12
            long r2 = r2 | r7
            r1[r9] = r2
            r2 = r32[r14]
            r3 = r32[r6]
            r32[r14] = r3
            r32[r6] = r2
            r2 = r4[r14]
            r3 = r4[r6]
            r4[r14] = r3
            r4[r6] = r2
            int r6 = r6 + (-1)
        L1ce:
            int r2 = r1.length
            int r2 = r2 + (-1)
            r7 = r1[r15]
            long r7 = r7 & r27
            long r7 = r7 | r29
            r1[r2] = r7
            int r6 = r6 + 1
            r2 = r13
            r12 = r17
            r10 = r27
            r3 = r32
            goto L10d
        L1e4:
            int r1 = r0.f3523d
            int r1 = F.W.a(r1)
            int r2 = r0.f3524e
            int r1 = r1 - r2
            r0.f3482f = r1
            goto L271
        L1f1:
            r25 = r8
            r23 = r11
            r18 = 128(0x80, double:6.3E-322)
            goto L1fb
        L1f8:
            r36 = 7
            goto L1f1
        L1fb:
            int r1 = r0.f3523d
            int r1 = F.W.c(r1)
            long[] r2 = r0.f3520a
            java.lang.Object[] r3 = r0.f3521b
            int[] r4 = r0.f3522c
            int r6 = r0.f3523d
            r0.f(r1)
            long[] r1 = r0.f3520a
            java.lang.Object[] r7 = r0.f3521b
            int[] r8 = r0.f3522c
            int r9 = r0.f3523d
            r10 = r15
        L215:
            if (r10 >= r6) goto L271
            int r11 = r10 >> 3
            r11 = r2[r11]
            r13 = r10 & 7
            int r13 = r13 << 3
            long r11 = r11 >> r13
            long r11 = r11 & r25
            int r11 = (r11 > r18 ? 1 : (r11 == r18 ? 0 : -1))
            if (r11 >= 0) goto L268
            r11 = r3[r10]
            if (r11 == 0) goto L22f
            int r12 = r11.hashCode()
            goto L230
        L22f:
            r12 = r15
        L230:
            int r12 = r12 * r20
            int r13 = r12 << 16
            r12 = r12 ^ r13
            int r13 = r12 >>> 7
            int r13 = r0.d(r13)
            r12 = r12 & 127(0x7f, float:1.78E-43)
            r17 = r1
            r14 = r2
            long r1 = (long) r12
            int r12 = r13 >> 3
            r21 = r13 & 7
            int r21 = r21 << 3
            r27 = r17[r12]
            r29 = r1
            long r1 = r25 << r21
            long r1 = ~r1
            long r1 = r27 & r1
            long r21 = r29 << r21
            long r1 = r1 | r21
            r17[r12] = r1
            int r12 = r13 + (-7)
            r12 = r12 & r9
            r21 = r9 & 7
            int r12 = r12 + r21
            int r12 = r12 >> 3
            r17[r12] = r1
            r7[r13] = r11
            r1 = r4[r10]
            r8[r13] = r1
            goto L26b
        L268:
            r17 = r1
            r14 = r2
        L26b:
            int r10 = r10 + 1
            r2 = r14
            r1 = r17
            goto L215
        L271:
            int r1 = r0.d(r5)
        L275:
            int r2 = r0.f3524e
            int r2 = r2 + 1
            r0.f3524e = r2
            int r2 = r0.f3482f
            long[] r3 = r0.f3520a
            int r4 = r1 >> 3
            r5 = r3[r4]
            r7 = r1 & 7
            int r7 = r7 << 3
            long r8 = r5 >> r7
            long r8 = r8 & r25
            int r8 = (r8 > r18 ? 1 : (r8 == r18 ? 0 : -1))
            if (r8 != 0) goto L291
            r15 = r16
        L291:
            int r2 = r2 - r15
            r0.f3482f = r2
            int r0 = r0.f3523d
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
            int r0 = ~r1
            return r0
        L2ab:
            r17 = r3
            int r8 = r8 + 8
            int r7 = r7 + r8
            r7 = r7 & r6
            r3 = r19
            r4 = r20
            goto L1c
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
            r9.f3523d = r10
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
            r9.f3520a = r0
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
            int r0 = r9.f3523d
            int r0 = F.W.a(r0)
            int r1 = r9.f3524e
            int r0 = r0 - r1
            r9.f3482f = r0
            java.lang.Object[] r0 = new java.lang.Object[r10]
            r9.f3521b = r0
            int[] r10 = new int[r10]
            r9.f3522c = r10
            return
    }

    public final void g(int r9) {
            r8 = this;
            int r0 = r8.f3524e
            int r0 = r0 + (-1)
            r8.f3524e = r0
            long[] r0 = r8.f3520a
            int r1 = r8.f3523d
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
            java.lang.Object[] r8 = r8.f3521b
            r0 = 0
            r8[r9] = r0
            return
    }

    public final void h(int r3, java.lang.Object r4) {
            r2 = this;
            int r0 = r2.e(r4)
            if (r0 >= 0) goto L7
            int r0 = ~r0
        L7:
            java.lang.Object[] r1 = r2.f3521b
            r1[r0] = r4
            int[] r2 = r2.f3522c
            r2[r0] = r3
            return
    }
}
