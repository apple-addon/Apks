package p456wa;

/* JADX INFO: renamed from: wa.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6680h {
    public static final void a(O0.i r23, java.lang.String r24, java.lang.String r25, java.lang.String r26, java.lang.String r27, p308oi.p r28, p506z0.InterfaceC6988n r29, int r30) {
            r2 = r24
            r3 = r25
            r4 = r26
            r6 = r28
            java.lang.String r0 = "onClicked"
            kotlin.jvm.internal.l.g(r6, r0)
            r0 = 2037514023(0x7971ff27, float:7.8532415E34)
            r1 = r29
            z0.q r0 = r1.i(r0)
            r1 = r30 | 6
            boolean r5 = r0.O(r2)
            r7 = 32
            if (r5 == 0) goto L22
            r5 = r7
            goto L24
        L22:
            r5 = 16
        L24:
            r1 = r1 | r5
            boolean r5 = r0.O(r3)
            if (r5 == 0) goto L2e
            r5 = 256(0x100, float:3.59E-43)
            goto L30
        L2e:
            r5 = 128(0x80, float:1.8E-43)
        L30:
            r1 = r1 | r5
            boolean r5 = r0.O(r4)
            r8 = 2048(0x800, float:2.87E-42)
            if (r5 == 0) goto L3b
            r5 = r8
            goto L3d
        L3b:
            r5 = 1024(0x400, float:1.435E-42)
        L3d:
            r1 = r1 | r5
            r5 = r27
            boolean r9 = r0.O(r5)
            if (r9 == 0) goto L49
            r9 = 16384(0x4000, float:2.2959E-41)
            goto L4b
        L49:
            r9 = 8192(0x2000, float:1.148E-41)
        L4b:
            r1 = r1 | r9
            boolean r9 = r0.C(r6)
            r10 = 131072(0x20000, float:1.83671E-40)
            if (r9 == 0) goto L56
            r9 = r10
            goto L58
        L56:
            r9 = 65536(0x10000, float:9.1835E-41)
        L58:
            r1 = r1 | r9
            r9 = 74899(0x12493, float:1.04956E-40)
            r9 = r9 & r1
            r11 = 74898(0x12492, float:1.04954E-40)
            if (r9 != r11) goto L71
            boolean r9 = r0.j()
            if (r9 != 0) goto L69
            goto L71
        L69:
            r0.I()
            r1 = r23
            r7 = r0
            goto L167
        L71:
            O0.i$a r9 = O0.i.a.f14365a
            float r11 = p456wa.C6682i.f82081a
            float r12 = p456wa.C6682i.f82083c
            z0.E1 r13 = Rb.n.f17008c
            java.lang.Object r14 = r0.y(r13)
            bc.l r14 = (p036bc.l) r14
            float r14 = r14.f35817b
            java.lang.Object r15 = r0.y(r13)
            bc.l r15 = (p036bc.l) r15
            float r15 = r15.f35817b
            O0.i r16 = S.O0.i(r9, r14, r11, r15, r12)
            r11 = -1632101217(0xffffffff9eb81c9f, float:-1.9493595E-20)
            r0.P(r11)
            r11 = 458752(0x70000, float:6.42848E-40)
            r11 = r11 & r1
            r14 = 0
            if (r11 != r10) goto L9b
            r10 = 1
            goto L9c
        L9b:
            r10 = r14
        L9c:
            r11 = r1 & 7168(0x1c00, float:1.0045E-41)
            if (r11 != r8) goto La2
            r8 = 1
            goto La3
        La2:
            r8 = r14
        La3:
            r8 = r8 | r10
            r10 = r1 & 112(0x70, float:1.57E-43)
            if (r10 != r7) goto Laa
            r7 = 1
            goto Lab
        Laa:
            r7 = r14
        Lab:
            r7 = r7 | r8
            java.lang.Object r8 = r0.A()
            if (r7 != 0) goto Lb6
            z0.n$a$a r7 = p506z0.InterfaceC6988n.a.f86081a
            if (r8 != r7) goto Lbf
        Lb6:
            oa.q r8 = new oa.q
            r7 = 1
            r8.<init>(r6, r4, r2, r7)
            r0.t(r8)
        Lbf:
            r20 = r8
            oi.a r20 = (p308oi.a) r20
            r0.Y(r14)
            r18 = 0
            r19 = 0
            r17 = 0
            r21 = 15
            O0.i r7 = K.U.c(r16, r17, r18, r19, r20, r21)
            O0.e r8 = O0.c.a.f14339a
            m1.a0 r8 = S.C2076l.d(r8, r14)
            long r10 = r0.f86140T
            int r10 = java.lang.Long.hashCode(r10)
            z0.J0 r11 = r0.T()
            O0.i r7 = O0.h.c(r7, r0)
            o1.g$a r15 = p291o1.InterfaceC5563g.f66765I
            r15.getClass()
            o1.E$a r15 = p291o1.InterfaceC5563g.a.f66767b
            r0.G()
            boolean r12 = r0.f86139S
            if (r12 == 0) goto Lf8
            r0.H(r15)
            goto Lfb
        Lf8:
            r0.r()
        Lfb:
            o1.g$a$c r12 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r8, r12, r0)
            o1.g$a$e r8 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r11, r8, r0)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r10)
            o1.g$a$b r10 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r0, r8, r10)
            o1.g$a$a r8 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r0, r8)
            o1.g$a$d r8 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r7, r8, r0)
            j7.a r7 = p199j7.a.SPECIFIC_RECTANGLE
            java.lang.String r7 = r7.a()
            java.lang.Object r8 = r0.y(r13)
            bc.l r8 = (p036bc.l) r8
            float r10 = r8.f35824i
            z0.E1 r8 = Rb.n.f17011f
            java.lang.Object r8 = r0.y(r8)
            bc.f r8 = (p036bc.f) r8
            a0.g r11 = r8.f35684i
            int r1 = r1 >> 9
            r20 = r1 & 112(0x70, float:1.57E-43)
            r17 = 0
            r18 = 0
            r13 = r7
            r7 = 0
            r1 = r9
            r9 = 0
            r12 = 0
            r8 = r14
            r14 = 0
            r15 = 0
            r16 = 0
            r21 = 0
            r22 = 4005(0xfa5, float:5.612E-42)
            r19 = r8
            r8 = r5
            r5 = r19
            r19 = r0
            r0 = 1
            Sb.G1.a(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
            r7 = r19
            wa.g r8 = new wa.g
            r8.<init>(r2, r3, r6, r4)
            r9 = -124176065(0xfffffffff899393f, float:-2.4861953E34)
            H0.h r8 = H0.i.c(r9, r0, r8, r7)
            r9 = 54
            p036bc.e.b(r0, r8, r7, r9, r5)
            r7.Y(r0)
        L167:
            z0.S0 r8 = r7.a0()
            if (r8 == 0) goto L178
            wa.e r0 = new wa.e
            r5 = r27
            r7 = r30
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r8.f85921d = r0
        L178:
            return
    }
}
