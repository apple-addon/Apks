package com.apple.android.music.ui.modal;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.x0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C4132x0 {
    public static final void a(O0.i r24, S.T0 r25, float r26, long r27, long r29, float r31, p446w0.C6461n4 r32, p308oi.a r33, p308oi.l r34, p308oi.l r35, H0.h r36, p506z0.InterfaceC6988n r37, int r38, int r39) {
            r2 = r32
            r0 = r33
            r8 = r35
            r1 = r38
            r9 = r39
            r3 = 256(0x100, float:3.59E-43)
            java.lang.String r4 = "sheetState"
            kotlin.jvm.internal.l.g(r2, r4)
            java.lang.String r4 = "onDismissRequest"
            kotlin.jvm.internal.l.g(r0, r4)
            java.lang.String r4 = "onDisplayItems"
            kotlin.jvm.internal.l.g(r8, r4)
            r4 = 1273608181(0x4be9b7f5, float:3.0633962E7)
            r5 = r37
            z0.q r11 = r5.i(r4)
            r12 = 1
            r4 = r9 & 1
            if (r4 == 0) goto L2f
            r5 = r1 | 6
            r6 = r5
            r5 = r24
            goto L43
        L2f:
            r5 = r1 & 6
            if (r5 != 0) goto L40
            r5 = r24
            boolean r6 = r11.O(r5)
            if (r6 == 0) goto L3d
            r6 = 4
            goto L3e
        L3d:
            r6 = 2
        L3e:
            r6 = r6 | r1
            goto L43
        L40:
            r5 = r24
            r6 = r1
        L43:
            r7 = r1 & 48
            if (r7 != 0) goto L56
            r7 = r25
            boolean r13 = r11.O(r7)
            if (r13 == 0) goto L52
            r13 = 32
            goto L54
        L52:
            r13 = 16
        L54:
            r6 = r6 | r13
            goto L58
        L56:
            r7 = r25
        L58:
            r13 = r1 & 384(0x180, float:5.38E-43)
            if (r13 != 0) goto L6a
            r13 = r26
            boolean r14 = r11.d(r13)
            if (r14 == 0) goto L66
            r14 = r3
            goto L68
        L66:
            r14 = 128(0x80, float:1.8E-43)
        L68:
            r6 = r6 | r14
            goto L6c
        L6a:
            r13 = r26
        L6c:
            r14 = r1 & 3072(0xc00, float:4.305E-42)
            if (r14 != 0) goto L86
            r14 = r9 & 8
            if (r14 != 0) goto L7f
            r14 = r27
            boolean r16 = r11.f(r14)
            if (r16 == 0) goto L81
            r16 = 2048(0x800, float:2.87E-42)
            goto L83
        L7f:
            r14 = r27
        L81:
            r16 = 1024(0x400, float:1.435E-42)
        L83:
            r6 = r6 | r16
            goto L88
        L86:
            r14 = r27
        L88:
            r37 = r12
            r12 = r1 & 24576(0x6000, float:3.4438E-41)
            if (r12 != 0) goto L90
            r6 = r6 | 8192(0x2000, float:1.148E-41)
        L90:
            r12 = 196608(0x30000, float:2.75506E-40)
            r6 = r6 | r12
            r12 = 1572864(0x180000, float:2.204052E-39)
            r12 = r12 & r1
            if (r12 != 0) goto La4
            boolean r12 = r11.O(r2)
            if (r12 == 0) goto La1
            r12 = 1048576(0x100000, float:1.469368E-39)
            goto La3
        La1:
            r12 = 524288(0x80000, float:7.34684E-40)
        La3:
            r6 = r6 | r12
        La4:
            r12 = 12582912(0xc00000, float:1.7632415E-38)
            r12 = r12 & r1
            if (r12 != 0) goto Lb5
            boolean r12 = r11.C(r0)
            if (r12 == 0) goto Lb2
            r12 = 8388608(0x800000, float:1.1754944E-38)
            goto Lb4
        Lb2:
            r12 = 4194304(0x400000, float:5.877472E-39)
        Lb4:
            r6 = r6 | r12
        Lb5:
            r3 = r3 & r9
            r12 = 100663296(0x6000000, float:2.4074124E-35)
            if (r3 == 0) goto Lbe
            r6 = r6 | r12
        Lbb:
            r12 = r34
            goto Ld0
        Lbe:
            r12 = r12 & r1
            if (r12 != 0) goto Lbb
            r12 = r34
            boolean r16 = r11.C(r12)
            if (r16 == 0) goto Lcc
            r16 = 67108864(0x4000000, float:1.5046328E-36)
            goto Lce
        Lcc:
            r16 = 33554432(0x2000000, float:9.403955E-38)
        Lce:
            r6 = r6 | r16
        Ld0:
            r16 = 805306368(0x30000000, float:4.656613E-10)
            r16 = r1 & r16
            if (r16 != 0) goto Le3
            boolean r16 = r11.C(r8)
            if (r16 == 0) goto Ldf
            r16 = 536870912(0x20000000, float:1.0842022E-19)
            goto Le1
        Ldf:
            r16 = 268435456(0x10000000, float:2.524355E-29)
        Le1:
            r6 = r6 | r16
        Le3:
            r16 = 306783379(0x12492493, float:6.34695E-28)
            r10 = r6 & r16
            r0 = 306783378(0x12492492, float:6.3469493E-28)
            if (r10 != r0) goto L102
            boolean r0 = r11.j()
            if (r0 != 0) goto Lf4
            goto L102
        Lf4:
            r11.I()
            r6 = r29
            r8 = r31
            r1 = r5
            r17 = r11
            r11 = r12
            r4 = r14
            goto L1b4
        L102:
            r11.z0()
            r0 = r1 & 1
            r10 = -57345(0xffffffffffff1fff, float:NaN)
            if (r0 == 0) goto L126
            boolean r0 = r11.g0()
            if (r0 == 0) goto L113
            goto L126
        L113:
            r11.I()
            r0 = r9 & 8
            if (r0 == 0) goto L11c
            r6 = r6 & (-7169(0xffffffffffffe3ff, float:NaN))
        L11c:
            r0 = r6 & r10
            r18 = r29
            r10 = r31
            r7 = r12
            r12 = r0
            r0 = r5
            goto L155
        L126:
            if (r4 == 0) goto L12b
            O0.i$a r0 = O0.i.a.f14365a
            goto L12c
        L12b:
            r0 = r5
        L12c:
            r4 = r9 & 8
            if (r4 == 0) goto L139
            w0.A r4 = p446w0.A.f77935a
            long r4 = p446w0.A.b(r11)
            r6 = r6 & (-7169(0xffffffffffffe3ff, float:NaN))
            goto L13a
        L139:
            r4 = r14
        L13a:
            z0.E1 r14 = Rb.n.f17009d
            java.lang.Object r14 = r11.y(r14)
            bc.a r14 = (p036bc.a) r14
            long r14 = r14.f35659q
            r6 = r6 & r10
            float r10 = com.apple.android.music.ui.modal.H.f50682c
            if (r3 == 0) goto L150
            r3 = 0
            r7 = r3
            r12 = r6
            r18 = r14
            r14 = r4
            goto L155
        L150:
            r7 = r12
            r18 = r14
            r14 = r4
            r12 = r6
        L155:
            r11.Z()
            r3 = 0
            r4 = 12
            a0.g r16 = p003a0.h.b(r10, r10, r3, r3, r4)
            H0.h r13 = com.apple.android.music.ui.modal.Q.f50761a
            com.apple.android.music.ui.modal.w0 r3 = new com.apple.android.music.ui.modal.w0
            r6 = r25
            r5 = r26
            r4 = r36
            r3.<init>(r4, r5, r6, r7, r8)
            r21 = r7
            r4 = 1721724371(0x669f6dd3, float:3.764411E23)
            r5 = r37
            H0.h r3 = H0.i.c(r4, r5, r3, r11)
            int r4 = r12 >> 21
            r4 = r4 & 14
            int r5 = r12 << 3
            r5 = r5 & 112(0x70, float:1.57E-43)
            r4 = r4 | r5
            r17 = 12
            int r5 = r12 >> 12
            r5 = r5 & 896(0x380, float:1.256E-42)
            r4 = r4 | r5
            int r5 = r12 << 18
            r6 = 1879048192(0x70000000, float:1.5845633E29)
            r5 = r5 & r6
            r4 = r4 | r5
            r17 = r11
            r11 = r14
            r14 = 0
            r15 = 0
            r5 = r16
            r16 = r3
            r3 = 0
            r6 = r18
            r18 = r4
            r4 = 0
            r8 = 0
            r19 = r10
            r10 = 0
            r20 = r19
            r19 = 3078(0xc06, float:4.313E-42)
            r22 = r20
            r20 = 6552(0x1998, float:9.181E-42)
            r1 = r0
            r0 = r33
            p446w0.N2.a(r0, r1, r2, r3, r4, r5, r6, r8, r10, r11, r13, r14, r15, r16, r17, r18, r19, r20)
            r4 = r11
            r11 = r21
            r8 = r22
        L1b4:
            z0.S0 r0 = r17.a0()
            if (r0 == 0) goto L1d6
            r2 = r0
            com.apple.android.music.ui.modal.v0 r0 = new com.apple.android.music.ui.modal.v0
            r3 = r26
            r9 = r32
            r10 = r33
            r12 = r35
            r13 = r36
            r14 = r38
            r15 = r39
            r23 = r2
            r2 = r25
            r0.<init>(r1, r2, r3, r4, r6, r8, r9, r10, r11, r12, r13, r14, r15)
            r2 = r23
            r2.f85921d = r0
        L1d6:
            return
    }
}
