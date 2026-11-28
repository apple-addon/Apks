package Sb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class T3 {
    public static final void a(O0.i r28, java.lang.String r29, boolean r30, boolean r31, p268mh.C5525w r32, p506z0.InterfaceC6988n r33, int r34, int r35) {
            r1 = r28
            r2 = r29
            r0 = r34
            java.lang.String r3 = "title"
            kotlin.jvm.internal.l.g(r2, r3)
            r3 = 177276463(0xa91062f, float:1.3965318E-32)
            r4 = r33
            z0.q r8 = r4.i(r3)
            boolean r3 = r8.O(r1)
            if (r3 == 0) goto L1c
            r3 = 4
            goto L1d
        L1c:
            r3 = 2
        L1d:
            r3 = r3 | r0
            boolean r4 = r8.O(r2)
            if (r4 == 0) goto L27
            r4 = 32
            goto L29
        L27:
            r4 = 16
        L29:
            r3 = r3 | r4
            r4 = r35 & 8
            if (r4 == 0) goto L33
            r3 = r3 | 3072(0xc00, float:4.305E-42)
        L30:
            r5 = r31
            goto L45
        L33:
            r5 = r0 & 3072(0xc00, float:4.305E-42)
            if (r5 != 0) goto L30
            r5 = r31
            boolean r6 = r8.c(r5)
            if (r6 == 0) goto L42
            r6 = 2048(0x800, float:2.87E-42)
            goto L44
        L42:
            r6 = 1024(0x400, float:1.435E-42)
        L44:
            r3 = r3 | r6
        L45:
            r6 = r35 & 16
            if (r6 == 0) goto L4e
            r3 = r3 | 24576(0x6000, float:3.4438E-41)
            r7 = r32
            goto L5c
        L4e:
            r7 = r32
            boolean r9 = r8.O(r7)
            if (r9 == 0) goto L59
            r9 = 16384(0x4000, float:2.2959E-41)
            goto L5b
        L59:
            r9 = 8192(0x2000, float:1.148E-41)
        L5b:
            r3 = r3 | r9
        L5c:
            r9 = r3 & 9363(0x2493, float:1.312E-41)
            r10 = 9362(0x2492, float:1.3119E-41)
            if (r9 != r10) goto L70
            boolean r9 = r8.j()
            if (r9 != 0) goto L69
            goto L70
        L69:
            r8.I()
            r4 = r5
            r5 = r7
            goto L1cb
        L70:
            r9 = 0
            if (r4 == 0) goto L76
            r27 = r9
            goto L78
        L76:
            r27 = r5
        L78:
            if (r6 == 0) goto L7c
            r4 = 0
            goto L7d
        L7c:
            r4 = r7
        L7d:
            S.e$l r5 = S.C2057e.f18733c
            O0.e$a r6 = O0.c.a.f14350m
            S.z r5 = S.C2099x.a(r5, r6, r8, r9)
            long r6 = r8.f86140T
            int r6 = java.lang.Long.hashCode(r6)
            z0.J0 r7 = r8.T()
            O0.i r10 = O0.h.c(r1, r8)
            o1.g$a r11 = p291o1.InterfaceC5563g.f66765I
            r11.getClass()
            o1.E$a r11 = p291o1.InterfaceC5563g.a.f66767b
            r8.G()
            boolean r12 = r8.f86139S
            if (r12 == 0) goto La5
            r8.H(r11)
            goto La8
        La5:
            r8.r()
        La8:
            o1.g$a$c r12 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r5, r12, r8)
            o1.g$a$e r5 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r7, r5, r8)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            o1.g$a$b r7 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r8, r6, r7)
            o1.g$a$a r6 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r8, r6)
            o1.g$a$d r13 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r10, r13, r8)
            r10 = 440027497(0x1a3a4969, float:3.85232E-23)
            r8.P(r10)
            O0.i$a r14 = O0.i.a.f14365a
            r10 = 1034273980(0x3da5c4bc, float:0.08094165)
            r8.P(r10)
            r10 = 2131166722(0x7f070602, float:1.7947697E38)
            float r16 = E1.M.f(r8, r10)
            r8.Y(r9)
            r10 = -1091912866(0xffffffffbeeabb5e, float:-0.45846075)
            r8.P(r10)
            r10 = 2131166721(0x7f070601, float:1.7947695E38)
            float r18 = E1.M.f(r8, r10)
            r8.Y(r9)
            r15 = 0
            r17 = 0
            r19 = 5
            O0.i r10 = S.O0.j(r14, r15, r16, r17, r18, r19)
            r15 = 1065353216(0x3f800000, float:1.0)
            O0.i r10 = S.C2062f1.e(r10, r15)
            boolean r15 = Rb.I.a(r8)
            if (r15 != 0) goto L103
            goto L109
        L103:
            float r15 = p446w0.k6.f79333a
            O0.i r10 = S.C2062f1.f(r10, r15)
        L109:
            r8.Y(r9)
            S.e$h r15 = S.C2057e.f18737g
            O0.e$b r9 = O0.c.a.f14349k
            r0 = 54
            S.a1 r0 = S.Y0.a(r15, r9, r8, r0)
            long r1 = r8.f86140T
            int r1 = java.lang.Long.hashCode(r1)
            z0.J0 r2 = r8.T()
            O0.i r9 = O0.h.c(r10, r8)
            r8.G()
            boolean r10 = r8.f86139S
            if (r10 == 0) goto L12f
            r8.H(r11)
            goto L132
        L12f:
            r8.r()
        L132:
            p506z0.H1.c(r0, r12, r8)
            p506z0.H1.c(r2, r5, r8)
            J3.C1366x.f(r1, r8, r7, r8, r6)
            p506z0.H1.c(r9, r13, r8)
            java.lang.String r0 = "new_header"
            O0.i r0 = com.apple.android.music.utils.ExtensionsKt.b(r14, r0, r8)
            z0.E1 r1 = Rb.n.f17010e
            java.lang.Object r1 = r8.y(r1)
            bc.g r1 = (p036bc.g) r1
            g8.a r1 = r1.f35699b
            z1.X r22 = r1.d(r8)
            z0.E1 r1 = Rb.n.f17009d
            java.lang.Object r2 = r8.y(r1)
            bc.a r2 = (p036bc.a) r2
            long r5 = r2.f35667z
            int r2 = r3 >> 3
            r24 = r2 & 14
            r20 = 0
            r21 = 0
            r2 = r4
            r4 = r5
            r6 = 0
            r23 = r8
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r25 = 0
            r26 = 131064(0x1fff8, float:1.8366E-40)
            r3 = r0
            r0 = r2
            r2 = r29
            p446w0.S5.b(r2, r3, r4, r6, r8, r9, r10, r11, r13, r14, r15, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
            r8 = r23
            r2 = 520506285(0x1f064bad, float:2.84382E-20)
            r8.P(r2)
            if (r27 == 0) goto L19c
            z0.E1 r2 = Rb.n.f17007b
            z0.P0 r2 = r2.b(r0)
            H0.h r3 = Sb.C2209i0.f20201a
            r4 = 56
            p506z0.F.a(r2, r3, r8, r4)
        L19c:
            r2 = 0
            r8.Y(r2)
            r2 = 1
            r8.Y(r2)
            r3 = 440056281(0x1a3ab9d9, float:3.8614025E-23)
            r8.P(r3)
            if (r30 == 0) goto L1c1
            r3 = 2131165680(0x7f0701f0, float:1.7945584E38)
            float r5 = E1.M.f(r8, r3)
            java.lang.Object r1 = r8.y(r1)
            bc.a r1 = (p036bc.a) r1
            long r6 = r1.f35622I
            r10 = 1
            r4 = 0
            r9 = 0
            p446w0.C1.a(r4, r5, r6, r8, r9, r10)
        L1c1:
            r1 = 0
            r8.Y(r1)
            r8.Y(r2)
            r5 = r0
            r4 = r27
        L1cb:
            z0.S0 r8 = r8.a0()
            if (r8 == 0) goto L1e2
            Sb.S3 r0 = new Sb.S3
            r1 = r28
            r2 = r29
            r3 = r30
            r6 = r34
            r7 = r35
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r8.f85921d = r0
        L1e2:
            return
    }
}
