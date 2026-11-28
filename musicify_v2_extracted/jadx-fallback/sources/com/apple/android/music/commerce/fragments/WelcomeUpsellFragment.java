package com.apple.android.music.commerce.fragments;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;", "Lcom/apple/android/music/commerce/fragments/p;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class WelcomeUpsellFragment extends com.apple.android.music.commerce.fragments.AbstractC3382p {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final java.lang.String f40184H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final androidx.lifecycle.d0 f40185L;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.apple.android.music.common.views.CustomTextView f40186c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.apple.android.music.common.views.CustomTextView f40187d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.apple.android.music.common.views.CustomTextView f40188e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.apple.android.music.common.views.CustomTextView f40189f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.apple.android.music.common.views.CustomTextButton f40190g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.apple.android.music.common.views.CustomTextView f40191h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public com.apple.android.music.common.views.CustomTextView f40192j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.apple.android.music.common.views.Loader f40193k;
    public com.google.android.material.imageview.ShapeableImageView l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public com.apple.android.music.common.CustomImageView f40194x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public android.widget.ImageView f40195y;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.commerce.fragments.WelcomeUpsellFragment$onCreateView$5", f = "WelcomeUpsellFragment.kt", l = {177}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f40196a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.commerce.fragments.WelcomeUpsellFragment f40197b;

        public a(com.apple.android.music.commerce.fragments.WelcomeUpsellFragment r1, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.fragments.WelcomeUpsellFragment.a> r2) {
                r0 = this;
                r0.f40197b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.commerce.fragments.WelcomeUpsellFragment$a r1 = new com.apple.android.music.commerce.fragments.WelcomeUpsellFragment$a
                com.apple.android.music.commerce.fragments.WelcomeUpsellFragment r0 = r0.f40197b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.commerce.fragments.WelcomeUpsellFragment$a r0 = (com.apple.android.music.commerce.fragments.WelcomeUpsellFragment.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f40196a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r5)
                goto L48
            Ld:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L15:
                p020ai.r.b(r5)
                com.apple.android.music.commerce.fragments.WelcomeUpsellFragment r5 = r4.f40197b
                com.google.android.material.imageview.ShapeableImageView r1 = r5.l
                if (r1 == 0) goto L48
                r4.f40196a = r2
                Nj.l r3 = new Nj.l
                kotlin.coroutines.Continuation r4 = com.apple.android.music.library3.W.c(r4)
                r3.<init>(r2, r4)
                r3.s()
                com.apple.android.music.commerce.fragments.c0 r4 = new com.apple.android.music.commerce.fragments.c0
                r4.<init>(r1, r5)
                com.apple.android.music.commerce.fragments.b0 r5 = new com.apple.android.music.commerce.fragments.b0
                r5.<init>(r1, r4)
                r3.u(r5)
                r1.addOnLayoutChangeListener(r4)
                java.lang.Object r4 = r3.r()
                if (r4 != r0) goto L43
                goto L45
            L43:
                kotlin.Unit r4 = kotlin.Unit.f62964a
            L45:
                if (r4 != r0) goto L48
                return r0
            L48:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.a<androidx.fragment.app.ComponentCallbacksC2867o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.commerce.fragments.WelcomeUpsellFragment f40198a;

        public b(com.apple.android.music.commerce.fragments.WelcomeUpsellFragment r1) {
                r0 = this;
                r0.f40198a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.fragment.app.ComponentCallbacksC2867o invoke() {
                r0 = this;
                com.apple.android.music.commerce.fragments.WelcomeUpsellFragment r0 = r0.f40198a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.commerce.fragments.WelcomeUpsellFragment.b f40199a;

        public c(com.apple.android.music.commerce.fragments.WelcomeUpsellFragment.b r1) {
                r0 = this;
                r0.f40199a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
                r0 = this;
                com.apple.android.music.commerce.fragments.WelcomeUpsellFragment$b r0 = r0.f40199a
                java.lang.Object r0 = r0.invoke()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f40200a;

        public d(p020ai.k r1) {
                r0 = this;
                r0.f40200a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                java.lang.Object r0 = r0.f40200a
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f40201a;

        public e(p020ai.k r1) {
                r0 = this;
                r0.f40201a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r1 = this;
                java.lang.Object r1 = r1.f40201a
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
    public static final class f extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.commerce.fragments.WelcomeUpsellFragment f40202a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f40203b;

        public f(com.apple.android.music.commerce.fragments.WelcomeUpsellFragment r1, p020ai.k r2) {
                r0 = this;
                r0.f40202a = r1
                r0.f40203b = r2
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r2 = this;
                java.lang.Object r0 = r2.f40203b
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
                com.apple.android.music.commerce.fragments.WelcomeUpsellFragment r2 = r2.f40202a
                androidx.lifecycle.e0$c r2 = r2.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r2, r0)
                return r2
        }
    }

    public WelcomeUpsellFragment() {
            r5 = this;
            r5.<init>()
            java.lang.Class<com.apple.android.music.commerce.fragments.WelcomeUpsellFragment> r0 = com.apple.android.music.commerce.fragments.WelcomeUpsellFragment.class
            java.lang.String r0 = r0.getName()
            r5.f40184H = r0
            com.apple.android.music.commerce.fragments.WelcomeUpsellFragment$b r0 = new com.apple.android.music.commerce.fragments.WelcomeUpsellFragment$b
            r0.<init>(r5)
            ai.m r1 = p020ai.m.NONE
            com.apple.android.music.commerce.fragments.WelcomeUpsellFragment$c r2 = new com.apple.android.music.commerce.fragments.WelcomeUpsellFragment$c
            r2.<init>(r0)
            ai.k r0 = p020ai.l.a(r1, r2)
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.commerce.billing.viewmodel.WelcomeUpsellViewModel> r2 = com.apple.android.music.commerce.billing.viewmodel.WelcomeUpsellViewModel.class
            vi.d r1 = r1.b(r2)
            com.apple.android.music.commerce.fragments.WelcomeUpsellFragment$d r2 = new com.apple.android.music.commerce.fragments.WelcomeUpsellFragment$d
            r2.<init>(r0)
            com.apple.android.music.commerce.fragments.WelcomeUpsellFragment$e r3 = new com.apple.android.music.commerce.fragments.WelcomeUpsellFragment$e
            r3.<init>(r0)
            com.apple.android.music.commerce.fragments.WelcomeUpsellFragment$f r4 = new com.apple.android.music.commerce.fragments.WelcomeUpsellFragment$f
            r4.<init>(r5, r0)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r5, r1, r2, r3, r4)
            r5.f40185L = r0
            return
    }

    @Override // com.apple.android.music.commerce.fragments.AbstractC3382p
    public final int e1() {
            r1 = this;
            com.apple.android.music.commerce.billing.viewmodel.WelcomeUpsellViewModel r1 = r1.n1()
            java.lang.String r1 = r1.getPageType()
            java.lang.String r0 = "sdk_upsell"
            boolean r1 = kotlin.jvm.internal.l.c(r1, r0)
            if (r1 == 0) goto L13
            r1 = 1008(0x3f0, float:1.413E-42)
            return r1
        L13:
            r1 = 1007(0x3ef, float:1.411E-42)
            return r1
    }

    @Override // com.apple.android.music.commerce.fragments.AbstractC3382p
    public final com.apple.android.music.common.views.Loader getLoader() {
            r0 = this;
            com.apple.android.music.common.views.Loader r0 = r0.f40193k
            return r0
    }

    @Override // com.apple.android.music.commerce.fragments.AbstractC3382p, N8.q
    public final java.lang.String getMetricPageId() {
            r3 = this;
            com.apple.android.music.commerce.billing.viewmodel.WelcomeUpsellViewModel r0 = r3.n1()
            r0.getPageType()
            com.apple.android.music.commerce.billing.viewmodel.WelcomeUpsellViewModel r0 = r3.n1()
            com.apple.android.music.commerce.model.FuseSkuDetails r0 = r0.getSkuDetailToBuy()
            if (r0 == 0) goto L14
            r0.getId()
        L14:
            com.apple.android.music.commerce.billing.viewmodel.WelcomeUpsellViewModel r0 = r3.n1()
            java.lang.String r0 = r0.getPageType()
            java.lang.String r1 = "contextualUpsell"
            boolean r1 = kotlin.jvm.internal.l.c(r0, r1)
            java.lang.String r2 = ""
            if (r1 == 0) goto L32
            com.apple.android.music.commerce.billing.viewmodel.WelcomeUpsellViewModel r3 = r3.n1()
            java.lang.String r3 = r3.getItemId()
            if (r3 != 0) goto L31
            return r2
        L31:
            return r3
        L32:
            java.lang.String r1 = "student"
            boolean r1 = kotlin.jvm.internal.l.c(r0, r1)
            if (r1 == 0) goto L3d
            java.lang.String r3 = "Student"
            return r3
        L3d:
            java.lang.String r1 = "studentsubscriptionoffers"
            boolean r1 = kotlin.jvm.internal.l.c(r0, r1)
            if (r1 == 0) goto L48
            java.lang.String r3 = "StudentAlmostThere"
            return r3
        L48:
            java.lang.String r1 = "subscribe"
            boolean r1 = kotlin.jvm.internal.l.c(r0, r1)
            if (r1 == 0) goto L53
            java.lang.String r3 = "InitialWelcome"
            return r3
        L53:
            java.lang.String r1 = "sdk_upsell"
            boolean r1 = kotlin.jvm.internal.l.c(r0, r1)
            if (r1 == 0) goto L70
            com.apple.android.music.commerce.billing.viewmodel.WelcomeUpsellViewModel r3 = r3.n1()
            com.apple.android.music.commerce.model.FuseSkuDetails r3 = r3.getSkuDetailToBuy()
            if (r3 == 0) goto L6d
            java.lang.String r3 = r3.getId()
            if (r3 != 0) goto L6c
            goto L6d
        L6c:
            return r3
        L6d:
            java.lang.String r3 = "SDKWelcome"
            return r3
        L70:
            java.lang.String r1 = "sonosauth"
            boolean r1 = kotlin.jvm.internal.l.c(r0, r1)
            if (r1 == 0) goto L7b
            java.lang.String r3 = "Sonos"
            return r3
        L7b:
            java.lang.String r1 = "studentreverification"
            boolean r1 = kotlin.jvm.internal.l.c(r0, r1)
            if (r1 == 0) goto L86
            java.lang.String r3 = "StudentVerification"
            return r3
        L86:
            java.lang.String r1 = com.apple.android.music.utils.J0.f51139a
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto L91
            java.lang.String r3 = "StudentVerified"
            return r3
        L91:
            com.apple.android.music.commerce.billing.viewmodel.WelcomeUpsellViewModel r3 = r3.n1()
            r3.getPageType()
            return r2
    }

    @Override // com.apple.android.music.commerce.fragments.AbstractC3382p, N8.q
    public final java.lang.String getMetricPageType() {
            r1 = this;
            com.apple.android.music.commerce.billing.viewmodel.WelcomeUpsellViewModel r1 = r1.n1()
            java.lang.String r1 = r1.getPageType()
            java.lang.String r0 = com.apple.android.music.utils.J0.f51139a
            boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
            if (r0 != 0) goto L24
            java.lang.String r0 = "studentsubscriptionoffers"
            boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
            if (r0 != 0) goto L24
            java.lang.String r0 = "studentreverification"
            boolean r1 = kotlin.jvm.internal.l.c(r1, r0)
            if (r1 == 0) goto L21
            goto L24
        L21:
            java.lang.String r1 = "Upsell"
            return r1
        L24:
            java.lang.String r1 = "Prompt"
            return r1
    }

    public final com.apple.android.music.commerce.billing.viewmodel.WelcomeUpsellViewModel n1() {
            r0 = this;
            androidx.lifecycle.d0 r0 = r0.f40185L
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.commerce.billing.viewmodel.WelcomeUpsellViewModel r0 = (com.apple.android.music.commerce.billing.viewmodel.WelcomeUpsellViewModel) r0
            return r0
    }

    public abstract void o1();

    @Override // com.apple.android.music.commerce.fragments.AbstractC3382p, androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onActivityCreated(android.os.Bundle r9) {
            r8 = this;
            super.onActivityCreated(r9)
            com.apple.android.music.commerce.billing.viewmodel.WelcomeUpsellViewModel r9 = r8.n1()
            androidx.lifecycle.MutableLiveData r9 = r9.getUIActionLiveData()
            androidx.lifecycle.C r0 = r8.getViewLifecycleOwner()
            com.apple.android.music.commerce.fragments.Y r1 = new com.apple.android.music.commerce.fragments.Y
            r2 = 0
            r1.<init>(r8, r2)
            r9.observe(r0, r1)
            r9 = 0
            r0 = 1
            r8.showLoader(r0, r9)
            lb.b r9 = D1.v.e()
            com.apple.android.music.storeapi.stores.ConfigurationStore r9 = r9.d()
            com.apple.android.music.storeapi.model.BagConfig r9 = r9.lastBagConfig()
            if (r9 == 0) goto L2f
            r8.o1()
            goto L58
        L2f:
            lb.b r9 = D1.v.e()
            com.apple.android.music.storeapi.stores.ConfigurationStore r0 = r9.d()
            androidx.lifecycle.C r9 = r8.getViewLifecycleOwner()
            java.lang.String r1 = "getViewLifecycleOwner(...)"
            kotlin.jvm.internal.l.f(r9, r1)
            androidx.lifecycle.x r1 = E.a.g(r9)
            S.Q r2 = new S.Q
            r9 = 1
            r2.<init>(r8, r9)
            com.apple.android.music.commerce.fragments.Z r3 = new com.apple.android.music.commerce.fragments.Z
            r9 = 0
            r3.<init>(r8, r9)
            r7 = 0
            r4 = 0
            r6 = 8
            com.apple.android.music.storeapi.stores.ConfigurationStore.awaitBagConfigWithTimeout$default(r0, r1, r2, r3, r4, r6, r7)
        L58:
            com.apple.android.music.commerce.billing.viewmodel.WelcomeUpsellViewModel r8 = r8.n1()
            java.lang.String r8 = r8.getPageType()
            java.lang.String r9 = "sdk_upsell"
            boolean r8 = kotlin.jvm.internal.l.c(r8, r9)
            if (r8 == 0) goto L7c
            Qb.a r8 = Qb.a.f15781a
            r8.getClass()
            boolean r8 = Qb.a.h()
            if (r8 == 0) goto L7c
            com.apple.android.music.utils.StoreListener$c r8 = new com.apple.android.music.utils.StoreListener$c
            r9 = 0
            r8.<init>(r9)
            com.apple.android.music.utils.StoreListener.c(r8)
        L7c:
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onActivityResult(int r3, int r4, android.content.Intent r5) {
            r2 = this;
            androidx.fragment.app.o r0 = r2.getTargetFragment()
            androidx.fragment.app.t r1 = r2.getActivity()
            r2.getTargetRequestCode()
            r2.toString()
            java.util.Objects.toString(r0)
            java.util.Objects.toString(r1)
            super.onActivityResult(r3, r4, r5)
            r5 = 37
            if (r3 != r5) goto L2f
            r3 = -1
            if (r4 != r3) goto L2b
            com.apple.android.music.common.views.CustomTextView r3 = r2.f40192j
            if (r3 == 0) goto L27
            r4 = 8
            r3.setVisibility(r4)
        L27:
            r2.k1()
            return
        L2b:
            r3 = 0
            r2.showLoader(r3, r3)
        L2f:
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public android.view.View onCreateView(android.view.LayoutInflater r19, android.view.ViewGroup r20, android.os.Bundle r21) {
            r18 = this;
            r0 = r18
            r1 = r19
            r2 = r20
            java.lang.String r3 = "inflater"
            kotlin.jvm.internal.l.g(r1, r3)
            super.onCreateView(r19, r20, r21)
            com.apple.android.music.commerce.billing.viewmodel.WelcomeUpsellViewModel r3 = r0.n1()
            android.os.Bundle r4 = r0.getArguments()
            r3.parseArguments(r4)
            com.apple.android.music.commerce.billing.viewmodel.WelcomeUpsellViewModel r3 = r0.n1()
            java.lang.String r3 = r3.getPageType()
            java.lang.String r4 = "contextualUpsell"
            boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
            java.lang.String r5 = "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout"
            r6 = 0
            if (r3 == 0) goto L39
            r3 = 2131560373(0x7f0d07b5, float:1.8746116E38)
            android.view.View r1 = r1.inflate(r3, r2, r6)
            kotlin.jvm.internal.l.e(r1, r5)
            androidx.constraintlayout.widget.ConstraintLayout r1 = (androidx.constraintlayout.widget.ConstraintLayout) r1
            goto L45
        L39:
            r3 = 2131560374(0x7f0d07b6, float:1.8746118E38)
            android.view.View r1 = r1.inflate(r3, r2, r6)
            kotlin.jvm.internal.l.e(r1, r5)
            androidx.constraintlayout.widget.ConstraintLayout r1 = (androidx.constraintlayout.widget.ConstraintLayout) r1
        L45:
            r2 = 2131364567(0x7f0a0ad7, float:1.8348975E38)
            android.view.View r2 = r1.findViewById(r2)
            com.apple.android.music.common.views.CustomTextView r2 = (com.apple.android.music.common.views.CustomTextView) r2
            r0.f40188e = r2
            r2 = 2131363702(0x7f0a0776, float:1.834722E38)
            android.view.View r2 = r1.findViewById(r2)
            com.apple.android.music.common.views.CustomTextView r2 = (com.apple.android.music.common.views.CustomTextView) r2
            r0.f40186c = r2
            r2 = 2131362236(0x7f0a01bc, float:1.8344247E38)
            android.view.View r2 = r1.findViewById(r2)
            com.apple.android.music.common.views.CustomTextView r2 = (com.apple.android.music.common.views.CustomTextView) r2
            r0.f40189f = r2
            r2 = 2131363933(0x7f0a085d, float:1.8347689E38)
            android.view.View r2 = r1.findViewById(r2)
            com.apple.android.music.common.views.CustomTextButton r2 = (com.apple.android.music.common.views.CustomTextButton) r2
            r0.f40190g = r2
            r2 = 2131364249(0x7f0a0999, float:1.834833E38)
            android.view.View r2 = r1.findViewById(r2)
            com.apple.android.music.common.views.CustomTextView r2 = (com.apple.android.music.common.views.CustomTextView) r2
            r0.f40191h = r2
            r2 = 2131361955(0x7f0a00a3, float:1.8343677E38)
            android.view.View r2 = r1.findViewById(r2)
            com.apple.android.music.common.views.Loader r2 = (com.apple.android.music.common.views.Loader) r2
            r0.f40193k = r2
            r2 = 2131362809(0x7f0a03f9, float:1.834541E38)
            android.view.View r2 = r1.findViewById(r2)
            com.apple.android.music.common.views.CustomTextView r2 = (com.apple.android.music.common.views.CustomTextView) r2
            r0.f40187d = r2
            r2 = 2131362404(0x7f0a0264, float:1.8344588E38)
            android.view.View r2 = r1.findViewById(r2)
            android.widget.ImageView r2 = (android.widget.ImageView) r2
            r0.f40195y = r2
            r2 = 2131362069(0x7f0a0115, float:1.8343908E38)
            android.view.View r2 = r1.findViewById(r2)
            com.google.android.material.imageview.ShapeableImageView r2 = (com.google.android.material.imageview.ShapeableImageView) r2
            r0.l = r2
            r2 = 2131362484(0x7f0a02b4, float:1.834475E38)
            android.view.View r2 = r1.findViewById(r2)
            com.apple.android.music.common.CustomImageView r2 = (com.apple.android.music.common.CustomImageView) r2
            r0.f40194x = r2
            com.apple.android.music.commerce.billing.viewmodel.WelcomeUpsellViewModel r2 = r0.n1()
            java.lang.String r2 = r2.getPageType()
            boolean r2 = kotlin.jvm.internal.l.c(r2, r4)
            if (r2 == 0) goto Le0
            e9.a r7 = new e9.a
            r7.<init>()
            com.apple.android.music.common.CustomImageView r8 = r0.f40194x
            com.apple.android.music.commerce.billing.viewmodel.WelcomeUpsellViewModel r2 = r0.n1()
            java.lang.String r9 = r2.getArtworkUrl()
            java.lang.Integer r14 = java.lang.Integer.valueOf(r6)
            r13 = 0
            r15 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r16 = 1090519040(0x41000000, float:8.0)
            r17 = 0
            p338q8.G0.m(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
        Le0:
            android.widget.ImageView r2 = r0.f40195y
            if (r2 == 0) goto Led
            com.apple.android.music.commerce.fragments.W r3 = new com.apple.android.music.commerce.fragments.W
            r5 = 0
            r3.<init>(r0, r5)
            r2.setOnClickListener(r3)
        Led:
            r2 = 2131364326(0x7f0a09e6, float:1.8348486E38)
            android.view.View r2 = r1.findViewById(r2)
            com.apple.android.music.common.views.CustomTextView r2 = (com.apple.android.music.common.views.CustomTextView) r2
            r0.f40192j = r2
            boolean r2 = A.b.g()
            if (r2 != 0) goto L12d
            com.apple.android.music.commerce.billing.viewmodel.WelcomeUpsellViewModel r2 = r0.n1()
            java.lang.String r2 = r2.getPageType()
            java.lang.String r3 = "student"
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 != 0) goto L12d
            com.apple.android.music.commerce.billing.viewmodel.WelcomeUpsellViewModel r2 = r0.n1()
            java.lang.String r2 = r2.getPageType()
            java.lang.String r3 = "studentsubscriptionoffers"
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 == 0) goto L11f
            goto L12d
        L11f:
            com.apple.android.music.common.views.CustomTextView r2 = r0.f40192j
            if (r2 == 0) goto L136
            com.apple.android.music.commerce.fragments.X r3 = new com.apple.android.music.commerce.fragments.X
            r5 = 0
            r3.<init>(r5)
            r2.setOnClickListener(r3)
            goto L136
        L12d:
            com.apple.android.music.common.views.CustomTextView r2 = r0.f40192j
            if (r2 == 0) goto L136
            r3 = 8
            r2.setVisibility(r3)
        L136:
            android.content.res.Resources r2 = r0.getResources()
            r3 = 2131034133(0x7f050015, float:1.7678775E38)
            boolean r2 = r2.getBoolean(r3)
            r3 = 0
            if (r2 == 0) goto L208
            android.content.Context r2 = r0.requireContext()
            r5 = 2131232753(0x7f0807f1, float:1.8081624E38)
            android.graphics.drawable.Drawable r2 = r2.getDrawable(r5)
            r1.setBackground(r2)
            r2 = 1098907648(0x41800000, float:16.0)
            android.content.Context r5 = r0.getContext()
            float r2 = com.apple.android.music.utils.f1.b(r2, r5)
            int r2 = (int) r2
            com.apple.android.music.commerce.billing.viewmodel.WelcomeUpsellViewModel r5 = r0.n1()
            java.lang.String r5 = r5.getPageType()
            boolean r4 = kotlin.jvm.internal.l.c(r5, r4)
            if (r4 == 0) goto L1b1
            android.view.ViewGroup$LayoutParams r4 = r1.getLayoutParams()
            boolean r5 = r4 instanceof android.widget.FrameLayout.LayoutParams
            if (r5 == 0) goto L176
            android.widget.FrameLayout$LayoutParams r4 = (android.widget.FrameLayout.LayoutParams) r4
            goto L177
        L176:
            r4 = r3
        L177:
            if (r4 == 0) goto L208
            android.view.ViewGroup$LayoutParams r5 = r1.getLayoutParams()
            boolean r7 = r5 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r7 == 0) goto L184
            android.view.ViewGroup$MarginLayoutParams r5 = (android.view.ViewGroup.MarginLayoutParams) r5
            goto L185
        L184:
            r5 = r3
        L185:
            if (r5 == 0) goto L18a
            int r5 = r5.leftMargin
            goto L18b
        L18a:
            r5 = r6
        L18b:
            android.view.ViewGroup$LayoutParams r7 = r1.getLayoutParams()
            boolean r8 = r7 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r8 == 0) goto L196
            android.view.ViewGroup$MarginLayoutParams r7 = (android.view.ViewGroup.MarginLayoutParams) r7
            goto L197
        L196:
            r7 = r3
        L197:
            if (r7 == 0) goto L19c
            int r7 = r7.rightMargin
            goto L19d
        L19c:
            r7 = r6
        L19d:
            android.view.ViewGroup$LayoutParams r8 = r1.getLayoutParams()
            boolean r9 = r8 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r9 == 0) goto L1a8
            android.view.ViewGroup$MarginLayoutParams r8 = (android.view.ViewGroup.MarginLayoutParams) r8
            goto L1a9
        L1a8:
            r8 = r3
        L1a9:
            if (r8 == 0) goto L1ad
            int r6 = r8.bottomMargin
        L1ad:
            r4.setMargins(r5, r2, r7, r6)
            goto L208
        L1b1:
            r2 = 2131363353(0x7f0a0619, float:1.8346512E38)
            android.view.View r2 = r1.findViewById(r2)
            androidx.constraintlayout.widget.Guideline r2 = (androidx.constraintlayout.widget.Guideline) r2
            if (r2 == 0) goto L208
            android.view.ViewGroup$LayoutParams r4 = r2.getLayoutParams()
            boolean r5 = r4 instanceof androidx.constraintlayout.widget.ConstraintLayout.b
            if (r5 == 0) goto L1c7
            androidx.constraintlayout.widget.ConstraintLayout$b r4 = (androidx.constraintlayout.widget.ConstraintLayout.b) r4
            goto L1c8
        L1c7:
            r4 = r3
        L1c8:
            if (r4 == 0) goto L1cf
            r5 = 1060320051(0x3f333333, float:0.7)
            r4.f30226c = r5
        L1cf:
            r2.setLayoutParams(r4)
            android.content.res.Resources r2 = r0.getResources()
            r4 = 2131166689(0x7f0705e1, float:1.794763E38)
            float r2 = r2.getDimension(r4)
            com.google.android.material.imageview.ShapeableImageView r4 = r0.l
            if (r4 == 0) goto L208
            Bf.j r5 = r4.getShapeAppearanceModel()
            Bf.j$a r5 = r5.g()
            Bf.d r7 = N5.b0.c(r6)
            r5.f1360b = r7
            Bf.j.a.b(r7)
            r5.g(r2)
            Bf.d r6 = N5.b0.c(r6)
            r5.f1359a = r6
            Bf.j.a.b(r6)
            r5.f(r2)
            Bf.j r2 = r5.a()
            r4.setShapeAppearanceModel(r2)
        L208:
            com.apple.android.music.commerce.billing.viewmodel.WelcomeUpsellViewModel r2 = r0.n1()
            androidx.lifecycle.H r2 = r2.getCipEligibleLiveResult()
            androidx.lifecycle.C r4 = r0.getViewLifecycleOwner()
            Sb.p5 r5 = new Sb.p5
            r6 = 2
            r5.<init>(r0, r6)
            com.apple.android.music.commerce.fragments.WelcomeUpsellFragment$sam$androidx_lifecycle_Observer$0 r6 = new com.apple.android.music.commerce.fragments.WelcomeUpsellFragment$sam$androidx_lifecycle_Observer$0
            r6.<init>(r5)
            r2.observe(r4, r6)
            com.apple.android.music.commerce.billing.viewmodel.WelcomeUpsellViewModel r2 = r0.n1()
            u3.a r2 = androidx.lifecycle.c0.a(r2)
            com.apple.android.music.commerce.fragments.WelcomeUpsellFragment$a r4 = new com.apple.android.music.commerce.fragments.WelcomeUpsellFragment$a
            r4.<init>(r0, r3)
            r0 = 3
            Nj.C1699g.c(r2, r3, r3, r4, r0)
            return r1
    }

    @Override // com.apple.android.music.commerce.fragments.AbstractC3382p
    public final void onSignInSuccessful() {
            r1 = this;
            com.apple.android.music.common.views.CustomTextView r1 = r1.f40192j
            if (r1 == 0) goto L9
            r0 = 8
            r1.setVisibility(r0)
        L9:
            return
    }

    public final void p1(com.apple.android.music.commerce.model.FuseSkuDetailsResponse r3) {
            r2 = this;
            java.lang.String r0 = "skuDetailsReponse"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.android.music.commerce.billing.viewmodel.WelcomeUpsellViewModel r0 = r2.n1()
            r0.setData(r3)
            com.apple.android.music.common.views.CustomTextView r3 = r2.f40188e
            if (r3 == 0) goto L1b
            com.apple.android.music.commerce.billing.viewmodel.WelcomeUpsellViewModel r0 = r2.n1()
            java.lang.String r0 = r0.getMainTitle()
            r3.setText(r0)
        L1b:
            com.apple.android.music.common.views.CustomTextView r3 = r2.f40186c
            if (r3 == 0) goto L2a
            com.apple.android.music.commerce.billing.viewmodel.WelcomeUpsellViewModel r0 = r2.n1()
            java.lang.String r0 = r0.getMainDescription()
            r3.setText(r0)
        L2a:
            com.apple.android.music.commerce.billing.viewmodel.WelcomeUpsellViewModel r3 = r2.n1()
            java.lang.String r3 = r3.getCaption()
            if (r3 == 0) goto L53
            com.apple.android.music.common.views.CustomTextView r3 = r2.f40189f
            if (r3 == 0) goto L43
            com.apple.android.music.commerce.billing.viewmodel.WelcomeUpsellViewModel r0 = r2.n1()
            java.lang.String r0 = r0.getCaption()
            r3.setText(r0)
        L43:
            com.apple.android.music.common.views.CustomTextView r3 = r2.f40189f
            if (r3 == 0) goto L5c
            com.apple.android.music.commerce.fragments.a0 r0 = new com.apple.android.music.commerce.fragments.a0
            r1 = r2
            com.apple.android.music.commerce.fragments.GoogleWelcomeUpsellFragment r1 = (com.apple.android.music.commerce.fragments.GoogleWelcomeUpsellFragment) r1
            r0.<init>(r1)
            r3.setOnClickListener(r0)
            goto L5c
        L53:
            com.apple.android.music.common.views.CustomTextView r3 = r2.f40189f
            if (r3 == 0) goto L5c
            r0 = 8
            r3.setVisibility(r0)
        L5c:
            com.apple.android.music.commerce.billing.viewmodel.WelcomeUpsellViewModel r3 = r2.n1()
            java.lang.String r3 = r3.getSecondaryButtonText()
            if (r3 == 0) goto L7d
            com.apple.android.music.common.views.CustomTextView r3 = r2.f40191h
            if (r3 == 0) goto L6e
            r0 = 0
            r3.setVisibility(r0)
        L6e:
            com.apple.android.music.common.views.CustomTextView r3 = r2.f40191h
            if (r3 == 0) goto L7d
            com.apple.android.music.commerce.billing.viewmodel.WelcomeUpsellViewModel r0 = r2.n1()
            java.lang.String r0 = r0.getSecondaryButtonText()
            r3.setText(r0)
        L7d:
            com.apple.android.music.common.views.CustomTextButton r3 = r2.f40190g
            if (r3 == 0) goto L8c
            com.apple.android.music.commerce.billing.viewmodel.WelcomeUpsellViewModel r0 = r2.n1()
            java.lang.String r0 = r0.getButtonText()
            r3.setText(r0)
        L8c:
            com.apple.android.music.common.views.CustomTextView r3 = r2.f40187d
            com.apple.android.music.commerce.billing.viewmodel.WelcomeUpsellViewModel r0 = r2.n1()
            java.lang.String r0 = r0.getFootNotes()
            r2.l1(r3, r0)
            return
    }
}
