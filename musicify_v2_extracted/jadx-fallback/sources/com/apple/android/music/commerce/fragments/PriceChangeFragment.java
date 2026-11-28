package com.apple.android.music.commerce.fragments;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/commerce/fragments/PriceChangeFragment;", "Lcom/apple/android/music/commerce/fragments/p;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PriceChangeFragment extends com.apple.android.music.commerce.fragments.AbstractC3382p {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f40122c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.lifecycle.d0 f40123d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.apple.android.music.common.views.Loader f40124e;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.commerce.fragments.PriceChangeFragment f40125a;

        public a(com.apple.android.music.commerce.fragments.PriceChangeFragment r1) {
                r0 = this;
                r0.f40125a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                com.apple.android.music.commerce.fragments.PriceChangeFragment r0 = r0.f40125a
                androidx.fragment.app.t r0 = r0.requireActivity()
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.commerce.fragments.PriceChangeFragment f40126a;

        public b(com.apple.android.music.commerce.fragments.PriceChangeFragment r1) {
                r0 = this;
                r0.f40126a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r0 = this;
                com.apple.android.music.commerce.fragments.PriceChangeFragment r0 = r0.f40126a
                androidx.fragment.app.t r0 = r0.requireActivity()
                s3.a r0 = r0.getDefaultViewModelCreationExtras()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.commerce.fragments.PriceChangeFragment f40127a;

        public c(com.apple.android.music.commerce.fragments.PriceChangeFragment r1) {
                r0 = this;
                r0.f40127a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r1 = this;
                com.apple.android.music.commerce.fragments.PriceChangeFragment r1 = r1.f40127a
                androidx.fragment.app.t r1 = r1.requireActivity()
                androidx.lifecycle.e0$c r1 = r1.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "requireActivity().defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r1, r0)
                return r1
        }
    }

    public PriceChangeFragment() {
            r4 = this;
            r4.<init>()
            java.lang.String r0 = "PriceChangeFragment"
            r4.f40122c = r0
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel> r1 = com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel.class
            vi.d r0 = r0.b(r1)
            com.apple.android.music.commerce.fragments.PriceChangeFragment$a r1 = new com.apple.android.music.commerce.fragments.PriceChangeFragment$a
            r1.<init>(r4)
            com.apple.android.music.commerce.fragments.PriceChangeFragment$b r2 = new com.apple.android.music.commerce.fragments.PriceChangeFragment$b
            r2.<init>(r4)
            com.apple.android.music.commerce.fragments.PriceChangeFragment$c r3 = new com.apple.android.music.commerce.fragments.PriceChangeFragment$c
            r3.<init>(r4)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r4, r0, r1, r2, r3)
            r4.f40123d = r0
            return
    }

    @Override // com.apple.android.music.commerce.fragments.AbstractC3382p
    public final android.content.Intent f1() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.commerce.fragments.AbstractC3382p
    public final void g1(int r5, android.os.Bundle r6) {
            r4 = this;
            r0 = 1
            r4.toString()
            r1 = 105(0x69, float:1.47E-43)
            if (r5 != r1) goto L70
            if (r6 == 0) goto L11
            java.lang.String r1 = "price_change_sku"
            java.lang.String r1 = r6.getString(r1)
            goto L12
        L11:
            r1 = 0
        L12:
            if (r1 == 0) goto L65
            java.util.ArrayList r5 = new java.util.ArrayList
            r6 = 2
            r5.<init>(r6)
            com.apple.android.music.commerce.fragments.b$d r6 = new com.apple.android.music.commerce.fragments.b$d
            r2 = 2132017813(0x7f140295, float:1.9673915E38)
            java.lang.String r2 = r4.getString(r2)
            com.apple.android.music.collection.mediaapi.fragment.Q r3 = new com.apple.android.music.collection.mediaapi.fragment.Q
            r3.<init>(r4, r0)
            r6.<init>(r2, r3)
            r5.add(r6)
            com.apple.android.music.commerce.fragments.b$d r6 = new com.apple.android.music.commerce.fragments.b$d
            r0 = 2132019232(0x7f140820, float:1.9676793E38)
            java.lang.String r0 = r4.getString(r0)
            com.apple.android.music.commerce.fragments.B r2 = new com.apple.android.music.commerce.fragments.B
            r2.<init>(r4, r1)
            r6.<init>(r0, r2)
            com.apple.android.music.commerce.fragments.b$c r6 = I6.P.d(r5, r6)
            r0 = 2132019233(0x7f140821, float:1.9676795E38)
            java.lang.String r0 = r4.getString(r0)
            r6.f40223a = r0
            r0 = 2132019231(0x7f14081f, float:1.9676791E38)
            java.lang.String r0 = r4.getString(r0)
            r6.f40224b = r0
            r6.f40225c = r5
            com.apple.android.music.commerce.fragments.b r5 = com.apple.android.music.commerce.fragments.C3368b.e1(r6)
            androidx.fragment.app.G r4 = r4.getChildFragmentManager()
            java.lang.String r6 = "b"
            r5.show(r4, r6)
            return
        L65:
            if (r6 == 0) goto L6c
            java.lang.String r1 = "closePageOnCancelDialog"
            r6.putBoolean(r1, r0)
        L6c:
            super.g1(r5, r6)
            return
        L70:
            super.g1(r5, r6)
            return
    }

    @Override // com.apple.android.music.commerce.fragments.AbstractC3382p
    public final com.apple.android.music.common.views.Loader getLoader() {
            r0 = this;
            com.apple.android.music.common.views.Loader r0 = r0.f40124e
            return r0
    }

    @Override // com.apple.android.music.commerce.fragments.AbstractC3382p
    public final void k1() {
            r0 = this;
            return
    }

    public final com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel n1() {
            r0 = this;
            androidx.lifecycle.d0 r0 = r0.f40123d
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r0 = (com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel) r0
            return r0
    }

    @Override // com.apple.android.music.commerce.fragments.AbstractC3382p, androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onActivityCreated(android.os.Bundle r4) {
            r3 = this;
            super.onActivityCreated(r4)
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r4 = r3.n1()
            boolean r4 = r4.isServiceStarted()
            if (r4 == 0) goto L18
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r4 = r3.n1()
            android.os.Bundle r0 = r3.getArguments()
            r4.launchPCFlow(r0)
        L18:
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r4 = r3.n1()
            androidx.lifecycle.MutableLiveData r4 = r4.getIsReadyLiveData()
            androidx.lifecycle.C r0 = r3.getViewLifecycleOwner()
            com.apple.android.music.commerce.fragments.y r1 = new com.apple.android.music.commerce.fragments.y
            r1.<init>(r3)
            r4.observe(r0, r1)
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r4 = r3.n1()
            androidx.lifecycle.MutableLiveData r4 = r4.getPageAction()
            androidx.lifecycle.C r0 = r3.getViewLifecycleOwner()
            com.apple.android.music.commerce.fragments.z r1 = new com.apple.android.music.commerce.fragments.z
            r1.<init>(r3)
            r4.observe(r0, r1)
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r4 = r3.n1()
            androidx.lifecycle.MutableLiveData r4 = r4.getPCResultLiveData()
            androidx.lifecycle.C r0 = r3.getViewLifecycleOwner()
            com.apple.android.music.commerce.fragments.A r1 = new com.apple.android.music.commerce.fragments.A
            r2 = 0
            r1.<init>(r3, r2)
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
            r1.f40124e = r3
            return r2
    }
}
