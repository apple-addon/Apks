package com.apple.android.music.icloud2.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006²\u0006\f\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002"}, d2 = {"Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationQuestionsFragment;", "Lb9/b;", "<init>", "()V", "Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel$b;", "state", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChildAccountCreationQuestionsFragment extends p033b9.AbstractC3088b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f43347f = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.lifecycle.d0 f43348e;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.icloud2.fragment.ChildAccountCreationQuestionsFragment$ScreenContent$1$1", f = "ChildAccountCreationQuestionsFragment.kt", l = {}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.icloud2.fragment.ChildAccountCreationQuestionsFragment f43349a;

        public a(com.apple.android.music.icloud2.fragment.ChildAccountCreationQuestionsFragment r1, kotlin.coroutines.Continuation<? super com.apple.android.music.icloud2.fragment.ChildAccountCreationQuestionsFragment.a> r2) {
                r0 = this;
                r0.f43349a = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.icloud2.fragment.ChildAccountCreationQuestionsFragment$a r1 = new com.apple.android.music.icloud2.fragment.ChildAccountCreationQuestionsFragment$a
                com.apple.android.music.icloud2.fragment.ChildAccountCreationQuestionsFragment r0 = r0.f43349a
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.icloud2.fragment.ChildAccountCreationQuestionsFragment$a r0 = (com.apple.android.music.icloud2.fragment.ChildAccountCreationQuestionsFragment.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r2)
                int r2 = com.apple.android.music.icloud2.fragment.ChildAccountCreationQuestionsFragment.f43347f
                com.apple.android.music.icloud2.fragment.ChildAccountCreationQuestionsFragment r1 = r1.f43349a
                com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel r2 = r1.z1()
                com.apple.android.music.common.viewmodel.FamilyViewModel r1 = r1.t1()
                r2.loadQuestions(r1)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b extends kotlin.jvm.internal.C5267k implements p308oi.a<kotlin.Unit> {
        @Override // p308oi.a
        public final kotlin.Unit invoke() {
                r8 = this;
                r0 = 1
                java.lang.Object r8 = r8.receiver
                com.apple.android.music.icloud2.fragment.ChildAccountCreationQuestionsFragment r8 = (com.apple.android.music.icloud2.fragment.ChildAccountCreationQuestionsFragment) r8
                int r1 = com.apple.android.music.icloud2.fragment.ChildAccountCreationQuestionsFragment.f43347f
                com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel r1 = r8.z1()
                com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel$c r1 = r1.validate()
                if (r1 != 0) goto L2c
                com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel r0 = r8.z1()
                com.apple.android.music.common.viewmodel.FamilyViewModel r1 = r8.t1()
                r0.applyTo(r1)
                O4.w r2 = E1.M.g(r8)
                r4 = 0
                r7 = 14
                r3 = 2131362756(0x7f0a03c4, float:1.8345302E38)
                r5 = 0
                r6 = 0
                M9.p.p(r2, r3, r4, r5, r6, r7)
                goto L5c
            L2c:
                r2 = 2132018395(0x7f1404db, float:1.9675095E38)
                java.lang.String r2 = r8.getString(r2)
                int[] r3 = com.apple.android.music.icloud2.fragment.ChildAccountCreationQuestionsFragment.d.f43352a
                int r1 = r1.ordinal()
                r1 = r3[r1]
                if (r1 == r0) goto L4d
                r3 = 2
                if (r1 == r3) goto L4d
                r3 = 3
                if (r1 != r3) goto L47
                r1 = 2132018394(0x7f1404da, float:1.9675093E38)
                goto L50
            L47:
                ai.n r8 = new ai.n
                r8.<init>()
                throw r8
            L4d:
                r1 = 2132018396(0x7f1404dc, float:1.9675097E38)
            L50:
                java.lang.String r1 = r8.getString(r1)
                Ba.k0 r3 = new Ba.k0
                r3.<init>(r0)
                r8.w1(r2, r1, r3)
            L5c:
                kotlin.Unit r8 = kotlin.Unit.f62964a
                return r8
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements p308oi.q<S.A, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.icloud2.fragment.ChildAccountCreationQuestionsFragment f43350a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0 f43351b;

        public c(com.apple.android.music.icloud2.fragment.ChildAccountCreationQuestionsFragment r1, p506z0.InterfaceC7000t0 r2) {
                r0 = this;
                r0.<init>()
                r0.f43350a = r1
                r0.f43351b = r2
                return
        }

        @Override // p308oi.q
        public final kotlin.Unit invoke(S.A r9, p506z0.InterfaceC6988n r10, java.lang.Integer r11) {
                r8 = this;
                S.A r9 = (S.A) r9
                r4 = r10
                z0.n r4 = (p506z0.InterfaceC6988n) r4
                java.lang.Number r11 = (java.lang.Number) r11
                int r10 = r11.intValue()
                java.lang.String r11 = "$this$FlowScaffold"
                kotlin.jvm.internal.l.g(r9, r11)
                r9 = r10 & 17
                r10 = 16
                if (r9 != r10) goto L22
                boolean r9 = r4.j()
                if (r9 != 0) goto L1d
                goto L22
            L1d:
                r4.I()
                goto L102
            L22:
                r9 = 2132017521(0x7f140171, float:1.9673323E38)
                java.lang.String r9 = O1.q.s(r4, r9)
                r10 = 0
                r11 = 0
                p011a9.u.a(r11, r10, r9, r4)
            L2e:
                r9 = 3
                if (r11 >= r9) goto L102
                int r9 = com.apple.android.music.icloud2.fragment.ChildAccountCreationQuestionsFragment.f43347f
                z0.t0 r9 = r8.f43351b
                java.lang.Object r0 = r9.getValue()
                com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel$b r0 = (com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel.b) r0
                java.util.List<java.util.List<com.apple.android.music.storeapi.model.responses.icloud.Question>> r0 = r0.f43487a
                java.lang.Object r0 = p042bi.v.e0(r11, r0)
                java.util.List r0 = (java.util.List) r0
                if (r0 != 0) goto L47
                bi.x r0 = p042bi.x.f36258a
            L47:
                java.lang.Object r1 = r9.getValue()
                com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel$b r1 = (com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel.b) r1
                java.util.List<java.lang.Integer> r1 = r1.f43488b
                java.lang.Object r1 = p042bi.v.e0(r11, r1)
                java.lang.Integer r1 = (java.lang.Integer) r1
                r2 = r0
                java.lang.Iterable r2 = (java.lang.Iterable) r2
                java.util.Iterator r2 = r2.iterator()
            L5c:
                boolean r3 = r2.hasNext()
                if (r3 == 0) goto L77
                java.lang.Object r3 = r2.next()
                r5 = r3
                com.apple.android.music.storeapi.model.responses.icloud.Question r5 = (com.apple.android.music.storeapi.model.responses.icloud.Question) r5
                int r5 = r5.getId()
                if (r1 != 0) goto L70
                goto L5c
            L70:
                int r6 = r1.intValue()
                if (r5 != r6) goto L5c
                goto L78
            L77:
                r3 = r10
            L78:
                com.apple.android.music.storeapi.model.responses.icloud.Question r3 = (com.apple.android.music.storeapi.model.responses.icloud.Question) r3
                if (r3 == 0) goto L81
                java.lang.String r1 = r3.getValue()
                goto L82
            L81:
                r1 = r10
            L82:
                java.lang.Object r9 = r9.getValue()
                com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel$b r9 = (com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel.b) r9
                java.util.List<java.lang.String> r9 = r9.f43489c
                java.lang.Object r9 = p042bi.v.e0(r11, r9)
                java.lang.String r9 = (java.lang.String) r9
                if (r9 != 0) goto L94
                java.lang.String r9 = ""
            L94:
                r2 = -315559714(0xffffffffed30f0de, float:-3.4225345E27)
                r4.P(r2)
                com.apple.android.music.icloud2.fragment.ChildAccountCreationQuestionsFragment r2 = r8.f43350a
                boolean r3 = r4.C(r2)
                boolean r5 = r4.e(r11)
                r3 = r3 | r5
                java.lang.Object r5 = r4.A()
                z0.n$a$a r6 = p506z0.InterfaceC6988n.a.f86081a
                if (r3 != 0) goto Laf
                if (r5 != r6) goto Lb7
            Laf:
                b9.t r5 = new b9.t
                r5.<init>(r2, r11)
                r4.t(r5)
            Lb7:
                oi.l r5 = (p308oi.l) r5
                r4.J()
                r3 = -334552636(0xffffffffec0f21c4, float:-6.921434E26)
                r4.P(r3)
                boolean r3 = r0.isEmpty()
                if (r3 == 0) goto Lca
                r3 = r10
                goto Lf4
            Lca:
                r3 = -315550814(0xffffffffed3113a2, float:-3.4251613E27)
                r4.P(r3)
                boolean r3 = r4.C(r2)
                boolean r7 = r4.e(r11)
                r3 = r3 | r7
                boolean r7 = r4.C(r0)
                r3 = r3 | r7
                java.lang.Object r7 = r4.A()
                if (r3 != 0) goto Le6
                if (r7 != r6) goto Lee
            Le6:
                b9.u r7 = new b9.u
                r7.<init>(r2, r11, r0)
                r4.t(r7)
            Lee:
                oi.a r7 = (p308oi.a) r7
                r4.J()
                r3 = r7
            Lf4:
                r4.J()
                r2 = r5
                r5 = 0
                r0 = r1
                r1 = r9
                p033b9.C3108w.a(r0, r1, r2, r3, r4, r5)
                int r11 = r11 + 1
                goto L2e
            L102:
                kotlin.Unit r8 = kotlin.Unit.f62964a
                return r8
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f43352a = null;

        static {
                com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel$c[] r0 = com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel.c.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel$c r1 = com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel.c.QUESTION_NOT_CHOSEN     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel$c r1 = com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel.c.ANSWER_TOO_SHORT     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel$c r1 = com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel.c.DUPLICATE_ANSWERS     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                com.apple.android.music.icloud2.fragment.ChildAccountCreationQuestionsFragment.d.f43352a = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<androidx.fragment.app.ComponentCallbacksC2867o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.icloud2.fragment.ChildAccountCreationQuestionsFragment f43353a;

        public e(com.apple.android.music.icloud2.fragment.ChildAccountCreationQuestionsFragment r1) {
                r0 = this;
                r0.f43353a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.fragment.app.ComponentCallbacksC2867o invoke() {
                r0 = this;
                com.apple.android.music.icloud2.fragment.ChildAccountCreationQuestionsFragment r0 = r0.f43353a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.icloud2.fragment.ChildAccountCreationQuestionsFragment.e f43354a;

        public f(com.apple.android.music.icloud2.fragment.ChildAccountCreationQuestionsFragment.e r1) {
                r0 = this;
                r0.f43354a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
                r0 = this;
                com.apple.android.music.icloud2.fragment.ChildAccountCreationQuestionsFragment$e r0 = r0.f43354a
                java.lang.Object r0 = r0.invoke()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f43355a;

        public g(p020ai.k r1) {
                r0 = this;
                r0.f43355a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                java.lang.Object r0 = r0.f43355a
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f43356a;

        public h(p020ai.k r1) {
                r0 = this;
                r0.f43356a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r1 = this;
                java.lang.Object r1 = r1.f43356a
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
    public static final class i extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.icloud2.fragment.ChildAccountCreationQuestionsFragment f43357a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f43358b;

        public i(com.apple.android.music.icloud2.fragment.ChildAccountCreationQuestionsFragment r1, p020ai.k r2) {
                r0 = this;
                r0.f43357a = r1
                r0.f43358b = r2
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r2 = this;
                java.lang.Object r0 = r2.f43358b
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
                com.apple.android.music.icloud2.fragment.ChildAccountCreationQuestionsFragment r2 = r2.f43357a
                androidx.lifecycle.e0$c r2 = r2.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r2, r0)
                return r2
        }
    }

    public ChildAccountCreationQuestionsFragment() {
            r5 = this;
            r5.<init>()
            com.apple.android.music.icloud2.fragment.ChildAccountCreationQuestionsFragment$e r0 = new com.apple.android.music.icloud2.fragment.ChildAccountCreationQuestionsFragment$e
            r0.<init>(r5)
            ai.m r1 = p020ai.m.NONE
            com.apple.android.music.icloud2.fragment.ChildAccountCreationQuestionsFragment$f r2 = new com.apple.android.music.icloud2.fragment.ChildAccountCreationQuestionsFragment$f
            r2.<init>(r0)
            ai.k r0 = p020ai.l.a(r1, r2)
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel> r2 = com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel.class
            vi.d r1 = r1.b(r2)
            com.apple.android.music.icloud2.fragment.ChildAccountCreationQuestionsFragment$g r2 = new com.apple.android.music.icloud2.fragment.ChildAccountCreationQuestionsFragment$g
            r2.<init>(r0)
            com.apple.android.music.icloud2.fragment.ChildAccountCreationQuestionsFragment$h r3 = new com.apple.android.music.icloud2.fragment.ChildAccountCreationQuestionsFragment$h
            r3.<init>(r0)
            com.apple.android.music.icloud2.fragment.ChildAccountCreationQuestionsFragment$i r4 = new com.apple.android.music.icloud2.fragment.ChildAccountCreationQuestionsFragment$i
            r4.<init>(r5, r0)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r5, r1, r2, r3, r4)
            r5.f43348e = r0
            return
    }

    @Override // p033b9.Z
    public final void s1(p506z0.InterfaceC6988n r13, int r14) {
            r12 = this;
            r0 = -2051237104(0xffffffff85bc9b10, float:-1.7736396E-35)
            r13.P(r0)
            com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel r0 = r12.z1()
            Qj.x0 r0 = r0.getState()
            z0.t0 r8 = p333q3.b.c(r0, r13)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            r1 = 17068619(0x104724b, float:2.4326572E-38)
            r13.P(r1)
            boolean r1 = r13.C(r12)
            java.lang.Object r3 = r13.A()
            z0.n$a$a r4 = p506z0.InterfaceC6988n.a.f86081a
            if (r1 != 0) goto L28
            if (r3 != r4) goto L31
        L28:
            com.apple.android.music.icloud2.fragment.ChildAccountCreationQuestionsFragment$a r3 = new com.apple.android.music.icloud2.fragment.ChildAccountCreationQuestionsFragment$a
            r1 = 0
            r3.<init>(r12, r1)
            r13.t(r3)
        L31:
            oi.p r3 = (p308oi.p) r3
            r13.J()
            p506z0.V.g(r0, r3, r13)
            r0 = 2132017520(0x7f140170, float:1.967332E38)
            java.lang.String r9 = O1.q.s(r13, r0)
            java.lang.Object r0 = r8.getValue()
            com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel$b r0 = (com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel.b) r0
            boolean r10 = r0.f43490d
            r0 = 2132019079(0x7f140787, float:1.9676483E38)
            java.lang.String r11 = O1.q.s(r13, r0)
            r0 = 17076647(0x10491a7, float:2.4349071E-38)
            r13.P(r0)
            boolean r0 = r13.C(r12)
            java.lang.Object r1 = r13.A()
            if (r0 != 0) goto L61
            if (r1 != r4) goto L73
        L61:
            com.apple.android.music.icloud2.fragment.ChildAccountCreationQuestionsFragment$b r0 = new com.apple.android.music.icloud2.fragment.ChildAccountCreationQuestionsFragment$b
            java.lang.String r5 = "onNext()V"
            r6 = 0
            r1 = 0
            java.lang.Class<com.apple.android.music.icloud2.fragment.ChildAccountCreationQuestionsFragment> r3 = com.apple.android.music.icloud2.fragment.ChildAccountCreationQuestionsFragment.class
            java.lang.String r4 = "onNext"
            r2 = r12
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r13.t(r0)
            r1 = r0
        L73:
            vi.g r1 = (p445vi.g) r1
            r13.J()
            oi.a r1 = (p308oi.a) r1
            a9.i r3 = new a9.i
            r0 = 1
            r3.<init>(r11, r0, r1)
            com.apple.android.music.icloud2.fragment.ChildAccountCreationQuestionsFragment$c r1 = new com.apple.android.music.icloud2.fragment.ChildAccountCreationQuestionsFragment$c
            r1.<init>(r12, r8)
            r2 = 1767054634(0x69531d2a, float:1.5951317E25)
            H0.h r4 = H0.i.c(r2, r0, r1, r13)
            r7 = 18
            r1 = 0
            r6 = 196608(0x30000, float:2.75506E-40)
            r5 = r13
            r0 = r9
            r2 = r10
            p011a9.m.a(r0, r1, r2, r3, r4, r5, r6, r7)
            r13.J()
            return
    }

    @Override // p033b9.Z
    public final void u1(com.apple.android.music.common.viewmodel.a r2) {
            r1 = this;
            java.lang.String r0 = "error"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel r0 = r1.z1()
            r0.onLoadFailed()
            super.u1(r2)
            return
    }

    @Override // p033b9.Z
    public final void v1(com.apple.android.music.common.viewmodel.a r2) {
            r1 = this;
            java.lang.String r0 = "error"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel r1 = r1.z1()
            r1.onLoadFailed()
            r2.toString()
            return
    }

    public final com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel z1() {
            r0 = this;
            androidx.lifecycle.d0 r0 = r0.f43348e
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel r0 = (com.apple.android.music.icloud2.model.ChildAccountQuestionsViewModel) r0
            return r0
    }
}
