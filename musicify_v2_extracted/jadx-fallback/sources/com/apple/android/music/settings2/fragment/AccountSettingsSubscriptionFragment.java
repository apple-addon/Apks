package com.apple.android.music.settings2.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0007²\u0006\f\u0010\u0006\u001a\u00020\u00058\nX\u008a\u0084\u0002"}, d2 = {"Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment;", "LYb/f;", "LM9/m;", "<init>", "()V", "LSa/g0;", "state", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AccountSettingsSubscriptionFragment extends Yb.f implements M9.m {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f49278h = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.lifecycle.d0 f49279a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM f49280b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f49281c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f49282d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final F7.C1126e f49283e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Sb.C2305w f49284f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final F7.C1128g f49285g;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment$onViewCreated$1", f = "AccountSettingsSubscriptionFragment.kt", l = {225}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49286a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment f49287b;

        /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment$onViewCreated$1$1", f = "AccountSettingsSubscriptionFragment.kt", l = {226}, m = "invokeSuspend")
        public static final class C0575a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f49288a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment f49289b;

            /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public static final class C0576a<T> implements Qj.InterfaceC1833h {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment f49290a;

                public C0576a(com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment r1) {
                        r0 = this;
                        r0.<init>()
                        r0.f49290a = r1
                        return
                }

                @Override // Qj.InterfaceC1833h
                public final java.lang.Object emit(java.lang.Object r2, kotlin.coroutines.Continuation r3) {
                        r1 = this;
                        com.apple.android.music.settings2.model.c r2 = (com.apple.android.music.settings2.model.c) r2
                        int r3 = com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment.f49278h
                        com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment r1 = r1.f49290a
                        com.apple.android.music.settings2.model.AccountSettingsSubscriptionViewModel r3 = r1.s1()
                        r3.onChangeHandled(r2)
                        java.util.Objects.toString(r2)
                        com.apple.android.music.settings2.model.c$b r3 = com.apple.android.music.settings2.model.c.b.f50003a
                        boolean r3 = kotlin.jvm.internal.l.c(r2, r3)
                        if (r3 == 0) goto L20
                        O4.w r1 = E1.M.g(r1)
                        r1.f()
                        goto L85
                    L20:
                        boolean r3 = r2 instanceof com.apple.android.music.settings2.model.c.C0603c
                        r0 = 1
                        if (r3 == 0) goto L6e
                        com.apple.android.music.settings2.model.c$c r2 = (com.apple.android.music.settings2.model.c.C0603c) r2
                        java.lang.String r2 = r2.f50004a
                        androidx.fragment.app.t r2 = r1.requireActivity()
                        java.lang.String r3 = "requireActivity(...)"
                        kotlin.jvm.internal.l.f(r2, r3)
                        com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM r2 = Ma.a.C0116a.a(r2)
                        if (r2 != 0) goto L39
                        goto L85
                    L39:
                        com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM r3 = r1.f49280b
                        if (r2 == r3) goto L49
                        r1.f49280b = r2
                        android.os.Bundle r3 = r1.getArguments()
                        r2.parseArguments(r3)
                        r1.t1(r2)
                    L49:
                        com.apple.android.music.settings2.model.AccountSettingsSubscriptionViewModel r3 = r1.s1()
                        r3.setLoading(r0)
                        boolean r3 = r2.isReady()
                        if (r3 == 0) goto L5a
                        r2.loadSubscriptionData()
                        goto L85
                    L5a:
                        r2.restartService()
                        androidx.lifecycle.H r3 = r2.getIsReadyLiveData()
                        androidx.lifecycle.C r1 = r1.getViewLifecycleOwner()
                        com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment$loadSubscriptions$1 r0 = new com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment$loadSubscriptions$1
                        r0.<init>(r3, r2)
                        r3.observe(r1, r0)
                        goto L85
                    L6e:
                        com.apple.android.music.settings2.model.c$a r3 = com.apple.android.music.settings2.model.c.a.f50002a
                        boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
                        if (r2 == 0) goto L88
                        com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM r2 = r1.f49280b
                        if (r2 != 0) goto L7b
                        goto L85
                    L7b:
                        com.apple.android.music.settings2.model.AccountSettingsSubscriptionViewModel r1 = r1.s1()
                        r1.setLoading(r0)
                        r2.loadSubscriptionData()
                    L85:
                        kotlin.Unit r1 = kotlin.Unit.f62964a
                        return r1
                    L88:
                        ai.n r1 = new ai.n
                        r1.<init>()
                        throw r1
                }
            }

            public C0575a(com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment r1, kotlin.coroutines.Continuation<? super com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment.a.C0575a> r2) {
                    r0 = this;
                    r0.f49289b = r1
                    r1 = 2
                    r0.<init>(r1, r2)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                    r0 = this;
                    com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment$a$a r1 = new com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment$a$a
                    com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment r0 = r0.f49289b
                    r1.<init>(r0, r2)
                    return r1
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment$a$a r0 = (com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment.a.C0575a) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                    r4 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r4.f49288a
                    r2 = 1
                    if (r1 == 0) goto L15
                    if (r1 != r2) goto Ld
                    p020ai.r.b(r5)
                    goto L3c
                Ld:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L15:
                    p020ai.r.b(r5)
                    int r5 = com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment.f49278h
                    com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment r5 = r4.f49289b
                    com.apple.android.music.settings2.model.AccountSettingsSubscriptionViewModel r1 = r5.s1()
                    Qj.x0 r1 = r1.getPendingChange()
                    com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment$a$a$a r3 = new com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment$a$a$a
                    r3.<init>(r5)
                    r4.f49288a = r2
                    Qj.a0$a r5 = new Qj.a0$a
                    r5.<init>(r3)
                    java.lang.Object r4 = r1.collect(r5, r4)
                    if (r4 != r0) goto L37
                    goto L39
                L37:
                    kotlin.Unit r4 = kotlin.Unit.f62964a
                L39:
                    if (r4 != r0) goto L3c
                    return r0
                L3c:
                    kotlin.Unit r4 = kotlin.Unit.f62964a
                    return r4
            }
        }

        public a(com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment r1, kotlin.coroutines.Continuation<? super com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment.a> r2) {
                r0 = this;
                r0.f49287b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment$a r1 = new com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment$a
                com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment r0 = r0.f49287b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment$a r0 = (com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.f49286a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r7)
                goto L34
            Ld:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L15:
                p020ai.r.b(r7)
                com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment r7 = r6.f49287b
                androidx.lifecycle.C r1 = r7.getViewLifecycleOwner()
                java.lang.String r3 = "getViewLifecycleOwner(...)"
                kotlin.jvm.internal.l.f(r1, r3)
                androidx.lifecycle.u$b r3 = androidx.lifecycle.AbstractC2922u.b.STARTED
                com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment$a$a r4 = new com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment$a$a
                r5 = 0
                r4.<init>(r7, r5)
                r6.f49286a = r2
                java.lang.Object r6 = androidx.lifecycle.P.b(r1, r3, r4, r6)
                if (r6 != r0) goto L34
                return r0
            L34:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment$render$1", f = "AccountSettingsSubscriptionFragment.kt", l = {489}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49291a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM f49292b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment f49293c;

        public b(com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM r1, com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment r2, kotlin.coroutines.Continuation<? super com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment.b> r3) {
                r0 = this;
                r0.f49292b = r1
                r0.f49293c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment$b r2 = new com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment$b
                com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM r0 = r1.f49292b
                com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment r1 = r1.f49293c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment$b r0 = (com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
                r8 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r8.f49291a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r9)
                goto L21
            Ld:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L15:
                p020ai.r.b(r9)
                r8.f49291a = r2
                java.io.Serializable r9 = com.apple.android.music.utils.I0.l(r8)
                if (r9 != r0) goto L21
                return r0
            L21:
                com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM r9 = r8.f49292b
                java.util.List r0 = r9.subscriptionsList()
                java.lang.String r1 = r9.showDetailsForSubscription()
                com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment r8 = r8.f49293c
                if (r1 != 0) goto L47
                r1 = r0
                java.util.Collection r1 = (java.util.Collection) r1
                if (r1 == 0) goto L47
                boolean r1 = r1.isEmpty()
                if (r1 == 0) goto L3b
                goto L47
            L3b:
                int r9 = com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment.f49278h
                com.apple.android.music.settings2.model.AccountSettingsSubscriptionViewModel r8 = r8.s1()
                r8.showSubscriptionList(r0)
                kotlin.Unit r8 = kotlin.Unit.f62964a
                return r8
            L47:
                K7.a r0 = r9.getCurrentSubscriptionUIDetails()
                r1 = 0
                if (r0 != 0) goto L8c
                int r9 = com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment.f49278h
                androidx.fragment.app.t r9 = r8.getActivity()
                boolean r0 = r9 instanceof com.apple.android.music.common.activity.BaseActivity
                if (r0 == 0) goto L5b
                r1 = r9
                com.apple.android.music.common.activity.BaseActivity r1 = (com.apple.android.music.common.activity.BaseActivity) r1
            L5b:
                r2 = r1
                if (r2 != 0) goto L5f
                goto L81
            L5f:
                java.lang.String r9 = "subscribe"
                boolean r0 = com.apple.android.music.utils.J0.h(r2, r9)
                if (r0 == 0) goto L70
                com.apple.android.music.utils.K0 r0 = new com.apple.android.music.utils.K0
                r0.<init>(r9)
                r2.W(r0)
                goto L81
            L70:
                java.lang.String r3 = "subscriptionoffers"
                java.lang.String r4 = "offers"
                r5 = 0
                java.lang.String r6 = "settings"
                r7 = 0
                android.content.Intent r9 = com.apple.android.music.utils.J0.e(r2, r3, r4, r5, r6, r7)
                r0 = 1001(0x3e9, float:1.403E-42)
                r2.s0(r9, r0)
            L81:
                com.apple.android.music.settings2.model.AccountSettingsSubscriptionViewModel r8 = r8.s1()
                r9 = 0
                r8.setLoading(r9)
                kotlin.Unit r8 = kotlin.Unit.f62964a
                return r8
            L8c:
                int r3 = com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment.f49278h
                com.apple.android.music.settings2.model.AccountSettingsSubscriptionViewModel r3 = r8.s1()
                kotlin.Pair r4 = r9.getOffersUIDetails()
                K7.a r5 = r9.getCancelSubUIDetails()
                boolean r9 = r9.showRenewalOptions()
                r3.showSubscriptionDetails(r0, r4, r5, r9)
                boolean r9 = r8.f49282d
                if (r9 == 0) goto La6
                goto Lc6
            La6:
                com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM r9 = r8.f49280b
                if (r9 != 0) goto Lab
                goto Lc6
            Lab:
                android.net.Uri r0 = r9.getStudentVerificationTokens()
                if (r0 == 0) goto Lb5
                java.lang.String r1 = r0.getQuery()
            Lb5:
                if (r1 != 0) goto Lb8
                goto Lc6
            Lb8:
                r8.f49282d = r2
                java.lang.String r9 = r9.getStudentOfferId()
                if (r9 != 0) goto Lc1
                goto Lc6
            Lc1:
                Sb.w r8 = r8.f49284f
                r8.invoke(r9)
            Lc6:
                kotlin.Unit r8 = kotlin.Unit.f62964a
                return r8
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<androidx.fragment.app.ComponentCallbacksC2867o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment f49294a;

        public c(com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment r1) {
                r0 = this;
                r0.f49294a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.fragment.app.ComponentCallbacksC2867o invoke() {
                r0 = this;
                com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment r0 = r0.f49294a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment.c f49295a;

        public d(com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment.c r1) {
                r0 = this;
                r0.f49295a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
                r0 = this;
                com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment$c r0 = r0.f49295a
                java.lang.Object r0 = r0.invoke()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f49296a;

        public e(p020ai.k r1) {
                r0 = this;
                r0.f49296a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                java.lang.Object r0 = r0.f49296a
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f49297a;

        public f(p020ai.k r1) {
                r0 = this;
                r0.f49297a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r1 = this;
                java.lang.Object r1 = r1.f49297a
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
    public static final class g extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment f49298a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f49299b;

        public g(com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment r1, p020ai.k r2) {
                r0 = this;
                r0.f49298a = r1
                r0.f49299b = r2
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r2 = this;
                java.lang.Object r0 = r2.f49299b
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
                com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment r2 = r2.f49298a
                androidx.lifecycle.e0$c r2 = r2.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r2, r0)
                return r2
        }
    }

    public AccountSettingsSubscriptionFragment() {
            r5 = this;
            r5.<init>()
            com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment$c r0 = new com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment$c
            r0.<init>(r5)
            ai.m r1 = p020ai.m.NONE
            com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment$d r2 = new com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment$d
            r2.<init>(r0)
            ai.k r0 = p020ai.l.a(r1, r2)
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.settings2.model.AccountSettingsSubscriptionViewModel> r2 = com.apple.android.music.settings2.model.AccountSettingsSubscriptionViewModel.class
            vi.d r1 = r1.b(r2)
            com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment$e r2 = new com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment$e
            r2.<init>(r0)
            com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment$f r3 = new com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment$f
            r3.<init>(r0)
            com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment$g r4 = new com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment$g
            r4.<init>(r5, r0)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r5, r1, r2, r3, r4)
            r5.f49279a = r0
            F7.e r0 = new F7.e
            r1 = 4
            r0.<init>(r5, r1)
            r5.f49283e = r0
            Sb.w r0 = new Sb.w
            r1 = 3
            r0.<init>(r5, r1)
            r5.f49284f = r0
            F7.g r0 = new F7.g
            r1 = 6
            r0.<init>(r5, r1)
            r5.f49285g = r0
            return
    }

    @Override // Yb.f
    public final void PageContent(p506z0.InterfaceC6988n r16, int r17) {
            r15 = this;
            r9 = r16
            r0 = 365834250(0x15ce300a, float:8.327853E-26)
            r9.P(r0)
            com.apple.android.music.settings2.model.AccountSettingsSubscriptionViewModel r0 = r15.s1()
            Qj.x0 r0 = r0.getState()
            z0.t0 r12 = p333q3.b.c(r0, r9)
            mh.w r13 = Gj.f.m(r9)
            O0.i$a r0 = O0.i.a.f14365a
            r1 = 6
            r2 = 0
            O0.i r0 = Gj.f.k(r0, r13, r2, r1)
            Sb.v r1 = Sb.C2298v.f20504a
            r1.getClass()
            r14 = 0
            r1 = 390(0x186, float:5.47E-43)
            r3 = 2
            S.T0 r1 = Sb.C2298v.e(r14, r2, r9, r1, r3)
            z0.E1 r2 = Rb.n.f17008c
            java.lang.Object r2 = r9.y(r2)
            bc.l r2 = (p036bc.l) r2
            float r2 = r2.f35817b
            S.T0 r2 = S.O0.a(r2, r3)
            S.T0 r2 = O2.j.j(r1, r2, r9)
            r1 = 2061943376(0x7ae6c250, float:5.990847E35)
            r9.P(r1)
            boolean r1 = r9.O(r12)
            boolean r3 = r9.C(r15)
            r1 = r1 | r3
            java.lang.Object r3 = r9.A()
            if (r1 != 0) goto L58
            z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
            if (r3 != r1) goto L61
        L58:
            I.F0 r3 = new I.F0
            r1 = 4
            r3.<init>(r15, r1, r12)
            r9.t(r3)
        L61:
            r8 = r3
            oi.l r8 = (p308oi.l) r8
            r9.J()
            r6 = 0
            r7 = 0
            r1 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r10 = 0
            r11 = 506(0x1fa, float:7.09E-43)
            U.C2403c.a(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r15 = 2061965992(0x7ae71aa8, float:5.999806E35)
            r9.P(r15)
            java.lang.Object r15 = r12.getValue()
            Sa.g0 r15 = (Sa.g0) r15
            boolean r15 = r15.f19291a
            if (r15 == 0) goto L88
            r15 = 0
            r0 = 1
            Sb.E1.a(r15, r9, r14, r0)
        L88:
            r9.J()
            z0.E1 r15 = Rb.n.f17007b
            z0.P0 r15 = r15.b(r13)
            H0.h r0 = com.apple.android.music.settings2.fragment.o.f49560b
            r1 = 56
            p506z0.F.a(r15, r0, r9, r1)
            r9.J()
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(android.os.Bundle r4) {
            r3 = this;
            super.onCreate(r4)
            r0 = 0
            r1 = 1
            if (r4 == 0) goto L11
            java.lang.String r2 = "did_push_detail_screen"
            boolean r2 = r4.getBoolean(r2)
            if (r2 != r1) goto L11
            r2 = r1
            goto L12
        L11:
            r2 = r0
        L12:
            r3.f49281c = r2
            if (r4 == 0) goto L1f
            java.lang.String r2 = "did_resume_student_verification"
            boolean r4 = r4.getBoolean(r2)
            if (r4 != r1) goto L1f
            r0 = r1
        L1f:
            r3.f49282d = r0
            androidx.fragment.app.t r4 = r3.requireActivity()
            java.lang.String r0 = "requireActivity(...)"
            kotlin.jvm.internal.l.f(r4, r0)
            com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM r4 = Ma.a.C0116a.a(r4)
            r3.f49280b = r4
            if (r4 == 0) goto L39
            android.os.Bundle r0 = r3.getArguments()
            r4.parseArguments(r0)
        L39:
            com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM r4 = r3.f49280b
            if (r4 != 0) goto L3e
            goto L69
        L3e:
            android.os.Bundle r3 = r3.getArguments()
            if (r3 == 0) goto L4b
            java.lang.String r0 = "url"
            java.lang.String r3 = r3.getString(r0)
            goto L4c
        L4b:
            r3 = 0
        L4c:
            if (r3 == 0) goto L69
            int r0 = r3.length()
            if (r0 != 0) goto L55
            goto L69
        L55:
            android.net.Uri r3 = android.net.Uri.parse(r3)
            java.lang.String r0 = r3.getQuery()
            if (r0 == 0) goto L69
            int r0 = r0.length()
            if (r0 != 0) goto L66
            goto L69
        L66:
            r4.setStudentVerificationTokens(r3)
        L69:
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onSaveInstanceState(android.os.Bundle r3) {
            r2 = this;
            java.lang.String r0 = "outState"
            kotlin.jvm.internal.l.g(r3, r0)
            super.onSaveInstanceState(r3)
            java.lang.String r0 = "did_push_detail_screen"
            boolean r1 = r2.f49281c
            r3.putBoolean(r0, r1)
            java.lang.String r0 = "did_resume_student_verification"
            boolean r2 = r2.f49282d
            r3.putBoolean(r0, r2)
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(android.view.View r4, android.os.Bundle r5) {
            r3 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r4, r0)
            super.onViewCreated(r4, r5)
            com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM r4 = r3.f49280b
            if (r4 != 0) goto L14
            O4.w r3 = E1.M.g(r3)
            r3.f()
            return
        L14:
            boolean r5 = r3.f49281c
            r0 = 0
            if (r5 == 0) goto L2f
            android.os.Bundle r5 = r3.getArguments()
            if (r5 == 0) goto L26
            java.lang.String r1 = "show_subscription_detail"
            java.lang.String r5 = r5.getString(r1)
            goto L27
        L26:
            r5 = r0
        L27:
            if (r5 != 0) goto L2f
            r5 = 0
            r3.f49281c = r5
            r4.clearDetailsFragmentParams()
        L2f:
            com.apple.android.music.settings2.model.AccountSettingsSubscriptionViewModel r5 = r3.s1()
            r1 = 1
            r5.setLoading(r1)
            java.lang.String r5 = r4.showDetailsForSubscription()
            if (r5 == 0) goto L41
            r4.loadSubscriptionDetails(r5)
            goto L5e
        L41:
            boolean r5 = r4.isReady()
            if (r5 == 0) goto L4b
            r4.loadSubscriptionData()
            goto L5e
        L4b:
            r4.restartService()
            androidx.lifecycle.H r5 = r4.getIsReadyLiveData()
            androidx.lifecycle.C r1 = r3.getViewLifecycleOwner()
            com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment$loadSubscriptions$1 r2 = new com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment$loadSubscriptions$1
            r2.<init>(r5, r4)
            r5.observe(r1, r2)
        L5e:
            r3.t1(r4)
            com.apple.android.music.settings2.model.AccountSettingsSubscriptionViewModel r4 = r3.s1()
            r4.observeSubscriptionChanges()
            androidx.lifecycle.C r4 = r3.getViewLifecycleOwner()
            java.lang.String r5 = "getViewLifecycleOwner(...)"
            kotlin.jvm.internal.l.f(r4, r5)
            androidx.lifecycle.x r4 = E.a.g(r4)
            com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment$a r5 = new com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment$a
            r5.<init>(r3, r0)
            r3 = 3
            Nj.C1699g.c(r4, r0, r0, r5, r3)
            return
    }

    public final com.apple.android.music.settings2.model.AccountSettingsSubscriptionViewModel s1() {
            r0 = this;
            androidx.lifecycle.d0 r0 = r0.f49279a
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.settings2.model.AccountSettingsSubscriptionViewModel r0 = (com.apple.android.music.settings2.model.AccountSettingsSubscriptionViewModel) r0
            return r0
    }

    public final void t1(com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM r5) {
            r4 = this;
            com.apple.android.music.viewmodel.SingleLiveEventObservable r0 = r5.getSubscriptionsLiveData()
            androidx.lifecycle.C r1 = r4.getViewLifecycleOwner()
            I.G0 r2 = new I.G0
            r3 = 2
            r2.<init>(r4, r3, r5)
            com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragmentKt$sam$androidx_lifecycle_Observer$0 r3 = new com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragmentKt$sam$androidx_lifecycle_Observer$0
            r3.<init>(r2)
            r0.observe(r1, r3)
            com.apple.android.music.viewmodel.SingleLiveEventObservable r0 = r5.getSubscriptionDetailLiveData()
            androidx.lifecycle.C r1 = r4.getViewLifecycleOwner()
            Ba.g r2 = new Ba.g
            r3 = 3
            r2.<init>(r4, r3, r5)
            com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragmentKt$sam$androidx_lifecycle_Observer$0 r3 = new com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragmentKt$sam$androidx_lifecycle_Observer$0
            r3.<init>(r2)
            r0.observe(r1, r3)
            androidx.lifecycle.MutableLiveData r0 = r5.getPageAction()
            if (r0 == 0) goto L44
            androidx.lifecycle.C r1 = r4.getViewLifecycleOwner()
            com.apple.android.music.player.s r2 = new com.apple.android.music.player.s
            r3 = 1
            r2.<init>(r4, r3, r5)
            com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragmentKt$sam$androidx_lifecycle_Observer$0 r3 = new com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragmentKt$sam$androidx_lifecycle_Observer$0
            r3.<init>(r2)
            r0.observe(r1, r3)
        L44:
            androidx.lifecycle.MutableLiveData r0 = r5.getFusePurchaseResultLiveData()
            if (r0 == 0) goto L5c
            androidx.lifecycle.C r1 = r4.getViewLifecycleOwner()
            com.apple.android.music.collection.mediaapi.fragment.J1 r2 = new com.apple.android.music.collection.mediaapi.fragment.J1
            r3 = 1
            r2.<init>(r4, r3, r5)
            com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragmentKt$sam$androidx_lifecycle_Observer$0 r3 = new com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragmentKt$sam$androidx_lifecycle_Observer$0
            r3.<init>(r2)
            r0.observe(r1, r3)
        L5c:
            com.apple.android.music.viewmodel.SingleLiveEventObservable r0 = r5.getPartnerBuyParamsLiveData()
            if (r0 == 0) goto L74
            androidx.lifecycle.C r1 = r4.getViewLifecycleOwner()
            D1.h r2 = new D1.h
            r3 = 5
            r2.<init>(r4, r3, r5)
            com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragmentKt$sam$androidx_lifecycle_Observer$0 r4 = new com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragmentKt$sam$androidx_lifecycle_Observer$0
            r4.<init>(r2)
            r0.observe(r1, r4)
        L74:
            return
    }

    public final void u1(com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM r4) {
            r3 = this;
            com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM r0 = r3.f49280b
            if (r4 == r0) goto L5
            return
        L5:
            androidx.lifecycle.C r0 = r3.getViewLifecycleOwner()
            java.lang.String r1 = "getViewLifecycleOwner(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            androidx.lifecycle.x r0 = E.a.g(r0)
            com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment$b r1 = new com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment$b
            r2 = 0
            r1.<init>(r4, r3, r2)
            r3 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r3)
            return
    }
}
