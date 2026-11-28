package p453w7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class o0 {
    public static final void a(p337q7.j r52, java.util.List r53, int r54, boolean r55, p506z0.InterfaceC6988n r56, int r57) {
            r1 = r52
            r7 = r53
            r8 = r55
            r9 = r57
            java.lang.String r0 = "playlistAudioPreviewState"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "dataList"
            kotlin.jvm.internal.l.g(r7, r0)
            r0 = -633747951(0xffffffffda39c611, float:-1.3072662E16)
            r2 = r56
            z0.q r5 = r2.i(r0)
            int r0 = r5.b()
            boolean r2 = r5.C(r1)
            if (r2 == 0) goto L27
            r2 = 4
            goto L28
        L27:
            r2 = 2
        L28:
            r2 = r2 | r9
            boolean r3 = r5.C(r7)
            if (r3 == 0) goto L32
            r3 = 32
            goto L34
        L32:
            r3 = 16
        L34:
            r2 = r2 | r3
            r2 = r2 | 384(0x180, float:5.38E-43)
            boolean r3 = r5.c(r8)
            if (r3 == 0) goto L40
            r3 = 2048(0x800, float:2.87E-42)
            goto L42
        L40:
            r3 = 1024(0x400, float:1.435E-42)
        L42:
            r14 = r2 | r3
            r2 = r14 & 1171(0x493, float:1.641E-42)
            r3 = 1170(0x492, float:1.64E-42)
            if (r2 != r3) goto L58
            boolean r2 = r5.j()
            if (r2 != 0) goto L51
            goto L58
        L51:
            r5.I()
            r3 = r54
            goto L506
        L58:
            z0.E1 r2 = Rb.n.f17014i
            java.lang.Object r2 = r5.y(r2)
            N8.q r2 = (N8.q) r2
            N8.d r15 = r2.getMetricImpressionLogger()
            androidx.lifecycle.g0 r2 = p393t3.a.a(r5)
            if (r2 == 0) goto L51b
            boolean r3 = r2 instanceof androidx.lifecycle.InterfaceC2919q
            if (r3 == 0) goto L76
            r3 = r2
            androidx.lifecycle.q r3 = (androidx.lifecycle.InterfaceC2919q) r3
            s3.a r3 = r3.getDefaultViewModelCreationExtras()
            goto L78
        L76:
            s3.a$a r3 = p374s3.a.C0822a.f75177b
        L78:
            kotlin.jvm.internal.H r4 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel> r6 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.class
            vi.d r4 = r4.b(r6)
            androidx.lifecycle.b0 r2 = p393t3.b.a(r4, r2, r3, r5)
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r2 = (com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel) r2
            z0.E1 r3 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29972b
            java.lang.Object r3 = r5.y(r3)
            android.content.Context r3 = (android.content.Context) r3
            O0.i$a r4 = O0.i.a.f14365a
            r6 = 1065353216(0x3f800000, float:1.0)
            O0.i r13 = S.C2062f1.e(r4, r6)
            r11 = 0
            r38 = 6
            r10 = 3
            O0.i r16 = S.C2062f1.w(r13, r11, r10)
            float r20 = com.apple.android.music.ui.modal.L.f50721j
            r18 = 0
            r19 = 0
            r17 = 0
            r21 = 7
            O0.i r13 = S.O0.j(r16, r17, r18, r19, r20, r21)
            r39 = 1
            S.e$l r12 = S.C2057e.f18733c
            r16 = r14
            O0.e$a r14 = O0.c.a.f14350m
            r54 = r3
            r3 = 0
            S.z r10 = S.C2099x.a(r12, r14, r5, r3)
            r17 = r12
            long r11 = r5.f86140T
            int r11 = java.lang.Long.hashCode(r11)
            z0.J0 r12 = r5.T()
            O0.i r13 = O0.h.c(r13, r5)
            o1.g$a r18 = p291o1.InterfaceC5563g.f66765I
            r18.getClass()
            o1.E$a r3 = p291o1.InterfaceC5563g.a.f66767b
            r5.G()
            boolean r6 = r5.f86139S
            if (r6 == 0) goto Ldd
            r5.H(r3)
            goto Le0
        Ldd:
            r5.r()
        Le0:
            o1.g$a$c r6 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r10, r6, r5)
            o1.g$a$e r10 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r12, r10, r5)
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
            o1.g$a$b r12 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r5, r11, r12)
            o1.g$a$a r11 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r5, r11)
            r21 = r2
            o1.g$a$d r2 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r13, r2, r5)
            r13 = 769135164(0x2dd8123c, float:2.4564455E-11)
            r5.P(r13)
            boolean r13 = r7.isEmpty()
            if (r13 == 0) goto L11c
            r5.n(r0)
            z0.S0 r0 = r5.a0()
            if (r0 == 0) goto L51a
            w7.j0 r2 = new w7.j0
            r2.<init>(r1, r7, r8, r9)
            r0.f85921d = r2
            return
        L11c:
            int r0 = r16 >> 9
            r0 = r0 & 14
            b(r8, r5, r0)
            r0 = 1065353216(0x3f800000, float:1.0)
            O0.i r13 = S.C2062f1.e(r4, r0)
            r0 = 0
            r1 = 3
            O0.i r13 = S.C2062f1.w(r13, r0, r1)
            float r0 = com.apple.android.music.ui.modal.L.f50720i
            a0.g r0 = p003a0.h.a(r0)
            z0.E1 r1 = Rb.n.f17009d
            java.lang.Object r1 = r5.y(r1)
            bc.a r1 = (p036bc.a) r1
            long r7 = r1.l
            r1 = 1028443341(0x3d4ccccd, float:0.05)
            long r7 = V0.C2558y.b(r7, r1)
            O0.i r22 = K.C1565w.b(r13, r7, r0)
            float r0 = com.apple.android.music.ui.modal.L.f50715d
            float r24 = r20 - r0
            r23 = 0
            r25 = 0
            r27 = 5
            r26 = r24
            O0.i r0 = S.O0.j(r22, r23, r24, r25, r26, r27)
            r1 = r17
            r7 = 0
            S.z r1 = S.C2099x.a(r1, r14, r5, r7)
            long r7 = r5.f86140T
            int r7 = java.lang.Long.hashCode(r7)
            z0.J0 r8 = r5.T()
            O0.i r0 = O0.h.c(r0, r5)
            r5.G()
            boolean r13 = r5.f86139S
            if (r13 == 0) goto L17a
            r5.H(r3)
            goto L17d
        L17a:
            r5.r()
        L17d:
            p506z0.H1.c(r1, r6, r5)
            p506z0.H1.c(r8, r10, r5)
            J3.C1366x.f(r7, r5, r12, r5, r11)
            p506z0.H1.c(r0, r2, r5)
            r0 = 229683672(0xdb0b1d8, float:1.0889652E-30)
            r5.P(r0)
            r0 = r53
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r7 = r0.iterator()
            r8 = 0
        L198:
            boolean r0 = r7.hasNext()
            r1 = 5
            if (r0 == 0) goto L4f6
            java.lang.Object r0 = r7.next()
            int r10 = r8 + 1
            if (r8 < 0) goto L4f0
            w7.p0 r0 = (p453w7.p0) r0
            r2 = 229685456(0xdb0b8d0, float:1.0891329E-30)
            r5.P(r2)
            if (r8 >= r1) goto L4ca
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            com.apple.android.music.mediaapi.models.MediaEntity r2 = r0.f80530a
            if (r2 == 0) goto L1c0
            java.lang.String r2 = r2.getTitle()
            if (r2 != 0) goto L1c2
        L1c0:
            java.lang.String r2 = ""
        L1c2:
            r1.append(r2)
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.f80530a
            if (r0 == 0) goto L1d9
            java.lang.String r2 = r0.getSubtitle()
            if (r2 == 0) goto L1d9
            java.lang.String r3 = ", "
            r1.append(r3)
            r1.append(r2)
            kotlin.Unit r2 = kotlin.Unit.f62964a
        L1d9:
            java.lang.String r11 = r1.toString()
            r1 = 1065353216(0x3f800000, float:1.0)
            O0.i r2 = S.C2062f1.e(r4, r1)
            r3 = 0
            r6 = 3
            O0.i r2 = S.C2062f1.v(r2, r3, r6)
            float r3 = com.apple.android.music.ui.modal.L.f50721j
            float r6 = com.apple.android.music.ui.modal.L.f50715d
            O0.i r2 = S.O0.g(r2, r3, r6)
            r3 = 567533718(0x21d3e096, float:1.4357364E-18)
            r5.P(r3)
            boolean r3 = r5.O(r11)
            java.lang.Object r6 = r5.A()
            z0.n$a$a r12 = p506z0.InterfaceC6988n.a.f86081a
            if (r3 != 0) goto L209
            if (r6 != r12) goto L206
            goto L209
        L206:
            r3 = r39
            goto L213
        L209:
            U5.d r6 = new U5.d
            r3 = r39
            r6.<init>(r11, r3)
            r5.t(r6)
        L213:
            oi.l r6 = (p308oi.l) r6
            r13 = 0
            r5.Y(r13)
            O0.i r2 = p447w1.v.b(r2, r3, r6)
            S.e$k r3 = S.C2057e.f18731a
            O0.e$b r6 = O0.c.a.f14348j
            S.a1 r3 = S.Y0.a(r3, r6, r5, r13)
            r17 = r14
            long r13 = r5.f86140T
            int r6 = java.lang.Long.hashCode(r13)
            z0.J0 r13 = r5.T()
            O0.i r2 = O0.h.c(r2, r5)
            o1.g$a r14 = p291o1.InterfaceC5563g.f66765I
            r14.getClass()
            o1.E$a r14 = p291o1.InterfaceC5563g.a.f66767b
            r5.G()
            boolean r1 = r5.f86139S
            if (r1 == 0) goto L247
            r5.H(r14)
            goto L24a
        L247:
            r5.r()
        L24a:
            o1.g$a$c r1 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r3, r1, r5)
            o1.g$a$e r3 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r13, r3, r5)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            o1.g$a$b r13 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r5, r6, r13)
            o1.g$a$a r6 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r5, r6)
            r20 = r3
            o1.g$a$d r3 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r2, r3, r5)
            r2 = 584009197(0x22cf45ed, float:5.61815E-18)
            r5.P(r2)
            if (r0 != 0) goto L284
            r44 = r54
            r46 = r1
            r49 = r3
            r45 = r4
            r48 = r6
            r42 = r7
            r47 = r20
            r43 = r21
            r7 = 0
            r1 = r0
            goto L2b4
        L284:
            r2 = r1
            r1 = r0
            S.r1 r0 = new S.r1
            r0.<init>()
            r22 = r0
            int r0 = r16 << 6
            r0 = r0 & 896(0x380, float:1.256E-42)
            r0 = r0 | 27648(0x6c00, float:3.8743E-41)
            r23 = r3
            r3 = 0
            r24 = r4
            r4 = 0
            r44 = r54
            r46 = r2
            r48 = r6
            r42 = r7
            r47 = r20
            r43 = r21
            r49 = r23
            r45 = r24
            r7 = 0
            r2 = r52
            r6 = r0
            r0 = r22
            p493y7.O.a(r0, r1, r2, r3, r4, r5, r6)
            kotlin.Unit r0 = kotlin.Unit.f62964a
        L2b4:
            r5.Y(r7)
            r0 = r45
            r2 = 1065353216(0x3f800000, float:1.0)
            O0.i r3 = S.C2062f1.e(r0, r2)
            r54 = r8
            double r7 = (double) r2
            r18 = 0
            int r6 = (r7 > r18 ? 1 : (r7 == r18 ? 0 : -1))
            if (r6 <= 0) goto L2c9
            goto L2ce
        L2c9:
            java.lang.String r6 = "invalid weight; must be greater than zero"
            T.a.a(r6)
        L2ce:
            S.x0 r6 = new S.x0
            r7 = 1
            r6.<init>(r2, r7)
            O0.i r18 = r3.d1(r6)
            r3 = 12
            float r3 = (float) r3
            r20 = 0
            r22 = 0
            r23 = 10
            r21 = r3
            r19 = r3
            O0.i r3 = S.O0.j(r18, r19, r20, r21, r22, r23)
            S.r1 r6 = new S.r1
            r6.<init>()
            O0.i r3 = r3.d1(r6)
            S.e$l r6 = S.C2057e.f18733c
            r7 = r17
            r4 = 0
            S.z r6 = S.C2099x.a(r6, r7, r5, r4)
            r8 = r3
            long r2 = r5.f86140T
            int r2 = java.lang.Long.hashCode(r2)
            z0.J0 r3 = r5.T()
            O0.i r8 = O0.h.c(r8, r5)
            r5.G()
            boolean r4 = r5.f86139S
            if (r4 == 0) goto L317
            r5.H(r14)
        L314:
            r4 = r46
            goto L31b
        L317:
            r5.r()
            goto L314
        L31b:
            p506z0.H1.c(r6, r4, r5)
            r4 = r47
            p506z0.H1.c(r3, r4, r5)
            r3 = r48
            J3.C1366x.f(r2, r5, r13, r5, r3)
            r2 = r49
            p506z0.H1.c(r8, r2, r5)
            if (r1 == 0) goto L335
            java.lang.String r2 = r1.getTitle()
            r13 = r2
            goto L336
        L335:
            r13 = 0
        L336:
            r2 = -1137098180(0xffffffffbc39423c, float:-0.011307295)
            r5.P(r2)
            if (r13 != 0) goto L346
            r6 = r5
            r5 = r15
            r3 = r16
            r2 = 2048(0x800, float:2.87E-42)
        L344:
            r4 = 0
            goto L393
        L346:
            z0.E1 r2 = Rb.n.f17010e
            java.lang.Object r2 = r5.y(r2)
            bc.g r2 = (p036bc.g) r2
            g8.a r2 = r2.f35713q
            z1.X r33 = r2.d(r5)
            z0.E1 r2 = Rb.n.f17009d
            java.lang.Object r2 = r5.y(r2)
            bc.a r2 = (p036bc.a) r2
            long r2 = r2.l
            r32 = 0
            r35 = 0
            r14 = 0
            r17 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r28 = 2
            r29 = 0
            r30 = 1
            r31 = 0
            r36 = 24960(0x6180, float:3.4976E-41)
            r37 = 110586(0x1affa, float:1.54964E-40)
            r34 = r5
            r5 = r15
            r50 = r2
            r3 = r16
            r15 = r50
            r2 = 2048(0x800, float:2.87E-42)
            p446w0.S5.b(r13, r14, r15, r17, r19, r20, r21, r22, r24, r25, r26, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37)
            r6 = r34
            kotlin.Unit r4 = kotlin.Unit.f62964a
            goto L344
        L393:
            r6.Y(r4)
            if (r1 == 0) goto L39e
            java.lang.String r8 = r1.getSubtitle()
            r13 = r8
            goto L39f
        L39e:
            r13 = 0
        L39f:
            r8 = -1137080944(0xffffffffbc398590, float:-0.011323348)
            r6.P(r8)
            if (r13 != 0) goto L3a9
        L3a7:
            r4 = 0
            goto L3e3
        L3a9:
            z0.E1 r8 = Rb.n.f17010e
            java.lang.Object r8 = r6.y(r8)
            bc.g r8 = (p036bc.g) r8
            g8.a r8 = r8.w
            z1.X r33 = r8.d(r6)
            long r15 = p036bc.h.f35795u0
            r32 = 0
            r35 = 384(0x180, float:5.38E-43)
            r14 = 0
            r17 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r28 = 0
            r29 = 0
            r30 = 1
            r31 = 0
            r36 = 24576(0x6000, float:3.4438E-41)
            r37 = 114682(0x1bffa, float:1.60704E-40)
            r34 = r6
            p446w0.S5.b(r13, r14, r15, r17, r19, r20, r21, r22, r24, r25, r26, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            goto L3a7
        L3e3:
            r6.Y(r4)
            r8 = 1
            r6.Y(r8)
            r8 = 2131232663(0x7f080797, float:1.8081442E38)
            r13 = r38
            Z0.c r8 = p411u1.c.a(r8, r6, r13)
            r14 = 0
            r15 = 3
            O0.i r4 = S.C2062f1.w(r0, r14, r15)
            S.r1 r14 = new S.r1
            r14.<init>()
            O0.i r4 = r4.d1(r14)
            a0.g r14 = p003a0.h.f28635a
            O0.i r19 = Kf.f.f(r4, r14)
            r4 = 584082646(0x22d064d6, float:5.6485277E-18)
            r6.P(r4)
            r4 = r3 & 7168(0x1c00, float:1.0045E-41)
            if (r4 != r2) goto L416
            r4 = 1
        L413:
            r14 = r43
            goto L418
        L416:
            r4 = 0
            goto L413
        L418:
            boolean r16 = r6.C(r14)
            r4 = r4 | r16
            r2 = r54
            boolean r16 = r6.e(r2)
            r4 = r4 | r16
            java.lang.Object r13 = r6.A()
            if (r4 != 0) goto L432
            if (r13 != r12) goto L42f
            goto L432
        L42f:
            r4 = r55
            goto L43c
        L432:
            w7.k0 r13 = new w7.k0
            r4 = r55
            r13.<init>(r4, r14, r2)
            r6.t(r13)
        L43c:
            r23 = r13
            oi.a r23 = (p308oi.a) r23
            r13 = 0
            r6.Y(r13)
            r21 = 0
            r22 = 0
            r20 = 0
            r24 = 15
            O0.i r2 = K.U.c(r19, r20, r21, r22, r23, r24)
            z0.E1 r13 = Rb.n.f17009d
            java.lang.Object r13 = r6.y(r13)
            bc.a r13 = (p036bc.a) r13
            r21 = r5
            long r4 = r13.l
            r13 = 2132017539(0x7f140183, float:1.967336E38)
            r24 = r0
            r0 = r44
            java.lang.String r13 = r0.getString(r13)
            java.lang.String r15 = " "
            java.lang.String r11 = J3.C1334e.a(r13, r15, r11)
            r19 = 8
            r20 = 0
            r15 = r2
            r16 = r4
            r18 = r6
            r13 = r8
            r43 = r14
            r38 = 6
            r40 = 3
            r14 = r11
            p446w0.R1.b(r13, r14, r15, r16, r18, r19, r20)
            r5 = r18
            r2 = 584098827(0x22d0a40b, float:5.65522E-18)
            r5.P(r2)
            if (r1 != 0) goto L491
            r6 = r21
            r4 = 2
            r13 = 0
        L48f:
            r8 = 1
            goto L4c6
        L491:
            java.lang.String r2 = r1.getId()
            r4 = -1137036632(0xffffffffbc3a32a8, float:-0.011364616)
            r5.P(r4)
            boolean r4 = r5.C(r1)
            r6 = r21
            boolean r8 = r5.C(r6)
            r4 = r4 | r8
            java.lang.Object r8 = r5.A()
            if (r4 != 0) goto L4b1
            if (r8 != r12) goto L4af
            goto L4b1
        L4af:
            r4 = 2
            goto L4ba
        L4b1:
            U5.i r8 = new U5.i
            r4 = 2
            r8.<init>(r1, r4, r6)
            r5.t(r8)
        L4ba:
            oi.l r8 = (p308oi.l) r8
            r13 = 0
            r5.Y(r13)
            p506z0.V.c(r2, r8, r5)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            goto L48f
        L4c6:
            F9.k.g(r5, r13, r8, r13)
            goto L4df
        L4ca:
            r0 = r54
            r24 = r4
            r42 = r7
            r7 = r14
            r6 = r15
            r3 = r16
            r43 = r21
            r8 = r39
            r4 = 2
            r13 = 0
            r40 = 3
            r5.Y(r13)
        L4df:
            r54 = r0
            r16 = r3
            r15 = r6
            r14 = r7
            r39 = r8
            r8 = r10
            r4 = r24
            r7 = r42
            r21 = r43
            goto L198
        L4f0:
            p042bi.o.z()
            r41 = 0
            throw r41
        L4f6:
            r8 = r39
            r13 = 0
            r5.Y(r13)
            r5.Y(r8)
            r5.Y(r13)
            r5.Y(r8)
            r3 = r1
        L506:
            z0.S0 r6 = r5.a0()
            if (r6 == 0) goto L51a
            w7.l0 r0 = new w7.l0
            r1 = r52
            r2 = r53
            r4 = r55
            r5 = r9
            r0.<init>(r1, r2, r3, r4, r5)
            r6.f85921d = r0
        L51a:
            return
        L51b:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "No ViewModelStoreOwner was provided via LocalViewModelStoreOwner"
            r0.<init>(r1)
            throw r0
    }

    public static final void b(boolean r40, p506z0.InterfaceC6988n r41, int r42) {
            r0 = r40
            r2 = -1640651336(0xffffffff9e35a5b8, float:-9.61633E-21)
            r3 = r41
            z0.q r8 = r3.i(r2)
            r2 = r42 & 6
            r3 = 2
            if (r2 != 0) goto L1c
            boolean r2 = r8.c(r0)
            if (r2 == 0) goto L18
            r2 = 4
            goto L19
        L18:
            r2 = r3
        L19:
            r2 = r42 | r2
            goto L1e
        L1c:
            r2 = r42
        L1e:
            r5 = r2 & 3
            if (r5 != r3) goto L2f
            boolean r3 = r8.j()
            if (r3 != 0) goto L29
            goto L2f
        L29:
            r8.I()
            r15 = r0
            goto L2e2
        L2f:
            androidx.lifecycle.g0 r3 = p393t3.a.a(r8)
            if (r3 == 0) goto L2f2
            boolean r5 = r3 instanceof androidx.lifecycle.InterfaceC2919q
            if (r5 == 0) goto L41
            r5 = r3
            androidx.lifecycle.q r5 = (androidx.lifecycle.InterfaceC2919q) r5
            s3.a r5 = r5.getDefaultViewModelCreationExtras()
            goto L43
        L41:
            s3.a$a r5 = p374s3.a.C0822a.f75177b
        L43:
            kotlin.jvm.internal.H r6 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel> r7 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.class
            vi.d r6 = r6.b(r7)
            androidx.lifecycle.b0 r3 = p393t3.b.a(r6, r3, r5, r8)
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r3 = (com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel) r3
            z0.E1 r5 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29972b
            java.lang.Object r5 = r8.y(r5)
            android.content.Context r5 = (android.content.Context) r5
            O0.i$a r9 = O0.i.a.f14365a
            r6 = 1065353216(0x3f800000, float:1.0)
            O0.i r10 = S.C2062f1.e(r9, r6)
            r7 = 10
            float r14 = (float) r7
            r7 = 16
            float r13 = (float) r7
            r11 = 0
            r12 = 0
            r15 = 3
            O0.i r7 = S.O0.j(r10, r11, r12, r13, r14, r15)
            O0.e$b r10 = O0.c.a.f14349k
            S.e$k r11 = S.C2057e.f18731a
            r12 = 48
            S.a1 r10 = S.Y0.a(r11, r10, r8, r12)
            long r11 = r8.f86140T
            int r11 = java.lang.Long.hashCode(r11)
            z0.J0 r12 = r8.T()
            O0.i r7 = O0.h.c(r7, r8)
            o1.g$a r13 = p291o1.InterfaceC5563g.f66765I
            r13.getClass()
            o1.E$a r13 = p291o1.InterfaceC5563g.a.f66767b
            r8.G()
            boolean r14 = r8.f86139S
            if (r14 == 0) goto L98
            r8.H(r13)
            goto L9b
        L98:
            r8.r()
        L9b:
            o1.g$a$c r14 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r10, r14, r8)
            o1.g$a$e r10 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r12, r10, r8)
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
            o1.g$a$b r12 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r8, r11, r12)
            o1.g$a$a r11 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r8, r11)
            o1.g$a$d r15 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r7, r15, r8)
            z0.E1 r7 = Rb.n.f17014i
            java.lang.Object r7 = r8.y(r7)
            N8.q r7 = (N8.q) r7
            N8.d r7 = r7.getMetricImpressionLogger()
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.ArrayList r6 = new java.util.ArrayList
            r28 = r2
            r2 = 1
            r6.<init>(r2)
            if (r7 == 0) goto L116
            N8.c r2 = new N8.c
            r2.<init>()
            java.util.ArrayList r17 = new java.util.ArrayList
            r17.<init>()
            r17 = r3
            java.lang.String r3 = "SuggestedSongs"
            r2.f13212a = r3
            r3 = 0
            r2.f13213b = r3
            java.lang.String r3 = "Shelf"
            r2.f13214c = r3
            r3 = 0
            r2.f13215d = r3
            r3 = 0
            r2.f13216e = r3
            r2.f13217f = r4
            r3 = 0
            r2.f13218g = r3
            r2.f13220i = r3
            r2.f13221j = r3
            r2.f13224n = r3
            r2.f13225o = r3
            r2.f13222k = r6
            r2.f13226p = r3
            r2.f13227q = r3
            r4 = 0
            r2.f13228r = r4
            r2.f13229s = r4
            r2.l = r3
            r2.f13223m = r3
            r2.f13219h = r3
            r2.f13230t = r3
            r7.k(r2, r3)
        L113:
            r2 = 1065353216(0x3f800000, float:1.0)
            goto L119
        L116:
            r17 = r3
            goto L113
        L119:
            O0.i r3 = S.C2062f1.e(r9, r2)
            double r6 = (double) r2
            r18 = 0
            int r4 = (r6 > r18 ? 1 : (r6 == r18 ? 0 : -1))
            if (r4 <= 0) goto L125
            goto L12a
        L125:
            java.lang.String r4 = "invalid weight; must be greater than zero"
            T.a.a(r4)
        L12a:
            S.x0 r4 = new S.x0
            r6 = 1
            r4.<init>(r2, r6)
            O0.i r2 = r3.d1(r4)
            S.r1 r3 = new S.r1
            r3.<init>()
            O0.i r2 = r2.d1(r3)
            S.e$l r3 = S.C2057e.f18733c
            O0.e$a r4 = O0.c.a.f14350m
            r6 = 0
            S.z r3 = S.C2099x.a(r3, r4, r8, r6)
            long r6 = r8.f86140T
            int r4 = java.lang.Long.hashCode(r6)
            z0.J0 r6 = r8.T()
            O0.i r2 = O0.h.c(r2, r8)
            r8.G()
            boolean r7 = r8.f86139S
            if (r7 == 0) goto L15f
            r8.H(r13)
            goto L162
        L15f:
            r8.r()
        L162:
            p506z0.H1.c(r3, r14, r8)
            p506z0.H1.c(r6, r10, r8)
            J3.C1366x.f(r4, r8, r12, r8, r11)
            p506z0.H1.c(r2, r15, r8)
            float r11 = com.apple.android.music.ui.modal.L.f50717f
            r12 = 0
            r13 = 0
            r10 = 0
            r14 = 13
            O0.i r2 = S.O0.j(r9, r10, r11, r12, r13, r14)
            r29 = r9
            r30 = r11
            r3 = 665556868(0x27ab9784, float:4.7626308E-15)
            r8.P(r3)
            java.lang.Object r3 = r8.A()
            z0.n$a$a r4 = p506z0.InterfaceC6988n.a.f86081a
            if (r3 != r4) goto L194
            Ec.a r3 = new Ec.a
            r6 = 4
            r3.<init>(r6)
            r8.t(r3)
        L194:
            oi.l r3 = (p308oi.l) r3
            r6 = 0
            r8.Y(r6)
            O0.i r2 = p447w1.v.b(r2, r6, r3)
            r3 = 2132019985(0x7f140b11, float:1.967832E38)
            java.lang.String r3 = r5.getString(r3)
            java.lang.String r6 = "getString(...)"
            kotlin.jvm.internal.l.f(r3, r6)
            z0.E1 r7 = Rb.n.f17010e
            java.lang.Object r9 = r8.y(r7)
            bc.g r9 = (p036bc.g) r9
            g8.a r9 = r9.f35717u
            z1.X r23 = r9.d(r8)
            z0.E1 r9 = Rb.n.f17009d
            java.lang.Object r10 = r8.y(r9)
            bc.a r10 = (p036bc.a) r10
            long r10 = r10.f35617D
            r22 = 0
            r25 = 0
            r12 = r7
            r24 = r8
            r7 = 0
            r13 = r9
            r9 = 0
            r14 = r6
            r38 = r10
            r11 = r5
            r5 = r38
            r10 = 0
            r15 = r11
            r11 = 0
            r16 = r12
            r18 = r13
            r12 = 0
            r19 = r14
            r14 = 0
            r20 = r15
            r15 = 0
            r26 = r16
            r21 = r17
            r16 = 0
            r27 = r18
            r18 = 0
            r31 = r19
            r19 = 0
            r32 = r20
            r20 = 0
            r33 = r21
            r21 = 0
            r34 = r26
            r26 = 0
            r35 = r27
            r27 = 131064(0x1fff8, float:1.8366E-40)
            r0 = r31
            r36 = r33
            r1 = r34
            r37 = r35
            r31 = r4
            r4 = r2
            r2 = r32
            p446w0.S5.b(r3, r4, r5, r7, r9, r10, r11, r12, r14, r15, r16, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27)
            r8 = r24
            r3 = 3
            float r11 = (float) r3
            r12 = 0
            r13 = 0
            r10 = 0
            r14 = 13
            r9 = r29
            O0.i r4 = S.O0.j(r9, r10, r11, r12, r13, r14)
            r3 = 2132019984(0x7f140b10, float:1.9678318E38)
            java.lang.String r3 = r2.getString(r3)
            kotlin.jvm.internal.l.f(r3, r0)
            java.lang.Object r0 = r8.y(r1)
            bc.g r0 = (p036bc.g) r0
            g8.a r0 = r0.f35716t
            z1.X r23 = r0.d(r8)
            r0 = r37
            java.lang.Object r1 = r8.y(r0)
            bc.a r1 = (p036bc.a) r1
            long r5 = r1.f35619F
            r22 = 0
            r25 = 48
            r24 = r8
            r7 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r26 = 0
            r27 = 131064(0x1fff8, float:1.8366E-40)
            p446w0.S5.b(r3, r4, r5, r7, r9, r10, r11, r12, r14, r15, r16, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27)
            r8 = r24
            r6 = 1
            r8.Y(r6)
            r12 = 0
            r13 = 0
            r10 = 0
            r14 = 13
            r9 = r29
            r11 = r30
            O0.i r1 = S.O0.j(r9, r10, r11, r12, r13, r14)
            S.r1 r3 = new S.r1
            r3.<init>()
            O0.i r1 = r1.d1(r3)
            a0.g r3 = p003a0.h.f28635a
            O0.i r9 = Kf.f.f(r1, r3)
            r1 = -1160912256(0xffffffffbacde280, float:-0.0015707761)
            r8.P(r1)
            r1 = r28 & 14
            r3 = 4
            if (r1 != r3) goto L292
            r3 = 1
        L28f:
            r1 = r36
            goto L294
        L292:
            r3 = 0
            goto L28f
        L294:
            boolean r4 = r8.C(r1)
            r3 = r3 | r4
            java.lang.Object r4 = r8.A()
            if (r3 != 0) goto L2a7
            r3 = r31
            if (r4 != r3) goto L2a4
            goto L2a7
        L2a4:
            r15 = r40
            goto L2b1
        L2a7:
            w7.m0 r4 = new w7.m0
            r15 = r40
            r4.<init>(r1, r15)
            r8.t(r4)
        L2b1:
            r13 = r4
            oi.a r13 = (p308oi.a) r13
            r3 = 0
            r8.Y(r3)
            r11 = 0
            r12 = 0
            r10 = 0
            r14 = 15
            O0.i r5 = K.U.c(r9, r10, r11, r12, r13, r14)
            r1 = 2131232664(0x7f080798, float:1.8081444E38)
            r3 = 6
            Z0.c r3 = p411u1.c.a(r1, r8, r3)
            r1 = 2132017430(0x7f140116, float:1.9673138E38)
            java.lang.String r4 = r2.getString(r1)
            java.lang.Object r0 = r8.y(r0)
            bc.a r0 = (p036bc.a) r0
            long r6 = r0.l
            r9 = 8
            r10 = 0
            p446w0.R1.b(r3, r4, r5, r6, r8, r9, r10)
            r6 = 1
            r8.Y(r6)
        L2e2:
            z0.S0 r0 = r8.a0()
            if (r0 == 0) goto L2f1
            w7.n0 r1 = new w7.n0
            r2 = r42
            r1.<init>(r15, r2)
            r0.f85921d = r1
        L2f1:
            return
        L2f2:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "No ViewModelStoreOwner was provided via LocalViewModelStoreOwner"
            r0.<init>(r1)
            throw r0
    }
}
