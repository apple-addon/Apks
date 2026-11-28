package com.apple.android.music.collection.mediaapi.controller;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000Ä\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\b\t*\u0002y\u007f\b\u0007\u0018\u0000 \u0082\u00012\u0018\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0001:\b\u0083\u0001\u0084\u0001\u0085\u0001\u0086\u0001B'\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0015¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0015¢\u0006\u0004\b\u0014\u0010\u0013J)\u0010\u0017\u001a\u00020\u00112\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\b\u0010\u0016\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0011H\u0086@¢\u0006\u0004\b\u0019\u0010\u001aJ\"\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u00042\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0086@¢\u0006\u0004\b\u001e\u0010\u001fJ&\u0010!\u001a\u0004\u0018\u00010\u00042\u0006\u0010 \u001a\u00020\u00042\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0086@¢\u0006\u0004\b!\u0010\u001fJ\r\u0010\"\u001a\u00020\u0011¢\u0006\u0004\b\"\u0010#J9\u0010+\u001a\u00020\u00112\b\u0010%\u001a\u0004\u0018\u00010$2\b\u0010&\u001a\u0004\u0018\u00010\u00042\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00040'2\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b+\u0010,J\u0018\u0010/\u001a\u00020\u00112\u0006\u0010.\u001a\u00020-H\u0082@¢\u0006\u0004\b/\u00100J\u0017\u00103\u001a\u00020\u00112\u0006\u00102\u001a\u000201H\u0002¢\u0006\u0004\b3\u00104J%\u00109\u001a\u0002082\u0006\u00106\u001a\u0002052\f\u00107\u001a\b\u0012\u0004\u0012\u00020\u00040'H\u0002¢\u0006\u0004\b9\u0010:J\u0017\u0010=\u001a\u00020\u00032\u0006\u0010<\u001a\u00020;H\u0002¢\u0006\u0004\b=\u0010>J\"\u0010C\u001a\u0004\u0018\u00010\u001c2\u0006\u0010@\u001a\u00020?2\u0006\u0010B\u001a\u00020AH\u0082@¢\u0006\u0004\bC\u0010DR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010ER\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010FR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010GR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010HR\u0018\u0010I\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0018\u0010L\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR(\u0010N\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bN\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR\"\u0010T\u001a\u00020$8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR\u0018\u0010[\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R\u0016\u0010^\u001a\u00020]8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R\u0018\u0010`\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\"\u0010b\u001a\u00020]8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bb\u0010_\u001a\u0004\bc\u0010d\"\u0004\be\u0010fR\u001c\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00040'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010gR\u0016\u0010h\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010iR\u0016\u0010j\u001a\u00020]8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010_R\u0018\u0010l\u001a\u0004\u0018\u00010k8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010mR\"\u0010n\u001a\u00020]8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bn\u0010_\u001a\u0004\bo\u0010d\"\u0004\bp\u0010fR\"\u0010q\u001a\u00020]8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bq\u0010_\u001a\u0004\br\u0010d\"\u0004\bs\u0010fR\"\u0010t\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bt\u0010i\u001a\u0004\bu\u0010v\"\u0004\bw\u0010xR\u0014\u0010z\u001a\u00020y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bz\u0010{R\"\u0010}\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00030|8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b}\u0010~R\u0019\u0010\u0080\u0001\u001a\u00020\u007f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0080\u0001\u0010\u0081\u0001¨\u0006\u0087\u0001"}, d2 = {"Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;", "Lcom/airbnb/epoxy/Typed2EpoxyController;", "", "", "", "Landroid/content/Context;", "ctx", "Lo7/J;", "callbacks", "Lcom/apple/android/music/collection/mediaapi/controller/b;", "playlistPresenter", "Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;", "viewModel", "<init>", "(Landroid/content/Context;Lo7/J;Lcom/apple/android/music/collection/mediaapi/controller/b;Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "", "onAttachedToRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "onDetachedFromRecyclerView", "selectedItemsPositionIndex", "playlistTitle", "buildModels", "(Ljava/util/Set;Ljava/lang/String;)V", "savePlaylistExpression", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "imageFileName", "Landroid/graphics/Bitmap;", "composeViewBitmap", "cacheExpressionArtwork", "(Ljava/lang/String;Landroid/graphics/Bitmap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "artworkFileName", "getCoverArtworkBitmap", "cleanup", "()V", "LJ9/a;", "data", "title", "", "colors", "Ln7/a$d;", "initState", "buildModelsNewPlaylist", "(LJ9/a;Ljava/lang/String;Ljava/util/List;Ln7/a$d;)V", "Lcom/apple/android/music/common/views/CustomEditText;", "titleEditText", "registerTitleChangesListener", "(Lcom/apple/android/music/common/views/CustomEditText;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/google/android/material/tabs/TabLayout;", "tabLayout", "createTabLayout", "(Lcom/google/android/material/tabs/TabLayout;)V", "Ln7/a$a;", "artworkCover", "adapterColors", "Lcom/apple/android/music/model/CoverArtworkRecipe;", "getRecipeForPosition", "(Ln7/a$a;Ljava/util/List;)Lcom/apple/android/music/model/CoverArtworkRecipe;", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "entity", "getInstanceCount", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I", "Landroidx/viewpager2/widget/ViewPager2;", "viewPager", "Lfc/d;", "expression9", "awaitExpression9Bitmap", "(Landroidx/viewpager2/widget/ViewPager2;Lfc/d;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/content/Context;", "Lo7/J;", "Lcom/apple/android/music/collection/mediaapi/controller/b;", "Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;", "coverViewPager", "Landroidx/viewpager2/widget/ViewPager2;", "Lcom/google/android/material/tabs/c;", "artworkTabLayoutMediator", "Lcom/google/android/material/tabs/c;", "selectedItems", "Ljava/util/Set;", "getSelectedItems", "()Ljava/util/Set;", "setSelectedItems", "(Ljava/util/Set;)V", "session", "LJ9/a;", "getSession", "()LJ9/a;", "setSession", "(LJ9/a;)V", "Lcom/apple/android/music/mediaapi/models/Playlist;", "playlist", "Lcom/apple/android/music/mediaapi/models/Playlist;", "", "isPlaylistCollaborator", "Z", "firstItemId", "Ljava/lang/String;", "newPlaylistLook", "getNewPlaylistLook", "()Z", "setNewPlaylistLook", "(Z)V", "Ljava/util/List;", "currentGeneratedArt", "I", "isEditTextFocused", "LNj/r0;", "titleEditListenerJob", "LNj/r0;", "hidePublicSwitch", "getHidePublicSwitch", "setHidePublicSwitch", "shouldUpdateHeaderOnly", "getShouldUpdateHeaderOnly", "setShouldUpdateHeaderOnly", "RV_POSITION_ADJUSTMENT", "getRV_POSITION_ADJUSTMENT", "()I", "setRV_POSITION_ADJUSTMENT", "(I)V", "com/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$k", "descTextWatcher", "Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$k;", "", "mDuplicateIds", "Ljava/util/Map;", "com/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$m", "mModelBuildLstnr", "Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$m;", "Companion", "d", "a", "c", "b", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NewPlaylistPageController extends com.airbnb.epoxy.Typed2EpoxyController<java.util.Set<? extends java.lang.Integer>, java.lang.String> {
    public static final int $stable = 8;
    public static final com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.d Companion = null;
    private static final java.lang.String DISCOVERY_OFF_TARGET_ID = "discoveryOff";
    private static final java.lang.String DISCOVERY_ON_TARGET_ID = "discoveryOn";
    private static final long EXPRESSION_9_BITMAP_TIMEOUT_MS = 3000;
    private static final java.lang.String TAG = null;
    private volatile int RV_POSITION_ADJUSTMENT;
    private com.google.android.material.tabs.c artworkTabLayoutMediator;
    private final p297o7.J callbacks;
    private java.util.List<java.lang.String> colors;
    private androidx.viewpager2.widget.ViewPager2 coverViewPager;
    private final android.content.Context ctx;
    private int currentGeneratedArt;
    private final com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.k descTextWatcher;
    private java.lang.String firstItemId;
    private volatile boolean hidePublicSwitch;
    private boolean isEditTextFocused;
    private boolean isPlaylistCollaborator;
    private final java.util.Map<java.lang.String, java.lang.Integer> mDuplicateIds;
    private com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.m mModelBuildLstnr;
    private boolean newPlaylistLook;
    private com.apple.android.music.mediaapi.models.Playlist playlist;
    private final com.apple.android.music.collection.mediaapi.controller.b playlistPresenter;
    public java.util.Set<java.lang.Integer> selectedItems;
    public J9.a session;
    private volatile boolean shouldUpdateHeaderOnly;
    private Nj.InterfaceC1721r0 titleEditListenerJob;
    private final com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel viewModel;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends androidx.recyclerview.widget.m.e<p277n7.a.C0776a> {
        @Override // androidx.recyclerview.widget.m.e
        public final boolean a(p277n7.a.C0776a r2, p277n7.a.C0776a r3) {
                r1 = this;
                n7.a$a r2 = (p277n7.a.C0776a) r2
                n7.a$a r3 = (p277n7.a.C0776a) r3
                java.lang.String r1 = "oldItem"
                kotlin.jvm.internal.l.g(r2, r1)
                java.lang.String r1 = "newItem"
                kotlin.jvm.internal.l.g(r3, r1)
                java.lang.String r1 = r2.f65764a
                java.lang.String r0 = r3.f65764a
                boolean r1 = kotlin.jvm.internal.l.c(r1, r0)
                if (r1 == 0) goto L38
                java.lang.Integer r1 = r2.f65768e
                java.lang.Integer r0 = r3.f65768e
                boolean r1 = kotlin.jvm.internal.l.c(r1, r0)
                if (r1 == 0) goto L38
                java.util.List<java.lang.String> r1 = r2.f65766c
                java.util.List<java.lang.String> r0 = r3.f65766c
                boolean r1 = kotlin.jvm.internal.l.c(r1, r0)
                if (r1 == 0) goto L38
                java.util.List<java.lang.String> r1 = r2.f65772i
                java.util.List<java.lang.String> r2 = r3.f65772i
                boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
                if (r1 == 0) goto L38
                r1 = 1
                return r1
            L38:
                r1 = 0
                return r1
        }

        @Override // androidx.recyclerview.widget.m.e
        public final boolean b(p277n7.a.C0776a r1, p277n7.a.C0776a r2) {
                r0 = this;
                n7.a$a r1 = (p277n7.a.C0776a) r1
                n7.a$a r2 = (p277n7.a.C0776a) r2
                java.lang.String r0 = "oldItem"
                kotlin.jvm.internal.l.g(r1, r0)
                java.lang.String r0 = "newItem"
                kotlin.jvm.internal.l.g(r2, r0)
                int r0 = r1.f65765b
                int r1 = r2.f65765b
                if (r0 != r1) goto L16
                r0 = 1
                return r0
            L16:
                r0 = 0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class b extends androidx.recyclerview.widget.RecyclerView.D {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public final p338q8.E2 f38458u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController f38459v;

        public b(com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController r1, p338q8.E2 r2) {
                r0 = this;
                r0.f38459v = r1
                android.view.View r1 = r2.f30564d
                r0.<init>(r1)
                r0.f38458u = r2
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class c extends androidx.recyclerview.widget.v<p277n7.a.C0776a, com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.b> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public java.util.List<java.lang.String> f38460e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public n7.a.d f38461f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public java.lang.String[] f38462g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController f38463h;

        public c(com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController r2, java.util.List<java.lang.String> r3, n7.a.d r4, java.lang.String[] r5) {
                r1 = this;
                java.lang.String r0 = "colors"
                kotlin.jvm.internal.l.g(r3, r0)
                java.lang.String r0 = "initState"
                kotlin.jvm.internal.l.g(r4, r0)
                r1.f38463h = r2
                com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController$a r2 = new com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController$a
                r2.<init>()
                r1.<init>(r2)
                r1.f38460e = r3
                r1.f38461f = r4
                r1.f38462g = r5
                return
        }

        @Override // androidx.recyclerview.widget.RecyclerView.f
        public final int f(int r1) {
                r0 = this;
                r0 = 2131558887(0x7f0d01e7, float:1.8743102E38)
                return r0
        }

        @Override // androidx.recyclerview.widget.RecyclerView.f
        public final void l(androidx.recyclerview.widget.RecyclerView.D r9, int r10) {
                r8 = this;
                com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController$b r9 = (com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.b) r9
                androidx.recyclerview.widget.e<T> r0 = r8.f33600d
                java.util.List<T> r0 = r0.f33401f
                int r0 = r0.size()
                com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController r1 = r8.f38463h
                if (r10 < r0) goto L16
                boolean r0 = com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.access$isPlaylistCollaborator$p(r1)
                if (r0 != 0) goto L16
                goto L17e
            L16:
                java.lang.Object r8 = r8.w(r10)
                java.lang.String r0 = "getItem(...)"
                kotlin.jvm.internal.l.f(r8, r0)
                n7.a$a r8 = (p277n7.a.C0776a) r8
                com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.access$getTAG$cp()
                r8.toString()
                java.util.List<java.lang.String> r0 = r8.f65772i
                java.util.Objects.toString(r0)
                q8.E2 r2 = r9.f38458u
                androidx.compose.ui.platform.ComposeView r3 = r2.f69840b0
                java.lang.String r4 = "composeView"
                kotlin.jvm.internal.l.f(r3, r4)
                p1.a r4 = r8.f65771h
                r5 = 8
                r6 = 0
                if (r4 == 0) goto L51
                com.apple.android.music.collection.mediaapi.controller.c r9 = new com.apple.android.music.collection.mediaapi.controller.c
                r9.<init>(r8)
                H0.h r0 = new H0.h
                r4 = -1181904234(0xffffffffb98d9296, float:-2.700283E-4)
                r7 = 1
                r0.<init>(r4, r9, r7)
                r3.setContent(r0)
                r3.setVisibility(r6)
                goto L8c
            L51:
                r3.d()
                r3.setVisibility(r5)
                java.lang.Integer r3 = r8.f65768e
                r2.o0(r3)
                android.graphics.drawable.Drawable r3 = r8.f65769f
                r2.p0(r3)
                boolean r3 = r8.f65773j
                if (r3 == 0) goto L76
                com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController r9 = r9.f38459v
                android.content.Context r9 = com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.access$getCtx$p(r9)
                r3 = 2131232672(0x7f0807a0, float:1.808146E38)
                android.graphics.drawable.Drawable r9 = r9.getDrawable(r3)
                r2.q0(r9)
                goto L7b
            L76:
                android.graphics.drawable.Drawable r9 = r8.f65770g
                r2.q0(r9)
            L7b:
                if (r0 == 0) goto L88
                java.util.Collection r0 = (java.util.Collection) r0
                java.lang.String[] r9 = new java.lang.String[r6]
                java.lang.Object[] r9 = r0.toArray(r9)
                java.lang.String[] r9 = (java.lang.String[]) r9
                goto L89
            L88:
                r9 = 0
            L89:
                r2.setImageUrls(r9)
            L8c:
                java.lang.String r9 = r8.f65764a
                r2.setTitle(r9)
                java.lang.Integer r8 = r8.f65767d
                r2.r0(r8)
                r2.n()
                com.apple.android.music.common.views.CustomTextView r8 = r2.f69842d0
                java.lang.String r9 = "playlistTitleTextview"
                kotlin.jvm.internal.l.f(r8, r9)
                if (r10 != 0) goto La9
                boolean r9 = com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.access$isPlaylistCollaborator$p(r1)
                if (r9 != 0) goto La9
                goto Laa
            La9:
                r5 = r6
            Laa:
                r8.setVisibility(r5)
                if (r10 <= 0) goto L17e
                boolean r9 = com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.access$isPlaylistCollaborator$p(r1)
                if (r9 != 0) goto L17e
                r9 = -1123335274(0xffffffffbd0b4396, float:-0.034)
                r8.setLetterSpacing(r9)
                android.content.Context r9 = r8.getContext()
                android.content.res.Resources r9 = r9.getResources()
                r10 = 2131165289(0x7f070069, float:1.794479E38)
                float r9 = r9.getDimension(r10)
                android.view.ViewGroup$LayoutParams r10 = r8.getLayoutParams()
                boolean r0 = r10 instanceof android.view.ViewGroup.MarginLayoutParams
                if (r0 == 0) goto Ld9
                android.view.ViewGroup$MarginLayoutParams r10 = (android.view.ViewGroup.MarginLayoutParams) r10
                int r10 = r10.getMarginStart()
                goto Lda
            Ld9:
                r10 = r6
            Lda:
                float r10 = (float) r10
                float r9 = r9 - r10
                android.view.ViewGroup$LayoutParams r10 = r8.getLayoutParams()
                boolean r0 = r10 instanceof android.view.ViewGroup.MarginLayoutParams
                if (r0 == 0) goto Leb
                android.view.ViewGroup$MarginLayoutParams r10 = (android.view.ViewGroup.MarginLayoutParams) r10
                int r10 = r10.getMarginEnd()
                goto Lec
            Leb:
                r10 = r6
            Lec:
                float r10 = (float) r10
                float r9 = r9 - r10
                int r9 = (int) r9
                r10 = 1073741824(0x40000000, float:2.0)
                int r9 = android.view.View.MeasureSpec.makeMeasureSpec(r9, r10)
                int r10 = android.view.View.MeasureSpec.makeMeasureSpec(r6, r6)
                r8.measure(r9, r10)
                com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.access$getTAG$cp()
                java.lang.CharSequence r9 = r8.getText()
                r9.length()
                r8.getTextSize()
                java.lang.CharSequence r9 = r8.getText()
                r8.getMeasuredHeight()
                java.util.Objects.toString(r9)
                java.lang.CharSequence r9 = r8.getText()
                int r9 = r9.length()
                r10 = 30
                r0 = 1065353216(0x3f800000, float:1.0)
                if (r9 > r10) goto L146
                android.content.Context r9 = r8.getContext()
                android.content.res.Resources r9 = r9.getResources()
                r10 = 2131165294(0x7f07006e, float:1.7944801E38)
                float r9 = r9.getDimension(r10)
                r8.setTextSize(r9)
                android.content.Context r9 = r8.getContext()
                android.content.res.Resources r9 = r9.getResources()
                r10 = 2131165290(0x7f07006a, float:1.7944793E38)
                float r9 = r9.getDimension(r10)
                r8.setLineSpacing(r9, r0)
                goto L16a
            L146:
                android.content.Context r9 = r8.getContext()
                android.content.res.Resources r9 = r9.getResources()
                r10 = 2131165295(0x7f07006f, float:1.7944803E38)
                float r9 = r9.getDimension(r10)
                r8.setTextSize(r9)
                android.content.Context r9 = r8.getContext()
                android.content.res.Resources r9 = r9.getResources()
                r10 = 2131165292(0x7f07006c, float:1.7944797E38)
                float r9 = r9.getDimension(r10)
                r8.setLineSpacing(r9, r0)
            L16a:
                java.lang.CharSequence r9 = r8.getText()
                java.lang.String r9 = r9.toString()
                boolean r9 = com.apple.android.music.utils.L0.a(r9)
                if (r9 == 0) goto L17a
                r9 = 6
                goto L17b
            L17a:
                r9 = 5
            L17b:
                r8.setTextAlignment(r9)
            L17e:
                return
        }

        @Override // androidx.recyclerview.widget.RecyclerView.f
        public final androidx.recyclerview.widget.RecyclerView.D n(android.view.ViewGroup r4, int r5) {
                r3 = this;
                android.content.Context r0 = r4.getContext()
                android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r0)
                q8.W2 r1 = androidx.databinding.g.f30585b
                r2 = 0
                androidx.databinding.ViewDataBinding r4 = androidx.databinding.g.d(r0, r5, r4, r2, r1)
                q8.E2 r4 = (p338q8.E2) r4
                com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController$b r5 = new com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController$b
                kotlin.jvm.internal.l.d(r4)
                com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController r3 = r3.f38463h
                r5.<init>(r3, r4)
                return r5
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d {
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController", f = "NewPlaylistPageController.kt", l = {771}, m = "awaitExpression9Bitmap")
    public static final class e extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public p123fc.d f38464a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f38465b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController f38466c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f38467d;

        public e(com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController r1, kotlin.coroutines.Continuation<? super com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.e> r2) {
                r0 = this;
                r0.f38466c = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f38465b = r2
                int r2 = r1.f38467d
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f38467d = r2
                com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController r2 = r1.f38466c
                r0 = 0
                java.lang.Object r1 = com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.access$awaitExpression9Bitmap(r2, r0, r0, r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController$awaitExpression9Bitmap$bitmap$1", f = "NewPlaylistPageController.kt", l = {772}, m = "invokeSuspend")
    public static final class f extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super android.graphics.Bitmap>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f38468a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p123fc.d f38469b;

        public f(p123fc.d r1, kotlin.coroutines.Continuation<? super com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.f> r2) {
                r0 = this;
                r0.f38469b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController$f r1 = new com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController$f
                fc.d r0 = r0.f38469b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super android.graphics.Bitmap> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController$f r0 = (com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.f) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f38468a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                return r4
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                fc.d r4 = r3.f38469b
                Qj.x0 r4 = r4.getOnBitmapGenerated()
                Qj.a0 r1 = new Qj.a0
                r1.<init>(r4)
                r3.f38468a = r2
                java.lang.Object r3 = com.apple.android.music.library3.Q0.v(r1, r3)
                if (r3 != r0) goto L2c
                return r0
            L2c:
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g implements com.airbnb.epoxy.b0<com.apple.android.music.W, com.airbnb.epoxy.AbstractC3235l.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController f38470a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f38471b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ java.util.List<java.lang.String> f38472c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ n7.a.d f38473d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ kotlin.jvm.internal.F<java.lang.String[]> f38474e;

        public g(com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController r1, java.lang.String r2, java.util.List<java.lang.String> r3, n7.a.d r4, kotlin.jvm.internal.F<java.lang.String[]> r5) {
                r0 = this;
                r0.<init>()
                r0.f38470a = r1
                r0.f38471b = r2
                r0.f38472c = r3
                r0.f38473d = r4
                r0.f38474e = r5
                return
        }

        @Override // com.airbnb.epoxy.b0
        public final void onModelBound(com.airbnb.epoxy.AbstractC3245w r12, com.airbnb.epoxy.AbstractC3235l.a r13, int r14) {
                r11 = this;
                com.apple.android.music.W r12 = (com.apple.android.music.W) r12
                com.airbnb.epoxy.l$a r13 = (com.airbnb.epoxy.AbstractC3235l.a) r13
                r12 = 0
                if (r13 == 0) goto La
                androidx.databinding.ViewDataBinding r13 = r13.f37500a
                goto Lb
            La:
                r13 = r12
            Lb:
                boolean r14 = r13 instanceof p338q8.AbstractC5988l3
                if (r14 == 0) goto L12
                q8.l3 r13 = (p338q8.AbstractC5988l3) r13
                goto L13
            L12:
                r13 = r12
            L13:
                if (r13 == 0) goto L155
                com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController r14 = r11.f38470a
                androidx.viewpager2.widget.ViewPager2 r0 = r13.f72842X
                com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.access$setCoverViewPager$p(r14, r0)
                androidx.viewpager2.widget.ViewPager2 r0 = com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.access$getCoverViewPager$p(r14)
                r1 = 0
                if (r0 == 0) goto L26
                r0.setOrientation(r1)
            L26:
                androidx.viewpager2.widget.ViewPager2 r0 = com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.access$getCoverViewPager$p(r14)
                if (r0 == 0) goto L30
                r2 = 1
                r0.setOffscreenPageLimit(r2)
            L30:
                androidx.viewpager2.widget.ViewPager2 r0 = com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.access$getCoverViewPager$p(r14)
                if (r0 == 0) goto L3b
                android.view.View r0 = r0.getChildAt(r1)
                goto L3c
            L3b:
                r0 = r12
            L3c:
                boolean r2 = r0 instanceof androidx.recyclerview.widget.RecyclerView
                if (r2 == 0) goto L43
                androidx.recyclerview.widget.RecyclerView r0 = (androidx.recyclerview.widget.RecyclerView) r0
                goto L44
            L43:
                r0 = r12
            L44:
                if (r0 == 0) goto L7f
                android.content.Context r2 = r0.getContext()
                boolean r2 = com.apple.android.music.utils.f1.j(r2)
                if (r2 != 0) goto L57
                android.util.DisplayMetrics r2 = com.apple.android.music.utils.f1.g()
                int r2 = r2.widthPixels
                goto L62
            L57:
                android.content.res.Resources r2 = r0.getResources()
                r3 = 2131165466(0x7f07011a, float:1.794515E38)
                int r2 = r2.getDimensionPixelSize(r3)
            L62:
                o7.J r3 = com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.access$getCallbacks$p(r14)
                int r3 = r3.getDecorViewHorizontalPadding()
                int r2 = r2 - r3
                android.content.res.Resources r3 = r0.getResources()
                r4 = 2131165634(0x7f0701c2, float:1.794549E38)
                int r3 = r3.getDimensionPixelSize(r4)
                int r2 = r2 - r3
                int r2 = r2 / 2
                r0.setPadding(r2, r1, r2, r1)
                r0.setClipToPadding(r1)
            L7f:
                com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r0 = com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.access$getViewModel$p(r14)
                n7.a r1 = p277n7.a.f65763a
                android.content.Context r2 = com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.access$getCtx$p(r14)
                android.content.Context r3 = r2.getApplicationContext()
                java.lang.String r2 = "getApplicationContext(...)"
                kotlin.jvm.internal.l.f(r3, r2)
                J9.a r6 = r14.getSession()
                kotlin.jvm.internal.F<java.lang.String[]> r2 = r11.f38474e
                T r4 = r2.f62969a
                java.lang.String[] r4 = (java.lang.String[]) r4
                if (r4 == 0) goto La4
                java.util.List r4 = p042bi.n.m0(r4)
                r9 = r4
                goto La5
            La4:
                r9 = r12
            La5:
                boolean r10 = com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.access$isPlaylistCollaborator$p(r14)
                r1.getClass()
                java.lang.String r4 = r11.f38471b
                java.util.List<java.lang.String> r5 = r11.f38472c
                n7.a$d r7 = r11.f38473d
                r8 = 0
                java.util.ArrayList r11 = p277n7.a.d(r3, r4, r5, r6, r7, r8, r9, r10)
                r0.setCoversList(r11)
                com.apple.android.music.player.fragment.z0 r11 = new com.apple.android.music.player.fragment.z0
                r0 = 1
                r11.<init>(r14, r7, r13, r0)
                androidx.viewpager2.widget.ViewPager2 r0 = com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.access$getCoverViewPager$p(r14)
                if (r0 == 0) goto Lcb
                androidx.recyclerview.widget.RecyclerView$f r0 = r0.getAdapter()
                goto Lcc
            Lcb:
                r0 = r12
            Lcc:
                if (r0 != 0) goto Lfd
                com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController$c r12 = new com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController$c
                T r0 = r2.f62969a
                java.lang.String[] r0 = (java.lang.String[]) r0
                r12.<init>(r14, r5, r7, r0)
                androidx.viewpager2.widget.ViewPager2 r0 = com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.access$getCoverViewPager$p(r14)
                if (r0 == 0) goto Le0
                r0.setAdapter(r12)
            Le0:
                r11.invoke()
                com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r11 = com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.access$getViewModel$p(r14)
                java.util.List r11 = r11.getCoversList()
                r12.x(r11)
                androidx.viewpager2.widget.ViewPager2 r11 = com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.access$getCoverViewPager$p(r14)
                if (r11 == 0) goto L145
                com.apple.android.music.collection.mediaapi.controller.d r12 = new com.apple.android.music.collection.mediaapi.controller.d
                r12.<init>(r7, r14)
                r11.b(r12)
                goto L145
            Lfd:
                androidx.viewpager2.widget.ViewPager2 r0 = com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.access$getCoverViewPager$p(r14)
                if (r0 == 0) goto L108
                androidx.recyclerview.widget.RecyclerView$f r0 = r0.getAdapter()
                goto L109
            L108:
                r0 = r12
            L109:
                boolean r1 = r0 instanceof com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.c
                if (r1 == 0) goto L110
                com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController$c r0 = (com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.c) r0
                goto L111
            L110:
                r0 = r12
            L111:
                if (r0 == 0) goto L115
                java.util.List<java.lang.String> r12 = r0.f38460e
            L115:
                boolean r12 = r5.equals(r12)
                if (r12 == 0) goto L125
                n7.a$d r12 = r0.f38461f
                if (r7 != r12) goto L125
                java.lang.String[] r12 = r0.f38462g
                T r1 = r2.f62969a
                if (r12 == r1) goto L138
            L125:
                if (r0 == 0) goto L129
                r0.f38460e = r5
            L129:
                if (r0 == 0) goto L12d
                r0.f38461f = r7
            L12d:
                if (r0 == 0) goto L135
                T r12 = r2.f62969a
                java.lang.String[] r12 = (java.lang.String[]) r12
                r0.f38462g = r12
            L135:
                r11.invoke()
            L138:
                if (r0 == 0) goto L145
                com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r11 = com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.access$getViewModel$p(r14)
                java.util.List r11 = r11.getCoversList()
                r0.x(r11)
            L145:
                java.lang.String r11 = "editplaylistArtworkTablayout"
                com.google.android.material.tabs.TabLayout r12 = r13.f72843Y
                kotlin.jvm.internal.l.f(r12, r11)
                androidx.viewpager2.widget.ViewPager2 r11 = com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.access$getCoverViewPager$p(r14)
                if (r11 == 0) goto L155
                com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.access$createTabLayout(r14, r12)
            L155:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController$buildModelsNewPlaylist$2$1$1$1", f = "NewPlaylistPageController.kt", l = {469}, m = "invokeSuspend")
    public static final class h extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f38475a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController f38476b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.views.CustomEditText f38477c;

        public h(com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController r1, com.apple.android.music.common.views.CustomEditText r2, kotlin.coroutines.Continuation<? super com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.h> r3) {
                r0 = this;
                r0.f38476b = r1
                r0.f38477c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController$h r2 = new com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController$h
                com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController r0 = r1.f38476b
                com.apple.android.music.common.views.CustomEditText r1 = r1.f38477c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController$h r0 = (com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.h) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f38475a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L25
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                r3.f38475a = r2
                com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController r4 = r3.f38476b
                com.apple.android.music.common.views.CustomEditText r1 = r3.f38477c
                java.lang.Object r3 = com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.access$registerTitleChangesListener(r4, r1, r3)
                if (r3 != r0) goto L25
                return r0
            L25:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController$buildModelsNewPlaylist$2$1$1$3", f = "NewPlaylistPageController.kt", l = {488}, m = "invokeSuspend")
    public static final class i extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f38478a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController f38479b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.views.CustomEditText f38480c;

        public i(com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController r1, com.apple.android.music.common.views.CustomEditText r2, kotlin.coroutines.Continuation<? super com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.i> r3) {
                r0 = this;
                r0.f38479b = r1
                r0.f38480c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController$i r2 = new com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController$i
                com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController r0 = r1.f38479b
                com.apple.android.music.common.views.CustomEditText r1 = r1.f38480c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController$i r0 = (com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.i) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f38478a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L25
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                r3.f38478a = r2
                com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController r4 = r3.f38479b
                com.apple.android.music.common.views.CustomEditText r1 = r3.f38480c
                java.lang.Object r3 = com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.access$registerTitleChangesListener(r4, r1, r3)
                if (r3 != r0) goto L25
                return r0
            L25:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController", f = "NewPlaylistPageController.kt", l = {788}, m = "cacheExpressionArtwork")
    public static final class j extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController f38481a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f38482b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController f38483c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f38484d;

        public j(com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController r1, kotlin.coroutines.Continuation<? super com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.j> r2) {
                r0 = this;
                r0.f38483c = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f38482b = r2
                int r2 = r1.f38484d
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f38484d = r2
                com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController r2 = r1.f38483c
                r0 = 0
                java.lang.Object r1 = r2.cacheExpressionArtwork(r0, r0, r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class k implements android.text.TextWatcher {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController f38485a;

        public k(com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController r1) {
                r0 = this;
                r0.<init>()
                r0.f38485a = r1
                return
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(android.text.Editable r3) {
                r2 = this;
                com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController r2 = r2.f38485a
                J9.a r3 = r2.getSession()
                J6.f$a r0 = J6.f.a.PLAYLIST_DESCRIPTION
                com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r1 = com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.access$getViewModel$p(r2)
                java.lang.String r1 = r1.getUserPlaylistDescription()
                r3.setPlaylistProperty(r0, r1)
                com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r2 = com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.access$getViewModel$p(r2)
                r2.getUserPlaylistDescription()
                return
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(java.lang.CharSequence r1, int r2, int r3, int r4) {
                r0 = this;
                return
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(java.lang.CharSequence r1, int r2, int r3, int r4) {
                r0 = this;
                com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController r0 = r0.f38485a
                com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r0 = com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.access$getViewModel$p(r0)
                if (r1 == 0) goto Le
                java.lang.String r1 = r1.toString()
                if (r1 != 0) goto L10
            Le:
                java.lang.String r1 = ""
            L10:
                r0.setUserPlaylistDescription(r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController$getCoverArtworkBitmap$2", f = "NewPlaylistPageController.kt", l = {}, m = "invokeSuspend")
    public static final class l extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super java.lang.String>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController f38486a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f38487b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ android.graphics.Bitmap f38488c;

        public l(com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController r1, java.lang.String r2, android.graphics.Bitmap r3, kotlin.coroutines.Continuation<? super com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.l> r4) {
                r0 = this;
                r0.f38486a = r1
                r0.f38487b = r2
                r0.f38488c = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController$l r3 = new com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController$l
                java.lang.String r0 = r2.f38487b
                android.graphics.Bitmap r1 = r2.f38488c
                com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController r2 = r2.f38486a
                r3.<init>(r2, r0, r1, r4)
                return r3
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super java.lang.String> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController$l r0 = (com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.l) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
                r12 = this;
                r0 = 1
                java.lang.String r1 = "getCoverArtworkBitmap(): unable to save artwork bitmap to file"
                fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r13)
                com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController r13 = r12.f38486a
                androidx.viewpager2.widget.ViewPager2 r2 = com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.access$getCoverViewPager$p(r13)
                r3 = 0
                if (r2 == 0) goto L11a
                int r4 = r2.getCurrentItem()
                if (r4 != 0) goto L19
                goto L11a
            L19:
                androidx.recyclerview.widget.RecyclerView$f r5 = r2.getAdapter()
                boolean r6 = r5 instanceof com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.c
                if (r6 == 0) goto L24
                com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController$c r5 = (com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.c) r5
                goto L25
            L24:
                r5 = r3
            L25:
                if (r5 == 0) goto L11a
                androidx.recyclerview.widget.e<T> r5 = r5.f33600d
                java.util.List<T> r5 = r5.f33401f
                java.lang.Object r5 = r5.get(r4)
                n7.a$a r5 = (p277n7.a.C0776a) r5
                java.io.File r6 = new java.io.File
                android.content.Context r7 = com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.access$getCtx$p(r13)
                java.io.File r7 = r7.getCacheDir()
                java.lang.String r8 = r12.f38487b
                r6.<init>(r7, r8)
                boolean r7 = r6.exists()
                if (r7 == 0) goto L49
                r6.delete()
            L49:
                int r5 = r5.f65765b
                if (r5 > 0) goto L4f
                goto L11a
            L4f:
                android.view.View r2 = p468x2.K.a(r2)
                boolean r5 = r2 instanceof androidx.recyclerview.widget.RecyclerView
                if (r5 == 0) goto L5a
                androidx.recyclerview.widget.RecyclerView r2 = (androidx.recyclerview.widget.RecyclerView) r2
                goto L5b
            L5a:
                r2 = r3
            L5b:
                if (r2 == 0) goto L11a
                androidx.recyclerview.widget.RecyclerView$n r2 = r2.getLayoutManager()
                if (r2 == 0) goto L11a
                android.view.View r2 = r2.E(r4)
                if (r2 != 0) goto L6b
                goto L11a
            L6b:
                r4 = 2131362073(0x7f0a0119, float:1.8343916E38)
                android.view.View r2 = r2.findViewById(r4)
                java.lang.String r4 = "findViewById(...)"
                kotlin.jvm.internal.l.f(r2, r4)
                android.view.ViewGroup r2 = (android.view.ViewGroup) r2
                android.content.Context r4 = com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.access$getCtx$p(r13)
                android.content.res.Resources r4 = r4.getResources()
                r5 = 2131165289(0x7f070069, float:1.794479E38)
                int r4 = r4.getDimensionPixelSize(r5)
                android.content.Context r13 = com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.access$getCtx$p(r13)
                android.content.res.Resources r13 = r13.getResources()
                int r13 = r13.getDimensionPixelSize(r5)
                com.apple.android.music.utils.i1 r5 = com.apple.android.music.utils.i1.f51301b
                android.graphics.Bitmap$Config r5 = android.graphics.Bitmap.Config.ARGB_8888
                android.graphics.Bitmap r5 = android.graphics.Bitmap.createBitmap(r4, r13, r5)
                java.lang.String r7 = "createBitmap(...)"
                kotlin.jvm.internal.l.f(r5, r7)
                android.graphics.Canvas r7 = new android.graphics.Canvas
                r7.<init>(r5)
                r8 = -1
                r7.drawColor(r8)
                int r8 = r2.getChildCount()
                r9 = 0
            Laf:
                if (r9 >= r8) goto Lda
                android.view.View r10 = r2.getChildAt(r9)
                boolean r11 = r10 instanceof androidx.compose.ui.platform.ComposeView
                if (r11 == 0) goto Lc6
                android.graphics.Bitmap r10 = r12.f38488c
                if (r10 == 0) goto Lc4
                android.graphics.Bitmap$Config r11 = android.graphics.Bitmap.Config.ARGB_8888
                android.graphics.Bitmap r10 = r10.copy(r11, r0)
                goto Ld2
            Lc4:
                r10 = r3
                goto Ld2
            Lc6:
                kotlin.jvm.internal.l.d(r10)
                com.apple.android.music.utils.i1 r11 = com.apple.android.music.utils.i1.f51301b
                r11.getClass()
                android.graphics.Bitmap r10 = com.apple.android.music.utils.i1.v(r10, r4, r13)
            Ld2:
                if (r10 == 0) goto Ld8
                r11 = 0
                r7.drawBitmap(r10, r11, r11, r3)
            Ld8:
                int r9 = r9 + r0
                goto Laf
            Lda:
                java.io.FileOutputStream r12 = new java.io.FileOutputStream     // Catch: java.lang.Exception -> Lf5 java.io.IOException -> Lf7 java.io.FileNotFoundException -> Lf9
                r12.<init>(r6)     // Catch: java.lang.Exception -> Lf5 java.io.IOException -> Lf7 java.io.FileNotFoundException -> Lf9
                android.graphics.Bitmap$CompressFormat r13 = android.graphics.Bitmap.CompressFormat.PNG     // Catch: java.lang.Exception -> Lf5 java.io.IOException -> Lf7 java.io.FileNotFoundException -> Lf9
                r0 = 90
                r5.compress(r13, r0, r12)     // Catch: java.lang.Exception -> Lf5 java.io.IOException -> Lf7 java.io.FileNotFoundException -> Lf9
                r12.flush()     // Catch: java.lang.Exception -> Lf5 java.io.IOException -> Lf7 java.io.FileNotFoundException -> Lf9
                r12.close()     // Catch: java.lang.Exception -> Lf5 java.io.IOException -> Lf7 java.io.FileNotFoundException -> Lf9
                android.net.Uri r12 = android.net.Uri.fromFile(r6)     // Catch: java.lang.Exception -> Lf5 java.io.IOException -> Lf7 java.io.FileNotFoundException -> Lf9
                java.lang.String r12 = r12.toString()     // Catch: java.lang.Exception -> Lf5 java.io.IOException -> Lf7 java.io.FileNotFoundException -> Lf9
                return r12
            Lf5:
                r12 = move-exception
                goto Lfb
            Lf7:
                r12 = move-exception
                goto L106
            Lf9:
                r12 = move-exception
                goto L10f
            Lfb:
                java.lang.String r13 = com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.access$getTAG$cp()
                java.lang.String r0 = "getCoverArtworkBitmap: exception - unable to save artwork bitmap to file "
                int r12 = android.util.Log.e(r13, r0, r12)
                goto L117
            L106:
                java.lang.String r13 = com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.access$getTAG$cp()
                int r12 = android.util.Log.e(r13, r1, r12)
                goto L117
            L10f:
                java.lang.String r13 = com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.access$getTAG$cp()
                int r12 = android.util.Log.e(r13, r1, r12)
            L117:
                Nj.K.c(r12)
            L11a:
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class m implements com.airbnb.epoxy.c0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController f38489a;

        public m(com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController r1) {
                r0 = this;
                r0.<init>()
                r0.f38489a = r1
                return
        }

        @Override // com.airbnb.epoxy.c0
        public final void a(com.airbnb.epoxy.C3238o r2) {
                r1 = this;
                java.lang.String r0 = "result"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.access$getTAG$cp()
                com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController r1 = r1.f38489a
                java.util.Map r1 = com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.access$getMDuplicateIds$p(r1)
                r1.clear()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController$registerTitleChangesListener$2", f = "NewPlaylistPageController.kt", l = {}, m = "invokeSuspend")
    public static final class n extends p150gi.i implements p308oi.p<java.lang.String, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f38490a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController f38491b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.views.CustomEditText f38492c;

        public n(com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController r1, com.apple.android.music.common.views.CustomEditText r2, kotlin.coroutines.Continuation<? super com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.n> r3) {
                r0 = this;
                r0.f38491b = r1
                r0.f38492c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController$n r0 = new com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController$n
                com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController r1 = r2.f38491b
                com.apple.android.music.common.views.CustomEditText r2 = r2.f38492c
                r0.<init>(r1, r2, r4)
                r0.f38490a = r3
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(java.lang.String r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                java.lang.String r1 = (java.lang.String) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController$n r0 = (com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.n) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r3) {
                r2 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r3)
                java.lang.Object r3 = r2.f38490a
                java.lang.String r3 = (java.lang.String) r3
                com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.access$getTAG$cp()
                com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController r0 = r2.f38491b
                com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r1 = com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.access$getViewModel$p(r0)
                r1.getUserPlaylistTitle()
                com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r1 = com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.access$getViewModel$p(r0)
                java.lang.String r1 = r1.getUserPlaylistTitle()
                boolean r3 = kotlin.jvm.internal.l.c(r3, r1)
                if (r3 != 0) goto L52
                com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r3 = com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.access$getViewModel$p(r0)
                com.apple.android.music.common.views.CustomEditText r2 = r2.f38492c
                android.text.Editable r2 = r2.getText()
                java.lang.String r2 = java.lang.String.valueOf(r2)
                r3.setUserPlaylistTitle(r2)
                o7.J r2 = com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.access$getCallbacks$p(r0)
                com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r3 = com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.access$getViewModel$p(r0)
                java.lang.String r3 = r3.getUserPlaylistTitle()
                r2.titleWasChanged(r3)
                java.util.Set r2 = r0.getSelectedItems()
                com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r3 = com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.access$getViewModel$p(r0)
                java.lang.String r3 = r3.getUserPlaylistTitle()
                r0.setData(r2, r3)
            L52:
                kotlin.Unit r2 = kotlin.Unit.f62964a
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController", f = "NewPlaylistPageController.kt", l = {728, 734}, m = "savePlaylistExpression")
    public static final class o extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController f38493a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public java.lang.String f38494b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public p123fc.d f38495c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f38496d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController f38497e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f38498f;

        public o(com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController r1, kotlin.coroutines.Continuation<? super com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.o> r2) {
                r0 = this;
                r0.f38497e = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f38496d = r2
                int r2 = r1.f38498f
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f38498f = r2
                com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController r2 = r1.f38497e
                java.lang.Object r1 = r2.savePlaylistExpression(r1)
                return r1
        }
    }

    static {
            com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController$d r0 = new com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController$d
            r0.<init>()
            com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.Companion = r0
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController> r1 = com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.class
            vi.d r0 = r0.b(r1)
            java.lang.String r0 = r0.i()
            com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.TAG = r0
            return
    }

    public NewPlaylistPageController(android.content.Context r3, p297o7.J r4, com.apple.android.music.collection.mediaapi.controller.b r5, com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r6) {
            r2 = this;
            java.lang.String r0 = "ctx"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "callbacks"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "playlistPresenter"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "viewModel"
            kotlin.jvm.internal.l.g(r6, r0)
            android.os.Handler r0 = com.airbnb.epoxy.C3240q.a()
            android.os.Handler r1 = com.airbnb.epoxy.C3240q.a()
            r2.<init>(r0, r1)
            r2.ctx = r3
            r2.callbacks = r4
            r2.playlistPresenter = r5
            r2.viewModel = r6
            bi.x r3 = p042bi.x.f36258a
            r2.colors = r3
            r3 = -1
            r2.currentGeneratedArt = r3
            r3 = 3
            r2.RV_POSITION_ADJUSTMENT = r3
            com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController$k r3 = new com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController$k
            r3.<init>(r2)
            r2.descTextWatcher = r3
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
            r3.<init>()
            r2.mDuplicateIds = r3
            com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController$m r3 = new com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController$m
            r3.<init>(r2)
            r2.mModelBuildLstnr = r3
            return
    }

    public static /* synthetic */ void a(com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController r0, int r1, p337q7.g r2, q7.f.a r3, int r4) {
            buildModelsNewPlaylist$lambda$22$lambda$21(r0, r1, r2, r3, r4)
            return
    }

    public static final /* synthetic */ java.lang.Object access$awaitExpression9Bitmap(com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController r0, androidx.viewpager2.widget.ViewPager2 r1, p123fc.d r2, kotlin.coroutines.Continuation r3) {
            java.lang.Object r0 = r0.awaitExpression9Bitmap(r1, r2, r3)
            return r0
    }

    public static final /* synthetic */ void access$createTabLayout(com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController r0, com.google.android.material.tabs.TabLayout r1) {
            r0.createTabLayout(r1)
            return
    }

    public static final /* synthetic */ p297o7.J access$getCallbacks$p(com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController r0) {
            o7.J r0 = r0.callbacks
            return r0
    }

    public static final /* synthetic */ androidx.viewpager2.widget.ViewPager2 access$getCoverViewPager$p(com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController r0) {
            androidx.viewpager2.widget.ViewPager2 r0 = r0.coverViewPager
            return r0
    }

    public static final /* synthetic */ android.content.Context access$getCtx$p(com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController r0) {
            android.content.Context r0 = r0.ctx
            return r0
    }

    public static final /* synthetic */ int access$getCurrentGeneratedArt$p(com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController r0) {
            int r0 = r0.currentGeneratedArt
            return r0
    }

    public static final /* synthetic */ java.util.Map access$getMDuplicateIds$p(com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController r0) {
            java.util.Map<java.lang.String, java.lang.Integer> r0 = r0.mDuplicateIds
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getTAG$cp() {
            java.lang.String r0 = com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.TAG
            return r0
    }

    public static final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel access$getViewModel$p(com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController r0) {
            com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r0 = r0.viewModel
            return r0
    }

    public static final /* synthetic */ boolean access$isEditTextFocused$p(com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController r0) {
            boolean r0 = r0.isEditTextFocused
            return r0
    }

    public static final /* synthetic */ boolean access$isPlaylistCollaborator$p(com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController r0) {
            boolean r0 = r0.isPlaylistCollaborator
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$registerTitleChangesListener(com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController r0, com.apple.android.music.common.views.CustomEditText r1, kotlin.coroutines.Continuation r2) {
            java.lang.Object r0 = r0.registerTitleChangesListener(r1, r2)
            return r0
    }

    public static final /* synthetic */ void access$setCoverViewPager$p(com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController r0, androidx.viewpager2.widget.ViewPager2 r1) {
            r0.coverViewPager = r1
            return
    }

    public static final /* synthetic */ void access$setCurrentGeneratedArt$p(com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController r0, int r1) {
            r0.currentGeneratedArt = r1
            return
    }

    private final java.lang.Object awaitExpression9Bitmap(androidx.viewpager2.widget.ViewPager2 r7, p123fc.d r8, kotlin.coroutines.Continuation<? super android.graphics.Bitmap> r9) {
            r6 = this;
            boolean r0 = r9 instanceof com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.e
            if (r0 == 0) goto L13
            r0 = r9
            com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController$e r0 = (com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.e) r0
            int r1 = r0.f38467d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f38467d = r1
            goto L18
        L13:
            com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController$e r0 = new com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController$e
            r0.<init>(r6, r9)
        L18:
            java.lang.Object r6 = r0.f38465b
            fi.a r9 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.f38467d
            r2 = 0
            r3 = 0
            r4 = 1
            if (r1 == 0) goto L35
            if (r1 != r4) goto L2d
            fc.d r8 = r0.f38464a
            p020ai.r.b(r6)     // Catch: java.lang.Throwable -> L2b
            goto L59
        L2b:
            r6 = move-exception
            goto L64
        L2d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L35:
            p020ai.r.b(r6)
            boolean r6 = r7.isAttachedToWindow()
            if (r6 != 0) goto L3f
            return r2
        L3f:
            Qj.y0 r6 = r8.f58088k
            r6.setValue(r2)
            r8.j(r4)
            com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController$f r6 = new com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController$f     // Catch: java.lang.Throwable -> L2b
            r6.<init>(r8, r2)     // Catch: java.lang.Throwable -> L2b
            r0.f38464a = r8     // Catch: java.lang.Throwable -> L2b
            r0.f38467d = r4     // Catch: java.lang.Throwable -> L2b
            r4 = 3000(0xbb8, double:1.482E-320)
            java.lang.Object r6 = Nj.S0.d(r4, r6, r0)     // Catch: java.lang.Throwable -> L2b
            if (r6 != r9) goto L59
            return r9
        L59:
            android.graphics.Bitmap r6 = (android.graphics.Bitmap) r6     // Catch: java.lang.Throwable -> L2b
            r8.j(r3)
            Qj.y0 r7 = r8.f58088k
            r7.setValue(r2)
            return r6
        L64:
            r8.j(r3)
            Qj.y0 r7 = r8.f58088k
            r7.setValue(r2)
            throw r6
    }

    public static /* synthetic */ void b(com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController r0, com.apple.android.music.D0 r1, com.airbnb.epoxy.AbstractC3235l.a r2, android.view.View r3, int r4) {
            buildModelsNewPlaylist$lambda$24$lambda$23(r0, r1, r2, r3, r4)
            return
    }

    private final void buildModelsNewPlaylist(J9.a r10, java.lang.String r11, java.util.List<java.lang.String> r12, n7.a.d r13) {
            r9 = this;
            r0 = 1
            if (r11 == 0) goto Lc
            int r1 = r11.length()
            if (r1 != 0) goto La
            goto Lc
        La:
            r4 = r11
            goto L19
        Lc:
            android.content.Context r1 = r9.ctx
            r2 = 2132019186(0x7f1407f2, float:1.96767E38)
            java.lang.String r1 = r1.getString(r2)
            kotlin.jvm.internal.l.d(r1)
            r4 = r1
        L19:
            com.apple.android.music.W r1 = new com.apple.android.music.W
            r1.<init>()
            java.lang.String r2 = "artwork_viewpager"
            r1.p(r2)
            r1.t()
            r1.l = r4
            boolean r2 = r9.isPlaylistCollaborator
            r1.t()
            r1.f38232H = r2
            r1.t()
            r1.f38235y = r12
            kotlin.jvm.internal.F r7 = new kotlin.jvm.internal.F
            r7.<init>()
            n7.a$d r2 = n7.a.d.CUSTOM_ARTWORK
            if (r13 != r2) goto L5e
            J9.a r2 = r9.getSession()
            J6.f$a r3 = J6.f.a.PLAYLIST_ARTWORK_URL
            java.lang.String r2 = r2.getPlaylistProperty(r3)
            if (r2 == 0) goto L4f
            int r3 = r2.length()
            if (r3 != 0) goto L55
        L4f:
            com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r2 = r9.viewModel
            java.lang.String r2 = r2.getPlaylistImageUrl()
        L55:
            if (r2 == 0) goto L81
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r7.f62969a = r2
            goto L81
        L5e:
            n7.a$d r2 = n7.a.d.FOUR_UP
            if (r13 != r2) goto L81
            com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r2 = r9.viewModel
            java.lang.String[] r2 = r2.getPlaylistImageUrls()
            if (r2 != 0) goto L79
            com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r2 = r9.viewModel
            java.lang.String r2 = r2.getPlaylistImageUrl()
            if (r2 == 0) goto L81
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r7.f62969a = r2
            goto L81
        L79:
            com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r2 = r9.viewModel
            java.lang.String[] r2 = r2.getPlaylistImageUrls()
            r7.f62969a = r2
        L81:
            T r2 = r7.f62969a
            if (r2 == 0) goto L8c
            java.lang.String[] r2 = (java.lang.String[]) r2
            r1.t()
            r1.f38234x = r2
        L8c:
            com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController$g r2 = new com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController$g
            r3 = r9
            r5 = r12
            r6 = r13
            r2.<init>(r3, r4, r5, r6, r7)
            r1.t()
            r1.f38233k = r2
            r3.add(r1)
            com.apple.android.music.E0 r9 = new com.apple.android.music.E0
            r9.<init>()
            java.lang.String r12 = "Header"
            r9.p(r12)
            r12 = 0
            r13 = 0
            if (r10 == 0) goto L1a7
            r9.t()
            r9.f37962x = r11
            boolean r11 = r3.newPlaylistLook
            if (r11 != 0) goto Lba
            boolean r11 = r3.isPlaylistCollaborator
            if (r11 != 0) goto Lb8
            goto Lba
        Lb8:
            r11 = r12
            goto Lbb
        Lba:
            r11 = r0
        Lbb:
            r9.t()
            r9.f37963y = r11
            boolean r11 = r3.newPlaylistLook
            if (r11 != 0) goto L12c
            boolean r11 = r3.isPlaylistCollaborator
            if (r11 == 0) goto L121
            com.apple.android.music.mediaapi.models.Playlist r11 = r3.playlist
            if (r11 == 0) goto Ld1
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r11 = r11.getLibraryAttributes()
            goto Ld2
        Ld1:
            r11 = r13
        Ld2:
            boolean r1 = r11 instanceof com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes
            if (r1 == 0) goto Ld9
            com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes r11 = (com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes) r11
            goto Lda
        Ld9:
            r11 = r13
        Lda:
            if (r11 == 0) goto Le5
            boolean r11 = r11.isPublic()
            java.lang.Boolean r11 = java.lang.Boolean.valueOf(r11)
            goto Le6
        Le5:
            r11 = r13
        Le6:
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            boolean r11 = kotlin.jvm.internal.l.c(r11, r1)
            if (r11 == 0) goto L12c
            com.apple.android.music.mediaapi.models.Playlist r11 = r3.playlist
            if (r11 == 0) goto Lfd
            com.apple.android.music.mediaapi.models.internals.Attributes r11 = r11.getAttributes()
            if (r11 == 0) goto Lfd
            java.lang.String r11 = r11.getCuratorName()
            goto Lfe
        Lfd:
            r11 = r13
        Lfe:
            if (r11 == 0) goto L112
            android.content.Context r1 = r3.ctx
            android.content.res.Resources r1 = r1.getResources()
            r2 = 2132017996(0x7f14034c, float:1.9674286E38)
            java.lang.Object[] r11 = new java.lang.Object[]{r11}
            java.lang.String r11 = r1.getString(r2, r11)
            goto L118
        L112:
            com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r11 = r3.viewModel
            java.lang.String r11 = r11.getUserPlaylistDescription()
        L118:
            kotlin.jvm.internal.l.d(r11)
            r9.t()
            r9.f37958H = r11
            goto L12c
        L121:
            com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r11 = r3.viewModel
            java.lang.String r11 = r11.getUserPlaylistDescription()
            r9.t()
            r9.f37958H = r11
        L12c:
            boolean r11 = r3.newPlaylistLook
            if (r11 == 0) goto L138
            kotlin.Pair r11 = new kotlin.Pair
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r11.<init>(r1, r1)
            goto L174
        L138:
            boolean r11 = r3.isPlaylistCollaborator
            if (r11 == 0) goto L16d
            com.apple.android.music.mediaapi.models.Playlist r11 = r3.playlist
            if (r11 == 0) goto L145
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r11 = r11.getLibraryAttributes()
            goto L146
        L145:
            r11 = r13
        L146:
            boolean r1 = r11 instanceof com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes
            if (r1 == 0) goto L14d
            com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes r11 = (com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes) r11
            goto L14e
        L14d:
            r11 = r13
        L14e:
            if (r11 == 0) goto L159
            boolean r11 = r11.isPublic()
            java.lang.Boolean r11 = java.lang.Boolean.valueOf(r11)
            goto L15a
        L159:
            r11 = r13
        L15a:
            kotlin.Pair r1 = new kotlin.Pair
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            boolean r11 = kotlin.jvm.internal.l.c(r11, r2)
            java.lang.Boolean r11 = java.lang.Boolean.valueOf(r11)
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            r1.<init>(r11, r2)
            r11 = r1
            goto L174
        L16d:
            kotlin.Pair r11 = new kotlin.Pair
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            r11.<init>(r1, r1)
        L174:
            java.lang.Object r1 = r11.component1()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            java.lang.Object r11 = r11.component2()
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r11 = r11.booleanValue()
            r9.t()
            r9.f37959L = r1
            r9.t()
            r9.f37960M = r11
            J4.o3 r11 = new J4.o3
            r1 = 5
            r11.<init>(r3, r1)
            r9.t()
            r9.f37961k = r11
            J4.F0 r11 = new J4.F0
            r11.<init>(r3)
            r9.t()
            r9.l = r11
        L1a7:
            r3.add(r9)
            boolean r9 = r3.hidePublicSwitch
            if (r9 != 0) goto L249
            com.apple.android.music.k1 r9 = new com.apple.android.music.k1
            r9.<init>()
            java.lang.String r11 = "social_switch"
            r9.p(r11)
            android.content.Context r11 = r3.ctx
            android.content.res.Resources r11 = r11.getResources()
            r1 = 2131166503(0x7f070527, float:1.7947253E38)
            float r11 = r11.getDimension(r1)
            java.lang.Float r11 = java.lang.Float.valueOf(r11)
            r9.t()
            r9.f43604M = r11
            android.content.Context r11 = r3.ctx
            android.content.res.Resources r11 = r11.getResources()
            r1 = 2132019200(0x7f140800, float:1.9676728E38)
            java.lang.String r11 = r11.getString(r1)
            r9.t()
            r9.f43606x = r11
            com.apple.android.music.mediaapi.models.Playlist r11 = r3.playlist
            if (r11 == 0) goto L1e9
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r11 = r11.getLibraryAttributes()
            goto L1ea
        L1e9:
            r11 = r13
        L1ea:
            boolean r1 = r11 instanceof com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes
            if (r1 == 0) goto L1f1
            com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes r11 = (com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes) r11
            goto L1f2
        L1f1:
            r11 = r13
        L1f2:
            if (r11 == 0) goto L1f7
            r11.isShareable()
        L1f7:
            if (r11 == 0) goto L1fc
            r11.isSharedPlaylist()
        L1fc:
            o7.J r1 = r3.callbacks
            boolean r1 = r1.didUserChangePlaylistVisibility()
            if (r1 == 0) goto L211
            if (r10 == 0) goto L20f
            boolean r11 = r10.isPlaylistVisible()
            java.lang.Boolean r11 = java.lang.Boolean.valueOf(r11)
            goto L236
        L20f:
            r11 = r13
            goto L236
        L211:
            if (r11 != 0) goto L225
            com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r11 = r3.viewModel
            boolean r11 = r11.getInitialPlaylistVisibility()
            J9.a r1 = r3.getSession()
            r1.makePlaylistVisible(r11)
            java.lang.Boolean r11 = java.lang.Boolean.valueOf(r11)
            goto L236
        L225:
            com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r1 = r3.viewModel
            boolean r2 = r11.isSharedPlaylist()
            r1.storeInitialPlaylistVisibility(r2)
            boolean r11 = r11.isSharedPlaylist()
            java.lang.Boolean r11 = java.lang.Boolean.valueOf(r11)
        L236:
            r9.t()
            r9.f43602H = r11
            J4.G0 r11 = new J4.G0
            r1 = 7
            r11.<init>(r3, r1)
            r9.t()
            r9.f43605k = r11
            r3.add(r9)
        L249:
            if (r10 == 0) goto L24e
            r10.numOfItems()
        L24e:
            if (r10 == 0) goto L3ff
            int r9 = r10.numOfItems()
            if (r9 <= 0) goto L3ff
            int r9 = r10.numOfItems()
            r11 = r12
        L25b:
            if (r11 >= r9) goto L3ff
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r10.k(r11)
            if (r1 == 0) goto L3fc
            boolean r2 = r3.shouldUpdateHeaderOnly
            java.lang.String r4 = "-"
            java.lang.String r5 = "entity: "
            if (r2 == 0) goto L366
            o7.J r2 = r3.callbacks
            androidx.lifecycle.C r2 = r2.lifecycleOwner()
            q7.e r6 = new q7.e
            r6.<init>(r1)
            r6.l = r2
            int r2 = r3.getInstanceCount(r1)
            java.lang.String r7 = r1.getId()
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>(r5)
            r8.append(r7)
            r8.append(r4)
            r8.append(r2)
            java.lang.String r2 = r8.toString()
            r6.p(r2)
            com.apple.android.music.mediaapi.models.internals.Attributes r2 = r1.getAttributes()
            if (r2 == 0) goto L2a6
            java.lang.String r2 = r2.getName()
            if (r2 == 0) goto L2a6
            r6.t()
            r6.f69443M = r2
        L2a6:
            com.apple.android.music.mediaapi.models.internals.Attributes r2 = r1.getAttributes()
            if (r2 == 0) goto L2b7
            java.lang.String r2 = r2.getArtistName()
            if (r2 == 0) goto L2b7
            r6.t()
            r6.f69444Q = r2
        L2b7:
            com.apple.android.music.mediaapi.models.internals.Attributes r2 = r1.getAttributes()
            if (r2 == 0) goto L2c2
            java.lang.String r2 = r2.getContentRating()
            goto L2c3
        L2c2:
            r2 = r13
        L2c3:
            if (r2 == 0) goto L2ce
            int r2 = r2.length()
            if (r2 != 0) goto L2cc
            goto L2ce
        L2cc:
            r2 = r12
            goto L2cf
        L2ce:
            r2 = r0
        L2cf:
            r2 = r2 ^ r0
            r6.t()
            r6.f69447V = r2
            com.apple.android.music.mediaapi.models.internals.Attributes r2 = r1.getAttributes()
            if (r2 == 0) goto L2ea
            java.lang.Boolean r2 = r2.isPlaying()
            if (r2 == 0) goto L2ea
            boolean r2 = r2.booleanValue()
            r6.t()
            r6.f69446U = r2
        L2ea:
            r6.t()
            r6.f69448W = r12
            boolean r2 = r1.isAvailable()
            r6.t()
            r6.f69450Y = r2
            com.apple.android.music.mediaapi.models.internals.Attributes r2 = r1.getAttributes()
            if (r2 == 0) goto L311
            java.lang.Long r2 = r2.getDurationInMillis()
            if (r2 == 0) goto L311
            long r4 = r2.longValue()
            java.lang.String r2 = com.apple.android.music.collection.mediaapi.controller.b.c.d(r4)
            r6.t()
            r6.f69445T = r2
        L311:
            boolean r2 = r1.isAvailable()
            r4 = 100
            if (r2 == 0) goto L35e
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r2 = r1.getLibraryAttributes()
            if (r2 == 0) goto L361
            com.apple.android.music.collection.mediaapi.controller.b r2 = r3.playlistPresenter
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r5 = r1.getLibraryAttributes()
            if (r5 == 0) goto L330
            boolean r5 = r5.getInMyLibrary()
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            goto L331
        L330:
            r5 = r13
        L331:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r1.getLibraryAttributes()
            if (r1 == 0) goto L340
            boolean r1 = r1.isDownloaded()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            goto L341
        L340:
            r1 = r13
        L341:
            r2.getClass()
            kotlin.jvm.internal.l.d(r5)
            boolean r2 = r5.booleanValue()
            if (r2 == 0) goto L359
            kotlin.jvm.internal.l.d(r1)
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L357
            goto L35a
        L357:
            r4 = r0
            goto L35a
        L359:
            r4 = r12
        L35a:
            r6.R(r4)
            goto L361
        L35e:
            r6.R(r4)
        L361:
            r3.add(r6)
            goto L3fc
        L366:
            boolean r2 = r3.newPlaylistLook
            if (r2 != 0) goto L3fc
            o7.J r2 = r3.callbacks
            androidx.lifecycle.C r2 = r2.lifecycleOwner()
            q7.g r6 = new q7.g
            r6.<init>(r1)
            r6.l = r2
            int r2 = r3.getInstanceCount(r1)
            java.lang.String r7 = r1.getId()
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>(r5)
            r8.append(r7)
            r8.append(r4)
            r8.append(r2)
            java.lang.String r2 = r8.toString()
            r6.p(r2)
            com.apple.android.music.mediaapi.models.internals.Attributes r2 = r1.getAttributes()
            java.lang.String r4 = ""
            if (r2 == 0) goto L3a2
            java.lang.String r2 = r2.getName()
            if (r2 != 0) goto L3a3
        L3a2:
            r2 = r4
        L3a3:
            r6.t()
            r6.f69495y = r2
            com.apple.android.music.mediaapi.models.internals.Attributes r2 = r1.getAttributes()
            if (r2 == 0) goto L3b6
            java.lang.String r2 = r2.getArtistName()
            if (r2 != 0) goto L3b5
            goto L3b6
        L3b5:
            r4 = r2
        L3b6:
            r6.t()
            r6.f69489H = r4
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r1.getAttributes()
            if (r1 == 0) goto L3c6
            java.lang.String r1 = r1.getContentRating()
            goto L3c7
        L3c6:
            r1 = r13
        L3c7:
            if (r1 == 0) goto L3d2
            int r1 = r1.length()
            if (r1 != 0) goto L3d0
            goto L3d2
        L3d0:
            r1 = r12
            goto L3d3
        L3d2:
            r1 = r0
        L3d3:
            r1 = r1 ^ r0
            r6.t()
            r6.f69490L = r1
            r6.t()
            r6.f69491M = r11
            java.util.Set r1 = r3.getSelectedItems()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r11)
            boolean r1 = r1.contains(r2)
            r6.t()
            r6.f69492Q = r1
            o7.I r1 = new o7.I
            r1.<init>(r3, r11)
            r6.t()
            r6.f69504U = r1
            r3.add(r6)
        L3fc:
            int r11 = r11 + r0
            goto L25b
        L3ff:
            boolean r9 = r3.shouldUpdateHeaderOnly
            if (r9 != 0) goto L437
            boolean r9 = r3.newPlaylistLook
            if (r9 != 0) goto L437
            com.apple.android.music.D0 r9 = new com.apple.android.music.D0
            r9.<init>()
            java.lang.String r10 = "add_music"
            r9.p(r10)
            android.content.Context r10 = r3.ctx
            android.content.res.Resources r10 = r10.getResources()
            r11 = 2132019188(0x7f1407f4, float:1.9676704E38)
            java.lang.String r10 = r10.getString(r11)
            r9.t()
            r9.f37943k = r10
            Fd.b r10 = new Fd.b
            r11 = 9
            r10.<init>(r3, r11)
            r9.t()
            com.airbnb.epoxy.q0 r11 = new com.airbnb.epoxy.q0
            r11.<init>(r10)
            r9.l = r11
            r3.add(r9)
        L437:
            java.util.Map<java.lang.String, java.lang.Integer> r9 = r3.mDuplicateIds
            r9.clear()
            return
    }

    private static final void buildModelsNewPlaylist$lambda$10$lambda$7(com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController r3, com.apple.android.music.E0 r4, com.airbnb.epoxy.AbstractC3235l.a r5, int r6) {
            androidx.databinding.ViewDataBinding r4 = r5.f37500a
            boolean r5 = r4 instanceof p338q8.AbstractC6113sa
            r6 = 0
            if (r5 == 0) goto La
            q8.sa r4 = (p338q8.AbstractC6113sa) r4
            goto Lb
        La:
            r4 = r6
        Lb:
            if (r4 == 0) goto L9e
            com.apple.android.music.common.views.CustomEditText r5 = r4.f73458Y
            java.lang.String r0 = "collectionHeaderTitle"
            kotlin.jvm.internal.l.f(r5, r0)
            android.text.Editable r0 = r5.getText()
            r1 = 3
            r2 = 1
            com.apple.android.music.common.views.CustomEditText r4 = r4.f73457X
            if (r0 == 0) goto L62
            int r0 = r0.length()
            if (r0 != 0) goto L25
            goto L62
        L25:
            boolean r0 = r3.isPlaylistCollaborator
            if (r0 != 0) goto L9e
            Nj.r0 r0 = r3.titleEditListenerJob
            if (r0 == 0) goto L3a
            boolean r0 = r0.isActive()
            if (r0 != r2) goto L3a
            Nj.r0 r0 = r3.titleEditListenerJob
            if (r0 == 0) goto L3a
            r0.a(r6)
        L3a:
            com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r0 = r3.viewModel
            u3.a r0 = androidx.lifecycle.c0.a(r0)
            com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController$i r2 = new com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController$i
            r2.<init>(r3, r5, r6)
            Nj.J0 r0 = Nj.C1699g.c(r0, r6, r6, r2, r1)
            r3.titleEditListenerJob = r0
            r5.setOnFocusChangeListener(r6)
            com.apple.android.music.search.fragments.viewpager.m r6 = new com.apple.android.music.search.fragments.viewpager.m
            r0 = 1
            r6.<init>(r3, r0)
            r5.setOnFocusChangeListener(r6)
            com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController$k r5 = r3.descTextWatcher
            r4.removeTextChangedListener(r5)
            com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController$k r3 = r3.descTextWatcher
            r4.addTextChangedListener(r3)
            return
        L62:
            Nj.r0 r0 = r3.titleEditListenerJob
            if (r0 == 0) goto L73
            boolean r0 = r0.isActive()
            if (r0 != r2) goto L73
            Nj.r0 r0 = r3.titleEditListenerJob
            if (r0 == 0) goto L73
            r0.a(r6)
        L73:
            com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r0 = r3.viewModel
            u3.a r0 = androidx.lifecycle.c0.a(r0)
            com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController$h r2 = new com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController$h
            r2.<init>(r3, r5, r6)
            Nj.J0 r0 = Nj.C1699g.c(r0, r6, r6, r2, r1)
            r3.titleEditListenerJob = r0
            r5.setOnFocusChangeListener(r6)
            o7.H r6 = new o7.H
            r6.<init>(r3)
            r5.setOnFocusChangeListener(r6)
            o7.J r6 = r3.callbacks
            r6.openKeyboardForTitle(r5)
            com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController$k r5 = r3.descTextWatcher
            r4.removeTextChangedListener(r5)
            com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController$k r3 = r3.descTextWatcher
            r4.addTextChangedListener(r3)
        L9e:
            return
    }

    private static final void buildModelsNewPlaylist$lambda$10$lambda$7$lambda$6$lambda$4(com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController r0, android.view.View r1, boolean r2) {
            r0.isEditTextFocused = r2
            return
    }

    private static final void buildModelsNewPlaylist$lambda$10$lambda$7$lambda$6$lambda$5(com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController r0, android.view.View r1, boolean r2) {
            r0.isEditTextFocused = r2
            return
    }

    private static final void buildModelsNewPlaylist$lambda$10$lambda$9(com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController r1, com.apple.android.music.E0 r2, com.airbnb.epoxy.AbstractC3235l.a r3) {
            androidx.databinding.ViewDataBinding r2 = r3.f37500a
            boolean r3 = r2 instanceof p338q8.AbstractC6113sa
            r0 = 0
            if (r3 == 0) goto La
            q8.sa r2 = (p338q8.AbstractC6113sa) r2
            goto Lb
        La:
            r2 = r0
        Lb:
            if (r2 == 0) goto L2b
            com.apple.android.music.common.views.CustomEditText r3 = r2.f73458Y
            r3.setOnFocusChangeListener(r0)
            com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController$k r3 = r1.descTextWatcher
            com.apple.android.music.common.views.CustomEditText r2 = r2.f73457X
            r2.removeTextChangedListener(r3)
            Nj.r0 r2 = r1.titleEditListenerJob
            if (r2 == 0) goto L2b
            boolean r2 = r2.isActive()
            r3 = 1
            if (r2 != r3) goto L2b
            Nj.r0 r1 = r1.titleEditListenerJob
            if (r1 == 0) goto L2b
            r1.a(r0)
        L2b:
            return
    }

    private static final void buildModelsNewPlaylist$lambda$14$lambda$13(com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController r1, com.apple.android.music.C3614k1 r2, com.airbnb.epoxy.AbstractC3235l.a r3, int r4) {
            r2 = 0
            if (r3 == 0) goto L6
            androidx.databinding.ViewDataBinding r3 = r3.f37500a
            goto L7
        L6:
            r3 = r2
        L7:
            boolean r4 = r3 instanceof p338q8.Pd
            if (r4 == 0) goto Le
            r2 = r3
            q8.Pd r2 = (p338q8.Pd) r2
        Le:
            if (r2 == 0) goto L3e
            android.content.Context r3 = r1.ctx
            r4 = 2131100658(0x7f0603f2, float:1.7813704E38)
            int r3 = r3.getColor(r4)
            com.apple.android.music.common.views.CustomTextView r4 = r2.f70845Y
            r4.setTextColor(r3)
            android.content.Context r3 = r1.ctx
            android.content.res.Resources r3 = r3.getResources()
            r0 = 2131165375(0x7f0700bf, float:1.7944965E38)
            float r3 = r3.getDimension(r0)
            android.content.Context r0 = r1.ctx
            float r3 = com.apple.android.music.utils.f1.c(r3, r0)
            r4.setTextSize(r3)
            o7.F r3 = new o7.F
            r3.<init>(r2, r1)
            androidx.appcompat.widget.SwitchCompat r1 = r2.f70846Z
            r1.setOnClickListener(r3)
        L3e:
            return
    }

    private static final void buildModelsNewPlaylist$lambda$14$lambda$13$lambda$12$lambda$11(p338q8.Pd r7, com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController r8, android.view.View r9) {
            androidx.appcompat.widget.SwitchCompat r7 = r7.f70846Z
            boolean r7 = r7.isChecked()
            o7.J r9 = r8.callbacks
            r0 = 1
            r9.setUserChangedPlaylistVisibility(r0)
            J9.a r9 = r8.getSession()
            r9.makePlaylistVisible(r7)
            android.content.Context r0 = r8.ctx
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r2 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.TOGGLE
            if (r7 == 0) goto L1d
            java.lang.String r7 = "discoveryOn"
        L1b:
            r3 = r7
            goto L20
        L1d:
            java.lang.String r7 = "discoveryOff"
            goto L1b
        L20:
            com.apple.android.music.metrics.b r7 = com.apple.android.music.metrics.b.INSTANCE
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r1 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            r6 = 0
            r4 = 0
            r5 = 0
            com.apple.android.music.metrics.b.t(r0, r1, r2, r3, r4, r5, r6)
            return
    }

    private static final void buildModelsNewPlaylist$lambda$22$lambda$21(com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController r0, int r1, p337q7.g r2, q7.f.a r3, int r4) {
            com.apple.android.music.common.views.CustomCheckBox r2 = r3.f69501f
            if (r2 == 0) goto Ld
            o7.G r3 = new o7.G
            r3.<init>(r0, r1)
            r2.setOnCheckedChangeListener(r3)
            return
        Ld:
            java.lang.String r0 = "checkBox"
            kotlin.jvm.internal.l.m(r0)
            r0 = 0
            throw r0
    }

    private static final void buildModelsNewPlaylist$lambda$22$lambda$21$lambda$20(com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController r1, int r2, android.widget.CompoundButton r3, boolean r4) {
            java.lang.String r0 = "<unused var>"
            kotlin.jvm.internal.l.g(r3, r0)
            o7.J r1 = r1.callbacks
            r1.editPlaylistSelectItem(r2, r4)
            return
    }

    private static final void buildModelsNewPlaylist$lambda$24$lambda$23(com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController r0, com.apple.android.music.D0 r1, com.airbnb.epoxy.AbstractC3235l.a r2, android.view.View r3, int r4) {
            o7.J r0 = r0.callbacks
            r0.startAddMusicMode()
            return
    }

    public static /* synthetic */ void c(com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController r0, android.view.View r1, boolean r2) {
            buildModelsNewPlaylist$lambda$10$lambda$7$lambda$6$lambda$4(r0, r1, r2)
            return
    }

    private final void createTabLayout(com.google.android.material.tabs.TabLayout r5) {
            r4 = this;
            boolean r0 = r4.isPlaylistCollaborator
            if (r0 != 0) goto L50
            androidx.viewpager2.widget.b r0 = new androidx.viewpager2.widget.b
            android.content.Context r1 = r4.ctx
            android.content.res.Resources r1 = r1.getResources()
            r2 = 2131165414(0x7f0700e6, float:1.7945044E38)
            int r1 = r1.getDimensionPixelSize(r2)
            r0.<init>(r1)
            androidx.viewpager2.widget.ViewPager2 r1 = r4.coverViewPager
            if (r1 == 0) goto L1d
            r1.setPageTransformer(r0)
        L1d:
            com.google.android.material.tabs.c r0 = r4.artworkTabLayoutMediator
            if (r0 != 0) goto L50
            androidx.viewpager2.widget.ViewPager2 r0 = r4.coverViewPager
            kotlin.jvm.internal.l.d(r0)
            androidx.recyclerview.widget.RecyclerView$f r0 = r0.getAdapter()
            java.lang.String r1 = "null cannot be cast to non-null type com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.ArtworkViewPagerAdapter"
            kotlin.jvm.internal.l.e(r0, r1)
            com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController$c r0 = (com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.c) r0
            androidx.recyclerview.widget.e<T> r0 = r0.f33600d
            java.util.List<T> r0 = r0.f33401f
            int r0 = r0.size()
            r1 = 1
            if (r0 <= r1) goto L50
            com.google.android.material.tabs.c r0 = new com.google.android.material.tabs.c
            androidx.viewpager2.widget.ViewPager2 r2 = r4.coverViewPager
            kotlin.jvm.internal.l.d(r2)
            J4.I0 r3 = new J4.I0
            r3.<init>(r4)
            r0.<init>(r5, r2, r1, r3)
            r4.artworkTabLayoutMediator = r0
            r0.a()
        L50:
            return
    }

    private static final void createTabLayout$lambda$25(com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController r2, com.google.android.material.tabs.TabLayout.g r3, int r4) {
            java.lang.String r0 = "tab"
            kotlin.jvm.internal.l.g(r3, r0)
            if (r4 != 0) goto L16
            com.google.android.material.tabs.TabLayout$i r4 = r3.f55156g
            android.content.Context r0 = r2.ctx
            r1 = 2131231682(0x7f0803c2, float:1.8079452E38)
            android.graphics.drawable.Drawable r0 = r0.getDrawable(r1)
            r4.setBackground(r0)
            goto L24
        L16:
            com.google.android.material.tabs.TabLayout$i r4 = r3.f55156g
            android.content.Context r0 = r2.ctx
            r1 = 2131232848(0x7f080850, float:1.8081817E38)
            android.graphics.drawable.Drawable r0 = r0.getDrawable(r1)
            r4.setBackground(r0)
        L24:
            com.google.android.material.tabs.TabLayout$i r3 = r3.f55156g
            android.content.Context r4 = r2.ctx
            android.content.res.Resources r4 = r4.getResources()
            r0 = 2131166628(0x7f0705a4, float:1.7947507E38)
            int r4 = r4.getDimensionPixelSize(r0)
            android.content.Context r2 = r2.ctx
            android.content.res.Resources r2 = r2.getResources()
            int r2 = r2.getDimensionPixelSize(r0)
            r0 = 0
            r3.setPaddingRelative(r4, r0, r2, r0)
            return
    }

    public static /* synthetic */ void d(p338q8.Pd r0, com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController r1, android.view.View r2) {
            buildModelsNewPlaylist$lambda$14$lambda$13$lambda$12$lambda$11(r0, r1, r2)
            return
    }

    public static /* synthetic */ void e(com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController r0, android.view.View r1, boolean r2) {
            buildModelsNewPlaylist$lambda$10$lambda$7$lambda$6$lambda$5(r0, r1, r2)
            return
    }

    public static /* synthetic */ void f(com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController r0, com.google.android.material.tabs.TabLayout.g r1, int r2) {
            createTabLayout$lambda$25(r0, r1, r2)
            return
    }

    public static /* synthetic */ void g(com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController r0, com.apple.android.music.E0 r1, com.airbnb.epoxy.AbstractC3235l.a r2) {
            buildModelsNewPlaylist$lambda$10$lambda$9(r0, r1, r2)
            return
    }

    public static /* synthetic */ java.lang.Object getCoverArtworkBitmap$default(com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController r0, java.lang.String r1, android.graphics.Bitmap r2, kotlin.coroutines.Continuation r3, int r4, java.lang.Object r5) {
            r4 = r4 & 2
            if (r4 == 0) goto L5
            r2 = 0
        L5:
            java.lang.Object r0 = r0.getCoverArtworkBitmap(r1, r2, r3)
            return r0
    }

    private final int getInstanceCount(com.apple.android.music.mediaapi.models.MediaEntity r3) {
            r2 = this;
            java.util.Map<java.lang.String, java.lang.Integer> r0 = r2.mDuplicateIds
            java.lang.String r1 = r3.getId()
            java.lang.Object r0 = r0.get(r1)
            if (r0 != 0) goto L11
            r0 = 0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L11:
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            int r0 = r0 + 1
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.util.Map<java.lang.String, java.lang.Integer> r2 = r2.mDuplicateIds
            java.lang.String r3 = r3.getId()
            r2.put(r3, r1)
            return r0
    }

    private final com.apple.android.music.model.CoverArtworkRecipe getRecipeForPosition(p277n7.a.C0776a r8, java.util.List<java.lang.String> r9) {
            r7 = this;
            com.apple.android.music.model.CoverArtworkRecipe r0 = new com.apple.android.music.model.CoverArtworkRecipe
            int r7 = r8.f65765b
            java.lang.Integer r2 = java.lang.Integer.valueOf(r7)
            com.apple.android.music.model.ColorInfo r3 = new com.apple.android.music.model.ColorInfo
            r7 = 0
            java.lang.Object r7 = r9.get(r7)
            java.lang.String r7 = (java.lang.String) r7
            r1 = 1
            java.lang.String r7 = Gj.B.m0(r1, r7)
            java.lang.Object r4 = r9.get(r1)
            java.lang.String r4 = (java.lang.String) r4
            java.lang.String r4 = Gj.B.m0(r1, r4)
            r5 = 2
            java.lang.Object r5 = r9.get(r5)
            java.lang.String r5 = (java.lang.String) r5
            java.lang.String r5 = Gj.B.m0(r1, r5)
            r6 = 3
            java.lang.Object r9 = r9.get(r6)
            java.lang.String r9 = (java.lang.String) r9
            java.lang.String r9 = Gj.B.m0(r1, r9)
            r3.<init>(r7, r4, r5, r9)
            java.lang.Integer r7 = r8.f65767d
            kotlin.jvm.internal.l.d(r7)
            int r7 = r7.intValue()
            r8 = 16777215(0xffffff, float:2.3509886E-38)
            r7 = r7 & r8
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            java.lang.Object[] r7 = new java.lang.Object[]{r7}
            java.lang.Object[] r7 = java.util.Arrays.copyOf(r7, r1)
            java.lang.String r8 = "#%06X"
            java.lang.String r7 = java.lang.String.format(r8, r7)
            java.lang.String r4 = Gj.B.m0(r1, r7)
            r5 = 1
            r6 = 0
            r1 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r0
    }

    public static /* synthetic */ void h(com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController r0, int r1, android.widget.CompoundButton r2, boolean r3) {
            buildModelsNewPlaylist$lambda$22$lambda$21$lambda$20(r0, r1, r2, r3)
            return
    }

    public static /* synthetic */ void i(com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController r0, com.apple.android.music.C3614k1 r1, com.airbnb.epoxy.AbstractC3235l.a r2, int r3) {
            buildModelsNewPlaylist$lambda$14$lambda$13(r0, r1, r2, r3)
            return
    }

    public static /* synthetic */ void j(com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController r0, com.apple.android.music.E0 r1, com.airbnb.epoxy.AbstractC3235l.a r2, int r3) {
            buildModelsNewPlaylist$lambda$10$lambda$7(r0, r1, r2, r3)
            return
    }

    private final java.lang.Object registerTitleChangesListener(com.apple.android.music.common.views.CustomEditText r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
            r4 = this;
            o7.N r0 = new o7.N
            com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r1 = r4.viewModel
            u3.a r1 = androidx.lifecycle.c0.a(r1)
            r0.<init>(r1)
            java.lang.String r1 = "editText"
            kotlin.jvm.internal.l.g(r5, r1)
            r1 = 0
            r2 = 0
            r3 = 7
            Qj.o0 r1 = Qj.q0.b(r1, r1, r2, r3)
            r0.f66903c = r1
            o7.L r1 = new o7.L
            r1.<init>(r0)
            r5.addTextChangedListener(r1)
            Qj.o0 r0 = r0.f66903c
            if (r0 == 0) goto L2a
            Qj.k0 r0 = com.apple.android.music.library3.Q0.e(r0)
            goto L2b
        L2a:
            r0 = r2
        L2b:
            if (r0 == 0) goto L44
            Qj.g r0 = com.apple.android.music.library3.Q0.o(r0)
            if (r0 == 0) goto L44
            com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController$n r1 = new com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController$n
            r1.<init>(r4, r5, r2)
            java.lang.Object r4 = com.apple.android.music.library3.Q0.k(r0, r1, r6)
            fi.a r5 = p129fi.a.COROUTINE_SUSPENDED
            if (r4 != r5) goto L41
            return r4
        L41:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L44:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }

    @Override // com.airbnb.epoxy.Typed2EpoxyController
    public /* bridge */ /* synthetic */ void buildModels(java.util.Set<? extends java.lang.Integer> r1, java.lang.String r2) {
            r0 = this;
            java.util.Set r1 = (java.util.Set) r1
            java.lang.String r2 = (java.lang.String) r2
            r0.buildModels2(r1, r2)
            return
    }

    /* JADX INFO: renamed from: buildModels, reason: avoid collision after fix types in other method */
    public void buildModels2(java.util.Set<java.lang.Integer> r8, java.lang.String r9) {
            r7 = this;
            com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r0 = r7.viewModel
            J9.a r0 = r0.getPlaylistSession()
            if (r0 == 0) goto L16b
            r7.setSession(r0)
            if (r8 != 0) goto Lf
            bi.z r8 = p042bi.z.f36260a
        Lf:
            r7.setSelectedItems(r8)
            com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r8 = r7.viewModel
            com.apple.android.music.mediaapi.models.MediaEntity r8 = r8.getExistingPlaylist()
            boolean r0 = r8 instanceof com.apple.android.music.mediaapi.models.Playlist
            r1 = 0
            if (r0 == 0) goto L20
            com.apple.android.music.mediaapi.models.Playlist r8 = (com.apple.android.music.mediaapi.models.Playlist) r8
            goto L21
        L20:
            r8 = r1
        L21:
            r7.playlist = r8
            r0 = 0
            if (r8 == 0) goto L2b
            boolean r8 = r8.isCollaborator()
            goto L2c
        L2b:
            r8 = r0
        L2c:
            r7.isPlaylistCollaborator = r8
            J9.a r8 = r7.getSession()
            int r8 = r8.numOfItems()
            r2 = 1
            if (r8 != 0) goto L47
            com.apple.android.music.mediaapi.models.Playlist r8 = r7.playlist
            if (r8 == 0) goto L42
            java.lang.String r8 = r8.getId()
            goto L43
        L42:
            r8 = r1
        L43:
            if (r8 != 0) goto L47
            r8 = r2
            goto L48
        L47:
            r8 = r0
        L48:
            r7.newPlaylistLook = r8
            com.apple.android.music.mediaapi.models.Playlist r8 = r7.playlist
            if (r8 == 0) goto L53
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r8 = r8.getLibraryAttributes()
            goto L54
        L53:
            r8 = r1
        L54:
            boolean r3 = r8 instanceof com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes
            if (r3 == 0) goto L5b
            com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes r8 = (com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes) r8
            goto L5c
        L5b:
            r8 = r1
        L5c:
            if (r8 == 0) goto L63
            boolean r3 = r8.isSmart()
            goto L64
        L63:
            r3 = r0
        L64:
            if (r3 != 0) goto L73
            if (r8 == 0) goto L6d
            boolean r3 = r8.isSmartGenius()
            goto L6e
        L6d:
            r3 = r0
        L6e:
            if (r3 == 0) goto L71
            goto L73
        L71:
            r3 = r0
            goto L74
        L73:
            r3 = r2
        L74:
            r7.shouldUpdateHeaderOnly = r3
            boolean r3 = p202ja.T0.i()
            if (r3 == 0) goto La0
            if (r8 == 0) goto L83
            boolean r3 = r8.isSmart()
            goto L84
        L83:
            r3 = r0
        L84:
            if (r3 != 0) goto La0
            if (r8 == 0) goto L8d
            boolean r3 = r8.isSmartGenius()
            goto L8e
        L8d:
            r3 = r0
        L8e:
            if (r3 != 0) goto La0
            if (r8 == 0) goto L9a
            boolean r8 = r8.isOwner()
            if (r8 != 0) goto L9a
            r8 = r2
            goto L9b
        L9a:
            r8 = r0
        L9b:
            if (r8 == 0) goto L9e
            goto La0
        L9e:
            r8 = r0
            goto La1
        La0:
            r8 = r2
        La1:
            r7.hidePublicSwitch = r8
            boolean r8 = r7.hidePublicSwitch
            if (r8 == 0) goto Laa
            r8 = 2
            r7.RV_POSITION_ADJUSTMENT = r8
        Laa:
            J9.a r8 = r7.getSession()
            com.apple.android.music.mediaapi.models.MediaEntity r8 = r8.k(r0)
            if (r8 == 0) goto Le9
            java.lang.Long r3 = r8.getPersistentId()
            if (r3 == 0) goto Ld5
            java.lang.Long r3 = r8.getPersistentId()
            if (r3 != 0) goto Lc1
            goto Lcc
        Lc1:
            long r3 = r3.longValue()
            r5 = 0
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 != 0) goto Lcc
            goto Ld5
        Lcc:
            java.lang.Long r3 = r8.getPersistentId()
            java.lang.String r3 = java.lang.String.valueOf(r3)
            goto Ld9
        Ld5:
            java.lang.String r3 = r8.getId()
        Ld9:
            java.lang.String r4 = r7.firstItemId
            boolean r4 = kotlin.jvm.internal.l.c(r4, r3)
            if (r4 != 0) goto Le9
            java.util.List r8 = p277n7.a.b(r8)
            r7.colors = r8
            r7.firstItemId = r3
        Le9:
            n7.a$d r8 = n7.a.d.NONE
            com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r3 = r7.viewModel
            java.lang.String r3 = r3.getPlaylistImageUrl()
            if (r3 == 0) goto Lf9
            int r3 = r3.length()
            if (r3 != 0) goto Lfa
        Lf9:
            r0 = r2
        Lfa:
            if (r0 != 0) goto L155
            com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r0 = r7.viewModel
            java.lang.String r0 = r0.getPlaylistImageUrl()
            java.lang.String r2 = "error url"
            boolean r0 = kotlin.jvm.internal.l.c(r0, r2)
            if (r0 != 0) goto L155
            J9.a r8 = r7.getSession()
            com.apple.android.music.model.CoverArtworkRecipe r8 = r8.v()
            if (r8 == 0) goto L119
            java.lang.String r8 = r8.getVersion()
            goto L11a
        L119:
            r8 = r1
        L11a:
            com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r0 = r7.viewModel
            com.apple.android.music.model.CoverArtworkRecipe r0 = r0.getCoverArtworkRecipe()
            java.util.Objects.toString(r0)
            if (r8 == 0) goto L152
            java.lang.String r0 = "1.0"
            boolean r8 = r8.equals(r0)
            if (r8 == 0) goto L152
            com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r8 = r7.viewModel
            boolean r8 = r8.getTempArtwork()
            if (r8 == 0) goto L138
            n7.a$d r8 = n7.a.d.CUSTOM_ARTWORK
            goto L15f
        L138:
            J9.a r8 = r7.getSession()
            com.apple.android.music.model.CoverArtworkRecipe r8 = r8.v()
            if (r8 == 0) goto L146
            java.lang.Integer r1 = r8.getId()
        L146:
            kotlin.jvm.internal.l.d(r1)
            int r8 = r1.intValue()
            r7.currentGeneratedArt = r8
            n7.a$d r8 = n7.a.d.GENERATED_ARTWORK
            goto L15f
        L152:
            n7.a$d r8 = n7.a.d.CUSTOM_ARTWORK
            goto L15f
        L155:
            com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r0 = r7.viewModel
            java.lang.String[] r0 = r0.getPlaylistImageUrls()
            if (r0 == 0) goto L15f
            n7.a$d r8 = n7.a.d.FOUR_UP
        L15f:
            java.util.Objects.toString(r8)
            J9.a r0 = r7.getSession()
            java.util.List<java.lang.String> r1 = r7.colors
            r7.buildModelsNewPlaylist(r0, r9, r1, r8)
        L16b:
            return
    }

    public final java.lang.Object cacheExpressionArtwork(java.lang.String r5, android.graphics.Bitmap r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
            r4 = this;
            boolean r0 = r7 instanceof com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.j
            if (r0 == 0) goto L13
            r0 = r7
            com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController$j r0 = (com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.j) r0
            int r1 = r0.f38484d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f38484d = r1
            goto L18
        L13:
            com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController$j r0 = new com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController$j
            r0.<init>(r4, r7)
        L18:
            java.lang.Object r7 = r0.f38482b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f38484d
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController r4 = r0.f38481a
            p020ai.r.b(r7)     // Catch: java.lang.Exception -> L53
            goto L3f
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            p020ai.r.b(r7)
            r0.f38481a = r4     // Catch: java.lang.Exception -> L53
            r0.f38484d = r3     // Catch: java.lang.Exception -> L53
            java.lang.Object r7 = r4.getCoverArtworkBitmap(r5, r6, r0)     // Catch: java.lang.Exception -> L53
            if (r7 != r1) goto L3f
            return r1
        L3f:
            java.lang.String r7 = (java.lang.String) r7     // Catch: java.lang.Exception -> L53
            if (r7 == 0) goto L53
            int r5 = r7.length()     // Catch: java.lang.Exception -> L53
            if (r5 != 0) goto L4a
            goto L53
        L4a:
            J9.a r4 = r4.getSession()     // Catch: java.lang.Exception -> L53
            J6.f$a r5 = J6.f.a.PLAYLIST_ARTWORK_URL     // Catch: java.lang.Exception -> L53
            r4.setPlaylistProperty(r5, r7)     // Catch: java.lang.Exception -> L53
        L53:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }

    public final void cleanup() {
            r1 = this;
            com.google.android.material.tabs.c r0 = r1.artworkTabLayoutMediator
            if (r0 == 0) goto L7
            r0.b()
        L7:
            r0 = 0
            r1.artworkTabLayoutMediator = r0
            return
    }

    public final java.lang.Object getCoverArtworkBitmap(java.lang.String r4, android.graphics.Bitmap r5, kotlin.coroutines.Continuation<? super java.lang.String> r6) {
            r3 = this;
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController$l r1 = new com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController$l
            r2 = 0
            r1.<init>(r3, r4, r5, r2)
            java.lang.Object r3 = Nj.C1699g.f(r0, r1, r6)
            return r3
    }

    public final boolean getHidePublicSwitch() {
            r0 = this;
            boolean r0 = r0.hidePublicSwitch
            return r0
    }

    public final boolean getNewPlaylistLook() {
            r0 = this;
            boolean r0 = r0.newPlaylistLook
            return r0
    }

    public final int getRV_POSITION_ADJUSTMENT() {
            r0 = this;
            int r0 = r0.RV_POSITION_ADJUSTMENT
            return r0
    }

    public final java.util.Set<java.lang.Integer> getSelectedItems() {
            r0 = this;
            java.util.Set<java.lang.Integer> r0 = r0.selectedItems
            if (r0 == 0) goto L5
            return r0
        L5:
            java.lang.String r0 = "selectedItems"
            kotlin.jvm.internal.l.m(r0)
            r0 = 0
            throw r0
    }

    public final J9.a getSession() {
            r0 = this;
            J9.a r0 = r0.session
            if (r0 == 0) goto L5
            return r0
        L5:
            java.lang.String r0 = "session"
            kotlin.jvm.internal.l.m(r0)
            r0 = 0
            throw r0
    }

    public final boolean getShouldUpdateHeaderOnly() {
            r0 = this;
            boolean r0 = r0.shouldUpdateHeaderOnly
            return r0
    }

    @Override // com.airbnb.epoxy.r
    public void onAttachedToRecyclerView(androidx.recyclerview.widget.RecyclerView r2) {
            r1 = this;
            java.lang.String r0 = "recyclerView"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController$m r2 = r1.mModelBuildLstnr
            r1.removeModelBuildListener(r2)
            com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController$m r2 = r1.mModelBuildLstnr
            r1.addModelBuildListener(r2)
            return
    }

    @Override // com.airbnb.epoxy.r
    public void onDetachedFromRecyclerView(androidx.recyclerview.widget.RecyclerView r2) {
            r1 = this;
            java.lang.String r0 = "recyclerView"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController$m r2 = r1.mModelBuildLstnr
            r1.removeModelBuildListener(r2)
            return
    }

    public final java.lang.Object savePlaylistExpression(kotlin.coroutines.Continuation<? super kotlin.Unit> r13) {
            r12 = this;
            boolean r0 = r13 instanceof com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.o
            if (r0 == 0) goto L13
            r0 = r13
            com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController$o r0 = (com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.o) r0
            int r1 = r0.f38498f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f38498f = r1
            goto L18
        L13:
            com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController$o r0 = new com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController$o
            r0.<init>(r12, r13)
        L18:
            java.lang.Object r13 = r0.f38496d
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f38498f
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L41
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            p020ai.r.b(r13)
            goto L12c
        L2c:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L34:
            fc.d r12 = r0.f38495c
            java.lang.String r2 = r0.f38494b
            com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController r4 = r0.f38493a
            p020ai.r.b(r13)
            r6 = r12
            r12 = r4
            goto Ld9
        L41:
            p020ai.r.b(r13)
            androidx.viewpager2.widget.ViewPager2 r13 = r12.coverViewPager
            if (r13 == 0) goto L12c
            r13.getCurrentItem()
            androidx.recyclerview.widget.RecyclerView$f r2 = r13.getAdapter()
            boolean r6 = r2 instanceof com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.c
            if (r6 == 0) goto L56
            com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController$c r2 = (com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.c) r2
            goto L57
        L56:
            r2 = r5
        L57:
            if (r2 == 0) goto L12c
            androidx.recyclerview.widget.e<T> r6 = r2.f33600d
            java.util.List<T> r7 = r6.f33401f
            java.lang.String r8 = "getCurrentList(...)"
            kotlin.jvm.internal.l.f(r7, r8)
            java.util.Collection r7 = (java.util.Collection) r7
            boolean r7 = r7.isEmpty()
            if (r7 != 0) goto L12c
            java.util.List<T> r6 = r6.f33401f
            int r7 = r13.getCurrentItem()
            java.lang.Object r6 = r6.get(r7)
            n7.a$a r6 = (p277n7.a.C0776a) r6
            int r7 = r6.f65765b
            if (r7 < r4) goto Lf0
            java.util.List<java.lang.String> r2 = r2.f38460e
            com.apple.android.music.model.CoverArtworkRecipe r2 = r12.getRecipeForPosition(r6, r2)
            com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r7 = r12.viewModel
            r7.saveCoverRecipe(r2)
            J9.a r7 = r12.getSession()
            r7.w(r2)
            java.lang.String r7 = r6.f65764a
            if (r7 != 0) goto L92
            java.lang.String r7 = ""
        L92:
            java.lang.String r7 = com.apple.android.music.utils.C4153i.l(r7)
            java.lang.String r2 = r2.toString()
            java.lang.String r2 = com.apple.android.music.utils.C4153i.l(r2)
            J9.a r8 = r12.getSession()
            long r8 = r8.playlistPersistentID()
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r11 = "artwork_converted_"
            r10.<init>(r11)
            r10.append(r8)
            java.lang.String r8 = "_"
            r10.append(r8)
            r10.append(r7)
            java.lang.String r7 = ".png"
            java.lang.String r2 = F9.k.c(r10, r8, r2, r7)
            p1.a r6 = r6.f65771h
            boolean r7 = r6 instanceof p123fc.d
            if (r7 == 0) goto Lc7
            fc.d r6 = (p123fc.d) r6
            goto Lc8
        Lc7:
            r6 = r5
        Lc8:
            if (r6 == 0) goto Ldc
            r0.f38493a = r12
            r0.f38494b = r2
            r0.f38495c = r6
            r0.f38498f = r4
            java.lang.Object r13 = r12.awaitExpression9Bitmap(r13, r6, r0)
            if (r13 != r1) goto Ld9
            goto Lef
        Ld9:
            android.graphics.Bitmap r13 = (android.graphics.Bitmap) r13
            goto Ldd
        Ldc:
            r13 = r5
        Ldd:
            if (r6 == 0) goto Le1
            if (r13 == 0) goto L12c
        Le1:
            r0.f38493a = r5
            r0.f38494b = r5
            r0.f38495c = r5
            r0.f38498f = r3
            java.lang.Object r12 = r12.cacheExpressionArtwork(r2, r13, r0)
            if (r12 != r1) goto L12c
        Lef:
            return r1
        Lf0:
            if (r7 != 0) goto L127
            java.util.List<java.lang.String> r13 = r6.f65772i
            if (r13 == 0) goto L110
            com.apple.android.music.model.CoverArtworkRecipe r0 = new com.apple.android.music.model.CoverArtworkRecipe
            r3 = 0
            r4 = 0
            java.lang.String r1 = "0.0"
            r2 = 0
            r5 = 12
            r6 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6)
            J9.a r13 = r12.getSession()
            r13.w(r0)
            com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r12 = r12.viewModel
            r12.saveCoverRecipe(r0)
            goto L12c
        L110:
            boolean r13 = r12.newPlaylistLook
            if (r13 == 0) goto L12c
            com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r12 = r12.viewModel
            com.apple.android.music.model.CoverArtworkRecipe r0 = new com.apple.android.music.model.CoverArtworkRecipe
            r3 = 0
            r4 = 0
            java.lang.String r1 = "0.1"
            r2 = 0
            r5 = 12
            r6 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r12.saveCoverRecipe(r0)
            goto L12c
        L127:
            com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r12 = r12.viewModel
            r12.saveCoverRecipe(r5)
        L12c:
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
    }

    public final void setHidePublicSwitch(boolean r1) {
            r0 = this;
            r0.hidePublicSwitch = r1
            return
    }

    public final void setNewPlaylistLook(boolean r1) {
            r0 = this;
            r0.newPlaylistLook = r1
            return
    }

    public final void setRV_POSITION_ADJUSTMENT(int r1) {
            r0 = this;
            r0.RV_POSITION_ADJUSTMENT = r1
            return
    }

    public final void setSelectedItems(java.util.Set<java.lang.Integer> r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.selectedItems = r2
            return
    }

    public final void setSession(J9.a r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.session = r2
            return
    }

    public final void setShouldUpdateHeaderOnly(boolean r1) {
            r0 = this;
            r0.shouldUpdateHeaderOnly = r1
            return
    }
}
