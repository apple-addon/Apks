package com.apple.android.music.commerce.fragments;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/commerce/fragments/PlayBillingFragment;", "Lcom/apple/android/music/commerce/fragments/p;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlayBillingFragment extends com.apple.android.music.commerce.fragments.AbstractC3382p {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f40116c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.lifecycle.d0 f40117d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.apple.android.music.common.views.Loader f40118e;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.commerce.fragments.PlayBillingFragment f40119a;

        public a(com.apple.android.music.commerce.fragments.PlayBillingFragment r1) {
                r0 = this;
                r0.f40119a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                com.apple.android.music.commerce.fragments.PlayBillingFragment r0 = r0.f40119a
                androidx.fragment.app.t r0 = r0.requireActivity()
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.commerce.fragments.PlayBillingFragment f40120a;

        public b(com.apple.android.music.commerce.fragments.PlayBillingFragment r1) {
                r0 = this;
                r0.f40120a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r0 = this;
                com.apple.android.music.commerce.fragments.PlayBillingFragment r0 = r0.f40120a
                androidx.fragment.app.t r0 = r0.requireActivity()
                s3.a r0 = r0.getDefaultViewModelCreationExtras()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.commerce.fragments.PlayBillingFragment f40121a;

        public c(com.apple.android.music.commerce.fragments.PlayBillingFragment r1) {
                r0 = this;
                r0.f40121a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r1 = this;
                com.apple.android.music.commerce.fragments.PlayBillingFragment r1 = r1.f40121a
                androidx.fragment.app.t r1 = r1.requireActivity()
                androidx.lifecycle.e0$c r1 = r1.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "requireActivity().defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r1, r0)
                return r1
        }
    }

    public PlayBillingFragment() {
            r4 = this;
            r4.<init>()
            java.lang.Class<com.apple.android.music.commerce.fragments.PlayBillingFragment> r0 = com.apple.android.music.commerce.fragments.PlayBillingFragment.class
            java.lang.String r0 = r0.getName()
            r4.f40116c = r0
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel> r1 = com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel.class
            vi.d r0 = r0.b(r1)
            com.apple.android.music.commerce.fragments.PlayBillingFragment$a r1 = new com.apple.android.music.commerce.fragments.PlayBillingFragment$a
            r1.<init>(r4)
            com.apple.android.music.commerce.fragments.PlayBillingFragment$b r2 = new com.apple.android.music.commerce.fragments.PlayBillingFragment$b
            r2.<init>(r4)
            com.apple.android.music.commerce.fragments.PlayBillingFragment$c r3 = new com.apple.android.music.commerce.fragments.PlayBillingFragment$c
            r3.<init>(r4)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r4, r0, r1, r2, r3)
            r4.f40117d = r0
            return
    }

    @Override // com.apple.android.music.commerce.fragments.AbstractC3382p
    public final android.content.Intent f1() {
            r1 = this;
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r0 = r1.n1()
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r1 = r1.n1()
            com.apple.android.music.commerce.model.FuseSkuDetails r1 = r1.getSelectedOffer()
            android.content.Intent r1 = r0.getResultIntent(r1)
            return r1
    }

    @Override // com.apple.android.music.commerce.fragments.AbstractC3382p
    public final void g1(int r3, android.os.Bundle r4) {
            r2 = this;
            r2.toString()
            r0 = 105(0x69, float:1.47E-43)
            if (r3 != r0) goto L13
            if (r4 == 0) goto Lf
            java.lang.String r0 = "closePageOnCancelDialog"
            r1 = 1
            r4.putBoolean(r0, r1)
        Lf:
            super.g1(r3, r4)
            return
        L13:
            super.g1(r3, r4)
            return
    }

    @Override // com.apple.android.music.commerce.fragments.AbstractC3382p
    public final com.apple.android.music.common.views.Loader getLoader() {
            r0 = this;
            com.apple.android.music.common.views.Loader r0 = r0.f40118e
            return r0
    }

    @Override // com.apple.android.music.commerce.fragments.AbstractC3382p
    public final boolean h1(P9.i r2) {
            r1 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r0 = r1.n1()
            r0.getPurchaseSuccessful()
            boolean r2 = r2.f15357b
            if (r2 != 0) goto L1c
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r1 = r1.n1()
            boolean r1 = r1.getPurchaseSuccessful()
            if (r1 != 0) goto L1c
            r1 = 1
            return r1
        L1c:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.commerce.fragments.AbstractC3382p
    public final void k1() {
            r0 = this;
            return
    }

    public final com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel n1() {
            r0 = this;
            androidx.lifecycle.d0 r0 = r0.f40117d
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r0 = (com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel) r0
            return r0
    }

    public final void o1() {
            r3 = this;
            android.os.Bundle r0 = r3.getArguments()
            r1 = 0
            if (r0 == 0) goto L11
            java.lang.String r2 = "skip_offers_call"
            boolean r0 = r0.getBoolean(r2)
            r2 = 1
            if (r0 != r2) goto L11
            r1 = r2
        L11:
            android.os.Bundle r0 = r3.getArguments()
            if (r0 == 0) goto L1e
            java.lang.String r2 = "sku_to_buy"
            java.lang.String r0 = r0.getString(r2)
            goto L1f
        L1e:
            r0 = 0
        L1f:
            if (r1 == 0) goto L2b
            if (r0 == 0) goto L2b
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r3 = r3.n1()
            r3.getOffersToDetailsWithSkuId(r0)
            return
        L2b:
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r3 = r3.n1()
            r3.getOffersToDisplay()
            return
    }

    @Override // com.apple.android.music.commerce.fragments.AbstractC3382p, androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onActivityCreated(android.os.Bundle r4) {
            r3 = this;
            super.onActivityCreated(r4)
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r4 = r3.n1()
            androidx.lifecycle.MutableLiveData r4 = r4.getSkuDetailsLiveData()
            androidx.lifecycle.C r0 = r3.getViewLifecycleOwner()
            java.lang.String r1 = "getViewLifecycleOwner(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            Ba.X r1 = new Ba.X
            r2 = 4
            r1.<init>(r3, r2)
            com.apple.android.music.utils.ExtensionsKt.t(r4, r0, r1)
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r4 = r3.n1()
            boolean r4 = r4.isServiceStarted()
            r0 = 0
            r1 = 1
            r3.showLoader(r1, r0)
            if (r4 == 0) goto L30
            r3.o1()
            goto L45
        L30:
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r4 = r3.n1()
            androidx.lifecycle.MutableLiveData r4 = r4.getIsReadyLiveData()
            androidx.lifecycle.C r0 = r3.getViewLifecycleOwner()
            com.apple.android.music.commerce.fragments.v r1 = new com.apple.android.music.commerce.fragments.v
            r2 = 0
            r1.<init>(r3, r2)
            r4.observe(r0, r1)
        L45:
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r4 = r3.n1()
            androidx.lifecycle.MutableLiveData r4 = r4.getPageAction()
            androidx.lifecycle.C r0 = r3.getViewLifecycleOwner()
            com.apple.android.music.commerce.fragments.w r1 = new com.apple.android.music.commerce.fragments.w
            r1.<init>(r3)
            r4.observe(r0, r1)
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r4 = r3.n1()
            androidx.lifecycle.MutableLiveData r4 = r4.getPurchaseResultLiveData()
            androidx.lifecycle.C r0 = r3.getViewLifecycleOwner()
            com.apple.android.music.commerce.fragments.x r1 = new com.apple.android.music.commerce.fragments.x
            r1.<init>(r3)
            r4.observe(r0, r1)
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final android.view.View onCreateView(android.view.LayoutInflater r2, android.view.ViewGroup r3, android.os.Bundle r4) {
            r1 = this;
            java.lang.String r0 = "inflater"
            kotlin.jvm.internal.l.g(r2, r0)
            super.onCreateView(r2, r3, r4)
            r4 = 2131558487(0x7f0d0057, float:1.8742291E38)
            r0 = 0
            android.view.View r2 = r2.inflate(r4, r3, r0)
            r3 = 2131361955(0x7f0a00a3, float:1.8343677E38)
            android.view.View r3 = r2.findViewById(r3)
            com.apple.android.music.common.views.Loader r3 = (com.apple.android.music.common.views.Loader) r3
            r1.f40118e = r3
            return r2
    }
}
