package Sb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class D0 {
    public static final void a(p308oi.a r26, java.lang.String r27, java.lang.String r28, java.lang.Integer r29, O0.i r30, V0.f0 r31, S.T0 r32, V0.C2558y r33, O1.h r34, p003a0.g r35, Sb.U4 r36, p506z0.InterfaceC6988n r37, int r38, int r39) {
            r4 = r26
            r11 = r30
            r13 = r39
            java.lang.String r0 = "onCloseToolTip"
            kotlin.jvm.internal.l.g(r4, r0)
            r0 = 808289466(0x302d84ba, float:6.312565E-10)
            r1 = r37
            z0.q r7 = r1.i(r0)
            boolean r0 = r7.C(r4)
            if (r0 == 0) goto L1c
            r0 = 4
            goto L1d
        L1c:
            r0 = 2
        L1d:
            r0 = r38 | r0
            r3 = r27
            boolean r5 = r7.O(r3)
            if (r5 == 0) goto L2a
            r5 = 32
            goto L2c
        L2a:
            r5 = 16
        L2c:
            r0 = r0 | r5
            r6 = r28
            boolean r5 = r7.O(r6)
            if (r5 == 0) goto L38
            r5 = 256(0x100, float:3.59E-43)
            goto L3a
        L38:
            r5 = 128(0x80, float:1.8E-43)
        L3a:
            r0 = r0 | r5
            r5 = r29
            boolean r8 = r7.O(r5)
            if (r8 == 0) goto L46
            r8 = 2048(0x800, float:2.87E-42)
            goto L48
        L46:
            r8 = 1024(0x400, float:1.435E-42)
        L48:
            r0 = r0 | r8
            boolean r8 = r7.O(r11)
            if (r8 == 0) goto L52
            r8 = 16384(0x4000, float:2.2959E-41)
            goto L54
        L52:
            r8 = 8192(0x2000, float:1.148E-41)
        L54:
            r0 = r0 | r8
            r8 = r13 & 32
            if (r8 != 0) goto L64
            r8 = r31
            boolean r9 = r7.O(r8)
            if (r9 == 0) goto L66
            r9 = 131072(0x20000, float:1.83671E-40)
            goto L68
        L64:
            r8 = r31
        L66:
            r9 = 65536(0x10000, float:9.1835E-41)
        L68:
            r0 = r0 | r9
            r9 = r13 & 64
            if (r9 == 0) goto L73
            r10 = 1572864(0x180000, float:2.204052E-39)
            r0 = r0 | r10
            r10 = r32
            goto L81
        L73:
            r10 = r32
            boolean r12 = r7.O(r10)
            if (r12 == 0) goto L7e
            r12 = 1048576(0x100000, float:1.469368E-39)
            goto L80
        L7e:
            r12 = 524288(0x80000, float:7.34684E-40)
        L80:
            r0 = r0 | r12
        L81:
            r12 = r13 & 128(0x80, float:1.8E-43)
            if (r12 != 0) goto L90
            r12 = r33
            boolean r14 = r7.O(r12)
            if (r14 == 0) goto L92
            r14 = 8388608(0x800000, float:1.1754944E-38)
            goto L94
        L90:
            r12 = r33
        L92:
            r14 = 4194304(0x400000, float:5.877472E-39)
        L94:
            r0 = r0 | r14
            r14 = r13 & 256(0x100, float:3.59E-43)
            if (r14 == 0) goto L9f
            r15 = 100663296(0x6000000, float:2.4074124E-35)
            r0 = r0 | r15
            r15 = r34
            goto Lae
        L9f:
            r15 = r34
            boolean r16 = r7.O(r15)
            if (r16 == 0) goto Laa
            r16 = 67108864(0x4000000, float:1.5046328E-36)
            goto Lac
        Laa:
            r16 = 33554432(0x2000000, float:9.403955E-38)
        Lac:
            r0 = r0 | r16
        Lae:
            r1 = r13 & 512(0x200, float:7.17E-43)
            if (r1 == 0) goto Lb9
            r16 = 805306368(0x30000000, float:4.656613E-10)
            r0 = r0 | r16
            r2 = r35
            goto Lc8
        Lb9:
            r2 = r35
            boolean r17 = r7.O(r2)
            if (r17 == 0) goto Lc4
            r17 = 536870912(0x20000000, float:1.0842022E-19)
            goto Lc6
        Lc4:
            r17 = 268435456(0x10000000, float:2.524355E-29)
        Lc6:
            r0 = r0 | r17
        Lc8:
            r17 = r0
            r0 = r13 & 1024(0x400, float:1.435E-42)
            if (r0 == 0) goto Ld5
            r18 = 6
            r19 = r0
            r0 = r36
            goto Le4
        Ld5:
            r19 = r0
            r0 = r36
            boolean r18 = r7.O(r0)
            if (r18 == 0) goto Le2
            r18 = 4
            goto Le4
        Le2:
            r18 = 2
        Le4:
            r20 = 306783379(0x12492493, float:6.34695E-28)
            r0 = r17 & r20
            r20 = r1
            r1 = 306783378(0x12492492, float:6.3469493E-28)
            if (r0 != r1) goto L109
            r0 = r18 & 3
            r1 = 2
            if (r0 != r1) goto L109
            boolean r0 = r7.j()
            if (r0 != 0) goto Lfc
            goto L109
        Lfc:
            r7.I()
            r11 = r36
            r0 = r7
            r6 = r8
            r7 = r10
            r8 = r12
            r9 = r15
            r10 = r2
            goto L25a
        L109:
            r7.z0()
            r0 = r38 & 1
            r1 = 0
            r16 = -29360129(0xfffffffffe3fffff, float:-6.380294E37)
            r18 = -458753(0xfffffffffff8ffff, float:NaN)
            r21 = 0
            if (r0 == 0) goto L13b
            boolean r0 = r7.g0()
            if (r0 == 0) goto L120
            goto L13b
        L120:
            r7.I()
            r0 = r13 & 32
            if (r0 == 0) goto L12a
            r0 = r17 & r18
            goto L12c
        L12a:
            r0 = r17
        L12c:
            r9 = r13 & 128(0x80, float:1.8E-43)
            if (r9 == 0) goto L132
            r0 = r0 & r16
        L132:
            r1 = r36
            r14 = r0
            r9 = r2
            r2 = r10
            r10 = r12
            r12 = r8
            r8 = r15
            goto L18a
        L13b:
            r0 = r13 & 32
            if (r0 == 0) goto L151
            z0.E1 r0 = Rb.n.f17011f
            java.lang.Object r0 = r7.y(r0)
            bc.f r0 = (p036bc.f) r0
            a0.g r0 = r0.f35683h
            r8 = r17 & r18
            r24 = r8
            r8 = r0
            r0 = r24
            goto L153
        L151:
            r0 = r17
        L153:
            if (r9 == 0) goto L15b
            float r9 = (float) r1
            S.T0 r10 = new S.T0
            r10.<init>(r9, r9, r9, r9)
        L15b:
            r9 = r13 & 128(0x80, float:1.8E-43)
            if (r9 == 0) goto L171
            z0.E1 r9 = Rb.n.f17009d
            java.lang.Object r9 = r7.y(r9)
            bc.a r9 = (p036bc.a) r9
            long r1 = r9.f35614A
            V0.y r9 = new V0.y
            r9.<init>(r1)
            r0 = r0 & r16
            goto L172
        L171:
            r9 = r12
        L172:
            if (r14 == 0) goto L176
            r15 = r21
        L176:
            if (r20 == 0) goto L17b
            r1 = r21
            goto L17d
        L17b:
            r1 = r35
        L17d:
            r14 = r0
            r12 = r8
            r2 = r10
            r8 = r15
            r10 = r9
            r9 = r1
            if (r19 == 0) goto L188
            r1 = r21
            goto L18a
        L188:
            r1 = r36
        L18a:
            r7.Z()
            r0 = 2131166710(0x7f0705f6, float:1.7947673E38)
            float r0 = E1.M.f(r7, r0)
            if (r1 == 0) goto L198
            r3 = 1
            goto L199
        L198:
            r3 = 0
        L199:
            if (r3 == 0) goto L1a0
            O0.i r16 = com.apple.android.music.utils.ExtensionsKt.d(r11, r0, r12)
            goto L1a2
        L1a0:
            r16 = r11
        L1a2:
            r15 = 2051209193(0x7a42f7e9, float:2.5308345E35)
            r7.P(r15)
            if (r3 == 0) goto L1b6
            long r19 = V0.C2558y.f23310h
            r24 = r19
            r20 = r0
            r19 = r1
            r0 = r24
        L1b4:
            r15 = 0
            goto L1c5
        L1b6:
            z0.E1 r15 = Rb.n.f17009d
            java.lang.Object r15 = r7.y(r15)
            bc.a r15 = (p036bc.a) r15
            r20 = r0
            r19 = r1
            long r0 = r15.f35638Y
            goto L1b4
        L1c5:
            r7.Y(r15)
            z0.E1 r15 = Rb.n.f17009d
            java.lang.Object r22 = r7.y(r15)
            r31 = r0
            r0 = r22
            bc.a r0 = (p036bc.a) r0
            long r0 = r0.f35638Y
            r22 = 0
            r23 = 12
            r33 = r0
            r35 = r7
            r36 = r22
            r37 = r23
            w0.N r22 = p446w0.O.a(r31, r33, r35, r36, r37)
            r0 = r35
            r1 = 2051224442(0x7a43337a, float:2.5338549E35)
            r0.P(r1)
            if (r3 == 0) goto L209
            r1 = 2131165282(0x7f070062, float:1.7944777E38)
            float r1 = E1.M.f(r0, r1)
            java.lang.Object r7 = r0.y(r15)
            bc.a r7 = (p036bc.a) r7
            r31 = r2
            r32 = r3
            long r2 = r7.f35633T
            K.M r21 = Bd.c.b(r2, r1)
        L207:
            r15 = 0
            goto L20e
        L209:
            r31 = r2
            r32 = r3
            goto L207
        L20e:
            r0.Y(r15)
            if (r32 == 0) goto L215
            float r1 = (float) r15
            goto L217
        L215:
            r1 = r20
        L217:
            r2 = 62
            w0.P r15 = p446w0.O.b(r1, r2)
            r7 = r0
            Sb.C0 r0 = new Sb.C0
            r2 = r31
            r3 = r32
            r11 = r7
            r1 = r19
            r7 = r27
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r17 = r9
            r20 = r10
            r1 = r0
            r10 = r2
            r0 = r8
            r2 = 1706295560(0x65b40108, float:1.0625562E23)
            r3 = 1
            H0.h r6 = H0.i.c(r2, r3, r1, r11)
            int r1 = r14 >> 12
            r1 = r1 & 112(0x70, float:1.57E-43)
            r2 = 196608(0x30000, float:2.75506E-40)
            r8 = r1 | r2
            r9 = 0
            r7 = r11
            r2 = r12
            r4 = r15
            r1 = r16
            r5 = r21
            r3 = r22
            p446w0.T.a(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r9 = r0
            r6 = r2
            r0 = r7
            r7 = r10
            r10 = r17
            r11 = r19
            r8 = r20
        L25a:
            z0.S0 r14 = r0.a0()
            if (r14 == 0) goto L273
            Sb.q0 r0 = new Sb.q0
            r1 = r26
            r2 = r27
            r3 = r28
            r4 = r29
            r5 = r30
            r12 = r38
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            r14.f85921d = r0
        L273:
            return
    }

    public static final void b(p308oi.a r16, O0.i r17, long r18, long r20, p506z0.InterfaceC6988n r22, int r23) {
            r2 = r17
            r0 = -743916119(0xffffffffd3a8bda9, float:-1.449473E12)
            r1 = r22
            z0.q r7 = r1.i(r0)
            r12 = r16
            boolean r0 = r7.C(r12)
            if (r0 == 0) goto L15
            r0 = 4
            goto L16
        L15:
            r0 = 2
        L16:
            r0 = r23 | r0
            boolean r1 = r7.O(r2)
            if (r1 == 0) goto L21
            r1 = 32
            goto L23
        L21:
            r1 = 16
        L23:
            r0 = r0 | r1
            r0 = r0 | 1152(0x480, float:1.614E-42)
            r0 = r0 & 1171(0x493, float:1.641E-42)
            r1 = 1170(0x492, float:1.64E-42)
            if (r0 != r1) goto L3c
            boolean r0 = r7.j()
            if (r0 != 0) goto L33
            goto L3c
        L33:
            r7.I()
            r5 = r20
        L38:
            r3 = r18
            goto L12d
        L3c:
            r7.z0()
            r0 = r23 & 1
            if (r0 == 0) goto L52
            boolean r0 = r7.g0()
            if (r0 == 0) goto L4a
            goto L52
        L4a:
            r7.I()
            r0 = r18
            r14 = r20
            goto L66
        L52:
            z0.E1 r0 = Rb.n.f17009d
            java.lang.Object r1 = r7.y(r0)
            bc.a r1 = (p036bc.a) r1
            long r3 = r1.f35666y
            java.lang.Object r0 = r7.y(r0)
            bc.a r0 = (p036bc.a) r0
            long r0 = r0.f35614A
            r14 = r0
            r0 = r3
        L66:
            r7.Z()
            float r3 = Sb.V4.f19900h
            O0.i r8 = S.C2062f1.n(r2, r3)
            w1.l r11 = new w1.l
            r3 = 0
            r11.<init>(r3)
            r9 = 0
            r10 = 0
            r13 = 11
            O0.i r4 = K.U.c(r8, r9, r10, r11, r12, r13)
            O0.e r5 = O0.c.a.f14343e
            m1.a0 r6 = S.C2076l.d(r5, r3)
            long r8 = r7.f86140T
            int r8 = java.lang.Long.hashCode(r8)
            z0.J0 r9 = r7.T()
            O0.i r4 = O0.h.c(r4, r7)
            o1.g$a r10 = p291o1.InterfaceC5563g.f66765I
            r10.getClass()
            o1.E$a r10 = p291o1.InterfaceC5563g.a.f66767b
            r7.G()
            boolean r11 = r7.f86139S
            if (r11 == 0) goto La3
            r7.H(r10)
            goto La6
        La3:
            r7.r()
        La6:
            o1.g$a$c r11 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r6, r11, r7)
            o1.g$a$e r6 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r9, r6, r7)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            o1.g$a$b r9 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r7, r8, r9)
            o1.g$a$a r8 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r7, r8)
            o1.g$a$d r12 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r4, r12, r7)
            O0.i$a r4 = O0.i.a.f14365a
            float r13 = Sb.V4.f19898f
            O0.i r13 = S.C2062f1.n(r4, r13)
            a0.g r3 = p003a0.h.f28635a
            O0.i r3 = K.C1565w.b(r13, r0, r3)
            r13 = 0
            m1.a0 r5 = S.C2076l.d(r5, r13)
            r18 = r0
            long r0 = r7.f86140T
            int r0 = java.lang.Long.hashCode(r0)
            z0.J0 r1 = r7.T()
            O0.i r3 = O0.h.c(r3, r7)
            r7.G()
            boolean r13 = r7.f86139S
            if (r13 == 0) goto Lf1
            r7.H(r10)
            goto Lf4
        Lf1:
            r7.r()
        Lf4:
            p506z0.H1.c(r5, r11, r7)
            p506z0.H1.c(r1, r6, r7)
            J3.C1366x.f(r0, r7, r9, r7, r8)
            p506z0.H1.c(r3, r12, r7)
            r0 = 2131232855(0x7f080857, float:1.8081831E38)
            r1 = 54
            b1.d r3 = p411u1.f.b(r0, r7, r1)
            float r0 = Sb.V4.f19899g
            O0.i r5 = S.C2062f1.n(r4, r0)
            r0 = 2132017713(0x7f140231, float:1.9673712E38)
            java.lang.String r4 = O1.q.s(r7, r0)
            V0.r r6 = new V0.r
            r0 = 5
            r6.<init>(r14, r0)
            r8 = 384(0x180, float:5.38E-43)
            r9 = 56
            K.A0.b(r3, r4, r5, r6, r7, r8, r9)
            r0 = 1
            r7.Y(r0)
            r7.Y(r0)
            r5 = r14
            goto L38
        L12d:
            z0.S0 r8 = r7.a0()
            if (r8 == 0) goto L13e
            Sb.r0 r0 = new Sb.r0
            r1 = r16
            r7 = r23
            r0.<init>(r1, r2, r3, r5, r7)
            r8.f85921d = r0
        L13e:
            return
    }
}
