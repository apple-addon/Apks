package com.apple.android.music.ui.modal;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class ContextMenuImageKt {
    public static final void a(com.apple.android.music.ui.modal.X r22, p506z0.InterfaceC6988n r23, int r24) {
            r0 = r22
            java.lang.String r2 = "contextMenuImageState"
            kotlin.jvm.internal.l.g(r0, r2)
            r2 = 1882013202(0x702d3e12, float:2.1446378E29)
            r3 = r23
            z0.q r8 = r3.i(r2)
            boolean r2 = r8.C(r0)
            r3 = 2
            if (r2 == 0) goto L19
            r2 = 4
            goto L1a
        L19:
            r2 = r3
        L1a:
            r2 = r24 | r2
            r2 = r2 & 3
            if (r2 != r3) goto L2c
            boolean r2 = r8.j()
            if (r2 != 0) goto L27
            goto L2c
        L27:
            r8.I()
            goto L251
        L2c:
            r2 = 0
            java.lang.Integer r3 = r0.f50809a
            O0.i r4 = r0.f50812d
            if (r3 == 0) goto L8b
            r5 = -1002335417(0xffffffffc4419347, float:-774.3012)
            r8.P(r5)
            z0.E1 r5 = p312p1.C5675o0.f67966h
            java.lang.Object r5 = r8.y(r5)
            O1.c r5 = (O1.c) r5
            float r5 = r5.y1()
            float r6 = r0.f50814f
            float r6 = r6 * r5
            O0.i r4 = S.C2062f1.n(r4, r6)
            java.lang.Float r5 = r0.f50817i
            if (r5 == 0) goto L58
            float r5 = r5.floatValue()
            O0.i r4 = S.J0.a(r4, r5, r2)
        L58:
            r5 = r4
            int r3 = r3.intValue()
            Z0.c r3 = p411u1.c.a(r3, r8, r2)
            r4 = -447957470(0xffffffffe54cb622, float:-6.0420157E22)
            r8.P(r4)
            long r6 = V0.C2558y.f23311i
            long r9 = r0.f50813e
            boolean r4 = V0.C2558y.c(r9, r6)
            if (r4 == 0) goto L7b
            z0.E1 r4 = Rb.n.f17009d
            java.lang.Object r4 = r8.y(r4)
            bc.a r4 = (p036bc.a) r4
            long r9 = r4.f35623J
        L7b:
            r6 = r9
            r8.Y(r2)
            r10 = 0
            r4 = 0
            r9 = 8
            p446w0.R1.b(r3, r4, r5, r6, r8, r9, r10)
            r8.Y(r2)
            goto L251
        L8b:
            m1.k$a$e r3 = p252m1.InterfaceC5453k.a.f64980b
            java.lang.String r5 = r0.f50810b
            r6 = 1
            r7 = 0
            java.lang.String r9 = r0.f50816h
            m1.k r10 = r0.f50820m
            if (r5 == 0) goto Ld8
            r11 = -1001464038(0xffffffffc44edf1a, float:-827.48596)
            r8.P(r11)
            i6.g$a r11 = new i6.g$a
            z0.E1 r12 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29972b
            java.lang.Object r12 = r8.y(r12)
            android.content.Context r12 = (android.content.Context) r12
            r11.<init>(r12)
            r11.f59616c = r5
            r11.b(r6)
            java.lang.String r5 = "coil_crop_code"
            i6.g.a.d(r11, r5, r9)
            java.lang.String r5 = "coil_file_format"
            i6.g.a.d(r11, r5, r7)
            i6.g r5 = r11.a()
            float r6 = com.apple.android.music.ui.modal.Y.f50828a
            O0.i r4 = S.C2062f1.n(r4, r6)
            if (r10 != 0) goto Lc7
            r6 = r3
            goto Lc8
        Lc7:
            r6 = r10
        Lc8:
            r7 = 0
            r9 = 48
            r3 = r5
            r5 = r4
            r4 = 0
            r10 = 3752(0xea8, float:5.258E-42)
            Y5.r.b(r3, r4, r5, r6, r7, r8, r9, r10)
            r8.Y(r2)
            goto L251
        Ld8:
            java.io.File r5 = r0.f50811c
            if (r5 == 0) goto L102
            r3 = -1000628867(0xffffffffc45b9d7d, float:-878.46075)
            r8.P(r3)
            float r3 = com.apple.android.music.ui.modal.Y.f50828a
            O0.i r3 = S.C2062f1.n(r4, r3)
            m1.k$a$a r7 = p252m1.InterfaceC5453k.a.f64979a
            Y5.b r4 = Y5.s.a(r5, r8)
            r10 = r8
            r8 = 0
            r9 = 0
            r5 = r3
            r3 = r4
            r4 = 0
            r6 = 0
            r11 = 24624(0x6030, float:3.4506E-41)
            r12 = 40
            K.A0.a(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            r8 = r10
            r8.Y(r2)
            goto L251
        L102:
            r4 = -1000175399(0xffffffffc46288d9, float:-906.13824)
            r8.P(r4)
            z0.O0<androidx.lifecycle.C> r4 = p333q3.c.f69365a
            java.lang.Object r4 = r8.y(r4)
            androidx.lifecycle.C r4 = (androidx.lifecycle.C) r4
            com.apple.android.music.common.N r5 = com.apple.android.music.common.N.INSTANCE
            r5.getClass()
            com.apple.android.music.mediaapi.models.MediaEntity r11 = r0.f50821n
            java.lang.String r12 = com.apple.android.music.common.N.s(r11)
            r13 = -447899004(0xffffffffe54d9a84, float:-6.0683465E22)
            r8.P(r13)
            java.lang.Object r13 = r8.A()
            z0.n$a$a r14 = p506z0.InterfaceC6988n.a.f86081a
            if (r13 != r14) goto L130
            z0.C0 r13 = C4.f.h(r12)
            r8.t(r13)
        L130:
            z0.t0 r13 = (p506z0.InterfaceC7000t0) r13
            r8.Y(r2)
            r12 = -447896846(0xffffffffe54da2f2, float:-6.0693184E22)
            r8.P(r12)
            java.lang.Object r12 = r13.getValue()
            java.lang.String r12 = (java.lang.String) r12
            if (r12 == 0) goto L149
            int r12 = r12.length()
            if (r12 != 0) goto L184
        L149:
            if (r11 == 0) goto L14f
            com.apple.android.music.model.CollectionItemView r7 = r11.toCollectionItemView(r7, r2)
        L14f:
            if (r7 != 0) goto L152
            goto L184
        L152:
            com.apple.android.music.model.extensions.DelegatingCollectionItemView r12 = new com.apple.android.music.model.extensions.DelegatingCollectionItemView
            r12.<init>(r7)
            r5.w(r12)
            androidx.lifecycle.H r5 = r12.getLiveImageUrls()
            r7 = -1903699117(0xffffffff8e87db53, float:-3.349127E-30)
            r8.P(r7)
            java.lang.Object r7 = r8.A()
            if (r7 != r14) goto L179
            com.apple.android.music.ui.modal.W r7 = new com.apple.android.music.ui.modal.W
            r14 = 0
            r7.<init>(r13, r14)
            com.apple.android.music.ui.modal.ContextMenuImageKt$sam$androidx_lifecycle_Observer$0 r14 = new com.apple.android.music.ui.modal.ContextMenuImageKt$sam$androidx_lifecycle_Observer$0
            r14.<init>(r7)
            r8.t(r14)
            r7 = r14
        L179:
            androidx.lifecycle.K r7 = (androidx.lifecycle.K) r7
            r8.Y(r2)
            r5.observe(r4, r7)
            r12.notifyInitialImageUrl()
        L184:
            r8.Y(r2)
            java.lang.Object r4 = r13.getValue()
            java.lang.String r4 = (java.lang.String) r4
            O0.i$a r4 = O0.i.a.f14365a
            O0.e r5 = O0.c.a.f14339a
            m1.a0 r5 = S.C2076l.d(r5, r2)
            long r14 = r8.f86140T
            int r7 = java.lang.Long.hashCode(r14)
            z0.J0 r12 = r8.T()
            O0.i r4 = O0.h.c(r4, r8)
            o1.g$a r14 = p291o1.InterfaceC5563g.f66765I
            r14.getClass()
            o1.E$a r14 = p291o1.InterfaceC5563g.a.f66767b
            r8.G()
            boolean r15 = r8.f86139S
            if (r15 == 0) goto L1b5
            r8.H(r14)
            goto L1b8
        L1b5:
            r8.r()
        L1b8:
            o1.g$a$c r14 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r5, r14, r8)
            o1.g$a$e r5 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r12, r5, r8)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r7)
            o1.g$a$b r7 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r8, r5, r7)
            o1.g$a$a r5 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r8, r5)
            o1.g$a$d r5 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r4, r5, r8)
            S.q r4 = S.C2086q.f18836a
            java.lang.Object r5 = r13.getValue()
            java.lang.String r5 = (java.lang.String) r5
            if (r9 != 0) goto L1e5
            j7.a r7 = p199j7.a.SPECIFIC_RECTANGLE
            java.lang.String r9 = r7.a()
        L1e5:
            if (r10 != 0) goto L1e8
            goto L1e9
        L1e8:
            r3 = r10
        L1e9:
            if (r11 == 0) goto L1f0
            int r7 = com.apple.android.music.utils.C4170q0.c(r11)
            goto L1f3
        L1f0:
            r7 = 2131232650(0x7f08078a, float:1.8081415E38)
        L1f3:
            Z0.c r13 = p411u1.c.a(r7, r8, r2)
            r15 = 0
            r17 = 0
            r10 = r8
            r8 = r3
            O0.i r3 = r0.f50812d
            r7 = r4
            r4 = 0
            r11 = r7
            r7 = 0
            r12 = r6
            r6 = r9
            r9 = 0
            r16 = r10
            r10 = 0
            r14 = r11
            r11 = 3
            r18 = r12
            r12 = 0
            r19 = r14
            r14 = 0
            r20 = r18
            r18 = 8
            r21 = r19
            r19 = 6738(0x1a52, float:9.442E-42)
            r1 = r21
            Sb.F0.a(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            r8 = r16
            r3 = -1903658364(0xffffffff8e887a84, float:-3.3644567E-30)
            r8.P(r3)
            boolean r3 = r0.f50819k
            if (r3 == 0) goto L24d
            r3 = 2131231519(0x7f08031f, float:1.8079121E38)
            r4 = 6
            Z0.c r3 = p411u1.c.a(r3, r8, r4)
            O0.e r4 = O0.c.a.f14343e
            O0.i r5 = r0.l
            O0.i r5 = r1.a(r5, r4)
            r1 = 2132019153(0x7f1407d1, float:1.9676633E38)
            java.lang.String r4 = O1.q.s(r8, r1)
            r10 = r8
            r8 = 0
            r9 = 0
            r6 = 0
            r7 = 0
            r11 = 8
            r12 = 120(0x78, float:1.68E-43)
            K.A0.a(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            r8 = r10
        L24d:
            r12 = 1
            F9.k.g(r8, r2, r12, r2)
        L251:
            z0.S0 r1 = r8.a0()
            if (r1 == 0) goto L261
            com.apple.android.music.commerce.fragments.Z r2 = new com.apple.android.music.commerce.fragments.Z
            r3 = 2
            r4 = r24
            r2.<init>(r4, r3, r0)
            r1.f85921d = r2
        L261:
            return
    }
}
