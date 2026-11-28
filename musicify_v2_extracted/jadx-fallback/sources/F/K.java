package F;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class K<K, V> extends F.V<K, V> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3503f;

    public K() {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            return
    }

    public K(int r2) {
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
            r1.j(r2)
            return
        L12:
            java.lang.String r1 = "Capacity must be a positive value."
            E.a.l(r1)
            r1 = 0
            throw r1
    }

    public /* synthetic */ K(java.lang.Object r1) {
            r0 = this;
            r1 = 6
            r0.<init>(r1)
            return
    }

    public final void g() {
            r10 = this;
            r0 = 0
            r10.f3551e = r0
            long[] r1 = r10.f3547a
            long[] r2 = F.W.f3552a
            if (r1 == r2) goto L25
            r2 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            p242la.C5335f0.x(r1, r2)
            long[] r1 = r10.f3547a
            int r2 = r10.f3550d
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
            java.lang.Object[] r1 = r10.f3549c
            int r2 = r10.f3550d
            r3 = 0
            p242la.C5335f0.v(r1, r3, r0, r2)
            java.lang.Object[] r1 = r10.f3548b
            int r2 = r10.f3550d
            p242la.C5335f0.v(r1, r3, r0, r2)
            int r0 = r10.f3550d
            int r0 = F.W.a(r0)
            int r1 = r10.f3551e
            int r0 = r0 - r1
            r10.f3503f = r0
            return
    }

    public final int h(int r10) {
            r9 = this;
            int r0 = r9.f3550d
            r10 = r10 & r0
            r1 = 0
        L4:
            long[] r2 = r9.f3547a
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

    public final int i(K r32) {
            r31 = this;
            r0 = r31
            r1 = r32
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
            int r6 = r0.f3550d
            r7 = r5 & r6
            r8 = 0
        L1c:
            long[] r9 = r0.f3547a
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
            java.lang.Object[] r4 = r0.f3548b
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
            if (r2 == 0) goto L29a
            int r1 = r0.h(r5)
            int r2 = r0.f3503f
            r8 = 255(0xff, double:1.26E-321)
            if (r2 != 0) goto L9f
            long[] r2 = r0.f3547a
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
            r32 = 7
            r18 = 128(0x80, double:6.3E-322)
            goto L264
        La9:
            int r1 = r0.f3550d
            if (r1 <= r3) goto L1e7
            int r2 = r0.f3551e
            r10 = r3
            r32 = 7
            long r3 = (long) r2
            r17 = 32
            long r3 = r3 * r17
            long r1 = (long) r1
            r17 = 25
            long r1 = r1 * r17
            int r1 = java.lang.Long.compareUnsigned(r3, r1)
            if (r1 > 0) goto L1e0
            long[] r1 = r0.f3547a
            int r2 = r0.f3550d
            java.lang.Object[] r3 = r0.f3548b
            java.lang.Object[] r4 = r0.f3549c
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
            long r8 = r8 >>> r32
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
            r10 = -72057594037927936(0xff00000000000000, double:-5.486124068793689E303)
            long r8 = r8 | r10
            r1[r7] = r8
            r7 = r1[r15]
            r1[r6] = r7
            r6 = r15
        L10d:
            if (r6 == r2) goto L1d3
            int r7 = r6 >> 3
            r8 = r1[r7]
            r10 = r6 & 7
            int r10 = r10 << 3
            long r8 = r8 >> r10
            long r8 = r8 & r25
            int r11 = (r8 > r18 ? 1 : (r8 == r18 ? 0 : -1))
            if (r11 != 0) goto L121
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
            int r11 = r0.h(r9)
            r9 = r9 & r2
            int r13 = r11 - r9
            r13 = r13 & r2
            int r13 = r13 / r12
            int r9 = r6 - r9
            r9 = r9 & r2
            int r9 = r9 / r12
            if (r13 != r9) goto L164
            r8 = r8 & 127(0x7f, float:1.78E-43)
            long r8 = (long) r8
            r13 = r1[r7]
            r17 = r12
            r27 = r13
            long r12 = r25 << r10
            long r11 = ~r12
            long r11 = r27 & r11
            long r8 = r8 << r10
            long r8 = r8 | r11
            r1[r7] = r8
            int r7 = r1.length
            int r7 = r7 + (-1)
            r8 = r1[r15]
            r1[r7] = r8
            int r6 = r6 + 1
            r12 = r17
            goto L10d
        L164:
            r17 = r12
            int r9 = r11 >> 3
            r12 = r1[r9]
            r14 = r11 & 7
            int r14 = r14 << 3
            long r27 = r12 >> r14
            long r27 = r27 & r25
            int r27 = (r27 > r18 ? 1 : (r27 == r18 ? 0 : -1))
            if (r27 != 0) goto L1a1
            r8 = r8 & 127(0x7f, float:1.78E-43)
            r27 = r2
            r28 = r3
            long r2 = (long) r8
            r29 = r2
            long r2 = r25 << r14
            long r2 = ~r2
            long r2 = r2 & r12
            long r12 = r29 << r14
            long r2 = r2 | r12
            r1[r9] = r2
            r2 = r1[r7]
            long r8 = r25 << r10
            long r8 = ~r8
            long r2 = r2 & r8
            long r8 = r18 << r10
            long r2 = r2 | r8
            r1[r7] = r2
            r2 = r28[r6]
            r28[r11] = r2
            r2 = 0
            r28[r6] = r2
            r3 = r4[r6]
            r4[r11] = r3
            r4[r6] = r2
            goto L1c2
        L1a1:
            r27 = r2
            r28 = r3
            r2 = r8 & 127(0x7f, float:1.78E-43)
            long r2 = (long) r2
            long r7 = r25 << r14
            long r7 = ~r7
            long r7 = r7 & r12
            long r2 = r2 << r14
            long r2 = r2 | r7
            r1[r9] = r2
            r2 = r28[r11]
            r3 = r28[r6]
            r28[r11] = r3
            r28[r6] = r2
            r2 = r4[r11]
            r3 = r4[r6]
            r4[r11] = r3
            r4[r6] = r2
            int r6 = r6 + (-1)
        L1c2:
            int r2 = r1.length
            int r2 = r2 + (-1)
            r7 = r1[r15]
            r1[r2] = r7
            int r6 = r6 + 1
            r12 = r17
            r2 = r27
            r3 = r28
            goto L10d
        L1d3:
            int r1 = r0.f3550d
            int r1 = F.W.a(r1)
            int r2 = r0.f3551e
            int r1 = r1 - r2
            r0.f3503f = r1
            goto L260
        L1e0:
            r25 = r8
            r23 = r11
            r18 = 128(0x80, double:6.3E-322)
            goto L1ea
        L1e7:
            r32 = 7
            goto L1e0
        L1ea:
            int r1 = r0.f3550d
            int r1 = F.W.c(r1)
            long[] r2 = r0.f3547a
            java.lang.Object[] r3 = r0.f3548b
            java.lang.Object[] r4 = r0.f3549c
            int r6 = r0.f3550d
            r0.j(r1)
            long[] r1 = r0.f3547a
            java.lang.Object[] r7 = r0.f3548b
            java.lang.Object[] r8 = r0.f3549c
            int r9 = r0.f3550d
            r10 = r15
        L204:
            if (r10 >= r6) goto L260
            int r11 = r10 >> 3
            r11 = r2[r11]
            r13 = r10 & 7
            int r13 = r13 << 3
            long r11 = r11 >> r13
            long r11 = r11 & r25
            int r11 = (r11 > r18 ? 1 : (r11 == r18 ? 0 : -1))
            if (r11 >= 0) goto L257
            r11 = r3[r10]
            if (r11 == 0) goto L21e
            int r12 = r11.hashCode()
            goto L21f
        L21e:
            r12 = r15
        L21f:
            int r12 = r12 * r20
            int r13 = r12 << 16
            r12 = r12 ^ r13
            int r13 = r12 >>> 7
            int r13 = r0.h(r13)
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
            goto L25a
        L257:
            r17 = r1
            r14 = r2
        L25a:
            int r10 = r10 + 1
            r2 = r14
            r1 = r17
            goto L204
        L260:
            int r1 = r0.h(r5)
        L264:
            int r2 = r0.f3551e
            int r2 = r2 + 1
            r0.f3551e = r2
            int r2 = r0.f3503f
            long[] r3 = r0.f3547a
            int r4 = r1 >> 3
            r5 = r3[r4]
            r7 = r1 & 7
            int r7 = r7 << 3
            long r8 = r5 >> r7
            long r8 = r8 & r25
            int r8 = (r8 > r18 ? 1 : (r8 == r18 ? 0 : -1))
            if (r8 != 0) goto L280
            r15 = r16
        L280:
            int r2 = r2 - r15
            r0.f3503f = r2
            int r0 = r0.f3550d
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
        L29a:
            r17 = r3
            int r8 = r8 + 8
            int r7 = r7 + r8
            r7 = r7 & r6
            r3 = r19
            r4 = r20
            goto L1c
    }

    public final void j(int r10) {
            r9 = this;
            if (r10 <= 0) goto Lc
            int r10 = F.W.d(r10)
            r0 = 7
            int r10 = java.lang.Math.max(r0, r10)
            goto Ld
        Lc:
            r10 = 0
        Ld:
            r9.f3550d = r10
            if (r10 != 0) goto L14
            long[] r0 = F.W.f3552a
            goto L35
        L14:
            int r0 = r10 + 15
            r0 = r0 & (-8)
            int r0 = r0 >> 3
            long[] r0 = new long[r0]
            r1 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            p242la.C5335f0.x(r0, r1)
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
        L35:
            r9.f3547a = r0
            int r0 = r9.f3550d
            int r0 = F.W.a(r0)
            int r1 = r9.f3551e
            int r0 = r0 - r1
            r9.f3503f = r0
            java.lang.Object[] r0 = G.a.f4527c
            if (r10 != 0) goto L48
            r1 = r0
            goto L4a
        L48:
            java.lang.Object[] r1 = new java.lang.Object[r10]
        L4a:
            r9.f3548b = r1
            if (r10 != 0) goto L4f
            goto L51
        L4f:
            java.lang.Object[] r0 = new java.lang.Object[r10]
        L51:
            r9.f3549c = r0
            return
    }

    public final V k(K r14) {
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
            int r3 = r13.f3550d
            int r1 = r1 >>> 7
        L16:
            r1 = r1 & r3
            long[] r4 = r13.f3547a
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
            java.lang.Object[] r11 = r13.f3548b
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
            if (r4 == 0) goto L74
            r10 = -1
        L6b:
            if (r10 < 0) goto L72
            java.lang.Object r13 = r13.l(r10)
            return r13
        L72:
            r13 = 0
            return r13
        L74:
            int r0 = r0 + 8
            int r1 = r1 + r0
            goto L16
    }

    public final V l(int r9) {
            r8 = this;
            int r0 = r8.f3551e
            int r0 = r0 + (-1)
            r8.f3551e = r0
            long[] r0 = r8.f3547a
            int r1 = r8.f3550d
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
            java.lang.Object[] r0 = r8.f3548b
            r1 = 0
            r0[r9] = r1
            java.lang.Object[] r8 = r8.f3549c
            r0 = r8[r9]
            r8[r9] = r1
            return r0
    }

    public final void m(K r3, V r4) {
            r2 = this;
            int r0 = r2.i(r3)
            if (r0 >= 0) goto L7
            int r0 = ~r0
        L7:
            java.lang.Object[] r1 = r2.f3548b
            r1[r0] = r3
            java.lang.Object[] r2 = r2.f3549c
            r2[r0] = r4
            return
    }
}
