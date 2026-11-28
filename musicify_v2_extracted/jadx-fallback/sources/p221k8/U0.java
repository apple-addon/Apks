package p221k8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class U0 {
    public static final void a(U.L r22, java.lang.String r23, com.apple.android.music.concerts.z r24, p200j8.C r25, Sb.B3 r26, p200j8.C r27, p308oi.l r28, com.apple.android.music.concerts.ConcertHubLocationPickerFragment.c r29, com.apple.android.music.concerts.ConcertHubLocationPickerFragment.d r30, float r31, N8.q r32, p506z0.InterfaceC6988n r33, int r34) {
            r1 = r22
            r12 = r23
            r13 = r24
            r5 = r26
            r14 = r28
            r9 = r32
            r15 = r34
            java.lang.String r0 = "listState"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "searchResultUiState"
            kotlin.jvm.internal.l.g(r13, r0)
            java.lang.String r0 = "recentLocationsState"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "onUpdateSelection"
            kotlin.jvm.internal.l.g(r14, r0)
            java.lang.String r0 = "metricProvider"
            kotlin.jvm.internal.l.g(r9, r0)
            r0 = -268093853(0xfffffffff0053663, float:-1.6490902E29)
            r2 = r33
            z0.q r0 = r2.i(r0)
            r2 = r15 & 6
            if (r2 != 0) goto L3f
            boolean r2 = r0.O(r1)
            if (r2 == 0) goto L3c
            r2 = 4
            goto L3d
        L3c:
            r2 = 2
        L3d:
            r2 = r2 | r15
            goto L40
        L3f:
            r2 = r15
        L40:
            r6 = r15 & 48
            if (r6 != 0) goto L50
            boolean r6 = r0.O(r12)
            if (r6 == 0) goto L4d
            r6 = 32
            goto L4f
        L4d:
            r6 = 16
        L4f:
            r2 = r2 | r6
        L50:
            r6 = r15 & 384(0x180, float:5.38E-43)
            if (r6 != 0) goto L60
            boolean r6 = r0.O(r13)
            if (r6 == 0) goto L5d
            r6 = 256(0x100, float:3.59E-43)
            goto L5f
        L5d:
            r6 = 128(0x80, float:1.8E-43)
        L5f:
            r2 = r2 | r6
        L60:
            r6 = r15 & 3072(0xc00, float:4.305E-42)
            if (r6 != 0) goto L73
            r6 = r25
            boolean r8 = r0.O(r6)
            if (r8 == 0) goto L6f
            r8 = 2048(0x800, float:2.87E-42)
            goto L71
        L6f:
            r8 = 1024(0x400, float:1.435E-42)
        L71:
            r2 = r2 | r8
            goto L75
        L73:
            r6 = r25
        L75:
            r8 = r15 & 24576(0x6000, float:3.4438E-41)
            if (r8 != 0) goto L85
            boolean r8 = r0.O(r5)
            if (r8 == 0) goto L82
            r8 = 16384(0x4000, float:2.2959E-41)
            goto L84
        L82:
            r8 = 8192(0x2000, float:1.148E-41)
        L84:
            r2 = r2 | r8
        L85:
            r8 = 196608(0x30000, float:2.75506E-40)
            r8 = r8 & r15
            if (r8 != 0) goto L9a
            r8 = r27
            boolean r16 = r0.O(r8)
            if (r16 == 0) goto L95
            r16 = 131072(0x20000, float:1.83671E-40)
            goto L97
        L95:
            r16 = 65536(0x10000, float:9.1835E-41)
        L97:
            r2 = r2 | r16
            goto L9c
        L9a:
            r8 = r27
        L9c:
            r16 = 1572864(0x180000, float:2.204052E-39)
            r16 = r15 & r16
            if (r16 != 0) goto Laf
            boolean r16 = r0.C(r14)
            if (r16 == 0) goto Lab
            r16 = 1048576(0x100000, float:1.469368E-39)
            goto Lad
        Lab:
            r16 = 524288(0x80000, float:7.34684E-40)
        Lad:
            r2 = r2 | r16
        Laf:
            r16 = 12582912(0xc00000, float:1.7632415E-38)
            r16 = r15 & r16
            r10 = r29
            if (r16 != 0) goto Lc4
            boolean r17 = r0.C(r10)
            if (r17 == 0) goto Lc0
            r17 = 8388608(0x800000, float:1.1754944E-38)
            goto Lc2
        Lc0:
            r17 = 4194304(0x400000, float:5.877472E-39)
        Lc2:
            r2 = r2 | r17
        Lc4:
            r17 = 100663296(0x6000000, float:2.4074124E-35)
            r17 = r15 & r17
            r7 = r30
            if (r17 != 0) goto Ld9
            boolean r18 = r0.C(r7)
            if (r18 == 0) goto Ld5
            r18 = 67108864(0x4000000, float:1.5046328E-36)
            goto Ld7
        Ld5:
            r18 = 33554432(0x2000000, float:9.403955E-38)
        Ld7:
            r2 = r2 | r18
        Ld9:
            r18 = 805306368(0x30000000, float:4.656613E-10)
            r18 = r15 & r18
            r11 = r31
            if (r18 != 0) goto Lee
            boolean r19 = r0.d(r11)
            if (r19 == 0) goto Lea
            r19 = 536870912(0x20000000, float:1.0842022E-19)
            goto Lec
        Lea:
            r19 = 268435456(0x10000000, float:2.524355E-29)
        Lec:
            r2 = r2 | r19
        Lee:
            boolean r19 = r0.C(r9)
            if (r19 == 0) goto Lf7
            r19 = 4
            goto Lf9
        Lf7:
            r19 = 2
        Lf9:
            r20 = 306783379(0x12492493, float:6.34695E-28)
            r3 = r2 & r20
            r4 = 306783378(0x12492492, float:6.3469493E-28)
            if (r3 != r4) goto L115
            r3 = r19 & 3
            r4 = 2
            if (r3 != r4) goto L115
            boolean r3 = r0.j()
            if (r3 != 0) goto L10f
            goto L115
        L10f:
            r0.I()
        L112:
            r9 = r0
            goto L246
        L115:
            r3 = 1689864577(0x64b94981, float:2.7343553E22)
            r0.P(r3)
            r3 = 3670016(0x380000, float:5.142788E-39)
            r3 = r3 & r2
            r19 = 1
            r4 = 1048576(0x100000, float:1.469368E-39)
            if (r3 != r4) goto L127
            r3 = r19
            goto L128
        L127:
            r3 = 0
        L128:
            boolean r4 = r0.C(r9)
            r3 = r3 | r4
            java.lang.Object r4 = r0.A()
            z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
            if (r3 != 0) goto L137
            if (r4 != r1) goto L140
        L137:
            V.z r4 = new V.z
            r3 = 4
            r4.<init>(r14, r3, r9)
            r0.t(r4)
        L140:
            oi.l r4 = (p308oi.l) r4
            r3 = 0
            r0.Y(r3)
            if (r12 == 0) goto L1a3
            int r3 = r12.length()
            if (r3 != 0) goto L14f
            goto L1a3
        L14f:
            r1 = 847823325(0x3288c1dd, float:1.5920643E-8)
            r0.P(r1)
            boolean r1 = r13 instanceof com.apple.android.music.concerts.z.c
            if (r1 == 0) goto L16d
            r1 = 847898252(0x3289e68c, float:1.605374E-8)
            r0.P(r1)
            r1 = r13
            com.apple.android.music.concerts.z$c r1 = (com.apple.android.music.concerts.z.c) r1
            Sb.B3<j8.C> r1 = r1.f42903a
            r2 = 6
            p221k8.C5231u1.a(r4, r1, r0, r2)
            r3 = 0
            r0.Y(r3)
            goto L196
        L16d:
            r3 = 0
            boolean r1 = r13 instanceof com.apple.android.music.concerts.z.b
            r4 = 0
            if (r1 == 0) goto L184
            r1 = 848193403(0x328e677b, float:1.6578033E-8)
            r0.P(r1)
            r1 = r13
            com.apple.android.music.concerts.z$b r1 = (com.apple.android.music.concerts.z.b) r1
            r1 = 2
            Sb.C2189f1.d(r4, r4, r0, r3, r1)
            r0.Y(r3)
            goto L196
        L184:
            boolean r1 = r13 instanceof com.apple.android.music.concerts.z.a
            if (r1 == 0) goto L19b
            r1 = 848320627(0x32905873, float:1.6804028E-8)
            r0.P(r1)
            r1 = r2 & 112(0x70, float:1.57E-43)
            p221k8.Z0.a(r1, r4, r12, r0)
            r0.Y(r3)
        L196:
            r0.Y(r3)
            goto L112
        L19b:
            r1 = 1689917429(0x64ba17f5, float:2.7462565E22)
            ai.n r0 = J3.A.a(r1, r0, r3)
            throw r0
        L1a3:
            r3 = 846558401(0x327574c1, float:1.4287424E-8)
            r0.P(r3)
            r3 = 1689878268(0x64b97efc, float:2.7374383E22)
            r0.P(r3)
            r3 = 458752(0x70000, float:6.42848E-40)
            r3 = r3 & r2
            r5 = 131072(0x20000, float:1.83671E-40)
            if (r3 != r5) goto L1b9
            r3 = r19
            goto L1ba
        L1b9:
            r3 = 0
        L1ba:
            boolean r5 = r0.O(r4)
            r3 = r3 | r5
            r5 = r2 & 7168(0x1c00, float:1.0045E-41)
            r33 = r2
            r2 = 2048(0x800, float:2.87E-42)
            if (r5 != r2) goto L1ca
            r2 = r19
            goto L1cb
        L1ca:
            r2 = 0
        L1cb:
            r2 = r2 | r3
            r3 = 29360128(0x1c00000, float:7.052966E-38)
            r3 = r33 & r3
            r5 = 8388608(0x800000, float:1.1754944E-38)
            if (r3 != r5) goto L1d7
            r3 = r19
            goto L1d8
        L1d7:
            r3 = 0
        L1d8:
            r2 = r2 | r3
            r3 = 57344(0xe000, float:8.0356E-41)
            r3 = r33 & r3
            r5 = 16384(0x4000, float:2.2959E-41)
            if (r3 != r5) goto L1e5
            r3 = r19
            goto L1e6
        L1e5:
            r3 = 0
        L1e6:
            r2 = r2 | r3
            r3 = 234881024(0xe000000, float:1.5777218E-30)
            r3 = r33 & r3
            r5 = 67108864(0x4000000, float:1.5046328E-36)
            if (r3 != r5) goto L1f2
            r3 = r19
            goto L1f3
        L1f2:
            r3 = 0
        L1f3:
            r2 = r2 | r3
            boolean r3 = r0.C(r9)
            r2 = r2 | r3
            r3 = 1879048192(0x70000000, float:1.5845633E29)
            r3 = r33 & r3
            r5 = 536870912(0x20000000, float:1.0842022E-19)
            if (r3 != r5) goto L202
            goto L204
        L202:
            r19 = 0
        L204:
            r2 = r2 | r19
            java.lang.Object r3 = r0.A()
            if (r2 != 0) goto L213
            if (r3 != r1) goto L20f
            goto L213
        L20f:
            r1 = r33
            r11 = 0
            goto L226
        L213:
            k8.Q0 r2 = new k8.Q0
            r1 = r33
            r5 = r6
            r3 = r8
            r6 = r10
            r10 = r11
            r11 = 0
            r8 = r7
            r7 = r26
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10)
            r0.t(r2)
            r3 = r2
        L226:
            r8 = r3
            oi.l r8 = (p308oi.l) r8
            r0.Y(r11)
            int r1 = r1 << 3
            r10 = r1 & 112(0x70, float:1.57E-43)
            r6 = 0
            r7 = 0
            r9 = r0
            r0 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r21 = r11
            r11 = 509(0x1fd, float:7.13E-43)
            r1 = r22
            r12 = r21
            U.C2403c.a(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r9.Y(r12)
        L246:
            z0.S0 r0 = r9.a0()
            if (r0 == 0) goto L26a
            r1 = r0
            k8.R0 r0 = new k8.R0
            r2 = r23
            r4 = r25
            r5 = r26
            r6 = r27
            r8 = r29
            r9 = r30
            r10 = r31
            r11 = r32
            r3 = r13
            r7 = r14
            r12 = r15
            r13 = r1
            r1 = r22
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            r13.f85921d = r0
        L26a:
            return
    }
}
