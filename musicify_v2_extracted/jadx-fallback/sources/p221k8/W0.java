package p221k8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class W0 {

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.concerts.composables.ConcertHubLocationContentKt$ConcertHubLocationContent$1$1", f = "ConcertHubLocationContent.kt", l = {}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f62227a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ T0.InterfaceC2347o f62228b;

        public a(boolean r1, T0.InterfaceC2347o r2, kotlin.coroutines.Continuation<? super k8.W0.a> r3) {
                r0 = this;
                r0.f62227a = r1
                r0.f62228b = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                k8.W0$a r2 = new k8.W0$a
                boolean r0 = r1.f62227a
                T0.o r1 = r1.f62228b
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                k8.W0$a r0 = (k8.W0.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r2)
                boolean r2 = r1.f62227a
                if (r2 != 0) goto Lf
                r2 = 0
                T0.o r1 = r1.f62228b
                r1.x(r2)
            Lf:
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.concerts.composables.ConcertHubLocationContentKt$ConcertHubLocationContent$2$1", f = "ConcertHubLocationContent.kt", l = {95}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f62229a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ U.L f62230b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ T0.InterfaceC2347o f62231c;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ T0.InterfaceC2347o f62232a;

            public a(T0.InterfaceC2347o r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f62232a = r1
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(java.lang.Object r1, kotlin.coroutines.Continuation r2) {
                    r0 = this;
                    java.lang.Boolean r1 = (java.lang.Boolean) r1
                    boolean r1 = r1.booleanValue()
                    if (r1 == 0) goto Le
                    r1 = 0
                    T0.o r0 = r0.f62232a
                    r0.x(r1)
                Le:
                    kotlin.Unit r0 = kotlin.Unit.f62964a
                    return r0
            }
        }

        public b(U.L r1, T0.InterfaceC2347o r2, kotlin.coroutines.Continuation<? super k8.W0.b> r3) {
                r0 = this;
                r0.f62230b = r1
                r0.f62231c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                k8.W0$b r2 = new k8.W0$b
                U.L r0 = r1.f62230b
                T0.o r1 = r1.f62231c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                k8.W0$b r0 = (k8.W0.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f62229a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r5)
                goto L35
            Ld:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L15:
                p020ai.r.b(r5)
                Ba.M r5 = new Ba.M
                U.L r1 = r4.f62230b
                r3 = 8
                r5.<init>(r1, r3)
                Qj.m0 r5 = C4.f.l(r5)
                k8.W0$b$a r1 = new k8.W0$b$a
                T0.o r3 = r4.f62231c
                r1.<init>(r3)
                r4.f62229a = r2
                java.lang.Object r4 = r5.collect(r1, r4)
                if (r4 != r0) goto L35
                return r0
            L35:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.concerts.composables.ConcertHubLocationContentKt$ConcertHubLocationContent$3$1", f = "ConcertHubLocationContent.kt", l = {}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f62233a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ N8.q f62234b;

        public c(boolean r1, N8.q r2, kotlin.coroutines.Continuation<? super k8.W0.c> r3) {
                r0 = this;
                r0.f62233a = r1
                r0.f62234b = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                k8.W0$c r2 = new k8.W0$c
                boolean r0 = r1.f62233a
                N8.q r1 = r1.f62234b
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                k8.W0$c r0 = (k8.W0.c) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
                r11 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r12)
                boolean r12 = r11.f62233a
                if (r12 == 0) goto L1c
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r1 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.searchBar
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r2 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.SEARCH
                r8 = 0
                r9 = 0
                N8.q r0 = r11.f62234b
                java.lang.String r3 = "searchLocations"
                r4 = 0
                r5 = 0
                r6 = 0
                r7 = 0
                r10 = 1008(0x3f0, float:1.413E-42)
                com.apple.android.music.metrics.c.h(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            L1c:
                kotlin.Unit r11 = kotlin.Unit.f62964a
                return r11
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.concerts.composables.ConcertHubLocationContentKt$ConcertHubLocationContent$4$1$1", f = "ConcertHubLocationContent.kt", l = {160}, m = "invokeSuspend")
    public static final class d extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f62235a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ U.L f62236b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.Boolean> f62237c;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ U.L f62238a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.Boolean> f62239b;

            public a(U.L r1, p506z0.InterfaceC7000t0<java.lang.Boolean> r2) {
                    r0 = this;
                    r0.<init>()
                    r0.f62238a = r1
                    r0.f62239b = r2
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(java.lang.Object r1, kotlin.coroutines.Continuation r2) {
                    r0 = this;
                    java.lang.Boolean r1 = (java.lang.Boolean) r1
                    boolean r1 = r1.booleanValue()
                    if (r1 != 0) goto L23
                    U.L r1 = r0.f62238a
                    int r2 = r1.h()
                    if (r2 > 0) goto L19
                    int r1 = r1.i()
                    if (r1 <= 0) goto L17
                    goto L19
                L17:
                    r1 = 0
                    goto L1a
                L19:
                    r1 = 1
                L1a:
                    java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
                    z0.t0<java.lang.Boolean> r0 = r0.f62239b
                    r0.setValue(r1)
                L23:
                    kotlin.Unit r0 = kotlin.Unit.f62964a
                    return r0
            }
        }

        public d(U.L r1, p506z0.InterfaceC7000t0<java.lang.Boolean> r2, kotlin.coroutines.Continuation<? super k8.W0.d> r3) {
                r0 = this;
                r0.f62236b = r1
                r0.f62237c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                k8.W0$d r2 = new k8.W0$d
                U.L r0 = r1.f62236b
                z0.t0<java.lang.Boolean> r1 = r1.f62237c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                k8.W0$d r0 = (k8.W0.d) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f62235a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r6)
                goto L34
            Ld:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L15:
                p020ai.r.b(r6)
                Ba.N r6 = new Ba.N
                U.L r1 = r5.f62236b
                r3 = 7
                r6.<init>(r1, r3)
                Qj.m0 r6 = C4.f.l(r6)
                k8.W0$d$a r3 = new k8.W0$d$a
                z0.t0<java.lang.Boolean> r4 = r5.f62237c
                r3.<init>(r1, r4)
                r5.f62235a = r2
                java.lang.Object r5 = r6.collect(r3, r5)
                if (r5 != r0) goto L34
                return r0
            L34:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements p308oi.q<S.InterfaceC2095v, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ H0.h f62240a;

        public e(H0.h r1) {
                r0 = this;
                r0.<init>()
                r0.f62240a = r1
                return
        }

        @Override // p308oi.q
        public final kotlin.Unit invoke(S.InterfaceC2095v r2, p506z0.InterfaceC6988n r3, java.lang.Integer r4) {
                r1 = this;
                S.v r2 = (S.InterfaceC2095v) r2
                z0.n r3 = (p506z0.InterfaceC6988n) r3
                java.lang.Number r4 = (java.lang.Number) r4
                int r4 = r4.intValue()
                java.lang.String r0 = "$this$BoxWithConstraints"
                kotlin.jvm.internal.l.g(r2, r0)
                r0 = r4 & 6
                if (r0 != 0) goto L1d
                boolean r0 = r3.O(r2)
                if (r0 == 0) goto L1b
                r0 = 4
                goto L1c
            L1b:
                r0 = 2
            L1c:
                r4 = r4 | r0
            L1d:
                r4 = r4 & 19
                r0 = 18
                if (r4 != r0) goto L2e
                boolean r4 = r3.j()
                if (r4 != 0) goto L2a
                goto L2e
            L2a:
                r3.I()
                goto L42
            L2e:
                float r2 = r2.e()
                O1.f r4 = new O1.f
                r4.<init>(r2)
                r2 = 48
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                H0.h r1 = r1.f62240a
                r1.invoke(r4, r3, r2)
            L42:
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f implements p308oi.q<S.InterfaceC2095v, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ H0.h f62241a;

        public f(H0.h r1) {
                r0 = this;
                r0.<init>()
                r0.f62241a = r1
                return
        }

        @Override // p308oi.q
        public final kotlin.Unit invoke(S.InterfaceC2095v r2, p506z0.InterfaceC6988n r3, java.lang.Integer r4) {
                r1 = this;
                S.v r2 = (S.InterfaceC2095v) r2
                z0.n r3 = (p506z0.InterfaceC6988n) r3
                java.lang.Number r4 = (java.lang.Number) r4
                int r4 = r4.intValue()
                java.lang.String r0 = "$this$BoxWithConstraints"
                kotlin.jvm.internal.l.g(r2, r0)
                r0 = r4 & 6
                if (r0 != 0) goto L1d
                boolean r0 = r3.O(r2)
                if (r0 == 0) goto L1b
                r0 = 4
                goto L1c
            L1b:
                r0 = 2
            L1c:
                r4 = r4 | r0
            L1d:
                r4 = r4 & 19
                r0 = 18
                if (r4 != r0) goto L2e
                boolean r4 = r3.j()
                if (r4 != 0) goto L2a
                goto L2e
            L2a:
                r3.I()
                goto L42
            L2e:
                float r2 = r2.e()
                O1.f r4 = new O1.f
                r4.<init>(r2)
                r2 = 48
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                H0.h r1 = r1.f62241a
                r1.invoke(r4, r3, r2)
            L42:
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g implements p308oi.q<O1.f, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ U.L f62242a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f62243b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.concerts.z f62244c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p200j8.C f62245d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ Sb.B3<p200j8.C> f62246e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ p200j8.C f62247f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<p200j8.C, kotlin.Unit> f62248g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.concerts.ConcertHubLocationPickerFragment.c f62249h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.concerts.ConcertHubLocationPickerFragment.d f62250j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final /* synthetic */ N8.q f62251k;

        public g(U.L r1, java.lang.String r2, com.apple.android.music.concerts.z r3, p200j8.C r4, Sb.B3 r5, p200j8.C r6, p308oi.l r7, com.apple.android.music.concerts.ConcertHubLocationPickerFragment.c r8, com.apple.android.music.concerts.ConcertHubLocationPickerFragment.d r9, N8.q r10) {
                r0 = this;
                r0.<init>()
                r0.f62242a = r1
                r0.f62243b = r2
                r0.f62244c = r3
                r0.f62245d = r4
                r0.f62246e = r5
                r0.f62247f = r6
                r0.f62248g = r7
                r0.f62249h = r8
                r0.f62250j = r9
                r0.f62251k = r10
                return
        }

        @Override // p308oi.q
        public final kotlin.Unit invoke(O1.f r15, p506z0.InterfaceC6988n r16, java.lang.Integer r17) {
                r14 = this;
                r0 = r15
                O1.f r0 = (O1.f) r0
                float r10 = r0.f14397a
                r12 = r16
                z0.n r12 = (p506z0.InterfaceC6988n) r12
                r0 = r17
                java.lang.Number r0 = (java.lang.Number) r0
                int r0 = r0.intValue()
                r1 = r0 & 6
                if (r1 != 0) goto L1f
                boolean r1 = r12.d(r10)
                if (r1 == 0) goto L1d
                r1 = 4
                goto L1e
            L1d:
                r1 = 2
            L1e:
                r0 = r0 | r1
            L1f:
                r1 = r0 & 19
                r2 = 18
                if (r1 != r2) goto L30
                boolean r1 = r12.j()
                if (r1 != 0) goto L2c
                goto L30
            L2c:
                r12.I()
                goto L4d
            L30:
                int r0 = r0 << 27
                r1 = 1879048192(0x70000000, float:1.5845633E29)
                r13 = r0 & r1
                com.apple.android.music.concerts.ConcertHubLocationPickerFragment$d r9 = r14.f62250j
                com.apple.android.music.concerts.ConcertHubLocationPickerFragment$c r8 = r14.f62249h
                U.L r1 = r14.f62242a
                java.lang.String r2 = r14.f62243b
                com.apple.android.music.concerts.z r3 = r14.f62244c
                j8.C r4 = r14.f62245d
                Sb.B3<j8.C> r5 = r14.f62246e
                j8.C r6 = r14.f62247f
                oi.l<j8.C, kotlin.Unit> r7 = r14.f62248g
                N8.q r11 = r14.f62251k
                p221k8.U0.a(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            L4d:
                kotlin.Unit r14 = kotlin.Unit.f62964a
                return r14
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f62252a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.concerts.ConcertHubLocationPickerFragment.a f62253b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ N8.q f62254c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ T0.InterfaceC2347o f62255d;

        public h(java.lang.String r1, com.apple.android.music.concerts.ConcertHubLocationPickerFragment.a r2, N8.q r3, T0.InterfaceC2347o r4) {
                r0 = this;
                r0.<init>()
                r0.f62252a = r1
                r0.f62253b = r2
                r0.f62254c = r3
                r0.f62255d = r4
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r5, java.lang.Integer r6) {
                r4 = this;
                z0.n r5 = (p506z0.InterfaceC6988n) r5
                java.lang.Number r6 = (java.lang.Number) r6
                int r6 = r6.intValue()
                r6 = r6 & 3
                r0 = 2
                if (r6 != r0) goto L18
                boolean r6 = r5.j()
                if (r6 != 0) goto L14
                goto L18
            L14:
                r5.I()
                goto L4f
            L18:
                java.lang.String r6 = r4.f62252a
                if (r6 != 0) goto L1e
                java.lang.String r6 = ""
            L1e:
                r0 = -1905111680(0xffffffff8e724d80, float:-2.9866118E-30)
                r5.P(r0)
                N8.q r0 = r4.f62254c
                boolean r1 = r5.C(r0)
                T0.o r2 = r4.f62255d
                boolean r3 = r5.C(r2)
                r1 = r1 | r3
                java.lang.Object r3 = r5.A()
                if (r1 != 0) goto L3b
                z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
                if (r3 != r1) goto L44
            L3b:
                S.u1 r3 = new S.u1
                r1 = 3
                r3.<init>(r0, r1, r2)
                r5.t(r3)
            L44:
                oi.l r3 = (p308oi.l) r3
                r5.J()
                com.apple.android.music.concerts.ConcertHubLocationPickerFragment$a r4 = r4.f62253b
                r0 = 0
                p221k8.W0.b(r6, r4, r3, r5, r0)
            L4f:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    public static final void a(p200j8.C5094c r25, boolean r26, float r27, p308oi.a<kotlin.Unit> r28, p506z0.InterfaceC6988n r29, int r30) {
            r1 = r25
            r2 = r26
            r3 = r27
            r4 = r28
            r5 = r30
            java.lang.String r6 = "locationPickerState"
            kotlin.jvm.internal.l.g(r1, r6)
            java.lang.String r6 = "onDismiss"
            kotlin.jvm.internal.l.g(r4, r6)
            r6 = 1353736959(0x50b062ff, float:2.3674223E10)
            r7 = r29
            z0.q r10 = r7.i(r6)
            r6 = 6
            r7 = r5 & 6
            if (r7 != 0) goto L2d
            boolean r7 = r10.O(r1)
            if (r7 == 0) goto L2a
            r7 = 4
            goto L2b
        L2a:
            r7 = 2
        L2b:
            r7 = r7 | r5
            goto L2e
        L2d:
            r7 = r5
        L2e:
            r9 = r5 & 48
            if (r9 != 0) goto L3e
            boolean r9 = r10.c(r2)
            if (r9 == 0) goto L3b
            r9 = 32
            goto L3d
        L3b:
            r9 = 16
        L3d:
            r7 = r7 | r9
        L3e:
            r9 = r5 & 384(0x180, float:5.38E-43)
            if (r9 != 0) goto L4e
            boolean r9 = r10.d(r3)
            if (r9 == 0) goto L4b
            r9 = 256(0x100, float:3.59E-43)
            goto L4d
        L4b:
            r9 = 128(0x80, float:1.8E-43)
        L4d:
            r7 = r7 | r9
        L4e:
            r9 = r5 & 3072(0xc00, float:4.305E-42)
            if (r9 != 0) goto L5e
            boolean r9 = r10.C(r4)
            if (r9 == 0) goto L5b
            r9 = 2048(0x800, float:2.87E-42)
            goto L5d
        L5b:
            r9 = 1024(0x400, float:1.435E-42)
        L5d:
            r7 = r7 | r9
        L5e:
            r9 = r7 & 1171(0x493, float:1.641E-42)
            r13 = 1170(0x492, float:1.64E-42)
            if (r9 != r13) goto L70
            boolean r9 = r10.j()
            if (r9 != 0) goto L6b
            goto L70
        L6b:
            r10.I()
            goto L3da
        L70:
            z0.E1 r9 = Rb.n.f17014i
            java.lang.Object r9 = r10.y(r9)
            N8.q r9 = (N8.q) r9
            z0.E1 r13 = p312p1.C5675o0.f67967i
            java.lang.Object r14 = r10.y(r13)
            T0.o r14 = (T0.InterfaceC2347o) r14
            r15 = 3
            r6 = 0
            U.L r15 = U.O.a(r6, r10, r15)
            java.util.WeakHashMap<android.view.View, S.w1> r16 = S.w1.f18866x
            S.w1 r11 = S.w1.a.c(r10)
            S.b r11 = r11.f18869c
            z0.C0 r11 = r11.f18724d
            java.lang.Object r11 = r11.getValue()
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r8 = r11.booleanValue()
            r0 = 133064590(0x7ee678e, float:3.5871124E-34)
            r10.P(r0)
            boolean r0 = r10.c(r8)
            boolean r17 = r10.C(r14)
            r0 = r0 | r17
            java.lang.Object r12 = r10.A()
            z0.n$a$a r6 = p506z0.InterfaceC6988n.a.f86081a
            r18 = r0
            r0 = 0
            if (r18 != 0) goto Lb7
            if (r12 != r6) goto Lbf
        Lb7:
            k8.W0$a r12 = new k8.W0$a
            r12.<init>(r8, r14, r0)
            r10.t(r12)
        Lbf:
            oi.p r12 = (p308oi.p) r12
            r0 = 0
            r10.Y(r0)
            p506z0.V.g(r11, r12, r10)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            r12 = 133068396(0x7ee766c, float:3.5879862E-34)
            r10.P(r12)
            boolean r12 = r10.O(r15)
            boolean r18 = r10.C(r14)
            r12 = r12 | r18
            java.lang.Object r2 = r10.A()
            if (r12 != 0) goto Le2
            if (r2 != r6) goto Leb
        Le2:
            k8.W0$b r2 = new k8.W0$b
            r12 = 0
            r2.<init>(r15, r14, r12)
            r10.t(r2)
        Leb:
            oi.p r2 = (p308oi.p) r2
            r12 = 0
            r10.Y(r12)
            p506z0.V.g(r0, r2, r10)
            r2 = 133075662(0x7ee92ce, float:3.5896544E-34)
            r10.P(r2)
            boolean r2 = r10.c(r8)
            boolean r12 = r10.C(r9)
            r2 = r2 | r12
            java.lang.Object r12 = r10.A()
            if (r2 != 0) goto L10b
            if (r12 != r6) goto L114
        L10b:
            k8.W0$c r12 = new k8.W0$c
            r2 = 0
            r12.<init>(r8, r9, r2)
            r10.t(r12)
        L114:
            oi.p r12 = (p308oi.p) r12
            r2 = 0
            r10.Y(r2)
            p506z0.V.g(r11, r12, r10)
            r2 = 133087268(0x7eec024, float:3.592319E-34)
            r10.P(r2)
            com.apple.android.music.concerts.ConcertHubLocationPickerFragment$b r2 = r1.f60289g
            boolean r11 = r10.O(r2)
            r7 = r7 & 7168(0x1c00, float:1.0045E-41)
            r12 = 2048(0x800, float:2.87E-42)
            if (r7 != r12) goto L131
            r7 = 1
            goto L132
        L131:
            r7 = 0
        L132:
            r7 = r7 | r11
            java.lang.Object r11 = r10.A()
            if (r7 != 0) goto L13b
            if (r11 != r6) goto L144
        L13b:
            V.F r11 = new V.F
            r7 = 4
            r11.<init>(r2, r7, r4)
            r10.t(r11)
        L144:
            r20 = r11
            oi.l r20 = (p308oi.l) r20
            r12 = 0
            r10.Y(r12)
            k8.W0$h r2 = new k8.W0$h
            com.apple.android.music.concerts.ConcertHubLocationPickerFragment$a r7 = r1.f60288f
            r11 = r15
            java.lang.String r15 = r1.f60286d
            r2.<init>(r15, r7, r9, r14)
            r7 = 2137006405(0x7f602145, float:2.9791982E38)
            r12 = 1
            H0.h r2 = H0.i.c(r7, r12, r2, r10)
            r7 = r13
            k8.W0$g r13 = new k8.W0$g
            com.apple.android.music.concerts.ConcertHubLocationPickerFragment$c r14 = r1.f60290h
            com.apple.android.music.concerts.ConcertHubLocationPickerFragment$d r12 = r1.f60291i
            com.apple.android.music.concerts.z r4 = r1.f60287e
            r16 = r4
            j8.C r4 = r1.f60284b
            r17 = r4
            Sb.B3<j8.C> r4 = r1.f60285c
            r18 = r4
            j8.C r4 = r1.f60283a
            r19 = r4
            r23 = r9
            r22 = r12
            r21 = r14
            r14 = r11
            r13.<init>(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23)
            r4 = 1481801847(0x58528077, float:9.257968E14)
            r12 = 1
            H0.h r4 = H0.i.c(r4, r12, r13, r10)
            O0.i$a r9 = O0.i.a.f14365a
            java.lang.String r12 = "concert_hub_location_screen"
            O0.i r12 = com.apple.android.music.utils.ExtensionsKt.b(r9, r12, r10)
            z0.E1 r13 = Rb.n.f17008c
            java.lang.Object r13 = r10.y(r13)
            bc.l r13 = (p036bc.l) r13
            float r13 = r13.f35817b
            r14 = 0
            r1 = 2
            O0.i r1 = S.O0.h(r12, r13, r14, r1)
            O0.i r1 = S.C2062f1.f(r1, r3)
            java.lang.String r12 = "<this>"
            kotlin.jvm.internal.l.g(r1, r12)
            r12 = 1639865825(0x61be5de1, float:4.3895576E20)
            r10.P(r12)
            java.lang.Object r7 = r10.y(r7)
            T0.o r7 = (T0.InterfaceC2347o) r7
            r12 = -1538104014(0xffffffffa4526532, float:-4.5622207E-17)
            r10.P(r12)
            boolean r12 = r10.C(r7)
            java.lang.Object r13 = r10.A()
            if (r12 != 0) goto L1c6
            if (r13 != r6) goto L1ce
        L1c6:
            com.apple.android.music.utils.f0 r13 = new com.apple.android.music.utils.f0
            r13.<init>(r7)
            r10.t(r13)
        L1ce:
            androidx.compose.ui.input.pointer.PointerInputEventHandler r13 = (androidx.compose.ui.input.pointer.PointerInputEventHandler) r13
            r12 = 0
            r10.Y(r12)
            O0.i r1 = p173i1.M.b(r1, r7, r13)
            r10.Y(r12)
            S.e$l r7 = S.C2057e.f18733c
            O0.e$a r13 = O0.c.a.f14350m
            S.z r7 = S.C2099x.a(r7, r13, r10, r12)
            long r12 = r10.f86140T
            int r12 = java.lang.Long.hashCode(r12)
            z0.J0 r13 = r10.T()
            O0.i r1 = O0.h.c(r1, r10)
            o1.g$a r14 = p291o1.InterfaceC5563g.f66765I
            r14.getClass()
            o1.E$a r14 = p291o1.InterfaceC5563g.a.f66767b
            r10.G()
            boolean r3 = r10.f86139S
            if (r3 == 0) goto L203
            r10.H(r14)
            goto L206
        L203:
            r10.r()
        L206:
            o1.g$a$c r3 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r7, r3, r10)
            o1.g$a$e r7 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r13, r7, r10)
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            o1.g$a$b r13 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r10, r12, r13)
            o1.g$a$a r12 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r10, r12)
            r16 = r14
            o1.g$a$d r14 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r1, r14, r10)
            float r1 = p221k8.X0.f62270d
            O0.i r5 = S.C2062f1.f(r9, r1)
            E1.M.c(r5, r10)
            r5 = -1905065546(0xffffffff8e7301b6, float:-2.9952886E-30)
            r10.P(r5)
            java.lang.Object r5 = r10.A()
            if (r5 != r6) goto L243
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            z0.C0 r5 = C4.f.h(r5)
            r10.t(r5)
        L243:
            z0.t0 r5 = (p506z0.InterfaceC7000t0) r5
            r20 = r1
            r1 = 0
            r10.Y(r1)
            r1 = -1905063224(0xffffffff8e730ac8, float:-2.9957253E-30)
            r10.P(r1)
            boolean r1 = r10.O(r11)
            r17 = r1
            java.lang.Object r1 = r10.A()
            if (r17 != 0) goto L25f
            if (r1 != r6) goto L268
        L25f:
            k8.W0$d r1 = new k8.W0$d
            r6 = 0
            r1.<init>(r11, r5, r6)
            r10.t(r1)
        L268:
            oi.p r1 = (p308oi.p) r1
            r6 = 0
            r10.Y(r6)
            p506z0.V.g(r0, r1, r10)
            if (r15 == 0) goto L279
            int r0 = r15.length()
            if (r0 != 0) goto L288
        L279:
            if (r8 == 0) goto L27c
            goto L288
        L27c:
            java.lang.Object r0 = r5.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L28c
        L288:
            r24 = 1
        L28a:
            r0 = 1
            goto L28f
        L28c:
            r24 = 0
            goto L28a
        L28f:
            r1 = r24 ^ 1
            O0.e$a r5 = O0.c.a.f14351n
            S.e0 r8 = new S.e0
            r8.<init>(r5)
            r5 = r9
            H.N0 r9 = Ta.C2386k.f21325a
            r6 = r13
            r13 = r10
            H.P0 r10 = Ta.C2386k.f21326b
            r11 = r12
            H0.h r12 = p221k8.C5206m.f62433a
            r15 = 16
            r17 = r11
            r11 = 0
            r18 = r14
            r14 = 1600518(0x186c06, float:2.242803E-39)
            r0 = r16
            r16 = r5
            r5 = r0
            r22 = r4
            r0 = r6
            r6 = r7
            r4 = r18
            r7 = r1
            r1 = r17
            H.S.f(r7, r8, r9, r10, r11, r12, r13, r14, r15)
            r10 = r13
            O0.e r13 = O0.c.a.f14339a
            java.lang.String r8 = "invalid weight; must be greater than zero"
            r9 = 1065353216(0x3f800000, float:1.0)
            if (r26 == 0) goto L34e
            r14 = 1073785591(0x4000aaf7, float:2.0104349)
            r10.P(r14)
            r18 = 0
            r19 = 0
            r17 = 0
            r21 = 7
            O0.i r14 = S.O0.j(r16, r17, r18, r19, r20, r21)
            r15 = 0
            m1.a0 r13 = S.C2076l.d(r13, r15)
            r16 = r8
            r15 = 2139095039(0x7f7fffff, float:3.4028235E38)
            long r7 = r10.f86140T
            int r7 = java.lang.Long.hashCode(r7)
            z0.J0 r8 = r10.T()
            O0.i r14 = O0.h.c(r14, r10)
            r10.G()
            r17 = 0
            boolean r11 = r10.f86139S
            if (r11 == 0) goto L2fd
            r10.H(r5)
            goto L300
        L2fd:
            r10.r()
        L300:
            p506z0.H1.c(r13, r3, r10)
            p506z0.H1.c(r8, r6, r10)
            J3.C1366x.f(r7, r10, r0, r10, r1)
            p506z0.H1.c(r14, r4, r10)
            r0 = 6
            r12 = 1
            I.B0.g(r0, r2, r10, r12)
            double r0 = (double) r9
            int r0 = (r0 > r17 ? 1 : (r0 == r17 ? 0 : -1))
            if (r0 <= 0) goto L317
            goto L31a
        L317:
            T.a.a(r16)
        L31a:
            S.x0 r1 = new S.x0
            int r0 = (r9 > r15 ? 1 : (r9 == r15 ? 0 : -1))
            if (r0 <= 0) goto L323
            r7 = r15
        L321:
            r12 = 1
            goto L325
        L323:
            r7 = r9
            goto L321
        L325:
            r1.<init>(r7, r12)
            float r5 = p221k8.X0.f62269c
            r3 = 0
            r4 = 0
            r2 = 0
            r6 = 7
            O0.i r7 = S.O0.j(r1, r2, r3, r4, r5, r6)
            k8.W0$e r0 = new k8.W0$e
            r8 = r22
            r0.<init>(r8)
            r1 = 429863544(0x199f3278, float:1.6460599E-23)
            H0.h r9 = H0.i.c(r1, r12, r0, r10)
            r12 = 6
            r8 = 0
            r11 = 3072(0xc00, float:4.305E-42)
            S.C2093u.a(r7, r8, r9, r10, r11, r12)
            r12 = 0
            r10.Y(r12)
            r1 = 1
            goto L3d7
        L34e:
            r14 = r16
            r15 = 2139095039(0x7f7fffff, float:3.4028235E38)
            r17 = 0
            r16 = r8
            r8 = r22
            r7 = 1074227031(0x40076757, float:2.1156824)
            r10.P(r7)
            double r11 = (double) r9
            int r7 = (r11 > r17 ? 1 : (r11 == r17 ? 0 : -1))
            if (r7 <= 0) goto L365
            goto L368
        L365:
            T.a.a(r16)
        L368:
            S.x0 r7 = new S.x0
            int r11 = (r9 > r15 ? 1 : (r9 == r15 ? 0 : -1))
            if (r11 <= 0) goto L370
        L36e:
            r12 = 1
            goto L372
        L370:
            r15 = r9
            goto L36e
        L372:
            r7.<init>(r15, r12)
            k8.W0$f r9 = new k8.W0$f
            r9.<init>(r8)
            r8 = -1403066225(0xffffffffac5ee88f, float:-3.1677193E-12)
            H0.h r9 = H0.i.c(r8, r12, r9, r10)
            r12 = 6
            r8 = 0
            r11 = 3072(0xc00, float:4.305E-42)
            S.C2093u.a(r7, r8, r9, r10, r11, r12)
            S.w1 r7 = S.w1.a.c(r10)
            S.w1 r8 = S.w1.a.c(r10)
            S.H r9 = new S.H
            S.b r7 = r7.f18869c
            S.b r8 = r8.f18871e
            r9.<init>(r7, r8)
            S.z0 r7 = new S.z0
            r8 = 32
            r7.<init>(r9, r8)
            O0.i r7 = S.y1.c(r14, r7)
            r12 = 0
            m1.a0 r8 = S.C2076l.d(r13, r12)
            long r11 = r10.f86140T
            int r9 = java.lang.Long.hashCode(r11)
            z0.J0 r11 = r10.T()
            O0.i r7 = O0.h.c(r7, r10)
            r10.G()
            boolean r12 = r10.f86139S
            if (r12 == 0) goto L3c2
            r10.H(r5)
            goto L3c5
        L3c2:
            r10.r()
        L3c5:
            p506z0.H1.c(r8, r3, r10)
            p506z0.H1.c(r11, r6, r10)
            J3.C1366x.f(r9, r10, r0, r10, r1)
            p506z0.H1.c(r7, r4, r10)
            r0 = 6
            r1 = 1
            r12 = 0
            G4.C1135c.e(r0, r2, r10, r1, r12)
        L3d7:
            r10.Y(r1)
        L3da:
            z0.S0 r6 = r10.a0()
            if (r6 == 0) goto L3f1
            k8.V0 r0 = new k8.V0
            r1 = r25
            r2 = r26
            r3 = r27
            r4 = r28
            r5 = r30
            r0.<init>(r1, r2, r3, r4, r5)
            r6.f85921d = r0
        L3f1:
            return
    }

    public static final void b(java.lang.String r41, com.apple.android.music.concerts.ConcertHubLocationPickerFragment.a r42, p308oi.l r43, p506z0.InterfaceC6988n r44, int r45) {
            r0 = 564366568(0x21a38ce8, float:1.1082607E-18)
            r1 = r44
            z0.q r12 = r1.i(r0)
            r0 = r41
            boolean r1 = r12.O(r0)
            if (r1 == 0) goto L13
            r1 = 4
            goto L14
        L13:
            r1 = 2
        L14:
            r1 = r45 | r1
            r2 = r42
            boolean r3 = r12.C(r2)
            if (r3 == 0) goto L21
            r3 = 32
            goto L23
        L21:
            r3 = 16
        L23:
            r1 = r1 | r3
            r3 = r43
            boolean r4 = r12.C(r3)
            if (r4 == 0) goto L2f
            r4 = 256(0x100, float:3.59E-43)
            goto L31
        L2f:
            r4 = 128(0x80, float:1.8E-43)
        L31:
            r1 = r1 | r4
            r4 = r1 & 147(0x93, float:2.06E-43)
            r5 = 146(0x92, float:2.05E-43)
            if (r4 != r5) goto L44
            boolean r4 = r12.j()
            if (r4 != 0) goto L3f
            goto L44
        L3f:
            r12.I()
            goto L107
        L44:
            O0.i$a r4 = O0.i.a.f14365a
            r5 = 1065353216(0x3f800000, float:1.0)
            O0.i r4 = S.C2062f1.e(r4, r5)
            float r5 = p221k8.X0.f62268b
            r6 = 0
            r7 = 1
            O0.i r4 = S.O0.h(r4, r6, r5, r7)
            float r5 = (float) r7
            float r6 = p446w0.C6541z1.f80028a
            y0.m r6 = p486y0.C6896p.f84676a
            long r6 = p446w0.C6478q0.e(r6, r12)
            z0.E1 r8 = Rb.n.f17011f
            java.lang.Object r8 = r12.y(r8)
            bc.f r8 = (p036bc.f) r8
            a0.g r8 = r8.f35679d
            O0.i r38 = K.E.a(r5, r6, r4, r8)
            z0.E1 r4 = Rb.n.f17009d
            java.lang.Object r5 = r12.y(r4)
            bc.a r5 = (p036bc.a) r5
            long r5 = r5.f35614A
            r7 = -922856394(0xffffffffc8fe5436, float:-520865.7)
            r12.P(r7)
            w0.B5 r7 = p446w0.B5.f78004a
            long r7 = V0.C2558y.f23307e
            r9 = 1045220557(0x3e4ccccd, float:0.2)
            long r7 = V0.C2558y.b(r7, r9)
            long r9 = V0.C2558y.f23310h
            r11 = 1053609165(0x3ecccccd, float:0.4)
            long r13 = V0.C2558y.b(r9, r11)
            java.lang.Object r11 = r12.y(r4)
            bc.a r11 = (p036bc.a) r11
            r44 = r1
            long r0 = r11.f35667z
            java.lang.Object r11 = r12.y(r4)
            bc.a r11 = (p036bc.a) r11
            r15 = r0
            long r0 = r11.f35667z
            java.lang.Object r4 = r12.y(r4)
            bc.a r4 = (p036bc.a) r4
            r17 = r0
            long r0 = r4.f35667z
            r36 = 2147469004(0x7fffc6cc, float:NaN)
            r37 = 4095(0xfff, float:5.738E-42)
            r19 = r5
            r5 = r13
            r13 = r0
            r1 = r15
            r15 = r9
            r9 = 0
            r35 = r12
            r11 = 0
            r21 = 0
            r23 = 0
            r25 = 0
            r27 = 0
            r29 = 0
            r31 = 0
            r33 = 0
            r3 = r17
            r17 = r15
            r39 = r19
            r19 = r15
            r0 = r44
            w0.u5 r7 = p446w0.B5.d(r1, r3, r5, r7, r9, r11, r13, r15, r17, r19, r21, r23, r25, r27, r29, r31, r33, r35, r36, r37)
            r12 = r35
            r1 = 0
            r12.Y(r1)
            H0.h r5 = p221k8.C5206m.f62434b
            int r1 = r0 << 3
            r2 = r1 & 112(0x70, float:1.57E-43)
            r3 = 221184(0x36000, float:3.09945E-40)
            r2 = r2 | r3
            r1 = r1 & 896(0x380, float:1.256E-42)
            r1 = r1 | r2
            int r0 = r0 << 21
            r2 = 1879048192(0x70000000, float:1.5845633E29)
            r0 = r0 & r2
            r13 = r1 | r0
            r6 = 2131232764(0x7f0807fc, float:1.8081646E38)
            r10 = 0
            r4 = 0
            r14 = 264(0x108, float:3.7E-43)
            r2 = r41
            r3 = r42
            r11 = r43
            r1 = r38
            r8 = r39
            p378s7.m.a(r1, r2, r3, r4, r5, r6, r7, r8, r10, r11, r12, r13, r14)
        L107:
            z0.S0 r6 = r12.a0()
            if (r6 == 0) goto L11d
            com.apple.android.music.collection2.fragment.e r0 = new com.apple.android.music.collection2.fragment.e
            r5 = 1
            r1 = r41
            r2 = r42
            r3 = r43
            r4 = r45
            r0.<init>(r1, r2, r3, r4, r5)
            r6.f85921d = r0
        L11d:
            return
    }
}
