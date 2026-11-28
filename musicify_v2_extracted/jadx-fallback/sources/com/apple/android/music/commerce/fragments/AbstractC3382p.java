package com.apple.android.music.commerce.fragments;

/* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/apple/android/music/commerce/fragments/p;", "Landroidx/fragment/app/DialogFragment;", "LN8/q;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class AbstractC3382p extends androidx.fragment.app.DialogFragment implements N8.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f40268a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.lifecycle.d0 f40269b;

    /* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.p$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements androidx.lifecycle.InterfaceC2910h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.commerce.fragments.AbstractC3382p f40270a;

        public a(com.apple.android.music.commerce.fragments.AbstractC3382p r1) {
                r0 = this;
                r0.<init>()
                r0.f40270a = r1
                return
        }

        @Override // androidx.lifecycle.InterfaceC2910h
        public final void onStart(androidx.lifecycle.C r2) {
                r1 = this;
                java.lang.String r0 = "owner"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.android.music.commerce.fragments.p r1 = r1.f40270a
                androidx.lifecycle.d0 r1 = r1.f40269b
                java.lang.Object r1 = r1.getValue()
                com.apple.android.music.commerce.OffersOrStorePageVisibilityViewModel r1 = (com.apple.android.music.commerce.OffersOrStorePageVisibilityViewModel) r1
                r1.onOffersPageStarted()
                return
        }

        @Override // androidx.lifecycle.InterfaceC2910h
        public final void onStop(androidx.lifecycle.C r1) {
                r0 = this;
                com.apple.android.music.commerce.fragments.p r0 = r0.f40270a
                androidx.lifecycle.d0 r0 = r0.f40269b
                java.lang.Object r0 = r0.getValue()
                com.apple.android.music.commerce.OffersOrStorePageVisibilityViewModel r0 = (com.apple.android.music.commerce.OffersOrStorePageVisibilityViewModel) r0
                r0.onOffersPageStopped()
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.p$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends android.text.style.ClickableSpan {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.commerce.fragments.AbstractC3382p f40271a;

        public b(com.apple.android.music.commerce.fragments.AbstractC3382p r1) {
                r0 = this;
                r0.f40271a = r1
                r0.<init>()
                return
        }

        @Override // android.text.style.ClickableSpan
        public final void onClick(android.view.View r8) {
                r7 = this;
                java.lang.String r0 = "widget"
                kotlin.jvm.internal.l.g(r8, r0)
                com.apple.android.music.commerce.fragments.p r7 = r7.f40271a
                com.apple.android.music.utils.i r8 = com.apple.android.music.utils.C4153i.f51285a
                r8.getClass()
                java.util.Locale r8 = java.util.Locale.getDefault()
                java.lang.String r8 = r8.getCountry()
                java.util.Locale r0 = java.util.Locale.getDefault()
                java.lang.String r0 = r0.getLanguage()
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>()
                r1.append(r0)
                java.lang.String r0 = "-"
                r1.append(r0)
                r1.append(r8)
                java.lang.String r0 = r1.toString()
                kotlin.jvm.internal.l.d(r8)
                java.lang.String r1 = "https://www.myunidays.com/{country}/{language}/privacy-policy"
                java.lang.String r2 = "{country}"
                java.lang.String r8 = Gj.w.B(r1, r2, r8)
                java.lang.String r1 = "{language}"
                java.lang.String r8 = Gj.w.B(r8, r1, r0)
                android.content.Context r0 = r7.requireContext()
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r1 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r2 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.NAVIGATE
                java.lang.String r3 = "PrivacyPolicy"
                r4 = 0
                r5 = 0
                r6 = 0
                com.apple.android.music.metrics.b.t(r0, r1, r2, r3, r4, r5, r6)
                android.content.Intent r0 = new android.content.Intent
                java.lang.String r1 = "android.intent.action.VIEW"
                android.net.Uri r8 = android.net.Uri.parse(r8)
                r0.<init>(r1, r8)
                r7.startActivity(r0)
                return
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public final void updateDrawState(android.text.TextPaint r1) {
                r0 = this;
                java.lang.String r0 = "ds"
                kotlin.jvm.internal.l.g(r1, r0)
                r0 = 0
                r1.setUnderlineText(r0)
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.p$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.commerce.fragments.AbstractC3382p f40272a;

        public c(com.apple.android.music.commerce.fragments.AbstractC3382p r1) {
                r0 = this;
                r0.f40272a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                com.apple.android.music.commerce.fragments.p r0 = r0.f40272a
                androidx.fragment.app.t r0 = r0.requireActivity()
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.p$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.commerce.fragments.AbstractC3382p f40273a;

        public d(com.apple.android.music.commerce.fragments.AbstractC3382p r1) {
                r0 = this;
                r0.f40273a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r0 = this;
                com.apple.android.music.commerce.fragments.p r0 = r0.f40273a
                androidx.fragment.app.t r0 = r0.requireActivity()
                s3.a r0 = r0.getDefaultViewModelCreationExtras()
                return r0
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.p$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.commerce.fragments.AbstractC3382p f40274a;

        public e(com.apple.android.music.commerce.fragments.AbstractC3382p r1) {
                r0 = this;
                r0.f40274a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r1 = this;
                com.apple.android.music.commerce.fragments.p r1 = r1.f40274a
                androidx.fragment.app.t r1 = r1.requireActivity()
                androidx.lifecycle.e0$c r1 = r1.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "requireActivity().defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r1, r0)
                return r1
        }
    }

    public AbstractC3382p() {
            r4 = this;
            r4.<init>()
            java.lang.Class<com.apple.android.music.commerce.fragments.p> r0 = com.apple.android.music.commerce.fragments.AbstractC3382p.class
            java.lang.String r0 = r0.getName()
            r4.f40268a = r0
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.commerce.OffersOrStorePageVisibilityViewModel> r1 = com.apple.android.music.commerce.OffersOrStorePageVisibilityViewModel.class
            vi.d r0 = r0.b(r1)
            com.apple.android.music.commerce.fragments.p$c r1 = new com.apple.android.music.commerce.fragments.p$c
            r1.<init>(r4)
            com.apple.android.music.commerce.fragments.p$d r2 = new com.apple.android.music.commerce.fragments.p$d
            r2.<init>(r4)
            com.apple.android.music.commerce.fragments.p$e r3 = new com.apple.android.music.commerce.fragments.p$e
            r3.<init>(r4)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r4, r0, r1, r2, r3)
            r4.f40269b = r0
            return
    }

    public static void d1(com.apple.android.music.commerce.fragments.AbstractC3382p r3, int r4) {
            r0 = r4 & 1
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L8
            r0 = r2
            goto L9
        L8:
            r0 = r1
        L9:
            r4 = r4 & 2
            if (r4 == 0) goto Le
            r1 = r2
        Le:
            r3.j1(r0, r1)
            return
    }

    public static boolean i1(com.apple.android.music.commerce.model.FuseSkuDetailsResponse r2, com.apple.android.music.commerce.model.FuseSkuDetails r3) {
            java.lang.String r0 = "fuseSkuDetailsResponse"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.List r2 = r2.getSkuList()
            if (r2 == 0) goto L31
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Iterator r2 = r2.iterator()
        L11:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L31
            java.lang.Object r0 = r2.next()
            com.apple.android.music.commerce.model.FuseSkuDetails r0 = (com.apple.android.music.commerce.model.FuseSkuDetails) r0
            if (r3 == 0) goto L11
            java.lang.String r1 = r3.getSku()
            if (r1 == 0) goto L11
            java.lang.String r0 = r0.getSku()
            boolean r0 = r1.equals(r0)
            r1 = 1
            if (r0 != r1) goto L11
            return r1
        L31:
            r2 = 0
            return r2
    }

    public int e1() {
            r0 = this;
            r0 = 1007(0x3ef, float:1.411E-42)
            return r0
    }

    public abstract android.content.Intent f1();

    public void g1(int r5, android.os.Bundle r6) {
            r4 = this;
            r0 = 2
            r4.toString()
            r1 = 1
            if (r5 == r1) goto L91
            if (r5 == r0) goto L8d
            r2 = 0
            switch(r5) {
                case 103: goto L89;
                case 104: goto L85;
                case 105: goto Le;
                default: goto Ld;
            }
        Ld:
            goto L84
        Le:
            r4.showLoader(r2, r2)
            java.util.Objects.toString(r6)
            if (r6 == 0) goto L84
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>(r1)
            java.lang.String r1 = "closePageOnCancelDialog"
            boolean r1 = r6.getBoolean(r1, r2)
            r2 = 2132019111(0x7f1407a7, float:1.9676548E38)
            if (r1 == 0) goto L38
            com.apple.android.music.commerce.fragments.b$d r1 = new com.apple.android.music.commerce.fragments.b$d
            java.lang.String r2 = r4.getString(r2)
            Gf.x r3 = new Gf.x
            r3.<init>(r4, r0)
            r1.<init>(r2, r3)
            r5.add(r1)
            goto L45
        L38:
            com.apple.android.music.commerce.fragments.b$d r0 = new com.apple.android.music.commerce.fragments.b$d
            java.lang.String r1 = r4.getString(r2)
            r2 = 0
            r0.<init>(r1, r2)
            r5.add(r0)
        L45:
            com.apple.android.music.commerce.fragments.b$c r0 = new com.apple.android.music.commerce.fragments.b$c
            r0.<init>()
            java.lang.String r1 = "dialog_title"
            java.lang.String r1 = r6.getString(r1)
            if (r1 != 0) goto L62
            android.content.Context r1 = r4.requireContext()
            r2 = 2132018651(0x7f1405db, float:1.9675615E38)
            java.lang.String r1 = r1.getString(r2)
            java.lang.String r2 = "getString(...)"
            kotlin.jvm.internal.l.f(r1, r2)
        L62:
            r0.f40223a = r1
            java.lang.String r1 = "dialog_message"
            java.lang.String r6 = r6.getString(r1)
            r0.f40224b = r6
            r0.f40225c = r5
            com.apple.android.music.commerce.fragments.b r5 = com.apple.android.music.commerce.fragments.C3368b.e1(r0)
            android.content.Context r4 = r4.getContext()
            com.apple.android.music.common.activity.BaseActivity r4 = (com.apple.android.music.common.activity.BaseActivity) r4
            kotlin.jvm.internal.l.d(r4)
            androidx.fragment.app.H r4 = r4.M()
            java.lang.String r6 = "b"
            r5.show(r4, r6)
        L84:
            return
        L85:
            r4.showLoader(r2, r2)
            return
        L89:
            r4.showLoader(r1, r2)
            return
        L8d:
            r4.k1()
            return
        L91:
            r5 = 3
            d1(r4, r5)
            return
    }

    public com.apple.android.music.common.views.Loader getLoader() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // N8.q
    public final N8.d getMetricImpressionLogger() {
            r0 = this;
            N8.d r0 = new N8.d
            r0.<init>()
            return r0
    }

    @Override // N8.q
    public final java.lang.String getMetricPage() {
            r0 = this;
            java.lang.String r0 = ""
            return r0
    }

    @Override // N8.q
    public final java.lang.String getMetricPageContext() {
            r0 = this;
            com.apple.android.music.metrics.b r0 = com.apple.android.music.metrics.b.INSTANCE
            java.lang.String r0 = r0.n()
            return r0
    }

    public java.util.HashMap<java.lang.String, java.lang.Object> getMetricPageDetails() {
            r0 = this;
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            return r0
    }

    public java.lang.String getMetricPageId() {
            r0 = this;
            java.lang.String r0 = ""
            return r0
    }

    @Override // N8.q
    public final java.lang.String getMetricPageSearchTerm() {
            r0 = this;
            java.lang.String r0 = ""
            return r0
    }

    public java.lang.String getMetricPageType() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // N8.q
    public final java.lang.String getMetricPageUrl() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // N8.q
    public final java.lang.String getRefApp() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // N8.q
    public final java.lang.String getRefUrl() {
            r0 = this;
            r0 = 0
            return r0
    }

    public boolean h1(P9.i r1) {
            r0 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.l.g(r1, r0)
            r0 = 1
            return r0
    }

    @Override // N8.q
    public final boolean isMetricEnabled() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // N8.q
    public final boolean isMetricImpressionEnabled() {
            r0 = this;
            r0 = 0
            return r0
    }

    public boolean isPageReadyForMetric() {
            r0 = this;
            r0 = 1
            return r0
    }

    public final void j1(boolean r8, boolean r9) {
            r7 = this;
            if (r8 == 0) goto L14
            android.content.Context r0 = r7.getContext()
            if (r0 == 0) goto L14
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r1 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r2 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.CANCEL
            java.lang.String r3 = "NotNow"
            r4 = 0
            r5 = 0
            r6 = 0
            com.apple.android.music.metrics.b.t(r0, r1, r2, r3, r4, r5, r6)
        L14:
            androidx.fragment.app.G r8 = r7.getParentFragmentManager()
            androidx.fragment.app.Q r8 = r8.f30883c
            java.util.List r8 = r8.f()
            java.lang.String r0 = "getFragments(...)"
            kotlin.jvm.internal.l.f(r8, r0)
            int r1 = r8.size()
            java.util.ListIterator r8 = r8.listIterator(r1)
        L2b:
            boolean r1 = r8.hasPrevious()
            r2 = 0
            if (r1 == 0) goto L46
            java.lang.Object r1 = r8.previous()
            r3 = r1
            androidx.fragment.app.o r3 = (androidx.fragment.app.ComponentCallbacksC2867o) r3
            boolean r4 = r3 instanceof androidx.fragment.app.DialogFragment
            if (r4 == 0) goto L2b
            androidx.fragment.app.DialogFragment r3 = (androidx.fragment.app.DialogFragment) r3
            boolean r3 = r3.isAdded()
            if (r3 == 0) goto L2b
            goto L47
        L46:
            r1 = r2
        L47:
            androidx.fragment.app.o r1 = (androidx.fragment.app.ComponentCallbacksC2867o) r1
            r8 = 0
            if (r1 == 0) goto L51
            if (r1 != r7) goto L4f
            goto L51
        L4f:
            r1 = r8
            goto L52
        L51:
            r1 = 1
        L52:
            r7.toString()
            r7.toString()
            if (r1 == 0) goto Lfb
            android.content.Intent r1 = r7.f1()
            java.util.Objects.toString(r1)
            r7.toString()
            if (r9 == 0) goto L72
            if (r1 != 0) goto L6d
            android.content.Intent r1 = new android.content.Intent
            r1.<init>()
        L6d:
            java.lang.String r3 = "navigate_to_home"
            r1.putExtra(r3, r9)
        L72:
            androidx.fragment.app.t r9 = r7.getActivity()
            androidx.fragment.app.t r3 = r7.getActivity()
            boolean r3 = r3 instanceof com.apple.android.music.commerce.fragments.InterfaceC3369c
            java.util.Objects.toString(r9)
            java.util.Objects.toString(r1)
            androidx.fragment.app.t r9 = r7.getActivity()
            boolean r3 = r9 instanceof com.apple.android.music.commerce.fragments.InterfaceC3369c
            if (r3 == 0) goto L8d
            r2 = r9
            com.apple.android.music.commerce.fragments.c r2 = (com.apple.android.music.commerce.fragments.InterfaceC3369c) r2
        L8d:
            if (r1 == 0) goto Lec
            androidx.fragment.app.G r8 = r7.getParentFragmentManager()
            androidx.fragment.app.Q r8 = r8.f30883c
            java.util.List r8 = r8.f()
            kotlin.jvm.internal.l.f(r8, r0)
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            java.util.Iterator r8 = r8.iterator()
        La7:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto Lb9
            java.lang.Object r0 = r8.next()
            boolean r3 = r0 instanceof com.apple.android.music.commerce.fragments.AbstractC3382p
            if (r3 == 0) goto La7
            r9.add(r0)
            goto La7
        Lb9:
            java.util.Iterator r8 = r9.iterator()
        Lbd:
            boolean r9 = r8.hasNext()
            if (r9 == 0) goto Ld0
            java.lang.Object r9 = r8.next()
            com.apple.android.music.commerce.fragments.p r9 = (com.apple.android.music.commerce.fragments.AbstractC3382p) r9
            java.util.Objects.toString(r9)
            r9.dismissAllowingStateLoss()
            goto Lbd
        Ld0:
            androidx.fragment.app.G r8 = r7.getParentFragmentManager()
            boolean r8 = r8.Q()
            if (r8 != 0) goto Le1
            androidx.fragment.app.G r8 = r7.getParentFragmentManager()
            r8.B()
        Le1:
            if (r2 == 0) goto Leb
            int r7 = r7.e1()
            r8 = -1
            r2.f(r7, r8, r1)
        Leb:
            return
        Lec:
            if (r2 == 0) goto Lfe
            int r9 = r7.e1()
            android.content.Intent r0 = new android.content.Intent
            r0.<init>()
            r2.f(r9, r8, r0)
            goto Lfe
        Lfb:
            r7.toString()
        Lfe:
            boolean r8 = r7.isRemoving()
            if (r8 != 0) goto L11a
            boolean r8 = r7.isDetached()
            if (r8 != 0) goto L11a
            boolean r8 = r7.isAdded()
            if (r8 == 0) goto L11a
            android.view.View r8 = r7.getView()
            if (r8 != 0) goto L117
            goto L11a
        L117:
            r7.dismissAllowingStateLoss()
        L11a:
            return
    }

    public abstract void k1();

    public final void l1(com.apple.android.music.common.views.CustomTextView r7, java.lang.String r8) {
            r6 = this;
            if (r8 == 0) goto L5e
            android.content.res.Resources r0 = r6.getResources()
            r1 = 2132020086(0x7f140b76, float:1.9678525E38)
            java.lang.String r0 = r0.getString(r1)
            java.lang.String r1 = "getString(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            android.text.style.ForegroundColorSpan r1 = new android.text.style.ForegroundColorSpan
            android.content.Context r2 = r6.requireContext()
            r3 = 2131099777(0x7f060081, float:1.7811917E38)
            int r2 = r2.getColor(r3)
            r1.<init>(r2)
            com.apple.android.music.commerce.fragments.p$b r2 = new com.apple.android.music.commerce.fragments.p$b
            r2.<init>(r6)
            android.text.SpannableStringBuilder r6 = new android.text.SpannableStringBuilder
            r6.<init>(r8)
            android.text.SpannableString r6 = android.text.SpannableString.valueOf(r6)
            r8 = 0
            r3 = 1
            int r3 = Gj.A.L(r6, r0, r8, r3)
            if (r3 < 0) goto L4a
            int r4 = r0.length()
            int r4 = r4 + r3
            r5 = 17
            r6.setSpan(r1, r3, r4, r5)
            int r0 = r0.length()
            int r0 = r0 + r3
            r6.setSpan(r2, r3, r0, r5)
        L4a:
            if (r7 == 0) goto L4f
            r7.setText(r6)
        L4f:
            if (r7 == 0) goto L58
            android.text.method.MovementMethod r6 = android.text.method.LinkMovementMethod.getInstance()
            r7.setMovementMethod(r6)
        L58:
            if (r7 == 0) goto L65
            r7.setVisibility(r8)
            return
        L5e:
            if (r7 == 0) goto L65
            r6 = 8
            r7.setVisibility(r6)
        L65:
            return
    }

    public final void m1(androidx.fragment.app.ActivityC2871t r5) {
            r4 = this;
            androidx.fragment.app.t r0 = r4.getActivity()
            boolean r1 = r0 instanceof p212k.d
            if (r1 == 0) goto Lb
            k.d r0 = (p212k.d) r0
            goto Lc
        Lb:
            r0 = 0
        Lc:
            java.util.Objects.toString(r0)
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 3
            r0.<init>(r1)
            com.apple.android.music.commerce.fragments.b$d r1 = new com.apple.android.music.commerce.fragments.b$d
            r2 = 2132017390(0x7f1400ee, float:1.9673057E38)
            java.lang.String r2 = r5.getString(r2)
            com.apple.android.music.commerce.fragments.m r3 = new com.apple.android.music.commerce.fragments.m
            r3.<init>(r4)
            r1.<init>(r2, r3)
            r0.add(r1)
            boolean r4 = r5 instanceof com.apple.android.music.common.activity.BaseActivity
            if (r4 == 0) goto L4c
            r4 = r5
            com.apple.android.music.common.activity.BaseActivity r4 = (com.apple.android.music.common.activity.BaseActivity) r4
            com.apple.android.music.commerce.fragments.b$c r1 = new com.apple.android.music.commerce.fragments.b$c
            r1.<init>()
            r2 = 2132019105(0x7f1407a1, float:1.9676535E38)
            java.lang.String r5 = r5.getString(r2)
            r1.f40223a = r5
            r1.f40225c = r0
            r5 = 1
            r1.f40226d = r5
            com.apple.android.music.commerce.fragments.b$e r5 = com.apple.android.music.commerce.fragments.C3368b.e.VERTICAL
            if (r5 == 0) goto L49
            r1.f40228f = r5
        L49:
            r4.l0(r1)
        L4c:
            return
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public void onActivityCreated(android.os.Bundle r3) {
            r2 = this;
            super.onActivityCreated(r3)
            r2.toString()
            com.apple.android.music.viewmodel.SingleLiveEventObservable<com.apple.android.music.utils.StoreListener$a> r3 = com.apple.android.music.utils.StoreListener.f51176f
            if (r3 == 0) goto L16
            androidx.lifecycle.C r0 = r2.getViewLifecycleOwner()
            com.apple.android.music.commerce.fragments.l r1 = new com.apple.android.music.commerce.fragments.l
            r1.<init>(r2)
            r3.observe(r0, r1)
        L16:
            return
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(android.os.Bundle r2) {
            r1 = this;
            super.onCreate(r2)
            r2 = 0
            r0 = 2132082719(0x7f15001f, float:1.980556E38)
            r1.setStyle(r2, r0)
            androidx.lifecycle.u r2 = r1.getLifecycle()
            com.apple.android.music.commerce.fragments.p$a r0 = new com.apple.android.music.commerce.fragments.p$a
            r0.<init>(r1)
            r2.a(r0)
            return
    }

    public void onSignInSuccessful() {
            r0 = this;
            return
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStart() {
            r4 = this;
            super.onStart()
            android.app.Dialog r0 = r4.getDialog()
            if (r0 == 0) goto L4d
            android.view.Window r0 = r0.getWindow()
            if (r0 == 0) goto L4d
            r1 = 2132082717(0x7f15001d, float:1.9805556E38)
            r0.setWindowAnimations(r1)
            android.content.res.Resources r1 = r4.getResources()
            r2 = 2131034133(0x7f050015, float:1.7678775E38)
            boolean r1 = r1.getBoolean(r2)
            if (r1 == 0) goto L4d
            r1 = 2131165466(0x7f07011a, float:1.794515E38)
            android.content.res.Resources r2 = r4.getResources()     // Catch: android.content.res.Resources.NotFoundException -> L2e
            int r1 = r2.getDimensionPixelSize(r1)     // Catch: android.content.res.Resources.NotFoundException -> L2e
            goto L36
        L2e:
            android.content.res.Resources r2 = r4.getResources()
            int r1 = r2.getInteger(r1)
        L36:
            r2 = 2131165465(0x7f070119, float:1.7945148E38)
            android.content.res.Resources r3 = r4.getResources()     // Catch: android.content.res.Resources.NotFoundException -> L42
            int r2 = r3.getDimensionPixelSize(r2)     // Catch: android.content.res.Resources.NotFoundException -> L42
            goto L4a
        L42:
            android.content.res.Resources r3 = r4.getResources()
            int r2 = r3.getInteger(r2)
        L4a:
            r0.setLayout(r1, r2)
        L4d:
            android.app.Dialog r4 = r4.getDialog()
            if (r4 == 0) goto L57
            r0 = 0
            r4.setCanceledOnTouchOutside(r0)
        L57:
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(android.view.View r2, android.os.Bundle r3) {
            r1 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r2, r0)
            super.onViewCreated(r2, r3)
            androidx.lifecycle.x r2 = E.a.g(r1)
            com.apple.android.music.commerce.fragments.n r3 = new com.apple.android.music.commerce.fragments.n
            r0 = 0
            r3.<init>(r1, r0)
            r1 = 3
            Nj.C1699g.c(r2, r0, r0, r3, r1)
            return
    }

    public final void showLoader(boolean r3, boolean r4) {
            r2 = this;
            com.apple.android.music.common.views.Loader r0 = r2.getLoader()
            if (r0 == 0) goto L28
            boolean r1 = r2.isRemoving()
            if (r1 != 0) goto L28
            boolean r1 = r2.isDetached()
            if (r1 != 0) goto L28
            boolean r1 = r2.isAdded()
            if (r1 == 0) goto L28
            android.view.View r2 = r2.getView()
            if (r2 != 0) goto L1f
            goto L28
        L1f:
            if (r3 == 0) goto L25
            r0.e(r4)
            return
        L25:
            r0.b()
        L28:
            return
    }
}
