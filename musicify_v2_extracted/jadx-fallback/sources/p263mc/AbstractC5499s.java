package p263mc;

/* JADX INFO: renamed from: mc.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\b²\u0006\u000e\u0010\u0005\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0006\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0007\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002"}, d2 = {"Lmc/s;", "Landroidx/fragment/app/o;", "<init>", "()V", "", "titleHeight", "previewHeight", "settingsHeight", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class AbstractC5499s extends androidx.fragment.app.ComponentCallbacksC2867o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f65416a;

    /* JADX INFO: renamed from: mc.s$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p263mc.AbstractC5499s f65417a;

        public a(p263mc.AbstractC5499s r1) {
                r0 = this;
                r0.<init>()
                r0.f65417a = r1
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r12, java.lang.Integer r13) {
                r11 = this;
                z0.n r12 = (p506z0.InterfaceC6988n) r12
                java.lang.Number r13 = (java.lang.Number) r13
                int r13 = r13.intValue()
                r13 = r13 & 3
                r0 = 2
                if (r13 != r0) goto L19
                boolean r13 = r12.j()
                if (r13 != 0) goto L14
                goto L19
            L14:
                r12.I()
                goto Lcb
            L19:
                O0.i$a r13 = O0.i.a.f14365a
                r0 = 1065353216(0x3f800000, float:1.0)
                O0.i r0 = S.C2062f1.e(r13, r0)
                float r1 = p302oc.b.f67333b
                r2 = 0
                r3 = 1
                O0.i r0 = S.O0.h(r0, r2, r1, r3)
                O0.e r1 = O0.c.a.f14343e
                r4 = 0
                m1.a0 r1 = S.C2076l.d(r1, r4)
                long r5 = r12.m()
                int r5 = java.lang.Long.hashCode(r5)
                z0.J0 r6 = r12.q()
                O0.i r0 = O0.h.c(r0, r12)
                o1.g$a r7 = p291o1.InterfaceC5563g.f66765I
                r7.getClass()
                o1.E$a r7 = p291o1.InterfaceC5563g.a.f66767b
                z0.c r8 = r12.k()
                r9 = 0
                if (r8 == 0) goto Ld2
                r12.G()
                boolean r8 = r12.g()
                if (r8 == 0) goto L5b
                r12.H(r7)
                goto L5e
            L5b:
                r12.r()
            L5e:
                o1.g$a$c r8 = p291o1.InterfaceC5563g.a.f66771f
                p506z0.H1.c(r1, r8, r12)
                o1.g$a$e r1 = p291o1.InterfaceC5563g.a.f66770e
                p506z0.H1.c(r6, r1, r12)
                java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
                o1.g$a$b r6 = p291o1.InterfaceC5563g.a.f66772g
                p506z0.H1.a(r12, r5, r6)
                o1.g$a$a r5 = p291o1.InterfaceC5563g.a.f66773h
                p506z0.H1.b(r12, r5)
                o1.g$a$d r10 = p291o1.InterfaceC5563g.a.f66769d
                p506z0.H1.c(r0, r10, r12)
                float r0 = p302oc.b.f67331a
                O0.i r13 = S.C2062f1.t(r13, r2, r0, r3)
                r0 = 1062836634(0x3f59999a, float:0.85)
                O0.i r13 = S.C2062f1.e(r13, r0)
                O0.e r0 = O0.c.a.f14339a
                m1.a0 r0 = S.C2076l.d(r0, r4)
                long r2 = r12.m()
                int r2 = java.lang.Long.hashCode(r2)
                z0.J0 r3 = r12.q()
                O0.i r13 = O0.h.c(r13, r12)
                z0.c r4 = r12.k()
                if (r4 == 0) goto Lce
                r12.G()
                boolean r4 = r12.g()
                if (r4 == 0) goto Lb1
                r12.H(r7)
                goto Lb4
            Lb1:
                r12.r()
            Lb4:
                p506z0.H1.c(r0, r8, r12)
                p506z0.H1.c(r3, r1, r12)
                F9.k.e(r2, r12, r6, r12, r5)
                p506z0.H1.c(r13, r10, r12)
                mc.s r11 = r11.f65417a
                r11.g1(r12)
                r12.u()
                r12.u()
            Lcb:
                kotlin.Unit r11 = kotlin.Unit.f62964a
                return r11
            Lce:
                Nj.K.g()
                throw r9
            Ld2:
                Nj.K.g()
                throw r9
        }
    }

    /* JADX INFO: renamed from: mc.s$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p263mc.AbstractC5499s f65418a;

        public b(p263mc.AbstractC5499s r1) {
                r0 = this;
                r0.<init>()
                r0.f65418a = r1
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r3, java.lang.Integer r4) {
                r2 = this;
                z0.n r3 = (p506z0.InterfaceC6988n) r3
                java.lang.Number r4 = (java.lang.Number) r4
                int r4 = r4.intValue()
                r4 = r4 & 3
                r0 = 2
                if (r4 != r0) goto L18
                boolean r4 = r3.j()
                if (r4 != 0) goto L14
                goto L18
            L14:
                r3.I()
                goto L2d
            L18:
                mc.t r4 = new mc.t
                mc.s r2 = r2.f65418a
                r4.<init>(r2)
                r2 = 1291581481(0x4cfbf829, float:1.3210452E8)
                r0 = 1
                H0.h r2 = H0.i.c(r2, r0, r4, r3)
                r4 = 48
                r1 = 0
                p036bc.e.b(r1, r2, r3, r4, r0)
            L2d:
                kotlin.Unit r2 = kotlin.Unit.f62964a
                return r2
        }
    }

    public AbstractC5499s() {
            r0 = this;
            r0.<init>()
            return
    }

    public final void d1(p506z0.InterfaceC6988n r21, int r22) {
            r20 = this;
            r0 = r20
            r1 = r22
            r2 = -2098448445(0xffffffff82ec37c3, float:-3.470909E-37)
            r3 = r21
            z0.q r8 = r3.i(r2)
            boolean r2 = r8.C(r0)
            r3 = 2
            if (r2 == 0) goto L16
            r2 = 4
            goto L17
        L16:
            r2 = r3
        L17:
            r2 = r2 | r1
            r2 = r2 & 3
            if (r2 != r3) goto L28
            boolean r2 = r8.j()
            if (r2 != 0) goto L23
            goto L28
        L23:
            r8.I()
            goto L104
        L28:
            r2 = 2132018284(0x7f14046c, float:1.967487E38)
            java.lang.String r10 = O1.q.s(r8, r2)
            long r2 = V0.C2558y.f23311i
            V0.y r12 = new V0.y
            r12.<init>(r2)
            r2 = 251922382(0xf0407ce, float:6.5096056E-30)
            r8.P(r2)
            boolean r2 = r8.C(r0)
            java.lang.Object r3 = r8.A()
            z0.n$a$a r4 = p506z0.InterfaceC6988n.a.f86081a
            if (r2 != 0) goto L4a
            if (r3 != r4) goto L54
        L4a:
            I.x0 r3 = new I.x0
            r2 = 11
            r3.<init>(r0, r2)
            r8.t(r3)
        L54:
            r14 = r3
            oi.a r14 = (p308oi.a) r14
            r2 = 0
            r8.Y(r2)
            Ba.C$d r9 = new Ba.C$d
            r13 = 0
            r15 = 8
            r11 = 2131231984(0x7f0804f0, float:1.8080064E38)
            r9.<init>(r10, r11, r12, r13, r14, r15)
            Ba.C r3 = Ba.C.f988a
            java.util.List r5 = Bd.c.l(r9)
            b1.d r6 = p371s0.b.f75167a
            if (r6 == 0) goto L71
            goto Lda
        L71:
            b1.d$a r9 = new b1.d$a
            r15 = 0
            r19 = 96
            java.lang.String r10 = "Filled.Close"
            r11 = 1103101952(0x41c00000, float:24.0)
            r12 = 1103101952(0x41c00000, float:24.0)
            r13 = 1103101952(0x41c00000, float:24.0)
            r14 = 1103101952(0x41c00000, float:24.0)
            r17 = 0
            r18 = 0
            r9.<init>(r10, r11, r12, r13, r14, r15, r17, r18, r19)
            int r6 = p025b1.l.f34960a
            V0.i0 r6 = new V0.i0
            long r10 = V0.C2558y.f23304b
            r6.<init>(r10)
            b1.e r7 = new b1.e
            r7.<init>()
            r10 = 1100480512(0x41980000, float:19.0)
            r11 = 1087184568(0x40cd1eb8, float:6.41)
            r7.f(r10, r11)
            r12 = 1099741266(0x418cb852, float:17.59)
            r13 = 1084227584(0x40a00000, float:5.0)
            r7.d(r12, r13)
            r14 = 1094713344(0x41400000, float:12.0)
            r15 = 1093234852(0x412970a4, float:10.59)
            r7.d(r14, r15)
            r7.d(r11, r13)
            r7.d(r13, r11)
            r7.d(r15, r14)
            r7.d(r13, r12)
            r7.d(r11, r10)
            r11 = 1096191836(0x41568f5c, float:13.41)
            r7.d(r14, r11)
            r7.d(r12, r10)
            r7.d(r10, r12)
            r7.d(r11, r14)
            r7.a()
            java.util.ArrayList<b1.g> r7 = r7.f34852a
            b1.d.a.a(r9, r7, r6)
            b1.d r6 = r9.b()
            p371s0.b.f75167a = r6
        Lda:
            r7 = 251928685(0xf04206d, float:6.5143474E-30)
            r8.P(r7)
            boolean r7 = r8.C(r0)
            java.lang.Object r9 = r8.A()
            if (r7 != 0) goto Lec
            if (r9 != r4) goto Lf6
        Lec:
            F7.b r9 = new F7.b
            r4 = 8
            r9.<init>(r0, r4)
            r8.t(r9)
        Lf6:
            r7 = r9
            oi.a r7 = (p308oi.a) r7
            r8.Y(r2)
            r10 = 2
            r4 = r5
            r5 = 0
            r9 = 24576(0x6000, float:3.4438E-41)
            r3.a(r4, r5, r6, r7, r8, r9, r10)
        L104:
            z0.S0 r2 = r8.a0()
            if (r2 == 0) goto L111
            mc.q r3 = new mc.q
            r3.<init>(r0, r1)
            r2.f85921d = r3
        L111:
            return
    }

    public final void e1(p506z0.InterfaceC6988n r14, int r15) {
            r13 = this;
            r0 = 1252006601(0x4aa01ac9, float:5246308.5)
            z0.q r4 = r14.i(r0)
            boolean r14 = r4.C(r13)
            r0 = 2
            if (r14 == 0) goto L10
            r14 = 4
            goto L11
        L10:
            r14 = r0
        L11:
            r14 = r14 | r15
            r14 = r14 & 3
            if (r14 != r0) goto L23
            boolean r14 = r4.j()
            if (r14 != 0) goto L1d
            goto L23
        L1d:
            r4.I()
            r11 = r13
            goto La8
        L23:
            K.p1 r7 = K.i1.b(r4)
            Sb.v r14 = Sb.C2298v.f20504a
            r14.getClass()
            r14 = 0
            r1 = 48
            r2 = 1
            S.T0 r1 = Sb.C2298v.d(r14, r4, r1, r2)
            r3 = 2131165414(0x7f0700e6, float:1.7945044E38)
            float r3 = E1.M.f(r4, r3)
            float r1 = r1.f18673e
            float r12 = r3 + r1
            r1 = 390(0x186, float:5.47E-43)
            r3 = 0
            S.T0 r14 = Sb.C2298v.e(r3, r14, r4, r1, r0)
            r0 = -957503548(0xffffffffc6eda7c4, float:-30419.883)
            r4.P(r0)
            java.lang.Object r0 = r4.A()
            z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
            if (r0 != r1) goto L5c
            z0.A0 r0 = new z0.A0
            r0.<init>(r3)
            r4.t(r0)
        L5c:
            r8 = r0
            z0.r0 r8 = (p506z0.InterfaceC6996r0) r8
            r0 = -957501532(0xffffffffc6edafa4, float:-30423.82)
            java.lang.Object r0 = J3.C.d(r0, r4, r3)
            if (r0 != r1) goto L70
            z0.A0 r0 = new z0.A0
            r0.<init>(r3)
            r4.t(r0)
        L70:
            r10 = r0
            z0.r0 r10 = (p506z0.InterfaceC6996r0) r10
            r0 = -957499484(0xffffffffc6edb7a4, float:-30427.82)
            java.lang.Object r0 = J3.C.d(r0, r4, r3)
            if (r0 != r1) goto L84
            z0.A0 r0 = new z0.A0
            r0.<init>(r3)
            r4.t(r0)
        L84:
            r9 = r0
            z0.r0 r9 = (p506z0.InterfaceC6996r0) r9
            r4.Y(r3)
            O0.i$a r0 = O0.i.a.f14365a
            r1 = 1065353216(0x3f800000, float:1.0)
            O0.i r1 = S.C2062f1.d(r0, r1)
            mc.r r5 = new mc.r
            float r6 = r14.f18671c
            r11 = r13
            r5.<init>(r6, r7, r8, r9, r10, r11, r12)
            r13 = 1033619763(0x3d9bc933, float:0.07606735)
            H0.h r3 = H0.i.c(r13, r2, r5, r4)
            r6 = 6
            r2 = 0
            r5 = 3078(0xc06, float:4.313E-42)
            S.C2093u.a(r1, r2, r3, r4, r5, r6)
        La8:
            z0.S0 r13 = r4.a0()
            if (r13 == 0) goto Lb6
            Sb.n r14 = new Sb.n
            r0 = 2
            r14.<init>(r15, r0, r11)
            r13.f85921d = r14
        Lb6:
            return
    }

    public final void f1(p506z0.InterfaceC6988n r18, int r19) {
            r17 = this;
            r0 = r17
            r1 = r19
            r2 = 4
            r3 = 916830735(0x36a5ba0f, float:4.9390433E-6)
            r4 = r18
            z0.q r3 = r4.i(r3)
            boolean r4 = r3.C(r0)
            r5 = 2
            if (r4 == 0) goto L17
            r4 = r2
            goto L18
        L17:
            r4 = r5
        L18:
            r4 = r4 | r1
            r4 = r4 & 3
            if (r4 != r5) goto L29
            boolean r4 = r3.j()
            if (r4 != 0) goto L24
            goto L29
        L24:
            r3.I()
            goto Ld9
        L29:
            com.apple.android.music.widget.WidgetConfigViewModel r4 = r0.i1()
            boolean r4 = r4.getPreviewReady()
            if (r4 != 0) goto L41
            z0.S0 r2 = r3.a0()
            if (r2 == 0) goto Le6
            com.apple.android.music.profiles.N r3 = new com.apple.android.music.profiles.N
            r3.<init>(r0, r1)
            r2.f85921d = r3
            return
        L41:
            z0.E1 r4 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29972b
            java.lang.Object r4 = r3.y(r4)
            android.content.Context r4 = (android.content.Context) r4
            com.apple.android.music.widget.WidgetConfigViewModel r5 = r0.i1()
            boolean r5 = r5.getUseDeviceTheme()
            boolean r6 = B3.h.m(r3)
            r7 = -392408103(0xffffffffe89c53d9, float:-5.905887E24)
            r3.P(r7)
            boolean r7 = r3.c(r5)
            boolean r6 = r3.c(r6)
            r6 = r6 | r7
            java.lang.Object r7 = r3.A()
            if (r6 != 0) goto L6e
            z0.n$a$a r6 = p506z0.InterfaceC6988n.a.f86081a
            if (r7 != r6) goto Lc1
        L6e:
            sc.q r6 = p383sc.q.f75641f
            java.lang.String r6 = "context"
            kotlin.jvm.internal.l.g(r4, r6)
            if (r5 == 0) goto La1
            f3.d r5 = p114f3.d.f57871B
            m3.a r6 = r5.f57849e
            long r10 = r6.a(r4)
            sc.q r7 = new sc.q
            m3.a r6 = r5.f57863t
            long r8 = r6.a(r4)
            m3.a r6 = r5.f57861r
            long r12 = r6.a(r4)
            m3.a r5 = r5.f57844A
            long r4 = r5.a(r4)
            V0.y r14 = new V0.y
            r14.<init>(r4)
            V0.y r15 = new V0.y
            r15.<init>(r10)
            r7.<init>(r8, r10, r12, r14, r15)
            goto Lbe
        La1:
            sc.q r8 = new sc.q
            f3.b r5 = p302oc.a.f67303a
            m3.a r6 = r5.f57863t
            long r9 = r6.a(r4)
            m3.a r6 = r5.f57849e
            long r11 = r6.a(r4)
            m3.a r5 = r5.f57861r
            long r13 = r5.a(r4)
            r15 = 0
            r16 = 0
            r8.<init>(r9, r11, r13, r15, r16)
            r7 = r8
        Lbe:
            r3.t(r7)
        Lc1:
            sc.q r7 = (p383sc.q) r7
            r4 = 0
            r3.Y(r4)
            mc.s$a r4 = new mc.s$a
            r4.<init>(r0)
            r5 = 661415836(0x276c679c, float:3.2807746E-15)
            r6 = 1
            H0.h r4 = H0.i.c(r5, r6, r4, r3)
            r5 = 48
            p383sc.A.a(r7, r4, r3, r5)
        Ld9:
            z0.S0 r3 = r3.a0()
            if (r3 == 0) goto Le6
            com.apple.android.music.commerce.fragments.Z r4 = new com.apple.android.music.commerce.fragments.Z
            r4.<init>(r1, r2, r0)
            r3.f85921d = r4
        Le6:
            return
    }

    public abstract void g1(p506z0.InterfaceC6988n r1);

    public java.util.ArrayList h1(p506z0.InterfaceC6988n r2) {
            r1 = this;
            r0 = 1361568022(0x5127e116, float:4.506474E10)
            r2.P(r0)
            java.util.ArrayList r1 = r1.j1(r2)
            r2.J()
            return r1
    }

    public abstract com.apple.android.music.widget.WidgetConfigViewModel i1();

    public final java.util.ArrayList j1(p506z0.InterfaceC6988n r10) {
            r9 = this;
            r0 = -1378346879(0xffffffffadd81881, float:-2.4567239E-11)
            r10.P(r0)
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            com.apple.android.music.widget.WidgetConfigViewModel r1 = r9.i1()
            boolean r3 = r1.getUseDeviceTheme()
            r1 = 2132017643(0x7f1401eb, float:1.967357E38)
            java.lang.String r4 = O1.q.s(r10, r1)
            r1 = 2132017642(0x7f1401ea, float:1.9673568E38)
            java.lang.String r5 = O1.q.s(r10, r1)
            r1 = 1661185834(0x6303af2a, float:2.4291454E21)
            r10.P(r1)
            boolean r1 = r10.C(r9)
            java.lang.Object r2 = r10.A()
            if (r1 != 0) goto L35
            z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
            if (r2 != r1) goto L3e
        L35:
            Sb.w r2 = new Sb.w
            r1 = 4
            r2.<init>(r9, r1)
            r10.t(r2)
        L3e:
            r7 = r2
            oi.l r7 = (p308oi.l) r7
            r10.J()
            com.apple.android.music.settings2.model.b$b$e r2 = new com.apple.android.music.settings2.model.b$b$e
            r6 = 0
            r8 = 8
            r2.<init>(r3, r4, r5, r6, r7, r8)
            r0.add(r2)
            r10.J()
            return r0
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(android.os.Bundle r3) {
            r2 = this;
            super.onCreate(r3)
            android.os.Bundle r3 = r2.getArguments()
            r0 = 0
            if (r3 == 0) goto L11
            java.lang.String r1 = "appWidgetId"
            int r3 = r3.getInt(r1)
            goto L12
        L11:
            r3 = r0
        L12:
            r2.f65416a = r3
            if (r3 != 0) goto L28
            androidx.fragment.app.t r3 = r2.getActivity()
            if (r3 == 0) goto L1f
            r3.setResult(r0)
        L1f:
            androidx.fragment.app.t r2 = r2.getActivity()
            if (r2 == 0) goto L28
            r2.finish()
        L28:
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final android.view.View onCreateView(android.view.LayoutInflater r3, android.view.ViewGroup r4, android.os.Bundle r5) {
            r2 = this;
            java.lang.String r4 = "inflater"
            kotlin.jvm.internal.l.g(r3, r4)
            androidx.compose.ui.platform.ComposeView r3 = new androidx.compose.ui.platform.ComposeView
            android.content.Context r4 = r2.requireContext()
            java.lang.String r5 = "requireContext(...)"
            kotlin.jvm.internal.l.f(r4, r5)
            r5 = 0
            r0 = 0
            r1 = 6
            r3.<init>(r4, r5, r1, r0)
            p1.i1$c r4 = p1.i1.c.f67935a
            r3.setViewCompositionStrategy(r4)
            mc.s$b r4 = new mc.s$b
            r4.<init>(r2)
            H0.h r2 = new H0.h
            r5 = 780339863(0x2e830a97, float:5.9590714E-11)
            r0 = 1
            r2.<init>(r5, r4, r0)
            r3.setContent(r2)
            return r3
    }
}
