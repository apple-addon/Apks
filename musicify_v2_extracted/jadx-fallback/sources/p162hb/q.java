package p162hb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class q {

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.songcredits2.composables.SongCreditsScreenKt$SongCreditsScreen$1$1", f = "SongCreditsScreen.kt", l = {}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ N8.q f59174a;

        public a(N8.q r1, kotlin.coroutines.Continuation<? super hb.q.a> r2) {
                r0 = this;
                r0.f59174a = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                hb.q$a r1 = new hb.q$a
                N8.q r0 = r0.f59174a
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                hb.q$a r0 = (hb.q.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r2)
                N8.q r1 = r1.f59174a
                r2 = 0
                com.apple.android.music.metrics.c.i(r1, r2)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.q<U.InterfaceC2404d, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.songcredits2.viewmodel.a f59175a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p308oi.a<kotlin.Unit> f59176b;

        public b(com.apple.android.music.songcredits2.viewmodel.a r1, p308oi.a<kotlin.Unit> r2) {
                r0 = this;
                r0.<init>()
                r0.f59175a = r1
                r0.f59176b = r2
                return
        }

        @Override // p308oi.q
        public final kotlin.Unit invoke(U.InterfaceC2404d r2, p506z0.InterfaceC6988n r3, java.lang.Integer r4) {
                r1 = this;
                U.d r2 = (U.InterfaceC2404d) r2
                z0.n r3 = (p506z0.InterfaceC6988n) r3
                java.lang.Number r4 = (java.lang.Number) r4
                int r4 = r4.intValue()
                java.lang.String r0 = "$this$item"
                kotlin.jvm.internal.l.g(r2, r0)
                r2 = r4 & 17
                r4 = 16
                if (r2 != r4) goto L20
                boolean r2 = r3.j()
                if (r2 != 0) goto L1c
                goto L20
            L1c:
                r3.I()
                goto L38
            L20:
                com.apple.android.music.songcredits2.viewmodel.a r2 = r1.f59175a
                com.apple.android.music.songcredits2.viewmodel.a$c r2 = (com.apple.android.music.songcredits2.viewmodel.a.c) r2
                ib.d r2 = r2.f50550a
                oi.a<kotlin.Unit> r1 = r1.f59176b
                r4 = 0
                p162hb.l.a(r2, r1, r3, r4)
                O0.i$a r1 = O0.i.a.f14365a
                r2 = 32
                float r2 = (float) r2
                O0.i r1 = S.C2062f1.f(r1, r2)
                E1.M.c(r1, r3)
            L38:
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements p308oi.q<U.InterfaceC2404d, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p308oi.a<kotlin.Unit> f59177a;

        public c(p308oi.a<kotlin.Unit> r1) {
                r0 = this;
                r0.<init>()
                r0.f59177a = r1
                return
        }

        @Override // p308oi.q
        public final kotlin.Unit invoke(U.InterfaceC2404d r2, p506z0.InterfaceC6988n r3, java.lang.Integer r4) {
                r1 = this;
                U.d r2 = (U.InterfaceC2404d) r2
                z0.n r3 = (p506z0.InterfaceC6988n) r3
                java.lang.Number r4 = (java.lang.Number) r4
                int r4 = r4.intValue()
                java.lang.String r0 = "$this$item"
                kotlin.jvm.internal.l.g(r2, r0)
                r2 = r4 & 17
                r4 = 16
                if (r2 != r4) goto L20
                boolean r2 = r3.j()
                if (r2 != 0) goto L1c
                goto L20
            L1c:
                r3.I()
                goto L39
            L20:
                oi.a<kotlin.Unit> r1 = r1.f59177a
                r2 = 0
                p162hb.n.a(r1, r3, r2)
                O0.i$a r1 = O0.i.a.f14365a
                z0.E1 r2 = Rb.n.f17008c
                java.lang.Object r2 = r3.y(r2)
                bc.l r2 = (p036bc.l) r2
                float r2 = r2.f35823h
                O0.i r1 = S.C2062f1.f(r1, r2)
                E1.M.c(r1, r3)
            L39:
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements p308oi.q<U.InterfaceC2404d, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p183ib.c f59178a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.util.ArrayList f59179b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p308oi.p<ib.b.c, java.lang.Integer, kotlin.Unit> f59180c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p308oi.p<ib.b.c, java.lang.Integer, kotlin.Unit> f59181d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ N8.d f59182e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ int f59183f;

        public d(p183ib.c r1, java.util.ArrayList r2, p308oi.p r3, p308oi.p r4, N8.d r5, int r6) {
                r0 = this;
                r0.<init>()
                r0.f59178a = r1
                r0.f59179b = r2
                r0.f59180c = r3
                r0.f59181d = r4
                r0.f59182e = r5
                r0.f59183f = r6
                return
        }

        @Override // p308oi.q
        public final kotlin.Unit invoke(U.InterfaceC2404d r8, p506z0.InterfaceC6988n r9, java.lang.Integer r10) {
                r7 = this;
                U.d r8 = (U.InterfaceC2404d) r8
                r5 = r9
                z0.n r5 = (p506z0.InterfaceC6988n) r5
                java.lang.Number r10 = (java.lang.Number) r10
                int r9 = r10.intValue()
                java.lang.String r10 = "$this$item"
                kotlin.jvm.internal.l.g(r8, r10)
                r8 = r9 & 17
                r9 = 16
                if (r8 != r9) goto L21
                boolean r8 = r5.j()
                if (r8 != 0) goto L1d
                goto L21
            L1d:
                r5.I()
                goto L7b
            L21:
                ib.c r8 = r7.f59178a
                java.util.ArrayList r2 = r7.f59179b
                r6 = 0
                java.lang.String r0 = r8.f59761a
                java.lang.String r1 = r8.f59762b
                oi.p<ib.b$c, java.lang.Integer, kotlin.Unit> r3 = r7.f59180c
                oi.p<ib.b$c, java.lang.Integer, kotlin.Unit> r4 = r7.f59181d
                p162hb.j.b(r0, r1, r2, r3, r4, r5, r6)
                O0.i$a r9 = O0.i.a.f14365a
                z0.E1 r10 = Rb.n.f17008c
                java.lang.Object r10 = r5.y(r10)
                bc.l r10 = (p036bc.l) r10
                float r10 = r10.f35823h
                O0.i r9 = S.C2062f1.f(r9, r10)
                E1.M.c(r9, r5)
                N8.d r9 = r7.f59182e
                if (r9 == 0) goto L7b
                r10 = 1907311261(0x71af429d, float:1.735693E30)
                r5.P(r10)
                boolean r10 = r5.C(r8)
                int r7 = r7.f59183f
                boolean r0 = r5.e(r7)
                r10 = r10 | r0
                boolean r0 = r5.C(r9)
                r10 = r10 | r0
                java.lang.Object r0 = r5.A()
                if (r10 != 0) goto L68
                z0.n$a$a r10 = p506z0.InterfaceC6988n.a.f86081a
                if (r0 != r10) goto L71
            L68:
                hb.r r0 = new hb.r
                r10 = 0
                r0.<init>(r8, r7, r9, r10)
                r5.t(r0)
            L71:
                oi.p r0 = (p308oi.p) r0
                r5.J()
                java.lang.String r7 = r8.f59761a
                p506z0.V.g(r7, r0, r5)
            L7b:
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p308oi.a<kotlin.Unit> f59184a;

        public e(p308oi.a<kotlin.Unit> r1) {
                r0 = this;
                r0.<init>()
                r0.f59184a = r1
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r9, java.lang.Integer r10) {
                r8 = this;
                r5 = r9
                z0.n r5 = (p506z0.InterfaceC6988n) r5
                java.lang.Number r10 = (java.lang.Number) r10
                int r9 = r10.intValue()
                r9 = r9 & 3
                r10 = 2
                if (r9 != r10) goto L19
                boolean r9 = r5.j()
                if (r9 != 0) goto L15
                goto L19
            L15:
                r5.I()
                goto L27
            L19:
                Ba.C r0 = Ba.C.f988a
                r3 = 0
                r4 = 0
                r1 = 0
                oi.a<kotlin.Unit> r2 = r8.f59184a
                r6 = 24576(0x6000, float:3.4438E-41)
                r7 = 13
                r0.a(r1, r2, r3, r4, r5, r6, r7)
            L27:
                kotlin.Unit r8 = kotlin.Unit.f62964a
                return r8
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f {
    }

    public static final void a(com.apple.android.music.songcredits2.viewmodel.a r25, p308oi.a<kotlin.Unit> r26, p308oi.p<? super ib.b.c, ? super java.lang.Integer, kotlin.Unit> r27, p308oi.p<? super ib.b.c, ? super java.lang.Integer, kotlin.Unit> r28, p308oi.a<kotlin.Unit> r29, p308oi.a<kotlin.Unit> r30, p506z0.InterfaceC6988n r31, int r32) {
            r1 = r25
            r2 = r26
            r3 = r27
            r4 = r28
            r5 = r29
            r7 = r30
            java.lang.String r0 = "uiState"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "onLyricsClicked"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "onCreditArtistClicked"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "onCreditArtistLongClicked"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "onPlayButtonClicked"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "onClickOptionOverflow"
            kotlin.jvm.internal.l.g(r7, r0)
            r0 = 1417928854(0x5483e096, float:4.531269E12)
            r6 = r31
            z0.q r13 = r6.i(r0)
            boolean r0 = r13.O(r1)
            r6 = 2
            if (r0 == 0) goto L3c
            r0 = 4
            goto L3d
        L3c:
            r0 = r6
        L3d:
            r0 = r32 | r0
            boolean r8 = r13.C(r2)
            if (r8 == 0) goto L48
            r8 = 32
            goto L4a
        L48:
            r8 = 16
        L4a:
            r0 = r0 | r8
            boolean r8 = r13.C(r3)
            if (r8 == 0) goto L54
            r8 = 256(0x100, float:3.59E-43)
            goto L56
        L54:
            r8 = 128(0x80, float:1.8E-43)
        L56:
            r0 = r0 | r8
            boolean r8 = r13.C(r4)
            if (r8 == 0) goto L60
            r8 = 2048(0x800, float:2.87E-42)
            goto L62
        L60:
            r8 = 1024(0x400, float:1.435E-42)
        L62:
            r0 = r0 | r8
            boolean r8 = r13.C(r5)
            if (r8 == 0) goto L6c
            r8 = 16384(0x4000, float:2.2959E-41)
            goto L6e
        L6c:
            r8 = 8192(0x2000, float:1.148E-41)
        L6e:
            r0 = r0 | r8
            boolean r8 = r13.C(r7)
            if (r8 == 0) goto L78
            r8 = 131072(0x20000, float:1.83671E-40)
            goto L7a
        L78:
            r8 = 65536(0x10000, float:9.1835E-41)
        L7a:
            r0 = r0 | r8
            r8 = 74899(0x12493, float:1.04956E-40)
            r8 = r8 & r0
            r14 = 74898(0x12492, float:1.04954E-40)
            if (r8 != r14) goto L90
            boolean r8 = r13.j()
            if (r8 != 0) goto L8b
            goto L90
        L8b:
            r13.I()
            goto L254
        L90:
            z0.E1 r8 = Rb.n.f17014i
            java.lang.Object r8 = r13.y(r8)
            N8.q r8 = (N8.q) r8
            N8.d r14 = r8.getMetricImpressionLogger()
            kotlin.Unit r9 = kotlin.Unit.f62964a
            r10 = 769987793(0x2de514d1, float:2.604353E-11)
            r13.P(r10)
            boolean r10 = r13.C(r8)
            java.lang.Object r11 = r13.A()
            z0.n$a$a r15 = p506z0.InterfaceC6988n.a.f86081a
            r12 = 0
            if (r10 != 0) goto Lb3
            if (r11 != r15) goto Lbb
        Lb3:
            hb.q$a r11 = new hb.q$a
            r11.<init>(r8, r12)
            r13.t(r11)
        Lbb:
            oi.p r11 = (p308oi.p) r11
            r8 = 0
            r13.Y(r8)
            p506z0.V.g(r9, r11, r13)
            r9 = 769990354(0x2de51ed2, float:2.6047973E-11)
            r13.P(r9)
            java.lang.Object r9 = r13.A()
            if (r9 != r15) goto Le1
            java.lang.Class<hb.q$f> r9 = hb.q.f.class
            java.lang.reflect.Method r9 = r9.getEnclosingMethod()
            if (r9 == 0) goto Ldd
            java.lang.String r9 = r9.getName()
            goto Lde
        Ldd:
            r9 = r12
        Lde:
            r13.t(r9)
        Le1:
            java.lang.String r9 = (java.lang.String) r9
            r13.Y(r8)
            boolean r9 = r1 instanceof com.apple.android.music.songcredits2.viewmodel.a.b
            r10 = 1
            if (r9 == 0) goto Lf9
            r0 = -1899975359(0xffffffff8ec0ad41, float:-4.749849E-30)
            r13.P(r0)
            Sb.E1.a(r12, r13, r8, r10)
            r13.Y(r8)
            goto L254
        Lf9:
            boolean r9 = r1 instanceof com.apple.android.music.songcredits2.viewmodel.a.C0611a
            if (r9 == 0) goto L110
            r0 = -1899886482(0xffffffff8ec2086e, float:-4.783281E-30)
            r13.P(r0)
            r0 = r1
            com.apple.android.music.songcredits2.viewmodel.a$a r0 = (com.apple.android.music.songcredits2.viewmodel.a.C0611a) r0
            java.util.List<com.apple.android.music.mediaapi.models.Error> r0 = r0.f50548a
            Sb.C2189f1.d(r0, r12, r13, r8, r6)
            r13.Y(r8)
            goto L254
        L110:
            boolean r6 = r1 instanceof com.apple.android.music.songcredits2.viewmodel.a.c
            if (r6 == 0) goto L26f
            r6 = -1899645085(0xffffffff8ec5b763, float:-4.8740844E-30)
            r13.P(r6)
            O0.i$a r6 = O0.i.a.f14365a
            O0.e r9 = O0.c.a.f14339a
            m1.a0 r9 = S.C2076l.d(r9, r8)
            long r11 = r13.f86140T
            int r11 = java.lang.Long.hashCode(r11)
            z0.J0 r12 = r13.T()
            O0.i r10 = O0.h.c(r6, r13)
            o1.g$a r20 = p291o1.InterfaceC5563g.f66765I
            r20.getClass()
            o1.E$a r8 = p291o1.InterfaceC5563g.a.f66767b
            r13.G()
            boolean r1 = r13.f86139S
            if (r1 == 0) goto L142
            r13.H(r8)
            goto L145
        L142:
            r13.r()
        L145:
            o1.g$a$c r1 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r9, r1, r13)
            o1.g$a$e r1 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r12, r1, r13)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r11)
            o1.g$a$b r8 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r13, r1, r8)
            o1.g$a$a r1 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r13, r1)
            o1.g$a$d r1 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r10, r1, r13)
            r1 = 3
            r8 = 0
            U.L r21 = U.O.a(r8, r13, r1)
            mh.w r8 = Gj.f.m(r13)
            r9 = 6
            r10 = 0
            O0.i r6 = Gj.f.k(r6, r8, r10, r9)
            r9 = 2131099796(0x7f060094, float:1.7811955E38)
            long r11 = p411u1.a.a(r13, r9)
            V0.a0$a r9 = V0.a0.f23213a
            O0.i r6 = K.C1565w.b(r6, r11, r9)
            java.lang.String r9 = "song_credits_lazy_column"
            O0.i r22 = com.apple.android.music.utils.ExtensionsKt.b(r6, r9, r13)
            Sb.v r6 = Sb.C2298v.f20504a
            r6.getClass()
            r6 = 384(0x180, float:5.38E-43)
            r9 = 0
            S.T0 r1 = Sb.C2298v.e(r9, r10, r13, r6, r1)
            z0.E1 r6 = Rb.n.f17008c
            java.lang.Object r10 = r13.y(r6)
            bc.l r10 = (p036bc.l) r10
            float r10 = r10.f35817b
            java.lang.Object r6 = r13.y(r6)
            bc.l r6 = (p036bc.l) r6
            float r11 = r6.f35817b
            r20 = r9
            r9 = r10
            r10 = 0
            r12 = 0
            r6 = r14
            r14 = 10
            r23 = r6
            r24 = r8
            r6 = 16384(0x4000, float:2.2959E-41)
            r8 = r1
            r1 = 32
            S.T0 r10 = com.apple.android.music.utils.ExtensionsKt.e(r8, r9, r10, r11, r12, r13, r14)
            r8 = -577850390(0xffffffffdd8eb3ea, float:-1.2853525E18)
            r13.P(r8)
            r8 = r0 & 14
            r9 = 4
            if (r8 == r9) goto L1c6
            r8 = r20
            goto L1c7
        L1c6:
            r8 = 1
        L1c7:
            r9 = 57344(0xe000, float:8.0356E-41)
            r9 = r9 & r0
            if (r9 != r6) goto L1cf
            r6 = 1
            goto L1d1
        L1cf:
            r6 = r20
        L1d1:
            r6 = r6 | r8
            r8 = r0 & 112(0x70, float:1.57E-43)
            if (r8 != r1) goto L1d8
            r8 = 1
            goto L1da
        L1d8:
            r8 = r20
        L1da:
            r1 = r6 | r8
            r6 = r0 & 896(0x380, float:1.256E-42)
            r8 = 256(0x100, float:3.59E-43)
            if (r6 != r8) goto L1e4
            r8 = 1
            goto L1e6
        L1e4:
            r8 = r20
        L1e6:
            r1 = r1 | r8
            r0 = r0 & 7168(0x1c00, float:1.0045E-41)
            r6 = 2048(0x800, float:2.87E-42)
            if (r0 != r6) goto L1ef
            r8 = 1
            goto L1f1
        L1ef:
            r8 = r20
        L1f1:
            r0 = r1 | r8
            r6 = r23
            boolean r1 = r13.C(r6)
            r0 = r0 | r1
            java.lang.Object r1 = r13.A()
            if (r0 != 0) goto L206
            if (r1 != r15) goto L203
            goto L206
        L203:
            r8 = r20
            goto L218
        L206:
            hb.o r0 = new hb.o
            r1 = r3
            r3 = r2
            r2 = r5
            r5 = r4
            r4 = r1
            r1 = r25
            r8 = r20
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r13.t(r0)
            r1 = r0
        L218:
            r16 = r1
            oi.l r16 = (p308oi.l) r16
            r13.Y(r8)
            r14 = 0
            r15 = 0
            r11 = 0
            r12 = 0
            r17 = r13
            r13 = 0
            r18 = 0
            r19 = 504(0x1f8, float:7.06E-43)
            r0 = r8
            r9 = r21
            r8 = r22
            U.C2403c.a(r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            r13 = r17
            z0.E1 r1 = Rb.n.f17007b
            r2 = r24
            z0.P0 r1 = r1.b(r2)
            hb.q$e r2 = new hb.q$e
            r2.<init>(r7)
            r3 = -573007024(0xffffffffddd89b50, float:-1.9510196E18)
            r4 = 1
            H0.h r2 = H0.i.c(r3, r4, r2, r13)
            r3 = 56
            p506z0.F.a(r1, r2, r13, r3)
            r13.Y(r4)
            r13.Y(r0)
        L254:
            z0.S0 r8 = r13.a0()
            if (r8 == 0) goto L26e
            hb.p r0 = new hb.p
            r1 = r25
            r2 = r26
            r3 = r27
            r4 = r28
            r5 = r29
            r6 = r7
            r7 = r32
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r8.f85921d = r0
        L26e:
            return
        L26f:
            r0 = r8
            r1 = 769996228(0x2de535c4, float:2.6058163E-11)
            ai.n r0 = J3.A.a(r1, r13, r0)
            throw r0
    }
}
