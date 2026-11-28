package com.apple.android.music.library3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006+²\u0006\f\u0010\u0006\u001a\u00020\u00058\nX\u008a\u0084\u0002²\u0006\f\u0010\b\u001a\u00020\u00078\nX\u008a\u0084\u0002²\u0006\u000e\u0010\n\u001a\u0004\u0018\u00010\t8\nX\u008a\u0084\u0002²\u0006\u000e\u0010\f\u001a\u0004\u0018\u00010\u000b8\nX\u008a\u0084\u0002²\u0006\u0012\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\nX\u008a\u0084\u0002²\u0006\u0014\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r8\nX\u008a\u0084\u0002²\u0006\u0014\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00118\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u0015\u001a\u0004\u0018\u00010\u00148\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u0017\u001a\u0004\u0018\u00010\u00168\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u0019\u001a\u0004\u0018\u00010\u00188\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\nX\u008a\u0084\u0002²\u0006\f\u0010\u001c\u001a\u00020\u00078\nX\u008a\u0084\u0002²\u0006\f\u0010\u001d\u001a\u00020\u00078\nX\u008a\u0084\u0002²\u0006\f\u0010\u001e\u001a\u00020\u00078\nX\u008a\u0084\u0002²\u0006\u000e\u0010 \u001a\u00020\u001f8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010!\u001a\u00020\u00078\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\"\u001a\u00020\u00078\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\nX\u008a\u0084\u0002²\u0006\u000e\u0010#\u001a\u00020\u00078\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010$\u001a\u00020\u00078\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010%\u001a\u00020\u00078\n@\nX\u008a\u008e\u0002²\u0006\u0012\u0010'\u001a\b\u0012\u0004\u0012\u00020&0\u00118\nX\u008a\u0084\u0002²\u0006\u0012\u0010(\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\nX\u008a\u0084\u0002²\u0006\f\u0010\u0006\u001a\u00020\u00058\nX\u008a\u0084\u0002²\u0006\f\u0010*\u001a\u00020)8\nX\u008a\u0084\u0002"}, d2 = {"Lcom/apple/android/music/library3/LibraryComposeContentFragment;", "LYb/i;", "Lcom/apple/android/music/library2/J;", "<init>", "()V", "Lcom/apple/android/music/common/ActivityViewModel;", "activityViewModel", "", "isSubscriberEnabled", "Lcom/apple/android/music/library3/H;", "libraryLoadingError", "Lcom/apple/android/music/library3/G;", "showLibraryLoader", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "pinItems", "recentItemsList", "", "Lcom/apple/android/music/library/model/LibrarySections;", "headerSectionsList", "Lcom/apple/android/music/library2/a;", "bannerProgress", "LQ7/e;", "actionBanner", "Lcom/apple/android/music/library2/I;", "titles", "Lcom/apple/android/music/library/model/LibraryState;", "libraryState", "isEditPinsMode", "isLibraryPinsTooltipAlreadyDismissed", "isRefreshing", "", "pinItemMovePositionOffset", "isRefreshingWorkaround", "showBottomMenu", "isLibraryCreated", "isLibraryReady", "isOverlapWithNavTabs", "LBa/C$d;", "builder", "libraryPins", "Lcom/apple/android/music/common/BaseViewModel;", "baseViewModel", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class LibraryComposeContentFragment extends Yb.i implements com.apple.android.music.library2.J {

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public static final /* synthetic */ int f44381U = 0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final com.apple.android.music.common.B f44382H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public Nj.J0 f44383L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public com.apple.android.music.common.C3492t0 f44384M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public Nj.J0 f44385Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public h9.a f44386T;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Nj.InterfaceC1721r0 f44387a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Nj.InterfaceC1721r0 f44388b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Nj.InterfaceC1721r0 f44389c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent f44390d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f44391e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.lifecycle.d0 f44392f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.lifecycle.d0 f44393g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final androidx.lifecycle.d0 f44394h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public com.apple.android.music.library3.C3688h f44395j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public androidx.lifecycle.K<kotlin.Unit> f44396k;
    public com.apple.android.music.library3.C3696l l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Nj.J0 f44397x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Nj.J0 f44398y;

    /* JADX INFO: compiled from: MusicApp */
    public static final class A extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library3.LibraryComposeContentFragment f44399a;

        public A(com.apple.android.music.library3.LibraryComposeContentFragment r1) {
                r0 = this;
                r0.f44399a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                com.apple.android.music.library3.LibraryComposeContentFragment r0 = r0.f44399a
                androidx.fragment.app.t r0 = r0.requireActivity()
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class B extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library3.LibraryComposeContentFragment f44400a;

        public B(com.apple.android.music.library3.LibraryComposeContentFragment r1) {
                r0 = this;
                r0.f44400a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r0 = this;
                com.apple.android.music.library3.LibraryComposeContentFragment r0 = r0.f44400a
                androidx.fragment.app.t r0 = r0.requireActivity()
                s3.a r0 = r0.getDefaultViewModelCreationExtras()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class C extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library3.LibraryComposeContentFragment f44401a;

        public C(com.apple.android.music.library3.LibraryComposeContentFragment r1) {
                r0 = this;
                r0.f44401a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r1 = this;
                com.apple.android.music.library3.LibraryComposeContentFragment r1 = r1.f44401a
                androidx.fragment.app.t r1 = r1.requireActivity()
                androidx.lifecycle.e0$c r1 = r1.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "requireActivity().defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r1, r0)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class D extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library3.LibraryComposeContentFragment f44402a;

        public D(com.apple.android.music.library3.LibraryComposeContentFragment r1) {
                r0 = this;
                r0.f44402a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                com.apple.android.music.library3.LibraryComposeContentFragment r0 = r0.f44402a
                androidx.fragment.app.t r0 = r0.requireActivity()
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class E extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library3.LibraryComposeContentFragment f44403a;

        public E(com.apple.android.music.library3.LibraryComposeContentFragment r1) {
                r0 = this;
                r0.f44403a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r0 = this;
                com.apple.android.music.library3.LibraryComposeContentFragment r0 = r0.f44403a
                androidx.fragment.app.t r0 = r0.requireActivity()
                s3.a r0 = r0.getDefaultViewModelCreationExtras()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class F extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library3.LibraryComposeContentFragment f44404a;

        public F(com.apple.android.music.library3.LibraryComposeContentFragment r1) {
                r0 = this;
                r0.f44404a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r1 = this;
                com.apple.android.music.library3.LibraryComposeContentFragment r1 = r1.f44404a
                androidx.fragment.app.t r1 = r1.requireActivity()
                androidx.lifecycle.e0$c r1 = r1.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "requireActivity().defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r1, r0)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class G extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library3.LibraryComposeContentFragment f44405a;

        public G(com.apple.android.music.library3.LibraryComposeContentFragment r1) {
                r0 = this;
                r0.f44405a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                com.apple.android.music.library3.LibraryComposeContentFragment r0 = r0.f44405a
                androidx.fragment.app.t r0 = r0.requireActivity()
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class H extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library3.LibraryComposeContentFragment f44406a;

        public H(com.apple.android.music.library3.LibraryComposeContentFragment r1) {
                r0 = this;
                r0.f44406a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r0 = this;
                com.apple.android.music.library3.LibraryComposeContentFragment r0 = r0.f44406a
                androidx.fragment.app.t r0 = r0.requireActivity()
                s3.a r0 = r0.getDefaultViewModelCreationExtras()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class I extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library3.LibraryComposeContentFragment f44407a;

        public I(com.apple.android.music.library3.LibraryComposeContentFragment r1) {
                r0 = this;
                r0.f44407a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r1 = this;
                com.apple.android.music.library3.LibraryComposeContentFragment r1 = r1.f44407a
                androidx.fragment.app.t r1 = r1.requireActivity()
                androidx.lifecycle.e0$c r1 = r1.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "requireActivity().defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r1, r0)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library3.LibraryComposeContentFragment$a, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.library3.LibraryComposeContentFragment$AppBarButtons$1$1", f = "LibraryComposeContentFragment.kt", l = {1306}, m = "invokeSuspend")
    public static final class C3665a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f44408a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library3.LibraryComposeContentFragment f44409b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.Boolean> f44410c;

        /* JADX INFO: renamed from: com.apple.android.music.library3.LibraryComposeContentFragment$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.library3.LibraryComposeContentFragment$AppBarButtons$1$1$1", f = "LibraryComposeContentFragment.kt", l = {}, m = "invokeSuspend")
        public static final class C0531a extends p150gi.i implements p308oi.q<Qj.InterfaceC1833h<? super java.lang.Boolean>, java.lang.Throwable, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public /* synthetic */ java.lang.Throwable f44411a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.Boolean> f44412b;

            public C0531a(p506z0.InterfaceC7000t0<java.lang.Boolean> r1, kotlin.coroutines.Continuation<? super com.apple.android.music.library3.LibraryComposeContentFragment.C3665a.C0531a> r2) {
                    r0 = this;
                    r0.f44412b = r1
                    r1 = 3
                    r0.<init>(r1, r2)
                    return
            }

            @Override // p308oi.q
            public final java.lang.Object invoke(Qj.InterfaceC1833h<? super java.lang.Boolean> r1, java.lang.Throwable r2, kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
                    r0 = this;
                    Qj.h r1 = (Qj.InterfaceC1833h) r1
                    java.lang.Throwable r2 = (java.lang.Throwable) r2
                    kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
                    com.apple.android.music.library3.LibraryComposeContentFragment$a$a r1 = new com.apple.android.music.library3.LibraryComposeContentFragment$a$a
                    z0.t0<java.lang.Boolean> r0 = r0.f44412b
                    r1.<init>(r0, r3)
                    r1.f44411a = r2
                    kotlin.Unit r0 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r1.invokeSuspend(r0)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                    r1 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    p020ai.r.b(r2)
                    java.lang.Throwable r2 = r1.f44411a
                    if (r2 != 0) goto L1d
                    com.apple.android.medialibrary.library.MediaLibrary r2 = com.apple.android.medialibrary.library.a.d0()
                    if (r2 == 0) goto L11
                    r2 = 1
                    goto L12
                L11:
                    r2 = 0
                L12:
                    int r0 = com.apple.android.music.library3.LibraryComposeContentFragment.f44381U
                    java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
                    z0.t0<java.lang.Boolean> r1 = r1.f44412b
                    r1.setValue(r2)
                L1d:
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    return r1
            }
        }

        public C3665a(com.apple.android.music.library3.LibraryComposeContentFragment r1, p506z0.InterfaceC7000t0<java.lang.Boolean> r2, kotlin.coroutines.Continuation<? super com.apple.android.music.library3.LibraryComposeContentFragment.C3665a> r3) {
                r0 = this;
                r0.f44409b = r1
                r0.f44410c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.library3.LibraryComposeContentFragment$a r2 = new com.apple.android.music.library3.LibraryComposeContentFragment$a
                com.apple.android.music.library3.LibraryComposeContentFragment r0 = r1.f44409b
                z0.t0<java.lang.Boolean> r1 = r1.f44410c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.library3.LibraryComposeContentFragment$a r0 = (com.apple.android.music.library3.LibraryComposeContentFragment.C3665a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f44408a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r6)
                goto L38
            Ld:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L15:
                p020ai.r.b(r6)
                com.apple.android.music.library3.LibraryComposeContentFragment r6 = r5.f44409b
                com.apple.android.music.library2.LibraryViewModel r6 = r6.getLibraryViewModel()
                Qj.g r6 = r6.getMediaLibraryCreationFlow()
                com.apple.android.music.library3.LibraryComposeContentFragment$a$a r1 = new com.apple.android.music.library3.LibraryComposeContentFragment$a$a
                z0.t0<java.lang.Boolean> r3 = r5.f44410c
                r4 = 0
                r1.<init>(r3, r4)
                Qj.v r3 = new Qj.v
                r3.<init>(r6, r1)
                r5.f44408a = r2
                java.lang.Object r5 = com.apple.android.music.library3.Q0.j(r3, r5)
                if (r5 != r0) goto L38
                return r0
            L38:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library3.LibraryComposeContentFragment$b, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.library3.LibraryComposeContentFragment$AppBarButtons$2$1", f = "LibraryComposeContentFragment.kt", l = {1318}, m = "invokeSuspend")
    public static final class C3666b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f44413a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library3.LibraryComposeContentFragment f44414b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.Boolean> f44415c;

        /* JADX INFO: renamed from: com.apple.android.music.library3.LibraryComposeContentFragment$b$a */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.library3.LibraryComposeContentFragment$AppBarButtons$2$1$1", f = "LibraryComposeContentFragment.kt", l = {}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p308oi.q<Qj.InterfaceC1833h<? super com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState>, java.lang.Throwable, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public /* synthetic */ java.lang.Throwable f44416a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.library3.LibraryComposeContentFragment f44417b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.Boolean> f44418c;

            public a(com.apple.android.music.library3.LibraryComposeContentFragment r1, p506z0.InterfaceC7000t0<java.lang.Boolean> r2, kotlin.coroutines.Continuation<? super com.apple.android.music.library3.LibraryComposeContentFragment.C3666b.a> r3) {
                    r0 = this;
                    r0.f44417b = r1
                    r0.f44418c = r2
                    r1 = 3
                    r0.<init>(r1, r3)
                    return
            }

            @Override // p308oi.q
            public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState> r2, java.lang.Throwable r3, kotlin.coroutines.Continuation<? super kotlin.Unit> r4) {
                    r1 = this;
                    Qj.h r2 = (Qj.InterfaceC1833h) r2
                    java.lang.Throwable r3 = (java.lang.Throwable) r3
                    kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
                    com.apple.android.music.library3.LibraryComposeContentFragment$b$a r2 = new com.apple.android.music.library3.LibraryComposeContentFragment$b$a
                    com.apple.android.music.library3.LibraryComposeContentFragment r0 = r1.f44417b
                    z0.t0<java.lang.Boolean> r1 = r1.f44418c
                    r2.<init>(r0, r1, r4)
                    r2.f44416a = r3
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r1 = r2.invokeSuspend(r1)
                    return r1
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r3) {
                    r2 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    p020ai.r.b(r3)
                    java.lang.Throwable r3 = r2.f44416a
                    if (r3 != 0) goto L26
                    com.apple.android.medialibrary.library.MediaLibrary r3 = com.apple.android.medialibrary.library.a.d0()
                    r0 = 0
                    if (r3 == 0) goto L1a
                    com.apple.android.medialibrary.library.a r3 = (com.apple.android.medialibrary.library.a) r3
                    boolean r3 = r3.isReady()
                    r1 = 1
                    if (r3 != r1) goto L1a
                    r0 = r1
                L1a:
                    int r3 = com.apple.android.music.library3.LibraryComposeContentFragment.f44381U
                    java.lang.Boolean r3 = java.lang.Boolean.valueOf(r0)
                    z0.t0<java.lang.Boolean> r2 = r2.f44418c
                    r2.setValue(r3)
                    goto L35
                L26:
                    com.apple.android.music.library3.LibraryComposeContentFragment r2 = r2.f44417b
                    java.lang.String r2 = r2.b0()
                    java.lang.String r0 = "AppBarButtons(): canceled before MediaLibrary was successfully initialized!"
                    int r2 = android.util.Log.w(r2, r0, r3)
                    Nj.K.c(r2)
                L35:
                    kotlin.Unit r2 = kotlin.Unit.f62964a
                    return r2
            }
        }

        public C3666b(com.apple.android.music.library3.LibraryComposeContentFragment r1, p506z0.InterfaceC7000t0<java.lang.Boolean> r2, kotlin.coroutines.Continuation<? super com.apple.android.music.library3.LibraryComposeContentFragment.C3666b> r3) {
                r0 = this;
                r0.f44414b = r1
                r0.f44415c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.library3.LibraryComposeContentFragment$b r2 = new com.apple.android.music.library3.LibraryComposeContentFragment$b
                com.apple.android.music.library3.LibraryComposeContentFragment r0 = r1.f44414b
                z0.t0<java.lang.Boolean> r1 = r1.f44415c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.library3.LibraryComposeContentFragment$b r0 = (com.apple.android.music.library3.LibraryComposeContentFragment.C3666b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.f44413a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r7)
                goto L38
            Ld:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L15:
                p020ai.r.b(r7)
                com.apple.android.music.library3.LibraryComposeContentFragment r7 = r6.f44414b
                com.apple.android.music.library2.LibraryViewModel r1 = r7.getLibraryViewModel()
                Qj.g r1 = r1.getMediaLibraryInitializedFlow()
                com.apple.android.music.library3.LibraryComposeContentFragment$b$a r3 = new com.apple.android.music.library3.LibraryComposeContentFragment$b$a
                z0.t0<java.lang.Boolean> r4 = r6.f44415c
                r5 = 0
                r3.<init>(r7, r4, r5)
                Qj.v r7 = new Qj.v
                r7.<init>(r1, r3)
                r6.f44413a = r2
                java.lang.Object r6 = com.apple.android.music.library3.Q0.j(r7, r6)
                if (r6 != r0) goto L38
                return r0
            L38:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library3.LibraryComposeContentFragment$c, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.library3.LibraryComposeContentFragment$LibraryContent$3$1", f = "LibraryComposeContentFragment.kt", l = {828}, m = "invokeSuspend")
    public static final class C3667c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f44419a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Qj.InterfaceC1832g<kotlin.Unit> f44420b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ V.Z f44421c;

        /* JADX INFO: renamed from: com.apple.android.music.library3.LibraryComposeContentFragment$c$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ V.Z f44422a;

            public a(V.Z r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f44422a = r1
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(java.lang.Object r2, kotlin.coroutines.Continuation r3) {
                    r1 = this;
                    kotlin.Unit r2 = (kotlin.Unit) r2
                    L0.u r2 = V.Z.w
                    V.Z r1 = r1.f44422a
                    V.U r2 = new V.U
                    r0 = 0
                    r2.<init>(r1, r0)
                    K.O0 r0 = K.O0.Default
                    java.lang.Object r1 = r1.a(r0, r2, r3)
                    fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
                    if (r1 != r2) goto L17
                    goto L19
                L17:
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                L19:
                    if (r1 != r2) goto L1c
                    return r1
                L1c:
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    return r1
            }
        }

        public C3667c(Qj.InterfaceC1832g<kotlin.Unit> r1, V.Z r2, kotlin.coroutines.Continuation<? super com.apple.android.music.library3.LibraryComposeContentFragment.C3667c> r3) {
                r0 = this;
                r0.f44420b = r1
                r0.f44421c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.library3.LibraryComposeContentFragment$c r2 = new com.apple.android.music.library3.LibraryComposeContentFragment$c
                Qj.g<kotlin.Unit> r0 = r1.f44420b
                V.Z r1 = r1.f44421c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.library3.LibraryComposeContentFragment$c r0 = (com.apple.android.music.library3.LibraryComposeContentFragment.C3667c) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f44419a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L2a
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                com.apple.android.music.library3.LibraryComposeContentFragment$c$a r4 = new com.apple.android.music.library3.LibraryComposeContentFragment$c$a
                V.Z r1 = r3.f44421c
                r4.<init>(r1)
                r3.f44419a = r2
                Qj.g<kotlin.Unit> r1 = r3.f44420b
                java.lang.Object r3 = r1.collect(r4, r3)
                if (r3 != r0) goto L2a
                return r0
            L2a:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library3.LibraryComposeContentFragment$d, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3668d implements p308oi.q<V.InterfaceC2530v, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library3.LibraryComposeContentFragment f44423a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p268mh.C5525w f44424b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0 f44425c;

        public C3668d(com.apple.android.music.library3.LibraryComposeContentFragment r1, p268mh.C5525w r2, p506z0.InterfaceC7000t0 r3) {
                r0 = this;
                r0.<init>()
                r0.f44423a = r1
                r0.f44424b = r2
                r0.f44425c = r3
                return
        }

        @Override // p308oi.q
        public final kotlin.Unit invoke(V.InterfaceC2530v r7, p506z0.InterfaceC6988n r8, java.lang.Integer r9) {
                r6 = this;
                V.v r7 = (V.InterfaceC2530v) r7
                r4 = r8
                z0.n r4 = (p506z0.InterfaceC6988n) r4
                java.lang.Number r9 = (java.lang.Number) r9
                int r8 = r9.intValue()
                java.lang.String r9 = "$this$item"
                kotlin.jvm.internal.l.g(r7, r9)
                r7 = r8 & 17
                r8 = 16
                if (r7 != r8) goto L21
                boolean r7 = r4.j()
                if (r7 != 0) goto L1d
                goto L21
            L1d:
                r4.I()
                goto L37
            L21:
                com.apple.android.music.library3.LibraryComposeContentFragment r0 = r6.f44423a
                r7 = 0
                java.lang.String r1 = r0.T(r7, r7)
                z0.t0 r7 = r6.f44425c
                java.lang.Object r7 = r7.getValue()
                r2 = r7
                java.util.List r2 = (java.util.List) r2
                mh.w r3 = r6.f44424b
                r5 = 0
                r0.x1(r1, r2, r3, r4, r5)
            L37:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library3.LibraryComposeContentFragment$e, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3669e implements p308oi.q<V.InterfaceC2530v, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f44426a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library3.LibraryComposeContentFragment f44427b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0 f44428c;

        public C3669e(com.apple.android.music.library3.LibraryComposeContentFragment r1, p506z0.InterfaceC7000t0 r2, boolean r3) {
                r0 = this;
                r0.<init>()
                r0.f44426a = r3
                r0.f44427b = r1
                r0.f44428c = r2
                return
        }

        @Override // p308oi.q
        public final kotlin.Unit invoke(V.InterfaceC2530v r2, p506z0.InterfaceC6988n r3, java.lang.Integer r4) {
                r1 = this;
                V.v r2 = (V.InterfaceC2530v) r2
                z0.n r3 = (p506z0.InterfaceC6988n) r3
                java.lang.Number r4 = (java.lang.Number) r4
                int r4 = r4.intValue()
                java.lang.String r0 = "$this$item"
                kotlin.jvm.internal.l.g(r2, r0)
                r2 = r4 & 17
                r4 = 16
                if (r2 != r4) goto L20
                boolean r2 = r3.j()
                if (r2 != 0) goto L1c
                goto L20
            L1c:
                r3.I()
                goto L32
            L20:
                int r2 = com.apple.android.music.library3.LibraryComposeContentFragment.f44381U
                z0.t0 r2 = r1.f44428c
                java.lang.Object r2 = r2.getValue()
                com.apple.android.music.library.model.LibraryState r2 = (com.apple.android.music.library.model.LibraryState) r2
                com.apple.android.music.library3.LibraryComposeContentFragment r4 = r1.f44427b
                r0 = 0
                boolean r1 = r1.f44426a
                Sb.C2287t2.a(r2, r1, r4, r3, r0)
            L32:
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library3.LibraryComposeContentFragment$f, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3670f implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f44429a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f44430b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ V.Z f44431c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library3.LibraryComposeContentFragment f44432d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0 f44433e;

        public C3670f(boolean r1, boolean r2, V.Z r3, com.apple.android.music.library3.LibraryComposeContentFragment r4, p506z0.InterfaceC7000t0 r5) {
                r0 = this;
                r0.<init>()
                r0.f44429a = r1
                r0.f44430b = r2
                r0.f44431c = r3
                r0.f44432d = r4
                r0.f44433e = r5
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r9, java.lang.Integer r10) {
                r8 = this;
                r5 = r9
                z0.n r5 = (p506z0.InterfaceC6988n) r5
                java.lang.Number r10 = (java.lang.Number) r10
                int r9 = r10.intValue()
                r9 = r9 & 3
                r10 = 2
                if (r9 != r10) goto L19
                boolean r9 = r5.j()
                if (r9 != 0) goto L15
                goto L19
            L15:
                r5.I()
                goto L82
            L19:
                boolean r9 = r8.f44429a
                if (r9 != 0) goto L6c
                r9 = 80554418(0x4cd29b2, float:4.823356E-36)
                r5.P(r9)
                z0.t0 r9 = r8.f44433e
                boolean r10 = r8.f44430b
                com.apple.android.music.library3.LibraryComposeContentFragment r0 = r8.f44432d
                r1 = 1
                if (r10 == 0) goto L4a
                r8 = 80583930(0x4cd9cfa, float:4.833943E-36)
                r5.P(r8)
                Ba.C r8 = Ba.C.f988a
                com.apple.android.music.library3.m r10 = new com.apple.android.music.library3.m
                r10.<init>(r0, r9)
                r9 = 1515543294(0x5a555afe, float:1.5013554E16)
                H0.h r9 = H0.i.c(r9, r1, r10, r5)
                r10 = 0
                r0 = 54
                r8.i(r9, r5, r0, r10)
                r5.J()
                goto L68
            L4a:
                r10 = 80755670(0x4d03bd6, float:4.8955516E-36)
                r5.P(r10)
                Ba.C r10 = Ba.C.f988a
                com.apple.android.music.library3.n r2 = new com.apple.android.music.library3.n
                r2.<init>(r0, r9)
                r9 = -1710120026(0xffffffff9a11a3a6, float:-3.011749E-23)
                H0.h r9 = H0.i.c(r9, r1, r2, r5)
                V.Z r8 = r8.f44431c
                r0 = 432(0x1b0, float:6.05E-43)
                r10.k(r8, r9, r5, r0)
                r5.J()
            L68:
                r5.J()
                goto L82
            L6c:
                r8 = 81064833(0x4d4f381, float:5.0064583E-36)
                r5.P(r8)
                Ba.C r0 = Ba.C.f988a
                r6 = 24576(0x6000, float:3.4438E-41)
                r7 = 15
                r1 = 0
                r2 = 0
                r3 = 0
                r4 = 0
                r0.a(r1, r2, r3, r4, r5, r6, r7)
                r5.J()
            L82:
                kotlin.Unit r8 = kotlin.Unit.f62964a
                return r8
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library3.LibraryComposeContentFragment$g, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3671g implements p506z0.Q {
        @Override // p506z0.Q
        public final void dispose() {
                r0 = this;
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library3.LibraryComposeContentFragment$h, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3672h implements p506z0.Q {
        @Override // p506z0.Q
        public final void dispose() {
                r0 = this;
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library3.LibraryComposeContentFragment$i, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.library3.LibraryComposeContentFragment$LibraryContent$librarySectionsGridState$1$1", f = "LibraryComposeContentFragment.kt", l = {}, m = "invokeSuspend")
    public static final class C3673i extends p150gi.i implements p308oi.r<Nj.G, V.InterfaceC2523n, V.InterfaceC2523n, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ V.InterfaceC2523n f44434a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ V.InterfaceC2523n f44435b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0 f44436c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC6996r0 f44437d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library3.LibraryComposeContentFragment f44438e;

        public C3673i(p506z0.InterfaceC7000t0 r1, p506z0.InterfaceC6996r0 r2, com.apple.android.music.library3.LibraryComposeContentFragment r3, kotlin.coroutines.Continuation r4) {
                r0 = this;
                r0.f44436c = r1
                r0.f44437d = r2
                r0.f44438e = r3
                r1 = 4
                r0.<init>(r1, r4)
                return
        }

        @Override // p308oi.r
        public final java.lang.Object invoke(Nj.G r3, V.InterfaceC2523n r4, V.InterfaceC2523n r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
                r2 = this;
                Nj.G r3 = (Nj.G) r3
                V.n r4 = (V.InterfaceC2523n) r4
                V.n r5 = (V.InterfaceC2523n) r5
                kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
                com.apple.android.music.library3.LibraryComposeContentFragment$i r3 = new com.apple.android.music.library3.LibraryComposeContentFragment$i
                z0.t0 r0 = r2.f44436c
                z0.r0 r1 = r2.f44437d
                com.apple.android.music.library3.LibraryComposeContentFragment r2 = r2.f44438e
                r3.<init>(r0, r1, r2, r6)
                r3.f44434a = r4
                r3.f44435b = r5
                kotlin.Unit r2 = kotlin.Unit.f62964a
                java.lang.Object r2 = r3.invokeSuspend(r2)
                return r2
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r5)
                V.n r5 = r4.f44434a
                V.n r0 = r4.f44435b
                int r1 = com.apple.android.music.library3.LibraryComposeContentFragment.f44381U
                z0.t0 r1 = r4.f44436c
                java.lang.Object r1 = r1.getValue()
                java.util.List r1 = (java.util.List) r1
                if (r1 == 0) goto L3b
                java.util.Collection r1 = (java.util.Collection) r1
                java.util.ArrayList r1 = p042bi.v.O0(r1)
                int r0 = r0.getIndex()
                z0.r0 r2 = r4.f44437d
                int r3 = r2.p()
                int r0 = r0 - r3
                int r5 = r5.getIndex()
                int r2 = r2.p()
                int r5 = r5 - r2
                com.apple.android.music.utils.ExtensionsKt.s(r1, r5, r0)
                com.apple.android.music.library3.LibraryComposeContentFragment r4 = r4.f44438e
                com.apple.android.music.library2.LibraryViewModel r4 = r4.getLibraryViewModel()
                r4.notifyHeadersChanged(r1)
            L3b:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.library3.LibraryComposeContentFragment$LibraryContent$reorderableLazyGridStateForPinItems$1$1", f = "LibraryComposeContentFragment.kt", l = {}, m = "invokeSuspend")
    public static final class j extends p150gi.i implements p308oi.r<Nj.G, V.InterfaceC2523n, V.InterfaceC2523n, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ V.InterfaceC2523n f44439a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ V.InterfaceC2523n f44440b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0 f44441c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC6996r0 f44442d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library3.LibraryComposeContentFragment f44443e;

        public j(p506z0.InterfaceC7000t0 r1, p506z0.InterfaceC6996r0 r2, com.apple.android.music.library3.LibraryComposeContentFragment r3, kotlin.coroutines.Continuation r4) {
                r0 = this;
                r0.f44441c = r1
                r0.f44442d = r2
                r0.f44443e = r3
                r1 = 4
                r0.<init>(r1, r4)
                return
        }

        @Override // p308oi.r
        public final java.lang.Object invoke(Nj.G r3, V.InterfaceC2523n r4, V.InterfaceC2523n r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
                r2 = this;
                Nj.G r3 = (Nj.G) r3
                V.n r4 = (V.InterfaceC2523n) r4
                V.n r5 = (V.InterfaceC2523n) r5
                kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
                com.apple.android.music.library3.LibraryComposeContentFragment$j r3 = new com.apple.android.music.library3.LibraryComposeContentFragment$j
                z0.t0 r0 = r2.f44441c
                z0.r0 r1 = r2.f44442d
                com.apple.android.music.library3.LibraryComposeContentFragment r2 = r2.f44443e
                r3.<init>(r0, r1, r2, r6)
                r3.f44439a = r4
                r3.f44440b = r5
                kotlin.Unit r2 = kotlin.Unit.f62964a
                java.lang.Object r2 = r3.invokeSuspend(r2)
                return r2
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r5)
                V.n r5 = r4.f44439a
                V.n r0 = r4.f44440b
                int r1 = com.apple.android.music.library3.LibraryComposeContentFragment.f44381U
                z0.t0 r1 = r4.f44441c
                java.lang.Object r1 = r1.getValue()
                java.util.List r1 = (java.util.List) r1
                java.util.Collection r1 = (java.util.Collection) r1
                java.util.ArrayList r1 = p042bi.v.O0(r1)
                int r5 = r5.getIndex()
                z0.r0 r2 = r4.f44442d
                int r3 = r2.p()
                int r5 = r5 - r3
                int r0 = r0.getIndex()
                int r2 = r2.p()
                int r0 = r0 - r2
                com.apple.android.music.utils.ExtensionsKt.s(r1, r5, r0)
                com.apple.android.music.library3.LibraryComposeContentFragment r4 = r4.f44443e
                com.apple.android.music.library2.LibraryViewModel r4 = r4.getLibraryViewModel()
                r4.notifyPinItemsChanged(r1)
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class k implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library3.LibraryComposeContentFragment f44444a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.util.List<com.apple.android.music.library.model.LibrarySections> f44445b;

        public k(com.apple.android.music.library3.LibraryComposeContentFragment r1, java.util.List<? extends com.apple.android.music.library.model.LibrarySections> r2) {
                r0 = this;
                r0.<init>()
                r0.f44444a = r1
                r0.f44445b = r2
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r2, java.lang.Integer r3) {
                r1 = this;
                z0.n r2 = (p506z0.InterfaceC6988n) r2
                java.lang.Number r3 = (java.lang.Number) r3
                int r3 = r3.intValue()
                r3 = r3 & 3
                r0 = 2
                if (r3 != r0) goto L18
                boolean r3 = r2.j()
                if (r3 != 0) goto L14
                goto L18
            L14:
                r2.I()
                goto L22
            L18:
                int r3 = com.apple.android.music.library3.LibraryComposeContentFragment.f44381U
                java.util.List<com.apple.android.music.library.model.LibrarySections> r3 = r1.f44445b
                r0 = 0
                com.apple.android.music.library3.LibraryComposeContentFragment r1 = r1.f44444a
                r1.v1(r3, r2, r0)
            L22:
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f44446a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f44447b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ int[] f44448c = null;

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
                com.apple.android.music.library.model.LibraryState r3 = com.apple.android.music.library.model.LibraryState.LIBRARY_EDIT_PINS     // Catch: java.lang.NoSuchFieldError -> L19
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r0[r3] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                r3 = 3
                com.apple.android.music.library.model.LibraryState r4 = com.apple.android.music.library.model.LibraryState.LIBRARY_EDIT_CATEGORIES     // Catch: java.lang.NoSuchFieldError -> L22
                int r4 = r4.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r0[r4] = r3     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                r4 = 4
                com.apple.android.music.library.model.LibraryState r5 = com.apple.android.music.library.model.LibraryState.ADD_MUSIC_TO_PLAYLIST     // Catch: java.lang.NoSuchFieldError -> L2b
                int r5 = r5.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r0[r5] = r4     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                com.apple.android.music.library.model.LibraryState r5 = com.apple.android.music.library.model.LibraryState.ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC     // Catch: java.lang.NoSuchFieldError -> L34
                int r5 = r5.ordinal()     // Catch: java.lang.NoSuchFieldError -> L34
                r6 = 5
                r0[r5] = r6     // Catch: java.lang.NoSuchFieldError -> L34
            L34:
                com.apple.android.music.library.model.LibraryState r5 = com.apple.android.music.library.model.LibraryState.DOWNLOADED_MUSIC     // Catch: java.lang.NoSuchFieldError -> L3d
                int r5 = r5.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3d
                r6 = 6
                r0[r5] = r6     // Catch: java.lang.NoSuchFieldError -> L3d
            L3d:
                com.apple.android.music.library3.LibraryComposeContentFragment.l.f44446a = r0
                com.apple.android.music.library.model.LibrarySections[] r0 = com.apple.android.music.library.model.LibrarySections.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.android.music.library.model.LibrarySections r5 = com.apple.android.music.library.model.LibrarySections.DOWNLOADED     // Catch: java.lang.NoSuchFieldError -> L4e
                int r5 = r5.ordinal()     // Catch: java.lang.NoSuchFieldError -> L4e
                r0[r5] = r1     // Catch: java.lang.NoSuchFieldError -> L4e
            L4e:
                com.apple.android.music.library.model.LibrarySections r5 = com.apple.android.music.library.model.LibrarySections.SHOWS     // Catch: java.lang.NoSuchFieldError -> L56
                int r5 = r5.ordinal()     // Catch: java.lang.NoSuchFieldError -> L56
                r0[r5] = r2     // Catch: java.lang.NoSuchFieldError -> L56
            L56:
                com.apple.android.music.library.model.LibrarySections r5 = com.apple.android.music.library.model.LibrarySections.CURRENTLY_DOWNLOADING     // Catch: java.lang.NoSuchFieldError -> L5e
                int r5 = r5.ordinal()     // Catch: java.lang.NoSuchFieldError -> L5e
                r0[r5] = r3     // Catch: java.lang.NoSuchFieldError -> L5e
            L5e:
                com.apple.android.music.library3.LibraryComposeContentFragment.l.f44447b = r0
                Q7.e$a[] r0 = Q7.e.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                Q7.e$a r5 = Q7.e.a.MLI_INITIATE_IMPORT     // Catch: java.lang.NoSuchFieldError -> L6f
                int r5 = r5.ordinal()     // Catch: java.lang.NoSuchFieldError -> L6f
                r0[r5] = r1     // Catch: java.lang.NoSuchFieldError -> L6f
            L6f:
                Q7.e$a r1 = Q7.e.a.MLI_PROGRESS_INDICATOR     // Catch: java.lang.NoSuchFieldError -> L77
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L77
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L77
            L77:
                Q7.e$a r1 = Q7.e.a.MLI_CONNECTIVITY     // Catch: java.lang.NoSuchFieldError -> L7f
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L7f
                r0[r1] = r3     // Catch: java.lang.NoSuchFieldError -> L7f
            L7f:
                Q7.e$a r1 = Q7.e.a.MLI_COMPLETION     // Catch: java.lang.NoSuchFieldError -> L87
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L87
                r0[r1] = r4     // Catch: java.lang.NoSuchFieldError -> L87
            L87:
                com.apple.android.music.library3.LibraryComposeContentFragment.l.f44448c = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class m extends com.apple.android.music.library2.C3655m {

        /* JADX INFO: renamed from: c0, reason: collision with root package name */
        public final /* synthetic */ boolean f44449c0;

        public m(boolean r1, android.content.Context r2, androidx.lifecycle.C r3, com.apple.android.music.library2.LibraryViewModel r4) {
                r0 = this;
                r0.f44449c0 = r1
                kotlin.jvm.internal.l.d(r2)
                kotlin.jvm.internal.l.d(r3)
                r0.<init>(r2, r3, r4)
                return
        }

        @Override // com.apple.android.music.common.C3492t0, com.apple.android.music.common.r
        public final boolean p0() {
                r0 = this;
                boolean r0 = r0.f44449c0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class n implements Zb.g {
        @Override // Zb.g
        public final void a(O0.i r1, int r2, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r3, W8.d r4, boolean r5, java.lang.String r6, p308oi.q<? super java.lang.Integer, ? super java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, ? super com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType, kotlin.Unit> r7, p308oi.p<? super java.lang.Integer, ? super java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, kotlin.Unit> r8, boolean r9, p506z0.InterfaceC6988n r10, int r11) {
                r0 = this;
                java.lang.String r0 = "modifier"
                kotlin.jvm.internal.l.g(r1, r0)
                java.lang.String r0 = "entities"
                kotlin.jvm.internal.l.g(r3, r0)
                java.lang.String r0 = "gridType"
                kotlin.jvm.internal.l.g(r4, r0)
                java.lang.String r0 = "onClicked"
                kotlin.jvm.internal.l.g(r7, r0)
                java.lang.String r0 = "onLongClicked"
                kotlin.jvm.internal.l.g(r8, r0)
                r0 = -779422410(0xffffffffd18af536, float:-7.460243E10)
                r10.P(r0)
                r10.J()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class o extends com.apple.android.music.model.CommonHeaderCollectionItem {
        @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView, com.apple.android.music.model.ContentTypeAware
        public final int getContentType() {
                r0 = this;
                r0 = 56
                return r0
        }
    }


    /* JADX INFO: compiled from: MusicApp */
    public static final class p extends kotlin.jvm.internal.n implements p308oi.a<androidx.fragment.app.ComponentCallbacksC2867o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library3.LibraryComposeContentFragment f44450a;

        public p(com.apple.android.music.library3.LibraryComposeContentFragment r1) {
                r0 = this;
                r0.f44450a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.fragment.app.ComponentCallbacksC2867o invoke() {
                r0 = this;
                com.apple.android.music.library3.LibraryComposeContentFragment r0 = r0.f44450a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class q extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library3.LibraryComposeContentFragment.p f44451a;

        public q(com.apple.android.music.library3.LibraryComposeContentFragment.p r1) {
                r0 = this;
                r0.f44451a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
                r0 = this;
                com.apple.android.music.library3.LibraryComposeContentFragment$p r0 = r0.f44451a
                java.lang.Object r0 = r0.invoke()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class r extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f44452a;

        public r(p020ai.k r1) {
                r0 = this;
                r0.f44452a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                java.lang.Object r0 = r0.f44452a
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class s extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f44453a;

        public s(p020ai.k r1) {
                r0 = this;
                r0.f44453a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r1 = this;
                java.lang.Object r1 = r1.f44453a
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
    public static final class t extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library3.LibraryComposeContentFragment f44454a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f44455b;

        public t(com.apple.android.music.library3.LibraryComposeContentFragment r1, p020ai.k r2) {
                r0 = this;
                r0.f44454a = r1
                r0.f44455b = r2
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r2 = this;
                java.lang.Object r0 = r2.f44455b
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
                com.apple.android.music.library3.LibraryComposeContentFragment r2 = r2.f44454a
                androidx.lifecycle.e0$c r2 = r2.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r2, r0)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class u extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.fragment.app.ActivityC2871t f44456a;

        public u(androidx.fragment.app.ActivityC2871t r1) {
                r0 = this;
                r0.f44456a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r0 = this;
                androidx.fragment.app.t r0 = r0.f44456a
                androidx.lifecycle.e0$c r0 = r0.getDefaultViewModelProviderFactory()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class v extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.fragment.app.ActivityC2871t f44457a;

        public v(androidx.fragment.app.ActivityC2871t r1) {
                r0 = this;
                r0.f44457a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                androidx.fragment.app.t r0 = r0.f44457a
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class w extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.fragment.app.ActivityC2871t f44458a;

        public w(androidx.fragment.app.ActivityC2871t r1) {
                r0 = this;
                r0.f44458a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r0 = this;
                androidx.fragment.app.t r0 = r0.f44458a
                s3.a r0 = r0.getDefaultViewModelCreationExtras()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.library3.LibraryComposeContentFragment$onViewCreated$1", f = "LibraryComposeContentFragment.kt", l = {412}, m = "invokeSuspend")
    public static final class x extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f44459a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library3.LibraryComposeContentFragment f44460b;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.library3.LibraryComposeContentFragment$onViewCreated$1$2", f = "LibraryComposeContentFragment.kt", l = {}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p308oi.p<java.lang.Boolean, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public /* synthetic */ boolean f44461a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.library3.LibraryComposeContentFragment f44462b;

            public a(com.apple.android.music.library3.LibraryComposeContentFragment r1, kotlin.coroutines.Continuation<? super com.apple.android.music.library3.LibraryComposeContentFragment.x.a> r2) {
                    r0 = this;
                    r0.f44462b = r1
                    r1 = 2
                    r0.<init>(r1, r2)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                    r1 = this;
                    com.apple.android.music.library3.LibraryComposeContentFragment$x$a r0 = new com.apple.android.music.library3.LibraryComposeContentFragment$x$a
                    com.apple.android.music.library3.LibraryComposeContentFragment r1 = r1.f44462b
                    r0.<init>(r1, r3)
                    java.lang.Boolean r2 = (java.lang.Boolean) r2
                    boolean r1 = r2.booleanValue()
                    r0.f44461a = r1
                    return r0
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(java.lang.Boolean r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    java.lang.Boolean r1 = (java.lang.Boolean) r1
                    r1.booleanValue()
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    com.apple.android.music.library3.LibraryComposeContentFragment$x$a r0 = (com.apple.android.music.library3.LibraryComposeContentFragment.x.a) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                    r6 = this;
                    r0 = 1
                    fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                    p020ai.r.b(r7)
                    boolean r7 = r6.f44461a
                    com.apple.android.music.library.model.LibrarySections r1 = com.apple.android.music.library.model.LibrarySections.CURRENTLY_DOWNLOADING
                    r2 = r7 ^ 1
                    r1.setHidden(r2)
                    int r2 = com.apple.android.music.library3.LibraryComposeContentFragment.f44381U
                    com.apple.android.music.library3.LibraryComposeContentFragment r6 = r6.f44462b
                    com.apple.android.music.library.model.LibraryState r2 = r6.getCurrentLibraryState()
                    com.apple.android.music.library.model.LibraryState r3 = com.apple.android.music.library.model.LibraryState.DOWNLOADED_MUSIC
                    r4 = 0
                    if (r2 != r3) goto L31
                    if (r7 == 0) goto L31
                    com.apple.android.music.library2.LibraryViewModel r2 = r6.getLibraryViewModel()
                    java.util.List r2 = r2.getCurrentSectionHeaders()
                    if (r2 == 0) goto L2f
                    boolean r2 = r2.contains(r1)
                    if (r2 != r0) goto L2f
                    goto L31
                L2f:
                    r2 = r0
                    goto L32
                L31:
                    r2 = r4
                L32:
                    com.apple.android.music.library.model.LibraryState r5 = r6.getCurrentLibraryState()
                    if (r5 != r3) goto L4c
                    if (r7 != 0) goto L4c
                    com.apple.android.music.library2.LibraryViewModel r7 = r6.getLibraryViewModel()
                    java.util.List r7 = r7.getCurrentSectionHeaders()
                    if (r7 == 0) goto L4c
                    boolean r7 = r7.contains(r1)
                    if (r7 != r0) goto L4c
                    r7 = r0
                    goto L4d
                L4c:
                    r7 = r4
                L4d:
                    if (r2 != 0) goto L53
                    if (r7 == 0) goto L52
                    goto L53
                L52:
                    r0 = r4
                L53:
                    if (r0 == 0) goto L58
                    r6.l(r4)
                L58:
                    kotlin.Unit r6 = kotlin.Unit.f62964a
                    return r6
            }
        }

        public x(com.apple.android.music.library3.LibraryComposeContentFragment r1, kotlin.coroutines.Continuation<? super com.apple.android.music.library3.LibraryComposeContentFragment.x> r2) {
                r0 = this;
                r0.f44460b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.library3.LibraryComposeContentFragment$x r1 = new com.apple.android.music.library3.LibraryComposeContentFragment$x
                com.apple.android.music.library3.LibraryComposeContentFragment r0 = r0.f44460b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.library3.LibraryComposeContentFragment$x r0 = (com.apple.android.music.library3.LibraryComposeContentFragment.x) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f44459a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r6)
                goto L33
            Ld:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L15:
                p020ai.r.b(r6)
                Ba.O r6 = new Ba.O
                com.apple.android.music.library3.LibraryComposeContentFragment r1 = r5.f44460b
                r3 = 3
                r6.<init>(r1, r3)
                Qj.m0 r6 = C4.f.l(r6)
                com.apple.android.music.library3.LibraryComposeContentFragment$x$a r3 = new com.apple.android.music.library3.LibraryComposeContentFragment$x$a
                r4 = 0
                r3.<init>(r1, r4)
                r5.f44459a = r2
                java.lang.Object r5 = com.apple.android.music.library3.Q0.k(r6, r3, r5)
                if (r5 != r0) goto L33
                return r0
            L33:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.library3.LibraryComposeContentFragment$onViewCreated$2", f = "LibraryComposeContentFragment.kt", l = {435}, m = "invokeSuspend")
    public static final class y extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f44463a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library3.LibraryComposeContentFragment f44464b;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.library3.LibraryComposeContentFragment f44465a;

            /* JADX INFO: renamed from: com.apple.android.music.library3.LibraryComposeContentFragment$y$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public /* synthetic */ class C0532a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final /* synthetic */ int[] f44466a = null;

                static {
                        com.apple.android.music.viewmodel.g[] r0 = com.apple.android.music.viewmodel.g.values()
                        int r0 = r0.length
                        int[] r0 = new int[r0]
                        com.apple.android.music.viewmodel.g r1 = com.apple.android.music.viewmodel.g.LIBRARY_EDIT_PINS     // Catch: java.lang.NoSuchFieldError -> L10
                        int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                        r2 = 1
                        r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
                    L10:
                        com.apple.android.music.viewmodel.g r1 = com.apple.android.music.viewmodel.g.LIBRARY_EDIT_CATEGORIES     // Catch: java.lang.NoSuchFieldError -> L19
                        int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                        r2 = 2
                        r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
                    L19:
                        com.apple.android.music.viewmodel.g r1 = com.apple.android.music.viewmodel.g.LIBRARY_EDIT_SHOW_ACTION_SHEET_BOTTOM     // Catch: java.lang.NoSuchFieldError -> L22
                        int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                        r2 = 3
                        r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
                    L22:
                        com.apple.android.music.viewmodel.g r1 = com.apple.android.music.viewmodel.g.LIBRARY_PINS_FORCE_NEW_QUERY     // Catch: java.lang.NoSuchFieldError -> L2b
                        int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                        r2 = 4
                        r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
                    L2b:
                        com.apple.android.music.library3.LibraryComposeContentFragment.y.a.C0532a.f44466a = r0
                        return
                }
            }

            public a(com.apple.android.music.library3.LibraryComposeContentFragment r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f44465a = r1
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(java.lang.Object r2, kotlin.coroutines.Continuation r3) {
                    r1 = this;
                    P9.e r2 = (P9.e) r2
                    int r3 = com.apple.android.music.library3.LibraryComposeContentFragment.f44381U
                    com.apple.android.music.viewmodel.g r3 = r2.f15332a
                    java.util.Objects.toString(r3)
                    int[] r3 = com.apple.android.music.library3.LibraryComposeContentFragment.y.a.C0532a.f44466a
                    com.apple.android.music.viewmodel.g r2 = r2.f15332a
                    int r2 = r2.ordinal()
                    r2 = r3[r2]
                    com.apple.android.music.library3.LibraryComposeContentFragment r1 = r1.f44465a
                    r3 = 1
                    r0 = 0
                    if (r2 == r3) goto L7a
                    r3 = 2
                    if (r2 == r3) goto L66
                    r3 = 3
                    if (r2 == r3) goto L33
                    r3 = 4
                    if (r2 != r3) goto L2d
                    com.apple.android.music.library2.LibraryViewModel r2 = r1.getLibraryViewModel()
                    r2.forceNextLibraryRecentsRequery()
                    r1.l(r0)
                    goto L81
                L2d:
                    ai.n r1 = new ai.n
                    r1.<init>()
                    throw r1
                L33:
                    com.apple.android.music.library2.LibraryViewModel r2 = r1.getLibraryViewModel()
                    Qj.x0 r2 = r2.getLibraryPins()
                    java.lang.Object r2 = r2.getValue()
                    java.util.Collection r2 = (java.util.Collection) r2
                    boolean r2 = r2.isEmpty()
                    if (r2 != 0) goto L62
                    com.apple.android.music.AppleMusicApplication r2 = com.apple.android.music.AppleMusicApplication.f37873Q
                    android.content.Context r2 = com.apple.android.music.AppleMusicApplication.a.a()
                    r3 = 2132018911(0x7f1406df, float:1.9676142E38)
                    java.lang.String r2 = r2.getString(r3)
                    com.apple.android.music.library3.C r3 = new com.apple.android.music.library3.C
                    r3.<init>(r2)
                    com.apple.android.music.common.t0 r1 = r1.f44384M
                    if (r1 == 0) goto L81
                    r2 = 0
                    r1.s(r0, r2, r3)
                    goto L81
                L62:
                    r1.A1()
                    goto L81
                L66:
                    com.apple.android.music.library2.LibraryViewModel r2 = r1.getLibraryViewModel()
                    androidx.lifecycle.H r2 = r2.getTitlesLiveResult()
                    java.lang.Object r2 = r2.getValue()
                    com.apple.android.music.library2.I r2 = (com.apple.android.music.library2.I) r2
                    if (r2 == 0) goto L81
                    r1.A1()
                    goto L81
                L7a:
                    com.apple.android.music.library2.LibraryViewModel r1 = r1.getLibraryViewModel()
                    r1.notifyModeChanged(r0, r0, r0, r3)
                L81:
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    return r1
            }
        }

        public y(com.apple.android.music.library3.LibraryComposeContentFragment r1, kotlin.coroutines.Continuation<? super com.apple.android.music.library3.LibraryComposeContentFragment.y> r2) {
                r0 = this;
                r0.f44464b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.library3.LibraryComposeContentFragment$y r1 = new com.apple.android.music.library3.LibraryComposeContentFragment$y
                com.apple.android.music.library3.LibraryComposeContentFragment r0 = r0.f44464b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.library3.LibraryComposeContentFragment$y r0 = (com.apple.android.music.library3.LibraryComposeContentFragment.y) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f44463a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 == r2) goto L11
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L11:
                p020ai.r.b(r5)
                goto L31
            L15:
                p020ai.r.b(r5)
                P9.f r5 = P9.f.f15333a
                r5.getClass()
                Qj.k0 r5 = P9.f.f15341i
                com.apple.android.music.library3.LibraryComposeContentFragment$y$a r1 = new com.apple.android.music.library3.LibraryComposeContentFragment$y$a
                com.apple.android.music.library3.LibraryComposeContentFragment r3 = r4.f44464b
                r1.<init>(r3)
                r4.f44463a = r2
                Qj.i0 r5 = r5.f16132a
                java.lang.Object r4 = r5.collect(r1, r4)
                if (r4 != r0) goto L31
                return r0
            L31:
                ai.h r4 = new ai.h
                r4.<init>()
                throw r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.library3.LibraryComposeContentFragment$showLibraryLoadingError$2", f = "LibraryComposeContentFragment.kt", l = {2488}, m = "invokeSuspend")
    public static final class z extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f44467a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library3.LibraryComposeContentFragment f44468b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f44469c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f44470d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f44471e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f44472f;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a implements p308oi.a<kotlin.Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.library3.LibraryComposeContentFragment f44473a;

            public a(com.apple.android.music.library3.LibraryComposeContentFragment r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f44473a = r1
                    return
            }

            @Override // p308oi.a
            public final kotlin.Unit invoke() {
                    r1 = this;
                    int r0 = com.apple.android.music.library3.LibraryComposeContentFragment.f44381U
                    com.apple.android.music.library3.LibraryComposeContentFragment r1 = r1.f44473a
                    r1.getClass()
                    lb.b r0 = D1.v.e()
                    com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r0 = r0.a()
                    boolean r0 = r0.isLoggedIn()
                    if (r0 == 0) goto L26
                    Qb.a r0 = Qb.a.f15781a
                    r0.getClass()
                    boolean r0 = Qb.a.j()
                    if (r0 == 0) goto L26
                    r1.removeErrorPage()
                    r1.B0()
                L26:
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    return r1
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class b implements p308oi.a<kotlin.Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ java.lang.String f44474a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ java.lang.String f44475b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.library3.LibraryComposeContentFragment f44476c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ java.lang.String f44477d;

            public b(java.lang.String r1, java.lang.String r2, java.lang.String r3, com.apple.android.music.library3.LibraryComposeContentFragment r4, java.lang.String r5) {
                    r0 = this;
                    r0.<init>()
                    r0.f44474a = r1
                    r0.f44475b = r3
                    r0.f44476c = r4
                    r0.f44477d = r5
                    return
            }

            @Override // p308oi.a
            public final kotlin.Unit invoke() {
                    r8 = this;
                    int r0 = com.apple.android.music.library3.LibraryComposeContentFragment.f44381U
                    com.apple.android.music.library3.LibraryComposeContentFragment r0 = r8.f44476c
                    com.apple.android.music.library2.LibraryViewModel r1 = r0.getLibraryViewModel()
                    com.apple.android.music.library3.H r2 = new com.apple.android.music.library3.H
                    com.apple.android.music.library3.LibraryComposeContentFragment$z$a r7 = new com.apple.android.music.library3.LibraryComposeContentFragment$z$a
                    r7.<init>(r0)
                    java.lang.String r3 = r8.f44474a
                    java.lang.String r4 = r8.f44477d
                    r5 = 0
                    java.lang.String r6 = r8.f44475b
                    r2.<init>(r3, r4, r5, r6, r7)
                    r1.notifyLibraryLoadingErrorChanged(r2)
                    kotlin.Unit r8 = kotlin.Unit.f62964a
                    return r8
            }
        }

        public z(com.apple.android.music.library3.LibraryComposeContentFragment r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, kotlin.coroutines.Continuation<? super com.apple.android.music.library3.LibraryComposeContentFragment.z> r6) {
                r0 = this;
                r0.f44468b = r1
                r0.f44469c = r2
                r0.f44470d = r3
                r0.f44471e = r4
                r0.f44472f = r5
                r1 = 2
                r0.<init>(r1, r6)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r8, kotlin.coroutines.Continuation<?> r9) {
                r7 = this;
                com.apple.android.music.library3.LibraryComposeContentFragment$z r0 = new com.apple.android.music.library3.LibraryComposeContentFragment$z
                java.lang.String r4 = r7.f44471e
                java.lang.String r5 = r7.f44472f
                com.apple.android.music.library3.LibraryComposeContentFragment r1 = r7.f44468b
                java.lang.String r2 = r7.f44469c
                java.lang.String r3 = r7.f44470d
                r6 = r9
                r0.<init>(r1, r2, r3, r4, r5, r6)
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.library3.LibraryComposeContentFragment$z r0 = (com.apple.android.music.library3.LibraryComposeContentFragment.z) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
                r13 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r13.f44467a
                r2 = 1
                if (r1 == 0) goto L16
                if (r1 != r2) goto Le
                p020ai.r.b(r14)
                goto L82
            Le:
                java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
                r13.<init>(r14)
                throw r13
            L16:
                p020ai.r.b(r14)
                com.apple.android.music.library3.LibraryComposeContentFragment r14 = r13.f44468b
                androidx.lifecycle.C r14 = r14.getViewLifecycleOwner()
                androidx.lifecycle.u r3 = r14.getLifecycle()
                androidx.lifecycle.u$b r4 = androidx.lifecycle.AbstractC2922u.b.STARTED
                Xj.c r14 = Nj.Y.f13596a
                Oj.e r14 = Uj.q.f22955a
                Oj.e r6 = r14.z0()
                ei.e r14 = r13.getContext()
                boolean r5 = r6.o0(r14)
                java.lang.String r9 = r13.f44472f
                java.lang.String r8 = r13.f44469c
                java.lang.String r10 = r13.f44471e
                com.apple.android.music.library3.LibraryComposeContentFragment r11 = r13.f44468b
                if (r5 != 0) goto L70
                androidx.lifecycle.u$b r14 = r3.b()
                androidx.lifecycle.u$b r1 = androidx.lifecycle.AbstractC2922u.b.DESTROYED
                if (r14 == r1) goto L69
                androidx.lifecycle.u$b r14 = r3.b()
                int r14 = r14.compareTo(r4)
                if (r14 < 0) goto L70
                int r13 = com.apple.android.music.library3.LibraryComposeContentFragment.f44381U
                com.apple.android.music.library2.LibraryViewModel r13 = r11.getLibraryViewModel()
                com.apple.android.music.library3.H r7 = new com.apple.android.music.library3.H
                com.apple.android.music.library3.LibraryComposeContentFragment$z$a r12 = new com.apple.android.music.library3.LibraryComposeContentFragment$z$a
                r12.<init>(r11)
                r11 = r10
                r10 = 0
                r7.<init>(r8, r9, r10, r11, r12)
                r13.notifyLibraryLoadingErrorChanged(r7)
                kotlin.Unit r13 = kotlin.Unit.f62964a
                goto L82
            L69:
                androidx.lifecycle.y r13 = new androidx.lifecycle.y
                r14 = 0
                r13.<init>(r14)
                throw r13
            L70:
                com.apple.android.music.library3.LibraryComposeContentFragment$z$b r7 = new com.apple.android.music.library3.LibraryComposeContentFragment$z$b
                r12 = r9
                java.lang.String r9 = r13.f44470d
                r7.<init>(r8, r9, r10, r11, r12)
                r13.f44467a = r2
                r8 = r13
                java.lang.Object r13 = androidx.lifecycle.k0.a(r3, r4, r5, r6, r7, r8)
                if (r13 != r0) goto L82
                return r0
            L82:
                kotlin.Unit r13 = kotlin.Unit.f62964a
                return r13
        }
    }

    public LibraryComposeContentFragment() {
            r5 = this;
            r5.<init>()
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.common.ActivityViewModel> r1 = com.apple.android.music.common.ActivityViewModel.class
            vi.d r1 = r0.b(r1)
            com.apple.android.music.library3.LibraryComposeContentFragment$A r2 = new com.apple.android.music.library3.LibraryComposeContentFragment$A
            r2.<init>(r5)
            com.apple.android.music.library3.LibraryComposeContentFragment$B r3 = new com.apple.android.music.library3.LibraryComposeContentFragment$B
            r3.<init>(r5)
            com.apple.android.music.library3.LibraryComposeContentFragment$C r4 = new com.apple.android.music.library3.LibraryComposeContentFragment$C
            r4.<init>(r5)
            androidx.lifecycle.d0 r1 = androidx.fragment.app.a0.a(r5, r1, r2, r3, r4)
            r5.f44392f = r1
            java.lang.Class<com.apple.android.music.common.banner.ActionBannerViewModel> r1 = com.apple.android.music.common.banner.ActionBannerViewModel.class
            vi.d r1 = r0.b(r1)
            com.apple.android.music.library3.LibraryComposeContentFragment$D r2 = new com.apple.android.music.library3.LibraryComposeContentFragment$D
            r2.<init>(r5)
            com.apple.android.music.library3.LibraryComposeContentFragment$E r3 = new com.apple.android.music.library3.LibraryComposeContentFragment$E
            r3.<init>(r5)
            com.apple.android.music.library3.LibraryComposeContentFragment$F r4 = new com.apple.android.music.library3.LibraryComposeContentFragment$F
            r4.<init>(r5)
            androidx.lifecycle.d0 r1 = androidx.fragment.app.a0.a(r5, r1, r2, r3, r4)
            r5.f44393g = r1
            java.lang.Class<com.apple.android.music.mli.MLIViewModel> r1 = com.apple.android.music.mli.MLIViewModel.class
            vi.d r0 = r0.b(r1)
            com.apple.android.music.library3.LibraryComposeContentFragment$G r1 = new com.apple.android.music.library3.LibraryComposeContentFragment$G
            r1.<init>(r5)
            com.apple.android.music.library3.LibraryComposeContentFragment$H r2 = new com.apple.android.music.library3.LibraryComposeContentFragment$H
            r2.<init>(r5)
            com.apple.android.music.library3.LibraryComposeContentFragment$I r3 = new com.apple.android.music.library3.LibraryComposeContentFragment$I
            r3.<init>(r5)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r5, r0, r1, r2, r3)
            r5.f44394h = r0
            com.apple.android.music.common.B r0 = new com.apple.android.music.common.B
            r0.<init>()
            r5.f44382H = r0
            return
    }

    public static boolean t1(com.apple.android.music.library3.LibraryComposeContentFragment r1, android.view.MenuItem r2) {
            java.lang.String r0 = "menuItem"
            kotlin.jvm.internal.l.g(r2, r0)
            boolean r1 = super.onOptionsItemSelected(r2)
            return r1
    }

    public static boolean u1(com.apple.android.music.library3.LibraryComposeContentFragment r0) {
            boolean r0 = super.onBackPressed()
            return r0
    }

    public final void A1() {
            r8 = this;
            com.apple.android.music.library2.LibraryViewModel r0 = r8.getLibraryViewModel()
            androidx.lifecycle.H r0 = r0.getTitlesLiveResult()
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.library2.I r0 = (com.apple.android.music.library2.I) r0
            if (r0 == 0) goto L1e
            com.apple.android.music.library2.LibraryViewModel r1 = r8.getLibraryViewModel()
            r6 = 8
            r7 = 0
            r2 = 1
            r3 = 0
            r4 = 0
            r5 = 0
            com.apple.android.music.library2.LibraryViewModel.notifyModeChanged$default(r1, r2, r3, r4, r5, r6, r7)
        L1e:
            return
    }

    public java.lang.String B1() {
            r1 = this;
            r0 = 2132019297(0x7f140861, float:1.9676925E38)
            java.lang.String r1 = r1.getString(r0)
            java.lang.String r0 = "getString(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }

    public boolean C1(Q7.e r2) {
            r1 = this;
            if (r2 == 0) goto L5
            Q7.e$a r1 = r2.f15698a
            goto L6
        L5:
            r1 = 0
        L6:
            if (r1 != 0) goto La
            r1 = -1
            goto L12
        La:
            int[] r2 = com.apple.android.music.library3.LibraryComposeContentFragment.l.f44448c
            int r1 = r1.ordinal()
            r1 = r2[r1]
        L12:
            r2 = 1
            if (r1 == r2) goto L20
            r0 = 2
            if (r1 == r0) goto L20
            r0 = 3
            if (r1 == r0) goto L20
            r0 = 4
            if (r1 == r0) goto L20
            r1 = 0
            return r1
        L20:
            return r2
    }

    public final void D1() {
            r2 = this;
            androidx.fragment.app.t r2 = r2.getActivity()
            boolean r0 = r2 instanceof com.apple.android.music.common.activity.BaseActivity
            if (r0 == 0) goto Lb
            com.apple.android.music.common.activity.BaseActivity r2 = (com.apple.android.music.common.activity.BaseActivity) r2
            goto Lc
        Lb:
            r2 = 0
        Lc:
            if (r2 == 0) goto L28
            com.apple.android.music.commerce.fragments.b$c r0 = new com.apple.android.music.commerce.fragments.b$c
            r0.<init>()
            r1 = 2132018700(0x7f14060c, float:1.9675714E38)
            java.lang.String r1 = r2.getString(r1)
            r0.f40223a = r1
            r1 = 2132018699(0x7f14060b, float:1.9675712E38)
            java.lang.String r1 = r2.getString(r1)
            r0.f40224b = r1
            r2.l0(r0)
        L28:
            return
    }

    public final void E1() {
            r4 = this;
            boolean r0 = r4.isFragmentFinishing()
            if (r0 == 0) goto L7
            return
        L7:
            r4.i0()
            Nj.J0 r0 = r4.f44398y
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
            com.apple.android.music.library3.D r1 = new com.apple.android.music.library3.D
            r2 = 2
            r3 = 0
            r1.<init>(r2, r3)
            r2 = 3
            Nj.J0 r0 = Nj.C1699g.c(r0, r3, r3, r1, r2)
            S.M0 r1 = new S.M0
            r2 = 10
            r1.<init>(r4, r2)
            r0.G(r1)
            r4.f44398y = r0
            return
    }

    @Override // com.apple.android.music.library2.J
    public final void F() {
            r5 = this;
            Nj.r0 r0 = r5.f44388b
            if (r0 == 0) goto L9
            java.lang.String r1 = "Showing MediaLibrary content now. No longer need to observe initial library state for progress bars."
            J3.I.a(r0, r1)
        L9:
            r0 = 0
            r5.setToolbarCollapseViewVisible(r0)
            r5.removeErrorPage()
            Nj.J0 r1 = r5.f44397x
            if (r1 != 0) goto Lba
            r1 = 1
            r5.showLoader(r1)
            Nj.J0 r1 = r5.f44397x
            if (r1 == 0) goto L26
            java.util.concurrent.CancellationException r2 = new java.util.concurrent.CancellationException
            java.lang.String r3 = "Reloading Library content; cancel the previous wait task"
            r2.<init>(r3)
            r1.Q(r2)
        L26:
            androidx.lifecycle.C r1 = r5.getViewLifecycleOwner()
            java.lang.String r2 = "getViewLifecycleOwner(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            androidx.lifecycle.x r1 = E.a.g(r1)
            com.apple.android.music.library3.w r2 = new com.apple.android.music.library3.w
            r3 = 2
            r4 = 0
            r2.<init>(r3, r4)
            r3 = 3
            Nj.J0 r1 = Nj.C1699g.c(r1, r4, r4, r2, r3)
            Ck.W r2 = new Ck.W
            r3 = 2
            r2.<init>(r5, r3)
            r1.G(r2)
            r5.f44397x = r1
            boolean r1 = A.b.g()
            if (r1 == 0) goto Lba
            Qb.a r1 = Qb.a.f15781a
            r1.getClass()
            boolean r1 = Qb.a.h()
            if (r1 == 0) goto Lba
            r5.l(r0)
            com.apple.android.music.library3.h r0 = r5.f44395j
            if (r0 == 0) goto L8c
            com.apple.android.music.library2.LibraryViewModel r1 = r5.getLibraryViewModel()     // Catch: java.lang.IllegalArgumentException -> L72
            androidx.lifecycle.H r1 = r1.getLibraryStateLiveResult()     // Catch: java.lang.IllegalArgumentException -> L72
            androidx.lifecycle.C r2 = r5.getViewLifecycleOwner()     // Catch: java.lang.IllegalArgumentException -> L72
            r1.observe(r2, r0)     // Catch: java.lang.IllegalArgumentException -> L72
            goto L8c
        L72:
            com.apple.android.music.library2.LibraryViewModel r1 = r5.getLibraryViewModel()
            androidx.lifecycle.H r1 = r1.getLibraryStateLiveResult()
            r1.removeObserver(r0)
            com.apple.android.music.library2.LibraryViewModel r1 = r5.getLibraryViewModel()
            androidx.lifecycle.H r1 = r1.getLibraryStateLiveResult()
            androidx.lifecycle.C r2 = r5.getViewLifecycleOwner()
            r1.observe(r2, r0)
        L8c:
            androidx.lifecycle.K<kotlin.Unit> r0 = r5.f44396k
            if (r0 == 0) goto Lba
            com.apple.android.music.library2.LibraryViewModel r1 = r5.getLibraryViewModel()     // Catch: java.lang.IllegalArgumentException -> La0
            androidx.lifecycle.H r1 = r1.getShowLibraryBottomSheetEditMenuLiveResult()     // Catch: java.lang.IllegalArgumentException -> La0
            androidx.lifecycle.C r2 = r5.getViewLifecycleOwner()     // Catch: java.lang.IllegalArgumentException -> La0
            r1.observe(r2, r0)     // Catch: java.lang.IllegalArgumentException -> La0
            goto Lba
        La0:
            com.apple.android.music.library2.LibraryViewModel r1 = r5.getLibraryViewModel()
            androidx.lifecycle.H r1 = r1.getShowLibraryBottomSheetEditMenuLiveResult()
            r1.removeObserver(r0)
            com.apple.android.music.library2.LibraryViewModel r1 = r5.getLibraryViewModel()
            androidx.lifecycle.H r1 = r1.getShowLibraryBottomSheetEditMenuLiveResult()
            androidx.lifecycle.C r2 = r5.getViewLifecycleOwner()
            r1.observe(r2, r0)
        Lba:
            r5.invalidateOptionsMenu()
            return
    }

    @Override // com.apple.android.music.library2.J
    public final Nj.InterfaceC1721r0 H0() {
            r0 = this;
            Nj.r0 r0 = r0.f44389c
            return r0
    }

    @Override // com.apple.android.music.library2.J
    public final com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent I() {
            r0 = this;
            com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent r0 = r0.f44390d
            return r0
    }

    @Override // com.apple.android.music.library2.J
    public final void K0(int r3, java.lang.String r4, boolean r5) {
            r2 = this;
            com.apple.android.music.library2.LibraryViewModel r2 = r2.getLibraryViewModel()
            com.apple.android.music.library3.G r0 = new com.apple.android.music.library3.G
            r1 = 1
            r0.<init>(r3, r4, r1, r5)
            r2.notifyLibraryLoaderDataChanged(r0)
            return
    }

    @Override // com.apple.android.music.library2.J
    public final void P0(Nj.InterfaceC1721r0 r1) {
            r0 = this;
            r0.f44388b = r1
            return
    }

    @Override // Yb.f
    public final void PageContent(p506z0.InterfaceC6988n r4, int r5) {
            r3 = this;
            r0 = 978453513(0x3a520409, float:8.0114655E-4)
            r4.P(r0)
            com.apple.android.music.library2.LibraryViewModel r0 = r3.getLibraryViewModel()
            Qj.x0 r0 = r0.isSubscriberEnabled()
            z0.t0 r0 = p333q3.b.c(r0, r4)
            r1 = 1079458409(0x40573a69, float:3.36294)
            r4.P(r1)
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r1 = 0
            if (r0 != 0) goto L68
            mh.w r5 = Gj.f.m(r4)
            r0 = 1079463968(0x40575020, float:3.3642654)
            r4.P(r0)
            boolean r0 = r4.C(r3)
            java.lang.Object r2 = r4.A()
            if (r0 != 0) goto L3d
            z0.n$a$a r0 = p506z0.InterfaceC6988n.a.f86081a
            if (r2 != r0) goto L46
        L3d:
            b7.a r2 = new b7.a
            r0 = 2
            r2.<init>(r3, r0)
            r4.t(r2)
        L46:
            oi.a r2 = (p308oi.a) r2
            r4.J()
            com.apple.android.music.library3.i1.a(r5, r2, r4, r1)
            boolean r3 = Rb.I.a(r4)
            if (r3 == 0) goto L61
            z0.E1 r3 = Rb.n.f17007b
            z0.P0 r3 = r3.b(r5)
            H0.h r5 = com.apple.android.music.library3.C3674a.f44549a
            r0 = 56
            p506z0.F.a(r3, r5, r4, r0)
        L61:
            r4.J()
            r4.J()
            return
        L68:
            r4.J()
            com.apple.android.music.library2.LibraryViewModel r0 = r3.getLibraryViewModel()
            Qj.x0 r0 = r0.getLibraryLoadingErrorState()
            z0.t0 r0 = p333q3.b.c(r0, r4)
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.library3.H r0 = (com.apple.android.music.library3.H) r0
            r2 = 1079479585(0x40578d21, float:3.3679888)
            r4.P(r2)
            if (r0 != 0) goto Ld0
            r4.J()
            com.apple.android.music.library2.LibraryViewModel r0 = r3.getLibraryViewModel()
            Qj.x0 r0 = r0.getLibraryLoaderState()
            z0.t0 r0 = p333q3.b.c(r0, r4)
            java.lang.Object r1 = r0.getValue()
            com.apple.android.music.library3.G r1 = (com.apple.android.music.library3.G) r1
            r1 = 1079490166(0x4057b676, float:3.3705115)
            r4.P(r1)
            java.lang.Object r1 = r0.getValue()
            com.apple.android.music.library3.G r1 = (com.apple.android.music.library3.G) r1
            if (r1 == 0) goto Lc4
            boolean r1 = r1.f44336a
            r2 = 1
            if (r1 != r2) goto Lc4
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.library3.G r0 = (com.apple.android.music.library3.G) r0
            kotlin.jvm.internal.l.d(r0)
            int r5 = r5 << 3
            r5 = r5 & 112(0x70, float:1.57E-43)
            r3.y1(r0, r4, r5)
            r4.J()
            r4.J()
            return
        Lc4:
            r4.J()
            r5 = r5 & 14
            r3.w1(r4, r5)
            r4.J()
            return
        Ld0:
            com.apple.android.music.library3.C3716v0.g(r0, r4, r1)
            r4.J()
            r4.J()
            return
    }

    @Override // com.apple.android.music.library2.J
    public final void Q(Nj.InterfaceC1721r0 r1) {
            r0 = this;
            r0.f44387a = r1
            return
    }

    @Override // com.apple.android.music.library2.J
    public final void Q0() {
            r1 = this;
            r0 = 1
            r1.f44391e = r0
            return
    }

    @Override // com.apple.android.music.library2.J
    public final void R0(Nj.J0 r1) {
            r0 = this;
            r0.f44383L = r1
            return
    }

    @Override // com.apple.android.music.library2.J
    public final void S(com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent r1) {
            r0 = this;
            r0.f44390d = r1
            return
    }

    @Override // com.apple.android.music.library2.J
    public final boolean V() {
            r0 = this;
            com.apple.android.music.library2.LibraryViewModel r0 = r0.getLibraryViewModel()
            androidx.lifecycle.H r0 = r0.getHeadersLiveResult()
            boolean r0 = r0.hasActiveObservers()
            return r0
    }

    @Override // com.apple.android.music.library2.J
    public final void W(Nj.InterfaceC1721r0 r1) {
            r0 = this;
            r0.f44389c = r1
            return
    }

    @Override // com.apple.android.music.library2.J
    public java.lang.String b0() {
            r0 = this;
            java.lang.String r0 = "LibraryComposeContentFragment"
            return r0
    }

    @Override // com.apple.android.music.library2.J
    public final com.apple.android.music.common.views.Loader e0() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.library2.J
    public final void g0() {
            r3 = this;
            com.apple.android.music.library2.LibraryViewModel r3 = r3.getLibraryViewModel()
            com.apple.android.music.library3.G r0 = new com.apple.android.music.library3.G
            r1 = 14
            r2 = 0
            r0.<init>(r2, r1)
            r3.notifyLibraryLoaderDataChanged(r0)
            return
    }

    @Override // Yb.i
    public final Zb.g getLockupFactory() {
            r0 = this;
            com.apple.android.music.library3.LibraryComposeContentFragment$n r0 = new com.apple.android.music.library3.LibraryComposeContentFragment$n
            r0.<init>()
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
            androidx.lifecycle.d0 r0 = r2.f44393g
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.common.banner.ActionBannerViewModel r0 = (com.apple.android.music.common.banner.ActionBannerViewModel) r0
            androidx.lifecycle.H r0 = r0.getActionBannerLiveResult()
            java.lang.Object r0 = r0.getValue()
            if (r0 == 0) goto L3d
            androidx.lifecycle.d0 r2 = r2.f44394h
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
            r0 = 2131689483(0x7f0f000b, float:1.9007983E38)
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p160h8.b
    public final androidx.recyclerview.widget.RecyclerView getRecyclerView() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getRefUrl() {
            r0 = this;
            androidx.lifecycle.d0 r0 = r0.f44394h
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.mli.MLIViewModel r0 = (com.apple.android.music.mli.MLIViewModel) r0
            java.lang.String r0 = r0.getMetricsRefUrl()
            return r0
    }

    @Override // com.apple.android.music.library2.J
    public final void k(java.lang.String r11, java.lang.String r12, java.lang.String r13, boolean r14) {
            r10 = this;
            boolean r0 = A.b.g()
            if (r0 == 0) goto Lec
            Qb.a r0 = Qb.a.f15781a
            r0.getClass()
            boolean r0 = Qb.a.j()
            if (r0 != 0) goto L13
            goto Lec
        L13:
            com.apple.android.music.library2.LibraryViewModel r0 = r10.getLibraryViewModel()
            Qj.x0 r0 = r0.getLibraryPins()
            java.lang.Object r0 = r0.getValue()
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            com.apple.android.music.library2.LibraryViewModel r1 = r10.getLibraryViewModel()
            androidx.lifecycle.H r1 = r1.getRecentItemsLiveResult()
            java.lang.Object r1 = r1.getValue()
            java.util.List r1 = (java.util.List) r1
            r2 = 0
            if (r1 == 0) goto L41
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            r3 = 1
            r1 = r1 ^ r3
            if (r1 != r3) goto L41
            goto L42
        L41:
            r3 = r2
        L42:
            if (r0 == 0) goto L46
            if (r3 == 0) goto L62
        L46:
            com.apple.android.music.library2.LibraryViewModel r0 = r10.getLibraryViewModel()
            Qj.x0 r0 = r0.getLibraryRefreshingState()
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L62
            com.apple.android.music.library2.LibraryViewModel r10 = r10.getLibraryViewModel()
            r10.updatePullToRefreshState(r2)
            return
        L62:
            android.content.Context r0 = r10.getContext()
            if (r0 != 0) goto L6e
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
        L6e:
            if (r11 != 0) goto L74
            java.lang.String r11 = r10.u0()
        L74:
            r4 = r11
            java.lang.String r11 = "getString(...)"
            if (r12 != 0) goto L85
            r1 = 2132018329(0x7f140499, float:1.9674962E38)
            java.lang.String r1 = r0.getString(r1)
            kotlin.jvm.internal.l.f(r1, r11)
            r5 = r1
            goto L86
        L85:
            r5 = r12
        L86:
            r1 = 0
            if (r14 == 0) goto L97
            if (r13 != 0) goto L95
            r13 = 2132018681(0x7f1405f9, float:1.9675676E38)
            java.lang.String r13 = r0.getString(r13)
            kotlin.jvm.internal.l.f(r13, r11)
        L95:
            r7 = r13
            goto L98
        L97:
            r7 = r1
        L98:
            com.apple.android.music.library2.LibraryViewModel r11 = r10.getLibraryViewModel()
            com.apple.android.music.library3.G r13 = new com.apple.android.music.library3.G
            r14 = 14
            r13.<init>(r2, r14)
            r11.notifyLibraryLoaderDataChanged(r13)
            r10.setDisplayOfflineBanner(r2)
            androidx.lifecycle.C r11 = r10.getViewLifecycleOwner()
            androidx.lifecycle.u r11 = r11.getLifecycle()
            androidx.lifecycle.u$b r11 = r11.b()
            androidx.lifecycle.u$b r13 = androidx.lifecycle.AbstractC2922u.b.STARTED
            boolean r11 = r11.a(r13)
            if (r11 == 0) goto Ld1
            com.apple.android.music.library2.LibraryViewModel r11 = r10.getLibraryViewModel()
            com.apple.android.music.library3.H r3 = new com.apple.android.music.library3.H
            F7.j r8 = new F7.j
            r12 = 4
            r8.<init>(r10, r12)
            r6 = 0
            r3.<init>(r4, r5, r6, r7, r8)
            r11.notifyLibraryLoadingErrorChanged(r3)
            return
        Ld1:
            androidx.lifecycle.C r11 = r10.getViewLifecycleOwner()
            java.lang.String r13 = "getViewLifecycleOwner(...)"
            kotlin.jvm.internal.l.f(r11, r13)
            androidx.lifecycle.x r11 = E.a.g(r11)
            com.apple.android.music.library3.LibraryComposeContentFragment$z r3 = new com.apple.android.music.library3.LibraryComposeContentFragment$z
            r9 = 0
            r6 = r12
            r8 = r5
            r5 = r4
            r4 = r10
            r3.<init>(r4, r5, r6, r7, r8, r9)
            r10 = 3
            Nj.C1699g.c(r11, r1, r1, r3, r10)
        Lec:
            return
    }

    @Override // com.apple.android.music.library2.J
    public final Nj.InterfaceC1721r0 m() {
            r0 = this;
            Nj.r0 r0 = r0.f44388b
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
            com.apple.android.music.library3.LibraryComposeContentFragment$observeChangesForNavigationFragment$1 r2 = new com.apple.android.music.library3.LibraryComposeContentFragment$observeChangesForNavigationFragment$1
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
            Sa.o r0 = new Sa.o
            r1 = 6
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
            androidx.lifecycle.d0 r0 = r2.f44392f
            java.lang.Object r1 = r0.getValue()
            com.apple.android.music.common.ActivityViewModel r1 = (com.apple.android.music.common.ActivityViewModel) r1
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.common.ActivityViewModel r0 = (com.apple.android.music.common.ActivityViewModel) r0
            r3.init(r1, r0)
            com.apple.android.music.commerce.fragments.d r3 = new com.apple.android.music.commerce.fragments.d
            r0 = 1
            r3.<init>(r2, r0)
            r2.f44396k = r3
            return
    }

    @Override // Yb.f, com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final android.view.View onCreateView(android.view.LayoutInflater r3, android.view.ViewGroup r4, android.os.Bundle r5) {
            r2 = this;
            java.lang.String r0 = "inflater"
            kotlin.jvm.internal.l.g(r3, r0)
            android.view.View r3 = super.onCreateView(r3, r4, r5)
            java.lang.String r4 = "library"
            r2.setPlayActivityFeatureName(r4)
            androidx.fragment.app.G r4 = r2.getParentFragmentManager()
            java.lang.String r5 = "getParentFragmentManager(...)"
            kotlin.jvm.internal.l.f(r4, r5)
            r4 = 0
            com.apple.android.music.common.t0 r4 = r2.z1(r4)
            r2.f44384M = r4
            h9.a r4 = new h9.a
            android.content.Context r5 = r2.requireContext()
            java.lang.String r0 = "requireContext(...)"
            kotlin.jvm.internal.l.f(r5, r0)
            J9.a r0 = r2.getPlaylistSession()
            r1 = 0
            r4.<init>(r5, r1, r0, r1)
            r2.f44386T = r4
            com.apple.android.music.library2.LibraryViewModel r4 = r2.getLibraryViewModel()
            androidx.lifecycle.H r4 = r4.getTitlesLiveResult()
            java.lang.Object r4 = r4.getValue()
            if (r4 != 0) goto L59
            com.apple.android.music.library2.LibraryViewModel r4 = r2.getLibraryViewModel()
            com.apple.android.music.library2.LibraryViewModel r5 = r2.getLibraryViewModel()
            com.apple.android.music.library.model.LibraryState r5 = r5.getCurrentLibraryState()
            com.apple.android.music.library.model.LibraryStateInterpretor$State r5 = com.apple.android.music.library.model.LibraryStateInterpretor.generateState(r5)
            java.lang.String r0 = "generateState(...)"
            kotlin.jvm.internal.l.f(r5, r0)
            r4.notifyModeChanged(r5)
        L59:
            com.apple.android.music.library3.h r4 = new com.apple.android.music.library3.h
            r5 = 0
            r4.<init>(r2, r5)
            r2.f44395j = r4
            com.apple.android.music.collection.mediaapi.fragment.k r4 = new com.apple.android.music.collection.mediaapi.fragment.k
            r5 = 1
            r4.<init>(r2, r5)
            r2.f44396k = r4
            com.apple.android.music.library3.l r4 = new com.apple.android.music.library3.l
            r5 = 0
            r4.<init>(r2, r5)
            r2.l = r4
            androidx.lifecycle.MutableLiveData r5 = com.apple.android.music.utils.StoreListener.f51179i
            if (r5 == 0) goto L7c
            androidx.lifecycle.C r0 = r2.getViewLifecycleOwner()
            r5.observe(r0, r4)
        L7c:
            F7.r r4 = new F7.r
            r5 = 8
            r4.<init>(r2, r5)
            com.apple.android.music.common.B r5 = r2.f44382H
            r5.b(r4)
            com.apple.android.medialibrary.library.MediaLibrary r4 = com.apple.android.medialibrary.library.a.d0()
            if (r4 != 0) goto L98
            O4.A r4 = new O4.A
            r5 = 3
            r4.<init>(r2, r5)
            r2.b1(r4)
            return r3
        L98:
            boolean r4 = F9.o.t()
            if (r4 == 0) goto La2
            r2.F()
            goto La5
        La2:
            r2.Z0()
        La5:
            r2.u()
            return r3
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
            com.apple.android.music.library3.h r0 = r4.f44395j
            if (r0 == 0) goto L29
            com.apple.android.music.library2.LibraryViewModel r1 = r4.getLibraryViewModel()
            androidx.lifecycle.H r1 = r1.getLibraryStateLiveResult()
            r1.removeObserver(r0)
            r4.f44395j = r2
        L29:
            androidx.lifecycle.K<kotlin.Unit> r0 = r4.f44396k
            if (r0 == 0) goto L3a
            com.apple.android.music.library2.LibraryViewModel r1 = r4.getLibraryViewModel()
            androidx.lifecycle.H r1 = r1.getShowLibraryBottomSheetEditMenuLiveResult()
            r1.removeObserver(r0)
            r4.f44396k = r2
        L3a:
            com.apple.android.music.library3.l r0 = r4.l
            if (r0 == 0) goto L47
            androidx.lifecycle.MutableLiveData r1 = com.apple.android.music.utils.StoreListener.f51179i
            if (r1 == 0) goto L45
            r1.removeObserver(r0)
        L45:
            r4.l = r2
        L47:
            Nj.r0 r0 = r4.f44387a
            java.lang.String r1 = "fragment view destroyed"
            if (r0 == 0) goto L50
            J3.I.a(r0, r1)
        L50:
            r4.f44387a = r2
            Nj.r0 r0 = r4.f44388b
            if (r0 == 0) goto L59
            J3.I.a(r0, r1)
        L59:
            r4.f44388b = r2
            Nj.r0 r0 = r4.f44389c
            if (r0 == 0) goto L62
            J3.I.a(r0, r1)
        L62:
            r4.f44389c = r2
            Nj.J0 r0 = r4.f44383L
            if (r0 == 0) goto L70
            java.util.concurrent.CancellationException r3 = new java.util.concurrent.CancellationException
            r3.<init>(r1)
            r0.Q(r3)
        L70:
            r4.f44383L = r2
            Nj.J0 r0 = r4.f44385Q
            if (r0 == 0) goto L7e
            java.util.concurrent.CancellationException r3 = new java.util.concurrent.CancellationException
            r3.<init>(r1)
            r0.Q(r3)
        L7e:
            r4.f44385Q = r2
            r4.f44384M = r2
            r4.f44386T = r2
            com.apple.android.music.common.B r4 = r4.f44382H
            r4.a()
            return
    }

    @Override // com.apple.android.music.common.fragment.C3464a, p398t8.c
    public final void onDownloadStateChanged(p398t8.b r5, p398t8.d r6) {
            r4 = this;
            super.onDownloadStateChanged(r5, r6)
            if (r5 == 0) goto L34
            r0 = 0
            long r2 = r5.f76163c
            int r5 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r5 == 0) goto L34
            t8.d r5 = p398t8.d.COMPLETE
            if (r6 != r5) goto L34
            com.apple.android.music.library.model.LibraryState r5 = r4.getCurrentLibraryState()
            com.apple.android.music.library.model.LibraryState r6 = com.apple.android.music.library.model.LibraryState.NORMAL
            r0 = 0
            if (r5 != r6) goto L2e
            com.apple.android.music.library2.LibraryViewModel r5 = r4.getLibraryViewModel()
            java.util.List r5 = r5.getCurrentSectionHeaders()
            if (r5 == 0) goto L2e
            com.apple.android.music.library.model.LibrarySections r6 = com.apple.android.music.library.model.LibrarySections.DOWNLOADED
            boolean r5 = r5.contains(r6)
            if (r5 != 0) goto L2e
            r5 = 1
            goto L2f
        L2e:
            r5 = r0
        L2f:
            if (r5 == 0) goto L34
            r4.l(r0)
        L34:
            return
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

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onNetworkConnectionStateChangeEvent() {
            r5 = this;
            com.apple.android.music.library3.LibraryComposeContentFragment$p r0 = new com.apple.android.music.library3.LibraryComposeContentFragment$p
            r0.<init>(r5)
            ai.m r1 = p020ai.m.NONE
            com.apple.android.music.library3.LibraryComposeContentFragment$q r2 = new com.apple.android.music.library3.LibraryComposeContentFragment$q
            r2.<init>(r0)
            ai.k r0 = p020ai.l.a(r1, r2)
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.common.BaseViewModel> r2 = com.apple.android.music.common.BaseViewModel.class
            vi.d r1 = r1.b(r2)
            com.apple.android.music.library3.LibraryComposeContentFragment$r r2 = new com.apple.android.music.library3.LibraryComposeContentFragment$r
            r2.<init>(r0)
            com.apple.android.music.library3.LibraryComposeContentFragment$s r3 = new com.apple.android.music.library3.LibraryComposeContentFragment$s
            r3.<init>(r0)
            com.apple.android.music.library3.LibraryComposeContentFragment$t r4 = new com.apple.android.music.library3.LibraryComposeContentFragment$t
            r4.<init>(r5, r0)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r5, r1, r2, r3, r4)
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.common.BaseViewModel r0 = (com.apple.android.music.common.BaseViewModel) r0
            r0.updateNetworkConnectionStatus()
            com.apple.android.music.library2.LibraryViewModel r0 = r5.getLibraryViewModel()
            Qj.x0 r0 = r0.getLibraryLoadingErrorState()
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.library3.H r0 = (com.apple.android.music.library3.H) r0
            com.apple.android.music.library2.LibraryViewModel r0 = r5.getLibraryViewModel()
            Qj.x0 r0 = r0.getLibraryLoadingErrorState()
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.library3.H r0 = (com.apple.android.music.library3.H) r0
            if (r0 == 0) goto L5e
            r1 = 1
            boolean r0 = r0.f44343c
            if (r0 != r1) goto L5e
            r5.removeErrorPage()
            r5.reload()
            return
        L5e:
            r5.refreshViews()
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final boolean onOptionsItemSelected(android.view.MenuItem r3) {
            r2 = this;
            java.lang.String r0 = "item"
            kotlin.jvm.internal.l.g(r3, r0)
            Sa.L r0 = new Sa.L
            r1 = 5
            r0.<init>(r2, r1)
            boolean r2 = r2.n0(r3, r0)
            return r2
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onPrepareOptionsMenu(android.view.Menu r2) {
            r1 = this;
            java.lang.String r1 = "menu"
            kotlin.jvm.internal.l.g(r2, r1)
            r1 = 2131363899(0x7f0a083b, float:1.834762E38)
            android.view.MenuItem r1 = r2.findItem(r1)
            Qb.a r2 = Qb.a.f15781a
            r2.getClass()
            boolean r2 = Qb.a.h()
            if (r2 == 0) goto L27
            com.apple.android.medialibrary.library.MediaLibrary r2 = com.apple.android.medialibrary.library.a.d0()
            if (r2 == 0) goto L27
            com.apple.android.medialibrary.library.a r2 = (com.apple.android.medialibrary.library.a) r2
            boolean r2 = r2.isReady()
            r0 = 1
            if (r2 != r0) goto L27
            goto L28
        L27:
            r0 = 0
        L28:
            if (r1 == 0) goto L2d
            r1.setVisible(r0)
        L2d:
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

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public void onViewCreated(android.view.View r4, android.os.Bundle r5) {
            r3 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r4, r0)
            super.onViewCreated(r4, r5)
            com.apple.android.music.common.MainActivityViewModel r4 = r3.getMainViewModel()
            androidx.lifecycle.MutableLiveData r4 = r4.getLibraryTabName()
            com.apple.android.music.common.z r5 = com.apple.android.music.common.EnumC3570z.LIBRARY
            java.lang.String r5 = r5.p()
            com.apple.android.music.utils.ExtensionsKt.x(r4, r5)
            java.lang.Class r4 = r3.getClass()
            java.lang.Class<com.apple.android.music.library3.LibraryComposeContentFragment> r5 = com.apple.android.music.library3.LibraryComposeContentFragment.class
            if (r4 != r5) goto L79
            androidx.fragment.app.t r4 = r3.requireActivity()
            java.lang.String r5 = "requireActivity(...)"
            kotlin.jvm.internal.l.f(r4, r5)
            com.apple.android.music.library3.LibraryComposeContentFragment$u r5 = new com.apple.android.music.library3.LibraryComposeContentFragment$u
            r5.<init>(r4)
            kotlin.jvm.internal.H r5 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.common.ActivityViewModel> r0 = com.apple.android.music.common.ActivityViewModel.class
            vi.d r5 = r5.b(r0)
            com.apple.android.music.library3.LibraryComposeContentFragment$v r0 = new com.apple.android.music.library3.LibraryComposeContentFragment$v
            r0.<init>(r4)
            com.apple.android.music.library3.LibraryComposeContentFragment$w r0 = new com.apple.android.music.library3.LibraryComposeContentFragment$w
            r0.<init>(r4)
            androidx.lifecycle.f0 r0 = r4.getViewModelStore()
            androidx.lifecycle.e0$c r1 = r4.getDefaultViewModelProviderFactory()
            s3.a r4 = r4.getDefaultViewModelCreationExtras()
            java.lang.String r2 = "factory"
            kotlin.jvm.internal.l.g(r1, r2)
            u3.d r2 = new u3.d
            r2.<init>(r0, r1, r4)
            java.lang.String r4 = r5.h()
            if (r4 == 0) goto L71
            java.lang.String r0 = "androidx.lifecycle.ViewModelProvider.DefaultKey:"
            java.lang.String r4 = r0.concat(r4)
            androidx.lifecycle.b0 r4 = r2.a(r4, r5)
            com.apple.android.music.common.ActivityViewModel r4 = (com.apple.android.music.common.ActivityViewModel) r4
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            r0 = 70
            r4.notifyEvent(r0, r5)
            goto L79
        L71:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "Local and anonymous classes can not be ViewModels"
            r3.<init>(r4)
            throw r3
        L79:
            r3.reload()
            lb.b r4 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r4 = r4.a()
            boolean r4 = r4.isLoggedIn()
            if (r4 == 0) goto L9a
            Qb.a r4 = Qb.a.f15781a
            r4.getClass()
            boolean r4 = Qb.a.h()
            if (r4 == 0) goto L9a
            java.lang.String r4 = r3.pageUrl
            r3.onPageContentReady(r4)
        L9a:
            androidx.lifecycle.C r4 = r3.getViewLifecycleOwner()
            java.lang.String r5 = "getViewLifecycleOwner(...)"
            kotlin.jvm.internal.l.f(r4, r5)
            androidx.lifecycle.x r4 = E.a.g(r4)
            com.apple.android.music.library3.LibraryComposeContentFragment$x r0 = new com.apple.android.music.library3.LibraryComposeContentFragment$x
            r1 = 0
            r0.<init>(r3, r1)
            r2 = 3
            Nj.C1699g.c(r4, r1, r1, r0, r2)
            androidx.lifecycle.C r4 = r3.getViewLifecycleOwner()
            kotlin.jvm.internal.l.f(r4, r5)
            androidx.lifecycle.x r4 = E.a.g(r4)
            com.apple.android.music.library3.LibraryComposeContentFragment$y r5 = new com.apple.android.music.library3.LibraryComposeContentFragment$y
            r5.<init>(r3, r1)
            Nj.J0 r4 = Nj.C1699g.c(r4, r1, r1, r5, r2)
            r3.f44385Q = r4
            return
    }

    @Override // com.apple.android.music.library2.J
    public final Nj.InterfaceC1721r0 p0() {
            r0 = this;
            Nj.r0 r0 = r0.f44387a
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void refreshViews() {
            r3 = this;
            boolean r0 = r3.f44391e
            if (r0 == 0) goto L15
            r3.removeErrorPage()
            r0 = 0
            r3.f44391e = r0
            r0 = 1
            java.lang.String r1 = "LF_NetworkEvent"
            java.lang.String r2 = "recoverLibraryFromStateError: "
            p080dc.c.d(r1, r2, r0)
            r3.B0()
        L15:
            return
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void reload() {
            r4 = this;
            boolean r0 = A.b.g()
            if (r0 == 0) goto L13
            Qb.a r0 = Qb.a.f15781a
            r0.getClass()
            boolean r0 = Qb.a.h()
            if (r0 == 0) goto L13
            r0 = 1
            goto L14
        L13:
            r0 = 0
        L14:
            com.apple.android.music.library2.LibraryViewModel r1 = r4.getLibraryViewModel()
            r1.setSubscriberEnabled(r0)
            com.apple.android.medialibrary.library.MediaLibrary r1 = com.apple.android.medialibrary.library.a.d0()
            if (r1 != 0) goto L22
            goto L41
        L22:
            com.apple.android.medialibrary.library.a r1 = (com.apple.android.medialibrary.library.a) r1
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r2 = r1.f37779h
            java.lang.String r3 = "state(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            boolean r2 = r4.I0(r2)
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r1 = r1.f37779h
            java.util.Objects.toString(r1)
            if (r0 == 0) goto L41
            if (r2 != 0) goto L41
            boolean r0 = F9.o.t()
            if (r0 == 0) goto L41
            r4.F()
        L41:
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void reloadFromFavoriteUpdateEvent(com.apple.android.music.common.v0 r2) {
            r1 = this;
            java.lang.String r0 = "newFavoriteStateItem"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.E1()
            com.apple.android.music.library2.LibraryViewModel r2 = r1.getLibraryViewModel()
            r2.forceNextLibraryRecentsRequery()
            r2 = 0
            r1.l(r2)
            return
    }

    @Override // com.apple.android.music.common.fragment.C3464a, com.apple.android.music.library2.J
    public final void removeErrorPage() {
            r1 = this;
            com.apple.android.music.library2.LibraryViewModel r1 = r1.getLibraryViewModel()
            r0 = 0
            r1.notifyLibraryLoadingErrorChanged(r0)
            return
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final boolean shouldListenToDownloadState() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void showLoader(boolean r4) {
            r3 = this;
            if (r4 == 0) goto L1d
            com.apple.android.music.library2.LibraryViewModel r0 = r3.getLibraryViewModel()
            androidx.lifecycle.H r0 = r0.getRecentItemsLiveResult()
            java.lang.Object r0 = r0.getValue()
            java.util.List r0 = (java.util.List) r0
            if (r0 == 0) goto L2b
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            r1 = 1
            r0 = r0 ^ r1
            if (r0 != r1) goto L2b
            return
        L1d:
            Nj.J0 r0 = r3.f44397x
            if (r0 == 0) goto L2b
            java.util.concurrent.CancellationException r1 = new java.util.concurrent.CancellationException
            java.lang.String r2 = "Loader is explicitly dismissed; cancel the Library page content wait task."
            r1.<init>(r2)
            r0.Q(r1)
        L2b:
            super.showLoader(r4)
            com.apple.android.music.library2.LibraryViewModel r3 = r3.getLibraryViewModel()
            com.apple.android.music.library3.G r0 = new com.apple.android.music.library3.G
            r1 = 14
            r0.<init>(r4, r1)
            r3.notifyLibraryLoaderDataChanged(r0)
            return
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void showNetworkErrorPage() {
            r5 = this;
            r5.removeErrorPage()
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r0 = com.apple.android.music.playback.preferences.MediaPlaybackPreferences.getInstance()
            android.content.Context r1 = r5.getContext()
            boolean r0 = r0.getUseCellularData(r1)
            r1 = 16
            if (r0 != 0) goto L3f
            gc.d r0 = p144gc.d.d()
            android.content.Context r2 = r5.requireContext()
            r0.getClass()
            boolean r0 = p144gc.d.e(r2)
            if (r0 == 0) goto L3f
            com.apple.android.music.library2.LibraryViewModel r0 = r5.getLibraryViewModel()
            com.apple.android.music.library3.H r2 = new com.apple.android.music.library3.H
            r3 = 2132017897(0x7f1402e9, float:1.9674085E38)
            java.lang.String r3 = r5.getString(r3)
            r4 = 2132017896(0x7f1402e8, float:1.9674083E38)
            java.lang.String r5 = r5.getString(r4)
            r2.<init>(r3, r5, r1)
            r0.notifyLibraryLoadingErrorChanged(r2)
            return
        L3f:
            com.apple.android.music.library2.LibraryViewModel r0 = r5.getLibraryViewModel()
            com.apple.android.music.library3.H r2 = new com.apple.android.music.library3.H
            r3 = 2132018056(0x7f140388, float:1.9674408E38)
            java.lang.String r3 = r5.getString(r3)
            r4 = 2132018054(0x7f140386, float:1.9674404E38)
            java.lang.String r5 = r5.getString(r4)
            r2.<init>(r3, r5, r1)
            r0.notifyLibraryLoadingErrorChanged(r2)
            return
    }

    public final void v1(java.util.List<? extends com.apple.android.music.library.model.LibrarySections> r28, p506z0.InterfaceC6988n r29, int r30) {
            r27 = this;
            r0 = r27
            r1 = r28
            r2 = r30
            r3 = -1589554718(0xffffffffa14151e2, float:-6.5499315E-19)
            r4 = r29
            z0.q r11 = r4.i(r3)
            boolean r3 = r11.C(r1)
            r4 = 2
            if (r3 == 0) goto L18
            r3 = 4
            goto L19
        L18:
            r3 = r4
        L19:
            r3 = r3 | r2
            boolean r5 = r11.C(r0)
            if (r5 == 0) goto L23
            r5 = 32
            goto L25
        L23:
            r5 = 16
        L25:
            r3 = r3 | r5
            r3 = r3 & 19
            r5 = 18
            if (r3 != r5) goto L38
            boolean r3 = r11.j()
            if (r3 != 0) goto L33
            goto L38
        L33:
            r11.I()
            goto L418
        L38:
            com.apple.android.music.library2.LibraryViewModel r3 = r0.getLibraryViewModel()
            androidx.lifecycle.H r3 = r3.getLibraryStateLiveResult()
            z0.t0 r3 = com.apple.android.music.library3.librarypin.j.g(r3, r11)
            r5 = 13754108(0xd1defc, float:1.927361E-38)
            r11.P(r5)
            java.lang.Object r5 = r11.A()
            z0.n$a$a r14 = p506z0.InterfaceC6988n.a.f86081a
            if (r5 != r14) goto L5b
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            z0.C0 r5 = C4.f.h(r5)
            r11.t(r5)
        L5b:
            z0.t0 r5 = (p506z0.InterfaceC7000t0) r5
            r15 = 0
            r6 = 13756828(0xd1e99c, float:1.9277422E-38)
            java.lang.Object r6 = J3.C.d(r6, r11, r15)
            if (r6 != r14) goto L70
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            z0.C0 r6 = C4.f.h(r6)
            r11.t(r6)
        L70:
            z0.t0 r6 = (p506z0.InterfaceC7000t0) r6
            r11.Y(r15)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            r8 = 13759792(0xd1f530, float:1.9281575E-38)
            r11.P(r8)
            boolean r8 = r11.C(r0)
            java.lang.Object r9 = r11.A()
            r10 = 0
            if (r8 != 0) goto L8a
            if (r9 != r14) goto L92
        L8a:
            com.apple.android.music.library3.LibraryComposeContentFragment$a r9 = new com.apple.android.music.library3.LibraryComposeContentFragment$a
            r9.<init>(r0, r5, r10)
            r11.t(r9)
        L92:
            oi.p r9 = (p308oi.p) r9
            r11.Y(r15)
            p506z0.V.g(r7, r9, r11)
            java.lang.Object r5 = r5.getValue()
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            r5.getClass()
            r7 = 13770880(0xd22080, float:1.9297113E-38)
            r11.P(r7)
            boolean r7 = r11.C(r0)
            java.lang.Object r8 = r11.A()
            if (r7 != 0) goto Lb5
            if (r8 != r14) goto Lbd
        Lb5:
            com.apple.android.music.library3.LibraryComposeContentFragment$b r8 = new com.apple.android.music.library3.LibraryComposeContentFragment$b
            r8.<init>(r0, r6, r10)
            r11.t(r8)
        Lbd:
            oi.p r8 = (p308oi.p) r8
            r11.Y(r15)
            p506z0.V.g(r5, r8, r11)
            r5 = 13786844(0xd25edc, float:1.9319483E-38)
            r11.P(r5)
            java.lang.Object r5 = r11.A()
            if (r5 != r14) goto Lda
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            z0.C0 r5 = C4.f.h(r5)
            r11.t(r5)
        Lda:
            z0.t0 r5 = (p506z0.InterfaceC7000t0) r5
            r11.Y(r15)
            r7 = -351148074(0xffffffffeb11e7d6, float:-1.7638906E26)
            r11.P(r7)
            z0.J r7 = p110f.g.f57458a
            java.lang.Object r7 = r11.y(r7)
            android.app.Activity r7 = (android.app.Activity) r7
            boolean r8 = r7 instanceof p089e.i
            if (r8 == 0) goto L426
            androidx.lifecycle.g0 r7 = (androidx.lifecycle.g0) r7
            boolean r8 = r7 instanceof androidx.lifecycle.InterfaceC2919q
            if (r8 == 0) goto Lff
            r8 = r7
            androidx.lifecycle.q r8 = (androidx.lifecycle.InterfaceC2919q) r8
            s3.a r8 = r8.getDefaultViewModelCreationExtras()
            goto L101
        Lff:
            s3.a$a r8 = p374s3.a.C0822a.f75177b
        L101:
            kotlin.jvm.internal.H r9 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.common.NavTabsViewModel> r12 = com.apple.android.music.common.NavTabsViewModel.class
            vi.d r9 = r9.b(r12)
            androidx.lifecycle.b0 r7 = p393t3.b.a(r9, r7, r8, r11)
            r11.Y(r15)
            com.apple.android.music.common.NavTabsViewModel r7 = (com.apple.android.music.common.NavTabsViewModel) r7
            m1.A r7 = r7.getTopNavTabsCoordinates()
            java.lang.Object r3 = r3.getValue()
            com.apple.android.music.library.model.LibraryState r3 = (com.apple.android.music.library.model.LibraryState) r3
            if (r3 != 0) goto L120
            r3 = -1
            goto L128
        L120:
            int[] r8 = com.apple.android.music.library3.LibraryComposeContentFragment.l.f44446a
            int r3 = r3.ordinal()
            r3 = r8[r3]
        L128:
            O0.i$a r8 = O0.i.a.f14365a
            r9 = 1
            r12 = 54
            r13 = 2131166544(0x7f070550, float:1.7947336E38)
            if (r3 == r9) goto L1f7
            r5 = 2131231984(0x7f0804f0, float:1.8080064E38)
            r6 = 2132018648(0x7f1405d8, float:1.9675609E38)
            if (r3 == r4) goto L19b
            r4 = 3
            if (r3 == r4) goto L148
            r3 = 434274197(0x19e27f95, float:2.3419382E-23)
            r11.P(r3)
            r11.Y(r15)
            goto L418
        L148:
            r3 = 432330559(0x19c4d73f, float:2.0352862E-23)
            r11.P(r3)
            Ba.C r4 = Ba.C.f988a
            float r3 = E1.M.f(r11, r13)
            O0.i r3 = S.C2062f1.n(r8, r3)
            java.lang.String r7 = O1.q.s(r11, r6)
            b1.d r8 = p411u1.f.b(r5, r11, r12)
            long r5 = V0.C2558y.f23311i
            V0.y r9 = new V0.y
            r9.<init>(r5)
            r5 = 13959073(0xd4ffa1, float:1.9560828E-38)
            r11.P(r5)
            boolean r5 = r11.C(r0)
            boolean r6 = r11.C(r1)
            r5 = r5 | r6
            java.lang.Object r6 = r11.A()
            if (r5 != 0) goto L17e
            if (r6 != r14) goto L187
        L17e:
            b0.Q r6 = new b0.Q
            r5 = 1
            r6.<init>(r0, r5, r1)
            r11.t(r6)
        L187:
            r10 = r6
            oi.a r10 = (p308oi.a) r10
            r11.Y(r15)
            r13 = 2
            r6 = 0
            r12 = 1597440(0x186000, float:2.23849E-39)
            r5 = r3
            r4.f(r5, r6, r7, r8, r9, r10, r11, r12, r13)
            r11.Y(r15)
            goto L418
        L19b:
            r3 = 432999942(0x19cf0e06, float:2.1408962E-23)
            r11.P(r3)
            z0.E1 r3 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29972b
            java.lang.Object r3 = r11.y(r3)
            android.content.Context r3 = (android.content.Context) r3
            Ba.C r4 = Ba.C.f988a
            float r7 = E1.M.f(r11, r13)
            O0.i r7 = S.C2062f1.n(r8, r7)
            java.lang.String r6 = O1.q.s(r11, r6)
            b1.d r8 = p411u1.f.b(r5, r11, r12)
            long r9 = V0.C2558y.f23311i
            V0.y r5 = new V0.y
            r5.<init>(r9)
            r9 = 13982247(0xd55a27, float:1.9593301E-38)
            r11.P(r9)
            boolean r9 = r11.C(r0)
            boolean r10 = r11.C(r3)
            r9 = r9 | r10
            java.lang.Object r10 = r11.A()
            if (r9 != 0) goto L1d9
            if (r10 != r14) goto L1e2
        L1d9:
            Ck.z0 r10 = new Ck.z0
            r9 = 3
            r10.<init>(r0, r9, r3)
            r11.t(r10)
        L1e2:
            oi.a r10 = (p308oi.a) r10
            r11.Y(r15)
            r13 = 2
            r9 = r5
            r5 = r7
            r7 = r6
            r6 = 0
            r12 = 1597440(0x186000, float:2.23849E-39)
            r4.f(r5, r6, r7, r8, r9, r10, r11, r12, r13)
            r11.Y(r15)
            goto L418
        L1f7:
            r3 = 427797274(0x197fab1a, float:1.3217745E-23)
            r11.P(r3)
            Qb.a r3 = Qb.a.f15781a
            r3.getClass()
            boolean r3 = Qb.a.h()
            if (r3 == 0) goto L216
            java.lang.Object r3 = r6.getValue()
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 == 0) goto L216
            r3 = r9
            goto L217
        L216:
            r3 = r15
        L217:
            r4 = 13801186(0xd296e2, float:1.9339581E-38)
            r11.P(r4)
            r4 = 0
            r9 = 2132019076(0x7f140784, float:1.9676477E38)
            if (r3 == 0) goto L2b2
            java.lang.Object r16 = r5.getValue()
            java.lang.Boolean r16 = (java.lang.Boolean) r16
            boolean r16 = r16.booleanValue()
            if (r16 != 0) goto L2b2
            Ba.C r16 = Ba.C.f988a
            z0.E1 r10 = Rb.n.f17008c
            java.lang.Object r10 = r11.y(r10)
            bc.l r10 = (p036bc.l) r10
            float r10 = r10.f35835u
            r12 = 11
            S.T0 r10 = S.O0.b(r4, r4, r10, r4, r12)
            float r12 = E1.M.f(r11, r13)
            O0.i r8 = S.C2062f1.n(r8, r12)
            r12 = 13813675(0xd2c7ab, float:1.9357082E-38)
            r11.P(r12)
            boolean r12 = r11.C(r7)
            java.lang.Object r13 = r11.A()
            if (r12 != 0) goto L25b
            if (r13 != r14) goto L264
        L25b:
            W.t r13 = new W.t
            r12 = 1
            r13.<init>(r7, r12, r5)
            r11.t(r13)
        L264:
            oi.l r13 = (p308oi.l) r13
            r11.Y(r15)
            O0.i r7 = p252m1.C5460n0.a(r8, r13)
            r8 = r5
            r5 = r7
            java.lang.String r7 = O1.q.s(r11, r9)
            r12 = 2131232853(0x7f080855, float:1.8081827E38)
            r13 = 54
            b1.d r12 = p411u1.f.b(r12, r11, r13)
            r13 = 13848948(0xd35174, float:1.940651E-38)
            r11.P(r13)
            boolean r13 = r11.C(r0)
            java.lang.Object r4 = r11.A()
            if (r13 != 0) goto L28e
            if (r4 != r14) goto L297
        L28e:
            X8.t r4 = new X8.t
            r13 = 2
            r4.<init>(r0, r13)
            r11.t(r4)
        L297:
            oi.a r4 = (p308oi.a) r4
            r11.Y(r15)
            r13 = 16
            r18 = r9
            r9 = 0
            r19 = r8
            r8 = r12
            r12 = 1572864(0x180000, float:2.204052E-39)
            r17 = r6
            r6 = r10
            r10 = r4
            r4 = r16
            r16 = 0
            r4.f(r5, r6, r7, r8, r9, r10, r11, r12, r13)
            goto L2b8
        L2b2:
            r19 = r5
            r17 = r6
            r16 = r10
        L2b8:
            r4 = 13855149(0xd369ad, float:1.9415199E-38)
            java.lang.Object r4 = J3.C.d(r4, r11, r15)
            if (r4 != r14) goto L2ca
            Rb.j r4 = new Rb.j
            r5 = 6
            r4.<init>(r5)
            r11.t(r4)
        L2ca:
            oi.a r4 = (p308oi.a) r4
            r11.Y(r15)
            ai.t r4 = p020ai.l.b(r4)
            r5 = 13859992(0xd37c98, float:1.9421986E-38)
            r11.P(r5)
            if (r3 == 0) goto L329
            java.lang.Object r3 = r19.getValue()
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 == 0) goto L329
            java.lang.Object r3 = r4.getValue()
            java.util.List r3 = (java.util.List) r3
            r5 = 2132019076(0x7f140784, float:1.9676477E38)
            java.lang.String r21 = O1.q.s(r11, r5)
            r5 = 13871644(0xd3aa1c, float:1.9438313E-38)
            r11.P(r5)
            boolean r5 = r11.C(r0)
            java.lang.Object r6 = r11.A()
            if (r5 != 0) goto L306
            if (r6 != r14) goto L30f
        L306:
            N5.P r6 = new N5.P
            r5 = 5
            r6.<init>(r0, r5)
            r11.t(r6)
        L30f:
            r25 = r6
            oi.a r25 = (p308oi.a) r25
            r11.Y(r15)
            Ba.C$d r20 = new Ba.C$d
            r24 = 0
            r26 = 12
            r22 = 2131232853(0x7f080855, float:1.8081827E38)
            r23 = 0
            r20.<init>(r21, r22, r23, r24, r25, r26)
            r5 = r20
            r3.add(r5)
        L329:
            r11.Y(r15)
            r3 = 13879648(0xd3c960, float:1.944953E-38)
            r11.P(r3)
            java.lang.Object r3 = r17.getValue()
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 == 0) goto L3e5
            com.apple.android.music.library2.LibraryViewModel r3 = r0.getLibraryViewModel()
            Qj.x0 r3 = r3.getLibraryPins()
            z0.t0 r3 = p333q3.b.c(r3, r11)
            r5 = 13883482(0xd3d85a, float:1.9454902E-38)
            r11.P(r5)
            java.lang.Object r3 = r3.getValue()
            java.util.List r3 = (java.util.List) r3
            java.util.Collection r3 = (java.util.Collection) r3
            boolean r3 = r3.isEmpty()
            if (r3 != 0) goto L3a0
            java.lang.Object r3 = r4.getValue()
            java.util.List r3 = (java.util.List) r3
            r5 = 2132018647(0x7f1405d7, float:1.9675607E38)
            java.lang.String r21 = O1.q.s(r11, r5)
            r5 = 13895432(0xd40708, float:1.9471648E-38)
            r11.P(r5)
            boolean r5 = r11.C(r0)
            java.lang.Object r6 = r11.A()
            if (r5 != 0) goto L37d
            if (r6 != r14) goto L386
        L37d:
            N5.Q r6 = new N5.Q
            r5 = 3
            r6.<init>(r0, r5)
            r11.t(r6)
        L386:
            r25 = r6
            oi.a r25 = (p308oi.a) r25
            r11.Y(r15)
            Ba.C$d r20 = new Ba.C$d
            r24 = 0
            r26 = 12
            r22 = 2131231544(0x7f080338, float:1.8079172E38)
            r23 = 0
            r20.<init>(r21, r22, r23, r24, r25, r26)
            r5 = r20
            r3.add(r5)
        L3a0:
            r11.Y(r15)
            java.lang.Object r3 = r4.getValue()
            java.util.List r3 = (java.util.List) r3
            r5 = 2132018646(0x7f1405d6, float:1.9675605E38)
            java.lang.String r21 = O1.q.s(r11, r5)
            r5 = 13926237(0xd47f5d, float:1.9514815E-38)
            r11.P(r5)
            boolean r5 = r11.C(r0)
            java.lang.Object r6 = r11.A()
            if (r5 != 0) goto L3c2
            if (r6 != r14) goto L3cb
        L3c2:
            N5.S r6 = new N5.S
            r5 = 3
            r6.<init>(r0, r5)
            r11.t(r6)
        L3cb:
            r25 = r6
            oi.a r25 = (p308oi.a) r25
            r11.Y(r15)
            Ba.C$d r20 = new Ba.C$d
            r24 = 0
            r26 = 12
            r22 = 2131231540(0x7f080334, float:1.8079164E38)
            r23 = 0
            r20.<init>(r21, r22, r23, r24, r25, r26)
            r5 = r20
            r3.add(r5)
        L3e5:
            r11.Y(r15)
            r3 = r4
            Ba.C r4 = Ba.C.f988a
            z0.E1 r5 = Rb.n.f17008c
            java.lang.Object r5 = r11.y(r5)
            bc.l r5 = (p036bc.l) r5
            float r5 = r5.f35835u
            r6 = 14
            r7 = 0
            S.T0 r6 = S.O0.b(r5, r7, r7, r7, r6)
            boolean r5 = r3.isInitialized()
            if (r5 == 0) goto L40b
            java.lang.Object r3 = r3.getValue()
            r10 = r3
            java.util.List r10 = (java.util.List) r10
            r7 = r10
            goto L40d
        L40b:
            r7 = r16
        L40d:
            r10 = 1
            r5 = 0
            r9 = 3072(0xc00, float:4.305E-42)
            r8 = r11
            r4.o(r5, r6, r7, r8, r9, r10)
            r11.Y(r15)
        L418:
            z0.S0 r3 = r11.a0()
            if (r3 == 0) goto L425
            S.r r4 = new S.r
            r4.<init>(r0, r1, r2)
            r3.f85921d = r4
        L425:
            return
        L426:
            r16 = r10
            android.content.ActivityNotFoundException r0 = new android.content.ActivityNotFoundException
            if (r7 == 0) goto L431
            java.lang.String r10 = C3.C0984b.f(r7)
            goto L433
        L431:
            r10 = r16
        L433:
            java.lang.String r1 = "Activity ("
            java.lang.String r2 = ") is not a ViewModelStoreOwner"
            java.lang.String r1 = F9.j.c(r1, r10, r2)
            r0.<init>(r1)
            throw r0
    }

    public final void w1(p506z0.InterfaceC6988n r40, int r41) {
            r39 = this;
            r3 = r39
            r1 = 0
            r2 = 3
            r4 = 1697171481(0x6528c819, float:4.9815545E22)
            r5 = r40
            z0.q r4 = r5.i(r4)
            r5 = 6
            r6 = r41 & 6
            r7 = 2
            if (r6 != 0) goto L1f
            boolean r6 = r4.C(r3)
            if (r6 == 0) goto L1b
            r6 = 4
            goto L1c
        L1b:
            r6 = r7
        L1c:
            r6 = r41 | r6
            goto L21
        L1f:
            r6 = r41
        L21:
            r6 = r6 & r2
            if (r6 != r7) goto L31
            boolean r6 = r4.j()
            if (r6 != 0) goto L2b
            goto L31
        L2b:
            r4.I()
            r15 = r4
            goto L593
        L31:
            android.os.Bundle r6 = r3.getArguments()
            r8 = -93143415(0xfffffffffa72be89, float:-3.1510009E35)
            r4.P(r8)
            boolean r8 = r4.C(r3)
            java.lang.Object r9 = r4.A()
            z0.n$a$a r10 = p506z0.InterfaceC6988n.a.f86081a
            if (r8 != 0) goto L49
            if (r9 != r10) goto L51
        L49:
            com.apple.android.music.library3.e r9 = new com.apple.android.music.library3.e
            r9.<init>(r3, r1)
            r4.t(r9)
        L51:
            oi.l r9 = (p308oi.l) r9
            r4.Y(r1)
            p506z0.V.c(r6, r9, r4)
            com.apple.android.music.library2.LibraryViewModel r6 = r3.getLibraryViewModel()
            Qj.x0 r6 = r6.getLibraryPins()
            z0.t0 r6 = p333q3.b.c(r6, r4)
            com.apple.android.music.library2.LibraryViewModel r8 = r3.getLibraryViewModel()
            androidx.lifecycle.H r8 = r8.getRecentItemsLiveResult()
            z0.t0 r8 = com.apple.android.music.library3.librarypin.j.g(r8, r4)
            com.apple.android.music.library2.LibraryViewModel r9 = r3.getLibraryViewModel()
            androidx.lifecycle.H r9 = r9.getHeadersLiveResult()
            z0.t0 r12 = com.apple.android.music.library3.librarypin.j.g(r9, r4)
            com.apple.android.music.library2.LibraryViewModel r9 = r3.getLibraryViewModel()
            androidx.lifecycle.H r9 = r9.getBannerProgressLiveResult()
            z0.t0 r13 = com.apple.android.music.library3.librarypin.j.g(r9, r4)
            androidx.lifecycle.d0 r9 = r3.f44393g
            java.lang.Object r9 = r9.getValue()
            com.apple.android.music.common.banner.ActionBannerViewModel r9 = (com.apple.android.music.common.banner.ActionBannerViewModel) r9
            androidx.lifecycle.H r9 = r9.getActionBannerLiveResult()
            z0.t0 r15 = com.apple.android.music.library3.librarypin.j.g(r9, r4)
            com.apple.android.music.library2.LibraryViewModel r9 = r3.getLibraryViewModel()
            androidx.lifecycle.H r9 = r9.getTitlesLiveResult()
            z0.t0 r14 = com.apple.android.music.library3.librarypin.j.g(r9, r4)
            com.apple.android.music.library2.LibraryViewModel r9 = r3.getLibraryViewModel()
            androidx.lifecycle.H r9 = r9.getLibraryStateLiveResult()
            z0.t0 r9 = com.apple.android.music.library3.librarypin.j.g(r9, r4)
            r11 = -93063723(0xfffffffffa73f5d5, float:-3.1667855E35)
            r4.P(r11)
            java.lang.Object r11 = r4.A()
            if (r11 != r10) goto Lc9
            Sa.t r11 = new Sa.t
            r11.<init>(r9, r2)
            z0.M r11 = C4.f.f(r11)
            r4.t(r11)
        Lc9:
            r18 = r11
            z0.D1 r18 = (p506z0.D1) r18
            r2 = -93041428(0xfffffffffa744cec, float:-3.1712015E35)
            java.lang.Object r2 = J3.C.d(r2, r4, r1)
            if (r2 != r10) goto Led
            ja.Y r2 = p202ja.Y.f60604a
            r2.getClass()
            ja.E0 r2 = p202ja.Y.j()
            java.lang.Boolean r11 = java.lang.Boolean.FALSE
            r40 = r5
            O2.e$a<java.lang.Boolean> r5 = p202ja.Y.f60610g
            Qj.g r2 = r2.c(r5, r11)
            r4.t(r2)
            goto Lef
        Led:
            r40 = r5
        Lef:
            Qj.g r2 = (Qj.InterfaceC1832g) r2
            r4.Y(r1)
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            r11 = 48
            z0.t0 r2 = p333q3.b.b(r2, r5, r4, r11)
            java.lang.Object r5 = r8.getValue()
            java.util.List r5 = (java.util.List) r5
            if (r5 == 0) goto L107
            r5.size()
        L107:
            java.lang.Object r5 = r6.getValue()
            java.util.List r5 = (java.util.List) r5
            r5.size()
            java.lang.Object r5 = r12.getValue()
            java.util.List r5 = (java.util.List) r5
            if (r5 == 0) goto L11b
            r5.size()
        L11b:
            com.apple.android.music.library2.LibraryViewModel r5 = r3.getLibraryViewModel()
            Qj.x0 r5 = r5.getLibraryRefreshingState()
            z0.t0 r5 = p333q3.b.c(r5, r4)
            java.lang.Object r11 = r5.getValue()
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            r11.getClass()
            r11 = -93000152(0xfffffffffa74ee28, float:-3.179377E35)
            r4.P(r11)
            java.lang.Object r11 = r4.A()
            if (r11 != r10) goto L144
            z0.A0 r11 = new z0.A0
            r11.<init>(r1)
            r4.t(r11)
        L144:
            z0.r0 r11 = (p506z0.InterfaceC6996r0) r11
            r4.Y(r1)
            V.Z r0 = V.c0.a(r4)
            r7 = -92992008(0xfffffffffa750df8, float:-3.1809901E35)
            r4.P(r7)
            boolean r7 = r4.O(r12)
            boolean r19 = r4.C(r3)
            r7 = r7 | r19
            java.lang.Object r1 = r4.A()
            r20 = r2
            r2 = 0
            if (r7 != 0) goto L168
            if (r1 != r10) goto L170
        L168:
            com.apple.android.music.library3.LibraryComposeContentFragment$i r1 = new com.apple.android.music.library3.LibraryComposeContentFragment$i
            r1.<init>(r12, r11, r3, r2)
            r4.t(r1)
        L170:
            oi.r r1 = (p308oi.r) r1
            r7 = 0
            r4.Y(r7)
            Ck.c0 r7 = Ck.Y.b(r0, r1, r4)
            r1 = -92973532(0xfffffffffa755624, float:-3.1846497E35)
            r4.P(r1)
            boolean r1 = r4.O(r6)
            boolean r21 = r4.C(r3)
            r1 = r1 | r21
            java.lang.Object r2 = r4.A()
            if (r1 != 0) goto L192
            if (r2 != r10) goto L19b
        L192:
            com.apple.android.music.library3.LibraryComposeContentFragment$j r2 = new com.apple.android.music.library3.LibraryComposeContentFragment$j
            r1 = 0
            r2.<init>(r6, r11, r3, r1)
            r4.t(r2)
        L19b:
            oi.r r2 = (p308oi.r) r2
            r1 = 0
            r4.Y(r1)
            Ck.c0 r1 = Ck.Y.b(r0, r2, r4)
            r2 = -92955793(0xfffffffffa759b6f, float:-3.1881632E35)
            r4.P(r2)
            boolean r2 = r4.O(r6)
            boolean r22 = r4.C(r3)
            r2 = r2 | r22
            r22 = r2
            java.lang.Object r2 = r4.A()
            if (r22 != 0) goto L1c3
            if (r2 != r10) goto L1c0
            goto L1c3
        L1c0:
            r22 = r11
            goto L1ce
        L1c3:
            L1.i r2 = new L1.i
            r22 = r11
            r11 = 2
            r2.<init>(r3, r11, r6)
            r4.t(r2)
        L1ce:
            oi.a r2 = (p308oi.a) r2
            r11 = -92937264(0xfffffffffa75e3d0, float:-3.1918333E35)
            r23 = r8
            r8 = 0
            java.lang.Object r11 = J3.C.d(r11, r4, r8)
            if (r11 != r10) goto L1ec
            java.lang.Object r8 = r5.getValue()
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            r8.getClass()
            z0.C0 r11 = C4.f.h(r8)
            r4.t(r11)
        L1ec:
            r8 = r11
            z0.t0 r8 = (p506z0.InterfaceC7000t0) r8
            r11 = 0
            r4.Y(r11)
            java.lang.Object r11 = r5.getValue()
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            r11.getClass()
            r24 = r7
            r7 = -92934402(0xfffffffffa75eefe, float:-3.1924002E35)
            r4.P(r7)
            boolean r7 = r4.O(r5)
            r25 = r7
            java.lang.Object r7 = r4.A()
            if (r25 != 0) goto L216
            if (r7 != r10) goto L213
            goto L216
        L213:
            r25 = r2
            goto L221
        L216:
            K.H r7 = new K.H
            r25 = r2
            r2 = 5
            r7.<init>(r5, r2, r8)
            r4.t(r7)
        L221:
            oi.l r7 = (p308oi.l) r7
            r2 = 0
            r4.Y(r2)
            p506z0.V.c(r11, r7, r4)
            java.lang.Object r2 = r8.getValue()
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            r7 = -92929138(0xfffffffffa76038e, float:-3.1934428E35)
            r4.P(r7)
            boolean r7 = r4.C(r3)
            java.lang.Object r11 = r4.A()
            if (r7 != 0) goto L246
            if (r11 != r10) goto L24f
        L246:
            Ck.e0 r11 = new Ck.e0
            r7 = 5
            r11.<init>(r3, r7)
            r4.t(r11)
        L24f:
            oi.a r11 = (p308oi.a) r11
            r7 = 0
            r4.Y(r7)
            u0.m r2 = Ei.k0.i(r2, r11, r4)
            z0.E1 r7 = Rb.n.f17017m
            java.lang.Object r7 = r4.y(r7)
            Qj.g r7 = (Qj.InterfaceC1832g) r7
            kotlin.Unit r11 = kotlin.Unit.f62964a
            r16 = r5
            r5 = -92920910(0xfffffffffa7623b2, float:-3.1950725E35)
            r4.P(r5)
            boolean r5 = r4.C(r7)
            boolean r26 = r4.O(r0)
            r5 = r5 | r26
            r26 = r5
            java.lang.Object r5 = r4.A()
            if (r26 != 0) goto L284
            if (r5 != r10) goto L280
            goto L284
        L280:
            r26 = r8
            r8 = 0
            goto L28f
        L284:
            com.apple.android.music.library3.LibraryComposeContentFragment$c r5 = new com.apple.android.music.library3.LibraryComposeContentFragment$c
            r26 = r8
            r8 = 0
            r5.<init>(r7, r0, r8)
            r4.t(r5)
        L28f:
            oi.p r5 = (p308oi.p) r5
            r7 = 0
            r4.Y(r7)
            p506z0.V.g(r11, r5, r4)
            java.lang.Object r5 = r6.getValue()
            java.util.List r5 = (java.util.List) r5
            r5.isEmpty()
            java.lang.Object r5 = r9.getValue()
            com.apple.android.music.library.model.LibraryState r5 = (com.apple.android.music.library.model.LibraryState) r5
            java.util.Objects.toString(r5)
            java.lang.Object r5 = r20.getValue()
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            r5.getClass()
            lb.b r5 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r5 = r5.a()
            boolean r5 = r5.isLoggedIn()
            if (r5 == 0) goto L2ca
            Qb.a r5 = Qb.a.f15781a
            r5.getClass()
            boolean r5 = Qb.a.j()
        L2ca:
            java.lang.Object r5 = r23.getValue()
            java.util.List r5 = (java.util.List) r5
            if (r5 == 0) goto L2d7
            java.util.Collection r5 = (java.util.Collection) r5
            r5.isEmpty()
        L2d7:
            com.apple.android.medialibrary.library.MediaLibrary r5 = com.apple.android.medialibrary.library.a.d0()
            if (r5 == 0) goto L2e2
            com.apple.android.medialibrary.library.a r5 = (com.apple.android.medialibrary.library.a) r5
            r5.isReady()
        L2e2:
            java.lang.Object r5 = r6.getValue()
            java.util.List r5 = (java.util.List) r5
            boolean r5 = r5.isEmpty()
            r7 = 1
            if (r5 == 0) goto L337
            java.lang.Object r5 = r9.getValue()
            com.apple.android.music.library.model.LibraryState r5 = (com.apple.android.music.library.model.LibraryState) r5
            com.apple.android.music.library.model.LibraryState r11 = com.apple.android.music.library.model.LibraryState.NORMAL
            if (r5 != r11) goto L337
            java.lang.Object r5 = r20.getValue()
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 != 0) goto L337
            boolean r5 = A.b.g()
            if (r5 == 0) goto L337
            Qb.a r5 = Qb.a.f15781a
            r5.getClass()
            boolean r5 = Qb.a.j()
            if (r5 == 0) goto L337
            java.lang.Object r5 = r23.getValue()
            java.util.List r5 = (java.util.List) r5
            if (r5 == 0) goto L337
            java.util.Collection r5 = (java.util.Collection) r5
            boolean r5 = r5.isEmpty()
            r5 = r5 ^ r7
            if (r5 != r7) goto L337
            com.apple.android.medialibrary.library.MediaLibrary r5 = com.apple.android.medialibrary.library.a.d0()
            if (r5 == 0) goto L337
            com.apple.android.medialibrary.library.a r5 = (com.apple.android.medialibrary.library.a) r5
            boolean r5 = r5.isReady()
            if (r5 != r7) goto L337
            r5 = r7
            goto L338
        L337:
            r5 = 0
        L338:
            java.lang.Object r11 = r13.getValue()
            com.apple.android.music.library2.a r11 = (com.apple.android.music.library2.C3643a) r11
            com.apple.android.medialibrary.library.MediaLibrary r20 = com.apple.android.medialibrary.library.a.d0()
            if (r20 == 0) goto L34a
            r8 = r20
            com.apple.android.medialibrary.library.a r8 = (com.apple.android.medialibrary.library.a) r8
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r8 = r8.f37779h
        L34a:
            java.util.Objects.toString(r11)
            java.util.Objects.toString(r8)
            mh.w r11 = Gj.f.m(r4)
            java.lang.Object r8 = r16.getValue()
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 != 0) goto L36c
            java.lang.Object r8 = r9.getValue()
            com.apple.android.music.library.model.LibraryState r8 = (com.apple.android.music.library.model.LibraryState) r8
            com.apple.android.music.library.model.LibraryState r7 = com.apple.android.music.library.model.LibraryState.NORMAL
            if (r8 != r7) goto L36c
            r7 = 1
            goto L36d
        L36c:
            r7 = 0
        L36d:
            boolean r8 = Rb.I.a(r4)
            r20 = r0
            r0 = -1529486548(0xffffffffa4d5e32c, float:-9.275887E-17)
            r4.P(r0)
            z0.E1 r0 = Rb.n.f17008c
            java.lang.Object r21 = r4.y(r0)
            r27 = r10
            r10 = r21
            bc.l r10 = (p036bc.l) r10
            oi.q<W8.c, z0.n, java.lang.Integer, W8.b> r10 = r10.f35816a
            r21 = r1
            W8.c r1 = W8.c.f24807b
            r28 = r6
            java.lang.Integer r6 = java.lang.Integer.valueOf(r40)
            java.lang.Object r1 = r10.invoke(r1, r4, r6)
            W8.b r1 = (W8.b) r1
            float r1 = r1.f24803c
            int r1 = (int) r1
            r6 = 0
            r4.Y(r6)
            r6 = -494547876(0xffffffffe285cc5c, float:-1.2340713E21)
            r4.P(r6)
            java.lang.Object r6 = r4.y(r0)
            bc.l r6 = (p036bc.l) r6
            oi.q<W8.c, z0.n, java.lang.Integer, W8.b> r6 = r6.f35816a
            W8.c r10 = W8.c.lsm6
            r29 = r1
            java.lang.Integer r1 = java.lang.Integer.valueOf(r40)
            java.lang.Object r1 = r6.invoke(r10, r4, r1)
            W8.b r1 = (W8.b) r1
            float r1 = r1.f24803c
            int r1 = (int) r1
            r6 = 0
            r4.Y(r6)
            boolean r6 = r3.isDownloadedMusicMode()
            if (r6 == 0) goto L3cd
            boolean r6 = r3 instanceof com.apple.android.music.library3.LibraryDownloadsComposeContentFragment
            if (r6 == 0) goto L3cd
            r6 = 1
            goto L3ce
        L3cd:
            r6 = 0
        L3ce:
            O0.i$a r10 = O0.i.a.f14365a
            O0.i r7 = com.google.android.gms.internal.measurement.C4625j2.g(r2, r7)
            r30 = r2
            O0.e r2 = O0.c.a.f14339a
            r31 = r1
            r1 = 0
            m1.a0 r2 = S.C2076l.d(r2, r1)
            r32 = r2
            long r1 = r4.f86140T
            int r1 = java.lang.Long.hashCode(r1)
            z0.J0 r2 = r4.T()
            O0.i r7 = O0.h.c(r7, r4)
            o1.g$a r33 = p291o1.InterfaceC5563g.f66765I
            r33.getClass()
            r33 = r1
            o1.E$a r1 = p291o1.InterfaceC5563g.a.f66767b
            r4.G()
            r34 = r5
            boolean r5 = r4.f86139S
            if (r5 == 0) goto L405
            r4.H(r1)
            goto L408
        L405:
            r4.r()
        L408:
            o1.g$a$c r1 = p291o1.InterfaceC5563g.a.f66771f
            r5 = r32
            p506z0.H1.c(r5, r1, r4)
            o1.g$a$e r1 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r2, r1, r4)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r33)
            o1.g$a$b r2 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r4, r1, r2)
            o1.g$a$a r1 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r4, r1)
            o1.g$a$d r1 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r7, r1, r4)
            S.q r1 = S.C2086q.f18836a
            Sb.v r2 = Sb.C2298v.f20504a
            r2.getClass()
            r2 = 0
            r5 = 384(0x180, float:5.38E-43)
            r7 = 2
            S.T0 r32 = Sb.C2298v.e(r8, r2, r4, r5, r7)
            V.b$a r5 = new V.b$a
            r7 = 12
            r5.<init>(r7)
            S.e$k r7 = S.C2057e.f18731a
            java.lang.Object r7 = r4.y(r0)
            bc.l r7 = (p036bc.l) r7
            float r7 = r7.f35818c
            S.e$j r33 = S.C2057e.g(r7)
            java.lang.Object r0 = r4.y(r0)
            bc.l r0 = (p036bc.l) r0
            float r0 = r0.f35817b
            r7 = 2
            O0.i r0 = S.O0.h(r10, r0, r2, r7)
            r7 = r40
            O0.i r35 = Gj.f.k(r0, r11, r2, r7)
            r0 = 911493628(0x365449fc, float:3.1633526E-6)
            r4.P(r0)
            boolean r0 = r4.O(r9)
            boolean r2 = r4.c(r8)
            r0 = r0 | r2
            boolean r2 = r4.C(r3)
            r0 = r0 | r2
            boolean r2 = r4.O(r12)
            r0 = r0 | r2
            boolean r2 = r4.O(r11)
            r0 = r0 | r2
            boolean r2 = r4.c(r6)
            r0 = r0 | r2
            boolean r2 = r4.O(r13)
            r0 = r0 | r2
            boolean r2 = r4.O(r14)
            r0 = r0 | r2
            boolean r2 = r4.O(r15)
            r0 = r0 | r2
            r7 = r34
            boolean r2 = r4.c(r7)
            r0 = r0 | r2
            r2 = r28
            boolean r17 = r4.O(r2)
            r0 = r0 | r17
            r40 = r0
            r0 = r31
            boolean r17 = r4.e(r0)
            r17 = r40 | r17
            r0 = r21
            boolean r21 = r4.O(r0)
            r17 = r17 | r21
            r21 = r0
            r0 = r25
            boolean r25 = r4.O(r0)
            r17 = r17 | r25
            r25 = r0
            r0 = r24
            boolean r24 = r4.O(r0)
            r17 = r17 | r24
            r24 = r0
            r0 = r23
            boolean r23 = r4.O(r0)
            r17 = r17 | r23
            r23 = r0
            r0 = r29
            boolean r28 = r4.e(r0)
            r17 = r17 | r28
            java.lang.Object r0 = r4.A()
            r40 = r1
            if (r17 != 0) goto L4f3
            r1 = r27
            if (r0 != r1) goto L4e6
            goto L4f3
        L4e6:
            r38 = r40
            r15 = r4
            r21 = r5
            r19 = r6
            r3 = r8
            r37 = r10
            r2 = r11
            r1 = r12
            goto L520
        L4f3:
            com.apple.android.music.library3.f r0 = new com.apple.android.music.library3.f
            r1 = r21
            r21 = r5
            r5 = r1
            r38 = r40
            r17 = r2
            r36 = r4
            r2 = r6
            r16 = r7
            r1 = r8
            r37 = r10
            r19 = r23
            r7 = r24
            r6 = r25
            r8 = r29
            r4 = r31
            r10 = r9
            r9 = r22
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            r3 = r1
            r19 = r2
            r2 = r11
            r1 = r12
            r15 = r36
            r15.t(r0)
        L520:
            r14 = r0
            oi.l r14 = (p308oi.l) r14
            r7 = 0
            r15.Y(r7)
            r13 = 0
            r16 = 0
            r9 = 0
            r11 = 0
            r12 = 0
            r17 = 944(0x3b0, float:1.323E-42)
            r7 = r20
            r5 = r21
            r8 = r32
            r10 = r33
            r6 = r35
            V.C2517h.a(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            z0.E1 r0 = Rb.n.f17007b
            z0.P0 r6 = r0.b(r2)
            com.apple.android.music.library3.LibraryComposeContentFragment$f r0 = new com.apple.android.music.library3.LibraryComposeContentFragment$f
            r4 = r39
            r5 = r1
            r2 = r3
            r1 = r19
            r3 = r20
            r0.<init>(r1, r2, r3, r4, r5)
            r3 = r4
            r1 = -755712161(0xffffffffd2f4bf5f, float:-5.2559135E11)
            r2 = 1
            H0.h r0 = H0.i.c(r1, r2, r0, r15)
            r1 = 56
            p506z0.F.a(r6, r0, r15, r1)
            O0.e r0 = O0.c.a.f14340b
            r1 = r37
            r4 = r38
            O0.i r0 = r4.a(r1, r0)
            java.util.WeakHashMap<android.view.View, S.w1> r1 = S.w1.f18866x
            S.w1 r1 = S.w1.a.c(r15)
            S.z0 r4 = new S.z0
            S.k1 r1 = r1.l
            r5 = 16
            r4.<init>(r1, r5)
            O0.i r7 = S.y1.c(r0, r4)
            java.lang.Object r0 = r26.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r5 = r0.booleanValue()
            r8 = 0
            r10 = 0
            r13 = 64
            r12 = r15
            r6 = r30
            p410u0.h.b(r5, r6, r7, r8, r10, r12, r13)
            r15.Y(r2)
        L593:
            z0.S0 r0 = r15.a0()
            if (r0 == 0) goto L5a2
            com.apple.android.music.library3.g r1 = new com.apple.android.music.library3.g
            r2 = r41
            r1.<init>(r3, r2)
            r0.f85921d = r1
        L5a2:
            return
    }

    public final void x1(java.lang.String r31, java.util.List<? extends com.apple.android.music.library.model.LibrarySections> r32, p268mh.C5525w r33, p506z0.InterfaceC6988n r34, int r35) {
            r30 = this;
            r1 = r30
            r3 = r32
            r4 = r33
            r0 = 402930778(0x18043c5a, float:1.709107E-24)
            r2 = r34
            z0.q r0 = r2.i(r0)
            r2 = r31
            boolean r5 = r0.O(r2)
            if (r5 == 0) goto L19
            r5 = 4
            goto L1a
        L19:
            r5 = 2
        L1a:
            r5 = r35 | r5
            boolean r6 = r0.C(r3)
            if (r6 == 0) goto L25
            r6 = 32
            goto L27
        L25:
            r6 = 16
        L27:
            r5 = r5 | r6
            boolean r6 = r0.O(r4)
            if (r6 == 0) goto L31
            r6 = 256(0x100, float:3.59E-43)
            goto L33
        L31:
            r6 = 128(0x80, float:1.8E-43)
        L33:
            r5 = r5 | r6
            boolean r6 = r0.C(r1)
            if (r6 == 0) goto L3d
            r6 = 2048(0x800, float:2.87E-42)
            goto L3f
        L3d:
            r6 = 1024(0x400, float:1.435E-42)
        L3f:
            r5 = r5 | r6
            r6 = r5 & 1171(0x493, float:1.641E-42)
            r7 = 1170(0x492, float:1.64E-42)
            if (r6 != r7) goto L53
            boolean r6 = r0.j()
            if (r6 != 0) goto L4d
            goto L53
        L4d:
            r0.I()
            r5 = r0
            goto L16d
        L53:
            O0.i$a r6 = O0.i.a.f14365a
            S.e$l r7 = S.C2057e.f18733c
            O0.e$a r8 = O0.c.a.f14350m
            r9 = 0
            S.z r7 = S.C2099x.a(r7, r8, r0, r9)
            long r8 = r0.f86140T
            int r8 = java.lang.Long.hashCode(r8)
            z0.J0 r9 = r0.T()
            O0.i r10 = O0.h.c(r6, r0)
            o1.g$a r11 = p291o1.InterfaceC5563g.f66765I
            r11.getClass()
            o1.E$a r11 = p291o1.InterfaceC5563g.a.f66767b
            r0.G()
            boolean r12 = r0.f86139S
            if (r12 == 0) goto L7e
            r0.H(r11)
            goto L81
        L7e:
            r0.r()
        L81:
            o1.g$a$c r12 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r7, r12, r0)
            o1.g$a$e r7 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r9, r7, r0)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            o1.g$a$b r9 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r0, r8, r9)
            o1.g$a$a r8 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r0, r8)
            o1.g$a$d r13 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r10, r13, r0)
            r10 = 2131166722(0x7f070602, float:1.7947697E38)
            float r10 = E1.M.f(r0, r10)
            O0.i r10 = S.C2062f1.f(r6, r10)
            E1.M.c(r10, r0)
            O0.e$b r10 = O0.c.a.f14349k
            S.e$k r14 = S.C2057e.f18731a
            r15 = 48
            S.a1 r10 = S.Y0.a(r14, r10, r0, r15)
            long r14 = r0.f86140T
            int r14 = java.lang.Long.hashCode(r14)
            z0.J0 r15 = r0.T()
            O0.i r2 = O0.h.c(r6, r0)
            r0.G()
            r34 = r5
            boolean r5 = r0.f86139S
            if (r5 == 0) goto Ld1
            r0.H(r11)
            goto Ld4
        Ld1:
            r0.r()
        Ld4:
            p506z0.H1.c(r10, r12, r0)
            p506z0.H1.c(r15, r7, r0)
            J3.C1366x.f(r14, r0, r9, r0, r8)
            p506z0.H1.c(r2, r13, r0)
            z0.E1 r2 = Rb.n.f17010e
            java.lang.Object r2 = r0.y(r2)
            bc.g r2 = (p036bc.g) r2
            g8.a r2 = r2.f35699b
            z1.X r25 = r2.d(r0)
            z0.E1 r2 = Rb.n.f17009d
            java.lang.Object r2 = r0.y(r2)
            bc.a r2 = (p036bc.a) r2
            long r7 = r2.f35667z
            java.lang.String r2 = "library_header"
            O0.i r2 = com.apple.android.music.utils.ExtensionsKt.b(r6, r2, r0)
            r5 = 1065353216(0x3f800000, float:1.0)
            double r9 = (double) r5
            r11 = 0
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 <= 0) goto L108
            goto L10d
        L108:
            java.lang.String r9 = "invalid weight; must be greater than zero"
            T.a.a(r9)
        L10d:
            S.x0 r9 = new S.x0
            r10 = 1
            r9.<init>(r5, r10)
            O0.i r2 = r2.d1(r9)
            r27 = r34 & 14
            r23 = 0
            r24 = 0
            r5 = r10
            r9 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r28 = 0
            r29 = 131064(0x1fff8, float:1.8366E-40)
            r26 = r0
            r0 = r6
            r6 = r2
            r2 = r5
            r5 = r31
            p446w0.S5.b(r5, r6, r7, r9, r11, r12, r13, r14, r16, r17, r18, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29)
            r5 = r26
            z0.E1 r6 = Rb.n.f17007b
            z0.P0 r6 = r6.b(r4)
            com.apple.android.music.library3.LibraryComposeContentFragment$k r7 = new com.apple.android.music.library3.LibraryComposeContentFragment$k
            r7.<init>(r1, r3)
            r8 = -1238371584(0xffffffffb62ff300, float:-2.6218477E-6)
            H0.h r7 = H0.i.c(r8, r2, r7, r5)
            r8 = 56
            p506z0.F.a(r6, r7, r5, r8)
            r5.Y(r2)
            r6 = 2131166721(0x7f070601, float:1.7947695E38)
            float r6 = E1.M.f(r5, r6)
            O0.i r0 = S.C2062f1.f(r0, r6)
            E1.M.c(r0, r5)
            r5.Y(r2)
        L16d:
            z0.S0 r6 = r5.a0()
            if (r6 == 0) goto L17e
            com.apple.android.music.library3.k r0 = new com.apple.android.music.library3.k
            r2 = r31
            r5 = r35
            r0.<init>(r1, r2, r3, r4, r5)
            r6.f85921d = r0
        L17e:
            return
    }

    @Override // com.apple.android.music.library2.J
    public final Nj.InterfaceC1721r0 y() {
            r0 = this;
            Nj.J0 r0 = r0.f44383L
            return r0
    }

    public final void y1(com.apple.android.music.library3.G r32, p506z0.InterfaceC6988n r33, int r34) {
            r31 = this;
            r0 = r32
            r1 = r34
            r2 = 787050451(0x2ee96fd3, float:1.0615477E-10)
            r3 = r33
            z0.q r12 = r3.i(r2)
            r2 = r1 & 6
            r3 = 2
            r4 = 4
            if (r2 != 0) goto L1e
            boolean r2 = r12.O(r0)
            if (r2 == 0) goto L1b
            r2 = r4
            goto L1c
        L1b:
            r2 = r3
        L1c:
            r2 = r2 | r1
            goto L1f
        L1e:
            r2 = r1
        L1f:
            r5 = r2 & 3
            if (r5 != r3) goto L2f
            boolean r3 = r12.j()
            if (r3 != 0) goto L2a
            goto L2f
        L2a:
            r12.I()
            goto L1be
        L2f:
            O0.i$a r14 = O0.i.a.f14365a
            r3 = 1065353216(0x3f800000, float:1.0)
            O0.i r5 = S.C2062f1.d(r14, r3)
            S.e$c r6 = S.C2057e.f18735e
            O0.e$a r7 = O0.c.a.f14351n
            r8 = 54
            S.z r6 = S.C2099x.a(r6, r7, r12, r8)
            long r7 = r12.f86140T
            int r7 = java.lang.Long.hashCode(r7)
            z0.J0 r8 = r12.T()
            O0.i r5 = O0.h.c(r5, r12)
            o1.g$a r9 = p291o1.InterfaceC5563g.f66765I
            r9.getClass()
            o1.E$a r9 = p291o1.InterfaceC5563g.a.f66767b
            r12.G()
            boolean r10 = r12.f86139S
            if (r10 == 0) goto L61
            r12.H(r9)
            goto L64
        L61:
            r12.r()
        L64:
            o1.g$a$c r9 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r6, r9, r12)
            o1.g$a$e r6 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r8, r6, r12)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r7)
            o1.g$a$b r7 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r12, r6, r7)
            o1.g$a$a r6 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r12, r6)
            o1.g$a$d r6 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r5, r6, r12)
            r15 = 1
            r13 = 0
            boolean r5 = r0.f44337b
            r6 = 2131100636(0x7f0603dc, float:1.781366E38)
            r7 = 2131099919(0x7f06010f, float:1.7812205E38)
            r8 = 80
            r9 = 2131166635(0x7f0705ab, float:1.794752E38)
            if (r5 == 0) goto Lcf
            r2 = -1046802710(0xffffffffc19b0eea, float:-19.382282)
            r12.P(r2)
            float r2 = E1.M.f(r12, r9)
            float r4 = (float) r8
            O0.i r2 = S.O0.g(r14, r4, r2)
            O0.i r2 = S.C2062f1.e(r2, r3)
            z0.E1 r3 = Rb.n.f17011f
            java.lang.Object r3 = r12.y(r3)
            bc.f r3 = (p036bc.f) r3
            a0.g r3 = r3.f35680e
            O0.i r3 = Kf.f.f(r2, r3)
            long r4 = p411u1.a.a(r12, r7)
            long r6 = p411u1.a.a(r12, r6)
            float r9 = (float) r13
            r24 = r12
            r12 = 8
            r8 = 0
            r11 = 24576(0x6000, float:3.4438E-41)
            r10 = r24
            p446w0.C6522w3.d(r3, r4, r6, r8, r9, r10, r11, r12)
            r12 = r10
            r12.Y(r13)
            r2 = r13
            goto L147
        Lcf:
            r5 = -1046196412(0xffffffffc1a44f44, float:-20.538704)
            r12.P(r5)
            float r5 = E1.M.f(r12, r9)
            float r8 = (float) r8
            O0.i r5 = S.O0.g(r14, r8, r5)
            O0.i r3 = S.C2062f1.e(r5, r3)
            z0.E1 r5 = Rb.n.f17011f
            java.lang.Object r5 = r12.y(r5)
            bc.f r5 = (p036bc.f) r5
            a0.g r5 = r5.f35680e
            O0.i r3 = Kf.f.f(r3, r5)
            long r7 = p411u1.a.a(r12, r7)
            long r5 = p411u1.a.a(r12, r6)
            float r10 = (float) r13
            r9 = 1490287353(0x58d3faf9, float:1.864599E15)
            r12.P(r9)
            r2 = r2 & 14
            if (r2 != r4) goto L105
            r2 = r15
            goto L106
        L105:
            r2 = r13
        L106:
            java.lang.Object r4 = r12.A()
            z0.n$a$a r9 = p506z0.InterfaceC6988n.a.f86081a
            if (r2 != 0) goto L110
            if (r4 != r9) goto L119
        L110:
            Sa.p r4 = new Sa.p
            r2 = 3
            r4.<init>(r0, r2)
            r12.t(r4)
        L119:
            oi.a r4 = (p308oi.a) r4
            r2 = 1490293890(0x58d41482, float:1.8654764E15)
            java.lang.Object r2 = J3.C.d(r2, r12, r13)
            if (r2 != r9) goto L12d
            Sb.A2 r2 = new Sb.A2
            r9 = 4
            r2.<init>(r9)
            r12.t(r2)
        L12d:
            r11 = r2
            oi.l r11 = (p308oi.l) r11
            r12.Y(r13)
            r2 = r13
            r13 = 1769472(0x1b0000, float:2.479558E-39)
            r9 = 0
            r29 = r4
            r4 = r3
            r3 = r29
            r29 = r7
            r7 = r5
            r5 = r29
            p446w0.C6522w3.c(r3, r4, r5, r7, r9, r10, r11, r12, r13)
            r12.Y(r2)
        L147:
            r3 = 2131165414(0x7f0700e6, float:1.7945044E38)
            float r3 = E1.M.f(r12, r3)
            O0.i r3 = S.C2062f1.f(r14, r3)
            E1.M.c(r3, r12)
            r3 = 1490299836(0x58d42bbc, float:1.8662744E15)
            r12.P(r3)
            java.lang.String r3 = r0.f44338c
            if (r3 == 0) goto L1b7
            z0.E1 r4 = Rb.n.f17010e
            java.lang.Object r4 = r12.y(r4)
            bc.g r4 = (p036bc.g) r4
            g8.a r4 = r4.f35691D
            z1.X r23 = r4.d(r12)
            z0.E1 r4 = Rb.n.f17009d
            java.lang.Object r4 = r12.y(r4)
            bc.a r4 = (p036bc.a) r4
            long r5 = r4.f35667z
            r4 = r15
            K1.h r15 = new K1.h
            r7 = 3
            r15.<init>(r7)
            r22 = 0
            r25 = 0
            r7 = r4
            r4 = 0
            r9 = r7
            r7 = 0
            r10 = r9
            r9 = 0
            r11 = r10
            r10 = 0
            r13 = r11
            r11 = 0
            r24 = r12
            r14 = r13
            r12 = 0
            r16 = r14
            r14 = 0
            r18 = r16
            r16 = 0
            r19 = r18
            r18 = 0
            r20 = r19
            r19 = 0
            r21 = r20
            r20 = 0
            r26 = r21
            r21 = 0
            r27 = r26
            r26 = 0
            r28 = r27
            r27 = 130042(0x1fbfa, float:1.82228E-40)
            p446w0.S5.b(r3, r4, r5, r7, r9, r10, r11, r12, r14, r15, r16, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27)
            r12 = r24
        L1b7:
            r12.Y(r2)
            r4 = 1
            r12.Y(r4)
        L1be:
            z0.S0 r2 = r12.a0()
            if (r2 == 0) goto L1cd
            com.apple.android.music.library3.d r3 = new com.apple.android.music.library3.d
            r4 = r31
            r3.<init>(r4, r0, r1)
            r2.f85921d = r3
        L1cd:
            return
    }

    public com.apple.android.music.common.C3492t0 z1(boolean r4) {
            r3 = this;
            android.content.Context r0 = r3.requireContext()
            androidx.lifecycle.C r1 = r3.getViewLifecycleOwner()
            com.apple.android.music.library2.LibraryViewModel r3 = r3.getLibraryViewModel()
            com.apple.android.music.library3.LibraryComposeContentFragment$m r2 = new com.apple.android.music.library3.LibraryComposeContentFragment$m
            r2.<init>(r4, r0, r1, r3)
            return r2
    }
}
