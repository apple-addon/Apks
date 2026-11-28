package p446w0;

/* JADX INFO: renamed from: w0.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6456n {
    public static final void a(p308oi.a r32, H0.h r33, O0.i r34, p308oi.p r35, p308oi.p r36, H0.h r37, V0.f0 r38, long r39, long r41, long r43, long r45, float r47, S1.H r48, p506z0.InterfaceC6988n r49, int r50, int r51, int r52) {
            r0 = r50
            r1 = r51
            r2 = r52
            r4 = 32
            r7 = 128(0x80, float:1.8E-43)
            r8 = 256(0x100, float:3.59E-43)
            r9 = 94478519(0x5a1a0b7, float:1.5199405E-35)
            r10 = r49
            z0.q r9 = r10.i(r9)
            r10 = r0 & 6
            if (r10 != 0) goto L26
            r10 = r32
            boolean r11 = r9.C(r10)
            if (r11 == 0) goto L23
            r11 = 4
            goto L24
        L23:
            r11 = 2
        L24:
            r11 = r11 | r0
            goto L29
        L26:
            r10 = r32
            r11 = r0
        L29:
            r12 = r0 & 48
            if (r12 != 0) goto L3b
            r12 = r33
            boolean r13 = r9.C(r12)
            if (r13 == 0) goto L37
            r13 = r4
            goto L39
        L37:
            r13 = 16
        L39:
            r11 = r11 | r13
            goto L3d
        L3b:
            r12 = r33
        L3d:
            r13 = r0 & 384(0x180, float:5.38E-43)
            if (r13 != 0) goto L4e
            r13 = r34
            boolean r14 = r9.O(r13)
            if (r14 == 0) goto L4b
            r14 = r8
            goto L4c
        L4b:
            r14 = r7
        L4c:
            r11 = r11 | r14
            goto L50
        L4e:
            r13 = r34
        L50:
            r14 = r0 & 3072(0xc00, float:4.305E-42)
            r16 = 2048(0x800, float:2.87E-42)
            if (r14 != 0) goto L66
            r14 = r35
            boolean r17 = r9.C(r14)
            if (r17 == 0) goto L61
            r17 = r16
            goto L63
        L61:
            r17 = 1024(0x400, float:1.435E-42)
        L63:
            r11 = r11 | r17
            goto L68
        L66:
            r14 = r35
        L68:
            r17 = 16
            r3 = r11 | 24576(0x6000, float:3.4438E-41)
            r4 = r4 & r2
            if (r4 == 0) goto L76
            r3 = 221184(0x36000, float:3.09945E-40)
            r3 = r3 | r11
        L73:
            r11 = r36
            goto L8a
        L76:
            r11 = 196608(0x30000, float:2.75506E-40)
            r11 = r11 & r0
            if (r11 != 0) goto L73
            r11 = r36
            boolean r18 = r9.C(r11)
            if (r18 == 0) goto L86
            r18 = 131072(0x20000, float:1.83671E-40)
            goto L88
        L86:
            r18 = 65536(0x10000, float:9.1835E-41)
        L88:
            r3 = r3 | r18
        L8a:
            r18 = 1572864(0x180000, float:2.204052E-39)
            r18 = r0 & r18
            r5 = r37
            if (r18 != 0) goto La2
            r18 = 2
            boolean r19 = r9.C(r5)
            if (r19 == 0) goto L9d
            r19 = 1048576(0x100000, float:1.469368E-39)
            goto L9f
        L9d:
            r19 = 524288(0x80000, float:7.34684E-40)
        L9f:
            r3 = r3 | r19
            goto La4
        La2:
            r18 = 2
        La4:
            r19 = 12582912(0xc00000, float:1.7632415E-38)
            r19 = r0 & r19
            if (r19 != 0) goto Lc2
            r19 = 1
            r6 = r2 & 128(0x80, float:1.8E-43)
            if (r6 != 0) goto Lbb
            r6 = r38
            boolean r20 = r9.O(r6)
            if (r20 == 0) goto Lbd
            r20 = 8388608(0x800000, float:1.1754944E-38)
            goto Lbf
        Lbb:
            r6 = r38
        Lbd:
            r20 = 4194304(0x400000, float:5.877472E-39)
        Lbf:
            r3 = r3 | r20
            goto Lc6
        Lc2:
            r6 = r38
            r19 = 1
        Lc6:
            r20 = 100663296(0x6000000, float:2.4074124E-35)
            r20 = r0 & r20
            if (r20 != 0) goto Le0
            r15 = r2 & 256(0x100, float:3.59E-43)
            r7 = r39
            if (r15 != 0) goto Ldb
            boolean r21 = r9.f(r7)
            if (r21 == 0) goto Ldb
            r21 = 67108864(0x4000000, float:1.5046328E-36)
            goto Ldd
        Ldb:
            r21 = 33554432(0x2000000, float:9.403955E-38)
        Ldd:
            r3 = r3 | r21
            goto Le2
        Le0:
            r7 = r39
        Le2:
            r21 = 805306368(0x30000000, float:4.656613E-10)
            r21 = r0 & r21
            if (r21 != 0) goto Lec
            r21 = 268435456(0x10000000, float:2.524355E-29)
            r3 = r3 | r21
        Lec:
            r21 = r1 & 6
            if (r21 != 0) goto Lf3
            r18 = r1 | 2
            goto Lf5
        Lf3:
            r18 = r1
        Lf5:
            r21 = r1 & 48
            if (r21 != 0) goto Lfb
            r18 = r18 | 16
        Lfb:
            r15 = r18
            r0 = r15 | 384(0x180, float:5.38E-43)
            r18 = r0
            r0 = r2 & 8192(0x2000, float:1.148E-41)
            if (r0 == 0) goto L10d
            r15 = r15 | 3456(0xd80, float:4.843E-42)
            r16 = r0
            r0 = r15
            r15 = r48
            goto L12b
        L10d:
            r15 = r1 & 3072(0xc00, float:4.305E-42)
            if (r15 != 0) goto L125
            r15 = r48
            boolean r21 = r9.O(r15)
            if (r21 == 0) goto L11a
            goto L11c
        L11a:
            r16 = 1024(0x400, float:1.435E-42)
        L11c:
            r16 = r18 | r16
            r31 = r16
            r16 = r0
            r0 = r31
            goto L12b
        L125:
            r15 = r48
            r16 = r0
            r0 = r18
        L12b:
            r18 = 306783379(0x12492493, float:6.34695E-28)
            r1 = r3 & r18
            r49 = r3
            r3 = 306783378(0x12492492, float:6.3469493E-28)
            r18 = r4
            r4 = 0
            if (r1 != r3) goto L143
            r1 = r0 & 1171(0x493, float:1.641E-42)
            r3 = 1170(0x492, float:1.64E-42)
            if (r1 == r3) goto L141
            goto L143
        L141:
            r1 = r4
            goto L145
        L143:
            r1 = r19
        L145:
            r3 = r49 & 1
            boolean r1 = r9.s(r3, r1)
            if (r1 == 0) goto L21a
            r9.z0()
            r1 = r50 & 1
            r3 = -1879048193(0xffffffff8fffffff, float:-2.5243547E-29)
            r19 = -234881025(0xfffffffff1ffffff, float:-2.535301E30)
            r21 = -29360129(0xfffffffffe3fffff, float:-6.380294E37)
            if (r1 == 0) goto L18c
            boolean r1 = r9.g0()
            if (r1 == 0) goto L164
            goto L18c
        L164:
            r9.I()
            r1 = 128(0x80, float:1.8E-43)
            r1 = r1 & r2
            if (r1 == 0) goto L171
            r1 = r49 & r21
        L16e:
            r4 = 256(0x100, float:3.59E-43)
            goto L174
        L171:
            r1 = r49
            goto L16e
        L174:
            r4 = r4 & r2
            if (r4 == 0) goto L179
            r1 = r1 & r19
        L179:
            r1 = r1 & r3
            r0 = r0 & (-127(0xffffffffffffff81, float:NaN))
            r19 = r41
            r21 = r43
            r23 = r45
            r25 = r47
            r16 = r6
            r17 = r7
            r26 = r15
            goto L1f3
        L18c:
            if (r18 == 0) goto L190
            r1 = 0
            r11 = r1
        L190:
            r15 = 128(0x80, float:1.8E-43)
            r1 = r2 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L1a3
            float r1 = p446w0.C6365a.f78864a
            y0.J r1 = p486y0.C6895o.f84670d
            V0.f0 r1 = p446w0.C6391d4.b(r1, r9)
            r6 = r49 & r21
        L1a0:
            r15 = 256(0x100, float:3.59E-43)
            goto L1a7
        L1a3:
            r1 = r6
            r6 = r49
            goto L1a0
        L1a7:
            r15 = r15 & r2
            if (r15 == 0) goto L1b4
            float r7 = p446w0.C6365a.f78864a
            y0.m r7 = p486y0.C6895o.f84669c
            long r7 = p446w0.C6478q0.e(r7, r9)
            r6 = r6 & r19
        L1b4:
            float r15 = p446w0.C6365a.f78864a
            y0.m r15 = p486y0.C6895o.f84675i
            long r17 = p446w0.C6478q0.e(r15, r9)
            r3 = r3 & r6
            y0.m r6 = p486y0.C6895o.f84671e
            long r19 = p446w0.C6478q0.e(r6, r9)
            y0.m r6 = p486y0.C6895o.f84673g
            long r21 = p446w0.C6478q0.e(r6, r9)
            r0 = r0 & (-127(0xffffffffffffff81, float:NaN))
            float r6 = p446w0.C6365a.f78864a
            if (r16 == 0) goto L1e9
            S1.H r15 = new S1.H
            r36 = r0
            r0 = 7
            r15.<init>(r0, r4, r4)
            r0 = r36
            r16 = r1
            r1 = r3
            r25 = r6
            r26 = r15
        L1e0:
            r23 = r21
            r21 = r19
            r19 = r17
            r17 = r7
            goto L1f3
        L1e9:
            r36 = r0
            r26 = r48
            r16 = r1
            r1 = r3
            r25 = r6
            goto L1e0
        L1f3:
            r9.Z()
            r3 = 2147483646(0x7ffffffe, float:NaN)
            r28 = r1 & r3
            r0 = r0 & 8190(0x1ffe, float:1.1477E-41)
            r15 = r14
            r14 = r11
            r11 = r12
            r12 = r13
            r13 = r15
            r29 = r0
            r15 = r5
            r27 = r9
            p446w0.C6442l.c(r10, r11, r12, r13, r14, r15, r16, r17, r19, r21, r23, r25, r26, r27, r28, r29)
            r5 = r14
            r7 = r16
            r8 = r17
            r10 = r19
            r12 = r21
            r14 = r23
            r16 = r25
            r17 = r26
            goto L22c
        L21a:
            r27 = r9
            r27.I()
            r12 = r43
            r14 = r45
            r16 = r47
            r17 = r48
            r8 = r7
            r5 = r11
            r10 = r41
            r7 = r6
        L22c:
            z0.S0 r0 = r27.a0()
            if (r0 == 0) goto L24e
            r1 = r0
            w0.m r0 = new w0.m
            r3 = r34
            r4 = r35
            r6 = r37
            r18 = r50
            r19 = r51
            r30 = r1
            r20 = r2
            r1 = r32
            r2 = r33
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r10, r12, r14, r16, r17, r18, r19, r20)
            r1 = r30
            r1.f85921d = r0
        L24e:
            return
    }
}
