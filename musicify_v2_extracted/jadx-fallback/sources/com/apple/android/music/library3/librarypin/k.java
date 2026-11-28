package com.apple.android.music.library3.librarypin;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class k {
    public static final boolean a(com.apple.android.music.mediaapi.models.MediaEntity r2) {
            int r2 = r2.getContentType()
            r0 = 1
            if (r2 == r0) goto L19
            r1 = 2
            if (r2 == r1) goto L19
            r1 = 3
            if (r2 == r1) goto L19
            r1 = 4
            if (r2 == r1) goto L19
            r1 = 5
            if (r2 == r1) goto L19
            r1 = 36
            if (r2 == r1) goto L19
            r2 = 0
            return r2
        L19:
            return r0
    }

    public static final com.apple.android.music.ui.modal.O0 b(com.apple.android.music.mediaapi.models.MediaEntity r44, com.apple.android.music.library2.LibraryViewModel r45, com.apple.android.music.common.C3492t0 r46, p308oi.a r47, p308oi.l r48, p308oi.l r49, N8.q r50, p506z0.InterfaceC6988n r51) {
            r2 = r44
            r0 = r45
            r1 = r46
            r3 = r47
            r4 = r48
            r5 = r49
            r6 = r50
            r7 = r51
            r8 = 1
            java.lang.String r9 = "libraryViewModel"
            kotlin.jvm.internal.l.g(r0, r9)
            java.lang.String r9 = "onDismissModalBottomSheet"
            kotlin.jvm.internal.l.g(r3, r9)
            java.lang.String r9 = "onUnpinItem"
            kotlin.jvm.internal.l.g(r4, r9)
            java.lang.String r9 = "onShowSubMenu"
            kotlin.jvm.internal.l.g(r5, r9)
            java.lang.String r9 = "metricProvider"
            kotlin.jvm.internal.l.g(r6, r9)
            r9 = 1969946149(0x756afe25, float:2.978887E32)
            r7.P(r9)
            r9 = -766190992(0xffffffffd254da70, float:-2.2854946E11)
            r7.P(r9)
            java.lang.Object r9 = r7.A()
            z0.n$a$a r10 = p506z0.InterfaceC6988n.a.f86081a
            r11 = 0
            if (r9 != r10) goto L50
            java.lang.Class<com.apple.android.music.library3.librarypin.j> r9 = com.apple.android.music.library3.librarypin.j.class
            java.lang.reflect.Method r9 = r9.getEnclosingMethod()
            if (r9 == 0) goto L4c
            java.lang.String r9 = r9.getName()
            goto L4d
        L4c:
            r9 = r11
        L4d:
            r7.t(r9)
        L50:
            java.lang.String r9 = (java.lang.String) r9
            r7.J()
            r2.getTitle()
            r2.getId()
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            r12 = -842297737(0xffffffffcdcb8e77, float:-4.2688893E8)
            r7.P(r12)
            z0.E1 r12 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29972b
            java.lang.Object r13 = r7.y(r12)
            android.content.Context r13 = (android.content.Context) r13
            z0.E1 r14 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29976f
            java.lang.Object r14 = r7.y(r14)
            android.view.View r14 = (android.view.View) r14
            com.apple.android.music.model.CollectionItemView r15 = com.apple.android.music.mediaapi.models.MediaEntity.toCollectionItemView$default(r2, r11, r8, r11)
            boolean r16 = a(r2)
            float r11 = com.apple.android.music.library3.librarypin.l.f44712b
            O0.i$a r8 = O0.i.a.f14365a
            O0.i r0 = S.C2062f1.f(r8, r11)
            float r2 = r44.getImageAspectRatio()
            r5 = 0
            O0.i r0 = S.J0.a(r0, r2, r5)
            int r2 = r44.getContentType()
            r5 = 6
            if (r2 != r5) goto La7
            a0.g r2 = p003a0.h.f28635a
            a0.e r2 = new a0.e
            r5 = 50
            float r5 = (float) r5
            r2.<init>(r5)
            a0.g r5 = new a0.g
            r5.<init>(r2, r2, r2, r2)
            r2 = 1
            goto Lad
        La7:
            r2 = 1
            float r5 = (float) r2
            a0.g r5 = p003a0.h.a(r5)
        Lad:
            O0.i r0 = Kf.f.f(r0, r5)
            int r5 = r44.getContentType()
            r2 = 2
            if (r5 != r2) goto Lc1
            j7.a r5 = p199j7.a.BOUNDED_BOX
            java.lang.String r5 = r5.a()
        Lbe:
            r27 = r0
            goto Lc8
        Lc1:
            j7.a r5 = p199j7.a.SPECIFIC_RECTANGLE
            java.lang.String r5 = r5.a()
            goto Lbe
        Lc8:
            int r0 = r44.getContentType()
            if (r0 != r2) goto Ld4
            m1.k$a$a r0 = p252m1.InterfaceC5453k.a.f64979a
        Ld0:
            r18 = r8
            r8 = r11
            goto Ld7
        Ld4:
            m1.k$a$e r0 = p252m1.InterfaceC5453k.a.f64980b
            goto Ld0
        Ld7:
            boolean r11 = a(r44)
            r2 = -264649350(0xfffffffff039c57a, float:-2.2997385E29)
            r7.P(r2)
            boolean r2 = r7.O(r3)
            boolean r19 = r7.C(r1)
            r2 = r2 | r19
            boolean r19 = r7.C(r15)
            r2 = r2 | r19
            boolean r19 = r7.C(r14)
            r2 = r2 | r19
            r29 = r0
            java.lang.Object r0 = r7.A()
            if (r2 != 0) goto L101
            if (r0 != r10) goto L109
        L101:
            com.apple.android.music.library3.librarypin.i r0 = new com.apple.android.music.library3.librarypin.i
            r0.<init>(r3, r1, r15, r14)
            r7.t(r0)
        L109:
            r22 = r0
            oi.a r22 = (p308oi.a) r22
            r7.J()
            r20 = 0
            r23 = 15
            r19 = 0
            r21 = 0
            O0.i r0 = K.U.c(r18, r19, r20, r21, r22, r23)
            com.apple.android.music.ui.modal.X r31 = new com.apple.android.music.ui.modal.X
            r2 = r10
            r10 = 0
            r19 = r15
            r15 = 163639(0x27f37, float:2.29307E-40)
            r1 = 0
            r20 = r2
            r2 = 0
            r3 = 0
            r21 = r9
            r9 = r5
            r5 = 0
            r7 = 0
            r39 = r12
            r40 = r13
            r41 = r14
            r42 = r19
            r37 = r20
            r38 = r21
            r4 = r27
            r13 = r29
            r14 = r44
            r12 = r0
            r0 = r31
            r0.<init>(r1, r2, r3, r4, r5, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            r0 = -264640511(0xfffffffff039e801, float:-2.301408E29)
            r7 = r51
            r7.P(r0)
            r6 = r47
            boolean r0 = r7.O(r6)
            r8 = r42
            boolean r1 = r7.C(r8)
            r0 = r0 | r1
            r13 = r40
            boolean r1 = r7.C(r13)
            r0 = r0 | r1
            r9 = r41
            boolean r1 = r7.C(r9)
            r0 = r0 | r1
            java.lang.Object r1 = r7.A()
            r10 = r37
            if (r0 != 0) goto L175
            if (r1 != r10) goto L17d
        L175:
            com.apple.android.music.library3.P r1 = new com.apple.android.music.library3.P
            r1.<init>(r6, r8, r13, r9)
            r7.t(r1)
        L17d:
            r4 = r1
            oi.a r4 = (p308oi.a) r4
            r7.J()
            r2 = 0
            r5 = 14
            r3 = 0
            r1 = r16
            r0 = r18
            O0.i r20 = K.U.c(r0, r1, r2, r3, r4, r5)
            r11 = r0
            java.lang.String r21 = r14.getSubtitle()
            z0.E1 r12 = Rb.n.f17010e
            java.lang.Object r0 = r7.y(r12)
            bc.g r0 = (p036bc.g) r0
            g8.a r0 = r0.f35716t
            z1.X r24 = r0.d(r7)
            if (r1 == 0) goto L1b7
            r0 = -264626602(0xfffffffff03a1e56, float:-2.3040354E29)
            r7.P(r0)
            r0 = 2131099777(0x7f060081, float:1.7811917E38)
        L1ad:
            long r0 = p411u1.a.a(r7, r0)
            r7.J()
            r22 = r0
            goto L1c1
        L1b7:
            r0 = -264625230(0xfffffffff03a23b2, float:-2.3042946E29)
            r7.P(r0)
            r0 = 2131100716(0x7f06042c, float:1.7813821E38)
            goto L1ad
        L1c1:
            com.apple.android.music.ui.modal.c0 r34 = new com.apple.android.music.ui.modal.c0
            r25 = 1
            r26 = 80
            r19 = r34
            r19.<init>(r20, r21, r22, r24, r25, r26)
            java.lang.String r17 = r14.getTitle()
            z0.E1 r13 = Rb.n.f17009d
            java.lang.Object r0 = r7.y(r13)
            bc.a r0 = (p036bc.a) r0
            long r0 = r0.f35667z
            java.lang.Object r2 = r7.y(r12)
            bc.g r2 = (p036bc.g) r2
            g8.a r2 = r2.f35709m
            z1.X r20 = r2.d(r7)
            com.apple.android.music.ui.modal.c0 r15 = new com.apple.android.music.ui.modal.c0
            r16 = 0
            r22 = 81
            r21 = 2
            r18 = r0
            r15.<init>(r16, r17, r18, r20, r21, r22)
            r0 = -264613877(0xfffffffff03a500b, float:-2.3064391E29)
            r7.P(r0)
            boolean r0 = r7.O(r6)
            r1 = r46
            boolean r2 = r7.C(r1)
            r0 = r0 | r2
            boolean r2 = r7.C(r8)
            r0 = r0 | r2
            boolean r2 = r7.C(r9)
            r0 = r0 | r2
            java.lang.Object r2 = r7.A()
            if (r0 != 0) goto L219
            if (r2 != r10) goto L217
            goto L219
        L217:
            r3 = r6
            goto L228
        L219:
            com.apple.android.music.collection.mediaapi.fragment.q1 r0 = new com.apple.android.music.collection.mediaapi.fragment.q1
            r5 = 1
            r2 = r1
            r1 = r6
            r3 = r8
            r4 = r9
            r0.<init>(r1, r2, r3, r4, r5)
            r3 = r1
            r7.t(r0)
            r2 = r0
        L228:
            r35 = r2
            oi.a r35 = (p308oi.a) r35
            r7.J()
            com.apple.android.music.ui.modal.b1 r30 = new com.apple.android.music.ui.modal.b1
            r36 = 4
            r33 = 0
            r32 = r15
            r30.<init>(r31, r32, r33, r34, r35, r36)
            r8 = r30
            r7.J()
            r0 = -1450990827(0xffffffffa983a315, float:-5.845859E-14)
            r7.P(r0)
            java.lang.String r0 = r14.getId()
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            r1 = 1633205371(0x6158bc7b, float:2.4987989E20)
            r7.P(r1)
            boolean r1 = r7.C(r14)
            java.lang.Object r2 = r7.A()
            if (r1 != 0) goto L25f
            if (r2 != r10) goto L268
        L25f:
            E5.a r2 = new E5.a
            r1 = 5
            r2.<init>(r14, r1)
            r7.t(r2)
        L268:
            oi.a r2 = (p308oi.a) r2
            r7.J()
            r1 = 0
            java.lang.Object r0 = L0.d.d(r0, r2, r7, r1)
            r5 = r0
            z0.r0 r5 = (p506z0.InterfaceC6996r0) r5
            com.apple.android.music.ui.modal.Z r15 = new com.apple.android.music.ui.modal.Z
            com.apple.android.music.ui.modal.X r16 = new com.apple.android.music.ui.modal.X
            r9 = 2131231954(0x7f0804d2, float:1.8080004E38)
            java.lang.Integer r17 = java.lang.Integer.valueOf(r9)
            bc.a r0 = E0.x.m(r7)
            long r0 = r0.f35667z
            float r25 = com.apple.android.music.ui.modal.H.f50686g
            r28 = 0
            r31 = 1048526(0xfffce, float:1.469298E-39)
            r18 = 0
            r19 = 0
            r20 = 0
            r24 = 0
            r23 = r25
            r25 = 0
            r26 = 0
            r27 = 0
            r29 = 0
            r30 = 0
            r21 = r0
            r16.<init>(r17, r18, r19, r20, r21, r23, r24, r25, r26, r27, r28, r29, r30, r31)
            r25 = r23
            com.apple.android.music.ui.modal.c0 r17 = new com.apple.android.music.ui.modal.c0
            z0.E1 r0 = Rb.n.f17008c
            java.lang.Object r0 = r7.y(r0)
            bc.l r0 = (p036bc.l) r0
            float r0 = r0.f35822g
            r1 = 0
            r2 = 2
            O0.i r0 = S.O0.h(r11, r0, r1, r2)
            r1 = 3
            r2 = 0
            O0.i r18 = S.C2062f1.v(r0, r2, r1)
            r0 = 2132018686(0x7f1405fe, float:1.9675686E38)
            java.lang.String r19 = O1.q.s(r7, r0)
            bc.a r4 = E0.x.m(r7)
            r34 = r9
            r37 = r10
            long r9 = r4.f35642b
            bc.g r4 = E0.x.n(r7)
            g8.a r4 = r4.l
            z1.X r22 = r4.d(r7)
            r23 = 0
            r24 = 112(0x70, float:1.57E-43)
            r20 = r9
            r17.<init>(r18, r19, r20, r22, r23, r24)
            r20 = 0
            r18 = r17
            r17 = r16
            java.lang.String r16 = "actions_title"
            r19 = 0
            r15.<init>(r16, r17, r18, r19, r20)
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            com.apple.android.music.ui.modal.X r18 = new com.apple.android.music.ui.modal.X
            java.lang.Integer r19 = java.lang.Integer.valueOf(r34)
            bc.a r4 = E0.x.m(r7)
            long r0 = r4.f35667z
            r30 = 0
            r33 = 1048526(0xfffce, float:1.469298E-39)
            r20 = 0
            r21 = 0
            r22 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            r29 = 0
            r31 = 0
            r32 = 0
            r23 = r0
            r18.<init>(r19, r20, r21, r22, r23, r25, r26, r27, r28, r29, r30, r31, r32, r33)
            com.apple.android.music.ui.modal.c0 r26 = new com.apple.android.music.ui.modal.c0
            r10 = 3
            O0.i r27 = S.C2062f1.v(r11, r2, r10)
            r0 = 453454389(0x1b072a35, float:1.1180576E-22)
            r7.P(r0)
            r0 = 2138109191(0x7f70f507, float:3.2028697E38)
            r7.P(r0)
            java.lang.Object r0 = r7.A()
            r1 = r37
            if (r0 != r1) goto L34a
            java.lang.Class<com.apple.android.music.library3.librarypin.o> r0 = com.apple.android.music.library3.librarypin.o.class
            java.lang.reflect.Method r0 = r0.getEnclosingMethod()
            if (r0 == 0) goto L346
            java.lang.String r0 = r0.getName()
            goto L347
        L346:
            r0 = r2
        L347:
            r7.t(r0)
        L34a:
            java.lang.String r0 = (java.lang.String) r0
            r7.J()
            r14.getContentType()
            int r0 = r14.getContentType()
            r4 = 36
            if (r0 == r4) goto L3c1
            switch(r0) {
                case 1: goto L3c1;
                case 2: goto L3ad;
                case 3: goto L399;
                case 4: goto L385;
                case 5: goto L399;
                case 6: goto L36f;
                default: goto L35d;
            }
        L35d:
            r0 = 1857745839(0x6ebaf3af, float:2.8929404E28)
            r7.P(r0)
            r7.J()
            r14.getContentType()
            r7.J()
            r28 = r2
            goto L3d5
        L36f:
            r0 = 1857373126(0x6eb543c6, float:2.804936E28)
            r7.P(r0)
            r0 = 2132018690(0x7f140602, float:1.9675694E38)
            java.lang.String r0 = O1.q.s(r7, r0)
            r7.J()
            r7.J()
        L382:
            r28 = r0
            goto L3d5
        L385:
            r0 = 1857253156(0x6eb36f24, float:2.7766089E28)
            r7.P(r0)
            r0 = 2132018692(0x7f140604, float:1.9675698E38)
            java.lang.String r0 = O1.q.s(r7, r0)
            r7.J()
            r7.J()
            goto L382
        L399:
            r0 = 1857134023(0x6eb19dc7, float:2.7484794E28)
            r7.P(r0)
            r0 = 2132018689(0x7f140601, float:1.9675692E38)
            java.lang.String r0 = O1.q.s(r7, r0)
            r7.J()
            r7.J()
            goto L382
        L3ad:
            r0 = 1857634177(0x6eb93f81, float:2.866575E28)
            r7.P(r0)
            r0 = 2132018691(0x7f140603, float:1.9675696E38)
            java.lang.String r0 = O1.q.s(r7, r0)
            r7.J()
            r7.J()
            goto L382
        L3c1:
            r0 = 1857518888(0x6eb77d28, float:2.839353E28)
            r7.P(r0)
            r0 = 2132018693(0x7f140605, float:1.96757E38)
            java.lang.String r0 = O1.q.s(r7, r0)
            r7.J()
            r7.J()
            goto L382
        L3d5:
            bc.g r0 = E0.x.n(r7)
            g8.a r0 = r0.l
            z1.X r31 = r0.d(r7)
            r29 = 0
            r33 = 116(0x74, float:1.63E-43)
            r32 = 0
            r26.<init>(r27, r28, r29, r31, r32, r33)
            r0 = 1633256812(0x6159856c, float:2.5078485E20)
            r7.P(r0)
            boolean r0 = r7.O(r5)
            r2 = r45
            boolean r19 = r7.C(r2)
            r0 = r0 | r19
            boolean r19 = r7.C(r14)
            r0 = r0 | r19
            boolean r19 = r7.O(r3)
            r0 = r0 | r19
            r4 = r50
            boolean r20 = r7.C(r4)
            r0 = r0 | r20
            java.lang.Object r10 = r7.A()
            if (r0 != 0) goto L41e
            if (r10 != r1) goto L417
            goto L41e
        L417:
            r0 = r10
            r6 = 3
            r10 = r1
            r1 = r2
            r2 = r14
            r14 = 0
            goto L42b
        L41e:
            com.apple.android.music.library3.librarypin.f r0 = new com.apple.android.music.library3.librarypin.f
            r10 = r1
            r1 = r2
            r2 = r14
            r6 = 3
            r14 = 0
            r0.<init>(r1, r2, r3, r4, r5)
            r7.t(r0)
        L42b:
            r20 = r0
            oi.a r20 = (p308oi.a) r20
            r7.J()
            com.apple.android.music.ui.modal.Z r16 = new com.apple.android.music.ui.modal.Z
            java.lang.String r17 = "go_to_entity_page_action"
            r21 = 3
            r19 = r26
            r16.<init>(r17, r18, r19, r20, r21)
            r0 = r16
            r9.add(r0)
            com.apple.android.music.ui.modal.X r18 = new com.apple.android.music.ui.modal.X
            java.lang.Integer r19 = java.lang.Integer.valueOf(r34)
            bc.a r0 = E0.x.m(r7)
            long r6 = r0.f35667z
            r30 = 0
            r33 = 1048526(0xfffce, float:1.469298E-39)
            r20 = 0
            r21 = 0
            r22 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            r29 = 0
            r31 = 0
            r32 = 0
            r23 = r6
            r18.<init>(r19, r20, r21, r22, r23, r25, r26, r27, r28, r29, r30, r31, r32, r33)
            com.apple.android.music.ui.modal.c0 r26 = new com.apple.android.music.ui.modal.c0
            r6 = 3
            O0.i r27 = S.C2062f1.v(r11, r14, r6)
            r0 = 2132019153(0x7f1407d1, float:1.9676633E38)
            r7 = r51
            java.lang.String r28 = O1.q.s(r7, r0)
            bc.g r0 = E0.x.n(r7)
            g8.a r0 = r0.l
            z1.X r31 = r0.d(r7)
            r29 = 0
            r33 = 116(0x74, float:1.63E-43)
            r32 = 0
            r26.<init>(r27, r28, r29, r31, r32, r33)
            r0 = 1633308408(0x615a4ef8, float:2.5169253E20)
            r7.P(r0)
            boolean r0 = r7.O(r5)
            boolean r6 = r7.C(r1)
            r0 = r0 | r6
            boolean r6 = r7.C(r2)
            r0 = r0 | r6
            boolean r6 = r7.O(r3)
            r0 = r0 | r6
            boolean r6 = r7.C(r4)
            r0 = r0 | r6
            java.lang.Object r6 = r7.A()
            if (r0 != 0) goto L4b3
            if (r6 != r10) goto L4bc
        L4b3:
            com.apple.android.music.library3.librarypin.g r0 = new com.apple.android.music.library3.librarypin.g
            r0.<init>(r1, r2, r3, r4, r5)
            r7.t(r0)
            r6 = r0
        L4bc:
            r20 = r6
            oi.a r20 = (p308oi.a) r20
            r7.J()
            com.apple.android.music.ui.modal.Z r16 = new com.apple.android.music.ui.modal.Z
            java.lang.String r17 = "play_action"
            r21 = 1
            r19 = r26
            r16.<init>(r17, r18, r19, r20, r21)
            r0 = r16
            r9.add(r0)
            boolean r0 = com.apple.android.music.library3.librarypin.LibraryPinKt.f(r2)
            if (r0 == 0) goto L56f
            com.apple.android.music.ui.modal.X r18 = new com.apple.android.music.ui.modal.X
            java.lang.Integer r19 = java.lang.Integer.valueOf(r34)
            bc.a r0 = E0.x.m(r7)
            r6 = r15
            long r14 = r0.f35667z
            r30 = 0
            r33 = 1048526(0xfffce, float:1.469298E-39)
            r20 = 0
            r21 = 0
            r22 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            r29 = 0
            r31 = 0
            r32 = 0
            r23 = r14
            r18.<init>(r19, r20, r21, r22, r23, r25, r26, r27, r28, r29, r30, r31, r32, r33)
            com.apple.android.music.ui.modal.c0 r26 = new com.apple.android.music.ui.modal.c0
            r0 = 3
            r14 = 0
            O0.i r27 = S.C2062f1.v(r11, r14, r0)
            r0 = 2132019726(0x7f140a0e, float:1.9677795E38)
            java.lang.String r28 = O1.q.s(r7, r0)
            bc.g r0 = E0.x.n(r7)
            g8.a r0 = r0.l
            z1.X r31 = r0.d(r7)
            r29 = 0
            r33 = 116(0x74, float:1.63E-43)
            r32 = 0
            r26.<init>(r27, r28, r29, r31, r32, r33)
            r0 = 1633359847(0x615b17e7, float:2.5259746E20)
            r7.P(r0)
            boolean r0 = r7.O(r5)
            boolean r14 = r7.C(r1)
            r0 = r0 | r14
            boolean r14 = r7.C(r2)
            r0 = r0 | r14
            boolean r14 = r7.O(r3)
            r0 = r0 | r14
            boolean r14 = r7.C(r4)
            r0 = r0 | r14
            java.lang.Object r14 = r7.A()
            if (r0 != 0) goto L54e
            if (r14 != r10) goto L54b
            goto L54e
        L54b:
            r0 = r14
            r14 = r4
            goto L557
        L54e:
            com.apple.android.music.library3.librarypin.h r0 = new com.apple.android.music.library3.librarypin.h
            r0.<init>(r1, r2, r3, r4, r5)
            r14 = r4
            r7.t(r0)
        L557:
            r20 = r0
            oi.a r20 = (p308oi.a) r20
            r7.J()
            com.apple.android.music.ui.modal.Z r16 = new com.apple.android.music.ui.modal.Z
            java.lang.String r17 = "shuffle_action"
            r21 = 2
            r19 = r26
            r16.<init>(r17, r18, r19, r20, r21)
            r0 = r16
            r9.add(r0)
            goto L571
        L56f:
            r14 = r4
            r6 = r15
        L571:
            com.apple.android.music.ui.modal.K r0 = new com.apple.android.music.ui.modal.K
            int r1 = r5.p()
            r15 = r6
            r4 = 1
            r0.<init>(r9, r4, r1, r15)
            com.apple.android.music.ui.modal.K[] r0 = new com.apple.android.music.ui.modal.K[]{r0}
            java.util.ArrayList r0 = p042bi.o.v(r0)
            r7.J()
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            com.apple.android.music.ui.modal.X r17 = new com.apple.android.music.ui.modal.X
            r1 = 2131231537(0x7f080331, float:1.8079158E38)
            java.lang.Integer r19 = java.lang.Integer.valueOf(r1)
            bc.a r1 = E0.x.m(r7)
            long r4 = r1.f35667z
            r31 = 0
            r32 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            r29 = 0
            r30 = 0
            r33 = 1048526(0xfffce, float:1.469298E-39)
            r23 = r4
            r18 = r17
            r18.<init>(r19, r20, r21, r22, r23, r25, r26, r27, r28, r29, r30, r31, r32, r33)
            com.apple.android.music.ui.modal.c0 r26 = new com.apple.android.music.ui.modal.c0
            r1 = 0
            r4 = 3
            O0.i r27 = S.C2062f1.v(r11, r1, r4)
            r1 = 2132018686(0x7f1405fe, float:1.9675686E38)
            java.lang.String r28 = O1.q.s(r7, r1)
            bc.g r1 = E0.x.n(r7)
            g8.a r1 = r1.l
            z1.X r31 = r1.d(r7)
            r29 = 0
            r32 = 0
            r33 = 116(0x74, float:1.63E-43)
            r26.<init>(r27, r28, r29, r31, r32, r33)
            r1 = -766141314(0xffffffffd2559c7e, float:-2.2936338E11)
            r7.P(r1)
            boolean r1 = r7.C(r0)
            boolean r4 = r7.C(r8)
            r1 = r1 | r4
            r5 = r49
            boolean r4 = r7.O(r5)
            r1 = r1 | r4
            java.lang.Object r4 = r7.A()
            if (r1 != 0) goto L5f9
            if (r4 != r10) goto L602
        L5f9:
            Sb.v4 r4 = new Sb.v4
            r1 = 1
            r4.<init>(r0, r8, r5, r1)
            r7.t(r4)
        L602:
            r19 = r4
            oi.a r19 = (p308oi.a) r19
            r7.J()
            com.apple.android.music.ui.modal.Z r15 = new com.apple.android.music.ui.modal.Z
            r20 = 0
            java.lang.String r16 = "pin_actions_main_item"
            r18 = r26
            r15.<init>(r16, r17, r18, r19, r20)
            r6.add(r15)
            com.apple.android.music.library.model.LibraryState r4 = r45.getCurrentLibraryState()
            r0 = 2131191675(0x7f07677b, float:1.7998308E38)
            r7.P(r0)
            r9 = r39
            java.lang.Object r0 = r7.y(r9)
            android.content.Context r0 = (android.content.Context) r0
            java.util.ArrayList r15 = new java.util.ArrayList
            r15.<init>()
            com.apple.android.music.ui.modal.X r18 = new com.apple.android.music.ui.modal.X
            r1 = 2131231546(0x7f08033a, float:1.8079176E38)
            java.lang.Integer r19 = java.lang.Integer.valueOf(r1)
            java.lang.Object r1 = r7.y(r13)
            bc.a r1 = (p036bc.a) r1
            r36 = r6
            long r5 = r1.f35667z
            r30 = 0
            r33 = 1048526(0xfffce, float:1.469298E-39)
            r20 = 0
            r21 = 0
            r22 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            r29 = 0
            r31 = 0
            r32 = 0
            r23 = r5
            r18.<init>(r19, r20, r21, r22, r23, r25, r26, r27, r28, r29, r30, r31, r32, r33)
            com.apple.android.music.ui.modal.c0 r26 = new com.apple.android.music.ui.modal.c0
            r1 = 0
            r6 = 3
            O0.i r27 = S.C2062f1.v(r11, r1, r6)
            r1 = 2132018694(0x7f140606, float:1.9675702E38)
            java.lang.String r28 = O1.q.s(r7, r1)
            java.lang.Object r1 = r7.y(r12)
            bc.g r1 = (p036bc.g) r1
            g8.a r1 = r1.l
            z1.X r31 = r1.d(r7)
            r29 = 0
            r33 = 116(0x74, float:1.63E-43)
            r32 = 0
            r26.<init>(r27, r28, r29, r31, r32, r33)
            r1 = 1067575020(0x3fa1e6ec, float:1.2648597)
            r7.P(r1)
            boolean r1 = r7.O(r3)
            boolean r5 = r7.C(r2)
            r1 = r1 | r5
            boolean r5 = r7.C(r0)
            r1 = r1 | r5
            boolean r5 = r7.O(r4)
            r1 = r1 | r5
            r5 = r46
            boolean r6 = r7.C(r5)
            r1 = r1 | r6
            java.lang.Object r6 = r7.A()
            if (r1 != 0) goto L6a9
            if (r6 != r10) goto L6ab
        L6a9:
            r3 = r0
            goto L6ad
        L6ab:
            r1 = r0
            goto L6bd
        L6ad:
            com.apple.android.music.library3.librarypin.a r0 = new com.apple.android.music.library3.librarypin.a
            r1 = r47
            r0.<init>(r1, r2, r3, r4, r5)
            r43 = r3
            r3 = r1
            r1 = r43
            r7.t(r0)
            r6 = r0
        L6bd:
            r20 = r6
            oi.a r20 = (p308oi.a) r20
            r7.J()
            com.apple.android.music.ui.modal.Z r16 = new com.apple.android.music.ui.modal.Z
            r21 = 0
            java.lang.String r17 = "play_item_id"
            r19 = r26
            r16.<init>(r17, r18, r19, r20, r21)
            r0 = r16
            r15.add(r0)
            boolean r0 = com.apple.android.music.library3.librarypin.LibraryPinKt.f(r2)
            if (r0 == 0) goto L76b
            com.apple.android.music.ui.modal.X r18 = new com.apple.android.music.ui.modal.X
            r0 = 2131231554(0x7f080342, float:1.8079192E38)
            java.lang.Integer r19 = java.lang.Integer.valueOf(r0)
            java.lang.Object r0 = r7.y(r13)
            bc.a r0 = (p036bc.a) r0
            long r5 = r0.f35667z
            r30 = 0
            r33 = 1048526(0xfffce, float:1.469298E-39)
            r20 = 0
            r21 = 0
            r22 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            r29 = 0
            r31 = 0
            r32 = 0
            r23 = r5
            r18.<init>(r19, r20, r21, r22, r23, r25, r26, r27, r28, r29, r30, r31, r32, r33)
            com.apple.android.music.ui.modal.c0 r26 = new com.apple.android.music.ui.modal.c0
            r0 = 0
            r6 = 3
            O0.i r27 = S.C2062f1.v(r11, r0, r6)
            r0 = 2132018696(0x7f140608, float:1.9675706E38)
            java.lang.String r28 = O1.q.s(r7, r0)
            java.lang.Object r0 = r7.y(r12)
            bc.g r0 = (p036bc.g) r0
            g8.a r0 = r0.l
            z1.X r31 = r0.d(r7)
            r29 = 0
            r33 = 116(0x74, float:1.63E-43)
            r32 = 0
            r26.<init>(r27, r28, r29, r31, r32, r33)
            r0 = 1067611868(0x3fa276dc, float:1.2692523)
            r7.P(r0)
            boolean r0 = r7.O(r3)
            boolean r5 = r7.C(r2)
            r0 = r0 | r5
            boolean r5 = r7.C(r1)
            r0 = r0 | r5
            boolean r5 = r7.O(r4)
            r0 = r0 | r5
            java.lang.Object r5 = r7.A()
            if (r0 != 0) goto L74c
            if (r5 != r10) goto L754
        L74c:
            com.apple.android.music.library3.librarypin.b r5 = new com.apple.android.music.library3.librarypin.b
            r5.<init>(r3, r2, r1, r4)
            r7.t(r5)
        L754:
            r20 = r5
            oi.a r20 = (p308oi.a) r20
            r7.J()
            com.apple.android.music.ui.modal.Z r16 = new com.apple.android.music.ui.modal.Z
            r21 = 0
            java.lang.String r17 = "shuffle_item_id"
            r19 = r26
            r16.<init>(r17, r18, r19, r20, r21)
            r0 = r16
            r15.add(r0)
        L76b:
            com.apple.android.music.ui.modal.K r6 = new com.apple.android.music.ui.modal.K
            r0 = 14
            r6.<init>(r0, r15)
            r7.J()
            com.apple.android.music.library.model.LibraryState r1 = r45.getCurrentLibraryState()
            r4 = 2039242990(0x798c60ee, float:9.111094E34)
            r7.P(r4)
            java.lang.Object r4 = r7.y(r9)
            android.content.Context r4 = (android.content.Context) r4
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            int r5 = r2.getContentType()
            r15 = 6
            if (r5 == r15) goto L8df
            com.apple.android.music.ui.modal.X r18 = new com.apple.android.music.ui.modal.X
            java.lang.Integer r19 = java.lang.Integer.valueOf(r34)
            java.lang.Object r5 = r7.y(r13)
            bc.a r5 = (p036bc.a) r5
            r45 = r1
            long r0 = r5.f35667z
            float r5 = com.apple.android.music.ui.modal.H.f50680a
            r30 = 0
            r33 = 1048526(0xfffce, float:1.469298E-39)
            r20 = 0
            r21 = 0
            r22 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            r29 = 0
            r31 = 0
            r32 = 0
            r23 = r0
            r18.<init>(r19, r20, r21, r22, r23, r25, r26, r27, r28, r29, r30, r31, r32, r33)
            com.apple.android.music.ui.modal.c0 r26 = new com.apple.android.music.ui.modal.c0
            r0 = 3
            r1 = 0
            O0.i r27 = S.C2062f1.v(r11, r1, r0)
            r0 = 2132019160(0x7f1407d8, float:1.9676647E38)
            java.lang.String r28 = O1.q.s(r7, r0)
            java.lang.Object r0 = r7.y(r12)
            bc.g r0 = (p036bc.g) r0
            g8.a r0 = r0.l
            z1.X r31 = r0.d(r7)
            r29 = 0
            r33 = 116(0x74, float:1.63E-43)
            r32 = 0
            r26.<init>(r27, r28, r29, r31, r32, r33)
            r0 = -1132985932(0xffffffffbc7801b4, float:-0.015137125)
            r7.P(r0)
            boolean r0 = r7.C(r2)
            boolean r1 = r7.C(r4)
            r0 = r0 | r1
            r1 = r45
            boolean r5 = r7.O(r1)
            r0 = r0 | r5
            boolean r5 = r7.C(r14)
            r0 = r0 | r5
            boolean r5 = r7.O(r3)
            r0 = r0 | r5
            java.lang.Object r5 = r7.A()
            if (r0 != 0) goto L812
            if (r5 != r10) goto L80c
            goto L812
        L80c:
            r0 = r5
            r5 = r4
            r4 = r14
            r14 = 14
            goto L828
        L812:
            com.apple.android.music.library3.librarypin.d r0 = new com.apple.android.music.library3.librarypin.d
            r5 = r3
            r3 = r1
            r1 = r2
            r2 = r4
            r4 = r14
            r14 = 14
            r0.<init>(r1, r2, r3, r4, r5)
            r43 = r2
            r2 = r1
            r1 = r3
            r3 = r5
            r5 = r43
            r7.t(r0)
        L828:
            r20 = r0
            oi.a r20 = (p308oi.a) r20
            r7.J()
            com.apple.android.music.ui.modal.Z r16 = new com.apple.android.music.ui.modal.Z
            r21 = 0
            java.lang.String r17 = "play_next"
            r19 = r26
            r16.<init>(r17, r18, r19, r20, r21)
            r0 = r16
            r9.add(r0)
            com.apple.android.music.ui.modal.X r17 = new com.apple.android.music.ui.modal.X
            r0 = 2131231944(0x7f0804c8, float:1.8079983E38)
            java.lang.Integer r19 = java.lang.Integer.valueOf(r0)
            java.lang.Object r0 = r7.y(r13)
            bc.a r0 = (p036bc.a) r0
            long r14 = r0.f35667z
            r30 = 0
            r33 = 1048526(0xfffce, float:1.469298E-39)
            r20 = 0
            r21 = 0
            r22 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            r29 = 0
            r31 = 0
            r32 = 0
            r23 = r14
            r18 = r17
            r18.<init>(r19, r20, r21, r22, r23, r25, r26, r27, r28, r29, r30, r31, r32, r33)
            com.apple.android.music.ui.modal.c0 r26 = new com.apple.android.music.ui.modal.c0
            r0 = 3
            r14 = 0
            O0.i r27 = S.C2062f1.v(r11, r14, r0)
            r0 = 2132018695(0x7f140607, float:1.9675704E38)
            java.lang.String r28 = O1.q.s(r7, r0)
            java.lang.Object r0 = r7.y(r12)
            bc.g r0 = (p036bc.g) r0
            g8.a r0 = r0.l
            z1.X r31 = r0.d(r7)
            r29 = 0
            r33 = 116(0x74, float:1.63E-43)
            r32 = 0
            r26.<init>(r27, r28, r29, r31, r32, r33)
            r0 = -1132933563(0xffffffffbc78ce45, float:-0.015185897)
            r7.P(r0)
            boolean r0 = r7.C(r2)
            boolean r14 = r7.C(r5)
            r0 = r0 | r14
            boolean r14 = r7.O(r1)
            r0 = r0 | r14
            boolean r14 = r7.C(r4)
            r0 = r0 | r14
            boolean r14 = r7.O(r3)
            r0 = r0 | r14
            java.lang.Object r14 = r7.A()
            if (r0 != 0) goto L8b8
            if (r14 != r10) goto L8ca
        L8b8:
            com.apple.android.music.library3.librarypin.e r0 = new com.apple.android.music.library3.librarypin.e
            r43 = r3
            r3 = r1
            r1 = r2
            r2 = r5
            r5 = r43
            r0.<init>(r1, r2, r3, r4, r5)
            r2 = r1
            r3 = r5
            r7.t(r0)
            r14 = r0
        L8ca:
            r19 = r14
            oi.a r19 = (p308oi.a) r19
            r7.J()
            com.apple.android.music.ui.modal.Z r15 = new com.apple.android.music.ui.modal.Z
            r20 = 0
            java.lang.String r16 = "play_after"
            r18 = r26
            r15.<init>(r16, r17, r18, r19, r20)
            r9.add(r15)
        L8df:
            com.apple.android.music.ui.modal.K r0 = new com.apple.android.music.ui.modal.K
            r1 = 12
            r0.<init>(r1, r9)
            r7.J()
            r4 = -1984500767(0xffffffff89b6ebe1, float:-4.4036726E-33)
            r7.P(r4)
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            com.apple.android.music.ui.modal.X r16 = new com.apple.android.music.ui.modal.X
            r5 = 2131231545(0x7f080339, float:1.8079174E38)
            java.lang.Integer r19 = java.lang.Integer.valueOf(r5)
            java.lang.Object r5 = r7.y(r13)
            bc.a r5 = (p036bc.a) r5
            long r13 = r5.f35667z
            r30 = 0
            r33 = 1048526(0xfffce, float:1.469298E-39)
            r20 = 0
            r21 = 0
            r22 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            r29 = 0
            r31 = 0
            r32 = 0
            r23 = r13
            r18 = r16
            r18.<init>(r19, r20, r21, r22, r23, r25, r26, r27, r28, r29, r30, r31, r32, r33)
            com.apple.android.music.ui.modal.c0 r17 = new com.apple.android.music.ui.modal.c0
            r5 = 3
            r14 = 0
            O0.i r18 = S.C2062f1.v(r11, r14, r5)
            r5 = 1452097552(0x568d4010, float:7.765314E13)
            r7.P(r5)
            int r5 = r2.getContentType()
            r9 = 36
            if (r5 == r9) goto L96a
            switch(r5) {
                case 1: goto L96a;
                case 2: goto L963;
                case 3: goto L95c;
                case 4: goto L955;
                case 5: goto L95c;
                case 6: goto L948;
                default: goto L93c;
            }
        L93c:
            r5 = -1833954865(0xffffffff92b011cf, float:-1.1111552E-27)
            r7.P(r5)
            r7.J()
            r19 = r14
            goto L971
        L948:
            r5 = 356469747(0x153f4bf3, float:3.8632056E-26)
            r9 = 2132020090(0x7f140b7a, float:1.9678533E38)
        L94e:
            java.lang.String r11 = C3.C0993k.b(r7, r5, r9, r7)
            r19 = r11
            goto L971
        L955:
            r5 = 356475221(0x153f6155, float:3.8648924E-26)
            r9 = 2132020091(0x7f140b7b, float:1.9678535E38)
            goto L94e
        L95c:
            r5 = 356472978(0x153f5892, float:3.8642012E-26)
            r9 = 2132020089(0x7f140b79, float:1.9678531E38)
            goto L94e
        L963:
            r5 = 356480498(0x153f75f2, float:3.8665185E-26)
            r9 = 2132020093(0x7f140b7d, float:1.967854E38)
            goto L94e
        L96a:
            r5 = 356478385(0x153f6db1, float:3.8658674E-26)
            r9 = 2132020092(0x7f140b7c, float:1.9678537E38)
            goto L94e
        L971:
            r7.J()
            java.lang.Object r5 = r7.y(r12)
            bc.g r5 = (p036bc.g) r5
            g8.a r5 = r5.l
            z1.X r22 = r5.d(r7)
            r23 = 0
            r24 = 116(0x74, float:1.63E-43)
            r20 = 0
            r17.<init>(r18, r19, r20, r22, r23, r24)
            r5 = 48936114(0x2eab4b2, float:3.4486924E-37)
            r7.P(r5)
            boolean r5 = r7.O(r3)
            r9 = r48
            boolean r11 = r7.O(r9)
            r5 = r5 | r11
            boolean r11 = r7.C(r2)
            r5 = r5 | r11
            java.lang.Object r11 = r7.A()
            if (r5 != 0) goto L9a7
            if (r11 != r10) goto L9af
        L9a7:
            com.apple.android.music.library3.librarypin.c r11 = new com.apple.android.music.library3.librarypin.c
            r11.<init>(r3, r9, r2)
            r7.t(r11)
        L9af:
            r18 = r11
            oi.a r18 = (p308oi.a) r18
            r7.J()
            com.apple.android.music.ui.modal.Z r14 = new com.apple.android.music.ui.modal.Z
            r19 = 0
            java.lang.String r15 = "unpin_item"
            r14.<init>(r15, r16, r17, r18, r19)
            r4.add(r14)
            com.apple.android.music.ui.modal.K r2 = new com.apple.android.music.ui.modal.K
            r14 = 14
            r2.<init>(r14, r4)
            r7.J()
            r3 = r38
            r3.add(r6)
            r3.add(r0)
            com.apple.android.music.ui.modal.K r0 = new com.apple.android.music.ui.modal.K
            r4 = r36
            r0.<init>(r1, r4)
            r3.add(r0)
            r3.add(r2)
            com.apple.android.music.ui.modal.y0 r0 = new com.apple.android.music.ui.modal.y0
            r0.<init>(r3)
            com.apple.android.music.ui.modal.O0 r1 = new com.apple.android.music.ui.modal.O0
            bi.x r2 = p042bi.x.f36258a
            r3 = 20
            r4 = 0
            r46 = r0
            r44 = r1
            r45 = r2
            r49 = r3
            r47 = r4
            r48 = r8
            r44.<init>(r45, r46, r47, r48, r49)
            r0 = r44
            r7.J()
            return r0
    }
}
