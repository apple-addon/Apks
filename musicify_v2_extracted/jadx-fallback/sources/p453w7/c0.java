package p453w7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class c0 {
    public static final void a(O0.i r52, p277n7.a.C0776a r53, java.lang.String r54, boolean r55, p308oi.l r56, p308oi.a r57, p506z0.InterfaceC6988n r58, int r59) {
            r0 = r52
            r8 = r53
            r9 = r54
            r4 = r56
            r7 = 9
            r10 = 3
            java.lang.String r1 = "modifier"
            kotlin.jvm.internal.l.g(r0, r1)
            java.lang.String r1 = "playlistTitle"
            kotlin.jvm.internal.l.g(r9, r1)
            java.lang.String r1 = "onSaveCoverBitmap"
            kotlin.jvm.internal.l.g(r4, r1)
            r1 = -1659993161(0xffffffff9d0e83b7, float:-1.8861638E-21)
            r2 = r58
            z0.q r15 = r2.i(r1)
            boolean r1 = r15.O(r0)
            if (r1 == 0) goto L2b
            r1 = 4
            goto L2c
        L2b:
            r1 = 2
        L2c:
            r1 = r59 | r1
            boolean r2 = r15.C(r8)
            if (r2 == 0) goto L37
            r2 = 32
            goto L39
        L37:
            r2 = 16
        L39:
            r1 = r1 | r2
            boolean r2 = r15.O(r9)
            if (r2 == 0) goto L43
            r2 = 256(0x100, float:3.59E-43)
            goto L45
        L43:
            r2 = 128(0x80, float:1.8E-43)
        L45:
            r1 = r1 | r2
            r2 = r55
            boolean r3 = r15.c(r2)
            r5 = 2048(0x800, float:2.87E-42)
            if (r3 == 0) goto L52
            r3 = r5
            goto L54
        L52:
            r3 = 1024(0x400, float:1.435E-42)
        L54:
            r1 = r1 | r3
            boolean r3 = r15.C(r4)
            r6 = 16384(0x4000, float:2.2959E-41)
            if (r3 == 0) goto L5f
            r3 = r6
            goto L61
        L5f:
            r3 = 8192(0x2000, float:1.148E-41)
        L61:
            r1 = r1 | r3
            r3 = 196608(0x30000, float:2.75506E-40)
            r12 = r1 | r3
            r1 = 74899(0x12493, float:1.04956E-40)
            r1 = r1 & r12
            r3 = 74898(0x12492, float:1.04954E-40)
            if (r1 != r3) goto L7d
            boolean r1 = r15.j()
            if (r1 != 0) goto L76
            goto L7d
        L76:
            r15.I()
            r6 = r57
            goto L3c7
        L7d:
            z0.n$a$a r13 = p506z0.InterfaceC6988n.a.f86081a
            r1 = 683163034(0x28b83d9a, float:2.0454819E-14)
            r15.P(r1)
            java.lang.Object r1 = r15.A()
            if (r1 != r13) goto L93
            cb.F r1 = new cb.F
            r1.<init>(r10)
            r15.t(r1)
        L93:
            oi.a r1 = (p308oi.a) r1
            r14 = 0
            r15.Y(r14)
            Y0.e r3 = V0.N.a(r15)
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r2)
            r11 = 683168033(0x28b85121, float:2.0463288E-14)
            r15.P(r11)
            r11 = r12 & 7168(0x1c00, float:1.0045E-41)
            r16 = r12
            r12 = 1
            if (r11 != r5) goto Lb0
            r5 = r12
            goto Lb1
        Lb0:
            r5 = r14
        Lb1:
            boolean r11 = r15.C(r3)
            r5 = r5 | r11
            r11 = 57344(0xe000, float:8.0356E-41)
            r11 = r16 & r11
            if (r11 != r6) goto Lbf
            r6 = r12
            goto Lc0
        Lbf:
            r6 = r14
        Lc0:
            r5 = r5 | r6
            java.lang.Object r6 = r15.A()
            if (r5 != 0) goto Lc9
            if (r6 != r13) goto Lcb
        Lc9:
            r5 = r1
            goto Lce
        Lcb:
            r34 = r1
            goto Lda
        Lce:
            w7.b0 r1 = new w7.b0
            r6 = 0
            r1.<init>(r2, r3, r4, r5, r6)
            r34 = r5
            r15.t(r1)
            r6 = r1
        Lda:
            oi.p r6 = (p308oi.p) r6
            r15.Y(r14)
            p506z0.V.g(r10, r6, r15)
            r1 = 683184954(0x28b8933a, float:2.0491953E-14)
            r15.P(r1)
            java.lang.Object r1 = r15.A()
            if (r1 != r13) goto Lf6
            K.D r1 = new K.D
            r1.<init>(r7)
            r15.t(r1)
        Lf6:
            oi.l r1 = (p308oi.l) r1
            r15.Y(r14)
            O0.i r1 = p447w1.v.b(r0, r12, r1)
            r2 = 683186413(0x28b898ed, float:2.0494425E-14)
            r15.P(r2)
            boolean r2 = r8.f65773j
            V0.a0$a r4 = V0.a0.f23213a
            if (r2 == 0) goto L121
            z0.E1 r2 = Rb.n.f17009d
            java.lang.Object r2 = r15.y(r2)
            bc.a r2 = (p036bc.a) r2
            long r5 = r2.l
            r2 = 1017370378(0x3ca3d70a, float:0.02)
            long r5 = V0.C2558y.b(r5, r2)
            O0.i r2 = K.C1565w.b(r0, r5, r4)
            goto L122
        L121:
            r2 = r0
        L122:
            r15.Y(r14)
            O0.i r1 = r1.d1(r2)
            r2 = 683195808(0x28b8bda0, float:2.051034E-14)
            r15.P(r2)
            boolean r2 = r15.C(r3)
            java.lang.Object r5 = r15.A()
            if (r2 != 0) goto L13b
            if (r5 != r13) goto L143
        L13b:
            K.F r5 = new K.F
            r5.<init>(r3, r7)
            r15.t(r5)
        L143:
            oi.l r5 = (p308oi.l) r5
            r15.Y(r14)
            O0.i r1 = S0.l.c(r1, r5)
            O0.e r10 = O0.c.a.f14339a
            m1.a0 r2 = S.C2076l.d(r10, r14)
            long r5 = r15.f86140T
            int r3 = java.lang.Long.hashCode(r5)
            z0.J0 r5 = r15.T()
            O0.i r1 = O0.h.c(r1, r15)
            o1.g$a r6 = p291o1.InterfaceC5563g.f66765I
            r6.getClass()
            o1.E$a r6 = p291o1.InterfaceC5563g.a.f66767b
            r15.G()
            boolean r7 = r15.f86139S
            if (r7 == 0) goto L172
            r15.H(r6)
            goto L175
        L172:
            r15.r()
        L175:
            o1.g$a$c r6 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r2, r6, r15)
            o1.g$a$e r2 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r5, r2, r15)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r3)
            o1.g$a$b r3 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r15, r2, r3)
            o1.g$a$a r2 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r15, r2)
            o1.g$a$d r2 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r1, r2, r15)
            S.q r7 = S.C2086q.f18836a
            O0.e r11 = O0.c.a.f14343e
            android.graphics.drawable.Drawable r1 = r8.f65769f
            r2 = 8
            android.graphics.drawable.Drawable r3 = r8.f65770g
            if (r1 == 0) goto L234
            r4 = 1160016423(0x45247227, float:2631.1345)
            r15.P(r4)
            if (r3 == 0) goto L1fd
            r4 = 1160058707(0x45251753, float:2641.4578)
            r15.P(r4)
            int r4 = r3.getIntrinsicWidth()
            int r3 = r3.getIntrinsicHeight()
            r5 = 4
            android.graphics.Bitmap r1 = p292o2.b.b(r1, r4, r3, r5)
            V0.g r3 = new V0.g
            r3.<init>(r1)
            Z0.a r1 = new Z0.a
            r1.<init>(r3)
            r4 = 0
            r5 = 0
            r3 = r2
            r2 = 0
            r6 = r3
            r3 = 0
            r17 = r6
            r6 = 62
            O0.i r1 = S0.r.a(r0, r1, r2, r3, r4, r5, r6)
            O0.i r0 = r7.a(r1, r11)
            r30 = r15
            r15 = 0
            r17 = 48
            android.graphics.drawable.Drawable r11 = r8.f65770g
            r1 = r12
            r12 = 0
            r2 = r14
            r14 = 0
            r18 = 4088(0xff8, float:5.729E-42)
            r20 = r13
            r13 = r0
            r0 = r2
            r2 = r1
            r1 = r20
            r20 = r16
            r16 = r30
            Y5.r.b(r11, r12, r13, r14, r15, r16, r17, r18)
            r15 = r16
            r15.Y(r0)
            r13 = r0
            r12 = r1
            r14 = r2
            r5 = r15
            r0 = r52
            r15 = r7
            goto L226
        L1fd:
            r2 = r12
            r1 = r13
            r0 = r14
            r20 = r16
            r3 = 1160616738(0x452d9b22, float:2777.6958)
            r15.P(r3)
            int r3 = r20 << 6
            r3 = r3 & 896(0x380, float:1.256E-42)
            r6 = r3 | 48
            r3 = 0
            r4 = 0
            r5 = r0
            android.graphics.drawable.Drawable r0 = r8.f65769f
            r11 = r1
            r1 = 0
            r12 = r7
            r7 = 4088(0xff8, float:5.729E-42)
            r14 = r2
            r13 = r5
            r5 = r15
            r2 = r52
            r15 = r12
            r12 = r11
            Y5.r.b(r0, r1, r2, r3, r4, r5, r6, r7)
            r0 = r2
            r5.Y(r13)
        L226:
            r5.Y(r13)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            r1 = r12
            r2 = r13
            r3 = r14
            r4 = r15
            r6 = 8
            r15 = r5
            goto L2a8
        L234:
            r5 = r14
            r14 = r12
            r12 = r13
            r13 = r5
            r5 = r15
            r20 = r16
            r15 = r7
            java.lang.Integer r1 = r8.f65768e
            if (r1 == 0) goto L28a
            r2 = 1160876394(0x4531916a, float:2841.0884)
            r5.P(r2)
            if (r3 != 0) goto L24e
            r1 = r12
            r2 = r13
            r3 = r14
            r4 = r15
            r15 = r5
            goto L284
        L24e:
            int r1 = r1.intValue()
            long r1 = F3.m.c(r1)
            O0.i r1 = K.C1565w.b(r0, r1, r4)
            O0.i r1 = r15.a(r1, r11)
            int r2 = r3.getIntrinsicWidth()
            int r4 = r3.getIntrinsicHeight()
            r6 = 4
            android.graphics.Bitmap r2 = p292o2.b.b(r3, r2, r4, r6)
            V0.g r11 = new V0.g
            r11.<init>(r2)
            r2 = r12
            java.lang.String r12 = ""
            r3 = r14
            r14 = 0
            r16 = 48
            r17 = 248(0xf8, float:3.48E-43)
            r4 = r13
            r13 = r1
            r1 = r2
            r2 = r4
            r4 = r15
            r15 = r5
            K.A0.c(r11, r12, r13, r14, r15, r16, r17)
            kotlin.Unit r5 = kotlin.Unit.f62964a
        L284:
            r15.Y(r2)
            r6 = 8
            goto L2a8
        L28a:
            r1 = r12
            r2 = r13
            r3 = r14
            r4 = r15
            r15 = r5
            r5 = 1161427202(0x4539f902, float:2975.563)
            r15.P(r5)
            p1.a r5 = r8.f65771h
            if (r5 != 0) goto L29c
            r6 = 8
            goto L2a5
        L29c:
            int r6 = p312p1.AbstractC5643a.f67873j
            r6 = 8
            r5.a(r15, r6)
            kotlin.Unit r5 = kotlin.Unit.f62964a
        L2a5:
            r15.Y(r2)
        L2a8:
            z0.E1 r5 = p312p1.C5675o0.f67966h
            java.lang.Object r5 = r15.y(r5)
            O1.c r5 = (O1.c) r5
            r7 = -1625092063(0xffffffff9f231021, float:-3.4529934E-20)
            r15.P(r7)
            int r7 = r9.length()
            r11 = 30
            if (r7 > r11) goto L2ed
            r7 = 376267115(0x166d616b, float:1.9175447E-25)
            r15.P(r7)
            kotlin.Pair r7 = new kotlin.Pair
            r11 = 2131165294(0x7f07006e, float:1.7944801E38)
            float r11 = E1.M.f(r15, r11)
            long r11 = r5.B(r11)
            O1.p r13 = new O1.p
            r13.<init>(r11)
            r11 = 2131165291(0x7f07006b, float:1.7944795E38)
            float r11 = E1.M.f(r15, r11)
            long r11 = r5.B(r11)
            O1.p r5 = new O1.p
            r5.<init>(r11)
            r7.<init>(r13, r5)
            r15.Y(r2)
            goto L31b
        L2ed:
            r7 = 376496267(0x1670e08b, float:1.9457899E-25)
            r15.P(r7)
            kotlin.Pair r7 = new kotlin.Pair
            r11 = 2131165295(0x7f07006f, float:1.7944803E38)
            float r11 = E1.M.f(r15, r11)
            long r11 = r5.B(r11)
            O1.p r13 = new O1.p
            r13.<init>(r11)
            r11 = 2131165293(0x7f07006d, float:1.79448E38)
            float r11 = E1.M.f(r15, r11)
            long r11 = r5.B(r11)
            O1.p r5 = new O1.p
            r5.<init>(r11)
            r7.<init>(r13, r5)
            r15.Y(r2)
        L31b:
            r15.Y(r2)
            java.lang.Object r5 = r7.component1()
            O1.p r5 = (O1.p) r5
            long r11 = r5.f14410a
            java.lang.Object r5 = r7.component2()
            O1.p r5 = (O1.p) r5
            long r13 = r5.f14410a
            z0.E1 r5 = Rb.n.f17010e
            java.lang.Object r5 = r15.y(r5)
            bc.g r5 = (p036bc.g) r5
            g8.a r5 = r5.f35704g
            z1.X r35 = r5.d(r15)
            r49 = 0
            r50 = 0
            r36 = 0
            r40 = 0
            r41 = 0
            r42 = 0
            r44 = 0
            r45 = 0
            r48 = 0
            r51 = 16646141(0xfdfffd, float:2.3326212E-38)
            r38 = r11
            r46 = r13
            z1.X r29 = p507z1.X.a(r35, r36, r38, r40, r41, r42, r44, r45, r46, r48, r49, r50, r51)
            java.lang.Integer r5 = r8.f65767d
            if (r5 == 0) goto L362
            int r14 = r5.intValue()
            goto L363
        L362:
            r14 = r2
        L363:
            long r11 = F3.m.c(r14)
            O0.i$a r5 = O0.i.a.f14365a
            r7 = -1625064103(0xffffffff9f237d59, float:-3.4620278E-20)
            r15.P(r7)
            java.lang.Object r7 = r15.A()
            if (r7 != r1) goto L37e
            Sb.O4 r7 = new Sb.O4
            r1 = 5
            r7.<init>(r1)
            r15.t(r7)
        L37e:
            oi.l r7 = (p308oi.l) r7
            r15.Y(r2)
            O0.i r1 = p447w1.v.a(r5, r7)
            O0.i r1 = r4.a(r1, r10)
            r2 = 0
            r4 = 3
            O0.i r1 = S.C2062f1.w(r1, r2, r4)
            r2 = 12
            float r2 = (float) r2
            float r4 = (float) r6
            O0.i r10 = S.O0.g(r1, r2, r4)
            int r1 = r20 >> 6
            r31 = r1 & 14
            r27 = 0
            r28 = 0
            r13 = 0
            r30 = r15
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r24 = 0
            r25 = 0
            r26 = 8
            r32 = 24576(0x6000, float:3.4438E-41)
            r33 = 114680(0x1bff8, float:1.60701E-40)
            p446w0.S5.b(r9, r10, r11, r13, r15, r16, r17, r18, r20, r21, r22, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33)
            r15 = r30
            r15.Y(r3)
            r6 = r34
        L3c7:
            z0.S0 r9 = r15.a0()
            if (r9 == 0) goto L3df
            w7.a0 r0 = new w7.a0
            r1 = r52
            r3 = r54
            r4 = r55
            r5 = r56
            r7 = r59
            r2 = r8
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r9.f85921d = r0
        L3df:
            return
    }

    public static final java.lang.String b(android.graphics.Bitmap r4, android.content.Context r5, java.lang.String r6) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r5, r0)
            if (r6 != 0) goto L2d
            java.io.File r6 = new java.io.File
            java.io.File r5 = r5.getCacheDir()
            long r0 = java.lang.System.currentTimeMillis()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "plCover-"
            r2.<init>(r3)
            r2.append(r0)
            java.lang.String r0 = ".png"
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r6.<init>(r5, r0)
            goto L37
        L2d:
            java.io.File r0 = new java.io.File
            java.io.File r5 = r5.getCacheDir()
            r0.<init>(r5, r6)
            r6 = r0
        L37:
            android.graphics.Bitmap$CompressFormat r5 = android.graphics.Bitmap.CompressFormat.PNG
            java.io.FileOutputStream r0 = new java.io.FileOutputStream
            r0.<init>(r6)
            r1 = 100
            r4.compress(r5, r1, r0)     // Catch: java.lang.Throwable -> L5c
            r0.flush()     // Catch: java.lang.Throwable -> L5c
            kotlin.Unit r4 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L5c
            r0.close()
            boolean r4 = r6.exists()
            if (r4 == 0) goto L5a
            android.net.Uri r4 = android.net.Uri.fromFile(r6)
            java.lang.String r4 = r4.toString()
            return r4
        L5a:
            r4 = 0
            return r4
        L5c:
            r4 = move-exception
            throw r4     // Catch: java.lang.Throwable -> L5e
        L5e:
            r5 = move-exception
            Bd.c.g(r0, r4)
            throw r5
    }
}
