package com.apple.android.music.profiles;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p020ai.InterfaceC2824d
@kotlin.Metadata(d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010#\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 U2\u00020\u0001:\u0002VWB+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0017\u001a\u00020\u0010*\u00020\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0016\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J9\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00140\u001e2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00140\u00192\u0014\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001bH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b!\u0010\"J\u0019\u0010#\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\u0010¢\u0006\u0004\b%\u0010&J\r\u0010'\u001a\u00020\u0010¢\u0006\u0004\b'\u0010&J\u0017\u0010*\u001a\u00020\u00102\u0006\u0010)\u001a\u00020(H\u0014¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\u00020\u00102\u0006\u0010)\u001a\u00020(H\u0014¢\u0006\u0004\b,\u0010+J-\u00102\u001a\u00020\u00102\u0006\u0010-\u001a\u00020\u000e2\u0006\u0010/\u001a\u00020.2\f\u00101\u001a\b\u0012\u0004\u0012\u00020\u001400H\u0014¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u0010H\u0016¢\u0006\u0004\b4\u0010&J\u0017\u00106\u001a\u0002052\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b6\u00107J\u001f\u0010<\u001a\u00020\u00102\u0006\u00109\u001a\u0002082\u0006\u0010;\u001a\u00020:H\u0016¢\u0006\u0004\b<\u0010=J\u0019\u0010?\u001a\u00020.2\b\u0010>\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b?\u0010@JW\u0010H\u001a\u00020\u0010*\u00020A2\u0012\u0010D\u001a\u000e\u0012\u0004\u0012\u00020C\u0012\u0004\u0012\u00020\u00100B2\u0014\b\u0004\u0010F\u001a\u000e\u0012\u0004\u0012\u00020E\u0012\u0004\u0012\u00020\u00100B2\u0014\b\u0004\u0010G\u001a\u000e\u0012\u0004\u0012\u00020E\u0012\u0004\u0012\u00020\u00100BH\u0086\bø\u0001\u0000¢\u0006\u0004\bH\u0010IR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010J\u001a\u0004\bK\u0010LR\u0014\u0010N\u001a\u00020M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u0014\u0010Q\u001a\u00020P8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR\u0016\u0010S\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010T\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006X"}, d2 = {"Lcom/apple/android/music/profiles/ArtistEpoxyController;", "Lcom/apple/android/music/profiles/BaseProfileEpoxyController;", "Landroidx/lifecycle/C;", "viewLifecycleOwner", "Landroid/content/Context;", "context", "LJ9/a;", "playlistSession", "Lcom/apple/android/music/profiles/BaseProfileEpoxyController$b;", "controllerCallbacks", "<init>", "(Landroidx/lifecycle/C;Landroid/content/Context;LJ9/a;Lcom/apple/android/music/profiles/BaseProfileEpoxyController$b;)V", "Lq8/y6;", "binding", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "artist", "", "centerCropMotionIfNecessary", "(Lq8/y6;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "Landroid/view/TextureView;", "", "videoAssetUrl", "artistName", "createAndAssignMotionManager", "(Landroid/view/TextureView;Ljava/lang/String;Ljava/lang/String;)V", "", "content", "", "Lcom/apple/android/music/mediaapi/models/internals/Relationship;", "views", "", "filterFeaturedContent", "([Ljava/lang/String;Ljava/util/Map;)Ljava/util/List;", "logConcertBadgeImpressions", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "getUberHeaderArtworkUrl", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;", "pauseMotion", "()V", "restartMotion", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "onAttachedToRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "onDetachedFromRecyclerView", "data", "", "isAddMusicMode", "", "selectedItemIds", "buildModels", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;ZLjava/util/Set;)V", "addAboutSection", "Lcom/apple/android/music/common/t0;", "getViewController", "(Landroid/content/Context;)Lcom/apple/android/music/common/t0;", "", "targetViewId", "", "percentage", "onTitleScrolled", "(IF)V", "entity", "isActionbarOverlay", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z", "Lcom/airbnb/epoxy/X;", "Lkotlin/Function1;", "", "modelInitializer", "Lcom/airbnb/epoxy/l$a;", "handleViewAttached", "handleViewDetached", "headerPageHParamBasicTypes", "(Lcom/airbnb/epoxy/X;Loi/l;Loi/l;Loi/l;)V", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lcom/airbnb/epoxy/M;", "mVisibilityTracker", "Lcom/airbnb/epoxy/M;", "LY7/b;", "mMotionMgrRegistry", "LY7/b;", "isAboutSectionExpanded", "Z", "Companion", "c", "b", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ArtistEpoxyController extends com.apple.android.music.profiles.BaseProfileEpoxyController {
    public static final int $stable = 8;
    public static final com.apple.android.music.profiles.ArtistEpoxyController.c Companion = null;
    private static final float HEADER_PARALLAX_MULTIPLIER = 0.7f;
    private static final java.lang.String TAG = "ArtistEpoxyController";
    private final android.content.Context context;
    private boolean isAboutSectionExpanded;
    private final Y7.b mMotionMgrRegistry;
    private final com.airbnb.epoxy.M mVisibilityTracker;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements androidx.lifecycle.B {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.lifecycle.C f47510a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.profiles.ArtistEpoxyController f47511b;

        public a(androidx.lifecycle.C r1, com.apple.android.music.profiles.ArtistEpoxyController r2) {
                r0 = this;
                r0.<init>()
                r0.f47510a = r1
                r0.f47511b = r2
                return
        }

        @androidx.lifecycle.L(androidx.lifecycle.AbstractC2922u.a.ON_STOP)
        public final void pauseAllMotion() {
                r0 = this;
                com.apple.android.music.profiles.ArtistEpoxyController r0 = r0.f47511b
                r0.pauseMotion()
                return
        }

        @androidx.lifecycle.L(androidx.lifecycle.AbstractC2922u.a.ON_DESTROY)
        public final void removeSelf() {
                r1 = this;
                com.apple.android.music.profiles.ArtistEpoxyController.access$getTAG$cp()
                androidx.lifecycle.C r0 = r1.f47510a
                androidx.lifecycle.u r0 = r0.getLifecycle()
                r0.d(r1)
                return
        }

        @androidx.lifecycle.L(androidx.lifecycle.AbstractC2922u.a.ON_START)
        public final void restartMotionOnVisibleCards() {
                r0 = this;
                com.apple.android.music.profiles.ArtistEpoxyController r0 = r0.f47511b
                r0.restartMotion()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends com.apple.android.music.common.C3492t0 {

        /* JADX INFO: renamed from: Z, reason: collision with root package name */
        public final android.content.Context f47512Z;

        public b(android.content.Context r2) {
                r1 = this;
                java.lang.String r0 = "context"
                kotlin.jvm.internal.l.g(r2, r0)
                r0 = 0
                r1.<init>(r2, r0)
                r1.f47512Z = r2
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends com.apple.android.music.C3592g0 {

        /* JADX INFO: renamed from: U, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.profiles.ArtistEpoxyController f47513U;

        /* JADX INFO: renamed from: V, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f47514V;

        public d(com.apple.android.music.profiles.ArtistEpoxyController r1, com.apple.android.music.mediaapi.models.MediaEntity r2) {
                r0 = this;
                r0.f47513U = r1
                r0.f47514V = r2
                r0.<init>()
                return
        }

        @Override // com.airbnb.epoxy.D
        public final /* bridge */ /* synthetic */ void E(com.airbnb.epoxy.AbstractC3243u r1) {
                r0 = this;
                com.airbnb.epoxy.l$a r1 = (com.airbnb.epoxy.AbstractC3235l.a) r1
                r0.N(r1)
                return
        }

        @Override // com.airbnb.epoxy.D
        public final /* bridge */ /* synthetic */ void F(com.airbnb.epoxy.AbstractC3243u r1) {
                r0 = this;
                com.airbnb.epoxy.l$a r1 = (com.airbnb.epoxy.AbstractC3235l.a) r1
                r0.O(r1)
                return
        }

        public final void N(com.airbnb.epoxy.AbstractC3235l.a r4) {
                r3 = this;
                java.lang.String r0 = "vh"
                kotlin.jvm.internal.l.g(r4, r0)
                androidx.databinding.ViewDataBinding r4 = r4.f37500a
                boolean r0 = r4 instanceof p338q8.AbstractC6211y6
                if (r0 == 0) goto Le
                q8.y6 r4 = (p338q8.AbstractC6211y6) r4
                goto Lf
            Le:
                r4 = 0
            Lf:
                if (r4 == 0) goto L2a
                java.lang.String r0 = r4.f73929i0
                if (r0 == 0) goto L2a
                com.apple.android.music.profiles.ArtistEpoxyController r1 = r3.f47513U
                com.apple.android.music.mediaapi.models.MediaEntity r3 = r3.f47514V
                com.apple.android.music.profiles.ArtistEpoxyController.access$centerCropMotionIfNecessary(r1, r4, r3)
                java.lang.String r2 = "videoTexture"
                android.view.TextureView r4 = r4.f73926f0
                kotlin.jvm.internal.l.f(r4, r2)
                java.lang.String r3 = r3.getTitle()
                com.apple.android.music.profiles.ArtistEpoxyController.access$createAndAssignMotionManager(r1, r4, r0, r3)
            L2a:
                return
        }

        public final void O(com.airbnb.epoxy.AbstractC3235l.a r3) {
                r2 = this;
                java.lang.String r2 = "vh"
                kotlin.jvm.internal.l.g(r3, r2)
                androidx.databinding.ViewDataBinding r2 = r3.f37500a
                boolean r3 = r2 instanceof p338q8.AbstractC6211y6
                r0 = 0
                if (r3 == 0) goto Lf
                q8.y6 r2 = (p338q8.AbstractC6211y6) r2
                goto L10
            Lf:
                r2 = r0
            L10:
                if (r2 == 0) goto L28
                android.view.TextureView r2 = r2.f73926f0
                android.view.TextureView$SurfaceTextureListener r3 = r2.getSurfaceTextureListener()
                boolean r1 = r3 instanceof Y7.d
                if (r1 == 0) goto L1f
                Y7.d r3 = (Y7.d) r3
                goto L20
            L1f:
                r3 = r0
            L20:
                if (r3 == 0) goto L28
                r3.e()
                r2.setSurfaceTextureListener(r0)
            L28:
                return
        }

        @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
        public final /* bridge */ /* synthetic */ void u(java.lang.Object r1) {
                r0 = this;
                com.airbnb.epoxy.l$a r1 = (com.airbnb.epoxy.AbstractC3235l.a) r1
                r0.N(r1)
                return
        }

        @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
        public final /* bridge */ /* synthetic */ void v(java.lang.Object r1) {
                r0 = this;
                com.airbnb.epoxy.l$a r1 = (com.airbnb.epoxy.AbstractC3235l.a) r1
                r0.O(r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements com.airbnb.epoxy.h0<com.apple.android.music.C3592g0, com.airbnb.epoxy.AbstractC3235l.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f47515a;

        public e(boolean r1) {
                r0 = this;
                r0.<init>()
                r0.f47515a = r1
                return
        }

        @Override // com.airbnb.epoxy.h0
        public final void a(com.airbnb.epoxy.AbstractC3235l r1, com.airbnb.epoxy.AbstractC3235l.a r2, float r3, float r4, int r5, int r6) {
                r0 = this;
                com.apple.android.music.g0 r1 = (com.apple.android.music.C3592g0) r1
                r1 = 0
                if (r2 == 0) goto L8
                androidx.databinding.ViewDataBinding r2 = r2.f37500a
                goto L9
            L8:
                r2 = r1
            L9:
                boolean r5 = r2 instanceof p338q8.AbstractC6211y6
                if (r5 == 0) goto L10
                r1 = r2
                q8.y6 r1 = (p338q8.AbstractC6211y6) r1
            L10:
                if (r1 == 0) goto L5e
                android.view.TextureView r2 = r1.f73926f0
                android.view.TextureView$SurfaceTextureListener r2 = r2.getSurfaceTextureListener()
                java.lang.String r1 = r1.f73929i0
                if (r1 == 0) goto L5e
                boolean r1 = r2 instanceof Y7.d
                if (r1 == 0) goto L5e
                boolean r0 = r0.f47515a
                if (r0 != 0) goto L5e
                r0 = 1120403456(0x42c80000, float:100.0)
                int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
                r1 = 0
                if (r0 >= 0) goto L2f
                int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
                if (r0 != 0) goto L38
            L2f:
                com.apple.android.music.profiles.ArtistEpoxyController.access$getTAG$cp()
                r0 = r2
                Y7.d r0 = (Y7.d) r0
                r0.c()
            L38:
                int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                if (r0 <= 0) goto L4c
                r0 = r2
                Y7.d r0 = (Y7.d) r0
                boolean r4 = r0.c()
                if (r4 != 0) goto L4c
                com.apple.android.music.profiles.ArtistEpoxyController.access$getTAG$cp()
                r0.b()
                return
            L4c:
                int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                if (r0 > 0) goto L5e
                Y7.d r2 = (Y7.d) r2
                boolean r0 = r2.c()
                if (r0 == 0) goto L5e
                com.apple.android.music.profiles.ArtistEpoxyController.access$getTAG$cp()
                r2.a()
            L5e:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f implements android.view.View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ android.view.TextureView f47516a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Y7.d f47517b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ S.B0 f47518c;

        public f(android.view.TextureView r1, Y7.d r2, S.B0 r3) {
                r0 = this;
                r0.<init>()
                r0.f47516a = r1
                r0.f47517b = r2
                r0.f47518c = r3
                return
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(android.view.View r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, int r9) {
                r0 = this;
                r1.removeOnLayoutChangeListener(r0)
                android.view.TextureView r2 = r0.f47516a
                android.view.TextureView$SurfaceTextureListener r2 = r2.getSurfaceTextureListener()
                Y7.d r3 = r0.f47517b
                if (r2 != r3) goto L12
                S.B0 r0 = r0.f47518c
                r0.invoke(r1)
            L12:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends com.apple.android.music.C3592g0 {

        /* JADX INFO: renamed from: U, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<com.airbnb.epoxy.AbstractC3235l.a, kotlin.Unit> f47519U;

        /* JADX INFO: renamed from: V, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<com.airbnb.epoxy.AbstractC3235l.a, kotlin.Unit> f47520V;

        public g(p308oi.l<? super com.airbnb.epoxy.AbstractC3235l.a, kotlin.Unit> r1, p308oi.l<? super com.airbnb.epoxy.AbstractC3235l.a, kotlin.Unit> r2) {
                r0 = this;
                r0.f47519U = r1
                r0.f47520V = r2
                r0.<init>()
                return
        }

        @Override // com.airbnb.epoxy.D
        public final void E(com.airbnb.epoxy.AbstractC3243u r2) {
                r1 = this;
                com.airbnb.epoxy.l$a r2 = (com.airbnb.epoxy.AbstractC3235l.a) r2
                java.lang.String r0 = "vh"
                kotlin.jvm.internal.l.g(r2, r0)
                oi.l<com.airbnb.epoxy.l$a, kotlin.Unit> r1 = r1.f47519U
                r1.invoke(r2)
                return
        }

        @Override // com.airbnb.epoxy.D
        public final void F(com.airbnb.epoxy.AbstractC3243u r2) {
                r1 = this;
                com.airbnb.epoxy.l$a r2 = (com.airbnb.epoxy.AbstractC3235l.a) r2
                java.lang.String r0 = "vh"
                kotlin.jvm.internal.l.g(r2, r0)
                oi.l<com.airbnb.epoxy.l$a, kotlin.Unit> r1 = r1.f47520V
                r1.invoke(r2)
                return
        }

        @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
        public final void u(java.lang.Object r2) {
                r1 = this;
                com.airbnb.epoxy.l$a r2 = (com.airbnb.epoxy.AbstractC3235l.a) r2
                java.lang.String r0 = "vh"
                kotlin.jvm.internal.l.g(r2, r0)
                oi.l<com.airbnb.epoxy.l$a, kotlin.Unit> r1 = r1.f47519U
                r1.invoke(r2)
                return
        }

        @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
        public final void v(java.lang.Object r2) {
                r1 = this;
                com.airbnb.epoxy.l$a r2 = (com.airbnb.epoxy.AbstractC3235l.a) r2
                java.lang.String r0 = "vh"
                kotlin.jvm.internal.l.g(r2, r0)
                oi.l<com.airbnb.epoxy.l$a, kotlin.Unit> r1 = r1.f47520V
                r1.invoke(r2)
                return
        }
    }

    static {
            com.apple.android.music.profiles.ArtistEpoxyController$c r0 = new com.apple.android.music.profiles.ArtistEpoxyController$c
            r0.<init>()
            com.apple.android.music.profiles.ArtistEpoxyController.Companion = r0
            return
    }

    public ArtistEpoxyController(androidx.lifecycle.C r9, android.content.Context r10, J9.a r11, com.apple.android.music.profiles.BaseProfileEpoxyController.b r12) {
            r8 = this;
            java.lang.String r0 = "viewLifecycleOwner"
            kotlin.jvm.internal.l.g(r9, r0)
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r10, r0)
            r7 = 0
            r4 = 0
            r6 = 4
            r1 = r8
            r2 = r10
            r3 = r11
            r5 = r12
            r1.<init>(r2, r3, r4, r5, r6, r7)
            r1.context = r2
            com.airbnb.epoxy.M r8 = new com.airbnb.epoxy.M
            r8.<init>()
            r1.mVisibilityTracker = r8
            Y7.b r8 = new Y7.b
            r8.<init>()
            r1.mMotionMgrRegistry = r8
            androidx.lifecycle.u r8 = r9.getLifecycle()
            com.apple.android.music.profiles.ArtistEpoxyController$a r10 = new com.apple.android.music.profiles.ArtistEpoxyController$a
            r10.<init>(r9, r1)
            r8.a(r10)
            return
    }

    public static /* synthetic */ void D(com.apple.android.music.profiles.ArtistEpoxyController r0, com.apple.android.music.C3774m r1, com.airbnb.epoxy.AbstractC3235l.a r2, android.view.View r3, int r4) {
            addAboutSection$lambda$22$lambda$20(r0, r1, r2, r3, r4)
            return
    }

    public static /* synthetic */ void E(com.apple.android.music.profiles.ArtistEpoxyController r0, com.apple.android.music.C3615l r1, com.airbnb.epoxy.AbstractC3235l.a r2, int r3) {
            addAboutSection$lambda$22$lambda$19(r0, r1, r2, r3)
            return
    }

    public static /* synthetic */ void F(com.apple.android.music.profiles.ArtistEpoxyController r0, com.apple.android.music.mediaapi.models.MediaEntity r1, android.view.View r2) {
            buildModels$lambda$5$lambda$4$lambda$3$lambda$1(r0, r1, r2)
            return
    }

    public static /* synthetic */ void G(com.apple.android.music.profiles.ArtistEpoxyController r0, com.apple.android.music.C3774m r1, com.airbnb.epoxy.AbstractC3235l.a r2, int r3) {
            addAboutSection$lambda$22$lambda$21(r0, r1, r2, r3)
            return
    }

    public static /* synthetic */ void H(com.apple.android.music.mediaapi.models.MediaEntity r0, com.apple.android.music.profiles.ArtistEpoxyController r1, int r2, android.view.View r3) {
            buildModels$lambda$5$lambda$4$lambda$3$lambda$2(r0, r1, r2, r3)
            return
    }

    public static /* synthetic */ void I(com.apple.android.music.profiles.ArtistEpoxyController r0, com.apple.android.music.mediaapi.models.MediaEntity r1, com.apple.android.music.C3592g0 r2, com.airbnb.epoxy.AbstractC3235l.a r3, int r4) {
            buildModels$lambda$5$lambda$4(r0, r1, r2, r3, r4)
            return
    }

    public static /* synthetic */ kotlin.Unit J(Y7.d r0, android.view.View r1) {
            kotlin.Unit r0 = createAndAssignMotionManager$lambda$17$lambda$15(r0, r1)
            return r0
    }

    public static /* synthetic */ void K(com.apple.android.music.profiles.ArtistEpoxyController r0, com.apple.android.music.C3615l r1, com.airbnb.epoxy.AbstractC3235l.a r2, android.view.View r3, int r4) {
            addAboutSection$lambda$22$lambda$18(r0, r1, r2, r3, r4)
            return
    }

    public static final /* synthetic */ void access$centerCropMotionIfNecessary(com.apple.android.music.profiles.ArtistEpoxyController r0, p338q8.AbstractC6211y6 r1, com.apple.android.music.mediaapi.models.MediaEntity r2) {
            r0.centerCropMotionIfNecessary(r1, r2)
            return
    }

    public static final /* synthetic */ void access$createAndAssignMotionManager(com.apple.android.music.profiles.ArtistEpoxyController r0, android.view.TextureView r1, java.lang.String r2, java.lang.String r3) {
            r0.createAndAssignMotionManager(r1, r2, r3)
            return
    }

    public static final /* synthetic */ java.lang.String access$getTAG$cp() {
            java.lang.String r0 = com.apple.android.music.profiles.ArtistEpoxyController.TAG
            return r0
    }

    private static final void addAboutSection$lambda$22$lambda$18(com.apple.android.music.profiles.ArtistEpoxyController r0, com.apple.android.music.C3615l r1, com.airbnb.epoxy.AbstractC3235l.a r2, android.view.View r3, int r4) {
            boolean r1 = r0.isAboutSectionExpanded
            r1 = r1 ^ 1
            r0.isAboutSectionExpanded = r1
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r0.getCurrentData()
            boolean r2 = r0.isAddMusicMode()
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            java.util.Set r3 = r0.getSelectedItemIds()
            r0.setData(r1, r2, r3)
            return
    }

    private static final void addAboutSection$lambda$22$lambda$19(com.apple.android.music.profiles.ArtistEpoxyController r0, com.apple.android.music.C3615l r1, com.airbnb.epoxy.AbstractC3235l.a r2, int r3) {
            r1 = 4
            java.lang.String r2 = "notes"
            if (r3 != r1) goto L12
            r0.configureAboutImpression()
            N8.d r0 = r0.getImpressionLogger()
            if (r0 == 0) goto L24
            r0.b(r2)
            return
        L12:
            N8.d r1 = r0.getImpressionLogger()
            if (r1 == 0) goto L1b
            r1.j(r2)
        L1b:
            N8.d r0 = r0.getImpressionLogger()
            if (r0 == 0) goto L24
            r0.l(r2)
        L24:
            return
    }

    private static final void addAboutSection$lambda$22$lambda$20(com.apple.android.music.profiles.ArtistEpoxyController r0, com.apple.android.music.C3774m r1, com.airbnb.epoxy.AbstractC3235l.a r2, android.view.View r3, int r4) {
            boolean r1 = r0.isAboutSectionExpanded
            r1 = r1 ^ 1
            r0.isAboutSectionExpanded = r1
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r0.getCurrentData()
            boolean r2 = r0.isAddMusicMode()
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            java.util.Set r3 = r0.getSelectedItemIds()
            r0.setData(r1, r2, r3)
            return
    }

    private static final void addAboutSection$lambda$22$lambda$21(com.apple.android.music.profiles.ArtistEpoxyController r0, com.apple.android.music.C3774m r1, com.airbnb.epoxy.AbstractC3235l.a r2, int r3) {
            r1 = 4
            java.lang.String r2 = "notes"
            if (r3 != r1) goto L12
            r0.configureAboutImpression()
            N8.d r0 = r0.getImpressionLogger()
            if (r0 == 0) goto L24
            r0.b(r2)
            return
        L12:
            N8.d r1 = r0.getImpressionLogger()
            if (r1 == 0) goto L1b
            r1.j(r2)
        L1b:
            N8.d r0 = r0.getImpressionLogger()
            if (r0 == 0) goto L24
            r0.l(r2)
        L24:
            return
    }

    private static final void buildModels$lambda$5$lambda$4(com.apple.android.music.profiles.ArtistEpoxyController r1, com.apple.android.music.mediaapi.models.MediaEntity r2, com.apple.android.music.C3592g0 r3, com.airbnb.epoxy.AbstractC3235l.a r4, int r5) {
            r3 = 0
            if (r4 == 0) goto L6
            androidx.databinding.ViewDataBinding r4 = r4.f37500a
            goto L7
        L6:
            r4 = r3
        L7:
            boolean r0 = r4 instanceof p338q8.AbstractC6211y6
            if (r0 == 0) goto Le
            r3 = r4
            q8.y6 r3 = (p338q8.AbstractC6211y6) r3
        Le:
            if (r3 == 0) goto L28
            android.widget.ImageButton r4 = r3.f73923c0
            r0 = 0
            r4.setVisibility(r0)
            com.apple.android.music.profiles.c r0 = new com.apple.android.music.profiles.c
            r0.<init>(r1, r2)
            r4.setOnClickListener(r0)
            com.apple.android.music.profiles.d r4 = new com.apple.android.music.profiles.d
            r4.<init>(r2, r1, r5)
            com.google.android.material.card.MaterialCardView r3 = r3.f73918X
            r3.setOnClickListener(r4)
        L28:
            r1.logConcertBadgeImpressions(r2)
            return
    }

    private static final void buildModels$lambda$5$lambda$4$lambda$3$lambda$1(com.apple.android.music.profiles.ArtistEpoxyController r8, com.apple.android.music.mediaapi.models.MediaEntity r9, android.view.View r10) {
            com.apple.android.music.profiles.ArtistEpoxyController$b r10 = new com.apple.android.music.profiles.ArtistEpoxyController$b
            android.content.Context r0 = r8.context
            r10.<init>(r0)
            java.lang.String r8 = r8.getRecommendationId()
            java.lang.String r0 = "item"
            kotlin.jvm.internal.l.g(r9, r0)
            com.apple.android.music.common.activity.BaseActivity r1 = r10.K()
            java.lang.String r4 = r9.getId()
            com.apple.android.music.metrics.b r0 = com.apple.android.music.metrics.b.INSTANCE
            java.util.HashMap r7 = new java.util.HashMap
            r7.<init>()
            int r0 = r9.getContentType()
            N8.c$c r2 = N8.c.Companion
            r2.getClass()
            java.lang.String r0 = N8.c.C0128c.a(r0)
            java.lang.String r2 = "kind"
            r7.put(r2, r0)
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r2 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r3 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.PLAY
            r5 = 0
            r6 = 0
            com.apple.android.music.metrics.b.t(r1, r2, r3, r4, r5, r6, r7)
            java.util.Map r9 = r9.getRelationships()
            if (r9 == 0) goto L4f
            java.lang.String r0 = "default-playable-content"
            java.lang.Object r9 = r9.get(r0)
            com.apple.android.music.mediaapi.models.internals.Relationship r9 = (com.apple.android.music.mediaapi.models.internals.Relationship) r9
            if (r9 == 0) goto L4f
            com.apple.android.music.mediaapi.models.MediaEntity[] r9 = r9.getEntities()
            goto L50
        L4f:
            r9 = 0
        L50:
            if (r9 == 0) goto L72
            int r0 = r9.length
            if (r0 != 0) goto L56
            goto L72
        L56:
            N8.f$a r0 = new N8.f$a
            r0.<init>()
            r1 = 0
            r0.f13262a = r1
            r0.f13263b = r1
            r0.f13264c = r8
            N8.f r8 = r0.a()
            com.apple.android.music.player.L0 r0 = com.apple.android.music.player.L0.f45981a
            r9 = r9[r1]
            r0.getClass()
            android.content.Context r10 = r10.f47512Z
            com.apple.android.music.player.L0.B(r9, r10, r8)
        L72:
            return
    }

    private static final void buildModels$lambda$5$lambda$4$lambda$3$lambda$2(com.apple.android.music.mediaapi.models.MediaEntity r3, com.apple.android.music.profiles.ArtistEpoxyController r4, int r5, android.view.View r6) {
            java.util.Map r3 = r3.getViews()
            r0 = 0
            if (r3 == 0) goto L10
            java.lang.String r1 = "nearby-upcoming-concerts"
            java.lang.Object r3 = r3.get(r1)
            com.apple.android.music.mediaapi.models.internals.Relationship r3 = (com.apple.android.music.mediaapi.models.internals.Relationship) r3
            goto L11
        L10:
            r3 = r0
        L11:
            if (r3 == 0) goto L3c
            com.apple.android.music.mediaapi.models.internals.Meta r1 = r3.getMeta()
            if (r1 == 0) goto L3c
            java.lang.Integer r1 = r1.getCount()
            if (r1 != 0) goto L20
            goto L3c
        L20:
            int r1 = r1.intValue()
            r2 = 1
            if (r1 != r2) goto L3c
            com.apple.android.music.mediaapi.models.MediaEntity[] r3 = r3.getEntities()
            if (r3 == 0) goto L34
            java.lang.Object r3 = p042bi.n.S(r3)
            com.apple.android.music.mediaapi.models.MediaEntity r3 = (com.apple.android.music.mediaapi.models.MediaEntity) r3
            goto L35
        L34:
            r3 = r0
        L35:
            boolean r1 = r3 instanceof com.apple.android.music.mediaapi.models.Concert
            if (r1 == 0) goto L3c
            r0 = r3
            com.apple.android.music.mediaapi.models.Concert r0 = (com.apple.android.music.mediaapi.models.Concert) r0
        L3c:
            if (r0 == 0) goto L57
            android.os.Bundle r3 = new android.os.Bundle
            r3.<init>()
            java.lang.String r1 = r4.getRecommendationId()
            java.lang.String r2 = "KEY_RECOMMENDATION_ID"
            r3.putString(r2, r1)
            com.apple.android.music.common.t0 r4 = r4.getProfilePageViewController()
            kotlin.jvm.internal.l.d(r6)
            r4.j(r0, r6, r5, r3)
            return
        L57:
            com.apple.android.music.profiles.BaseProfileEpoxyController$b r3 = r4.getControllerCallbacks()
            if (r3 == 0) goto L64
            int r4 = r4.getFirstConcertShelfEpoxyIndex()
            r3.A(r4)
        L64:
            return
    }

    private final void centerCropMotionIfNecessary(p338q8.AbstractC6211y6 r4, com.apple.android.music.mediaapi.models.MediaEntity r5) {
            r3 = this;
            ai.t r0 = p223ka.d.f62653a
            android.content.Context r0 = r3.context
            com.apple.android.music.mediaapi.models.internals.EditorialVideo$Flavor r5 = ka.d.a.c(r0, r5)
            float r5 = r5.getAspectRatio()
            android.util.TypedValue r0 = new android.util.TypedValue
            r0.<init>()
            android.content.Context r3 = r3.context
            android.content.res.Resources r3 = r3.getResources()
            r1 = 2131165617(0x7f0701b1, float:1.7945456E38)
            r2 = 1
            r3.getValue(r1, r0, r2)
            float r3 = r0.getFloat()
            int r0 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            java.lang.String r1 = "videoTexture"
            if (r0 != 0) goto L48
            android.view.TextureView r3 = r4.f73926f0
            kotlin.jvm.internal.l.f(r3, r1)
            com.apple.android.music.utils.i1 r4 = com.apple.android.music.utils.i1.f51301b
            android.graphics.Matrix r4 = new android.graphics.Matrix
            r4.<init>()
            android.graphics.Matrix r5 = r3.getTransform(r4)
            boolean r5 = r5.isIdentity()
            if (r5 != 0) goto L47
            r4.reset()
            r3.setTransform(r4)
            r3.invalidate()
        L47:
            return
        L48:
            android.view.TextureView r4 = r4.f73926f0
            kotlin.jvm.internal.l.f(r4, r1)
            com.apple.android.music.utils.i1.r(r4, r5, r3)
            return
    }

    private final void createAndAssignMotionManager(android.view.TextureView r8, java.lang.String r9, java.lang.String r10) {
            r7 = this;
            android.view.TextureView$SurfaceTextureListener r0 = r8.getSurfaceTextureListener()
            boolean r1 = r0 instanceof Y7.d
            if (r1 == 0) goto Lb
            Y7.d r0 = (Y7.d) r0
            goto Lc
        Lb:
            r0 = 0
        Lc:
            if (r0 == 0) goto L11
            r0.e()
        L11:
            Y7.d r1 = new Y7.d
            Y7.b r3 = r7.mMotionMgrRegistry
            r6 = 52
            r4 = 0
            r2 = r9
            r5 = r10
            r1.<init>(r2, r3, r4, r5, r6)
            S.B0 r7 = new S.B0
            r9 = 5
            r7.<init>(r1, r9)
            int r9 = r8.getWidth()
            if (r9 <= 0) goto L33
            int r9 = r8.getHeight()
            if (r9 <= 0) goto L33
            r7.invoke(r8)
            goto L51
        L33:
            boolean r9 = r8.isLaidOut()
            if (r9 == 0) goto L49
            boolean r9 = r8.isLayoutRequested()
            if (r9 != 0) goto L49
            android.view.TextureView$SurfaceTextureListener r9 = r8.getSurfaceTextureListener()
            if (r9 != r1) goto L51
            r7.invoke(r8)
            goto L51
        L49:
            com.apple.android.music.profiles.ArtistEpoxyController$f r9 = new com.apple.android.music.profiles.ArtistEpoxyController$f
            r9.<init>(r8, r1, r7)
            r8.addOnLayoutChangeListener(r9)
        L51:
            r8.setSurfaceTextureListener(r1)
            return
    }

    private static final kotlin.Unit createAndAssignMotionManager$lambda$17$lambda$15(Y7.d r1, android.view.View r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            int r0 = r2.getWidth()
            int r2 = r2.getHeight()
            r1.f(r0, r2)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }

    private final java.util.List<java.lang.String> filterFeaturedContent(java.lang.String[] r4, java.util.Map<java.lang.String, com.apple.android.music.mediaapi.models.internals.Relationship> r5) {
            r3 = this;
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            p042bi.s.E(r3, r4)
            java.lang.String r0 = "featured-release"
            boolean r4 = p042bi.n.N(r4, r0)
            r1 = 0
            r2 = 1
            if (r4 != r2) goto L2a
            if (r5 == 0) goto L21
            java.lang.Object r4 = r5.get(r0)
            com.apple.android.music.mediaapi.models.internals.Relationship r4 = (com.apple.android.music.mediaapi.models.internals.Relationship) r4
            if (r4 == 0) goto L21
            com.apple.android.music.mediaapi.models.MediaEntity[] r4 = r4.getEntities()
            goto L22
        L21:
            r4 = 0
        L22:
            if (r4 == 0) goto L2a
            int r4 = r4.length
            if (r4 != 0) goto L28
            goto L2a
        L28:
            r4 = r2
            goto L2b
        L2a:
            r4 = r1
        L2b:
            int r5 = r3.size()
            int r5 = r5 - r2
            if (r1 >= r5) goto L4a
            java.lang.Object r5 = r3.get(r1)
            java.lang.String r5 = (java.lang.String) r5
            java.lang.String r0 = "latest-release"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L48
            if (r4 == 0) goto L48
            int r5 = r1 + (-1)
            r3.remove(r1)
            r1 = r5
        L48:
            int r1 = r1 + r2
            goto L2b
        L4a:
            boolean r4 = p200j8.w.c()
            if (r4 != 0) goto L5a
            java.lang.String r4 = "nearby-upcoming-concerts"
            r3.remove(r4)
            java.lang.String r4 = "all-upcoming-concerts"
            r3.remove(r4)
        L5a:
            return r3
    }

    private final java.lang.String getUberHeaderArtworkUrl(com.apple.android.music.mediaapi.models.MediaEntity r3) {
            r2 = this;
            ai.t r0 = p223ka.d.f62653a
            android.content.Context r0 = r2.context
            java.lang.String r1 = "mediaEntity"
            kotlin.jvm.internal.l.g(r3, r1)
            com.apple.android.music.mediaapi.models.internals.EditorialVideo$Flavor r0 = ka.d.a.c(r0, r3)
            com.apple.android.music.mediaapi.models.internals.EditorialVideo r0 = r3.getEditorialVideo(r0)
            boolean r1 = p202ja.C5143u0.c()
            if (r1 == 0) goto L2f
            if (r0 == 0) goto L1e
            java.lang.String r0 = r0.getPreviewFrameImageUrl()
            goto L1f
        L1e:
            r0 = 0
        L1f:
            j7.a r1 = p199j7.a.SPECIFIC_RECTANGLE
            java.lang.String r0 = p179i7.e.j(r0, r1)
            if (r0 != 0) goto L2e
            android.content.Context r2 = r2.context
            java.lang.String r2 = ka.d.a.g(r2, r3)
            return r2
        L2e:
            return r0
        L2f:
            android.content.Context r2 = r2.context
            java.lang.String r2 = ka.d.a.g(r2, r3)
            return r2
    }

    private final void logConcertBadgeImpressions(com.apple.android.music.mediaapi.models.MediaEntity r6) {
            r5 = this;
            java.util.Map r0 = r6.getViews()
            r1 = 0
            if (r0 == 0) goto L1c
            java.lang.String r2 = "nearby-upcoming-concerts"
            java.lang.Object r0 = r0.get(r2)
            com.apple.android.music.mediaapi.models.internals.Relationship r0 = (com.apple.android.music.mediaapi.models.internals.Relationship) r0
            if (r0 == 0) goto L1c
            com.apple.android.music.mediaapi.models.internals.Meta r0 = r0.getMeta()
            if (r0 == 0) goto L1c
            java.lang.Integer r0 = r0.getCount()
            goto L1d
        L1c:
            r0 = r1
        L1d:
            java.util.Map r2 = r6.getViews()
            if (r2 == 0) goto L38
            java.lang.String r3 = "all-upcoming-concerts"
            java.lang.Object r2 = r2.get(r3)
            com.apple.android.music.mediaapi.models.internals.Relationship r2 = (com.apple.android.music.mediaapi.models.internals.Relationship) r2
            if (r2 == 0) goto L38
            com.apple.android.music.mediaapi.models.internals.Meta r2 = r2.getMeta()
            if (r2 == 0) goto L38
            java.lang.Integer r2 = r2.getCount()
            goto L39
        L38:
            r2 = r1
        L39:
            if (r0 == 0) goto L4f
            int r0 = r0.intValue()
            if (r0 <= 0) goto L4f
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.String r3 = "Nearby Shows"
            r2.<init>(r3, r0)
            java.util.Map r0 = p042bi.G.o(r2)
            goto L66
        L4f:
            if (r2 == 0) goto L65
            int r0 = r2.intValue()
            if (r0 <= 0) goto L65
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.String r3 = "On Tour"
            r2.<init>(r3, r0)
            java.util.Map r0 = p042bi.G.o(r2)
            goto L66
        L65:
            r0 = r1
        L66:
            if (r0 == 0) goto Lad
            N8.c$b r2 = new N8.c$b
            r2.<init>()
            java.lang.String r3 = r6.getId()
            r2.f13233a = r3
            java.lang.String r3 = "button"
            r2.f13234b = r3
            N8.c$c r3 = N8.c.Companion
            int r4 = r6.getContentType()
            r3.getClass()
            java.lang.String r3 = N8.c.C0128c.a(r4)
            r2.f13235c = r3
            java.lang.String r3 = r6.getKind()
            r2.f13241i = r3
            long r3 = java.lang.System.currentTimeMillis()
            r2.b(r3)
            java.lang.String r6 = r6.getTitle()
            r2.f13240h = r6
            r2.f13246o = r0
            r6 = 0
            r2.f13244m = r6
            r2.l = r6
            N8.d r5 = r5.getImpressionLogger()
            if (r5 == 0) goto Lad
            N8.c r6 = r2.a()
            r5.h(r6, r1)
        Lad:
            return
    }

    @Override // com.apple.android.music.profiles.BaseProfileEpoxyController
    public void addAboutSection() {
            r6 = this;
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r6.getCurrentData()
            boolean r1 = r0 instanceof com.apple.android.music.mediaapi.models.Artist
            if (r1 == 0) goto L157
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r0.getAttributes()
            if (r1 == 0) goto L157
            java.lang.String r1 = r1.getArtistBio()
            if (r1 == 0) goto L157
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r0.getAttributes()
            r2 = 0
            if (r1 == 0) goto L20
            java.lang.String[] r1 = r1.getGenreNames()
            goto L21
        L20:
            r1 = r2
        L21:
            if (r1 == 0) goto L37
            int r1 = r1.length
            if (r1 != 0) goto L27
            goto L37
        L27:
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r0.getAttributes()
            if (r1 == 0) goto L37
            java.lang.String[] r1 = r1.getGenreNames()
            if (r1 == 0) goto L37
            r3 = 0
            r1 = r1[r3]
            goto L38
        L37:
            r1 = r2
        L38:
            float r3 = r6.getWidthRatio()
            r4 = 1065353216(0x3f800000, float:1.0)
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            r4 = 2132017420(0x7f14010c, float:1.9673118E38)
            java.lang.String r5 = "about_section"
            if (r3 >= 0) goto Ld2
            com.apple.android.music.l r3 = new com.apple.android.music.l
            r3.<init>()
            r3.p(r5)
            com.apple.android.music.mediaapi.models.internals.Attributes r5 = r0.getAttributes()
            if (r5 == 0) goto L5a
            java.lang.String r5 = r5.getArtistBio()
            goto L5b
        L5a:
            r5 = r2
        L5b:
            r3.t()
            r3.f43615x = r5
            android.content.Context r5 = r6.getCtx()
            java.lang.String r4 = r5.getString(r4)
            r3.t()
            r3.l = r4
            com.apple.android.music.mediaapi.models.internals.Attributes r4 = r0.getAttributes()
            if (r4 == 0) goto L78
            java.lang.Boolean r4 = r4.isGroup()
            goto L79
        L78:
            r4 = r2
        L79:
            r3.t()
            r3.f43608H = r4
            com.apple.android.music.mediaapi.models.internals.Attributes r4 = r0.getAttributes()
            if (r4 == 0) goto L89
            java.lang.String r4 = r4.getBornOrFormed()
            goto L8a
        L89:
            r4 = r2
        L8a:
            r3.t()
            r3.f43609L = r4
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r0.getAttributes()
            if (r0 == 0) goto L99
            java.lang.String r2 = r0.getOrigin()
        L99:
            r3.t()
            r3.f43616y = r2
            r3.t()
            r3.f43610M = r1
            boolean r0 = r6.isAboutSectionExpanded
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r3.t()
            r3.f43612T = r0
            A6.j r0 = new A6.j
            r0.<init>(r6)
            r3.t()
            com.airbnb.epoxy.q0 r1 = new com.airbnb.epoxy.q0
            r1.<init>(r0)
            r3.f43613U = r1
            A6.k r0 = new A6.k
            r0.<init>(r6)
            r3.t()
            r3.f43614k = r0
            float r0 = r6.getWidthRatio()
            r3.t()
            r3.f43611Q = r0
            goto L154
        Ld2:
            com.apple.android.music.m r3 = new com.apple.android.music.m
            r3.<init>()
            r3.p(r5)
            com.apple.android.music.mediaapi.models.internals.Attributes r5 = r0.getAttributes()
            if (r5 == 0) goto Le5
            java.lang.String r5 = r5.getArtistBio()
            goto Le6
        Le5:
            r5 = r2
        Le6:
            r3.t()
            r3.f45329x = r5
            android.content.Context r5 = r6.getCtx()
            java.lang.String r4 = r5.getString(r4)
            r3.t()
            r3.l = r4
            com.apple.android.music.mediaapi.models.internals.Attributes r4 = r0.getAttributes()
            if (r4 == 0) goto L103
            java.lang.Boolean r4 = r4.isGroup()
            goto L104
        L103:
            r4 = r2
        L104:
            r3.t()
            r3.f45323H = r4
            com.apple.android.music.mediaapi.models.internals.Attributes r4 = r0.getAttributes()
            if (r4 == 0) goto L114
            java.lang.String r4 = r4.getBornOrFormed()
            goto L115
        L114:
            r4 = r2
        L115:
            r3.t()
            r3.f45324L = r4
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r0.getAttributes()
            if (r0 == 0) goto L124
            java.lang.String r2 = r0.getOrigin()
        L124:
            r3.t()
            r3.f45330y = r2
            r3.t()
            r3.f45325M = r1
            boolean r0 = r6.isAboutSectionExpanded
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r3.t()
            r3.f45326Q = r0
            G4.E r0 = new G4.E
            r1 = 6
            r0.<init>(r6, r1)
            r3.t()
            com.airbnb.epoxy.q0 r1 = new com.airbnb.epoxy.q0
            r1.<init>(r0)
            r3.f45327T = r1
            I3.J r0 = new I3.J
            r1 = 5
            r0.<init>(r6, r1)
            r3.t()
            r3.f45328k = r0
        L154:
            r6.add(r3)
        L157:
            return
    }

    @Override // com.apple.android.music.profiles.BaseProfileEpoxyController
    public void buildModels(com.apple.android.music.mediaapi.models.MediaEntity r10, boolean r11, java.util.Set<java.lang.String> r12) {
            r9 = this;
            r0 = 1
            java.lang.String r1 = "data"
            kotlin.jvm.internal.l.g(r10, r1)
            java.lang.String r1 = "selectedItemIds"
            kotlin.jvm.internal.l.g(r12, r1)
            super.buildModels(r10, r11, r12)
            r12 = 0
            r1 = 0
            if (r11 != 0) goto L1c2
            com.apple.android.music.profiles.ArtistEpoxyController$d r2 = new com.apple.android.music.profiles.ArtistEpoxyController$d
            r2.<init>(r9, r10)
            java.lang.String r3 = "header_artwork"
            r2.p(r3)
            java.lang.String r3 = r10.getTitle()
            r2.t()
            r2.f43131x = r3
            android.content.Context r3 = r9.context
            r4 = 2131099919(0x7f06010f, float:1.7812205E38)
            int r3 = r3.getColor(r4)
            r2.t()
            r2.f43127M = r3
            java.lang.String r3 = r9.getUberHeaderArtworkUrl(r10)
            ai.t r4 = p223ka.d.f62653a
            android.content.Context r4 = r9.context
            java.lang.String r4 = ka.d.a.d(r4, r10)
            if (r3 != 0) goto L49
            r2.t()
            r5 = 8
            r2.f43128Q = r5
            goto L4e
        L49:
            r2.t()
            r2.f43132y = r3
        L4e:
            r2.t()
            r2.f43126L = r4
            boolean r4 = p202ja.C5143u0.c()
            if (r4 == 0) goto L6f
            android.content.Context r4 = r9.context
            com.apple.android.music.mediaapi.models.internals.EditorialVideo$Flavor r4 = ka.d.a.c(r4, r10)
            com.apple.android.music.mediaapi.models.internals.EditorialVideo r4 = r10.getEditorialVideo(r4)
            if (r4 == 0) goto L6a
            java.lang.String r4 = r4.getHlsVideoUrl()
            goto L6b
        L6a:
            r4 = r1
        L6b:
            r10.getTitle()
            goto L70
        L6f:
            r4 = r1
        L70:
            r2.t()
            r2.f43125H = r4
            if (r3 == 0) goto L85
            android.content.Context r3 = r9.context
            r4 = 2131100754(0x7f060452, float:1.7813898E38)
            int r3 = r3.getColor(r4)
            r2.t()
            r2.f43127M = r3
        L85:
            java.util.Map r3 = r10.getViews()
            if (r3 == 0) goto La6
            java.lang.String r4 = "all-upcoming-concerts"
            java.lang.Object r3 = r3.get(r4)
            com.apple.android.music.mediaapi.models.internals.Relationship r3 = (com.apple.android.music.mediaapi.models.internals.Relationship) r3
            if (r3 == 0) goto La6
            com.apple.android.music.mediaapi.models.internals.Meta r3 = r3.getMeta()
            if (r3 == 0) goto La6
            java.lang.Integer r3 = r3.getCount()
            if (r3 == 0) goto La6
            int r3 = r3.intValue()
            goto La7
        La6:
            r3 = r12
        La7:
            boolean r4 = p200j8.w.c()
            if (r4 == 0) goto L1ab
            if (r3 <= 0) goto L1ab
            java.lang.String r3 = p202ja.r.c()
            java.util.Map r4 = r10.getViews()
            java.lang.String r5 = "nearby-upcoming-concerts"
            if (r4 == 0) goto Ld4
            java.lang.Object r4 = r4.get(r5)
            com.apple.android.music.mediaapi.models.internals.Relationship r4 = (com.apple.android.music.mediaapi.models.internals.Relationship) r4
            if (r4 == 0) goto Ld4
            com.apple.android.music.mediaapi.models.internals.Meta r4 = r4.getMeta()
            if (r4 == 0) goto Ld4
            java.lang.Integer r4 = r4.getCount()
            if (r4 == 0) goto Ld4
            int r4 = r4.intValue()
            goto Ld5
        Ld4:
            r4 = r12
        Ld5:
            java.util.Map r6 = r10.getViews()
            if (r6 == 0) goto Lf0
            java.lang.Object r5 = r6.get(r5)
            com.apple.android.music.mediaapi.models.internals.Relationship r5 = (com.apple.android.music.mediaapi.models.internals.Relationship) r5
            if (r5 == 0) goto Lf0
            com.apple.android.music.mediaapi.models.MediaEntity[] r5 = r5.getEntities()
            if (r5 == 0) goto Lf0
            java.lang.Object r5 = p042bi.n.S(r5)
            com.apple.android.music.mediaapi.models.MediaEntity r5 = (com.apple.android.music.mediaapi.models.MediaEntity) r5
            goto Lf1
        Lf0:
            r5 = r1
        Lf1:
            boolean r6 = r5 instanceof com.apple.android.music.mediaapi.models.Concert
            if (r6 == 0) goto Lf8
            com.apple.android.music.mediaapi.models.Concert r5 = (com.apple.android.music.mediaapi.models.Concert) r5
            goto Lf9
        Lf8:
            r5 = r1
        Lf9:
            if (r5 == 0) goto L112
            com.apple.android.music.mediaapi.models.MediaEntity r6 = r5.getVenue()
            if (r6 == 0) goto L112
            com.apple.android.music.mediaapi.models.internals.Attributes r6 = r6.getAttributes()
            if (r6 == 0) goto L112
            com.apple.android.music.mediaapi.models.internals.StructuredAddress r6 = r6.getStructuredAddress()
            if (r6 == 0) goto L112
            java.lang.String r6 = r6.getCity()
            goto L113
        L112:
            r6 = r1
        L113:
            int r3 = r3.length()
            if (r3 != 0) goto L11a
            goto L11c
        L11a:
            if (r4 != 0) goto L12b
        L11c:
            android.content.Context r3 = r9.context
            android.content.res.Resources r3 = r3.getResources()
            r4 = 2132020102(0x7f140b86, float:1.9678558E38)
            java.lang.String r3 = r3.getString(r4)
            goto L1a3
        L12b:
            if (r4 != r0) goto L196
            if (r5 == 0) goto L196
            if (r6 == 0) goto L196
            java.time.LocalDateTime r3 = r5.getStartLocalDateTime()
            if (r3 == 0) goto L140
            java.time.ZoneId r7 = r5.getZoneId()
            java.time.ZonedDateTime r3 = r3.atZone(r7)
            goto L141
        L140:
            r3 = r1
        L141:
            if (r3 == 0) goto L148
            java.time.Instant r3 = r3.toInstant()
            goto L149
        L148:
            r3 = r1
        L149:
            java.lang.String r7 = " • "
            if (r3 == 0) goto L169
            android.content.Context r4 = r9.getCtx()
            java.util.Date r3 = java.util.Date.from(r3)
            java.lang.String r8 = "from(...)"
            kotlin.jvm.internal.l.f(r3, r8)
            com.apple.android.music.utils.J$a r8 = com.apple.android.music.utils.J.a.MONTH_AND_DAY
            java.time.ZoneId r5 = r5.getZoneId()
            java.lang.String r3 = com.apple.android.music.utils.J.s(r4, r3, r8, r5)
            java.lang.String r3 = J3.C1334e.a(r3, r7, r6)
            goto L1a3
        L169:
            android.content.Context r3 = r9.context
            android.content.res.Resources r3 = r3.getResources()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r4)
            java.lang.Object[] r5 = new java.lang.Object[]{r5}
            r8 = 2131886093(0x7f12000d, float:1.9406755E38)
            java.lang.String r3 = r3.getQuantityString(r8, r4, r5)
            java.lang.String r4 = "getQuantityString(...)"
            kotlin.jvm.internal.l.f(r3, r4)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r3)
            r4.append(r7)
            r4.append(r6)
            java.lang.String r3 = r4.toString()
            goto L1a3
        L196:
            android.content.Context r3 = r9.context
            android.content.res.Resources r3 = r3.getResources()
            r4 = 2132018035(0x7f140373, float:1.9674365E38)
            java.lang.String r3 = r3.getString(r4)
        L1a3:
            kotlin.jvm.internal.l.d(r3)
            r2.t()
            r2.f43129T = r3
        L1ab:
            J4.i1 r3 = new J4.i1
            r3.<init>(r10, r9)
            r2.t()
            r2.f43130k = r3
            com.apple.android.music.profiles.ArtistEpoxyController$e r3 = new com.apple.android.music.profiles.ArtistEpoxyController$e
            r3.<init>(r11)
            r2.t()
            r2.l = r3
            r9.add(r2)
        L1c2:
            com.apple.android.music.mediaapi.models.internals.Meta r11 = r10.getMeta()
            if (r11 == 0) goto L1d3
            com.apple.android.music.mediaapi.models.internals.Views r11 = r11.getViews()
            if (r11 == 0) goto L1d3
            java.lang.String[] r11 = r11.getOrder()
            goto L1d4
        L1d3:
            r11 = r1
        L1d4:
            if (r11 == 0) goto L222
            com.apple.android.music.mediaapi.models.internals.Meta r11 = r10.getMeta()
            if (r11 == 0) goto L1e7
            com.apple.android.music.mediaapi.models.internals.Views r11 = r11.getViews()
            if (r11 == 0) goto L1e7
            java.lang.String[] r11 = r11.getOrder()
            goto L1e8
        L1e7:
            r11 = r1
        L1e8:
            kotlin.jvm.internal.l.d(r11)
            java.util.Map r2 = r10.getViews()
            java.util.List r11 = r9.filterFeaturedContent(r11, r2)
            if (r11 == 0) goto L222
            java.lang.Iterable r11 = (java.lang.Iterable) r11
            java.util.Iterator r11 = r11.iterator()
        L1fb:
            boolean r2 = r11.hasNext()
            if (r2 == 0) goto L222
            java.lang.Object r2 = r11.next()
            int r3 = r12 + 1
            if (r12 < 0) goto L21e
            java.lang.String r2 = (java.lang.String) r2
            java.util.Map r4 = r10.getViews()
            if (r4 == 0) goto L21c
            java.lang.Object r4 = r4.get(r2)
            com.apple.android.music.mediaapi.models.internals.Relationship r4 = (com.apple.android.music.mediaapi.models.internals.Relationship) r4
            if (r4 == 0) goto L21c
            r9.populateViews(r2, r4, r12)
        L21c:
            r12 = r3
            goto L1fb
        L21e:
            p042bi.o.z()
            throw r1
        L222:
            return
    }

    @Override // com.apple.android.music.profiles.BaseProfileEpoxyController, com.airbnb.epoxy.Typed3EpoxyController
    public /* bridge */ /* synthetic */ void buildModels(com.apple.android.music.mediaapi.models.MediaEntity r1, java.lang.Boolean r2, java.util.Set<java.lang.String> r3) {
            r0 = this;
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            java.util.Set r3 = (java.util.Set) r3
            r0.buildModels(r1, r2, r3)
            return
    }

    public final android.content.Context getContext() {
            r0 = this;
            android.content.Context r0 = r0.context
            return r0
    }

    @Override // com.apple.android.music.profiles.BaseProfileEpoxyController
    public com.apple.android.music.common.C3492t0 getViewController(android.content.Context r1) {
            r0 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r1, r0)
            com.apple.android.music.profiles.ArtistEpoxyController$b r0 = new com.apple.android.music.profiles.ArtistEpoxyController$b
            r0.<init>(r1)
            return r0
    }

    public final void headerPageHParamBasicTypes(com.airbnb.epoxy.X r1, p308oi.l<java.lang.Object, kotlin.Unit> r2, p308oi.l<? super com.airbnb.epoxy.AbstractC3235l.a, kotlin.Unit> r3, p308oi.l<? super com.airbnb.epoxy.AbstractC3235l.a, kotlin.Unit> r4) {
            r0 = this;
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "modelInitializer"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "handleViewAttached"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "handleViewDetached"
            kotlin.jvm.internal.l.g(r4, r0)
            com.apple.android.music.profiles.ArtistEpoxyController$g r0 = new com.apple.android.music.profiles.ArtistEpoxyController$g
            r0.<init>(r3, r4)
            r2.invoke(r0)
            r1.add(r0)
            return
    }

    @Override // com.apple.android.music.profiles.BaseProfileEpoxyController
    public boolean isActionbarOverlay(com.apple.android.music.mediaapi.models.MediaEntity r2) {
            r1 = this;
            r0 = 0
            if (r2 == 0) goto Lb
            java.lang.String r1 = r1.getUberHeaderArtworkUrl(r2)
            if (r1 == 0) goto Lb
            r1 = 1
            return r1
        Lb:
            return r0
    }

    @Override // com.apple.android.music.profiles.BaseProfileEpoxyController, com.airbnb.epoxy.r
    public void onAttachedToRecyclerView(androidx.recyclerview.widget.RecyclerView r2) {
            r1 = this;
            java.lang.String r0 = "recyclerView"
            kotlin.jvm.internal.l.g(r2, r0)
            com.airbnb.epoxy.M r1 = r1.mVisibilityTracker
            r1.a(r2)
            return
    }

    @Override // com.apple.android.music.profiles.BaseProfileEpoxyController, com.airbnb.epoxy.r
    public void onDetachedFromRecyclerView(androidx.recyclerview.widget.RecyclerView r2) {
            r1 = this;
            java.lang.String r0 = "recyclerView"
            kotlin.jvm.internal.l.g(r2, r0)
            com.airbnb.epoxy.M r1 = r1.mVisibilityTracker
            r1.c(r2)
            return
    }

    @Override // com.apple.android.music.profiles.BaseProfileEpoxyController
    public void onTitleScrolled(int r4, float r5) {
            r3 = this;
            com.airbnb.epoxy.s r0 = r3.getAdapter()
            com.airbnb.epoxy.h r0 = r0.f37487f
            com.airbnb.epoxy.s r3 = r3.getAdapter()
            com.airbnb.epoxy.w r3 = r3.H()
            F.u<com.airbnb.epoxy.J> r0 = r0.f37491a
            long r1 = r3.f37592a
            java.lang.Object r3 = r0.b(r1)
            com.airbnb.epoxy.J r3 = (com.airbnb.epoxy.J) r3
            if (r3 == 0) goto L30
            android.view.View r3 = r3.f33215a
            if (r3 == 0) goto L30
            android.view.View r3 = r3.findViewById(r4)
            if (r3 == 0) goto L30
            int r4 = r3.getHeight()
            float r4 = (float) r4
            float r0 = com.apple.android.music.profiles.ArtistEpoxyController.HEADER_PARALLAX_MULTIPLIER
            float r4 = r4 * r0
            float r4 = r4 * r5
            r3.setTranslationY(r4)
        L30:
            return
    }

    public final void pauseMotion() {
            r0 = this;
            Y7.b r0 = r0.mMotionMgrRegistry
            r0.c()
            return
    }

    public final void restartMotion() {
            r1 = this;
            com.airbnb.epoxy.M r0 = r1.mVisibilityTracker
            r0.b()
            com.airbnb.epoxy.M r1 = r1.mVisibilityTracker
            r0 = 1
            r1.d(r0)
            return
    }
}
