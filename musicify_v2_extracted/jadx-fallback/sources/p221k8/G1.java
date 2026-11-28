package p221k8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class G1 {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.q<S.InterfaceC2095v, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f61971a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ float f61972b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ android.content.Context f61973c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<p200j8.C, kotlin.Unit> f61974d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ p200j8.C f61975e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<p200j8.C, kotlin.Unit> f61976f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ p200j8.C f61977g;

        public a(java.lang.String r1, float r2, android.content.Context r3, p308oi.l<? super p200j8.C, kotlin.Unit> r4, p200j8.C r5, p308oi.l<? super p200j8.C, kotlin.Unit> r6, p200j8.C r7) {
                r0 = this;
                r0.<init>()
                r0.f61971a = r1
                r0.f61972b = r2
                r0.f61973c = r3
                r0.f61974d = r4
                r0.f61975e = r5
                r0.f61976f = r6
                r0.f61977g = r7
                return
        }

        @Override // p308oi.q
        public final kotlin.Unit invoke(S.InterfaceC2095v r13, p506z0.InterfaceC6988n r14, java.lang.Integer r15) {
                r12 = this;
                S.v r13 = (S.InterfaceC2095v) r13
                r3 = r14
                z0.n r3 = (p506z0.InterfaceC6988n) r3
                java.lang.Number r15 = (java.lang.Number) r15
                int r14 = r15.intValue()
                java.lang.String r15 = "$this$BoxWithConstraints"
                kotlin.jvm.internal.l.g(r13, r15)
                r15 = r14 & 6
                if (r15 != 0) goto L1e
                boolean r15 = r3.O(r13)
                if (r15 == 0) goto L1c
                r15 = 4
                goto L1d
            L1c:
                r15 = 2
            L1d:
                r14 = r14 | r15
            L1e:
                r14 = r14 & 19
                r15 = 18
                if (r14 != r15) goto L30
                boolean r14 = r3.j()
                if (r14 != 0) goto L2b
                goto L30
            L2b:
                r3.I()
                goto L10e
            L30:
                float r13 = r13.d()
                r14 = 1061158912(0x3f400000, float:0.75)
                float r13 = r13 * r14
                r14 = 420(0x1a4, float:5.89E-43)
                float r14 = (float) r14
                float r13 = java.lang.Math.min(r13, r14)
                O0.i$a r14 = O0.i.a.f14365a
                O0.i r13 = S.C2062f1.s(r14, r13)
                java.lang.String r14 = "concert_hub_location_tooltip"
                O0.i r13 = com.apple.android.music.utils.ExtensionsKt.b(r13, r14, r3)
                O0.e r14 = O0.c.a.f14339a
                r15 = 0
                m1.a0 r14 = S.C2076l.d(r14, r15)
                long r0 = r3.m()
                int r15 = java.lang.Long.hashCode(r0)
                z0.J0 r0 = r3.q()
                O0.i r13 = O0.h.c(r13, r3)
                o1.g$a r1 = p291o1.InterfaceC5563g.f66765I
                r1.getClass()
                o1.E$a r1 = p291o1.InterfaceC5563g.a.f66767b
                z0.c r2 = r3.k()
                if (r2 == 0) goto L111
                r3.G()
                boolean r2 = r3.g()
                if (r2 == 0) goto L7b
                r3.H(r1)
                goto L7e
            L7b:
                r3.r()
            L7e:
                o1.g$a$c r1 = p291o1.InterfaceC5563g.a.f66771f
                p506z0.H1.c(r14, r1, r3)
                o1.g$a$e r14 = p291o1.InterfaceC5563g.a.f66770e
                p506z0.H1.c(r0, r14, r3)
                java.lang.Integer r14 = java.lang.Integer.valueOf(r15)
                o1.g$a$b r15 = p291o1.InterfaceC5563g.a.f66772g
                p506z0.H1.a(r3, r14, r15)
                o1.g$a$a r14 = p291o1.InterfaceC5563g.a.f66773h
                p506z0.H1.b(r3, r14)
                o1.g$a$d r14 = p291o1.InterfaceC5563g.a.f66769d
                p506z0.H1.c(r13, r14, r3)
                r13 = 961640139(0x395176cb, float:1.9976047E-4)
                r3.P(r13)
                java.lang.Object r13 = r3.A()
                z0.n$a$a r14 = p506z0.InterfaceC6988n.a.f86081a
                if (r13 != r14) goto Lb2
                O.p0 r13 = new O.p0
                r15 = 5
                r13.<init>(r15)
                r3.t(r13)
            Lb2:
                r0 = r13
                oi.l r0 = (p308oi.l) r0
                r3.J()
                r13 = 961654178(0x3951ada2, float:1.9996476E-4)
                r3.P(r13)
                java.lang.String r5 = r12.f61971a
                boolean r13 = r3.O(r5)
                float r6 = r12.f61972b
                boolean r15 = r3.d(r6)
                r13 = r13 | r15
                android.content.Context r7 = r12.f61973c
                boolean r15 = r3.C(r7)
                r13 = r13 | r15
                oi.l<j8.C, kotlin.Unit> r8 = r12.f61974d
                boolean r15 = r3.O(r8)
                r13 = r13 | r15
                j8.C r9 = r12.f61975e
                boolean r15 = r3.O(r9)
                r13 = r13 | r15
                oi.l<j8.C, kotlin.Unit> r10 = r12.f61976f
                boolean r15 = r3.O(r10)
                r13 = r13 | r15
                j8.C r11 = r12.f61977g
                boolean r12 = r3.O(r11)
                r12 = r12 | r13
                java.lang.Object r13 = r3.A()
                if (r12 != 0) goto Lf6
                if (r13 != r14) goto Lff
            Lf6:
                k8.C1 r4 = new k8.C1
                r4.<init>(r5, r6, r7, r8, r9, r10, r11)
                r3.t(r4)
                r13 = r4
            Lff:
                r2 = r13
                oi.l r2 = (p308oi.l) r2
                r3.J()
                r1 = 0
                r4 = 6
                r5 = 2
                R1.e.b(r0, r1, r2, r3, r4, r5)
                r3.u()
            L10e:
                kotlin.Unit r12 = kotlin.Unit.f62964a
                return r12
            L111:
                Nj.K.g()
                r12 = 0
                throw r12
        }
    }

    public static final void a(p308oi.l<? super p200j8.C, kotlin.Unit> r9, p308oi.l<? super p200j8.C, kotlin.Unit> r10, p200j8.C r11, float r12, p200j8.C r13, p506z0.InterfaceC6988n r14, int r15) {
            java.lang.String r0 = "onLocationUpdated"
            kotlin.jvm.internal.l.g(r9, r0)
            java.lang.String r0 = "dismissLocationTooltip"
            kotlin.jvm.internal.l.g(r10, r0)
            java.lang.String r0 = "showTooltip"
            kotlin.jvm.internal.l.g(r11, r0)
            java.lang.String r0 = "locationFilterState"
            kotlin.jvm.internal.l.g(r13, r0)
            r0 = -1896578166(0xffffffff8ef4838a, float:-6.027731E-30)
            z0.q r8 = r14.i(r0)
            boolean r0 = r8.C(r9)
            if (r0 == 0) goto L23
            r0 = 4
            goto L24
        L23:
            r0 = 2
        L24:
            r0 = r0 | r15
            boolean r4 = r8.C(r10)
            if (r4 == 0) goto L2e
            r4 = 32
            goto L30
        L2e:
            r4 = 16
        L30:
            r0 = r0 | r4
            boolean r4 = r8.O(r11)
            if (r4 == 0) goto L3a
            r4 = 256(0x100, float:3.59E-43)
            goto L3c
        L3a:
            r4 = 128(0x80, float:1.8E-43)
        L3c:
            r0 = r0 | r4
            boolean r6 = r8.d(r12)
            if (r6 == 0) goto L46
            r6 = 2048(0x800, float:2.87E-42)
            goto L48
        L46:
            r6 = 1024(0x400, float:1.435E-42)
        L48:
            r0 = r0 | r6
            boolean r6 = r8.O(r13)
            if (r6 == 0) goto L52
            r6 = 16384(0x4000, float:2.2959E-41)
            goto L54
        L52:
            r6 = 8192(0x2000, float:1.148E-41)
        L54:
            r0 = r0 | r6
            r0 = r0 & 9363(0x2493, float:1.312E-41)
            r6 = 9362(0x2492, float:1.3119E-41)
            if (r0 != r6) goto L67
            boolean r0 = r8.j()
            if (r0 != 0) goto L62
            goto L67
        L62:
            r8.I()
            r4 = r8
            goto L93
        L67:
            r0 = 2132019067(0x7f14077b, float:1.9676458E38)
            java.lang.String r0 = O1.q.s(r8, r0)
            z0.E1 r6 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29972b
            java.lang.Object r6 = r8.y(r6)
            android.content.Context r6 = (android.content.Context) r6
            r1 = r0
            k8.G1$a r0 = new k8.G1$a
            r4 = r9
            r7 = r11
            r2 = r12
            r5 = r13
            r3 = r6
            r6 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r1 = -1165616160(0xffffffffba861be0, float:-0.0010231696)
            r2 = 1
            H0.h r3 = H0.i.c(r1, r2, r0, r8)
            r1 = 0
            r2 = 0
            r5 = 3072(0xc00, float:4.305E-42)
            r6 = 7
            r4 = r8
            S.C2093u.a(r1, r2, r3, r4, r5, r6)
        L93:
            z0.S0 r7 = r4.a0()
            if (r7 == 0) goto La6
            k8.B1 r0 = new k8.B1
            r1 = r9
            r2 = r10
            r3 = r11
            r4 = r12
            r5 = r13
            r6 = r15
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7.f85921d = r0
        La6:
            return
    }
}
