package com.apple.android.music.icloud2.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006²\u0006\f\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002"}, d2 = {"Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment;", "Lb9/d0;", "<init>", "()V", "Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$c;", "state", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AddNewMemberFragment extends p033b9.d0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f43284g = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.lifecycle.d0 f43285e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p506z0.C0 f43286f;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.icloud2.fragment.AddNewMemberFragment$ScreenContent$1$1", f = "AddNewMemberFragment.kt", l = {}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.icloud2.fragment.AddNewMemberFragment f43287a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p110f.j<java.lang.String, java.lang.Boolean> f43288b;

        public a(com.apple.android.music.icloud2.fragment.AddNewMemberFragment r1, p110f.j<java.lang.String, java.lang.Boolean> r2, kotlin.coroutines.Continuation<? super com.apple.android.music.icloud2.fragment.AddNewMemberFragment.a> r3) {
                r0 = this;
                r0.f43287a = r1
                r0.f43288b = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.icloud2.fragment.AddNewMemberFragment$a r2 = new com.apple.android.music.icloud2.fragment.AddNewMemberFragment$a
                com.apple.android.music.icloud2.fragment.AddNewMemberFragment r0 = r1.f43287a
                f.j<java.lang.String, java.lang.Boolean> r1 = r1.f43288b
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.icloud2.fragment.AddNewMemberFragment$a r0 = (com.apple.android.music.icloud2.fragment.AddNewMemberFragment.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r3) {
                r2 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r3)
                int r3 = com.apple.android.music.icloud2.fragment.AddNewMemberFragment.f43284g
                com.apple.android.music.icloud2.fragment.AddNewMemberFragment r3 = r2.f43287a
                com.apple.android.music.icloud2.model.AddNewMemberViewModel r0 = r3.A1()
                boolean r0 = r0.hasContactsPermission()
                if (r0 == 0) goto L1c
                com.apple.android.music.icloud2.model.AddNewMemberViewModel r2 = r3.A1()
                r0 = 1
                r2.setContactsPermission(r0)
                goto L2e
            L1c:
                com.apple.android.music.icloud2.model.AddNewMemberViewModel r0 = r3.A1()
                boolean r0 = r0.shouldRequestContactsPermission()
                if (r0 == 0) goto L2e
                f.j<java.lang.String, java.lang.Boolean> r2 = r2.f43288b
                java.lang.String r0 = "android.permission.READ_CONTACTS"
                r1 = 0
                r2.a(r0, r1)
            L2e:
                com.apple.android.music.icloud2.model.AddNewMemberViewModel r2 = r3.A1()
                com.apple.android.music.common.viewmodel.FamilyViewModel r0 = r3.t1()
                r2.loadRestrictionState(r0)
                com.apple.android.music.icloud2.model.AddNewMemberViewModel r2 = r3.A1()
                com.apple.android.music.common.viewmodel.FamilyViewModel r3 = r3.t1()
                r2.loadRemainingMemberSlots(r3)
                kotlin.Unit r2 = kotlin.Unit.f62964a
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.icloud2.fragment.AddNewMemberFragment$ScreenContent$2$1", f = "AddNewMemberFragment.kt", l = {124}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f43289a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f43290b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.icloud2.fragment.AddNewMemberFragment f43291c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0 f43292d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ T0.A f43293e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ p312p1.InterfaceC5645a1 f43294f;

        public b(com.apple.android.music.icloud2.fragment.AddNewMemberFragment r1, p506z0.InterfaceC7000t0 r2, T0.A r3, p312p1.InterfaceC5645a1 r4, kotlin.coroutines.Continuation r5) {
                r0 = this;
                r0.f43291c = r1
                r0.f43292d = r2
                r0.f43293e = r3
                r0.f43294f = r4
                r1 = 2
                r0.<init>(r1, r5)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
                r6 = this;
                com.apple.android.music.icloud2.fragment.AddNewMemberFragment$b r0 = new com.apple.android.music.icloud2.fragment.AddNewMemberFragment$b
                z0.t0 r2 = r6.f43292d
                com.apple.android.music.icloud2.fragment.AddNewMemberFragment r1 = r6.f43291c
                T0.A r3 = r6.f43293e
                p1.a1 r4 = r6.f43294f
                r5 = r8
                r0.<init>(r1, r2, r3, r4, r5)
                r0.f43290b = r7
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.icloud2.fragment.AddNewMemberFragment$b r0 = (com.apple.android.music.icloud2.fragment.AddNewMemberFragment.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f43289a
                com.apple.android.music.icloud2.fragment.AddNewMemberFragment r2 = r5.f43291c
                r3 = 1
                if (r1 == 0) goto L1b
                if (r1 != r3) goto L13
                java.lang.Object r0 = r5.f43290b
                Nj.G r0 = (Nj.G) r0
                p020ai.r.b(r6)
                goto L59
            L13:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L1b:
                p020ai.r.b(r6)
                java.lang.Object r6 = r5.f43290b
                Nj.G r6 = (Nj.G) r6
                int r1 = com.apple.android.music.icloud2.fragment.AddNewMemberFragment.f43284g
                z0.t0 r1 = r5.f43292d
                java.lang.Object r1 = r1.getValue()
                com.apple.android.music.icloud2.model.AddNewMemberViewModel$c r1 = (com.apple.android.music.icloud2.model.AddNewMemberViewModel.c) r1
                boolean r1 = r1.f43473e
                if (r1 != 0) goto L33
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
            L33:
                com.apple.android.music.icloud2.model.AddNewMemberViewModel r1 = r2.A1()
                boolean r1 = r1.getNeedsSearchFieldFocus()
                if (r1 != 0) goto L40
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
            L40:
                K.a0 r1 = new K.a0
                r4 = 4
                r1.<init>(r4)
                r5.f43290b = r6
                r5.f43289a = r3
                ei.e r6 = r5.getContext()
                z0.k0 r6 = p506z0.C6987m0.a(r6)
                java.lang.Object r6 = r6.o(r1, r5)
                if (r6 != r0) goto L59
                return r0
            L59:
                T0.A r6 = r5.f43293e
                boolean r6 = T0.A.a(r6)     // Catch: java.lang.Throwable -> L64
                java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)     // Catch: java.lang.Throwable -> L64
                goto L69
            L64:
                r6 = move-exception
                ai.q$a r6 = p020ai.r.a(r6)
            L69:
                boolean r0 = r6 instanceof ai.q.a
                if (r0 != 0) goto L80
                r0 = r6
                java.lang.Boolean r0 = (java.lang.Boolean) r0
                int r0 = com.apple.android.music.icloud2.fragment.AddNewMemberFragment.f43284g
                com.apple.android.music.icloud2.model.AddNewMemberViewModel r0 = r2.A1()
                r0.onSearchFieldFocused()
                p1.a1 r5 = r5.f43294f
                if (r5 == 0) goto L80
                r5.a()
            L80:
                java.lang.Throwable r5 = p020ai.q.a(r6)
                if (r5 == 0) goto L88
                int r5 = com.apple.android.music.icloud2.fragment.AddNewMemberFragment.f43284g
            L88:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0 f43295a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ T0.A f43296b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.icloud2.fragment.AddNewMemberFragment f43297c;

        public c(T0.A r1, com.apple.android.music.icloud2.fragment.AddNewMemberFragment r2, p506z0.InterfaceC7000t0 r3) {
                r0 = this;
                r0.<init>()
                r0.f43295a = r3
                r0.f43296b = r1
                r0.f43297c = r2
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r9, java.lang.Integer r10) {
                r8 = this;
                z0.n r9 = (p506z0.InterfaceC6988n) r9
                java.lang.Number r10 = (java.lang.Number) r10
                int r10 = r10.intValue()
                r10 = r10 & 3
                r0 = 2
                if (r10 != r0) goto L19
                boolean r10 = r9.j()
                if (r10 != 0) goto L14
                goto L19
            L14:
                r9.I()
                goto Ld5
            L19:
                O0.i$a r0 = O0.i.a.f14365a
                S.e$l r10 = S.C2057e.f18733c
                O0.e$a r1 = O0.c.a.f14350m
                r6 = 0
                S.z r10 = S.C2099x.a(r10, r1, r9, r6)
                long r1 = r9.m()
                int r1 = java.lang.Long.hashCode(r1)
                z0.J0 r2 = r9.q()
                O0.i r3 = O0.h.c(r0, r9)
                o1.g$a r4 = p291o1.InterfaceC5563g.f66765I
                r4.getClass()
                o1.E$a r4 = p291o1.InterfaceC5563g.a.f66767b
                z0.c r5 = r9.k()
                r7 = 0
                if (r5 == 0) goto Ld8
                r9.G()
                boolean r5 = r9.g()
                if (r5 == 0) goto L4f
                r9.H(r4)
                goto L52
            L4f:
                r9.r()
            L52:
                o1.g$a$c r4 = p291o1.InterfaceC5563g.a.f66771f
                p506z0.H1.c(r10, r4, r9)
                o1.g$a$e r10 = p291o1.InterfaceC5563g.a.f66770e
                p506z0.H1.c(r2, r10, r9)
                java.lang.Integer r10 = java.lang.Integer.valueOf(r1)
                o1.g$a$b r1 = p291o1.InterfaceC5563g.a.f66772g
                p506z0.H1.a(r9, r10, r1)
                o1.g$a$a r10 = p291o1.InterfaceC5563g.a.f66773h
                p506z0.H1.b(r9, r10)
                o1.g$a$d r10 = p291o1.InterfaceC5563g.a.f66769d
                p506z0.H1.c(r3, r10, r9)
                int r10 = com.apple.android.music.icloud2.fragment.AddNewMemberFragment.f43284g
                z0.t0 r10 = r8.f43295a
                java.lang.Object r1 = r10.getValue()
                com.apple.android.music.icloud2.model.AddNewMemberViewModel$c r1 = (com.apple.android.music.icloud2.model.AddNewMemberViewModel.c) r1
                java.lang.Integer r1 = r1.f43475g
                if (r1 == 0) goto L84
                int r2 = r1.intValue()
                if (r2 <= 0) goto L84
                goto L85
            L84:
                r1 = r7
            L85:
                r2 = -275000774(0xffffffffef9bd23a, float:-9.644865E28)
                r9.P(r2)
                if (r1 != 0) goto L8e
                goto La4
            L8e:
                int r1 = r1.intValue()
                java.lang.Integer r2 = java.lang.Integer.valueOf(r1)
                java.lang.Object[] r2 = new java.lang.Object[]{r2}
                r3 = 2131886121(0x7f120029, float:1.9406812E38)
                java.lang.String r1 = O1.q.q(r3, r1, r2, r9)
                p011a9.u.a(r6, r7, r1, r9)
            La4:
                r9.J()
                r1 = 2131166477(0x7f07050d, float:1.79472E38)
                float r2 = E1.M.f(r9, r1)
                r1 = 2131166476(0x7f07050c, float:1.7947198E38)
                float r4 = E1.M.f(r9, r1)
                r3 = 0
                r5 = 5
                r1 = 0
                O0.i r0 = S.O0.j(r0, r1, r2, r3, r4, r5)
                com.apple.android.music.icloud2.fragment.b r1 = new com.apple.android.music.icloud2.fragment.b
                T0.A r2 = r8.f43296b
                com.apple.android.music.icloud2.fragment.AddNewMemberFragment r8 = r8.f43297c
                r1.<init>(r2, r8, r10)
                r8 = -892864092(0xffffffffcac7f9a4, float:-6552786.0)
                r10 = 1
                H0.h r8 = H0.i.c(r8, r10, r1, r9)
                r10 = 48
                p011a9.s.a(r0, r8, r9, r10, r6)
                r9.u()
            Ld5:
                kotlin.Unit r8 = kotlin.Unit.f62964a
                return r8
            Ld8:
                Nj.K.g()
                throw r7
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0 f43298a;

        public d(p506z0.InterfaceC7000t0 r1) {
                r0 = this;
                r0.<init>()
                r0.f43298a = r1
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r7, java.lang.Integer r8) {
                r6 = this;
                r5 = r7
                z0.n r5 = (p506z0.InterfaceC6988n) r5
                java.lang.Number r8 = (java.lang.Number) r8
                int r7 = r8.intValue()
                r7 = r7 & 3
                r8 = 2
                if (r7 != r8) goto L19
                boolean r7 = r5.j()
                if (r7 != 0) goto L15
                goto L19
            L15:
                r5.I()
                goto L40
            L19:
                O0.i$a r7 = O0.i.a.f14365a
                r8 = 1065353216(0x3f800000, float:1.0)
                O0.i r2 = S.C2062f1.e(r7, r8)
                int r7 = com.apple.android.music.icloud2.fragment.AddNewMemberFragment.f43284g
                z0.t0 r6 = r6.f43298a
                java.lang.Object r6 = r6.getValue()
                com.apple.android.music.icloud2.model.AddNewMemberViewModel$c r6 = (com.apple.android.music.icloud2.model.AddNewMemberViewModel.c) r6
                java.lang.String r6 = r6.f43469a
                java.lang.Object[] r6 = new java.lang.Object[]{r6}
                r7 = 2132019093(0x7f140795, float:1.9676511E38)
                java.lang.String r3 = O1.q.r(r7, r6, r5)
                r0 = 48
                r1 = 12
                r4 = 0
                Sb.Z0.b(r0, r1, r2, r3, r4, r5)
            L40:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class e extends kotlin.jvm.internal.C5267k implements p308oi.a<kotlin.Unit> {
        @Override // p308oi.a
        public final kotlin.Unit invoke() {
                r13 = this;
                java.lang.Object r13 = r13.receiver
                com.apple.android.music.icloud2.fragment.AddNewMemberFragment r13 = (com.apple.android.music.icloud2.fragment.AddNewMemberFragment) r13
                int r0 = com.apple.android.music.icloud2.fragment.AddNewMemberFragment.f43284g
                java.lang.String r0 = r13.z1()
                if (r0 == 0) goto L2a
                O4.w r1 = E1.M.g(r13)
                java.lang.String r13 = com.apple.android.music.utils.G.f51106c
                kotlin.Pair r2 = new kotlin.Pair
                r2.<init>(r13, r0)
                kotlin.Pair[] r13 = new kotlin.Pair[]{r2}
                android.os.Bundle r3 = p352r2.c.a(r13)
                r2 = 2131362762(0x7f0a03ca, float:1.8345314E38)
                r6 = 12
                r4 = 0
                r5 = 0
                M9.p.p(r1, r2, r3, r4, r5, r6)
                goto L49
            L2a:
                O4.w r7 = E1.M.g(r13)
                java.lang.Boolean r13 = java.lang.Boolean.TRUE
                kotlin.Pair r0 = new kotlin.Pair
                java.lang.String r1 = "intent_key_is_create_child_id"
                r0.<init>(r1, r13)
                kotlin.Pair[] r13 = new kotlin.Pair[]{r0}
                android.os.Bundle r9 = p352r2.c.a(r13)
                r8 = 2131362763(0x7f0a03cb, float:1.8345316E38)
                r12 = 12
                r10 = 0
                r11 = 0
                M9.p.p(r7, r8, r9, r10, r11, r12)
            L49:
                kotlin.Unit r13 = kotlin.Unit.f62964a
                return r13
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.icloud2.fragment.AddNewMemberFragment$checkIfICloudMember$1", f = "AddNewMemberFragment.kt", l = {229}, m = "invokeSuspend")
    public static final class f extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f43299a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.icloud2.fragment.AddNewMemberFragment f43300b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f43301c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f43302d;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.icloud2.fragment.AddNewMemberFragment$checkIfICloudMember$1$1", f = "AddNewMemberFragment.kt", l = {}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p308oi.q<Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.CheckICloudMemberResponse>, java.lang.Throwable, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.icloud2.fragment.AddNewMemberFragment f43303a;

            public a(com.apple.android.music.icloud2.fragment.AddNewMemberFragment r1, kotlin.coroutines.Continuation<? super com.apple.android.music.icloud2.fragment.AddNewMemberFragment.f.a> r2) {
                    r0 = this;
                    r0.f43303a = r1
                    r1 = 3
                    r0.<init>(r1, r2)
                    return
            }

            @Override // p308oi.q
            public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.CheckICloudMemberResponse> r1, java.lang.Throwable r2, kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
                    r0 = this;
                    Qj.h r1 = (Qj.InterfaceC1833h) r1
                    java.lang.Throwable r2 = (java.lang.Throwable) r2
                    kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
                    com.apple.android.music.icloud2.fragment.AddNewMemberFragment$f$a r1 = new com.apple.android.music.icloud2.fragment.AddNewMemberFragment$f$a
                    com.apple.android.music.icloud2.fragment.AddNewMemberFragment r0 = r0.f43303a
                    r1.<init>(r0, r3)
                    kotlin.Unit r0 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r1.invokeSuspend(r0)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                    r1 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    p020ai.r.b(r2)
                    int r2 = com.apple.android.music.icloud2.fragment.AddNewMemberFragment.f43284g
                    java.lang.Boolean r2 = java.lang.Boolean.FALSE
                    com.apple.android.music.icloud2.fragment.AddNewMemberFragment r1 = r1.f43303a
                    z0.C0 r1 = r1.f43286f
                    r1.setValue(r2)
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    return r1
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class b<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.icloud2.fragment.AddNewMemberFragment f43304a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ java.lang.String f43305b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ java.lang.String f43306c;

            public b(com.apple.android.music.icloud2.fragment.AddNewMemberFragment r1, java.lang.String r2, java.lang.String r3) {
                    r0 = this;
                    r0.<init>()
                    r0.f43304a = r1
                    r0.f43305b = r2
                    r0.f43306c = r3
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(java.lang.Object r13, kotlin.coroutines.Continuation r14) {
                    r12 = this;
                    r0 = 1
                    com.apple.android.music.storeapi.model.responses.icloud.CheckICloudMemberResponse r13 = (com.apple.android.music.storeapi.model.responses.icloud.CheckICloudMemberResponse) r13
                    int r1 = com.apple.android.music.icloud2.fragment.AddNewMemberFragment.f43284g
                    com.apple.android.music.icloud2.fragment.AddNewMemberFragment r2 = r12.f43304a
                    java.lang.String r3 = r12.f43305b
                    if (r13 == 0) goto Lc1
                    r2.getClass()
                    boolean r1 = r13.isValidICloudAccount()
                    if (r1 != r0) goto Lc1
                    com.apple.android.music.storeapi.model.responses.icloud.ICloudAccountType r1 = r13.getAccountType()
                    com.apple.android.music.storeapi.model.responses.icloud.ICloudAccountType r4 = com.apple.android.music.storeapi.model.responses.icloud.ICloudAccountType.U18
                    java.lang.String r12 = r12.f43306c
                    java.lang.String r5 = "key_intent_invitee_emailid"
                    if (r1 == r4) goto L7b
                    com.apple.android.music.storeapi.model.responses.icloud.ICloudAccountType r1 = r13.getAccountType()
                    com.apple.android.music.storeapi.model.responses.icloud.ICloudAccountType r4 = com.apple.android.music.storeapi.model.responses.icloud.ICloudAccountType.EDU_18
                    if (r1 != r4) goto L29
                    goto L7b
                L29:
                    boolean r13 = r13.isSendInvitationOnly()
                    if (r13 == 0) goto L42
                    java.lang.String r5 = r2.z1()
                    Vb.B r7 = new Vb.B
                    r7.<init>(r2, r0)
                    r6 = 0
                    r8 = 0
                    r4 = 0
                    r9 = 172(0xac, float:2.41E-43)
                    p033b9.d0.x1(r2, r3, r4, r5, r6, r7, r8, r9)
                    goto Ld2
                L42:
                    O4.w r6 = E1.M.g(r2)
                    kotlin.Pair r13 = new kotlin.Pair
                    r13.<init>(r5, r3)
                    java.lang.Boolean r0 = java.lang.Boolean.FALSE
                    kotlin.Pair r1 = new kotlin.Pair
                    java.lang.String r3 = "key_intent_has_asktobuy_enabled"
                    r1.<init>(r3, r0)
                    java.lang.String r0 = com.apple.android.music.utils.G.f51106c
                    java.lang.String r2 = r2.z1()
                    kotlin.Pair r3 = new kotlin.Pair
                    r3.<init>(r0, r2)
                    kotlin.Pair[] r13 = new kotlin.Pair[]{r13, r1, r3}
                    android.os.Bundle r8 = p352r2.c.a(r13)
                    if (r12 == 0) goto L6e
                    java.lang.String r13 = "key_intent_contact_display_name"
                    r8.putString(r13, r12)
                L6e:
                    kotlin.Unit r12 = kotlin.Unit.f62964a
                    r9 = 0
                    r10 = 0
                    r7 = 2131362768(0x7f0a03d0, float:1.8345326E38)
                    r11 = 12
                    M9.p.p(r6, r7, r8, r9, r10, r11)
                    goto Ld2
                L7b:
                    O4.w r0 = E1.M.g(r2)
                    java.lang.Boolean r1 = java.lang.Boolean.TRUE
                    kotlin.Pair r4 = new kotlin.Pair
                    java.lang.String r6 = "intent_key_family_invitee_under18"
                    r4.<init>(r6, r1)
                    kotlin.Pair r1 = new kotlin.Pair
                    r1.<init>(r5, r3)
                    boolean r13 = r13.isSendInvitationOnly()
                    java.lang.Boolean r13 = java.lang.Boolean.valueOf(r13)
                    kotlin.Pair r3 = new kotlin.Pair
                    java.lang.String r5 = "intent_key_send_invitation_only"
                    r3.<init>(r5, r13)
                    kotlin.Pair r13 = new kotlin.Pair
                    java.lang.String r5 = "intent_key_family_invitee_username"
                    r13.<init>(r5, r12)
                    java.lang.String r12 = com.apple.android.music.utils.G.f51106c
                    java.lang.String r2 = r2.z1()
                    kotlin.Pair r5 = new kotlin.Pair
                    r5.<init>(r12, r2)
                    kotlin.Pair[] r12 = new kotlin.Pair[]{r4, r1, r3, r13, r5}
                    android.os.Bundle r2 = p352r2.c.a(r12)
                    r1 = 2131362753(0x7f0a03c1, float:1.8345295E38)
                    r5 = 12
                    r3 = 0
                    r4 = 0
                    M9.p.p(r0, r1, r2, r3, r4, r5)
                    goto Ld2
                Lc1:
                    java.lang.String r5 = r2.z1()
                    U5.e r7 = new U5.e
                    r7.<init>(r2, r0)
                    r4 = 0
                    r9 = 172(0xac, float:2.41E-43)
                    r6 = 0
                    r8 = 0
                    p033b9.d0.x1(r2, r3, r4, r5, r6, r7, r8, r9)
                Ld2:
                    kotlin.Unit r12 = kotlin.Unit.f62964a
                    return r12
            }
        }

        public f(com.apple.android.music.icloud2.fragment.AddNewMemberFragment r1, java.lang.String r2, java.lang.String r3, kotlin.coroutines.Continuation<? super com.apple.android.music.icloud2.fragment.AddNewMemberFragment.f> r4) {
                r0 = this;
                r0.f43300b = r1
                r0.f43301c = r2
                r0.f43302d = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.android.music.icloud2.fragment.AddNewMemberFragment$f r3 = new com.apple.android.music.icloud2.fragment.AddNewMemberFragment$f
                java.lang.String r0 = r2.f43301c
                java.lang.String r1 = r2.f43302d
                com.apple.android.music.icloud2.fragment.AddNewMemberFragment r2 = r2.f43300b
                r3.<init>(r2, r0, r1, r4)
                return r3
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.icloud2.fragment.AddNewMemberFragment$f r0 = (com.apple.android.music.icloud2.fragment.AddNewMemberFragment.f) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.f43299a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r7)
                goto L3f
            Ld:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L15:
                p020ai.r.b(r7)
                com.apple.android.music.icloud2.fragment.AddNewMemberFragment r7 = r6.f43300b
                com.apple.android.music.common.viewmodel.FamilyViewModel r1 = r7.t1()
                java.lang.String r3 = r6.f43301c
                Qj.g r1 = r1.checkIfICloudMember(r3)
                com.apple.android.music.icloud2.fragment.AddNewMemberFragment$f$a r4 = new com.apple.android.music.icloud2.fragment.AddNewMemberFragment$f$a
                r5 = 0
                r4.<init>(r7, r5)
                Qj.v r5 = new Qj.v
                r5.<init>(r1, r4)
                com.apple.android.music.icloud2.fragment.AddNewMemberFragment$f$b r1 = new com.apple.android.music.icloud2.fragment.AddNewMemberFragment$f$b
                java.lang.String r4 = r6.f43302d
                r1.<init>(r7, r3, r4)
                r6.f43299a = r2
                java.lang.Object r6 = r5.collect(r1, r6)
                if (r6 != r0) goto L3f
                return r0
            L3f:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.a<androidx.fragment.app.ComponentCallbacksC2867o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.icloud2.fragment.AddNewMemberFragment f43307a;

        public g(com.apple.android.music.icloud2.fragment.AddNewMemberFragment r1) {
                r0 = this;
                r0.f43307a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.fragment.app.ComponentCallbacksC2867o invoke() {
                r0 = this;
                com.apple.android.music.icloud2.fragment.AddNewMemberFragment r0 = r0.f43307a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.icloud2.fragment.AddNewMemberFragment.g f43308a;

        public h(com.apple.android.music.icloud2.fragment.AddNewMemberFragment.g r1) {
                r0 = this;
                r0.f43308a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
                r0 = this;
                com.apple.android.music.icloud2.fragment.AddNewMemberFragment$g r0 = r0.f43308a
                java.lang.Object r0 = r0.invoke()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f43309a;

        public i(p020ai.k r1) {
                r0 = this;
                r0.f43309a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                java.lang.Object r0 = r0.f43309a
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f43310a;

        public j(p020ai.k r1) {
                r0 = this;
                r0.f43310a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r1 = this;
                java.lang.Object r1 = r1.f43310a
                java.lang.Object r1 = r1.getValue()
                androidx.lifecycle.g0 r1 = (androidx.lifecycle.g0) r1
                boolean r0 = r1 instanceof androidx.lifecycle.InterfaceC2919q
                if (r0 == 0) goto Lf
                androidx.lifecycle.q r1 = (androidx.lifecycle.InterfaceC2919q) r1
                goto L10
            Lf:
                r1 = 0
            L10:
                if (r1 == 0) goto L17
                s3.a r1 = r1.getDefaultViewModelCreationExtras()
                return r1
            L17:
                s3.a$a r1 = p374s3.a.C0822a.f75177b
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class k extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.icloud2.fragment.AddNewMemberFragment f43311a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f43312b;

        public k(com.apple.android.music.icloud2.fragment.AddNewMemberFragment r1, p020ai.k r2) {
                r0 = this;
                r0.f43311a = r1
                r0.f43312b = r2
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r2 = this;
                java.lang.Object r0 = r2.f43312b
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                boolean r1 = r0 instanceof androidx.lifecycle.InterfaceC2919q
                if (r1 == 0) goto Lf
                androidx.lifecycle.q r0 = (androidx.lifecycle.InterfaceC2919q) r0
                goto L10
            Lf:
                r0 = 0
            L10:
                if (r0 == 0) goto L1a
                androidx.lifecycle.e0$c r0 = r0.getDefaultViewModelProviderFactory()
                if (r0 != 0) goto L19
                goto L1a
            L19:
                return r0
            L1a:
                com.apple.android.music.icloud2.fragment.AddNewMemberFragment r2 = r2.f43311a
                androidx.lifecycle.e0$c r2 = r2.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r2, r0)
                return r2
        }
    }

    public AddNewMemberFragment() {
            r5 = this;
            r5.<init>()
            com.apple.android.music.icloud2.fragment.AddNewMemberFragment$g r0 = new com.apple.android.music.icloud2.fragment.AddNewMemberFragment$g
            r0.<init>(r5)
            ai.m r1 = p020ai.m.NONE
            com.apple.android.music.icloud2.fragment.AddNewMemberFragment$h r2 = new com.apple.android.music.icloud2.fragment.AddNewMemberFragment$h
            r2.<init>(r0)
            ai.k r0 = p020ai.l.a(r1, r2)
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.icloud2.model.AddNewMemberViewModel> r2 = com.apple.android.music.icloud2.model.AddNewMemberViewModel.class
            vi.d r1 = r1.b(r2)
            com.apple.android.music.icloud2.fragment.AddNewMemberFragment$i r2 = new com.apple.android.music.icloud2.fragment.AddNewMemberFragment$i
            r2.<init>(r0)
            com.apple.android.music.icloud2.fragment.AddNewMemberFragment$j r3 = new com.apple.android.music.icloud2.fragment.AddNewMemberFragment$j
            r3.<init>(r0)
            com.apple.android.music.icloud2.fragment.AddNewMemberFragment$k r4 = new com.apple.android.music.icloud2.fragment.AddNewMemberFragment$k
            r4.<init>(r5, r0)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r5, r1, r2, r3, r4)
            r5.f43285e = r0
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            z0.C0 r0 = C4.f.h(r0)
            r5.f43286f = r0
            return
    }

    public final com.apple.android.music.icloud2.model.AddNewMemberViewModel A1() {
            r0 = this;
            androidx.lifecycle.d0 r0 = r0.f43285e
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.icloud2.model.AddNewMemberViewModel r0 = (com.apple.android.music.icloud2.model.AddNewMemberViewModel) r0
            return r0
    }

    @Override // p033b9.Z, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(android.view.View r3, android.os.Bundle r4) {
            r2 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r3, r0)
            super.onViewCreated(r3, r4)
            androidx.fragment.app.G r3 = r2.getParentFragmentManager()
            androidx.lifecycle.C r4 = r2.getViewLifecycleOwner()
            J4.Y r0 = new J4.Y
            r1 = 5
            r0.<init>(r2, r1)
            java.lang.String r2 = "requestkey_verifyCVV"
            r3.h0(r2, r4, r0)
            return
    }

    @Override // p033b9.Z
    public final void s1(p506z0.InterfaceC6988n r17, int r18) {
            r16 = this;
            r1 = r16
            r9 = r17
            r0 = 1891898628(0x70c41504, float:4.8547575E29)
            r9.P(r0)
            com.apple.android.music.icloud2.model.AddNewMemberViewModel r0 = r1.A1()
            Qj.x0 r0 = r0.getState()
            z0.t0 r2 = p333q3.b.c(r0, r9)
            r0 = 1707477842(0x65c60b52, float:1.1690467E23)
            r9.P(r0)
            java.lang.Object r0 = r9.A()
            z0.n$a$a r6 = p506z0.InterfaceC6988n.a.f86081a
            if (r0 != r6) goto L2c
            T0.A r0 = new T0.A
            r0.<init>()
            r9.t(r0)
        L2c:
            r3 = r0
            T0.A r3 = (T0.A) r3
            r9.J()
            z0.E1 r0 = p312p1.C5675o0.f67973p
            java.lang.Object r0 = r9.y(r0)
            r4 = r0
            p1.a1 r4 = (p312p1.InterfaceC5645a1) r4
            i.e r0 = new i.e
            r0.<init>()
            r5 = 1707485520(0x65c62950, float:1.1697383E23)
            r9.P(r5)
            boolean r5 = r9.C(r1)
            java.lang.Object r7 = r9.A()
            if (r5 != 0) goto L52
            if (r7 != r6) goto L5b
        L52:
            K.P r7 = new K.P
            r5 = 2
            r7.<init>(r1, r5)
            r9.t(r7)
        L5b:
            oi.l r7 = (p308oi.l) r7
            r9.J()
            f.j r0 = W.K.g(r0, r7, r9)
            kotlin.Unit r5 = kotlin.Unit.f62964a
            r7 = 1707489024(0x65c63700, float:1.1700539E23)
            r9.P(r7)
            boolean r7 = r9.C(r1)
            boolean r8 = r9.C(r0)
            r7 = r7 | r8
            java.lang.Object r8 = r9.A()
            r12 = 0
            if (r7 != 0) goto L7e
            if (r8 != r6) goto L86
        L7e:
            com.apple.android.music.icloud2.fragment.AddNewMemberFragment$a r8 = new com.apple.android.music.icloud2.fragment.AddNewMemberFragment$a
            r8.<init>(r1, r0, r12)
            r9.t(r8)
        L86:
            oi.p r8 = (p308oi.p) r8
            r9.J()
            p506z0.V.g(r5, r8, r9)
            java.lang.Object r0 = r2.getValue()
            com.apple.android.music.icloud2.model.AddNewMemberViewModel$c r0 = (com.apple.android.music.icloud2.model.AddNewMemberViewModel.c) r0
            boolean r0 = r0.f43473e
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r0)
            r0 = 1707535729(0x65c6ed71, float:1.1742607E23)
            r9.P(r0)
            boolean r0 = r9.O(r2)
            boolean r5 = r9.C(r1)
            r0 = r0 | r5
            boolean r5 = r9.O(r4)
            r0 = r0 | r5
            java.lang.Object r5 = r9.A()
            if (r0 != 0) goto Lba
            if (r5 != r6) goto Lb7
            goto Lba
        Lb7:
            r8 = r2
            r10 = r3
            goto Lc6
        Lba:
            com.apple.android.music.icloud2.fragment.AddNewMemberFragment$b r0 = new com.apple.android.music.icloud2.fragment.AddNewMemberFragment$b
            r5 = 0
            r0.<init>(r1, r2, r3, r4, r5)
            r8 = r2
            r10 = r3
            r9.t(r0)
            r5 = r0
        Lc6:
            oi.p r5 = (p308oi.p) r5
            r9.J()
            p506z0.V.g(r7, r5, r9)
            java.lang.Object r0 = r8.getValue()
            com.apple.android.music.icloud2.model.AddNewMemberViewModel$c r0 = (com.apple.android.music.icloud2.model.AddNewMemberViewModel.c) r0
            r2 = 1707563719(0x65c75ac7, float:1.17678185E23)
            r9.P(r2)
            boolean r0 = r9.O(r0)
            java.lang.Object r2 = r9.A()
            if (r0 != 0) goto Le9
            if (r2 != r6) goto Le7
            goto Le9
        Le7:
            r14 = r1
            goto L111
        Le9:
            com.apple.android.music.icloud2.model.AddNewMemberViewModel r7 = r1.A1()
            java.lang.Object r0 = r8.getValue()
            r11 = r0
            com.apple.android.music.icloud2.model.AddNewMemberViewModel$c r11 = (com.apple.android.music.icloud2.model.AddNewMemberViewModel.c) r11
            b9.a r13 = new b9.a
            r0 = 0
            r13.<init>(r1, r0)
            com.apple.android.music.icloud2.fragment.AddNewMemberFragment$e r0 = new com.apple.android.music.icloud2.fragment.AddNewMemberFragment$e
            java.lang.String r5 = "onCreateChildAccountClicked()V"
            r6 = 0
            r1 = 0
            java.lang.Class<com.apple.android.music.icloud2.fragment.AddNewMemberFragment> r3 = com.apple.android.music.icloud2.fragment.AddNewMemberFragment.class
            java.lang.String r4 = "onCreateChildAccountClicked"
            r2 = r16
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r14 = r2
            java.util.List r2 = r7.getPreferenceItems(r11, r13, r0)
            r9.t(r2)
        L111:
            r0 = r2
            java.util.List r0 = (java.util.List) r0
            r9.J()
            O0.i$a r1 = O0.i.a.f14365a
            r2 = 1065353216(0x3f800000, float:1.0)
            O0.i r1 = S.C2062f1.d(r1, r2)
            O0.e r2 = O0.c.a.f14339a
            r13 = 0
            m1.a0 r2 = S.C2076l.d(r2, r13)
            long r3 = r9.m()
            int r3 = java.lang.Long.hashCode(r3)
            z0.J0 r4 = r9.q()
            O0.i r1 = O0.h.c(r1, r9)
            o1.g$a r5 = p291o1.InterfaceC5563g.f66765I
            r5.getClass()
            o1.E$a r5 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r6 = r9.k()
            if (r6 == 0) goto L1ea
            r9.G()
            boolean r6 = r9.g()
            if (r6 == 0) goto L150
            r9.H(r5)
            goto L153
        L150:
            r9.r()
        L153:
            o1.g$a$c r5 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r2, r5, r9)
            o1.g$a$e r2 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r4, r2, r9)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r3)
            o1.g$a$b r3 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r9, r2, r3)
            o1.g$a$a r2 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r9, r2)
            o1.g$a$d r2 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r1, r2, r9)
            com.apple.android.music.icloud2.model.AddNewMemberViewModel r1 = r14.A1()
            ja.E0 r1 = r1.getSettingsManager()
            r2 = 2132017528(0x7f140178, float:1.9673337E38)
            java.lang.String r4 = O1.q.s(r9, r2)
            com.apple.android.music.icloud2.fragment.AddNewMemberFragment$c r2 = new com.apple.android.music.icloud2.fragment.AddNewMemberFragment$c
            r2.<init>(r10, r14, r8)
            r3 = 1241813475(0x4a0491e3, float:2172024.8)
            r15 = 1
            H0.h r7 = H0.i.c(r3, r15, r2, r9)
            r2 = 1205282596(0x47d72724, float:110158.28)
            r9.P(r2)
            java.lang.Object r2 = r8.getValue()
            com.apple.android.music.icloud2.model.AddNewMemberViewModel$c r2 = (com.apple.android.music.icloud2.model.AddNewMemberViewModel.c) r2
            java.lang.String r3 = r2.f43469a
            int r3 = r3.length()
            if (r3 <= 0) goto L1ba
            boolean r3 = r2.f43472d
            if (r3 != 0) goto L1ba
            java.util.List<com.apple.android.music.icloud2.model.AddNewMemberViewModel$b> r2 = r2.f43470b
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L1ba
            com.apple.android.music.icloud2.fragment.AddNewMemberFragment$d r2 = new com.apple.android.music.icloud2.fragment.AddNewMemberFragment$d
            r2.<init>(r8)
            r3 = -1210400057(0xffffffffb7dac2c7, float:-2.6078325E-5)
            H0.h r2 = H0.i.c(r3, r15, r2, r9)
            r8 = r2
            goto L1bb
        L1ba:
            r8 = r12
        L1bb:
            r9.J()
            r5 = 0
            r6 = 0
            r2 = 0
            r3 = 0
            r10 = 12582912(0xc00000, float:1.7632415E-38)
            r11 = 108(0x6c, float:1.51E-43)
            Sb.C2253o2.a(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r0 = 1205295003(0x47d7579b, float:110255.21)
            r9.P(r0)
            z0.C0 r0 = r14.f43286f
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L1e0
            Sb.E1.a(r12, r9, r13, r15)
        L1e0:
            r9.J()
            r9.u()
            r9.J()
            return
        L1ea:
            Nj.K.g()
            throw r12
    }

    @Override // p033b9.Z
    public final void u1(com.apple.android.music.common.viewmodel.a r3) {
            r2 = this;
            java.lang.String r0 = "error"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            z0.C0 r1 = r2.f43286f
            r1.setValue(r0)
            super.u1(r3)
            return
    }

    @Override // p033b9.Z
    public final void v1(com.apple.android.music.common.viewmodel.a r2) {
            r1 = this;
            java.lang.String r0 = "error"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            z0.C0 r1 = r1.f43286f
            r1.setValue(r0)
            r2.toString()
            return
    }

    public final void y1(java.lang.String r4, java.lang.String r5) {
            r3 = this;
            z0.C0 r0 = r3.f43286f
            java.lang.Object r1 = r0.getValue()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto Lf
            return
        Lf:
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            r0.setValue(r1)
            androidx.lifecycle.C r0 = r3.getViewLifecycleOwner()
            java.lang.String r1 = "getViewLifecycleOwner(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            androidx.lifecycle.x r0 = E.a.g(r0)
            com.apple.android.music.icloud2.fragment.AddNewMemberFragment$f r1 = new com.apple.android.music.icloud2.fragment.AddNewMemberFragment$f
            r2 = 0
            r1.<init>(r3, r4, r5, r2)
            r3 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r3)
            return
    }

    public final java.lang.String z1() {
            r1 = this;
            android.os.Bundle r1 = r1.getArguments()
            if (r1 == 0) goto Ld
            java.lang.String r0 = com.apple.android.music.utils.G.f51106c
            java.lang.String r1 = r1.getString(r0)
            return r1
        Ld:
            r1 = 0
            return r1
    }
}
