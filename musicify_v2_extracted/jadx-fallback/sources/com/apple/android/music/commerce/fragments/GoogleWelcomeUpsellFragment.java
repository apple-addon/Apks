package com.apple.android.music.commerce.fragments;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/commerce/fragments/GoogleWelcomeUpsellFragment;", "Lcom/apple/android/music/commerce/fragments/WelcomeUpsellFragment;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GoogleWelcomeUpsellFragment extends com.apple.android.music.commerce.fragments.WelcomeUpsellFragment {

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final java.lang.String f40071M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public com.apple.android.music.common.views.CustomTextButton f40072Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public com.apple.android.music.common.views.CustomTextView f40073T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final androidx.lifecycle.d0 f40074U;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.commerce.fragments.GoogleWelcomeUpsellFragment f40075a;

        public a(com.apple.android.music.commerce.fragments.GoogleWelcomeUpsellFragment r1) {
                r0 = this;
                r0.f40075a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                com.apple.android.music.commerce.fragments.GoogleWelcomeUpsellFragment r0 = r0.f40075a
                androidx.fragment.app.t r0 = r0.requireActivity()
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.commerce.fragments.GoogleWelcomeUpsellFragment f40076a;

        public b(com.apple.android.music.commerce.fragments.GoogleWelcomeUpsellFragment r1) {
                r0 = this;
                r0.f40076a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r0 = this;
                com.apple.android.music.commerce.fragments.GoogleWelcomeUpsellFragment r0 = r0.f40076a
                androidx.fragment.app.t r0 = r0.requireActivity()
                s3.a r0 = r0.getDefaultViewModelCreationExtras()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.commerce.fragments.GoogleWelcomeUpsellFragment f40077a;

        public c(com.apple.android.music.commerce.fragments.GoogleWelcomeUpsellFragment r1) {
                r0 = this;
                r0.f40077a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r1 = this;
                com.apple.android.music.commerce.fragments.GoogleWelcomeUpsellFragment r1 = r1.f40077a
                androidx.fragment.app.t r1 = r1.requireActivity()
                androidx.lifecycle.e0$c r1 = r1.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "requireActivity().defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r1, r0)
                return r1
        }
    }

    public GoogleWelcomeUpsellFragment() {
            r4 = this;
            r4.<init>()
            java.lang.Class<com.apple.android.music.commerce.fragments.GoogleWelcomeUpsellFragment> r0 = com.apple.android.music.commerce.fragments.GoogleWelcomeUpsellFragment.class
            java.lang.String r0 = r0.getName()
            r4.f40071M = r0
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel> r1 = com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel.class
            vi.d r0 = r0.b(r1)
            com.apple.android.music.commerce.fragments.GoogleWelcomeUpsellFragment$a r1 = new com.apple.android.music.commerce.fragments.GoogleWelcomeUpsellFragment$a
            r1.<init>(r4)
            com.apple.android.music.commerce.fragments.GoogleWelcomeUpsellFragment$b r2 = new com.apple.android.music.commerce.fragments.GoogleWelcomeUpsellFragment$b
            r2.<init>(r4)
            com.apple.android.music.commerce.fragments.GoogleWelcomeUpsellFragment$c r3 = new com.apple.android.music.commerce.fragments.GoogleWelcomeUpsellFragment$c
            r3.<init>(r4)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r4, r0, r1, r2, r3)
            r4.f40074U = r0
            return
    }

    @Override // com.apple.android.music.commerce.fragments.AbstractC3382p
    public final android.content.Intent f1() {
            r3 = this;
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r0 = r3.q1()
            com.apple.android.music.commerce.billing.viewmodel.WelcomeUpsellViewModel r1 = r3.n1()
            com.apple.android.music.commerce.model.FuseSkuDetails r1 = r1.getSkuDetailToBuy()
            android.content.Intent r0 = r0.getResultIntent(r1)
            com.apple.android.music.commerce.billing.viewmodel.WelcomeUpsellViewModel r1 = r3.n1()
            java.lang.String r1 = r1.getPageType()
            java.lang.String r2 = "sdk_upsell"
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            if (r1 == 0) goto L43
            if (r0 != 0) goto L2d
            android.content.Intent r0 = new android.content.Intent
            r0.<init>()
            android.os.Bundle r1 = new android.os.Bundle
            r1.<init>()
            goto L31
        L2d:
            android.os.Bundle r1 = r0.getExtras()
        L31:
            if (r1 == 0) goto L43
            com.apple.android.music.commerce.billing.viewmodel.WelcomeUpsellViewModel r3 = r3.n1()
            java.util.HashMap r3 = r3.getParams()
            java.lang.String r2 = "intent_key_bundle_extra"
            r1.putSerializable(r2, r3)
            r0.putExtras(r1)
        L43:
            return r0
    }

    @Override // com.apple.android.music.commerce.fragments.AbstractC3382p
    public final boolean h1(P9.i r2) {
            r1 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.l.g(r2, r0)
            boolean r2 = r2.f15357b
            if (r2 != 0) goto L16
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r1 = r1.q1()
            boolean r1 = r1.getPurchaseSuccessful()
            if (r1 == 0) goto L14
            goto L16
        L14:
            r1 = 1
            return r1
        L16:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.commerce.fragments.AbstractC3382p
    public final void k1() {
            r2 = this;
            com.apple.android.music.commerce.billing.viewmodel.WelcomeUpsellViewModel r0 = r2.n1()
            r0.getPageType()
            Qb.a r0 = Qb.a.f15781a
            r0.getClass()
            Qb.a.h()
            com.apple.android.music.commerce.billing.viewmodel.WelcomeUpsellViewModel r0 = r2.n1()
            java.lang.String r0 = r0.getPageType()
            java.lang.String r1 = "studentsubscriptionoffers"
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto L25
            boolean r0 = Qb.a.h()
            if (r0 != 0) goto L35
        L25:
            com.apple.android.music.commerce.billing.viewmodel.WelcomeUpsellViewModel r0 = r2.n1()
            java.lang.String r0 = r0.getPageType()
            java.lang.String r1 = "studentreverification"
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto L3a
        L35:
            r0 = 3
            com.apple.android.music.commerce.fragments.AbstractC3382p.d1(r2, r0)
            return
        L3a:
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r2 = r2.q1()
            r2.getOffersToDisplay()
            return
    }

    @Override // com.apple.android.music.commerce.fragments.WelcomeUpsellFragment
    public final void o1() {
            r4 = this;
            r0 = 0
            com.apple.android.music.commerce.billing.viewmodel.WelcomeUpsellViewModel r1 = r4.n1()
            java.lang.String r1 = r1.getPageType()
            java.lang.String r2 = com.apple.android.music.utils.J0.f51139a
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            if (r1 == 0) goto L28
            com.apple.android.music.commerce.billing.viewmodel.WelcomeUpsellViewModel r0 = r4.n1()
            u3.a r0 = androidx.lifecycle.c0.a(r0)
            Xj.c r1 = Nj.Y.f13596a
            Xj.b r1 = Xj.b.f26480b
            com.apple.android.music.commerce.fragments.j r2 = new com.apple.android.music.commerce.fragments.j
            r3 = 0
            r2.<init>(r4, r3)
            r4 = 2
            Nj.C1699g.c(r0, r1, r3, r2, r4)
            return
        L28:
            r1 = 1
            r4.showLoader(r1, r1)
            com.apple.android.music.common.views.CustomTextButton r2 = r4.f40072Q
            if (r2 == 0) goto L33
            r2.setEnabled(r0)
        L33:
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r2 = r4.q1()
            boolean r2 = r2.isServiceStarted()
            r4.toString()
            if (r2 == 0) goto L4a
            r4.r1()
            com.apple.android.music.common.views.CustomTextButton r2 = r4.f40072Q
            if (r2 == 0) goto L4a
            r2.setEnabled(r1)
        L4a:
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r1 = r4.q1()
            androidx.lifecycle.MutableLiveData r1 = r1.getIsReadyLiveData()
            androidx.lifecycle.C r2 = r4.getViewLifecycleOwner()
            com.apple.android.music.commerce.fragments.d r3 = new com.apple.android.music.commerce.fragments.d
            r3.<init>(r4, r0)
            r1.observe(r2, r3)
            return
    }

    @Override // com.apple.android.music.commerce.fragments.WelcomeUpsellFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final android.view.View onCreateView(android.view.LayoutInflater r2, android.view.ViewGroup r3, android.os.Bundle r4) {
            r1 = this;
            java.lang.String r0 = "inflater"
            kotlin.jvm.internal.l.g(r2, r0)
            android.view.View r2 = super.onCreateView(r2, r3, r4)
            r3 = 2131363933(0x7f0a085d, float:1.8347689E38)
            android.view.View r3 = r2.findViewById(r3)
            com.apple.android.music.common.views.CustomTextButton r3 = (com.apple.android.music.common.views.CustomTextButton) r3
            r1.f40072Q = r3
            r3 = 2131364249(0x7f0a0999, float:1.834833E38)
            android.view.View r3 = r2.findViewById(r3)
            com.apple.android.music.common.views.CustomTextView r3 = (com.apple.android.music.common.views.CustomTextView) r3
            r1.f40073T = r3
            return r2
    }

    public final com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel q1() {
            r0 = this;
            androidx.lifecycle.d0 r0 = r0.f40074U
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r0 = (com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel) r0
            return r0
    }

    public final void r1() {
            r4 = this;
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r0 = r4.q1()
            androidx.lifecycle.MutableLiveData r0 = r0.getSkuDetailsLiveData()
            androidx.lifecycle.C r1 = r4.getViewLifecycleOwner()
            S.M0 r2 = new S.M0
            r3 = 6
            r2.<init>(r4, r3)
            com.apple.android.music.commerce.fragments.GoogleWelcomeUpsellFragment$sam$androidx_lifecycle_Observer$0 r3 = new com.apple.android.music.commerce.fragments.GoogleWelcomeUpsellFragment$sam$androidx_lifecycle_Observer$0
            r3.<init>(r2)
            r0.observe(r1, r3)
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r0 = r4.q1()
            r0.getOffersToDisplay()
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r0 = r4.q1()
            androidx.lifecycle.MutableLiveData r0 = r0.getPageAction()
            androidx.lifecycle.C r1 = r4.getViewLifecycleOwner()
            com.apple.android.music.commerce.fragments.e r2 = new com.apple.android.music.commerce.fragments.e
            r3 = 0
            r2.<init>(r4, r3)
            r0.observe(r1, r2)
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r0 = r4.q1()
            androidx.lifecycle.MutableLiveData r0 = r0.getPurchaseResultLiveData()
            androidx.lifecycle.C r1 = r4.getViewLifecycleOwner()
            com.apple.android.music.commerce.fragments.f r2 = new com.apple.android.music.commerce.fragments.f
            r2.<init>(r4)
            r0.observe(r1, r2)
            return
    }

    public final void s1(com.apple.android.music.commerce.model.FuseSkuDetailsResponse r13) {
            r12 = this;
            r0 = 1
            r1 = 0
            r12.showLoader(r0, r1)
            com.apple.android.music.commerce.billing.viewmodel.WelcomeUpsellViewModel r2 = r12.n1()
            java.lang.String r2 = r2.getPageType()
            java.lang.String r3 = "student"
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            r3 = 3
            if (r2 == 0) goto L5a
            com.apple.android.music.commerce.billing.viewmodel.WelcomeUpsellViewModel r13 = r12.n1()
            java.lang.String r13 = r13.getStudentVerificationUrl()
            if (r13 == 0) goto L12e
            android.net.Uri r13 = android.net.Uri.parse(r13)
            android.net.Uri$Builder r13 = r13.buildUpon()
            java.lang.String r0 = "urlset"
            java.lang.String r1 = "studentsubscriptionoffers"
            android.net.Uri$Builder r13 = r13.appendQueryParameter(r0, r1)
            android.net.Uri r13 = r13.build()
            java.lang.String r0 = "build(...)"
            kotlin.jvm.internal.l.f(r13, r0)
            android.content.Intent r0 = new android.content.Intent
            java.lang.String r1 = "android.intent.action.VIEW"
            r0.<init>(r1, r13)
            r13.toString()
            android.content.Context r4 = r12.requireContext()
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r5 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r6 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.NAVIGATE
            java.lang.String r7 = "VerifyEligibility"
            r8 = 0
            r9 = 0
            r10 = 0
            com.apple.android.music.metrics.b.t(r4, r5, r6, r7, r8, r9, r10)
            r12.startActivity(r0)
            com.apple.android.music.commerce.fragments.AbstractC3382p.d1(r12, r3)
            return
        L5a:
            boolean r2 = A.b.g()
            r4 = 0
            if (r2 == 0) goto L12f
            com.apple.android.music.commerce.billing.viewmodel.WelcomeUpsellViewModel r0 = r12.n1()
            com.apple.android.music.commerce.model.FuseSkuDetails r0 = r0.getSkuDetailToBuy()
            java.util.Objects.toString(r0)
            com.apple.android.music.commerce.billing.viewmodel.WelcomeUpsellViewModel r0 = r12.n1()
            java.lang.String r0 = r0.getPageType()
            java.lang.String r2 = "studentreverification"
            boolean r0 = kotlin.jvm.internal.l.c(r0, r2)
            if (r0 == 0) goto La3
            com.apple.android.music.commerce.billing.viewmodel.WelcomeUpsellViewModel r0 = r12.n1()
            boolean r0 = r0.getNoLongerStudentFlow()
            if (r0 != 0) goto La3
            androidx.lifecycle.x r13 = E.a.g(r12)
            com.apple.android.music.commerce.fragments.k r0 = new com.apple.android.music.commerce.fragments.k
            r0.<init>(r12, r4)
            Nj.C1699g.c(r13, r4, r4, r0, r3)
            android.content.Context r5 = r12.requireContext()
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r6 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r7 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.NAVIGATE
            java.lang.String r8 = "VerifyEligibility"
            r9 = 0
            r10 = 0
            r11 = 0
            com.apple.android.music.metrics.b.t(r5, r6, r7, r8, r9, r10, r11)
            return
        La3:
            com.apple.android.music.commerce.billing.viewmodel.WelcomeUpsellViewModel r0 = r12.n1()
            com.apple.android.music.commerce.model.FuseSkuDetails r0 = r0.getSkuDetailToBuy()
            if (r0 == 0) goto L12e
            com.apple.android.music.commerce.billing.viewmodel.WelcomeUpsellViewModel r0 = r12.n1()
            com.apple.android.music.commerce.model.FuseSkuDetails r0 = r0.getSkuDetailToBuy()
            boolean r13 = com.apple.android.music.commerce.fragments.AbstractC3382p.i1(r13, r0)
            java.lang.String r0 = "requireActivity(...)"
            if (r13 == 0) goto Ldb
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r13 = r12.q1()
            androidx.fragment.app.t r1 = r12.requireActivity()
            kotlin.jvm.internal.l.f(r1, r0)
            com.apple.android.music.commerce.billing.viewmodel.WelcomeUpsellViewModel r0 = r12.n1()
            com.apple.android.music.commerce.model.FuseSkuDetails r0 = r0.getSkuDetailToBuy()
            kotlin.jvm.internal.l.d(r0)
            android.os.Bundle r2 = r12.getArguments()
            r13.launchBillingFlow(r1, r0, r2)
            goto Lec
        Ldb:
            androidx.fragment.app.t r13 = r12.requireActivity()
            kotlin.jvm.internal.l.f(r13, r0)
            r12.m1(r13)
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r13 = r12.q1()
            r13.setContinuePurchaseAfterAuth(r1)
        Lec:
            java.util.HashMap r11 = new java.util.HashMap
            r11.<init>()
            com.apple.android.music.commerce.billing.viewmodel.WelcomeUpsellViewModel r13 = r12.n1()
            com.apple.android.music.commerce.model.FuseSkuDetails r13 = r13.getSkuDetailToBuy()
            if (r13 == 0) goto L101
            java.lang.String r13 = r13.getBuyParams()
            if (r13 != 0) goto L103
        L101:
            java.lang.String r13 = ""
        L103:
            java.lang.String r0 = "buyParams"
            r11.put(r0, r13)
            com.apple.android.music.commerce.billing.viewmodel.WelcomeUpsellViewModel r13 = r12.n1()
            com.apple.android.music.commerce.model.FuseSkuDetails r13 = r13.getSkuDetailToBuy()
            if (r13 == 0) goto L116
            com.apple.android.music.commerce.model.OfferType r4 = r13.getOfferType()
        L116:
            com.apple.android.music.commerce.model.OfferType r13 = com.apple.android.music.commerce.model.OfferType.FREE_TRIAL
            if (r4 != r13) goto L11e
            java.lang.String r13 = "TryItFree"
        L11c:
            r8 = r13
            goto L121
        L11e:
            java.lang.String r13 = "SubscribeNow"
            goto L11c
        L121:
            android.content.Context r5 = r12.requireContext()
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r6 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r7 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.BUY
            r9 = 0
            r10 = 0
            com.apple.android.music.metrics.b.t(r5, r6, r7, r8, r9, r10, r11)
        L12e:
            return
        L12f:
            com.apple.android.music.utils.StoreListener$c r13 = new com.apple.android.music.utils.StoreListener$c
            r13.<init>(r4)
            com.apple.android.music.utils.StoreListener.c(r13)
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r13 = r12.q1()
            r13.setContinuePurchaseAfterAuth(r0)
            android.content.Context r1 = r12.requireContext()
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r2 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r3 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.BUY
            java.lang.String r4 = "TryItFree"
            r5 = 0
            r6 = 0
            r7 = 0
            com.apple.android.music.metrics.b.t(r1, r2, r3, r4, r5, r6, r7)
            return
    }
}
