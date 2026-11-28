package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p020ai.InterfaceC2824d
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\r²\u0006\u000e\u0010\u0006\u001a\u0004\u0018\u00010\u00058\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u0006\u001a\u0004\u0018\u00010\u00058\nX\u008a\u0084\u0002²\u0006\f\u0010\b\u001a\u00020\u00078\nX\u008a\u0084\u0002²\u0006\f\u0010\t\u001a\u00020\u00078\nX\u008a\u0084\u0002²\u0006\u0012\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\nX\u008a\u0084\u0002"}, d2 = {"Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;", "Lcom/apple/android/music/common/BaseActivityFragment;", "Lia/a$a;", "<init>", "()V", "Lcom/apple/android/music/mediaapi/models/Album;", "album", "", "alwaysShowToolTips", "isTooltipDismissed", "", "LBa/C$d;", "accumulator", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AlbumFragment extends com.apple.android.music.common.BaseActivityFragment implements p182ia.a.InterfaceC0705a {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final /* synthetic */ int f38618a0 = 0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public p220k7.e f38619H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public N8.q f38620L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f38621M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public android.os.Parcelable f38622Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final androidx.lifecycle.d0 f38623T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final androidx.lifecycle.d0 f38624U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final p020ai.t f38625V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final com.apple.android.music.collection.mediaapi.fragment.AlbumFragment.e f38626W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final com.apple.android.music.collection.mediaapi.fragment.C3288i f38627X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final com.apple.android.music.collection.mediaapi.fragment.C3291j f38628Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final com.apple.android.music.collection.mediaapi.fragment.C3294k f38629Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.String f38630a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.util.HashMap<java.lang.String, java.lang.Object> f38631b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f38632c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f38633d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public p338q8.AbstractC6053p0 f38634e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView f38635f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.apple.android.music.library.FastScroller f38636g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.apple.android.music.collection.mediaapi.controller.AlbumPageController f38637h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public com.apple.android.music.collection.mediaapi.fragment.AlbumFragment.c f38638j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.apple.android.music.collection.mediaapi.fragment.B f38639k;
    public com.apple.android.music.common.views.Loader l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public p032b8.c f38640x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public android.view.View f38641y;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f38642a = null;

        static {
                com.apple.android.music.collection.mediaapi.viewmodel.h[] r0 = com.apple.android.music.collection.mediaapi.viewmodel.h.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.android.music.collection.mediaapi.viewmodel.h r1 = com.apple.android.music.collection.mediaapi.viewmodel.h.TRACKACTION_ML_NOT_READY     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                com.apple.android.music.collection.mediaapi.viewmodel.h r1 = com.apple.android.music.collection.mediaapi.viewmodel.h.CONTAINER_REMOVED_FROM_LIB     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                com.apple.android.music.collection.mediaapi.viewmodel.h r1 = com.apple.android.music.collection.mediaapi.viewmodel.h.GENERIC_ERROR_WITH_RETRY     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                com.apple.android.music.collection.mediaapi.viewmodel.h r1 = com.apple.android.music.collection.mediaapi.viewmodel.h.TRACKACTION_SHOW_UPSELL     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                com.apple.android.music.collection.mediaapi.fragment.AlbumFragment.a.f38642a = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements android.animation.Animator.AnimatorListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.AlbumFragment f38643a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p258m7.f f38644b;

        public b(com.apple.android.music.collection.mediaapi.fragment.AlbumFragment r1, p258m7.f r2) {
                r0 = this;
                r0.<init>()
                r0.f38643a = r1
                r0.f38644b = r2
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
                int r1 = com.apple.android.music.collection.mediaapi.fragment.AlbumFragment.f38618a0
                com.apple.android.music.collection.mediaapi.fragment.AlbumFragment r1 = r0.f38643a
                com.apple.android.music.viewmodel.FloatingElementsViewModel r1 = r1.getFloatingElementsViewModel()
                m7.f r0 = r0.f38644b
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
    public static final class c extends p297o7.B {
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.AlbumFragment l;

        public c(com.apple.android.music.collection.mediaapi.fragment.AlbumFragment r1, com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r2, androidx.lifecycle.C r3, boolean r4, J9.a r5, p032b8.c r6) {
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
                int r6 = com.apple.android.music.collection.mediaapi.fragment.AlbumFragment.f38618a0
                com.apple.android.music.collection.mediaapi.fragment.AlbumFragment r5 = r5.l
                com.apple.android.medialibrary.library.MediaLibrary r6 = com.apple.android.medialibrary.library.a.d0()
                if (r6 == 0) goto L14e
                com.apple.android.medialibrary.library.a r6 = (com.apple.android.medialibrary.library.a) r6
                boolean r6 = r6.isReady()
                r0 = 1
                if (r6 != r0) goto L14e
                com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r6 = r5.w1()
                boolean r6 = r6.hasValidAlbumData()
                if (r6 != 0) goto L24
                goto L14e
            L24:
                com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r6 = r5.w1()
                com.apple.android.music.mediaapi.models.Album r6 = r6.getData()
                r1 = 0
                if (r6 == 0) goto L3d
                com.apple.android.music.mediaapi.models.internals.LibraryAttributes r6 = r6.getLibraryAttributes()
                if (r6 == 0) goto L3d
                boolean r6 = r6.getInMyLibrary()
                if (r6 != r0) goto L3d
                r6 = r0
                goto L3e
            L3d:
                r6 = r1
            L3e:
                com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r2 = r5.w1()
                com.apple.android.music.mediaapi.models.Album r2 = r2.getData()
                if (r2 == 0) goto L4f
                boolean r2 = r2.isExplicit()
                if (r2 != 0) goto L4f
                goto L55
            L4f:
                boolean r2 = p202ja.U.c()
                if (r2 == 0) goto L59
            L55:
                if (r6 != 0) goto L59
                r6 = r0
                goto L5a
            L59:
                r6 = r1
            L5a:
                com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r2 = r5.w1()
                com.apple.android.music.mediaapi.models.Album r2 = r2.getData()
                if (r2 == 0) goto L67
                r2.getTitle()
            L67:
                com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r2 = r5.w1()
                com.apple.android.music.mediaapi.models.Album r2 = r2.getData()
                if (r2 == 0) goto L74
                r2.getId()
            L74:
                com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r2 = r5.w1()
                com.apple.android.music.mediaapi.models.Album r2 = r2.getData()
                if (r2 == 0) goto L81
                r2.getPersistentId()
            L81:
                com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r2 = r5.w1()
                com.apple.android.music.mediaapi.models.Album r2 = r2.getData()
                if (r2 == 0) goto L14e
                if (r6 == 0) goto L14e
                com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r6 = r5.w1()
                com.apple.android.music.mediaapi.models.Album r6 = r6.getData()
                if (r6 == 0) goto L9a
                r6.getTitle()
            L9a:
                com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r6 = r5.w1()
                com.apple.android.music.mediaapi.models.Album r6 = r6.getData()
                if (r6 == 0) goto La7
                r6.getId()
            La7:
                com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r6 = r5.w1()
                com.apple.android.music.mediaapi.models.Album r6 = r6.getData()
                if (r6 == 0) goto Lb4
                r6.getPersistentId()
            Lb4:
                com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r6 = r5.w1()
                com.apple.android.music.mediaapi.models.Album r6 = r6.getData()
                r2 = 0
                if (r6 == 0) goto Lc5
                com.apple.android.music.mediaapi.models.internals.LibraryAttributes r6 = r6.getLibraryAttributes()
                if (r6 != 0) goto Le5
            Lc5:
                com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r6 = r5.w1()
                com.apple.android.music.mediaapi.models.Album r6 = r6.getData()
                if (r6 == 0) goto Ld4
                com.apple.android.music.model.CollectionItemView r6 = r6.toCollectionItemView(r2)
                goto Ld5
            Ld4:
                r6 = r2
            Ld5:
                boolean r3 = r6 instanceof com.apple.android.music.model.AlbumCollectionItem
                if (r3 == 0) goto Ldc
                com.apple.android.music.model.AlbumCollectionItem r6 = (com.apple.android.music.model.AlbumCollectionItem) r6
                goto Ldd
            Ldc:
                r6 = r2
            Ldd:
                if (r6 == 0) goto L14e
                com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes r3 = new com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes
                r3.<init>(r6)
                r6 = r3
            Le5:
                boolean r3 = r6 instanceof com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes
                if (r3 == 0) goto Led
                r4 = r6
                com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes r4 = (com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes) r4
                goto Lee
            Led:
                r4 = r2
            Lee:
                if (r4 == 0) goto Lf3
                r4.setInMyLibrary(r0)
            Lf3:
                boolean r4 = r6.isDownloaded()
                if (r4 == 0) goto Lfa
                r0 = 3
            Lfa:
                r6.setActionButtonState(r0)
                if (r3 == 0) goto L103
                r0 = r6
                com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes r0 = (com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes) r0
                goto L104
            L103:
                r0 = r2
            L104:
                if (r0 == 0) goto L123
                com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r3 = r5.w1()
                com.apple.android.music.mediaapi.models.Album r3 = r3.getData()
                if (r3 == 0) goto L120
                com.apple.android.music.mediaapi.models.internals.Attributes r3 = r3.getAttributes()
                if (r3 == 0) goto L120
                java.lang.Integer r3 = r3.getTrackCount()
                if (r3 == 0) goto L120
                int r1 = r3.intValue()
            L120:
                r0.setLibraryItemCount(r1)
            L123:
                com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r0 = r5.w1()
                com.apple.android.music.mediaapi.models.Album r0 = r0.getData()
                if (r0 == 0) goto L130
                r0.setLibraryAttributes(r6)
            L130:
                com.apple.android.music.collection.mediaapi.controller.AlbumPageController r6 = r5.f38637h
                if (r6 == 0) goto L148
                com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r0 = r5.w1()
                com.apple.android.music.mediaapi.models.Album r0 = r0.getData()
                com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r5 = r5.w1()
                java.util.Set r5 = r5.getSelectedItemIds()
                r6.setData(r0, r5)
                return
            L148:
                java.lang.String r5 = "albumPageController"
                kotlin.jvm.internal.l.m(r5)
                throw r2
            L14e:
                return
        }

        @Override // p297o7.B, p297o7.A
        public final void m() {
                r7 = this;
                int r0 = com.apple.android.music.collection.mediaapi.fragment.AlbumFragment.f38618a0
                android.os.Bundle r3 = new android.os.Bundle
                r3.<init>()
                com.apple.android.music.collection.fragment.DialogHostFragmentKt.b(r3)
                com.apple.android.music.collection.mediaapi.fragment.AlbumFragment r7 = r7.l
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
    public static final class d implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.AlbumFragment f38645a;

        public d(com.apple.android.music.collection.mediaapi.fragment.AlbumFragment r1) {
                r0 = this;
                r0.<init>()
                r0.f38645a = r1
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
                com.apple.android.music.collection.mediaapi.fragment.m r4 = new com.apple.android.music.collection.mediaapi.fragment.m
                com.apple.android.music.collection.mediaapi.fragment.AlbumFragment r2 = r2.f38645a
                r4.<init>(r2)
                r2 = 963952549(0x3974bfa5, float:2.3341046E-4)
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
    public static final class e implements b8.c.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.AlbumFragment f38646a;

        public e(com.apple.android.music.collection.mediaapi.fragment.AlbumFragment r1) {
                r0 = this;
                r0.<init>()
                r0.f38646a = r1
                return
        }

        @Override // b8.c.a
        public final void a(float r2) {
                r1 = this;
                int r0 = com.apple.android.music.collection.mediaapi.fragment.AlbumFragment.f38618a0
                com.apple.android.music.collection.mediaapi.fragment.AlbumFragment r1 = r1.f38646a
                com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r1 = r1.w1()
                r1.updatePreviewPlayProgress(r2)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.a<androidx.fragment.app.ComponentCallbacksC2867o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.AlbumFragment f38647a;

        public f(com.apple.android.music.collection.mediaapi.fragment.AlbumFragment r1) {
                r0 = this;
                r0.f38647a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.fragment.app.ComponentCallbacksC2867o invoke() {
                r0 = this;
                com.apple.android.music.collection.mediaapi.fragment.AlbumFragment r0 = r0.f38647a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.AlbumFragment.f f38648a;

        public g(com.apple.android.music.collection.mediaapi.fragment.AlbumFragment.f r1) {
                r0 = this;
                r0.f38648a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
                r0 = this;
                com.apple.android.music.collection.mediaapi.fragment.AlbumFragment$f r0 = r0.f38648a
                java.lang.Object r0 = r0.invoke()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f38649a;

        public h(p020ai.k r1) {
                r0 = this;
                r0.f38649a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                java.lang.Object r0 = r0.f38649a
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f38650a;

        public i(p020ai.k r1) {
                r0 = this;
                r0.f38650a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r1 = this;
                java.lang.Object r1 = r1.f38650a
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
    public static final class j extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.AlbumFragment f38651a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f38652b;

        public j(com.apple.android.music.collection.mediaapi.fragment.AlbumFragment r1, p020ai.k r2) {
                r0 = this;
                r0.f38651a = r1
                r0.f38652b = r2
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r2 = this;
                java.lang.Object r0 = r2.f38652b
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
                com.apple.android.music.collection.mediaapi.fragment.AlbumFragment r2 = r2.f38651a
                androidx.lifecycle.e0$c r2 = r2.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r2, r0)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class k extends kotlin.jvm.internal.n implements p308oi.a<androidx.fragment.app.ComponentCallbacksC2867o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.AlbumFragment f38653a;

        public k(com.apple.android.music.collection.mediaapi.fragment.AlbumFragment r1) {
                r0 = this;
                r0.f38653a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.fragment.app.ComponentCallbacksC2867o invoke() {
                r0 = this;
                com.apple.android.music.collection.mediaapi.fragment.AlbumFragment r0 = r0.f38653a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class l extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.AlbumFragment.k f38654a;

        public l(com.apple.android.music.collection.mediaapi.fragment.AlbumFragment.k r1) {
                r0 = this;
                r0.f38654a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
                r0 = this;
                com.apple.android.music.collection.mediaapi.fragment.AlbumFragment$k r0 = r0.f38654a
                java.lang.Object r0 = r0.invoke()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class m extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f38655a;

        public m(p020ai.k r1) {
                r0 = this;
                r0.f38655a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                java.lang.Object r0 = r0.f38655a
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class n extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f38656a;

        public n(p020ai.k r1) {
                r0 = this;
                r0.f38656a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r1 = this;
                java.lang.Object r1 = r1.f38656a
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


    public AlbumFragment() {
            r7 = this;
            r7.<init>()
            com.apple.android.music.collection.mediaapi.fragment.AlbumFragment$f r0 = new com.apple.android.music.collection.mediaapi.fragment.AlbumFragment$f
            r0.<init>(r7)
            ai.m r1 = p020ai.m.NONE
            com.apple.android.music.collection.mediaapi.fragment.AlbumFragment$g r2 = new com.apple.android.music.collection.mediaapi.fragment.AlbumFragment$g
            r2.<init>(r0)
            ai.k r0 = p020ai.l.a(r1, r2)
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.common.BaseActivityFragmentViewModel> r3 = com.apple.android.music.common.BaseActivityFragmentViewModel.class
            vi.d r3 = r2.b(r3)
            com.apple.android.music.collection.mediaapi.fragment.AlbumFragment$h r4 = new com.apple.android.music.collection.mediaapi.fragment.AlbumFragment$h
            r4.<init>(r0)
            com.apple.android.music.collection.mediaapi.fragment.AlbumFragment$i r5 = new com.apple.android.music.collection.mediaapi.fragment.AlbumFragment$i
            r5.<init>(r0)
            com.apple.android.music.collection.mediaapi.fragment.AlbumFragment$j r6 = new com.apple.android.music.collection.mediaapi.fragment.AlbumFragment$j
            r6.<init>(r7, r0)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r7, r3, r4, r5, r6)
            r7.f38623T = r0
            I.A0 r0 = new I.A0
            r3 = 5
            r0.<init>(r7, r3)
            com.apple.android.music.collection.mediaapi.fragment.AlbumFragment$k r3 = new com.apple.android.music.collection.mediaapi.fragment.AlbumFragment$k
            r3.<init>(r7)
            com.apple.android.music.collection.mediaapi.fragment.AlbumFragment$l r4 = new com.apple.android.music.collection.mediaapi.fragment.AlbumFragment$l
            r4.<init>(r3)
            ai.k r1 = p020ai.l.a(r1, r4)
            java.lang.Class<com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel> r3 = com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel.class
            vi.d r2 = r2.b(r3)
            com.apple.android.music.collection.mediaapi.fragment.AlbumFragment$m r3 = new com.apple.android.music.collection.mediaapi.fragment.AlbumFragment$m
            r3.<init>(r1)
            com.apple.android.music.collection.mediaapi.fragment.AlbumFragment$n r4 = new com.apple.android.music.collection.mediaapi.fragment.AlbumFragment$n
            r4.<init>(r1)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r7, r2, r3, r4, r0)
            r7.f38624U = r0
            N0.i r0 = new N0.i
            r1 = 1
            r0.<init>(r1)
            ai.t r0 = p020ai.l.b(r0)
            r7.f38625V = r0
            com.apple.android.music.collection.mediaapi.fragment.AlbumFragment$e r0 = new com.apple.android.music.collection.mediaapi.fragment.AlbumFragment$e
            r0.<init>(r7)
            r7.f38626W = r0
            com.apple.android.music.collection.mediaapi.fragment.i r0 = new com.apple.android.music.collection.mediaapi.fragment.i
            r1 = 0
            r0.<init>(r7, r1)
            r7.f38627X = r0
            com.apple.android.music.collection.mediaapi.fragment.j r0 = new com.apple.android.music.collection.mediaapi.fragment.j
            r0.<init>(r7, r1)
            r7.f38628Y = r0
            com.apple.android.music.collection.mediaapi.fragment.k r0 = new com.apple.android.music.collection.mediaapi.fragment.k
            r0.<init>(r7, r1)
            r7.f38629Z = r0
            return
    }

    public static p184ic.a r1(com.apple.android.music.collection.mediaapi.fragment.AlbumFragment r2) {
            ic.a r0 = new ic.a
            androidx.fragment.app.t r1 = r2.getActivity()
            com.apple.android.music.figarometrics.events.PageRenderEvent r2 = r2.metricsPageRenderEvent
            r0.<init>(r1, r2)
            return r0
    }

    public static kotlin.Unit s1(com.apple.android.music.collection.mediaapi.fragment.AlbumFragment r21, kotlin.Pair r22) {
            r0 = r21
            r1 = 1
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r2 = r0.w1()
            r2.getLaunchMode()
            com.apple.android.music.common.views.Loader r2 = r0.l
            r3 = 0
            java.lang.String r4 = "loaderView"
            if (r2 == 0) goto L480
            boolean r2 = r2.isShown()
            if (r2 == 0) goto L23
            com.apple.android.music.common.views.Loader r2 = r0.l
            if (r2 == 0) goto L1f
            r2.b()
            goto L23
        L1f:
            kotlin.jvm.internal.l.m(r4)
            throw r3
        L23:
            com.apple.android.music.figarometrics.events.PageRenderEvent r2 = r0.metricsPageRenderEvent
            if (r2 == 0) goto L2e
            long r4 = java.lang.System.currentTimeMillis()
            r2.setPrimaryDataParseStartTime(r4)
        L2e:
            com.apple.android.music.collection.mediaapi.controller.AlbumPageController r2 = r0.f38637h
            java.lang.String r4 = "albumPageController"
            if (r2 == 0) goto L47c
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r5 = r0.w1()
            int r5 = r5.getLaunchMode()
            r2.setLaunchMode(r5)
            java.lang.Object r2 = r22.getFirst()
            com.apple.android.music.mediaapi.models.Album r2 = (com.apple.android.music.mediaapi.models.Album) r2
            boolean r5 = r0.f38621M
            if (r5 == 0) goto L50
            boolean r5 = r0.f38632c
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            goto L51
        L50:
            r5 = r3
        L51:
            com.apple.android.music.collection.mediaapi.controller.AlbumPageController r6 = r0.f38637h
            if (r6 == 0) goto L478
            com.apple.android.music.mediaapi.models.Album r6 = r6.getAlbum()
            r7 = 0
            if (r6 == 0) goto L5e
            r6 = r1
            goto L5f
        L5e:
            r6 = r7
        L5f:
            if (r6 == 0) goto L67
            boolean r6 = r2 instanceof com.apple.android.music.mediaapi.models.LibraryAlbum
            if (r6 == 0) goto L67
            r6 = r1
            goto L68
        L67:
            r6 = r7
        L68:
            if (r2 == 0) goto Laf
            if (r6 != 0) goto Laf
            boolean r8 = r0.f38632c
            if (r8 != 0) goto L83
            com.apple.android.music.collection.mediaapi.controller.AlbumPageController r8 = r0.f38637h
            if (r8 == 0) goto L7f
            com.apple.android.music.collection.mediaapi.controller.b r8 = r8.getAlbumPresenter()
            boolean r8 = r8.o(r2)
            if (r8 == 0) goto Laf
            goto L83
        L7f:
            kotlin.jvm.internal.l.m(r4)
            throw r3
        L83:
            com.apple.android.music.collection.mediaapi.controller.AlbumPageController r8 = r0.f38637h
            if (r8 == 0) goto Lab
            com.apple.android.music.collection.mediaapi.controller.b r8 = r8.getAlbumPresenter()
            boolean r8 = r8.o(r2)
            r0.f38632c = r8
            com.apple.android.music.mediaapi.models.internals.EditorialVideo$Flavor r8 = com.apple.android.music.mediaapi.models.internals.EditorialVideo.Flavor.DETAIL_TALL
            com.apple.android.music.mediaapi.models.internals.Artwork r8 = r2.getEditorialVideoPreviewFrameArtwork(r8)
            if (r8 == 0) goto L9f
            java.lang.String r8 = r8.getBgColor()
            if (r8 != 0) goto La3
        L9f:
            java.lang.String r8 = r2.getArtworkBGColor()
        La3:
            int r8 = com.apple.android.music.utils.F.o(r8)
            com.apple.android.music.utils.F.i(r8)
            goto Laf
        Lab:
            kotlin.jvm.internal.l.m(r4)
            throw r3
        Laf:
            if (r2 == 0) goto Le2
            if (r6 != 0) goto Le2
            boolean r6 = r0.f38621M
            com.apple.android.music.collection.mediaapi.controller.AlbumPageController r8 = r0.f38637h
            if (r8 == 0) goto Lde
            com.apple.android.music.collection.mediaapi.controller.b r8 = r8.getAlbumPresenter()
            boolean r9 = r0.f38632c
            m7.f r8 = r8.a(r2, r9)
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r9 = r0.w1()
            r9.updateColorScheme(r8)
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r8 = r0.w1()
            m7.f r8 = r8.getColorScheme()
            if (r8 != 0) goto Lda
            int r8 = p258m7.f.f65148k
            m7.f r8 = m7.f.a.d()
        Lda:
            r0.u1(r8, r6)
            goto Le2
        Lde:
            kotlin.jvm.internal.l.m(r4)
            throw r3
        Le2:
            com.apple.android.music.collection.mediaapi.controller.AlbumPageController r6 = r0.f38637h
            if (r6 == 0) goto L474
            com.apple.android.music.mediaapi.models.Album r6 = r6.getAlbum()
            if (r6 == 0) goto L11d
            java.lang.Object r6 = r22.getFirst()
            com.apple.android.music.mediaapi.models.Album r6 = (com.apple.android.music.mediaapi.models.Album) r6
            boolean r6 = r6 instanceof com.apple.android.music.mediaapi.models.LibraryAlbum
            if (r6 != 0) goto L13b
            com.apple.android.music.collection.mediaapi.controller.AlbumPageController r6 = r0.f38637h
            if (r6 == 0) goto L119
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r8 = r0.w1()
            com.apple.android.music.mediaapi.repository.MediaApiResponse r8 = r8.getPageResponse()
            r6.setPageData(r8)
            com.apple.android.music.collection.mediaapi.controller.AlbumPageController r6 = r0.f38637h
            if (r6 == 0) goto L115
            java.lang.Object r8 = r22.getFirst()
            java.lang.Object r9 = r22.getSecond()
            r6.setData(r8, r9)
            goto L13b
        L115:
            kotlin.jvm.internal.l.m(r4)
            throw r3
        L119:
            kotlin.jvm.internal.l.m(r4)
            throw r3
        L11d:
            com.apple.android.music.collection.mediaapi.controller.AlbumPageController r6 = r0.f38637h
            if (r6 == 0) goto L470
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r8 = r0.w1()
            com.apple.android.music.mediaapi.repository.MediaApiResponse r8 = r8.getPageResponse()
            r6.setPageData(r8)
            com.apple.android.music.collection.mediaapi.controller.AlbumPageController r6 = r0.f38637h
            if (r6 == 0) goto L46c
            java.lang.Object r8 = r22.getFirst()
            java.lang.Object r9 = r22.getSecond()
            r6.setData(r8, r9)
        L13b:
            if (r2 == 0) goto L140
            r2.getTitle()
        L140:
            if (r2 == 0) goto L145
            r2.getId()
        L145:
            if (r2 == 0) goto L14a
            r2.getPersistentId()
        L14a:
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r6 = r0.w1()
            r6.getLaunchMode()
            java.util.Objects.toString(r2)
            if (r2 == 0) goto L469
            java.lang.String r6 = r2.getId()
            r0.f38630a = r6
            boolean r8 = r0.f38621M
            if (r8 != 0) goto L18d
            com.apple.android.music.figarometrics.events.PageRenderEvent r8 = r0.metricsPageRenderEvent
            if (r8 == 0) goto L167
            r8.updatePageId(r6)
        L167:
            com.apple.android.music.mediaapi.models.internals.Attributes r6 = r2.getAttributes()
            if (r6 == 0) goto L172
            java.lang.String r6 = r6.getName()
            goto L173
        L172:
            r6 = r3
        L173:
            if (r6 == 0) goto L17c
            java.lang.String r8 = "content"
            java.util.HashMap r6 = J3.B.b(r8, r6)
            goto L17d
        L17c:
            r6 = r3
        L17d:
            r0.f38631b = r6
            com.apple.android.music.figarometrics.events.PageRenderEvent r8 = r0.metricsPageRenderEvent
            if (r8 == 0) goto L186
            r8.updatePageDetails(r6)
        L186:
            com.apple.android.music.metrics.b r6 = com.apple.android.music.metrics.b.INSTANCE
            com.apple.android.music.metrics.c.i(r0, r3)
            r0.f38621M = r1
        L18d:
            boolean r6 = r0.f38632c
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            boolean r6 = kotlin.jvm.internal.l.c(r5, r6)
            if (r6 == 0) goto L19d
            boolean r6 = r0.f38633d
            if (r6 != 0) goto L1aa
        L19d:
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            boolean r5 = kotlin.jvm.internal.l.c(r5, r6)
            if (r5 == 0) goto L1ac
            boolean r5 = r0.f38632c
            if (r5 == 0) goto L1aa
            goto L1ac
        L1aa:
            r5 = r7
            goto L1ad
        L1ac:
            r5 = r1
        L1ad:
            java.lang.String r6 = "getViewLifecycleOwner(...)"
            if (r5 == 0) goto L29a
            boolean r5 = r0.f38632c
            java.lang.String r8 = "recyclerView"
            if (r5 == 0) goto L1d5
            com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView r5 = r0.f38635f
            if (r5 == 0) goto L1d1
            androidx.lifecycle.C r8 = r0.getViewLifecycleOwner()
            kotlin.jvm.internal.l.f(r8, r6)
            com.apple.android.music.viewmodel.FloatingElementsViewModel r9 = r0.getFloatingElementsViewModel()
            androidx.lifecycle.H r9 = r9.getContainerBottomGradientOverlayColor()
            r10 = 24
            com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.a.c(r5, r8, r9, r7, r10)
            goto L298
        L1d1:
            kotlin.jvm.internal.l.m(r8)
            throw r3
        L1d5:
            boolean r5 = r0.isAddMusicMode()
            if (r5 != 0) goto L298
            androidx.fragment.app.t r5 = r0.getActivity()
            if (r5 == 0) goto L298
            androidx.fragment.app.t r5 = r0.getActivity()
            boolean r9 = r5 instanceof com.apple.android.music.common.activity.TopNavigationActivity
            if (r9 == 0) goto L1ec
            com.apple.android.music.common.activity.TopNavigationActivity r5 = (com.apple.android.music.common.activity.TopNavigationActivity) r5
            goto L1ed
        L1ec:
            r5 = r3
        L1ed:
            if (r5 == 0) goto L27d
            r9 = 2131361956(0x7f0a00a4, float:1.8343679E38)
            android.view.View r10 = r5.findViewById(r9)
            if (r10 == 0) goto L235
            int r10 = r10.getVisibility()
            if (r10 != 0) goto L235
            android.view.View r5 = r5.findViewById(r9)
            if (r5 == 0) goto L233
            int r9 = r5.getHeight()
            android.view.ViewGroup$LayoutParams r10 = r5.getLayoutParams()
            boolean r11 = r10 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r11 == 0) goto L213
            android.view.ViewGroup$MarginLayoutParams r10 = (android.view.ViewGroup.MarginLayoutParams) r10
            goto L214
        L213:
            r10 = r3
        L214:
            if (r10 == 0) goto L219
            int r10 = r10.topMargin
            goto L21a
        L219:
            r10 = r7
        L21a:
            int r9 = r9 + r10
            android.view.ViewGroup$LayoutParams r5 = r5.getLayoutParams()
            boolean r10 = r5 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r10 == 0) goto L226
            android.view.ViewGroup$MarginLayoutParams r5 = (android.view.ViewGroup.MarginLayoutParams) r5
            goto L227
        L226:
            r5 = r3
        L227:
            if (r5 == 0) goto L22c
            int r5 = r5.bottomMargin
            goto L22d
        L22c:
            r5 = r7
        L22d:
            int r9 = r9 + r5
            java.lang.Integer r5 = java.lang.Integer.valueOf(r9)
            goto L27d
        L233:
            r5 = r3
            goto L27d
        L235:
            r9 = 2131361952(0x7f0a00a0, float:1.834367E38)
            android.view.View r10 = r5.findViewById(r9)
            if (r10 == 0) goto L279
            int r10 = r10.getVisibility()
            if (r10 != 0) goto L279
            android.view.View r5 = r5.findViewById(r9)
            if (r5 == 0) goto L233
            int r9 = r5.getHeight()
            android.view.ViewGroup$LayoutParams r10 = r5.getLayoutParams()
            boolean r11 = r10 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r11 == 0) goto L259
            android.view.ViewGroup$MarginLayoutParams r10 = (android.view.ViewGroup.MarginLayoutParams) r10
            goto L25a
        L259:
            r10 = r3
        L25a:
            if (r10 == 0) goto L25f
            int r10 = r10.topMargin
            goto L260
        L25f:
            r10 = r7
        L260:
            int r9 = r9 + r10
            android.view.ViewGroup$LayoutParams r5 = r5.getLayoutParams()
            boolean r10 = r5 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r10 == 0) goto L26c
            android.view.ViewGroup$MarginLayoutParams r5 = (android.view.ViewGroup.MarginLayoutParams) r5
            goto L26d
        L26c:
            r5 = r3
        L26d:
            if (r5 == 0) goto L272
            int r5 = r5.bottomMargin
            goto L273
        L272:
            r5 = r7
        L273:
            int r9 = r9 + r5
            java.lang.Integer r5 = java.lang.Integer.valueOf(r9)
            goto L27d
        L279:
            java.lang.Integer r5 = java.lang.Integer.valueOf(r7)
        L27d:
            com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView r5 = r0.f38635f
            if (r5 == 0) goto L294
            androidx.lifecycle.C r8 = r0.getViewLifecycleOwner()
            kotlin.jvm.internal.l.f(r8, r6)
            com.apple.android.music.viewmodel.FloatingElementsViewModel r9 = r0.getFloatingElementsViewModel()
            androidx.lifecycle.H r9 = r9.getContainerBottomGradientOverlayColor()
            com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.a.d(r5, r8, r9, r1)
            goto L298
        L294:
            kotlin.jvm.internal.l.m(r8)
            throw r3
        L298:
            r0.f38633d = r1
        L29a:
            java.lang.String r5 = r2.getId()
            if (r5 == 0) goto L458
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r5 = r0.w1()
            r5.getLaunchMode()
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r5 = r2.getLibraryAttributes()
            if (r5 == 0) goto L2b0
            r5.getInMyLibrary()
        L2b0:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r5 = r2.getLibraryAttributes()
            if (r5 == 0) goto L2b9
            r5.isDownloaded()
        L2b9:
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r5 = r0.w1()
            int r5 = r5.getLaunchMode()
            com.apple.android.music.mediaapi.models.internals.Attributes r8 = r2.getAttributes()
            if (r8 == 0) goto L2d2
            java.lang.Integer r8 = r8.getTrackCount()
            if (r8 == 0) goto L2d2
            int r8 = r8.intValue()
            goto L2d3
        L2d2:
            r8 = r7
        L2d3:
            r0.getId()
            r2.getLibraryAttributes()
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r9 = r2.getLibraryAttributes()
            boolean r10 = r9 instanceof com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes
            if (r10 == 0) goto L2e4
            com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes r9 = (com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes) r9
            goto L2e5
        L2e4:
            r9 = r3
        L2e5:
            if (r9 == 0) goto L2ec
            int r9 = r9.getLibraryItemCount()
            goto L2ed
        L2ec:
            r9 = r7
        L2ed:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r10 = r2.getLibraryAttributes()
            boolean r11 = r10 instanceof com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes
            if (r11 == 0) goto L2f8
            com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes r10 = (com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes) r10
            goto L2f9
        L2f8:
            r10 = r3
        L2f9:
            if (r10 == 0) goto L2fe
            r10.getDownloadedItemCount()
        L2fe:
            if (r5 != r1) goto L302
        L300:
            r5 = r1
            goto L30a
        L302:
            if (r8 <= 0) goto L309
            if (r9 <= 0) goto L309
            if (r8 != r9) goto L309
            goto L300
        L309:
            r5 = r7
        L30a:
            r0.getId()
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r8 = r2.getLibraryAttributes()
            if (r8 == 0) goto L316
            r8.setInMyLibrary(r5)
        L316:
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r5 = r0.w1()
            int r5 = r5.getLaunchMode()
            boolean r5 = x1(r2, r5)
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r8 = r2.getLibraryAttributes()
            if (r8 == 0) goto L32b
            r8.setDownloaded(r5)
        L32b:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r5 = r2.getLibraryAttributes()
            if (r5 == 0) goto L33a
            int r5 = r5.getActionButtonState()
            r8 = 2
            if (r5 != r8) goto L33a
            r5 = r1
            goto L33b
        L33a:
            r5 = r7
        L33b:
            r0.t1()
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r8 = r0.w1()
            r8.getHighlightedTrackId()
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r8 = r0.w1()
            java.lang.String r8 = r8.getHighlightedTrackId()
            if (r8 == 0) goto L44f
            java.util.Map r9 = r2.getRelationships()
            if (r9 == 0) goto L44c
            java.lang.String r10 = "tracks"
            java.lang.Object r9 = r9.get(r10)
            com.apple.android.music.mediaapi.models.internals.Relationship r9 = (com.apple.android.music.mediaapi.models.internals.Relationship) r9
            if (r9 == 0) goto L44c
            com.apple.android.music.mediaapi.models.MediaEntity[] r9 = r9.getEntities()
            if (r9 == 0) goto L44c
            android.view.View r10 = r0.getView()
            if (r10 == 0) goto L44f
            androidx.fragment.app.t r10 = r0.getActivity()
            if (r10 == 0) goto L37f
            androidx.fragment.app.H r10 = r10.M()
            if (r10 == 0) goto L37f
            boolean r10 = r10.Q()
            if (r10 != r1) goto L37f
            goto L44f
        L37f:
            int r10 = r9.length
            r11 = r7
        L381:
            if (r11 >= r10) goto L44f
            r12 = r9[r11]
            r12.getTitle()
            r12.getId()
            r12.getPersistentId()
            java.lang.String r13 = r12.getId()
            boolean r13 = r8.equals(r13)
            if (r13 == 0) goto L449
            com.apple.android.music.collection.mediaapi.controller.AlbumPageController r8 = r0.f38637h
            if (r8 == 0) goto L445
            java.lang.String r4 = r8.constructTrackItemId(r12)
            q7.c r8 = new q7.c
            r8.<init>(r12)
            r8.p(r4)
            long r8 = r8.f37592a
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r4 = r0.w1()
            r4.isPlayableOnLoad()
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r4 = r0.w1()
            boolean r4 = r4.isPlayableOnLoad()
            if (r4 == 0) goto L427
            r12.getTitle()
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r4 = r2.getLibraryAttributes()
            boolean r10 = r4 instanceof com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes
            if (r10 == 0) goto L3c9
            com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes r4 = (com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes) r4
            goto L3ca
        L3c9:
            r4 = r3
        L3ca:
            if (r4 == 0) goto L3cf
            r4.getLibraryItemCount()
        L3cf:
            com.apple.android.music.model.CollectionItemView r14 = r2.toCollectionItemView(r3)
            com.apple.android.music.model.CollectionItemView r15 = r12.toCollectionItemView(r3)
            F9.a$b r2 = new F9.a$b
            r2.<init>()
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r4 = r0.w1()
            boolean r4 = r4.isShowOfflineContentOnly()
            r2.f4110a = r4
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r4 = r0.w1()
            int r4 = r4.getLaunchMode()
            if (r4 != r1) goto L3f2
            r4 = r1
            goto L3f3
        L3f2:
            r4 = r7
        L3f3:
            r2.f4114e = r4
            F9.a r12 = new F9.a
            r12.<init>(r2)
            android.content.Context r13 = r0.requireContext()
            java.lang.String r2 = "requireContext(...)"
            kotlin.jvm.internal.l.f(r13, r2)
            com.apple.android.music.player.L0 r2 = com.apple.android.music.player.L0.f45981a
            r2.getClass()
            r20 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 1
            com.apple.android.music.player.L0.r(r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r2 = r0.w1()
            r2.setPlayableOnLoad(r7)
            android.os.Bundle r2 = r0.getArguments()
            if (r2 == 0) goto L427
            java.lang.String r4 = "playableOnLoad"
            r2.putBoolean(r4, r7)
        L427:
            androidx.lifecycle.C r2 = r0.getViewLifecycleOwner()
            kotlin.jvm.internal.l.f(r2, r6)
            androidx.lifecycle.x r2 = E.a.g(r2)
            com.apple.android.music.collection.mediaapi.fragment.p r4 = new com.apple.android.music.collection.mediaapi.fragment.p
            r4.<init>(r8, r0, r3)
            r6 = 3
            Nj.J0 r2 = Nj.C1699g.c(r2, r3, r3, r4, r6)
            Sa.C r3 = new Sa.C
            r3.<init>(r1)
            r2.G(r3)
            goto L44f
        L445:
            kotlin.jvm.internal.l.m(r4)
            throw r3
        L449:
            int r11 = r11 + r1
            goto L381
        L44c:
            r2.getTitle()
        L44f:
            r0.v1()
            if (r5 != 0) goto L45e
            r0.invalidateOptionsMenu()
            goto L45e
        L458:
            r0.initLoadContent()
            r0.invalidateOptionsMenu()
        L45e:
            com.apple.android.music.figarometrics.events.PageRenderEvent r0 = r0.metricsPageRenderEvent
            if (r0 == 0) goto L469
            long r1 = java.lang.System.currentTimeMillis()
            r0.setPrimaryDataParseEndTime(r1)
        L469:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L46c:
            kotlin.jvm.internal.l.m(r4)
            throw r3
        L470:
            kotlin.jvm.internal.l.m(r4)
            throw r3
        L474:
            kotlin.jvm.internal.l.m(r4)
            throw r3
        L478:
            kotlin.jvm.internal.l.m(r4)
            throw r3
        L47c:
            kotlin.jvm.internal.l.m(r4)
            throw r3
        L480:
            kotlin.jvm.internal.l.m(r4)
            throw r3
    }

    public static boolean x1(com.apple.android.music.mediaapi.models.Album r6, int r7) {
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r6.getAttributes()
            r1 = 0
            if (r0 == 0) goto L12
            java.lang.Integer r0 = r0.getTrackCount()
            if (r0 == 0) goto L12
            int r0 = r0.intValue()
            goto L13
        L12:
            r0 = r1
        L13:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r2 = r6.getLibraryAttributes()
            boolean r3 = r2 instanceof com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes
            r4 = 0
            if (r3 == 0) goto L1f
            com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes r2 = (com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes) r2
            goto L20
        L1f:
            r2 = r4
        L20:
            if (r2 == 0) goto L27
            int r2 = r2.getLibraryItemCount()
            goto L28
        L27:
            r2 = r1
        L28:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r3 = r6.getLibraryAttributes()
            boolean r5 = r3 instanceof com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes
            if (r5 == 0) goto L33
            com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes r3 = (com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes) r3
            goto L34
        L33:
            r3 = r4
        L34:
            if (r3 == 0) goto L3b
            int r3 = r3.getDownloadedItemCount()
            goto L3c
        L3b:
            r3 = r1
        L3c:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r6 = r6.getLibraryAttributes()
            boolean r5 = r6 instanceof com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes
            if (r5 == 0) goto L47
            r4 = r6
            com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes r4 = (com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes) r4
        L47:
            if (r4 == 0) goto L4e
            int r6 = r4.getAvailableItemCount()
            goto L4f
        L4e:
            r6 = r1
        L4f:
            r4 = 1
            if (r7 != r4) goto L5b
            if (r2 <= 0) goto L64
            if (r3 <= 0) goto L64
            if (r6 <= 0) goto L64
            if (r6 != r3) goto L64
            goto L63
        L5b:
            if (r0 <= 0) goto L64
            if (r3 <= 0) goto L64
            if (r6 <= 0) goto L64
            if (r6 != r3) goto L64
        L63:
            return r4
        L64:
            return r1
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
            goto L30
        L7:
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r1 = r3.w1()
            com.apple.android.music.mediaapi.models.Album r1 = r1.getData()
            lb.a r2 = Oc.c.h()
            mb.a r2 = r2.f()
            mb.b r2 = (p262mb.b) r2
            boolean r0 = r2.h(r0)
            if (r0 != 0) goto L32
            if (r1 == 0) goto L30
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r3 = r3.w1()
            int r3 = r3.getLaunchMode()
            boolean r3 = x1(r1, r3)
            if (r3 == 0) goto L30
            goto L32
        L30:
            r3 = 0
            return r3
        L32:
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
            java.lang.String r1 = "Album_"
            java.lang.String r1 = r1.concat(r0)
            return r1
        Ld:
            java.lang.String r1 = super.getMetricPage()
            return r1
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.util.HashMap<java.lang.String, java.lang.Object> getMetricPageDetails() {
            r1 = this;
            java.util.HashMap<java.lang.String, java.lang.Object> r0 = r1.f38631b
            if (r0 != 0) goto L9
            java.util.HashMap r1 = super.getMetricPageDetails()
            return r1
        L9:
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageId() {
            r3 = this;
            android.os.Bundle r0 = r3.getArguments()
            if (r0 == 0) goto Ld
            java.lang.String r1 = "adamId"
            java.lang.String r0 = r0.getString(r1)
            goto Le
        Ld:
            r0 = 0
        Le:
            android.os.Bundle r1 = r3.getArguments()
            if (r1 == 0) goto L1b
            java.lang.String r2 = "launchMode"
            int r1 = r1.getInt(r2)
            goto L1c
        L1b:
            r1 = 0
        L1c:
            r2 = 1
            if (r1 != r2) goto L22
            java.lang.String r3 = "LibraryItem"
            return r3
        L22:
            if (r0 != 0) goto L27
            java.lang.String r3 = r3.f38630a
            return r3
        L27:
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageType() {
            r0 = this;
            java.lang.String r0 = "Album"
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageUrl() {
            r0 = this;
            java.lang.String r0 = ""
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
            com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView r0 = r0.f38635f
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
            ai.t r0 = r0.f38625V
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

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void observeChangesForNavigationFragment() {
            r3 = this;
            super.observeChangesForNavigationFragment()
            com.apple.android.music.viewmodel.d r0 = r3.observeChangesFromActivity
            if (r0 == 0) goto L15
            androidx.lifecycle.C r1 = r3.getViewLifecycleOwner()
            com.apple.android.music.collection.mediaapi.fragment.AlbumFragment$observeChangesForNavigationFragment$1 r2 = new com.apple.android.music.collection.mediaapi.fragment.AlbumFragment$observeChangesForNavigationFragment$1
            r2.<init>(r3, r1)
            r3 = 63
            r0.observeEvent(r3, r2)
        L15:
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    @p020ai.InterfaceC2824d
    public final void onActivityCreated(android.os.Bundle r13) {
            r12 = this;
            r0 = 4
            super.onActivityCreated(r13)
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r13 = r12.w1()
            int r1 = p258m7.f.f65148k
            m7.f r1 = m7.f.a.d()
            r13.updateColorScheme(r1)
            b8.c r13 = new b8.c
            androidx.fragment.app.t r1 = r12.requireActivity()
            java.lang.String r2 = "requireActivity(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            com.apple.android.music.collection.mediaapi.fragment.AlbumFragment$e r3 = r12.f38626W
            r13.<init>(r1, r3)
            r12.f38640x = r13
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r13 = r12.w1()
            boolean r1 = r12.isAddMusicMode()
            r13.setAddMusicMode(r1)
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r5 = r12.w1()
            androidx.lifecycle.C r6 = r12.getViewLifecycleOwner()
            boolean r7 = r12.isAddMusicMode()
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r13 = r12.w1()
            J9.a r8 = r13.getPlaylistSession()
            b8.c r9 = r12.f38640x
            r13 = 0
            if (r9 == 0) goto L1de
            com.apple.android.music.collection.mediaapi.fragment.AlbumFragment$c r3 = new com.apple.android.music.collection.mediaapi.fragment.AlbumFragment$c
            r4 = r12
            r3.<init>(r4, r5, r6, r7, r8, r9)
            r4.f38638j = r3
            com.apple.android.music.collection.mediaapi.controller.AlbumPageController r5 = new com.apple.android.music.collection.mediaapi.controller.AlbumPageController
            androidx.fragment.app.t r6 = r4.requireActivity()
            kotlin.jvm.internal.l.f(r6, r2)
            com.apple.android.music.collection.mediaapi.fragment.AlbumFragment$c r7 = r4.f38638j
            if (r7 == 0) goto L1d8
            com.apple.android.music.collection.mediaapi.controller.b r8 = new com.apple.android.music.collection.mediaapi.controller.b
            android.content.Context r12 = r4.requireContext()
            java.lang.String r1 = "requireContext(...)"
            kotlin.jvm.internal.l.f(r12, r1)
            boolean r1 = r4.isAddMusicMode()
            boolean r2 = r4.isDownloadedMusicMode()
            J9.a r3 = r4.getPlaylistSession()
            if (r3 == 0) goto L7e
            boolean r3 = r3.C()
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            goto L7f
        L7e:
            r3 = r13
        L7f:
            r8.<init>(r12, r1, r2, r3)
            com.apple.android.music.viewmodel.FloatingElementsViewModel r9 = r4.getFloatingElementsViewModel()
            android.os.Bundle r10 = r4.getArguments()
            androidx.lifecycle.C r11 = r4.getViewLifecycleOwner()
            java.lang.String r12 = "getViewLifecycleOwner(...)"
            kotlin.jvm.internal.l.f(r11, r12)
            r5.<init>(r6, r7, r8, r9, r10, r11)
            r4.f38637h = r5
            com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView r1 = r4.f38635f
            java.lang.String r2 = "recyclerView"
            if (r1 == 0) goto L1d4
            com.airbnb.epoxy.s r3 = r5.getAdapter()
            r1.setAdapter(r3)
            boolean r1 = r4.isAddMusicMode()
            if (r1 != 0) goto Lc3
            android.graphics.drawable.Drawable r1 = Ia.d.f7557a
            com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView r1 = r4.f38635f
            if (r1 == 0) goto Lbf
            com.apple.android.music.collection.mediaapi.controller.AlbumPageController r2 = r4.f38637h
            if (r2 == 0) goto Lb9
            Ia.d.a.b(r1, r2)
            goto Lc3
        Lb9:
            java.lang.String r12 = "albumPageController"
            kotlin.jvm.internal.l.m(r12)
            throw r13
        Lbf:
            kotlin.jvm.internal.l.m(r2)
            throw r13
        Lc3:
            android.os.Bundle r1 = r4.getArguments()
            r2 = 0
            if (r1 == 0) goto Ld0
            java.lang.String r3 = "intent_key_fragments_to_pop"
            int r2 = r1.getInt(r3, r2)
        Ld0:
            r4.numOfFragmentsToPop = r2
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r1 = r4.w1()
            android.os.Bundle r2 = r4.getArguments()
            r1.withArguments(r2)
            android.content.Context r1 = r4.getContext()
            boolean r1 = r1 instanceof com.apple.android.music.common.activity.BaseActivity
            if (r1 == 0) goto Lf7
            java.lang.ref.WeakReference r1 = new java.lang.ref.WeakReference
            android.content.Context r2 = r4.getContext()
            java.lang.String r3 = "null cannot be cast to non-null type com.apple.android.music.common.activity.BaseActivity"
            kotlin.jvm.internal.l.e(r2, r3)
            com.apple.android.music.common.activity.BaseActivity r2 = (com.apple.android.music.common.activity.BaseActivity) r2
            t8.e r2 = r2.f41165q0
            r1.<init>(r2)
        Lf7:
            com.apple.android.music.common.views.Loader r1 = r4.l
            java.lang.String r2 = "loaderView"
            if (r1 == 0) goto L1d0
            boolean r1 = r1.isShown()
            if (r1 != 0) goto L110
            com.apple.android.music.common.views.Loader r1 = r4.l
            if (r1 == 0) goto L10c
            r2 = 1
            r1.e(r2)
            goto L110
        L10c:
            kotlin.jvm.internal.l.m(r2)
            throw r13
        L110:
            android.os.Bundle r1 = r4.getArguments()
            if (r1 == 0) goto L124
            java.lang.String r2 = "intent_destination_id"
            r3 = 2131362547(0x7f0a02f3, float:1.8344878E38)
            int r1 = r1.getInt(r2, r3)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            goto L125
        L124:
            r1 = r13
        L125:
            if (r1 != 0) goto L128
            goto L14b
        L128:
            int r1 = r1.intValue()
            r2 = 2131361944(0x7f0a0098, float:1.8343655E38)
            if (r1 != r2) goto L14b
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r1 = r4.w1()
            androidx.lifecycle.H r1 = r1.loadAlbumBySong()
            androidx.lifecycle.C r2 = r4.getViewLifecycleOwner()
            Sb.K1 r3 = new Sb.K1
            r5 = 2
            r3.<init>(r4, r5)
            com.apple.android.music.collection.mediaapi.fragment.AlbumFragment$sam$androidx_lifecycle_Observer$0 r5 = new com.apple.android.music.collection.mediaapi.fragment.AlbumFragment$sam$androidx_lifecycle_Observer$0
            r5.<init>(r3)
            r1.observe(r2, r5)
        L14b:
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r1 = r4.w1()
            androidx.lifecycle.MutableLiveData r1 = r1.getSaveRecyclerViewStatusLiveData()
            androidx.lifecycle.C r2 = r4.getViewLifecycleOwner()
            Sb.F5 r3 = new Sb.F5
            r3.<init>(r4, r0)
            com.apple.android.music.collection.mediaapi.fragment.AlbumFragment$sam$androidx_lifecycle_Observer$0 r5 = new com.apple.android.music.collection.mediaapi.fragment.AlbumFragment$sam$androidx_lifecycle_Observer$0
            r5.<init>(r3)
            r1.observe(r2, r5)
            ai.t r1 = p202ja.C5107c.f60728X
            java.lang.Object r1 = r1.getValue()
            Qj.x0 r1 = (Qj.x0) r1
            r2 = 3
            androidx.lifecycle.CoroutineLiveData r1 = androidx.lifecycle.C2916n.b(r1, r13, r2)
            androidx.lifecycle.C r3 = r4.getViewLifecycleOwner()
            com.apple.android.music.collection.mediaapi.fragment.j r5 = r4.f38628Y
            r1.observe(r3, r5)
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r1 = r4.w1()
            androidx.lifecycle.H r1 = r1.getResult()
            androidx.lifecycle.C r3 = r4.getViewLifecycleOwner()
            Z.k r5 = new Z.k
            r5.<init>(r4, r0)
            com.apple.android.music.collection.mediaapi.fragment.AlbumFragment$sam$androidx_lifecycle_Observer$0 r0 = new com.apple.android.music.collection.mediaapi.fragment.AlbumFragment$sam$androidx_lifecycle_Observer$0
            r0.<init>(r5)
            r1.observe(r3, r0)
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r0 = r4.w1()
            androidx.lifecycle.MutableLiveData r0 = r0.getErrorLiveData()
            androidx.lifecycle.C r1 = r4.getViewLifecycleOwner()
            com.apple.android.music.collection.mediaapi.fragment.i r3 = r4.f38627X
            r0.observe(r1, r3)
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r0 = r4.w1()
            androidx.lifecycle.MutableLiveData r0 = r0.getInvalidateOptionsMenuLiveData()
            androidx.lifecycle.C r1 = r4.getViewLifecycleOwner()
            com.apple.android.music.collection.mediaapi.fragment.k r3 = r4.f38629Z
            r0.observe(r1, r3)
            androidx.lifecycle.C r0 = r4.getViewLifecycleOwner()
            kotlin.jvm.internal.l.f(r0, r12)
            androidx.lifecycle.x r12 = E.a.g(r0)
            com.apple.android.music.collection.mediaapi.fragment.l r0 = new com.apple.android.music.collection.mediaapi.fragment.l
            r0.<init>(r4, r13)
            Nj.C1699g.c(r12, r13, r13, r0, r2)
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r12 = r4.w1()
            r12.loadAlbumData()
            return
        L1d0:
            kotlin.jvm.internal.l.m(r2)
            throw r13
        L1d4:
            kotlin.jvm.internal.l.m(r2)
            throw r13
        L1d8:
            java.lang.String r12 = "albumCallbacks"
            kotlin.jvm.internal.l.m(r12)
            throw r13
        L1de:
            java.lang.String r12 = "previewPlayer"
            kotlin.jvm.internal.l.m(r12)
            throw r13
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onAddToLibraryFailedMLEvent(com.apple.android.music.medialibrary.events.AddToLibraryFailedMLEvent r2) {
            r1 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.collection.mediaapi.fragment.B r1 = r1.f38639k
            if (r1 == 0) goto Lc
            r1.c(r2)
        Lc:
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onAddToLibrarySuccessMLEvent(com.apple.android.music.medialibrary.events.AddToLibrarySuccessMLEvent r2) {
            r1 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.collection.mediaapi.fragment.B r1 = r1.f38639k
            if (r1 == 0) goto Lc
            r1.d(r2)
        Lc:
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onBottomSheetCollapsed() {
            r0 = this;
            super.onBottomSheetCollapsed()
            com.apple.android.music.collection.mediaapi.controller.AlbumPageController r0 = r0.f38637h
            if (r0 == 0) goto Lb
            r0.restartMotion()
            return
        Lb:
            java.lang.String r0 = "albumPageController"
            kotlin.jvm.internal.l.m(r0)
            r0 = 0
            throw r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onBottomSheetExpanded() {
            r0 = this;
            super.onBottomSheetExpanded()
            com.apple.android.music.collection.mediaapi.controller.AlbumPageController r0 = r0.f38637h
            if (r0 == 0) goto Lb
            r0.pauseMotion()
            return
        Lb:
            java.lang.String r0 = "albumPageController"
            kotlin.jvm.internal.l.m(r0)
            r0 = 0
            throw r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p182ia.a.InterfaceC0705a
    public final void onBrowserConnected(J4.C1483x r2) {
            r1 = this;
            java.lang.String r0 = "mediaBrowser"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.v1()
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(android.os.Bundle r4) {
            r3 = this;
            super.onCreate(r4)
            p182ia.a.a(r3)
            com.apple.android.music.figarometrics.events.PageRenderEvent r0 = new com.apple.android.music.figarometrics.events.PageRenderEvent
            r0.<init>(r3)
            r3.metricsPageRenderEvent = r0
            if (r4 != 0) goto L16
            long r1 = java.lang.System.currentTimeMillis()
            r0.setPageRequestTime(r1)
        L16:
            androidx.lifecycle.d0 r3 = r3.f38623T
            java.lang.Object r3 = r3.getValue()
            com.apple.android.music.common.BaseActivityFragmentViewModel r3 = (com.apple.android.music.common.BaseActivityFragmentViewModel) r3
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final android.view.View onCreateView(android.view.LayoutInflater r6, android.view.ViewGroup r7, android.os.Bundle r8) {
            r5 = this;
            java.lang.String r0 = "inflater"
            kotlin.jvm.internal.l.g(r6, r0)
            super.onCreateView(r6, r7, r8)
            java.lang.String r8 = "album_detail"
            r5.pushPlayActivityFeatureName(r8)
            q8.W2 r8 = androidx.databinding.g.f30585b
            r0 = 2131558481(0x7f0d0051, float:1.874228E38)
            r1 = 0
            androidx.databinding.ViewDataBinding r6 = androidx.databinding.g.d(r6, r0, r7, r1, r8)
            q8.p0 r6 = (p338q8.AbstractC6053p0) r6
            r5.f38634e = r6
            boolean r6 = r5.isAddMusicMode()
            r7 = 1
            r8 = 0
            java.lang.String r0 = "mBinding"
            if (r6 != 0) goto L45
            q8.p0 r6 = r5.f38634e
            if (r6 == 0) goto L41
            p1.i1$c r2 = p1.i1.c.f67935a
            androidx.compose.ui.platform.ComposeView r6 = r6.f73165Z
            r6.setViewCompositionStrategy(r2)
            com.apple.android.music.collection.mediaapi.fragment.AlbumFragment$d r2 = new com.apple.android.music.collection.mediaapi.fragment.AlbumFragment$d
            r2.<init>(r5)
            H0.h r3 = new H0.h
            r4 = 518942327(0x1eee6e77, float:2.5244917E-20)
            r3.<init>(r4, r2, r7)
            r6.setContent(r3)
            goto L45
        L41:
            kotlin.jvm.internal.l.m(r0)
            throw r8
        L45:
            q8.p0 r6 = r5.f38634e
            if (r6 == 0) goto L11b
            android.view.View r2 = r6.f30564d
            boolean r3 = r2 instanceof android.view.ViewGroup
            if (r3 == 0) goto L52
            android.view.ViewGroup r2 = (android.view.ViewGroup) r2
            goto L53
        L52:
            r2 = r8
        L53:
            r5.rootView = r2
            com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView r6 = r6.f73168c0
            r5.f38635f = r6
            r5.setDisplayOfflineBanner(r1)
            q8.p0 r6 = r5.f38634e
            if (r6 == 0) goto L117
            com.apple.android.music.library.FastScroller r6 = r6.f73164Y
            r5.f38636g = r6
            java.lang.String r2 = "fastScroller"
            if (r6 == 0) goto L113
            com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView r3 = r5.f38635f
            java.lang.String r4 = "recyclerView"
            if (r3 == 0) goto L10f
            r6.setRecyclerView(r3)
            com.apple.android.music.library.FastScroller r6 = r5.f38636g
            if (r6 == 0) goto L10b
            r6.setActivated(r1)
            com.apple.android.music.library.FastScroller r6 = r5.f38636g
            if (r6 == 0) goto L107
            com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView r1 = r5.f38635f
            if (r1 == 0) goto L103
            com.apple.android.music.library.FastScroller$d r3 = new com.apple.android.music.library.FastScroller$d
            r3.<init>(r1, r6)
            int r1 = r6.getHeight()
            if (r1 == 0) goto L91
            int r1 = r6.getHeight()
            r3.f43658c = r1
        L91:
            r6.setScrollListener(r3)
            com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView r6 = r5.f38635f
            if (r6 == 0) goto Lff
            androidx.recyclerview.widget.LinearLayoutManager r1 = new androidx.recyclerview.widget.LinearLayoutManager
            r6.getContext()
            r1.<init>(r7)
            r6.setLayoutManager(r1)
            q8.p0 r6 = r5.f38634e
            if (r6 == 0) goto Lfb
            q8.Vf r7 = r6.f73166a0
            com.apple.android.music.common.views.Loader r7 = r7.f71396X
            r5.l = r7
            q8.T0 r6 = r6.f73167b0
            android.view.View r6 = r6.f30564d
            r5.f38641y = r6
            boolean r6 = p202ja.C5107c.c()
            if (r6 == 0) goto Lc9
            q8.p0 r6 = r5.f38634e
            if (r6 == 0) goto Lc5
            androidx.constraintlayout.widget.ConstraintLayout r6 = r6.f73163X
            r7 = 8
            r6.setVisibility(r7)
            goto Lc9
        Lc5:
            kotlin.jvm.internal.l.m(r0)
            throw r8
        Lc9:
            com.apple.android.music.library.FastScroller r6 = r5.f38636g
            if (r6 == 0) goto Lf7
            r6.bringToFront()
            k7.e r6 = new k7.e
            r6.<init>()
            r5.f38619H = r6
            android.content.Context r6 = r5.getContext()
            N8.q r6 = com.apple.android.music.metrics.b.p(r6)
            r5.f38620L = r6
            com.apple.android.music.collection.mediaapi.fragment.B r6 = new com.apple.android.music.collection.mediaapi.fragment.B
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r7 = r5.w1()
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r8 = r5.w1()
            u3.a r8 = androidx.lifecycle.c0.a(r8)
            r6.<init>(r7, r8)
            r5.f38639k = r6
            android.view.ViewGroup r5 = r5.rootView
            return r5
        Lf7:
            kotlin.jvm.internal.l.m(r2)
            throw r8
        Lfb:
            kotlin.jvm.internal.l.m(r0)
            throw r8
        Lff:
            kotlin.jvm.internal.l.m(r4)
            throw r8
        L103:
            kotlin.jvm.internal.l.m(r4)
            throw r8
        L107:
            kotlin.jvm.internal.l.m(r2)
            throw r8
        L10b:
            kotlin.jvm.internal.l.m(r2)
            throw r8
        L10f:
            kotlin.jvm.internal.l.m(r4)
            throw r8
        L113:
            kotlin.jvm.internal.l.m(r2)
            throw r8
        L117:
            kotlin.jvm.internal.l.m(r0)
            throw r8
        L11b:
            kotlin.jvm.internal.l.m(r0)
            throw r8
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroy() {
            r0 = this;
            super.onDestroy()
            p182ia.a.f(r0)
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroyView() {
            r3 = this;
            super.onDestroyView()
            b8.c r0 = r3.f38640x
            r1 = 0
            if (r0 == 0) goto L1e
            com.apple.android.music.playback.controller.SimpleMediaPlayerController r2 = r0.f35390b
            r2.stop()
            r0.c()
            b8.c r0 = r3.f38640x
            if (r0 == 0) goto L18
            r0.b()
            goto L1e
        L18:
            java.lang.String r3 = "previewPlayer"
            kotlin.jvm.internal.l.m(r3)
            throw r1
        L1e:
            int r0 = p258m7.f.f65148k
            m7.f r0 = m7.f.a.d()
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r2 = r3.w1()
            r2.updateColorScheme(r0)
            r0 = 0
            r3.f38633d = r0
            com.apple.android.music.collection.mediaapi.controller.AlbumPageController r3 = r3.f38637h
            if (r3 == 0) goto L36
            r3.clear()
            return
        L36:
            java.lang.String r3 = "albumPageController"
            kotlin.jvm.internal.l.m(r3)
            throw r1
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void onDownloadServiceProgressAvailableEvent(com.apple.android.music.download.events.DownloadServiceProgressAvailableEvent r2) {
            r1 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.l.g(r2, r0)
            super.onDownloadServiceProgressAvailableEvent(r2)
            com.apple.android.music.collection.mediaapi.fragment.B r1 = r1.f38639k     // Catch: java.lang.Exception -> L1a
            if (r1 == 0) goto L1e
            com.apple.android.music.collection.mediaapi.fragment.z r1 = r1.f38662c     // Catch: java.lang.Exception -> L1a
            Dh.b r2 = r2.a()     // Catch: java.lang.Exception -> L1a
            if (r2 == 0) goto L1e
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
    public final boolean onOptionsItemSelected(android.view.MenuItem r7) {
            r6 = this;
            java.lang.String r0 = "item"
            kotlin.jvm.internal.l.g(r7, r0)
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r0 = r6.w1()
            com.apple.android.music.mediaapi.models.Album r0 = r0.getData()
            if (r0 == 0) goto L12
            r0.getTitle()
        L12:
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r0 = r6.w1()
            com.apple.android.music.mediaapi.models.Album r0 = r0.getData()
            if (r0 == 0) goto L1f
            r0.getId()
        L1f:
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r0 = r6.w1()
            com.apple.android.music.mediaapi.models.Album r0 = r0.getData()
            if (r0 == 0) goto L2c
            r0.getPersistentId()
        L2c:
            int r0 = r7.getItemId()
            r1 = 0
            java.lang.String r2 = "albumPageController"
            r3 = 0
            r4 = 1
            switch(r0) {
                case 16908332: goto L15e;
                case 2131361917: goto L89;
                case 2131363698: goto L85;
                case 2131364299: goto L3d;
                default: goto L38;
            }
        L38:
            boolean r6 = super.onOptionsItemSelected(r7)
            return r6
        L3d:
            boolean r0 = r7.isEnabled()
            if (r0 == 0) goto L80
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r0 = r6.w1()
            com.apple.android.music.mediaapi.models.Album r0 = r0.getData()
            if (r0 == 0) goto L80
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r7 = r6.w1()
            com.apple.android.music.mediaapi.models.Album r7 = r7.getData()
            if (r7 == 0) goto L5c
            com.apple.android.music.model.CollectionItemView r7 = r7.toCollectionItemView(r1, r3)
            goto L5d
        L5c:
            r7 = r1
        L5d:
            if (r7 == 0) goto L158
            r0 = 2132019622(0x7f1409a6, float:1.9677584E38)
            java.lang.String r0 = r6.getString(r0)
            java.lang.String r3 = "getString(...)"
            kotlin.jvm.internal.l.f(r0, r3)
            com.apple.android.music.collection.mediaapi.controller.AlbumPageController r3 = r6.f38637h
            if (r3 == 0) goto L7c
            android.content.Context r6 = r6.requireContext()
            java.lang.String r1 = "requireContext(...)"
            kotlin.jvm.internal.l.f(r6, r1)
            r3.shareItem(r6, r7, r0)
            return r4
        L7c:
            kotlin.jvm.internal.l.m(r2)
            throw r1
        L80:
            boolean r6 = super.onOptionsItemSelected(r7)
            return r6
        L85:
            r6.popUntilAddMusicFragment()
            return r4
        L89:
            boolean r0 = r7.isEnabled()
            if (r0 == 0) goto L159
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r0 = r6.w1()
            com.apple.android.music.mediaapi.models.Album r0 = r0.getData()
            if (r0 == 0) goto L159
            boolean r0 = r6.f38621M
            if (r0 == 0) goto L159
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r7 = r6.w1()
            com.apple.android.music.mediaapi.models.Album r7 = r7.getData()
            if (r7 == 0) goto Lac
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r7 = r7.getLibraryAttributes()
            goto Lad
        Lac:
            r7 = r1
        Lad:
            boolean r0 = r7 instanceof com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes
            if (r0 == 0) goto Lb4
            com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes r7 = (com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes) r7
            goto Lb5
        Lb4:
            r7 = r1
        Lb5:
            if (r7 == 0) goto Lc7
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r0 = r6.w1()
            int r0 = r0.getLaunchMode()
            if (r0 != r4) goto Lc3
            r0 = r4
            goto Lc4
        Lc3:
            r0 = r3
        Lc4:
            r7.setStrictLibraryInstance(r0)
        Lc7:
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r7 = r6.w1()
            com.apple.android.music.mediaapi.models.Album r7 = r7.getData()
            if (r7 == 0) goto Ld6
            java.lang.String r7 = r7.getId()
            goto Ld7
        Ld6:
            r7 = r1
        Ld7:
            if (r7 == 0) goto L131
            int r7 = r7.length()
            if (r7 != 0) goto Le0
            goto L131
        Le0:
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r7 = r6.w1()
            com.apple.android.music.mediaapi.models.Album r7 = r7.getData()
            if (r7 == 0) goto Lef
            com.apple.android.music.model.CollectionItemView r7 = r7.toCollectionItemView(r1, r3)
            goto Lf0
        Lef:
            r7 = r1
        Lf0:
            F9.a$b r0 = new F9.a$b
            r0.<init>()
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r5 = r6.w1()
            int r5 = r5.getLaunchMode()
            if (r5 != r4) goto L101
            r5 = r4
            goto L102
        L101:
            r5 = r3
        L102:
            r0.f4114e = r5
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r5 = r6.w1()
            boolean r5 = r5.isShowOfflineContentOnly()
            r0.f4110a = r5
            com.apple.android.music.collection.mediaapi.controller.AlbumPageController r5 = r6.f38637h
            if (r5 == 0) goto L12d
            androidx.fragment.app.t r1 = r6.getActivity()
            if (r1 != 0) goto L119
            goto L158
        L119:
            F9.a r2 = new F9.a
            r2.<init>(r0)
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r6 = r6.w1()
            int r6 = r6.getLaunchMode()
            if (r6 != r4) goto L129
            r3 = r4
        L129:
            r5.showActionSheet(r1, r7, r2, r3)
            return r4
        L12d:
            kotlin.jvm.internal.l.m(r2)
            throw r1
        L131:
            androidx.fragment.app.t r6 = r6.getActivity()
            boolean r7 = r6 instanceof com.apple.android.music.common.activity.BaseActivity
            if (r7 == 0) goto L13c
            r1 = r6
            com.apple.android.music.common.activity.BaseActivity r1 = (com.apple.android.music.common.activity.BaseActivity) r1
        L13c:
            if (r1 == 0) goto L158
            com.apple.android.music.commerce.fragments.b$c r6 = new com.apple.android.music.commerce.fragments.b$c
            r6.<init>()
            r7 = 2132019085(0x7f14078d, float:1.9676495E38)
            java.lang.String r7 = r1.getString(r7)
            r6.f40223a = r7
            r7 = 2132019084(0x7f14078c, float:1.9676493E38)
            java.lang.String r7 = r1.getString(r7)
            r6.f40224b = r7
            r1.l0(r6)
        L158:
            return r4
        L159:
            boolean r6 = super.onOptionsItemSelected(r7)
            return r6
        L15e:
            boolean r6 = super.onOptionsItemSelected(r7)
            return r6
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onPause() {
            r3 = this;
            super.onPause()
            b8.c r0 = r3.f38640x
            if (r0 == 0) goto L5e
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r0 = r3.w1()
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.getItemPreviewed()
            if (r0 == 0) goto L5e
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r0 = r3.w1()
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.getItemPreviewed()
            if (r0 == 0) goto L26
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r0.getAttributes()
            if (r0 == 0) goto L26
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r0.setPreviewPlaying(r1)
        L26:
            b8.c r0 = r3.f38640x
            r1 = 0
            if (r0 == 0) goto L58
            com.apple.android.music.playback.controller.SimpleMediaPlayerController r2 = r0.f35390b
            r2.stop()
            r0.c()
            boolean r0 = r3.isAddMusicMode()
            if (r0 == 0) goto L49
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r0 = r3.w1()
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r2 = r3.w1()
            com.apple.android.music.mediaapi.models.MediaEntity r2 = r2.getItemPreviewed()
            r0.updateItemInViewModel(r2)
            goto L50
        L49:
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r0 = r3.w1()
            r0.updateCollectionPageExtraSection()
        L50:
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r3 = r3.w1()
            r3.setItemPreviewed(r1)
            return
        L58:
            java.lang.String r3 = "previewPlayer"
            kotlin.jvm.internal.l.m(r3)
            throw r1
        L5e:
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveFromLibraryFailedMLEvent(com.apple.android.music.medialibrary.events.RemoveFromLibraryFailedMLEvent r2) {
            r1 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.collection.mediaapi.fragment.B r1 = r1.f38639k
            if (r1 == 0) goto Lc
            r1.e(r2)
        Lc:
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveFromLibrarySuccessMLEvent(com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent r2) {
            r1 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.collection.mediaapi.fragment.B r1 = r1.f38639k
            if (r1 == 0) goto Lc
            r1.f(r2)
        Lc:
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveOfflineAvailableFailedMLEvent(com.apple.android.music.medialibrary.actions.RemoveOfflineAvailableMLAction.RemoveOfflineAvailableFailedMLEvent r2) {
            r1 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.collection.mediaapi.fragment.B r1 = r1.f38639k
            if (r1 == 0) goto Lc
            r1.g(r2)
        Lc:
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveOfflineAvailableSuccessMLEvent(com.apple.android.music.medialibrary.events.RemoveOfflineAvailableSuccessMLEvent r2) {
            r1 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.collection.mediaapi.fragment.B r1 = r1.f38639k
            if (r1 == 0) goto Lc
            r1.h(r2)
        Lc:
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onResume() {
            r2 = this;
            super.onResume()
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r0 = r2.w1()
            com.apple.android.music.mediaapi.models.Album r0 = r0.getData()
            if (r0 == 0) goto L29
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r0 = r0.getLibraryAttributes()
            if (r0 == 0) goto L29
            int r0 = r0.getActionButtonState()
            r1 = 2
            if (r0 != r1) goto L29
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r0 = r2.w1()
            r1 = 0
            r0.reloadData(r1)
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r2 = r2.w1()
            r2.invalidateOptionsMenu()
        L29:
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onSetOfflineAvailableSuccessMLEvent(com.apple.android.music.medialibrary.events.SetOfflineAvailableSuccessMLEvent r2) {
            r1 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.collection.mediaapi.fragment.B r1 = r1.f38639k
            if (r1 == 0) goto L1a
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
            r2 = this;
            super.onStart()
            com.apple.android.music.collection.mediaapi.fragment.B r0 = r2.f38639k
            if (r0 == 0) goto Lc
            com.apple.android.music.collection.mediaapi.fragment.z r0 = r0.f38662c
            com.apple.android.music.download.controller.a.q(r0)
        Lc:
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r0 = com.apple.android.music.playback.preferences.MediaPlaybackPreferences.getInstance()
            boolean r0 = r0.areMusicVideosAllowed()
            boolean r1 = r2.areMusicVideosAllowed
            if (r0 == r1) goto L2a
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r0 = com.apple.android.music.playback.preferences.MediaPlaybackPreferences.getInstance()
            boolean r0 = r0.areMusicVideosAllowed()
            r2.areMusicVideosAllowed = r0
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r0 = r2.w1()
            r1 = 0
            r0.reloadData(r1)
        L2a:
            r2.t1()
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStop() {
            r2 = this;
            super.onStop()
            com.apple.android.music.collection.mediaapi.fragment.B r0 = r2.f38639k
            if (r0 == 0) goto Lc
            com.apple.android.music.collection.mediaapi.fragment.z r0 = r0.f38662c
            com.apple.android.music.download.controller.a.u(r0)
        Lc:
            boolean r0 = r2.y1()
            if (r0 == 0) goto L2b
            com.apple.android.music.library.FastScroller r0 = r2.f38636g
            if (r0 == 0) goto L2b
            com.apple.android.music.library.FastScroller$d r0 = r0.getScrollListener()
            if (r0 == 0) goto L2b
            com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView r1 = r2.f38635f
            if (r1 == 0) goto L24
            r1.l0(r0)
            goto L2b
        L24:
            java.lang.String r2 = "recyclerView"
            kotlin.jvm.internal.l.m(r2)
            r2 = 0
            throw r2
        L2b:
            com.apple.android.music.figarometrics.events.PageRenderEvent r2 = r2.metricsPageRenderEvent
            if (r2 == 0) goto L3b
            com.apple.android.music.metrics.b r0 = com.apple.android.music.metrics.b.INSTANCE
            r2.collectData()
            com.apple.android.music.metrics.f r0 = com.apple.android.music.metrics.f.f()
            r0.d(r2)
        L3b:
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onSubscriptionStatusUpdateEvent(I7.b r2) {
            r1 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.l.g(r2, r0)
            super.onSubscriptionStatusUpdateEvent(r2)
            boolean r0 = r2.b()
            if (r0 == 0) goto L2d
            boolean r2 = r2.c()
            if (r2 == 0) goto L2d
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r2 = r1.w1()
            r0 = 0
            r2.setUpsellBannerTitle(r0)
            com.apple.android.music.collection.mediaapi.controller.AlbumPageController r2 = r1.f38637h
            if (r2 == 0) goto L27
            r2.setUpsellBannerTitle(r0)
            r1.refreshViews()
            return
        L27:
            java.lang.String r1 = "albumPageController"
            kotlin.jvm.internal.l.m(r1)
            throw r0
        L2d:
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.I0.b
    public final void onTitleViewScrolled(int r6, float r7) {
            r5 = this;
            com.apple.android.music.common.I0$b r0 = r5.titleScrollCallback
            if (r0 == 0) goto L9
            if (r0 == 0) goto L9
            r0.onTitleViewScrolled(r6, r7)
        L9:
            boolean r6 = r5.y1()
            if (r6 == 0) goto L3d
            com.apple.android.music.library.FastScroller r6 = r5.f38636g
            r0 = 0
            java.lang.String r1 = "fastScroller"
            if (r6 == 0) goto L39
            r2 = 1065353216(0x3f800000, float:1.0)
            int r7 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            r2 = 1
            r3 = 0
            if (r7 < 0) goto L20
            r4 = r2
            goto L21
        L20:
            r4 = r3
        L21:
            r6.setActivated(r4)
            com.apple.android.music.library.FastScroller r5 = r5.f38636g
            if (r5 == 0) goto L35
            if (r7 < 0) goto L2b
            goto L2c
        L2b:
            r2 = r3
        L2c:
            if (r2 == 0) goto L2f
            goto L31
        L2f:
            r3 = 8
        L31:
            r5.setVisibility(r3)
            return
        L35:
            kotlin.jvm.internal.l.m(r1)
            throw r0
        L39:
            kotlin.jvm.internal.l.m(r1)
            throw r0
        L3d:
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onUndoRemoveFromLibraryEvent(com.apple.android.music.medialibrary.events.UndoRemoveFromLibraryEvent r2) {
            r1 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.collection.mediaapi.fragment.B r1 = r1.f38639k
            if (r1 == 0) goto Lc
            r1.i(r2)
        Lc:
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(android.view.View r3, android.os.Bundle r4) {
            r2 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r3, r0)
            super.onViewCreated(r3, r4)
            boolean r3 = p202ja.C5107c.c()
            if (r3 != 0) goto L40
            com.apple.android.music.common.MainActivityViewModel r3 = r2.getMainViewModel()
            androidx.lifecycle.MutableLiveData r3 = r3.getLiveStatusBarHeight()
            androidx.lifecycle.C r4 = r2.getViewLifecycleOwner()
            Vb.B r0 = new Vb.B
            r1 = 3
            r0.<init>(r2, r1)
            com.apple.android.music.collection.mediaapi.fragment.AlbumFragment$sam$androidx_lifecycle_Observer$0 r1 = new com.apple.android.music.collection.mediaapi.fragment.AlbumFragment$sam$androidx_lifecycle_Observer$0
            r1.<init>(r0)
            r3.observe(r4, r1)
            q8.p0 r3 = r2.f38634e
            if (r3 == 0) goto L39
            q8.T0 r3 = r3.f73167b0
            android.widget.ImageView r3 = r3.f71145Y
            com.apple.android.music.collection.mediaapi.fragment.h r4 = new com.apple.android.music.collection.mediaapi.fragment.h
            r4.<init>(r2)
            r3.setOnClickListener(r4)
            return
        L39:
            java.lang.String r2 = "mBinding"
            kotlin.jvm.internal.l.m(r2)
            r2 = 0
            throw r2
        L40:
            return
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void refreshAdapter(int r2) {
            r1 = this;
            if (r2 >= 0) goto L2c
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r2 = r1.w1()
            java.util.Set r2 = r2.getSelectedItemIds()
            r2.clear()
            com.apple.android.music.collection.mediaapi.controller.AlbumPageController r2 = r1.f38637h
            if (r2 == 0) goto L25
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r0 = r1.w1()
            com.apple.android.music.mediaapi.models.Album r0 = r0.getData()
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r1 = r1.w1()
            java.util.Set r1 = r1.getSelectedItemIds()
            r2.setData(r0, r1)
            return
        L25:
            java.lang.String r1 = "albumPageController"
            kotlin.jvm.internal.l.m(r1)
            r1 = 0
            throw r1
        L2c:
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void refreshViews() {
            r3 = this;
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r0 = r3.w1()
            com.apple.android.music.mediaapi.models.Album r0 = r0.getData()
            if (r0 == 0) goto L4e
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r0 = r3.w1()
            boolean r0 = r0.hasValidAlbumData()
            r1 = 0
            if (r0 != 0) goto L2e
            gc.d r0 = p144gc.d.d()
            android.content.Context r2 = r3.getContext()
            r0.getClass()
            boolean r0 = p144gc.d.f(r2)
            if (r0 == 0) goto L2e
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r3 = r3.w1()
            r3.reloadData(r1)
            return
        L2e:
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r0 = r3.w1()
            boolean r0 = r0.isExplicitAlbum()
            if (r0 == 0) goto L47
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r0 = r3.w1()
            r0.isExplicitAlbum()
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r3 = r3.w1()
            r3.reloadData(r1)
            return
        L47:
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r3 = r3.w1()
            r3.refreshData()
        L4e:
            return
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void reload() {
            r1 = this;
            r1.initLoadContent()
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r1 = r1.w1()
            r0 = 0
            r1.reloadData(r0)
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void reloadFromFavoriteUpdateEvent(com.apple.android.music.common.v0 r2) {
            r1 = this;
            java.lang.String r0 = "newFavoriteStateItem"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r1 = r1.w1()
            r2 = 0
            r1.reloadData(r2)
            return
    }

    public final void t1() {
            r4 = this;
            boolean r0 = r4.y1()
            if (r0 == 0) goto L2a
            com.apple.android.music.library.FastScroller r0 = r4.f38636g
            if (r0 == 0) goto L2a
            com.apple.android.music.library.FastScroller$d r0 = r0.getScrollListener()
            if (r0 == 0) goto L2a
            com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView r1 = r4.f38635f
            r2 = 0
            java.lang.String r3 = "recyclerView"
            if (r1 == 0) goto L26
            r1.l0(r0)
            com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView r4 = r4.f38635f
            if (r4 == 0) goto L22
            r4.j(r0)
            return
        L22:
            kotlin.jvm.internal.l.m(r3)
            throw r2
        L26:
            kotlin.jvm.internal.l.m(r3)
            throw r2
        L2a:
            return
    }

    public final void u1(p258m7.f r7, boolean r8) {
            r6 = this;
            android.content.Context r0 = r6.getContext()
            if (r0 != 0) goto L8
            goto Lb9
        L8:
            m7.d r1 = r7.a()
            boolean r2 = r6.isAddMusicMode()
            if (r2 != 0) goto Lb9
            q8.p0 r2 = r6.f38634e
            r3 = 0
            java.lang.String r4 = "mBinding"
            if (r2 == 0) goto Lb5
            android.view.View r2 = r2.f30564d
            android.graphics.drawable.Drawable r2 = r2.getBackground()
            boolean r5 = r2 instanceof android.graphics.drawable.ColorDrawable
            if (r5 == 0) goto L26
            android.graphics.drawable.ColorDrawable r2 = (android.graphics.drawable.ColorDrawable) r2
            goto L27
        L26:
            r2 = r3
        L27:
            if (r2 == 0) goto L2e
            int r0 = r2.getColor()
            goto L35
        L2e:
            r2 = 2131099697(0x7f060031, float:1.7811755E38)
            int r0 = r0.getColor(r2)
        L35:
            int r2 = r7.b()
            if (r0 != r2) goto L47
            int r2 = p258m7.f.f65148k
            m7.f r2 = m7.f.a.d()
            int r2 = r2.b()
            if (r0 != r2) goto L82
        L47:
            if (r8 == 0) goto L6e
            m7.c$a r8 = p258m7.c.f65114g
            q8.p0 r2 = r6.f38634e
            if (r2 == 0) goto L6a
            android.view.View r2 = r2.f30564d
            java.lang.String r4 = "getRoot(...)"
            kotlin.jvm.internal.l.f(r2, r4)
            int r4 = r7.b()
            r8.getClass()
            android.animation.ValueAnimator r8 = m7.c.a.a(r2, r0, r4)
            com.apple.android.music.collection.mediaapi.fragment.AlbumFragment$b r0 = new com.apple.android.music.collection.mediaapi.fragment.AlbumFragment$b
            r0.<init>(r6, r7)
            r8.addListener(r0)
            goto L82
        L6a:
            kotlin.jvm.internal.l.m(r4)
            throw r3
        L6e:
            q8.p0 r8 = r6.f38634e
            if (r8 == 0) goto Lb1
            int r0 = r7.b()
            android.view.View r8 = r8.f30564d
            r8.setBackgroundColor(r0)
            com.apple.android.music.viewmodel.FloatingElementsViewModel r8 = r6.getFloatingElementsViewModel()
            r8.propagate(r7)
        L82:
            com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView r7 = r6.f38635f
            if (r7 == 0) goto Lab
            r8 = 0
            r7.setBackgroundColor(r8)
            com.apple.android.music.library.FastScroller r6 = r6.f38636g
            if (r6 == 0) goto La5
            int r7 = r1.f65124a
            android.view.View r6 = r6.getBubble()
            if (r6 == 0) goto Lb9
            boolean r8 = r6 instanceof android.widget.ImageView
            if (r8 == 0) goto L9d
            r3 = r6
            android.widget.ImageView r3 = (android.widget.ImageView) r3
        L9d:
            if (r3 == 0) goto Lb9
            android.graphics.PorterDuff$Mode r6 = android.graphics.PorterDuff.Mode.SRC_IN
            r3.setColorFilter(r7, r6)
            return
        La5:
            java.lang.String r6 = "fastScroller"
            kotlin.jvm.internal.l.m(r6)
            throw r3
        Lab:
            java.lang.String r6 = "recyclerView"
            kotlin.jvm.internal.l.m(r6)
            throw r3
        Lb1:
            kotlin.jvm.internal.l.m(r4)
            throw r3
        Lb5:
            kotlin.jvm.internal.l.m(r4)
            throw r3
        Lb9:
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void updateLikedState(com.apple.android.music.medialibrary.events.ItemLoveSuccessMLEvent r2) {
            r1 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r1 = r1.w1()
            java.lang.String r0 = "getLikeState(...)"
            com.apple.android.medialibrary.library.MediaLibrary$f r2 = r2.f45412d
            kotlin.jvm.internal.l.f(r2, r0)
            r1.updateLikeState(r2)
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void updatePlaybackState(int r3) {
            r2 = this;
            super.updatePlaybackState(r3)
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r0 = r2.w1()
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r1 = r2.w1()
            java.lang.String r1 = r1.getPlaybackStoreId()
            boolean r3 = r0.updatePlaybackItemState(r1, r3)
            if (r3 == 0) goto L1c
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r2 = r2.w1()
            r2.refreshData()
        L1c:
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void updatePlaybackTrack(java.lang.String r4, long r5) {
            r3 = this;
            java.lang.String r0 = r3.getCurrentPlaybackId()
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r1 = r3.w1()
            java.lang.String r1 = r1.getPlaybackStoreId()
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L45
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r0 = r3.w1()
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r1 = r3.w1()
            java.lang.String r1 = r1.getPlaybackStoreId()
            r2 = 2
            boolean r0 = r0.updatePlaybackItemState(r1, r2)
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r1 = r3.w1()
            java.lang.String r2 = r3.getCurrentPlaybackId()
            r1.setPlaybackStoreId(r2)
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r1 = r3.w1()
            int r2 = r3.getCurrentPlaybackState()
            boolean r1 = r1.updatePlaybackItemState(r4, r2)
            if (r1 != 0) goto L3e
            if (r0 == 0) goto L45
        L3e:
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r0 = r3.w1()
            r0.refreshData()
        L45:
            super.updatePlaybackTrack(r4, r5)
            return
    }

    public final void v1() {
            r3 = this;
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r0 = r3.w1()
            com.apple.android.music.mediaapi.models.Album r0 = r0.getData()
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r1 = r3.w1()
            r1.isAutomaticPlay()
            ia.a r1 = p182ia.a.f59741a
            r1.getClass()
            ia.a r2 = p182ia.a.f59741a
            java.util.Objects.toString(r0)
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r0 = r3.w1()
            com.apple.android.music.mediaapi.models.Album r0 = r0.getData()
            if (r0 == 0) goto L76
            boolean r2 = r0 instanceof com.apple.android.music.mediaapi.models.LibraryAlbum
            if (r2 != 0) goto L76
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r2 = r3.w1()
            boolean r2 = r2.isAutomaticPlay()
            if (r2 == 0) goto L76
            r1.getClass()
            J4.x r1 = p182ia.a.f59746f
            if (r1 == 0) goto L76
            com.apple.android.music.collection.mediaapi.controller.AlbumPageController r1 = r3.f38637h
            r2 = 0
            if (r1 == 0) goto L70
            r1.automaticPlay(r0)
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r0 = r3.w1()
            r1 = 0
            r0.setAutomaticPlay(r1)
            androidx.fragment.app.t r3 = r3.getActivity()
            boolean r0 = r3 instanceof com.apple.android.music.common.activity.PlayerActivity
            if (r0 == 0) goto L53
            r2 = r3
            com.apple.android.music.common.activity.PlayerActivity r2 = (com.apple.android.music.common.activity.PlayerActivity) r2
        L53:
            if (r2 == 0) goto L76
            android.content.Intent r3 = r2.getIntent()
            if (r3 == 0) goto L66
            java.lang.String r0 = "intent_key_automatic_play"
            boolean r1 = r3.hasExtra(r0)
            if (r1 == 0) goto L66
            r3.removeExtra(r0)
        L66:
            com.apple.android.music.viewmodel.PlayerActivityViewModel r3 = r2.f41256m1
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1 = 30
            r3.setAttributeValue(r1, r0)
            return
        L70:
            java.lang.String r3 = "albumPageController"
            kotlin.jvm.internal.l.m(r3)
            throw r2
        L76:
            return
    }

    public final com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel w1() {
            r0 = this;
            androidx.lifecycle.d0 r0 = r0.f38624U
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r0 = (com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel) r0
            return r0
    }

    public final boolean y1() {
            r3 = this;
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r0 = r3.w1()
            java.util.Map r0 = r0.getIdsToIndex()
            r1 = 0
            if (r0 == 0) goto L10
            int r0 = r0.size()
            goto L11
        L10:
            r0 = r1
        L11:
            r2 = 25
            if (r0 <= r2) goto L1f
            com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView r0 = r3.f38635f
            if (r0 == 0) goto L1f
            com.apple.android.music.library.FastScroller r3 = r3.f38636g
            if (r3 == 0) goto L1f
            r3 = 1
            return r3
        L1f:
            return r1
    }
}
