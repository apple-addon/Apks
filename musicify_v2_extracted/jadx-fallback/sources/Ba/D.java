package Ba;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class D implements p308oi.q<S.A, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p003a0.g f1017a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Ba.l0 f1018b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ H0.h f1019c;

    public D(p003a0.g r1, Ba.l0 r2, H0.h r3) {
            r0 = this;
            r0.<init>()
            r0.f1017a = r1
            r0.f1018b = r2
            r0.f1019c = r3
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(S.A r26, p506z0.InterfaceC6988n r27, java.lang.Integer r28) {
            r25 = this;
            r0 = r25
            r2 = r26
            S.A r2 = (S.A) r2
            r6 = r27
            z0.n r6 = (p506z0.InterfaceC6988n) r6
            r3 = r28
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            java.lang.String r4 = "$this$DropdownMenu"
            kotlin.jvm.internal.l.g(r2, r4)
            r2 = r3 & 17
            r3 = 16
            if (r2 != r3) goto L29
            boolean r2 = r6.j()
            if (r2 != 0) goto L24
            goto L29
        L24:
            r6.I()
            goto L201
        L29:
            O0.i$a r2 = O0.i.a.f14365a
            O0.e r3 = O0.c.a.f14339a
            r9 = 0
            m1.a0 r3 = S.C2076l.d(r3, r9)
            long r4 = r6.m()
            int r4 = java.lang.Long.hashCode(r4)
            z0.J0 r5 = r6.q()
            O0.i r7 = O0.h.c(r2, r6)
            o1.g$a r8 = p291o1.InterfaceC5563g.f66765I
            r8.getClass()
            o1.E$a r10 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r8 = r6.k()
            if (r8 == 0) goto L209
            r6.G()
            boolean r8 = r6.g()
            if (r8 == 0) goto L5c
            r6.H(r10)
            goto L5f
        L5c:
            r6.r()
        L5f:
            o1.g$a$c r12 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r3, r12, r6)
            o1.g$a$e r13 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r5, r13, r6)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r4)
            o1.g$a$b r14 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r6, r3, r14)
            o1.g$a$a r15 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r6, r15)
            o1.g$a$d r3 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r7, r3, r6)
            S.q r4 = S.C2086q.f18836a
            z0.J r5 = p110f.g.f57458a
            java.lang.Object r5 = r6.y(r5)
            android.app.Activity r5 = (android.app.Activity) r5
            z0.E1 r7 = Rb.n.f17006a
            java.lang.Object r7 = r6.y(r7)
            eightbitlab.com.blurview.BlurTarget r7 = (eightbitlab.com.blurview.BlurTarget) r7
            z0.E1 r8 = Rb.n.f17007b
            java.lang.Object r8 = r6.y(r8)
            mh.w r8 = (p268mh.C5525w) r8
            a0.g r9 = r0.f1017a
            Ba.l0 r11 = r0.f1018b
            if (r5 == 0) goto Le3
            if (r7 == 0) goto Le3
            r8 = -1543836862(0xffffffffa3faeb42, float:-2.720469E-17)
            r6.P(r8)
            O0.i r4 = r4.b()
            O0.i r4 = Kf.f.f(r4, r9)
            r8 = 1197131177(0x475ac5a9, float:56005.66)
            r6.P(r8)
            boolean r8 = r6.C(r5)
            boolean r16 = r6.C(r7)
            r8 = r8 | r16
            java.lang.Object r1 = r6.A()
            if (r8 != 0) goto Lc6
            z0.n$a$a r8 = p506z0.InterfaceC6988n.a.f86081a
            if (r1 != r8) goto Lcf
        Lc6:
            Aa.h r1 = new Aa.h
            r8 = 1
            r1.<init>(r5, r8, r7)
            r6.t(r1)
        Lcf:
            oi.l r1 = (p308oi.l) r1
            r6.J()
            r5 = 0
            r7 = 0
            r8 = 4
            r24 = r3
            r3 = r1
            r1 = r24
            R1.e.b(r3, r4, r5, r6, r7, r8)
            r6.J()
            goto L13f
        Le3:
            r1 = r3
            if (r8 == 0) goto L136
            r3 = -1542818512(0xffffffffa40a7530, float:-3.002324E-17)
            r6.P(r3)
            if (r11 != 0) goto Lf1
            Ba.l0 r3 = Ba.l0.f1160c
            goto Lf2
        Lf1:
            r3 = r11
        Lf2:
            r5 = 1197160504(0x475b3838, float:56120.22)
            r6.P(r5)
            Ba.l0 r5 = Ba.l0.f1160c
            boolean r5 = kotlin.jvm.internal.l.c(r3, r5)
            if (r5 == 0) goto L105
            boolean r3 = B3.h.m(r6)
            goto L107
        L105:
            boolean r3 = r3.f1161a
        L107:
            r6.J()
            O0.i r4 = r4.b()
            O0.i r4 = Kf.f.f(r4, r9)
            mh.x r17 = new mh.x
            if (r3 == 0) goto L119
            long r18 = V0.C2558y.f23304b
            goto L11b
        L119:
            long r18 = V0.C2558y.f23307e
        L11b:
            r21 = 1098907648(0x41800000, float:16.0)
            r23 = 24
            r20 = 0
            r22 = 0
            r17.<init>(r18, r20, r21, r22, r23)
            r3 = r17
            r5 = 4
            r7 = 0
            O0.i r3 = p268mh.C5511h.b(r4, r8, r3, r7, r5)
            r4 = 0
            S.C2076l.a(r3, r6, r4)
            r6.J()
            goto L13f
        L136:
            r3 = -1541753724(0xffffffffa41ab484, float:-3.354633E-17)
            r6.P(r3)
            r6.J()
        L13f:
            Ba.j0 r3 = Ba.j0.f1143a
            r3 = 1065353216(0x3f800000, float:1.0)
            O0.i r2 = S.C2062f1.e(r2, r3)
            r3 = 2131165402(0x7f0700da, float:1.794502E38)
            float r3 = E1.M.f(r6, r3)
            float r3 = com.apple.android.music.utils.ExtensionsKt.B(r3, r6)
            int r4 = java.lang.Float.floatToRawIntBits(r3)
            long r4 = (long) r4
            int r3 = java.lang.Float.floatToRawIntBits(r3)
            long r7 = (long) r3
            r3 = 32
            long r3 = r4 << r3
            r17 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r7 = r7 & r17
            long r3 = r3 | r7
            java.lang.String r5 = "$this$applyColorSchemeRoundRect"
            kotlin.jvm.internal.l.g(r2, r5)
            if (r11 == 0) goto L180
            Ba.l0 r5 = Ba.l0.f1160c
            boolean r5 = r11.equals(r5)
            if (r5 != 0) goto L180
            Ba.h0 r5 = new Ba.h0
            r5.<init>(r11, r3)
            O0.i r2 = S0.l.a(r2, r5)
        L180:
            r3 = 2131165592(0x7f070198, float:1.7945405E38)
            float r3 = E1.M.f(r6, r3)
            O0.i r2 = com.apple.android.music.utils.ExtensionsKt.d(r2, r3, r9)
            z0.E1 r3 = Rb.n.f17009d
            java.lang.Object r4 = r6.y(r3)
            bc.a r4 = (p036bc.a) r4
            long r4 = r4.f35632S
            O0.i r2 = K.C1565w.b(r2, r4, r9)
            r4 = 2131165282(0x7f070062, float:1.7944777E38)
            float r4 = E1.M.f(r6, r4)
            java.lang.Object r3 = r6.y(r3)
            bc.a r3 = (p036bc.a) r3
            long r7 = r3.f35633T
            O0.i r2 = K.E.a(r4, r7, r2, r9)
            float r3 = Ba.U.f1049a
            r4 = 0
            r8 = 1
            O0.i r2 = S.O0.h(r2, r4, r3, r8)
            S.e$l r3 = S.C2057e.f18733c
            O0.e$a r4 = O0.c.a.f14350m
            r5 = 0
            S.z r3 = S.C2099x.a(r3, r4, r6, r5)
            long r4 = r6.m()
            int r4 = java.lang.Long.hashCode(r4)
            z0.J0 r5 = r6.q()
            O0.i r2 = O0.h.c(r2, r6)
            z0.c r7 = r6.k()
            if (r7 == 0) goto L204
            r6.G()
            boolean r7 = r6.g()
            if (r7 == 0) goto L1e0
            r6.H(r10)
            goto L1e3
        L1e0:
            r6.r()
        L1e3:
            p506z0.H1.c(r3, r12, r6)
            p506z0.H1.c(r5, r13, r6)
            F9.k.e(r4, r6, r14, r6, r15)
            p506z0.H1.c(r2, r1, r6)
            S.B r1 = S.B.f18549a
            r2 = 6
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            H0.h r0 = r0.f1019c
            r0.invoke(r1, r6, r2)
            r6.u()
            r6.u()
        L201:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L204:
            Nj.K.g()
            r7 = 0
            throw r7
        L209:
            r7 = 0
            Nj.K.g()
            throw r7
    }
}
