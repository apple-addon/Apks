package com.apple.android.music.library2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/apple/android/music/library2/LibraryTabbedContentFragment;", "Lcom/apple/android/music/common/BaseActivityFragment;", "Lcom/apple/android/music/library2/J;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LibraryTabbedContentFragment extends com.apple.android.music.common.BaseActivityFragment implements com.apple.android.music.library2.J {

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public static final /* synthetic */ int f44138W = 0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public com.apple.android.music.library2.y f44139H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public Nj.J0 f44140L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public Nj.J0 f44141M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public Nj.J0 f44142Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final com.apple.android.music.common.B f44143T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public int f44144U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final p020ai.t f44145V;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Nj.InterfaceC1721r0 f44146a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Nj.InterfaceC1721r0 f44147b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Nj.InterfaceC1721r0 f44148c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent f44149d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f44150e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public p338q8.H4 f44151f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.apple.android.music.library2.H f44152g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.google.android.material.tabs.c f44153h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final androidx.lifecycle.d0 f44154j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final androidx.lifecycle.d0 f44155k;
    public final androidx.lifecycle.d0 l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public com.apple.android.music.common.actionsheet.b0 f44156x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public com.apple.android.music.library2.x f44157y;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f44158a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f44159b = null;

        static {
                com.apple.android.music.library.model.LibraryState[] r0 = com.apple.android.music.library.model.LibraryState.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                r1 = 1
                com.apple.android.music.library.model.LibraryState r2 = com.apple.android.music.library.model.LibraryState.NORMAL     // Catch: java.lang.NoSuchFieldError -> L10
                int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r0[r2] = r1     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                r2 = 2
                com.apple.android.music.library.model.LibraryState r3 = com.apple.android.music.library.model.LibraryState.LIBRARY_EDIT_CATEGORIES     // Catch: java.lang.NoSuchFieldError -> L19
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r0[r3] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                com.apple.android.music.library2.LibraryTabbedContentFragment.a.f44158a = r0
                Q7.e$a[] r0 = Q7.e.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                Q7.e$a r3 = Q7.e.a.MLI_INITIATE_IMPORT     // Catch: java.lang.NoSuchFieldError -> L2a
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2a
                r0[r3] = r1     // Catch: java.lang.NoSuchFieldError -> L2a
            L2a:
                Q7.e$a r1 = Q7.e.a.MLI_PROGRESS_INDICATOR     // Catch: java.lang.NoSuchFieldError -> L32
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L32
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L32
            L32:
                Q7.e$a r1 = Q7.e.a.MLI_CONNECTIVITY     // Catch: java.lang.NoSuchFieldError -> L3b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3b
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3b
            L3b:
                Q7.e$a r1 = Q7.e.a.MLI_COMPLETION     // Catch: java.lang.NoSuchFieldError -> L44
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L44
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L44
            L44:
                com.apple.android.music.library2.LibraryTabbedContentFragment.a.f44159b = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library2.LibraryTabbedContentFragment f44160a;

        public b(com.apple.android.music.library2.LibraryTabbedContentFragment r1) {
                r0 = this;
                r0.f44160a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                com.apple.android.music.library2.LibraryTabbedContentFragment r0 = r0.f44160a
                androidx.fragment.app.t r0 = r0.requireActivity()
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library2.LibraryTabbedContentFragment f44161a;

        public c(com.apple.android.music.library2.LibraryTabbedContentFragment r1) {
                r0 = this;
                r0.f44161a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r0 = this;
                com.apple.android.music.library2.LibraryTabbedContentFragment r0 = r0.f44161a
                androidx.fragment.app.t r0 = r0.requireActivity()
                s3.a r0 = r0.getDefaultViewModelCreationExtras()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library2.LibraryTabbedContentFragment f44162a;

        public d(com.apple.android.music.library2.LibraryTabbedContentFragment r1) {
                r0 = this;
                r0.f44162a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r1 = this;
                com.apple.android.music.library2.LibraryTabbedContentFragment r1 = r1.f44162a
                androidx.fragment.app.t r1 = r1.requireActivity()
                androidx.lifecycle.e0$c r1 = r1.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "requireActivity().defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r1, r0)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library2.LibraryTabbedContentFragment f44163a;

        public e(com.apple.android.music.library2.LibraryTabbedContentFragment r1) {
                r0 = this;
                r0.f44163a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                com.apple.android.music.library2.LibraryTabbedContentFragment r0 = r0.f44163a
                androidx.fragment.app.t r0 = r0.requireActivity()
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library2.LibraryTabbedContentFragment f44164a;

        public f(com.apple.android.music.library2.LibraryTabbedContentFragment r1) {
                r0 = this;
                r0.f44164a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r0 = this;
                com.apple.android.music.library2.LibraryTabbedContentFragment r0 = r0.f44164a
                androidx.fragment.app.t r0 = r0.requireActivity()
                s3.a r0 = r0.getDefaultViewModelCreationExtras()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library2.LibraryTabbedContentFragment f44165a;

        public g(com.apple.android.music.library2.LibraryTabbedContentFragment r1) {
                r0 = this;
                r0.f44165a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r1 = this;
                com.apple.android.music.library2.LibraryTabbedContentFragment r1 = r1.f44165a
                androidx.fragment.app.t r1 = r1.requireActivity()
                androidx.lifecycle.e0$c r1 = r1.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "requireActivity().defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r1, r0)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library2.LibraryTabbedContentFragment f44166a;

        public h(com.apple.android.music.library2.LibraryTabbedContentFragment r1) {
                r0 = this;
                r0.f44166a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                com.apple.android.music.library2.LibraryTabbedContentFragment r0 = r0.f44166a
                androidx.fragment.app.t r0 = r0.requireActivity()
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library2.LibraryTabbedContentFragment f44167a;

        public i(com.apple.android.music.library2.LibraryTabbedContentFragment r1) {
                r0 = this;
                r0.f44167a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r0 = this;
                com.apple.android.music.library2.LibraryTabbedContentFragment r0 = r0.f44167a
                androidx.fragment.app.t r0 = r0.requireActivity()
                s3.a r0 = r0.getDefaultViewModelCreationExtras()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library2.LibraryTabbedContentFragment f44168a;

        public j(com.apple.android.music.library2.LibraryTabbedContentFragment r1) {
                r0 = this;
                r0.f44168a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r1 = this;
                com.apple.android.music.library2.LibraryTabbedContentFragment r1 = r1.f44168a
                androidx.fragment.app.t r1 = r1.requireActivity()
                androidx.lifecycle.e0$c r1 = r1.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "requireActivity().defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r1, r0)
                return r1
        }
    }




    public LibraryTabbedContentFragment() {
            r5 = this;
            r5.<init>()
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.common.ActivityViewModel> r1 = com.apple.android.music.common.ActivityViewModel.class
            vi.d r1 = r0.b(r1)
            com.apple.android.music.library2.LibraryTabbedContentFragment$b r2 = new com.apple.android.music.library2.LibraryTabbedContentFragment$b
            r2.<init>(r5)
            com.apple.android.music.library2.LibraryTabbedContentFragment$c r3 = new com.apple.android.music.library2.LibraryTabbedContentFragment$c
            r3.<init>(r5)
            com.apple.android.music.library2.LibraryTabbedContentFragment$d r4 = new com.apple.android.music.library2.LibraryTabbedContentFragment$d
            r4.<init>(r5)
            androidx.lifecycle.d0 r1 = androidx.fragment.app.a0.a(r5, r1, r2, r3, r4)
            r5.f44154j = r1
            java.lang.Class<com.apple.android.music.common.banner.ActionBannerViewModel> r1 = com.apple.android.music.common.banner.ActionBannerViewModel.class
            vi.d r1 = r0.b(r1)
            com.apple.android.music.library2.LibraryTabbedContentFragment$e r2 = new com.apple.android.music.library2.LibraryTabbedContentFragment$e
            r2.<init>(r5)
            com.apple.android.music.library2.LibraryTabbedContentFragment$f r3 = new com.apple.android.music.library2.LibraryTabbedContentFragment$f
            r3.<init>(r5)
            com.apple.android.music.library2.LibraryTabbedContentFragment$g r4 = new com.apple.android.music.library2.LibraryTabbedContentFragment$g
            r4.<init>(r5)
            androidx.lifecycle.d0 r1 = androidx.fragment.app.a0.a(r5, r1, r2, r3, r4)
            r5.f44155k = r1
            java.lang.Class<com.apple.android.music.mli.MLIViewModel> r1 = com.apple.android.music.mli.MLIViewModel.class
            vi.d r0 = r0.b(r1)
            com.apple.android.music.library2.LibraryTabbedContentFragment$h r1 = new com.apple.android.music.library2.LibraryTabbedContentFragment$h
            r1.<init>(r5)
            com.apple.android.music.library2.LibraryTabbedContentFragment$i r2 = new com.apple.android.music.library2.LibraryTabbedContentFragment$i
            r2.<init>(r5)
            com.apple.android.music.library2.LibraryTabbedContentFragment$j r3 = new com.apple.android.music.library2.LibraryTabbedContentFragment$j
            r3.<init>(r5)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r5, r0, r1, r2, r3)
            r5.l = r0
            com.apple.android.music.common.B r0 = new com.apple.android.music.common.B
            r0.<init>()
            r5.f44143T = r0
            r0 = -1
            r5.f44144U = r0
            F7.v r0 = new F7.v
            r1 = 3
            r0.<init>(r5, r1)
            ai.t r0 = p020ai.l.b(r0)
            r5.f44145V = r0
            return
    }

    public static boolean r1(com.apple.android.music.library2.LibraryTabbedContentFragment r1, android.view.MenuItem r2) {
            java.lang.String r0 = "menuItem"
            kotlin.jvm.internal.l.g(r2, r0)
            boolean r1 = super.onOptionsItemSelected(r2)
            return r1
    }

    public static boolean s1(com.apple.android.music.library2.LibraryTabbedContentFragment r0) {
            boolean r0 = super.onBackPressed()
            return r0
    }

    @Override // com.apple.android.music.library2.J
    public final void F() {
            r6 = this;
            Nj.r0 r0 = r6.f44147b
            if (r0 == 0) goto L9
            java.lang.String r1 = "Showing MediaLibrary content now. No longer need to observe initial library state for progress bars."
            J3.I.a(r0, r1)
        L9:
            r0 = 1
            r6.setToolbarCollapseViewVisible(r0)
            kc.a r1 = r6.t1()
            r6.initializeToolbarCollapseViewVisible(r1)
            q8.H4 r1 = r6.f44151f
            r2 = 0
            if (r1 == 0) goto Lc8
            com.google.android.material.tabs.TabLayout r1 = r1.f70085b0
            java.lang.String r3 = "slidingTabs"
            kotlin.jvm.internal.l.f(r1, r3)
            com.apple.android.music.library2.LibraryViewModel r3 = r6.getLibraryViewModel()
            com.apple.android.music.library.model.LibraryState r3 = r3.getCurrentLibraryState()
            com.apple.android.music.library.model.LibraryState r4 = com.apple.android.music.library.model.LibraryState.LIBRARY_EDIT_CATEGORIES
            r5 = 0
            if (r3 == r4) goto L2f
            r3 = r5
            goto L31
        L2f:
            r3 = 8
        L31:
            r1.setVisibility(r3)
            r6.removeErrorPage()
            r6.u1()
            Nj.J0 r1 = r6.f44140L
            if (r1 != 0) goto Lc7
            r6.showLoader(r0)
            Nj.J0 r1 = r6.f44140L
            if (r1 == 0) goto L4f
            java.util.concurrent.CancellationException r3 = new java.util.concurrent.CancellationException
            java.lang.String r4 = "Reloading Library content; cancel the previous wait task"
            r3.<init>(r4)
            r1.a(r3)
        L4f:
            androidx.lifecycle.C r1 = r6.getViewLifecycleOwner()
            java.lang.String r3 = "getViewLifecycleOwner(...)"
            kotlin.jvm.internal.l.f(r1, r3)
            androidx.lifecycle.x r1 = E.a.g(r1)
            com.apple.android.music.library2.A r3 = new com.apple.android.music.library2.A
            r4 = 2
            r3.<init>(r4, r2)
            r4 = 3
            Nj.J0 r1 = Nj.C1699g.c(r1, r2, r2, r3, r4)
            U5.N r2 = new U5.N
            r3 = 5
            r2.<init>(r6, r3)
            r1.G(r2)
            r6.f44140L = r1
            boolean r1 = A.b.g()
            if (r1 == 0) goto Lc7
            Qb.a r1 = Qb.a.f15781a
            r1.getClass()
            boolean r1 = Qb.a.h()
            if (r1 == 0) goto Lc7
            r6.l(r0)
            com.apple.android.music.common.actionsheet.b0 r0 = r6.f44156x
            if (r0 == 0) goto L9a
            com.apple.android.music.library2.LibraryViewModel r1 = r6.getLibraryViewModel()
            androidx.lifecycle.H r1 = r1.getHeadersLiveResult()
            androidx.lifecycle.C r2 = r6.getViewLifecycleOwner()
            r1.observe(r2, r0)
            goto L9d
        L9a:
            r6.showLoader(r5)
        L9d:
            com.apple.android.music.library2.x r0 = r6.f44157y
            if (r0 == 0) goto Lb0
            com.apple.android.music.library2.LibraryViewModel r1 = r6.getLibraryViewModel()
            androidx.lifecycle.H r1 = r1.getLibraryStateLiveResult()
            androidx.lifecycle.C r2 = r6.getViewLifecycleOwner()
            r1.observe(r2, r0)
        Lb0:
            com.apple.android.music.library2.y r0 = r6.f44139H
            if (r0 == 0) goto Lc7
            androidx.lifecycle.d0 r1 = r6.f44155k
            java.lang.Object r1 = r1.getValue()
            com.apple.android.music.common.banner.ActionBannerViewModel r1 = (com.apple.android.music.common.banner.ActionBannerViewModel) r1
            androidx.lifecycle.H r1 = r1.getActionBannerLiveResult()
            androidx.lifecycle.C r6 = r6.getViewLifecycleOwner()
            r1.observe(r6, r0)
        Lc7:
            return
        Lc8:
            java.lang.String r6 = "binding"
            kotlin.jvm.internal.l.m(r6)
            throw r2
    }

    @Override // com.apple.android.music.library2.J
    public final Nj.InterfaceC1721r0 H0() {
            r0 = this;
            Nj.r0 r0 = r0.f44148c
            return r0
    }

    @Override // com.apple.android.music.library2.J
    public final com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent I() {
            r0 = this;
            com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent r0 = r0.f44149d
            return r0
    }

    @Override // com.apple.android.music.library2.J
    public final void P0(Nj.InterfaceC1721r0 r1) {
            r0 = this;
            r0.f44147b = r1
            return
    }

    @Override // com.apple.android.music.library2.J
    public final void Q(Nj.InterfaceC1721r0 r1) {
            r0 = this;
            r0.f44146a = r1
            return
    }

    @Override // com.apple.android.music.library2.J
    public final void Q0() {
            r1 = this;
            r0 = 1
            r1.f44150e = r0
            return
    }

    @Override // com.apple.android.music.library2.J
    public final void R0(Nj.J0 r1) {
            r0 = this;
            r0.f44141M = r1
            return
    }

    @Override // com.apple.android.music.library2.J
    public final void S(com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent r1) {
            r0 = this;
            r0.f44149d = r1
            return
    }

    @Override // com.apple.android.music.library2.J
    public final boolean V() {
            r2 = this;
            q8.H4 r0 = r2.f44151f
            if (r0 == 0) goto L20
            androidx.viewpager2.widget.ViewPager2 r0 = r0.f70084a0
            androidx.recyclerview.widget.RecyclerView$f r0 = r0.getAdapter()
            com.apple.android.music.library2.H r1 = r2.f44152g
            if (r0 != r1) goto L1e
            com.apple.android.music.library2.LibraryViewModel r2 = r2.getLibraryViewModel()
            androidx.lifecycle.H r2 = r2.getHeadersLiveResult()
            boolean r2 = r2.hasActiveObservers()
            if (r2 == 0) goto L1e
            r2 = 1
            return r2
        L1e:
            r2 = 0
            return r2
        L20:
            java.lang.String r2 = "binding"
            kotlin.jvm.internal.l.m(r2)
            r2 = 0
            throw r2
    }

    @Override // com.apple.android.music.library2.J
    public final void W(Nj.InterfaceC1721r0 r1) {
            r0 = this;
            r0.f44148c = r1
            return
    }

    @Override // com.apple.android.music.library2.J
    public final java.lang.String b0() {
            r0 = this;
            java.lang.String r0 = "LibraryTabbedContentFragment"
            return r0
    }

    @Override // com.apple.android.music.library2.J
    public final com.apple.android.music.common.views.Loader e0() {
            r1 = this;
            q8.H4 r1 = r1.f44151f
            if (r1 == 0) goto Lc
            java.lang.String r0 = "initImportProgressLoader"
            com.apple.android.music.common.views.Loader r1 = r1.f70082Y
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
        Lc:
            java.lang.String r1 = "binding"
            kotlin.jvm.internal.l.m(r1)
            r1 = 0
            throw r1
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p160h8.b
    public final com.apple.android.music.common.I0.b getCallback() {
            r0 = this;
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageContext() {
            r0 = this;
            java.lang.String r0 = "Library"
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.util.HashMap<java.lang.String, java.lang.Object> getMetricPageDetails() {
            r2 = this;
            Qb.a r0 = Qb.a.f15781a
            r0.getClass()
            boolean r0 = Qb.a.j()
            if (r0 == 0) goto L3f
            androidx.lifecycle.d0 r0 = r2.f44155k
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.common.banner.ActionBannerViewModel r0 = (com.apple.android.music.common.banner.ActionBannerViewModel) r0
            androidx.lifecycle.H r0 = r0.getActionBannerLiveResult()
            java.lang.Object r0 = r0.getValue()
            if (r0 == 0) goto L3d
            androidx.lifecycle.d0 r2 = r2.l
            java.lang.Object r2 = r2.getValue()
            com.apple.android.music.mli.MLIViewModel r2 = (com.apple.android.music.mli.MLIViewModel) r2
            com.apple.android.music.mli.n r2 = r2.getProgressStatus()
            java.lang.String r2 = r2.a()
            kotlin.Pair r0 = new kotlin.Pair
            java.lang.String r1 = "referralStatus"
            r0.<init>(r1, r2)
            kotlin.Pair[] r2 = new kotlin.Pair[]{r0}
            java.util.HashMap r2 = p042bi.H.r(r2)
            return r2
        L3d:
            r2 = 0
            return r2
        L3f:
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.String r0 = "name"
            java.lang.String r1 = "upsell"
            r2.<init>(r0, r1)
            kotlin.Pair[] r2 = new kotlin.Pair[]{r2}
            java.util.HashMap r2 = p042bi.H.r(r2)
            return r2
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageId() {
            r0 = this;
            java.lang.String r0 = "LibraryMenuSelection"
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageType() {
            r0 = this;
            java.lang.String r0 = "Library"
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageUrl() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final int getOptionsMenuLayout() {
            r0 = this;
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 == 0) goto L11
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            boolean r0 = r0.e0()
            if (r0 == 0) goto Lf
            goto L11
        Lf:
            r0 = 0
            return r0
        L11:
            r0 = 2131689483(0x7f0f000b, float:1.9007983E38)
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getRefUrl() {
            r0 = this;
            androidx.lifecycle.d0 r0 = r0.l
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.mli.MLIViewModel r0 = (com.apple.android.music.mli.MLIViewModel) r0
            java.lang.String r0 = r0.getMetricsRefUrl()
            return r0
    }

    @Override // com.apple.android.music.library2.J
    public final void k(java.lang.String r4, java.lang.String r5, java.lang.String r6, boolean r7) {
            r3 = this;
            com.apple.android.music.library2.H r0 = r3.f44152g
            r1 = 0
            if (r0 == 0) goto Lc
            java.util.List<? extends com.apple.android.music.library.model.LibrarySections> r0 = r0.l
            int r0 = r0.size()
            goto Ld
        Lc:
            r0 = r1
        Ld:
            boolean r2 = r3.V()
            if (r2 == 0) goto L31
            if (r0 <= 0) goto L31
            com.apple.android.music.library2.LibraryViewModel r0 = r3.getLibraryViewModel()
            Qj.x0 r0 = r0.getLibraryRefreshingState()
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L31
            com.apple.android.music.library2.LibraryViewModel r3 = r3.getLibraryViewModel()
            r3.updatePullToRefreshState(r1)
            return
        L31:
            super.k(r4, r5, r6, r7)
            return
    }

    @Override // com.apple.android.music.library2.J
    public final Nj.InterfaceC1721r0 m() {
            r0 = this;
            Nj.r0 r0 = r0.f44147b
            return r0
    }

    @Override // com.apple.android.music.library2.J
    public final void n(com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent r2) {
            r1 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.l.g(r2, r0)
            r2 = 1
            super.showLoader(r2)
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void observeChangesForNavigationFragment() {
            r3 = this;
            super.observeChangesForNavigationFragment()
            com.apple.android.music.viewmodel.d r0 = r3.observeChangesFromActivity
            if (r0 == 0) goto L3b
            if (r0 == 0) goto L17
            androidx.lifecycle.C r1 = r3.getViewLifecycleOwner()
            com.apple.android.music.library2.LibraryTabbedContentFragment$observeChangesForNavigationFragment$1 r2 = new com.apple.android.music.library2.LibraryTabbedContentFragment$observeChangesForNavigationFragment$1
            r2.<init>(r3, r1)
            r1 = 54
            r0.observeEvent(r1, r2)
        L17:
            com.apple.android.music.viewmodel.d r0 = r3.observeChangesFromActivity
            if (r0 == 0) goto L29
            androidx.lifecycle.C r1 = r3.getViewLifecycleOwner()
            com.apple.android.music.library2.LibraryTabbedContentFragment$observeChangesForNavigationFragment$2 r2 = new com.apple.android.music.library2.LibraryTabbedContentFragment$observeChangesForNavigationFragment$2
            r2.<init>(r3, r1)
            r1 = 53
            r0.observeEvent(r1, r2)
        L29:
            com.apple.android.music.viewmodel.d r0 = r3.observeChangesFromActivity
            if (r0 == 0) goto L3b
            androidx.lifecycle.C r1 = r3.getViewLifecycleOwner()
            com.apple.android.music.library2.LibraryTabbedContentFragment$observeChangesForNavigationFragment$3 r2 = new com.apple.android.music.library2.LibraryTabbedContentFragment$observeChangesForNavigationFragment$3
            r2.<init>(r3, r1)
            r3 = 79
            r0.observeEvent(r3, r2)
        L3b:
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a
    public final boolean onBackPressed() {
            r2 = this;
            O4.u r0 = new O4.u
            r1 = 4
            r0.<init>(r2, r1)
            boolean r2 = r2.o0(r0)
            return r2
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(android.os.Bundle r3) {
            r2 = this;
            super.onCreate(r3)
            com.apple.android.music.library2.LibraryViewModel r3 = r2.getLibraryViewModel()
            androidx.lifecycle.d0 r0 = r2.f44154j
            java.lang.Object r1 = r0.getValue()
            com.apple.android.music.common.ActivityViewModel r1 = (com.apple.android.music.common.ActivityViewModel) r1
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.common.ActivityViewModel r0 = (com.apple.android.music.common.ActivityViewModel) r0
            r3.init(r1, r0)
            com.apple.android.music.common.actionsheet.b0 r3 = new com.apple.android.music.common.actionsheet.b0
            r0 = 1
            r3.<init>(r2, r0)
            r2.f44156x = r3
            com.apple.android.music.library2.x r3 = new com.apple.android.music.library2.x
            r0 = 0
            r3.<init>(r2, r0)
            r2.f44157y = r3
            com.apple.android.music.library2.y r3 = new com.apple.android.music.library2.y
            r3.<init>(r2, r0)
            r2.f44139H = r3
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final android.view.View onCreateView(android.view.LayoutInflater r5, android.view.ViewGroup r6, android.os.Bundle r7) {
            r4 = this;
            java.lang.String r0 = "inflater"
            kotlin.jvm.internal.l.g(r5, r0)
            super.onCreateView(r5, r6, r7)
            java.lang.String r7 = "library"
            r4.setPlayActivityFeatureName(r7)
            q8.W2 r7 = androidx.databinding.g.f30585b
            r0 = 2131558982(0x7f0d0246, float:1.8743295E38)
            r1 = 0
            androidx.databinding.ViewDataBinding r5 = androidx.databinding.g.d(r5, r0, r6, r1, r7)
            q8.H4 r5 = (p338q8.H4) r5
            androidx.lifecycle.C r6 = r4.getViewLifecycleOwner()
            r5.g0(r6)
            com.apple.android.music.common.MainActivityViewModel r6 = r4.getMainViewModel()
            androidx.lifecycle.MutableLiveData r6 = r6.getLiveStatusBarHeight()
            r5.o0(r6)
            r4.f44151f = r5
            androidx.fragment.app.G r5 = r4.getParentFragmentManager()
            java.lang.String r6 = "getParentFragmentManager(...)"
            kotlin.jvm.internal.l.f(r5, r6)
            com.apple.android.music.library2.LibraryViewModel r5 = r4.getLibraryViewModel()
            androidx.lifecycle.H r5 = r5.getHeadersLiveResult()
            java.lang.Object r5 = r5.getValue()
            java.util.List r5 = (java.util.List) r5
            if (r5 != 0) goto L48
            bi.x r5 = p042bi.x.f36258a
        L48:
            q8.H4 r6 = r4.f44151f
            r7 = 0
            java.lang.String r0 = "binding"
            if (r6 == 0) goto L10b
            com.apple.android.music.library2.H r2 = new com.apple.android.music.library2.H
            r2.<init>(r4, r5)
            r4.f44152g = r2
            androidx.viewpager2.widget.ViewPager2 r5 = r6.f70084a0
            r5.setAdapter(r2)
            com.google.android.material.tabs.c r5 = new com.google.android.material.tabs.c
            q8.H4 r6 = r4.f44151f
            if (r6 == 0) goto L107
            I3.K r2 = new I3.K
            r2.<init>(r4)
            com.google.android.material.tabs.TabLayout r3 = r6.f70085b0
            androidx.viewpager2.widget.ViewPager2 r6 = r6.f70084a0
            r5.<init>(r3, r6, r1, r2)
            r5.a()
            r4.f44153h = r5
            com.apple.android.music.common.views.Loader r5 = r4.e0()
            android.util.DisplayMetrics r6 = com.apple.android.music.utils.f1.g()
            int r6 = r6.widthPixels
            int r6 = r6 / 2
            r5.setLoaderSize(r6)
            com.apple.android.medialibrary.library.MediaLibrary r5 = com.apple.android.medialibrary.library.a.d0()
            if (r5 != 0) goto L91
            F7.n r5 = new F7.n
            r6 = 5
            r5.<init>(r4, r6)
            r4.b1(r5)
            goto La1
        L91:
            boolean r5 = F9.o.t()
            if (r5 == 0) goto L9b
            r4.F()
            goto L9e
        L9b:
            r4.Z0()
        L9e:
            r4.u()
        La1:
            androidx.lifecycle.MutableLiveData r5 = com.apple.android.music.utils.StoreListener.f51179i
            if (r5 == 0) goto Lb1
            androidx.lifecycle.C r6 = r4.getViewLifecycleOwner()
            com.apple.android.music.library2.LibraryTabbedContentFragment$setupListeners$2 r1 = new com.apple.android.music.library2.LibraryTabbedContentFragment$setupListeners$2
            r1.<init>(r4)
            r5.observe(r6, r1)
        Lb1:
            S.B0 r5 = new S.B0
            r6 = 4
            r5.<init>(r4, r6)
            com.apple.android.music.common.B r6 = r4.f44143T
            r6.b(r5)
            androidx.lifecycle.C r5 = r4.getViewLifecycleOwner()
            java.lang.String r6 = "getViewLifecycleOwner(...)"
            kotlin.jvm.internal.l.f(r5, r6)
            androidx.lifecycle.x r5 = E.a.g(r5)
            com.apple.android.music.library2.B r6 = new com.apple.android.music.library2.B
            r6.<init>(r4, r7)
            r1 = 3
            Nj.J0 r5 = Nj.C1699g.c(r5, r7, r7, r6, r1)
            r4.f44142Q = r5
            q8.H4 r5 = r4.f44151f
            if (r5 == 0) goto L103
            com.apple.android.music.library2.C r6 = new com.apple.android.music.library2.C
            r6.<init>(r4)
            com.google.android.material.tabs.TabLayout r5 = r5.f70085b0
            r5.a(r6)
            q8.H4 r5 = r4.f44151f
            if (r5 == 0) goto Lff
            com.google.android.material.tabs.TabLayout r5 = r5.f70085b0
            int r5 = r5.getSelectedTabPosition()
            r4.f44144U = r5
            q8.H4 r4 = r4.f44151f
            if (r4 == 0) goto Lfb
            android.view.View r4 = r4.f30564d
            java.lang.String r5 = "getRoot(...)"
            kotlin.jvm.internal.l.f(r4, r5)
            return r4
        Lfb:
            kotlin.jvm.internal.l.m(r0)
            throw r7
        Lff:
            kotlin.jvm.internal.l.m(r0)
            throw r7
        L103:
            kotlin.jvm.internal.l.m(r0)
            throw r7
        L107:
            kotlin.jvm.internal.l.m(r0)
            throw r7
        L10b:
            kotlin.jvm.internal.l.m(r0)
            throw r7
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroyView() {
            r4 = this;
            super.onDestroyView()
            com.apple.android.music.library2.LibraryViewModel r0 = r4.getLibraryViewModel()
            com.apple.android.music.library.model.LibraryState r0 = r0.getCurrentLibraryState()
            com.apple.android.music.library.model.LibraryState r1 = com.apple.android.music.library.model.LibraryState.LIBRARY_EDIT_CATEGORIES
            r2 = 0
            if (r0 != r1) goto L18
            com.apple.android.music.library2.LibraryViewModel r0 = r4.getLibraryViewModel()
            r1 = 1
            com.apple.android.music.library2.LibraryViewModel.commitChangesToLibrarySections$default(r0, r2, r1, r2)
        L18:
            com.apple.android.music.common.B r0 = r4.f44143T
            r0.a()
            q8.H4 r0 = r4.f44151f
            if (r0 == 0) goto L6b
            androidx.viewpager2.widget.ViewPager2 r0 = r0.f70084a0
            r0.setAdapter(r2)
            r4.f44152g = r2
            com.google.android.material.tabs.c r0 = r4.f44153h
            if (r0 == 0) goto L2f
            r0.b()
        L2f:
            r4.f44153h = r2
            Nj.r0 r0 = r4.f44146a
            java.lang.String r1 = "fragment view destroyed"
            if (r0 == 0) goto L3a
            J3.I.a(r0, r1)
        L3a:
            r4.f44146a = r2
            Nj.r0 r0 = r4.f44147b
            if (r0 == 0) goto L43
            J3.I.a(r0, r1)
        L43:
            r4.f44147b = r2
            Nj.r0 r0 = r4.f44148c
            if (r0 == 0) goto L4c
            J3.I.a(r0, r1)
        L4c:
            r4.f44148c = r2
            Nj.J0 r0 = r4.f44141M
            if (r0 == 0) goto L5a
            java.util.concurrent.CancellationException r3 = new java.util.concurrent.CancellationException
            r3.<init>(r1)
            r0.Q(r3)
        L5a:
            r4.f44141M = r2
            Nj.J0 r0 = r4.f44142Q
            if (r0 == 0) goto L68
            java.util.concurrent.CancellationException r3 = new java.util.concurrent.CancellationException
            r3.<init>(r1)
            r0.Q(r3)
        L68:
            r4.f44142Q = r2
            return
        L6b:
            java.lang.String r4 = "binding"
            kotlin.jvm.internal.l.m(r4)
            throw r2
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onHiddenChanged(boolean r1) {
            r0 = this;
            super.onHiddenChanged(r1)
            if (r1 != 0) goto Le
            androidx.fragment.app.G r0 = r0.getParentFragmentManager()
            java.lang.String r1 = "getParentFragmentManager(...)"
            kotlin.jvm.internal.l.f(r0, r1)
        Le:
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final boolean onOptionsItemSelected(android.view.MenuItem r3) {
            r2 = this;
            java.lang.String r0 = "item"
            kotlin.jvm.internal.l.g(r3, r0)
            O4.D r0 = new O4.D
            r1 = 6
            r0.<init>(r2, r1)
            boolean r2 = r2.n0(r3, r0)
            return r2
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStop() {
            r1 = this;
            super.onStop()
            r0 = 0
            r1.S(r0)
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onSubscriptionStatusUpdateEvent(I7.b r2) {
            r1 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.l.g(r2, r0)
            boolean r0 = r2.c()
            if (r0 == 0) goto L15
            boolean r0 = r2.a()
            if (r0 == 0) goto L15
            r1.reload()
            return
        L15:
            boolean r0 = r2.d()
            if (r0 != 0) goto L23
            boolean r2 = r2.a()
            if (r2 != 0) goto L22
            goto L23
        L22:
            return
        L23:
            r1.reload()
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(android.view.View r2, android.os.Bundle r3) {
            r1 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r2, r0)
            super.onViewCreated(r2, r3)
            r1.reload()
            return
    }

    @Override // com.apple.android.music.library2.J
    public final Nj.InterfaceC1721r0 p0() {
            r0 = this;
            Nj.r0 r0 = r0.f44146a
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void refreshViews() {
            r3 = this;
            boolean r0 = r3.f44150e
            if (r0 == 0) goto L12
            r0 = 0
            r3.f44150e = r0
            r0 = 1
            java.lang.String r1 = "LF_NetworkEvent"
            java.lang.String r2 = "recoverLibraryFromStateError: "
            p080dc.c.d(r1, r2, r0)
            r3.B0()
        L12:
            return
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void reload() {
            r4 = this;
            boolean r0 = A.b.g()
            if (r0 == 0) goto L2e
            Qb.a r0 = Qb.a.f15781a
            r0.getClass()
            boolean r0 = Qb.a.h()
            if (r0 == 0) goto L2e
            r4.u1()
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 == 0) goto L6c
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r0 = r0.f37779h
            java.lang.String r1 = "state(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            boolean r0 = r4.I0(r0)
            if (r0 != 0) goto L6c
            r0 = 1
            r4.showLoader(r0)
            return
        L2e:
            q8.H4 r0 = r4.f44151f
            r1 = 0
            java.lang.String r2 = "binding"
            if (r0 == 0) goto L71
            java.lang.String r3 = "slidingTabs"
            com.google.android.material.tabs.TabLayout r0 = r0.f70085b0
            kotlin.jvm.internal.l.f(r0, r3)
            r3 = 8
            r0.setVisibility(r3)
            r4.removeErrorPage()
            q8.H4 r0 = r4.f44151f
            if (r0 == 0) goto L6d
            androidx.viewpager2.widget.ViewPager2 r0 = r0.f70084a0
            androidx.recyclerview.widget.RecyclerView$f r0 = r0.getAdapter()
            boolean r0 = r0 instanceof com.apple.android.music.library2.V
            if (r0 != 0) goto L6c
            q8.H4 r0 = r4.f44151f
            if (r0 == 0) goto L68
            com.apple.android.music.library2.V r1 = new com.apple.android.music.library2.V
            r1.<init>(r4)
            androidx.viewpager2.widget.ViewPager2 r0 = r0.f70084a0
            r0.setAdapter(r1)
            r0 = 0
            r4.setToolbarCollapseViewVisible(r0)
            r4.g0()
            return
        L68:
            kotlin.jvm.internal.l.m(r2)
            throw r1
        L6c:
            return
        L6d:
            kotlin.jvm.internal.l.m(r2)
            throw r1
        L71:
            kotlin.jvm.internal.l.m(r2)
            throw r1
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void showLoader(boolean r4) {
            r3 = this;
            if (r4 == 0) goto L1c
            q8.H4 r0 = r3.f44151f
            if (r0 == 0) goto L15
            androidx.viewpager2.widget.ViewPager2 r0 = r0.f70084a0
            androidx.recyclerview.widget.RecyclerView$f r0 = r0.getAdapter()
            if (r0 == 0) goto L2a
            int r0 = r0.d()
            if (r0 <= 0) goto L2a
            return
        L15:
            java.lang.String r3 = "binding"
            kotlin.jvm.internal.l.m(r3)
            r3 = 0
            throw r3
        L1c:
            Nj.J0 r0 = r3.f44140L
            if (r0 == 0) goto L2a
            java.util.concurrent.CancellationException r1 = new java.util.concurrent.CancellationException
            java.lang.String r2 = "Loader is explicitly dismissed; cancel the Library page content wait task."
            r1.<init>(r2)
            r0.Q(r1)
        L2a:
            super.showLoader(r4)
            return
    }

    public final p225kc.a t1() {
            r5 = this;
            kc.a r0 = new kc.a
            r0.<init>()
            boolean r1 = r5.isAddMusicToPlaylistMode()
            boolean r2 = r5.isDownloadedMusicMode()
            java.lang.String r1 = r5.T(r1, r2)
            r0.f62810a = r1
            r1 = 1
            r0.f62814e = r1
            boolean r2 = r5.isDownloadedMusicMode()
            r0.f62815f = r2
            Qb.a r2 = Qb.a.f15781a
            r2.getClass()
            boolean r2 = Qb.a.h()
            if (r2 == 0) goto L3b
            r2 = 2132019502(0x7f14092e, float:1.967734E38)
            java.lang.String r2 = r5.getString(r2)
            r0.f62810a = r2
            r2 = 2132019108(0x7f1407a4, float:1.9676542E38)
            java.lang.String r2 = r5.getString(r2)
            r0.f62811b = r2
            r0.f62812c = r1
        L3b:
            boolean r2 = Qb.a.h()
            r3 = 0
            if (r2 == 0) goto L9c
            boolean r2 = F9.o.t()
            if (r2 != 0) goto L49
            goto L9c
        L49:
            com.apple.android.music.library2.LibraryViewModel r2 = r5.getLibraryViewModel()
            com.apple.android.music.library.model.LibraryState r2 = r2.getCurrentLibraryState()
            com.apple.android.music.library.model.LibraryState r4 = com.apple.android.music.library.model.LibraryState.LIBRARY_EDIT_CATEGORIES
            if (r2 != r4) goto L7a
            android.content.Context r2 = r5.requireContext()
            int r2 = com.apple.android.music.utils.f1.d(r2)
            r0.f62816g = r2
            r2 = 2132018648(0x7f1405d8, float:1.9675609E38)
            java.lang.String r2 = r5.getString(r2)
            r0.f62811b = r2
            r0.f62812c = r1
            r0.f62814e = r3
            android.content.Context r1 = r5.requireContext()
            r2 = 2131099777(0x7f060081, float:1.7811917E38)
            int r1 = r1.getColor(r2)
            r0.f62813d = r1
            goto La0
        L7a:
            android.content.Context r2 = r5.requireContext()
            int r2 = com.apple.android.music.utils.f1.d(r2)
            r0.f62816g = r2
            r0.f62812c = r1
            r0.f62814e = r1
            android.content.Context r1 = r5.requireContext()
            r2 = 2131100716(0x7f06042c, float:1.7813821E38)
            int r1 = r1.getColor(r2)
            r0.f62813d = r1
            boolean r1 = p202ja.Y.f()
            r0.f62815f = r1
            goto La0
        L9c:
            r0.f62812c = r3
            r0.f62814e = r3
        La0:
            r5.isAddMusicToPlaylistMode()
            return r0
    }

    public final void u1() {
            r3 = this;
            q8.H4 r0 = r3.f44151f
            r1 = 0
            java.lang.String r2 = "binding"
            if (r0 == 0) goto L22
            androidx.viewpager2.widget.ViewPager2 r0 = r0.f70084a0
            androidx.recyclerview.widget.RecyclerView$f r0 = r0.getAdapter()
            boolean r0 = r0 instanceof com.apple.android.music.library2.V
            if (r0 == 0) goto L21
            q8.H4 r0 = r3.f44151f
            if (r0 == 0) goto L1d
            androidx.viewpager2.widget.ViewPager2 r0 = r0.f70084a0
            com.apple.android.music.library2.H r3 = r3.f44152g
            r0.setAdapter(r3)
            return
        L1d:
            kotlin.jvm.internal.l.m(r2)
            throw r1
        L21:
            return
        L22:
            kotlin.jvm.internal.l.m(r2)
            throw r1
    }

    @Override // com.apple.android.music.library2.J
    public final Nj.InterfaceC1721r0 y() {
            r0 = this;
            Nj.J0 r0 = r0.f44141M
            return r0
    }
}
