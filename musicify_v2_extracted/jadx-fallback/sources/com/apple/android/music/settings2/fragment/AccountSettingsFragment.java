package com.apple.android.music.settings2.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0010²\u0006\u000e\u0010\u0005\u001a\u0004\u0018\u00010\u00048\nX\u008a\u0084\u0002²\u0006\f\u0010\u0007\u001a\u00020\u00068\nX\u008a\u0084\u0002²\u0006\u000e\u0010\t\u001a\u0004\u0018\u00010\b8\nX\u008a\u0084\u0002²\u0006\u0014\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\nX\u008a\u0084\u0002²\u0006\f\u0010\u000e\u001a\u00020\r8\nX\u008a\u0084\u0002²\u0006\f\u0010\u000f\u001a\u00020\u00068\nX\u008a\u0084\u0002"}, d2 = {"Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;", "LYb/f;", "<init>", "()V", "LO2/e;", "preferencesData", "", "isLoggedIn", "Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile;", "socialProfile", "", "LS9/e;", "linkedApps", "LSa/f0;", "subscriptionOfferState", "isSignOutDialogOpen", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AccountSettingsFragment extends Yb.f {

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public static final /* synthetic */ int f49250U = 0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final Fj.m f49251H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final Fj.n f49252L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final D0.b f49253M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final Sb.C2307w1 f49254Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final I.C1263s0 f49255T;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.lifecycle.d0 f49256a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final O4.L f49257b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final N5.S f49258c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final N5.Y f49259d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final I.C1273x0 f49260e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p031b7.C3063a f49261f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Ck.h0 f49262g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Q9.f f49263h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final X8.C2735t f49264j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Yb.a f49265k;
    public final N5.P l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final N5.Q f49266x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final N5.T f49267y;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings2.fragment.AccountSettingsFragment f49268a;

        public a(com.apple.android.music.settings2.fragment.AccountSettingsFragment r1) {
                r0 = this;
                r0.<init>()
                r0.f49268a = r1
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r10, java.lang.Integer r11) {
                r9 = this;
                r6 = r10
                z0.n r6 = (p506z0.InterfaceC6988n) r6
                java.lang.Number r11 = (java.lang.Number) r11
                int r10 = r11.intValue()
                r10 = r10 & 3
                r11 = 2
                if (r10 != r11) goto L19
                boolean r10 = r6.j()
                if (r10 != 0) goto L15
                goto L19
            L15:
                r6.I()
                goto L57
            L19:
                r10 = 2132018752(0x7f140640, float:1.967582E38)
                java.lang.String r0 = O1.q.s(r6, r10)
                z0.E1 r10 = Rb.n.f17009d
                java.lang.Object r10 = r6.y(r10)
                bc.a r10 = (p036bc.a) r10
                long r3 = r10.f35623J
                r10 = 173274922(0xa53f72a, float:1.0205767E-32)
                r6.P(r10)
                com.apple.android.music.settings2.fragment.AccountSettingsFragment r9 = r9.f49268a
                boolean r10 = r6.C(r9)
                java.lang.Object r11 = r6.A()
                if (r10 != 0) goto L40
                z0.n$a$a r10 = p506z0.InterfaceC6988n.a.f86081a
                if (r11 != r10) goto L49
            L40:
                F7.b r11 = new F7.b
                r10 = 4
                r11.<init>(r9, r10)
                r6.t(r11)
            L49:
                r1 = r11
                oi.a r1 = (p308oi.a) r1
                r6.J()
                r7 = 0
                r8 = 20
                r2 = 0
                r5 = 0
                p014ac.b.a(r0, r1, r2, r3, r5, r6, r7, r8)
            L57:
                kotlin.Unit r9 = kotlin.Unit.f62964a
                return r9
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings2.fragment.AccountSettingsFragment f49269a;

        public b(com.apple.android.music.settings2.fragment.AccountSettingsFragment r1) {
                r0 = this;
                r0.<init>()
                r0.f49269a = r1
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r10, java.lang.Integer r11) {
                r9 = this;
                r6 = r10
                z0.n r6 = (p506z0.InterfaceC6988n) r6
                java.lang.Number r11 = (java.lang.Number) r11
                int r10 = r11.intValue()
                r10 = r10 & 3
                r11 = 2
                if (r10 != r11) goto L19
                boolean r10 = r6.j()
                if (r10 != 0) goto L15
                goto L19
            L15:
                r6.I()
                goto L50
            L19:
                r10 = 2132017813(0x7f140295, float:1.9673915E38)
                java.lang.String r0 = O1.q.s(r6, r10)
                r10 = 173296846(0xa544cce, float:1.0221874E-32)
                r6.P(r10)
                com.apple.android.music.settings2.fragment.AccountSettingsFragment r9 = r9.f49269a
                boolean r10 = r6.C(r9)
                java.lang.Object r11 = r6.A()
                if (r10 != 0) goto L36
                z0.n$a$a r10 = p506z0.InterfaceC6988n.a.f86081a
                if (r11 != r10) goto L40
            L36:
                I.A0 r11 = new I.A0
                r10 = 11
                r11.<init>(r9, r10)
                r6.t(r11)
            L40:
                r1 = r11
                oi.a r1 = (p308oi.a) r1
                r6.J()
                r7 = 0
                r8 = 28
                r2 = 0
                r3 = 0
                r5 = 0
                p014ac.b.a(r0, r1, r2, r3, r5, r6, r7, r8)
            L50:
                kotlin.Unit r9 = kotlin.Unit.f62964a
                return r9
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.fragment.AccountSettingsFragment$onSubscriptionUpgradeFamilyClicked$1$1", f = "AccountSettingsFragment.kt", l = {198}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49270a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings2.fragment.AccountSettingsFragment f49271b;

        public c(com.apple.android.music.settings2.fragment.AccountSettingsFragment r1, kotlin.coroutines.Continuation<? super com.apple.android.music.settings2.fragment.AccountSettingsFragment.c> r2) {
                r0 = this;
                r0.f49271b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.settings2.fragment.AccountSettingsFragment$c r1 = new com.apple.android.music.settings2.fragment.AccountSettingsFragment$c
                com.apple.android.music.settings2.fragment.AccountSettingsFragment r0 = r0.f49271b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.settings2.fragment.AccountSettingsFragment$c r0 = (com.apple.android.music.settings2.fragment.AccountSettingsFragment.c) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                r7 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r7.f49270a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r8)     // Catch: java.lang.Exception -> L78 java.util.concurrent.CancellationException -> L7d
                goto L27
            Ld:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L15:
                p020ai.r.b(r8)
                lb.b r8 = D1.v.e()     // Catch: java.lang.Exception -> L78 java.util.concurrent.CancellationException -> L7d
                r7.f49270a = r2     // Catch: java.lang.Exception -> L78 java.util.concurrent.CancellationException -> L7d
                r1 = 0
                r2 = 3
                java.lang.Object r8 = p243lb.b.b(r8, r1, r7, r2)     // Catch: java.lang.Exception -> L78 java.util.concurrent.CancellationException -> L7d
                if (r8 != r0) goto L27
                return r0
            L27:
                com.apple.android.music.storeapi.model.Bag r8 = (com.apple.android.music.storeapi.model.Bag) r8     // Catch: java.lang.Exception -> L78 java.util.concurrent.CancellationException -> L7d
                com.apple.android.music.settings2.fragment.AccountSettingsFragment r7 = r7.f49271b
                android.content.Context r0 = r7.requireContext()
                java.lang.String r1 = "requireContext(...)"
                kotlin.jvm.internal.l.f(r0, r1)
                com.apple.android.music.utils.J0 r0 = new com.apple.android.music.utils.J0
                r0.<init>()
                java.lang.String r0 = "financeApp"
                java.lang.String r1 = "baseUrl"
                java.lang.String[] r0 = new java.lang.String[]{r0, r1}
                java.lang.String r8 = r8.urlFromPath(r0)
                if (r8 == 0) goto L73
                int r0 = r8.length()
                if (r0 != 0) goto L4e
                goto L73
            L4e:
                java.lang.String r0 = "subscribe-family"
                java.lang.String r8 = r8.concat(r0)
                java.lang.String r0 = "settings"
                android.os.Bundle r3 = com.apple.android.music.utils.J0.f(r8, r0)
                java.lang.String r8 = "fragment_requestcode"
                r0 = 1003(0x3eb, float:1.406E-42)
                r3.putInt(r8, r0)
                O4.w r1 = E1.M.g(r7)
                r2 = 2131364443(0x7f0a0a5b, float:1.8348723E38)
                r5 = 0
                O4.L r4 = r7.f49257b
                r6 = 8
                M9.p.p(r1, r2, r3, r4, r5, r6)
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
            L73:
                int r7 = com.apple.android.music.settings2.fragment.AccountSettingsFragment.f49250U
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
            L78:
                int r7 = com.apple.android.music.settings2.fragment.AccountSettingsFragment.f49250U
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
            L7d:
                r0 = move-exception
                r7 = r0
                int r8 = com.apple.android.music.settings2.fragment.AccountSettingsFragment.f49250U
                throw r7
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<androidx.fragment.app.ComponentCallbacksC2867o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings2.fragment.AccountSettingsFragment f49272a;

        public d(com.apple.android.music.settings2.fragment.AccountSettingsFragment r1) {
                r0 = this;
                r0.f49272a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.fragment.app.ComponentCallbacksC2867o invoke() {
                r0 = this;
                com.apple.android.music.settings2.fragment.AccountSettingsFragment r0 = r0.f49272a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings2.fragment.AccountSettingsFragment.d f49273a;

        public e(com.apple.android.music.settings2.fragment.AccountSettingsFragment.d r1) {
                r0 = this;
                r0.f49273a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
                r0 = this;
                com.apple.android.music.settings2.fragment.AccountSettingsFragment$d r0 = r0.f49273a
                java.lang.Object r0 = r0.invoke()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f49274a;

        public f(p020ai.k r1) {
                r0 = this;
                r0.f49274a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                java.lang.Object r0 = r0.f49274a
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f49275a;

        public g(p020ai.k r1) {
                r0 = this;
                r0.f49275a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r1 = this;
                java.lang.Object r1 = r1.f49275a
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
    public static final class h extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings2.fragment.AccountSettingsFragment f49276a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f49277b;

        public h(com.apple.android.music.settings2.fragment.AccountSettingsFragment r1, p020ai.k r2) {
                r0 = this;
                r0.f49276a = r1
                r0.f49277b = r2
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r2 = this;
                java.lang.Object r0 = r2.f49277b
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
                com.apple.android.music.settings2.fragment.AccountSettingsFragment r2 = r2.f49276a
                androidx.lifecycle.e0$c r2 = r2.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r2, r0)
                return r2
        }
    }

    public AccountSettingsFragment() {
            r11 = this;
            r11.<init>()
            com.apple.android.music.settings2.fragment.AccountSettingsFragment$d r0 = new com.apple.android.music.settings2.fragment.AccountSettingsFragment$d
            r0.<init>(r11)
            ai.m r1 = p020ai.m.NONE
            com.apple.android.music.settings2.fragment.AccountSettingsFragment$e r2 = new com.apple.android.music.settings2.fragment.AccountSettingsFragment$e
            r2.<init>(r0)
            ai.k r0 = p020ai.l.a(r1, r2)
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.settings2.model.AccountSettingsViewModel> r2 = com.apple.android.music.settings2.model.AccountSettingsViewModel.class
            vi.d r1 = r1.b(r2)
            com.apple.android.music.settings2.fragment.AccountSettingsFragment$f r2 = new com.apple.android.music.settings2.fragment.AccountSettingsFragment$f
            r2.<init>(r0)
            com.apple.android.music.settings2.fragment.AccountSettingsFragment$g r3 = new com.apple.android.music.settings2.fragment.AccountSettingsFragment$g
            r3.<init>(r0)
            com.apple.android.music.settings2.fragment.AccountSettingsFragment$h r4 = new com.apple.android.music.settings2.fragment.AccountSettingsFragment$h
            r4.<init>(r11, r0)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r11, r1, r2, r3, r4)
            r11.f49256a = r0
            O4.L r1 = new O4.L
            r5 = 0
            r6 = 0
            r2 = 1
            r3 = 0
            r4 = -1
            r7 = r4
            r8 = r4
            r9 = r4
            r10 = r4
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r11.f49257b = r1
            N5.S r0 = new N5.S
            r1 = 6
            r0.<init>(r11, r1)
            r11.f49258c = r0
            N5.Y r0 = new N5.Y
            r1 = 3
            r0.<init>(r11, r1)
            r11.f49259d = r0
            I.x0 r0 = new I.x0
            r1 = 5
            r0.<init>(r11, r1)
            r11.f49260e = r0
            b7.a r0 = new b7.a
            r1 = 4
            r0.<init>(r11, r1)
            r11.f49261f = r0
            Ck.h0 r0 = new Ck.h0
            r1 = 8
            r0.<init>(r11, r1)
            r11.f49262g = r0
            Q9.f r0 = new Q9.f
            r1 = 7
            r0.<init>(r11, r1)
            r11.f49263h = r0
            X8.t r0 = new X8.t
            r1 = 4
            r0.<init>(r11, r1)
            r11.f49264j = r0
            Yb.a r0 = new Yb.a
            r1 = 2
            r0.<init>(r11, r1)
            r11.f49265k = r0
            N5.P r0 = new N5.P
            r1 = 7
            r0.<init>(r11, r1)
            r11.l = r0
            N5.Q r0 = new N5.Q
            r1 = 6
            r0.<init>(r11, r1)
            r11.f49266x = r0
            N5.T r0 = new N5.T
            r1 = 7
            r0.<init>(r11, r1)
            r11.f49267y = r0
            Fj.m r0 = new Fj.m
            r1 = 8
            r0.<init>(r11, r1)
            r11.f49251H = r0
            Fj.n r0 = new Fj.n
            r1 = 7
            r0.<init>(r11, r1)
            r11.f49252L = r0
            D0.b r0 = new D0.b
            r1 = 6
            r0.<init>(r11, r1)
            r11.f49253M = r0
            Sb.w1 r0 = new Sb.w1
            r0.<init>(r11, r1)
            r11.f49254Q = r0
            I.s0 r0 = new I.s0
            r0.<init>(r11, r1)
            r11.f49255T = r0
            return
    }

    @Override // Yb.f
    public final void PageContent(p506z0.InterfaceC6988n r33, int r34) {
            r32 = this;
            r0 = r32
            r6 = r33
            r1 = -783846460(0xffffffffd14773c4, float:-5.3540045E10)
            r6.P(r1)
            com.apple.android.music.settings2.model.AccountSettingsViewModel r1 = r0.s1()
            Qj.x0 r1 = r1.getPreferencesStateFlow()
            z0.t0 r1 = p333q3.b.c(r1, r6)
            com.apple.android.music.settings2.model.AccountSettingsViewModel r2 = r0.s1()
            Qj.x0 r2 = r2.isLoggedIn()
            z0.t0 r2 = p333q3.b.c(r2, r6)
            com.apple.android.music.settings2.model.AccountSettingsViewModel r3 = r0.s1()
            Qj.x0 r3 = r3.getSocialProfile()
            z0.t0 r3 = p333q3.b.c(r3, r6)
            com.apple.android.music.settings2.model.AccountSettingsViewModel r4 = r0.s1()
            Qj.x0 r4 = r4.getMusicSDKAccessList()
            z0.t0 r4 = p333q3.b.c(r4, r6)
            com.apple.android.music.settings2.model.AccountSettingsViewModel r5 = r0.s1()
            Qj.x0 r5 = r5.getSubscriptionOfferState()
            z0.t0 r5 = p333q3.b.c(r5, r6)
            com.apple.android.music.settings2.model.AccountSettingsViewModel r7 = r0.s1()
            Qj.x0 r7 = r7.isSignOutDialogOpen()
            z0.t0 r13 = p333q3.b.c(r7, r6)
            java.lang.Object r2 = r2.getValue()
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            java.lang.Object r7 = r1.getValue()
            O2.e r7 = (O2.e) r7
            java.lang.Object r4 = r4.getValue()
            java.util.List r4 = (java.util.List) r4
            java.lang.Object r3 = r3.getValue()
            com.apple.android.music.mediaapi.models.PersonalSocialProfile r3 = (com.apple.android.music.mediaapi.models.PersonalSocialProfile) r3
            java.lang.Object r5 = r5.getValue()
            Sa.f0 r5 = (Sa.f0) r5
            r8 = 1475996054(0x57f9e996, float:5.4956328E14)
            r6.P(r8)
            boolean r2 = r6.c(r2)
            boolean r7 = r6.O(r7)
            r2 = r2 | r7
            boolean r4 = r6.O(r4)
            r2 = r2 | r4
            boolean r3 = r6.O(r3)
            r2 = r2 | r3
            boolean r3 = r6.O(r5)
            r2 = r2 | r3
            java.lang.Object r3 = r6.A()
            z0.n$a$a r14 = p506z0.InterfaceC6988n.a.f86081a
            if (r2 != 0) goto La0
            if (r3 != r14) goto L9d
            goto La0
        L9d:
            r34 = r1
            goto Led
        La0:
            com.apple.android.music.settings2.model.AccountSettingsViewModel r15 = r0.s1()
            Sb.w1 r2 = r0.f49254Q
            I.s0 r3 = r0.f49255T
            N5.S r4 = r0.f49258c
            N5.Y r5 = r0.f49259d
            I.x0 r7 = r0.f49260e
            b7.a r8 = r0.f49261f
            Ck.h0 r9 = r0.f49262g
            Q9.f r10 = r0.f49263h
            X8.t r11 = r0.f49264j
            Yb.a r12 = r0.f49265k
            r34 = r1
            N5.P r1 = r0.l
            r24 = r1
            N5.Q r1 = r0.f49266x
            r25 = r1
            N5.T r1 = r0.f49267y
            r26 = r1
            Fj.m r1 = r0.f49251H
            r27 = r1
            Fj.n r1 = r0.f49252L
            r28 = r1
            D0.b r1 = r0.f49253M
            r29 = r1
            r30 = r2
            r31 = r3
            r16 = r4
            r17 = r5
            r18 = r7
            r19 = r8
            r20 = r9
            r21 = r10
            r22 = r11
            r23 = r12
            java.util.List r3 = r15.getPreferenceItems(r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31)
            r6.t(r3)
        Led:
            r1 = r3
            java.util.List r1 = (java.util.List) r1
            r6.J()
            java.lang.Object r2 = r34.getValue()
            r4 = r2
            O2.e r4 = (O2.e) r4
            com.apple.android.music.settings2.model.AccountSettingsViewModel r2 = r0.s1()
            ja.E0 r2 = r2.getSettingsManager()
            r3 = 2132017461(0x7f140135, float:1.9673201E38)
            java.lang.String r5 = O1.q.s(r6, r3)
            r8 = 0
            r9 = 0
            r3 = 0
            r6 = 0
            r7 = 0
            r11 = 0
            r12 = 484(0x1e4, float:6.78E-43)
            r10 = r33
            Sb.C2253o2.a(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            r6 = r10
            java.lang.Object r1 = r13.getValue()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L169
            r1 = 1476046063(0x57faacef, float:5.512413E14)
            r6.P(r1)
            boolean r1 = r6.C(r0)
            java.lang.Object r2 = r6.A()
            if (r1 != 0) goto L135
            if (r2 != r14) goto L13e
        L135:
            I.Q r2 = new I.Q
            r1 = 6
            r2.<init>(r0, r1)
            r6.t(r2)
        L13e:
            oi.a r2 = (p308oi.a) r2
            r6.J()
            com.apple.android.music.settings2.fragment.AccountSettingsFragment$a r1 = new com.apple.android.music.settings2.fragment.AccountSettingsFragment$a
            r1.<init>(r0)
            r3 = -1517928591(0xffffffffa5863f71, float:-2.3288284E-16)
            r4 = 1
            H0.h r1 = H0.i.c(r3, r4, r1, r6)
            com.apple.android.music.settings2.fragment.AccountSettingsFragment$b r3 = new com.apple.android.music.settings2.fragment.AccountSettingsFragment$b
            r3.<init>(r0)
            r0 = 1052430383(0x3ebad02f, float:0.36486956)
            H0.h r3 = H0.i.c(r0, r4, r3, r6)
            H0.h r4 = com.apple.android.music.settings2.fragment.n.f49555a
            H0.h r5 = com.apple.android.music.settings2.fragment.n.f49556b
            r8 = 4
            r0 = r2
            r2 = 0
            r7 = 224304(0x36c30, float:3.14317E-40)
            com.apple.android.music.ui.modal.C4116p.a(r0, r1, r2, r3, r4, r5, r6, r7, r8)
        L169:
            r33.J()
            return
    }

    @Override // com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStart() {
            r0 = this;
            super.onStart()
            com.apple.android.music.settings2.model.AccountSettingsViewModel r0 = r0.s1()
            r0.loadInitialDataIfNeeded()
            return
    }

    public final com.apple.android.music.settings2.model.AccountSettingsViewModel s1() {
            r0 = this;
            androidx.lifecycle.d0 r0 = r0.f49256a
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.settings2.model.AccountSettingsViewModel r0 = (com.apple.android.music.settings2.model.AccountSettingsViewModel) r0
            return r0
    }
}
