package p057cb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class Y0 {

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.social.screens.SocialRoomScreenKt$LoadMoreEffect$1$1", f = "SocialRoomScreen.kt", l = {206}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f36841a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p308oi.a<java.lang.Integer> f36842b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f36843c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p308oi.a<kotlin.Unit> f36844d;

        /* JADX INFO: renamed from: cb.Y0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0448a<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ int f36845a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ p308oi.a<kotlin.Unit> f36846b;

            public C0448a(int r1, p308oi.a<kotlin.Unit> r2) {
                    r0 = this;
                    r0.<init>()
                    r0.f36845a = r1
                    r0.f36846b = r2
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(java.lang.Object r1, kotlin.coroutines.Continuation r2) {
                    r0 = this;
                    java.lang.Number r1 = (java.lang.Number) r1
                    int r1 = r1.intValue()
                    int r2 = r0.f36845a
                    int r2 = r2 + (-6)
                    if (r1 < r2) goto L11
                    oi.a<kotlin.Unit> r0 = r0.f36846b
                    r0.invoke()
                L11:
                    kotlin.Unit r0 = kotlin.Unit.f62964a
                    return r0
            }
        }

        public a(p308oi.a<java.lang.Integer> r1, int r2, p308oi.a<kotlin.Unit> r3, kotlin.coroutines.Continuation<? super cb.Y0.a> r4) {
                r0 = this;
                r0.f36842b = r1
                r0.f36843c = r2
                r0.f36844d = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                cb.Y0$a r3 = new cb.Y0$a
                int r0 = r2.f36843c
                oi.a<kotlin.Unit> r1 = r2.f36844d
                oi.a<java.lang.Integer> r2 = r2.f36842b
                r3.<init>(r2, r0, r1, r4)
                return r3
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                cb.Y0$a r0 = (cb.Y0.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f36841a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r6)
                goto L30
            Ld:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L15:
                p020ai.r.b(r6)
                oi.a<java.lang.Integer> r6 = r5.f36842b
                Qj.m0 r6 = C4.f.l(r6)
                cb.Y0$a$a r1 = new cb.Y0$a$a
                int r3 = r5.f36843c
                oi.a<kotlin.Unit> r4 = r5.f36844d
                r1.<init>(r3, r4)
                r5.f36841a = r2
                java.lang.Object r5 = r6.collect(r1, r5)
                if (r5 != r0) goto L30
                return r0
            L30:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.q<U.InterfaceC2404d, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f36847a;

        public b(java.lang.String r1) {
                r0 = this;
                r0.<init>()
                r0.f36847a = r1
                return
        }

        @Override // p308oi.q
        public final kotlin.Unit invoke(U.InterfaceC2404d r7, p506z0.InterfaceC6988n r8, java.lang.Integer r9) {
                r6 = this;
                U.d r7 = (U.InterfaceC2404d) r7
                r3 = r8
                z0.n r3 = (p506z0.InterfaceC6988n) r3
                java.lang.Number r9 = (java.lang.Number) r9
                int r8 = r9.intValue()
                java.lang.String r9 = "$this$item"
                kotlin.jvm.internal.l.g(r7, r9)
                r7 = r8 & 17
                r8 = 16
                if (r7 != r8) goto L21
                boolean r7 = r3.j()
                if (r7 != 0) goto L1d
                goto L21
            L1d:
                r3.I()
                goto L2c
            L21:
                Ba.C r0 = Ba.C.f988a
                java.lang.String r1 = r6.f36847a
                r2 = 0
                r4 = 384(0x180, float:5.38E-43)
                r5 = 2
                r0.d(r1, r2, r3, r4, r5)
            L2c:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements p308oi.a<kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<java.lang.String, kotlin.Unit> f36848a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p079db.g f36849b;

        public c(p308oi.l<? super java.lang.String, kotlin.Unit> r1, p079db.g r2) {
                r0 = this;
                r0.<init>()
                r0.f36848a = r1
                r0.f36849b = r2
                return
        }

        @Override // p308oi.a
        public final kotlin.Unit invoke() {
                r1 = this;
                db.g r0 = r1.f36849b
                java.lang.String r0 = r0.f56715a
                oi.l<java.lang.String, kotlin.Unit> r1 = r1.f36848a
                r1.invoke(r0)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements p308oi.a<kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p308oi.p<java.lang.Integer, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, kotlin.Unit> f36850a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f36851b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.social.viewmodel.c f36852c;

        public d(p308oi.p<? super java.lang.Integer, ? super java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, kotlin.Unit> r1, int r2, com.apple.android.music.social.viewmodel.c r3) {
                r0 = this;
                r0.<init>()
                r0.f36850a = r1
                r0.f36851b = r2
                r0.f36852c = r3
                return
        }

        @Override // p308oi.a
        public final kotlin.Unit invoke() {
                r2 = this;
                int r0 = r2.f36851b
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                com.apple.android.music.social.viewmodel.c r1 = r2.f36852c
                com.apple.android.music.social.viewmodel.c$e r1 = (com.apple.android.music.social.viewmodel.c.e) r1
                java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r1 = r1.f50519b
                oi.p<java.lang.Integer, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, kotlin.Unit> r2 = r2.f36850a
                r2.invoke(r0, r1)
                kotlin.Unit r2 = kotlin.Unit.f62964a
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements p308oi.a<kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<p079db.g, kotlin.Unit> f36853a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p079db.g f36854b;

        public e(p308oi.l<? super p079db.g, kotlin.Unit> r1, p079db.g r2) {
                r0 = this;
                r0.<init>()
                r0.f36853a = r1
                r0.f36854b = r2
                return
        }

        @Override // p308oi.a
        public final kotlin.Unit invoke() {
                r1 = this;
                oi.l<db.g, kotlin.Unit> r0 = r1.f36853a
                db.g r1 = r1.f36854b
                r0.invoke(r1)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f implements p308oi.q<V.InterfaceC2530v, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f36855a;

        public f(java.lang.String r1) {
                r0 = this;
                r0.<init>()
                r0.f36855a = r1
                return
        }

        @Override // p308oi.q
        public final kotlin.Unit invoke(V.InterfaceC2530v r7, p506z0.InterfaceC6988n r8, java.lang.Integer r9) {
                r6 = this;
                V.v r7 = (V.InterfaceC2530v) r7
                r3 = r8
                z0.n r3 = (p506z0.InterfaceC6988n) r3
                java.lang.Number r9 = (java.lang.Number) r9
                int r8 = r9.intValue()
                java.lang.String r9 = "$this$item"
                kotlin.jvm.internal.l.g(r7, r9)
                r7 = r8 & 17
                r8 = 16
                if (r7 != r8) goto L21
                boolean r7 = r3.j()
                if (r7 != 0) goto L1d
                goto L21
            L1d:
                r3.I()
                goto L2c
            L21:
                Ba.C r0 = Ba.C.f988a
                java.lang.String r1 = r6.f36855a
                r2 = 0
                r4 = 384(0x180, float:5.38E-43)
                r5 = 2
                r0.d(r1, r2, r3, r4, r5)
            L2c:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g implements p308oi.r<V.InterfaceC2530v, java.lang.Integer, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.social.viewmodel.c f36856a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p308oi.q<java.lang.Integer, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType, kotlin.Unit> f36857b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p308oi.p<java.lang.Integer, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, kotlin.Unit> f36858c;

        public g(com.apple.android.music.social.viewmodel.c r1, p308oi.q<? super java.lang.Integer, ? super java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, ? super com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType, kotlin.Unit> r2, p308oi.p<? super java.lang.Integer, ? super java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, kotlin.Unit> r3) {
                r0 = this;
                r0.<init>()
                r0.f36856a = r1
                r0.f36857b = r2
                r0.f36858c = r3
                return
        }

        @Override // p308oi.r
        public final kotlin.Unit invoke(V.InterfaceC2530v r15, java.lang.Integer r16, p506z0.InterfaceC6988n r17, java.lang.Integer r18) {
                r14 = this;
                r0 = r15
                V.v r0 = (V.InterfaceC2530v) r0
                r1 = r16
                java.lang.Number r1 = (java.lang.Number) r1
                int r4 = r1.intValue()
                r12 = r17
                z0.n r12 = (p506z0.InterfaceC6988n) r12
                r1 = r18
                java.lang.Number r1 = (java.lang.Number) r1
                int r1 = r1.intValue()
                java.lang.String r2 = "$this$items"
                kotlin.jvm.internal.l.g(r0, r2)
                r0 = r1 & 48
                if (r0 != 0) goto L2c
                boolean r0 = r12.e(r4)
                if (r0 == 0) goto L29
                r0 = 32
                goto L2b
            L29:
                r0 = 16
            L2b:
                r1 = r1 | r0
            L2c:
                r0 = r1 & 145(0x91, float:2.03E-43)
                r2 = 144(0x90, float:2.02E-43)
                if (r0 != r2) goto L3d
                boolean r0 = r12.j()
                if (r0 != 0) goto L39
                goto L3d
            L39:
                r12.I()
                goto L61
            L3d:
                z0.E1 r0 = Rb.n.f17013h
                java.lang.Object r0 = r12.y(r0)
                r2 = r0
                Zb.g r2 = (Zb.g) r2
                O0.i$a r3 = O0.i.a.f14365a
                com.apple.android.music.social.viewmodel.c r0 = r14.f36856a
                com.apple.android.music.social.viewmodel.c$a r0 = (com.apple.android.music.social.viewmodel.c.a) r0
                java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r5 = r0.f50514a
                W8.d r6 = W8.d.Stacked
                r0 = r1 & 112(0x70, float:1.57E-43)
                r1 = 100887558(0x6036c06, float:2.4717725E-35)
                r13 = r0 | r1
                r8 = 0
                oi.q<java.lang.Integer, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType, kotlin.Unit> r9 = r14.f36857b
                r7 = 0
                oi.p<java.lang.Integer, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, kotlin.Unit> r10 = r14.f36858c
                r11 = 0
                r2.a(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            L61:
                kotlin.Unit r14 = kotlin.Unit.f62964a
                return r14
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p308oi.a<kotlin.Unit> f36859a;

        public h(p308oi.a<kotlin.Unit> r1) {
                r0 = this;
                r0.<init>()
                r0.f36859a = r1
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
                goto L26
            L19:
                Ba.C r0 = Ba.C.f988a
                r3 = 0
                oi.a<kotlin.Unit> r4 = r8.f36859a
                r1 = 0
                r2 = 0
                r6 = 24576(0x6000, float:3.4438E-41)
                r7 = 7
                r0.a(r1, r2, r3, r4, r5, r6, r7)
            L26:
                kotlin.Unit r8 = kotlin.Unit.f62964a
                return r8
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i implements p308oi.l<java.lang.Integer, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p057cb.W0 f36860a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.util.List f36861b;

        public i(p057cb.W0 r1, java.util.List r2) {
                r0 = this;
                r0.<init>()
                r0.f36860a = r1
                r0.f36861b = r2
                return
        }

        @Override // p308oi.l
        public final java.lang.Object invoke(java.lang.Integer r3) {
                r2 = this;
                java.lang.Number r3 = (java.lang.Number) r3
                int r3 = r3.intValue()
                java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
                java.util.List r1 = r2.f36861b
                java.lang.Object r3 = r1.get(r3)
                cb.W0 r2 = r2.f36860a
                java.lang.Object r2 = r2.invoke(r0, r3)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j implements p308oi.l<java.lang.Integer, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.util.List f36862a;

        public j(java.util.List r1) {
                r0 = this;
                r0.<init>()
                r0.f36862a = r1
                return
        }

        @Override // p308oi.l
        public final java.lang.Object invoke(java.lang.Integer r1) {
                r0 = this;
                java.lang.Number r1 = (java.lang.Number) r1
                int r1 = r1.intValue()
                java.util.List r0 = r0.f36862a
                r0.get(r1)
                r0 = 0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class k implements p308oi.r<U.InterfaceC2404d, java.lang.Integer, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.util.List f36863a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.social.viewmodel.c f36864b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p308oi.l f36865c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p308oi.p f36866d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ p308oi.l f36867e;

        public k(java.util.List r1, com.apple.android.music.social.viewmodel.c r2, p308oi.l r3, p308oi.p r4, p308oi.l r5) {
                r0 = this;
                r0.<init>()
                r0.f36863a = r1
                r0.f36864b = r2
                r0.f36865c = r3
                r0.f36866d = r4
                r0.f36867e = r5
                return
        }

        @Override // p308oi.r
        public final kotlin.Unit invoke(U.InterfaceC2404d r11, java.lang.Integer r12, p506z0.InterfaceC6988n r13, java.lang.Integer r14) {
                r10 = this;
                U.d r11 = (U.InterfaceC2404d) r11
                java.lang.Number r12 = (java.lang.Number) r12
                int r12 = r12.intValue()
                r5 = r13
                z0.n r5 = (p506z0.InterfaceC6988n) r5
                java.lang.Number r14 = (java.lang.Number) r14
                int r13 = r14.intValue()
                r14 = r13 & 6
                if (r14 != 0) goto L20
                boolean r11 = r5.O(r11)
                if (r11 == 0) goto L1d
                r11 = 4
                goto L1e
            L1d:
                r11 = 2
            L1e:
                r11 = r11 | r13
                goto L21
            L20:
                r11 = r13
            L21:
                r13 = r13 & 48
                r14 = 32
                if (r13 != 0) goto L32
                boolean r13 = r5.e(r12)
                if (r13 == 0) goto L2f
                r13 = r14
                goto L31
            L2f:
                r13 = 16
            L31:
                r11 = r11 | r13
            L32:
                r13 = r11 & 147(0x93, float:2.06E-43)
                r0 = 1
                r1 = 146(0x92, float:2.05E-43)
                r2 = 0
                if (r13 == r1) goto L3c
                r13 = r0
                goto L3d
            L3c:
                r13 = r2
            L3d:
                r1 = r11 & 1
                boolean r13 = r5.s(r1, r13)
                if (r13 == 0) goto Lf9
                java.util.List r13 = r10.f36863a
                java.lang.Object r13 = r13.get(r12)
                db.g r13 = (p079db.g) r13
                r1 = -27546739(0xfffffffffe5bab8d, float:-7.299792E37)
                r5.P(r1)
                com.apple.android.music.social.viewmodel.c r1 = r10.f36864b
                r3 = r1
                com.apple.android.music.social.viewmodel.c$e r3 = (com.apple.android.music.social.viewmodel.c.e) r3
                java.util.List<db.g> r3 = r3.f50518a
                int r3 = p042bi.o.s(r3)
                if (r12 >= r3) goto L63
                r3 = r1
                r1 = r0
                goto L65
            L63:
                r3 = r1
                r1 = r2
            L65:
                r4 = -1524904053(0xffffffffa51bcf8b, float:-1.3514425E-16)
                r5.P(r4)
                oi.l r4 = r10.f36865c
                boolean r6 = r5.O(r4)
                boolean r7 = r5.O(r13)
                r6 = r6 | r7
                java.lang.Object r7 = r5.A()
                z0.n$a$a r8 = p506z0.InterfaceC6988n.a.f86081a
                if (r6 != 0) goto L80
                if (r7 != r8) goto L88
            L80:
                cb.Y0$c r7 = new cb.Y0$c
                r7.<init>(r4, r13)
                r5.t(r7)
            L88:
                oi.a r7 = (p308oi.a) r7
                r5.J()
                r4 = -1524901731(0xffffffffa51bd89d, float:-1.3517498E-16)
                r5.P(r4)
                oi.p r4 = r10.f36866d
                boolean r6 = r5.O(r4)
                r9 = r11 & 112(0x70, float:1.57E-43)
                r9 = r9 ^ 48
                if (r9 <= r14) goto La5
                boolean r9 = r5.e(r12)
                if (r9 != 0) goto Lab
            La5:
                r11 = r11 & 48
                if (r11 != r14) goto Laa
                goto Lab
            Laa:
                r0 = r2
            Lab:
                r11 = r6 | r0
                boolean r14 = r5.O(r3)
                r11 = r11 | r14
                java.lang.Object r14 = r5.A()
                if (r11 != 0) goto Lba
                if (r14 != r8) goto Lc2
            Lba:
                cb.Y0$d r14 = new cb.Y0$d
                r14.<init>(r4, r12, r3)
                r5.t(r14)
            Lc2:
                r3 = r14
                oi.a r3 = (p308oi.a) r3
                r5.J()
                r11 = -1524898775(0xffffffffa51be429, float:-1.352141E-16)
                r5.P(r11)
                oi.l r10 = r10.f36867e
                boolean r11 = r5.O(r10)
                boolean r12 = r5.O(r13)
                r11 = r11 | r12
                java.lang.Object r12 = r5.A()
                if (r11 != 0) goto Le1
                if (r12 != r8) goto Le9
            Le1:
                cb.Y0$e r12 = new cb.Y0$e
                r12.<init>(r10, r13)
                r5.t(r12)
            Le9:
                r4 = r12
                oi.a r4 = (p308oi.a) r4
                r5.J()
                r6 = 0
                r0 = r13
                r2 = r7
                p057cb.Y0.d(r0, r1, r2, r3, r4, r5, r6)
                r5.J()
                goto Lfc
            Lf9:
                r5.I()
            Lfc:
                kotlin.Unit r10 = kotlin.Unit.f62964a
                return r10
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f36868a = null;

        static {
                com.apple.android.music.model.SocialProfileStatus[] r0 = com.apple.android.music.model.SocialProfileStatus.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.android.music.model.SocialProfileStatus r1 = com.apple.android.music.model.SocialProfileStatus.PROFILE_FOLLOWING     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                com.apple.android.music.model.SocialProfileStatus r1 = com.apple.android.music.model.SocialProfileStatus.PROFILE_FOLLOW_REQUESTED     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                cb.Y0.l.f36868a = r0
                return
        }
    }

    public static final void a(com.apple.android.music.model.SocialProfileStatus r33, p308oi.a<kotlin.Unit> r34, p506z0.InterfaceC6988n r35, int r36) {
            r0 = r33
            r5 = r34
            r7 = r36
            r1 = -1725387272(0xffffffff9928adf8, float:-8.720529E-24)
            r2 = r35
            z0.q r8 = r2.i(r1)
            r1 = r7 & 6
            r2 = 2
            if (r1 != 0) goto L1f
            boolean r1 = r8.O(r0)
            if (r1 == 0) goto L1c
            r1 = 4
            goto L1d
        L1c:
            r1 = r2
        L1d:
            r1 = r1 | r7
            goto L20
        L1f:
            r1 = r7
        L20:
            r3 = r7 & 48
            if (r3 != 0) goto L30
            boolean r3 = r8.C(r5)
            if (r3 == 0) goto L2d
            r3 = 32
            goto L2f
        L2d:
            r3 = 16
        L2f:
            r1 = r1 | r3
        L30:
            r1 = r1 & 19
            r3 = 18
            if (r1 != r3) goto L43
            boolean r1 = r8.j()
            if (r1 != 0) goto L3d
            goto L43
        L3d:
            r8.I()
            r2 = r8
            goto L1a6
        L43:
            z0.E1 r1 = Rb.n.f17009d
            java.lang.Object r3 = r8.y(r1)
            bc.a r3 = (p036bc.a) r3
            long r3 = r3.f35652i
            int[] r6 = cb.Y0.l.f36868a
            int r9 = r0.ordinal()
            r9 = r6[r9]
            r10 = 1
            r11 = 0
            if (r9 == r10) goto L71
            if (r9 == r2) goto L66
            r9 = -1977278351(0xffffffff8a252071, float:-7.9505626E-33)
            r12 = 2132019888(0x7f140ab0, float:1.9678124E38)
            java.lang.String r9 = I.W.c(r8, r9, r12, r8, r11)
            goto L7b
        L66:
            r9 = -1977280876(0xffffffff8a251694, float:-7.9487075E-33)
            r12 = 2132019885(0x7f140aad, float:1.9678118E38)
            java.lang.String r9 = I.W.c(r8, r9, r12, r8, r11)
            goto L7b
        L71:
            r9 = -1977284467(0xffffffff8a25088d, float:-7.946069E-33)
            r12 = 2132019886(0x7f140aae, float:1.967812E38)
            java.lang.String r9 = I.W.c(r8, r9, r12, r8, r11)
        L7b:
            int r12 = r0.ordinal()
            r6 = r6[r12]
            if (r6 == r10) goto L8b
            if (r6 == r2) goto L88
            Sb.u3 r2 = Sb.EnumC2295u3.Filled
            goto L8d
        L88:
            Sb.u3 r2 = Sb.EnumC2295u3.OutlinedSecondary
            goto L8d
        L8b:
            Sb.u3 r2 = Sb.EnumC2295u3.OutlinedKey
        L8d:
            r6 = -1977266056(0xffffffff8a255078, float:-7.9595955E-33)
            r8.P(r6)
            Sb.u3 r6 = Sb.EnumC2295u3.Filled
            if (r2 != r6) goto La5
            kotlin.Pair r1 = new kotlin.Pair
            long r12 = V0.C2558y.f23307e
            V0.y r2 = new V0.y
            r2.<init>(r12)
            r6 = 0
            r1.<init>(r2, r6)
            goto Ldd
        La5:
            Sb.u3 r6 = Sb.EnumC2295u3.OutlinedKey
            if (r2 != r6) goto Lb9
            kotlin.Pair r1 = new kotlin.Pair
            V0.y r2 = new V0.y
            r2.<init>(r3)
            V0.y r6 = new V0.y
            r6.<init>(r3)
            r1.<init>(r2, r6)
            goto Ldd
        Lb9:
            Sb.u3 r6 = Sb.EnumC2295u3.OutlinedSecondary
            if (r2 != r6) goto L1b4
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.Object r6 = r8.y(r1)
            bc.a r6 = (p036bc.a) r6
            long r12 = r6.f35614A
            V0.y r6 = new V0.y
            r6.<init>(r12)
            java.lang.Object r1 = r8.y(r1)
            bc.a r1 = (p036bc.a) r1
            long r12 = r1.f35614A
            V0.y r1 = new V0.y
            r1.<init>(r12)
            r2.<init>(r6, r1)
            r1 = r2
        Ldd:
            r8.Y(r11)
            java.lang.Object r2 = r1.component1()
            V0.y r2 = (V0.C2558y) r2
            long r12 = r2.f23313a
            java.lang.Object r1 = r1.component2()
            V0.y r1 = (V0.C2558y) r1
            O0.i$a r2 = O0.i.a.f14365a
            float r6 = p057cb.B.f36668i
            a0.g r14 = p003a0.h.a(r6)
            O0.i r14 = Kf.f.f(r2, r14)
            if (r1 == 0) goto L109
            float r3 = p057cb.B.f36669j
            a0.g r4 = p003a0.h.a(r6)
            long r10 = r1.f23313a
            O0.i r1 = K.E.a(r3, r10, r2, r4)
            goto L10f
        L109:
            V0.a0$a r1 = V0.a0.f23213a
            O0.i r1 = K.C1565w.b(r2, r3, r1)
        L10f:
            O0.i r1 = r14.d1(r1)
            r3 = 0
            r4 = 0
            r2 = 0
            r6 = 15
            O0.i r1 = K.U.c(r1, r2, r3, r4, r5, r6)
            float r2 = p057cb.B.f36670k
            float r3 = p057cb.B.l
            O0.i r1 = S.O0.g(r1, r2, r3)
            O0.e r2 = O0.c.a.f14343e
            r15 = 0
            m1.a0 r2 = S.C2076l.d(r2, r15)
            long r3 = r8.f86140T
            int r3 = java.lang.Long.hashCode(r3)
            z0.J0 r4 = r8.T()
            O0.i r1 = O0.h.c(r1, r8)
            o1.g$a r6 = p291o1.InterfaceC5563g.f66765I
            r6.getClass()
            o1.E$a r6 = p291o1.InterfaceC5563g.a.f66767b
            r8.G()
            boolean r10 = r8.f86139S
            if (r10 == 0) goto L14b
            r8.H(r6)
            goto L14e
        L14b:
            r8.r()
        L14e:
            o1.g$a$c r6 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r2, r6, r8)
            o1.g$a$e r2 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r4, r2, r8)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r3)
            o1.g$a$b r3 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r8, r2, r3)
            o1.g$a$a r2 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r8, r2)
            o1.g$a$d r2 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r1, r2, r8)
            z0.E1 r1 = Rb.n.f17010e
            java.lang.Object r1 = r8.y(r1)
            bc.g r1 = (p036bc.g) r1
            g8.a r1 = r1.f35719x
            z1.X r28 = r1.d(r8)
            r27 = 0
            r30 = 0
            r29 = r8
            r8 = r9
            r9 = 0
            r10 = r12
            r12 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r23 = 0
            r24 = 0
            r25 = 1
            r26 = 0
            r31 = 24576(0x6000, float:3.4438E-41)
            r32 = 114682(0x1bffa, float:1.60704E-40)
            r1 = 1
            p446w0.S5.b(r8, r9, r10, r12, r14, r15, r16, r17, r19, r20, r21, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32)
            r2 = r29
            r2.Y(r1)
        L1a6:
            z0.S0 r1 = r2.a0()
            if (r1 == 0) goto L1b3
            cb.R0 r2 = new cb.R0
            r2.<init>(r0, r5, r7)
            r1.f85921d = r2
        L1b3:
            return
        L1b4:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
    }

    public static final void b(int r8, p308oi.a<java.lang.Integer> r9, p308oi.a<kotlin.Unit> r10, p506z0.InterfaceC6988n r11, int r12) {
            r0 = 129195190(0x7b35cb6, float:2.6987417E-34)
            z0.q r11 = r11.i(r0)
            r0 = r12 & 6
            r1 = 4
            if (r0 != 0) goto L17
            boolean r0 = r11.e(r8)
            if (r0 == 0) goto L14
            r0 = r1
            goto L15
        L14:
            r0 = 2
        L15:
            r0 = r0 | r12
            goto L18
        L17:
            r0 = r12
        L18:
            r2 = r12 & 48
            r3 = 32
            if (r2 != 0) goto L29
            boolean r2 = r11.C(r9)
            if (r2 == 0) goto L26
            r2 = r3
            goto L28
        L26:
            r2 = 16
        L28:
            r0 = r0 | r2
        L29:
            r2 = r12 & 384(0x180, float:5.38E-43)
            r4 = 256(0x100, float:3.59E-43)
            if (r2 != 0) goto L3a
            boolean r2 = r11.C(r10)
            if (r2 == 0) goto L37
            r2 = r4
            goto L39
        L37:
            r2 = 128(0x80, float:1.8E-43)
        L39:
            r0 = r0 | r2
        L3a:
            r2 = r0 & 147(0x93, float:2.06E-43)
            r5 = 146(0x92, float:2.05E-43)
            if (r2 != r5) goto L4b
            boolean r2 = r11.j()
            if (r2 != 0) goto L47
            goto L4b
        L47:
            r11.I()
            goto L89
        L4b:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r8)
            r5 = 1189572847(0x46e770ef, float:29624.467)
            r11.P(r5)
            r5 = r0 & 112(0x70, float:1.57E-43)
            r6 = 0
            r7 = 1
            if (r5 != r3) goto L5d
            r3 = r7
            goto L5e
        L5d:
            r3 = r6
        L5e:
            r5 = r0 & 14
            if (r5 != r1) goto L64
            r1 = r7
            goto L65
        L64:
            r1 = r6
        L65:
            r1 = r1 | r3
            r0 = r0 & 896(0x380, float:1.256E-42)
            if (r0 != r4) goto L6b
            goto L6c
        L6b:
            r7 = r6
        L6c:
            r0 = r1 | r7
            java.lang.Object r1 = r11.A()
            if (r0 != 0) goto L78
            z0.n$a$a r0 = p506z0.InterfaceC6988n.a.f86081a
            if (r1 != r0) goto L81
        L78:
            cb.Y0$a r1 = new cb.Y0$a
            r0 = 0
            r1.<init>(r9, r8, r10, r0)
            r11.t(r1)
        L81:
            oi.p r1 = (p308oi.p) r1
            r11.Y(r6)
            p506z0.V.g(r2, r1, r11)
        L89:
            z0.S0 r11 = r11.a0()
            if (r11 == 0) goto L96
            cb.V0 r0 = new cb.V0
            r0.<init>(r8, r9, r10, r12)
            r11.f85921d = r0
        L96:
            return
    }

    public static final void c(java.lang.String r36, java.lang.String r37, p506z0.InterfaceC6988n r38, int r39) {
            r0 = r36
            r1 = r37
            r9 = r39
            r2 = -1432993196(0xffffffffaa964254, float:-2.6691377E-13)
            r3 = r38
            z0.q r6 = r3.i(r2)
            boolean r2 = r6.O(r0)
            r3 = 2
            if (r2 == 0) goto L18
            r2 = 4
            goto L19
        L18:
            r2 = r3
        L19:
            r2 = r2 | r9
            boolean r4 = r6.O(r1)
            if (r4 == 0) goto L23
            r4 = 32
            goto L25
        L23:
            r4 = 16
        L25:
            r2 = r2 | r4
            r4 = r2 & 19
            r5 = 18
            if (r4 != r5) goto L38
            boolean r4 = r6.j()
            if (r4 != 0) goto L33
            goto L38
        L33:
            r6.I()
            goto L1b6
        L38:
            O0.i$a r4 = O0.i.a.f14365a
            float r5 = p057cb.B.f36663d
            O0.i r5 = S.C2062f1.n(r4, r5)
            a0.g r7 = p003a0.h.f28635a
            O0.i r5 = Kf.f.f(r5, r7)
            r8 = 2131100528(0x7f060370, float:1.781344E38)
            long r10 = p411u1.a.a(r6, r8)
            V0.y r8 = new V0.y
            r8.<init>(r10)
            r10 = 2131100529(0x7f060371, float:1.7813442E38)
            long r10 = p411u1.a.a(r6, r10)
            V0.y r12 = new V0.y
            r12.<init>(r10)
            V0.y[] r8 = new V0.C2558y[]{r8, r12}
            java.util.List r8 = p042bi.o.t(r8)
            r10 = 0
            r11 = 14
            V0.S r8 = V0.AbstractC2555v.a.g(r8, r10, r10, r11)
            r10 = 0
            r12 = 6
            O0.i r5 = K.C1565w.a(r5, r8, r10, r12)
            O0.e r8 = O0.c.a.f14343e
            r10 = 0
            m1.a0 r8 = S.C2076l.d(r8, r10)
            long r13 = r6.f86140T
            int r13 = java.lang.Long.hashCode(r13)
            z0.J0 r14 = r6.T()
            O0.i r5 = O0.h.c(r5, r6)
            o1.g$a r15 = p291o1.InterfaceC5563g.f66765I
            r15.getClass()
            o1.E$a r15 = p291o1.InterfaceC5563g.a.f66767b
            r6.G()
            r38 = r11
            boolean r11 = r6.f86139S
            if (r11 == 0) goto L9c
            r6.H(r15)
            goto L9f
        L9c:
            r6.r()
        L9f:
            o1.g$a$c r11 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r8, r11, r6)
            o1.g$a$e r8 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r14, r8, r6)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r13)
            o1.g$a$b r11 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r6, r8, r11)
            o1.g$a$a r8 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r6, r8)
            o1.g$a$d r8 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r5, r8, r6)
            r11 = 1
            if (r1 == 0) goto Lec
            r3 = -399138979(0xffffffffe8359f5d, float:-3.4307523E24)
            r6.P(r3)
            m1.k$a$a r3 = p252m1.InterfaceC5453k.a.f64979a
            r5 = 1065353216(0x3f800000, float:1.0)
            O0.i r4 = S.C2062f1.d(r4, r5)
            O0.i r4 = Kf.f.f(r4, r7)
            int r2 = r2 >> 3
            r2 = r2 & 14
            r5 = 1572912(0x180030, float:2.204119E-39)
            r7 = r2 | r5
            r2 = 0
            r5 = 0
            r8 = 4024(0xfb8, float:5.639E-42)
            r35 = r4
            r4 = r3
            r3 = r35
            Y5.r.b(r1, r2, r3, r4, r5, r6, r7, r8)
            r6.Y(r10)
            r3 = r11
            goto L1b3
        Lec:
            r2 = -398851857(0xffffffffe83a00ef, float:-3.5135096E24)
            r6.P(r2)
            java.lang.CharSequence r2 = Gj.A.k0(r0)
            java.lang.String r2 = r2.toString()
            java.lang.String r4 = " "
            java.lang.String[] r4 = new java.lang.String[]{r4}
            java.util.List r2 = Gj.A.a0(r2, r4, r12)
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r2 = r2.iterator()
        L10f:
            boolean r5 = r2.hasNext()
            if (r5 == 0) goto L126
            java.lang.Object r5 = r2.next()
            r7 = r5
            java.lang.String r7 = (java.lang.String) r7
            int r7 = r7.length()
            if (r7 <= 0) goto L10f
            r4.add(r5)
            goto L10f
        L126:
            int r2 = r4.size()
            if (r2 < r3) goto L158
            java.lang.Object r2 = r4.get(r10)
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            char r2 = Gj.B.n0(r2)
            char r2 = java.lang.Character.toUpperCase(r2)
            java.lang.Object r3 = r4.get(r11)
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
            char r3 = Gj.B.n0(r3)
            char r3 = java.lang.Character.toUpperCase(r3)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r2)
            r4.append(r3)
            java.lang.String r2 = r4.toString()
            goto L173
        L158:
            int r2 = r4.size()
            if (r2 != r11) goto L171
            java.lang.Object r2 = r4.get(r10)
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            char r2 = Gj.B.n0(r2)
            char r2 = java.lang.Character.toUpperCase(r2)
            java.lang.String r2 = java.lang.String.valueOf(r2)
            goto L173
        L171:
            java.lang.String r2 = ""
        L173:
            z0.E1 r3 = Rb.n.f17010e
            java.lang.Object r3 = r6.y(r3)
            bc.g r3 = (p036bc.g) r3
            g8.a r3 = r3.f35706i
            z1.X r30 = r3.d(r6)
            long r12 = V0.C2558y.f23307e
            r29 = 0
            r32 = 384(0x180, float:5.38E-43)
            r3 = r11
            r11 = 0
            r14 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            r33 = 0
            r34 = 131066(0x1fffa, float:1.83663E-40)
            r31 = r10
            r10 = r2
            r2 = r31
            r31 = r6
            p446w0.S5.b(r10, r11, r12, r14, r16, r17, r18, r19, r21, r22, r23, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34)
            r6.Y(r2)
        L1b3:
            r6.Y(r3)
        L1b6:
            z0.S0 r2 = r6.a0()
            if (r2 == 0) goto L1c4
            N.e r3 = new N.e
            r4 = 1
            r3.<init>(r9, r4, r0, r1)
            r2.f85921d = r3
        L1c4:
            return
    }

    public static final void d(p079db.g r35, boolean r36, p308oi.a<kotlin.Unit> r37, p308oi.a<kotlin.Unit> r38, p308oi.a<kotlin.Unit> r39, p506z0.InterfaceC6988n r40, int r41) {
            r1 = r35
            r2 = r36
            r3 = r37
            r4 = r38
            r5 = r39
            r0 = -1722501069(0xffffffff9954b833, float:-1.0997342E-23)
            r6 = r40
            z0.q r10 = r6.i(r0)
            boolean r0 = r10.O(r1)
            if (r0 == 0) goto L1b
            r0 = 4
            goto L1c
        L1b:
            r0 = 2
        L1c:
            r0 = r41 | r0
            boolean r6 = r10.c(r2)
            if (r6 == 0) goto L27
            r6 = 32
            goto L29
        L27:
            r6 = 16
        L29:
            r0 = r0 | r6
            boolean r6 = r10.C(r3)
            if (r6 == 0) goto L33
            r6 = 256(0x100, float:3.59E-43)
            goto L35
        L33:
            r6 = 128(0x80, float:1.8E-43)
        L35:
            r0 = r0 | r6
            boolean r6 = r10.C(r4)
            if (r6 == 0) goto L3f
            r6 = 2048(0x800, float:2.87E-42)
            goto L41
        L3f:
            r6 = 1024(0x400, float:1.435E-42)
        L41:
            r0 = r0 | r6
            boolean r6 = r10.C(r5)
            if (r6 == 0) goto L4b
            r6 = 16384(0x4000, float:2.2959E-41)
            goto L4d
        L4b:
            r6 = 8192(0x2000, float:1.148E-41)
        L4d:
            r0 = r0 | r6
            r6 = r0 & 9363(0x2493, float:1.312E-41)
            r8 = 9362(0x2492, float:1.3119E-41)
            if (r6 != r8) goto L60
            boolean r6 = r10.j()
            if (r6 != 0) goto L5b
            goto L60
        L5b:
            r10.I()
            goto L27a
        L60:
            z0.E1 r6 = p312p1.C5675o0.l
            java.lang.Object r6 = r10.y(r6)
            d1.a r6 = (p069d1.a) r6
            O0.i$a r8 = O0.i.a.f14365a
            S.e$l r9 = S.C2057e.f18733c
            O0.e$a r11 = O0.c.a.f14350m
            r12 = 0
            S.z r13 = S.C2099x.a(r9, r11, r10, r12)
            long r14 = r10.f86140T
            int r14 = java.lang.Long.hashCode(r14)
            z0.J0 r15 = r10.T()
            O0.i r12 = O0.h.c(r8, r10)
            o1.g$a r16 = p291o1.InterfaceC5563g.f66765I
            r16.getClass()
            o1.E$a r7 = p291o1.InterfaceC5563g.a.f66767b
            r10.G()
            boolean r2 = r10.f86139S
            if (r2 == 0) goto L93
            r10.H(r7)
            goto L96
        L93:
            r10.r()
        L96:
            o1.g$a$c r2 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r13, r2, r10)
            o1.g$a$e r13 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r15, r13, r10)
            java.lang.Integer r14 = java.lang.Integer.valueOf(r14)
            o1.g$a$b r15 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r10, r14, r15)
            o1.g$a$a r14 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r10, r14)
            o1.g$a$d r5 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r12, r5, r10)
            r12 = 1065353216(0x3f800000, float:1.0)
            r17 = r9
            O0.i r9 = S.C2062f1.e(r8, r12)
            r12 = -1907216485(0xffffffff8e522f9b, float:-2.590742E-30)
            r10.P(r12)
            boolean r12 = r10.C(r6)
            r19 = r12
            r12 = r0 & 7168(0x1c00, float:1.0045E-41)
            r31 = r0
            r0 = 2048(0x800, float:2.87E-42)
            if (r12 != r0) goto Ld1
            r0 = 1
            goto Ld2
        Ld1:
            r0 = 0
        Ld2:
            r0 = r19 | r0
            java.lang.Object r12 = r10.A()
            if (r0 != 0) goto Lde
            z0.n$a$a r0 = p506z0.InterfaceC6988n.a.f86081a
            if (r12 != r0) goto Le7
        Lde:
            N0.g r12 = new N0.g
            r0 = 1
            r12.<init>(r6, r0, r4)
            r10.t(r12)
        Le7:
            oi.a r12 = (p308oi.a) r12
            r0 = 0
            r10.Y(r0)
            O0.i r0 = K.U.e(r9, r12, r3)
            float r6 = p057cb.B.f36660a
            float r9 = p057cb.B.f36662c
            O0.i r0 = S.O0.g(r0, r6, r9)
            O0.e$b r9 = O0.c.a.f14349k
            S.e$k r12 = S.C2057e.f18731a
            r3 = 48
            S.a1 r3 = S.Y0.a(r12, r9, r10, r3)
            r9 = r11
            long r11 = r10.f86140T
            int r11 = java.lang.Long.hashCode(r11)
            z0.J0 r12 = r10.T()
            O0.i r0 = O0.h.c(r0, r10)
            r10.G()
            boolean r4 = r10.f86139S
            if (r4 == 0) goto L11d
            r10.H(r7)
            goto L120
        L11d:
            r10.r()
        L120:
            p506z0.H1.c(r3, r2, r10)
            p506z0.H1.c(r12, r13, r10)
            J3.C1366x.f(r11, r10, r15, r10, r14)
            p506z0.H1.c(r0, r5, r10)
            java.lang.String r0 = r1.f56716b
            java.lang.String r3 = r1.f56718d
            r4 = 0
            c(r0, r3, r10, r4)
            float r0 = p057cb.B.f36664e
            O0.i r3 = S.C2062f1.s(r8, r0)
            E1.M.c(r3, r10)
            r3 = 1065353216(0x3f800000, float:1.0)
            double r11 = (double) r3
            r18 = 0
            int r4 = (r11 > r18 ? 1 : (r11 == r18 ? 0 : -1))
            if (r4 <= 0) goto L147
            goto L14c
        L147:
            java.lang.String r4 = "invalid weight; must be greater than zero"
            T.a.a(r4)
        L14c:
            S.x0 r4 = new S.x0
            r11 = 1
            r4.<init>(r3, r11)
            r3 = r17
            r11 = 0
            S.z r3 = S.C2099x.a(r3, r9, r10, r11)
            long r11 = r10.f86140T
            int r9 = java.lang.Long.hashCode(r11)
            z0.J0 r11 = r10.T()
            O0.i r4 = O0.h.c(r4, r10)
            r10.G()
            boolean r12 = r10.f86139S
            if (r12 == 0) goto L172
            r10.H(r7)
            goto L175
        L172:
            r10.r()
        L175:
            p506z0.H1.c(r3, r2, r10)
            p506z0.H1.c(r11, r13, r10)
            J3.C1366x.f(r9, r10, r15, r10, r14)
            p506z0.H1.c(r4, r5, r10)
            z0.E1 r2 = Rb.n.f17010e
            java.lang.Object r3 = r10.y(r2)
            bc.g r3 = (p036bc.g) r3
            g8.a r3 = r3.f35710n
            z1.X r26 = r3.d(r10)
            z0.E1 r3 = Rb.n.f17009d
            java.lang.Object r4 = r10.y(r3)
            bc.a r4 = (p036bc.a) r4
            long r4 = r4.f35667z
            r7 = r6
            java.lang.String r6 = r1.f56716b
            r25 = 0
            r28 = 0
            r9 = r7
            r7 = 0
            r27 = r10
            r10 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r21 = 2
            r22 = 0
            r23 = 1
            r24 = 0
            r29 = 24960(0x6180, float:3.4976E-41)
            r30 = 110586(0x1affa, float:1.54964E-40)
            r32 = r9
            r33 = r4
            r4 = r8
            r8 = r33
            r5 = 0
            p446w0.S5.b(r6, r7, r8, r10, r12, r13, r14, r15, r17, r18, r19, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30)
            r10 = r27
            r6 = 836920709(0x31e26585, float:6.589007E-9)
            r10.P(r6)
            java.lang.String r6 = r1.f56717c
            if (r6 == 0) goto L21c
            int r7 = r6.length()
            if (r7 != 0) goto L1dc
            goto L21c
        L1dc:
            java.lang.String r7 = "@"
            java.lang.String r6 = r7.concat(r6)
            java.lang.Object r2 = r10.y(r2)
            bc.g r2 = (p036bc.g) r2
            g8.a r2 = r2.f35716t
            z1.X r26 = r2.d(r10)
            java.lang.Object r2 = r10.y(r3)
            bc.a r2 = (p036bc.a) r2
            long r8 = r2.f35614A
            r25 = 0
            r28 = 0
            r7 = 0
            r27 = r10
            r10 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r21 = 2
            r22 = 0
            r23 = 1
            r24 = 0
            r29 = 24960(0x6180, float:3.4976E-41)
            r30 = 110586(0x1affa, float:1.54964E-40)
            p446w0.S5.b(r6, r7, r8, r10, r12, r13, r14, r15, r17, r18, r19, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30)
            r10 = r27
        L21c:
            r10.Y(r5)
            r11 = 1
            r10.Y(r11)
            r2 = -1911913049(0xffffffff8e0a85a7, float:-1.7074165E-30)
            r10.P(r2)
            com.apple.android.music.model.SocialProfileStatus r2 = r1.f56720f
            if (r2 == 0) goto L244
            com.apple.android.music.model.SocialProfileStatus r6 = com.apple.android.music.model.SocialProfileStatus.PROFILE_SELF
            if (r2 == r6) goto L244
            float r6 = p057cb.B.f36665f
            O0.i r6 = S.C2062f1.s(r4, r6)
            E1.M.c(r6, r10)
            int r6 = r31 >> 9
            r6 = r6 & 112(0x70, float:1.57E-43)
            r7 = r39
            a(r2, r7, r10, r6)
            goto L246
        L244:
            r7 = r39
        L246:
            r10.Y(r5)
            r11 = 1
            r10.Y(r11)
            r2 = -1907161826(0xffffffff8e53051e, float:-2.6010222E-30)
            r10.P(r2)
            if (r36 == 0) goto L273
            java.lang.Object r2 = r10.y(r3)
            bc.a r2 = (p036bc.a) r2
            long r8 = r2.f35620G
            float r2 = p057cb.B.f36663d
            float r6 = r32 + r2
            float r12 = r6 + r0
            r14 = 0
            r15 = 0
            r13 = 0
            r16 = 14
            r11 = r4
            O0.i r6 = S.O0.j(r11, r12, r13, r14, r15, r16)
            r12 = 2
            r7 = 0
            r11 = 6
            p446w0.C1.a(r6, r7, r8, r10, r11, r12)
        L273:
            r10.Y(r5)
            r11 = 1
            r10.Y(r11)
        L27a:
            z0.S0 r7 = r10.a0()
            if (r7 == 0) goto L291
            cb.X0 r0 = new cb.X0
            r2 = r36
            r3 = r37
            r4 = r38
            r5 = r39
            r6 = r41
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7.f85921d = r0
        L291:
            return
    }

    public static final void e(java.lang.String r27, com.apple.android.music.social.viewmodel.c r28, p308oi.a<kotlin.Unit> r29, p308oi.l<? super java.lang.String, kotlin.Unit> r30, p308oi.p<? super java.lang.Integer, ? super java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, kotlin.Unit> r31, p308oi.l<? super p079db.g, kotlin.Unit> r32, p308oi.q<? super java.lang.Integer, ? super java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, ? super com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType, kotlin.Unit> r33, p308oi.p<? super java.lang.Integer, ? super java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, kotlin.Unit> r34, p308oi.a<kotlin.Unit> r35, p506z0.InterfaceC6988n r36, int r37) {
            r1 = r27
            r2 = r28
            r6 = r29
            r3 = r30
            r5 = r31
            r0 = r32
            r7 = r33
            r8 = r34
            r9 = r35
            java.lang.String r11 = "title"
            kotlin.jvm.internal.l.g(r1, r11)
            java.lang.String r11 = "uiState"
            kotlin.jvm.internal.l.g(r2, r11)
            java.lang.String r11 = "onBack"
            kotlin.jvm.internal.l.g(r6, r11)
            java.lang.String r11 = "onPersonClick"
            kotlin.jvm.internal.l.g(r3, r11)
            java.lang.String r11 = "onPersonLongClick"
            kotlin.jvm.internal.l.g(r5, r11)
            java.lang.String r11 = "onFollowToggle"
            kotlin.jvm.internal.l.g(r0, r11)
            java.lang.String r11 = "onContentClick"
            kotlin.jvm.internal.l.g(r7, r11)
            java.lang.String r11 = "onContentLongClick"
            kotlin.jvm.internal.l.g(r8, r11)
            java.lang.String r11 = "onLoadMore"
            kotlin.jvm.internal.l.g(r9, r11)
            r11 = -1803532590(0xffffffff948046d2, float:-1.295263E-26)
            r12 = r36
            z0.q r11 = r12.i(r11)
            boolean r12 = r11.O(r1)
            if (r12 == 0) goto L50
            r12 = 4
            goto L51
        L50:
            r12 = 2
        L51:
            r12 = r37 | r12
            boolean r14 = r11.O(r2)
            if (r14 == 0) goto L5c
            r14 = 32
            goto L5e
        L5c:
            r14 = 16
        L5e:
            r12 = r12 | r14
            boolean r14 = r11.C(r6)
            if (r14 == 0) goto L68
            r14 = 256(0x100, float:3.59E-43)
            goto L6a
        L68:
            r14 = 128(0x80, float:1.8E-43)
        L6a:
            r12 = r12 | r14
            boolean r14 = r11.C(r3)
            if (r14 == 0) goto L74
            r14 = 2048(0x800, float:2.87E-42)
            goto L76
        L74:
            r14 = 1024(0x400, float:1.435E-42)
        L76:
            r12 = r12 | r14
            boolean r14 = r11.C(r5)
            if (r14 == 0) goto L80
            r14 = 16384(0x4000, float:2.2959E-41)
            goto L82
        L80:
            r14 = 8192(0x2000, float:1.148E-41)
        L82:
            r12 = r12 | r14
            boolean r14 = r11.C(r0)
            if (r14 == 0) goto L8c
            r14 = 131072(0x20000, float:1.83671E-40)
            goto L8e
        L8c:
            r14 = 65536(0x10000, float:9.1835E-41)
        L8e:
            r12 = r12 | r14
            boolean r14 = r11.C(r7)
            if (r14 == 0) goto L98
            r14 = 1048576(0x100000, float:1.469368E-39)
            goto L9a
        L98:
            r14 = 524288(0x80000, float:7.34684E-40)
        L9a:
            r12 = r12 | r14
            boolean r14 = r11.C(r8)
            if (r14 == 0) goto La4
            r14 = 8388608(0x800000, float:1.1754944E-38)
            goto La6
        La4:
            r14 = 4194304(0x400000, float:5.877472E-39)
        La6:
            r12 = r12 | r14
            boolean r14 = r11.C(r9)
            if (r14 == 0) goto Lb0
            r14 = 67108864(0x4000000, float:1.5046328E-36)
            goto Lb2
        Lb0:
            r14 = 33554432(0x2000000, float:9.403955E-38)
        Lb2:
            r12 = r12 | r14
            r14 = 38347923(0x2492493, float:1.4777644E-37)
            r14 = r14 & r12
            r10 = 38347922(0x2492492, float:1.4777643E-37)
            if (r14 != r10) goto Lcb
            boolean r10 = r11.j()
            if (r10 != 0) goto Lc3
            goto Lcb
        Lc3:
            r11.I()
            r0 = r2
            r2 = r1
            r1 = r7
            goto L3a4
        Lcb:
            O0.i$a r10 = O0.i.a.f14365a
            r14 = 1065353216(0x3f800000, float:1.0)
            O0.i r15 = S.C2062f1.d(r10, r14)
            r13 = 2131099697(0x7f060031, float:1.7811755E38)
            long r4 = p411u1.a.a(r11, r13)
            V0.a0$a r13 = V0.a0.f23213a
            O0.i r4 = K.C1565w.b(r15, r4, r13)
            O0.e r5 = O0.c.a.f14339a
            r13 = 0
            m1.a0 r5 = S.C2076l.d(r5, r13)
            long r14 = r11.f86140T
            int r14 = java.lang.Long.hashCode(r14)
            z0.J0 r15 = r11.T()
            O0.i r4 = O0.h.c(r4, r11)
            o1.g$a r25 = p291o1.InterfaceC5563g.f66765I
            r25.getClass()
            o1.E$a r13 = p291o1.InterfaceC5563g.a.f66767b
            r11.G()
            boolean r0 = r11.f86139S
            if (r0 == 0) goto L107
            r11.H(r13)
            goto L10a
        L107:
            r11.r()
        L10a:
            o1.g$a$c r0 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r5, r0, r11)
            o1.g$a$e r5 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r15, r5, r11)
            java.lang.Integer r14 = java.lang.Integer.valueOf(r14)
            o1.g$a$b r15 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r11, r14, r15)
            o1.g$a$a r14 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r11, r14)
            o1.g$a$d r1 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r4, r1, r11)
            Sb.v r4 = Sb.C2298v.f20504a
            r4.getClass()
            r4 = 54
            r3 = 0
            S.T0 r4 = Sb.C2298v.g(r3, r11, r4, r3)
            r3 = 48
            r6 = 0
            r26 = r12
            r12 = 1
            S.T0 r3 = Sb.C2298v.d(r6, r11, r3, r12)
            mh.w r6 = Gj.f.m(r11)
            boolean r12 = r2 instanceof com.apple.android.music.social.viewmodel.c.d
            if (r12 == 0) goto L1ac
            r3 = -1172226443(0xffffffffba213e75, float:-6.1509694E-4)
            r11.P(r3)
            r3 = 1065353216(0x3f800000, float:1.0)
            O0.i r3 = S.C2062f1.d(r10, r3)
            O0.e r4 = O0.c.a.f14343e
            r10 = 0
            m1.a0 r4 = S.C2076l.d(r4, r10)
            long r7 = r11.f86140T
            int r7 = java.lang.Long.hashCode(r7)
            z0.J0 r8 = r11.T()
            O0.i r3 = O0.h.c(r3, r11)
            r11.G()
            boolean r12 = r11.f86139S
            if (r12 == 0) goto L171
            r11.H(r13)
            goto L174
        L171:
            r11.r()
        L174:
            p506z0.H1.c(r4, r0, r11)
            p506z0.H1.c(r8, r5, r11)
            J3.C1366x.f(r7, r11, r15, r11, r14)
            p506z0.H1.c(r3, r1, r11)
            z0.E1 r0 = Rb.n.f17009d
            java.lang.Object r0 = r11.y(r0)
            bc.a r0 = (p036bc.a) r0
            long r13 = r0.f35623J
            r18 = 0
            r19 = 0
            r12 = 0
            r15 = 0
            r16 = 0
            r21 = 0
            r22 = 61
            r7 = r10
            r20 = r11
            r8 = 1
            p446w0.C6522w3.a(r12, r13, r15, r16, r18, r19, r20, r21, r22)
            r11.Y(r8)
            r11.Y(r7)
            r1 = r33
            r8 = r34
            r0 = r2
            r2 = r27
            goto L387
        L1ac:
            r7 = 0
            r8 = 1
            boolean r0 = r2 instanceof com.apple.android.music.social.viewmodel.c.e
            z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
            r5 = 6
            float r4 = r4.f18671c
            float r3 = r3.f18673e
            if (r0 == 0) goto L284
            r0 = -1171929556(0xffffffffba25c62c, float:-6.3237804E-4)
            r11.P(r0)
            r0 = 3
            U.L r13 = U.O.a(r7, r11, r0)
            r0 = r2
            com.apple.android.music.social.viewmodel.c$e r0 = (com.apple.android.music.social.viewmodel.c.e) r0
            java.util.List<db.g> r0 = r0.f50518a
            int r0 = r0.size()
            r12 = 1347673728(0x5053de80, float:1.4218297E10)
            r11.P(r12)
            boolean r12 = r11.O(r13)
            java.lang.Object r14 = r11.A()
            if (r12 != 0) goto L1df
            if (r14 != r1) goto L1e8
        L1df:
            N5.T r14 = new N5.T
            r12 = 3
            r14.<init>(r13, r12)
            r11.t(r14)
        L1e8:
            oi.a r14 = (p308oi.a) r14
            r11.Y(r7)
            int r12 = r26 >> 18
            r12 = r12 & 896(0x380, float:1.256E-42)
            b(r0, r14, r9, r11, r12)
            r0 = 1065353216(0x3f800000, float:1.0)
            O0.i r0 = S.C2062f1.d(r10, r0)
            r10 = 0
            O0.i r12 = Gj.f.k(r0, r6, r10, r5)
            float r0 = p057cb.B.f36661b
            float r3 = r3 + r0
            r0 = 5
            S.T0 r14 = S.O0.b(r10, r4, r10, r3, r0)
            r0 = 1347690611(0x50542073, float:1.4235586E10)
            r11.P(r0)
            r0 = r26 & 14
            r3 = 4
            if (r0 != r3) goto L214
            r0 = r8
            goto L215
        L214:
            r0 = r7
        L215:
            r3 = r26 & 112(0x70, float:1.57E-43)
            r4 = 32
            if (r3 != r4) goto L21d
            r3 = r8
            goto L21e
        L21d:
            r3 = r7
        L21e:
            r0 = r0 | r3
            r15 = r26
            r3 = r15 & 7168(0x1c00, float:1.0045E-41)
            r4 = 2048(0x800, float:2.87E-42)
            if (r3 != r4) goto L229
            r3 = r8
            goto L22a
        L229:
            r3 = r7
        L22a:
            r0 = r0 | r3
            r3 = 57344(0xe000, float:8.0356E-41)
            r3 = r3 & r15
            r4 = 16384(0x4000, float:2.2959E-41)
            if (r3 != r4) goto L235
            r3 = r8
            goto L236
        L235:
            r3 = r7
        L236:
            r0 = r0 | r3
            r3 = 458752(0x70000, float:6.42848E-40)
            r3 = r3 & r15
            r4 = 131072(0x20000, float:1.83671E-40)
            if (r3 != r4) goto L240
            r3 = r8
            goto L241
        L240:
            r3 = r7
        L241:
            r0 = r0 | r3
            java.lang.Object r3 = r11.A()
            if (r0 != 0) goto L24e
            if (r3 != r1) goto L24b
            goto L24e
        L24b:
            r2 = r27
            goto L260
        L24e:
            cb.S0 r0 = new cb.S0
            r3 = r30
            r4 = r31
            r5 = r32
            r1 = r2
            r2 = r27
            r0.<init>(r1, r2, r3, r4, r5)
            r11.t(r0)
            r3 = r0
        L260:
            r20 = r3
            oi.l r20 = (p308oi.l) r20
            r11.Y(r7)
            r18 = 0
            r19 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r22 = 0
            r23 = 504(0x1f8, float:7.06E-43)
            r21 = r11
            U.C2403c.a(r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23)
            r11.Y(r7)
            r0 = r28
            r1 = r33
            r8 = r34
            goto L387
        L284:
            r0 = r2
            r15 = r26
            r2 = r27
            boolean r12 = r0 instanceof com.apple.android.music.social.viewmodel.c.a
            if (r12 == 0) goto L360
            r12 = -1170526403(0xffffffffba3b2f3d, float:-7.140523E-4)
            r11.P(r12)
            V.Z r14 = V.c0.a(r11)
            r12 = r0
            com.apple.android.music.social.viewmodel.c$a r12 = (com.apple.android.music.social.viewmodel.c.a) r12
            java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r12 = r12.f50514a
            int r12 = r12.size()
            r13 = 1347718400(0x50548d00, float:1.4264041E10)
            r11.P(r13)
            boolean r13 = r11.O(r14)
            java.lang.Object r8 = r11.A()
            if (r13 != 0) goto L2b2
            if (r8 != r1) goto L2bb
        L2b2:
            Sb.w1 r8 = new Sb.w1
            r13 = 2
            r8.<init>(r14, r13)
            r11.t(r8)
        L2bb:
            oi.a r8 = (p308oi.a) r8
            r11.Y(r7)
            int r13 = r15 >> 18
            r13 = r13 & 896(0x380, float:1.256E-42)
            b(r12, r8, r9, r11, r13)
            V.b$a r12 = new V.b$a
            z0.J r8 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29973c
            java.lang.Object r8 = r11.y(r8)
            android.content.res.Resources r8 = (android.content.res.Resources) r8
            r13 = 2131427359(0x7f0b001f, float:1.8476332E38)
            int r8 = r8.getInteger(r13)
            r12.<init>(r8)
            r8 = 1065353216(0x3f800000, float:1.0)
            O0.i r8 = S.C2062f1.d(r10, r8)
            r10 = 0
            O0.i r13 = Gj.f.k(r8, r6, r10, r5)
            float r5 = p057cb.B.f36666g
            float r3 = r3 + r5
            r26 = r15
            S.T0 r15 = new S.T0
            r15.<init>(r5, r4, r5, r3)
            S.e$k r3 = S.C2057e.f18731a
            float r3 = p057cb.B.f36667h
            S.e$j r17 = S.C2057e.g(r3)
            S.e$j r16 = S.C2057e.g(r3)
            r3 = 1347749793(0x505507a1, float:1.4296188E10)
            r11.P(r3)
            r3 = r26 & 14
            r4 = 4
            if (r3 != r4) goto L309
            r3 = 1
            goto L30a
        L309:
            r3 = r7
        L30a:
            r4 = r26 & 112(0x70, float:1.57E-43)
            r5 = 32
            if (r4 != r5) goto L312
            r4 = 1
            goto L313
        L312:
            r4 = r7
        L313:
            r3 = r3 | r4
            r4 = 3670016(0x380000, float:5.142788E-39)
            r4 = r26 & r4
            r5 = 1048576(0x100000, float:1.469368E-39)
            if (r4 != r5) goto L31e
            r4 = 1
            goto L31f
        L31e:
            r4 = r7
        L31f:
            r3 = r3 | r4
            r4 = 29360128(0x1c00000, float:7.052966E-38)
            r4 = r26 & r4
            r5 = 8388608(0x800000, float:1.1754944E-38)
            if (r4 != r5) goto L32a
            r4 = 1
            goto L32b
        L32a:
            r4 = r7
        L32b:
            r3 = r3 | r4
            java.lang.Object r4 = r11.A()
            if (r3 != 0) goto L33a
            if (r4 != r1) goto L335
            goto L33a
        L335:
            r1 = r33
            r8 = r34
            goto L346
        L33a:
            cb.T0 r4 = new cb.T0
            r1 = r33
            r8 = r34
            r4.<init>(r0, r2, r1, r8)
            r11.t(r4)
        L346:
            r21 = r4
            oi.l r21 = (p308oi.l) r21
            r11.Y(r7)
            r20 = 0
            r23 = 1769472(0x1b0000, float:2.479558E-39)
            r18 = 0
            r19 = 0
            r24 = 912(0x390, float:1.278E-42)
            r22 = r11
            V.C2517h.a(r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
            r11.Y(r7)
            goto L387
        L360:
            r1 = r33
            r8 = r34
            boolean r3 = r0 instanceof com.apple.android.music.social.viewmodel.c.b
            if (r3 != 0) goto L375
            boolean r3 = r0 instanceof com.apple.android.music.social.viewmodel.c.C0610c
            if (r3 == 0) goto L36d
            goto L375
        L36d:
            r0 = 1347661280(0x5053ade0, float:1.4205551E10)
            ai.n r0 = J3.A.a(r0, r11, r7)
            throw r0
        L375:
            r3 = -1168516022(0xffffffffba59dc4a, float:-8.3107187E-4)
            r11.P(r3)
            r3 = 1065353216(0x3f800000, float:1.0)
            O0.i r3 = S.C2062f1.d(r10, r3)
            S.C2076l.a(r3, r11, r5)
            r11.Y(r7)
        L387:
            z0.E1 r3 = Rb.n.f17007b
            z0.P0 r3 = r3.b(r6)
            cb.Y0$h r4 = new cb.Y0$h
            r6 = r29
            r4.<init>(r6)
            r5 = 1514491724(0x5a454f4c, float:1.388444E16)
            r7 = 1
            H0.h r4 = H0.i.c(r5, r7, r4, r11)
            r5 = 56
            p506z0.F.a(r3, r4, r11, r5)
            r11.Y(r7)
        L3a4:
            z0.S0 r11 = r11.a0()
            if (r11 == 0) goto L3be
            cb.U0 r0 = new cb.U0
            r4 = r30
            r5 = r31
            r10 = r37
            r7 = r1
            r1 = r2
            r3 = r6
            r2 = r28
            r6 = r32
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r11.f85921d = r0
        L3be:
            return
    }
}
