package p446w0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class D0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final S.T0 f78046a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f78047b = 0.0f;

    static {
            r0 = 24
            float r0 = (float) r0
            r1 = 10
            float r1 = (float) r1
            r2 = 8
            r3 = 0
            S.T0 r0 = S.O0.b(r0, r1, r0, r3, r2)
            p446w0.D0.f78046a = r0
            r0 = 16
            float r0 = (float) r0
            p446w0.D0.f78047b = r0
            return
    }

    public static final void a(O0.i r34, java.lang.Long r35, p308oi.l r36, p466x0.M r37, H0.h r38, H0.h r39, int r40, p446w0.E0 r41, p466x0.T r42, java.util.Locale r43, p446w0.F0 r44, T0.A r45, p506z0.InterfaceC6988n r46, int r47, int r48) {
            r1 = r35
            r4 = r37
            r3 = r42
            r6 = r43
            r11 = r44
            r12 = r45
            r0 = 1456309913(0x56cd8699, float:1.1298899E14)
            r2 = r46
            z0.q r0 = r2.i(r0)
            r9 = r34
            boolean r2 = r0.O(r9)
            r5 = 2
            r7 = 4
            if (r2 == 0) goto L21
            r2 = r7
            goto L22
        L21:
            r2 = r5
        L22:
            r2 = r47 | r2
            r8 = r47 & 48
            if (r8 != 0) goto L34
            boolean r8 = r0.O(r1)
            if (r8 == 0) goto L31
            r8 = 32
            goto L33
        L31:
            r8 = 16
        L33:
            r2 = r2 | r8
        L34:
            r8 = r36
            boolean r14 = r0.C(r8)
            if (r14 == 0) goto L3f
            r14 = 256(0x100, float:3.59E-43)
            goto L41
        L3f:
            r14 = 128(0x80, float:1.8E-43)
        L41:
            r2 = r2 | r14
            boolean r14 = r0.C(r4)
            if (r14 == 0) goto L4b
            r14 = 2048(0x800, float:2.87E-42)
            goto L4d
        L4b:
            r14 = 1024(0x400, float:1.435E-42)
        L4d:
            r2 = r2 | r14
            r14 = r41
            boolean r16 = r0.O(r14)
            if (r16 == 0) goto L59
            r16 = 8388608(0x800000, float:1.1754944E-38)
            goto L5b
        L59:
            r16 = 4194304(0x400000, float:5.877472E-39)
        L5b:
            r2 = r2 | r16
            boolean r16 = r0.O(r3)
            if (r16 == 0) goto L66
            r16 = 67108864(0x4000000, float:1.5046328E-36)
            goto L68
        L66:
            r16 = 33554432(0x2000000, float:9.403955E-38)
        L68:
            r2 = r2 | r16
            boolean r16 = r0.C(r6)
            if (r16 == 0) goto L73
            r16 = 536870912(0x20000000, float:1.0842022E-19)
            goto L75
        L73:
            r16 = 268435456(0x10000000, float:2.524355E-29)
        L75:
            r2 = r2 | r16
            r16 = r48 & 6
            if (r16 != 0) goto L85
            boolean r16 = r0.O(r11)
            if (r16 == 0) goto L82
            r5 = r7
        L82:
            r5 = r48 | r5
            goto L87
        L85:
            r5 = r48
        L87:
            r7 = r48 & 48
            if (r7 != 0) goto L97
            boolean r7 = r0.O(r12)
            if (r7 == 0) goto L94
            r7 = 32
            goto L96
        L94:
            r7 = 16
        L96:
            r5 = r5 | r7
        L97:
            r32 = r5
            r5 = 306783379(0x12492493, float:6.34695E-28)
            r5 = r5 & r2
            r7 = 306783378(0x12492492, float:6.3469493E-28)
            r1 = 0
            if (r5 != r7) goto Lac
            r5 = r32 & 19
            r7 = 18
            if (r5 == r7) goto Laa
            goto Lac
        Laa:
            r5 = r1
            goto Lad
        Lac:
            r5 = 1
        Lad:
            r7 = r2 & 1
            boolean r5 = r0.s(r7, r5)
            if (r5 == 0) goto L2bc
            java.lang.Object[] r5 = new java.lang.Object[r1]
            java.lang.Object r7 = r0.A()
            z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
            if (r7 != r1) goto Lc8
            R4.b r7 = new R4.b
            r10 = 5
            r7.<init>(r10)
            r0.t(r7)
        Lc8:
            oi.a r7 = (p308oi.a) r7
            r10 = 0
            java.lang.Object[] r5 = java.util.Arrays.copyOf(r5, r10)
            L0.c r10 = new L0.c
            r13 = 0
            r10.<init>(r13)
            Aa.g r13 = new Aa.g
            r15 = 2
            r13.<init>(r15)
            L0.u r14 = new L0.u
            r14.<init>(r10, r13)
            r18 = 0
            r10 = 256(0x100, float:3.59E-43)
            r17 = 3456(0xd80, float:4.843E-42)
            r16 = r0
            r13 = r5
            r15 = r7
            r0 = 32
            java.lang.Object r5 = L0.d.c(r13, r14, r15, r16, r17, r18)
            r13 = r16
            z0.t0 r5 = (p506z0.InterfaceC7000t0) r5
            java.lang.Object r7 = r5.getValue()
            E1.L r7 = (E1.L) r7
            java.lang.Object[] r14 = new java.lang.Object[]{r7}
            boolean r7 = r13.O(r5)
            r15 = 29360128(0x1c00000, float:7.052966E-38)
            r15 = r15 & r2
            r0 = 8388608(0x800000, float:1.1754944E-38)
            if (r15 != r0) goto L10b
            r0 = 1
            goto L10c
        L10b:
            r0 = 0
        L10c:
            r0 = r0 | r7
            boolean r7 = r13.C(r4)
            r0 = r0 | r7
            r7 = 234881024(0xe000000, float:1.5777218E-30)
            r7 = r7 & r2
            r10 = 67108864(0x4000000, float:1.5046328E-36)
            if (r7 != r10) goto L11b
            r10 = 1
            goto L11c
        L11b:
            r10 = 0
        L11c:
            r0 = r0 | r10
            boolean r10 = r13.C(r6)
            r0 = r0 | r10
            java.lang.Object r10 = r13.A()
            if (r0 != 0) goto L12a
            if (r10 != r1) goto L12c
        L12a:
            r0 = r2
            goto L130
        L12c:
            r0 = r2
            r2 = r10
            r10 = r7
            goto L140
        L130:
            w0.x0 r2 = new w0.x0
            r8 = r5
            r10 = r7
            r7 = r40
            r5 = r3
            r3 = r41
            r2.<init>(r3, r4, r5, r6, r7, r8)
            r5 = r8
            r13.t(r2)
        L140:
            oi.a r2 = (p308oi.a) r2
            r3 = 0
            java.lang.Object r2 = L0.d.d(r14, r2, r13, r3)
            z0.t0 r2 = (p506z0.InterfaceC7000t0) r2
            java.lang.Object r3 = r2.getValue()
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
            boolean r3 = Gj.A.Q(r3)
            float r7 = p446w0.D0.f78047b
            if (r3 == 0) goto L159
        L157:
            r14 = r7
            goto L164
        L159:
            S.T0 r3 = p446w0.B5.g()
            float r8 = r3.f18673e
            float r3 = r3.f18671c
            float r8 = r8 + r3
            float r7 = r7 - r8
            goto L157
        L164:
            java.lang.Object r3 = r5.getValue()
            r16 = r3
            E1.L r16 = (E1.L) r16
            r3 = 67108864(0x4000000, float:1.5046328E-36)
            if (r10 != r3) goto L172
            r7 = 1
            goto L173
        L172:
            r7 = 0
        L173:
            boolean r8 = r13.O(r5)
            r7 = r7 | r8
            boolean r8 = r13.O(r2)
            r7 = r7 | r8
            r8 = r0 & 896(0x380, float:1.256E-42)
            r3 = 256(0x100, float:3.59E-43)
            if (r8 != r3) goto L185
            r3 = 1
            goto L186
        L185:
            r3 = 0
        L186:
            r3 = r3 | r7
            boolean r7 = r13.C(r4)
            r3 = r3 | r7
            boolean r7 = r13.C(r6)
            r3 = r3 | r7
            r7 = 8388608(0x800000, float:1.1754944E-38)
            if (r15 != r7) goto L197
            r7 = 1
            goto L198
        L197:
            r7 = 0
        L198:
            r3 = r3 | r7
            java.lang.Object r7 = r13.A()
            if (r3 != 0) goto L1a1
            if (r7 != r1) goto L1a3
        L1a1:
            r4 = r2
            goto L1ac
        L1a3:
            r9 = r42
            r8 = r4
            r33 = r10
            r15 = 1
            r4 = r2
            r10 = r6
            goto L1c8
        L1ac:
            w0.y0 r2 = new w0.y0
            r9 = r40
            r8 = r41
            r3 = r42
            r7 = r6
            r33 = r10
            r15 = 1
            r6 = r37
            r10 = r5
            r5 = r36
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10)
            r9 = r3
            r8 = r6
            r5 = r10
            r10 = r7
            r13.t(r2)
            r7 = r2
        L1c8:
            r17 = r7
            oi.l r17 = (p308oi.l) r17
            r2 = r4
            r4 = 0
            r3 = r5
            r5 = 0
            r6 = r3
            r3 = 0
            r7 = 7
            r15 = r14
            r14 = r6
            r6 = r15
            r15 = r2
            r2 = r34
            O0.i r3 = S.O0.j(r2, r3, r4, r5, r6, r7)
            boolean r2 = r13.O(r15)
            java.lang.Object r4 = r13.A()
            if (r2 != 0) goto L1e9
            if (r4 != r1) goto L1f2
        L1e9:
            com.apple.android.music.collection.mediaapi.fragment.X0 r4 = new com.apple.android.music.collection.mediaapi.fragment.X0
            r2 = 1
            r4.<init>(r15, r2)
            r13.t(r4)
        L1f2:
            oi.l r4 = (p308oi.l) r4
            r2 = 0
            O0.i r3 = p447w1.v.b(r3, r2, r4)
            O0.i$a r2 = O0.i.a.f14365a
            if (r12 == 0) goto L201
            O0.i r2 = T0.D.a(r2, r12)
        L201:
            O0.i r2 = r3.d1(r2)
            w0.A0 r3 = new w0.A0
            r3.<init>(r15)
            r4 = -357881838(0xffffffffeaab2812, float:-1.0345777E26)
            r5 = 1
            H0.h r20 = H0.i.c(r4, r5, r3, r13)
            java.lang.Object r3 = r15.getValue()
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
            boolean r3 = Gj.A.Q(r3)
            r21 = r3 ^ 1
            w0.q1 r3 = new w0.q1
            r3.<init>(r9)
            b0.T0 r4 = new b0.T0
            r6 = 3
            r7 = 7
            r15 = 113(0x71, float:1.58E-43)
            r5 = 0
            r4.<init>(r5, r6, r7, r15)
            r27 = 0
            r28 = 0
            r30 = r13
            r13 = r16
            r16 = 0
            r7 = r17
            r17 = 0
            r24 = 0
            r25 = 1
            r26 = 0
            w0.u5 r6 = r11.f78156y
            r31 = 14155776(0xd80000, float:1.9836467E-38)
            r18 = r38
            r19 = r39
            r15 = r2
            r22 = r3
            r23 = r4
            r29 = r6
            r3 = r14
            r2 = 1
            r14 = r7
            p446w0.C6432j3.a(r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31)
            r13 = r30
            kotlin.Unit r4 = kotlin.Unit.f62964a
            r6 = r32 & 112(0x70, float:1.57E-43)
            r7 = 32
            if (r6 != r7) goto L262
            r6 = r2
            goto L263
        L262:
            r6 = r5
        L263:
            java.lang.Object r7 = r13.A()
            if (r6 != 0) goto L26b
            if (r7 != r1) goto L274
        L26b:
            w0.B0 r7 = new w0.B0
            r6 = 0
            r7.<init>(r12, r6)
            r13.t(r7)
        L274:
            oi.p r7 = (p308oi.p) r7
            p506z0.V.g(r4, r7, r13)
            r0 = r0 & 112(0x70, float:1.57E-43)
            r7 = 32
            if (r0 != r7) goto L281
            r0 = r2
            goto L282
        L281:
            r0 = r5
        L282:
            boolean r4 = r13.C(r8)
            r0 = r0 | r4
            r6 = r33
            r4 = 67108864(0x4000000, float:1.5046328E-36)
            if (r6 != r4) goto L28e
            goto L28f
        L28e:
            r2 = r5
        L28f:
            r0 = r0 | r2
            boolean r2 = r13.C(r10)
            r0 = r0 | r2
            boolean r2 = r13.O(r3)
            r0 = r0 | r2
            java.lang.Object r2 = r13.A()
            if (r0 != 0) goto L2a6
            if (r2 != r1) goto L2a3
            goto L2a6
        L2a3:
            r1 = r35
            goto L2b6
        L2a6:
            w0.C0 r0 = new w0.C0
            r6 = 0
            r1 = r35
            r5 = r3
            r2 = r8
            r3 = r9
            r4 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r13.t(r0)
            r2 = r0
        L2b6:
            oi.p r2 = (p308oi.p) r2
            p506z0.V.g(r1, r2, r13)
            goto L2c2
        L2bc:
            r1 = r35
            r13 = r0
            r13.I()
        L2c2:
            z0.S0 r15 = r13.a0()
            if (r15 == 0) goto L2e6
            w0.z0 r0 = new w0.z0
            r3 = r36
            r4 = r37
            r5 = r38
            r6 = r39
            r7 = r40
            r8 = r41
            r9 = r42
            r10 = r43
            r13 = r47
            r14 = r48
            r2 = r1
            r1 = r34
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            r15.f85921d = r0
        L2e6:
            return
    }
}
