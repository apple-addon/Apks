package p221k8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class V1 {
    public static final void a(O0.i r35, java.lang.String r36, java.lang.String r37, java.lang.String r38, java.lang.String r39, java.time.LocalDateTime r40, java.lang.String r41, V0.C2558y r42, float r43, p003a0.g r44, p199j7.a r45, int r46, p506z0.InterfaceC6988n r47, int r48) {
            r1 = r35
            r6 = r44
            r0 = r48
            java.lang.String r2 = "artworkShape"
            kotlin.jvm.internal.l.g(r6, r2)
            r2 = 1843617781(0x6de35ff5, float:8.796138E27)
            r3 = r47
            z0.q r2 = r3.i(r2)
            r3 = r0 & 6
            if (r3 != 0) goto L23
            boolean r3 = r2.O(r1)
            if (r3 == 0) goto L20
            r3 = 4
            goto L21
        L20:
            r3 = 2
        L21:
            r3 = r3 | r0
            goto L24
        L23:
            r3 = r0
        L24:
            r5 = r0 & 48
            r7 = 16
            r8 = 32
            r11 = r36
            if (r5 != 0) goto L38
            boolean r5 = r2.O(r11)
            if (r5 == 0) goto L36
            r5 = r8
            goto L37
        L36:
            r5 = r7
        L37:
            r3 = r3 | r5
        L38:
            r5 = r0 & 384(0x180, float:5.38E-43)
            r15 = r37
            if (r5 != 0) goto L4a
            boolean r5 = r2.O(r15)
            if (r5 == 0) goto L47
            r5 = 256(0x100, float:3.59E-43)
            goto L49
        L47:
            r5 = 128(0x80, float:1.8E-43)
        L49:
            r3 = r3 | r5
        L4a:
            r5 = r0 & 3072(0xc00, float:4.305E-42)
            if (r5 != 0) goto L5d
            r5 = r38
            boolean r9 = r2.O(r5)
            if (r9 == 0) goto L59
            r9 = 2048(0x800, float:2.87E-42)
            goto L5b
        L59:
            r9 = 1024(0x400, float:1.435E-42)
        L5b:
            r3 = r3 | r9
            goto L5f
        L5d:
            r5 = r38
        L5f:
            r9 = r0 & 24576(0x6000, float:3.4438E-41)
            if (r9 != 0) goto L72
            r9 = r39
            boolean r10 = r2.O(r9)
            if (r10 == 0) goto L6e
            r10 = 16384(0x4000, float:2.2959E-41)
            goto L70
        L6e:
            r10 = 8192(0x2000, float:1.148E-41)
        L70:
            r3 = r3 | r10
            goto L74
        L72:
            r9 = r39
        L74:
            r10 = 196608(0x30000, float:2.75506E-40)
            r10 = r10 & r0
            if (r10 != 0) goto L88
            r10 = r40
            boolean r12 = r2.C(r10)
            if (r12 == 0) goto L84
            r12 = 131072(0x20000, float:1.83671E-40)
            goto L86
        L84:
            r12 = 65536(0x10000, float:9.1835E-41)
        L86:
            r3 = r3 | r12
            goto L8a
        L88:
            r10 = r40
        L8a:
            r12 = 1572864(0x180000, float:2.204052E-39)
            r12 = r12 & r0
            if (r12 != 0) goto L9e
            r12 = r41
            boolean r13 = r2.O(r12)
            if (r13 == 0) goto L9a
            r13 = 1048576(0x100000, float:1.469368E-39)
            goto L9c
        L9a:
            r13 = 524288(0x80000, float:7.34684E-40)
        L9c:
            r3 = r3 | r13
            goto La0
        L9e:
            r12 = r41
        La0:
            r13 = 12582912(0xc00000, float:1.7632415E-38)
            r13 = r13 & r0
            if (r13 != 0) goto Lb4
            r13 = r42
            boolean r14 = r2.O(r13)
            if (r14 == 0) goto Lb0
            r14 = 8388608(0x800000, float:1.1754944E-38)
            goto Lb2
        Lb0:
            r14 = 4194304(0x400000, float:5.877472E-39)
        Lb2:
            r3 = r3 | r14
            goto Lb6
        Lb4:
            r13 = r42
        Lb6:
            r14 = 100663296(0x6000000, float:2.4074124E-35)
            r14 = r14 & r0
            if (r14 != 0) goto Lcb
            r14 = r43
            boolean r16 = r2.d(r14)
            if (r16 == 0) goto Lc6
            r16 = 67108864(0x4000000, float:1.5046328E-36)
            goto Lc8
        Lc6:
            r16 = 33554432(0x2000000, float:9.403955E-38)
        Lc8:
            r3 = r3 | r16
            goto Lcd
        Lcb:
            r14 = r43
        Lcd:
            r16 = 805306368(0x30000000, float:4.656613E-10)
            r16 = r0 & r16
            if (r16 != 0) goto Le0
            boolean r16 = r2.O(r6)
            if (r16 == 0) goto Ldc
            r16 = 536870912(0x20000000, float:1.0842022E-19)
            goto Lde
        Ldc:
            r16 = 268435456(0x10000000, float:2.524355E-29)
        Lde:
            r3 = r3 | r16
        Le0:
            r16 = r8
            r8 = r46
            boolean r17 = r2.e(r8)
            if (r17 == 0) goto Lec
            r7 = r16
        Lec:
            r4 = 6
            r7 = r7 | r4
            r16 = 306783379(0x12492493, float:6.34695E-28)
            r3 = r3 & r16
            r4 = 306783378(0x12492492, float:6.3469493E-28)
            if (r3 != r4) goto L10d
            r3 = r7 & 19
            r4 = 18
            if (r3 != r4) goto L10d
            boolean r3 = r2.j()
            if (r3 != 0) goto L105
            goto L10d
        L105:
            r2.I()
            r11 = r45
            r3 = r2
            goto L2d2
        L10d:
            j7.a r3 = p199j7.a.SPECIFIC_RECTANGLE
            z0.E1 r4 = Rb.n.f17011f
            java.lang.Object r4 = r2.y(r4)
            bc.f r4 = (p036bc.f) r4
            a0.g r4 = r4.f35685j
            z0.E1 r7 = Rb.n.f17010e
            java.lang.Object r17 = r2.y(r7)
            r0 = r17
            bc.g r0 = (p036bc.g) r0
            g8.a r0 = r0.f35717u
            z1.X r18 = r0.d(r2)
            java.lang.Object r0 = r2.y(r7)
            bc.g r0 = (p036bc.g) r0
            g8.a r0 = r0.w
            z1.X r20 = r0.d(r2)
            java.lang.Object r0 = r2.y(r7)
            bc.g r0 = (p036bc.g) r0
            g8.a r0 = r0.f35696I
            z1.X r0 = r0.d(r2)
            r7 = 6
            long r16 = Rb.C1872a.f(r2)
            r7 = 0
            r19 = r0
            r0 = 1
            long r7 = Rb.C1872a.g(r7, r2, r0)
            r0 = -2005299658(0xffffffff88798e36, float:-7.509788E-34)
            r2.P(r0)
            java.lang.Object r0 = r2.A()
            r21 = r3
            z0.n$a$a r3 = p506z0.InterfaceC6988n.a.f86081a
            if (r0 != r3) goto L1ae
            Sb.V$a r22 = new Sb.V$a
            r0 = 40
            float r0 = (float) r0
            g8.a r23 = new g8.a
            r24 = 9
            long r24 = O1.q.k(r24)
            r26 = 10
            long r28 = O1.q.k(r26)
            r26 = 2131296321(0x7f090041, float:1.8210555E38)
            r27 = 20
            r23.<init>(r24, r26, r27, r28)
            g8.a r24 = new g8.a
            r25 = 25
            r27 = r25
            long r25 = O1.q.k(r27)
            long r29 = O1.q.k(r27)
            r27 = 2131296287(0x7f09001f, float:1.8210486E38)
            r28 = 20
            r24.<init>(r25, r27, r28, r29)
            r25 = r0
            r0 = 6
            float r0 = (float) r0
            r26 = r0
            r0 = 3
            float r0 = (float) r0
            r27 = r0
            r0 = 2
            float r5 = (float) r0
            r28 = r24
            r24 = r23
            r23 = r25
            r25 = r28
            r28 = r5
            r22.<init>(r23, r24, r25, r26, r27, r28)
            r0 = r22
            r2.t(r0)
        L1ae:
            Sb.V$a r0 = (Sb.V.a) r0
            r5 = 0
            r2.Y(r5)
            java.lang.String[] r22 = new java.lang.String[]{r36, r37, r38, r39}
            java.util.List r23 = p042bi.n.P(r22)
            r26 = 0
            r27 = 0
            java.lang.String r24 = ", "
            r25 = 0
            r28 = 62
            java.lang.String r5 = p042bi.v.j0(r23, r24, r25, r26, r27, r28)
            r22 = r0
            r0 = 1065353216(0x3f800000, float:1.0)
            O0.i r6 = S.C2062f1.e(r1, r0)
            float r0 = p221k8.W1.f62260e
            z0.E1 r1 = Rb.n.f17008c
            java.lang.Object r1 = r2.y(r1)
            bc.l r1 = (p036bc.l) r1
            float r1 = r1.f35817b
            O0.i r0 = S.O0.g(r6, r1, r0)
            r1 = -2005286314(0xffffffff8879c256, float:-7.5159153E-34)
            r2.P(r1)
            boolean r1 = r2.O(r5)
            java.lang.Object r6 = r2.A()
            if (r1 != 0) goto L1f4
            if (r6 != r3) goto L1fd
        L1f4:
            U5.M r6 = new U5.M
            r1 = 1
            r6.<init>(r5, r1)
            r2.t(r6)
        L1fd:
            oi.l r6 = (p308oi.l) r6
            r1 = 0
            r2.Y(r1)
            O0.i r0 = p447w1.v.b(r0, r1, r6)
            java.lang.String r5 = "concert_hub_spotlight_lockup"
            O0.i r0 = com.apple.android.music.utils.ExtensionsKt.b(r0, r5, r2)
            S.e$k r5 = S.C2057e.f18731a
            O0.e$b r6 = O0.c.a.f14348j
            S.a1 r5 = S.Y0.a(r5, r6, r2, r1)
            r24 = r7
            long r6 = r2.f86140T
            int r1 = java.lang.Long.hashCode(r6)
            z0.J0 r6 = r2.T()
            O0.i r0 = O0.h.c(r0, r2)
            o1.g$a r7 = p291o1.InterfaceC5563g.f66765I
            r7.getClass()
            o1.E$a r7 = p291o1.InterfaceC5563g.a.f66767b
            r2.G()
            boolean r8 = r2.f86139S
            if (r8 == 0) goto L237
            r2.H(r7)
            goto L23a
        L237:
            r2.r()
        L23a:
            o1.g$a$c r7 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r5, r7, r2)
            o1.g$a$e r5 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r6, r5, r2)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            o1.g$a$b r5 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r2, r1, r5)
            o1.g$a$a r1 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r2, r1)
            o1.g$a$d r1 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r0, r1, r2)
            r0 = -19234752(0xfffffffffeda8040, float:-1.4521881E38)
            r2.P(r0)
            java.lang.Object r0 = r2.A()
            if (r0 != r3) goto L275
            w0.N r26 = new w0.N
            long r27 = p221k8.W1.f62259d
            long r29 = V0.C2558y.f23311i
            r31 = r27
            r33 = r29
            r26.<init>(r27, r29, r31, r33)
            r0 = r26
            r2.t(r0)
        L275:
            w0.N r0 = (p446w0.N) r0
            r1 = 0
            r2.Y(r1)
            O0.i$a r1 = O0.i.a.f14365a
            r3 = 1065353216(0x3f800000, float:1.0)
            O0.i r1 = S.C2062f1.e(r1, r3)
            float r3 = p221k8.W1.f62256a
            r5 = 0
            r6 = 2
            O0.i r1 = S.C2062f1.h(r1, r3, r5, r6)
            float r3 = p221k8.W1.f62257b
            long r5 = p221k8.W1.f62258c
            O0.i r1 = K.E.a(r3, r5, r1, r4)
            r3 = r2
            k8.U1 r2 = new k8.U1
            r6 = r44
            r8 = r46
            r45 = r0
            r0 = r3
            r7 = r13
            r5 = r14
            r14 = r19
            r3 = r21
            r19 = r38
            r21 = r9
            r9 = r10
            r10 = r22
            r22 = r4
            r4 = r12
            r12 = r24
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r14, r15, r16, r18, r19, r20, r21)
            r21 = r3
            r3 = 1900177099(0x714266cb, float:9.626298E29)
            r12 = 1
            H0.h r8 = H0.i.c(r3, r12, r2, r0)
            r6 = 0
            r7 = 0
            r10 = 196992(0x30180, float:2.76045E-40)
            r11 = 24
            r5 = r45
            r9 = r0
            r3 = r1
            r4 = r22
            p446w0.T.a(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r3 = r9
            r3.Y(r12)
            r11 = r21
        L2d2:
            z0.S0 r14 = r3.a0()
            if (r14 == 0) goto L2f7
            k8.T1 r0 = new k8.T1
            r1 = r35
            r2 = r36
            r3 = r37
            r4 = r38
            r5 = r39
            r6 = r40
            r7 = r41
            r8 = r42
            r9 = r43
            r10 = r44
            r12 = r46
            r13 = r48
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            r14.f85921d = r0
        L2f7:
            return
    }
}
