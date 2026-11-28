package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\f²\u0006\u000e\u0010\u0006\u001a\u0004\u0018\u00010\u00058\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u0006\u001a\u0004\u0018\u00010\u00058\nX\u008a\u0084\u0002²\u0006\u0012\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\nX\u008a\u0084\u0002²\u0006\f\u0010\u000b\u001a\u00020\n8\nX\u008a\u0084\u0002"}, d2 = {"Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;", "Lcom/apple/android/music/common/BaseActivityFragment;", "Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$b;", "<init>", "()V", "Lcom/apple/android/music/mediaapi/models/Playlist;", "playlist", "", "LBa/C$d;", "accumulator", "Lcom/apple/android/music/common/ActivityViewModel;", "activityVm", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlaylistFragment extends com.apple.android.music.common.BaseActivityFragment implements com.apple.android.music.collection.mediaapi.controller.PlaylistPageController.InterfaceC3259b {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment.a f38916g0 = null;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public boolean f38917H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public android.animation.ObjectAnimator f38918L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f38919M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public Nj.J0 f38920Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public Nj.J0 f38921T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public Hh.i f38922U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final android.os.Handler f38923V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final p020ai.t f38924W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment.m f38925X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final com.apple.android.music.collection.mediaapi.fragment.C3267b f38926Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final com.apple.android.music.collection.mediaapi.fragment.C3270c f38927Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.String f38928a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final com.apple.android.music.collection.mediaapi.fragment.C3273d f38929a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.util.HashMap<java.lang.String, java.lang.Object> f38930b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final com.apple.android.music.collection.mediaapi.fragment.C3276e f38931b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public android.view.View f38932c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final X8.C2736u f38933c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p338q8.AbstractC6131tb f38934d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final p020ai.t f38935d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView f38936e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final com.apple.android.music.collection.mediaapi.fragment.E1 f38937e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.apple.android.music.library.FastScroller f38938f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final com.apple.android.music.collection.mediaapi.fragment.L1 f38939f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.apple.android.music.collection.mediaapi.controller.PlaylistPageController f38940g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment.e f38941h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final p020ai.t f38942j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f38943k;
    public final androidx.lifecycle.d0 l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public p032b8.c f38944x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f38945y;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends android.util.Property<android.view.View, java.lang.Integer> {
        @Override // android.util.Property
        public final java.lang.Integer get(android.view.View r1) {
                r0 = this;
                android.view.View r1 = (android.view.View) r1
                java.lang.String r0 = "view"
                kotlin.jvm.internal.l.g(r1, r0)
                r0 = 0
                return r0
        }

        @Override // android.util.Property
        public final void set(android.view.View r3, java.lang.Integer r4) {
                r2 = this;
                android.view.View r3 = (android.view.View) r3
                java.lang.Number r4 = (java.lang.Number) r4
                int r2 = r4.intValue()
                java.lang.String r4 = "view"
                kotlin.jvm.internal.l.g(r3, r4)
                int r4 = r3.getPaddingLeft()
                int r0 = r3.getPaddingRight()
                int r1 = r3.getPaddingBottom()
                r3.setPadding(r4, r2, r0, r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f38946a = null;

        static {
                com.apple.android.music.collection.mediaapi.viewmodel.h[] r0 = com.apple.android.music.collection.mediaapi.viewmodel.h.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.android.music.collection.mediaapi.viewmodel.h r1 = com.apple.android.music.collection.mediaapi.viewmodel.h.EMPTY_PERSONALMIX     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                com.apple.android.music.collection.mediaapi.viewmodel.h r1 = com.apple.android.music.collection.mediaapi.viewmodel.h.TRACKACTION_ML_NOT_READY     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                com.apple.android.music.collection.mediaapi.viewmodel.h r1 = com.apple.android.music.collection.mediaapi.viewmodel.h.TRACKACTION_SHOW_UPSELL     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                com.apple.android.music.collection.mediaapi.viewmodel.h r1 = com.apple.android.music.collection.mediaapi.viewmodel.h.CONTAINER_REMOVED_FROM_LIB     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                com.apple.android.music.collection.mediaapi.viewmodel.h r1 = com.apple.android.music.collection.mediaapi.viewmodel.h.GENERIC_ERROR_WITH_RETRY     // Catch: java.lang.NoSuchFieldError -> L34
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L34
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L34
            L34:
                com.apple.android.music.collection.mediaapi.viewmodel.h r1 = com.apple.android.music.collection.mediaapi.viewmodel.h.COLLAB_JOIN_ERROR_MAX_USERS     // Catch: java.lang.NoSuchFieldError -> L3d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3d
                r2 = 6
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3d
            L3d:
                com.apple.android.music.collection.mediaapi.viewmodel.h r1 = com.apple.android.music.collection.mediaapi.viewmodel.h.COLLAB_JOIN_ERROR_MAX_PENDING     // Catch: java.lang.NoSuchFieldError -> L46
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L46
                r2 = 7
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L46
            L46:
                com.apple.android.music.collection.mediaapi.viewmodel.h r1 = com.apple.android.music.collection.mediaapi.viewmodel.h.COLLAB_JOIN_ERROR_EXPIRED_INVITATION     // Catch: java.lang.NoSuchFieldError -> L50
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L50
                r2 = 8
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L50
            L50:
                com.apple.android.music.collection.mediaapi.viewmodel.h r1 = com.apple.android.music.collection.mediaapi.viewmodel.h.COLLAB_JOIN_ERROR_UNAVAILABLE     // Catch: java.lang.NoSuchFieldError -> L5a
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L5a
                r2 = 9
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L5a
            L5a:
                com.apple.android.music.collection.mediaapi.viewmodel.h r1 = com.apple.android.music.collection.mediaapi.viewmodel.h.COLLAB_JOIN_ERROR_GENERIC     // Catch: java.lang.NoSuchFieldError -> L64
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L64
                r2 = 10
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L64
            L64:
                com.apple.android.music.collection.mediaapi.viewmodel.h r1 = com.apple.android.music.collection.mediaapi.viewmodel.h.COLLAB_JOIN_ERROR_U13     // Catch: java.lang.NoSuchFieldError -> L6e
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L6e
                r2 = 11
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L6e
            L6e:
                com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment.b.f38946a = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements android.animation.Animator.AnimatorListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment f38947a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p258m7.f f38948b;

        public c(com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment r1, p258m7.f r2) {
                r0 = this;
                r0.<init>()
                r0.f38947a = r1
                r0.f38948b = r2
                return
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(android.animation.Animator r1) {
                r0 = this;
                return
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(android.animation.Animator r1) {
                r0 = this;
                com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$a r1 = com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment.f38916g0
                com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment r1 = r0.f38947a
                com.apple.android.music.viewmodel.FloatingElementsViewModel r1 = r1.getFloatingElementsViewModel()
                m7.f r0 = r0.f38948b
                r1.propagate(r0)
                return
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(android.animation.Animator r1) {
                r0 = this;
                return
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(android.animation.Animator r1) {
                r0 = this;
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d<T, R> implements Dh.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment f38949a;

        public d(com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment r1) {
                r0 = this;
                r0.<init>()
                r0.f38949a = r1
                return
        }

        @Override // Dh.g
        /* JADX INFO: renamed from: apply */
        public final java.lang.Object mo3apply(java.lang.Object r4) {
                r3 = this;
                com.apple.android.music.search.f$a r4 = (com.apple.android.music.search.f.a) r4
                java.lang.String r0 = "searchQueryEvent"
                kotlin.jvm.internal.l.g(r4, r0)
                com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$a r0 = com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment.f38916g0
                java.lang.String r4 = r4.f48836a
                if (r4 == 0) goto L16
                java.lang.CharSequence r4 = Gj.A.k0(r4)
                java.lang.String r4 = r4.toString()
                goto L17
            L16:
                r4 = 0
            L17:
                com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment r3 = r3.f38949a
                android.os.Handler r0 = r3.f38923V
                com.apple.android.music.collection.mediaapi.fragment.Q1 r1 = new com.apple.android.music.collection.mediaapi.fragment.Q1
                r2 = 0
                r1.<init>(r4, r2, r3)
                r0.post(r1)
                Kh.i r3 = Kh.i.f11080a
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends p297o7.B {
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment l;

        public e(com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment r1, com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r2, androidx.lifecycle.C r3, boolean r4, J9.a r5, p032b8.c r6) {
                r0 = this;
                r0.l = r1
                kotlin.jvm.internal.l.d(r3)
                r1 = r2
                r2 = r3
                r3 = r4
                r4 = r5
                r5 = r6
                r0.<init>(r1, r2, r3, r4, r5)
                return
        }

        @Override // p297o7.B, p297o7.A
        public final void e(com.apple.android.music.mediaapi.models.MediaEntity r6) {
                r5 = this;
                java.lang.String r0 = "item"
                kotlin.jvm.internal.l.g(r6, r0)
                com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$a r6 = com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment.f38916g0
                com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment r5 = r5.l
                com.apple.android.medialibrary.library.MediaLibrary r6 = com.apple.android.medialibrary.library.a.d0()
                if (r6 == 0) goto Lcf
                com.apple.android.medialibrary.library.a r6 = (com.apple.android.medialibrary.library.a) r6
                boolean r6 = r6.isReady()
                r0 = 1
                if (r6 != r0) goto Lcf
                com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r6 = r5.f38940g
                r1 = 0
                java.lang.String r2 = "playlistPageController"
                if (r6 == 0) goto Lcb
                com.apple.android.music.mediaapi.models.Playlist r6 = r6.getPlaylist()
                r3 = 0
                if (r6 == 0) goto L33
                com.apple.android.music.mediaapi.models.internals.LibraryAttributes r6 = r6.getLibraryAttributes()
                if (r6 == 0) goto L33
                boolean r6 = r6.getInMyLibrary()
                if (r6 != r0) goto L33
                r3 = r0
            L33:
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r6 = r5.B1()
                r6.getData()
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r6 = r5.B1()
                com.apple.android.music.mediaapi.models.Playlist r6 = r6.getData()
                if (r6 == 0) goto Lcf
                if (r3 != 0) goto Lcf
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r6 = r5.B1()
                com.apple.android.music.mediaapi.models.Playlist r6 = r6.getData()
                if (r6 == 0) goto L53
                r6.getTitle()
            L53:
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r6 = r5.B1()
                com.apple.android.music.mediaapi.models.Playlist r6 = r6.getData()
                if (r6 == 0) goto L60
                r6.getId()
            L60:
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r6 = r5.B1()
                com.apple.android.music.mediaapi.models.Playlist r6 = r6.getData()
                if (r6 == 0) goto L6d
                r6.getPersistentId()
            L6d:
                com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r6 = r5.f38940g
                if (r6 == 0) goto Lc7
                com.apple.android.music.mediaapi.models.Playlist r6 = r6.getPlaylist()
                if (r6 == 0) goto L7d
                com.apple.android.music.mediaapi.models.internals.LibraryAttributes r6 = r6.getLibraryAttributes()
                if (r6 != 0) goto L99
            L7d:
                com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes r6 = new com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes
                com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r3 = r5.f38940g
                if (r3 == 0) goto Lc3
                com.apple.android.music.mediaapi.models.Playlist r3 = r3.getPlaylist()
                if (r3 == 0) goto L94
                java.lang.Long r3 = r3.getPersistentId()
                if (r3 == 0) goto L94
                long r3 = r3.longValue()
                goto L96
            L94:
                r3 = 0
            L96:
                r6.<init>(r3)
            L99:
                r6.setInMyLibrary(r0)
                boolean r3 = r6.isDownloaded()
                if (r3 == 0) goto La3
                r0 = 3
            La3:
                r6.setActionButtonState(r0)
                com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r0 = r5.f38940g
                if (r0 == 0) goto Lbf
                com.apple.android.music.mediaapi.models.Playlist r0 = r0.getPlaylist()
                if (r0 == 0) goto Lb3
                r0.setLibraryAttributes(r6)
            Lb3:
                com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r5 = r5.f38940g
                if (r5 == 0) goto Lbb
                r5.requestModelBuild()
                return
            Lbb:
                kotlin.jvm.internal.l.m(r2)
                throw r1
            Lbf:
                kotlin.jvm.internal.l.m(r2)
                throw r1
            Lc3:
                kotlin.jvm.internal.l.m(r2)
                throw r1
            Lc7:
                kotlin.jvm.internal.l.m(r2)
                throw r1
            Lcb:
                kotlin.jvm.internal.l.m(r2)
                throw r1
            Lcf:
                return
        }

        @Override // p297o7.B, p297o7.A
        public final void m() {
                r7 = this;
                com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$a r0 = com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment.f38916g0
                android.os.Bundle r3 = new android.os.Bundle
                r3.<init>()
                com.apple.android.music.collection.fragment.DialogHostFragmentKt.b(r3)
                com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment r7 = r7.l
                O4.w r1 = E1.M.g(r7)
                r4 = 0
                r5 = 0
                r2 = 2131362585(0x7f0a0319, float:1.8344955E38)
                r6 = 12
                M9.p.p(r1, r2, r3, r4, r5, r6)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f implements android.animation.Animator.AnimatorListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Q9.f f38950a;

        public f(Q9.f r1) {
                r0 = this;
                r0.<init>()
                r0.f38950a = r1
                return
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(android.animation.Animator r1) {
                r0 = this;
                return
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(android.animation.Animator r1) {
                r0 = this;
                Q9.f r0 = r0.f38950a
                r0.invoke()
                return
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(android.animation.Animator r1) {
                r0 = this;
                return
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(android.animation.Animator r1) {
                r0 = this;
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g implements android.animation.Animator.AnimatorListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p033b9.C3095i f38951a;

        public g(p033b9.C3095i r1) {
                r0 = this;
                r0.<init>()
                r0.f38951a = r1
                return
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(android.animation.Animator r1) {
                r0 = this;
                return
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(android.animation.Animator r1) {
                r0 = this;
                b9.i r0 = r0.f38951a
                r0.invoke()
                return
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(android.animation.Animator r1) {
                r0 = this;
                return
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(android.animation.Animator r1) {
                r0 = this;
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h implements android.animation.Animator.AnimatorListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Q9.f f38952a;

        public h(Q9.f r1) {
                r0 = this;
                r0.<init>()
                r0.f38952a = r1
                return
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(android.animation.Animator r1) {
                r0 = this;
                return
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(android.animation.Animator r1) {
                r0 = this;
                Q9.f r0 = r0.f38952a
                r0.invoke()
                return
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(android.animation.Animator r1) {
                r0 = this;
                return
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(android.animation.Animator r1) {
                r0 = this;
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i implements android.animation.Animator.AnimatorListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment f38953a;

        public i(com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment r1) {
                r0 = this;
                r0.<init>()
                r0.f38953a = r1
                return
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(android.animation.Animator r1) {
                r0 = this;
                return
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(android.animation.Animator r1) {
                r0 = this;
                return
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(android.animation.Animator r1) {
                r0 = this;
                return
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(android.animation.Animator r1) {
                r0 = this;
                com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment r0 = r0.f38953a
                q8.tb r0 = r0.f38934d
                if (r0 == 0) goto L12
                java.lang.String r1 = "floatingAppBarContainer"
                androidx.compose.ui.platform.ComposeView r0 = r0.f73568d0
                kotlin.jvm.internal.l.f(r0, r1)
                r1 = 0
                r0.setVisibility(r1)
                return
            L12:
                java.lang.String r0 = "mBinding"
                kotlin.jvm.internal.l.m(r0)
                r0 = 0
                throw r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j implements android.animation.Animator.AnimatorListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment f38954a;

        public j(com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment r1) {
                r0 = this;
                r0.<init>()
                r0.f38954a = r1
                return
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(android.animation.Animator r1) {
                r0 = this;
                return
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(android.animation.Animator r1) {
                r0 = this;
                com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment r0 = r0.f38954a
                q8.tb r0 = r0.f38934d
                if (r0 == 0) goto L12
                java.lang.String r1 = "floatingAppBarContainer"
                androidx.compose.ui.platform.ComposeView r0 = r0.f73568d0
                kotlin.jvm.internal.l.f(r0, r1)
                r1 = 0
                r0.setVisibility(r1)
                return
            L12:
                java.lang.String r0 = "mBinding"
                kotlin.jvm.internal.l.m(r0)
                r0 = 0
                throw r0
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(android.animation.Animator r1) {
                r0 = this;
                return
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(android.animation.Animator r1) {
                r0 = this;
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$onCollabUpsell$1", f = "PlaylistFragment.kt", l = {2487, 2487}, m = "invokeSuspend")
    public static final class k extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f38955a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f38956b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment f38957c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.f f38958d;

        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f38959a = null;

            static {
                    com.apple.android.music.collection.mediaapi.viewmodel.f[] r0 = com.apple.android.music.collection.mediaapi.viewmodel.f.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    com.apple.android.music.collection.mediaapi.viewmodel.f r1 = com.apple.android.music.collection.mediaapi.viewmodel.f.APPROVE_COLLAB_REQUEST     // Catch: java.lang.NoSuchFieldError -> L10
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                    r2 = 1
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
                L10:
                    com.apple.android.music.collection.mediaapi.viewmodel.f r1 = com.apple.android.music.collection.mediaapi.viewmodel.f.JOIN_UPSELL_OPENINVITATION     // Catch: java.lang.NoSuchFieldError -> L19
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                    r2 = 2
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
                L19:
                    com.apple.android.music.collection.mediaapi.viewmodel.f r1 = com.apple.android.music.collection.mediaapi.viewmodel.f.JOIN_UPSELL_CLOSEINVITATION     // Catch: java.lang.NoSuchFieldError -> L22
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                    r2 = 3
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
                L22:
                    com.apple.android.music.collection.mediaapi.viewmodel.f r1 = com.apple.android.music.collection.mediaapi.viewmodel.f.INVITATION_UPSELL     // Catch: java.lang.NoSuchFieldError -> L2b
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                    r2 = 4
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
                L2b:
                    com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment.k.a.f38959a = r0
                    return
            }
        }

        public k(com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment r1, com.apple.android.music.collection.mediaapi.viewmodel.f r2, kotlin.coroutines.Continuation<? super com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment.k> r3) {
                r0 = this;
                r0.f38957c = r1
                r0.f38958d = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$k r0 = new com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$k
                com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment r1 = r2.f38957c
                com.apple.android.music.collection.mediaapi.viewmodel.f r2 = r2.f38958d
                r0.<init>(r1, r2, r4)
                r0.f38956b = r3
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$k r0 = (com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment.k) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
                r13 = this;
                r0 = 4
                r1 = 2
                fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
                int r3 = r13.f38955a
                r4 = 1
                if (r3 == 0) goto L25
                if (r3 == r4) goto L1d
                if (r3 != r1) goto L15
                java.lang.Object r2 = r13.f38956b
                Nj.G r2 = (Nj.G) r2
                p020ai.r.b(r14)
                goto L4e
            L15:
                java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
                r13.<init>(r14)
                throw r13
            L1d:
                java.lang.Object r3 = r13.f38956b
                Nj.G r3 = (Nj.G) r3
                p020ai.r.b(r14)
                goto L3a
            L25:
                p020ai.r.b(r14)
                java.lang.Object r14 = r13.f38956b
                Nj.G r14 = (Nj.G) r14
                r13.f38956b = r14
                r13.f38955a = r4
                java.lang.Object r3 = p202ja.T0.f(r13)
                if (r3 != r2) goto L37
                goto L4c
            L37:
                r12 = r3
                r3 = r14
                r14 = r12
            L3a:
                java.lang.Boolean r14 = (java.lang.Boolean) r14
                boolean r14 = r14.booleanValue()
                if (r14 != 0) goto L5a
                r13.f38956b = r3
                r13.f38955a = r1
                java.lang.Object r14 = p202ja.T0.g(r13)
                if (r14 != r2) goto L4d
            L4c:
                return r2
            L4d:
                r2 = r3
            L4e:
                java.lang.Boolean r14 = (java.lang.Boolean) r14
                boolean r14 = r14.booleanValue()
                if (r14 == 0) goto L58
                r3 = r2
                goto L5a
            L58:
                r14 = 0
                goto L5c
            L5a:
                r2 = r3
                r14 = r4
            L5c:
                android.os.Bundle r3 = new android.os.Bundle
                com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment r5 = r13.f38957c
                android.os.Bundle r6 = r5.getArguments()
                r3.<init>(r6)
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r6 = r5.B1()
                com.apple.android.music.mediaapi.models.Playlist r6 = r6.getData()
                r7 = 0
                if (r6 == 0) goto L77
                java.lang.String r6 = r6.getTitle()
                goto L78
            L77:
                r6 = r7
            L78:
                java.lang.String r8 = "titleOfPage"
                r3.putString(r8, r6)
                com.apple.android.music.collection.mediaapi.viewmodel.f r13 = r13.f38958d
                java.lang.String r6 = r13.name()
                java.lang.String r8 = "collab_upsell_type"
                r3.putString(r8, r6)
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r6 = r5.B1()
                java.lang.String r6 = r6.getUrl()
                java.lang.String r8 = "collab_url"
                r3.putString(r8, r6)
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r6 = r5.B1()
                com.apple.android.music.mediaapi.models.Playlist r6 = r6.getData()
                if (r6 == 0) goto La4
                java.lang.String r6 = r6.getId()
                goto La5
            La4:
                r6 = r7
            La5:
                java.lang.String r8 = "adamId"
                r3.putString(r8, r6)
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r6 = r5.B1()
                com.apple.android.music.mediaapi.models.Playlist r6 = r6.getData()
                if (r6 == 0) goto Lc3
                java.lang.Long r6 = r6.getPersistentId()
                if (r6 == 0) goto Lc3
                long r8 = r6.longValue()
                java.lang.String r6 = "medialibrary_pid"
                r3.putLong(r6, r8)
            Lc3:
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r6 = r5.B1()
                com.apple.android.music.mediaapi.models.Playlist r6 = r6.getData()
                if (r6 == 0) goto Ld2
                com.apple.android.music.mediaapi.models.internals.LibraryAttributes r6 = r6.getLibraryAttributes()
                goto Ld3
            Ld2:
                r6 = r7
            Ld3:
                boolean r8 = r6 instanceof com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes
                if (r8 == 0) goto Lda
                com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes r6 = (com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes) r6
                goto Ldb
            Lda:
                r6 = r7
            Ldb:
                r8 = 0
                if (r6 == 0) goto Le4
                long r10 = r6.getNonCollaborativeTracksCount()
                goto Le5
            Le4:
                r10 = r8
            Le5:
                java.lang.String r6 = "non_collabortive_track_count"
                r3.putLong(r6, r10)
                java.lang.String r6 = "social_profile_onboard"
                r3.putBoolean(r6, r14)
                int[] r14 = com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment.k.a.f38959a
                int r6 = r13.ordinal()
                r14 = r14[r6]
                if (r14 == r4) goto L180
                if (r14 == r1) goto L177
                r4 = 3
                if (r14 == r4) goto L177
                if (r14 != r0) goto L171
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r14 = r5.B1()
                com.apple.android.music.mediaapi.models.Playlist r14 = r14.getData()
                if (r14 == 0) goto L10f
                com.apple.android.music.mediaapi.models.internals.LibraryAttributes r14 = r14.getLibraryAttributes()
                goto L110
            L10f:
                r14 = r7
            L110:
                boolean r4 = r14 instanceof com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes
                if (r4 == 0) goto L117
                com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes r14 = (com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes) r14
                goto L118
            L117:
                r14 = r7
            L118:
                if (r14 == 0) goto L11f
                long r10 = r14.getNonCollaborativeTracksCount()
                goto L120
            L11f:
                r10 = r8
            L120:
                com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$a r14 = com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment.f38916g0
                int r14 = (r10 > r8 ? 1 : (r10 == r8 ? 0 : -1))
                if (r14 <= 0) goto L168
                com.apple.android.music.commerce.fragments.b$c r14 = new com.apple.android.music.commerce.fragments.b$c
                r14.<init>()
                r3 = 2132017989(0x7f140345, float:1.9674272E38)
                java.lang.String r3 = r5.getString(r3)
                r14.f40223a = r3
                r3 = 2132017987(0x7f140343, float:1.9674268E38)
                java.lang.String r3 = r5.getString(r3)
                r14.f40224b = r3
                com.apple.android.music.commerce.fragments.b$d r3 = new com.apple.android.music.commerce.fragments.b$d
                r4 = 2132017813(0x7f140295, float:1.9673915E38)
                java.lang.String r4 = r5.getString(r4)
                r3.<init>(r4, r7)
                com.apple.android.music.commerce.fragments.b$d r4 = new com.apple.android.music.commerce.fragments.b$d
                r6 = 2132017781(0x7f140275, float:1.967385E38)
                java.lang.String r6 = r5.getString(r6)
                D9.h r8 = new D9.h
                r8.<init>(r5, r1)
                r4.<init>(r6, r8)
                com.apple.android.music.commerce.fragments.b$d[] r1 = new com.apple.android.music.commerce.fragments.C3368b.d[]{r3, r4}
                java.util.ArrayList r1 = p042bi.o.p(r1)
                r14.f40225c = r1
                r5.showCommonDialog(r14)
                goto L188
            L168:
                com.apple.android.music.collection.mediaapi.fragment.StartCollabUpsellFragment r7 = new com.apple.android.music.collection.mediaapi.fragment.StartCollabUpsellFragment
                r7.<init>()
                r7.setArguments(r3)
                goto L188
            L171:
                ai.n r13 = new ai.n
                r13.<init>()
                throw r13
            L177:
                com.apple.android.music.collection.mediaapi.fragment.JoinCollabUpsellFragment r7 = new com.apple.android.music.collection.mediaapi.fragment.JoinCollabUpsellFragment
                r7.<init>()
                r7.setArguments(r3)
                goto L188
            L180:
                com.apple.android.music.collection.mediaapi.fragment.ApproveCollabUpsellFragment r7 = new com.apple.android.music.collection.mediaapi.fragment.ApproveCollabUpsellFragment
                r7.<init>()
                r7.setArguments(r3)
            L188:
                com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$a r14 = com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment.f38916g0
                java.util.Objects.toString(r7)
                java.util.Objects.toString(r13)
                if (r7 != 0) goto L195
                kotlin.Unit r13 = kotlin.Unit.f62964a
                return r13
            L195:
                Nj.H.f(r2)
                androidx.fragment.app.G r14 = r5.getParentFragmentManager()
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = "JoinSocialSessionFragment_collab_"
                r1.<init>(r2)
                r1.append(r13)
                java.lang.String r13 = r1.toString()
                r7.show(r14, r13)
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r13 = r5.B1()
                java.lang.String r13 = r13.getUrl()
                if (r13 == 0) goto L21d
                com.apple.android.music.utils.i r13 = com.apple.android.music.utils.C4153i.f51285a
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r14 = r5.B1()
                java.lang.String r14 = r14.getUrl()
                r13.getClass()
                android.net.Uri r13 = android.net.Uri.parse(r14)
                java.util.Set r14 = r13.getQueryParameterNames()
                android.net.Uri$Builder r1 = r13.buildUpon()
                android.net.Uri$Builder r1 = r1.clearQuery()
                kotlin.jvm.internal.l.d(r14)
                java.lang.Iterable r14 = (java.lang.Iterable) r14
                java.util.Iterator r14 = r14.iterator()
            L1dd:
                boolean r2 = r14.hasNext()
                if (r2 == 0) goto L1fc
                java.lang.Object r2 = r14.next()
                java.lang.String r2 = (java.lang.String) r2
                java.lang.String r3 = "a"
                boolean r3 = kotlin.jvm.internal.l.c(r2, r3)
                if (r3 != 0) goto L1dd
                r13.getQueryParameter(r2)
                java.lang.String r3 = r13.getQueryParameter(r2)
                r1.appendQueryParameter(r2, r3)
                goto L1dd
            L1fc:
                android.net.Uri r13 = r1.build()
                java.lang.String r13 = r13.toString()
                java.lang.String r14 = "toString(...)"
                kotlin.jvm.internal.l.f(r13, r14)
                com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$a r14 = com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment.f38916g0
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r14 = r5.B1()
                r14.setUrl(r13)
                android.os.Bundle r14 = r5.getArguments()
                if (r14 == 0) goto L21d
                java.lang.String r1 = "url"
                r14.putString(r1, r13)
            L21d:
                androidx.fragment.app.G r13 = r5.getParentFragmentManager()
                com.apple.android.music.social.lightidentity.JoinSocialSessionModel$b r14 = com.apple.android.music.social.lightidentity.JoinSocialSessionModel.Companion
                r14.getClass()
                java.lang.String r14 = com.apple.android.music.social.lightidentity.JoinSocialSessionModel.access$getKEY_UPSELL_API_RESULT$cp()
                C2.e r1 = new C2.e
                r1.<init>(r5, r0)
                r13.h0(r14, r5, r1)
                kotlin.Unit r13 = kotlin.Unit.f62964a
                return r13
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class l implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment f38960a;

        public l(com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment r1) {
                r0 = this;
                r0.<init>()
                r0.f38960a = r1
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r3, java.lang.Integer r4) {
                r2 = this;
                z0.n r3 = (p506z0.InterfaceC6988n) r3
                java.lang.Number r4 = (java.lang.Number) r4
                int r4 = r4.intValue()
                r4 = r4 & 3
                r0 = 2
                if (r4 != r0) goto L18
                boolean r4 = r3.j()
                if (r4 != 0) goto L14
                goto L18
            L14:
                r3.I()
                goto L2d
            L18:
                com.apple.android.music.collection.mediaapi.fragment.T1 r4 = new com.apple.android.music.collection.mediaapi.fragment.T1
                com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment r2 = r2.f38960a
                r4.<init>(r2)
                r2 = -889680547(0xffffffffcaf88d5d, float:-8144558.5)
                r0 = 1
                H0.h r2 = H0.i.c(r2, r0, r4, r3)
                r4 = 48
                r1 = 0
                p036bc.e.b(r1, r2, r3, r4, r0)
            L2d:
                kotlin.Unit r2 = kotlin.Unit.f62964a
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class m implements b8.c.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment f38961a;

        public m(com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment r1) {
                r0 = this;
                r0.<init>()
                r0.f38961a = r1
                return
        }

        @Override // b8.c.a
        public final void a(float r2) {
                r1 = this;
                com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$a r0 = com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment.f38916g0
                com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment r1 = r1.f38961a
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r1 = r1.B1()
                r1.updatePreviewPlayProgress(r2)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class n extends kotlin.jvm.internal.n implements p308oi.a<androidx.fragment.app.ComponentCallbacksC2867o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment f38962a;

        public n(com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment r1) {
                r0 = this;
                r0.f38962a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.fragment.app.ComponentCallbacksC2867o invoke() {
                r0 = this;
                com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment r0 = r0.f38962a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class o extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment.n f38963a;

        public o(com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment.n r1) {
                r0 = this;
                r0.f38963a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
                r0 = this;
                com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$n r0 = r0.f38963a
                java.lang.Object r0 = r0.invoke()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                return r0
        }
    }




    /* JADX INFO: compiled from: MusicApp */
    public static final class p extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f38964a;

        public p(p020ai.k r1) {
                r0 = this;
                r0.f38964a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                java.lang.Object r0 = r0.f38964a
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class q extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f38965a;

        public q(p020ai.k r1) {
                r0 = this;
                r0.f38965a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r1 = this;
                java.lang.Object r1 = r1.f38965a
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
    public static final class r extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment f38966a;

        public r(com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment r1) {
                r0 = this;
                r0.f38966a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment r0 = r0.f38966a
                androidx.fragment.app.t r0 = r0.requireActivity()
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class s extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment f38967a;

        public s(com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment r1) {
                r0 = this;
                r0.f38967a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r0 = this;
                com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment r0 = r0.f38967a
                androidx.fragment.app.t r0 = r0.requireActivity()
                s3.a r0 = r0.getDefaultViewModelCreationExtras()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class t extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment f38971a;

        public t(com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment r1) {
                r0 = this;
                r0.f38971a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r1 = this;
                com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment r1 = r1.f38971a
                androidx.fragment.app.t r1 = r1.requireActivity()
                androidx.lifecycle.e0$c r1 = r1.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "requireActivity().defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r1, r0)
                return r1
        }
    }

    static {
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$a r0 = new com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$a
            java.lang.String r1 = "paddingTop"
            java.lang.Class r2 = java.lang.Integer.TYPE
            r0.<init>(r2, r1)
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment.f38916g0 = r0
            return
    }

    public PlaylistFragment() {
            r5 = this;
            r5.<init>()
            O4.C r0 = new O4.C
            r1 = 1
            r0.<init>(r5, r1)
            ai.t r0 = p020ai.l.b(r0)
            r5.f38942j = r0
            K.k1 r0 = new K.k1
            r1 = 2
            r0.<init>(r5, r1)
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$n r1 = new com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$n
            r1.<init>(r5)
            ai.m r2 = p020ai.m.NONE
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$o r3 = new com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$o
            r3.<init>(r1)
            ai.k r1 = p020ai.l.a(r2, r3)
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel> r3 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.class
            vi.d r2 = r2.b(r3)
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$p r3 = new com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$p
            r3.<init>(r1)
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$q r4 = new com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$q
            r4.<init>(r1)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r5, r2, r3, r4, r0)
            r5.l = r0
            android.os.Handler r0 = new android.os.Handler
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            r0.<init>(r1)
            r5.f38923V = r0
            Sa.d r0 = new Sa.d
            r1 = 2
            r0.<init>(r1)
            ai.t r0 = p020ai.l.b(r0)
            r5.f38924W = r0
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$m r0 = new com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$m
            r0.<init>(r5)
            r5.f38925X = r0
            com.apple.android.music.collection.mediaapi.fragment.b r0 = new com.apple.android.music.collection.mediaapi.fragment.b
            r1 = 1
            r0.<init>(r5, r1)
            r5.f38926Y = r0
            com.apple.android.music.collection.mediaapi.fragment.c r0 = new com.apple.android.music.collection.mediaapi.fragment.c
            r0.<init>(r5, r1)
            r5.f38927Z = r0
            com.apple.android.music.collection.mediaapi.fragment.d r0 = new com.apple.android.music.collection.mediaapi.fragment.d
            r0.<init>(r5, r1)
            r5.f38929a0 = r0
            com.apple.android.music.collection.mediaapi.fragment.e r0 = new com.apple.android.music.collection.mediaapi.fragment.e
            r0.<init>(r5, r1)
            r5.f38931b0 = r0
            X8.u r0 = new X8.u
            r1 = 3
            r0.<init>(r5, r1)
            r5.f38933c0 = r0
            Ck.v0 r0 = new Ck.v0
            r1 = 7
            r0.<init>(r1)
            ai.t r0 = p020ai.l.b(r0)
            r5.f38935d0 = r0
            com.apple.android.music.collection.mediaapi.fragment.E1 r0 = new com.apple.android.music.collection.mediaapi.fragment.E1
            r1 = 0
            r0.<init>(r5, r1)
            r5.f38937e0 = r0
            com.apple.android.music.collection.mediaapi.fragment.L1 r0 = new com.apple.android.music.collection.mediaapi.fragment.L1
            r0.<init>(r5)
            r5.f38939f0 = r0
            return
    }

    public static void N1(com.google.android.material.appbar.AppBarLayout r2, boolean r3) {
            int r0 = r2.getVisibility()
            if (r0 != 0) goto L24
            android.view.ViewGroup$LayoutParams r2 = r2.getLayoutParams()
            boolean r0 = r2 instanceof androidx.coordinatorlayout.widget.CoordinatorLayout.f
            r1 = 0
            if (r0 == 0) goto L12
            androidx.coordinatorlayout.widget.CoordinatorLayout$f r2 = (androidx.coordinatorlayout.widget.CoordinatorLayout.f) r2
            goto L13
        L12:
            r2 = r1
        L13:
            if (r2 == 0) goto L18
            androidx.coordinatorlayout.widget.CoordinatorLayout$c r2 = r2.f30459a
            goto L19
        L18:
            r2 = r1
        L19:
            boolean r0 = r2 instanceof com.apple.android.music.collection.mediaapi.fragment.ScrollConfigurableAppBarLayoutBehavior
            if (r0 == 0) goto L20
            r1 = r2
            com.apple.android.music.collection.mediaapi.fragment.ScrollConfigurableAppBarLayoutBehavior r1 = (com.apple.android.music.collection.mediaapi.fragment.ScrollConfigurableAppBarLayoutBehavior) r1
        L20:
            if (r1 == 0) goto L24
            r1.f38998L = r3
        L24:
            return
    }

    public static void r1(com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment r18, com.apple.android.music.mediaapi.repository.MediaApiResponse r19) {
            r0 = r18
            r1 = r19
            java.lang.String r2 = "response"
            kotlin.jvm.internal.l.g(r1, r2)
            com.apple.android.music.mediaapi.models.MediaEntity[] r2 = r1.getData()
            r1.getFromCache()
            if (r2 == 0) goto L13
            int r3 = r2.length
        L13:
            if (r2 == 0) goto L5bc
            int r4 = r2.length
            if (r4 != 0) goto L1a
            goto L5bc
        L1a:
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r4 = r0.B1()
            r5 = 0
            r2 = r2[r5]
            java.lang.String r6 = "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Playlist"
            kotlin.jvm.internal.l.e(r2, r6)
            com.apple.android.music.mediaapi.models.Playlist r2 = (com.apple.android.music.mediaapi.models.Playlist) r2
            r4.setData(r2)
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r2 = r0.f38940g
            r4 = 0
            java.lang.String r6 = "playlistPageController"
            if (r2 == 0) goto L5b6
            com.apple.android.music.mediaapi.models.Playlist r2 = r2.getPlaylist()
            if (r2 == 0) goto L54
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r2 = r0.f38940g
            if (r2 == 0) goto L50
            com.apple.android.music.mediaapi.models.Playlist r2 = r2.getPlaylist()
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r7 = r0.B1()
            com.apple.android.music.mediaapi.models.Playlist r7 = r7.getData()
            boolean r2 = kotlin.jvm.internal.l.c(r2, r7)
            if (r2 != 0) goto L54
            r2 = 1
            goto L55
        L50:
            kotlin.jvm.internal.l.m(r6)
            throw r4
        L54:
            r2 = r5
        L55:
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r7 = r0.B1()
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r8 = r0.B1()
            com.apple.android.music.mediaapi.models.Playlist r8 = r8.getData()
            java.lang.String r9 = "tracks"
            if (r8 == 0) goto L78
            java.util.Map r8 = r8.getRelationships()
            if (r8 == 0) goto L78
            java.lang.Object r8 = r8.get(r9)
            com.apple.android.music.mediaapi.models.internals.Relationship r8 = (com.apple.android.music.mediaapi.models.internals.Relationship) r8
            if (r8 == 0) goto L78
            java.util.Map r8 = r8.getIdsToIndex()
            goto L79
        L78:
            r8 = r4
        L79:
            r7.setIdsToIndex(r8)
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r7 = r0.f38940g
            if (r7 == 0) goto L5b0
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r8 = r0.B1()
            com.apple.android.music.mediaapi.models.Playlist r8 = r8.getData()
            r7.setPlaylist(r8)
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r7 = r0.f38940g
            if (r7 == 0) goto L5aa
            r7.setPageData(r1)
            android.os.Bundle r7 = r0.getArguments()
            if (r7 == 0) goto Lb4
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r8 = r0.B1()
            com.apple.android.music.mediaapi.models.Playlist r8 = r8.getData()
            if (r8 == 0) goto Lad
            java.lang.Long r8 = r8.getPersistentId()
            if (r8 == 0) goto Lad
            long r10 = r8.longValue()
            goto Laf
        Lad:
            r10 = 0
        Laf:
            java.lang.String r8 = "medialibrary_pid"
            r7.putLong(r8, r10)
        Lb4:
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r7 = r0.f38940g
            if (r7 == 0) goto L5a4
            com.apple.android.music.mediaapi.models.Playlist r7 = r7.getPlaylist()
            if (r7 == 0) goto Lc3
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r7 = r7.getLibraryAttributes()
            goto Lc4
        Lc3:
            r7 = r4
        Lc4:
            boolean r8 = r7 instanceof com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes
            if (r8 == 0) goto Lcb
            com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes r7 = (com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes) r7
            goto Lcc
        Lcb:
            r7 = r4
        Lcc:
            if (r7 == 0) goto Ld3
            java.lang.String r7 = r7.getCloudVersionHash()
            goto Ld4
        Ld3:
            r7 = r4
        Ld4:
            android.os.Bundle r8 = r0.getArguments()
            if (r8 == 0) goto Le3
            if (r7 != 0) goto Lde
            java.lang.String r7 = ""
        Lde:
            java.lang.String r10 = "cloudVersionHash"
            r8.putString(r10, r7)
        Le3:
            com.apple.android.music.figarometrics.events.PageRenderEvent r7 = r0.metricsPageRenderEvent
            if (r7 == 0) goto Lf6
            java.lang.Boolean r1 = r1.getFromCache()
            if (r1 == 0) goto Lf2
            boolean r1 = r1.booleanValue()
            goto Lf3
        Lf2:
            r1 = r5
        Lf3:
            r7.setPrimaryDataResponseCached(r1)
        Lf6:
            com.apple.android.music.figarometrics.events.PageRenderEvent r1 = r0.metricsPageRenderEvent
            if (r1 == 0) goto L101
            long r7 = java.lang.System.currentTimeMillis()
            r1.setPrimaryDataParseEndTime(r7)
        L101:
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r1 = r0.B1()
            com.apple.android.music.mediaapi.models.Playlist r1 = r1.getData()
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r7 = r0.B1()
            r7.isDownloadingCollection(r1)
            boolean r7 = r0.f38943k
            if (r7 == 0) goto L11b
            boolean r7 = r0.f38945y
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)
            goto L11c
        L11b:
            r7 = r4
        L11c:
            boolean r8 = r0.f38943k
            if (r8 == 0) goto L125
            m7.f r8 = r0.z1()
            goto L126
        L125:
            r8 = r4
        L126:
            if (r1 == 0) goto L15d
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r10 = r0.f38940g
            if (r10 == 0) goto L159
            com.apple.android.music.collection.mediaapi.controller.b r10 = r10.getPlaylistPresenter()
            boolean r10 = r10.o(r1)
            r0.f38945y = r10
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r10 = r0.f38940g
            if (r10 == 0) goto L155
            com.apple.android.music.collection.mediaapi.controller.b r10 = r10.getPlaylistPresenter()
            boolean r11 = r0.f38945y
            m7.f r10 = r10.a(r1, r11)
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r11 = r0.B1()
            r11.updateColorScheme(r10)
            m7.f r10 = r0.z1()
            boolean r11 = r0.f38943k
            r0.v1(r10, r11)
            goto L15d
        L155:
            kotlin.jvm.internal.l.m(r6)
            throw r4
        L159:
            kotlin.jvm.internal.l.m(r6)
            throw r4
        L15d:
            boolean r10 = r0.f38945y
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r10)
            boolean r7 = kotlin.jvm.internal.l.c(r7, r10)
            if (r8 == 0) goto L17f
            m7.f r10 = r0.z1()
            int r11 = r8.f65116a
            int r10 = r10.f65116a
            if (r11 != r10) goto L17f
            m7.f r10 = r0.z1()
            boolean r8 = r8.f65118c
            boolean r10 = r10.f65118c
            if (r8 != r10) goto L17f
            r8 = r5
            goto L180
        L17f:
            r8 = 1
        L180:
            java.lang.String r10 = "recyclerView"
            java.lang.String r11 = "getViewLifecycleOwner(...)"
            if (r7 != 0) goto L3ac
            boolean r12 = r0.f38945y
            q8.tb r13 = r0.f38934d
            java.lang.String r14 = "mBinding"
            if (r13 == 0) goto L3a6
            r13.o0(r12)
            r13 = 24
            r15 = 1065353216(0x3f800000, float:1.0)
            if (r12 == 0) goto L23e
            com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView r12 = r0.f38936e
            if (r12 == 0) goto L238
            androidx.lifecycle.C r3 = r0.getViewLifecycleOwner()
            kotlin.jvm.internal.l.f(r3, r11)
            com.apple.android.music.viewmodel.FloatingElementsViewModel r16 = r0.getFloatingElementsViewModel()
            androidx.lifecycle.H r4 = r16.getContainerBottomGradientOverlayColor()
            com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.a.c(r12, r3, r4, r5, r13)
            q8.tb r3 = r0.f38934d
            if (r3 == 0) goto L232
            com.google.android.material.appbar.AppBarLayout r3 = r3.f73566b0
            r4 = 8
            r3.setVisibility(r4)
            q8.tb r3 = r0.f38934d
            if (r3 == 0) goto L22c
            com.google.android.material.appbar.AppBarLayout r3 = r3.f73566b0
            r3.setAlpha(r15)
            com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView r3 = r0.f38936e
            if (r3 == 0) goto L226
            android.view.ViewGroup$LayoutParams r3 = r3.getLayoutParams()
            boolean r4 = r3 instanceof androidx.coordinatorlayout.widget.CoordinatorLayout.f
            if (r4 == 0) goto L1d0
            androidx.coordinatorlayout.widget.CoordinatorLayout$f r3 = (androidx.coordinatorlayout.widget.CoordinatorLayout.f) r3
            goto L1d1
        L1d0:
            r3 = 0
        L1d1:
            if (r3 == 0) goto L1d7
            r4 = 0
            r3.b(r4)
        L1d7:
            q8.tb r3 = r0.f38934d
            if (r3 == 0) goto L220
            r3.p0(r5)
            q8.tb r3 = r0.f38934d
            if (r3 == 0) goto L21a
            q8.R1 r3 = r3.f73573i0
            androidx.constraintlayout.widget.ConstraintLayout r3 = r3.f70977X
            java.lang.String r4 = "collectionSearchViewContent"
            kotlin.jvm.internal.l.f(r3, r4)
            boolean r4 = r3.isLaidOut()
            if (r4 == 0) goto L209
            boolean r4 = r3.isLayoutRequested()
            if (r4 != 0) goto L209
            r3.getHeight()
            int r4 = r3.getHeight()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r12 = 2131363972(0x7f0a0884, float:1.8347768E38)
            r3.setTag(r12, r4)
            goto L211
        L209:
            com.apple.android.music.collection.mediaapi.fragment.W1 r4 = new com.apple.android.music.collection.mediaapi.fragment.W1
            r4.<init>()
            r3.addOnLayoutChangeListener(r4)
        L211:
            m7.f r3 = r0.z1()
            r0.w1(r3)
            goto L391
        L21a:
            kotlin.jvm.internal.l.m(r14)
            r17 = 0
            throw r17
        L220:
            r17 = 0
            kotlin.jvm.internal.l.m(r14)
            throw r17
        L226:
            r17 = 0
            kotlin.jvm.internal.l.m(r10)
            throw r17
        L22c:
            r17 = 0
            kotlin.jvm.internal.l.m(r14)
            throw r17
        L232:
            r17 = 0
            kotlin.jvm.internal.l.m(r14)
            throw r17
        L238:
            r17 = r4
            kotlin.jvm.internal.l.m(r10)
            throw r17
        L23e:
            boolean r3 = r0.isAddMusicMode()
            if (r3 != 0) goto L391
            androidx.fragment.app.t r3 = r0.getActivity()
            if (r3 == 0) goto L363
            androidx.fragment.app.t r3 = r0.getActivity()
            boolean r4 = r3 instanceof com.apple.android.music.common.activity.TopNavigationActivity
            if (r4 == 0) goto L255
            com.apple.android.music.common.activity.TopNavigationActivity r3 = (com.apple.android.music.common.activity.TopNavigationActivity) r3
            goto L256
        L255:
            r3 = 0
        L256:
            if (r3 == 0) goto L2ed
            r4 = 2131361956(0x7f0a00a4, float:1.8343679E38)
            android.view.View r12 = r3.findViewById(r4)
            if (r12 == 0) goto L29e
            int r12 = r12.getVisibility()
            if (r12 != 0) goto L29e
            android.view.View r3 = r3.findViewById(r4)
            if (r3 == 0) goto L29c
            int r4 = r3.getHeight()
            android.view.ViewGroup$LayoutParams r12 = r3.getLayoutParams()
            boolean r15 = r12 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r15 == 0) goto L27c
            android.view.ViewGroup$MarginLayoutParams r12 = (android.view.ViewGroup.MarginLayoutParams) r12
            goto L27d
        L27c:
            r12 = 0
        L27d:
            if (r12 == 0) goto L282
            int r12 = r12.topMargin
            goto L283
        L282:
            r12 = r5
        L283:
            int r4 = r4 + r12
            android.view.ViewGroup$LayoutParams r3 = r3.getLayoutParams()
            boolean r12 = r3 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r12 == 0) goto L28f
            android.view.ViewGroup$MarginLayoutParams r3 = (android.view.ViewGroup.MarginLayoutParams) r3
            goto L290
        L28f:
            r3 = 0
        L290:
            if (r3 == 0) goto L295
            int r3 = r3.bottomMargin
            goto L296
        L295:
            r3 = r5
        L296:
            int r4 = r4 + r3
            java.lang.Integer r3 = java.lang.Integer.valueOf(r4)
            goto L2e6
        L29c:
            r3 = 0
            goto L2e6
        L29e:
            r4 = 2131361952(0x7f0a00a0, float:1.834367E38)
            android.view.View r12 = r3.findViewById(r4)
            if (r12 == 0) goto L2e2
            int r12 = r12.getVisibility()
            if (r12 != 0) goto L2e2
            android.view.View r3 = r3.findViewById(r4)
            if (r3 == 0) goto L29c
            int r4 = r3.getHeight()
            android.view.ViewGroup$LayoutParams r12 = r3.getLayoutParams()
            boolean r15 = r12 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r15 == 0) goto L2c2
            android.view.ViewGroup$MarginLayoutParams r12 = (android.view.ViewGroup.MarginLayoutParams) r12
            goto L2c3
        L2c2:
            r12 = 0
        L2c3:
            if (r12 == 0) goto L2c8
            int r12 = r12.topMargin
            goto L2c9
        L2c8:
            r12 = r5
        L2c9:
            int r4 = r4 + r12
            android.view.ViewGroup$LayoutParams r3 = r3.getLayoutParams()
            boolean r12 = r3 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r12 == 0) goto L2d5
            android.view.ViewGroup$MarginLayoutParams r3 = (android.view.ViewGroup.MarginLayoutParams) r3
            goto L2d6
        L2d5:
            r3 = 0
        L2d6:
            if (r3 == 0) goto L2db
            int r3 = r3.bottomMargin
            goto L2dc
        L2db:
            r3 = r5
        L2dc:
            int r4 = r4 + r3
            java.lang.Integer r3 = java.lang.Integer.valueOf(r4)
            goto L2e6
        L2e2:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r5)
        L2e6:
            if (r3 == 0) goto L2ed
            int r3 = r3.intValue()
            goto L2ee
        L2ed:
            r3 = r5
        L2ee:
            com.apple.android.music.common.MainActivityViewModel r4 = r0.getMainViewModel()
            androidx.lifecycle.MutableLiveData r4 = r4.getLiveStatusBarHeight()
            java.lang.Object r4 = r4.getValue()
            java.lang.Integer r4 = (java.lang.Integer) r4
            if (r4 == 0) goto L32b
            int r4 = r4.intValue()
            q8.tb r12 = r0.f38934d
            if (r12 == 0) goto L325
            android.content.Context r15 = r0.getContext()
            int r15 = com.apple.android.music.utils.f1.d(r15)
            int r15 = r15 + r4
            int r15 = r15 + r3
            r12.p0(r15)
            android.content.Context r3 = r0.getContext()
            com.apple.android.music.utils.f1.d(r3)
            q8.tb r3 = r0.f38934d
            if (r3 == 0) goto L31f
            goto L33f
        L31f:
            kotlin.jvm.internal.l.m(r14)
            r17 = 0
            throw r17
        L325:
            r17 = 0
            kotlin.jvm.internal.l.m(r14)
            throw r17
        L32b:
            com.apple.android.music.common.MainActivityViewModel r4 = r0.getMainViewModel()
            androidx.lifecycle.MutableLiveData r4 = r4.getLiveStatusBarHeight()
            androidx.lifecycle.C r12 = r0.getViewLifecycleOwner()
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$setUberHeaderStyle$3$1 r15 = new com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$setUberHeaderStyle$3$1
            r15.<init>(r0, r3)
            r4.observe(r12, r15)
        L33f:
            com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView r3 = r0.f38936e
            if (r3 == 0) goto L35d
            androidx.lifecycle.C r4 = r0.getViewLifecycleOwner()
            kotlin.jvm.internal.l.f(r4, r11)
            com.apple.android.music.viewmodel.FloatingElementsViewModel r12 = r0.getFloatingElementsViewModel()
            androidx.lifecycle.H r12 = r12.getContainerBottomGradientOverlayColor()
            com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.a.c(r3, r4, r12, r5, r13)
            m7.f r3 = r0.z1()
            r0.w1(r3)
            goto L363
        L35d:
            kotlin.jvm.internal.l.m(r10)
            r17 = 0
            throw r17
        L363:
            q8.tb r3 = r0.f38934d
            if (r3 == 0) goto L3a0
            com.google.android.material.appbar.AppBarLayout r3 = r3.f73566b0
            r3.setVisibility(r5)
            q8.tb r3 = r0.f38934d
            if (r3 == 0) goto L39a
            com.google.android.material.appbar.AppBarLayout r3 = r3.f73566b0
            r4 = 1065353216(0x3f800000, float:1.0)
            r3.setAlpha(r4)
            com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView r3 = r0.f38936e
            if (r3 == 0) goto L394
            android.view.ViewGroup$LayoutParams r3 = r3.getLayoutParams()
            boolean r4 = r3 instanceof androidx.coordinatorlayout.widget.CoordinatorLayout.f
            if (r4 == 0) goto L386
            androidx.coordinatorlayout.widget.CoordinatorLayout$f r3 = (androidx.coordinatorlayout.widget.CoordinatorLayout.f) r3
            goto L387
        L386:
            r3 = 0
        L387:
            if (r3 == 0) goto L391
            com.google.android.material.appbar.AppBarLayout$ScrollingViewBehavior r4 = new com.google.android.material.appbar.AppBarLayout$ScrollingViewBehavior
            r4.<init>()
            r3.b(r4)
        L391:
            r17 = 0
            goto L3ac
        L394:
            kotlin.jvm.internal.l.m(r10)
            r17 = 0
            throw r17
        L39a:
            r17 = 0
            kotlin.jvm.internal.l.m(r14)
            throw r17
        L3a0:
            r17 = 0
            kotlin.jvm.internal.l.m(r14)
            throw r17
        L3a6:
            r17 = r4
            kotlin.jvm.internal.l.m(r14)
            throw r17
        L3ac:
            boolean r3 = r0.f38943k
            if (r3 != 0) goto L4ec
            if (r1 == 0) goto L3c2
            com.apple.android.music.playback.player.fastplayback.FastPlaybackCache r2 = W9.b.f24827a
            androidx.lifecycle.C r2 = r0.getViewLifecycleOwner()
            kotlin.jvm.internal.l.f(r2, r11)
            androidx.lifecycle.x r2 = E.a.g(r2)
            W9.b.b(r2, r1)
        L3c2:
            if (r1 == 0) goto L3c9
            java.lang.String r2 = r1.getId()
            goto L3ca
        L3c9:
            r2 = 0
        L3ca:
            r0.f38928a = r2
            com.apple.android.music.figarometrics.events.PageRenderEvent r2 = r0.metricsPageRenderEvent
            if (r2 == 0) goto L3db
            if (r1 == 0) goto L3d7
            java.lang.String r3 = r1.getId()
            goto L3d8
        L3d7:
            r3 = 0
        L3d8:
            r2.updatePageId(r3)
        L3db:
            if (r1 == 0) goto L3e8
            com.apple.android.music.mediaapi.models.internals.Attributes r2 = r1.getAttributes()
            if (r2 == 0) goto L3e8
            java.lang.String r2 = r2.getName()
            goto L3e9
        L3e8:
            r2 = 0
        L3e9:
            if (r2 == 0) goto L3f2
            java.lang.String r3 = "content"
            java.util.HashMap r2 = J3.B.b(r3, r2)
            goto L3f3
        L3f2:
            r2 = 0
        L3f3:
            r0.f38930b = r2
            com.apple.android.music.figarometrics.events.PageRenderEvent r3 = r0.metricsPageRenderEvent
            if (r3 == 0) goto L3fc
            r3.updatePageDetails(r2)
        L3fc:
            com.apple.android.music.figarometrics.events.PageRenderEvent r2 = r0.metricsPageRenderEvent
            if (r2 == 0) goto L419
            if (r1 == 0) goto L407
            java.lang.String r3 = r1.getId()
            goto L408
        L407:
            r3 = 0
        L408:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r7 = "Playlist_"
            r4.<init>(r7)
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            r2.updatePage(r3)
        L419:
            com.apple.android.music.metrics.b r2 = com.apple.android.music.metrics.b.INSTANCE
            r4 = 0
            com.apple.android.music.metrics.c.i(r0, r4)
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r2 = r0.f38940g
            if (r2 == 0) goto L4e6
            r2.requestModelBuild()
            boolean r2 = r0.E1()
            if (r2 == 0) goto L460
            com.apple.android.music.library.FastScroller r2 = r0.f38938f
            java.lang.String r3 = "fastScroller"
            if (r2 == 0) goto L45a
            com.apple.android.music.library.FastScroller$d r2 = r2.getScrollListener()
            if (r2 == 0) goto L457
            com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView r2 = r0.f38936e
            if (r2 == 0) goto L451
            com.apple.android.music.library.FastScroller r4 = r0.f38938f
            if (r4 == 0) goto L44b
            com.apple.android.music.library.FastScroller$d r3 = r4.getScrollListener()
            kotlin.jvm.internal.l.d(r3)
            r2.j(r3)
            goto L460
        L44b:
            kotlin.jvm.internal.l.m(r3)
            r17 = 0
            throw r17
        L451:
            r17 = 0
            kotlin.jvm.internal.l.m(r10)
            throw r17
        L457:
            r17 = 0
            goto L460
        L45a:
            r17 = 0
            kotlin.jvm.internal.l.m(r3)
            throw r17
        L460:
            if (r1 == 0) goto L467
            java.lang.String r2 = r1.getId()
            goto L468
        L467:
            r2 = 0
        L468:
            if (r2 == 0) goto L4c0
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r2 = r0.B1()
            com.apple.android.music.mediaapi.models.Playlist r2 = r2.getData()
            if (r2 == 0) goto L4c0
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r2 = r1.getLibraryAttributes()
            if (r2 == 0) goto L489
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r2 = r1.getLibraryAttributes()
            boolean r2 = r2 instanceof com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes
            if (r2 == 0) goto L489
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r2 = r0.B1()
            r2.observeUserPlaylistUpdate()
        L489:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r1.getLibraryAttributes()
            if (r1 == 0) goto L49d
            boolean r1 = r1.isSubscribed()
            r2 = 1
            if (r1 != r2) goto L49d
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r1 = r0.B1()
            r1.updatePlaylistIfNeeded()
        L49d:
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r1 = r0.B1()
            boolean r1 = r1.needSuggestedSongsPicker()
            if (r1 == 0) goto L4c3
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r1 = r0.B1()
            r1.getUserPlaylistSuggestions(r5, r5)
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r1 = r0.B1()
            androidx.lifecycle.H r1 = r1.getSuggestedTracksResult()
            androidx.lifecycle.C r2 = r0.getViewLifecycleOwner()
            com.apple.android.music.collection.mediaapi.fragment.d r3 = r0.f38929a0
            r1.observe(r2, r3)
            goto L4c3
        L4c0:
            r0.initLoadContent()
        L4c3:
            com.apple.android.music.figarometrics.events.PageRenderEvent r1 = r0.metricsPageRenderEvent
            if (r1 == 0) goto L4ce
            long r2 = java.lang.System.currentTimeMillis()
            r1.setPrimaryDataParseEndTime(r2)
        L4ce:
            r2 = 1
            r0.f38943k = r2
            com.apple.android.music.common.views.Loader r1 = r0.getLoader()
            boolean r1 = r1.isShown()
            if (r1 == 0) goto L4e2
            com.apple.android.music.common.views.Loader r1 = r0.getLoader()
            r1.b()
        L4e2:
            r0.invalidateOptionsMenu()
            goto L531
        L4e6:
            kotlin.jvm.internal.l.m(r6)
            r17 = 0
            throw r17
        L4ec:
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r1 = r0.B1()
            boolean r1 = r1.getForceCacheReload()
            if (r1 == 0) goto L512
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r1 = r0.f38940g
            if (r1 == 0) goto L50c
            r1.requestModelBuild()
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r1 = r0.B1()
            r1.setForceCacheReload(r5)
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r1 = r0.B1()
            r1.invalidateOptionsMenu()
            goto L531
        L50c:
            kotlin.jvm.internal.l.m(r6)
            r17 = 0
            throw r17
        L512:
            if (r2 != 0) goto L52a
            if (r7 != 0) goto L517
            goto L52a
        L517:
            if (r8 == 0) goto L531
            r0.z1()
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r1 = r0.f38940g
            if (r1 == 0) goto L524
            r1.requestForcedModelBuild()
            goto L531
        L524:
            kotlin.jvm.internal.l.m(r6)
            r17 = 0
            throw r17
        L52a:
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r1 = r0.f38940g
            if (r1 == 0) goto L59e
            r1.requestModelBuild()
        L531:
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r1 = r0.B1()
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r2 = r0.B1()
            com.apple.android.music.mediaapi.models.Playlist r2 = r2.getData()
            if (r2 == 0) goto L552
            java.util.Map r2 = r2.getRelationships()
            if (r2 == 0) goto L552
            java.lang.Object r2 = r2.get(r9)
            com.apple.android.music.mediaapi.models.internals.Relationship r2 = (com.apple.android.music.mediaapi.models.internals.Relationship) r2
            if (r2 == 0) goto L552
            java.util.Map r4 = r2.getIdsToIndex()
            goto L553
        L552:
            r4 = 0
        L553:
            r1.setIdsToIndex(r4)
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r1 = r0.B1()
            com.apple.android.music.mediaapi.models.Playlist r1 = r1.getData()
            if (r1 == 0) goto L580
            java.util.Map r1 = r1.getViews()
            if (r1 == 0) goto L580
            java.lang.String r2 = "collaborators"
            java.lang.Object r1 = r1.get(r2)
            com.apple.android.music.mediaapi.models.internals.Relationship r1 = (com.apple.android.music.mediaapi.models.internals.Relationship) r1
            if (r1 == 0) goto L580
            com.apple.android.music.mediaapi.models.internals.Meta r1 = r1.getMeta()
            if (r1 == 0) goto L580
            java.lang.Boolean r1 = r1.getHasPendingCollaborators()
            if (r1 == 0) goto L580
            boolean r5 = r1.booleanValue()
        L580:
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r1 = r0.B1()
            boolean r1 = r1.getHasPendingInvitees()
            if (r1 == r5) goto L594
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r1 = r0.B1()
            r1.setHasPendingInvitees(r5)
            r0.invalidateOptionsMenu()
        L594:
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r0 = r0.B1()
            r0.onPageDataSourceInitiated()
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return
        L59e:
            kotlin.jvm.internal.l.m(r6)
            r17 = 0
            throw r17
        L5a4:
            r17 = r4
            kotlin.jvm.internal.l.m(r6)
            throw r17
        L5aa:
            r17 = r4
            kotlin.jvm.internal.l.m(r6)
            throw r17
        L5b0:
            r17 = r4
            kotlin.jvm.internal.l.m(r6)
            throw r17
        L5b6:
            r17 = r4
            kotlin.jvm.internal.l.m(r6)
            throw r17
        L5bc:
            com.apple.android.music.common.views.Loader r2 = r0.getLoader()
            boolean r2 = r2.isShown()
            if (r2 == 0) goto L5cd
            com.apple.android.music.common.views.Loader r2 = r0.getLoader()
            r2.b()
        L5cd:
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r2 = r0.B1()
            java.lang.String r2 = r2.getUrl()
            boolean r2 = com.apple.android.music.collection.mediaapi.viewmodel.UtilsKt.b(r2)
            if (r2 == 0) goto L601
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r2 = r0.B1()
            java.util.Set r1 = r1.getSources()
            boolean r1 = r2.isPersonalMixError(r1)
            if (r1 == 0) goto L601
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r0 = r0.B1()
            androidx.lifecycle.MutableLiveData r0 = r0.getErrorLiveData()
            com.apple.android.music.collection.mediaapi.viewmodel.i r1 = new com.apple.android.music.collection.mediaapi.viewmodel.i
            com.apple.android.music.collection.mediaapi.viewmodel.h r2 = com.apple.android.music.collection.mediaapi.viewmodel.h.EMPTY_PERSONALMIX
            r1.<init>(r2)
            r0.postValue(r1)
            com.apple.android.music.mediaapi.models.Playlist r0 = new com.apple.android.music.mediaapi.models.Playlist
            r0.<init>()
            return
        L601:
            boolean r1 = r0.f38943k
            if (r1 != 0) goto L622
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r1 = r0.B1()
            r2 = 1
            r1.setForceCacheReload(r2)
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r0 = r0.B1()
            androidx.lifecycle.MutableLiveData r0 = r0.getErrorLiveData()
            com.apple.android.music.collection.mediaapi.viewmodel.i r1 = new com.apple.android.music.collection.mediaapi.viewmodel.i
            com.apple.android.music.collection.mediaapi.viewmodel.h r2 = com.apple.android.music.collection.mediaapi.viewmodel.h.GENERIC_ERROR_WITH_RETRY
            r1.<init>(r2)
            r0.postValue(r1)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return
        L622:
            C3.C0993k.e()
            return
    }

    public static kotlin.Unit s1(com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment r6, androidx.paging.T r7) {
            com.apple.android.music.figarometrics.events.PageRenderEvent r0 = r6.metricsPageRenderEvent
            if (r0 == 0) goto Lb
            long r1 = java.lang.System.currentTimeMillis()
            r0.setPrimaryDataParseStartTime(r1)
        Lb:
            com.apple.android.music.common.views.Loader r0 = r6.getLoader()
            boolean r0 = r0.isShown()
            if (r0 == 0) goto L1c
            com.apple.android.music.common.views.Loader r0 = r6.getLoader()
            r0.b()
        L1c:
            if (r7 == 0) goto L87
            boolean r0 = r7 instanceof androidx.paging.C2944q
            if (r0 != 0) goto L87
            androidx.fragment.app.t r0 = r6.getActivity()
            r1 = 0
            if (r0 == 0) goto L34
            android.view.Window r0 = r0.getWindow()
            if (r0 == 0) goto L34
            android.view.View r0 = r0.getDecorView()
            goto L35
        L34:
            r0 = r1
        L35:
            r2 = 8
            if (r0 == 0) goto L47
            java.util.WeakHashMap<android.view.View, x2.Q> r3 = p468x2.E.f82782a
            x2.V r0 = x2.E.e.a(r0)
            if (r0 != 0) goto L42
            goto L47
        L42:
            x2.V$k r0 = r0.f82818a
            r0.q(r2)
        L47:
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r0 = r6.f38940g
            java.lang.String r3 = "playlistPageController"
            if (r0 == 0) goto L83
            androidx.fragment.app.t r4 = r6.getActivity()
            if (r4 == 0) goto L5e
            android.view.Window r4 = r4.getWindow()
            if (r4 == 0) goto L5e
            android.view.View r4 = r4.getDecorView()
            goto L5f
        L5e:
            r4 = r1
        L5f:
            if (r4 == 0) goto L73
            java.util.WeakHashMap<android.view.View, x2.Q> r5 = p468x2.E.f82782a
            x2.V r4 = x2.E.e.a(r4)
            if (r4 != 0) goto L6a
            goto L73
        L6a:
            x2.V$k r4 = r4.f82818a
            n2.b r2 = r4.g(r2)
            int r2 = r2.f65673d
            goto L74
        L73:
            r2 = 0
        L74:
            r0.setSoftKeyboardVisibleHeight(r2)
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r6 = r6.f38940g
            if (r6 == 0) goto L7f
            r6.submitList(r7)
            goto L87
        L7f:
            kotlin.jvm.internal.l.m(r3)
            throw r1
        L83:
            kotlin.jvm.internal.l.m(r3)
            throw r1
        L87:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }

    public static p184ic.a t1(com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment r2) {
            ic.a r0 = new ic.a
            androidx.fragment.app.t r1 = r2.getActivity()
            com.apple.android.music.figarometrics.events.PageRenderEvent r2 = r2.metricsPageRenderEvent
            r0.<init>(r1, r2)
            return r0
    }

    public final p338q8.R1 A1() {
            r3 = this;
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r0 = r3.B1()
            com.apple.android.music.mediaapi.models.Playlist r0 = r0.getData()
            r1 = 0
            if (r0 == 0) goto L42
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r0 = r3.f38940g
            if (r0 == 0) goto L3c
            com.apple.android.music.collection.mediaapi.controller.b r0 = r0.getPlaylistPresenter()
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r2 = r3.B1()
            com.apple.android.music.mediaapi.models.Playlist r2 = r2.getData()
            kotlin.jvm.internal.l.d(r2)
            boolean r0 = r0.o(r2)
            java.lang.String r2 = "mBinding"
            if (r0 == 0) goto L31
            q8.tb r3 = r3.f38934d
            if (r3 == 0) goto L2d
            q8.R1 r3 = r3.f73573i0
            return r3
        L2d:
            kotlin.jvm.internal.l.m(r2)
            throw r1
        L31:
            q8.tb r3 = r3.f38934d
            if (r3 == 0) goto L38
            q8.R1 r3 = r3.f73569e0
            return r3
        L38:
            kotlin.jvm.internal.l.m(r2)
            throw r1
        L3c:
            java.lang.String r3 = "playlistPageController"
            kotlin.jvm.internal.l.m(r3)
            throw r1
        L42:
            return r1
    }

    public final com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel B1() {
            r0 = this;
            androidx.lifecycle.d0 r0 = r0.l
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r0 = (com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel) r0
            return r0
    }

    public final void C1() {
            r2 = this;
            android.view.View r2 = r2.f38932c
            if (r2 == 0) goto L20
            r0 = 8
            r2.setVisibility(r0)
            ja.T0 r2 = p202ja.T0.f60558a
            monitor-enter(r2)
            java.lang.Boolean r0 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L1d
            p202ja.T0.f60574r = r0     // Catch: java.lang.Throwable -> L1d
            kotlin.Unit r1 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r2)
            ja.E0 r2 = p202ja.T0.e()
            O2.e$a<java.lang.Boolean> r1 = p202ja.T0.f60562e
            r2.h(r1, r0)
            return
        L1d:
            r0 = move-exception
            monitor-exit(r2)
            throw r0
        L20:
            java.lang.String r2 = "collaborationToolbarTooltipViewLayout"
            kotlin.jvm.internal.l.m(r2)
            r2 = 0
            throw r2
    }

    public final void D1(p338q8.R1 r10) {
            r9 = this;
            r0 = 1
            com.apple.android.music.common.views.CustomTextView r1 = r10.f70978Y
            r2 = 8
            r1.setVisibility(r2)
            com.apple.android.music.common.views.CustomSearchView r1 = r10.f70981b0
            r2 = 0
            r1.setVisibility(r2)
            r1.setIconifiedByDefault(r2)
            r1.setIconified(r2)
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r3 = r9.f38940g
            java.lang.String r4 = "playlistPageController"
            r5 = 0
            if (r3 == 0) goto Ld6
            r3.setInSearchMode(r0)
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r3 = r9.f38940g
            if (r3 == 0) goto Ld2
            r3.requestModelBuild()
            android.view.View[] r3 = new android.view.View[r0]
            r3[r2] = r1
            java.util.ArrayList r3 = p042bi.o.v(r3)
            r4 = r2
        L2e:
            int r6 = r3.size()
            if (r4 >= r6) goto L78
            java.lang.Object r6 = r3.get(r4)
            android.view.View r6 = (android.view.View) r6
            android.view.ViewGroup$LayoutParams r7 = r6.getLayoutParams()
            boolean r8 = r7 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r8 == 0) goto L45
            android.view.ViewGroup$MarginLayoutParams r7 = (android.view.ViewGroup.MarginLayoutParams) r7
            goto L46
        L45:
            r7 = r5
        L46:
            if (r7 == 0) goto L4e
            r7.setMargins(r2, r2, r2, r2)
            r6.setLayoutParams(r7)
        L4e:
            r6.setPadding(r2, r2, r2, r2)
            boolean r7 = r6 instanceof android.view.ViewGroup
            if (r7 == 0) goto L76
            android.view.ViewGroup r6 = (android.view.ViewGroup) r6
            r7 = r2
        L58:
            int r8 = r6.getChildCount()
            if (r7 >= r8) goto L60
            r8 = r0
            goto L61
        L60:
            r8 = r2
        L61:
            if (r8 == 0) goto L76
            int r8 = r7 + 1
            android.view.View r7 = r6.getChildAt(r7)
            if (r7 == 0) goto L70
            r3.add(r7)
            r7 = r8
            goto L58
        L70:
            java.lang.IndexOutOfBoundsException r9 = new java.lang.IndexOutOfBoundsException
            r9.<init>()
            throw r9
        L76:
            int r4 = r4 + r0
            goto L2e
        L78:
            m7.f r0 = r9.z1()
            r9.w1(r0)
            com.apple.android.music.collection.mediaapi.fragment.K1 r0 = new com.apple.android.music.collection.mediaapi.fragment.K1
            r0.<init>(r10, r2, r9)
            r1.setOnQueryTextFocusChangeListener(r0)
            Hh.i r10 = r9.f38922U
            if (r10 == 0) goto L98
            boolean r10 = r10.e()
            if (r10 != 0) goto L98
            Hh.i r10 = r9.f38922U
            if (r10 == 0) goto L98
            Eh.b.a(r10)
        L98:
            Xh.b r10 = com.apple.android.music.search.f.a(r1)
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.MILLISECONDS
            Kh.r r10 = r10.n()
            zh.l r1 = p502yh.a.a()
            Kh.p r10 = r10.i(r1)
            r1 = 250(0xfa, double:1.235E-321)
            Kh.c r10 = r10.e(r1, r0)
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$d r0 = new com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$d
            r0.<init>(r9)
            zh.i r10 = r10.m(r0)
            Cg.a r0 = new Cg.a
            r1 = 5
            r0.<init>(r1)
            r10.getClass()
            Kh.q r1 = new Kh.q
            r1.<init>(r10, r0)
            Fh.a$e r10 = Fh.a.f4431d
            Fh.a$j r0 = Fh.a.f4432e
            Hh.i r10 = r1.j(r10, r0)
            r9.f38922U = r10
            return
        Ld2:
            kotlin.jvm.internal.l.m(r4)
            throw r5
        Ld6:
            kotlin.jvm.internal.l.m(r4)
            throw r5
    }

    public final boolean E1() {
            r4 = this;
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r0 = r4.B1()
            com.apple.android.music.mediaapi.models.Playlist r0 = r0.getData()
            r1 = 0
            r2 = 0
            if (r0 == 0) goto Lae
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r0 = r4.B1()
            com.apple.android.music.mediaapi.models.Playlist r0 = r0.getData()
            if (r0 == 0) goto L1b
            java.util.Map r0 = r0.getRelationships()
            goto L1c
        L1b:
            r0 = r2
        L1c:
            if (r0 == 0) goto Lae
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r0 = r4.B1()
            com.apple.android.music.mediaapi.models.Playlist r0 = r0.getData()
            java.lang.String r3 = "tracks"
            if (r0 == 0) goto L37
            java.util.Map r0 = r0.getRelationships()
            if (r0 == 0) goto L37
            java.lang.Object r0 = r0.get(r3)
            com.apple.android.music.mediaapi.models.internals.Relationship r0 = (com.apple.android.music.mediaapi.models.internals.Relationship) r0
            goto L38
        L37:
            r0 = r2
        L38:
            if (r0 == 0) goto Lae
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r0 = r4.B1()
            com.apple.android.music.mediaapi.models.Playlist r0 = r0.getData()
            if (r0 == 0) goto L57
            java.util.Map r0 = r0.getRelationships()
            if (r0 == 0) goto L57
            java.lang.Object r0 = r0.get(r3)
            com.apple.android.music.mediaapi.models.internals.Relationship r0 = (com.apple.android.music.mediaapi.models.internals.Relationship) r0
            if (r0 == 0) goto L57
            com.apple.android.music.mediaapi.models.MediaEntity[] r0 = r0.getEntities()
            goto L58
        L57:
            r0 = r2
        L58:
            if (r0 == 0) goto Lae
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r0 = r4.B1()
            com.apple.android.music.mediaapi.models.Playlist r0 = r0.getData()
            if (r0 == 0) goto L7e
            java.util.Map r0 = r0.getRelationships()
            if (r0 == 0) goto L7e
            java.lang.Object r0 = r0.get(r3)
            com.apple.android.music.mediaapi.models.internals.Relationship r0 = (com.apple.android.music.mediaapi.models.internals.Relationship) r0
            if (r0 == 0) goto L7e
            com.apple.android.music.mediaapi.models.MediaEntity[] r0 = r0.getEntities()
            if (r0 == 0) goto L7e
            int r0 = r0.length
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto L7f
        L7e:
            r0 = r2
        L7f:
            if (r0 == 0) goto Lae
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r0 = r4.B1()
            com.apple.android.music.mediaapi.models.Playlist r0 = r0.getData()
            if (r0 == 0) goto La5
            java.util.Map r0 = r0.getRelationships()
            if (r0 == 0) goto La5
            java.lang.Object r0 = r0.get(r3)
            com.apple.android.music.mediaapi.models.internals.Relationship r0 = (com.apple.android.music.mediaapi.models.internals.Relationship) r0
            if (r0 == 0) goto La5
            com.apple.android.music.mediaapi.models.MediaEntity[] r0 = r0.getEntities()
            if (r0 == 0) goto La5
            int r0 = r0.length
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto La6
        La5:
            r0 = r2
        La6:
            kotlin.jvm.internal.l.d(r0)
            int r0 = r0.intValue()
            goto Leb
        Lae:
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r0 = r4.B1()
            java.util.Map r0 = r0.getIdsToIndex()
            if (r0 == 0) goto Lea
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r0 = r4.B1()
            java.util.Map r0 = r0.getIdsToIndex()
            if (r0 == 0) goto Lcb
            int r0 = r0.size()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto Lcc
        Lcb:
            r0 = r2
        Lcc:
            if (r0 == 0) goto Lea
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r0 = r4.B1()
            java.util.Map r0 = r0.getIdsToIndex()
            if (r0 == 0) goto Le1
            int r0 = r0.size()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto Le2
        Le1:
            r0 = r2
        Le2:
            kotlin.jvm.internal.l.d(r0)
            int r0 = r0.intValue()
            goto Leb
        Lea:
            r0 = r1
        Leb:
            r3 = 25
            if (r0 <= r3) goto L105
            com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView r0 = r4.f38936e
            if (r0 == 0) goto Lff
            com.apple.android.music.library.FastScroller r4 = r4.f38938f
            if (r4 == 0) goto Lf9
            r4 = 1
            return r4
        Lf9:
            java.lang.String r4 = "fastScroller"
            kotlin.jvm.internal.l.m(r4)
            throw r2
        Lff:
            java.lang.String r4 = "recyclerView"
            kotlin.jvm.internal.l.m(r4)
            throw r2
        L105:
            return r1
    }

    public final boolean F1() {
            r0 = this;
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r0 = r0.f38940g
            if (r0 == 0) goto L15
            if (r0 == 0) goto Le
            boolean r0 = r0.isHeaderExpanded()
            if (r0 != 0) goto L15
            r0 = 1
            return r0
        Le:
            java.lang.String r0 = "playlistPageController"
            kotlin.jvm.internal.l.m(r0)
            r0 = 0
            throw r0
        L15:
            r0 = 0
            return r0
    }

    public final void G1(boolean r11) {
            r10 = this;
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r0 = r10.B1()
            android.os.Bundle r1 = r10.getArguments()
            r0.withArguments(r1)
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r0 = r10.B1()
            androidx.lifecycle.MutableLiveData r0 = r0.getPlaylistLoadLiveData()
            androidx.lifecycle.C r1 = r10.getViewLifecycleOwner()
            com.apple.android.music.collection.mediaapi.fragment.b r2 = r10.f38926Y
            r0.observe(r1, r2)
            com.apple.android.music.common.views.Loader r0 = r10.getLoader()
            boolean r0 = r0.isShown()
            if (r0 != 0) goto L2e
            com.apple.android.music.common.views.Loader r0 = r10.getLoader()
            r1 = 1
            r0.e(r1)
        L2e:
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r0 = r10.B1()
            androidx.lifecycle.MediatorLiveData r0 = r0.getResult()
            androidx.lifecycle.C r1 = r10.getViewLifecycleOwner()
            Sb.K1 r2 = new Sb.K1
            r3 = 4
            r2.<init>(r10, r3)
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$sam$androidx_lifecycle_Observer$0 r3 = new com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$sam$androidx_lifecycle_Observer$0
            r3.<init>(r2)
            r0.observe(r1, r3)
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r0 = r10.B1()
            androidx.lifecycle.MutableLiveData r0 = r0.getErrorLiveData()
            androidx.lifecycle.C r1 = r10.getViewLifecycleOwner()
            com.apple.android.music.collection.mediaapi.fragment.c r2 = r10.f38927Z
            r0.observe(r1, r2)
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r0 = r10.B1()
            androidx.lifecycle.MutableLiveData r0 = r0.getInvalidateOptionMenuLiveData()
            androidx.lifecycle.C r1 = r10.getViewLifecycleOwner()
            X8.u r2 = r10.f38933c0
            r0.observe(r1, r2)
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r0 = r10.B1()
            androidx.lifecycle.MediatorLiveData r0 = r0.getSearchBottomLoadingAnimationLiveData()
            androidx.lifecycle.C r1 = r10.getViewLifecycleOwner()
            com.apple.android.music.collection.mediaapi.fragment.e r2 = r10.f38931b0
            r0.observe(r1, r2)
            ai.t r0 = r10.f38935d0
            java.lang.Object r0 = r0.getValue()
            androidx.lifecycle.H r0 = (androidx.lifecycle.H) r0
            androidx.lifecycle.C r1 = r10.getViewLifecycleOwner()
            com.apple.android.music.collection.mediaapi.fragment.E1 r2 = r10.f38937e0
            r0.observe(r1, r2)
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r0 = r10.B1()
            androidx.lifecycle.MediatorLiveData r0 = r0.getSearchResultsMediatorLiveData()
            androidx.lifecycle.C r1 = r10.getViewLifecycleOwner()
            S.Z r2 = new S.Z
            r3 = 3
            r2.<init>(r3)
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$sam$androidx_lifecycle_Observer$0 r3 = new com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$sam$androidx_lifecycle_Observer$0
            r3.<init>(r2)
            r0.observe(r1, r3)
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r0 = r10.B1()
            androidx.lifecycle.H r0 = r0.getCollabUpsellLiveData()
            androidx.lifecycle.C r1 = r10.getViewLifecycleOwner()
            com.apple.android.music.collection.mediaapi.fragment.L1 r2 = r10.f38939f0
            r0.observe(r1, r2)
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r3 = r10.B1()
            r6 = 0
            r7 = 0
            r4 = 0
            r8 = 13
            r9 = 0
            r5 = r11
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.getPlaylistData$default(r3, r4, r5, r6, r7, r8, r9)
            return
    }

    public final void H1(com.apple.android.music.collection.mediaapi.viewmodel.f r4) {
            r3 = this;
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r0 = r3.B1()
            com.apple.android.music.mediaapi.models.Playlist r0 = r0.getData()
            if (r0 != 0) goto L12
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r3 = r3.B1()
            r3.getUrl()
            return
        L12:
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r0 = r3.B1()
            r0.getUrl()
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r0 = r3.B1()
            com.apple.android.music.mediaapi.models.Playlist r0 = r0.getData()
            if (r0 == 0) goto L26
            r0.getId()
        L26:
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r0 = r3.B1()
            com.apple.android.music.mediaapi.models.Playlist r0 = r0.getData()
            if (r0 == 0) goto L33
            r0.getPersistentId()
        L33:
            Nj.J0 r0 = r3.f38921T
            r1 = 0
            if (r0 == 0) goto L3b
            r0.a(r1)
        L3b:
            androidx.lifecycle.C r0 = r3.getViewLifecycleOwner()
            java.lang.String r2 = "getViewLifecycleOwner(...)"
            kotlin.jvm.internal.l.f(r0, r2)
            androidx.lifecycle.x r0 = E.a.g(r0)
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$k r2 = new com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$k
            r2.<init>(r3, r4, r1)
            r4 = 3
            Nj.J0 r4 = Nj.C1699g.c(r0, r1, r1, r2, r4)
            r3.f38921T = r4
            return
    }

    public final void I1() {
            r9 = this;
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 == 0) goto Lb
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            r0.isReady()
        Lb:
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 == 0) goto L16
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            r0.r()
        L16:
            boolean r0 = A.b.g()
            if (r0 == 0) goto La9
            Qb.a r0 = Qb.a.f15781a
            r0.getClass()
            boolean r0 = Qb.a.h()
            if (r0 != 0) goto L29
            goto La9
        L29:
            boolean r0 = Qb.a.h()
            r1 = 1
            if (r0 == 0) goto L4e
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 == 0) goto L3f
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            boolean r0 = r0.isReady()
            if (r0 != r1) goto L3f
            goto L4e
        L3f:
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r0 = r9.B1()
            com.apple.android.music.collection.mediaapi.viewmodel.i r1 = new com.apple.android.music.collection.mediaapi.viewmodel.i
            com.apple.android.music.collection.mediaapi.viewmodel.h r2 = com.apple.android.music.collection.mediaapi.viewmodel.h.TRACKACTION_ML_NOT_READY
            r1.<init>(r2)
            r0.postError(r1)
            goto Lb7
        L4e:
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r0 = r9.B1()
            com.apple.android.music.mediaapi.models.Playlist r0 = r0.getData()
            r2 = 0
            if (r0 == 0) goto L5e
            java.lang.Long r0 = r0.getPersistentId()
            goto L5f
        L5e:
            r0 = r2
        L5f:
            if (r0 == 0) goto La3
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r0 = r9.B1()
            com.apple.android.music.mediaapi.models.Playlist r0 = r0.getData()
            if (r0 == 0) goto La3
            boolean r0 = r0.isCollaborated()
            if (r0 != r1) goto La3
            android.os.Bundle r5 = new android.os.Bundle
            r5.<init>()
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r0 = r9.B1()
            com.apple.android.music.mediaapi.models.Playlist r0 = r0.getData()
            if (r0 == 0) goto L94
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r0 = r9.B1()
            com.apple.android.music.mediaapi.models.Playlist r0 = r0.getData()
            if (r0 == 0) goto L8f
            r1 = 0
            com.apple.android.music.model.CollectionItemView r2 = r0.toCollectionItemView(r2, r1)
        L8f:
            java.lang.String r0 = "collection_item_view"
            r5.putSerializable(r0, r2)
        L94:
            O4.w r3 = E1.M.g(r9)
            r4 = 2131363660(0x7f0a074c, float:1.8347135E38)
            r8 = 12
            r6 = 0
            r7 = 0
            M9.p.p(r3, r4, r5, r6, r7, r8)
            goto Lb7
        La3:
            com.apple.android.music.collection.mediaapi.viewmodel.f r0 = com.apple.android.music.collection.mediaapi.viewmodel.f.INVITATION_UPSELL
            r9.H1(r0)
            goto Lb7
        La9:
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r0 = r9.B1()
            com.apple.android.music.collection.mediaapi.viewmodel.i r1 = new com.apple.android.music.collection.mediaapi.viewmodel.i
            com.apple.android.music.collection.mediaapi.viewmodel.h r2 = com.apple.android.music.collection.mediaapi.viewmodel.h.TRACKACTION_SHOW_UPSELL
            r1.<init>(r2)
            r0.postError(r1)
        Lb7:
            boolean r0 = p202ja.T0.c()
            if (r0 != 0) goto Lc0
            r9.C1()
        Lc0:
            return
    }

    public final void J1() {
            r1 = this;
            boolean r0 = r1.isFragmentFinishing()
            if (r0 != 0) goto Ld
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r1 = r1.B1()
            r1.refreshData()
        Ld:
            return
    }

    public final void K1(long r3, boolean r5) {
            r2 = this;
            android.os.Bundle r0 = r2.getArguments()
            if (r0 == 0) goto L1b
            java.lang.String r1 = "medialibrary_pid"
            r0.putLong(r1, r3)
            java.lang.String r1 = "adamId"
            r0.remove(r1)
            java.lang.String r1 = "url"
            r0.remove(r1)
            java.lang.String r1 = "cloudUId"
            r0.remove(r1)
            goto L1c
        L1b:
            r0 = 0
        L1c:
            r2.setArguments(r0)
            if (r5 != 0) goto L45
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r5 = r2.B1()
            com.apple.android.music.mediaapi.models.Playlist r5 = r5.getData()
            if (r5 == 0) goto L44
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r5 = r2.B1()
            com.apple.android.music.mediaapi.models.Playlist r5 = r5.getData()
            if (r5 == 0) goto L45
            java.lang.Long r5 = r5.getPersistentId()
            if (r5 != 0) goto L3c
            goto L45
        L3c:
            long r0 = r5.longValue()
            int r3 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r3 != 0) goto L45
        L44:
            return
        L45:
            r3 = 1
            r2.G1(r3)
            return
    }

    public final void L1() {
            r1 = this;
            boolean r0 = r1.isFragmentFinishing()
            if (r0 != 0) goto Le
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r1 = r1.B1()
            r0 = 0
            r1.reloadData(r0)
        Le:
            return
    }

    public final void M1() {
            r3 = this;
            b8.c r0 = r3.f38944x
            if (r0 == 0) goto L62
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r0 = r3.B1()
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.getItemPreviewed()
            if (r0 == 0) goto L62
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r0 = r3.B1()
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.getItemPreviewed()
            if (r0 == 0) goto L23
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r0.getAttributes()
            if (r0 == 0) goto L23
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r0.setPreviewPlaying(r1)
        L23:
            b8.c r0 = r3.f38944x
            r1 = 0
            if (r0 == 0) goto L5c
            com.apple.android.music.playback.controller.SimpleMediaPlayerController r2 = r0.f35390b
            r2.stop()
            r0.c()
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r0 = r3.B1()
            r0.setItemPreviewed(r1)
            boolean r0 = r3.isAddMusicMode()
            if (r0 == 0) goto L4d
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r0 = r3.B1()
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r1 = r3.B1()
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r1.getItemPreviewed()
            r0.updateItemInViewModel(r1)
            goto L54
        L4d:
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r0 = r3.B1()
            r0.updateCollectionPageExtraSection()
        L54:
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r3 = r3.B1()
            r3.refreshData()
            return
        L5c:
            java.lang.String r3 = "previewPlayer"
            kotlin.jvm.internal.l.m(r3)
            throw r1
        L62:
            return
    }

    public final boolean O1() {
            r5 = this;
            boolean r0 = p202ja.T0.c()
            boolean r1 = A.b.g()
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L19
            Qb.a r1 = Qb.a.f15781a
            r1.getClass()
            boolean r1 = Qb.a.j()
            if (r1 == 0) goto L19
            r1 = r3
            goto L1a
        L19:
            r1 = r2
        L1a:
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r4 = r5.B1()
            boolean r4 = r4.getExistCollaborationPlaylists()
            if (r0 != 0) goto L2f
            if (r1 == 0) goto L2f
            boolean r0 = r5.isAddMusicMode()
            if (r0 != 0) goto L2f
            if (r4 != 0) goto L2f
            r2 = r3
        L2f:
            r5.isAddMusicMode()
            return r2
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final boolean adapterAllowsExternalRefresh() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final boolean canLoadContent() {
            r3 = this;
            android.content.Context r0 = r3.getContext()
            if (r0 != 0) goto L7
            goto L64
        L7:
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r1 = r3.f38940g
            if (r1 != 0) goto L1e
            lb.a r0 = Oc.c.h()
            mb.a r0 = r0.f()
            android.content.Context r3 = r3.getContext()
            mb.b r0 = (p262mb.b) r0
            boolean r3 = r0.h(r3)
            return r3
        L1e:
            lb.a r1 = Oc.c.h()
            mb.a r1 = r1.f()
            mb.b r1 = (p262mb.b) r1
            boolean r0 = r1.h(r0)
            if (r0 != 0) goto L6e
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r0 = r3.f38940g
            r1 = 0
            java.lang.String r2 = "playlistPageController"
            if (r0 == 0) goto L6a
            com.apple.android.music.mediaapi.models.Playlist r0 = r0.getPlaylist()
            if (r0 == 0) goto L41
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r0 = r0.getLibraryAttributes()
            if (r0 != 0) goto L5d
        L41:
            com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes r0 = new com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r3 = r3.f38940g
            if (r3 == 0) goto L66
            com.apple.android.music.mediaapi.models.Playlist r3 = r3.getPlaylist()
            if (r3 == 0) goto L58
            java.lang.Long r3 = r3.getPersistentId()
            if (r3 == 0) goto L58
            long r1 = r3.longValue()
            goto L5a
        L58:
            r1 = 0
        L5a:
            r0.<init>(r1)
        L5d:
            boolean r3 = r0.isDownloaded()
            if (r3 == 0) goto L64
            goto L6e
        L64:
            r3 = 0
            return r3
        L66:
            kotlin.jvm.internal.l.m(r2)
            throw r1
        L6a:
            kotlin.jvm.internal.l.m(r2)
            throw r1
        L6e:
            r3 = 1
            return r3
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p160h8.b
    public final com.apple.android.music.common.I0.b getCallback() {
            r0 = this;
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPage() {
            r1 = this;
            java.lang.String r0 = r1.getMetricPageId()
            if (r0 == 0) goto Ld
            java.lang.String r1 = "Playlist_"
            java.lang.String r1 = r1.concat(r0)
            return r1
        Ld:
            java.lang.String r1 = super.getMetricPage()
            return r1
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.util.HashMap<java.lang.String, java.lang.Object> getMetricPageDetails() {
            r1 = this;
            java.util.HashMap<java.lang.String, java.lang.Object> r0 = r1.f38930b
            if (r0 != 0) goto L9
            java.util.HashMap r1 = super.getMetricPageDetails()
            return r1
        L9:
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageId() {
            r6 = this;
            android.os.Bundle r0 = r6.getArguments()
            r1 = 0
            if (r0 == 0) goto Le
            java.lang.String r2 = "intent_key_favorite_songs_playlist"
            boolean r0 = r0.getBoolean(r2, r1)
            goto Lf
        Le:
            r0 = r1
        Lf:
            android.view.View r2 = r6.getView()
            r3 = 1
            if (r2 == 0) goto L38
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r2 = r6.B1()
            com.apple.android.music.mediaapi.models.Playlist r2 = r2.getData()
            if (r2 == 0) goto L38
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r2 = r6.B1()
            com.apple.android.music.mediaapi.models.Playlist r2 = r2.getData()
            if (r2 == 0) goto L38
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r2 = r2.getLibraryAttributes()
            if (r2 == 0) goto L38
            boolean r2 = r2.isPublic()
            if (r2 != r3) goto L38
            r2 = r3
            goto L39
        L38:
            r2 = r1
        L39:
            android.os.Bundle r4 = r6.getArguments()
            if (r4 == 0) goto L46
            java.lang.String r5 = "intent_key_is_playlist_public"
            boolean r4 = r4.getBoolean(r5, r1)
            goto L47
        L46:
            r4 = r1
        L47:
            r2 = r2 | r4
            r4 = 0
            java.lang.String r5 = "adamId"
            if (r0 == 0) goto L62
            if (r2 == 0) goto L5f
            android.os.Bundle r0 = r6.getArguments()
            if (r0 == 0) goto L59
            java.lang.String r4 = r0.getString(r5)
        L59:
            if (r4 != 0) goto L5e
            java.lang.String r6 = r6.f38928a
            return r6
        L5e:
            return r4
        L5f:
            java.lang.String r6 = "FavoriteSongs"
            return r6
        L62:
            android.os.Bundle r0 = r6.getArguments()
            if (r0 == 0) goto L6e
            java.lang.String r1 = "launchMode"
            int r1 = r0.getInt(r1)
        L6e:
            if (r1 != r3) goto L73
            java.lang.String r6 = "LibraryPlaylist"
            return r6
        L73:
            android.os.Bundle r0 = r6.getArguments()
            if (r0 == 0) goto L7d
            java.lang.String r4 = r0.getString(r5)
        L7d:
            if (r4 != 0) goto L82
            java.lang.String r6 = r6.f38928a
            return r6
        L82:
            return r4
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageType() {
            r0 = this;
            java.lang.String r0 = "Playlist"
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final int getOptionsMenuLayout() {
            r1 = this;
            android.os.Bundle r1 = r1.getArguments()
            if (r1 == 0) goto Lf
            boolean r1 = com.apple.android.music.collection.fragment.DialogHostFragmentKt.c(r1)
            r0 = 1
            if (r1 != r0) goto Lf
            r1 = 0
            return r1
        Lf:
            r1 = 2131689473(0x7f0f0001, float:1.9007962E38)
            return r1
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p160h8.b
    public final androidx.recyclerview.widget.RecyclerView getRecyclerView() {
            r0 = this;
            com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView r0 = r0.f38936e
            if (r0 == 0) goto L5
            return r0
        L5:
            java.lang.String r0 = "recyclerView"
            kotlin.jvm.internal.l.m(r0)
            r0 = 0
            throw r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p160h8.b
    public final java.util.List<p160h8.a> getTitleScrollListenerViewBundles() {
            r0 = this;
            ai.t r0 = r0.f38924W
            java.lang.Object r0 = r0.getValue()
            java.util.List r0 = (java.util.List) r0
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final boolean isAddMusicMode() {
            r1 = this;
            boolean r0 = super.isAddMusicMode()
            if (r0 == 0) goto L14
            android.os.Bundle r1 = r1.getArguments()
            if (r1 == 0) goto L14
            boolean r1 = com.apple.android.music.collection.fragment.DialogHostFragmentKt.c(r1)
            r0 = 1
            if (r1 != r0) goto L14
            return r0
        L14:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final boolean isMetricImpressionEnabled() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // com.apple.android.music.collection.mediaapi.controller.PlaylistPageController.InterfaceC3259b
    public final void k0() {
            r3 = this;
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r0 = r3.B1()
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.getItemPreviewed()
            if (r0 == 0) goto L3a
            b8.c r0 = r3.f38944x
            r1 = 0
            if (r0 == 0) goto L34
            com.apple.android.music.playback.controller.SimpleMediaPlayerController r2 = r0.f35390b
            r2.stop()
            r0.c()
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r0 = r3.B1()
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.getItemPreviewed()
            if (r0 == 0) goto L2c
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r0.getAttributes()
            if (r0 == 0) goto L2c
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            r0.setPreviewPlaying(r2)
        L2c:
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r0 = r3.B1()
            r0.setItemPreviewed(r1)
            goto L3a
        L34:
            java.lang.String r3 = "previewPlayer"
            kotlin.jvm.internal.l.m(r3)
            throw r1
        L3a:
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r3 = r3.B1()
            r0 = 0
            r1 = 1
            r3.getUserPlaylistSuggestions(r0, r1)
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void observeChangesForNavigationFragment() {
            r3 = this;
            super.observeChangesForNavigationFragment()
            com.apple.android.music.viewmodel.a r0 = r3.getActivityLevelAttributesReaderInterface()
            boolean r1 = r0 instanceof com.apple.android.music.viewmodel.d
            if (r1 == 0) goto Le
            com.apple.android.music.viewmodel.d r0 = (com.apple.android.music.viewmodel.d) r0
            goto Lf
        Le:
            r0 = 0
        Lf:
            if (r0 == 0) goto L1f
            androidx.lifecycle.C r1 = r3.getViewLifecycleOwner()
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$observeChangesForNavigationFragment$1 r2 = new com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$observeChangesForNavigationFragment$1
            r2.<init>(r3, r1)
            r1 = 56
            r0.observeEvent(r1, r2)
        L1f:
            com.apple.android.music.viewmodel.d r0 = r3.observeChangesFromActivity
            if (r0 == 0) goto L31
            androidx.lifecycle.C r1 = r3.getViewLifecycleOwner()
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$observeChangesForNavigationFragment$2 r2 = new com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$observeChangesForNavigationFragment$2
            r2.<init>(r3, r1)
            r1 = 63
            r0.observeEvent(r1, r2)
        L31:
            com.apple.android.music.viewmodel.d r0 = r3.observeChangesFromActivity
            if (r0 == 0) goto L43
            androidx.lifecycle.C r1 = r3.getViewLifecycleOwner()
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$observeChangesForNavigationFragment$3 r2 = new com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$observeChangesForNavigationFragment$3
            r2.<init>(r3, r1)
            r3 = 80
            r0.observeEvent(r3, r2)
        L43:
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    @p020ai.InterfaceC2824d
    public final void onActivityCreated(android.os.Bundle r12) {
            r11 = this;
            super.onActivityCreated(r12)
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r0 = r11.B1()
            int r2 = p258m7.f.f65148k
            m7.f r2 = m7.f.a.d()
            r0.updateColorScheme(r2)
            b8.c r0 = new b8.c
            androidx.fragment.app.t r2 = r11.requireActivity()
            java.lang.String r7 = "requireActivity(...)"
            kotlin.jvm.internal.l.f(r2, r7)
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$m r3 = r11.f38925X
            r0.<init>(r2, r3)
            r11.f38944x = r0
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r2 = r11.B1()
            androidx.lifecycle.C r3 = r11.getViewLifecycleOwner()
            boolean r4 = r11.isAddMusicMode()
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r0 = r11.B1()
            J9.a r5 = r0.getPlaylistSession()
            b8.c r6 = r11.f38944x
            r8 = 0
            if (r6 == 0) goto L20c
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$e r0 = new com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$e
            r1 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r11.f38941h = r0
            q8.tb r2 = r11.f38934d
            java.lang.String r9 = "mBinding"
            if (r2 == 0) goto L208
            q8.R1 r3 = r2.f73569e0
            android.view.View r3 = r3.f30564d
            r0.f66874f = r3
            if (r2 == 0) goto L204
            q8.R1 r3 = r2.f73573i0
            android.view.View r3 = r3.f30564d
            r0.f66875g = r3
            if (r2 == 0) goto L200
            androidx.coordinatorlayout.widget.CoordinatorLayout r2 = r2.f73570f0
            r0.f66876h = r2
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r2 = r11.B1()
            com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData r2 = r2.getSuggestionsDataImpressions()
            r0.f66877i = r2
            r11.getPlaylistSession()
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r0 = new com.apple.android.music.collection.mediaapi.controller.PlaylistPageController
            androidx.fragment.app.t r2 = r11.requireActivity()
            kotlin.jvm.internal.l.f(r2, r7)
            r3 = r2
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$e r2 = r11.f38941h
            if (r2 == 0) goto L1fa
            com.apple.android.music.collection.mediaapi.controller.b r4 = new com.apple.android.music.collection.mediaapi.controller.b
            android.content.Context r5 = r11.requireContext()
            java.lang.String r6 = "requireContext(...)"
            kotlin.jvm.internal.l.f(r5, r6)
            boolean r6 = r11.isAddMusicMode()
            boolean r7 = r11.isDownloadedMusicMode()
            J9.a r10 = r11.getPlaylistSession()
            if (r10 == 0) goto L9a
            boolean r10 = r10.C()
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r10)
            goto L9b
        L9a:
            r10 = r8
        L9b:
            r4.<init>(r5, r6, r7, r10)
            com.apple.android.music.viewmodel.FloatingElementsViewModel r5 = r11.getFloatingElementsViewModel()
            android.os.Bundle r6 = r11.getArguments()
            r1 = r3
            r3 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r11.f38940g = r0
            android.os.Bundle r0 = r11.getArguments()
            r2 = 0
            if (r0 == 0) goto Lbb
            java.lang.String r3 = "intent_key_fragments_to_pop"
            int r0 = r0.getInt(r3, r2)
            goto Lbc
        Lbb:
            r0 = r2
        Lbc:
            r11.numOfFragmentsToPop = r0
            com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView r0 = r11.f38936e
            java.lang.String r3 = "recyclerView"
            if (r0 == 0) goto L1f6
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r4 = r11.f38940g
            java.lang.String r5 = "playlistPageController"
            if (r4 == 0) goto L1f2
            com.airbnb.epoxy.s r4 = r4.getAdapter()
            r0.setAdapter(r4)
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r0 = r11.B1()
            boolean r4 = r11.isAddMusicMode()
            r0.setAddMusicMode(r4)
            boolean r0 = r11.isAddMusicMode()
            if (r0 != 0) goto L1c1
            android.graphics.drawable.Drawable r0 = Ia.d.f7557a
            com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView r0 = r11.f38936e
            if (r0 == 0) goto L1bd
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r3 = r11.f38940g
            if (r3 == 0) goto L1b9
            Ia.d.a.b(r0, r3)
            q8.tb r0 = r11.f38934d
            if (r0 == 0) goto L1b5
            q8.R1 r0 = r0.f73569e0
            android.widget.FrameLayout r0 = r0.f70980a0
            java.lang.String r3 = "maskingParent"
            kotlin.jvm.internal.l.f(r0, r3)
            boolean r3 = r0.isLaidOut()
            if (r3 == 0) goto L14d
            boolean r3 = r0.isLayoutRequested()
            if (r3 != 0) goto L14d
            q8.tb r3 = r11.f38934d
            if (r3 == 0) goto L149
            int r4 = r0.getHeight()
            android.view.ViewGroup$LayoutParams r5 = r0.getLayoutParams()
            boolean r6 = r5 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r6 == 0) goto L11b
            android.view.ViewGroup$MarginLayoutParams r5 = (android.view.ViewGroup.MarginLayoutParams) r5
            goto L11c
        L11b:
            r5 = r8
        L11c:
            if (r5 == 0) goto L121
            int r5 = r5.topMargin
            goto L122
        L121:
            r5 = r2
        L122:
            int r4 = r4 + r5
            android.view.ViewGroup$LayoutParams r0 = r0.getLayoutParams()
            boolean r5 = r0 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r5 == 0) goto L12e
            android.view.ViewGroup$MarginLayoutParams r0 = (android.view.ViewGroup.MarginLayoutParams) r0
            goto L12f
        L12e:
            r0 = r8
        L12f:
            if (r0 == 0) goto L134
            int r0 = r0.bottomMargin
            goto L135
        L134:
            r0 = r2
        L135:
            int r4 = r4 + r0
            com.google.android.material.appbar.CollapsingToolbarLayout r0 = r3.f73565a0
            r0.setMinimumHeight(r4)
            q8.tb r0 = r11.f38934d
            if (r0 == 0) goto L145
            com.google.android.material.appbar.CollapsingToolbarLayout r0 = r0.f73565a0
            r0.getMinimumHeight()
            goto L155
        L145:
            kotlin.jvm.internal.l.m(r9)
            throw r8
        L149:
            kotlin.jvm.internal.l.m(r9)
            throw r8
        L14d:
            com.apple.android.music.collection.mediaapi.fragment.O1 r3 = new com.apple.android.music.collection.mediaapi.fragment.O1
            r3.<init>(r11)
            r0.addOnLayoutChangeListener(r3)
        L155:
            q8.tb r0 = r11.f38934d
            if (r0 == 0) goto L1b1
            java.lang.String r3 = "collapsingSearchAppBar"
            com.google.android.material.appbar.AppBarLayout r0 = r0.f73566b0
            kotlin.jvm.internal.l.f(r0, r3)
            N1(r0, r2)
            androidx.lifecycle.C r0 = r11.getViewLifecycleOwner()
            java.lang.String r3 = "getViewLifecycleOwner(...)"
            kotlin.jvm.internal.l.f(r0, r3)
            androidx.lifecycle.x r0 = E.a.g(r0)
            com.apple.android.music.collection.mediaapi.fragment.P1 r4 = new com.apple.android.music.collection.mediaapi.fragment.P1
            r4.<init>(r11, r8)
            r5 = 3
            Nj.J0 r0 = Nj.C1699g.c(r0, r8, r8, r4, r5)
            bb.a r4 = new bb.a
            r6 = 2
            r4.<init>(r11, r6)
            r0.G(r4)
            if (r12 == 0) goto L18c
            java.lang.String r0 = "IS_IN_SEARCH_FILTER_MODE"
            boolean r0 = r12.getBoolean(r0)
            goto L18d
        L18c:
            r0 = r2
        L18d:
            boolean r4 = r11.f38919M
            if (r0 != 0) goto L193
            if (r4 == 0) goto L1c1
        L193:
            androidx.lifecycle.C r0 = r11.getViewLifecycleOwner()
            kotlin.jvm.internal.l.f(r0, r3)
            androidx.lifecycle.x r0 = E.a.g(r0)
            com.apple.android.music.collection.mediaapi.fragment.R1 r3 = new com.apple.android.music.collection.mediaapi.fragment.R1
            r3.<init>(r11, r8)
            Nj.J0 r0 = Nj.C1699g.c(r0, r8, r8, r3, r5)
            K.a0 r3 = new K.a0
            r4 = 7
            r3.<init>(r4)
            r0.G(r3)
            goto L1c1
        L1b1:
            kotlin.jvm.internal.l.m(r9)
            throw r8
        L1b5:
            kotlin.jvm.internal.l.m(r9)
            throw r8
        L1b9:
            kotlin.jvm.internal.l.m(r5)
            throw r8
        L1bd:
            kotlin.jvm.internal.l.m(r3)
            throw r8
        L1c1:
            android.content.Context r0 = r11.getContext()
            boolean r0 = r0 instanceof com.apple.android.music.common.activity.BaseActivity
            if (r0 == 0) goto L1db
            java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
            android.content.Context r3 = r11.getContext()
            java.lang.String r4 = "null cannot be cast to non-null type com.apple.android.music.common.activity.BaseActivity"
            kotlin.jvm.internal.l.e(r3, r4)
            com.apple.android.music.common.activity.BaseActivity r3 = (com.apple.android.music.common.activity.BaseActivity) r3
            t8.e r3 = r3.f41165q0
            r0.<init>(r3)
        L1db:
            r11.G1(r2)
            boolean r0 = p202ja.T0.c()
            boolean r2 = r11.isAddMusicMode()
            if (r2 != 0) goto L1f1
            if (r0 != 0) goto L1f1
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r0 = r11.B1()
            r0.checkForCollaborationPlaylistsInMediaLibrary()
        L1f1:
            return
        L1f2:
            kotlin.jvm.internal.l.m(r5)
            throw r8
        L1f6:
            kotlin.jvm.internal.l.m(r3)
            throw r8
        L1fa:
            java.lang.String r0 = "playlistCallback"
            kotlin.jvm.internal.l.m(r0)
            throw r8
        L200:
            kotlin.jvm.internal.l.m(r9)
            throw r8
        L204:
            kotlin.jvm.internal.l.m(r9)
            throw r8
        L208:
            kotlin.jvm.internal.l.m(r9)
            throw r8
        L20c:
            java.lang.String r0 = "previewPlayer"
            kotlin.jvm.internal.l.m(r0)
            throw r8
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onAddToLibraryFailedMLEvent(com.apple.android.music.medialibrary.events.AddToLibraryFailedMLEvent r2) {
            r1 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.collection.mediaapi.fragment.B r1 = r1.y1()
            r1.c(r2)
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onAddToLibrarySuccessMLEvent(com.apple.android.music.medialibrary.events.AddToLibrarySuccessMLEvent r2) {
            r1 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.collection.mediaapi.fragment.B r1 = r1.y1()
            r1.d(r2)
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a
    public final boolean onBackPressed() {
            r22 = this;
            r0 = r22
            r1 = 1
            r2 = 2
            q8.R1 r3 = r0.A1()
            r4 = 0
            if (r3 == 0) goto L14
            com.apple.android.music.common.views.CustomSearchView r3 = r3.f70981b0
            if (r3 == 0) goto L14
            java.lang.String r5 = ""
            r3.s(r5, r4)
        L14:
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r3 = r0.B1()
            r3.resetPlaylistSearchMode()
            r0.J1()
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r3 = r0.B1()
            boolean r3 = r3.needSuggestedSongsPicker()
            if (r3 == 0) goto L2f
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r3 = r0.B1()
            r3.saveSuggestedItemsImpressions()
        L2f:
            q8.tb r3 = r0.f38934d
            r5 = 0
            java.lang.String r6 = "mBinding"
            if (r3 == 0) goto L28f
            q8.R1 r3 = r3.f73573i0
            android.view.View r3 = r3.f30564d
            java.lang.String r7 = "getRoot(...)"
            kotlin.jvm.internal.l.f(r3, r7)
            q8.tb r7 = r0.f38934d
            if (r7 == 0) goto L28b
            q8.R1 r7 = r7.f73573i0
            androidx.constraintlayout.widget.ConstraintLayout r7 = r7.f70977X
            java.lang.String r8 = "collectionSearchViewContent"
            kotlin.jvm.internal.l.f(r7, r8)
            kotlin.jvm.internal.F r8 = new kotlin.jvm.internal.F
            r8.<init>()
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r9 = r0.f38940g
            java.lang.String r10 = "playlistPageController"
            if (r9 == 0) goto L287
            boolean r9 = r9.isHeaderBound()
            boolean r11 = r0.F1()
            int r12 = r3.getVisibility()
            java.lang.String r13 = "recyclerView"
            r14 = 0
            if (r12 != 0) goto L107
            float r12 = r7.getTranslationY()
            int r12 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r12 != 0) goto L107
            android.animation.ObjectAnimator r12 = r0.f38918L
            if (r12 == 0) goto L7c
            boolean r12 = r12.isStarted()
            if (r12 != r1) goto L7c
            goto L107
        L7c:
            r12 = 2131363972(0x7f0a0884, float:1.8347768E38)
            java.lang.Object r7 = r7.getTag(r12)
            boolean r12 = r7 instanceof java.lang.Integer
            if (r12 == 0) goto L8a
            java.lang.Integer r7 = (java.lang.Integer) r7
            goto L8b
        L8a:
            r7 = r5
        L8b:
            if (r7 == 0) goto L9a
            int r7 = r7.intValue()
            if (r11 == 0) goto L95
            if (r9 != 0) goto L9a
        L95:
            android.animation.ObjectAnimator r7 = r0.u1(r7, r4)
            goto L9b
        L9a:
            r7 = r5
        L9b:
            if (r11 == 0) goto Lf6
            if (r9 == 0) goto Lbf
            androidx.recyclerview.widget.t r12 = new androidx.recyclerview.widget.t
            android.content.Context r14 = r0.getContext()
            r12.<init>(r14)
            r12.f33290a = r4
            com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView r14 = r0.f38936e
            if (r14 == 0) goto Lbb
            androidx.recyclerview.widget.RecyclerView$n r14 = r14.getLayoutManager()
            if (r14 == 0) goto Lb7
            r14.S0(r12)
        Lb7:
            r3.setBackgroundColor(r4)
            goto Lbf
        Lbb:
            kotlin.jvm.internal.l.m(r13)
            throw r5
        Lbf:
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r15 = r0.f38940g
            if (r15 == 0) goto Lf2
            r17 = 0
            r19 = 0
            r16 = 1
            r20 = 6
            r21 = 0
            android.animation.Animator r12 = com.apple.android.music.collection.mediaapi.controller.PlaylistPageController.animateHeader$default(r15, r16, r17, r19, r20, r21)
            Q9.f r14 = new Q9.f
            r14.<init>(r3, r2)
            if (r12 == 0) goto Le1
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$f r3 = new com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$f
            r3.<init>(r14)
            r12.addListener(r3)
            goto Lf6
        Le1:
            if (r7 == 0) goto Lec
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$h r3 = new com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$h
            r3.<init>(r14)
            r7.addListener(r3)
            goto Lf6
        Lec:
            r14.invoke()
            kotlin.Unit r3 = kotlin.Unit.f62964a
            goto Lf6
        Lf2:
            kotlin.jvm.internal.l.m(r10)
            throw r5
        Lf6:
            if (r11 == 0) goto L103
            q8.tb r3 = r0.f38934d
            if (r3 == 0) goto Lff
            q8.R1 r3 = r3.f73573i0
            goto L104
        Lff:
            kotlin.jvm.internal.l.m(r6)
            throw r5
        L103:
            r3 = r5
        L104:
            r8.f62969a = r3
            goto L108
        L107:
            r7 = r5
        L108:
            q8.tb r3 = r0.f38934d
            if (r3 == 0) goto L283
            com.google.android.material.appbar.AppBarLayout r3 = r3.f73566b0
            java.lang.String r12 = "collapsingSearchAppBar"
            kotlin.jvm.internal.l.f(r3, r12)
            int r3 = r3.getVisibility()
            if (r3 != 0) goto L266
            q8.tb r3 = r0.f38934d
            if (r3 == 0) goto L262
            com.google.android.material.appbar.AppBarLayout r3 = r3.f73566b0
            kotlin.jvm.internal.l.f(r3, r12)
            android.view.ViewGroup$LayoutParams r3 = r3.getLayoutParams()
            boolean r12 = r3 instanceof androidx.coordinatorlayout.widget.CoordinatorLayout.f
            if (r12 == 0) goto L12d
            androidx.coordinatorlayout.widget.CoordinatorLayout$f r3 = (androidx.coordinatorlayout.widget.CoordinatorLayout.f) r3
            goto L12e
        L12d:
            r3 = r5
        L12e:
            if (r3 == 0) goto L133
            androidx.coordinatorlayout.widget.CoordinatorLayout$c r3 = r3.f30459a
            goto L134
        L133:
            r3 = r5
        L134:
            boolean r12 = r3 instanceof com.google.android.material.appbar.AppBarLayout.Behavior
            if (r12 == 0) goto L13b
            com.google.android.material.appbar.AppBarLayout$Behavior r3 = (com.google.android.material.appbar.AppBarLayout.Behavior) r3
            goto L13c
        L13b:
            r3 = r5
        L13c:
            if (r3 == 0) goto L266
            int r3 = r3.x()
            if (r3 != 0) goto L266
            q8.tb r3 = r0.f38934d
            if (r3 == 0) goto L25e
            com.google.android.material.appbar.CollapsingToolbarLayout r3 = r3.f73565a0
            java.lang.String r12 = "collapseLayout"
            kotlin.jvm.internal.l.f(r3, r12)
            android.view.ViewGroup$LayoutParams r12 = r3.getLayoutParams()
            if (r12 == 0) goto L256
            com.google.android.material.appbar.AppBarLayout$e r12 = (com.google.android.material.appbar.AppBarLayout.e) r12
            int r14 = r12.f54257a
            r14 = r14 & (-3)
            r12.f54257a = r14
            r3.setLayoutParams(r12)
            if (r11 == 0) goto L164
            if (r9 != 0) goto L180
        L164:
            q8.tb r3 = r0.f38934d
            if (r3 == 0) goto L252
            com.google.android.material.appbar.AppBarLayout r3 = r3.f73566b0
            r3.f(r4, r9, r1)
            Hh.i r3 = r0.f38922U
            if (r3 == 0) goto L180
            boolean r3 = r3.e()
            if (r3 != 0) goto L180
            Hh.i r3 = r0.f38922U
            if (r3 == 0) goto L17e
            Eh.b.a(r3)
        L17e:
            r0.f38922U = r5
        L180:
            if (r11 == 0) goto L242
            if (r9 == 0) goto L1a1
            androidx.recyclerview.widget.t r3 = new androidx.recyclerview.widget.t
            android.content.Context r9 = r0.getContext()
            r3.<init>(r9)
            r3.f33290a = r4
            com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView r4 = r0.f38936e
            if (r4 == 0) goto L19d
            androidx.recyclerview.widget.RecyclerView$n r4 = r4.getLayoutManager()
            if (r4 == 0) goto L1ca
            r4.S0(r3)
            goto L1ca
        L19d:
            kotlin.jvm.internal.l.m(r13)
            throw r5
        L1a1:
            float[] r3 = new float[r2]
            r3 = {x0294: FILL_ARRAY_DATA , data: [0, 1065353216} // fill-array
            android.animation.ValueAnimator r3 = android.animation.ValueAnimator.ofFloat(r3)
            r12 = 250(0xfa, double:1.235E-321)
            r3.setDuration(r12)
            o3.b r4 = new o3.b
            r4.<init>()
            r3.setInterpolator(r4)
            com.apple.android.music.collection.mediaapi.fragment.F1 r4 = new com.apple.android.music.collection.mediaapi.fragment.F1
            r4.<init>(r0)
            r3.addUpdateListener(r4)
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$i r4 = new com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$i
            r4.<init>(r0)
            r3.addListener(r4)
            r3.start()
        L1ca:
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r12 = r0.f38940g
            if (r12 == 0) goto L23e
            r14 = 0
            r16 = 0
            r13 = 1
            r17 = 6
            r18 = 0
            android.animation.Animator r3 = com.apple.android.music.collection.mediaapi.controller.PlaylistPageController.animateHeader$default(r12, r13, r14, r16, r17, r18)
            android.content.Context r4 = r0.getContext()
            int r4 = com.apple.android.music.utils.f1.d(r4)
            q8.tb r9 = r0.f38934d
            if (r9 == 0) goto L23a
            q8.R1 r9 = r9.f73569e0
            androidx.constraintlayout.widget.ConstraintLayout r9 = r9.f70977X
            int r9 = r9.getHeight()
            int r9 = r4 - r9
            int r9 = r9 / r2
            q8.tb r2 = r0.f38934d
            if (r2 == 0) goto L236
            androidx.coordinatorlayout.widget.CoordinatorLayout r2 = r2.f73570f0
            int r2 = r2.getPaddingTop()
            int r4 = r4 + r2
            int r4 = r4 - r9
            q8.tb r9 = r0.f38934d
            if (r9 == 0) goto L232
            int[] r2 = new int[]{r2, r4}
            androidx.coordinatorlayout.widget.CoordinatorLayout r4 = r9.f73570f0
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$a r9 = com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment.f38916g0
            android.animation.ObjectAnimator r2 = android.animation.ObjectAnimator.ofInt(r4, r9, r2)
            if (r3 == 0) goto L215
            long r3 = r3.getDuration()
            goto L217
        L215:
            r3 = 0
        L217:
            r2.setDuration(r3)
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$e r3 = com.apple.android.music.collection.mediaapi.controller.PlaylistPageController.Companion
            r3.getClass()
            android.view.animation.PathInterpolator r3 = com.apple.android.music.collection.mediaapi.controller.PlaylistPageController.access$getHEADER_ANIMATION_INTERPOLATOR$cp()
            r2.setInterpolator(r3)
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$j r3 = new com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$j
            r3.<init>(r0)
            r2.addListener(r3)
            r2.start()
            goto L242
        L232:
            kotlin.jvm.internal.l.m(r6)
            throw r5
        L236:
            kotlin.jvm.internal.l.m(r6)
            throw r5
        L23a:
            kotlin.jvm.internal.l.m(r6)
            throw r5
        L23e:
            kotlin.jvm.internal.l.m(r10)
            throw r5
        L242:
            if (r11 == 0) goto L24f
            q8.tb r2 = r0.f38934d
            if (r2 == 0) goto L24b
            q8.R1 r5 = r2.f73569e0
            goto L24f
        L24b:
            kotlin.jvm.internal.l.m(r6)
            throw r5
        L24f:
            r8.f62969a = r5
            goto L266
        L252:
            kotlin.jvm.internal.l.m(r6)
            throw r5
        L256:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "null cannot be cast to non-null type com.google.android.material.appbar.AppBarLayout.LayoutParams"
            r0.<init>(r1)
            throw r0
        L25e:
            kotlin.jvm.internal.l.m(r6)
            throw r5
        L262:
            kotlin.jvm.internal.l.m(r6)
            throw r5
        L266:
            b9.i r2 = new b9.i
            r2.<init>(r8, r1, r0)
            if (r7 == 0) goto L276
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$g r3 = new com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$g
            r3.<init>(r2)
            r7.addListener(r3)
            goto L279
        L276:
            r2.invoke()
        L279:
            T r2 = r8.f62969a
            if (r2 != 0) goto L282
            boolean r0 = super.onBackPressed()
            return r0
        L282:
            return r1
        L283:
            kotlin.jvm.internal.l.m(r6)
            throw r5
        L287:
            kotlin.jvm.internal.l.m(r10)
            throw r5
        L28b:
            kotlin.jvm.internal.l.m(r6)
            throw r5
        L28f:
            kotlin.jvm.internal.l.m(r6)
            throw r5
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onBottomSheetCollapsed() {
            r0 = this;
            super.onBottomSheetCollapsed()
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r0 = r0.f38940g
            if (r0 == 0) goto Lb
            r0.restartMotion()
            return
        Lb:
            java.lang.String r0 = "playlistPageController"
            kotlin.jvm.internal.l.m(r0)
            r0 = 0
            throw r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onBottomSheetExpanded() {
            r3 = this;
            super.onBottomSheetExpanded()
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r0 = r3.f38940g
            r1 = 0
            if (r0 == 0) goto L2c
            r0.pauseMotion()
            q8.tb r0 = r3.f38934d
            java.lang.String r2 = "mBinding"
            if (r0 == 0) goto L28
            q8.R1 r0 = r0.f73569e0
            com.apple.android.music.common.views.CustomSearchView r0 = r0.f70981b0
            r0.clearFocus()
            q8.tb r3 = r3.f38934d
            if (r3 == 0) goto L24
            q8.R1 r3 = r3.f73573i0
            com.apple.android.music.common.views.CustomSearchView r3 = r3.f70981b0
            r3.clearFocus()
            return
        L24:
            kotlin.jvm.internal.l.m(r2)
            throw r1
        L28:
            kotlin.jvm.internal.l.m(r2)
            throw r1
        L2c:
            java.lang.String r3 = "playlistPageController"
            kotlin.jvm.internal.l.m(r3)
            throw r1
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(android.os.Bundle r2) {
            r1 = this;
            super.onCreate(r2)
            com.apple.android.music.figarometrics.events.PageRenderEvent r0 = new com.apple.android.music.figarometrics.events.PageRenderEvent
            r0.<init>(r1)
            r1.metricsPageRenderEvent = r0
            if (r2 != 0) goto L13
            long r1 = java.lang.System.currentTimeMillis()
            r0.setPageRequestTime(r1)
        L13:
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final android.view.View onCreateView(android.view.LayoutInflater r7, android.view.ViewGroup r8, android.os.Bundle r9) {
            r6 = this;
            r0 = 1
            java.lang.String r1 = "inflater"
            kotlin.jvm.internal.l.g(r7, r1)
            super.onCreateView(r7, r8, r9)
            java.lang.String r9 = "playlist_detail"
            r6.pushPlayActivityFeatureName(r9)
            q8.W2 r9 = androidx.databinding.g.f30585b
            r1 = 2131559602(0x7f0d04b2, float:1.8744553E38)
            r2 = 0
            androidx.databinding.ViewDataBinding r7 = androidx.databinding.g.d(r7, r1, r8, r2, r9)
            q8.tb r7 = (p338q8.AbstractC6131tb) r7
            r6.f38934d = r7
            r8 = 0
            java.lang.String r9 = "mBinding"
            if (r7 == 0) goto L1e3
            androidx.lifecycle.C r1 = r6.getViewLifecycleOwner()
            r7.g0(r1)
            q8.tb r7 = r6.f38934d
            if (r7 == 0) goto L1df
            com.apple.android.music.common.MainActivityViewModel r1 = r6.getMainViewModel()
            androidx.lifecycle.MutableLiveData r1 = r1.getLiveStatusBarHeight()
            r7.q0(r1)
            q8.tb r7 = r6.f38934d
            if (r7 == 0) goto L1db
            android.view.View r1 = r7.f30564d
            boolean r3 = r1 instanceof android.view.ViewGroup
            if (r3 == 0) goto L44
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
            goto L45
        L44:
            r1 = r8
        L45:
            r6.rootView = r1
            com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView r7 = r7.f73572h0
            r6.f38936e = r7
            boolean r7 = r6.isAddMusicMode()
            if (r7 != 0) goto L71
            q8.tb r7 = r6.f38934d
            if (r7 == 0) goto L6d
            p1.i1$c r1 = p1.i1.c.f67935a
            androidx.compose.ui.platform.ComposeView r7 = r7.f73568d0
            r7.setViewCompositionStrategy(r1)
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$l r1 = new com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$l
            r1.<init>(r6)
            H0.h r3 = new H0.h
            r4 = -757836113(0xffffffffd2d456af, float:-4.559937E11)
            r3.<init>(r4, r1, r0)
            r7.setContent(r3)
            goto L71
        L6d:
            kotlin.jvm.internal.l.m(r9)
            throw r8
        L71:
            r6.setDisplayOfflineBanner(r2)
            q8.tb r7 = r6.f38934d
            if (r7 == 0) goto L1d7
            q8.T0 r1 = r7.f73564Z
            android.view.View r1 = r1.f30564d
            r6.f38932c = r1
            com.apple.android.music.library.FastScroller r7 = r7.f73567c0
            r6.f38938f = r7
            java.lang.String r1 = "fastScroller"
            if (r7 == 0) goto L1d3
            com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView r3 = r6.f38936e
            java.lang.String r4 = "recyclerView"
            if (r3 == 0) goto L1cf
            r7.setRecyclerView(r3)
            com.apple.android.music.library.FastScroller r7 = r6.f38938f
            if (r7 == 0) goto L1cb
            com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView r3 = r6.f38936e
            if (r3 == 0) goto L1c7
            com.apple.android.music.library.FastScroller$d r5 = new com.apple.android.music.library.FastScroller$d
            r5.<init>(r3, r7)
            int r3 = r7.getHeight()
            if (r3 == 0) goto La8
            int r3 = r7.getHeight()
            r5.f43658c = r3
        La8:
            r7.setScrollListener(r5)
            boolean r7 = r6.isAddMusicMode()
            if (r7 != 0) goto L143
            com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView r7 = r6.f38936e
            if (r7 == 0) goto L13f
            r7.getContext()
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$setupSearchFilterListeners$1 r2 = new com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$setupSearchFilterListeners$1
            r2.<init>(r6)
            r7.setLayoutManager(r2)
            com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView r7 = r6.f38936e
            if (r7 == 0) goto L13b
            com.apple.android.music.collection.mediaapi.fragment.X1 r2 = new com.apple.android.music.collection.mediaapi.fragment.X1
            r2.<init>(r6)
            r7.j(r2)
            com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView r7 = r6.f38936e
            if (r7 == 0) goto L137
            com.apple.android.music.collection.mediaapi.fragment.Y1 r2 = new com.apple.android.music.collection.mediaapi.fragment.Y1
            r2.<init>(r6)
            r7.setOnFlingListener(r2)
            com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView r7 = r6.f38936e
            if (r7 == 0) goto L133
            com.apple.android.music.collection.mediaapi.fragment.Z1 r2 = new com.apple.android.music.collection.mediaapi.fragment.Z1
            r2.<init>(r6)
            r7.i(r2)
            q8.tb r7 = r6.f38934d
            if (r7 == 0) goto L12f
            com.apple.android.music.collection.mediaapi.fragment.G1 r2 = new com.apple.android.music.collection.mediaapi.fragment.G1
            r2.<init>(r6)
            com.google.android.material.appbar.AppBarLayout r7 = r7.f73566b0
            r7.a(r2)
            q8.tb r7 = r6.f38934d
            if (r7 == 0) goto L12b
            q8.R1 r7 = r7.f73569e0
            android.widget.ImageView r2 = r7.f70979Z
            com.apple.android.music.collection.mediaapi.fragment.H1 r3 = new com.apple.android.music.collection.mediaapi.fragment.H1
            r3.<init>(r6, r7)
            r2.setOnClickListener(r3)
            X8.F r2 = new X8.F
            r2.<init>(r6, r0, r7)
            com.apple.android.music.common.views.CustomTextView r7 = r7.f70978Y
            r7.setOnClickListener(r2)
            q8.tb r7 = r6.f38934d
            if (r7 == 0) goto L127
            q8.R1 r7 = r7.f73573i0
            android.widget.ImageView r2 = r7.f70979Z
            com.apple.android.music.collection.mediaapi.fragment.I1 r3 = new com.apple.android.music.collection.mediaapi.fragment.I1
            r3.<init>(r6, r7)
            r2.setOnClickListener(r3)
            bb.d r2 = new bb.d
            r2.<init>(r6, r0)
            com.apple.android.music.common.views.CustomTextView r7 = r7.f70978Y
            r7.setOnClickListener(r2)
            goto L160
        L127:
            kotlin.jvm.internal.l.m(r9)
            throw r8
        L12b:
            kotlin.jvm.internal.l.m(r9)
            throw r8
        L12f:
            kotlin.jvm.internal.l.m(r9)
            throw r8
        L133:
            kotlin.jvm.internal.l.m(r4)
            throw r8
        L137:
            kotlin.jvm.internal.l.m(r4)
            throw r8
        L13b:
            kotlin.jvm.internal.l.m(r4)
            throw r8
        L13f:
            kotlin.jvm.internal.l.m(r4)
            throw r8
        L143:
            com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView r7 = r6.f38936e
            if (r7 == 0) goto L1c3
            androidx.recyclerview.widget.LinearLayoutManager r3 = new androidx.recyclerview.widget.LinearLayoutManager
            r7.getContext()
            r3.<init>(r0)
            r7.setLayoutManager(r3)
            q8.tb r7 = r6.f38934d
            if (r7 == 0) goto L1bf
            com.google.android.material.appbar.AppBarLayout r7 = r7.f73566b0
            java.lang.String r0 = "collapsingSearchAppBar"
            kotlin.jvm.internal.l.f(r7, r0)
            N1(r7, r2)
        L160:
            q8.tb r7 = r6.f38934d
            if (r7 == 0) goto L1bb
            G4.A r9 = new G4.A
            r0 = 6
            r9.<init>(r0)
            java.util.WeakHashMap<android.view.View, x2.Q> r0 = p468x2.E.f82782a
            com.google.android.material.appbar.CollapsingToolbarLayout r7 = r7.f73565a0
            x2.E.d.m(r7, r9)
            com.airbnb.epoxy.M r7 = new com.airbnb.epoxy.M
            r7.<init>()
            com.apple.android.music.library.FastScroller r9 = r6.f38938f
            if (r9 == 0) goto L1b7
            r9.bringToFront()
            com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView r9 = r6.f38936e
            if (r9 == 0) goto L1b3
            r7.a(r9)
            androidx.fragment.app.G r7 = r6.getParentFragmentManager()
            androidx.lifecycle.C r8 = r6.getViewLifecycleOwner()
            G8.v r9 = new G8.v
            r9.<init>(r6)
            java.lang.String r0 = "managecollabkey"
            r7.h0(r0, r8, r9)
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r7 = r6.B1()
            androidx.lifecycle.H r7 = r7.getPlClonedMutableLiveData()
            androidx.lifecycle.C r8 = r6.getViewLifecycleOwner()
            D0.g r9 = new D0.g
            r0 = 3
            r9.<init>(r6, r0)
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$sam$androidx_lifecycle_Observer$0 r0 = new com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$sam$androidx_lifecycle_Observer$0
            r0.<init>(r9)
            r7.observe(r8, r0)
            android.view.ViewGroup r6 = r6.rootView
            return r6
        L1b3:
            kotlin.jvm.internal.l.m(r4)
            throw r8
        L1b7:
            kotlin.jvm.internal.l.m(r1)
            throw r8
        L1bb:
            kotlin.jvm.internal.l.m(r9)
            throw r8
        L1bf:
            kotlin.jvm.internal.l.m(r9)
            throw r8
        L1c3:
            kotlin.jvm.internal.l.m(r4)
            throw r8
        L1c7:
            kotlin.jvm.internal.l.m(r4)
            throw r8
        L1cb:
            kotlin.jvm.internal.l.m(r1)
            throw r8
        L1cf:
            kotlin.jvm.internal.l.m(r4)
            throw r8
        L1d3:
            kotlin.jvm.internal.l.m(r1)
            throw r8
        L1d7:
            kotlin.jvm.internal.l.m(r9)
            throw r8
        L1db:
            kotlin.jvm.internal.l.m(r9)
            throw r8
        L1df:
            kotlin.jvm.internal.l.m(r9)
            throw r8
        L1e3:
            kotlin.jvm.internal.l.m(r9)
            throw r8
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroyView() {
            r3 = this;
            super.onDestroyView()
            r0 = 0
            r3.f38943k = r0
            boolean r0 = r3.F1()
            r3.f38919M = r0
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r0 = r3.B1()
            int r1 = p258m7.f.f65148k
            m7.f r1 = m7.f.a.d()
            r0.updateColorScheme(r1)
            Hh.i r0 = r3.f38922U
            r1 = 0
            if (r0 == 0) goto L2d
            boolean r0 = r0.e()
            if (r0 != 0) goto L2d
            Hh.i r0 = r3.f38922U
            if (r0 == 0) goto L2b
            Eh.b.a(r0)
        L2b:
            r3.f38922U = r1
        L2d:
            b8.c r0 = r3.f38944x
            if (r0 == 0) goto L47
            com.apple.android.music.playback.controller.SimpleMediaPlayerController r2 = r0.f35390b
            r2.stop()
            r0.c()
            b8.c r3 = r3.f38944x
            if (r3 == 0) goto L41
            r3.b()
            return
        L41:
            java.lang.String r3 = "previewPlayer"
            kotlin.jvm.internal.l.m(r3)
            throw r1
        L47:
            return
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void onDownloadServiceProgressAvailableEvent(com.apple.android.music.download.events.DownloadServiceProgressAvailableEvent r2) {
            r1 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.l.g(r2, r0)
            super.onDownloadServiceProgressAvailableEvent(r2)
            Dh.b r2 = r2.a()     // Catch: java.lang.Exception -> L1a
            if (r2 == 0) goto L1e
            com.apple.android.music.collection.mediaapi.fragment.B r1 = r1.y1()     // Catch: java.lang.Exception -> L1a
            com.apple.android.music.collection.mediaapi.fragment.z r1 = r1.f38662c     // Catch: java.lang.Exception -> L1a
            java.lang.Boolean r0 = java.lang.Boolean.TRUE     // Catch: java.lang.Exception -> L1a
            r2.a(r0, r1)     // Catch: java.lang.Exception -> L1a
            return
        L1a:
            r1 = move-exception
            r1.getMessage()
        L1e:
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    @p020ai.InterfaceC2824d
    public final boolean onOptionsItemSelected(android.view.MenuItem r11) {
            r10 = this;
            java.lang.String r0 = "item"
            kotlin.jvm.internal.l.g(r11, r0)
            int r0 = r11.getItemId()
            java.lang.String r1 = "playlistPageController"
            r2 = 1
            r3 = 0
            switch(r0) {
                case 16908332: goto L99;
                case 2131363695: goto L91;
                case 2131363698: goto L8d;
                case 2131364299: goto L43;
                default: goto L10;
            }
        L10:
            boolean r0 = r11.isEnabled()
            if (r0 == 0) goto L3e
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r0 = r10.B1()
            com.apple.android.music.mediaapi.models.Playlist r0 = r0.getData()
            if (r0 == 0) goto L3e
            r11.getItemId()
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r4 = r10.f38940g
            if (r4 == 0) goto L3a
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r10 = r10.B1()
            com.apple.android.music.mediaapi.models.Playlist r5 = r10.getData()
            int r6 = r11.getItemId()
            r8 = 4
            r9 = 0
            r7 = 0
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController.onOptionSelectedToolbar$default(r4, r5, r6, r7, r8, r9)
            return r2
        L3a:
            kotlin.jvm.internal.l.m(r1)
            throw r3
        L3e:
            boolean r10 = super.onOptionsItemSelected(r11)
            return r10
        L43:
            boolean r0 = r11.isEnabled()
            if (r0 == 0) goto L88
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r0 = r10.B1()
            com.apple.android.music.mediaapi.models.Playlist r0 = r0.getData()
            if (r0 == 0) goto L88
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r11 = r10.B1()
            com.apple.android.music.mediaapi.models.Playlist r11 = r11.getData()
            if (r11 == 0) goto L63
            r0 = 0
            com.apple.android.music.model.CollectionItemView r11 = r11.toCollectionItemView(r3, r0)
            goto L64
        L63:
            r11 = r3
        L64:
            if (r11 == 0) goto L87
            r0 = 2132019631(0x7f1409af, float:1.9677602E38)
            java.lang.String r0 = r10.getString(r0)
            java.lang.String r4 = "getString(...)"
            kotlin.jvm.internal.l.f(r0, r4)
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r4 = r10.f38940g
            if (r4 == 0) goto L83
            android.content.Context r10 = r10.requireContext()
            java.lang.String r1 = "requireContext(...)"
            kotlin.jvm.internal.l.f(r10, r1)
            r4.shareItem(r10, r11, r0)
            goto L87
        L83:
            kotlin.jvm.internal.l.m(r1)
            throw r3
        L87:
            return r2
        L88:
            boolean r10 = super.onOptionsItemSelected(r11)
            return r10
        L8d:
            r10.popUntilAddMusicFragment()
            return r2
        L91:
            r10.I1()
            boolean r10 = super.onOptionsItemSelected(r11)
            return r10
        L99:
            boolean r10 = super.onOptionsItemSelected(r11)
            return r10
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onPause() {
            r0 = this;
            super.onPause()
            r0.M1()
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveFromLibraryFailedMLEvent(com.apple.android.music.medialibrary.events.RemoveFromLibraryFailedMLEvent r2) {
            r1 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.collection.mediaapi.fragment.B r1 = r1.y1()
            r1.e(r2)
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveFromLibrarySuccessMLEvent(com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent r2) {
            r1 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.collection.mediaapi.fragment.B r1 = r1.y1()
            r1.f(r2)
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveItemFromPlaylistSuccessMLEvent(com.apple.android.music.medialibrary.events.RemoveFromPlaylistSuccessMLEvent r4) {
            r3 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.l.g(r4, r0)
            com.apple.android.music.collection.mediaapi.fragment.B r3 = r3.y1()
            r3.getClass()
            java.lang.String r0 = r4.f3287a
            com.apple.android.music.common.BaseViewModel r1 = r3.f38660a
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r1.getItemById(r0)
            if (r0 == 0) goto L28
            r2 = 1
            r1.setShouldSyncPlaylistToCloud(r2)
            com.apple.android.music.common.BaseViewModel r3 = r3.f38660a
            int r4 = r4.f45414d
            r2 = 0
            r3.removeItemFromEntities(r0, r4, r2)
            r1.reloadData(r2)
            r1.invalidateOptionsMenu()
        L28:
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveOfflineAvailableFailedMLEvent(com.apple.android.music.medialibrary.actions.RemoveOfflineAvailableMLAction.RemoveOfflineAvailableFailedMLEvent r2) {
            r1 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.collection.mediaapi.fragment.B r1 = r1.y1()
            r1.g(r2)
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveOfflineAvailableSuccessMLEvent(com.apple.android.music.medialibrary.events.RemoveOfflineAvailableSuccessMLEvent r2) {
            r1 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.collection.mediaapi.fragment.B r1 = r1.y1()
            r1.h(r2)
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onResume() {
            r5 = this;
            super.onResume()
            android.os.Bundle r0 = r5.getArguments()
            if (r0 == 0) goto L10
            java.lang.String r1 = "repo_cache_reload"
            boolean r0 = r0.getBoolean(r1)
            goto L11
        L10:
            r0 = 0
        L11:
            if (r0 == 0) goto L1e
            r5.L1()
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r0 = r5.B1()
            r0.invalidateOptionsMenu()
            goto L43
        L1e:
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r0 = r5.B1()
            com.apple.android.music.mediaapi.models.Playlist r0 = r0.getData()
            if (r0 == 0) goto L40
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r0 = r0.getLibraryAttributes()
            if (r0 == 0) goto L40
            int r0 = r0.getActionButtonState()
            r1 = 2
            if (r0 != r1) goto L40
            r5.L1()
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r0 = r5.B1()
            r0.invalidateOptionsMenu()
            goto L43
        L40:
            r5.J1()
        L43:
            androidx.fragment.app.t r0 = r5.getActivity()
            if (r0 == 0) goto L5d
            com.apple.android.music.common.activity.c r1 = new com.apple.android.music.common.activity.c
            androidx.lifecycle.C r2 = r5.getViewLifecycleOwner()
            java.lang.String r3 = "getViewLifecycleOwner(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            Sb.p5 r3 = new Sb.p5
            r4 = 1
            r3.<init>(r5, r4)
            r1.<init>(r2, r0, r3)
        L5d:
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onSaveInstanceState(android.os.Bundle r3) {
            r2 = this;
            java.lang.String r0 = "outState"
            kotlin.jvm.internal.l.g(r3, r0)
            super.onSaveInstanceState(r3)
            androidx.fragment.app.t r0 = r2.getActivity()
            if (r0 == 0) goto L11
            r0.isChangingConfigurations()
        L11:
            android.view.View r0 = r2.getView()
            java.lang.String r1 = "IS_IN_SEARCH_FILTER_MODE"
            if (r0 == 0) goto L24
            r2.F1()
            boolean r2 = r2.F1()
            r3.putBoolean(r1, r2)
            return
        L24:
            boolean r2 = r2.f38919M
            if (r2 == 0) goto L2b
            r3.putBoolean(r1, r2)
        L2b:
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onSetOfflineAvailableSuccessMLEvent(com.apple.android.music.medialibrary.events.SetOfflineAvailableSuccessMLEvent r2) {
            r1 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.collection.mediaapi.fragment.B r1 = r1.y1()
            com.apple.android.music.common.BaseViewModel r1 = r1.f38660a
            java.lang.String r2 = r2.f3287a
            boolean r2 = r1.isCurrentCollection(r2)
            if (r2 == 0) goto L1a
            r2 = 0
            r1.reloadData(r2)
            r1.invalidateOptionsMenu()
        L1a:
            return
    }

    @Override // com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStart() {
            r3 = this;
            super.onStart()
            com.apple.android.music.collection.mediaapi.fragment.B r0 = r3.y1()
            com.apple.android.music.collection.mediaapi.fragment.z r0 = r0.f38662c
            com.apple.android.music.download.controller.a.q(r0)
            boolean r0 = r3.E1()
            if (r0 == 0) goto L40
            com.apple.android.music.library.FastScroller r0 = r3.f38938f
            r1 = 0
            java.lang.String r2 = "fastScroller"
            if (r0 == 0) goto L3c
            com.apple.android.music.library.FastScroller$d r0 = r0.getScrollListener()
            if (r0 == 0) goto L40
            com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView r0 = r3.f38936e
            if (r0 == 0) goto L36
            com.apple.android.music.library.FastScroller r3 = r3.f38938f
            if (r3 == 0) goto L32
            com.apple.android.music.library.FastScroller$d r3 = r3.getScrollListener()
            kotlin.jvm.internal.l.d(r3)
            r0.j(r3)
            return
        L32:
            kotlin.jvm.internal.l.m(r2)
            throw r1
        L36:
            java.lang.String r3 = "recyclerView"
            kotlin.jvm.internal.l.m(r3)
            throw r1
        L3c:
            kotlin.jvm.internal.l.m(r2)
            throw r1
        L40:
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStop() {
            r4 = this;
            super.onStop()
            com.apple.android.music.collection.mediaapi.fragment.B r0 = r4.y1()
            com.apple.android.music.collection.mediaapi.fragment.z r0 = r0.f38662c
            com.apple.android.music.download.controller.a.u(r0)
            com.apple.android.music.figarometrics.events.PageRenderEvent r0 = r4.metricsPageRenderEvent
            if (r0 == 0) goto L1c
            com.apple.android.music.metrics.b r1 = com.apple.android.music.metrics.b.INSTANCE
            r0.collectData()
            com.apple.android.music.metrics.f r1 = com.apple.android.music.metrics.f.f()
            r1.d(r0)
        L1c:
            boolean r0 = r4.E1()
            r1 = 0
            if (r0 == 0) goto L50
            com.apple.android.music.library.FastScroller r0 = r4.f38938f
            java.lang.String r2 = "fastScroller"
            if (r0 == 0) goto L4c
            com.apple.android.music.library.FastScroller$d r0 = r0.getScrollListener()
            if (r0 == 0) goto L50
            com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView r0 = r4.f38936e
            if (r0 == 0) goto L46
            com.apple.android.music.library.FastScroller r3 = r4.f38938f
            if (r3 == 0) goto L42
            com.apple.android.music.library.FastScroller$d r2 = r3.getScrollListener()
            kotlin.jvm.internal.l.d(r2)
            r0.l0(r2)
            goto L50
        L42:
            kotlin.jvm.internal.l.m(r2)
            throw r1
        L46:
            java.lang.String r4 = "recyclerView"
            kotlin.jvm.internal.l.m(r4)
            throw r1
        L4c:
            kotlin.jvm.internal.l.m(r2)
            throw r1
        L50:
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r0 = r4.B1()
            r0.syncPlaylistToCloud()
            q8.tb r0 = r4.f38934d
            java.lang.String r2 = "mBinding"
            if (r0 == 0) goto L74
            q8.R1 r0 = r0.f73569e0
            com.apple.android.music.common.views.CustomSearchView r0 = r0.f70981b0
            r0.clearFocus()
            q8.tb r4 = r4.f38934d
            if (r4 == 0) goto L70
            q8.R1 r4 = r4.f73573i0
            com.apple.android.music.common.views.CustomSearchView r4 = r4.f70981b0
            r4.clearFocus()
            return
        L70:
            kotlin.jvm.internal.l.m(r2)
            throw r1
        L74:
            kotlin.jvm.internal.l.m(r2)
            throw r1
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.I0.b
    public final void onTitleViewScrolled(int r6, float r7) {
            r5 = this;
            com.apple.android.music.common.I0$b r0 = r5.titleScrollCallback
            if (r0 == 0) goto L7
            r0.onTitleViewScrolled(r6, r7)
        L7:
            q8.tb r6 = r5.f38934d
            r0 = 0
            java.lang.String r1 = "mBinding"
            if (r6 == 0) goto L93
            q8.R1 r6 = r6.f73573i0
            android.view.View r6 = r6.f30564d
            java.lang.String r2 = "getRoot(...)"
            kotlin.jvm.internal.l.f(r6, r2)
            q8.tb r2 = r5.f38934d
            if (r2 == 0) goto L8f
            q8.R1 r1 = r2.f73573i0
            androidx.constraintlayout.widget.ConstraintLayout r1 = r1.f70977X
            java.lang.String r2 = "collectionSearchViewContent"
            kotlin.jvm.internal.l.f(r1, r2)
            int r6 = r6.getVisibility()
            r2 = 1
            r3 = 0
            if (r6 != 0) goto L62
            r6 = 0
            int r4 = (r7 > r6 ? 1 : (r7 == r6 ? 0 : -1))
            if (r4 <= 0) goto L62
            float r4 = r1.getTranslationY()
            int r6 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r6 != 0) goto L62
            android.animation.ObjectAnimator r6 = r5.f38918L
            if (r6 == 0) goto L44
            boolean r6 = r6.isStarted()
            if (r6 != r2) goto L44
            goto L62
        L44:
            boolean r6 = r5.F1()
            if (r6 != 0) goto L62
            r6 = 2131363972(0x7f0a0884, float:1.8347768E38)
            java.lang.Object r6 = r1.getTag(r6)
            boolean r1 = r6 instanceof java.lang.Integer
            if (r1 == 0) goto L58
            java.lang.Integer r6 = (java.lang.Integer) r6
            goto L59
        L58:
            r6 = r0
        L59:
            if (r6 == 0) goto L62
            int r6 = r6.intValue()
            r5.u1(r6, r3)
        L62:
            boolean r6 = r5.E1()
            if (r6 == 0) goto L8e
            com.apple.android.music.library.FastScroller r6 = r5.f38938f
            java.lang.String r1 = "fastScroller"
            if (r6 == 0) goto L8a
            r4 = 1065353216(0x3f800000, float:1.0)
            int r7 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r7 < 0) goto L75
            goto L76
        L75:
            r2 = r3
        L76:
            r6.setActivated(r2)
            com.apple.android.music.library.FastScroller r5 = r5.f38938f
            if (r5 == 0) goto L86
            if (r7 < 0) goto L80
            goto L82
        L80:
            r3 = 8
        L82:
            r5.setVisibility(r3)
            return
        L86:
            kotlin.jvm.internal.l.m(r1)
            throw r0
        L8a:
            kotlin.jvm.internal.l.m(r1)
            throw r0
        L8e:
            return
        L8f:
            kotlin.jvm.internal.l.m(r1)
            throw r0
        L93:
            kotlin.jvm.internal.l.m(r1)
            throw r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onUndoRemoveFromLibraryEvent(com.apple.android.music.medialibrary.events.UndoRemoveFromLibraryEvent r2) {
            r1 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.collection.mediaapi.fragment.B r1 = r1.y1()
            r1.i(r2)
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(android.view.View r3, android.os.Bundle r4) {
            r2 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r3, r0)
            super.onViewCreated(r3, r4)
            boolean r3 = p202ja.T0.c()
            if (r3 != 0) goto L41
            com.apple.android.music.common.MainActivityViewModel r3 = r2.getMainViewModel()
            androidx.lifecycle.MutableLiveData r3 = r3.getLiveStatusBarHeight()
            androidx.lifecycle.C r4 = r2.getViewLifecycleOwner()
            O.g1 r0 = new O.g1
            r1 = 3
            r0.<init>(r2, r1)
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$sam$androidx_lifecycle_Observer$0 r1 = new com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$sam$androidx_lifecycle_Observer$0
            r1.<init>(r0)
            r3.observe(r4, r1)
            q8.tb r3 = r2.f38934d
            if (r3 == 0) goto L3a
            q8.T0 r3 = r3.f73564Z
            android.widget.ImageView r3 = r3.f71145Y
            Wa.c r4 = new Wa.c
            r0 = 1
            r4.<init>(r2, r0)
            r3.setOnClickListener(r4)
            return
        L3a:
            java.lang.String r2 = "mBinding"
            kotlin.jvm.internal.l.m(r2)
            r2 = 0
            throw r2
        L41:
            return
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void refreshAdapter(int r1) {
            r0 = this;
            if (r1 >= 0) goto L10
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r1 = r0.B1()
            java.util.Set r1 = r1.getSelectedItemIds()
            r1.clear()
            r0.L1()
        L10:
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void refreshViews() {
            r0 = this;
            r0.J1()
            return
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void reload() {
            r0 = this;
            r0.initLoadContent()
            r0.L1()
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void reloadFromFavoriteUpdateEvent(com.apple.android.music.common.v0 r2) {
            r1 = this;
            java.lang.String r0 = "newFavoriteStateItem"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.L1()
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r1 = r1.B1()
            com.apple.android.music.mediaapi.models.Playlist r1 = r1.getData()
            if (r1 == 0) goto L29
            boolean r1 = r1.isFavoritePlaylist()
            r0 = 1
            if (r1 != r0) goto L29
            int r1 = r2.f41791b
            if (r1 != r0) goto L29
            com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.f37873Q
            com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.a.c()
            com.apple.android.medialibrary.library.MediaLibrary$g r2 = com.apple.android.medialibrary.library.MediaLibrary.g.UserInitiatedPoll
            r0 = 0
            r1.l(r2, r0, r0)
        L29:
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void reloadViews() {
            r0 = this;
            r0.L1()
            return
    }

    @Override // com.apple.android.music.collection.mediaapi.controller.PlaylistPageController.InterfaceC3259b
    public final void startAddMusicMode() {
            r7 = this;
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r0 = r7.B1()
            r0.syncPlaylistToCloud()
            r7.M1()
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.common.ActivityViewModel> r1 = com.apple.android.music.common.ActivityViewModel.class
            vi.d r0 = r0.b(r1)
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$r r1 = new com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$r
            r1.<init>(r7)
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$s r2 = new com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$s
            r2.<init>(r7)
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$t r3 = new com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$t
            r3.<init>(r7)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r7, r0, r1, r2, r3)
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.common.ActivityViewModel r0 = (com.apple.android.music.common.ActivityViewModel) r0
            r0.initializeSubsessionTrackCount()
            r0 = 1
            r7.setAddMusicMode(r0)
            android.os.Bundle r3 = new android.os.Bundle
            r3.<init>()
            com.apple.android.music.collection.fragment.DialogHostFragmentKt.b(r3)
            java.lang.String r1 = "intent_start_navigation_tab"
            r2 = 2131364611(0x7f0a0b03, float:1.8349064E38)
            r3.putInt(r1, r2)
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r1 = r7.B1()
            com.apple.android.music.mediaapi.models.Playlist r1 = r1.getData()
            java.lang.String r2 = "intent_key_edit_playlist_item_id"
            if (r1 == 0) goto L7c
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r1 = r7.B1()
            com.apple.android.music.mediaapi.models.Playlist r1 = r1.getData()
            if (r1 == 0) goto L7c
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r1.getLibraryAttributes()
            if (r1 == 0) goto L7c
            boolean r1 = r1.getInMyLibrary()
            if (r1 != r0) goto L7c
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r1 = r7.B1()
            com.apple.android.music.mediaapi.models.Playlist r1 = r1.getData()
            if (r1 == 0) goto L8d
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r1.getLibraryAttributes()
            if (r1 == 0) goto L8d
            long r4 = r1.getPersistentId()
            r3.putLong(r2, r4)
            goto L8d
        L7c:
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r1 = r7.B1()
            java.lang.Long r1 = r1.getPersistentId()
            if (r1 == 0) goto L8d
            long r4 = r1.longValue()
            r3.putLong(r2, r4)
        L8d:
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r1 = r7.B1()
            com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData r1 = r1.getSuggestionsDataImpressions()
            java.lang.String r2 = "intent_key_suggested_tracks_impressions"
            r3.putSerializable(r2, r1)
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r1 = r7.B1()
            com.apple.android.music.mediaapi.models.Playlist r1 = r1.getData()
            if (r1 == 0) goto Ld0
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r1 = r7.B1()
            com.apple.android.music.mediaapi.models.Playlist r1 = r1.getData()
            r2 = 0
            r4 = 0
            if (r1 == 0) goto Lb4
            com.apple.android.music.model.CollectionItemView r2 = r1.toCollectionItemView(r2, r4)
        Lb4:
            java.lang.String r1 = "intent_key_edit_playlist_item"
            r3.putSerializable(r1, r2)
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r1 = r7.B1()
            com.apple.android.music.mediaapi.models.Playlist r1 = r1.getData()
            if (r1 == 0) goto Lca
            boolean r1 = r1.isCollaborated()
            if (r1 != r0) goto Lca
            goto Lcb
        Lca:
            r0 = r4
        Lcb:
            java.lang.String r1 = "intent_key_is_editing_collaboration_playlist"
            r3.putBoolean(r1, r0)
        Ld0:
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r0 = r7.B1()
            J9.a r0 = r0.getPlaylistSession()
            if (r0 == 0) goto Le3
            int r0 = r0.numOfItems()
            java.lang.String r1 = "intent_key_playlist_track_count"
            r3.putInt(r1, r0)
        Le3:
            O4.w r1 = E1.M.g(r7)
            r4 = 0
            r5 = 0
            r2 = 2131361879(0x7f0a0057, float:1.8343523E38)
            r6 = 12
            M9.p.p(r1, r2, r3, r4, r5, r6)
            return
    }

    public final android.animation.ObjectAnimator u1(int r8, boolean r9) {
            r7 = this;
            r0 = 1
            r1 = 0
            r2 = 2
            q8.tb r3 = r7.f38934d
            java.lang.String r4 = "mBinding"
            r5 = 0
            if (r3 == 0) goto L81
            q8.R1 r3 = r3.f73573i0
            android.view.View r3 = r3.f30564d
            java.lang.String r6 = "getRoot(...)"
            kotlin.jvm.internal.l.f(r3, r6)
            q8.tb r6 = r7.f38934d
            if (r6 == 0) goto L7d
            q8.R1 r4 = r6.f73573i0
            androidx.constraintlayout.widget.ConstraintLayout r4 = r4.f70977X
            java.lang.String r6 = "collectionSearchViewContent"
            kotlin.jvm.internal.l.f(r4, r6)
            r6 = 0
            if (r9 == 0) goto L4e
            boolean r9 = r7.f38945y
            if (r9 == 0) goto L4e
            android.util.Property r9 = android.view.View.TRANSLATION_Y
            float r8 = (float) r8
            float r8 = -r8
            float[] r2 = new float[r2]
            r2[r1] = r8
            r2[r0] = r6
            android.animation.ObjectAnimator r5 = android.animation.ObjectAnimator.ofFloat(r4, r9, r2)
            r8 = 250(0xfa, double:1.235E-321)
            r5.setDuration(r8)
            android.view.animation.DecelerateInterpolator r8 = new android.view.animation.DecelerateInterpolator
            r8.<init>()
            r5.setInterpolator(r8)
            com.apple.android.music.collection.mediaapi.fragment.M1 r8 = new com.apple.android.music.collection.mediaapi.fragment.M1
            r8.<init>(r3, r7)
            r5.addListener(r8)
            r5.start()
            goto L7a
        L4e:
            int r9 = r3.getVisibility()
            if (r9 != 0) goto L7a
            android.util.Property r9 = android.view.View.TRANSLATION_Y
            float r8 = (float) r8
            float r8 = -r8
            float[] r2 = new float[r2]
            r2[r1] = r6
            r2[r0] = r8
            android.animation.ObjectAnimator r5 = android.animation.ObjectAnimator.ofFloat(r4, r9, r2)
            r8 = 150(0x96, double:7.4E-322)
            r5.setDuration(r8)
            android.view.animation.AccelerateInterpolator r8 = new android.view.animation.AccelerateInterpolator
            r8.<init>()
            r5.setInterpolator(r8)
            com.apple.android.music.collection.mediaapi.fragment.N1 r8 = new com.apple.android.music.collection.mediaapi.fragment.N1
            r8.<init>(r3, r7)
            r5.addListener(r8)
            r5.start()
        L7a:
            r7.f38918L = r5
            return r5
        L7d:
            kotlin.jvm.internal.l.m(r4)
            throw r5
        L81:
            kotlin.jvm.internal.l.m(r4)
            throw r5
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void uncheckCheckboxItemAtPosition(java.lang.String r4, int r5) {
            r3 = this;
            r3.isAddMusicMode()
            boolean r0 = r3.isAddMusicMode()
            if (r0 == 0) goto L4d
            r0 = -1
            if (r5 == r0) goto L4d
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r0 = r3.B1()
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.getItemAtPos(r5)
            if (r0 == 0) goto L4d
            java.lang.String r1 = r0.getId()
            boolean r4 = kotlin.jvm.internal.l.c(r1, r4)
            if (r4 == 0) goto L4d
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r4 = r3.f38940g
            r1 = 0
            java.lang.String r2 = "playlistPageController"
            if (r4 == 0) goto L49
            com.apple.android.music.mediaapi.models.Playlist r4 = r4.getPlaylist()
            if (r4 == 0) goto L4d
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r4 = r3.f38940g
            if (r4 == 0) goto L45
            com.apple.android.music.mediaapi.models.Playlist r4 = r4.getPlaylist()
            if (r4 == 0) goto L4d
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$e r3 = r3.f38941h
            if (r3 == 0) goto L3f
            r3.a(r0, r4, r5)
            return
        L3f:
            java.lang.String r3 = "playlistCallback"
            kotlin.jvm.internal.l.m(r3)
            throw r1
        L45:
            kotlin.jvm.internal.l.m(r2)
            throw r1
        L49:
            kotlin.jvm.internal.l.m(r2)
            throw r1
        L4d:
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void updatePlaybackState(int r3) {
            r2 = this;
            super.updatePlaybackState(r3)
            r0 = 1
            if (r3 != r0) goto L29
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r0 = r2.B1()
            boolean r0 = r0.isPreviewPlaybackInProgress()
            if (r0 == 0) goto L29
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r0 = r2.B1()
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.getItemPreviewed()
            if (r0 == 0) goto L29
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$e r1 = r2.f38941h
            if (r1 == 0) goto L22
            r1.k(r0)
            goto L29
        L22:
            java.lang.String r2 = "playlistCallback"
            kotlin.jvm.internal.l.m(r2)
            r2 = 0
            throw r2
        L29:
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r0 = r2.B1()
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r1 = r2.B1()
            java.lang.String r1 = r1.getPlaybackStoreId()
            boolean r3 = r0.updatePlaybackItemState(r1, r3)
            if (r3 == 0) goto L3e
            r2.J1()
        L3e:
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void updatePlaybackTrack(java.lang.String r4, long r5) {
            r3 = this;
            if (r4 == 0) goto L55
            boolean r0 = Gj.A.Q(r4)
            if (r0 == 0) goto L9
            goto L55
        L9:
            int r0 = (int) r5
            r1 = -1
            if (r0 != r1) goto Le
            return
        Le:
            java.lang.String r0 = r3.getCurrentPlaybackId()
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r1 = r3.B1()
            java.lang.String r1 = r1.getPlaybackStoreId()
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L52
            r3.getCurrentPlaybackState()
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r0 = r3.B1()
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r1 = r3.B1()
            java.lang.String r1 = r1.getPlaybackStoreId()
            r2 = 2
            boolean r0 = r0.updatePlaybackItemState(r1, r2)
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r1 = r3.B1()
            java.lang.String r2 = r3.getCurrentPlaybackId()
            r1.setPlaybackStoreId(r2)
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r1 = r3.B1()
            int r2 = r3.getCurrentPlaybackState()
            boolean r1 = r1.updatePlaybackItemState(r4, r2)
            if (r1 != 0) goto L4f
            if (r0 == 0) goto L52
        L4f:
            r3.J1()
        L52:
            super.updatePlaybackTrack(r4, r5)
        L55:
            return
    }

    public final void v1(p258m7.f r7, boolean r8) {
            r6 = this;
            m7.d r0 = r7.a()
            boolean r1 = r6.isAddMusicMode()
            if (r1 != 0) goto Lc5
            q8.tb r1 = r6.f38934d
            r2 = 0
            java.lang.String r3 = "mBinding"
            if (r1 == 0) goto Lc1
            androidx.coordinatorlayout.widget.CoordinatorLayout r1 = r1.f73570f0
            android.graphics.drawable.Drawable r1 = r1.getBackground()
            boolean r4 = r1 instanceof android.graphics.drawable.ColorDrawable
            if (r4 == 0) goto L1e
            android.graphics.drawable.ColorDrawable r1 = (android.graphics.drawable.ColorDrawable) r1
            goto L1f
        L1e:
            r1 = r2
        L1f:
            if (r1 == 0) goto L26
            int r1 = r1.getColor()
            goto L31
        L26:
            android.content.Context r1 = r6.requireContext()
            r4 = 2131099697(0x7f060031, float:1.7811755E38)
            int r1 = r1.getColor(r4)
        L31:
            int r4 = r7.b()
            if (r1 != r4) goto L43
            int r4 = p258m7.f.f65148k
            m7.f r4 = m7.f.a.d()
            int r4 = r4.b()
            if (r1 != r4) goto L7e
        L43:
            if (r8 == 0) goto L6a
            m7.c$a r8 = p258m7.c.f65114g
            q8.tb r4 = r6.f38934d
            if (r4 == 0) goto L66
            androidx.coordinatorlayout.widget.CoordinatorLayout r4 = r4.f73570f0
            java.lang.String r5 = "playlistFragmentContainer"
            kotlin.jvm.internal.l.f(r4, r5)
            int r5 = r7.b()
            r8.getClass()
            android.animation.ValueAnimator r8 = m7.c.a.a(r4, r1, r5)
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$c r1 = new com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$c
            r1.<init>(r6, r7)
            r8.addListener(r1)
            goto L7e
        L66:
            kotlin.jvm.internal.l.m(r3)
            throw r2
        L6a:
            q8.tb r8 = r6.f38934d
            if (r8 == 0) goto Lbd
            androidx.coordinatorlayout.widget.CoordinatorLayout r8 = r8.f73570f0
            int r1 = r7.b()
            r8.setBackgroundColor(r1)
            com.apple.android.music.viewmodel.FloatingElementsViewModel r8 = r6.getFloatingElementsViewModel()
            r8.propagate(r7)
        L7e:
            com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView r8 = r6.f38936e
            if (r8 == 0) goto Lb7
            r1 = 0
            r8.setBackgroundColor(r1)
            q8.tb r8 = r6.f38934d
            if (r8 == 0) goto Lb3
            com.google.android.material.appbar.AppBarLayout r8 = r8.f73566b0
            r8.setBackgroundColor(r1)
            r6.w1(r7)
            com.apple.android.music.library.FastScroller r6 = r6.f38938f
            if (r6 == 0) goto Lad
            int r7 = r0.f65124a
            android.view.View r6 = r6.getBubble()
            if (r6 == 0) goto Lc5
            boolean r8 = r6 instanceof android.widget.ImageView
            if (r8 == 0) goto La5
            r2 = r6
            android.widget.ImageView r2 = (android.widget.ImageView) r2
        La5:
            if (r2 == 0) goto Lc5
            android.graphics.PorterDuff$Mode r6 = android.graphics.PorterDuff.Mode.SRC_IN
            r2.setColorFilter(r7, r6)
            return
        Lad:
            java.lang.String r6 = "fastScroller"
            kotlin.jvm.internal.l.m(r6)
            throw r2
        Lb3:
            kotlin.jvm.internal.l.m(r3)
            throw r2
        Lb7:
            java.lang.String r6 = "recyclerView"
            kotlin.jvm.internal.l.m(r6)
            throw r2
        Lbd:
            kotlin.jvm.internal.l.m(r3)
            throw r2
        Lc1:
            kotlin.jvm.internal.l.m(r3)
            throw r2
        Lc5:
            return
    }

    public final void w1(p258m7.f r14) {
            r13 = this;
            android.content.res.Resources r0 = r13.getResources()
            r1 = 2131165396(0x7f0700d4, float:1.7945008E38)
            float r0 = r0.getDimension(r1)
            boolean r1 = r14.d()
            m7.f$b r1 = m7.f.b.a.a(r1)
            r2 = 1
            float r3 = (float) r2
            android.content.res.Resources r4 = r13.getResources()
            android.util.DisplayMetrics r4 = r4.getDisplayMetrics()
            float r4 = r4.density
            float r3 = r3 * r4
            int r3 = (int) r3
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r4 = r13.f38940g
            r5 = 0
            if (r4 == 0) goto L119
            boolean r4 = r4.isInSearchMode()
            q8.tb r6 = r13.f38934d
            java.lang.String r7 = "mBinding"
            if (r6 == 0) goto L115
            q8.R1 r6 = r6.f73569e0
            java.lang.String r8 = "nonUberSearchFilter"
            kotlin.jvm.internal.l.f(r6, r8)
            r8 = 0
            r13.x1(r6, r14, r4, r8)
            q8.tb r6 = r13.f38934d
            if (r6 == 0) goto L111
            if (r4 == 0) goto L46
            int r9 = r14.b()
            goto L47
        L46:
            r9 = r8
        L47:
            com.google.android.material.appbar.AppBarLayout r6 = r6.f73566b0
            r6.setBackgroundColor(r9)
            q8.tb r6 = r13.f38934d
            if (r6 == 0) goto L10d
            q8.R1 r6 = r6.f73569e0
            androidx.constraintlayout.widget.ConstraintLayout r6 = r6.f70977X
            android.graphics.drawable.GradientDrawable r9 = new android.graphics.drawable.GradientDrawable
            r9.<init>()
            r9.setCornerRadius(r0)
            int r10 = r1.f65151a
            r9.setColor(r10)
            int r11 = r1.f65152b
            r9.setStroke(r3, r11)
            android.graphics.PorterDuffColorFilter r12 = new android.graphics.PorterDuffColorFilter
            android.graphics.PorterDuff$Mode r1 = r1.f65153c
            r12.<init>(r10, r1)
            r9.setColorFilter(r12)
            r6.setBackground(r9)
            r6.setClipToOutline(r2)
            android.view.ViewOutlineProvider r9 = android.view.ViewOutlineProvider.BACKGROUND
            r6.setOutlineProvider(r9)
            q8.tb r6 = r13.f38934d
            if (r6 == 0) goto L109
            q8.R1 r6 = r6.f73573i0
            java.lang.String r12 = "uberSearchFilter"
            kotlin.jvm.internal.l.f(r6, r12)
            r13.x1(r6, r14, r4, r2)
            if (r4 == 0) goto L9f
            q8.tb r6 = r13.f38934d
            if (r6 == 0) goto L9b
            q8.R1 r6 = r6.f73573i0
            android.view.View r6 = r6.f30564d
            int r14 = r14.b()
            r6.setBackgroundColor(r14)
            goto L9f
        L9b:
            kotlin.jvm.internal.l.m(r7)
            throw r5
        L9f:
            q8.tb r14 = r13.f38934d
            if (r14 == 0) goto L105
            q8.R1 r14 = r14.f73573i0
            androidx.constraintlayout.widget.ConstraintLayout r14 = r14.f70977X
            android.graphics.drawable.Drawable r14 = r14.getBackground()
            boolean r6 = r14 instanceof android.graphics.drawable.GradientDrawable
            if (r6 == 0) goto Lb2
            android.graphics.drawable.GradientDrawable r14 = (android.graphics.drawable.GradientDrawable) r14
            goto Lb3
        Lb2:
            r14 = r5
        Lb3:
            if (r14 != 0) goto Lcd
            android.graphics.drawable.GradientDrawable r14 = new android.graphics.drawable.GradientDrawable
            r14.<init>()
            r14.setCornerRadius(r0)
            q8.tb r0 = r13.f38934d
            if (r0 == 0) goto Lc9
            q8.R1 r0 = r0.f73573i0
            androidx.constraintlayout.widget.ConstraintLayout r0 = r0.f70977X
            r0.setBackground(r14)
            goto Lcd
        Lc9:
            kotlin.jvm.internal.l.m(r7)
            throw r5
        Lcd:
            if (r4 == 0) goto Lde
            r14.setColor(r10)
            r14.setStroke(r3, r11)
            android.graphics.PorterDuffColorFilter r0 = new android.graphics.PorterDuffColorFilter
            r0.<init>(r10, r1)
            r14.setColorFilter(r0)
            goto Lf2
        Lde:
            android.content.Context r0 = r13.requireContext()
            r1 = 2131099776(0x7f060080, float:1.7811915E38)
            int r0 = r0.getColor(r1)
            r14.setColor(r0)
            r14.setStroke(r8, r8)
            r14.setColorFilter(r5)
        Lf2:
            q8.tb r13 = r13.f38934d
            if (r13 == 0) goto L101
            q8.R1 r13 = r13.f73573i0
            androidx.constraintlayout.widget.ConstraintLayout r13 = r13.f70977X
            r13.setClipToOutline(r2)
            r13.setOutlineProvider(r9)
            return
        L101:
            kotlin.jvm.internal.l.m(r7)
            throw r5
        L105:
            kotlin.jvm.internal.l.m(r7)
            throw r5
        L109:
            kotlin.jvm.internal.l.m(r7)
            throw r5
        L10d:
            kotlin.jvm.internal.l.m(r7)
            throw r5
        L111:
            kotlin.jvm.internal.l.m(r7)
            throw r5
        L115:
            kotlin.jvm.internal.l.m(r7)
            throw r5
        L119:
            java.lang.String r13 = "playlistPageController"
            kotlin.jvm.internal.l.m(r13)
            throw r5
    }

    public final void x1(p338q8.R1 r7, p258m7.f r8, boolean r9, boolean r10) {
            r6 = this;
            r0 = 1
            r1 = 0
            int r2 = r8.b()
            m7.d r3 = r8.a()
            if (r10 == 0) goto L32
            if (r9 != 0) goto L32
            android.content.Context r6 = r6.requireContext()
            r8 = 2131100754(0x7f060452, float:1.7813898E38)
            int r6 = r6.getColor(r8)
            android.widget.ImageView r8 = r7.f70979Z
            android.content.res.ColorStateList r9 = android.content.res.ColorStateList.valueOf(r6)
            r8.setImageTintList(r9)
            android.widget.ImageView r8 = r7.f70979Z
            android.graphics.PorterDuff$Mode r9 = android.graphics.PorterDuff.Mode.SRC_IN
            r8.setImageTintMode(r9)
            com.apple.android.music.common.views.CustomTextView r7 = r7.f70978Y
            r7.setHintTextColor(r6)
            r7.setTextColor(r6)
            return
        L32:
            int r6 = r3.f65129f
            boolean r10 = r8.d()
            int r6 = com.apple.android.music.utils.F.a(r2, r6, r10)
            com.apple.android.music.common.views.CustomTextView r10 = r7.f70978Y
            r10.setHintTextColor(r6)
            int r10 = p258m7.f.f65148k
            boolean r10 = r8.d()
            com.apple.android.music.common.views.CustomTextView r4 = r7.f70978Y
            android.widget.TextView[] r5 = new android.widget.TextView[r0]
            r5[r1] = r4
            int r4 = r3.f65129f
            int r10 = com.apple.android.music.utils.F.a(r4, r2, r10)
            r4 = r5[r1]
            r4.setTextColor(r10)
            int r10 = r3.f65126c
            android.widget.ImageView r3 = r7.f70979Z
            if (r9 == 0) goto La8
            com.apple.android.music.common.views.CustomSearchView r7 = r7.f70981b0
            r9 = 2131364234(0x7f0a098a, float:1.83483E38)
            android.view.View r9 = r7.findViewById(r9)
            android.widget.EditText r9 = (android.widget.EditText) r9
            if (r9 == 0) goto L86
            r4 = 2
            r9.setTextDirection(r4)
            r9.setTextAlignment(r4)
            r9.setHintTextColor(r6)
            boolean r6 = r8.d()
            android.widget.TextView[] r0 = new android.widget.TextView[r0]
            r0[r1] = r9
            int r6 = com.apple.android.music.utils.F.a(r10, r2, r6)
            r9 = r0[r1]
            r9.setTextColor(r6)
        L86:
            r6 = 2131364212(0x7f0a0974, float:1.8348255E38)
            android.view.View r6 = r7.findViewById(r6)
            android.widget.ImageView r6 = (android.widget.ImageView) r6
            if (r6 == 0) goto L9c
            boolean r7 = r8.d()
            android.widget.ImageView[] r6 = new android.widget.ImageView[]{r6}
            m7.f.a.a(r7, r10, r2, r6)
        L9c:
            boolean r6 = r8.d()
            android.widget.ImageView[] r7 = new android.widget.ImageView[]{r3}
            m7.f.a.a(r6, r10, r2, r7)
            return
        La8:
            boolean r6 = r8.d()
            android.widget.ImageView[] r7 = new android.widget.ImageView[]{r3}
            m7.f.a.a(r6, r10, r2, r7)
            return
    }

    public final com.apple.android.music.collection.mediaapi.fragment.B y1() {
            r0 = this;
            ai.t r0 = r0.f38942j
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.collection.mediaapi.fragment.B r0 = (com.apple.android.music.collection.mediaapi.fragment.B) r0
            return r0
    }

    public final p258m7.f z1() {
            r0 = this;
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r0 = r0.B1()
            m7.f r0 = r0.getColorScheme()
            if (r0 != 0) goto L10
            int r0 = p258m7.f.f65148k
            m7.f r0 = m7.f.a.d()
        L10:
            return r0
    }
}
