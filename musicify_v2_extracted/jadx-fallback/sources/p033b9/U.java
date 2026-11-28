package p033b9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class U {
    public static final void a(java.lang.String r30, p140g8.a r31, O0.i.a r32, float r33, p506z0.InterfaceC6988n r34, int r35, int r36) {
            r2 = r31
            r0 = -789619376(0xffffffffd0ef5d50, float:-3.212696E10)
            r1 = r34
            z0.q r0 = r1.i(r0)
            r1 = r30
            boolean r3 = r0.O(r1)
            if (r3 == 0) goto L15
            r3 = 4
            goto L16
        L15:
            r3 = 2
        L16:
            r3 = r35 | r3
            boolean r4 = r0.C(r2)
            if (r4 == 0) goto L21
            r4 = 32
            goto L23
        L21:
            r4 = 16
        L23:
            r3 = r3 | r4
            r3 = r3 | 384(0x180, float:5.38E-43)
            r4 = r36 & 8
            if (r4 != 0) goto L35
            r4 = r33
            boolean r5 = r0.d(r4)
            if (r5 == 0) goto L37
            r5 = 2048(0x800, float:2.87E-42)
            goto L39
        L35:
            r4 = r33
        L37:
            r5 = 1024(0x400, float:1.435E-42)
        L39:
            r3 = r3 | r5
            r5 = r3 & 1171(0x493, float:1.641E-42)
            r6 = 1170(0x492, float:1.64E-42)
            if (r5 != r6) goto L50
            boolean r5 = r0.j()
            if (r5 != 0) goto L47
            goto L50
        L47:
            r0.I()
            r3 = r32
            r24 = r0
            goto Ld9
        L50:
            r0.z0()
            r5 = r35 & 1
            if (r5 == 0) goto L6c
            boolean r5 = r0.g0()
            if (r5 == 0) goto L5e
            goto L6c
        L5e:
            r0.I()
            r5 = r36 & 8
            if (r5 == 0) goto L67
            r3 = r3 & (-7169(0xffffffffffffe3ff, float:NaN))
        L67:
            r10 = r3
            r6 = r4
            r3 = r32
            goto L7e
        L6c:
            O0.i$a r5 = O0.i.a.f14365a
            r6 = r36 & 8
            if (r6 == 0) goto L7b
            r4 = 2131166474(0x7f07050a, float:1.7947194E38)
            float r4 = E1.M.f(r0, r4)
            r3 = r3 & (-7169(0xffffffffffffe3ff, float:NaN))
        L7b:
            r10 = r3
            r6 = r4
            r3 = r5
        L7e:
            r0.Z()
            r4 = 1065353216(0x3f800000, float:1.0)
            O0.i r4 = S.C2062f1.e(r3, r4)
            r5 = 2131166147(0x7f0703c3, float:1.7946531E38)
            float r7 = E1.M.f(r0, r5)
            float r5 = E1.M.f(r0, r5)
            r9 = 8
            r8 = 0
            r29 = r7
            r7 = r5
            r5 = r29
            O0.i r4 = S.O0.j(r4, r5, r6, r7, r8, r9)
            r28 = r6
            z1.X r23 = r2.d(r0)
            z0.E1 r5 = Rb.n.f17009d
            java.lang.Object r5 = r0.y(r5)
            bc.a r5 = (p036bc.a) r5
            long r5 = r5.f35667z
            K1.h r15 = new K1.h
            r7 = 3
            r15.<init>(r7)
            r25 = r10 & 14
            r21 = 0
            r22 = 0
            r7 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r14 = 0
            r16 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r26 = 0
            r27 = 130040(0x1fbf8, float:1.82225E-40)
            r24 = r0
            r0 = r3
            r3 = r1
            p446w0.S5.b(r3, r4, r5, r7, r9, r10, r11, r12, r14, r15, r16, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27)
            r3 = r0
            r4 = r28
        Ld9:
            z0.S0 r7 = r24.a0()
            if (r7 == 0) goto Lec
            b9.T r0 = new b9.T
            r1 = r30
            r5 = r35
            r6 = r36
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7.f85921d = r0
        Lec:
            return
    }
}
