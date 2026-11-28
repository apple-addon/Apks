package p378s7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class y {
    public static final void a(O0.i r31, java.lang.String r32, java.lang.String r33, float r34, p506z0.InterfaceC6988n r35, int r36) {
            r1 = r31
            r2 = r32
            r3 = r33
            r4 = r34
            r5 = r36
            r0 = -1453462116(0xffffffffa95ded9c, float:-4.927795E-14)
            r6 = r35
            z0.q r14 = r6.i(r0)
            r0 = r5 & 6
            r6 = 4
            if (r0 != 0) goto L23
            boolean r0 = r14.O(r1)
            if (r0 == 0) goto L20
            r0 = r6
            goto L21
        L20:
            r0 = 2
        L21:
            r0 = r0 | r5
            goto L24
        L23:
            r0 = r5
        L24:
            r7 = r5 & 48
            if (r7 != 0) goto L34
            boolean r7 = r14.O(r2)
            if (r7 == 0) goto L31
            r7 = 32
            goto L33
        L31:
            r7 = 16
        L33:
            r0 = r0 | r7
        L34:
            r7 = r5 & 384(0x180, float:5.38E-43)
            if (r7 != 0) goto L44
            boolean r7 = r14.O(r3)
            if (r7 == 0) goto L41
            r7 = 256(0x100, float:3.59E-43)
            goto L43
        L41:
            r7 = 128(0x80, float:1.8E-43)
        L43:
            r0 = r0 | r7
        L44:
            r7 = r5 & 3072(0xc00, float:4.305E-42)
            if (r7 != 0) goto L54
            boolean r7 = r14.d(r4)
            if (r7 == 0) goto L51
            r7 = 2048(0x800, float:2.87E-42)
            goto L53
        L51:
            r7 = 1024(0x400, float:1.435E-42)
        L53:
            r0 = r0 | r7
        L54:
            r0 = r0 & 1171(0x493, float:1.641E-42)
            r7 = 1170(0x492, float:1.64E-42)
            if (r0 != r7) goto L66
            boolean r0 = r14.j()
            if (r0 != 0) goto L61
            goto L66
        L61:
            r14.I()
            goto L217
        L66:
            r0 = 633634655(0x25c47f5f, float:3.408689E-16)
            r14.P(r0)
            java.lang.Object r0 = r14.A()
            z0.n$a$a r7 = p506z0.InterfaceC6988n.a.f86081a
            if (r0 != r7) goto L85
            java.lang.Class<s7.x> r0 = p378s7.x.class
            java.lang.reflect.Method r0 = r0.getEnclosingMethod()
            if (r0 == 0) goto L81
            java.lang.String r0 = r0.getName()
            goto L82
        L81:
            r0 = 0
        L82:
            r14.t(r0)
        L85:
            java.lang.String r0 = (java.lang.String) r0
            r0 = 0
            r14.Y(r0)
            if (r2 != 0) goto L1b9
            r11 = -1832033461(0xffffffff92cd634b, float:-1.2961796E-27)
            r14.P(r11)
            r11 = 633639321(0x25c49199, float:3.409924E-16)
            r14.P(r11)
            java.lang.Object r11 = r14.A()
            if (r11 != r7) goto Lac
            if (r3 != 0) goto La4
            java.lang.String r7 = ""
            goto La5
        La4:
            r7 = r3
        La5:
            java.lang.String r11 = com.apple.android.music.utils.C4153i.f(r7)
            r14.t(r11)
        Lac:
            java.lang.String r11 = (java.lang.String) r11
            r14.Y(r0)
            r7 = 30
            float r7 = (float) r7
            O0.i r7 = S.C2062f1.n(r1, r7)
            z0.E1 r12 = Rb.n.f17009d
            java.lang.Object r13 = r14.y(r12)
            bc.a r13 = (p036bc.a) r13
            r15 = r11
            long r10 = r13.f35627N
            V0.y r13 = new V0.y
            r13.<init>(r10)
            java.lang.Object r10 = r14.y(r12)
            bc.a r10 = (p036bc.a) r10
            long r10 = r10.f35628O
            r16 = 32
            V0.y r8 = new V0.y
            r8.<init>(r10)
            V0.y[] r8 = new V0.C2558y[]{r13, r8}
            java.util.List r18 = p042bi.o.t(r8)
            r8 = 0
            int r10 = java.lang.Float.floatToRawIntBits(r8)
            long r10 = (long) r10
            int r13 = java.lang.Float.floatToRawIntBits(r8)
            r17 = r8
            long r8 = (long) r13
            long r10 = r10 << r16
            r19 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r8 = r8 & r19
            long r8 = r8 | r10
            int r10 = java.lang.Float.floatToRawIntBits(r17)
            long r10 = (long) r10
            r13 = 2139095040(0x7f800000, float:Infinity)
            int r13 = java.lang.Float.floatToRawIntBits(r13)
            long r0 = (long) r13
            long r10 = r10 << r16
            long r0 = r0 & r19
            long r22 = r10 | r0
            V0.S r17 = new V0.S
            r19 = 0
            r24 = 0
            r20 = r8
            r17.<init>(r18, r19, r20, r22, r24)
            r0 = r17
            a0.g r1 = p003a0.h.f28635a
            O0.i r0 = K.C1565w.a(r7, r0, r1, r6)
            O0.e r1 = O0.c.a.f14339a
            r6 = 0
            m1.a0 r1 = S.C2076l.d(r1, r6)
            long r6 = r14.f86140T
            int r6 = java.lang.Long.hashCode(r6)
            z0.J0 r7 = r14.T()
            O0.i r0 = O0.h.c(r0, r14)
            o1.g$a r8 = p291o1.InterfaceC5563g.f66765I
            r8.getClass()
            o1.E$a r8 = p291o1.InterfaceC5563g.a.f66767b
            r14.G()
            boolean r9 = r14.f86139S
            if (r9 == 0) goto L142
            r14.H(r8)
            goto L145
        L142:
            r14.r()
        L145:
            o1.g$a$c r8 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r1, r8, r14)
            o1.g$a$e r1 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r7, r1, r14)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r6)
            o1.g$a$b r6 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r14, r1, r6)
            o1.g$a$a r1 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r14, r1)
            o1.g$a$d r1 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r0, r1, r14)
            S.q r0 = S.C2086q.f18836a
            O0.i$a r1 = O0.i.a.f14365a
            r6 = 3
            r7 = 0
            O0.i r1 = S.C2062f1.w(r1, r7, r6)
            O0.e r6 = O0.c.a.f14343e
            O0.i r7 = r0.a(r1, r6)
            z0.E1 r0 = Rb.n.f17010e
            java.lang.Object r0 = r14.y(r0)
            bc.g r0 = (p036bc.g) r0
            g8.a r0 = r0.f35716t
            z1.X r26 = r0.d(r14)
            java.lang.Object r0 = r14.y(r12)
            bc.a r0 = (p036bc.a) r0
            long r8 = r0.f35667z
            r25 = 0
            r28 = 6
            r10 = 0
            r12 = 0
            r13 = 0
            r27 = r14
            r14 = 0
            r6 = r15
            r15 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r29 = 0
            r30 = 131064(0x1fff8, float:1.8366E-40)
            r0 = 1
            p446w0.S5.b(r6, r7, r8, r10, r12, r13, r14, r15, r17, r18, r19, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30)
            r14 = r27
            r14.Y(r0)
            r6 = 0
            r14.Y(r6)
            r1 = r31
            goto L217
        L1b9:
            r0 = 1
            r1 = -1831182170(0xffffffff92da60a6, float:-1.378156E-27)
            r14.P(r1)
            r1 = r31
            O0.i r6 = S.C2062f1.n(r1, r4)
            a0.g r8 = p003a0.h.f28635a
            float r0 = (float) r0
            long r9 = V0.C2558y.f23307e
            O0.i r0 = K.E.a(r0, r9, r6, r8)
            O0.i r0 = Kf.f.f(r0, r8)
            i6.g$a r6 = new i6.g$a
            z0.E1 r8 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29972b
            java.lang.Object r8 = r14.y(r8)
            android.content.Context r8 = (android.content.Context) r8
            r6.<init>(r8)
            r6.f59616c = r2
            i6.g r6 = r6.a()
            r8 = 633677496(0x25c526b8, float:3.420029E-16)
            r14.P(r8)
            java.lang.Object r8 = r14.A()
            if (r8 != r7) goto L1fb
            Pb.c r8 = new Pb.c
            r7 = 5
            r8.<init>(r7)
            r14.t(r8)
        L1fb:
            r10 = r8
            oi.l r10 = (p308oi.l) r10
            r7 = 0
            r14.Y(r7)
            r13 = 0
            r15 = 100663344(0x6000030, float:2.4074262E-35)
            r8 = 0
            r9 = 0
            r11 = 0
            r12 = 0
            r16 = 0
            r17 = 65272(0xfef8, float:9.1466E-41)
            r7 = r0
            Y5.r.a(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            r6 = 0
            r14.Y(r6)
        L217:
            z0.S0 r6 = r14.a0()
            if (r6 == 0) goto L224
            s7.w r0 = new s7.w
            r0.<init>(r1, r2, r3, r4, r5)
            r6.f85921d = r0
        L224:
            return
    }
}
