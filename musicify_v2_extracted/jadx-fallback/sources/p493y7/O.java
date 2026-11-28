package p493y7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class O {
    public static final void a(O0.i r33, com.apple.android.music.mediaapi.models.MediaEntity r34, p337q7.j r35, java.lang.String r36, java.lang.String r37, p506z0.InterfaceC6988n r38, int r39) {
            r1 = r33
            r2 = r34
            r0 = r35
            r8 = r36
            r9 = r39
            java.lang.String r3 = "mediaEntity"
            kotlin.jvm.internal.l.g(r2, r3)
            java.lang.String r3 = "playlistAudioPreviewState"
            kotlin.jvm.internal.l.g(r0, r3)
            r3 = 954885841(0x38ea66d1, float:1.11771405E-4)
            r4 = r38
            z0.q r15 = r4.i(r3)
            r3 = r9 & 6
            if (r3 != 0) goto L2c
            boolean r3 = r15.O(r1)
            if (r3 == 0) goto L29
            r3 = 4
            goto L2a
        L29:
            r3 = 2
        L2a:
            r3 = r3 | r9
            goto L2d
        L2c:
            r3 = r9
        L2d:
            r4 = r9 & 48
            if (r4 != 0) goto L3d
            boolean r4 = r15.C(r2)
            if (r4 == 0) goto L3a
            r4 = 32
            goto L3c
        L3a:
            r4 = 16
        L3c:
            r3 = r3 | r4
        L3d:
            r4 = r9 & 384(0x180, float:5.38E-43)
            if (r4 != 0) goto L4d
            boolean r4 = r15.C(r0)
            if (r4 == 0) goto L4a
            r4 = 256(0x100, float:3.59E-43)
            goto L4c
        L4a:
            r4 = 128(0x80, float:1.8E-43)
        L4c:
            r3 = r3 | r4
        L4d:
            r4 = r9 & 3072(0xc00, float:4.305E-42)
            if (r4 != 0) goto L5d
            boolean r4 = r15.O(r8)
            if (r4 == 0) goto L5a
            r4 = 2048(0x800, float:2.87E-42)
            goto L5c
        L5a:
            r4 = 1024(0x400, float:1.435E-42)
        L5c:
            r3 = r3 | r4
        L5d:
            r4 = r9 & 24576(0x6000, float:3.4438E-41)
            r12 = r37
            if (r4 != 0) goto L6f
            boolean r4 = r15.O(r12)
            if (r4 == 0) goto L6c
            r4 = 16384(0x4000, float:2.2959E-41)
            goto L6e
        L6c:
            r4 = 8192(0x2000, float:1.148E-41)
        L6e:
            r3 = r3 | r4
        L6f:
            r13 = r3
            r3 = r13 & 9363(0x2493, float:1.312E-41)
            r4 = 9362(0x2492, float:1.3119E-41)
            if (r3 != r4) goto L82
            boolean r3 = r15.j()
            if (r3 != 0) goto L7d
            goto L82
        L7d:
            r15.I()
            goto L395
        L82:
            z0.E1 r3 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29972b
            java.lang.Object r3 = r15.y(r3)
            r14 = r3
            android.content.Context r14 = (android.content.Context) r14
            z0.O0<androidx.lifecycle.C> r3 = p333q3.c.f69365a
            java.lang.Object r3 = r15.y(r3)
            r5 = r3
            androidx.lifecycle.C r5 = (androidx.lifecycle.C) r5
            r3 = -253490787(0xfffffffff0e4099d, float:-5.6459363E29)
            r15.P(r3)
            java.lang.Object r3 = r15.A()
            z0.n$a$a r4 = p506z0.InterfaceC6988n.a.f86081a
            if (r3 != r4) goto Lab
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            z0.C0 r3 = C4.f.h(r3)
            r15.t(r3)
        Lab:
            z0.t0 r3 = (p506z0.InterfaceC7000t0) r3
            r6 = 0
            r15.Y(r6)
            r7 = -253489110(0xfffffffff0e4102a, float:-5.64657E29)
            r15.P(r7)
            boolean r7 = r15.O(r2)
            java.lang.Object r10 = r15.A()
            if (r7 != 0) goto Lc3
            if (r10 != r4) goto Lce
        Lc3:
            java.lang.String r7 = r2.getImageUrl()
            z0.C0 r10 = C4.f.h(r7)
            r15.t(r10)
        Lce:
            z0.t0 r10 = (p506z0.InterfaceC7000t0) r10
            r15.Y(r6)
            z0.E1 r7 = Rb.n.f17009d
            java.lang.Object r16 = r15.y(r7)
            r6 = r16
            bc.a r6 = (p036bc.a) r6
            long r11 = r6.f35658p
            java.lang.String r6 = com.apple.android.music.utils.ExtensionsKt.A(r11)
            r11 = -253481316(0xfffffffff0e42e9c, float:-5.6495144E29)
            r15.P(r11)
            boolean r11 = r15.O(r10)
            boolean r12 = r15.C(r2)
            r11 = r11 | r12
            boolean r12 = r15.O(r6)
            r11 = r11 | r12
            boolean r12 = r15.C(r5)
            r11 = r11 | r12
            java.lang.Object r12 = r15.A()
            if (r11 != 0) goto L10e
            if (r12 != r4) goto L105
            goto L10e
        L105:
            r11 = r3
            r22 = r7
            r6 = r10
            r3 = r2
            r10 = r4
            r2 = r12
            r12 = 0
            goto L122
        L10e:
            R4.f r2 = new R4.f
            r11 = r7
            r7 = 2
            r12 = r10
            r10 = r4
            r4 = r6
            r6 = r12
            r22 = r11
            r12 = 0
            r11 = r3
            r3 = r34
            r2.<init>(r3, r4, r5, r6, r7)
            r15.t(r2)
        L122:
            oi.l r2 = (p308oi.l) r2
            r15.Y(r12)
            p506z0.V.a(r3, r5, r2, r15)
            r2 = 48
            if (r8 == 0) goto L133
            r4 = 32
            float r4 = (float) r4
        L131:
            r5 = r4
            goto L135
        L133:
            float r4 = (float) r2
            goto L131
        L135:
            float r2 = (float) r2
            O0.i r2 = S.C2062f1.n(r1, r2)
            O0.e r4 = O0.c.a.f14339a
            m1.a0 r7 = S.C2076l.d(r4, r12)
            r16 = r13
            long r12 = r15.f86140T
            int r12 = java.lang.Long.hashCode(r12)
            z0.J0 r13 = r15.T()
            O0.i r2 = O0.h.c(r2, r15)
            o1.g$a r18 = p291o1.InterfaceC5563g.f66765I
            r18.getClass()
            r18 = r4
            o1.E$a r4 = p291o1.InterfaceC5563g.a.f66767b
            r15.G()
            r19 = r6
            boolean r6 = r15.f86139S
            if (r6 == 0) goto L166
            r15.H(r4)
            goto L169
        L166:
            r15.r()
        L169:
            o1.g$a$c r4 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r7, r4, r15)
            o1.g$a$e r4 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r13, r4, r15)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r12)
            o1.g$a$b r6 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r15, r4, r6)
            o1.g$a$a r4 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r15, r4)
            o1.g$a$d r4 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r2, r4, r15)
            S.q r2 = S.C2086q.f18836a
            r4 = -289291650(0xffffffffeec1c27e, float:-2.9982867E28)
            r15.P(r4)
            java.lang.Object r4 = r15.A()
            r6 = 0
            if (r4 != r10) goto L19d
            z0.z0 r4 = new z0.z0
            r4.<init>(r6)
            r15.t(r4)
        L19d:
            z0.q0 r4 = (p506z0.InterfaceC6995q0) r4
            r12 = 0
            r15.Y(r12)
            O0.i r7 = S.C2062f1.n(r1, r5)
            r12 = 5
            float r12 = (float) r12
            a0.g r12 = p003a0.h.a(r12)
            O0.i r7 = Kf.f.f(r7, r12)
            O0.e r12 = O0.c.a.f14343e
            if (r8 == 0) goto L1b9
            r13 = r18
        L1b7:
            r6 = 2
            goto L1bb
        L1b9:
            r13 = r12
            goto L1b7
        L1bb:
            O0.i r23 = S.C2062f1.w(r7, r13, r6)
            r6 = -289279233(0xffffffffeec1f2ff, float:-3.0012186E28)
            r15.P(r6)
            boolean r6 = r15.C(r3)
            boolean r7 = r15.C(r0)
            r6 = r6 | r7
            java.lang.Object r7 = r15.A()
            if (r6 != 0) goto L1d6
            if (r7 != r10) goto L1de
        L1d6:
            y7.J r7 = new y7.J
            r7.<init>(r3, r0, r11)
            r15.t(r7)
        L1de:
            r27 = r7
            oi.a r27 = (p308oi.a) r27
            r6 = 0
            r15.Y(r6)
            r25 = 0
            r26 = 0
            r24 = 0
            r28 = 15
            O0.i r6 = K.U.c(r23, r24, r25, r26, r27, r28)
            i6.g$a r7 = new i6.g$a
            r7.<init>(r14)
            java.lang.Object r13 = r19.getValue()
            java.lang.String r13 = (java.lang.String) r13
            boolean r13 = p179i7.a.k(r13)
            if (r13 == 0) goto L20f
            java.lang.Object r13 = r19.getValue()
            java.lang.String r13 = (java.lang.String) r13
            r14 = 0
            java.io.File r13 = p179i7.h.a(r14, r14, r13)
            goto L216
        L20f:
            r14 = 0
            java.lang.Object r13 = r19.getValue()
            java.lang.String r13 = (java.lang.String) r13
        L216:
            r7.f59616c = r13
            r13 = 2131232752(0x7f0807f0, float:1.8081622E38)
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            r7.f59629q = r13
            r13 = 0
            r7.f59630r = r13
            i6.g r7 = r7.a()
            r13 = 2132017426(0x7f140112, float:1.967313E38)
            java.lang.String r13 = O1.q.s(r15, r13)
            r17 = r14
            r14 = 0
            r18 = r16
            r16 = 0
            r19 = r11
            r11 = r13
            r13 = 0
            r20 = r17
            r17 = 4088(0xff8, float:5.729E-42)
            r31 = r12
            r12 = r6
            r6 = r10
            r10 = r7
            r7 = r31
            Y5.r.b(r10, r11, r12, r13, r14, r15, r16, r17)
            r10 = -289253099(0xffffffffeec25915, float:-3.0073893E28)
            r15.P(r10)
            O0.e r10 = O0.c.a.f14347i
            O0.i$a r11 = O0.i.a.f14365a
            r12 = 6
            if (r8 == 0) goto L273
            r13 = r2
            O0.i r2 = r13.a(r11, r10)
            int r14 = r18 >> 6
            r14 = r14 & 1008(0x3f0, float:1.413E-42)
            r29 = r13
            r13 = r3
            r3 = r8
            r8 = r29
            r29 = r4
            r30 = r7
            r7 = r14
            r4 = r37
            r14 = r6
            r6 = r15
            r15 = r20
            p378s7.y.a(r2, r3, r4, r5, r6, r7)
            goto L27d
        L273:
            r8 = r2
            r13 = r3
            r29 = r4
            r14 = r6
            r30 = r7
            r6 = r15
            r15 = r20
        L27d:
            r6.Y(r15)
            Qj.j0 r2 = r0.f69508b
            z0.t0 r2 = C4.f.c(r2, r6)
            com.apple.android.music.mediaapi.models.MediaEntity r3 = r0.f69509c
            if (r3 != r13) goto L295
            java.lang.Object r2 = r2.getValue()
            java.lang.Number r2 = (java.lang.Number) r2
            float r2 = r2.floatValue()
            goto L296
        L295:
            r2 = 0
        L296:
            r3 = -289234727(0xffffffffeec2a0d9, float:-3.0117272E28)
            r6.P(r3)
            boolean r3 = r6.d(r2)
            java.lang.Object r4 = r6.A()
            if (r3 != 0) goto L2ac
            if (r4 != r14) goto L2a9
            goto L2ac
        L2a9:
            r3 = r29
            goto L2b6
        L2ac:
            y7.K r4 = new y7.K
            r3 = r29
            r4.<init>(r2, r3)
            r6.t(r4)
        L2b6:
            oi.a r4 = (p308oi.a) r4
            r6.Y(r15)
            r7 = r30
            O0.i r2 = r8.a(r11, r7)
            r5 = 36
            float r5 = (float) r5
            O0.i r2 = S.C2062f1.n(r2, r5)
            O0.i r2 = r8.a(r2, r10)
            float r5 = r3.a()
            O0.i r2 = R6.b.d(r2, r5)
            r5 = r22
            java.lang.Object r10 = r6.y(r5)
            bc.a r10 = (p036bc.a) r10
            long r12 = r10.l
            java.lang.Object r10 = r6.y(r5)
            bc.a r10 = (p036bc.a) r10
            long r0 = r10.f35615B
            r17 = 0
            r18 = 0
            r10 = r14
            r14 = 0
            r20 = 0
            r21 = 104(0x68, float:1.46E-43)
            r31 = r0
            r1 = r15
            r15 = r31
            r31 = r11
            r11 = r2
            r2 = r31
            r0 = r19
            r19 = r6
            r6 = r10
            r10 = r4
            r4 = 6
            p446w0.C6522w3.b(r10, r11, r12, r14, r15, r17, r18, r19, r20, r21)
            r15 = r19
            r10 = 2131231581(0x7f08035d, float:1.8079247E38)
            Z0.c r10 = p411u1.c.a(r10, r15, r4)
            O0.i r2 = r8.a(r2, r7)
            float r3 = r3.a()
            O0.i r12 = R6.b.d(r2, r3)
            java.lang.Object r2 = r15.y(r5)
            bc.a r2 = (p036bc.a) r2
            long r13 = r2.l
            r17 = 0
            java.lang.String r11 = ""
            r16 = 56
            p446w0.R1.b(r10, r11, r12, r13, r15, r16, r17)
            r2 = -289206534(0xffffffffeec30efa, float:-3.0183841E28)
            r15.P(r2)
            java.lang.Object r2 = r0.getValue()
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L38e
            r2 = 2132019155(0x7f1407d3, float:1.9676637E38)
            java.lang.String r11 = O1.q.s(r15, r2)
            r2 = 2132019111(0x7f1407a7, float:1.9676548E38)
            java.lang.String r12 = O1.q.s(r15, r2)
            r2 = -289194951(0xffffffffeec33c39, float:-3.021119E28)
            r15.P(r2)
            java.lang.Object r2 = r15.A()
            if (r2 != r6) goto L360
            G5.d r2 = new G5.d
            r3 = 12
            r2.<init>(r0, r3)
            r15.t(r2)
        L360:
            oi.a r2 = (p308oi.a) r2
            r3 = -289198023(0xffffffffeec33039, float:-3.0203937E28)
            java.lang.Object r3 = J3.C.d(r3, r15, r1)
            if (r3 != r6) goto L375
            G5.e r3 = new G5.e
            r4 = 9
            r3.<init>(r0, r4)
            r15.t(r3)
        L375:
            r16 = r3
            oi.a r16 = (p308oi.a) r16
            r15.Y(r1)
            r14 = 0
            r17 = 0
            r10 = 0
            r13 = 0
            r19 = 14180352(0xd86000, float:1.9870905E-38)
            r20 = 297(0x129, float:4.16E-43)
            r18 = r15
            r15 = r2
            com.apple.android.music.ui.modal.C4135z.a(r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
            r15 = r18
        L38e:
            r15.Y(r1)
            r0 = 1
            r15.Y(r0)
        L395:
            z0.S0 r8 = r15.a0()
            if (r8 == 0) goto L3ae
            Wb.i r0 = new Wb.i
            r7 = 1
            r1 = r33
            r2 = r34
            r3 = r35
            r4 = r36
            r5 = r37
            r6 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r8.f85921d = r0
        L3ae:
            return
    }

    public static final F7.z b(com.apple.android.music.model.CollectionItemView r7, java.lang.String r8, androidx.lifecycle.C r9, p308oi.p r10) {
            java.lang.String r0 = "artworkBgColor"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r0 = "lifecycleOwner"
            kotlin.jvm.internal.l.g(r9, r0)
            com.apple.android.music.model.extensions.DelegatingCollectionItemView r1 = new com.apple.android.music.model.extensions.DelegatingCollectionItemView
            androidx.lifecycle.MutableLiveData r3 = new androidx.lifecycle.MutableLiveData
            r3.<init>()
            r6 = 0
            r4 = 0
            r5 = 4
            r2 = r7
            r1.<init>(r2, r3, r4, r5, r6)
            y7.I r7 = new y7.I
            r7.<init>(r2, r10, r8)
            androidx.lifecycle.H r8 = r1.getLiveImageUrls()
            r8.observe(r9, r7)
            com.apple.android.music.common.N r8 = com.apple.android.music.common.N.INSTANCE
            r8.w(r1)
            r1.notifyInitialImageUrl()
            F7.z r8 = new F7.z
            r9 = 6
            r8.<init>(r1, r9, r7)
            return r8
    }
}
