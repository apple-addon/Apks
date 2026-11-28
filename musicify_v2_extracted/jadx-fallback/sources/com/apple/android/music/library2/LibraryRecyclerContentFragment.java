package com.apple.android.music.library2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p020ai.InterfaceC2824d
@kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;", "Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;", "Lcom/apple/android/music/library2/J;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class LibraryRecyclerContentFragment extends com.apple.android.music.common.fragment.TopNavigationEpoxyFragment implements com.apple.android.music.library2.J {

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final /* synthetic */ int f44101d0 = 0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public com.airbnb.epoxy.r f44102H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final androidx.lifecycle.d0 f44103L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final androidx.lifecycle.d0 f44104M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final androidx.lifecycle.d0 f44105Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public com.apple.android.music.collection.mediaapi.fragment.C3276e f44106T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public androidx.lifecycle.C2915m f44107U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public com.apple.android.music.collection.mediaapi.viewmodel.p f44108V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public com.apple.android.music.commerce.fragments.Y f44109W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public com.apple.android.music.library2.C3658p f44110X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public com.apple.android.music.collection.mediaapi.viewmodel.q f44111Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public Nj.J0 f44112Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public Nj.J0 f44113a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final com.apple.android.music.common.B f44114b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public Nj.J0 f44115c0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p020ai.t f44116f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Nj.InterfaceC1721r0 f44117g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Nj.InterfaceC1721r0 f44118h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Nj.InterfaceC1721r0 f44119j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent f44120k;
    public boolean l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public p338q8.F4 f44121x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public com.apple.android.music.library2.LibraryMainContentEpoxyController f44122y;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f44123a = null;

        static {
                com.apple.android.music.library.model.LibraryState[] r0 = com.apple.android.music.library.model.LibraryState.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.android.music.library.model.LibraryState r1 = com.apple.android.music.library.model.LibraryState.NORMAL     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                com.apple.android.music.library.model.LibraryState r1 = com.apple.android.music.library.model.LibraryState.LIBRARY_EDIT_PINS     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                com.apple.android.music.library.model.LibraryState r1 = com.apple.android.music.library.model.LibraryState.LIBRARY_EDIT_CATEGORIES     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                com.apple.android.music.library.model.LibraryState r1 = com.apple.android.music.library.model.LibraryState.ADD_MUSIC_TO_PLAYLIST     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                com.apple.android.music.library.model.LibraryState r1 = com.apple.android.music.library.model.LibraryState.ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC     // Catch: java.lang.NoSuchFieldError -> L34
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L34
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L34
            L34:
                com.apple.android.music.library.model.LibraryState r1 = com.apple.android.music.library.model.LibraryState.DOWNLOADED_MUSIC     // Catch: java.lang.NoSuchFieldError -> L3d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3d
                r2 = 6
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3d
            L3d:
                com.apple.android.music.library2.LibraryRecyclerContentFragment.a.f44123a = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements com.airbnb.epoxy.c0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library2.LibraryRecyclerContentFragment f44124a;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a implements p073d5.b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.library2.LibraryRecyclerContentFragment f44125a;

            public a(com.apple.android.music.library2.LibraryRecyclerContentFragment r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f44125a = r1
                    return
            }

            @Override // p073d5.b
            public final void a(int r1, int r2) {
                    r0 = this;
                    if (r1 != 0) goto La
                    r1 = 1
                    if (r2 != r1) goto La
                    com.apple.android.music.library2.LibraryRecyclerContentFragment r0 = r0.f44125a
                    r0.scrollToTop()
                La:
                    return
            }

            @Override // p073d5.b
            public final void b(int r1, int r2) {
                    r0 = this;
                    return
            }

            @Override // p073d5.b
            public final void d(int r1, int r2, java.lang.Object r3) {
                    r0 = this;
                    return
            }

            @Override // p073d5.b
            public final void e(int r1, int r2) {
                    r0 = this;
                    return
            }
        }

        public b(com.apple.android.music.library2.LibraryRecyclerContentFragment r1) {
                r0 = this;
                r0.<init>()
                r0.f44124a = r1
                return
        }

        @Override // com.airbnb.epoxy.c0
        public final void a(com.airbnb.epoxy.C3238o r3) {
                r2 = this;
                java.lang.String r0 = "result"
                kotlin.jvm.internal.l.g(r3, r0)
                com.apple.android.music.library2.LibraryRecyclerContentFragment r0 = r2.f44124a
                com.apple.android.music.library2.LibraryMainContentEpoxyController r1 = r0.f44122y
                if (r1 == 0) goto Le
                r1.removeModelBuildListener(r2)
            Le:
                com.apple.android.music.library2.LibraryRecyclerContentFragment$b$a r2 = new com.apple.android.music.library2.LibraryRecyclerContentFragment$b$a
                r2.<init>(r0)
                r3.a(r2)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements com.apple.android.music.common.F0.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library2.LibraryRecyclerContentFragment f44126a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f44127b;

        public c(com.apple.android.music.library2.LibraryRecyclerContentFragment r1, int r2) {
                r0 = this;
                r0.<init>()
                r0.f44126a = r1
                r0.f44127b = r2
                return
        }

        @Override // com.apple.android.music.common.F0.d
        public final boolean a(int r4) {
                r3 = this;
                com.apple.android.music.library2.LibraryRecyclerContentFragment r0 = r3.f44126a
                com.apple.android.music.library2.LibraryMainContentEpoxyController r0 = r0.f44122y
                if (r0 == 0) goto L1d
                androidx.recyclerview.widget.GridLayoutManager$c r0 = r0.getSpanSizeLookup()
                if (r0 == 0) goto L1d
                int r1 = r0.f(r4)
                r2 = 1
                if (r1 != r2) goto L1d
                int r3 = r3.f44127b
                int r4 = r4 - r3
                int r3 = r0.f(r4)
                if (r3 != r2) goto L1d
                return r2
            L1d:
                r3 = 0
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library2.LibraryRecyclerContentFragment f44128a;

        public d(com.apple.android.music.library2.LibraryRecyclerContentFragment r1) {
                r0 = this;
                r0.f44128a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                com.apple.android.music.library2.LibraryRecyclerContentFragment r0 = r0.f44128a
                androidx.fragment.app.t r0 = r0.requireActivity()
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library2.LibraryRecyclerContentFragment f44129a;

        public e(com.apple.android.music.library2.LibraryRecyclerContentFragment r1) {
                r0 = this;
                r0.f44129a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r0 = this;
                com.apple.android.music.library2.LibraryRecyclerContentFragment r0 = r0.f44129a
                androidx.fragment.app.t r0 = r0.requireActivity()
                s3.a r0 = r0.getDefaultViewModelCreationExtras()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library2.LibraryRecyclerContentFragment f44130a;

        public f(com.apple.android.music.library2.LibraryRecyclerContentFragment r1) {
                r0 = this;
                r0.f44130a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r1 = this;
                com.apple.android.music.library2.LibraryRecyclerContentFragment r1 = r1.f44130a
                androidx.fragment.app.t r1 = r1.requireActivity()
                androidx.lifecycle.e0$c r1 = r1.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "requireActivity().defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r1, r0)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library2.LibraryRecyclerContentFragment f44131a;

        public g(com.apple.android.music.library2.LibraryRecyclerContentFragment r1) {
                r0 = this;
                r0.f44131a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                com.apple.android.music.library2.LibraryRecyclerContentFragment r0 = r0.f44131a
                androidx.fragment.app.t r0 = r0.requireActivity()
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library2.LibraryRecyclerContentFragment f44132a;

        public h(com.apple.android.music.library2.LibraryRecyclerContentFragment r1) {
                r0 = this;
                r0.f44132a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r0 = this;
                com.apple.android.music.library2.LibraryRecyclerContentFragment r0 = r0.f44132a
                androidx.fragment.app.t r0 = r0.requireActivity()
                s3.a r0 = r0.getDefaultViewModelCreationExtras()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library2.LibraryRecyclerContentFragment f44133a;

        public i(com.apple.android.music.library2.LibraryRecyclerContentFragment r1) {
                r0 = this;
                r0.f44133a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r1 = this;
                com.apple.android.music.library2.LibraryRecyclerContentFragment r1 = r1.f44133a
                androidx.fragment.app.t r1 = r1.requireActivity()
                androidx.lifecycle.e0$c r1 = r1.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "requireActivity().defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r1, r0)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library2.LibraryRecyclerContentFragment f44134a;

        public j(com.apple.android.music.library2.LibraryRecyclerContentFragment r1) {
                r0 = this;
                r0.f44134a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                com.apple.android.music.library2.LibraryRecyclerContentFragment r0 = r0.f44134a
                androidx.fragment.app.t r0 = r0.requireActivity()
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class k extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library2.LibraryRecyclerContentFragment f44135a;

        public k(com.apple.android.music.library2.LibraryRecyclerContentFragment r1) {
                r0 = this;
                r0.f44135a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r0 = this;
                com.apple.android.music.library2.LibraryRecyclerContentFragment r0 = r0.f44135a
                androidx.fragment.app.t r0 = r0.requireActivity()
                s3.a r0 = r0.getDefaultViewModelCreationExtras()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class l extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library2.LibraryRecyclerContentFragment f44136a;

        public l(com.apple.android.music.library2.LibraryRecyclerContentFragment r1) {
                r0 = this;
                r0.f44136a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r1 = this;
                com.apple.android.music.library2.LibraryRecyclerContentFragment r1 = r1.f44136a
                androidx.fragment.app.t r1 = r1.requireActivity()
                androidx.lifecycle.e0$c r1 = r1.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "requireActivity().defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r1, r0)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.library2.LibraryRecyclerContentFragment$startPageRefresh$1", f = "LibraryRecyclerContentFragment.kt", l = {902}, m = "invokeSuspend")
    public static final class m extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f44137a;

        public m() {
                r0 = this;
                r0 = 0
                throw r0
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.library2.LibraryRecyclerContentFragment$m r0 = new com.apple.android.music.library2.LibraryRecyclerContentFragment$m
                r1 = 2
                r0.<init>(r1, r2)
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.library2.LibraryRecyclerContentFragment$m r0 = (com.apple.android.music.library2.LibraryRecyclerContentFragment.m) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f44137a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L23
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                r3.f44137a = r2
                r1 = 5000(0x1388, double:2.4703E-320)
                java.lang.Object r3 = Nj.S.b(r1, r3)
                if (r3 != r0) goto L23
                return r0
            L23:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }


    public LibraryRecyclerContentFragment() {
            r5 = this;
            r5.<init>()
            Sa.G r0 = new Sa.G
            r1 = 4
            r0.<init>(r1)
            ai.t r0 = p020ai.l.b(r0)
            r5.f44116f = r0
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.common.ActivityViewModel> r1 = com.apple.android.music.common.ActivityViewModel.class
            vi.d r1 = r0.b(r1)
            com.apple.android.music.library2.LibraryRecyclerContentFragment$d r2 = new com.apple.android.music.library2.LibraryRecyclerContentFragment$d
            r2.<init>(r5)
            com.apple.android.music.library2.LibraryRecyclerContentFragment$e r3 = new com.apple.android.music.library2.LibraryRecyclerContentFragment$e
            r3.<init>(r5)
            com.apple.android.music.library2.LibraryRecyclerContentFragment$f r4 = new com.apple.android.music.library2.LibraryRecyclerContentFragment$f
            r4.<init>(r5)
            androidx.lifecycle.d0 r1 = androidx.fragment.app.a0.a(r5, r1, r2, r3, r4)
            r5.f44103L = r1
            java.lang.Class<com.apple.android.music.common.banner.ActionBannerViewModel> r1 = com.apple.android.music.common.banner.ActionBannerViewModel.class
            vi.d r1 = r0.b(r1)
            com.apple.android.music.library2.LibraryRecyclerContentFragment$g r2 = new com.apple.android.music.library2.LibraryRecyclerContentFragment$g
            r2.<init>(r5)
            com.apple.android.music.library2.LibraryRecyclerContentFragment$h r3 = new com.apple.android.music.library2.LibraryRecyclerContentFragment$h
            r3.<init>(r5)
            com.apple.android.music.library2.LibraryRecyclerContentFragment$i r4 = new com.apple.android.music.library2.LibraryRecyclerContentFragment$i
            r4.<init>(r5)
            androidx.lifecycle.d0 r1 = androidx.fragment.app.a0.a(r5, r1, r2, r3, r4)
            r5.f44104M = r1
            java.lang.Class<com.apple.android.music.mli.MLIViewModel> r1 = com.apple.android.music.mli.MLIViewModel.class
            vi.d r0 = r0.b(r1)
            com.apple.android.music.library2.LibraryRecyclerContentFragment$j r1 = new com.apple.android.music.library2.LibraryRecyclerContentFragment$j
            r1.<init>(r5)
            com.apple.android.music.library2.LibraryRecyclerContentFragment$k r2 = new com.apple.android.music.library2.LibraryRecyclerContentFragment$k
            r2.<init>(r5)
            com.apple.android.music.library2.LibraryRecyclerContentFragment$l r3 = new com.apple.android.music.library2.LibraryRecyclerContentFragment$l
            r3.<init>(r5)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r5, r0, r1, r2, r3)
            r5.f44105Q = r0
            com.apple.android.music.common.B r0 = new com.apple.android.music.common.B
            r0.<init>()
            r5.f44114b0 = r0
            return
    }

    public static boolean v1(com.apple.android.music.library2.LibraryRecyclerContentFragment r1, android.view.MenuItem r2) {
            java.lang.String r0 = "menuItem"
            kotlin.jvm.internal.l.g(r2, r0)
            boolean r1 = super.onOptionsItemSelected(r2)
            return r1
    }

    public static boolean w1(com.apple.android.music.library2.LibraryRecyclerContentFragment r0) {
            boolean r0 = super.onBackPressed()
            return r0
    }

    public final void A1() {
            r4 = this;
            boolean r0 = r4.isFragmentFinishing()
            if (r0 == 0) goto L7
            return
        L7:
            r4.i0()
            Nj.J0 r0 = r4.f44113a0
            if (r0 == 0) goto L18
            java.util.concurrent.CancellationException r1 = new java.util.concurrent.CancellationException
            java.lang.String r2 = "Refreshing Library content; cancel the previous wait task"
            r1.<init>(r2)
            r0.Q(r1)
        L18:
            androidx.lifecycle.C r0 = r4.getViewLifecycleOwner()
            java.lang.String r1 = "getViewLifecycleOwner(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            androidx.lifecycle.x r0 = E.a.g(r0)
            com.apple.android.music.library2.LibraryRecyclerContentFragment$m r1 = new com.apple.android.music.library2.LibraryRecyclerContentFragment$m
            r2 = 2
            r3 = 0
            r1.<init>(r2, r3)
            r2 = 3
            Nj.J0 r0 = Nj.C1699g.c(r0, r3, r3, r1, r2)
            Vb.B r1 = new Vb.B
            r2 = 6
            r1.<init>(r4, r2)
            r0.G(r1)
            r4.f44113a0 = r0
            return
    }

    @Override // com.apple.android.music.library2.J
    public final void F() {
            r5 = this;
            Nj.r0 r0 = r5.f44118h
            if (r0 == 0) goto L9
            java.lang.String r1 = "Showing MediaLibrary content now. No longer need to observe initial library state for progress bars."
            J3.I.a(r0, r1)
        L9:
            r5.invalidateOptionsMenu()
            r0 = 0
            r5.setToolbarCollapseViewVisible(r0)
            r5.removeErrorPage()
            com.airbnb.epoxy.r r1 = r5.f44102H
            com.apple.android.music.library2.LibraryMainContentEpoxyController r2 = r5.f44122y
            r3 = 0
            java.lang.String r4 = "binding"
            if (r1 == r2) goto L30
            if (r2 == 0) goto L2c
            q8.F4 r1 = r5.f44121x
            if (r1 == 0) goto L28
            com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView r1 = r1.f69914Z
            r1.setController(r2)
            goto L2c
        L28:
            kotlin.jvm.internal.l.m(r4)
            throw r3
        L2c:
            com.apple.android.music.library2.LibraryMainContentEpoxyController r1 = r5.f44122y
            r5.f44102H = r1
        L30:
            q8.F4 r1 = r5.f44121x
            if (r1 == 0) goto L180
            com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView r1 = r1.f69914Z
            r2 = 1
            r1.setOverScrollMode(r2)
            Nj.J0 r1 = r5.f44112Z
            if (r1 != 0) goto L17f
            r5.showLoader(r2)
            Nj.J0 r1 = r5.f44112Z
            if (r1 == 0) goto L4f
            java.util.concurrent.CancellationException r2 = new java.util.concurrent.CancellationException
            java.lang.String r4 = "Reloading Library content; cancel the previous wait task"
            r2.<init>(r4)
            r1.a(r2)
        L4f:
            androidx.lifecycle.C r1 = r5.getViewLifecycleOwner()
            java.lang.String r2 = "getViewLifecycleOwner(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            androidx.lifecycle.x r1 = E.a.g(r1)
            com.apple.android.music.library2.r r2 = new com.apple.android.music.library2.r
            r4 = 2
            r2.<init>(r4, r3)
            r4 = 3
            Nj.J0 r1 = Nj.C1699g.c(r1, r3, r3, r2, r4)
            U5.e r2 = new U5.e
            r3 = 5
            r2.<init>(r5, r3)
            r1.G(r2)
            r5.f44112Z = r1
            boolean r1 = A.b.g()
            if (r1 == 0) goto L17f
            Qb.a r1 = Qb.a.f15781a
            r1.getClass()
            boolean r1 = Qb.a.h()
            if (r1 == 0) goto L17f
            r5.l(r0)
            com.apple.android.music.collection.mediaapi.fragment.e r1 = r5.f44106T
            if (r1 == 0) goto Lb4
            com.apple.android.music.library2.LibraryViewModel r2 = r5.getLibraryViewModel()     // Catch: java.lang.IllegalArgumentException -> L9a
            androidx.lifecycle.H r2 = r2.getLibraryStateLiveResult()     // Catch: java.lang.IllegalArgumentException -> L9a
            androidx.lifecycle.C r3 = r5.getViewLifecycleOwner()     // Catch: java.lang.IllegalArgumentException -> L9a
            r2.observe(r3, r1)     // Catch: java.lang.IllegalArgumentException -> L9a
            goto Lb4
        L9a:
            com.apple.android.music.library2.LibraryViewModel r2 = r5.getLibraryViewModel()
            androidx.lifecycle.H r2 = r2.getLibraryStateLiveResult()
            r2.removeObserver(r1)
            com.apple.android.music.library2.LibraryViewModel r2 = r5.getLibraryViewModel()
            androidx.lifecycle.H r2 = r2.getLibraryStateLiveResult()
            androidx.lifecycle.C r3 = r5.getViewLifecycleOwner()
            r2.observe(r3, r1)
        Lb4:
            androidx.lifecycle.m r1 = r5.f44107U
            if (r1 == 0) goto Le2
            com.apple.android.music.library2.LibraryViewModel r2 = r5.getLibraryViewModel()     // Catch: java.lang.IllegalArgumentException -> Lc8
            androidx.lifecycle.H r2 = r2.getHeadersLiveResult()     // Catch: java.lang.IllegalArgumentException -> Lc8
            androidx.lifecycle.C r3 = r5.getViewLifecycleOwner()     // Catch: java.lang.IllegalArgumentException -> Lc8
            r2.observe(r3, r1)     // Catch: java.lang.IllegalArgumentException -> Lc8
            goto Le2
        Lc8:
            com.apple.android.music.library2.LibraryViewModel r2 = r5.getLibraryViewModel()
            androidx.lifecycle.H r2 = r2.getHeadersLiveResult()
            r2.removeObserver(r1)
            com.apple.android.music.library2.LibraryViewModel r2 = r5.getLibraryViewModel()
            androidx.lifecycle.H r2 = r2.getHeadersLiveResult()
            androidx.lifecycle.C r3 = r5.getViewLifecycleOwner()
            r2.observe(r3, r1)
        Le2:
            com.apple.android.music.collection.mediaapi.viewmodel.p r1 = r5.f44108V
            if (r1 == 0) goto L110
            com.apple.android.music.library2.LibraryViewModel r2 = r5.getLibraryViewModel()     // Catch: java.lang.IllegalArgumentException -> Lf6
            androidx.lifecycle.H r2 = r2.getTitlesLiveResult()     // Catch: java.lang.IllegalArgumentException -> Lf6
            androidx.lifecycle.C r3 = r5.getViewLifecycleOwner()     // Catch: java.lang.IllegalArgumentException -> Lf6
            r2.observe(r3, r1)     // Catch: java.lang.IllegalArgumentException -> Lf6
            goto L110
        Lf6:
            com.apple.android.music.library2.LibraryViewModel r2 = r5.getLibraryViewModel()
            androidx.lifecycle.H r2 = r2.getTitlesLiveResult()
            r2.removeObserver(r1)
            com.apple.android.music.library2.LibraryViewModel r2 = r5.getLibraryViewModel()
            androidx.lifecycle.H r2 = r2.getTitlesLiveResult()
            androidx.lifecycle.C r3 = r5.getViewLifecycleOwner()
            r2.observe(r3, r1)
        L110:
            com.apple.android.music.commerce.fragments.Y r1 = r5.f44109W
            if (r1 == 0) goto L120
            com.apple.android.music.library2.LibraryViewModel r0 = r5.getLibraryViewModel()
            androidx.lifecycle.H r0 = r0.getRecentItemsLiveResult()
            r0.observeForever(r1)
            goto L123
        L120:
            r5.showLoader(r0)
        L123:
            com.apple.android.music.library2.p r0 = r5.f44110X
            if (r0 == 0) goto L151
            com.apple.android.music.library2.LibraryViewModel r1 = r5.getLibraryViewModel()     // Catch: java.lang.IllegalArgumentException -> L137
            androidx.lifecycle.H r1 = r1.getBannerProgressLiveResult()     // Catch: java.lang.IllegalArgumentException -> L137
            androidx.lifecycle.C r2 = r5.getViewLifecycleOwner()     // Catch: java.lang.IllegalArgumentException -> L137
            r1.observe(r2, r0)     // Catch: java.lang.IllegalArgumentException -> L137
            goto L151
        L137:
            com.apple.android.music.library2.LibraryViewModel r1 = r5.getLibraryViewModel()
            androidx.lifecycle.H r1 = r1.getBannerProgressLiveResult()
            r1.removeObserver(r0)
            com.apple.android.music.library2.LibraryViewModel r1 = r5.getLibraryViewModel()
            androidx.lifecycle.H r1 = r1.getBannerProgressLiveResult()
            androidx.lifecycle.C r2 = r5.getViewLifecycleOwner()
            r1.observe(r2, r0)
        L151:
            com.apple.android.music.collection.mediaapi.viewmodel.q r0 = r5.f44111Y
            if (r0 == 0) goto L17f
            com.apple.android.music.common.banner.ActionBannerViewModel r1 = r5.y1()     // Catch: java.lang.IllegalArgumentException -> L165
            androidx.lifecycle.H r1 = r1.getActionBannerLiveResult()     // Catch: java.lang.IllegalArgumentException -> L165
            androidx.lifecycle.C r2 = r5.getViewLifecycleOwner()     // Catch: java.lang.IllegalArgumentException -> L165
            r1.observe(r2, r0)     // Catch: java.lang.IllegalArgumentException -> L165
            goto L17f
        L165:
            com.apple.android.music.common.banner.ActionBannerViewModel r1 = r5.y1()
            androidx.lifecycle.H r1 = r1.getActionBannerLiveResult()
            r1.removeObserver(r0)
            com.apple.android.music.common.banner.ActionBannerViewModel r1 = r5.y1()
            androidx.lifecycle.H r1 = r1.getActionBannerLiveResult()
            androidx.lifecycle.C r5 = r5.getViewLifecycleOwner()
            r1.observe(r5, r0)
        L17f:
            return
        L180:
            kotlin.jvm.internal.l.m(r4)
            throw r3
    }

    @Override // com.apple.android.music.library2.J
    public final Nj.InterfaceC1721r0 H0() {
            r0 = this;
            Nj.r0 r0 = r0.f44119j
            return r0
    }

    @Override // com.apple.android.music.library2.J
    public final com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent I() {
            r0 = this;
            com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent r0 = r0.f44120k
            return r0
    }

    @Override // com.apple.android.music.library2.J
    public final void P0(Nj.InterfaceC1721r0 r1) {
            r0 = this;
            r0.f44118h = r1
            return
    }

    @Override // com.apple.android.music.library2.J
    public final void Q(Nj.InterfaceC1721r0 r1) {
            r0 = this;
            r0.f44117g = r1
            return
    }

    @Override // com.apple.android.music.library2.J
    public final void Q0() {
            r1 = this;
            r0 = 1
            r1.l = r0
            return
    }

    @Override // com.apple.android.music.library2.J
    public final void R0(Nj.J0 r1) {
            r0 = this;
            r0.f44115c0 = r1
            return
    }

    @Override // com.apple.android.music.library2.J
    public final void S(com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent r1) {
            r0 = this;
            r0.f44120k = r1
            return
    }

    @Override // com.apple.android.music.library2.J
    public final boolean V() {
            r2 = this;
            com.airbnb.epoxy.r r0 = r2.f44102H
            com.apple.android.music.library2.LibraryMainContentEpoxyController r1 = r2.f44122y
            if (r0 != r1) goto L16
            com.apple.android.music.library2.LibraryViewModel r2 = r2.getLibraryViewModel()
            androidx.lifecycle.H r2 = r2.getHeadersLiveResult()
            boolean r2 = r2.hasActiveObservers()
            if (r2 == 0) goto L16
            r2 = 1
            return r2
        L16:
            r2 = 0
            return r2
    }

    @Override // com.apple.android.music.library2.J
    public final void W(Nj.InterfaceC1721r0 r1) {
            r0 = this;
            r0.f44119j = r1
            return
    }

    @Override // com.apple.android.music.library2.J
    public java.lang.String b0() {
            r0 = this;
            java.lang.String r0 = "LibraryRecyclerContentFragment"
            return r0
    }

    @Override // com.apple.android.music.library2.J
    public final com.apple.android.music.common.views.Loader e0() {
            r1 = this;
            q8.F4 r1 = r1.f44121x
            if (r1 == 0) goto Lc
            java.lang.String r0 = "initImportProgressLoader"
            com.apple.android.music.common.views.Loader r1 = r1.f69912X
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
        Lc:
            java.lang.String r1 = "binding"
            kotlin.jvm.internal.l.m(r1)
            r1 = 0
            throw r1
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
            if (r0 == 0) goto L3b
            com.apple.android.music.common.banner.ActionBannerViewModel r0 = r2.y1()
            androidx.lifecycle.H r0 = r0.getActionBannerLiveResult()
            java.lang.Object r0 = r0.getValue()
            if (r0 == 0) goto L39
            androidx.lifecycle.d0 r2 = r2.f44105Q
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
        L39:
            r2 = 0
            return r2
        L3b:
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

    @Override // com.apple.android.music.common.BaseActivityFragment, p160h8.b
    public final androidx.recyclerview.widget.RecyclerView getRecyclerView() {
            r1 = this;
            q8.F4 r1 = r1.f44121x
            if (r1 == 0) goto Lc
            java.lang.String r0 = "libraryRecycler"
            com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView r1 = r1.f69914Z
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
        Lc:
            java.lang.String r1 = "binding"
            kotlin.jvm.internal.l.m(r1)
            r1 = 0
            throw r1
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getRefUrl() {
            r0 = this;
            androidx.lifecycle.d0 r0 = r0.f44105Q
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.mli.MLIViewModel r0 = (com.apple.android.music.mli.MLIViewModel) r0
            java.lang.String r0 = r0.getMetricsRefUrl()
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p160h8.b
    public java.util.List<p160h8.a> getTitleScrollListenerViewBundles() {
            r0 = this;
            ai.t r0 = r0.f44116f
            java.lang.Object r0 = r0.getValue()
            java.util.List r0 = (java.util.List) r0
            return r0
    }

    @Override // com.apple.android.music.library2.J
    public final Nj.InterfaceC1721r0 m() {
            r0 = this;
            Nj.r0 r0 = r0.f44118h
            return r0
    }

    @Override // com.apple.android.music.library2.J
    public final void n(com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent r2) {
            r1 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.B(r2)
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void observeChangesForNavigationFragment() {
            r3 = this;
            super.observeChangesForNavigationFragment()
            com.apple.android.music.viewmodel.d r0 = r3.observeChangesFromActivity
            if (r0 == 0) goto L17
            if (r0 == 0) goto L17
            androidx.lifecycle.C r1 = r3.getViewLifecycleOwner()
            com.apple.android.music.library2.LibraryRecyclerContentFragment$observeChangesForNavigationFragment$1 r2 = new com.apple.android.music.library2.LibraryRecyclerContentFragment$observeChangesForNavigationFragment$1
            r2.<init>(r3, r1)
            r3 = 63
            r0.observeEvent(r3, r2)
        L17:
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onAddToLibrarySuccessMLEvent(com.apple.android.music.medialibrary.events.AddToLibrarySuccessMLEvent r1) {
            r0 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a
    public final boolean onBackPressed() {
            r2 = this;
            com.apple.android.music.library2.q r0 = new com.apple.android.music.library2.q
            r1 = 0
            r0.<init>(r2, r1)
            boolean r2 = r2.o0(r0)
            return r2
    }

    @Override // p398t8.c
    public final void onCollectionsDownloadedRefresh() {
            r5 = this;
            com.apple.android.music.medialibrary.events.SetOfflineAvailableSuccessMLEvent r0 = new com.apple.android.music.medialibrary.events.SetOfflineAvailableSuccessMLEvent
            r1 = 0
            r2 = 0
            r3 = -1
            r0.<init>(r1, r3, r2)
            r5.onSetOfflineAvailableSuccessMLEvent(r0)
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(android.os.Bundle r3) {
            r2 = this;
            super.onCreate(r3)
            com.apple.android.music.library2.LibraryViewModel r3 = r2.getLibraryViewModel()
            androidx.lifecycle.d0 r0 = r2.f44103L
            java.lang.Object r1 = r0.getValue()
            com.apple.android.music.common.ActivityViewModel r1 = (com.apple.android.music.common.ActivityViewModel) r1
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.common.ActivityViewModel r0 = (com.apple.android.music.common.ActivityViewModel) r0
            r3.init(r1, r0)
            com.apple.android.music.collection.mediaapi.fragment.e r3 = new com.apple.android.music.collection.mediaapi.fragment.e
            r0 = 3
            r3.<init>(r2, r0)
            r2.f44106T = r3
            androidx.lifecycle.m r3 = new androidx.lifecycle.m
            r0 = 1
            r3.<init>(r2, r0)
            r2.f44107U = r3
            com.apple.android.music.collection.mediaapi.viewmodel.p r3 = new com.apple.android.music.collection.mediaapi.viewmodel.p
            r3.<init>(r2, r0)
            r2.f44108V = r3
            com.apple.android.music.commerce.fragments.Y r3 = new com.apple.android.music.commerce.fragments.Y
            r0 = 2
            r3.<init>(r2, r0)
            r2.f44109W = r3
            com.apple.android.music.library2.p r3 = new com.apple.android.music.library2.p
            r3.<init>(r2)
            r2.f44110X = r3
            com.apple.android.music.collection.mediaapi.viewmodel.q r3 = new com.apple.android.music.collection.mediaapi.viewmodel.q
            r0 = 1
            r3.<init>(r2, r0)
            r2.f44111Y = r3
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final android.view.View onCreateView(android.view.LayoutInflater r10, android.view.ViewGroup r11, android.os.Bundle r12) {
            r9 = this;
            java.lang.String r0 = "inflater"
            kotlin.jvm.internal.l.g(r10, r0)
            super.onCreateView(r10, r11, r12)
            java.lang.String r12 = "library"
            r9.setPlayActivityFeatureName(r12)
            q8.W2 r12 = androidx.databinding.g.f30585b
            r0 = 2131558981(0x7f0d0245, float:1.8743293E38)
            r1 = 0
            androidx.databinding.ViewDataBinding r10 = androidx.databinding.g.d(r10, r0, r11, r1, r12)
            q8.F4 r10 = (p338q8.F4) r10
            r9.f44121x = r10
            androidx.fragment.app.G r10 = r9.getParentFragmentManager()
            java.lang.String r11 = "getParentFragmentManager(...)"
            kotlin.jvm.internal.l.f(r10, r11)
            com.apple.android.music.library2.LibraryMainContentEpoxyController r10 = r9.x1()
            q8.F4 r11 = r9.f44121x
            r12 = 0
            java.lang.String r0 = "binding"
            if (r11 == 0) goto L13f
            com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView r11 = r11.f69914Z
            r11.setController(r10)
            r9.f44102H = r10
            F7.g r11 = new F7.g
            r2 = 4
            r11.<init>(r9, r2)
            r10.setRetryLibraryLoad(r11)
            r9.f44122y = r10
            android.content.Context r10 = r9.getContext()
            int r10 = com.apple.android.music.utils.f1.e(r10)
            com.apple.android.music.library2.LibraryMainContentEpoxyController r11 = r9.f44122y
            if (r11 == 0) goto L50
            r11.setSpanCount(r10)
        L50:
            androidx.recyclerview.widget.GridLayoutManager r11 = new androidx.recyclerview.widget.GridLayoutManager
            r9.getContext()
            r11.<init>(r10)
            com.apple.android.music.library2.LibraryMainContentEpoxyController r2 = r9.f44122y
            if (r2 == 0) goto L61
            androidx.recyclerview.widget.GridLayoutManager$c r2 = r2.getSpanSizeLookup()
            goto L62
        L61:
            r2 = r12
        L62:
            r11.f33063n0 = r2
            androidx.recyclerview.widget.RecyclerView r2 = r9.getRecyclerView()
            r2.setLayoutManager(r11)
            androidx.recyclerview.widget.RecyclerView r11 = r9.getRecyclerView()
            com.apple.android.music.common.F0 r2 = new com.apple.android.music.common.F0
            android.content.Context r3 = r9.getContext()
            r2.<init>(r3, r10)
            r2.f40451j = r1
            com.apple.android.music.library2.LibraryRecyclerContentFragment$c r3 = new com.apple.android.music.library2.LibraryRecyclerContentFragment$c
            r3.<init>(r9, r10)
            r2.f40450i = r3
            java.util.HashSet r10 = new java.util.HashSet
            r10.<init>()
            r2.f40448g = r10
            r11.g(r2)
            com.apple.android.music.library2.LibraryViewModel r10 = r9.getLibraryViewModel()
            androidx.lifecycle.H r10 = r10.getTitlesLiveResult()
            java.lang.Object r10 = r10.getValue()
            if (r10 != 0) goto Lb1
            com.apple.android.music.library2.LibraryViewModel r10 = r9.getLibraryViewModel()
            com.apple.android.music.library2.LibraryViewModel r11 = r9.getLibraryViewModel()
            com.apple.android.music.library.model.LibraryState r11 = r11.getCurrentLibraryState()
            com.apple.android.music.library.model.LibraryStateInterpretor$State r11 = com.apple.android.music.library.model.LibraryStateInterpretor.generateState(r11)
            java.lang.String r2 = "generateState(...)"
            kotlin.jvm.internal.l.f(r11, r2)
            r10.notifyModeChanged(r11)
        Lb1:
            com.apple.android.medialibrary.library.MediaLibrary r10 = com.apple.android.medialibrary.library.a.d0()
            if (r10 != 0) goto Lc1
            I.q0 r10 = new I.q0
            r11 = 3
            r10.<init>(r9, r11)
            r9.b1(r10)
            goto Ld1
        Lc1:
            boolean r10 = F9.o.t()
            if (r10 == 0) goto Lcb
            r9.F()
            goto Lce
        Lcb:
            r9.Z0()
        Lce:
            r9.u()
        Ld1:
            q8.F4 r10 = r9.f44121x
            if (r10 == 0) goto L13b
            G8.s r11 = new G8.s
            r2 = 4
            r11.<init>(r9, r2)
            androidx.swiperefreshlayout.widget.SwipeRefreshLayout r10 = r10.f69915a0
            r10.setOnRefreshListener(r11)
            androidx.lifecycle.MutableLiveData r10 = com.apple.android.music.utils.StoreListener.f51179i
            if (r10 == 0) goto Lf0
            androidx.lifecycle.C r11 = r9.getViewLifecycleOwner()
            com.apple.android.music.library2.LibraryRecyclerContentFragment$setupListeners$3 r2 = new com.apple.android.music.library2.LibraryRecyclerContentFragment$setupListeners$3
            r2.<init>(r9)
            r10.observe(r11, r2)
        Lf0:
            com.apple.android.music.library2.LibraryMainContentEpoxyController r4 = r9.f44122y
            if (r4 == 0) goto L120
            q8.F4 r10 = r9.f44121x
            if (r10 == 0) goto L11c
            r11 = 3
            int r6 = androidx.recyclerview.widget.p.d.n(r11, r1)
            java.util.ArrayList r8 = new java.util.ArrayList
            r11 = 1
            r8.<init>(r11)
            java.lang.Class<com.apple.android.music.k0> r7 = com.apple.android.music.C3613k0.class
            r8.add(r7)
            com.airbnb.epoxy.F r3 = new com.airbnb.epoxy.F
            com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView r5 = r10.f69914Z
            r3.<init>(r4, r5, r6, r7, r8)
            com.apple.android.music.library2.s r10 = new com.apple.android.music.library2.s
            r10.<init>(r9, r4)
            androidx.recyclerview.widget.p r10 = r3.a(r10)
            r4.setItemTouchHelper(r10)
            goto L120
        L11c:
            kotlin.jvm.internal.l.m(r0)
            throw r12
        L120:
            K.b0 r10 = new K.b0
            r11 = 6
            r10.<init>(r9, r11)
            com.apple.android.music.common.B r11 = r9.f44114b0
            r11.b(r10)
            q8.F4 r9 = r9.f44121x
            if (r9 == 0) goto L137
            android.view.View r9 = r9.f30564d
            java.lang.String r10 = "getRoot(...)"
            kotlin.jvm.internal.l.f(r9, r10)
            return r9
        L137:
            kotlin.jvm.internal.l.m(r0)
            throw r12
        L13b:
            kotlin.jvm.internal.l.m(r0)
            throw r12
        L13f:
            kotlin.jvm.internal.l.m(r0)
            throw r12
    }

    @Override // com.apple.android.music.common.fragment.TopNavigationEpoxyFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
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
            Nj.r0 r0 = r4.f44117g
            java.lang.String r1 = "fragment view destroyed"
            if (r0 == 0) goto L21
            J3.I.a(r0, r1)
        L21:
            r4.f44117g = r2
            Nj.r0 r0 = r4.f44118h
            if (r0 == 0) goto L2a
            J3.I.a(r0, r1)
        L2a:
            r4.f44118h = r2
            Nj.r0 r0 = r4.f44119j
            if (r0 == 0) goto L33
            J3.I.a(r0, r1)
        L33:
            r4.f44119j = r2
            Nj.J0 r0 = r4.f44115c0
            if (r0 == 0) goto L41
            java.util.concurrent.CancellationException r3 = new java.util.concurrent.CancellationException
            r3.<init>(r1)
            r0.Q(r3)
        L41:
            r4.f44115c0 = r2
            com.apple.android.music.commerce.fragments.Y r0 = r4.f44109W
            if (r0 == 0) goto L52
            com.apple.android.music.library2.LibraryViewModel r1 = r4.getLibraryViewModel()
            androidx.lifecycle.H r1 = r1.getRecentItemsLiveResult()
            r1.removeObserver(r0)
        L52:
            com.apple.android.music.common.B r0 = r4.f44114b0
            r0.a()
            q8.F4 r0 = r4.f44121x
            if (r0 == 0) goto L63
            com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView r0 = r0.f69914Z
            r0.z0()
            r4.f44102H = r2
            return
        L63:
            java.lang.String r4 = "binding"
            kotlin.jvm.internal.l.m(r4)
            throw r2
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onFragmentChange(boolean r1) {
            r0 = this;
            super.onFragmentChange(r1)
            if (r1 == 0) goto L8
            r0.reload()
        L8:
            return
    }

    @Override // com.apple.android.music.common.fragment.TopNavigationEpoxyFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onFragmentHidden(boolean r1) {
            r0 = this;
            super.onFragmentHidden(r1)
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
            Sb.w r0 = new Sb.w
            r1 = 2
            r0.<init>(r2, r1)
            boolean r2 = r2.n0(r3, r0)
            return r2
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onPrepareOptionsMenu(android.view.Menu r2) {
            r1 = this;
            java.lang.String r0 = "menu"
            kotlin.jvm.internal.l.g(r2, r0)
            super.onPrepareOptionsMenu(r2)
            r1 = 2131363899(0x7f0a083b, float:1.834762E38)
            android.view.MenuItem r1 = r2.findItem(r1)
            Qb.a r2 = Qb.a.f15781a
            r2.getClass()
            boolean r2 = Qb.a.h()
            if (r2 == 0) goto L2f
            com.apple.android.medialibrary.library.MediaLibrary r2 = com.apple.android.medialibrary.library.a.d0()
            if (r2 == 0) goto L2f
            com.apple.android.medialibrary.library.a r2 = (com.apple.android.medialibrary.library.a) r2
            boolean r2 = r2.isReady()
            r0 = 1
            if (r2 != r0) goto L2f
            if (r1 == 0) goto L35
            r1.setVisible(r0)
            return
        L2f:
            if (r1 == 0) goto L35
            r2 = 0
            r1.setVisible(r2)
        L35:
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveFromLibrarySuccessMLEvent(com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent r1) {
            r0 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public void onRemoveOfflineAvailableSuccessMLEvent(com.apple.android.music.medialibrary.events.RemoveOfflineAvailableSuccessMLEvent r3) {
            r2 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.android.music.library.model.LibraryState r3 = r2.getCurrentLibraryState()
            com.apple.android.music.library.model.LibraryState r0 = com.apple.android.music.library.model.LibraryState.NORMAL
            r1 = 0
            if (r3 != r0) goto L22
            com.apple.android.music.library2.LibraryViewModel r3 = r2.getLibraryViewModel()
            java.util.List r3 = r3.getCurrentSectionHeaders()
            if (r3 == 0) goto L22
            com.apple.android.music.library.model.LibrarySections r0 = com.apple.android.music.library.model.LibrarySections.DOWNLOADED
            boolean r3 = r3.contains(r0)
            r0 = 1
            if (r3 != r0) goto L22
            goto L23
        L22:
            r0 = r1
        L23:
            if (r0 == 0) goto L28
            r2.l(r1)
        L28:
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public void onSetOfflineAvailableSuccessMLEvent(com.apple.android.music.medialibrary.events.SetOfflineAvailableSuccessMLEvent r3) {
            r2 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.android.music.library.model.LibraryState r3 = r2.getCurrentLibraryState()
            com.apple.android.music.library.model.LibraryState r0 = com.apple.android.music.library.model.LibraryState.NORMAL
            r1 = 0
            if (r3 != r0) goto L22
            com.apple.android.music.library2.LibraryViewModel r3 = r2.getLibraryViewModel()
            java.util.List r3 = r3.getCurrentSectionHeaders()
            if (r3 == 0) goto L22
            com.apple.android.music.library.model.LibrarySections r0 = com.apple.android.music.library.model.LibrarySections.DOWNLOADED
            boolean r3 = r3.contains(r0)
            if (r3 != 0) goto L22
            r3 = 1
            goto L23
        L22:
            r3 = r1
        L23:
            if (r3 == 0) goto L28
            r2.l(r1)
        L28:
            return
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

    @Override // com.apple.android.music.common.fragment.TopNavigationEpoxyFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(android.view.View r2, android.os.Bundle r3) {
            r1 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r2, r0)
            super.onViewCreated(r2, r3)
            r1.reload()
            lb.b r2 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r2 = r2.a()
            boolean r2 = r2.isLoggedIn()
            if (r2 == 0) goto L29
            Qb.a r2 = Qb.a.f15781a
            r2.getClass()
            boolean r2 = Qb.a.h()
            if (r2 == 0) goto L29
            java.lang.String r2 = r1.pageUrl
            r1.onPageContentReady(r2)
        L29:
            return
    }

    @Override // com.apple.android.music.library2.J
    public final Nj.InterfaceC1721r0 p0() {
            r0 = this;
            Nj.r0 r0 = r0.f44117g
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void refreshViews() {
            r3 = this;
            boolean r0 = r3.l
            if (r0 == 0) goto L12
            r0 = 0
            r3.l = r0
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
            r13 = this;
            boolean r0 = A.b.g()
            java.lang.String r7 = "binding"
            r8 = 0
            if (r0 == 0) goto L46
            Qb.a r0 = Qb.a.f15781a
            r0.getClass()
            boolean r0 = Qb.a.h()
            if (r0 == 0) goto L46
            com.airbnb.epoxy.r r0 = r13.f44102H
            if (r0 == 0) goto L2c
            boolean r0 = r0 instanceof com.apple.android.music.library2.LibraryMainContentEpoxyController
            if (r0 != 0) goto L2c
            q8.F4 r0 = r13.f44121x
            if (r0 == 0) goto L28
            com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView r0 = r0.f69914Z
            r0.z0()
            r13.f44102H = r8
            goto L2c
        L28:
            kotlin.jvm.internal.l.m(r7)
            throw r8
        L2c:
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 == 0) goto La9
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r0 = r0.f37779h
            java.lang.String r1 = "state(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            boolean r0 = r13.I0(r0)
            if (r0 != 0) goto La9
            r0 = 1
            r13.showLoader(r0)
            return
        L46:
            q8.F4 r0 = r13.f44121x
            if (r0 == 0) goto Lae
            androidx.swiperefreshlayout.widget.SwipeRefreshLayout r0 = r0.f69915a0
            r1 = 0
            r0.setRefreshing(r1)
            q8.F4 r0 = r13.f44121x
            if (r0 == 0) goto Laa
            androidx.swiperefreshlayout.widget.SwipeRefreshLayout r0 = r0.f69915a0
            r0.setEnabled(r1)
            r13.removeErrorPage()
            com.airbnb.epoxy.r r0 = r13.f44102H
            boolean r0 = r0 instanceof com.apple.android.music.library2.LibraryUpsellEpoxyController
            if (r0 != 0) goto La9
            com.apple.android.music.library2.LibraryUpsellEpoxyController r9 = new com.apple.android.music.library2.LibraryUpsellEpoxyController
            android.content.Context r10 = r13.requireContext()
            java.lang.String r0 = "requireContext(...)"
            kotlin.jvm.internal.l.f(r10, r0)
            androidx.lifecycle.d0 r0 = r13.f44103L
            java.lang.Object r0 = r0.getValue()
            r11 = r0
            com.apple.android.music.common.ActivityViewModel r11 = (com.apple.android.music.common.ActivityViewModel) r11
            com.apple.android.music.library2.t r0 = new com.apple.android.music.library2.t
            java.lang.String r5 = "canLoadContent()Z"
            r6 = 0
            r1 = 0
            java.lang.Class<com.apple.android.music.library2.LibraryRecyclerContentFragment> r3 = com.apple.android.music.library2.LibraryRecyclerContentFragment.class
            java.lang.String r4 = "canLoadContent"
            r2 = r13
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r12 = r0
            com.apple.android.music.library2.u r0 = new com.apple.android.music.library2.u
            java.lang.String r5 = "showNetworkErrorPage()V"
            r6 = 0
            r1 = 0
            java.lang.Class<com.apple.android.music.library2.LibraryRecyclerContentFragment> r3 = com.apple.android.music.library2.LibraryRecyclerContentFragment.class
            java.lang.String r4 = "showNetworkErrorPage"
            r2 = r13
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r9.<init>(r10, r11, r12, r0)
            q8.F4 r0 = r13.f44121x
            if (r0 == 0) goto La5
            com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView r0 = r0.f69914Z
            r0.setController(r9)
            r9.requestModelBuild()
            r13.f44102H = r9
            return
        La5:
            kotlin.jvm.internal.l.m(r7)
            throw r8
        La9:
            return
        Laa:
            kotlin.jvm.internal.l.m(r7)
            throw r8
        Lae:
            kotlin.jvm.internal.l.m(r7)
            throw r8
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void reloadFromFavoriteUpdateEvent(com.apple.android.music.common.v0 r2) {
            r1 = this;
            java.lang.String r0 = "newFavoriteStateItem"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.A1()
            com.apple.android.music.library2.LibraryViewModel r2 = r1.getLibraryViewModel()
            r2.forceNextLibraryRecentsRequery()
            r2 = 0
            r1.l(r2)
            return
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final boolean shouldListenToDownloadState() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // com.apple.android.music.common.fragment.TopNavigationEpoxyFragment, com.apple.android.music.common.fragment.C3464a
    public final void showLoader(boolean r4) {
            r3 = this;
            if (r4 == 0) goto L15
            com.airbnb.epoxy.r r0 = r3.f44102H
            com.apple.android.music.library2.LibraryMainContentEpoxyController r1 = r3.f44122y
            if (r0 != r1) goto L23
            if (r1 == 0) goto L23
            com.airbnb.epoxy.s r0 = r1.getAdapter()
            if (r0 == 0) goto L23
            int r0 = r0.l
            if (r0 <= 0) goto L23
            return
        L15:
            Nj.J0 r0 = r3.f44112Z
            if (r0 == 0) goto L23
            java.util.concurrent.CancellationException r1 = new java.util.concurrent.CancellationException
            java.lang.String r2 = "Loader is explicitly dismissed; cancel the Library page content wait task."
            r1.<init>(r2)
            r0.Q(r1)
        L23:
            super.showLoader(r4)
            return
    }

    @Override // com.apple.android.music.common.fragment.TopNavigationEpoxyFragment
    public final void u1() {
            r0 = this;
            return
    }

    public com.apple.android.music.library2.LibraryMainContentEpoxyController x1() {
            r6 = this;
            com.apple.android.music.library2.LibraryMainContentEpoxyController r0 = new com.apple.android.music.library2.LibraryMainContentEpoxyController
            androidx.fragment.app.t r1 = r6.requireActivity()
            java.lang.String r2 = "requireActivity(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            androidx.lifecycle.C r2 = r6.getViewLifecycleOwner()
            java.lang.String r3 = "getViewLifecycleOwner(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            com.apple.android.music.library2.LibraryViewModel r3 = r6.getLibraryViewModel()
            com.apple.android.music.common.banner.ActionBannerViewModel r4 = r6.y1()
            r5 = r6
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }

    @Override // com.apple.android.music.library2.J
    public final Nj.InterfaceC1721r0 y() {
            r0 = this;
            Nj.J0 r0 = r0.f44115c0
            return r0
    }

    public final com.apple.android.music.common.banner.ActionBannerViewModel y1() {
            r0 = this;
            androidx.lifecycle.d0 r0 = r0.f44104M
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.common.banner.ActionBannerViewModel r0 = (com.apple.android.music.common.banner.ActionBannerViewModel) r0
            return r0
    }

    public final void z1() {
            r3 = this;
            Nj.J0 r0 = r3.f44113a0
            if (r0 == 0) goto Le
            java.util.concurrent.CancellationException r1 = new java.util.concurrent.CancellationException
            java.lang.String r2 = "Refresh loading spinner is explicitly dismissed; cancel the Library page refresh wait task."
            r1.<init>(r2)
            r0.Q(r1)
        Le:
            q8.F4 r3 = r3.f44121x
            if (r3 == 0) goto L19
            androidx.swiperefreshlayout.widget.SwipeRefreshLayout r3 = r3.f69915a0
            r0 = 0
            r3.setRefreshing(r0)
            return
        L19:
            java.lang.String r3 = "binding"
            kotlin.jvm.internal.l.m(r3)
            r3 = 0
            throw r3
    }
}
