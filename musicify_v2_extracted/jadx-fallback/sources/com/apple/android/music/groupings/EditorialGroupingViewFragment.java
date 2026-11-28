package com.apple.android.music.groupings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/groupings/EditorialGroupingViewFragment;", "Lcom/apple/android/music/common/BaseActivityFragment;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EditorialGroupingViewFragment extends com.apple.android.music.common.BaseActivityFragment {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ int f43256j = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p020ai.t f43257a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p338q8.AbstractC6226z4 f43258b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.apple.android.music.groupings.EditorialGroupingEpoxyController f43259c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.lifecycle.d0 f43260d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.lifecycle.d0 f43261e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public X8.C2736u f43262f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public X8.C2737v f43263g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Nj.J0 f43264h;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f43265a = null;

        static {
                com.apple.android.music.common.U0[] r0 = com.apple.android.music.common.U0.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.android.music.common.U0 r1 = com.apple.android.music.common.U0.SUCCESS     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                com.apple.android.music.common.U0 r1 = com.apple.android.music.common.U0.NETWORK_FAIL     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                com.apple.android.music.common.U0 r1 = com.apple.android.music.common.U0.FAIL     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                com.apple.android.music.common.U0 r1 = com.apple.android.music.common.U0.FAIL_RETRY_SUGGESTED     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                com.apple.android.music.groupings.EditorialGroupingViewFragment.a.f43265a = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.groupings.EditorialGroupingViewFragment f43266a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f43267b;

        public b(com.apple.android.music.groupings.EditorialGroupingViewFragment r1, p020ai.k r2) {
                r0 = this;
                r0.f43266a = r1
                r0.f43267b = r2
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r2 = this;
                java.lang.Object r0 = r2.f43267b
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
                com.apple.android.music.groupings.EditorialGroupingViewFragment r2 = r2.f43266a
                androidx.lifecycle.e0$c r2 = r2.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r2, r0)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<androidx.fragment.app.ComponentCallbacksC2867o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.groupings.EditorialGroupingViewFragment f43268a;

        public c(com.apple.android.music.groupings.EditorialGroupingViewFragment r1) {
                r0 = this;
                r0.f43268a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.fragment.app.ComponentCallbacksC2867o invoke() {
                r0 = this;
                com.apple.android.music.groupings.EditorialGroupingViewFragment r0 = r0.f43268a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.groupings.EditorialGroupingViewFragment.c f43269a;

        public d(com.apple.android.music.groupings.EditorialGroupingViewFragment.c r1) {
                r0 = this;
                r0.f43269a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
                r0 = this;
                com.apple.android.music.groupings.EditorialGroupingViewFragment$c r0 = r0.f43269a
                java.lang.Object r0 = r0.invoke()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f43270a;

        public e(p020ai.k r1) {
                r0 = this;
                r0.f43270a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                java.lang.Object r0 = r0.f43270a
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f43271a;

        public f(p020ai.k r1) {
                r0 = this;
                r0.f43271a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r1 = this;
                java.lang.Object r1 = r1.f43271a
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
    public static final class g extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.groupings.EditorialGroupingViewFragment f43272a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f43273b;

        public g(com.apple.android.music.groupings.EditorialGroupingViewFragment r1, p020ai.k r2) {
                r0 = this;
                r0.f43272a = r1
                r0.f43273b = r2
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r2 = this;
                java.lang.Object r0 = r2.f43273b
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
                com.apple.android.music.groupings.EditorialGroupingViewFragment r2 = r2.f43272a
                androidx.lifecycle.e0$c r2 = r2.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r2, r0)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends kotlin.jvm.internal.n implements p308oi.a<androidx.fragment.app.ComponentCallbacksC2867o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.groupings.EditorialGroupingViewFragment f43274a;

        public h(com.apple.android.music.groupings.EditorialGroupingViewFragment r1) {
                r0 = this;
                r0.f43274a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.fragment.app.ComponentCallbacksC2867o invoke() {
                r0 = this;
                com.apple.android.music.groupings.EditorialGroupingViewFragment r0 = r0.f43274a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.groupings.EditorialGroupingViewFragment.h f43275a;

        public i(com.apple.android.music.groupings.EditorialGroupingViewFragment.h r1) {
                r0 = this;
                r0.f43275a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
                r0 = this;
                com.apple.android.music.groupings.EditorialGroupingViewFragment$h r0 = r0.f43275a
                java.lang.Object r0 = r0.invoke()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f43276a;

        public j(p020ai.k r1) {
                r0 = this;
                r0.f43276a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                java.lang.Object r0 = r0.f43276a
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class k extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f43277a;

        public k(p020ai.k r1) {
                r0 = this;
                r0.f43277a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r1 = this;
                java.lang.Object r1 = r1.f43277a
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

    public EditorialGroupingViewFragment() {
            r7 = this;
            r7.<init>()
            Rb.l r0 = new Rb.l
            r1 = 2
            r0.<init>(r1)
            ai.t r0 = p020ai.l.b(r0)
            r7.f43257a = r0
            com.apple.android.music.groupings.EditorialGroupingViewFragment$c r0 = new com.apple.android.music.groupings.EditorialGroupingViewFragment$c
            r0.<init>(r7)
            ai.m r1 = p020ai.m.NONE
            com.apple.android.music.groupings.EditorialGroupingViewFragment$d r2 = new com.apple.android.music.groupings.EditorialGroupingViewFragment$d
            r2.<init>(r0)
            ai.k r0 = p020ai.l.a(r1, r2)
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.groupings.EditorialGroupingPageViewModel> r3 = com.apple.android.music.groupings.EditorialGroupingPageViewModel.class
            vi.d r3 = r2.b(r3)
            com.apple.android.music.groupings.EditorialGroupingViewFragment$e r4 = new com.apple.android.music.groupings.EditorialGroupingViewFragment$e
            r4.<init>(r0)
            com.apple.android.music.groupings.EditorialGroupingViewFragment$f r5 = new com.apple.android.music.groupings.EditorialGroupingViewFragment$f
            r5.<init>(r0)
            com.apple.android.music.groupings.EditorialGroupingViewFragment$g r6 = new com.apple.android.music.groupings.EditorialGroupingViewFragment$g
            r6.<init>(r7, r0)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r7, r3, r4, r5, r6)
            r7.f43260d = r0
            com.apple.android.music.groupings.EditorialGroupingViewFragment$h r0 = new com.apple.android.music.groupings.EditorialGroupingViewFragment$h
            r0.<init>(r7)
            com.apple.android.music.groupings.EditorialGroupingViewFragment$i r3 = new com.apple.android.music.groupings.EditorialGroupingViewFragment$i
            r3.<init>(r0)
            ai.k r0 = p020ai.l.a(r1, r3)
            java.lang.Class<com.apple.android.music.viewmodel.SocialBadgingViewModel> r1 = com.apple.android.music.viewmodel.SocialBadgingViewModel.class
            vi.d r1 = r2.b(r1)
            com.apple.android.music.groupings.EditorialGroupingViewFragment$j r2 = new com.apple.android.music.groupings.EditorialGroupingViewFragment$j
            r2.<init>(r0)
            com.apple.android.music.groupings.EditorialGroupingViewFragment$k r3 = new com.apple.android.music.groupings.EditorialGroupingViewFragment$k
            r3.<init>(r0)
            com.apple.android.music.groupings.EditorialGroupingViewFragment$b r4 = new com.apple.android.music.groupings.EditorialGroupingViewFragment$b
            r4.<init>(r7, r0)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r7, r1, r2, r3, r4)
            r7.f43261e = r0
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final boolean adapterAllowsExternalRefresh() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p160h8.b
    public final com.apple.android.music.common.I0.b getCallback() {
            r0 = this;
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p160h8.b
    public final androidx.recyclerview.widget.RecyclerView getRecyclerView() {
            r0 = this;
            q8.z4 r0 = r0.f43258b
            if (r0 == 0) goto L7
            com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView r0 = r0.f74027a0
            return r0
        L7:
            java.lang.String r0 = "binding"
            kotlin.jvm.internal.l.m(r0)
            r0 = 0
            throw r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p160h8.b
    public final java.util.List<p160h8.a> getTitleScrollListenerViewBundles() {
            r0 = this;
            ai.t r0 = r0.f43257a
            java.lang.Object r0 = r0.getValue()
            java.util.List r0 = (java.util.List) r0
            return r0
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onActivityCreated(android.os.Bundle r2) {
            r1 = this;
            super.onActivityCreated(r2)
            if (r2 == 0) goto L15
            java.lang.String r0 = "saved_state_view_holders"
            boolean r0 = r2.containsKey(r0)
            if (r0 == 0) goto L15
            com.apple.android.music.groupings.EditorialGroupingEpoxyController r1 = r1.f43259c
            if (r1 == 0) goto L14
            r1.onRestoreInstanceState(r2)
        L14:
            return
        L15:
            com.apple.android.music.groupings.EditorialGroupingPageViewModel r2 = r1.r1()
            com.apple.android.music.groupings.EditorialGroupingEpoxyController r1 = r1.f43259c
            r2.onRestoreInstanceState(r1)
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(android.os.Bundle r2) {
            r1 = this;
            super.onCreate(r2)
            X8.u r2 = new X8.u
            r0 = 0
            r2.<init>(r1, r0)
            r1.f43262f = r2
            X8.v r2 = new X8.v
            r2.<init>(r1, r0)
            r1.f43263g = r2
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final android.view.View onCreateView(android.view.LayoutInflater r4, android.view.ViewGroup r5, android.os.Bundle r6) {
            r3 = this;
            java.lang.String r0 = "inflater"
            kotlin.jvm.internal.l.g(r4, r0)
            super.onCreateView(r4, r5, r6)
            java.lang.String r6 = "new"
            r3.setPlayActivityFeatureName(r6)
            q8.W2 r6 = androidx.databinding.g.f30585b
            r0 = 2131558978(0x7f0d0242, float:1.8743287E38)
            r1 = 0
            androidx.databinding.ViewDataBinding r4 = androidx.databinding.g.d(r4, r0, r5, r1, r6)
            q8.z4 r4 = (p338q8.AbstractC6226z4) r4
            r3.f43258b = r4
            com.apple.android.music.groupings.EditorialGroupingEpoxyController r4 = new com.apple.android.music.groupings.EditorialGroupingEpoxyController
            androidx.fragment.app.t r5 = r3.requireActivity()
            java.lang.String r6 = "requireActivity(...)"
            kotlin.jvm.internal.l.f(r5, r6)
            Xa.b r6 = new Xa.b
            androidx.lifecycle.C r0 = r3.getViewLifecycleOwner()
            java.lang.String r1 = "getViewLifecycleOwner(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            androidx.lifecycle.d0 r2 = r3.f43261e
            java.lang.Object r2 = r2.getValue()
            com.apple.android.music.viewmodel.SocialBadgingViewModel r2 = (com.apple.android.music.viewmodel.SocialBadgingViewModel) r2
            r6.<init>(r0, r2)
            androidx.lifecycle.C r0 = r3.getViewLifecycleOwner()
            kotlin.jvm.internal.l.f(r0, r1)
            r4.<init>(r5, r6, r0)
            q8.z4 r5 = r3.f43258b
            r6 = 0
            java.lang.String r0 = "binding"
            if (r5 == 0) goto L5f
            com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView r5 = r5.f74027a0
            r5.setController(r4)
            r3.f43259c = r4
            q8.z4 r3 = r3.f43258b
            if (r3 == 0) goto L5b
            android.view.View r3 = r3.f30564d
            return r3
        L5b:
            kotlin.jvm.internal.l.m(r0)
            throw r6
        L5f:
            kotlin.jvm.internal.l.m(r0)
            throw r6
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroyView() {
            r2 = this;
            super.onDestroyView()
            q8.z4 r0 = r2.f43258b
            r1 = 0
            if (r0 == 0) goto L10
            com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView r0 = r0.f74027a0
            r0.z0()
            r2.f43259c = r1
            return
        L10:
            java.lang.String r2 = "binding"
            kotlin.jvm.internal.l.m(r2)
            throw r1
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onPause() {
            r1 = this;
            super.onPause()
            com.apple.android.music.groupings.EditorialGroupingPageViewModel r0 = r1.r1()
            com.apple.android.music.groupings.EditorialGroupingEpoxyController r1 = r1.f43259c
            r0.onSaveInstanceState(r1)
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onSaveInstanceState(android.os.Bundle r2) {
            r1 = this;
            java.lang.String r0 = "outState"
            kotlin.jvm.internal.l.g(r2, r0)
            super.onSaveInstanceState(r2)
            boolean r0 = r1.isCurrentNavigationDestination()
            if (r0 == 0) goto L15
            com.apple.android.music.groupings.EditorialGroupingEpoxyController r1 = r1.f43259c
            if (r1 == 0) goto L15
            r1.onSaveInstanceState(r2)
        L15:
            return
    }

    @Override // com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStart() {
            r2 = this;
            super.onStart()
            com.apple.android.music.groupings.EditorialGroupingEpoxyController r0 = r2.f43259c
            if (r0 == 0) goto Le
            N8.d r1 = r2.getMetricImpressionLogger()
            r0.setImpressionLogger(r1)
        Le:
            r2.reload()
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(android.view.View r4, android.os.Bundle r5) {
            r3 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r4, r0)
            super.onViewCreated(r4, r5)
            q8.z4 r4 = r3.f43258b
            r5 = 0
            if (r4 == 0) goto L6e
            com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView r4 = r4.f74027a0
            java.lang.String r0 = "groupingRecycler"
            kotlin.jvm.internal.l.f(r4, r0)
            androidx.lifecycle.C r0 = r3.getViewLifecycleOwner()
            java.lang.String r1 = "getViewLifecycleOwner(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            com.apple.android.music.viewmodel.FloatingElementsViewModel r1 = r3.getFloatingElementsViewModel()
            androidx.lifecycle.H r1 = r1.getContainerBottomGradientOverlayColor()
            r2 = 1
            com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.a.d(r4, r0, r1, r2)
            android.view.View r4 = r3.getView()
            if (r4 == 0) goto L39
            r5 = 2131362134(0x7f0a0156, float:1.834404E38)
            android.view.View r4 = r4.findViewById(r5)
            r5 = r4
            eightbitlab.com.blurview.BlurTarget r5 = (eightbitlab.com.blurview.BlurTarget) r5
        L39:
            android.view.View r4 = r3.getView()
            if (r4 == 0) goto L5f
            r0 = 2131362804(0x7f0a03f4, float:1.8345399E38)
            android.view.View r4 = r4.findViewById(r0)
            androidx.compose.ui.platform.ComposeView r4 = (androidx.compose.ui.platform.ComposeView) r4
            if (r4 == 0) goto L5f
            p1.i1$c r0 = p1.i1.c.f67935a
            r4.setViewCompositionStrategy(r0)
            X8.c r0 = new X8.c
            r0.<init>(r5)
            H0.h r5 = new H0.h
            r1 = -8775189(0xffffffffff7a19eb, float:-3.3244157E38)
            r5.<init>(r1, r0, r2)
            r4.setContent(r5)
        L5f:
            com.apple.android.music.groupings.EditorialGroupingPageViewModel r4 = r3.r1()
            android.os.Bundle r5 = r3.getArguments()
            r4.withArguments(r5)
            r3.t1()
            return
        L6e:
            java.lang.String r3 = "binding"
            kotlin.jvm.internal.l.m(r3)
            throw r5
    }

    public final com.apple.android.music.groupings.EditorialGroupingPageViewModel r1() {
            r0 = this;
            androidx.lifecycle.d0 r0 = r0.f43260d
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.groupings.EditorialGroupingPageViewModel r0 = (com.apple.android.music.groupings.EditorialGroupingPageViewModel) r0
            return r0
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void reload() {
            r0 = this;
            r0.removeErrorPage()
            r0.t1()
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void reloadFromFavoriteUpdateEvent(com.apple.android.music.common.v0 r2) {
            r1 = this;
            java.lang.String r0 = "newFavoriteStateItem"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.groupings.EditorialGroupingPageViewModel r1 = r1.r1()
            r1.loadGroupingsPageResponse()
            return
    }

    public final boolean s1() {
            r2 = this;
            androidx.recyclerview.widget.RecyclerView r2 = r2.getRecyclerView()
            r0 = 0
            if (r2 == 0) goto Lc
            androidx.recyclerview.widget.RecyclerView$f r2 = r2.getAdapter()
            goto Ld
        Lc:
            r2 = r0
        Ld:
            boolean r1 = r2 instanceof com.airbnb.epoxy.C3241s
            if (r1 == 0) goto L14
            r0 = r2
            com.airbnb.epoxy.s r0 = (com.airbnb.epoxy.C3241s) r0
        L14:
            r2 = 0
            if (r0 == 0) goto L1c
            int r0 = r0.l
            if (r0 <= 0) goto L1c
            r2 = 1
        L1c:
            return r2
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void showLoader(boolean r4) {
            r3 = this;
            if (r4 == 0) goto L11
            com.apple.android.music.groupings.EditorialGroupingEpoxyController r0 = r3.f43259c
            if (r0 == 0) goto L1f
            com.airbnb.epoxy.s r0 = r0.getAdapter()
            if (r0 == 0) goto L1f
            int r0 = r0.l
            if (r0 <= 0) goto L1f
            return
        L11:
            Nj.J0 r0 = r3.f43264h
            if (r0 == 0) goto L1f
            java.util.concurrent.CancellationException r1 = new java.util.concurrent.CancellationException
            java.lang.String r2 = "Loader is explicitly dismissed; cancel the Browse page request wait task."
            r1.<init>(r2)
            r0.Q(r1)
        L1f:
            super.showLoader(r4)
            return
    }

    public final void t1() {
            r4 = this;
            boolean r0 = r4.initLoadContent()
            if (r0 == 0) goto L6f
            Nj.J0 r0 = r4.f43264h
            if (r0 != 0) goto L6f
            r0 = 1
            r4.showLoader(r0)
            Nj.J0 r0 = r4.f43264h
            if (r0 == 0) goto L1c
            java.util.concurrent.CancellationException r1 = new java.util.concurrent.CancellationException
            java.lang.String r2 = "Reloading Browse page content; cancel the previous wait task"
            r1.<init>(r2)
            r0.a(r1)
        L1c:
            androidx.lifecycle.C r0 = r4.getViewLifecycleOwner()
            java.lang.String r1 = "getViewLifecycleOwner(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            androidx.lifecycle.x r0 = E.a.g(r0)
            X8.w r1 = new X8.w
            r2 = 2
            r3 = 0
            r1.<init>(r2, r3)
            r2 = 3
            Nj.J0 r0 = Nj.C1699g.c(r0, r3, r3, r1, r2)
            Ck.l0 r1 = new Ck.l0
            r2 = 1
            r1.<init>(r4, r2)
            r0.G(r1)
            r4.f43264h = r0
            X8.u r0 = r4.f43262f
            if (r0 == 0) goto L54
            com.apple.android.music.groupings.EditorialGroupingPageViewModel r1 = r4.r1()
            androidx.lifecycle.H r1 = r1.loadGroupingsPageResponse()
            androidx.lifecycle.C r2 = r4.getViewLifecycleOwner()
            r1.observe(r2, r0)
            goto L58
        L54:
            r0 = 0
            r4.showLoader(r0)
        L58:
            X8.v r0 = r4.f43263g
            if (r0 == 0) goto L6f
            androidx.lifecycle.d0 r1 = r4.f43261e
            java.lang.Object r1 = r1.getValue()
            com.apple.android.music.viewmodel.SocialBadgingViewModel r1 = (com.apple.android.music.viewmodel.SocialBadgingViewModel) r1
            androidx.lifecycle.H r1 = r1.getSocialBadgingLiveResult()
            androidx.lifecycle.C r4 = r4.getViewLifecycleOwner()
            r1.observe(r4, r0)
        L6f:
            return
    }
}
