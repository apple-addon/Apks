package com.apple.android.music.common.fragment;

/* JADX INFO: renamed from: com.apple.android.music.common.fragment.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class C3464a extends androidx.fragment.app.ComponentCallbacksC2867o implements p398t8.c {
    private static final java.lang.String TAG = "a";
    private Ah.a compositeDisposable;
    public android.view.View errorPage;
    private com.apple.android.music.common.views.Loader loader;
    public android.view.ViewGroup rootView;

    /* JADX INFO: renamed from: com.apple.android.music.common.fragment.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public class ViewOnClickListenerC0503a implements android.view.View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment f41527a;

        public ViewOnClickListenerC0503a(com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment r1) {
                r0 = this;
                r0.<init>()
                r0.f41527a = r1
                return
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(android.view.View r1) {
                r0 = this;
                com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment r0 = r0.f41527a
                r0.reload()
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.fragment.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b implements android.view.View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.fragment.C3464a f41528a;

        public b(com.apple.android.music.common.fragment.C3464a r1) {
                r0 = this;
                r0.<init>()
                r0.f41528a = r1
                return
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(android.view.View r1) {
                r0 = this;
                com.apple.android.music.common.fragment.a r0 = r0.f41528a
                r0.reload()
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.fragment.a$c */
    /* JADX INFO: compiled from: MusicApp */
    public class c extends com.apple.android.music.model.BaseCollectionItemView {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f41529a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f41530b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f41531c;

        public c(java.lang.String r1, java.lang.String r2, java.lang.String r3) {
                r0 = this;
                r0.f41529a = r1
                r0.f41530b = r2
                r0.f41531c = r3
                r0.<init>()
                return
        }

        @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
        public final java.lang.String getDescription() {
                r0 = this;
                java.lang.String r0 = r0.f41530b
                return r0
        }

        @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
        public final java.lang.String getLabel() {
                r0 = this;
                java.lang.String r0 = r0.f41531c
                return r0
        }

        @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
        public final java.lang.String getTitle() {
                r0 = this;
                java.lang.String r0 = r0.f41529a
                return r0
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.fragment.a$d */
    /* JADX INFO: compiled from: MusicApp */
    public class d implements android.view.View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p308oi.a f41532a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.fragment.C3464a f41533b;

        public d(com.apple.android.music.common.fragment.C3464a r1, p308oi.a r2) {
                r0 = this;
                r0.<init>()
                r0.f41533b = r1
                r0.f41532a = r2
                return
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(android.view.View r1) {
                r0 = this;
                oi.a r1 = r0.f41532a
                if (r1 == 0) goto L8
                r1.invoke()
                return
            L8:
                com.apple.android.music.common.fragment.a r0 = r0.f41533b
                r0.reload()
                return
        }
    }

    public C3464a() {
            r0 = this;
            r0.<init>()
            return
    }

    public static /* synthetic */ kotlin.Unit d1(com.apple.android.music.common.fragment.C3464a r0, P9.a r1) {
            kotlin.Unit r0 = r0.lambda$onCreate$0(r1)
            return r0
    }

    private kotlin.Unit lambda$onCreate$0(P9.a r2) {
            r1 = this;
            com.apple.android.music.viewmodel.e r2 = r2.f15327a
            com.apple.android.music.viewmodel.e r0 = com.apple.android.music.viewmodel.e.SUBSCRIPTION_STATUS_CHANGED
            if (r2 != r0) goto Lf
            boolean r2 = r1.isFragmentFinishing()
            if (r2 != 0) goto Lf
            r1.reload()
        Lf:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }

    private void unregisterDownloadListenerIfNeeded() {
            r1 = this;
            boolean r0 = r1.shouldListenToDownloadState()
            if (r0 == 0) goto L9
            com.apple.android.music.download.controller.a.u(r1)
        L9:
            return
    }

    public Ah.b bindToUIAndSubscribeSingle(p522zh.m r2, Dh.e r3, Dh.e<java.lang.Throwable> r4) {
            r1 = this;
            r0 = 0
            Ah.b r1 = r1.bindToUIAndSubscribeSingle(r2, r0, r3, r4)
            return r1
    }

    public Ah.b bindToUIAndSubscribeSingle(p522zh.m r1, boolean r2, Dh.e r3, Dh.e<java.lang.Throwable> r4) {
            r0 = this;
            if (r2 != 0) goto La
            zh.l r2 = p502yh.a.a()
            Mh.m r1 = r1.i(r2)
        La:
            Hh.f r1 = r1.j(r3, r4)
            Ah.a r0 = r0.getCompositeDisposable()
            if (r0 == 0) goto L17
            r0.c(r1)
        L17:
            return r1
    }

    public boolean canLoadContent() {
            r1 = this;
            mb.a r0 = p262mb.a.f()
            android.content.Context r1 = r1.getContext()
            mb.b r0 = (p262mb.b) r0
            boolean r1 = r0.h(r1)
            return r1
    }

    public void e1() {
            r0 = this;
            r0.finish()
            return
    }

    public final void finish() {
            r0 = this;
            O4.w r0 = E1.M.g(r0)
            r0.f()
            return
    }

    public Ah.a getCompositeDisposable() {
            r1 = this;
            boolean r0 = r1.isFragmentFinishing()
            if (r0 == 0) goto L8
            r1 = 0
            return r1
        L8:
            Ah.a r0 = r1.compositeDisposable
            if (r0 == 0) goto L10
            boolean r0 = r0.f492b
            if (r0 == 0) goto L17
        L10:
            Ah.a r0 = new Ah.a
            r0.<init>()
            r1.compositeDisposable = r0
        L17:
            Ah.a r1 = r1.compositeDisposable
            return r1
    }

    @Override // p398t8.c
    public java.lang.String getIdForDownloadProgress() {
            r0 = this;
            r0 = 0
            return r0
    }

    public androidx.lifecycle.AbstractC2922u.b getLifeCycleEventToDispose() {
            r0 = this;
            androidx.lifecycle.u$b r0 = androidx.lifecycle.AbstractC2922u.b.CREATED
            return r0
    }

    public com.apple.android.music.common.views.Loader getLoader() {
            r0 = this;
            com.apple.android.music.common.views.Loader r0 = r0.loader
            return r0
    }

    public boolean handleError(java.lang.Throwable r1) {
            r0 = this;
            r0 = 0
            return r0
    }

    public void handleFamilyFlowErrors(com.apple.android.music.common.viewmodel.FamilyViewModel r8, p308oi.l<com.apple.android.music.common.viewmodel.a, kotlin.Unit> r9, p308oi.l<com.apple.android.music.common.viewmodel.a, kotlin.Unit> r10) {
            r7 = this;
            m1.o r0 = com.apple.android.music.utils.ExtensionsKt.f51081a
            java.lang.String r0 = "viewModel"
            kotlin.jvm.internal.l.g(r8, r0)
            androidx.lifecycle.C r0 = r7.getViewLifecycleOwner()
            java.lang.String r1 = "getViewLifecycleOwner(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            androidx.lifecycle.x r0 = E.a.g(r0)
            com.apple.android.music.utils.g0 r1 = new com.apple.android.music.utils.g0
            r6 = 0
            r2 = r7
            r3 = r8
            r4 = r9
            r5 = r10
            r1.<init>(r2, r3, r4, r5, r6)
            r7 = 3
            r8 = 0
            Nj.C1699g.c(r0, r8, r8, r1, r7)
            return
    }

    public boolean initLoadContent() {
            r1 = this;
            boolean r0 = r1.canLoadContent()
            if (r0 == 0) goto La
            r1.removeErrorPage()
            return r0
        La:
            r1.showNetworkErrorPage()
            return r0
    }

    public void initUI() {
            r0 = this;
            return
    }

    public boolean isFragmentFinishing() {
            r1 = this;
            boolean r0 = r1.isRemoving()
            if (r0 != 0) goto L1b
            boolean r0 = r1.isDetached()
            if (r0 != 0) goto L1b
            boolean r0 = r1.isAdded()
            if (r0 == 0) goto L1b
            android.view.View r1 = r1.getView()
            if (r1 != 0) goto L19
            goto L1b
        L19:
            r1 = 0
            return r1
        L1b:
            r1 = 1
            return r1
    }

    public final boolean isTablet() {
            r0 = this;
            android.content.Context r0 = r0.getContext()
            boolean r0 = com.apple.android.music.utils.f1.j(r0)
            return r0
    }

    public void loadData() {
            r0 = this;
            return
    }

    public boolean onBackPressed() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public void onCreate(android.os.Bundle r4) {
            r3 = this;
            super.onCreate(r4)
            androidx.fragment.app.t r4 = r3.getActivity()
            r0 = 3
            if (r4 == 0) goto Ld
            r4.setVolumeControlStream(r0)
        Ld:
            Sb.p5 r4 = new Sb.p5
            r4.<init>(r3, r0)
            m1.o r1 = com.apple.android.music.utils.ExtensionsKt.f51081a
            androidx.lifecycle.x r3 = E.a.g(r3)
            com.apple.android.music.utils.i0 r1 = new com.apple.android.music.utils.i0
            r2 = 0
            r1.<init>(r4, r2)
            Nj.C1699g.c(r3, r2, r2, r1, r0)
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public void onDestroyView() {
            r2 = this;
            Ah.a r0 = r2.compositeDisposable
            r1 = 0
            if (r0 == 0) goto L10
            boolean r0 = r0.f492b
            if (r0 != 0) goto L10
            Ah.a r0 = r2.compositeDisposable
            r0.dispose()
            r2.compositeDisposable = r1
        L10:
            r2.unregisterDownloadListenerIfNeeded()
            r2.rootView = r1
            r2.errorPage = r1
            r2.loader = r1
            super.onDestroyView()
            return
    }

    @Override // p398t8.c
    public void onDownloadProgressChanged(float r1) {
            r0 = this;
            return
    }

    public void onDownloadServiceProgressAvailableEvent(com.apple.android.music.download.events.DownloadServiceProgressAvailableEvent r2) {
            r1 = this;
            boolean r0 = r1.isFragmentFinishing()
            if (r0 == 0) goto L7
            goto L17
        L7:
            Dh.b r2 = r2.a()
            if (r2 == 0) goto L17
            java.lang.Boolean r0 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L13
            r2.a(r0, r1)     // Catch: java.lang.Throwable -> L13
            return
        L13:
            r1 = move-exception
            r1.getMessage()
        L17:
            return
    }

    @Override // p398t8.c
    public void onDownloadStateChanged(p398t8.b r1, p398t8.d r2) {
            r0 = this;
            androidx.fragment.app.t r1 = r0.getActivity()
            boolean r1 = r1 instanceof com.apple.android.music.common.activity.BaseActivity
            if (r1 == 0) goto L1b
            t8.d r1 = p398t8.d.SERVICE_DOWNLOAD_START
            if (r2 == r1) goto L14
            t8.d r1 = p398t8.d.SERVICE_COMPLETE_ALL
            if (r2 == r1) goto L14
            t8.d r1 = p398t8.d.SERVICE_CANCEL_ALL
            if (r2 != r1) goto L1b
        L14:
            androidx.fragment.app.t r0 = r0.getActivity()
            r0.invalidateOptionsMenu()
        L1b:
            return
    }

    public void onResponseError(java.lang.Throwable r2) {
            r1 = this;
            boolean r0 = r2 instanceof com.apple.android.music.model.ServerException
            if (r0 == 0) goto L1d
            com.apple.android.music.model.ServerException r2 = (com.apple.android.music.model.ServerException) r2
            int r2 = r2.getErrorCode()
            r0 = 403(0x193, float:5.65E-43)
            if (r2 == r0) goto L12
            r1.showResponseErrorPage()
            return
        L12:
            com.apple.android.music.viewmodel.SingleLiveEventObservable<G7.a> r1 = com.apple.android.music.utils.StoreListener.f51171a
            com.apple.android.music.utils.StoreListener$c r1 = new com.apple.android.music.utils.StoreListener$c
            r1.<init>()
            com.apple.android.music.utils.StoreListener.c(r1)
            return
        L1d:
            boolean r2 = r1.handleError(r2)
            if (r2 != 0) goto L26
            r1.showResponseErrorPage()
        L26:
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public void onSaveInstanceState(android.os.Bundle r1) {
            r0 = this;
            super.onSaveInstanceState(r1)
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public void onStart() {
            r1 = this;
            super.onStart()
            boolean r0 = r1.shouldListenToDownloadState()
            if (r0 == 0) goto Lc
            com.apple.android.music.download.controller.a.q(r1)
        Lc:
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public void onStop() {
            r0 = this;
            super.onStop()
            r0.unregisterDownloadListenerIfNeeded()
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public void onViewCreated(android.view.View r1, android.os.Bundle r2) {
            r0 = this;
            super.onViewCreated(r1, r2)
            Ah.a r2 = new Ah.a
            r2.<init>()
            r0.compositeDisposable = r2
            r2 = 2131362827(0x7f0a040b, float:1.8345446E38)
            android.view.View r2 = r1.findViewById(r2)
            com.apple.android.music.common.views.Loader r2 = (com.apple.android.music.common.views.Loader) r2
            r0.loader = r2
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
            r0.rootView = r1
            return
    }

    public void refreshAdapter(int r1) {
            r0 = this;
            return
    }

    public void reload() {
            r0 = this;
            return
    }

    public void removeErrorPage() {
            r2 = this;
            android.view.ViewGroup r0 = r2.rootView
            if (r0 == 0) goto L13
            android.view.View r1 = r2.errorPage
            if (r1 == 0) goto L13
            r0.removeView(r1)
            android.view.ViewGroup r0 = r2.rootView
            r0.requestLayout()
            r0 = 0
            r2.errorPage = r0
        L13:
            return
    }

    public void scrollToTop() {
            r0 = this;
            return
    }

    public void setActionBarButton(int r1) {
            r0 = this;
            return
    }

    public void setActionBarSecondaryTitle(java.lang.String r1) {
            r0 = this;
            return
    }

    public boolean shouldListenToDownloadState() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // p398t8.c
    public boolean shouldReceiveDownloadProgress() {
            r0 = this;
            r0 = 0
            return r0
    }

    public void showCommonDialog(com.apple.android.music.commerce.fragments.C3368b.c r2) {
            r1 = this;
            androidx.fragment.app.t r0 = r1.requireActivity()
            boolean r0 = r0 instanceof com.apple.android.music.common.activity.BaseActivity
            if (r0 == 0) goto L11
            androidx.fragment.app.t r1 = r1.requireActivity()
            com.apple.android.music.common.activity.BaseActivity r1 = (com.apple.android.music.common.activity.BaseActivity) r1
            r1.l0(r2)
        L11:
            return
    }

    public void showLoader(boolean r2) {
            r1 = this;
            r0 = 0
            r1.showLoader(r2, r0)
            return
    }

    public void showLoader(boolean r2, boolean r3) {
            r1 = this;
            com.apple.android.music.common.views.Loader r0 = r1.getLoader()
            if (r0 == 0) goto L15
            boolean r1 = r1.isFragmentFinishing()
            if (r1 != 0) goto L15
            if (r2 == 0) goto L12
            r0.e(r3)
            return
        L12:
            r0.b()
        L15:
            return
    }

    public void showNetworkErrorPage() {
            r5 = this;
            android.view.ViewGroup r0 = r5.rootView
            if (r0 == 0) goto L61
            r5.removeErrorPage()
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r0 = com.apple.android.music.playback.preferences.MediaPlaybackPreferences.getInstance()
            android.content.Context r1 = r5.getContext()
            boolean r0 = r0.getUseCellularData(r1)
            java.lang.String r1 = "NETWORK_ERROR_TAG"
            r2 = 0
            r3 = 0
            if (r0 != 0) goto L37
            gc.d r0 = p144gc.d.d()
            android.content.Context r4 = r5.getContext()
            r0.getClass()
            boolean r0 = p144gc.d.e(r4)
            if (r0 == 0) goto L37
            android.content.Context r0 = r5.getContext()
            W7.b$c r4 = W7.b.f24794c
            android.view.ViewGroup r0 = W7.b.a(r0, r4, r2, r1, r3)
            r5.errorPage = r0
            goto L54
        L37:
            boolean r0 = r5 instanceof com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment
            if (r0 == 0) goto L48
            android.content.Context r0 = r5.getContext()
            W7.b$b r4 = W7.b.f24793b
            android.view.ViewGroup r0 = W7.b.a(r0, r4, r2, r1, r3)
            r5.errorPage = r0
            goto L54
        L48:
            android.content.Context r0 = r5.getContext()
            W7.b$a r4 = W7.b.f24792a
            android.view.ViewGroup r0 = W7.b.a(r0, r4, r2, r1, r3)
            r5.errorPage = r0
        L54:
            android.view.ViewGroup r0 = r5.rootView
            android.view.View r1 = r5.errorPage
            r2 = -1
            r0.addView(r1, r2, r2)
            android.view.ViewGroup r5 = r5.rootView
            r5.requestLayout()
        L61:
            return
    }

    public void showResponseErrorPage() {
            r1 = this;
            r0 = 1
            r1.showResponseErrorPage(r0)
            return
    }

    public void showResponseErrorPage(java.lang.String r3, java.lang.String r4, java.lang.String r5, p308oi.a<kotlin.Unit> r6) {
            r2 = this;
            android.view.ViewGroup r0 = r2.rootView
            if (r0 == 0) goto L39
            android.view.View r0 = r2.errorPage
            if (r0 == 0) goto Lf
            boolean r0 = r0.isShown()
            if (r0 == 0) goto Lf
            goto L39
        Lf:
            r2.removeErrorPage()
            android.content.Context r0 = r2.getContext()
            com.apple.android.music.common.fragment.a$c r1 = new com.apple.android.music.common.fragment.a$c
            r1.<init>(r3, r4, r5)
            boolean r3 = android.text.TextUtils.isEmpty(r5)
            r3 = r3 ^ 1
            com.apple.android.music.common.fragment.a$d r4 = new com.apple.android.music.common.fragment.a$d
            r4.<init>(r2, r6)
            java.lang.String r5 = "RESPONSE_ERROR_TAG"
            android.view.ViewGroup r3 = W7.b.a(r0, r1, r3, r5, r4)
            r2.errorPage = r3
            android.view.ViewGroup r4 = r2.rootView
            r5 = -1
            r4.addView(r3, r5, r5)
            android.view.ViewGroup r2 = r2.rootView
            r2.requestLayout()
        L39:
            return
    }

    public void showResponseErrorPage(boolean r5) {
            r4 = this;
            boolean r0 = r4.isFragmentFinishing()
            if (r0 != 0) goto L52
            android.view.ViewGroup r0 = r4.rootView
            if (r0 != 0) goto Lb
            goto L52
        Lb:
            android.view.View r0 = r4.errorPage
            if (r0 == 0) goto L16
            boolean r0 = r0.isShown()
            if (r0 == 0) goto L16
            goto L52
        L16:
            r4.removeErrorPage()
            boolean r0 = r4 instanceof com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment
            java.lang.String r1 = "RESPONSE_ERROR_TAG"
            if (r0 == 0) goto L34
            android.content.Context r0 = r4.getContext()
            com.apple.android.music.common.fragment.a$a r2 = new com.apple.android.music.common.fragment.a$a
            r3 = r4
            com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment r3 = (com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment) r3
            r2.<init>(r3)
            W7.b$e r3 = W7.b.f24796e
            android.view.ViewGroup r5 = W7.b.a(r0, r3, r5, r1, r2)
            r4.errorPage = r5
            goto L45
        L34:
            android.content.Context r0 = r4.getContext()
            com.apple.android.music.common.fragment.a$b r2 = new com.apple.android.music.common.fragment.a$b
            r2.<init>(r4)
            W7.b$d r3 = W7.b.f24795d
            android.view.ViewGroup r5 = W7.b.a(r0, r3, r5, r1, r2)
            r4.errorPage = r5
        L45:
            android.view.ViewGroup r5 = r4.rootView
            android.view.View r0 = r4.errorPage
            r1 = -1
            r5.addView(r0, r1, r1)
            android.view.ViewGroup r4 = r4.rootView
            r4.requestLayout()
        L52:
            return
    }

    public void uncheckCheckboxItemAtPosition(java.lang.String r1, int r2) {
            r0 = this;
            return
    }
}
