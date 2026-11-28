package com.apple.android.music.mli;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/apple/android/music/mli/MLIFragment;", "Landroidx/fragment/app/DialogFragment;", "Lcom/apple/android/music/mli/MLIViewModel$c;", "Lcom/apple/android/music/mli/k$c;", "LN8/q;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MLIFragment extends androidx.fragment.app.DialogFragment implements com.apple.android.music.mli.MLIViewModel.c, com.apple.android.music.mli.k.c, N8.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.appcompat.app.d f45429a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.apple.android.music.mli.k f45430b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.lifecycle.d0 f45431c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p152h.c<android.content.Intent> f45432d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.os.Handler f45433a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mli.MLIFragment f45434b;

        public a(com.apple.android.music.mli.MLIFragment r2) {
                r1 = this;
                r1.<init>()
                r1.f45434b = r2
                android.os.Handler r2 = new android.os.Handler
                android.os.Looper r0 = android.os.Looper.getMainLooper()
                r2.<init>(r0)
                r1.f45433a = r2
                return
        }

        @android.webkit.JavascriptInterface
        public final void postMessage(java.lang.String r4) {
                r3 = this;
                android.os.Handler r0 = r3.f45433a
                J4.E2 r1 = new J4.E2
                com.apple.android.music.mli.MLIFragment r3 = r3.f45434b
                r2 = 1
                r1.<init>(r3, r2, r4)
                r0.post(r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements android.content.DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mli.MLIFragment f45435a;

        public b(com.apple.android.music.mli.MLIFragment r1) {
                r0 = this;
                r0.<init>()
                r0.f45435a = r1
                return
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(android.content.DialogInterface r1, int r2) {
                r0 = this;
                if (r1 == 0) goto L5
                r1.dismiss()
            L5:
                com.apple.android.music.mli.MLIFragment r0 = r0.f45435a
                r0.e1()
                com.apple.android.music.utils.ExtensionsKt.w(r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mli.MLIFragment f45436a;

        public c(com.apple.android.music.mli.MLIFragment r1) {
                r0 = this;
                r0.f45436a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                com.apple.android.music.mli.MLIFragment r0 = r0.f45436a
                androidx.fragment.app.t r0 = r0.requireActivity()
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mli.MLIFragment f45437a;

        public d(com.apple.android.music.mli.MLIFragment r1) {
                r0 = this;
                r0.f45437a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r0 = this;
                com.apple.android.music.mli.MLIFragment r0 = r0.f45437a
                androidx.fragment.app.t r0 = r0.requireActivity()
                s3.a r0 = r0.getDefaultViewModelCreationExtras()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mli.MLIFragment f45438a;

        public e(com.apple.android.music.mli.MLIFragment r1) {
                r0 = this;
                r0.f45438a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r1 = this;
                com.apple.android.music.mli.MLIFragment r1 = r1.f45438a
                androidx.fragment.app.t r1 = r1.requireActivity()
                androidx.lifecycle.e0$c r1 = r1.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "requireActivity().defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r1, r0)
                return r1
        }
    }

    public MLIFragment() {
            r4 = this;
            r4.<init>()
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.mli.MLIViewModel> r1 = com.apple.android.music.mli.MLIViewModel.class
            vi.d r0 = r0.b(r1)
            com.apple.android.music.mli.MLIFragment$c r1 = new com.apple.android.music.mli.MLIFragment$c
            r1.<init>(r4)
            com.apple.android.music.mli.MLIFragment$d r2 = new com.apple.android.music.mli.MLIFragment$d
            r2.<init>(r4)
            com.apple.android.music.mli.MLIFragment$e r3 = new com.apple.android.music.mli.MLIFragment$e
            r3.<init>(r4)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r4, r0, r1, r2, r3)
            r4.f45431c = r0
            i.f r0 = new i.f
            r0.<init>()
            J4.L r1 = new J4.L
            r1.<init>(r4)
            h.c r0 = r4.registerForActivityResult(r0, r1)
            java.lang.String r1 = "registerForActivityResult(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            r4.f45432d = r0
            return
    }

    @Override // com.apple.android.music.mli.k.c
    public final void A0(java.lang.String r4) {
            r3 = this;
            android.content.Intent r0 = new android.content.Intent
            android.content.Context r1 = r3.requireContext()
            java.lang.Class<com.apple.android.music.mli.MLIChromeTabActivity> r2 = com.apple.android.music.mli.MLIChromeTabActivity.class
            r0.<init>(r1, r2)
            java.lang.String r1 = "chrometab_url"
            r0.putExtra(r1, r4)
            r4 = 0
            h.c<android.content.Intent> r3 = r3.f45432d
            r3.a(r0, r4)
            return
    }

    @Override // com.apple.android.music.mli.MLIViewModel.c
    public final void a() {
            r3 = this;
            android.os.Handler r0 = new android.os.Handler
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            r0.<init>(r1)
            R1.a r1 = new R1.a
            r2 = 2
            r1.<init>(r3, r2)
            r0.post(r1)
            return
    }

    @Override // com.apple.android.music.mli.k.c
    public final void b() {
            r6 = this;
            com.apple.android.music.mli.MLIFragment$b r5 = new com.apple.android.music.mli.MLIFragment$b
            r5.<init>(r6)
            r0 = 2132018923(0x7f1406eb, float:1.9676166E38)
            java.lang.String r1 = r6.getString(r0)
            java.lang.String r0 = "getString(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            r2 = 2132018926(0x7f1406ee, float:1.9676172E38)
            java.lang.String r2 = r6.getString(r2)
            kotlin.jvm.internal.l.f(r2, r0)
            r3 = 2132019111(0x7f1407a7, float:1.9676548E38)
            java.lang.String r3 = r6.getString(r3)
            kotlin.jvm.internal.l.f(r3, r0)
            r4 = 0
            r0 = r6
            r0.f1(r1, r2, r3, r4, r5)
            return
    }

    public final com.apple.android.music.mli.MLIViewModel d1() {
            r0 = this;
            androidx.lifecycle.d0 r0 = r0.f45431c
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.mli.MLIViewModel r0 = (com.apple.android.music.mli.MLIViewModel) r0
            return r0
    }

    public final void e1() {
            r2 = this;
            com.apple.android.music.mli.k r0 = r2.f45430b
            if (r0 == 0) goto L9
            java.lang.String r1 = "bridge"
            r0.removeJavascriptInterface(r1)
        L9:
            com.apple.android.music.mli.k r0 = r2.f45430b
            if (r0 == 0) goto L12
            java.lang.String r1 = "about:blank"
            r0.loadUrl(r1)
        L12:
            com.apple.android.music.mli.k r0 = r2.f45430b
            if (r0 == 0) goto L1a
            r1 = 0
            r0.setTag(r1)
        L1a:
            com.apple.android.music.mli.k r0 = r2.f45430b
            if (r0 == 0) goto L21
            r0.clearHistory()
        L21:
            com.apple.android.music.mli.k r0 = r2.f45430b
            if (r0 == 0) goto L28
            r0.removeAllViews()
        L28:
            com.apple.android.music.mli.k r2 = r2.f45430b
            if (r2 == 0) goto L2f
            r2.destroy()
        L2f:
            return
    }

    public final void f1(java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, android.content.DialogInterface.OnClickListener r8) {
            r3 = this;
            android.content.Context r0 = r3.getContext()
            if (r0 == 0) goto L34
            androidx.appcompat.app.d r1 = r3.f45429a
            if (r1 == 0) goto L18
            boolean r1 = r1.isShowing()
            r2 = 1
            if (r1 != r2) goto L18
            androidx.appcompat.app.d r1 = r3.f45429a
            if (r1 == 0) goto L18
            r1.dismiss()
        L18:
            androidx.appcompat.app.d$a r1 = new androidx.appcompat.app.d$a
            r1.<init>(r0)
            androidx.appcompat.app.d$a r4 = r1.setTitle(r4)
            androidx.appcompat.app.AlertController$b r0 = r4.f29340a
            r0.f29317f = r5
            r4.c(r6, r8)
            if (r7 == 0) goto L2d
            r4.b(r7, r8)
        L2d:
            androidx.appcompat.app.d r4 = r4.d()
            r3.f45429a = r4
            return
        L34:
            r3 = 0
            r4 = -1
            r8.onClick(r3, r4)
            return
    }

    @Override // com.apple.android.music.mli.MLIViewModel.c
    public final void g(java.lang.String r8) {
            r7 = this;
            java.lang.String r0 = "replyId"
            kotlin.jvm.internal.l.g(r8, r0)
            com.apple.android.music.mli.d r6 = new com.apple.android.music.mli.d
            r6.<init>(r7, r8)
            com.apple.android.music.storeapi.model.BagConfig r8 = H.C1151a.b()
            if (r8 == 0) goto L24
            java.lang.String r2 = r8.getMliReviewDismissTitle()
            java.lang.String r3 = r8.getMliReviewDismissMessage()
            java.lang.String r4 = r8.getMliReviewDismissNegativeButton()
            java.lang.String r5 = r8.getMliReviewDismissPositiveButton()
            r1 = r7
            r1.f1(r2, r3, r4, r5, r6)
        L24:
            return
    }

    @Override // N8.q
    public final N8.d getMetricImpressionLogger() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // N8.q
    public final java.lang.String getMetricPage() {
            r0 = this;
            java.lang.String r0 = "Library_LibraryMenuSelection"
            return r0
    }

    @Override // N8.q
    public final java.lang.String getMetricPageContext() {
            r0 = this;
            java.lang.String r0 = "Library"
            return r0
    }

    @Override // N8.q
    public final java.util.HashMap<java.lang.String, java.lang.Object> getMetricPageDetails() {
            r2 = this;
            com.apple.android.music.mli.MLIViewModel r2 = r2.d1()
            com.apple.android.music.mli.n r2 = r2.getProgressStatus()
            java.lang.String r2 = r2.a()
            kotlin.Pair r0 = new kotlin.Pair
            java.lang.String r1 = "referralStatus"
            r0.<init>(r1, r2)
            kotlin.Pair[] r2 = new kotlin.Pair[]{r0}
            java.util.HashMap r2 = p042bi.H.r(r2)
            return r2
    }

    @Override // N8.q
    public final java.lang.String getMetricPageId() {
            r0 = this;
            java.lang.String r0 = "LibraryMenuSelection"
            return r0
    }

    @Override // N8.q
    public final java.lang.String getMetricPageSearchTerm() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // N8.q
    public final java.lang.String getMetricPageType() {
            r0 = this;
            java.lang.String r0 = "Library"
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
            r1 = this;
            com.apple.android.music.mli.MLIViewModel r0 = r1.d1()
            r0.getMetricsRefUrl()
            com.apple.android.music.mli.MLIViewModel r1 = r1.d1()
            java.lang.String r1 = r1.getMetricsRefUrl()
            return r1
    }

    @Override // com.apple.android.music.mli.MLIViewModel.c
    public final void h(java.lang.String r7, java.lang.Integer r8) {
            r6 = this;
            com.apple.android.music.mli.a r5 = new com.apple.android.music.mli.a
            r5.<init>(r6, r7)
            if (r8 != 0) goto L8
            goto Lf
        L8:
            int r7 = r8.intValue()
            r0 = 1
            if (r7 == r0) goto L28
        Lf:
            if (r8 != 0) goto L12
            goto L19
        L12:
            int r7 = r8.intValue()
            r0 = 3
            if (r7 == r0) goto L28
        L19:
            if (r8 != 0) goto L1c
            goto L24
        L1c:
            int r7 = r8.intValue()
            r8 = 5
            if (r7 != r8) goto L24
            goto L28
        L24:
            r7 = 2132018920(0x7f1406e8, float:1.967616E38)
            goto L2b
        L28:
            r7 = 2132018919(0x7f1406e7, float:1.9676158E38)
        L2b:
            java.lang.String r2 = r6.getString(r7)
            java.lang.String r7 = "getString(...)"
            kotlin.jvm.internal.l.f(r2, r7)
            r8 = 2132018923(0x7f1406eb, float:1.9676166E38)
            java.lang.String r1 = r6.getString(r8)
            kotlin.jvm.internal.l.f(r1, r7)
            r8 = 2132018922(0x7f1406ea, float:1.9676164E38)
            java.lang.String r3 = r6.getString(r8)
            kotlin.jvm.internal.l.f(r3, r7)
            r7 = 2132018921(0x7f1406e9, float:1.9676162E38)
            java.lang.String r4 = r6.getString(r7)
            r0 = r6
            r0.f1(r1, r2, r3, r4, r5)
            return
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

    @Override // N8.q
    public final boolean isPageReadyForMetric() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(android.os.Bundle r2) {
            r1 = this;
            super.onCreate(r2)
            r2 = 0
            r0 = 2132082716(0x7f15001c, float:1.9805554E38)
            r1.setStyle(r2, r0)
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final android.view.View onCreateView(android.view.LayoutInflater r9, android.view.ViewGroup r10, android.os.Bundle r11) {
            r8 = this;
            java.lang.String r11 = "inflater"
            kotlin.jvm.internal.l.g(r9, r11)
            q8.W2 r11 = androidx.databinding.g.f30585b
            r0 = 2131559492(0x7f0d0444, float:1.874433E38)
            r1 = 0
            androidx.databinding.ViewDataBinding r9 = androidx.databinding.g.d(r9, r0, r10, r1, r11)
            q8.aa r9 = (p338q8.AbstractC5809aa) r9
            com.apple.android.music.mli.k r10 = r8.f45430b
            if (r10 != 0) goto L26
            com.apple.android.music.mli.k r10 = new com.apple.android.music.mli.k
            android.content.Context r11 = r8.requireContext()
            java.lang.String r0 = "requireContext(...)"
            kotlin.jvm.internal.l.f(r11, r0)
            r10.<init>(r11)
            r8.f45430b = r10
            goto L31
        L26:
            java.util.LinkedHashSet r10 = r10.f45514b
            boolean r11 = r10.isEmpty()
            if (r11 == 0) goto L31
            r10.clear()
        L31:
            com.apple.android.music.mli.k r10 = r8.f45430b
            if (r10 == 0) goto L42
            java.util.LinkedHashSet r11 = r10.f45514b
            monitor-enter(r11)
            java.util.LinkedHashSet r10 = r10.f45514b     // Catch: java.lang.Throwable -> L3f
            r10.add(r8)     // Catch: java.lang.Throwable -> L3f
            monitor-exit(r11)
            goto L42
        L3f:
            r8 = move-exception
            monitor-exit(r11)
            throw r8
        L42:
            com.apple.android.music.mli.MLIViewModel r10 = r8.d1()
            r10.setCallbacks(r8)
            android.widget.FrameLayout r10 = r9.f71843X
            com.apple.android.music.mli.k r11 = r8.f45430b
            android.widget.FrameLayout$LayoutParams r0 = new android.widget.FrameLayout$LayoutParams
            r2 = -1
            r0.<init>(r2, r2)
            r10.addView(r11, r0)
            lb.b r10 = D1.v.e()
            com.apple.android.music.storeapi.stores.ConfigurationStore r10 = r10.d()
            com.apple.android.music.storeapi.model.BagConfig r10 = r10.lastBagConfig()
            if (r10 == 0) goto L192
            androidx.appcompat.widget.Toolbar r11 = r9.f71845Z
            java.lang.String r0 = "toolbarActionbar"
            kotlin.jvm.internal.l.f(r11, r0)
            r0 = 2131231991(0x7f0804f7, float:1.8080079E38)
            r11.setNavigationIcon(r0)
            com.apple.android.music.common.views.CustomTextView r0 = r9.f71844Y
            java.util.List r2 = r10.getMliAppDomains()
            java.lang.Object r2 = p042bi.v.e0(r1, r2)
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            r0.setText(r2)
            r11.setVisibility(r1)
            r0 = 2132017713(0x7f140231, float:1.9673712E38)
            java.lang.String r0 = r8.getString(r0)
            r11.setNavigationContentDescription(r0)
            com.apple.android.music.mli.b r0 = new com.apple.android.music.mli.b
            r2 = 0
            r0.<init>(r8, r2)
            r11.setNavigationOnClickListener(r0)
            android.os.Bundle r11 = r8.getArguments()
            if (r11 == 0) goto La3
            java.lang.String r0 = "mliPageType"
            java.lang.String r11 = r11.getString(r0)
            goto La4
        La3:
            r11 = 0
        La4:
            java.lang.String r0 = "mliPageTypeReview"
            boolean r0 = kotlin.jvm.internal.l.c(r11, r0)
            if (r0 == 0) goto Lb1
            java.lang.String r0 = r10.getMliReviewMatchesUrl()
            goto Lb5
        Lb1:
            java.lang.String r0 = r10.getMliEntryUrl()
        Lb5:
            lb.b r2 = D1.v.e()
            com.apple.android.music.storeapi.stores.ConfigurationStore r2 = r2.d()
            java.lang.String r2 = r2.storeFrontLanguageOrDefault()
            java.lang.String r3 = p202ja.Y.k()
            com.apple.android.music.mli.MLIViewModel r4 = r8.d1()
            int r4 = r4.getSongs()
            com.apple.android.music.mli.MLIViewModel r5 = r8.d1()
            int r5 = r5.getAlbums()
            android.net.Uri r6 = android.net.Uri.parse(r0)
            android.net.Uri$Builder r6 = r6.buildUpon()
            java.lang.String r7 = "l"
            android.net.Uri$Builder r2 = r6.appendQueryParameter(r7, r2)
            java.lang.String r6 = "platform"
            java.lang.String r7 = "android"
            android.net.Uri$Builder r2 = r2.appendQueryParameter(r6, r7)
            java.lang.String r6 = "mliPageTypeReview"
            boolean r11 = kotlin.jvm.internal.l.c(r11, r6)
            if (r11 == 0) goto L13b
            java.lang.String r11 = "sessionID"
            r2.appendQueryParameter(r11, r3)
            if (r4 != 0) goto L129
            if (r5 != 0) goto L129
            ja.Y r11 = p202ja.Y.f60604a
            r11.getClass()
            ja.E0 r11 = p202ja.Y.j()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r1)
            O2.e$a<java.lang.Integer> r4 = p202ja.Y.f60589A
            java.lang.Object r11 = r11.d(r4, r3)
            java.lang.Number r11 = (java.lang.Number) r11
            int r4 = r11.intValue()
            ja.E0 r11 = p202ja.Y.j()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            O2.e$a<java.lang.Integer> r3 = p202ja.Y.f60623u
            java.lang.Object r11 = r11.d(r3, r1)
            java.lang.Number r11 = (java.lang.Number) r11
            int r5 = r11.intValue()
        L129:
            java.lang.String r11 = "songsCount"
            java.lang.String r1 = java.lang.String.valueOf(r4)
            r2.appendQueryParameter(r11, r1)
            java.lang.String r11 = "albumsCount"
            java.lang.String r1 = java.lang.String.valueOf(r5)
            r2.appendQueryParameter(r11, r1)
        L13b:
            boolean r11 = p202ja.U.c()
            if (r11 != 0) goto L148
            java.lang.String r11 = "restrict"
            java.lang.String r1 = "explicit"
            r2.appendQueryParameter(r11, r1)
        L148:
            android.net.Uri r11 = r2.build()
            java.lang.String r11 = r11.toString()
            java.lang.String r1 = "toString(...)"
            kotlin.jvm.internal.l.f(r11, r1)
            com.apple.android.music.mli.MLIViewModel r1 = r8.d1()
            r1.setMetricsRefUrl(r0)
            com.apple.android.music.mli.k r0 = r8.f45430b
            if (r0 == 0) goto L167
            java.util.List r10 = r10.getMliAllowedUrls()
            r0.setMliAllowedUrls(r10)
        L167:
            com.apple.android.music.mli.k r10 = r8.f45430b
            if (r10 == 0) goto L192
            com.apple.android.music.mli.MLIViewModel r0 = r8.d1()
            com.apple.android.music.viewmodel.SingleLiveEventObservable r0 = r0.getPostJsLiveData()
            androidx.lifecycle.C r1 = r8.getViewLifecycleOwner()
            com.apple.android.music.library3.e r2 = new com.apple.android.music.library3.e
            r3 = 1
            r2.<init>(r8, r3)
            com.apple.android.music.mli.MLIFragment$sam$androidx_lifecycle_Observer$0 r3 = new com.apple.android.music.mli.MLIFragment$sam$androidx_lifecycle_Observer$0
            r3.<init>(r2)
            r0.observe(r1, r3)
            r10.loadUrl(r11)
            com.apple.android.music.mli.MLIFragment$a r11 = new com.apple.android.music.mli.MLIFragment$a
            r11.<init>(r8)
            java.lang.String r8 = "bridge"
            r10.addJavascriptInterface(r11, r8)
        L192:
            android.view.View r8 = r9.f30564d
            java.lang.String r9 = "getRoot(...)"
            kotlin.jvm.internal.l.f(r8, r9)
            return r8
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStart() {
            r1 = this;
            super.onStart()
            com.apple.android.music.mli.MLIViewModel r1 = r1.d1()
            r0 = 1
            r1.notifyLifecycleStarted(r0)
            return
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStop() {
            r1 = this;
            super.onStop()
            com.apple.android.music.mli.MLIViewModel r1 = r1.d1()
            r0 = 0
            r1.notifyLifecycleStarted(r0)
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    @android.annotation.SuppressLint({"ResourceType"})
    public final void onViewCreated(android.view.View r3, android.os.Bundle r4) {
            r2 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r3, r0)
            super.onViewCreated(r3, r4)
            r4 = 2131165466(0x7f07011a, float:1.794515E38)
            android.content.res.Resources r0 = r3.getResources()     // Catch: android.content.res.Resources.NotFoundException -> L14
            int r4 = r0.getDimensionPixelSize(r4)     // Catch: android.content.res.Resources.NotFoundException -> L14
            goto L1c
        L14:
            android.content.res.Resources r0 = r3.getResources()
            int r4 = r0.getInteger(r4)
        L1c:
            r0 = 2131165465(0x7f070119, float:1.7945148E38)
            android.content.res.Resources r1 = r3.getResources()     // Catch: android.content.res.Resources.NotFoundException -> L28
            int r3 = r1.getDimensionPixelSize(r0)     // Catch: android.content.res.Resources.NotFoundException -> L28
            goto L30
        L28:
            android.content.res.Resources r3 = r3.getResources()
            int r3 = r3.getInteger(r0)
        L30:
            android.app.Dialog r0 = r2.getDialog()
            if (r0 == 0) goto L3f
            android.view.Window r0 = r0.getWindow()
            if (r0 == 0) goto L3f
            r0.setLayout(r4, r3)
        L3f:
            android.app.Dialog r3 = r2.getDialog()
            if (r3 == 0) goto L49
            r4 = 0
            r3.setCanceledOnTouchOutside(r4)
        L49:
            android.app.Dialog r2 = r2.getDialog()
            if (r2 == 0) goto L5b
            android.view.Window r2 = r2.getWindow()
            if (r2 == 0) goto L5b
            r3 = 2132082717(0x7f15001d, float:1.9805556E38)
            r2.setWindowAnimations(r3)
        L5b:
            return
    }
}
