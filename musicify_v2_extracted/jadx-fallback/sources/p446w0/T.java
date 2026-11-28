package p446w0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class T {
    public static final void a(O0.i r21, V0.f0 r22, p446w0.N r23, p446w0.P r24, K.M r25, H0.h r26, p506z0.InterfaceC6988n r27, int r28, int r29) {
            r6 = r26
            r7 = r28
            r0 = 1359693790(0x510b47de, float:3.7387887E10)
            r1 = r27
            z0.q r0 = r1.i(r0)
            r1 = r29 & 1
            if (r1 == 0) goto L17
            r2 = r7 | 6
            r3 = r2
            r2 = r21
            goto L2b
        L17:
            r2 = r7 & 6
            if (r2 != 0) goto L28
            r2 = r21
            boolean r3 = r0.O(r2)
            if (r3 == 0) goto L25
            r3 = 4
            goto L26
        L25:
            r3 = 2
        L26:
            r3 = r3 | r7
            goto L2b
        L28:
            r2 = r21
            r3 = r7
        L2b:
            r4 = r7 & 48
            if (r4 != 0) goto L44
            r4 = r29 & 2
            if (r4 != 0) goto L3e
            r4 = r22
            boolean r5 = r0.O(r4)
            if (r5 == 0) goto L40
            r5 = 32
            goto L42
        L3e:
            r4 = r22
        L40:
            r5 = 16
        L42:
            r3 = r3 | r5
            goto L46
        L44:
            r4 = r22
        L46:
            r5 = r7 & 384(0x180, float:5.38E-43)
            if (r5 != 0) goto L5f
            r5 = r29 & 4
            if (r5 != 0) goto L59
            r5 = r23
            boolean r8 = r0.O(r5)
            if (r8 == 0) goto L5b
            r8 = 256(0x100, float:3.59E-43)
            goto L5d
        L59:
            r5 = r23
        L5b:
            r8 = 128(0x80, float:1.8E-43)
        L5d:
            r3 = r3 | r8
            goto L61
        L5f:
            r5 = r23
        L61:
            r8 = r7 & 3072(0xc00, float:4.305E-42)
            if (r8 != 0) goto L7a
            r8 = r29 & 8
            if (r8 != 0) goto L74
            r8 = r24
            boolean r9 = r0.O(r8)
            if (r9 == 0) goto L76
            r9 = 2048(0x800, float:2.87E-42)
            goto L78
        L74:
            r8 = r24
        L76:
            r9 = 1024(0x400, float:1.435E-42)
        L78:
            r3 = r3 | r9
            goto L7c
        L7a:
            r8 = r24
        L7c:
            r9 = r29 & 16
            if (r9 == 0) goto L85
            r3 = r3 | 24576(0x6000, float:3.4438E-41)
        L82:
            r10 = r25
            goto L97
        L85:
            r10 = r7 & 24576(0x6000, float:3.4438E-41)
            if (r10 != 0) goto L82
            r10 = r25
            boolean r11 = r0.O(r10)
            if (r11 == 0) goto L94
            r11 = 16384(0x4000, float:2.2959E-41)
            goto L96
        L94:
            r11 = 8192(0x2000, float:1.148E-41)
        L96:
            r3 = r3 | r11
        L97:
            r11 = 196608(0x30000, float:2.75506E-40)
            r11 = r11 & r7
            if (r11 != 0) goto La8
            boolean r11 = r0.C(r6)
            if (r11 == 0) goto La5
            r11 = 131072(0x20000, float:1.83671E-40)
            goto La7
        La5:
            r11 = 65536(0x10000, float:9.1835E-41)
        La7:
            r3 = r3 | r11
        La8:
            r11 = 74899(0x12493, float:1.04956E-40)
            r11 = r11 & r3
            r12 = 74898(0x12492, float:1.04954E-40)
            r13 = 0
            r14 = 1
            if (r11 == r12) goto Lb5
            r11 = r14
            goto Lb6
        Lb5:
            r11 = r13
        Lb6:
            r12 = r3 & 1
            boolean r11 = r0.s(r12, r11)
            if (r11 == 0) goto L194
            r0.z0()
            r11 = r7 & 1
            if (r11 == 0) goto Le8
            boolean r11 = r0.g0()
            if (r11 == 0) goto Lcc
            goto Le8
        Lcc:
            r0.I()
            r1 = r29 & 2
            if (r1 == 0) goto Ld5
            r3 = r3 & (-113(0xffffffffffffff8f, float:NaN))
        Ld5:
            r1 = r29 & 4
            if (r1 == 0) goto Ldb
            r3 = r3 & (-897(0xfffffffffffffc7f, float:NaN))
        Ldb:
            r1 = r29 & 8
            if (r1 == 0) goto Le1
            r3 = r3 & (-7169(0xffffffffffffe3ff, float:NaN))
        Le1:
            r9 = r4
            r4 = r5
            r1 = r8
            r16 = r10
            r8 = r2
            goto L12e
        Le8:
            if (r1 == 0) goto Led
            O0.i$a r1 = O0.i.a.f14365a
            goto Lee
        Led:
            r1 = r2
        Lee:
            r2 = r29 & 2
            if (r2 == 0) goto Lfb
            y0.J r2 = p486y0.C6898s.f84696c
            V0.f0 r2 = p446w0.C6391d4.b(r2, r0)
            r3 = r3 & (-113(0xffffffffffffff8f, float:NaN))
            goto Lfc
        Lfb:
            r2 = r4
        Lfc:
            r4 = r29 & 4
            if (r4 == 0) goto L10f
            z0.E1 r4 = p446w0.C6478q0.f79637a
            java.lang.Object r4 = r0.y(r4)
            w0.o0 r4 = (p446w0.C6464o0) r4
            w0.N r4 = p446w0.O.c(r4)
            r3 = r3 & (-897(0xfffffffffffffc7f, float:NaN))
            goto L110
        L10f:
            r4 = r5
        L110:
            r5 = r29 & 8
            if (r5 == 0) goto L11e
            r5 = 63
            r8 = 0
            w0.P r5 = p446w0.O.b(r8, r5)
            r3 = r3 & (-7169(0xffffffffffffe3ff, float:NaN))
            r8 = r5
        L11e:
            if (r9 == 0) goto L128
            r5 = 0
            r9 = r8
            r8 = r1
            r1 = r9
            r9 = r2
            r16 = r5
            goto L12e
        L128:
            r9 = r8
            r8 = r1
            r1 = r9
            r9 = r2
            r16 = r10
        L12e:
            r0.Z()
            long r10 = r4.f78419a
            r1.getClass()
            r2 = -1763481333(0xffffffff96e3690b, float:-3.674012E-25)
            r0.P(r2)
            z0.n$a$a r2 = p506z0.InterfaceC6988n.a.f86081a
            r5 = 167751211(0x9ffae2b, float:6.1552804E-33)
            r0.P(r5)
            java.lang.Object r5 = r0.A()
            if (r5 != r2) goto L158
            O1.f r2 = new O1.f
            float r5 = r1.f78454a
            r2.<init>(r5)
            z0.C0 r5 = C4.f.h(r2)
            r0.t(r5)
        L158:
            z0.t0 r5 = (p506z0.InterfaceC7000t0) r5
            r0.Y(r13)
            r0.Y(r13)
            java.lang.Object r2 = r5.getValue()
            O1.f r2 = (O1.f) r2
            float r15 = r2.f14397a
            w0.S r2 = new w0.S
            r2.<init>(r6)
            r5 = -97109725(0xfffffffffa363923, float:-2.3653922E35)
            H0.h r17 = H0.i.c(r5, r14, r2, r0)
            r2 = r3 & 14
            r5 = 12582912(0xc00000, float:1.7632415E-38)
            r2 = r2 | r5
            r5 = r3 & 112(0x70, float:1.57E-43)
            r2 = r2 | r5
            r5 = 3670016(0x380000, float:5.142788E-39)
            int r3 = r3 << 6
            r3 = r3 & r5
            r19 = r2 | r3
            long r12 = r4.f78420b
            r14 = 0
            r20 = 16
            r18 = r0
            p446w0.C6455m5.a(r8, r9, r10, r12, r14, r15, r16, r17, r18, r19, r20)
            r3 = r4
            r2 = r9
            r5 = r16
            r4 = r1
            r1 = r8
            goto L19e
        L194:
            r18 = r0
            r18.I()
            r1 = r2
            r2 = r4
            r3 = r5
            r4 = r8
            r5 = r10
        L19e:
            z0.S0 r9 = r18.a0()
            if (r9 == 0) goto L1ad
            w0.Q r0 = new w0.Q
            r8 = r29
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r9.f85921d = r0
        L1ad:
            return
    }
}
