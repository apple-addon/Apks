package Sb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class F0 {
    public static final void a(O0.i r29, float r30, java.lang.String r31, java.lang.String r32, java.lang.String r33, p252m1.InterfaceC5453k r34, android.graphics.drawable.ColorDrawable r35, V0.B r36, int r37, java.util.List r38, Z0.c r39, U0.f r40, p308oi.l r41, p506z0.InterfaceC6988n r42, int r43, int r44, int r45) {
            r0 = r39
            r14 = r43
            r15 = r44
            r1 = r45
            r2 = -1799843979(0xffffffff94b88f75, float:-1.8635836E-26)
            r3 = r42
            z0.q r2 = r3.i(r2)
            r3 = r14 & 6
            if (r3 != 0) goto L22
            r3 = r29
            boolean r6 = r2.O(r3)
            if (r6 == 0) goto L1f
            r6 = 4
            goto L20
        L1f:
            r6 = 2
        L20:
            r6 = r6 | r14
            goto L25
        L22:
            r3 = r29
            r6 = r14
        L25:
            r7 = r1 & 2
            if (r7 == 0) goto L2e
            r6 = r6 | 48
        L2b:
            r10 = r30
            goto L40
        L2e:
            r10 = r14 & 48
            if (r10 != 0) goto L2b
            r10 = r30
            boolean r11 = r2.d(r10)
            if (r11 == 0) goto L3d
            r11 = 32
            goto L3f
        L3d:
            r11 = 16
        L3f:
            r6 = r6 | r11
        L40:
            r11 = r14 & 384(0x180, float:5.38E-43)
            if (r11 != 0) goto L54
            r11 = r31
            boolean r16 = r2.O(r11)
            if (r16 == 0) goto L4f
            r16 = 256(0x100, float:3.59E-43)
            goto L51
        L4f:
            r16 = 128(0x80, float:1.8E-43)
        L51:
            r6 = r6 | r16
            goto L56
        L54:
            r11 = r31
        L56:
            r16 = r1 & 8
            if (r16 == 0) goto L5f
            r6 = r6 | 3072(0xc00, float:4.305E-42)
        L5c:
            r4 = r32
            goto L72
        L5f:
            r4 = r14 & 3072(0xc00, float:4.305E-42)
            if (r4 != 0) goto L5c
            r4 = r32
            boolean r17 = r2.O(r4)
            if (r17 == 0) goto L6e
            r17 = 2048(0x800, float:2.87E-42)
            goto L70
        L6e:
            r17 = 1024(0x400, float:1.435E-42)
        L70:
            r6 = r6 | r17
        L72:
            r17 = r1 & 16
            if (r17 == 0) goto L7b
            r6 = r6 | 24576(0x6000, float:3.4438E-41)
        L78:
            r5 = r33
            goto L8e
        L7b:
            r5 = r14 & 24576(0x6000, float:3.4438E-41)
            if (r5 != 0) goto L78
            r5 = r33
            boolean r19 = r2.O(r5)
            if (r19 == 0) goto L8a
            r19 = 16384(0x4000, float:2.2959E-41)
            goto L8c
        L8a:
            r19 = 8192(0x2000, float:1.148E-41)
        L8c:
            r6 = r6 | r19
        L8e:
            r19 = r1 & 32
            r20 = 196608(0x30000, float:2.75506E-40)
            if (r19 == 0) goto L99
            r6 = r6 | r20
            r8 = r34
            goto Lac
        L99:
            r20 = r14 & r20
            r8 = r34
            if (r20 != 0) goto Lac
            boolean r21 = r2.O(r8)
            if (r21 == 0) goto La8
            r21 = 131072(0x20000, float:1.83671E-40)
            goto Laa
        La8:
            r21 = 65536(0x10000, float:9.1835E-41)
        Laa:
            r6 = r6 | r21
        Lac:
            r21 = r1 & 64
            r22 = 1572864(0x180000, float:2.204052E-39)
            if (r21 == 0) goto Lb7
            r6 = r6 | r22
            r9 = r35
            goto Lca
        Lb7:
            r22 = r14 & r22
            r9 = r35
            if (r22 != 0) goto Lca
            boolean r23 = r2.C(r9)
            if (r23 == 0) goto Lc6
            r23 = 1048576(0x100000, float:1.469368E-39)
            goto Lc8
        Lc6:
            r23 = 524288(0x80000, float:7.34684E-40)
        Lc8:
            r6 = r6 | r23
        Lca:
            r12 = r1 & 128(0x80, float:1.8E-43)
            r24 = 12582912(0xc00000, float:1.7632415E-38)
            if (r12 == 0) goto Ld5
            r6 = r6 | r24
            r13 = r36
            goto Le8
        Ld5:
            r24 = r14 & r24
            r13 = r36
            if (r24 != 0) goto Le8
            boolean r25 = r2.O(r13)
            if (r25 == 0) goto Le4
            r25 = 8388608(0x800000, float:1.1754944E-38)
            goto Le6
        Le4:
            r25 = 4194304(0x400000, float:5.877472E-39)
        Le6:
            r6 = r6 | r25
        Le8:
            r25 = 100663296(0x6000000, float:2.4074124E-35)
            r25 = r14 & r25
            if (r25 != 0) goto L104
            r3 = r1 & 256(0x100, float:3.59E-43)
            if (r3 != 0) goto Lfd
            r3 = r37
            boolean r25 = r2.e(r3)
            if (r25 == 0) goto Lff
            r25 = 67108864(0x4000000, float:1.5046328E-36)
            goto L101
        Lfd:
            r3 = r37
        Lff:
            r25 = 33554432(0x2000000, float:9.403955E-38)
        L101:
            r6 = r6 | r25
            goto L106
        L104:
            r3 = r37
        L106:
            r3 = r1 & 512(0x200, float:7.17E-43)
            r25 = 805306368(0x30000000, float:4.656613E-10)
            if (r3 == 0) goto L113
            r6 = r6 | r25
        L10e:
            r25 = r3
            r3 = r38
            goto L128
        L113:
            r25 = r14 & r25
            if (r25 != 0) goto L10e
            r25 = r3
            r3 = r38
            boolean r26 = r2.C(r3)
            if (r26 == 0) goto L124
            r26 = 536870912(0x20000000, float:1.0842022E-19)
            goto L126
        L124:
            r26 = 268435456(0x10000000, float:2.524355E-29)
        L126:
            r6 = r6 | r26
        L128:
            r3 = r1 & 1024(0x400, float:1.435E-42)
            if (r3 == 0) goto L12f
            r18 = r15 | 6
            goto L14c
        L12f:
            r26 = r15 & 6
            if (r26 != 0) goto L14a
            r26 = r15 & 8
            if (r26 != 0) goto L13c
            boolean r26 = r2.O(r0)
            goto L140
        L13c:
            boolean r26 = r2.C(r0)
        L140:
            if (r26 == 0) goto L145
            r18 = 4
            goto L147
        L145:
            r18 = 2
        L147:
            r18 = r15 | r18
            goto L14c
        L14a:
            r18 = r15
        L14c:
            r0 = r1 & 2048(0x800, float:2.87E-42)
            if (r0 == 0) goto L157
            r18 = r18 | 48
            r26 = r0
        L154:
            r0 = r18
            goto L172
        L157:
            r26 = r15 & 48
            if (r26 != 0) goto L16d
            r26 = r0
            r0 = r40
            boolean r27 = r2.O(r0)
            if (r27 == 0) goto L168
            r20 = 32
            goto L16a
        L168:
            r20 = 16
        L16a:
            r18 = r18 | r20
            goto L154
        L16d:
            r26 = r0
            r0 = r40
            goto L154
        L172:
            r18 = r3
            r3 = r1 & 4096(0x1000, float:5.74E-42)
            if (r3 == 0) goto L17b
            r0 = r0 | 384(0x180, float:5.38E-43)
            goto L196
        L17b:
            r20 = r0
            r0 = r15 & 384(0x180, float:5.38E-43)
            if (r0 != 0) goto L193
            r0 = r41
            boolean r22 = r2.C(r0)
            if (r22 == 0) goto L18c
            r23 = 256(0x100, float:3.59E-43)
            goto L18e
        L18c:
            r23 = 128(0x80, float:1.8E-43)
        L18e:
            r20 = r20 | r23
        L190:
            r0 = r20
            goto L196
        L193:
            r0 = r41
            goto L190
        L196:
            r20 = 306783379(0x12492493, float:6.34695E-28)
            r22 = r3
            r3 = r6 & r20
            r4 = 306783378(0x12492492, float:6.3469493E-28)
            if (r3 != r4) goto L1c6
            r3 = r0 & 147(0x93, float:2.06E-43)
            r4 = 146(0x92, float:2.05E-43)
            if (r3 != r4) goto L1c6
            boolean r3 = r2.j()
            if (r3 != 0) goto L1af
            goto L1c6
        L1af:
            r2.I()
            r4 = r32
            r11 = r39
            r12 = r40
            r24 = r2
            r6 = r8
            r7 = r9
            r2 = r10
            r8 = r13
            r9 = r37
            r10 = r38
            r13 = r41
            goto L2c2
        L1c6:
            r2.z0()
            r3 = r14 & 1
            r4 = 1
            r20 = -234881025(0xfffffffff1ffffff, float:-2.535301E30)
            if (r3 == 0) goto L1f5
            boolean r3 = r2.g0()
            if (r3 == 0) goto L1d8
            goto L1f5
        L1d8:
            r2.I()
            r3 = r1 & 256(0x100, float:3.59E-43)
            if (r3 == 0) goto L1e1
            r6 = r6 & r20
        L1e1:
            r23 = r37
            r19 = r39
            r18 = r40
            r20 = r41
            r12 = r6
            r21 = r8
            r3 = r10
            r22 = r13
            r10 = r32
            r6 = r38
            goto L249
        L1f5:
            if (r7 == 0) goto L1fa
            r3 = 1065353216(0x3f800000, float:1.0)
            goto L1fb
        L1fa:
            r3 = r10
        L1fb:
            r7 = 0
            if (r16 == 0) goto L200
            r10 = r7
            goto L202
        L200:
            r10 = r32
        L202:
            if (r17 == 0) goto L20a
            com.apple.android.music.common.coil.a r5 = com.apple.android.music.common.coil.a.PNG
            java.lang.String r5 = r5.a()
        L20a:
            if (r19 == 0) goto L20e
            m1.k$a$e r8 = p252m1.InterfaceC5453k.a.f64980b
        L20e:
            if (r21 == 0) goto L211
            r9 = r7
        L211:
            if (r12 == 0) goto L214
            r13 = r7
        L214:
            r12 = r1 & 256(0x100, float:3.59E-43)
            if (r12 == 0) goto L21d
            r6 = r6 & r20
            r12 = r6
            r6 = r4
            goto L220
        L21d:
            r12 = r6
            r6 = r37
        L220:
            if (r25 == 0) goto L225
            bi.x r16 = p042bi.x.f36258a
            goto L227
        L225:
            r16 = r38
        L227:
            if (r18 == 0) goto L22c
            r17 = r7
            goto L22e
        L22c:
            r17 = r39
        L22e:
            if (r26 == 0) goto L233
            r18 = r7
            goto L235
        L233:
            r18 = r40
        L235:
            if (r22 == 0) goto L244
            r23 = r6
            r20 = r7
        L23b:
            r21 = r8
            r22 = r13
            r6 = r16
            r19 = r17
            goto L249
        L244:
            r20 = r41
            r23 = r6
            goto L23b
        L249:
            r2.Z()
            z0.E1 r7 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29972b
            java.lang.Object r7 = r2.y(r7)
            android.content.Context r7 = (android.content.Context) r7
            r34 = r3
            r36 = r5
            r32 = r7
            r35 = r10
            r33 = r11
            r37 = r18
            i6.g$a r3 = b(r32, r33, r34, r35, r36, r37)
            r10 = r34
            r5 = r35
            r7 = r36
            r8 = r37
            java.util.List r11 = p276n6.b.a(r6)
            r3.f59620g = r11
            r3.b(r4)
            r3.f59628p = r9
            r4 = 0
            java.lang.Integer r11 = java.lang.Integer.valueOf(r4)
            r3.f59627o = r11
            r3.f59630r = r9
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r3.f59629q = r4
            i6.g r16 = r3.a()
            int r3 = r12 << 6
            r3 = r3 & 896(0x380, float:1.256E-42)
            r4 = 32816(0x8030, float:4.5985E-41)
            r3 = r3 | r4
            int r4 = r0 << 12
            r11 = 57344(0xe000, float:8.0356E-41)
            r4 = r4 & r11
            r3 = r3 | r4
            int r0 = r0 << 18
            r4 = 234881024(0xe000000, float:1.5777218E-30)
            r0 = r0 & r4
            r25 = r3 | r0
            int r0 = r12 >> 15
            r0 = r0 & 8078(0x1f8e, float:1.132E-41)
            r27 = 51944(0xcae8, float:7.2789E-41)
            r18 = 0
            r17 = r29
            r26 = r0
            r24 = r2
            Y5.r.a(r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27)
            r4 = r5
            r5 = r7
            r12 = r8
            r7 = r9
            r2 = r10
            r11 = r19
            r13 = r20
            r8 = r22
            r9 = r23
            r10 = r6
            r6 = r21
        L2c2:
            z0.S0 r0 = r24.a0()
            if (r0 == 0) goto L2da
            r3 = r0
            Sb.E0 r0 = new Sb.E0
            r16 = r1
            r28 = r3
            r1 = r29
            r3 = r31
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            r3 = r28
            r3.f85921d = r0
        L2da:
            return
    }

    public static final i6.g.a b(android.content.Context r6, java.lang.String r7, float r8, java.lang.String r9, java.lang.String r10, U0.f r11) {
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r6, r0)
            java.lang.String r0 = "format"
            kotlin.jvm.internal.l.g(r10, r0)
            i6.g$a r0 = new i6.g$a
            r0.<init>(r6)
            boolean r6 = p179i7.a.k(r7)
            if (r6 == 0) goto L3a
            r6 = 0
            if (r11 == 0) goto L25
            r1 = 32
            long r2 = r11.f21757a
            long r1 = r2 >> r1
            int r1 = (int) r1
            float r1 = java.lang.Float.intBitsToFloat(r1)
            int r1 = (int) r1
            goto L26
        L25:
            r1 = r6
        L26:
            if (r11 == 0) goto L36
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r11.f21757a
            long r2 = r2 & r4
            int r6 = (int) r2
            float r6 = java.lang.Float.intBitsToFloat(r6)
            int r6 = (int) r6
        L36:
            java.io.File r7 = p179i7.h.a(r1, r6, r7)
        L3a:
            r0.f59616c = r7
            java.lang.Float r6 = java.lang.Float.valueOf(r8)
            java.lang.String r7 = "coil_aspect_ratio"
            i6.g.a.d(r0, r7, r6)
            java.lang.String r6 = "coil_crop_code"
            i6.g.a.d(r0, r6, r9)
            java.lang.String r6 = "coil_file_format"
            i6.g.a.d(r0, r6, r10)
            return r0
    }
}
