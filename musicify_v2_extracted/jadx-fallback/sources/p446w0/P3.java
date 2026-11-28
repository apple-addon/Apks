package p446w0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class P3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f78473a = 0.0f;

    static {
            r0 = 16
            float r0 = (float) r0
            p446w0.P3.f78473a = r0
            return
    }

    public static final void a(O0.i r30, H0.h r31, H0.h r32, H0.h r33, H0.h r34, int r35, long r36, long r38, S.k1 r40, H0.h r41, p506z0.InterfaceC6988n r42, int r43, int r44) {
            r13 = r43
            r14 = r44
            r0 = 4
            r1 = 128(0x80, float:1.8E-43)
            r2 = -1211482744(0xffffffffb7ca3d88, float:-2.410893E-5)
            r3 = r42
            z0.q r2 = r3.i(r2)
            r3 = 1
            r4 = r14 & 1
            r5 = 2
            if (r4 == 0) goto L1c
            r6 = r13 | 6
            r7 = r6
            r6 = r30
            goto L30
        L1c:
            r6 = r13 & 6
            if (r6 != 0) goto L2d
            r6 = r30
            boolean r7 = r2.O(r6)
            if (r7 == 0) goto L2a
            r7 = r0
            goto L2b
        L2a:
            r7 = r5
        L2b:
            r7 = r7 | r13
            goto L30
        L2d:
            r6 = r30
            r7 = r13
        L30:
            r8 = r14 & 2
            if (r8 == 0) goto L39
            r7 = r7 | 48
        L36:
            r9 = r31
            goto L4b
        L39:
            r9 = r13 & 48
            if (r9 != 0) goto L36
            r9 = r31
            boolean r10 = r2.C(r9)
            if (r10 == 0) goto L48
            r10 = 32
            goto L4a
        L48:
            r10 = 16
        L4a:
            r7 = r7 | r10
        L4b:
            r0 = r0 & r14
            if (r0 == 0) goto L53
            r7 = r7 | 384(0x180, float:5.38E-43)
        L50:
            r10 = r32
            goto L64
        L53:
            r10 = r13 & 384(0x180, float:5.38E-43)
            if (r10 != 0) goto L50
            r10 = r32
            boolean r11 = r2.C(r10)
            if (r11 == 0) goto L62
            r11 = 256(0x100, float:3.59E-43)
            goto L63
        L62:
            r11 = r1
        L63:
            r7 = r7 | r11
        L64:
            r11 = 224256(0x36c00, float:3.1425E-40)
            r7 = r7 | r11
            r11 = 1572864(0x180000, float:2.204052E-39)
            r11 = r11 & r13
            if (r11 != 0) goto L82
            r11 = r14 & 64
            if (r11 != 0) goto L7c
            r11 = r36
            boolean r15 = r2.f(r11)
            if (r15 == 0) goto L7e
            r15 = 1048576(0x100000, float:1.469368E-39)
            goto L80
        L7c:
            r11 = r36
        L7e:
            r15 = 524288(0x80000, float:7.34684E-40)
        L80:
            r7 = r7 | r15
            goto L84
        L82:
            r11 = r36
        L84:
            r15 = 12582912(0xc00000, float:1.7632415E-38)
            r16 = r13 & r15
            if (r16 != 0) goto La6
            r5 = r14 & 128(0x80, float:1.8E-43)
            if (r5 != 0) goto L9c
            r5 = r3
            r16 = r4
            r3 = r38
            boolean r17 = r2.f(r3)
            if (r17 == 0) goto La1
            r17 = 8388608(0x800000, float:1.1754944E-38)
            goto La3
        L9c:
            r5 = r3
            r16 = r4
            r3 = r38
        La1:
            r17 = 4194304(0x400000, float:5.877472E-39)
        La3:
            r7 = r7 | r17
            goto Lab
        La6:
            r5 = r3
            r16 = r4
            r3 = r38
        Lab:
            r17 = 33554432(0x2000000, float:9.403955E-38)
            r7 = r7 | r17
            r17 = 306783379(0x12492493, float:6.34695E-28)
            r18 = r5
            r5 = r7 & r17
            r17 = r15
            r15 = 306783378(0x12492492, float:6.3469493E-28)
            r19 = 0
            if (r5 == r15) goto Lc2
            r5 = r18
            goto Lc4
        Lc2:
            r5 = r19
        Lc4:
            r15 = r7 & 1
            boolean r5 = r2.s(r15, r5)
            if (r5 == 0) goto L1d0
            r2.z0()
            r5 = r13 & 1
            r15 = -234881025(0xfffffffff1ffffff, float:-2.535301E30)
            r19 = -29360129(0xfffffffffe3fffff, float:-6.380294E37)
            r20 = -3670017(0xffffffffffc7ffff, float:NaN)
            if (r5 == 0) goto L108
            boolean r5 = r2.g0()
            if (r5 == 0) goto Le3
            goto L108
        Le3:
            r2.I()
            r0 = r14 & 64
            if (r0 == 0) goto Lec
            r7 = r7 & r20
        Lec:
            r0 = r14 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto Lf2
            r7 = r7 & r19
        Lf2:
            r0 = r7 & r15
            r8 = r34
            r1 = r35
            r19 = r3
            r5 = r6
            r6 = r9
            r3 = r40
            r4 = r0
            r0 = r33
        L101:
            r9 = r17
            r7 = r18
            r17 = r11
            goto L153
        L108:
            if (r16 == 0) goto L10d
            O0.i$a r5 = O0.i.a.f14365a
            goto L10e
        L10d:
            r5 = r6
        L10e:
            if (r8 == 0) goto L113
            H0.h r6 = p446w0.C6498t0.f79752a
            goto L114
        L113:
            r6 = r9
        L114:
            if (r0 == 0) goto L119
            H0.h r0 = p446w0.C6498t0.f79753b
            r10 = r0
        L119:
            H0.h r0 = p446w0.C6498t0.f79754c
            H0.h r8 = p446w0.C6498t0.f79755d
            r9 = r14 & 64
            if (r9 == 0) goto L12d
            z0.E1 r9 = p446w0.C6478q0.f79637a
            java.lang.Object r9 = r2.y(r9)
            w0.o0 r9 = (p446w0.C6464o0) r9
            long r11 = r9.f79535n
            r7 = r7 & r20
        L12d:
            r1 = r1 & r14
            if (r1 == 0) goto L136
            long r3 = p446w0.C6478q0.b(r11, r2)
            r7 = r7 & r19
        L136:
            java.util.WeakHashMap<android.view.View, S.w1> r1 = S.w1.f18866x
            S.w1 r1 = S.w1.a.c(r2)
            S.w1 r9 = S.w1.a.c(r2)
            r16 = r15
            S.k1 r15 = new S.k1
            S.b r9 = r9.f18868b
            S.b r1 = r1.f18873g
            r15.<init>(r1, r9)
            r1 = r7 & r16
            r19 = r3
            r3 = r15
            r4 = r1
            r1 = 2
            goto L101
        L153:
            r2.Z()
            boolean r11 = r2.O(r3)
            java.lang.Object r12 = r2.A()
            z0.n$a$a r15 = p506z0.InterfaceC6988n.a.f86081a
            if (r11 != 0) goto L164
            if (r12 != r15) goto L16c
        L164:
            x0.i0 r12 = new x0.i0
            r12.<init>(r3)
            r2.t(r12)
        L16c:
            x0.i0 r12 = (p466x0.C6739i0) r12
            boolean r11 = r2.O(r12)
            boolean r16 = r2.O(r3)
            r11 = r11 | r16
            java.lang.Object r7 = r2.A()
            if (r11 != 0) goto L180
            if (r7 != r15) goto L189
        L180:
            Q7.j r7 = new Q7.j
            r11 = 5
            r7.<init>(r12, r11, r3)
            r2.t(r7)
        L189:
            oi.l r7 = (p308oi.l) r7
            O0.i r15 = S.y1.b(r5, r7)
            w0.I3 r7 = new w0.I3
            r33 = r41
            r34 = r0
            r31 = r1
            r32 = r6
            r30 = r7
            r35 = r8
            r37 = r10
            r36 = r12
            r30.<init>(r31, r32, r33, r34, r35, r36, r37)
            r11 = 848889571(0x329906e3, float:1.7814676E-8)
            r12 = 1
            H0.h r24 = H0.i.c(r11, r12, r7, r2)
            int r4 = r4 >> 12
            r7 = r4 & 896(0x380, float:1.256E-42)
            r7 = r7 | r9
            r4 = r4 & 7168(0x1c00, float:1.0045E-41)
            r26 = r7 | r4
            r22 = 0
            r23 = 0
            r16 = 0
            r21 = 0
            r27 = 114(0x72, float:1.6E-43)
            r25 = r2
            p446w0.C6455m5.a(r15, r16, r17, r19, r21, r22, r23, r24, r25, r26, r27)
            r4 = r0
            r11 = r3
            r2 = r6
            r3 = r10
            r9 = r19
            r6 = r1
            r1 = r5
            r5 = r8
            r7 = r17
            goto L1e5
        L1d0:
            r25 = r2
            r25.I()
            r5 = r34
            r1 = r6
            r2 = r9
            r7 = r11
            r6 = r35
            r11 = r40
            r28 = r3
            r4 = r33
            r3 = r10
            r9 = r28
        L1e5:
            z0.S0 r15 = r25.a0()
            if (r15 == 0) goto L1f4
            w0.E3 r0 = new w0.E3
            r12 = r41
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r9, r11, r12, r13, r14)
            r15.f85921d = r0
        L1f4:
            return
    }

    public static final void b(int r18, H0.h r19, H0.h r20, H0.h r21, H0.h r22, S.t1 r23, H0.h r24, p506z0.InterfaceC6988n r25, int r26) {
            r2 = r19
            r3 = r20
            r4 = r21
            r5 = r22
            r7 = r24
            r0 = -280287501(0xffffffffef4b26f3, float:-6.2872544E28)
            r1 = r25
            z0.q r0 = r1.i(r0)
            r13 = r18
            boolean r1 = r0.e(r13)
            if (r1 == 0) goto L1d
            r1 = 4
            goto L1e
        L1d:
            r1 = 2
        L1e:
            r1 = r26 | r1
            boolean r8 = r0.C(r2)
            r9 = 32
            if (r8 == 0) goto L2a
            r8 = r9
            goto L2c
        L2a:
            r8 = 16
        L2c:
            r1 = r1 | r8
            boolean r8 = r0.C(r3)
            if (r8 == 0) goto L36
            r8 = 256(0x100, float:3.59E-43)
            goto L38
        L36:
            r8 = 128(0x80, float:1.8E-43)
        L38:
            r1 = r1 | r8
            boolean r8 = r0.C(r4)
            r11 = 2048(0x800, float:2.87E-42)
            if (r8 == 0) goto L43
            r8 = r11
            goto L45
        L43:
            r8 = 1024(0x400, float:1.435E-42)
        L45:
            r1 = r1 | r8
            boolean r8 = r0.C(r5)
            if (r8 == 0) goto L4f
            r8 = 16384(0x4000, float:2.2959E-41)
            goto L51
        L4f:
            r8 = 8192(0x2000, float:1.148E-41)
        L51:
            r1 = r1 | r8
            r8 = r23
            boolean r14 = r0.O(r8)
            if (r14 == 0) goto L5d
            r14 = 131072(0x20000, float:1.83671E-40)
            goto L5f
        L5d:
            r14 = 65536(0x10000, float:9.1835E-41)
        L5f:
            r1 = r1 | r14
            boolean r14 = r0.C(r7)
            if (r14 == 0) goto L69
            r14 = 1048576(0x100000, float:1.469368E-39)
            goto L6b
        L69:
            r14 = 524288(0x80000, float:7.34684E-40)
        L6b:
            r1 = r1 | r14
            r14 = 599187(0x92493, float:8.3964E-40)
            r14 = r14 & r1
            r15 = 1
            r6 = 599186(0x92492, float:8.39638E-40)
            if (r14 == r6) goto L78
            r6 = r15
            goto L79
        L78:
            r6 = 0
        L79:
            r14 = r1 & 1
            boolean r6 = r0.s(r14, r6)
            if (r6 == 0) goto L19a
            java.lang.Object r6 = r0.A()
            z0.n$a$a r14 = p506z0.InterfaceC6988n.a.f86081a
            if (r6 != r14) goto L91
            w0.L3 r6 = new w0.L3
            r6.<init>()
            r0.t(r6)
        L91:
            w0.L3 r6 = (p446w0.L3) r6
            r10 = r1 & 112(0x70, float:1.57E-43)
            if (r10 != r9) goto L99
            r9 = r15
            goto L9a
        L99:
            r9 = 0
        L9a:
            java.lang.Object r10 = r0.A()
            if (r9 != 0) goto La2
            if (r10 != r14) goto Lb2
        La2:
            w0.O3 r9 = new w0.O3
            r9.<init>(r2)
            H0.h r10 = new H0.h
            r12 = 605195056(0x24128b30, float:3.17766E-17)
            r10.<init>(r12, r9, r15)
            r0.t(r10)
        Lb2:
            oi.p r10 = (p308oi.p) r10
            r9 = r1 & 7168(0x1c00, float:1.0045E-41)
            if (r9 != r11) goto Lba
            r9 = r15
            goto Lbb
        Lba:
            r9 = 0
        Lbb:
            java.lang.Object r11 = r0.A()
            if (r9 != 0) goto Lc3
            if (r11 != r14) goto Ld3
        Lc3:
            w0.N3 r9 = new w0.N3
            r9.<init>(r4)
            H0.h r11 = new H0.h
            r12 = 418899191(0x18f7e4f7, float:6.40792E-24)
            r11.<init>(r12, r9, r15)
            r0.t(r11)
        Ld3:
            oi.p r11 = (p308oi.p) r11
            r9 = 57344(0xe000, float:8.0356E-41)
            r9 = r9 & r1
            r12 = 16384(0x4000, float:2.2959E-41)
            if (r9 != r12) goto Ldf
            r9 = r15
            goto Le0
        Ldf:
            r9 = 0
        Le0:
            java.lang.Object r12 = r0.A()
            if (r9 != 0) goto Le8
            if (r12 != r14) goto Lf9
        Le8:
            w0.M3 r9 = new w0.M3
            r12 = 0
            r9.<init>(r5, r12)
            H0.h r12 = new H0.h
            r2 = 338600263(0x142ea147, float:8.8165614E-27)
            r12.<init>(r2, r9, r15)
            r0.t(r12)
        Lf9:
            oi.p r12 = (p308oi.p) r12
            r2 = r1 & 896(0x380, float:1.256E-42)
            r9 = 256(0x100, float:3.59E-43)
            if (r2 != r9) goto L103
            r2 = r15
            goto L104
        L103:
            r2 = 0
        L104:
            java.lang.Object r9 = r0.A()
            if (r2 != 0) goto L110
            if (r9 != r14) goto L10d
            goto L110
        L10d:
            r17 = r1
            goto L122
        L110:
            w0.J3 r2 = new w0.J3
            r2.<init>(r3, r6)
            H0.h r9 = new H0.h
            r17 = r1
            r1 = -1776388365(0xffffffff961e76f3, float:-1.2800672E-25)
            r9.<init>(r1, r2, r15)
            r0.t(r9)
        L122:
            oi.p r9 = (p308oi.p) r9
            r1 = 3670016(0x380000, float:5.142788E-39)
            r1 = r17 & r1
            r2 = 1048576(0x100000, float:1.469368E-39)
            if (r1 != r2) goto L12e
            r1 = r15
            goto L12f
        L12e:
            r1 = 0
        L12f:
            java.lang.Object r2 = r0.A()
            if (r1 != 0) goto L137
            if (r2 != r14) goto L147
        L137:
            w0.K3 r1 = new w0.K3
            r1.<init>(r7)
            H0.h r2 = new H0.h
            r3 = -1731662488(0xffffffff98c8ed68, float:-5.1938507E-24)
            r2.<init>(r3, r1, r15)
            r0.t(r2)
        L147:
            oi.p r2 = (p308oi.p) r2
            r1 = 458752(0x70000, float:6.42848E-40)
            r1 = r17 & r1
            r3 = 131072(0x20000, float:1.83671E-40)
            if (r1 != r3) goto L153
            r1 = r15
            goto L154
        L153:
            r1 = 0
        L154:
            boolean r3 = r0.O(r10)
            r1 = r1 | r3
            boolean r3 = r0.O(r11)
            r1 = r1 | r3
            boolean r3 = r0.O(r12)
            r1 = r1 | r3
            r3 = r17 & 14
            r15 = 4
            if (r3 != r15) goto L16a
            r3 = 1
            goto L16b
        L16a:
            r3 = 0
        L16b:
            r1 = r1 | r3
            boolean r3 = r0.O(r2)
            r1 = r1 | r3
            boolean r3 = r0.O(r9)
            r1 = r1 | r3
            java.lang.Object r3 = r0.A()
            if (r1 != 0) goto L182
            if (r3 != r14) goto L17f
            goto L182
        L17f:
            r1 = 1
            r2 = 0
            goto L193
        L182:
            w0.F3 r8 = new w0.F3
            r14 = r2
            r15 = r6
            r16 = r9
            r1 = 1
            r2 = 0
            r9 = r23
            r8.<init>(r9, r10, r11, r12, r13, r14, r15, r16)
            r0.t(r8)
            r3 = r8
        L193:
            oi.p r3 = (p308oi.p) r3
            r6 = 0
            p252m1.K0.a(r6, r3, r0, r2, r1)
            goto L19d
        L19a:
            r0.I()
        L19d:
            z0.S0 r9 = r0.a0()
            if (r9 == 0) goto L1b4
            w0.G3 r0 = new w0.G3
            r1 = r18
            r2 = r19
            r3 = r20
            r6 = r23
            r8 = r26
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r9.f85921d = r0
        L1b4:
            return
    }
}
