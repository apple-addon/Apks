package p453w7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class T implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ T0.A f80411a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Q.k f80412b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f80413c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p337q7.k f80414d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f80415e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ android.content.Context f80416f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<java.lang.Integer, kotlin.Unit> f80417g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f80418h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p506z0.D1<V0.C2558y> f80419j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f80420k;
    public final /* synthetic */ p337q7.j l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ H0.h f80421x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC6996r0 f80422y;

    public T(T0.A r1, Q.k r2, java.lang.String r3, p337q7.k r4, int r5, android.content.Context r6, p308oi.l r7, boolean r8, p506z0.D1 r9, com.apple.android.music.mediaapi.models.MediaEntity r10, p337q7.j r11, H0.h r12, p506z0.InterfaceC6996r0 r13) {
            r0 = this;
            r0.<init>()
            r0.f80411a = r1
            r0.f80412b = r2
            r0.f80413c = r3
            r0.f80414d = r4
            r0.f80415e = r5
            r0.f80416f = r6
            r0.f80417g = r7
            r0.f80418h = r8
            r0.f80419j = r9
            r0.f80420k = r10
            r0.l = r11
            r0.f80421x = r12
            r0.f80422y = r13
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r29, java.lang.Integer r30) {
            r28 = this;
            r0 = r28
            r1 = 6
            r2 = 1
            r8 = r29
            z0.n r8 = (p506z0.InterfaceC6988n) r8
            r3 = r30
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            r3 = r3 & 3
            r10 = 2
            if (r3 != r10) goto L21
            boolean r3 = r8.j()
            if (r3 != 0) goto L1c
            goto L21
        L1c:
            r8.I()
            goto L45c
        L21:
            O0.i$a r11 = O0.i.a.f14365a
            float r3 = p453w7.C6568e.f80474a
            r4 = 0
            O0.i r5 = S.C2062f1.h(r11, r3, r4, r10)
            T0.A r6 = r0.f80411a
            O0.i r5 = T0.D.a(r5, r6)
            Q.k r6 = r0.f80412b
            O0.i r5 = K.C1539i0.b(r5, r6, r2)
            r6 = -300703070(0xffffffffee13a2a2, float:-1.1422727E28)
            r8.P(r6)
            java.lang.String r6 = r0.f80413c
            boolean r7 = r8.O(r6)
            q7.k r9 = r0.f80414d
            boolean r12 = r8.C(r9)
            r7 = r7 | r12
            int r12 = r0.f80415e
            boolean r13 = r8.e(r12)
            r7 = r7 | r13
            android.content.Context r13 = r0.f80416f
            boolean r14 = r8.C(r13)
            r7 = r7 | r14
            java.lang.Object r14 = r8.A()
            z0.n$a$a r15 = p506z0.InterfaceC6988n.a.f86081a
            if (r7 != 0) goto L61
            if (r14 != r15) goto L69
        L61:
            com.apple.android.music.common.m0 r14 = new com.apple.android.music.common.m0
            r14.<init>(r6, r9, r12, r13)
            r8.t(r14)
        L69:
            oi.l r14 = (p308oi.l) r14
            r8.J()
            r6 = 0
            O0.i r5 = p447w1.v.b(r5, r6, r14)
            r7 = 1065353216(0x3f800000, float:1.0)
            O0.i r5 = S.C2062f1.e(r5, r7)
            r13 = -300678062(0xffffffffee140452, float:-1.1452251E28)
            r8.P(r13)
            oi.l<java.lang.Integer, kotlin.Unit> r13 = r0.f80417g
            boolean r14 = r8.O(r13)
            boolean r16 = r8.e(r12)
            r14 = r14 | r16
            java.lang.Object r2 = r8.A()
            if (r14 != 0) goto L93
            if (r2 != r15) goto L9b
        L93:
            w7.P r2 = new w7.P
            r2.<init>(r13, r12)
            r8.t(r2)
        L9b:
            oi.a r2 = (p308oi.a) r2
            r13 = -300679490(0xffffffffee13febe, float:-1.1450565E28)
            java.lang.Object r13 = A.b.c(r8, r13)
            if (r13 != r15) goto Lae
            Sa.j r13 = new Sa.j
            r13.<init>(r1)
            r8.t(r13)
        Lae:
            oi.a r13 = (p308oi.a) r13
            r8.J()
            O0.i r2 = K.U.e(r5, r2, r13)
            r5 = -300673314(0xffffffffee1416de, float:-1.1457857E28)
            r8.P(r5)
            boolean r5 = r0.f80418h
            boolean r13 = r8.c(r5)
            z0.D1<V0.y> r14 = r0.f80419j
            boolean r16 = r8.O(r14)
            r13 = r13 | r16
            java.lang.Object r1 = r8.A()
            if (r13 != 0) goto Ld3
            if (r1 != r15) goto Ldb
        Ld3:
            w7.Q r1 = new w7.Q
            r1.<init>(r5, r14)
            r8.t(r1)
        Ldb:
            oi.l r1 = (p308oi.l) r1
            r8.J()
            O0.i r1 = S0.l.b(r2, r1)
            O0.e r2 = O0.c.a.f14339a
            m1.a0 r13 = S.C2076l.d(r2, r6)
            long r19 = r8.m()
            int r14 = java.lang.Long.hashCode(r19)
            z0.J0 r6 = r8.q()
            O0.i r1 = O0.h.c(r1, r8)
            o1.g$a r16 = p291o1.InterfaceC5563g.f66765I
            r16.getClass()
            r30 = r14
            o1.E$a r14 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r16 = r8.k()
            r19 = 0
            if (r16 == 0) goto L46b
            r8.G()
            boolean r16 = r8.g()
            if (r16 == 0) goto L118
            r8.H(r14)
            goto L11b
        L118:
            r8.r()
        L11b:
            o1.g$a$c r4 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r13, r4, r8)
            o1.g$a$e r13 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r6, r13, r8)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r30)
            o1.g$a$b r10 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r8, r6, r10)
            o1.g$a$a r6 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r8, r6)
            o1.g$a$d r7 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r1, r7, r8)
            r1 = -93381178(0xfffffffffa6f1dc6, float:-3.103907E35)
            r8.P(r1)
            java.lang.Object r1 = r8.A()
            if (r1 != r15) goto L150
            I.f1 r1 = new I.f1
            r21 = r5
            r5 = 5
            r1.<init>(r5)
            r8.t(r1)
            goto L152
        L150:
            r21 = r5
        L152:
            oi.l r1 = (p308oi.l) r1
            r8.J()
            O0.i r1 = V0.L.a(r11, r1)
            r5 = 1065353216(0x3f800000, float:1.0)
            O0.i r1 = S.C2062f1.e(r1, r5)
            r16 = r11
            r5 = 2
            r11 = 0
            O0.i r1 = S.C2062f1.h(r1, r3, r11, r5)
            r3 = 0
            m1.a0 r2 = S.C2076l.d(r2, r3)
            long r22 = r8.m()
            int r3 = java.lang.Long.hashCode(r22)
            z0.J0 r5 = r8.q()
            O0.i r1 = O0.h.c(r1, r8)
            z0.c r11 = r8.k()
            if (r11 == 0) goto L467
            r8.G()
            boolean r11 = r8.g()
            if (r11 == 0) goto L191
            r8.H(r14)
            goto L194
        L191:
            r8.r()
        L194:
            p506z0.H1.c(r2, r4, r8)
            p506z0.H1.c(r5, r13, r8)
            F9.k.e(r3, r8, r10, r8, r6)
            p506z0.H1.c(r1, r7, r8)
            S.q r1 = S.C2086q.f18836a
            r2 = r12
            float r12 = com.apple.android.music.ui.modal.L.f50721j
            r3 = 4
            float r3 = (float) r3
            r5 = r15
            r15 = 0
            r11 = r16
            r16 = 12
            r22 = r14
            r14 = 0
            r27 = r22
            r22 = r1
            r1 = r13
            r13 = r3
            r3 = r5
            r5 = r27
            O0.i r12 = S.O0.j(r11, r12, r13, r14, r15, r16)
            O0.i r12 = com.apple.android.music.utils.ExtensionsKt.u(r12)
            S.e$k r14 = S.C2057e.f18731a
            O0.e$b r15 = O0.c.a.f14348j
            r16 = r13
            r13 = 0
            S.a1 r14 = S.Y0.a(r14, r15, r8, r13)
            long r23 = r8.m()
            int r15 = java.lang.Long.hashCode(r23)
            z0.J0 r13 = r8.q()
            O0.i r12 = O0.h.c(r12, r8)
            z0.c r23 = r8.k()
            if (r23 == 0) goto L463
            r8.G()
            boolean r23 = r8.g()
            if (r23 == 0) goto L1ef
            r8.H(r5)
            goto L1f2
        L1ef:
            r8.r()
        L1f2:
            p506z0.H1.c(r14, r4, r8)
            p506z0.H1.c(r13, r1, r8)
            F9.k.e(r15, r8, r10, r8, r6)
            p506z0.H1.c(r12, r7, r8)
            java.lang.Integer r12 = java.lang.Integer.valueOf(r2)
            oi.l<java.lang.Integer, java.lang.Boolean> r13 = r9.f69514e
            java.lang.Object r12 = r13.invoke(r12)
            z0.C0 r12 = C4.f.h(r12)
            r13 = 1239803225(0x49e5e559, float:1883307.1)
            r8.P(r13)
            boolean r13 = r9.f69510a
            if (r13 == 0) goto L24e
            java.lang.Object r13 = r12.getValue()
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r13 = r13.booleanValue()
            r14 = 1239809492(0x49e5fdd4, float:1884090.5)
            r8.P(r14)
            boolean r14 = r8.O(r12)
            boolean r15 = r8.C(r9)
            r14 = r14 | r15
            boolean r15 = r8.e(r2)
            r14 = r14 | r15
            java.lang.Object r15 = r8.A()
            if (r14 != 0) goto L23c
            if (r15 != r3) goto L245
        L23c:
            Z2.q0 r15 = new Z2.q0
            r14 = 1
            r15.<init>(r9, r2, r12, r14)
            r8.t(r15)
        L245:
            oi.l r15 = (p308oi.l) r15
            r8.J()
            r2 = 6
            p453w7.W.a(r13, r15, r8, r2)
        L24e:
            r8.J()
            r2 = 1239823597(0x49e634ed, float:1885853.6)
            r8.P(r2)
            r2 = r4
            com.apple.android.music.mediaapi.models.MediaEntity r4 = r0.f80420k
            boolean r9 = r8.O(r4)
            java.lang.Object r12 = r8.A()
            if (r9 != 0) goto L266
            if (r12 != r3) goto L28f
        L266:
            com.apple.android.music.mediaapi.models.internals.Meta r9 = r4.getMeta()
            if (r9 == 0) goto L28a
            java.util.Map r9 = r9.getAssociations()
            if (r9 == 0) goto L28a
            java.lang.String r12 = "collaborators"
            java.lang.Object r9 = r9.get(r12)
            com.apple.android.music.mediaapi.models.internals.Association r9 = (com.apple.android.music.mediaapi.models.internals.Association) r9
            if (r9 == 0) goto L28a
            com.apple.android.music.mediaapi.models.MediaEntity[] r9 = r9.getEntities()
            if (r9 == 0) goto L28a
            java.lang.Object r9 = p042bi.n.S(r9)
            com.apple.android.music.mediaapi.models.MediaEntity r9 = (com.apple.android.music.mediaapi.models.MediaEntity) r9
            r12 = r9
            goto L28c
        L28a:
            r12 = r19
        L28c:
            r8.t(r12)
        L28f:
            com.apple.android.music.mediaapi.models.MediaEntity r12 = (com.apple.android.music.mediaapi.models.MediaEntity) r12
            r8.J()
            r9 = r3
            S.r1 r3 = new S.r1
            r3.<init>()
            if (r12 == 0) goto L2a1
            java.lang.String r13 = r12.getImageUrl()
            goto L2a3
        L2a1:
            r13 = r19
        L2a3:
            if (r12 == 0) goto L2ab
            java.lang.String r12 = r12.getTitle()
        L2a9:
            r14 = r5
            goto L2ae
        L2ab:
            r12 = r19
            goto L2a9
        L2ae:
            q7.j r5 = r0.l
            r15 = r9
            r9 = 0
            r25 = r6
            r26 = r7
            r7 = r12
            r6 = r13
            r13 = 0
            r12 = r2
            r2 = 1065353216(0x3f800000, float:1.0)
            p493y7.O.a(r3, r4, r5, r6, r7, r8, r9)
            r3 = 12
            float r3 = (float) r3
            O0.i r3 = S.C2062f1.s(r11, r3)
            E1.M.c(r3, r8)
            r5 = r14
            r3 = 6
            float r14 = (float) r3
            r3 = r13
            r13 = 0
            r9 = r15
            r15 = r16
            r16 = 3
            r6 = r12
            r12 = 0
            O0.i r7 = S.O0.j(r11, r12, r13, r14, r15, r16)
            O0.i r7 = S.C2062f1.e(r7, r2)
            S.r1 r12 = new S.r1
            r12.<init>()
            O0.i r7 = r7.d1(r12)
            double r12 = (double) r2
            r14 = 0
            int r12 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r12 <= 0) goto L2ee
            goto L2f3
        L2ee:
            java.lang.String r12 = "invalid weight; must be greater than zero"
            T.a.a(r12)
        L2f3:
            S.x0 r12 = new S.x0
            r13 = 2139095039(0x7f7fffff, float:3.4028235E38)
            int r14 = (r2 > r13 ? 1 : (r2 == r13 ? 0 : -1))
            if (r14 <= 0) goto L2fe
        L2fc:
            r14 = 1
            goto L300
        L2fe:
            r13 = r2
            goto L2fc
        L300:
            r12.<init>(r13, r14)
            O0.i r7 = r7.d1(r12)
            r12 = 1239863624(0x49e6d148, float:1890857.0)
            r8.P(r12)
            java.lang.Object r12 = r8.A()
            z0.r0 r13 = r0.f80422y
            if (r12 != r9) goto L31f
            Ac.a r12 = new Ac.a
            r9 = 9
            r12.<init>(r13, r9)
            r8.t(r12)
        L31f:
            oi.l r12 = (p308oi.l) r12
            r8.J()
            O0.i r7 = p252m1.C5460n0.a(r7, r12)
            S.e$l r9 = S.C2057e.f18733c
            O0.e$a r12 = O0.c.a.f14350m
            S.z r9 = S.C2099x.a(r9, r12, r8, r3)
            long r14 = r8.m()
            int r12 = java.lang.Long.hashCode(r14)
            z0.J0 r14 = r8.q()
            O0.i r7 = O0.h.c(r7, r8)
            z0.c r15 = r8.k()
            if (r15 == 0) goto L45f
            r8.G()
            boolean r15 = r8.g()
            if (r15 == 0) goto L353
            r8.H(r5)
            goto L356
        L353:
            r8.r()
        L356:
            p506z0.H1.c(r9, r6, r8)
            p506z0.H1.c(r14, r1, r8)
            r1 = r25
            F9.k.e(r12, r8, r10, r8, r1)
            r1 = r26
            p506z0.H1.c(r7, r1, r8)
            java.lang.String r1 = r4.getTitle()
            r5 = 940438348(0x380df34c, float:3.3843608E-5)
            r8.P(r5)
            r5 = 48
            if (r1 != 0) goto L375
            goto L387
        L375:
            w7.S r6 = new w7.S
            r6.<init>(r4)
            r7 = -1733244677(0xffffffff98b0c8fb, float:-4.5697872E-24)
            r14 = 1
            H0.h r6 = H0.i.c(r7, r14, r6, r8)
            com.apple.android.music.utils.ExtensionsKt.q(r1, r6, r8, r5)
            kotlin.Unit r1 = kotlin.Unit.f62964a
        L387:
            r8.J()
            java.lang.String r1 = r4.getSubtitle()
            r6 = 940461914(0x380e4f5a, float:3.392934E-5)
            r8.P(r6)
            if (r1 != 0) goto L397
            goto L39e
        L397:
            H0.h r6 = p453w7.C6566c.f80466c
            com.apple.android.music.utils.ExtensionsKt.q(r1, r6, r8, r5)
            kotlin.Unit r1 = kotlin.Unit.f62964a
        L39e:
            r8.J()
            r8.u()
            r1 = 1239913362(0x49e79392, float:1897074.2)
            r8.P(r1)
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r4.getAttributes()
            if (r1 == 0) goto L3e4
            boolean r1 = r1.getHasSparkle()
            r14 = 1
            if (r1 != r14) goto L3e2
            S.r1 r1 = new S.r1
            r1.<init>()
            O0.e r4 = O0.c.a.f14343e
            r5 = 2
            O0.i r5 = S.C2062f1.w(r1, r4, r5)
            r1 = 2131232671(0x7f08079f, float:1.8081458E38)
            r4 = 6
            Z0.c r1 = p411u1.c.a(r1, r8, r4)
            z0.E1 r4 = Rb.n.f17009d
            java.lang.Object r4 = r8.y(r4)
            bc.a r4 = (p036bc.a) r4
            long r6 = r4.f35619F
            r4 = 0
            r9 = 56
            r10 = 0
            r27 = r3
            r3 = r1
            r1 = r27
            p446w0.R1.b(r3, r4, r5, r6, r8, r9, r10)
            goto L3e6
        L3e2:
            r1 = r3
            goto L3e6
        L3e4:
            r14 = 1
            goto L3e2
        L3e6:
            r8.J()
            S.r1 r3 = new S.r1
            r3.<init>()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r1)
            H0.h r0 = r0.f80421x
            r0.invoke(r3, r8, r4)
            r8.u()
            r0 = -289053875(0xffffffffeec5634d, float:-3.0544297E28)
            r8.P(r0)
            r0 = -289054252(0xffffffffeec561d4, float:-3.0543407E28)
            r8.P(r0)
            if (r21 != 0) goto L415
            z0.E1 r0 = Rb.n.f17008c
            java.lang.Object r0 = r8.y(r0)
            bc.l r0 = (p036bc.l) r0
            boolean r0 = r0.f35837x
            if (r0 == 0) goto L415
            goto L416
        L415:
            r14 = r1
        L416:
            r8.J()
            if (r14 == 0) goto L453
            O0.i r0 = S.C2062f1.e(r11, r2)
            O0.e r1 = O0.c.a.f14345g
            r2 = r22
            O0.i r14 = r2.a(r0, r1)
            int r0 = r13.p()
            float r15 = com.apple.android.music.utils.ExtensionsKt.v(r8, r0)
            r16 = 0
            r19 = 14
            r17 = 0
            r18 = 0
            O0.i r3 = S.O0.j(r14, r15, r16, r17, r18, r19)
            r0 = 2131165680(0x7f0701f0, float:1.7945584E38)
            float r4 = E1.M.f(r8, r0)
            z0.E1 r0 = Rb.n.f17009d
            java.lang.Object r0 = r8.y(r0)
            bc.a r0 = (p036bc.a) r0
            long r5 = r0.f35619F
            r7 = r8
            r8 = 0
            r9 = 0
            p446w0.C1.a(r3, r4, r5, r7, r8, r9)
            r8 = r7
        L453:
            r8.J()
            r8.u()
            r8.u()
        L45c:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L45f:
            Nj.K.g()
            throw r19
        L463:
            Nj.K.g()
            throw r19
        L467:
            Nj.K.g()
            throw r19
        L46b:
            Nj.K.g()
            throw r19
    }
}
