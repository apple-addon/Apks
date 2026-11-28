package p331q0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p506z0.T f69176a = null;

    static {
            X2.i r0 = new X2.i
            r1 = 2
            r0.<init>(r1)
            z0.T r1 = new z0.T
            r1.<init>(r0)
            p331q0.g1.f69176a = r1
            return
    }

    public static final void a(p507z1.X r4, H0.h r5, p506z0.InterfaceC6988n r6, int r7) {
            r0 = -13499697(0xffffffffff3202cf, float:-2.3661717E38)
            z0.q r6 = r6.i(r0)
            boolean r0 = r6.O(r4)
            if (r0 == 0) goto Lf
            r0 = 4
            goto L10
        Lf:
            r0 = 2
        L10:
            r0 = r0 | r7
            r1 = r0 & 19
            r2 = 18
            r3 = 1
            if (r1 == r2) goto L1a
            r1 = r3
            goto L1b
        L1a:
            r1 = 0
        L1b:
            r0 = r0 & r3
            boolean r0 = r6.s(r0, r1)
            if (r0 == 0) goto L38
            z0.T r0 = p331q0.g1.f69176a
            java.lang.Object r1 = r6.y(r0)
            z1.X r1 = (p507z1.X) r1
            z1.X r1 = r1.d(r4)
            z0.P0 r0 = r0.b(r1)
            r1 = 56
            p506z0.F.a(r0, r5, r6, r1)
            goto L3b
        L38:
            r6.I()
        L3b:
            z0.S0 r6 = r6.a0()
            if (r6 == 0) goto L49
            i0.a r0 = new i0.a
            r1 = 1
            r0.<init>(r4, r5, r7, r1)
            r6.f85921d = r0
        L49:
            return
    }

    public static final void b(java.lang.String r39, O0.i.a r40, long r41, long r43, long r45, long r47, int r49, boolean r50, int r51, int r52, p308oi.l r53, p507z1.X r54, p506z0.InterfaceC6988n r55, int r56, int r57, int r58) {
            r0 = r56
            r1 = r57
            r2 = r58
            r3 = 1028090691(0x3d476b43, float:0.048686277)
            r4 = r55
            z0.q r3 = r4.i(r3)
            r4 = r0 & 6
            if (r4 != 0) goto L20
            r4 = r39
            boolean r7 = r3.O(r4)
            if (r7 == 0) goto L1d
            r7 = 4
            goto L1e
        L1d:
            r7 = 2
        L1e:
            r7 = r7 | r0
            goto L23
        L20:
            r4 = r39
            r7 = r0
        L23:
            r8 = r2 & 2
            if (r8 == 0) goto L2c
            r7 = r7 | 48
        L29:
            r11 = r40
            goto L3e
        L2c:
            r11 = r0 & 48
            if (r11 != 0) goto L29
            r11 = r40
            boolean r12 = r3.O(r11)
            if (r12 == 0) goto L3b
            r12 = 32
            goto L3d
        L3b:
            r12 = 16
        L3d:
            r7 = r7 | r12
        L3e:
            r12 = r2 & 4
            if (r12 == 0) goto L47
            r7 = r7 | 384(0x180, float:5.38E-43)
            r5 = r41
            goto L5a
        L47:
            r15 = r0 & 384(0x180, float:5.38E-43)
            r5 = r41
            if (r15 != 0) goto L5a
            boolean r16 = r3.f(r5)
            if (r16 == 0) goto L56
            r16 = 256(0x100, float:3.59E-43)
            goto L58
        L56:
            r16 = 128(0x80, float:1.8E-43)
        L58:
            r7 = r7 | r16
        L5a:
            r16 = r2 & 8
            r17 = 2048(0x800, float:2.87E-42)
            r18 = 1024(0x400, float:1.435E-42)
            if (r16 == 0) goto L67
            r7 = r7 | 3072(0xc00, float:4.305E-42)
            r10 = r43
            goto L7a
        L67:
            r9 = r0 & 3072(0xc00, float:4.305E-42)
            r10 = r43
            if (r9 != 0) goto L7a
            boolean r20 = r3.f(r10)
            if (r20 == 0) goto L76
            r20 = r17
            goto L78
        L76:
            r20 = r18
        L78:
            r7 = r7 | r20
        L7a:
            r20 = r2 & 16
            r21 = 16384(0x4000, float:2.2959E-41)
            r22 = 8192(0x2000, float:1.148E-41)
            r9 = 0
            if (r20 == 0) goto L86
            r7 = r7 | 24576(0x6000, float:3.4438E-41)
            goto L96
        L86:
            r13 = r0 & 24576(0x6000, float:3.4438E-41)
            if (r13 != 0) goto L96
            boolean r13 = r3.O(r9)
            if (r13 == 0) goto L93
            r13 = r21
            goto L95
        L93:
            r13 = r22
        L95:
            r7 = r7 | r13
        L96:
            r13 = r2 & 32
            r24 = 131072(0x20000, float:1.83671E-40)
            r25 = 196608(0x30000, float:2.75506E-40)
            r26 = 65536(0x10000, float:9.1835E-41)
            if (r13 == 0) goto La3
            r7 = r7 | r25
            goto Lb3
        La3:
            r13 = r0 & r25
            if (r13 != 0) goto Lb3
            boolean r13 = r3.O(r9)
            if (r13 == 0) goto Lb0
            r13 = r24
            goto Lb2
        Lb0:
            r13 = r26
        Lb2:
            r7 = r7 | r13
        Lb3:
            r13 = r2 & 64
            r27 = 524288(0x80000, float:7.34684E-40)
            r28 = 1048576(0x100000, float:1.469368E-39)
            r29 = 1572864(0x180000, float:2.204052E-39)
            if (r13 == 0) goto Lc0
            r7 = r7 | r29
            goto Ld0
        Lc0:
            r13 = r0 & r29
            if (r13 != 0) goto Ld0
            boolean r13 = r3.O(r9)
            if (r13 == 0) goto Lcd
            r13 = r28
            goto Lcf
        Lcd:
            r13 = r27
        Lcf:
            r7 = r7 | r13
        Ld0:
            r13 = r2 & 128(0x80, float:1.8E-43)
            r30 = 12582912(0xc00000, float:1.7632415E-38)
            if (r13 == 0) goto Ldb
            r7 = r7 | r30
            r14 = r45
            goto Lee
        Ldb:
            r30 = r0 & r30
            r14 = r45
            if (r30 != 0) goto Lee
            boolean r32 = r3.f(r14)
            if (r32 == 0) goto Lea
            r32 = 8388608(0x800000, float:1.1754944E-38)
            goto Lec
        Lea:
            r32 = 4194304(0x400000, float:5.877472E-39)
        Lec:
            r7 = r7 | r32
        Lee:
            r9 = r2 & 256(0x100, float:3.59E-43)
            r33 = 100663296(0x6000000, float:2.4074124E-35)
            if (r9 == 0) goto Lf7
            r7 = r7 | r33
            goto L108
        Lf7:
            r9 = r0 & r33
            if (r9 != 0) goto L108
            r9 = 0
            boolean r33 = r3.O(r9)
            if (r33 == 0) goto L105
            r9 = 67108864(0x4000000, float:1.5046328E-36)
            goto L107
        L105:
            r9 = 33554432(0x2000000, float:9.403955E-38)
        L107:
            r7 = r7 | r9
        L108:
            r9 = r2 & 512(0x200, float:7.17E-43)
            r33 = 805306368(0x30000000, float:4.656613E-10)
            if (r9 == 0) goto L112
            r7 = r7 | r33
        L110:
            r9 = 0
            goto L124
        L112:
            r9 = r0 & r33
            if (r9 != 0) goto L110
            r9 = 0
            boolean r32 = r3.O(r9)
            if (r32 == 0) goto L120
            r32 = 536870912(0x20000000, float:1.0842022E-19)
            goto L122
        L120:
            r32 = 268435456(0x10000000, float:2.524355E-29)
        L122:
            r7 = r7 | r32
        L124:
            r9 = r2 & 1024(0x400, float:1.435E-42)
            if (r9 == 0) goto L12d
            r31 = r1 | 6
            r4 = r47
            goto L143
        L12d:
            r33 = r1 & 6
            r4 = r47
            if (r33 != 0) goto L141
            boolean r6 = r3.f(r4)
            if (r6 == 0) goto L13c
            r31 = 4
            goto L13e
        L13c:
            r31 = 2
        L13e:
            r31 = r1 | r31
            goto L143
        L141:
            r31 = r1
        L143:
            r6 = r2 & 2048(0x800, float:2.87E-42)
            if (r6 == 0) goto L14c
            r31 = r31 | 48
        L149:
            r0 = r31
            goto L160
        L14c:
            r33 = r1 & 48
            r0 = r49
            if (r33 != 0) goto L149
            boolean r33 = r3.e(r0)
            if (r33 == 0) goto L15b
            r19 = 32
            goto L15d
        L15b:
            r19 = 16
        L15d:
            r31 = r31 | r19
            goto L149
        L160:
            r4 = r2 & 4096(0x1000, float:5.74E-42)
            if (r4 == 0) goto L169
            r0 = r0 | 384(0x180, float:5.38E-43)
        L166:
            r5 = r50
            goto L17c
        L169:
            r5 = r1 & 384(0x180, float:5.38E-43)
            if (r5 != 0) goto L166
            r5 = r50
            boolean r19 = r3.c(r5)
            if (r19 == 0) goto L178
            r30 = 256(0x100, float:3.59E-43)
            goto L17a
        L178:
            r30 = 128(0x80, float:1.8E-43)
        L17a:
            r0 = r0 | r30
        L17c:
            r19 = r4
            r4 = r2 & 8192(0x2000, float:1.148E-41)
            if (r4 == 0) goto L185
            r0 = r0 | 3072(0xc00, float:4.305E-42)
            goto L19f
        L185:
            r20 = r0
            r0 = r1 & 3072(0xc00, float:4.305E-42)
            if (r0 != 0) goto L19b
            r0 = r51
            boolean r23 = r3.e(r0)
            if (r23 == 0) goto L194
            goto L196
        L194:
            r17 = r18
        L196:
            r17 = r20 | r17
            r0 = r17
            goto L19f
        L19b:
            r0 = r51
            r0 = r20
        L19f:
            r17 = r4
            r4 = r2 & 16384(0x4000, float:2.2959E-41)
            if (r4 == 0) goto L1ac
            r0 = r0 | 24576(0x6000, float:3.4438E-41)
            r18 = r0
        L1a9:
            r0 = r52
            goto L1bf
        L1ac:
            r18 = r0
            r0 = r1 & 24576(0x6000, float:3.4438E-41)
            if (r0 != 0) goto L1a9
            r0 = r52
            boolean r20 = r3.e(r0)
            if (r20 == 0) goto L1bb
            goto L1bd
        L1bb:
            r21 = r22
        L1bd:
            r18 = r18 | r21
        L1bf:
            r20 = 32768(0x8000, float:4.5918E-41)
            r20 = r2 & r20
            if (r20 == 0) goto L1cb
            r18 = r18 | r25
            r0 = r53
            goto L1dc
        L1cb:
            r21 = r1 & r25
            r0 = r53
            if (r21 != 0) goto L1dc
            boolean r21 = r3.C(r0)
            if (r21 == 0) goto L1d8
            goto L1da
        L1d8:
            r24 = r26
        L1da:
            r18 = r18 | r24
        L1dc:
            r21 = r1 & r29
            if (r21 != 0) goto L1f1
            r21 = r2 & r26
            r0 = r54
            if (r21 != 0) goto L1ee
            boolean r21 = r3.O(r0)
            if (r21 == 0) goto L1ee
            r27 = r28
        L1ee:
            r18 = r18 | r27
            goto L1f3
        L1f1:
            r0 = r54
        L1f3:
            r21 = 306783379(0x12492493, float:6.34695E-28)
            r0 = r7 & r21
            r1 = 306783378(0x12492492, float:6.3469493E-28)
            r21 = 1
            if (r0 != r1) goto L20c
            r0 = 599187(0x92493, float:8.3964E-40)
            r0 = r18 & r0
            r1 = 599186(0x92492, float:8.39638E-40)
            if (r0 == r1) goto L20a
            goto L20c
        L20a:
            r0 = 0
            goto L20e
        L20c:
            r0 = r21
        L20e:
            r1 = r7 & 1
            boolean r0 = r3.s(r1, r0)
            if (r0 == 0) goto L35e
            r3.z0()
            r0 = r56 & 1
            r1 = -3670017(0xffffffffffc7ffff, float:NaN)
            if (r0 == 0) goto L242
            boolean r0 = r3.g0()
            if (r0 == 0) goto L227
            goto L242
        L227:
            r3.I()
            r0 = r2 & r26
            if (r0 == 0) goto L230
            r18 = r18 & r1
        L230:
            r0 = r40
            r22 = r41
            r8 = r47
            r6 = r49
            r21 = r52
            r32 = r53
            r4 = r54
            r12 = r14
            r14 = r51
            goto L291
        L242:
            if (r8 == 0) goto L247
            O0.i$a r0 = O0.i.a.f14365a
            goto L249
        L247:
            r0 = r40
        L249:
            if (r12 == 0) goto L24e
            long r22 = V0.C2558y.f23311i
            goto L250
        L24e:
            r22 = r41
        L250:
            if (r16 == 0) goto L254
            long r10 = O1.p.f14409c
        L254:
            if (r13 == 0) goto L259
            long r12 = O1.p.f14409c
            goto L25a
        L259:
            r12 = r14
        L25a:
            if (r9 == 0) goto L25f
            long r8 = O1.p.f14409c
            goto L261
        L25f:
            r8 = r47
        L261:
            if (r6 == 0) goto L266
            r6 = r21
            goto L268
        L266:
            r6 = r49
        L268:
            if (r19 == 0) goto L26c
            r5 = r21
        L26c:
            if (r17 == 0) goto L272
            r14 = 2147483647(0x7fffffff, float:NaN)
            goto L274
        L272:
            r14 = r51
        L274:
            if (r4 == 0) goto L277
            goto L279
        L277:
            r21 = r52
        L279:
            if (r20 == 0) goto L27e
            r32 = 0
            goto L280
        L27e:
            r32 = r53
        L280:
            r4 = r2 & r26
            if (r4 == 0) goto L28f
            z0.T r4 = p331q0.g1.f69176a
            java.lang.Object r4 = r3.y(r4)
            z1.X r4 = (p507z1.X) r4
            r18 = r18 & r1
            goto L291
        L28f:
            r4 = r54
        L291:
            r3.Z()
            z0.T r1 = p331q0.C5792x.f69329a
            java.lang.Object r1 = r3.y(r1)
            V0.y r1 = (V0.C2558y) r1
            r55 = r0
            long r0 = r1.f23313a
            z0.T r15 = p331q0.C5790w.f69320a
            java.lang.Object r15 = r3.y(r15)
            java.lang.Number r15 = (java.lang.Number) r15
            float r15 = r15.floatValue()
            r16 = 16
            int r16 = (r22 > r16 ? 1 : (r22 == r16 ? 0 : -1))
            if (r16 == 0) goto L2b5
            r0 = r22
            goto L2c8
        L2b5:
            long r16 = r4.b()
            r19 = 16
            int r16 = (r16 > r19 ? 1 : (r16 == r19 ? 0 : -1))
            if (r16 == 0) goto L2c4
            long r0 = r4.b()
            goto L2c8
        L2c4:
            long r0 = V0.C2558y.b(r0, r15)
        L2c8:
            r15 = 16609105(0xfd6f51, float:2.3274313E-38)
            r16 = 0
            r19 = 0
            r20 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r40 = r4
            r52 = r8
            r43 = r10
            r48 = r12
            r54 = r15
            r41 = r16
            r45 = r19
            r46 = r20
            r47 = r24
            r50 = r25
            r51 = r26
            z1.X r4 = p507z1.X.e(r40, r41, r43, r45, r46, r47, r48, r50, r51, r52, r54)
            r8 = r40
            r15 = r52
            boolean r9 = r3.f(r0)
            java.lang.Object r2 = r3.A()
            if (r9 != 0) goto L303
            z0.n$a$a r9 = p506z0.InterfaceC6988n.a.f86081a
            if (r2 != r9) goto L30b
        L303:
            q0.f1 r2 = new q0.f1
            r2.<init>(r0)
            r3.t(r2)
        L30b:
            V0.C r2 = (V0.C) r2
            r0 = r7 & 126(0x7e, float:1.77E-43)
            int r1 = r18 >> 6
            r1 = r1 & 7168(0x1c00, float:1.0045E-41)
            r0 = r0 | r1
            int r1 = r18 << 9
            r7 = 57344(0xe000, float:8.0356E-41)
            r7 = r7 & r1
            r0 = r0 | r7
            r7 = 458752(0x70000, float:6.42848E-40)
            r7 = r7 & r1
            r0 = r0 | r7
            r7 = 3670016(0x380000, float:5.142788E-39)
            r7 = r7 & r1
            r0 = r0 | r7
            r7 = 29360128(0x1c00000, float:7.052966E-38)
            r1 = r1 & r7
            r0 = r0 | r1
            r1 = 512(0x200, float:7.17E-43)
            r40 = r39
            r41 = r55
            r50 = r0
            r51 = r1
            r48 = r2
            r49 = r3
            r42 = r4
            r45 = r5
            r44 = r6
            r46 = r14
            r47 = r21
            r43 = r32
            p024b0.S.b(r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51)
            r1 = r41
            r0 = r49
            r2 = r1
            r3 = r22
            r35 = r12
            r12 = r5
            r13 = r14
            r14 = r21
            r37 = r10
            r11 = r6
            r5 = r37
            r9 = r15
            r15 = r32
            r16 = r8
            r7 = r35
            goto L375
        L35e:
            r0 = r3
            r0.I()
            r2 = r40
            r3 = r41
            r13 = r51
            r16 = r54
            r12 = r5
            r5 = r10
            r7 = r14
            r9 = r47
            r11 = r49
            r14 = r52
            r15 = r53
        L375:
            z0.S0 r0 = r0.a0()
            if (r0 == 0) goto L38f
            r1 = r0
            q0.e1 r0 = new q0.e1
            r17 = r56
            r18 = r57
            r19 = r58
            r34 = r1
            r1 = r39
            r0.<init>(r1, r2, r3, r5, r7, r9, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            r1 = r34
            r1.f85921d = r0
        L38f:
            return
    }

    @p020ai.InterfaceC2824d
    public static final void c(O0.i.a r34, long r35, long r37, long r39, long r41, int r43, boolean r44, int r45, p308oi.l r46, p507z1.X r47, p506z0.InterfaceC6988n r48, int r49) {
            r0 = -366126944(0xffffffffea2d58a0, float:-5.239067E25)
            r1 = r48
            z0.q r0 = r1.i(r0)
            r1 = 920350128(0x36db6db0, float:6.539478E-6)
            r1 = r49 | r1
            r2 = 306783379(0x12492493, float:6.34695E-28)
            r2 = r2 & r1
            r3 = 306783378(0x12492492, float:6.3469493E-28)
            r4 = 1
            if (r2 != r3) goto L1a
            r2 = 0
            goto L1b
        L1a:
            r2 = r4
        L1b:
            r1 = r1 & r4
            boolean r1 = r0.s(r1, r2)
            if (r1 == 0) goto L9e
            r0.z0()
            r1 = r49 & 1
            if (r1 == 0) goto L48
            boolean r1 = r0.g0()
            if (r1 == 0) goto L30
            goto L48
        L30:
            r0.I()
            r2 = r34
            r3 = r35
            r5 = r37
            r7 = r39
            r9 = r41
            r11 = r43
            r12 = r44
            r13 = r45
            r15 = r46
            r16 = r47
            goto L76
        L48:
            O0.i$a r1 = O0.i.a.f14365a
            long r2 = V0.C2558y.f23311i
            long r5 = O1.p.f14409c
            java.lang.Object r7 = r0.A()
            z0.n$a$a r8 = p506z0.InterfaceC6988n.a.f86081a
            if (r7 != r8) goto L5f
            com.apple.android.music.data.emoji.db.dao.d r7 = new com.apple.android.music.data.emoji.db.dao.d
            r8 = 4
            r7.<init>(r8)
            r0.t(r7)
        L5f:
            oi.l r7 = (p308oi.l) r7
            z0.T r8 = p331q0.g1.f69176a
            java.lang.Object r8 = r0.y(r8)
            z1.X r8 = (p507z1.X) r8
            r9 = 2147483647(0x7fffffff, float:NaN)
            r11 = r4
            r12 = r11
            r15 = r7
            r16 = r8
            r13 = r9
            r3 = r2
            r7 = r5
            r9 = r7
            r2 = r1
        L76:
            r0.Z()
            r20 = 0
            r14 = 1
            java.lang.String r1 = "Next"
            r18 = 920350134(0x36db6db6, float:6.5394806E-6)
            r19 = 224694(0x36db6, float:3.14863E-40)
            r17 = r0
            b(r1, r2, r3, r5, r7, r9, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
            r19 = r2
            r20 = r3
            r22 = r5
            r24 = r7
            r26 = r9
            r28 = r11
            r29 = r12
            r30 = r13
            r31 = r15
            r32 = r16
            goto Lb7
        L9e:
            r17 = r0
            r17.I()
            r19 = r34
            r20 = r35
            r22 = r37
            r24 = r39
            r26 = r41
            r28 = r43
            r29 = r44
            r30 = r45
            r31 = r46
            r32 = r47
        Lb7:
            z0.S0 r0 = r17.a0()
            if (r0 == 0) goto Lc8
            q0.d1 r18 = new q0.d1
            r33 = r49
            r18.<init>(r19, r20, r22, r24, r26, r28, r29, r30, r31, r32, r33)
            r1 = r18
            r0.f85921d = r1
        Lc8:
            return
    }
}
