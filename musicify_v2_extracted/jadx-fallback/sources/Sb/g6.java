package Sb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class g6 {
    public static final void a(O0.i r19, Sb.C2332z5 r20, java.lang.String r21, java.lang.String r22, p308oi.a r23, p506z0.InterfaceC6988n r24, int r25) {
            r1 = r19
            r2 = r20
            r4 = r22
            r0 = r23
            r3 = 1368591164(0x51930b3c, float:7.8943584E10)
            r5 = r24
            z0.q r12 = r5.i(r3)
            boolean r3 = r12.O(r1)
            r9 = 2
            if (r3 == 0) goto L1a
            r3 = 4
            goto L1b
        L1a:
            r3 = r9
        L1b:
            r3 = r25 | r3
            boolean r5 = r12.O(r2)
            if (r5 == 0) goto L26
            r5 = 256(0x100, float:3.59E-43)
            goto L28
        L26:
            r5 = 128(0x80, float:1.8E-43)
        L28:
            r3 = r3 | r5
            r14 = r21
            boolean r5 = r12.O(r14)
            if (r5 == 0) goto L34
            r5 = 2048(0x800, float:2.87E-42)
            goto L36
        L34:
            r5 = 1024(0x400, float:1.435E-42)
        L36:
            r3 = r3 | r5
            boolean r5 = r12.O(r4)
            if (r5 == 0) goto L40
            r5 = 16384(0x4000, float:2.2959E-41)
            goto L42
        L40:
            r5 = 8192(0x2000, float:1.148E-41)
        L42:
            r3 = r3 | r5
            boolean r5 = r12.C(r0)
            if (r5 == 0) goto L4c
            r5 = 131072(0x20000, float:1.83671E-40)
            goto L4e
        L4c:
            r5 = 65536(0x10000, float:9.1835E-41)
        L4e:
            r10 = r3 | r5
            r3 = 74899(0x12493, float:1.04956E-40)
            r3 = r3 & r10
            r5 = 74898(0x12492, float:1.04954E-40)
            if (r3 != r5) goto L65
            boolean r3 = r12.j()
            if (r3 != 0) goto L60
            goto L65
        L60:
            r12.I()
            goto L15c
        L65:
            r12.z0()
            r3 = r25 & 1
            if (r3 == 0) goto L76
            boolean r3 = r12.g0()
            if (r3 == 0) goto L73
            goto L76
        L73:
            r12.I()
        L76:
            r12.Z()
            Sb.X5 r13 = new Sb.X5
            bc.s r3 = r2.f20611a
            z0.E1 r5 = Rb.n.f17010e
            java.lang.Object r6 = r12.y(r5)
            bc.g r6 = (p036bc.g) r6
            g8.a r6 = r6.f35715s
            z1.X r17 = r6.d(r12)
            r18 = 2147483647(0x7fffffff, float:NaN)
            long r6 = r3.f35858a
            r15 = r6
            r13.<init>(r14, r15, r17, r18)
            r3 = -69966354(0xfffffffffbd465ee, float:-2.2056686E36)
            r12.P(r3)
            if (r4 != 0) goto L9e
            r3 = 0
            goto Lb6
        L9e:
            Sb.X5 r3 = new Sb.X5
            bc.s r6 = r2.f20612b
            java.lang.Object r5 = r12.y(r5)
            bc.g r5 = (p036bc.g) r5
            g8.a r5 = r5.w
            z1.X r7 = r5.d(r12)
            r8 = 2147483647(0x7fffffff, float:NaN)
            long r5 = r6.f35858a
            r3.<init>(r4, r5, r7, r8)
        Lb6:
            r4 = 0
            r12.Y(r4)
            bc.s r5 = r2.f20614d
            r6 = 1065353216(0x3f800000, float:1.0)
            O0.i r7 = S.C2062f1.e(r1, r6)
            float r8 = p493y7.G.f84907a
            r11 = 0
            O0.i r7 = S.C2062f1.h(r7, r8, r11, r9)
            int r8 = r10 >> 3
            r8 = r8 & 112(0x70, float:1.57E-43)
            int r10 = r10 >> 9
            r10 = r10 & 896(0x380, float:1.256E-42)
            r8 = r8 | r10
            O0.i r7 = p493y7.E.e(r7, r2, r0, r12, r8)
            z0.E1 r8 = Rb.n.f17008c
            java.lang.Object r8 = r12.y(r8)
            bc.l r8 = (p036bc.l) r8
            float r8 = r8.f35817b
            O0.i r7 = S.O0.h(r7, r8, r11, r9)
            O0.e r8 = O0.c.a.f14339a
            m1.a0 r4 = S.C2076l.d(r8, r4)
            long r8 = r12.f86140T
            int r8 = java.lang.Long.hashCode(r8)
            z0.J0 r9 = r12.T()
            O0.i r7 = O0.h.c(r7, r12)
            o1.g$a r10 = p291o1.InterfaceC5563g.f66765I
            r10.getClass()
            o1.E$a r10 = p291o1.InterfaceC5563g.a.f66767b
            r12.G()
            boolean r14 = r12.f86139S
            if (r14 == 0) goto L10a
            r12.H(r10)
            goto L10d
        L10a:
            r12.r()
        L10d:
            o1.g$a$c r10 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r4, r10, r12)
            o1.g$a$e r4 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r9, r4, r12)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r8)
            o1.g$a$b r8 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r12, r4, r8)
            o1.g$a$a r4 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r12, r4)
            o1.g$a$d r4 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r7, r4, r12)
            S.q r4 = S.C2086q.f18836a
            O0.i$a r7 = O0.i.a.f14365a
            O0.i r6 = S.C2062f1.e(r7, r6)
            O0.e r7 = O0.c.a.f14342d
            O0.i r4 = r4.a(r6, r7)
            boolean r6 = com.apple.android.music.utils.ExtensionsKt.n(r12)
            float r7 = p493y7.G.f84911e
            if (r6 == 0) goto L143
            float r6 = p493y7.G.f84912f
            float r7 = r7 + r6
        L143:
            r15 = 1
            O0.i r4 = S.O0.h(r4, r11, r7, r15)
            r6 = 0
            r11 = 1
            r7 = r6
            r6 = 0
            long r8 = r5.f35858a
            r5 = r7
            r7 = r8
            r9 = r13
            r13 = 1573248(0x180180, float:2.20459E-39)
            r14 = 2
            r10 = r3
            Sb.W5.b(r4, r5, r6, r7, r9, r10, r11, r12, r13, r14)
            r12.Y(r15)
        L15c:
            z0.S0 r7 = r12.a0()
            if (r7 == 0) goto L171
            Ba.v r0 = new Ba.v
            r3 = r21
            r4 = r22
            r5 = r23
            r6 = r25
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7.f85921d = r0
        L171:
            return
    }
}
