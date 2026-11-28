package com.apple.android.music.newtab;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0007²\u0006\f\u0010\u0006\u001a\u00020\u00058\nX\u008a\u0084\u0002"}, d2 = {"Lcom/apple/android/music/newtab/NewTabFragment;", "LYb/i;", "LN8/r;", "<init>", "()V", "Lcom/apple/android/music/newtab/f;", "newTabUiState", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NewTabFragment extends Yb.i implements N8.r {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f45643c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.lifecycle.d0 f45644a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final O9.d f45645b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.newtab.NewTabFragment f45646a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0 f45647b;

        public a(com.apple.android.music.newtab.NewTabFragment r1, p506z0.InterfaceC7000t0 r2) {
                r0 = this;
                r0.<init>()
                r0.f45646a = r1
                r0.f45647b = r2
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r17, java.lang.Integer r18) {
                r16 = this;
                r0 = r16
                r7 = r17
                z0.n r7 = (p506z0.InterfaceC6988n) r7
                r1 = r18
                java.lang.Number r1 = (java.lang.Number) r1
                int r1 = r1.intValue()
                r1 = r1 & 3
                r2 = 2
                if (r1 != r2) goto L1f
                boolean r1 = r7.j()
                if (r1 != 0) goto L1a
                goto L1f
            L1a:
                r7.I()
                goto L105
            L1f:
                int r1 = com.apple.android.music.newtab.NewTabFragment.f45643c
                z0.t0 r1 = r0.f45647b
                java.lang.Object r1 = r1.getValue()
                com.apple.android.music.newtab.f r1 = (com.apple.android.music.newtab.f) r1
                r2 = -1221937531(0xffffffffb72ab685, float:-1.0175286E-5)
                r7.P(r2)
                com.apple.android.music.newtab.NewTabFragment r10 = r0.f45646a
                boolean r0 = r7.C(r10)
                java.lang.Object r2 = r7.A()
                z0.n$a$a r3 = p506z0.InterfaceC6988n.a.f86081a
                if (r0 != 0) goto L3f
                if (r2 != r3) goto L50
            L3f:
                com.apple.android.music.newtab.a r8 = new com.apple.android.music.newtab.a
                java.lang.Class<com.apple.android.music.newtab.NewTabFragment> r11 = com.apple.android.music.newtab.NewTabFragment.class
                java.lang.String r12 = "onHeaderClicked"
                r9 = 2
                java.lang.String r13 = "onHeaderClicked(Lcom/apple/android/music/mediaapi/models/MediaEntity;Z)V"
                r14 = 0
                r8.<init>(r9, r10, r11, r12, r13, r14)
                r7.t(r8)
                r2 = r8
            L50:
                vi.g r2 = (p445vi.g) r2
                r7.J()
                oi.p r2 = (p308oi.p) r2
                r0 = -1221935707(0xffffffffb72abda5, float:-1.0176945E-5)
                r7.P(r0)
                boolean r0 = r7.C(r10)
                java.lang.Object r4 = r7.A()
                if (r0 != 0) goto L69
                if (r4 != r3) goto L7a
            L69:
                com.apple.android.music.newtab.b r8 = new com.apple.android.music.newtab.b
                java.lang.Class<com.apple.android.music.newtab.NewTabFragment> r11 = com.apple.android.music.newtab.NewTabFragment.class
                java.lang.String r12 = "onLockupClicked"
                r9 = 3
                java.lang.String r13 = "onLockupClicked(ILjava/util/List;Landroid/os/Bundle;)V"
                r14 = 0
                r8.<init>(r9, r10, r11, r12, r13, r14)
                r7.t(r8)
                r4 = r8
            L7a:
                vi.g r4 = (p445vi.g) r4
                r7.J()
                oi.q r4 = (p308oi.q) r4
                r0 = -1221933751(0xffffffffb72ac549, float:-1.0178724E-5)
                r7.P(r0)
                boolean r0 = r7.C(r10)
                java.lang.Object r5 = r7.A()
                if (r0 != 0) goto L93
                if (r5 != r3) goto La4
            L93:
                com.apple.android.music.newtab.c r8 = new com.apple.android.music.newtab.c
                java.lang.Class<com.apple.android.music.newtab.NewTabFragment> r11 = com.apple.android.music.newtab.NewTabFragment.class
                java.lang.String r12 = "onLockupLongClicked"
                r9 = 3
                java.lang.String r13 = "onLockupLongClicked(ILjava/util/List;Landroid/os/Bundle;)V"
                r14 = 0
                r8.<init>(r9, r10, r11, r12, r13, r14)
                r7.t(r8)
                r5 = r8
            La4:
                vi.g r5 = (p445vi.g) r5
                r7.J()
                oi.q r5 = (p308oi.q) r5
                r0 = -1221931671(0xffffffffb72acd69, float:-1.0180615E-5)
                r7.P(r0)
                boolean r0 = r7.C(r10)
                java.lang.Object r6 = r7.A()
                if (r0 != 0) goto Lbd
                if (r6 != r3) goto Lce
            Lbd:
                com.apple.android.music.newtab.d r8 = new com.apple.android.music.newtab.d
                java.lang.Class<com.apple.android.music.newtab.NewTabFragment> r11 = com.apple.android.music.newtab.NewTabFragment.class
                java.lang.String r12 = "onUpSellButtonClick"
                r9 = 0
                java.lang.String r13 = "onUpSellButtonClick()V"
                r14 = 0
                r8.<init>(r9, r10, r11, r12, r13, r14)
                r7.t(r8)
                r6 = r8
            Lce:
                vi.g r6 = (p445vi.g) r6
                r7.J()
                oi.a r6 = (p308oi.a) r6
                r0 = -1221929526(0xffffffffb72ad5ca, float:-1.0182566E-5)
                r7.P(r0)
                boolean r0 = r7.C(r10)
                java.lang.Object r8 = r7.A()
                if (r0 != 0) goto Le7
                if (r8 != r3) goto Lf0
            Le7:
                N5.B r8 = new N5.B
                r0 = 1
                r8.<init>(r10, r0)
                r7.t(r8)
            Lf0:
                oi.a r8 = (p308oi.a) r8
                r7.J()
                Zb.g r0 = r10.getMixedContentLockupFactory()
                r3 = r5
                r5 = r8
                r8 = 0
                r15 = r6
                r6 = r0
                r0 = r1
                r1 = r2
                r2 = r4
                r4 = r15
                com.apple.android.music.newtab.e.a(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            L105:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.a<androidx.fragment.app.ComponentCallbacksC2867o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.newtab.NewTabFragment f45648a;

        public b(com.apple.android.music.newtab.NewTabFragment r1) {
                r0 = this;
                r0.f45648a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.fragment.app.ComponentCallbacksC2867o invoke() {
                r0 = this;
                com.apple.android.music.newtab.NewTabFragment r0 = r0.f45648a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.newtab.NewTabFragment.b f45649a;

        public c(com.apple.android.music.newtab.NewTabFragment.b r1) {
                r0 = this;
                r0.f45649a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
                r0 = this;
                com.apple.android.music.newtab.NewTabFragment$b r0 = r0.f45649a
                java.lang.Object r0 = r0.invoke()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f45650a;

        public d(p020ai.k r1) {
                r0 = this;
                r0.f45650a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                java.lang.Object r0 = r0.f45650a
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f45651a;

        public e(p020ai.k r1) {
                r0 = this;
                r0.f45651a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r1 = this;
                java.lang.Object r1 = r1.f45651a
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
        public final /* synthetic */ com.apple.android.music.newtab.NewTabFragment f45652a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f45653b;

        public f(com.apple.android.music.newtab.NewTabFragment r1, p020ai.k r2) {
                r0 = this;
                r0.f45652a = r1
                r0.f45653b = r2
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r2 = this;
                java.lang.Object r0 = r2.f45653b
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
                com.apple.android.music.newtab.NewTabFragment r2 = r2.f45652a
                androidx.lifecycle.e0$c r2 = r2.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r2, r0)
                return r2
        }
    }

    public NewTabFragment() {
            r5 = this;
            r5.<init>()
            com.apple.android.music.newtab.NewTabFragment$b r0 = new com.apple.android.music.newtab.NewTabFragment$b
            r0.<init>(r5)
            ai.m r1 = p020ai.m.NONE
            com.apple.android.music.newtab.NewTabFragment$c r2 = new com.apple.android.music.newtab.NewTabFragment$c
            r2.<init>(r0)
            ai.k r0 = p020ai.l.a(r1, r2)
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.newtab.NewTabViewModel> r2 = com.apple.android.music.newtab.NewTabViewModel.class
            vi.d r1 = r1.b(r2)
            com.apple.android.music.newtab.NewTabFragment$d r2 = new com.apple.android.music.newtab.NewTabFragment$d
            r2.<init>(r0)
            com.apple.android.music.newtab.NewTabFragment$e r3 = new com.apple.android.music.newtab.NewTabFragment$e
            r3.<init>(r0)
            com.apple.android.music.newtab.NewTabFragment$f r4 = new com.apple.android.music.newtab.NewTabFragment$f
            r4.<init>(r5, r0)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r5, r1, r2, r3, r4)
            r5.f45644a = r0
            O9.d r0 = new O9.d
            r0.<init>()
            r5.f45645b = r0
            return
    }

    @Override // N8.r
    public final java.lang.String F0() {
            r1 = this;
            com.apple.android.music.newtab.NewTabViewModel r0 = r1.t1()
            if (r0 == 0) goto L9
            r0.getPageRecoId()
        L9:
            com.apple.android.music.newtab.NewTabViewModel r1 = r1.t1()
            if (r1 == 0) goto L14
            java.lang.String r1 = r1.getPageRecoId()
            return r1
        L14:
            r1 = 0
            return r1
    }

    @Override // Yb.f
    public final void PageContent(p506z0.InterfaceC6988n r3, int r4) {
            r2 = this;
            r4 = 1679594122(0x641c928a, float:1.1553005E22)
            r3.P(r4)
            com.apple.android.music.newtab.NewTabViewModel r4 = r2.t1()
            Qj.x0 r4 = r4.getNewTabUiStateFlow()
            z0.t0 r4 = p333q3.b.c(r4, r3)
            java.lang.Object r0 = r4.getValue()
            com.apple.android.music.newtab.f r0 = (com.apple.android.music.newtab.f) r0
            r0.toString()
            z0.E1 r0 = Rb.n.f17013h
            O9.d r1 = r2.f45645b
            z0.P0 r0 = r0.b(r1)
            com.apple.android.music.newtab.NewTabFragment$a r1 = new com.apple.android.music.newtab.NewTabFragment$a
            r1.<init>(r2, r4)
            r2 = -991681078(0xffffffffc4e425ca, float:-1825.1809)
            r4 = 1
            H0.h r2 = H0.i.c(r2, r4, r1, r3)
            r4 = 56
            p506z0.F.a(r0, r2, r3, r4)
            r3.J()
            return
    }

    @Override // Yb.i
    public final Zb.g getLockupFactory() {
            r0 = this;
            O9.d r0 = r0.f45645b
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPage() {
            r1 = this;
            java.lang.String r1 = r1.getMetricPageId()
            java.lang.String r0 = "New_"
            java.lang.String r1 = r0.concat(r1)
            return r1
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageContext() {
            r0 = this;
            java.lang.String r0 = "New"
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.util.HashMap<java.lang.String, java.lang.Object> getMetricPageDetails() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageId() {
            r0 = this;
            com.apple.android.music.newtab.NewTabViewModel r0 = r0.t1()
            java.lang.String r0 = r0.getPageId()
            if (r0 != 0) goto Lc
            java.lang.String r0 = "MusicBrowseNavigation"
        Lc:
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageType() {
            r0 = this;
            java.lang.String r0 = "New"
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageUrl() {
            r0 = this;
            java.lang.String r0 = r0.getPageUrl()
            if (r0 != 0) goto L8
            java.lang.String r0 = ""
        L8:
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final int getOptionsMenuLayout() {
            r0 = this;
            r0 = 2131689483(0x7f0f000b, float:1.9007983E38)
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final java.lang.String getPageUrl() {
            r3 = this;
            com.apple.android.music.storeapi.model.BagConfig r0 = H.C1151a.b()
            if (r0 == 0) goto Lc
            java.lang.String r0 = r0.getMediaApiDefaultDomain()
            if (r0 != 0) goto Le
        Lc:
            java.lang.String r0 = "amp-api.music.apple.com"
        Le:
            com.apple.android.music.newtab.NewTabViewModel r3 = r3.t1()
            java.lang.String r3 = r3.getRootUrl()
            if (r3 == 0) goto L34
            android.net.Uri$Builder r1 = new android.net.Uri$Builder
            r1.<init>()
            java.lang.String r2 = "https"
            android.net.Uri$Builder r1 = r1.scheme(r2)
            android.net.Uri$Builder r0 = r1.authority(r0)
            android.net.Uri$Builder r3 = r0.path(r3)
            android.net.Uri r3 = r3.build()
            java.lang.String r3 = r3.toString()
            return r3
        L34:
            r3 = 0
            return r3
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final boolean isMetricImpressionEnabled() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // Yb.f, com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final android.view.View onCreateView(android.view.LayoutInflater r2, android.view.ViewGroup r3, android.os.Bundle r4) {
            r1 = this;
            java.lang.String r0 = "inflater"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "new"
            r1.setPlayActivityFeatureName(r0)
            android.view.View r1 = super.onCreateView(r2, r3, r4)
            return r1
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onFragmentChange(boolean r1) {
            r0 = this;
            super.onFragmentChange(r1)
            if (r1 == 0) goto Lc
            com.apple.android.music.newtab.NewTabViewModel r0 = r0.t1()
            r0.reload()
        Lc:
            return
    }

    @Override // com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStart() {
            r0 = this;
            super.onStart()
            com.apple.android.music.newtab.NewTabViewModel r0 = r0.t1()
            r0.reload()
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onSubscriptionStatusUpdateEvent(I7.b r2) {
            r1 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.l.g(r2, r0)
            super.onSubscriptionStatusUpdateEvent(r2)
            com.apple.android.music.newtab.NewTabViewModel r1 = r1.t1()
            r1.reload()
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void refreshViews() {
            r0 = this;
            com.apple.android.music.newtab.NewTabViewModel r0 = r0.t1()
            r0.reload()
            return
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void reload() {
            r0 = this;
            com.apple.android.music.newtab.NewTabViewModel r0 = r0.t1()
            r0.reload()
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void reloadFromFavoriteUpdateEvent(com.apple.android.music.common.v0 r2) {
            r1 = this;
            java.lang.String r0 = "newFavoriteStateItem"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.newtab.NewTabViewModel r1 = r1.t1()
            r1.reload()
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void reloadViews() {
            r0 = this;
            com.apple.android.music.newtab.NewTabViewModel r0 = r0.t1()
            r0.reload()
            return
    }

    public final com.apple.android.music.newtab.NewTabViewModel t1() {
            r0 = this;
            androidx.lifecycle.d0 r0 = r0.f45644a
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.newtab.NewTabViewModel r0 = (com.apple.android.music.newtab.NewTabViewModel) r0
            return r0
    }
}
