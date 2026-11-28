package com.apple.android.music.commerce.fragments;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p020ai.InterfaceC2824d
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/commerce/fragments/AccountCreationFragment;", "Lcom/apple/android/music/commerce/fragments/StorePageFragment;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AccountCreationFragment extends com.apple.android.music.commerce.fragments.StorePageFragment {

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public static final /* synthetic */ int f40047Q = 0;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final androidx.lifecycle.d0 f40048M;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.a<androidx.fragment.app.ComponentCallbacksC2867o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.commerce.fragments.AccountCreationFragment f40049a;

        public a(com.apple.android.music.commerce.fragments.AccountCreationFragment r1) {
                r0 = this;
                r0.f40049a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.fragment.app.ComponentCallbacksC2867o invoke() {
                r0 = this;
                com.apple.android.music.commerce.fragments.AccountCreationFragment r0 = r0.f40049a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.commerce.fragments.AccountCreationFragment.a f40050a;

        public b(com.apple.android.music.commerce.fragments.AccountCreationFragment.a r1) {
                r0 = this;
                r0.f40050a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
                r0 = this;
                com.apple.android.music.commerce.fragments.AccountCreationFragment$a r0 = r0.f40050a
                java.lang.Object r0 = r0.invoke()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f40051a;

        public c(p020ai.k r1) {
                r0 = this;
                r0.f40051a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                java.lang.Object r0 = r0.f40051a
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f40052a;

        public d(p020ai.k r1) {
                r0 = this;
                r0.f40052a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r1 = this;
                java.lang.Object r1 = r1.f40052a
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
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.commerce.fragments.AccountCreationFragment f40053a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f40054b;

        public e(com.apple.android.music.commerce.fragments.AccountCreationFragment r1, p020ai.k r2) {
                r0 = this;
                r0.f40053a = r1
                r0.f40054b = r2
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r2 = this;
                java.lang.Object r0 = r2.f40054b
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
                com.apple.android.music.commerce.fragments.AccountCreationFragment r2 = r2.f40053a
                androidx.lifecycle.e0$c r2 = r2.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r2, r0)
                return r2
        }
    }

    public AccountCreationFragment() {
            r5 = this;
            r5.<init>()
            com.apple.android.music.commerce.fragments.AccountCreationFragment$a r0 = new com.apple.android.music.commerce.fragments.AccountCreationFragment$a
            r0.<init>(r5)
            ai.m r1 = p020ai.m.NONE
            com.apple.android.music.commerce.fragments.AccountCreationFragment$b r2 = new com.apple.android.music.commerce.fragments.AccountCreationFragment$b
            r2.<init>(r0)
            ai.k r0 = p020ai.l.a(r1, r2)
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.commerce.AccountCreationWebViewModel> r2 = com.apple.android.music.commerce.AccountCreationWebViewModel.class
            vi.d r1 = r1.b(r2)
            com.apple.android.music.commerce.fragments.AccountCreationFragment$c r2 = new com.apple.android.music.commerce.fragments.AccountCreationFragment$c
            r2.<init>(r0)
            com.apple.android.music.commerce.fragments.AccountCreationFragment$d r3 = new com.apple.android.music.commerce.fragments.AccountCreationFragment$d
            r3.<init>(r0)
            com.apple.android.music.commerce.fragments.AccountCreationFragment$e r4 = new com.apple.android.music.commerce.fragments.AccountCreationFragment$e
            r4.<init>(r5, r0)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r5, r1, r2, r3, r4)
            r5.f40048M = r0
            return
    }

    @Override // com.apple.android.music.commerce.fragments.StorePageFragment
    public final com.apple.android.music.commerce.WebViewModel A1() {
            r0 = this;
            androidx.lifecycle.d0 r0 = r0.f40048M
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.commerce.AccountCreationWebViewModel r0 = (com.apple.android.music.commerce.AccountCreationWebViewModel) r0
            return r0
    }

    @Override // com.apple.android.music.commerce.fragments.StorePageFragment
    public final void C1(java.lang.Throwable r1) {
            r0 = this;
            boolean r1 = r1 instanceof android.accounts.NetworkErrorException
            if (r1 == 0) goto L8
            r1 = 0
            r0.showLoader(r1)
        L8:
            return
    }

    @Override // com.apple.android.music.commerce.fragments.StorePageFragment
    public final void D1(com.apple.android.music.storeapi.modelprivate.Response r5) {
            r4 = this;
            r0 = 0
            if (r5 == 0) goto L3f
            java.lang.String r1 = r5.getRequestUrl()
            com.apple.android.music.commerce.WebViewModel r2 = r4.A1()
            r2.setUrl(r1)
            java.lang.String r1 = r5.contentType()
            com.apple.android.music.commerce.WebViewModel r2 = r4.A1()
            r2.getUrl()
            com.apple.android.music.commerce.WebViewModel r2 = r4.A1()
            com.apple.android.music.commerce.WebViewModel r3 = r4.A1()
            java.lang.String r3 = r3.getUrl()
            r2.setUrl(r3)
            if (r1 == 0) goto L37
            java.lang.String r2 = "text/html"
            boolean r0 = Gj.A.F(r1, r2, r0)
            r1 = 1
            if (r0 != r1) goto L37
            r4.H1(r5)
            return
        L37:
            com.apple.android.music.commerce.WebViewModel r4 = r4.A1()
            r4.getUrl()
            return
        L3f:
            r5 = 0
            r4.O1(r0, r5)
            return
    }

    @Override // com.apple.android.music.commerce.fragments.StorePageFragment
    public final boolean G1() {
            r0 = this;
            r0.toString()
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.commerce.fragments.F
    public final void e1() {
            r1 = this;
            android.app.Dialog r1 = r1.getDialog()
            if (r1 == 0) goto Lb
            android.view.Window r1 = r1.getWindow()
            goto Lc
        Lb:
            r1 = 0
        Lc:
            if (r1 == 0) goto L12
            r0 = -1
            r1.setLayout(r0, r0)
        L12:
            return
    }

    @Override // com.apple.android.music.commerce.fragments.StorePageFragment, com.apple.android.music.commerce.fragments.F
    public final void f1() {
            r11 = this;
            android.app.Dialog r0 = r11.getDialog()
            if (r0 == 0) goto Lc
            android.view.Window r0 = r0.getWindow()
        La:
            r5 = r0
            goto Le
        Lc:
            r0 = 0
            goto La
        Le:
            android.content.res.Resources r0 = r11.getResources()
            java.lang.String r1 = "getResources(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            r1 = 2131165470(0x7f07011e, float:1.7945158E38)
            float r1 = r0.getDimension(r1)
            int r6 = (int) r1
            android.util.DisplayMetrics r1 = r0.getDisplayMetrics()
            int r3 = r1.heightPixels
            android.util.DisplayMetrics r1 = r0.getDisplayMetrics()
            int r1 = r1.widthPixels
            androidx.fragment.app.t r2 = r11.getActivity()
            int r2 = com.apple.android.music.utils.f1.i(r2)
            if (r2 != 0) goto L3e
            android.util.DisplayMetrics r2 = r0.getDisplayMetrics()
            float r2 = r2.density
            int r2 = (int) r2
            int r2 = r2 * 21
        L3e:
            r4 = 2131165467(0x7f07011b, float:1.7945152E38)
            float r0 = r0.getDimension(r4)
            int r0 = (int) r0
            int r2 = r2 * 2
            int r2 = r3 - r2
            double r7 = (double) r2
            double r9 = (double) r0
            double r7 = java.lang.Math.min(r7, r9)
            int r4 = (int) r7
            if (r3 >= r1) goto L70
            if (r5 == 0) goto L6a
            android.view.View r0 = r5.getDecorView()
            if (r0 == 0) goto L6a
            android.view.ViewTreeObserver r0 = r0.getViewTreeObserver()
            if (r0 == 0) goto L6a
            com.apple.android.music.commerce.fragments.a r1 = new com.apple.android.music.commerce.fragments.a
            r2 = r11
            r1.<init>(r2, r3, r4, r5, r6)
            r0.addOnGlobalLayoutListener(r1)
        L6a:
            if (r5 == 0) goto L7c
            r5.setLayout(r6, r4)
            return
        L70:
            if (r5 == 0) goto L75
            r5.setLayout(r6, r4)
        L75:
            if (r5 == 0) goto L7c
            r11 = 17
            r5.setGravity(r11)
        L7c:
            return
    }

    @Override // com.apple.android.music.commerce.fragments.StorePageFragment, com.apple.android.music.commerce.fragments.F
    public final void g1(com.apple.android.music.storeapi.model.Error r1) {
            r0 = this;
            super.g1(r1)
            r1 = 0
            r0.showLoader(r1)
            return
    }

    @Override // com.apple.android.music.commerce.fragments.StorePageFragment
    public final void n1(java.lang.String r7, java.lang.String r8, boolean r9) {
            r6 = this;
            r3 = 0
            r5 = 0
            r2 = 1
            r0 = r6
            r1 = r7
            r4 = r8
            r0.N1(r1, r2, r3, r4, r5)
            androidx.fragment.app.o r6 = r0.getParentFragment()
            boolean r7 = r6 instanceof com.apple.android.music.collection.fragment.DialogHostFragment
            if (r7 == 0) goto L14
            com.apple.android.music.collection.fragment.DialogHostFragment r6 = (com.apple.android.music.collection.fragment.DialogHostFragment) r6
            goto L15
        L14:
            r6 = 0
        L15:
            if (r6 == 0) goto L1a
            r6.dismiss()
        L1a:
            return
    }

    @Override // com.apple.android.music.commerce.fragments.StorePageFragment, com.apple.android.music.commerce.fragments.F, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onActivityResult(int r2, int r3, android.content.Intent r4) {
            r1 = this;
            r0 = 1006(0x3ee, float:1.41E-42)
            if (r2 != r0) goto L45
            r2 = -1
            if (r3 != r2) goto L44
            r2 = 0
            if (r4 == 0) goto L11
            java.lang.String r3 = "javascript_callback"
            java.lang.String r3 = r4.getStringExtra(r3)
            goto L12
        L11:
            r3 = r2
        L12:
            if (r4 == 0) goto L18
            android.net.Uri r2 = r4.getData()
        L18:
            if (r4 == 0) goto L1f
            java.lang.String r0 = "javascript_url_tag"
            r4.getStringExtra(r0)
        L1f:
            java.util.Objects.toString(r2)
            if (r3 == 0) goto L44
            if (r2 == 0) goto L44
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r0 = "javascript:"
            r4.<init>(r0)
            r4.append(r3)
            java.lang.String r3 = "('"
            r4.append(r3)
            r4.append(r2)
            java.lang.String r2 = "');"
            r4.append(r2)
            java.lang.String r2 = r4.toString()
            r1.M1(r2)
        L44:
            return
        L45:
            super.onActivityResult(r2, r3, r4)
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    @p020ai.InterfaceC2824d
    public final boolean onOptionsItemSelected(android.view.MenuItem r7) {
            r6 = this;
            java.lang.String r0 = "item"
            kotlin.jvm.internal.l.g(r7, r0)
            int r0 = r7.getItemId()
            r1 = 16908332(0x102002c, float:2.3877352E-38)
            if (r0 == r1) goto L1d
            int r0 = r7.getItemId()
            r1 = 2131363434(0x7f0a066a, float:1.8346677E38)
            if (r0 != r1) goto L18
            goto L1d
        L18:
            boolean r6 = super.onOptionsItemSelected(r7)
            return r6
        L1d:
            java.util.ArrayList r7 = new java.util.ArrayList
            r0 = 1
            r7.<init>(r0)
            com.apple.android.music.commerce.fragments.b$d r1 = new com.apple.android.music.commerce.fragments.b$d
            r2 = 2132017799(0x7f140287, float:1.9673887E38)
            java.lang.String r2 = r6.getString(r2)
            r3 = 0
            r1.<init>(r2, r3)
            r7.add(r1)
            com.apple.android.music.commerce.fragments.b$d r1 = new com.apple.android.music.commerce.fragments.b$d
            r2 = 2132017796(0x7f140284, float:1.967388E38)
            java.lang.String r2 = r6.getString(r2)
            Wa.b r4 = new Wa.b
            r5 = 1
            r4.<init>(r6, r5)
            r1.<init>(r2, r4)
            r7.add(r1)
            r1 = 2132018912(0x7f1406e0, float:1.9676144E38)
            java.lang.String r1 = r6.getString(r1)
            r6.k1(r3, r1, r7, r0)
            r6 = 0
            return r6
    }

    @Override // com.apple.android.music.commerce.fragments.StorePageFragment, com.apple.android.music.commerce.fragments.F
    public final void onSignInCancelled() {
            r1 = this;
            r0 = 0
            r1.showLoader(r0)
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(android.view.View r2, android.os.Bundle r3) {
            r1 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r2, r0)
            super.onViewCreated(r2, r3)
            android.os.Bundle r2 = r1.getArguments()
            if (r2 == 0) goto L44
            boolean r2 = com.apple.android.music.collection.fragment.DialogHostFragmentKt.c(r2)
            r3 = 1
            if (r2 != r3) goto L44
            androidx.fragment.app.o r2 = r1.getParentFragment()
            boolean r3 = r2 instanceof com.apple.android.music.collection.fragment.DialogHostFragment
            r0 = 0
            if (r3 == 0) goto L21
            com.apple.android.music.collection.fragment.DialogHostFragment r2 = (com.apple.android.music.collection.fragment.DialogHostFragment) r2
            goto L22
        L21:
            r2 = r0
        L22:
            r3 = 0
            if (r2 == 0) goto L2e
            com.apple.android.music.collection.DialogHostViewModel r2 = r2.d1()
            if (r2 == 0) goto L2e
            r2.notifyPositiveOptionVisible(r3)
        L2e:
            androidx.fragment.app.o r1 = r1.getParentFragment()
            boolean r2 = r1 instanceof com.apple.android.music.collection.fragment.DialogHostFragment
            if (r2 == 0) goto L39
            r0 = r1
            com.apple.android.music.collection.fragment.DialogHostFragment r0 = (com.apple.android.music.collection.fragment.DialogHostFragment) r0
        L39:
            if (r0 == 0) goto L44
            com.apple.android.music.collection.DialogHostViewModel r1 = r0.d1()
            if (r1 == 0) goto L44
            r1.notifyPositiveOptionEnabled(r3)
        L44:
            return
    }

    @Override // com.apple.android.music.commerce.fragments.StorePageFragment
    public final void p1() {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.commerce.fragments.StorePageFragment
    public final void v1(com.apple.android.music.commerce.jsinterface.ITunes.JSButtonsAction r2, java.lang.String r3, java.lang.String r4) {
            r1 = this;
            java.lang.String r0 = "action"
            kotlin.jvm.internal.l.g(r2, r0)
            r2.toString()
            com.apple.android.music.commerce.jsinterface.ITunes$JSButtons r2 = com.apple.android.music.commerce.jsinterface.ITunes.JSButtons.getByLabel(r3)
            r2.setActionOnClick(r4)
            com.apple.android.music.commerce.WebViewModel r1 = r1.A1()
            r1.setCurrentUpButton(r2)
            return
    }

    @Override // com.apple.android.music.commerce.fragments.StorePageFragment
    public final int w1() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.commerce.fragments.StorePageFragment
    public final int x1() {
            r0 = this;
            r0 = 2131560286(0x7f0d075e, float:1.874594E38)
            return r0
    }
}
