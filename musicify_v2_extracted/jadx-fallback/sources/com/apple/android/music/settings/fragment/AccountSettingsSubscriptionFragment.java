package com.apple.android.music.settings.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p020ai.InterfaceC2824d
@kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0002\u0005\u0006B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/apple/android/music/settings/fragment/AccountSettingsSubscriptionFragment;", "Lcom/apple/android/music/commerce/fragments/F;", "LM9/m;", "<init>", "()V", "a", "b", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AccountSettingsSubscriptionFragment extends com.apple.android.music.commerce.fragments.F implements M9.m {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ int f49125j = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f49126b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.apple.android.music.common.views.CustomTextView f49127c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.apple.android.music.common.views.CustomTextView f49128d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.apple.android.music.common.views.NonScrollableListView f49129e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public android.view.View f49130f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM f49131g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public androidx.recyclerview.widget.RecyclerView f49132h;

    /* JADX INFO: compiled from: MusicApp */
    public final class a extends androidx.recyclerview.widget.RecyclerView.D {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public final com.apple.android.music.common.views.CustomTextView f49133u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public final com.apple.android.music.common.views.CustomTextView f49134v;

        public a(android.view.View r3) {
                r2 = this;
                r2.<init>(r3)
                r0 = 2131364567(0x7f0a0ad7, float:1.8348975E38)
                android.view.View r0 = r3.findViewById(r0)
                java.lang.String r1 = "null cannot be cast to non-null type com.apple.android.music.common.views.CustomTextView"
                kotlin.jvm.internal.l.e(r0, r1)
                com.apple.android.music.common.views.CustomTextView r0 = (com.apple.android.music.common.views.CustomTextView) r0
                r2.f49133u = r0
                r0 = 2131364461(0x7f0a0a6d, float:1.834876E38)
                android.view.View r3 = r3.findViewById(r0)
                kotlin.jvm.internal.l.e(r3, r1)
                com.apple.android.music.common.views.CustomTextView r3 = (com.apple.android.music.common.views.CustomTextView) r3
                r2.f49134v = r3
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class b extends androidx.recyclerview.widget.RecyclerView.f<com.apple.android.music.settings.fragment.AccountSettingsSubscriptionFragment.a> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final java.util.List<com.apple.android.music.storeapi.model.responses.subscription.SubscriptionDetail> f49135d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings.fragment.AccountSettingsSubscriptionFragment f49136e;

        public b(com.apple.android.music.settings.fragment.AccountSettingsSubscriptionFragment r1, java.util.List<com.apple.android.music.storeapi.model.responses.subscription.SubscriptionDetail> r2) {
                r0 = this;
                r0.f49136e = r1
                r0.<init>()
                r0.f49135d = r2
                return
        }

        @Override // androidx.recyclerview.widget.RecyclerView.f
        public final int d() {
                r0 = this;
                java.util.List<com.apple.android.music.storeapi.model.responses.subscription.SubscriptionDetail> r0 = r0.f49135d
                int r0 = r0.size()
                return r0
        }

        @Override // androidx.recyclerview.widget.RecyclerView.f
        public final void l(androidx.recyclerview.widget.RecyclerView.D r4, int r5) {
                r3 = this;
                com.apple.android.music.settings.fragment.AccountSettingsSubscriptionFragment$a r4 = (com.apple.android.music.settings.fragment.AccountSettingsSubscriptionFragment.a) r4
                java.util.List<com.apple.android.music.storeapi.model.responses.subscription.SubscriptionDetail> r0 = r3.f49135d
                java.lang.Object r1 = r0.get(r5)
                com.apple.android.music.storeapi.model.responses.subscription.SubscriptionDetail r1 = (com.apple.android.music.storeapi.model.responses.subscription.SubscriptionDetail) r1
                com.apple.android.music.storeapi.model.responses.subscription.Plan r1 = r1.getLatestPlan()
                if (r1 == 0) goto L15
                java.lang.String r1 = r1.getDisplayName()
                goto L16
            L15:
                r1 = 0
            L16:
                com.apple.android.music.common.views.CustomTextView r2 = r4.f49133u
                r2.setText(r1)
                java.lang.Object r0 = r0.get(r5)
                com.apple.android.music.storeapi.model.responses.subscription.SubscriptionDetail r0 = (com.apple.android.music.storeapi.model.responses.subscription.SubscriptionDetail) r0
                java.lang.String r0 = r0.getServiceType()
                com.apple.android.music.common.views.CustomTextView r1 = r4.f49134v
                r1.setText(r0)
                X8.X r0 = new X8.X
                com.apple.android.music.settings.fragment.AccountSettingsSubscriptionFragment r1 = r3.f49136e
                r2 = 1
                r0.<init>(r5, r2, r1, r3)
                android.view.View r3 = r4.f33215a
                r3.setOnClickListener(r0)
                return
        }

        @Override // androidx.recyclerview.widget.RecyclerView.f
        public final androidx.recyclerview.widget.RecyclerView.D n(android.view.ViewGroup r2, int r3) {
                r1 = this;
                android.content.Context r1 = r2.getContext()
                android.view.LayoutInflater r1 = android.view.LayoutInflater.from(r1)
                r3 = 2131559434(0x7f0d040a, float:1.8744212E38)
                r0 = 0
                android.view.View r1 = r1.inflate(r3, r2, r0)
                com.apple.android.music.settings.fragment.AccountSettingsSubscriptionFragment$a r2 = new com.apple.android.music.settings.fragment.AccountSettingsSubscriptionFragment$a
                kotlin.jvm.internal.l.d(r1)
                r2.<init>(r1)
                return r2
        }
    }

    public AccountSettingsSubscriptionFragment() {
            r1 = this;
            r1.<init>()
            java.lang.Class<com.apple.android.music.settings.fragment.AccountSettingsSubscriptionFragment> r0 = com.apple.android.music.settings.fragment.AccountSettingsSubscriptionFragment.class
            java.lang.String r0 = r0.getSimpleName()
            r1.f49126b = r0
            return
    }

    @Override // com.apple.android.music.commerce.fragments.F
    public final com.apple.android.music.common.views.Loader getLoader() {
            r1 = this;
            android.view.View r1 = r1.getView()
            if (r1 == 0) goto L10
            r0 = 2131361955(0x7f0a00a3, float:1.8343677E38)
            android.view.View r1 = r1.findViewById(r0)
            com.apple.android.music.common.views.Loader r1 = (com.apple.android.music.common.views.Loader) r1
            return r1
        L10:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.commerce.fragments.F
    public final void j1() {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.commerce.fragments.F, androidx.fragment.app.ComponentCallbacksC2867o
    public final android.view.View onCreateView(android.view.LayoutInflater r3, android.view.ViewGroup r4, android.os.Bundle r5) {
            r2 = this;
            java.lang.String r4 = "inflater"
            kotlin.jvm.internal.l.g(r3, r4)
            r4 = 2131558438(0x7f0d0026, float:1.8742192E38)
            r5 = 0
            r0 = 0
            android.view.View r3 = r3.inflate(r4, r5, r0)
            r4 = 2131364460(0x7f0a0a6c, float:1.8348758E38)
            android.view.View r4 = r3.findViewById(r4)
            androidx.recyclerview.widget.RecyclerView r4 = (androidx.recyclerview.widget.RecyclerView) r4
            r2.f49132h = r4
            r4 = 2131364458(0x7f0a0a6a, float:1.8348754E38)
            android.view.View r4 = r3.findViewById(r4)
            com.apple.android.music.common.views.CustomTextView r4 = (com.apple.android.music.common.views.CustomTextView) r4
            r2.f49127c = r4
            r4 = 2131364157(0x7f0a093d, float:1.8348143E38)
            android.view.View r4 = r3.findViewById(r4)
            com.apple.android.music.common.views.CustomTextView r4 = (com.apple.android.music.common.views.CustomTextView) r4
            r2.f49128d = r4
            r4 = 2131364455(0x7f0a0a67, float:1.8348748E38)
            android.view.View r4 = r3.findViewById(r4)
            r2.f49130f = r4
            r4 = 2131363571(0x7f0a06f3, float:1.8346955E38)
            android.view.View r4 = r3.findViewById(r4)
            com.apple.android.music.common.views.NonScrollableListView r4 = (com.apple.android.music.common.views.NonScrollableListView) r4
            r2.f49129e = r4
            androidx.fragment.app.t r4 = r2.getActivity()
            java.lang.String r0 = "null cannot be cast to non-null type androidx.lifecycle.ViewModelStoreOwner"
            kotlin.jvm.internal.l.e(r4, r0)
            com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM r4 = Ma.a.C0116a.a(r4)
            r2.f49131g = r4
            if (r4 == 0) goto L5b
            android.os.Bundle r0 = r2.getArguments()
            r4.parseArguments(r0)
        L5b:
            r4 = 1
            r2.showLoader(r4)
            com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM r0 = r2.f49131g
            java.lang.System.identityHashCode(r0)
            java.util.Objects.toString(r0)
            com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM r0 = r2.f49131g
            if (r0 == 0) goto L7c
            java.lang.String r0 = r0.showDetailsForSubscription()
            if (r0 == 0) goto L7c
            com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM r1 = r2.f49131g
            if (r1 == 0) goto L7a
            r1.loadSubscriptionDetails(r0)
            kotlin.Unit r5 = kotlin.Unit.f62964a
        L7a:
            if (r5 != 0) goto Lb1
        L7c:
            com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM r5 = r2.f49131g
            if (r5 == 0) goto L8e
            boolean r5 = r5.isReady()
            if (r5 != r4) goto L8e
            com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM r4 = r2.f49131g
            if (r4 == 0) goto Lb1
            r4.loadSubscriptionData()
            goto Lb1
        L8e:
            com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM r4 = r2.f49131g
            if (r4 == 0) goto L95
            r4.restartService()
        L95:
            com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM r4 = r2.f49131g
            if (r4 == 0) goto Lb1
            androidx.lifecycle.H r4 = r4.getIsReadyLiveData()
            if (r4 == 0) goto Lb1
            androidx.lifecycle.C r5 = r2.getViewLifecycleOwner()
            Sa.L r0 = new Sa.L
            r1 = 6
            r0.<init>(r2, r1)
            com.apple.android.music.settings.fragment.AccountSettingsSubscriptionFragment$sam$androidx_lifecycle_Observer$0 r1 = new com.apple.android.music.settings.fragment.AccountSettingsSubscriptionFragment$sam$androidx_lifecycle_Observer$0
            r1.<init>(r0)
            r4.observe(r5, r1)
        Lb1:
            com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM r4 = r2.f49131g
            if (r4 == 0) goto Lcd
            com.apple.android.music.viewmodel.SingleLiveEventObservable r4 = r4.getSubscriptionsLiveData()
            if (r4 == 0) goto Lcd
            androidx.lifecycle.C r5 = r2.getViewLifecycleOwner()
            Sa.J r0 = new Sa.J
            r1 = 2
            r0.<init>(r2, r1)
            com.apple.android.music.settings.fragment.AccountSettingsSubscriptionFragment$sam$androidx_lifecycle_Observer$0 r1 = new com.apple.android.music.settings.fragment.AccountSettingsSubscriptionFragment$sam$androidx_lifecycle_Observer$0
            r1.<init>(r0)
            r4.observe(r5, r1)
        Lcd:
            com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM r4 = r2.f49131g
            if (r4 == 0) goto Lea
            com.apple.android.music.viewmodel.SingleLiveEventObservable r4 = r4.getSubscriptionDetailLiveData()
            if (r4 == 0) goto Lea
            androidx.lifecycle.C r5 = r2.getViewLifecycleOwner()
            F7.r r0 = new F7.r
            r1 = 10
            r0.<init>(r2, r1)
            com.apple.android.music.settings.fragment.AccountSettingsSubscriptionFragment$sam$androidx_lifecycle_Observer$0 r1 = new com.apple.android.music.settings.fragment.AccountSettingsSubscriptionFragment$sam$androidx_lifecycle_Observer$0
            r1.<init>(r0)
            r4.observe(r5, r1)
        Lea:
            com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM r4 = r2.f49131g
            if (r4 == 0) goto L106
            com.apple.android.music.viewmodel.SingleLiveEventObservable r4 = r4.getStartIntentLiveData()
            if (r4 == 0) goto L106
            androidx.lifecycle.C r5 = r2.getViewLifecycleOwner()
            O.g1 r0 = new O.g1
            r1 = 7
            r0.<init>(r2, r1)
            com.apple.android.music.settings.fragment.AccountSettingsSubscriptionFragment$sam$androidx_lifecycle_Observer$0 r2 = new com.apple.android.music.settings.fragment.AccountSettingsSubscriptionFragment$sam$androidx_lifecycle_Observer$0
            r2.<init>(r0)
            r4.observe(r5, r2)
        L106:
            return r3
    }
}
