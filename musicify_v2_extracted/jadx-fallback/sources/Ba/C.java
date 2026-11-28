package Ba;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Ba.C f988a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f989b = 0.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f990c = 0.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float f991d = 0.0f;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.NavTabsViewModel f992a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.util.List<Ba.C.d> f993b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p308oi.a<kotlin.Unit> f994c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0 f995d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ p025b1.d f996e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ p308oi.a<kotlin.Unit> f997f;

        public a(com.apple.android.music.common.NavTabsViewModel r1, java.util.List r2, p308oi.a r3, p506z0.InterfaceC7000t0 r4, p025b1.d r5, p308oi.a r6) {
                r0 = this;
                r0.<init>()
                r0.f992a = r1
                r0.f993b = r2
                r0.f994c = r3
                r0.f995d = r4
                r0.f996e = r5
                r0.f997f = r6
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r11, java.lang.Integer r12) {
                r10 = this;
                r7 = r11
                z0.n r7 = (p506z0.InterfaceC6988n) r7
                java.lang.Number r12 = (java.lang.Number) r12
                int r11 = r12.intValue()
                r11 = r11 & 3
                r12 = 2
                if (r11 != r12) goto L1a
                boolean r11 = r7.j()
                if (r11 != 0) goto L15
                goto L1a
            L15:
                r7.I()
                goto Lcb
            L1a:
                r11 = 652632224(0x26e660a0, float:1.5985646E-15)
                r7.P(r11)
                java.lang.Object r11 = r7.A()
                z0.n$a$a r12 = p506z0.InterfaceC6988n.a.f86081a
                if (r11 != r12) goto L31
                java.lang.Boolean r11 = java.lang.Boolean.FALSE
                z0.C0 r11 = C4.f.h(r11)
                r7.t(r11)
            L31:
                r5 = r11
                z0.t0 r5 = (p506z0.InterfaceC7000t0) r5
                r7.J()
                com.apple.android.music.common.NavTabsViewModel r11 = r10.f992a
                m1.A r4 = r11.getTopNavTabsCoordinates()
                java.lang.Object r11 = r5.getValue()
                java.lang.Boolean r11 = (java.lang.Boolean) r11
                boolean r11 = r11.booleanValue()
                r0 = 652644046(0x26e68ece, float:1.5998163E-15)
                r7.P(r0)
                java.util.List<Ba.C$d> r0 = r10.f993b
                boolean r0 = r7.O(r0)
                oi.a<kotlin.Unit> r1 = r10.f994c
                boolean r1 = r7.O(r1)
                r0 = r0 | r1
                boolean r11 = r7.c(r11)
                r11 = r11 | r0
                boolean r0 = r7.O(r4)
                r11 = r11 | r0
                java.lang.Object r0 = r7.A()
                z0.t0 r3 = r10.f995d
                r6 = 1
                if (r11 != 0) goto L6f
                if (r0 != r12) goto L9f
            L6f:
                java.lang.Object r11 = r5.getValue()
                java.lang.Boolean r11 = (java.lang.Boolean) r11
                boolean r11 = r11.booleanValue()
                java.util.List<Ba.C$d> r1 = r10.f993b
                oi.a<kotlin.Unit> r2 = r10.f994c
                if (r11 != 0) goto L8e
                Ba.y r0 = new Ba.y
                r0.<init>(r1, r2, r3, r4, r5)
                H0.h r11 = new H0.h
                r12 = -908455304(0xffffffffc9da1278, float:-1786447.0)
                r11.<init>(r12, r0, r6)
                r0 = r11
                goto L9c
            L8e:
                Ba.B r11 = new Ba.B
                r11.<init>(r1, r2, r3)
                H0.h r12 = new H0.h
                r0 = 1608907457(0x5fe5fac1, float:3.314354E19)
                r12.<init>(r0, r11, r6)
                r0 = r12
            L9c:
                r7.t(r0)
            L9f:
                oi.q r0 = (p308oi.q) r0
                r7.J()
                float r11 = p446w0.k6.f79333a
                long r11 = V0.C2558y.f23310h
                w0.j6 r11 = p446w0.k6.a(r11, r7)
                r12 = r3
                r3 = r0
                H0.h r0 = Ba.V.f1053d
                Ba.w r1 = new Ba.w
                b1.d r2 = r10.f996e
                oi.a<kotlin.Unit> r10 = r10.f997f
                r1.<init>(r2, r10, r12)
                r10 = -1350852881(0xffffffffaf7b9eef, float:-2.2884782E-10)
                H0.h r2 = H0.i.c(r10, r6, r1, r7)
                r8 = 390(0x186, float:5.47E-43)
                r9 = 178(0xb2, float:2.5E-43)
                r1 = 0
                r4 = 0
                r5 = 0
                r6 = r11
                p446w0.C6511v.b(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
            Lcb:
                kotlin.Unit r10 = kotlin.Unit.f62964a
                return r10
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.q<S.InterfaceC2095v, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f998a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p507z1.X f999b;

        public b(java.lang.String r1, p507z1.X r2) {
                r0 = this;
                r0.<init>()
                r0.f998a = r1
                r0.f999b = r2
                return
        }

        @Override // p308oi.q
        public final kotlin.Unit invoke(S.InterfaceC2095v r13, p506z0.InterfaceC6988n r14, java.lang.Integer r15) {
                r12 = this;
                S.v r13 = (S.InterfaceC2095v) r13
                r4 = r14
                z0.n r4 = (p506z0.InterfaceC6988n) r4
                java.lang.Number r15 = (java.lang.Number) r15
                int r14 = r15.intValue()
                java.lang.String r15 = "$this$BoxWithConstraints"
                kotlin.jvm.internal.l.g(r13, r15)
                r15 = r14 & 6
                if (r15 != 0) goto L1e
                boolean r15 = r4.O(r13)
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
                if (r14 != r15) goto L2f
                boolean r14 = r4.j()
                if (r14 != 0) goto L2b
                goto L2f
            L2b:
                r4.I()
                goto La0
            L2f:
                z1.T r5 = p507z1.U.a(r4)
                r14 = 373149151(0x163dcddf, float:1.533226E-25)
                r4.P(r14)
                java.lang.String r14 = r12.f998a
                boolean r15 = r4.O(r14)
                z1.X r2 = r12.f999b
                boolean r0 = r4.O(r2)
                r15 = r15 | r0
                java.lang.Object r0 = r4.A()
                if (r15 != 0) goto L50
                z0.n$a$a r15 = p506z0.InterfaceC6988n.a.f86081a
                if (r0 != r15) goto L6a
            L50:
                r9 = 0
                r11 = 1012(0x3f4, float:1.418E-42)
                java.lang.String r6 = r12.f998a
                r8 = 0
                r7 = r2
                z1.Q r15 = p507z1.T.a(r5, r6, r7, r8, r9, r11)
                r0 = 32
                long r5 = r15.f86315c
                long r0 = r5 >> r0
                int r15 = (int) r0
                java.lang.Integer r0 = java.lang.Integer.valueOf(r15)
                r4.t(r0)
            L6a:
                java.lang.Number r0 = (java.lang.Number) r0
                int r3 = r0.intValue()
                r4.J()
                long r0 = r13.c()
                int r13 = O1.a.h(r0)
                if (r3 <= r13) goto L90
                r13 = -1317087741(0xffffffffb17ed603, float:-3.7083516E-9)
                r4.P(r13)
                Ba.C r0 = Ba.C.f988a
                r5 = 3072(0xc00, float:4.305E-42)
                java.lang.String r1 = r12.f998a
                r0.m(r1, r2, r3, r4, r5)
                r4.J()
                goto La0
            L90:
                r12 = -1316974591(0xffffffffb1809001, float:-3.7416616E-9)
                r4.P(r12)
                Ba.C r12 = Ba.C.f988a
                r13 = 384(0x180, float:5.38E-43)
                r12.n(r14, r2, r4, r13)
                r4.J()
            La0:
                kotlin.Unit r12 = kotlin.Unit.f62964a
                return r12
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p025b1.d f1000a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f1001b;

        public c(p025b1.d r1, java.lang.String r2) {
                r0 = this;
                r0.<init>()
                r0.f1000a = r1
                r0.f1001b = r2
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
                r2 = 0
                r3 = 0
                b1.d r0 = r8.f1000a
                java.lang.String r1 = r8.f1001b
                r6 = 0
                r7 = 12
                p446w0.R1.c(r0, r1, r2, r3, r5, r6, r7)
            L26:
                kotlin.Unit r8 = kotlin.Unit.f62964a
                return r8
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f1002a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f1003b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final V0.C2558y f1004c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final p308oi.l<p252m1.A, kotlin.Unit> f1005d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final p308oi.a<kotlin.Unit> f1006e;

        public d() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public d(java.lang.String r2, int r3, V0.C2558y r4, p308oi.l r5, p308oi.a r6) {
                r1 = this;
                java.lang.String r0 = "contentDescription"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "onClick"
                kotlin.jvm.internal.l.g(r6, r0)
                r1.<init>()
                r1.f1002a = r2
                r1.f1003b = r3
                r1.f1004c = r4
                r1.f1005d = r5
                r1.f1006e = r6
                return
        }

        public /* synthetic */ d(java.lang.String r3, int r4, V0.C2558y r5, p308oi.l r6, p308oi.a r7, int r8) {
                r2 = this;
                r0 = r8 & 4
                r1 = 0
                if (r0 == 0) goto L6
                r5 = r1
            L6:
                r8 = r8 & 8
                if (r8 == 0) goto Lb
                r6 = r1
            Lb:
                r2.<init>(r3, r4, r5, r6, r7)
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof Ba.C.d
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                Ba.C$d r5 = (Ba.C.d) r5
                java.lang.String r1 = r5.f1002a
                java.lang.String r3 = r4.f1002a
                boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
                if (r1 != 0) goto L17
                return r2
            L17:
                int r1 = r4.f1003b
                int r3 = r5.f1003b
                if (r1 == r3) goto L1e
                return r2
            L1e:
                V0.y r1 = r4.f1004c
                V0.y r3 = r5.f1004c
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L29
                return r2
            L29:
                oi.l<m1.A, kotlin.Unit> r1 = r4.f1005d
                oi.l<m1.A, kotlin.Unit> r3 = r5.f1005d
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L34
                return r2
            L34:
                oi.a<kotlin.Unit> r4 = r4.f1006e
                oi.a<kotlin.Unit> r5 = r5.f1006e
                boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
                if (r4 != 0) goto L3f
                return r2
            L3f:
                return r0
        }

        public final int hashCode() {
                r5 = this;
                java.lang.String r0 = r5.f1002a
                int r0 = r0.hashCode()
                r1 = 31
                int r0 = r0 * r1
                int r2 = r5.f1003b
                int r0 = I.W.a(r2, r0, r1)
                r2 = 0
                V0.y r3 = r5.f1004c
                if (r3 != 0) goto L16
                r3 = r2
                goto L1c
            L16:
                long r3 = r3.f23313a
                int r3 = java.lang.Long.hashCode(r3)
            L1c:
                int r0 = r0 + r3
                int r0 = r0 * r1
                oi.l<m1.A, kotlin.Unit> r3 = r5.f1005d
                if (r3 != 0) goto L23
                goto L27
            L23:
                int r2 = r3.hashCode()
            L27:
                int r0 = r0 + r2
                int r0 = r0 * r1
                oi.a<kotlin.Unit> r5 = r5.f1006e
                int r5 = r5.hashCode()
                int r5 = r5 + r0
                return r5
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "OptionMenuItem(contentDescription="
                r0.<init>(r1)
                java.lang.String r1 = r2.f1002a
                r0.append(r1)
                java.lang.String r1 = ", iconResourceId="
                r0.append(r1)
                int r1 = r2.f1003b
                r0.append(r1)
                java.lang.String r1 = ", overrideTint="
                r0.append(r1)
                V0.y r1 = r2.f1004c
                r0.append(r1)
                java.lang.String r1 = ", onOffsetAndSizeStateChange="
                r0.append(r1)
                oi.l<m1.A, kotlin.Unit> r1 = r2.f1005d
                r0.append(r1)
                java.lang.String r1 = ", onClick="
                r0.append(r1)
                oi.a<kotlin.Unit> r2 = r2.f1006e
                r0.append(r2)
                java.lang.String r2 = ")"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.scaffold.AppBarAware$PrimaryAppBar$1$1", f = "AppBarAware.kt", l = {159}, m = "invokeSuspend")
    public static final class e extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1007a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ U.L f1008b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.viewmodel.FloatingElementsViewModel f1009c;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.viewmodel.FloatingElementsViewModel f1010a;

            public a(com.apple.android.music.viewmodel.FloatingElementsViewModel r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f1010a = r1
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(java.lang.Object r1, kotlin.coroutines.Continuation r2) {
                    r0 = this;
                    java.lang.Number r1 = (java.lang.Number) r1
                    int r1 = r1.intValue()
                    if (r1 != 0) goto La
                    r1 = 1
                    goto Lb
                La:
                    r1 = 0
                Lb:
                    com.apple.android.music.viewmodel.FloatingElementsViewModel r0 = r0.f1010a
                    r0.setPageTitleVisible(r1)
                    kotlin.Unit r0 = kotlin.Unit.f62964a
                    return r0
            }
        }

        public e(U.L r1, com.apple.android.music.viewmodel.FloatingElementsViewModel r2, kotlin.coroutines.Continuation<? super Ba.C.e> r3) {
                r0 = this;
                r0.f1008b = r1
                r0.f1009c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                Ba.C$e r2 = new Ba.C$e
                U.L r0 = r1.f1008b
                com.apple.android.music.viewmodel.FloatingElementsViewModel r1 = r1.f1009c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                Ba.C$e r0 = (Ba.C.e) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f1007a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r5)
                goto L34
            Ld:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L15:
                p020ai.r.b(r5)
                Ba.J r5 = new Ba.J
                U.L r1 = r4.f1008b
                r3 = 0
                r5.<init>(r1, r3)
                Qj.m0 r5 = C4.f.l(r5)
                Ba.C$e$a r1 = new Ba.C$e$a
                com.apple.android.music.viewmodel.FloatingElementsViewModel r3 = r4.f1009c
                r1.<init>(r3)
                r4.f1007a = r2
                java.lang.Object r4 = r5.collect(r1, r4)
                if (r4 != r0) goto L34
                return r0
            L34:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f implements p308oi.q<H.U, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> f1011a;

        public f(p308oi.p<? super p506z0.InterfaceC6988n, ? super java.lang.Integer, kotlin.Unit> r1) {
                r0 = this;
                r0.<init>()
                r0.f1011a = r1
                return
        }

        @Override // p308oi.q
        public final kotlin.Unit invoke(H.U r8, p506z0.InterfaceC6988n r9, java.lang.Integer r10) {
                r7 = this;
                H.U r8 = (H.U) r8
                r4 = r9
                z0.n r4 = (p506z0.InterfaceC6988n) r4
                java.lang.Number r10 = (java.lang.Number) r10
                r10.intValue()
                java.lang.String r9 = "$this$AnimatedVisibility"
                kotlin.jvm.internal.l.g(r8, r9)
                r8 = -1028076023(0xffffffffc2b8ce09, float:-92.40241)
                r4.P(r8)
                O0.i$a r8 = O0.i.a.f14365a
                java.util.WeakHashMap<android.view.View, S.w1> r9 = S.w1.f18866x
                S.w1 r9 = S.w1.a.c(r4)
                S.z0 r10 = new S.z0
                S.k1 r9 = r9.l
                r0 = 16
                r10.<init>(r9, r0)
                O0.i r8 = S.y1.c(r8, r10)
                r9 = 1065353216(0x3f800000, float:1.0)
                O0.i r8 = S.C2062f1.e(r8, r9)
                r9 = 2131165498(0x7f07013a, float:1.7945215E38)
                float r10 = E1.M.f(r4, r9)
                float r9 = E1.M.f(r4, r9)
                r0 = 2131166722(0x7f070602, float:1.7947697E38)
                float r0 = E1.M.f(r4, r0)
                r1 = 2131166721(0x7f070601, float:1.7947695E38)
                float r1 = E1.M.f(r4, r1)
                O0.i r8 = S.O0.i(r8, r10, r0, r9, r1)
                boolean r9 = Rb.I.a(r4)
                if (r9 != 0) goto L54
                goto L5a
            L54:
                float r9 = p446w0.k6.f79333a
                O0.i r8 = S.C2062f1.f(r8, r9)
            L5a:
                r4.J()
                S.e$d r9 = S.C2057e.f18732b
                O0.e$b r10 = O0.c.a.f14349k
                r0 = 54
                S.a1 r9 = S.Y0.a(r9, r10, r4, r0)
                long r0 = r4.m()
                int r10 = java.lang.Long.hashCode(r0)
                z0.J0 r0 = r4.q()
                O0.i r8 = O0.h.c(r8, r4)
                o1.g$a r1 = p291o1.InterfaceC5563g.f66765I
                r1.getClass()
                o1.E$a r1 = p291o1.InterfaceC5563g.a.f66767b
                z0.c r2 = r4.k()
                if (r2 == 0) goto Le1
                r4.G()
                boolean r2 = r4.g()
                if (r2 == 0) goto L91
                r4.H(r1)
                goto L94
            L91:
                r4.r()
            L94:
                o1.g$a$c r1 = p291o1.InterfaceC5563g.a.f66771f
                p506z0.H1.c(r9, r1, r4)
                o1.g$a$e r9 = p291o1.InterfaceC5563g.a.f66770e
                p506z0.H1.c(r0, r9, r4)
                java.lang.Integer r9 = java.lang.Integer.valueOf(r10)
                o1.g$a$b r10 = p291o1.InterfaceC5563g.a.f66772g
                p506z0.H1.a(r4, r9, r10)
                o1.g$a$a r9 = p291o1.InterfaceC5563g.a.f66773h
                p506z0.H1.b(r4, r9)
                o1.g$a$d r9 = p291o1.InterfaceC5563g.a.f66769d
                p506z0.H1.c(r8, r9, r4)
                oi.p<z0.n, java.lang.Integer, kotlin.Unit> r7 = r7.f1011a
                if (r7 != 0) goto Lca
                r7 = 1112050886(0x42488cc6, float:50.137474)
                r4.P(r7)
                Ba.C r0 = Ba.C.f988a
                r5 = 3072(0xc00, float:4.305E-42)
                r6 = 7
                r1 = 0
                r2 = 0
                r3 = 0
                r0.o(r1, r2, r3, r4, r5, r6)
                r4.J()
                goto Ldb
            Lca:
                r8 = 1112115056(0x42498770, float:50.382263)
                r4.P(r8)
                r8 = 0
                java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
                r7.invoke(r4, r8)
                r4.J()
            Ldb:
                r4.u()
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
            Le1:
                Nj.K.g()
                r7 = 0
                throw r7
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.scaffold.AppBarAware$ScrollingTitle$1$1", f = "AppBarAware.kt", l = {947, 953, 954, 955}, m = "invokeSuspend")
    public static final class g extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public I.R0 f1012a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f1013b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ K.p1 f1014c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ int f1015d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ float f1016e;

        public g(K.p1 r1, int r2, float r3, kotlin.coroutines.Continuation<? super Ba.C.g> r4) {
                r0 = this;
                r0.f1014c = r1
                r0.f1015d = r2
                r0.f1016e = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                Ba.C$g r3 = new Ba.C$g
                int r0 = r2.f1015d
                float r1 = r2.f1016e
                K.p1 r2 = r2.f1014c
                r3.<init>(r2, r0, r1, r4)
                return r3
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                Ba.C$g r0 = (Ba.C.g) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
                r11 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r11.f1013b
                r2 = 0
                int r3 = r11.f1015d
                r4 = 4
                r5 = 3
                r6 = 1
                K.p1 r7 = r11.f1014c
                r8 = 2
                if (r1 == 0) goto L35
                if (r1 == r6) goto L31
                if (r1 == r8) goto L2b
                if (r1 == r5) goto L25
                if (r1 != r4) goto L1d
                I.R0 r1 = r11.f1012a
                p020ai.r.b(r12)
                goto L5d
            L1d:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r12)
                throw r11
            L25:
                I.R0 r1 = r11.f1012a
                p020ai.r.b(r12)
                goto L8d
            L2b:
                I.R0 r1 = r11.f1012a
                p020ai.r.b(r12)
                goto L72
            L31:
                p020ai.r.b(r12)
                goto L4a
            L35:
                p020ai.r.b(r12)
                r11.f1013b = r6
                z0.A0 r12 = r7.f9759a
                int r12 = r12.p()
                int r12 = 0 - r12
                float r12 = (float) r12
                java.lang.Object r12 = D1.c.w(r7, r12, r11)
                if (r12 != r0) goto L4a
                goto La0
            L4a:
                float r12 = (float) r3
                float r1 = r11.f1016e
                float r12 = r12 / r1
                r1 = 1000(0x3e8, float:1.401E-42)
                float r1 = (float) r1
                float r12 = r12 * r1
                int r12 = p347qi.a.b(r12)
                I.C r1 = I.D.f6597d
                I.R0 r12 = I.C1251m.f(r12, r2, r1, r8)
                r1 = r12
            L5d:
                int r12 = Hj.a.f6551d
                r9 = 1200(0x4b0, double:5.93E-321)
                Hj.c r12 = Hj.c.MILLISECONDS
                long r9 = Gj.C1149a.v(r9, r12)
                r11.f1012a = r1
                r11.f1013b = r8
                java.lang.Object r12 = Nj.S.c(r9, r11)
                if (r12 != r0) goto L72
                goto La0
            L72:
                r11.f1012a = r1
                r11.f1013b = r5
                z0.A0 r12 = r7.f9759a
                int r12 = r12.p()
                int r12 = r3 - r12
                float r12 = (float) r12
                java.lang.Object r12 = D1.c.c(r7, r12, r1, r11)
                fi.a r6 = p129fi.a.COROUTINE_SUSPENDED
                if (r12 != r6) goto L88
                goto L8a
            L88:
                kotlin.Unit r12 = kotlin.Unit.f62964a
            L8a:
                if (r12 != r0) goto L8d
                goto La0
            L8d:
                r11.f1012a = r1
                r11.f1013b = r4
                z0.A0 r12 = r7.f9759a
                int r12 = r12.p()
                int r12 = 0 - r12
                float r12 = (float) r12
                java.lang.Object r12 = D1.c.w(r7, r12, r11)
                if (r12 != r0) goto L5d
            La0:
                return r0
        }
    }

    static {
            Ba.C r0 = new Ba.C
            r0.<init>()
            Ba.C.f988a = r0
            r0 = 16
            float r0 = (float) r0
            Ba.C.f989b = r0
            r0 = 30
            float r0 = (float) r0
            Ba.C.f990c = r0
            r0 = 48
            float r0 = (float) r0
            Ba.C.f991d = r0
            return
    }

    public static void q(X0.c r13, boolean r14, float r15) {
            r0 = 0
            int r1 = (r15 > r0 ? 1 : (r15 == r0 ? 0 : -1))
            if (r1 > 0) goto L6
            return
        L6:
            float r1 = Ba.C.f989b
            float r1 = r13.A1(r1)
            r3 = 32
            if (r14 == 0) goto L12
            r4 = r0
            goto L1d
        L12:
            long r4 = r13.c()
            long r4 = r4 >> r3
            int r4 = (int) r4
            float r4 = java.lang.Float.intBitsToFloat(r4)
            float r4 = r4 - r1
        L1d:
            int r4 = java.lang.Float.floatToRawIntBits(r4)
            long r4 = (long) r4
            int r6 = java.lang.Float.floatToRawIntBits(r0)
            long r6 = (long) r6
            long r4 = r4 << r3
            r8 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r6 = r6 & r8
            long r4 = r4 | r6
            long r6 = r13.c()
            long r6 = r6 & r8
            int r6 = (int) r6
            float r6 = java.lang.Float.intBitsToFloat(r6)
            int r7 = java.lang.Float.floatToRawIntBits(r1)
            long r10 = (long) r7
            int r6 = java.lang.Float.floatToRawIntBits(r6)
            long r6 = (long) r6
            long r10 = r10 << r3
            long r6 = r6 & r8
            long r6 = r6 | r10
            long r8 = V0.C2558y.f23304b
            r10 = 1065353216(0x3f800000, float:1.0)
            int r11 = (r15 > r10 ? 1 : (r15 == r10 ? 0 : -1))
            if (r11 <= 0) goto L50
            r11 = r10
            goto L51
        L50:
            r11 = r15
        L51:
            float r10 = r10 - r11
            long r10 = V0.C2558y.b(r8, r10)
            V0.y r12 = new V0.y
            r12.<init>(r10)
            V0.y r10 = new V0.y
            r10.<init>(r8)
            V0.y[] r8 = new V0.C2558y[]{r12, r10}
            java.util.List r8 = p042bi.o.t(r8)
            if (r14 == 0) goto L6b
            goto L75
        L6b:
            long r9 = r13.c()
            long r9 = r9 >> r3
            int r0 = (int) r9
            float r0 = java.lang.Float.intBitsToFloat(r0)
        L75:
            if (r14 == 0) goto L78
            goto L84
        L78:
            long r9 = r13.c()
            long r9 = r9 >> r3
            int r3 = (int) r9
            float r3 = java.lang.Float.intBitsToFloat(r3)
            float r1 = r3 - r1
        L84:
            r3 = 8
            V0.S r3 = V0.AbstractC2555v.a.a(r8, r0, r1, r3)
            r10 = 0
            r11 = 6
            r8 = 0
            r9 = 0
            r12 = 56
            r2 = r13
            X0.e.J1(r2, r3, r4, r6, r8, r9, r10, r11, r12)
            return
    }

    public final void a(java.util.List<Ba.C.d> r25, p308oi.a<kotlin.Unit> r26, p025b1.d r27, p308oi.a<kotlin.Unit> r28, p506z0.InterfaceC6988n r29, int r30, int r31) {
            r24 = this;
            r0 = 883054103(0x34a25617, float:3.023749E-7)
            r1 = r29
            z0.q r0 = r1.i(r0)
            r1 = r31 & 1
            if (r1 == 0) goto L13
            r2 = r30 | 6
            r3 = r2
            r2 = r25
            goto L20
        L13:
            r2 = r25
            boolean r3 = r0.C(r2)
            if (r3 == 0) goto L1d
            r3 = 4
            goto L1e
        L1d:
            r3 = 2
        L1e:
            r3 = r30 | r3
        L20:
            r4 = r31 & 2
            if (r4 == 0) goto L29
            r3 = r3 | 48
        L26:
            r5 = r26
            goto L3b
        L29:
            r5 = r30 & 48
            if (r5 != 0) goto L26
            r5 = r26
            boolean r6 = r0.C(r5)
            if (r6 == 0) goto L38
            r6 = 32
            goto L3a
        L38:
            r6 = 16
        L3a:
            r3 = r3 | r6
        L3b:
            r6 = r31 & 4
            if (r6 == 0) goto L44
            r3 = r3 | 384(0x180, float:5.38E-43)
            r7 = r27
            goto L52
        L44:
            r7 = r27
            boolean r8 = r0.O(r7)
            if (r8 == 0) goto L4f
            r8 = 256(0x100, float:3.59E-43)
            goto L51
        L4f:
            r8 = 128(0x80, float:1.8E-43)
        L51:
            r3 = r3 | r8
        L52:
            r8 = r31 & 8
            if (r8 == 0) goto L5b
            r3 = r3 | 3072(0xc00, float:4.305E-42)
            r9 = r28
            goto L69
        L5b:
            r9 = r28
            boolean r10 = r0.C(r9)
            if (r10 == 0) goto L66
            r10 = 2048(0x800, float:2.87E-42)
            goto L68
        L66:
            r10 = 1024(0x400, float:1.435E-42)
        L68:
            r3 = r3 | r10
        L69:
            r3 = r3 & 1171(0x493, float:1.641E-42)
            r10 = 1170(0x492, float:1.64E-42)
            if (r3 != r10) goto L83
            boolean r3 = r0.j()
            if (r3 != 0) goto L76
            goto L83
        L76:
            r0.I()
            r18 = r2
            r19 = r5
            r20 = r7
            r21 = r9
            goto L143
        L83:
            r3 = 0
            if (r1 == 0) goto L88
            r11 = r3
            goto L89
        L88:
            r11 = r2
        L89:
            if (r4 == 0) goto L8d
            r12 = r3
            goto L8e
        L8d:
            r12 = r5
        L8e:
            if (r6 == 0) goto L92
            r14 = r3
            goto L93
        L92:
            r14 = r7
        L93:
            if (r8 == 0) goto L97
            r15 = r3
            goto L98
        L97:
            r15 = r9
        L98:
            r1 = -351148074(0xffffffffeb11e7d6, float:-1.7638906E26)
            r0.P(r1)
            z0.J r1 = p110f.g.f57458a
            java.lang.Object r1 = r0.y(r1)
            android.app.Activity r1 = (android.app.Activity) r1
            boolean r2 = r1 instanceof p089e.i
            if (r2 == 0) goto L161
            androidx.lifecycle.g0 r1 = (androidx.lifecycle.g0) r1
            boolean r2 = r1 instanceof androidx.lifecycle.InterfaceC2919q
            if (r2 == 0) goto Lb8
            r2 = r1
            androidx.lifecycle.q r2 = (androidx.lifecycle.InterfaceC2919q) r2
            s3.a r2 = r2.getDefaultViewModelCreationExtras()
            goto Lba
        Lb8:
            s3.a$a r2 = p374s3.a.C0822a.f75177b
        Lba:
            kotlin.jvm.internal.H r3 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.common.NavTabsViewModel> r4 = com.apple.android.music.common.NavTabsViewModel.class
            vi.d r4 = r3.b(r4)
            androidx.lifecycle.b0 r1 = p393t3.b.a(r4, r1, r2, r0)
            r2 = 0
            r0.Y(r2)
            r10 = r1
            com.apple.android.music.common.NavTabsViewModel r10 = (com.apple.android.music.common.NavTabsViewModel) r10
            androidx.lifecycle.g0 r1 = p393t3.a.a(r0)
            if (r1 == 0) goto L159
            boolean r4 = r1 instanceof androidx.lifecycle.InterfaceC2919q
            if (r4 == 0) goto Ldf
            r4 = r1
            androidx.lifecycle.q r4 = (androidx.lifecycle.InterfaceC2919q) r4
            s3.a r4 = r4.getDefaultViewModelCreationExtras()
            goto Le1
        Ldf:
            s3.a$a r4 = p374s3.a.C0822a.f75177b
        Le1:
            java.lang.Class<com.apple.android.music.viewmodel.FloatingElementsViewModel> r5 = com.apple.android.music.viewmodel.FloatingElementsViewModel.class
            vi.d r3 = r3.b(r5)
            androidx.lifecycle.b0 r1 = p393t3.b.a(r3, r1, r4, r0)
            com.apple.android.music.viewmodel.FloatingElementsViewModel r1 = (com.apple.android.music.viewmodel.FloatingElementsViewModel) r1
            androidx.lifecycle.H r1 = r1.getFloatingElementColorScheme()
            z0.t0 r13 = com.apple.android.music.library3.librarypin.j.g(r1, r0)
            r1 = 808660103(0x30332c87, float:6.51831E-10)
            r0.P(r1)
            java.lang.Object r1 = r13.getValue()
            Ba.l0 r1 = (Ba.l0) r1
            r3 = 1
            if (r1 == 0) goto L123
            java.lang.Object r1 = r13.getValue()
            Ba.l0 r1 = (Ba.l0) r1
            Ba.l0 r4 = Ba.l0.f1160c
            boolean r1 = kotlin.jvm.internal.l.c(r1, r4)
            if (r1 == 0) goto L113
            goto L123
        L113:
            java.lang.Object r1 = r13.getValue()
            Ba.l0 r1 = (Ba.l0) r1
            if (r1 == 0) goto L121
            boolean r1 = r1.f1161a
            if (r1 != r3) goto L121
            r1 = r3
            goto L127
        L121:
            r1 = r2
            goto L127
        L123:
            boolean r1 = B3.h.m(r0)
        L127:
            r0.Y(r2)
            Ba.C$a r9 = new Ba.C$a
            r9.<init>(r10, r11, r12, r13, r14, r15)
            r4 = 892946217(0x35394729, float:6.902142E-7)
            H0.h r3 = H0.i.c(r4, r3, r9, r0)
            r4 = 48
            p036bc.e.b(r1, r3, r0, r4, r2)
            r18 = r11
            r19 = r12
            r20 = r14
            r21 = r15
        L143:
            z0.S0 r0 = r0.a0()
            if (r0 == 0) goto L158
            Ba.a r16 = new Ba.a
            r17 = r24
            r22 = r30
            r23 = r31
            r16.<init>(r17, r18, r19, r20, r21, r22, r23)
            r1 = r16
            r0.f85921d = r1
        L158:
            return
        L159:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "No ViewModelStoreOwner was provided via LocalViewModelStoreOwner"
            r0.<init>(r1)
            throw r0
        L161:
            android.content.ActivityNotFoundException r0 = new android.content.ActivityNotFoundException
            if (r1 == 0) goto L169
            java.lang.String r3 = C3.C0984b.f(r1)
        L169:
            java.lang.String r1 = "Activity ("
            java.lang.String r2 = ") is not a ViewModelStoreOwner"
            java.lang.String r1 = F9.j.c(r1, r3, r2)
            r0.<init>(r1)
            throw r0
    }

    public final void b(p506z0.InterfaceC7000t0 r23, Ba.l0 r24, H0.h r25, p506z0.InterfaceC6988n r26, int r27) {
            r22 = this;
            r2 = r23
            r3 = r24
            r4 = r25
            r5 = r27
            r0 = -1553307979(0xffffffffa36a66b5, float:-1.27069145E-17)
            r1 = r26
            z0.q r0 = r1.i(r0)
            r1 = r5 & 6
            r6 = 4
            if (r1 != 0) goto L21
            boolean r1 = r0.O(r2)
            if (r1 == 0) goto L1e
            r1 = r6
            goto L1f
        L1e:
            r1 = 2
        L1f:
            r1 = r1 | r5
            goto L22
        L21:
            r1 = r5
        L22:
            r7 = r5 & 48
            if (r7 != 0) goto L32
            boolean r7 = r0.O(r3)
            if (r7 == 0) goto L2f
            r7 = 32
            goto L31
        L2f:
            r7 = 16
        L31:
            r1 = r1 | r7
        L32:
            r7 = r5 & 384(0x180, float:5.38E-43)
            if (r7 != 0) goto L42
            boolean r7 = r0.C(r4)
            if (r7 == 0) goto L3f
            r7 = 256(0x100, float:3.59E-43)
            goto L41
        L3f:
            r7 = 128(0x80, float:1.8E-43)
        L41:
            r1 = r1 | r7
        L42:
            r7 = r1 & 147(0x93, float:2.06E-43)
            r8 = 146(0x92, float:2.05E-43)
            if (r7 != r8) goto L55
            boolean r7 = r0.j()
            if (r7 != 0) goto L4f
            goto L55
        L4f:
            r0.I()
            r19 = r0
            goto Lb6
        L55:
            z0.E1 r7 = Rb.n.f17011f
            java.lang.Object r7 = r0.y(r7)
            bc.f r7 = (p036bc.f) r7
            a0.g r13 = r7.f35685j
            java.lang.Object r7 = r2.getValue()
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            long r14 = V0.C2558y.f23310h
            r8 = 0
            float r9 = (float) r8
            r10 = 571597976(0x2211e498, float:1.977218E-18)
            r0.P(r10)
            r1 = r1 & 14
            r10 = 1
            if (r1 != r6) goto L7a
            r1 = r10
            goto L7b
        L7a:
            r1 = r8
        L7b:
            java.lang.Object r6 = r0.A()
            if (r1 != 0) goto L85
            z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
            if (r6 != r1) goto L8e
        L85:
            Ba.k r6 = new Ba.k
            r1 = 0
            r6.<init>(r2, r1)
            r0.t(r6)
        L8e:
            oi.a r6 = (p308oi.a) r6
            r0.Y(r8)
            Ba.D r1 = new Ba.D
            r1.<init>(r13, r3, r4)
            r8 = 1518445530(0x5a81a3da, float:1.8245214E16)
            H0.h r18 = H0.i.c(r8, r10, r1, r0)
            r16 = 0
            r20 = 817889280(0x30c00000, float:1.3969839E-9)
            r8 = 0
            r17 = r9
            r9 = 0
            r11 = 0
            r12 = 0
            r21 = 1340(0x53c, float:1.878E-42)
            r19 = r7
            r7 = r6
            r6 = r19
            r19 = r0
            p446w0.r.a(r6, r7, r8, r9, r11, r12, r13, r14, r16, r17, r18, r19, r20, r21)
        Lb6:
            z0.S0 r6 = r19.a0()
            if (r6 == 0) goto Lc5
            Ba.m r0 = new Ba.m
            r1 = r22
            r0.<init>(r1, r2, r3, r4, r5)
            r6.f85921d = r0
        Lc5:
            return
    }

    public final void c(O0.i r17, S.R0 r18, p025b1.d r19, p308oi.a r20, p506z0.InterfaceC6988n r21, int r22) {
            r16 = this;
            r4 = r19
            r5 = r20
            r0 = 1801024868(0x6b597564, float:2.6289126E26)
            r1 = r21
            z0.q r13 = r1.i(r0)
            r2 = r17
            boolean r0 = r13.O(r2)
            if (r0 == 0) goto L17
            r0 = 4
            goto L18
        L17:
            r0 = 2
        L18:
            r0 = r22 | r0
            r3 = r18
            boolean r1 = r13.O(r3)
            if (r1 == 0) goto L25
            r1 = 32
            goto L27
        L25:
            r1 = 16
        L27:
            r0 = r0 | r1
            boolean r1 = r13.O(r4)
            if (r1 == 0) goto L31
            r1 = 256(0x100, float:3.59E-43)
            goto L33
        L31:
            r1 = 128(0x80, float:1.8E-43)
        L33:
            r0 = r0 | r1
            boolean r1 = r13.C(r5)
            r6 = 2048(0x800, float:2.87E-42)
            if (r1 == 0) goto L3e
            r1 = r6
            goto L40
        L3e:
            r1 = 1024(0x400, float:1.435E-42)
        L40:
            r0 = r0 | r1
            r1 = r0 & 9363(0x2493, float:1.312E-41)
            r7 = 9362(0x2492, float:1.3119E-41)
            if (r1 != r7) goto L52
            boolean r1 = r13.j()
            if (r1 != 0) goto L4e
            goto L52
        L4e:
            r13.I()
            goto La6
        L52:
            z0.E1 r1 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29976f
            java.lang.Object r1 = r13.y(r1)
            android.view.View r1 = (android.view.View) r1
            r7 = 2132019064(0x7f140778, float:1.9676452E38)
            java.lang.String r9 = O1.q.s(r13, r7)
            if (r4 != 0) goto L69
            b1.d r7 = p350r0.a.a()
            r10 = r7
            goto L6a
        L69:
            r10 = r4
        L6a:
            r7 = -1463505200(0xffffffffa8c4aed0, float:-2.1836184E-14)
            r13.P(r7)
            r7 = r0 & 7168(0x1c00, float:1.0045E-41)
            r8 = 0
            if (r7 != r6) goto L77
            r6 = 1
            goto L78
        L77:
            r6 = r8
        L78:
            boolean r7 = r13.C(r1)
            r6 = r6 | r7
            java.lang.Object r7 = r13.A()
            if (r6 != 0) goto L87
            z0.n$a$a r6 = p506z0.InterfaceC6988n.a.f86081a
            if (r7 != r6) goto L90
        L87:
            Ba.u r7 = new Ba.u
            r6 = 0
            r7.<init>(r5, r6, r1)
            r13.t(r7)
        L90:
            r12 = r7
            oi.a r12 = (p308oi.a) r12
            r13.Y(r8)
            r0 = r0 & 126(0x7e, float:1.77E-43)
            r1 = 1572864(0x180000, float:2.204052E-39)
            r14 = r0 | r1
            r15 = 16
            r11 = 0
            r6 = r16
            r7 = r2
            r8 = r3
            r6.f(r7, r8, r9, r10, r11, r12, r13, r14, r15)
        La6:
            z0.S0 r7 = r13.a0()
            if (r7 == 0) goto Lbb
            Ba.v r0 = new Ba.v
            r1 = r16
            r2 = r17
            r3 = r18
            r6 = r22
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7.f85921d = r0
        Lbb:
            return
    }

    public final void d(java.lang.String r10, int r11, p506z0.InterfaceC6988n r12, int r13, int r14) {
            r9 = this;
            java.lang.String r0 = "title"
            kotlin.jvm.internal.l.g(r10, r0)
            r0 = 435279981(0x19f1d86d, float:2.500623E-23)
            z0.q r6 = r12.i(r0)
            boolean r0 = r6.O(r10)
            r1 = 2
            if (r0 == 0) goto L15
            r0 = 4
            goto L16
        L15:
            r0 = r1
        L16:
            r0 = r0 | r13
            r3 = r14 & 2
            if (r3 == 0) goto L1e
            r0 = r0 | 48
            goto L2a
        L1e:
            boolean r5 = r6.e(r11)
            if (r5 == 0) goto L27
            r5 = 32
            goto L29
        L27:
            r5 = 16
        L29:
            r0 = r0 | r5
        L2a:
            r0 = r0 & 19
            r5 = 18
            if (r0 != r5) goto L3c
            boolean r0 = r6.j()
            if (r0 != 0) goto L37
            goto L3c
        L37:
            r6.I()
            r3 = r11
            goto L95
        L3c:
            if (r3 == 0) goto L40
            r0 = 0
            goto L41
        L40:
            r0 = r11
        L41:
            z0.E1 r3 = Rb.n.f17010e
            java.lang.Object r3 = r6.y(r3)
            bc.g r3 = (p036bc.g) r3
            g8.a r3 = r3.f35710n
            z1.X r3 = r3.d(r6)
            z0.E1 r4 = Rb.n.f17008c
            java.lang.Object r5 = r6.y(r4)
            bc.l r5 = (p036bc.l) r5
            float r5 = r5.f35834t
            java.lang.Object r4 = r6.y(r4)
            bc.l r4 = (p036bc.l) r4
            float r4 = r4.f35835u
            float r7 = (float) r1
            float r4 = r4 * r7
            float r4 = r4 + r5
            r5 = 1
            if (r0 >= r5) goto L69
            r7 = r5
            goto L6a
        L69:
            r7 = r0
        L6a:
            float r7 = (float) r7
            float r4 = r4 * r7
            O0.i$a r7 = O0.i.a.f14365a
            r8 = 1065353216(0x3f800000, float:1.0)
            O0.i r7 = S.C2062f1.e(r7, r8)
            float r8 = p446w0.k6.f79333a
            O0.i r7 = S.C2062f1.i(r7, r8)
            r8 = 0
            O0.i r1 = S.O0.h(r7, r4, r8, r1)
            O0.e r4 = O0.c.a.f14343e
            Ba.C$b r7 = new Ba.C$b
            r7.<init>(r10, r3)
            r3 = -1411568297(0xffffffffabdd2d57, float:-1.5715579E-12)
            H0.h r5 = H0.i.c(r3, r5, r7, r6)
            r7 = 3120(0xc30, float:4.372E-42)
            r8 = 4
            r3 = r1
            S.C2093u.a(r3, r4, r5, r6, r7, r8)
            r3 = r0
        L95:
            z0.S0 r6 = r6.a0()
            if (r6 == 0) goto La6
            Ba.l r0 = new Ba.l
            r1 = r9
            r2 = r10
            r4 = r13
            r5 = r14
            r0.<init>(r1, r2, r3, r4, r5)
            r6.f85921d = r0
        La6:
            return
    }

    public final void e(O0.i r32, S.R0 r33, p308oi.a r34, V0.C2558y r35, H0.h r36, p506z0.InterfaceC6988n r37, int r38, int r39) {
            r31 = this;
            r2 = r32
            r3 = r33
            r9 = r34
            r0 = r36
            r1 = r38
            java.lang.String r4 = "onClick"
            kotlin.jvm.internal.l.g(r9, r4)
            r4 = -410967110(0xffffffffe78123ba, float:-1.2196886E24)
            r5 = r37
            z0.q r13 = r5.i(r4)
            r4 = r1 & 6
            if (r4 != 0) goto L27
            boolean r4 = r13.O(r2)
            if (r4 == 0) goto L24
            r4 = 4
            goto L25
        L24:
            r4 = 2
        L25:
            r4 = r4 | r1
            goto L28
        L27:
            r4 = r1
        L28:
            r5 = r1 & 48
            if (r5 != 0) goto L38
            boolean r5 = r13.O(r3)
            if (r5 == 0) goto L35
            r5 = 32
            goto L37
        L35:
            r5 = 16
        L37:
            r4 = r4 | r5
        L38:
            r5 = r1 & 384(0x180, float:5.38E-43)
            if (r5 != 0) goto L48
            boolean r5 = r13.C(r9)
            if (r5 == 0) goto L45
            r5 = 256(0x100, float:3.59E-43)
            goto L47
        L45:
            r5 = 128(0x80, float:1.8E-43)
        L47:
            r4 = r4 | r5
        L48:
            r5 = r39 & 8
            if (r5 == 0) goto L51
            r4 = r4 | 3072(0xc00, float:4.305E-42)
        L4e:
            r6 = r35
            goto L63
        L51:
            r6 = r1 & 3072(0xc00, float:4.305E-42)
            if (r6 != 0) goto L4e
            r6 = r35
            boolean r7 = r13.O(r6)
            if (r7 == 0) goto L60
            r7 = 2048(0x800, float:2.87E-42)
            goto L62
        L60:
            r7 = 1024(0x400, float:1.435E-42)
        L62:
            r4 = r4 | r7
        L63:
            r7 = r1 & 24576(0x6000, float:3.4438E-41)
            if (r7 != 0) goto L73
            boolean r7 = r13.C(r0)
            if (r7 == 0) goto L70
            r7 = 16384(0x4000, float:2.2959E-41)
            goto L72
        L70:
            r7 = 8192(0x2000, float:1.148E-41)
        L72:
            r4 = r4 | r7
        L73:
            r4 = r4 & 9363(0x2493, float:1.312E-41)
            r7 = 9362(0x2492, float:1.3119E-41)
            if (r4 != r7) goto L86
            boolean r4 = r13.j()
            if (r4 != 0) goto L80
            goto L86
        L80:
            r13.I()
            r5 = r6
            goto L2dd
        L86:
            if (r5 == 0) goto L8a
            r4 = 0
            goto L8b
        L8a:
            r4 = r6
        L8b:
            O0.i$a r5 = O0.i.a.f14365a
            O0.e r6 = O0.c.a.f14339a
            r7 = 0
            m1.a0 r6 = S.C2076l.d(r6, r7)
            long r10 = r13.f86140T
            int r8 = java.lang.Long.hashCode(r10)
            z0.J0 r10 = r13.T()
            O0.i r11 = O0.h.c(r5, r13)
            o1.g$a r12 = p291o1.InterfaceC5563g.f66765I
            r12.getClass()
            o1.E$a r12 = p291o1.InterfaceC5563g.a.f66767b
            r13.G()
            boolean r14 = r13.f86139S
            if (r14 == 0) goto Lb4
            r13.H(r12)
            goto Lb7
        Lb4:
            r13.r()
        Lb7:
            o1.g$a$c r14 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r6, r14, r13)
            o1.g$a$e r6 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r10, r6, r13)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            o1.g$a$b r10 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r13, r8, r10)
            o1.g$a$a r8 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r13, r8)
            o1.g$a$d r15 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r11, r15, r13)
            S.q r11 = S.C2086q.f18836a
            z0.J r7 = p110f.g.f57458a
            java.lang.Object r7 = r13.y(r7)
            android.app.Activity r7 = (android.app.Activity) r7
            z0.E1 r1 = Rb.n.f17006a
            java.lang.Object r1 = r13.y(r1)
            eightbitlab.com.blurview.BlurTarget r1 = (eightbitlab.com.blurview.BlurTarget) r1
            r37 = r4
            z0.E1 r4 = Rb.n.f17007b
            java.lang.Object r4 = r13.y(r4)
            mh.w r4 = (p268mh.C5525w) r4
            r16 = r12
            z0.n$a$a r12 = p506z0.InterfaceC6988n.a.f86081a
            if (r7 == 0) goto L152
            if (r1 == 0) goto L152
            r4 = 1799380014(0x6b405c2e, float:2.3254906E26)
            r13.P(r4)
            O0.i r4 = r11.b()
            O0.i r4 = S.O0.e(r4, r3)
            a0.g r11 = p003a0.h.f28635a
            O0.i r11 = Kf.f.f(r4, r11)
            r4 = -496137714(0xffffffffe26d8a0e, float:-1.09545656E21)
            r13.P(r4)
            boolean r4 = r13.C(r7)
            boolean r17 = r13.C(r1)
            r4 = r4 | r17
            r17 = r4
            java.lang.Object r4 = r13.A()
            if (r17 != 0) goto L12a
            if (r4 != r12) goto L127
            goto L12a
        L127:
            r17 = r6
            goto L135
        L12a:
            Ba.g r4 = new Ba.g
            r17 = r6
            r6 = 0
            r4.<init>(r7, r6, r1)
            r13.t(r4)
        L135:
            oi.l r4 = (p308oi.l) r4
            r1 = 0
            r13.Y(r1)
            r6 = r15
            r15 = 4
            r7 = r12
            r12 = 0
            r18 = r14
            r14 = 0
            r30 = r10
            r10 = r4
            r4 = r7
            r7 = r6
            r6 = r30
            R1.e.b(r10, r11, r12, r13, r14, r15)
            r13.Y(r1)
            r1 = r4
            goto L1ff
        L152:
            r17 = r6
            r6 = r10
            r1 = r12
            r18 = r14
            r7 = r15
            if (r4 == 0) goto L1f5
            r10 = 1800367116(0x6b4f6c0c, float:2.5075788E26)
            r13.P(r10)
            androidx.lifecycle.g0 r10 = p393t3.a.a(r13)
            if (r10 == 0) goto L1ed
            boolean r12 = r10 instanceof androidx.lifecycle.InterfaceC2919q
            if (r12 == 0) goto L173
            r12 = r10
            androidx.lifecycle.q r12 = (androidx.lifecycle.InterfaceC2919q) r12
            s3.a r12 = r12.getDefaultViewModelCreationExtras()
            goto L175
        L173:
            s3.a$a r12 = p374s3.a.C0822a.f75177b
        L175:
            kotlin.jvm.internal.H r14 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.viewmodel.FloatingElementsViewModel> r15 = com.apple.android.music.viewmodel.FloatingElementsViewModel.class
            vi.d r14 = r14.b(r15)
            androidx.lifecycle.b0 r10 = p393t3.b.a(r14, r10, r12, r13)
            com.apple.android.music.viewmodel.FloatingElementsViewModel r10 = (com.apple.android.music.viewmodel.FloatingElementsViewModel) r10
            androidx.lifecycle.H r10 = r10.getFloatingElementColorScheme()
            z0.t0 r10 = com.apple.android.music.library3.librarypin.j.g(r10, r13)
            java.lang.Object r10 = r10.getValue()
            Ba.l0 r10 = (Ba.l0) r10
            if (r10 != 0) goto L195
            Ba.l0 r10 = Ba.l0.f1160c
        L195:
            r12 = -496104757(0xffffffffe26e0acb, float:-1.0977757E21)
            r13.P(r12)
            Ba.l0 r12 = Ba.l0.f1160c
            boolean r12 = kotlin.jvm.internal.l.c(r10, r12)
            if (r12 == 0) goto L1a9
            boolean r10 = B3.h.m(r13)
        L1a7:
            r12 = 0
            goto L1ac
        L1a9:
            boolean r10 = r10.f1161a
            goto L1a7
        L1ac:
            r13.Y(r12)
            O0.i r11 = r11.b()
            O0.i r11 = S.O0.e(r11, r3)
            a0.g r12 = p003a0.h.f28635a
            O0.i r11 = Kf.f.f(r11, r12)
            mh.x r19 = new mh.x
            if (r10 == 0) goto L1c6
            long r14 = V0.C2558y.f23304b
        L1c3:
            r20 = r14
            goto L1c9
        L1c6:
            long r14 = V0.C2558y.f23307e
            goto L1c3
        L1c9:
            r23 = 1098907648(0x41800000, float:16.0)
            r24 = 0
            r22 = 0
            r25 = 24
            r19.<init>(r20, r22, r23, r24, r25)
            r10 = r19
            java.lang.String r12 = "<this>"
            kotlin.jvm.internal.l.g(r11, r12)
            K.p r12 = new K.p
            r14 = 4
            r12.<init>(r14)
            O0.i r4 = p268mh.C5511h.a(r11, r4, r10, r12)
            r12 = 0
            S.C2076l.a(r4, r13, r12)
            r13.Y(r12)
            goto L1ff
        L1ed:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "No ViewModelStoreOwner was provided via LocalViewModelStoreOwner"
            r0.<init>(r1)
            throw r0
        L1f5:
            r12 = 0
            r4 = 1801565483(0x6b61b52b, float:2.7286385E26)
            r13.P(r4)
            r13.Y(r12)
        L1ff:
            O0.i r4 = S.O0.e(r5, r3)
            O0.i r4 = r4.d1(r2)
            r5 = 2131165592(0x7f070198, float:1.7945405E38)
            float r5 = E1.M.f(r13, r5)
            a0.g r10 = p003a0.h.f28635a
            O0.i r4 = com.apple.android.music.utils.ExtensionsKt.d(r4, r5, r10)
            z0.E1 r11 = Rb.n.f17009d
            java.lang.Object r5 = r13.y(r11)
            bc.a r5 = (p036bc.a) r5
            long r14 = r5.f35632S
            O0.i r4 = K.C1565w.b(r4, r14, r10)
            r5 = 2131165282(0x7f070062, float:1.7944777E38)
            float r5 = E1.M.f(r13, r5)
            java.lang.Object r12 = r13.y(r11)
            bc.a r12 = (p036bc.a) r12
            long r14 = r12.f35633T
            O0.i r4 = K.E.a(r5, r14, r4, r10)
            r5 = -496047394(0xffffffffe26eeade, float:-1.10181226E21)
            r13.P(r5)
            java.lang.Object r5 = r13.A()
            if (r5 != r1) goto L245
            Q.l r5 = J3.C1344j.c(r13)
        L245:
            Q.k r5 = (Q.k) r5
            r12 = 0
            r13.Y(r12)
            r1 = 0
            r14 = 0
            r10 = 6
            w0.D3 r1 = p446w0.C3.a(r1, r10, r14, r12)
            r10 = r7
            r7 = 0
            r14 = r8
            r8 = 0
            r15 = r10
            r10 = 28
            r27 = r6
            r28 = r14
            r29 = r15
            r14 = r16
            r26 = r17
            r15 = r18
            r6 = r1
            r1 = r37
            O0.i r4 = K.U.b(r4, r5, r6, r7, r8, r9, r10)
            O0.e r5 = O0.c.a.f14343e
            m1.a0 r5 = S.C2076l.d(r5, r12)
            long r6 = r13.f86140T
            int r6 = java.lang.Long.hashCode(r6)
            z0.J0 r7 = r13.T()
            O0.i r4 = O0.h.c(r4, r13)
            r13.G()
            boolean r8 = r13.f86139S
            if (r8 == 0) goto L28c
            r13.H(r14)
            goto L28f
        L28c:
            r13.r()
        L28f:
            p506z0.H1.c(r5, r15, r13)
            r5 = r26
            p506z0.H1.c(r7, r5, r13)
            r5 = r27
            r14 = r28
            J3.C1366x.f(r6, r13, r5, r13, r14)
            r7 = r29
            p506z0.H1.c(r4, r7, r13)
            z0.T r4 = p446w0.C6519w0.f79895a
            r5 = -883288385(0xffffffffcb5a16bf, float:-1.4292671E7)
            r13.P(r5)
            if (r1 != 0) goto L2b6
            java.lang.Object r5 = r13.y(r11)
            bc.a r5 = (p036bc.a) r5
            long r5 = r5.f35667z
            goto L2b8
        L2b6:
            long r5 = r1.f23313a
        L2b8:
            r13.Y(r12)
            V0.y r7 = new V0.y
            r7.<init>(r5)
            z0.P0 r4 = r4.b(r7)
            Ba.E r5 = new Ba.E
            r5.<init>(r0)
            r6 = 1588548870(0x5eaf5506, float:6.3170055E18)
            r7 = 1
            H0.h r5 = H0.i.c(r6, r7, r5, r13)
            r6 = 56
            p506z0.F.a(r4, r5, r13, r6)
            r13.Y(r7)
            r13.Y(r7)
            r5 = r1
        L2dd:
            z0.S0 r9 = r13.a0()
            if (r9 == 0) goto L2f4
            Ba.h r0 = new Ba.h
            r1 = r31
            r4 = r34
            r6 = r36
            r7 = r38
            r8 = r39
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r9.f85921d = r0
        L2f4:
            return
    }

    public final void f(O0.i r16, S.R0 r17, java.lang.String r18, p025b1.d r19, V0.C2558y r20, p308oi.a<kotlin.Unit> r21, p506z0.InterfaceC6988n r22, int r23, int r24) {
            r15 = this;
            r4 = r18
            r5 = r19
            r7 = r21
            r0 = r23
            java.lang.String r1 = "contentDescription"
            kotlin.jvm.internal.l.g(r4, r1)
            java.lang.String r1 = "imageVector"
            kotlin.jvm.internal.l.g(r5, r1)
            java.lang.String r1 = "onClick"
            kotlin.jvm.internal.l.g(r7, r1)
            r1 = 1019857736(0x3cc9cb48, float:0.024633065)
            r2 = r22
            z0.q r12 = r2.i(r1)
            r1 = r0 & 6
            r2 = r16
            if (r1 != 0) goto L31
            boolean r1 = r12.O(r2)
            if (r1 == 0) goto L2e
            r1 = 4
            goto L2f
        L2e:
            r1 = 2
        L2f:
            r1 = r1 | r0
            goto L32
        L31:
            r1 = r0
        L32:
            r3 = r24 & 2
            if (r3 == 0) goto L3b
            r1 = r1 | 48
        L38:
            r6 = r17
            goto L4d
        L3b:
            r6 = r0 & 48
            if (r6 != 0) goto L38
            r6 = r17
            boolean r8 = r12.O(r6)
            if (r8 == 0) goto L4a
            r8 = 32
            goto L4c
        L4a:
            r8 = 16
        L4c:
            r1 = r1 | r8
        L4d:
            r8 = r0 & 384(0x180, float:5.38E-43)
            if (r8 != 0) goto L5d
            boolean r8 = r12.O(r4)
            if (r8 == 0) goto L5a
            r8 = 256(0x100, float:3.59E-43)
            goto L5c
        L5a:
            r8 = 128(0x80, float:1.8E-43)
        L5c:
            r1 = r1 | r8
        L5d:
            r8 = r0 & 3072(0xc00, float:4.305E-42)
            if (r8 != 0) goto L6d
            boolean r8 = r12.O(r5)
            if (r8 == 0) goto L6a
            r8 = 2048(0x800, float:2.87E-42)
            goto L6c
        L6a:
            r8 = 1024(0x400, float:1.435E-42)
        L6c:
            r1 = r1 | r8
        L6d:
            r8 = r24 & 16
            if (r8 == 0) goto L76
            r1 = r1 | 24576(0x6000, float:3.4438E-41)
        L73:
            r9 = r20
            goto L88
        L76:
            r9 = r0 & 24576(0x6000, float:3.4438E-41)
            if (r9 != 0) goto L73
            r9 = r20
            boolean r10 = r12.O(r9)
            if (r10 == 0) goto L85
            r10 = 16384(0x4000, float:2.2959E-41)
            goto L87
        L85:
            r10 = 8192(0x2000, float:1.148E-41)
        L87:
            r1 = r1 | r10
        L88:
            r10 = 196608(0x30000, float:2.75506E-40)
            r10 = r10 & r0
            if (r10 != 0) goto L99
            boolean r10 = r12.C(r7)
            if (r10 == 0) goto L96
            r10 = 131072(0x20000, float:1.83671E-40)
            goto L98
        L96:
            r10 = 65536(0x10000, float:9.1835E-41)
        L98:
            r1 = r1 | r10
        L99:
            r10 = 1572864(0x180000, float:2.204052E-39)
            r10 = r10 & r0
            if (r10 != 0) goto Laa
            boolean r10 = r12.O(r15)
            if (r10 == 0) goto La7
            r10 = 1048576(0x100000, float:1.469368E-39)
            goto La9
        La7:
            r10 = 524288(0x80000, float:7.34684E-40)
        La9:
            r1 = r1 | r10
        Laa:
            r10 = 599187(0x92493, float:8.3964E-40)
            r10 = r10 & r1
            r11 = 599186(0x92492, float:8.39638E-40)
            if (r10 != r11) goto Lc0
            boolean r10 = r12.j()
            if (r10 != 0) goto Lba
            goto Lc0
        Lba:
            r12.I()
            r3 = r6
            r6 = r9
            goto Lfd
        Lc0:
            if (r3 == 0) goto Lca
            S.R0$b r3 = S.R0.f18659a
            r3.getClass()
            S.R0$a r3 = S.R0.b.f18665b
            r6 = r3
        Lca:
            if (r8 == 0) goto Lcf
            r3 = 0
            r10 = r3
            goto Ld0
        Lcf:
            r10 = r9
        Ld0:
            Ba.C$c r3 = new Ba.C$c
            r3.<init>(r5, r4)
            r8 = -797628496(0xffffffffd07527b0, float:-1.6452076E10)
            r9 = 1
            H0.h r11 = H0.i.c(r8, r9, r3, r12)
            r3 = r1 & 14
            r3 = r3 | 24576(0x6000, float:3.4438E-41)
            r8 = r1 & 112(0x70, float:1.57E-43)
            r3 = r3 | r8
            int r8 = r1 >> 9
            r8 = r8 & 896(0x380, float:1.256E-42)
            r3 = r3 | r8
            int r1 = r1 >> 3
            r8 = r1 & 7168(0x1c00, float:1.0045E-41)
            r3 = r3 | r8
            r8 = 458752(0x70000, float:6.42848E-40)
            r1 = r1 & r8
            r13 = r3 | r1
            r14 = 0
            r8 = r6
            r9 = r7
            r6 = r15
            r7 = r2
            r6.e(r7, r8, r9, r10, r11, r12, r13, r14)
            r3 = r8
            r6 = r10
        Lfd:
            z0.S0 r10 = r12.a0()
            if (r10 == 0) goto L113
            Ba.e r0 = new Ba.e
            r1 = r15
            r2 = r16
            r7 = r21
            r8 = r23
            r9 = r24
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r10.f85921d = r0
        L113:
            return
    }

    public final void g(O0.i r17, S.R0 r18, p308oi.a r19, p506z0.InterfaceC6988n r20, int r21) {
            r16 = this;
            r5 = r21
            r0 = 463587639(0x1ba1c937, float:2.6765248E-22)
            r1 = r20
            z0.q r13 = r1.i(r0)
            r0 = r5 & 6
            r2 = r17
            if (r0 != 0) goto L1c
            boolean r0 = r13.O(r2)
            if (r0 == 0) goto L19
            r0 = 4
            goto L1a
        L19:
            r0 = 2
        L1a:
            r0 = r0 | r5
            goto L1d
        L1c:
            r0 = r5
        L1d:
            r1 = r5 & 48
            r3 = r18
            if (r1 != 0) goto L2f
            boolean r1 = r13.O(r3)
            if (r1 == 0) goto L2c
            r1 = 32
            goto L2e
        L2c:
            r1 = 16
        L2e:
            r0 = r0 | r1
        L2f:
            r1 = r5 & 384(0x180, float:5.38E-43)
            r12 = r19
            if (r1 != 0) goto L41
            boolean r1 = r13.C(r12)
            if (r1 == 0) goto L3e
            r1 = 256(0x100, float:3.59E-43)
            goto L40
        L3e:
            r1 = 128(0x80, float:1.8E-43)
        L40:
            r0 = r0 | r1
        L41:
            r1 = r5 & 3072(0xc00, float:4.305E-42)
            if (r1 != 0) goto L54
            r1 = r16
            boolean r4 = r13.O(r1)
            if (r4 == 0) goto L50
            r4 = 2048(0x800, float:2.87E-42)
            goto L52
        L50:
            r4 = 1024(0x400, float:1.435E-42)
        L52:
            r0 = r0 | r4
            goto L56
        L54:
            r1 = r16
        L56:
            r4 = r0 & 1171(0x493, float:1.641E-42)
            r6 = 1170(0x492, float:1.64E-42)
            if (r4 != r6) goto L67
            boolean r4 = r13.j()
            if (r4 != 0) goto L63
            goto L67
        L63:
            r13.I()
            goto L8d
        L67:
            r4 = 2132018938(0x7f1406fa, float:1.9676197E38)
            java.lang.String r9 = O1.q.s(r13, r4)
            r4 = 2131232235(0x7f0805eb, float:1.8080574E38)
            r6 = 54
            b1.d r10 = p411u1.f.b(r4, r13, r6)
            r4 = r0 & 126(0x7e, float:1.77E-43)
            int r0 = r0 << 9
            r6 = 458752(0x70000, float:6.42848E-40)
            r6 = r6 & r0
            r4 = r4 | r6
            r6 = 3670016(0x380000, float:5.142788E-39)
            r0 = r0 & r6
            r14 = r4 | r0
            r15 = 16
            r11 = 0
            r6 = r1
            r7 = r2
            r8 = r3
            r6.f(r7, r8, r9, r10, r11, r12, r13, r14, r15)
        L8d:
            z0.S0 r7 = r13.a0()
            if (r7 == 0) goto La3
            Ba.c r0 = new Ba.c
            r6 = 0
            r1 = r16
            r2 = r17
            r3 = r18
            r4 = r19
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7.f85921d = r0
        La3:
            return
    }

    public final void h(p506z0.InterfaceC7000t0 r12, Ba.l0 r13, java.util.ArrayList r14, p506z0.InterfaceC6988n r15, int r16) {
            r11 = this;
            r0 = 1210128089(0x482116d9, float:164955.39)
            z0.q r9 = r15.i(r0)
            boolean r0 = r9.O(r13)
            if (r0 == 0) goto L10
            r0 = 32
            goto L12
        L10:
            r0 = 16
        L12:
            r0 = r16 | r0
            boolean r1 = r9.C(r14)
            if (r1 == 0) goto L1d
            r1 = 256(0x100, float:3.59E-43)
            goto L1f
        L1d:
            r1 = 128(0x80, float:1.8E-43)
        L1f:
            r0 = r0 | r1
            r1 = r0 & 1171(0x493, float:1.641E-42)
            r2 = 1170(0x492, float:1.64E-42)
            if (r1 != r2) goto L31
            boolean r1 = r9.j()
            if (r1 != 0) goto L2d
            goto L31
        L2d:
            r9.I()
            goto L48
        L31:
            Ba.I r1 = new Ba.I
            r1.<init>(r14, r12)
            r5 = 1747246853(0x6824df05, float:3.1143283E24)
            r6 = 1
            H0.h r8 = H0.i.c(r5, r6, r1, r9)
            r0 = r0 & 112(0x70, float:1.57E-43)
            r10 = r0 | 3462(0xd86, float:4.851E-42)
            r5 = r11
            r6 = r12
            r7 = r13
            r5.b(r6, r7, r8, r9, r10)
        L48:
            z0.S0 r7 = r9.a0()
            if (r7 == 0) goto L5c
            Ba.d r0 = new Ba.d
            r6 = 0
            r1 = r11
            r2 = r12
            r3 = r13
            r4 = r14
            r5 = r16
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7.f85921d = r0
        L5c:
            return
    }

    public final void i(H0.h r8, p506z0.InterfaceC6988n r9, int r10, int r11) {
            r7 = this;
            r0 = -902832976(0xffffffffca2fdcb0, float:-2881324.0)
            z0.q r4 = r9.i(r0)
            r9 = r11 & 1
            if (r9 == 0) goto Le
            r0 = r10 | 6
            goto L1e
        Le:
            r0 = r10 & 6
            if (r0 != 0) goto L1d
            boolean r0 = r4.C(r8)
            if (r0 == 0) goto L1a
            r0 = 4
            goto L1b
        L1a:
            r0 = 2
        L1b:
            r0 = r0 | r10
            goto L1e
        L1d:
            r0 = r10
        L1e:
            r1 = r0 & 19
            r2 = 18
            if (r1 != r2) goto L30
            boolean r1 = r4.j()
            if (r1 != 0) goto L2b
            goto L30
        L2b:
            r4.I()
            r1 = r7
            goto L41
        L30:
            if (r9 == 0) goto L33
            r8 = 0
        L33:
            r3 = r8
            int r8 = r0 << 3
            r8 = r8 & 112(0x70, float:1.57E-43)
            r5 = r8 | 390(0x186, float:5.47E-43)
            r6 = 0
            r2 = 0
            r1 = r7
            r1.l(r2, r3, r4, r5, r6)
            r8 = r3
        L41:
            z0.S0 r7 = r4.a0()
            if (r7 == 0) goto L4e
            Ba.o r9 = new Ba.o
            r9.<init>(r1, r8, r10, r11)
            r7.f85921d = r9
        L4e:
            return
    }

    public final void j(U.L r8, p506z0.InterfaceC6988n r9, int r10) {
            r7 = this;
            java.lang.String r0 = "lazyListState"
            kotlin.jvm.internal.l.g(r8, r0)
            r0 = -2006049820(0xffffffff886e1be4, float:-7.1653305E-34)
            z0.q r4 = r9.i(r0)
            boolean r9 = r4.O(r8)
            r0 = 4
            if (r9 == 0) goto L15
            r9 = r0
            goto L16
        L15:
            r9 = 2
        L16:
            r9 = r9 | r10
            r1 = r9 & 19
            r2 = 18
            if (r1 != r2) goto L29
            boolean r1 = r4.j()
            if (r1 != 0) goto L24
            goto L29
        L24:
            r4.I()
            r1 = r7
            goto L97
        L29:
            androidx.lifecycle.g0 r1 = p393t3.a.a(r4)
            if (r1 == 0) goto La6
            boolean r2 = r1 instanceof androidx.lifecycle.InterfaceC2919q
            if (r2 == 0) goto L3b
            r2 = r1
            androidx.lifecycle.q r2 = (androidx.lifecycle.InterfaceC2919q) r2
            s3.a r2 = r2.getDefaultViewModelCreationExtras()
            goto L3d
        L3b:
            s3.a$a r2 = p374s3.a.C0822a.f75177b
        L3d:
            kotlin.jvm.internal.H r3 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.viewmodel.FloatingElementsViewModel> r5 = com.apple.android.music.viewmodel.FloatingElementsViewModel.class
            vi.d r3 = r3.b(r5)
            androidx.lifecycle.b0 r1 = p393t3.b.a(r3, r1, r2, r4)
            com.apple.android.music.viewmodel.FloatingElementsViewModel r1 = (com.apple.android.music.viewmodel.FloatingElementsViewModel) r1
            r2 = 893378155(0x353fde6b, float:7.1476705E-7)
            r4.P(r2)
            r9 = r9 & 14
            r2 = 0
            if (r9 != r0) goto L58
            r9 = 1
            goto L59
        L58:
            r9 = r2
        L59:
            boolean r0 = r4.C(r1)
            r9 = r9 | r0
            java.lang.Object r0 = r4.A()
            if (r9 != 0) goto L68
            z0.n$a$a r9 = p506z0.InterfaceC6988n.a.f86081a
            if (r0 != r9) goto L71
        L68:
            Ba.C$e r0 = new Ba.C$e
            r9 = 0
            r0.<init>(r8, r1, r9)
            r4.t(r0)
        L71:
            oi.p r0 = (p308oi.p) r0
            r4.Y(r2)
            p506z0.V.g(r8, r0, r4)
            androidx.lifecycle.H r9 = r1.isPageTitleVisible()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r1 = 48
            z0.t0 r9 = com.apple.android.music.library3.librarypin.j.f(r9, r0, r4, r1)
            java.lang.Object r9 = r9.getValue()
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r2 = r9.booleanValue()
            r6 = 2
            r3 = 0
            r5 = 384(0x180, float:5.38E-43)
            r1 = r7
            r1.l(r2, r3, r4, r5, r6)
        L97:
            z0.S0 r7 = r4.a0()
            if (r7 == 0) goto La5
            Ba.b r9 = new Ba.b
            r0 = 0
            r9.<init>(r10, r0, r1, r8)
            r7.f85921d = r9
        La5:
            return
        La6:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "No ViewModelStoreOwner was provided via LocalViewModelStoreOwner"
            r7.<init>(r8)
            throw r7
    }

    public final void k(V.Z r8, H0.h r9, p506z0.InterfaceC6988n r10, int r11) {
            r7 = this;
            r0 = 1350075579(0x507884bb, float:1.6677793E10)
            z0.q r4 = r10.i(r0)
            boolean r10 = r4.O(r8)
            r0 = 4
            if (r10 == 0) goto L10
            r10 = r0
            goto L11
        L10:
            r10 = 2
        L11:
            r10 = r10 | r11
            r1 = r10 & 147(0x93, float:2.06E-43)
            r2 = 146(0x92, float:2.05E-43)
            if (r1 != r2) goto L26
            boolean r1 = r4.j()
            if (r1 != 0) goto L1f
            goto L26
        L1f:
            r4.I()
            r1 = r7
            r3 = r9
            goto L94
        L26:
            androidx.lifecycle.g0 r1 = p393t3.a.a(r4)
            if (r1 == 0) goto La2
            boolean r2 = r1 instanceof androidx.lifecycle.InterfaceC2919q
            if (r2 == 0) goto L38
            r2 = r1
            androidx.lifecycle.q r2 = (androidx.lifecycle.InterfaceC2919q) r2
            s3.a r2 = r2.getDefaultViewModelCreationExtras()
            goto L3a
        L38:
            s3.a$a r2 = p374s3.a.C0822a.f75177b
        L3a:
            kotlin.jvm.internal.H r3 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.viewmodel.FloatingElementsViewModel> r5 = com.apple.android.music.viewmodel.FloatingElementsViewModel.class
            vi.d r3 = r3.b(r5)
            androidx.lifecycle.b0 r1 = p393t3.b.a(r3, r1, r2, r4)
            com.apple.android.music.viewmodel.FloatingElementsViewModel r1 = (com.apple.android.music.viewmodel.FloatingElementsViewModel) r1
            r2 = 893415531(0x3540706b, float:7.1689163E-7)
            r4.P(r2)
            r10 = r10 & 14
            r2 = 0
            if (r10 != r0) goto L55
            r10 = 1
            goto L56
        L55:
            r10 = r2
        L56:
            boolean r0 = r4.C(r1)
            r10 = r10 | r0
            java.lang.Object r0 = r4.A()
            if (r10 != 0) goto L65
            z0.n$a$a r10 = p506z0.InterfaceC6988n.a.f86081a
            if (r0 != r10) goto L6e
        L65:
            Ba.L r0 = new Ba.L
            r10 = 0
            r0.<init>(r8, r1, r10)
            r4.t(r0)
        L6e:
            oi.p r0 = (p308oi.p) r0
            r4.Y(r2)
            p506z0.V.g(r8, r0, r4)
            androidx.lifecycle.H r10 = r1.isPageTitleVisible()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r1 = 48
            z0.t0 r10 = com.apple.android.music.library3.librarypin.j.f(r10, r0, r4, r1)
            java.lang.Object r10 = r10.getValue()
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r2 = r10.booleanValue()
            r5 = 432(0x1b0, float:6.05E-43)
            r6 = 0
            r1 = r7
            r3 = r9
            r1.l(r2, r3, r4, r5, r6)
        L94:
            z0.S0 r7 = r4.a0()
            if (r7 == 0) goto La1
            Ba.f r9 = new Ba.f
            r9.<init>(r1, r8, r3, r11)
            r7.f85921d = r9
        La1:
            return
        La2:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "No ViewModelStoreOwner was provided via LocalViewModelStoreOwner"
            r7.<init>(r8)
            throw r7
    }

    public final void l(boolean r11, p308oi.p<? super p506z0.InterfaceC6988n, ? super java.lang.Integer, kotlin.Unit> r12, p506z0.InterfaceC6988n r13, int r14, int r15) {
            r10 = this;
            r0 = -77222132(0xfffffffffb65af0c, float:-1.19258635E36)
            z0.q r7 = r13.i(r0)
            r13 = r14 & 6
            r0 = 2
            if (r13 != 0) goto L17
            boolean r13 = r7.c(r11)
            if (r13 == 0) goto L14
            r13 = 4
            goto L15
        L14:
            r13 = r0
        L15:
            r13 = r13 | r14
            goto L18
        L17:
            r13 = r14
        L18:
            r1 = r15 & 2
            if (r1 == 0) goto L1f
            r13 = r13 | 48
            goto L2f
        L1f:
            r2 = r14 & 48
            if (r2 != 0) goto L2f
            boolean r2 = r7.C(r12)
            if (r2 == 0) goto L2c
            r2 = 32
            goto L2e
        L2c:
            r2 = 16
        L2e:
            r13 = r13 | r2
        L2f:
            r13 = r13 & 19
            r2 = 18
            if (r13 != r2) goto L41
            boolean r13 = r7.j()
            if (r13 != 0) goto L3c
            goto L41
        L3c:
            r7.I()
        L3f:
            r3 = r12
            goto L6c
        L41:
            r13 = 0
            if (r1 == 0) goto L45
            r12 = r13
        L45:
            r1 = r11 ^ 1
            r2 = 3
            H.N0 r3 = H.C1182p0.e(r13, r2)
            I.j0 r13 = I.C1251m.d()
            H.P0 r4 = H.C1182p0.f(r13, r0)
            Ba.C$f r13 = new Ba.C$f
            r13.<init>(r12)
            r0 = 489095140(0x1d26ffe4, float:2.210221E-21)
            r2 = 1
            H0.h r6 = H0.i.c(r0, r2, r13, r7)
            r2 = 0
            r5 = 0
            r8 = 200064(0x30d80, float:2.8035E-40)
            r9 = 18
            H.S.d(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            goto L3f
        L6c:
            z0.S0 r12 = r7.a0()
            if (r12 == 0) goto L7d
            Ba.t r0 = new Ba.t
            r1 = r10
            r2 = r11
            r4 = r14
            r5 = r15
            r0.<init>(r1, r2, r3, r4, r5)
            r12.f85921d = r0
        L7d:
            return
    }

    public final void m(java.lang.String r11, p507z1.X r12, int r13, p506z0.InterfaceC6988n r14, int r15) {
            r10 = this;
            r0 = -895927606(0xffffffffca993aca, float:-5021029.0)
            z0.q r14 = r14.i(r0)
            boolean r0 = r14.O(r11)
            if (r0 == 0) goto Lf
            r0 = 4
            goto L10
        Lf:
            r0 = 2
        L10:
            r0 = r0 | r15
            boolean r1 = r14.O(r12)
            if (r1 == 0) goto L1a
            r1 = 32
            goto L1c
        L1a:
            r1 = 16
        L1c:
            r0 = r0 | r1
            boolean r1 = r14.e(r13)
            if (r1 == 0) goto L26
            r1 = 256(0x100, float:3.59E-43)
            goto L28
        L26:
            r1 = 128(0x80, float:1.8E-43)
        L28:
            r0 = r0 | r1
            r1 = r0 & 1171(0x493, float:1.641E-42)
            r2 = 1170(0x492, float:1.64E-42)
            if (r1 != r2) goto L3b
            boolean r1 = r14.j()
            if (r1 != 0) goto L36
            goto L3b
        L36:
            r14.I()
            goto L138
        L3b:
            K.p1 r1 = K.i1.b(r14)
            z0.E1 r2 = p312p1.C5675o0.f67966h
            java.lang.Object r2 = r14.y(r2)
            O1.c r2 = (O1.c) r2
            float r3 = Ba.C.f991d
            int r4 = r2.x0(r3)
            int r4 = r4 + r13
            float r5 = Ba.C.f990c
            float r2 = r2.A1(r5)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r4)
            java.lang.Float r6 = java.lang.Float.valueOf(r2)
            r7 = 390129072(0x1740e5b0, float:6.232845E-25)
            r14.P(r7)
            boolean r7 = r14.O(r1)
            boolean r8 = r14.e(r4)
            r7 = r7 | r8
            boolean r8 = r14.d(r2)
            r7 = r7 | r8
            java.lang.Object r8 = r14.A()
            z0.n$a$a r9 = p506z0.InterfaceC6988n.a.f86081a
            if (r7 != 0) goto L7a
            if (r8 != r9) goto L83
        L7a:
            Ba.C$g r8 = new Ba.C$g
            r7 = 0
            r8.<init>(r1, r4, r2, r7)
            r14.t(r8)
        L83:
            oi.p r8 = (p308oi.p) r8
            r2 = 0
            r14.Y(r2)
            p506z0.V.f(r5, r6, r8, r14)
            O0.i$a r5 = O0.i.a.f14365a
            r6 = 390155275(0x17414c0b, float:6.2457643E-25)
            r14.P(r6)
            java.lang.Object r6 = r14.A()
            if (r6 != r9) goto La3
            Ba.q r6 = new Ba.q
            r7 = 0
            r6.<init>(r7)
            r14.t(r6)
        La3:
            oi.l r6 = (p308oi.l) r6
            r14.Y(r2)
            O0.i r5 = V0.L.a(r5, r6)
            r6 = 390158966(0x17415a76, float:6.247584E-25)
            r14.P(r6)
            boolean r6 = r14.O(r1)
            boolean r7 = r14.e(r4)
            r6 = r6 | r7
            java.lang.Object r7 = r14.A()
            if (r6 != 0) goto Lc3
            if (r7 != r9) goto Lcc
        Lc3:
            Ba.r r7 = new Ba.r
            r6 = 0
            r7.<init>(r4, r6, r1)
            r14.t(r7)
        Lcc:
            oi.l r7 = (p308oi.l) r7
            r14.Y(r2)
            O0.i r4 = S0.l.c(r5, r7)
            r5 = 12
            O0.i r1 = K.i1.a(r4, r1, r5)
            S.e$j r3 = S.C2057e.g(r3)
            O0.e$b r4 = O0.c.a.f14348j
            S.a1 r2 = S.Y0.a(r3, r4, r14, r2)
            long r3 = r14.f86140T
            int r3 = java.lang.Long.hashCode(r3)
            z0.J0 r4 = r14.T()
            O0.i r1 = O0.h.c(r1, r14)
            o1.g$a r5 = p291o1.InterfaceC5563g.f66765I
            r5.getClass()
            o1.E$a r5 = p291o1.InterfaceC5563g.a.f66767b
            r14.G()
            boolean r6 = r14.f86139S
            if (r6 == 0) goto L105
            r14.H(r5)
            goto L108
        L105:
            r14.r()
        L108:
            o1.g$a$c r5 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r2, r5, r14)
            o1.g$a$e r2 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r4, r2, r14)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r3)
            o1.g$a$b r3 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r14, r2, r3)
            o1.g$a$a r2 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r14, r2)
            o1.g$a$d r2 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r1, r2, r14)
            r1 = r0 & 14
            r1 = r1 | 384(0x180, float:5.38E-43)
            r0 = r0 & 112(0x70, float:1.57E-43)
            r0 = r0 | r1
            Ba.C r1 = Ba.C.f988a
            r1.n(r11, r12, r14, r0)
            r1.n(r11, r12, r14, r0)
            r0 = 1
            r14.Y(r0)
        L138:
            z0.S0 r14 = r14.a0()
            if (r14 == 0) goto L14a
            Ba.s r0 = new Ba.s
            r1 = r10
            r2 = r11
            r3 = r12
            r4 = r13
            r5 = r15
            r0.<init>(r1, r2, r3, r4, r5)
            r14.f85921d = r0
        L14a:
            return
    }

    public final void n(java.lang.String r27, p507z1.X r28, p506z0.InterfaceC6988n r29, int r30) {
            r26 = this;
            r0 = -936089535(0xffffffffc8346841, float:-184737.02)
            r1 = r29
            z0.q r0 = r1.i(r0)
            r1 = r27
            boolean r2 = r0.O(r1)
            if (r2 == 0) goto L13
            r2 = 4
            goto L14
        L13:
            r2 = 2
        L14:
            r2 = r30 | r2
            r4 = r28
            boolean r3 = r0.O(r4)
            if (r3 == 0) goto L21
            r3 = 32
            goto L23
        L21:
            r3 = 16
        L23:
            r2 = r2 | r3
            r3 = r2 & 19
            r5 = 18
            if (r3 != r5) goto L37
            boolean r3 = r0.j()
            if (r3 != 0) goto L31
            goto L37
        L31:
            r0.I()
            r22 = r0
            goto L6c
        L37:
            z0.E1 r3 = Rb.n.f17009d
            java.lang.Object r3 = r0.y(r3)
            bc.a r3 = (p036bc.a) r3
            long r6 = r3.f35667z
            r23 = r2 & 14
            r3 = 29360128(0x1c00000, float:7.052966E-38)
            int r2 = r2 << r5
            r2 = r2 & r3
            r2 = r2 | 28032(0x6d80, float:3.9281E-41)
            r19 = 0
            r20 = 0
            r24 = r2
            r2 = 0
            r3 = r6
            r5 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r16 = 1
            r17 = 0
            r18 = 1
            r25 = 102394(0x18ffa, float:1.43485E-40)
            r21 = r28
            r22 = r0
            p446w0.S5.b(r1, r2, r3, r5, r7, r8, r9, r10, r12, r13, r14, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
        L6c:
            z0.S0 r0 = r22.a0()
            if (r0 == 0) goto L82
            Ba.p r1 = new Ba.p
            r6 = 0
            r2 = r26
            r3 = r27
            r4 = r28
            r5 = r30
            r1.<init>(r2, r3, r4, r5, r6)
            r0.f85921d = r1
        L82:
            return
    }

    public final void o(O0.i r17, S.R0 r18, java.util.List<Ba.C.d> r19, p506z0.InterfaceC6988n r20, int r21, int r22) {
            r16 = this;
            r0 = 1225773186(0x490fd082, float:589064.1)
            r1 = r20
            z0.q r5 = r1.i(r0)
            r0 = r21 | 6
            r1 = r22 & 2
            if (r1 == 0) goto L14
            r0 = r21 | 54
            r2 = r18
            goto L22
        L14:
            r2 = r18
            boolean r3 = r5.O(r2)
            if (r3 == 0) goto L1f
            r3 = 32
            goto L21
        L1f:
            r3 = 16
        L21:
            r0 = r0 | r3
        L22:
            r3 = r22 & 4
            if (r3 == 0) goto L2b
            r0 = r0 | 384(0x180, float:5.38E-43)
            r4 = r19
            goto L39
        L2b:
            r4 = r19
            boolean r6 = r5.C(r4)
            if (r6 == 0) goto L36
            r6 = 256(0x100, float:3.59E-43)
            goto L38
        L36:
            r6 = 128(0x80, float:1.8E-43)
        L38:
            r0 = r0 | r6
        L39:
            r6 = r0 & 147(0x93, float:2.06E-43)
            r7 = 146(0x92, float:2.05E-43)
            if (r6 != r7) goto L4f
            boolean r6 = r5.j()
            if (r6 != 0) goto L46
            goto L4f
        L46:
            r5.I()
            r11 = r17
            r12 = r2
            r13 = r4
            goto L109
        L4f:
            O0.i$a r7 = O0.i.a.f14365a
            if (r1 == 0) goto L5b
            S.R0$b r1 = S.R0.f18659a
            r1.getClass()
            S.R0$a r1 = S.R0.b.f18665b
            goto L5c
        L5b:
            r1 = r2
        L5c:
            if (r3 == 0) goto L61
            r2 = 0
            r8 = r2
            goto L62
        L61:
            r8 = r4
        L62:
            S.e$l r2 = S.C2057e.f18733c
            O0.e$a r3 = O0.c.a.f14350m
            r4 = 0
            S.z r2 = S.C2099x.a(r2, r3, r5, r4)
            long r9 = r5.f86140T
            int r3 = java.lang.Long.hashCode(r9)
            z0.J0 r6 = r5.T()
            O0.i r9 = O0.h.c(r7, r5)
            o1.g$a r10 = p291o1.InterfaceC5563g.f66765I
            r10.getClass()
            o1.E$a r10 = p291o1.InterfaceC5563g.a.f66767b
            r5.G()
            boolean r11 = r5.f86139S
            if (r11 == 0) goto L8b
            r5.H(r10)
            goto L8e
        L8b:
            r5.r()
        L8e:
            o1.g$a$c r10 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r2, r10, r5)
            o1.g$a$e r2 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r6, r2, r5)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r3)
            o1.g$a$b r3 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r5, r2, r3)
            o1.g$a$a r2 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r5, r2)
            o1.g$a$d r2 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r9, r2, r5)
            r2 = 408363537(0x18572211, float:2.7805298E-24)
            r5.P(r2)
            java.lang.Object r2 = r5.A()
            z0.n$a$a r3 = p506z0.InterfaceC6988n.a.f86081a
            if (r2 != r3) goto Lc2
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            z0.C0 r2 = C4.f.h(r2)
            r5.t(r2)
        Lc2:
            r9 = r2
            z0.t0 r9 = (p506z0.InterfaceC7000t0) r9
            r5.Y(r4)
            r2 = 2131166544(0x7f070550, float:1.7947336E38)
            float r2 = E1.M.f(r5, r2)
            O0.i r2 = S.C2062f1.n(r7, r2)
            r6 = 408370743(0x18573e37, float:2.781951E-24)
            r5.P(r6)
            java.lang.Object r6 = r5.A()
            if (r6 != r3) goto Le8
            Ba.i r6 = new Ba.i
            r3 = 0
            r6.<init>(r9, r3)
            r5.t(r6)
        Le8:
            oi.a r6 = (p308oi.a) r6
            r5.Y(r4)
            r3 = r0 & 112(0x70, float:1.57E-43)
            r3 = r3 | 3456(0xd80, float:4.843E-42)
            r4 = r6
            r6 = r3
            r3 = r1
            Ba.C r1 = Ba.C.f988a
            r1.g(r2, r3, r4, r5, r6)
            int r0 = r0 >> 3
            r0 = r0 & 112(0x70, float:1.57E-43)
            r0 = r0 | 390(0x186, float:5.47E-43)
            r1.p(r9, r8, r5, r0)
            r0 = 1
            r5.Y(r0)
            r12 = r3
            r11 = r7
            r13 = r8
        L109:
            z0.S0 r0 = r5.a0()
            if (r0 == 0) goto L11c
            Ba.j r9 = new Ba.j
            r10 = r16
            r14 = r21
            r15 = r22
            r9.<init>(r10, r11, r12, r13, r14, r15)
            r0.f85921d = r9
        L11c:
            return
    }

    public final void p(p506z0.InterfaceC7000t0 r8, java.util.List r9, p506z0.InterfaceC6988n r10, int r11) {
            r7 = this;
            r0 = 461435393(0x1b80f201, float:2.1332215E-22)
            z0.q r5 = r10.i(r0)
            r10 = r11 & 6
            if (r10 != 0) goto L16
            boolean r10 = r5.O(r8)
            if (r10 == 0) goto L13
            r10 = 4
            goto L14
        L13:
            r10 = 2
        L14:
            r10 = r10 | r11
            goto L17
        L16:
            r10 = r11
        L17:
            r0 = r11 & 48
            if (r0 != 0) goto L27
            boolean r0 = r5.C(r9)
            if (r0 == 0) goto L24
            r0 = 32
            goto L26
        L24:
            r0 = 16
        L26:
            r10 = r10 | r0
        L27:
            r0 = r11 & 384(0x180, float:5.38E-43)
            if (r0 != 0) goto L37
            boolean r0 = r5.O(r7)
            if (r0 == 0) goto L34
            r0 = 256(0x100, float:3.59E-43)
            goto L36
        L34:
            r0 = 128(0x80, float:1.8E-43)
        L36:
            r10 = r10 | r0
        L37:
            r0 = r10 & 147(0x93, float:2.06E-43)
            r1 = 146(0x92, float:2.05E-43)
            if (r0 != r1) goto L4b
            boolean r0 = r5.j()
            if (r0 != 0) goto L44
            goto L4b
        L44:
            r5.I()
            r1 = r7
            r2 = r8
            goto Ldb
        L4b:
            z0.E1 r0 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29972b
            java.lang.Object r0 = r5.y(r0)
            android.content.Context r0 = (android.content.Context) r0
            java.lang.Object r1 = r8.getValue()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            r2 = 395436314(0x1791e11a, float:9.427229E-25)
            r5.P(r2)
            boolean r1 = r5.c(r1)
            java.lang.Object r2 = r5.A()
            if (r1 != 0) goto L71
            z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
            if (r2 != r1) goto L84
        L71:
            lb.b r1 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r1 = r1.a()
            boolean r1 = r1.isLoggedIn()
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r1)
            r5.t(r2)
        L84:
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r1 = r2.booleanValue()
            r2 = 0
            r5.Y(r2)
            androidx.lifecycle.g0 r2 = p393t3.a.a(r5)
            if (r2 == 0) goto Le9
            boolean r3 = r2 instanceof androidx.lifecycle.InterfaceC2919q
            if (r3 == 0) goto La0
            r3 = r2
            androidx.lifecycle.q r3 = (androidx.lifecycle.InterfaceC2919q) r3
            s3.a r3 = r3.getDefaultViewModelCreationExtras()
            goto La2
        La0:
            s3.a$a r3 = p374s3.a.C0822a.f75177b
        La2:
            kotlin.jvm.internal.H r4 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.viewmodel.FloatingElementsViewModel> r6 = com.apple.android.music.viewmodel.FloatingElementsViewModel.class
            vi.d r4 = r4.b(r6)
            androidx.lifecycle.b0 r2 = p393t3.b.a(r4, r2, r3, r5)
            com.apple.android.music.viewmodel.FloatingElementsViewModel r2 = (com.apple.android.music.viewmodel.FloatingElementsViewModel) r2
            androidx.lifecycle.H r2 = r2.getFloatingElementColorScheme()
            z0.t0 r2 = com.apple.android.music.library3.librarypin.j.g(r2, r5)
            java.lang.Object r2 = r2.getValue()
            r3 = r2
            Ba.l0 r3 = (Ba.l0) r3
            Ba.T r2 = new Ba.T
            r2.<init>(r9, r0, r1)
            r0 = -789415339(0xffffffffd0f27a55, float:-3.2544827E10)
            r1 = 1
            H0.h r4 = H0.i.c(r0, r1, r2, r5)
            r0 = r10 & 14
            r0 = r0 | 384(0x180, float:5.38E-43)
            int r10 = r10 << 3
            r10 = r10 & 7168(0x1c00, float:1.0045E-41)
            r6 = r0 | r10
            r1 = r7
            r2 = r8
            r1.b(r2, r3, r4, r5, r6)
        Ldb:
            z0.S0 r7 = r5.a0()
            if (r7 == 0) goto Le8
            Ba.n r8 = new Ba.n
            r8.<init>(r1, r2, r9, r11)
            r7.f85921d = r8
        Le8:
            return
        Le9:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "No ViewModelStoreOwner was provided via LocalViewModelStoreOwner"
            r7.<init>(r8)
            throw r7
    }
}
