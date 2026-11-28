package com.apple.android.music.search2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u0099\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010#\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001Y\b\u0007\u0018\u0000 a20\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u0004\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00050\u0001:\u0001bB!\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJC\u0010\u0012\u001a\u00020\u00112\u001a\u0010\u000f\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u00042\u0016\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J9\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00142\n\u0010\u0017\u001a\u0006\u0012\u0002\b\u00030\u00162\u0006\u0010\u0019\u001a\u00020\u00182\f\u0010\u001a\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0016H\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u0018¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u00112\b\u0010\u001f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\u0011¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u00020\u00112\u0006\u0010%\u001a\u00020$H\u0014¢\u0006\u0004\b&\u0010'J\u0017\u0010(\u001a\u00020\u00112\u0006\u0010%\u001a\u00020$H\u0014¢\u0006\u0004\b(\u0010'J!\u0010*\u001a\u0004\u0018\u00010\u00032\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010)H\u0002¢\u0006\u0004\b*\u0010+J\u001f\u0010/\u001a\u00020\u00112\u0006\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020\u0006H\u0002¢\u0006\u0004\b/\u00100J\u001f\u00104\u001a\u00020\u00112\u0006\u00101\u001a\u00020\u00072\u0006\u00103\u001a\u000202H\u0002¢\u0006\u0004\b4\u00105J\u001f\u00107\u001a\u00020\u00112\u0006\u00106\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b7\u00108J\u0019\u0010<\u001a\u00020;2\b\u0010:\u001a\u0004\u0018\u000109H\u0002¢\u0006\u0004\b<\u0010=J\u001b\u0010>\u001a\u00020\u00112\n\u0010\u0017\u001a\u0006\u0012\u0002\b\u00030\u0016H\u0002¢\u0006\u0004\b>\u0010?R\u0016\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010@R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010AR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010BR\u0018\u0010C\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR*\u0010E\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR$\u0010G\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bG\u0010D\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010!R!\u0010P\u001a\b\u0012\u0004\u0012\u00020$0K8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bN\u0010OR.\u0010S\u001a\u0004\u0018\u00010Q2\b\u0010R\u001a\u0004\u0018\u00010Q8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bS\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR\u0014\u0010Z\u001a\u00020Y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010[R\u0018\u0010\\\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\u0014\u0010_\u001a\u00020^8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010`¨\u0006c"}, d2 = {"Lcom/apple/android/music/search2/SearchLandingEpoxyController;", "Lcom/airbnb/epoxy/Typed2EpoxyController;", "Ljava/util/ArrayList;", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "Lkotlin/collections/ArrayList;", "", "", "Landroid/content/Context;", "mCtx", "Lcom/apple/android/music/search2/SearchLandingViewModel;", "viewModel", "LGa/c;", "mViewCtrl", "<init>", "(Landroid/content/Context;Lcom/apple/android/music/search2/SearchLandingViewModel;LGa/c;)V", "searchLandingItems", "idsToRecommendationId", "", "buildModels", "(Ljava/util/ArrayList;Ljava/util/Map;)V", "Lcom/airbnb/epoxy/J;", "holder", "Lcom/airbnb/epoxy/w;", "boundModel", "", "position", "previouslyBoundModel", "onModelBound", "(Lcom/airbnb/epoxy/J;Lcom/airbnb/epoxy/w;ILcom/airbnb/epoxy/w;)V", "getItemCount", "()I", "searchUpsell", "logSearchUpsellImpressions", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "logDisplayDurationTimes", "()V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "onAttachedToRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "onDetachedFromRecyclerView", "", "getSearchUpsellItem", "(Ljava/util/List;)Lcom/apple/android/music/mediaapi/models/MediaEntity;", "Landroid/view/View;", "view", "clickField", "searchUpsellBuyOfferClick", "(Landroid/view/View;Ljava/lang/String;)V", "context", "Lcom/apple/android/music/mediaapi/models/internals/Offer;", "offer", "logClickEvent", "(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/internals/Offer;)V", "mediaEntity", "logTitleImpression", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V", "Lcom/apple/android/music/model/CollectionItemView;", "item", "", "isConcertHost", "(Lcom/apple/android/music/model/CollectionItemView;)Z", "logImpressions", "(Lcom/airbnb/epoxy/w;)V", "Landroid/content/Context;", "Lcom/apple/android/music/search2/SearchLandingViewModel;", "LGa/c;", "mRecommendation", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "mLandingSearchItems", "Ljava/util/ArrayList;", "mSearchUpsell", "getMSearchUpsell", "()Lcom/apple/android/music/mediaapi/models/MediaEntity;", "setMSearchUpsell", "", "mImpressionRecyclerViews$delegate", "Lai/k;", "getMImpressionRecyclerViews", "()Ljava/util/Set;", "mImpressionRecyclerViews", "LN8/d;", "logger", "impressionLogger", "LN8/d;", "getImpressionLogger", "()LN8/d;", "setImpressionLogger", "(LN8/d;)V", "com/apple/android/music/search2/SearchLandingEpoxyController$b", "mRecyclerViewAttachStateChangeListener", "Lcom/apple/android/music/search2/SearchLandingEpoxyController$b;", "categoriesParentId", "Ljava/lang/String;", "Lcom/airbnb/epoxy/M;", "visibilityTracker", "Lcom/airbnb/epoxy/M;", "Companion", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SearchLandingEpoxyController extends com.airbnb.epoxy.Typed2EpoxyController<java.util.ArrayList<com.apple.android.music.mediaapi.models.MediaEntity>, java.util.Map<java.lang.String, java.lang.String>> {
    public static final int $stable = 8;
    public static final com.apple.android.music.search2.SearchLandingEpoxyController.a Companion = null;
    public static final java.lang.String LOADER_FORCE_SHOW = "force_show_loader";
    public static final java.lang.String LOADER_HIDE_NO_REFRESH_DATA = "hide_loader_dont_refresh_data";
    private static final java.lang.String TAG = "SearchLandingEpoxyController";
    private java.lang.String categoriesParentId;
    private N8.d impressionLogger;
    private final android.content.Context mCtx;
    private final p020ai.k mImpressionRecyclerViews$delegate;
    private java.util.ArrayList<com.apple.android.music.mediaapi.models.MediaEntity> mLandingSearchItems;
    private com.apple.android.music.mediaapi.models.MediaEntity mRecommendation;
    private final com.apple.android.music.search2.SearchLandingEpoxyController.b mRecyclerViewAttachStateChangeListener;
    private com.apple.android.music.mediaapi.models.MediaEntity mSearchUpsell;
    private final Ga.c mViewCtrl;
    private final com.apple.android.music.search2.SearchLandingViewModel viewModel;
    private final com.airbnb.epoxy.M visibilityTracker;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements android.view.View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.search2.SearchLandingEpoxyController f49070a;

        public b(com.apple.android.music.search2.SearchLandingEpoxyController r1) {
                r0 = this;
                r0.<init>()
                r0.f49070a = r1
                return
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(android.view.View r2) {
                r1 = this;
                java.lang.String r0 = "v"
                kotlin.jvm.internal.l.g(r2, r0)
                boolean r0 = r2 instanceof androidx.recyclerview.widget.RecyclerView
                if (r0 == 0) goto L1e
                com.apple.android.music.search2.SearchLandingEpoxyController r1 = r1.f49070a
                N8.d r0 = r1.getImpressionLogger()
                if (r0 == 0) goto L17
                androidx.recyclerview.widget.RecyclerView r2 = (androidx.recyclerview.widget.RecyclerView) r2
                r0.a(r2)
                return
            L17:
                java.util.Set r1 = com.apple.android.music.search2.SearchLandingEpoxyController.access$getMImpressionRecyclerViews(r1)
                r1.add(r2)
            L1e:
                return
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(android.view.View r2) {
                r1 = this;
                java.lang.String r0 = "v"
                kotlin.jvm.internal.l.g(r2, r0)
                boolean r0 = r2 instanceof androidx.recyclerview.widget.RecyclerView
                if (r0 == 0) goto L1e
                com.apple.android.music.search2.SearchLandingEpoxyController r1 = r1.f49070a
                N8.d r0 = r1.getImpressionLogger()
                if (r0 == 0) goto L17
                androidx.recyclerview.widget.RecyclerView r2 = (androidx.recyclerview.widget.RecyclerView) r2
                r0.m(r2)
                return
            L17:
                java.util.Set r1 = com.apple.android.music.search2.SearchLandingEpoxyController.access$getMImpressionRecyclerViews(r1)
                r1.remove(r2)
            L1e:
                return
        }
    }

    static {
            com.apple.android.music.search2.SearchLandingEpoxyController$a r0 = new com.apple.android.music.search2.SearchLandingEpoxyController$a
            r0.<init>()
            com.apple.android.music.search2.SearchLandingEpoxyController.Companion = r0
            return
    }

    public SearchLandingEpoxyController(android.content.Context r2, com.apple.android.music.search2.SearchLandingViewModel r3, Ga.c r4) {
            r1 = this;
            java.lang.String r0 = "viewModel"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "mViewCtrl"
            kotlin.jvm.internal.l.g(r4, r0)
            r1.<init>()
            r1.mCtx = r2
            r1.viewModel = r3
            r1.mViewCtrl = r4
            K.C0 r2 = new K.C0
            r3 = 3
            r2.<init>(r3)
            ai.t r2 = p020ai.l.b(r2)
            r1.mImpressionRecyclerViews$delegate = r2
            com.apple.android.music.search2.SearchLandingEpoxyController$b r2 = new com.apple.android.music.search2.SearchLandingEpoxyController$b
            r2.<init>(r1)
            r1.mRecyclerViewAttachStateChangeListener = r2
            com.airbnb.epoxy.M r2 = new com.airbnb.epoxy.M
            r2.<init>()
            r1.visibilityTracker = r2
            return
    }

    public static /* synthetic */ java.util.Set a() {
            java.util.Set r0 = mImpressionRecyclerViews_delegate$lambda$0()
            return r0
    }

    public static final /* synthetic */ java.util.Set access$getMImpressionRecyclerViews(com.apple.android.music.search2.SearchLandingEpoxyController r0) {
            java.util.Set r0 = r0.getMImpressionRecyclerViews()
            return r0
    }

    public static /* synthetic */ void b(com.apple.android.music.search2.SearchLandingEpoxyController r0, Fa.a.C0048a r1, android.view.View r2) {
            onModelBound$lambda$20(r0, r1, r2)
            return
    }

    private static final void buildModels$lambda$14$lambda$13$lambda$12$lambda$11(java.util.List r2, com.apple.android.music.search2.SearchLandingEpoxyController r3, com.apple.android.music.Y0 r4, com.airbnb.epoxy.AbstractC3235l.a r5) {
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Iterator r2 = r2.iterator()
            r4 = 0
        L7:
            boolean r5 = r2.hasNext()
            if (r5 == 0) goto L25
            java.lang.Object r5 = r2.next()
            int r0 = r4 + 1
            r1 = 0
            if (r4 < 0) goto L21
            com.apple.android.music.mediaapi.models.MediaEntity r5 = (com.apple.android.music.mediaapi.models.MediaEntity) r5
            N8.d r4 = r3.impressionLogger
            if (r4 == 0) goto L1f
            r4.i(r5, r1)
        L1f:
            r4 = r0
            goto L7
        L21:
            p042bi.o.z()
            throw r1
        L25:
            return
    }

    private static final void buildModels$lambda$14$lambda$13$lambda$12$lambda$7$lambda$5(kotlin.jvm.internal.D r0, int r1, int r2, int r3, com.apple.android.music.search2.SearchLandingEpoxyController r4, com.apple.android.music.mediaapi.models.MediaEntity r5, android.view.View r6, android.view.View r7) {
            int r0 = r0.f62967a
            int r1 = r1 * r2
            int r1 = r1 + r0
            int r1 = r1 + r3
            Ga.c r0 = r4.mViewCtrl
            r2 = 0
            r0.j(r5, r6, r1, r2)
            return
    }

    private static final void buildModels$lambda$14$lambda$13$lambda$12$lambda$9(java.util.List r2, kotlin.jvm.internal.D r3, int r4, int r5, com.apple.android.music.search2.SearchLandingEpoxyController r6, com.apple.android.music.Y0 r7, com.airbnb.epoxy.AbstractC3235l.a r8, int r9) {
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Iterator r2 = r2.iterator()
            r7 = 0
        L7:
            boolean r8 = r2.hasNext()
            if (r8 == 0) goto L27
            java.lang.Object r8 = r2.next()
            int r9 = r7 + 1
            if (r7 < 0) goto L22
            com.apple.android.music.mediaapi.models.MediaEntity r8 = (com.apple.android.music.mediaapi.models.MediaEntity) r8
            int r0 = r3.f62967a
            int r1 = r4 * r5
            int r1 = r1 + r0
            int r1 = r1 + r7
            r6.logTitleImpression(r8, r1)
            r7 = r9
            goto L7
        L22:
            p042bi.o.z()
            r2 = 0
            throw r2
        L27:
            return
    }

    public static /* synthetic */ void c(com.apple.android.music.search2.SearchLandingEpoxyController r0, Fa.o.a r1, int r2, android.view.View r3) {
            onModelBound$lambda$15(r0, r1, r2, r3)
            return
    }

    public static /* synthetic */ void d(java.util.List r0, com.apple.android.music.search2.SearchLandingEpoxyController r1, com.apple.android.music.Y0 r2, com.airbnb.epoxy.AbstractC3235l.a r3) {
            buildModels$lambda$14$lambda$13$lambda$12$lambda$11(r0, r1, r2, r3)
            return
    }

    public static /* synthetic */ void e(java.util.List r0, kotlin.jvm.internal.D r1, int r2, int r3, com.apple.android.music.search2.SearchLandingEpoxyController r4, com.apple.android.music.Y0 r5, com.airbnb.epoxy.AbstractC3235l.a r6, int r7) {
            buildModels$lambda$14$lambda$13$lambda$12$lambda$9(r0, r1, r2, r3, r4, r5, r6, r7)
            return
    }

    public static /* synthetic */ void f(kotlin.jvm.internal.D r0, int r1, int r2, int r3, com.apple.android.music.search2.SearchLandingEpoxyController r4, com.apple.android.music.mediaapi.models.MediaEntity r5, android.view.View r6, android.view.View r7) {
            buildModels$lambda$14$lambda$13$lambda$12$lambda$7$lambda$5(r0, r1, r2, r3, r4, r5, r6, r7)
            return
    }

    public static /* synthetic */ void g(com.apple.android.music.search2.SearchLandingEpoxyController r0, Fa.a.C0048a r1, android.view.View r2) {
            onModelBound$lambda$17(r0, r1, r2)
            return
    }

    private final java.util.Set<androidx.recyclerview.widget.RecyclerView> getMImpressionRecyclerViews() {
            r0 = this;
            ai.k r0 = r0.mImpressionRecyclerViews$delegate
            java.lang.Object r0 = r0.getValue()
            java.util.Set r0 = (java.util.Set) r0
            return r0
    }

    private final com.apple.android.music.mediaapi.models.MediaEntity getSearchUpsellItem(java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r4) {
            r3 = this;
            if (r4 == 0) goto L35
            Qb.a r3 = Qb.a.f15781a
            r3.getClass()
            boolean r3 = Qb.a.j()
            if (r3 != 0) goto L35
            java.util.Iterator r3 = r4.iterator()
        L11:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L35
            java.lang.Object r4 = r3.next()
            com.apple.android.music.mediaapi.models.MediaEntity r4 = (com.apple.android.music.mediaapi.models.MediaEntity) r4
            java.lang.String r0 = r4.getType()
            if (r0 == 0) goto L11
            java.lang.String r0 = r4.getType()
            com.apple.android.music.mediaapi.models.Type r1 = com.apple.android.music.mediaapi.models.Type.MARKETING_ITEMS
            java.lang.String r1 = r1.getType()
            r2 = 0
            boolean r0 = Gj.w.y(r0, r1, r2)
            if (r0 == 0) goto L11
            return r4
        L35:
            r3 = 0
            return r3
    }

    public static /* synthetic */ void h(com.apple.android.music.search2.SearchLandingEpoxyController r0, android.view.View r1) {
            onModelBound$lambda$18(r0, r1)
            return
    }

    public static /* synthetic */ void i(com.apple.android.music.search2.SearchLandingEpoxyController r0, android.view.View r1) {
            onModelBound$lambda$16(r0, r1)
            return
    }

    private final boolean isConcertHost(com.apple.android.music.model.CollectionItemView r3) {
            r2 = this;
            r2 = 0
            if (r3 == 0) goto L2c
            int r0 = r3.getContentType()
            r1 = 16
            if (r0 != r1) goto L2c
            boolean r0 = r3 instanceof com.apple.android.music.model.Link
            if (r0 != 0) goto L10
            goto L2c
        L10:
            com.apple.android.music.model.Link r3 = (com.apple.android.music.model.Link) r3
            java.lang.String r3 = r3.getUrl()
            if (r3 != 0) goto L19
            goto L2c
        L19:
            android.net.Uri r3 = android.net.Uri.parse(r3)
            java.lang.String r3 = r3.getPath()
            if (r3 == 0) goto L2c
            java.lang.String r0 = "concerts"
            boolean r3 = Gj.A.F(r3, r0, r2)
            if (r3 == 0) goto L2c
            r2 = 1
        L2c:
            return r2
    }

    private final void logClickEvent(android.content.Context r12, com.apple.android.music.mediaapi.models.internals.Offer r13) {
            r11 = this;
            java.util.LinkedHashMap r9 = new java.util.LinkedHashMap
            r9.<init>()
            com.apple.android.music.mediaapi.models.internals.Metrics r11 = r13.getMetrics()
            if (r11 == 0) goto L16
            java.lang.String r11 = r11.getPlacementType()
            if (r11 == 0) goto L16
            java.lang.String r0 = "placementType"
            r9.put(r0, r11)
        L16:
            com.apple.android.music.mediaapi.models.internals.Metrics r11 = r13.getMetrics()
            if (r11 == 0) goto L27
            java.lang.String r11 = r11.getPlacement()
            if (r11 == 0) goto L27
            java.lang.String r0 = "placement"
            r9.put(r0, r11)
        L27:
            com.apple.android.music.mediaapi.models.internals.Metrics r11 = r13.getMetrics()
            if (r11 == 0) goto L38
            java.lang.String r11 = r11.getChannelPartner()
            if (r11 == 0) goto L38
            java.lang.String r0 = "channelPartner"
            r9.put(r0, r11)
        L38:
            java.lang.String r11 = "upsellType"
            java.lang.String r0 = "generic"
            r9.put(r11, r0)
            java.util.LinkedHashMap r11 = new java.util.LinkedHashMap
            r11.<init>()
            com.apple.android.music.mediaapi.models.internals.Metrics r0 = r13.getMetrics()
            r1 = 0
            if (r0 == 0) goto L50
            java.lang.String r0 = r0.getMarketingItemId()
            goto L51
        L50:
            r0 = r1
        L51:
            java.lang.String r2 = "marketingItemId"
            r11.put(r2, r0)
            com.apple.android.music.mediaapi.models.internals.Metrics r0 = r13.getMetrics()
            if (r0 == 0) goto L67
            java.lang.String r0 = r0.getMessageId()
            if (r0 == 0) goto L67
            java.lang.String r2 = "messageId"
            r11.put(r2, r0)
        L67:
            java.lang.String r0 = "marketing"
            r9.put(r0, r11)
            boolean r11 = r12 instanceof N8.q
            if (r11 == 0) goto L8d
            r0 = r12
            N8.q r0 = (N8.q) r0
            r11 = r1
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r1 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.posterItem
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r2 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.SELECT
            com.apple.android.music.mediaapi.models.internals.Metrics r12 = r13.getMetrics()
            if (r12 == 0) goto L82
            java.lang.String r11 = r12.getTargetId()
        L82:
            r3 = r11
            r7 = 0
            r8 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r10 = 496(0x1f0, float:6.95E-43)
            com.apple.android.music.metrics.c.h(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
        L8d:
            return
    }

    private final void logImpressions(com.airbnb.epoxy.AbstractC3245w<?> r2) {
            r1 = this;
            boolean r0 = r2 instanceof Fa.b
            if (r0 == 0) goto Lb
            Fa.b r2 = (Fa.b) r2
            com.apple.android.music.mediaapi.models.MediaEntity r2 = r2.f4140k
            r1.logSearchUpsellImpressions(r2)
        Lb:
            return
    }

    private final void logTitleImpression(com.apple.android.music.mediaapi.models.MediaEntity r4, int r5) {
            r3 = this;
            N8.c$b r0 = new N8.c$b
            r0.<init>()
            java.lang.String r1 = r4.getId()
            r0.f13233a = r1
            r1 = 0
            r2 = 1
            com.apple.android.music.model.CollectionItemView r2 = com.apple.android.music.mediaapi.models.MediaEntity.toCollectionItemView$default(r4, r1, r2, r1)
            boolean r2 = r3.isConcertHost(r2)
            if (r2 == 0) goto L1c
            java.lang.String r2 = "Category"
            r0.f13234b = r2
            goto L20
        L1c:
            java.lang.String r2 = "SearchLandingItem"
            r0.f13234b = r2
        L20:
            r0.f13236d = r5
            java.lang.String r5 = com.apple.android.music.search.fragments.viewpager.F.a.b(r4)
            r0.f13240h = r5
            java.lang.String r5 = r4.getRecommendationId()
            r0.f13245n = r5
            N8.c$c r5 = N8.c.Companion
            r5.getClass()
            boolean r4 = r4 instanceof com.apple.android.music.mediaapi.models.AppleCurator
            if (r4 == 0) goto L39
            java.lang.String r1 = "Genre"
        L39:
            r0.f13241i = r1
            long r4 = java.lang.System.currentTimeMillis()
            r0.b(r4)
            N8.c r4 = r0.a()
            N8.d r5 = r3.impressionLogger
            if (r5 == 0) goto L53
            java.lang.String r3 = r3.categoriesParentId
            if (r3 != 0) goto L50
            java.lang.String r3 = "0"
        L50:
            r5.h(r4, r3)
        L53:
            return
    }

    private static final java.util.Set mImpressionRecyclerViews_delegate$lambda$0() {
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>()
            return r0
    }

    private static final void onModelBound$lambda$15(com.apple.android.music.search2.SearchLandingEpoxyController r1, Fa.o.a r2, int r3, android.view.View r4) {
            Ga.c r1 = r1.mViewCtrl
            com.apple.android.music.mediaapi.models.Curator r4 = new com.apple.android.music.mediaapi.models.Curator
            r4.<init>()
            androidx.appcompat.widget.SearchView r2 = r2.f4204a
            r0 = 0
            if (r2 == 0) goto L10
            r1.j(r4, r2, r3, r0)
            return
        L10:
            java.lang.String r1 = "searchView"
            kotlin.jvm.internal.l.m(r1)
            throw r0
    }

    private static final void onModelBound$lambda$16(com.apple.android.music.search2.SearchLandingEpoxyController r1, android.view.View r2) {
            kotlin.jvm.internal.l.d(r2)
            java.lang.String r0 = "artwork"
            r1.searchUpsellBuyOfferClick(r2, r0)
            return
    }

    private static final void onModelBound$lambda$17(com.apple.android.music.search2.SearchLandingEpoxyController r3, Fa.a.C0048a r4, android.view.View r5) {
            com.apple.android.music.mediaapi.models.MediaEntity r5 = r3.mSearchUpsell
            if (r5 != 0) goto L5
            return
        L5:
            com.apple.android.music.search2.SearchLandingViewModel r0 = r3.viewModel
            r1 = 0
            r0.setSearchNonSubscriberUpsellVisible(r1)
            Ga.c r0 = r3.mViewCtrl
            android.widget.ImageView r4 = r4.f4146f
            r1 = 0
            if (r4 == 0) goto L39
            r2 = 1
            r0.g(r5, r4, r2)
            r3.mSearchUpsell = r1
            long r3 = java.lang.System.currentTimeMillis()
            ja.M0 r5 = p202ja.M0.f60526a
            monitor-enter(r5)
            java.lang.Long r0 = java.lang.Long.valueOf(r3)     // Catch: java.lang.Throwable -> L36
            p202ja.M0.f60531f = r0     // Catch: java.lang.Throwable -> L36
            kotlin.Unit r0 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L36
            monitor-exit(r5)
            ja.E0 r5 = p202ja.M0.c()
            O2.e$a<java.lang.Long> r0 = p202ja.M0.f60528c
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
            r5.h(r0, r3)
            return
        L36:
            r3 = move-exception
            monitor-exit(r5)
            throw r3
        L39:
            java.lang.String r3 = "closeButton"
            kotlin.jvm.internal.l.m(r3)
            throw r1
    }

    private static final void onModelBound$lambda$18(com.apple.android.music.search2.SearchLandingEpoxyController r1, android.view.View r2) {
            kotlin.jvm.internal.l.d(r2)
            java.lang.String r0 = "cta"
            r1.searchUpsellBuyOfferClick(r2, r0)
            return
    }

    private static final void onModelBound$lambda$20(com.apple.android.music.search2.SearchLandingEpoxyController r4, Fa.a.C0048a r5, android.view.View r6) {
            com.apple.android.music.mediaapi.models.MediaEntity r6 = r4.mSearchUpsell
            if (r6 != 0) goto L5
            goto L33
        L5:
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r6.getAttributes()
            if (r0 == 0) goto L33
            java.util.Map r0 = r0.getOffers()
            if (r0 == 0) goto L33
            java.lang.String r1 = "link"
            java.lang.Object r0 = r0.get(r1)
            com.apple.android.music.mediaapi.models.internals.Offer r0 = (com.apple.android.music.mediaapi.models.internals.Offer) r0
            if (r0 == 0) goto L33
            android.os.Bundle r2 = new android.os.Bundle
            r2.<init>()
            java.lang.String r3 = "offerType"
            r2.putString(r3, r1)
            java.lang.String r1 = "offer"
            r2.putSerializable(r1, r0)
            Ga.c r4 = r4.mViewCtrl
            android.widget.TextView r5 = r5.b()
            r4.z0(r6, r5, r2)
        L33:
            return
    }

    private final void searchUpsellBuyOfferClick(android.view.View r12, java.lang.String r13) {
            r11 = this;
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r11.mSearchUpsell
            if (r0 != 0) goto L6
            goto Lb5
        L6:
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r0.getAttributes()
            java.lang.String r2 = "offer"
            java.lang.String r3 = "offerType"
            java.lang.String r4 = "getContext(...)"
            if (r1 == 0) goto L72
            java.util.Map r1 = r1.getOffers()
            if (r1 == 0) goto L72
            int r1 = r1.size()
            r5 = 2
            if (r1 != r5) goto L72
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r0.getAttributes()
            if (r1 == 0) goto Lb5
            java.util.Map r1 = r1.getOffers()
            if (r1 == 0) goto Lb5
            java.lang.String r5 = "buy"
            java.lang.Object r1 = r1.get(r5)
            com.apple.android.music.mediaapi.models.internals.Offer r1 = (com.apple.android.music.mediaapi.models.internals.Offer) r1
            if (r1 == 0) goto Lb5
            com.apple.android.music.search2.SearchLandingViewModel r6 = r11.viewModel
            androidx.lifecycle.MutableLiveData r6 = r6.getPageResponse()
            com.apple.android.music.common.T0 r7 = new com.apple.android.music.common.T0
            com.apple.android.music.common.U0 r8 = com.apple.android.music.common.U0.LOADING
            java.lang.Throwable r9 = new java.lang.Throwable
            java.lang.String r10 = "force_show_loader"
            r9.<init>(r10)
            r10 = 0
            r7.<init>(r8, r10, r9)
            r6.postValue(r7)
            com.apple.android.music.search2.SearchLandingViewModel r6 = r11.viewModel
            r6.purchaseSubscription(r1)
            android.content.Context r6 = r12.getContext()
            kotlin.jvm.internal.l.f(r6, r4)
            r11.logClickEvent(r6, r1)
            android.os.Bundle r4 = new android.os.Bundle
            r4.<init>()
            r4.putString(r3, r5)
            r4.putSerializable(r2, r1)
            java.lang.String r1 = "clickField"
            r4.putString(r1, r13)
            Ga.c r11 = r11.mViewCtrl
            r11.z0(r0, r12, r4)
            return
        L72:
            com.apple.android.music.mediaapi.models.internals.Attributes r13 = r0.getAttributes()
            if (r13 == 0) goto Lb5
            java.util.Map r13 = r13.getOffers()
            if (r13 == 0) goto Lb5
            int r13 = r13.size()
            r1 = 1
            if (r13 != r1) goto Lb5
            com.apple.android.music.mediaapi.models.internals.Attributes r13 = r0.getAttributes()
            if (r13 == 0) goto Lb5
            java.util.Map r13 = r13.getOffers()
            if (r13 == 0) goto Lb5
            java.lang.String r1 = "link"
            java.lang.Object r13 = r13.get(r1)
            com.apple.android.music.mediaapi.models.internals.Offer r13 = (com.apple.android.music.mediaapi.models.internals.Offer) r13
            if (r13 == 0) goto Lb5
            android.content.Context r5 = r12.getContext()
            kotlin.jvm.internal.l.f(r5, r4)
            r11.logClickEvent(r5, r13)
            android.os.Bundle r4 = new android.os.Bundle
            r4.<init>()
            r4.putString(r3, r1)
            r4.putSerializable(r2, r13)
            Ga.c r11 = r11.mViewCtrl
            r11.z0(r0, r12, r4)
        Lb5:
            return
    }

    @Override // com.airbnb.epoxy.Typed2EpoxyController
    public /* bridge */ /* synthetic */ void buildModels(java.util.ArrayList<com.apple.android.music.mediaapi.models.MediaEntity> r1, java.util.Map<java.lang.String, java.lang.String> r2) {
            r0 = this;
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            java.util.Map r2 = (java.util.Map) r2
            r0.buildModels2(r1, r2)
            return
    }

    /* JADX INFO: renamed from: buildModels, reason: avoid collision after fix types in other method */
    public void buildModels2(java.util.ArrayList<com.apple.android.music.mediaapi.models.MediaEntity> r24, java.util.Map<java.lang.String, java.lang.String> r25) {
            r23 = this;
            r5 = r23
            r0 = r24
            r8 = 1
            if (r0 == 0) goto La
            r0.size()
        La:
            Ga.c r1 = r5.mViewCtrl
            r1.getClass()
            Ga.c r1 = r5.mViewCtrl
            r2 = r25
            r1.f5238X = r2
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r23.getSearchUpsellItem(r24)
            r5.mSearchUpsell = r1
            if (r1 == 0) goto L26
            if (r0 == 0) goto L26
            java.util.Collection r2 = kotlin.jvm.internal.J.a(r0)
            r2.remove(r1)
        L26:
            r5.mLandingSearchItems = r0
            android.content.Context r0 = r5.mCtx
            r9 = 0
            if (r0 == 0) goto L3e
            android.content.res.Resources r0 = r0.getResources()
            if (r0 == 0) goto L3e
            r1 = 2131034133(0x7f050015, float:1.7678775E38)
            boolean r0 = r0.getBoolean(r1)
            if (r0 != r8) goto L3e
            r0 = r8
            goto L3f
        L3e:
            r0 = r9
        L3f:
            kotlin.jvm.internal.D r1 = new kotlin.jvm.internal.D
            r1.<init>()
            r2 = 0
            r10 = 0
            if (r0 != 0) goto L76
            com.apple.android.music.x0 r0 = new com.apple.android.music.x0
            r0.<init>()
            java.lang.String r3 = "header"
            r0.p(r3)
            android.content.Context r3 = r5.mCtx
            if (r3 == 0) goto L5e
            r4 = 2132019406(0x7f1408ce, float:1.9677146E38)
            java.lang.String r3 = r3.getString(r4)
            goto L5f
        L5e:
            r3 = r10
        L5f:
            r0.t()
            r0.f51687y = r3
            java.lang.Float r3 = java.lang.Float.valueOf(r2)
            r0.t()
            r0.f51684Q = r3
            int r3 = r1.f62967a
            int r3 = r3 + r8
            r1.f62967a = r3
            r5.add(r0)
            goto L97
        L76:
            com.apple.android.music.I1 r0 = new com.apple.android.music.I1
            r0.<init>()
            java.lang.String r3 = "blank-header"
            r0.p(r3)
            android.content.Context r3 = r5.mCtx
            if (r3 != 0) goto L8a
            com.apple.android.music.AppleMusicApplication r3 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r3 = com.apple.android.music.AppleMusicApplication.a.a()
        L8a:
            int r3 = com.apple.android.music.utils.f1.d(r3)
            float r3 = (float) r3
            r0.t()
            r0.f38021k = r3
            r5.add(r0)
        L97:
            com.apple.android.music.mediaapi.models.Album r0 = new com.apple.android.music.mediaapi.models.Album
            r0.<init>()
            Fa.p r3 = new Fa.p
            r3.<init>()
            r3.f4203k = r0
            r3.l = r8
            java.lang.String r0 = "search_view"
            r3.p(r0)
            r3.t()
            r3.l = r9
            int r0 = r1.f62967a
            int r0 = r0 + r8
            r1.f62967a = r0
            r5.add(r3)
            com.apple.android.music.utils.x r0 = com.apple.android.music.utils.C4153i.s()
            com.apple.android.music.utils.x r3 = com.apple.android.music.utils.EnumC4182x.HAS_CIP_LINKED_INDICATOR
            r4 = 2
            if (r0 == r3) goto L105
            long r6 = java.lang.System.currentTimeMillis()
            java.lang.Long r0 = p202ja.M0.f60531f
            if (r0 == 0) goto Lcd
            long r11 = r0.longValue()
            goto Lf6
        Lcd:
            ja.M0 r3 = p202ja.M0.f60526a
            monitor-enter(r3)
            java.lang.Long r0 = p202ja.M0.f60531f     // Catch: java.lang.Throwable -> Lda
            if (r0 == 0) goto Ldc
            long r11 = r0.longValue()     // Catch: java.lang.Throwable -> Lda
            monitor-exit(r3)
            goto Lf6
        Lda:
            r0 = move-exception
            goto L103
        Ldc:
            Xj.c r0 = Nj.Y.f13596a     // Catch: java.lang.Throwable -> Lda
            Xj.b r0 = Xj.b.f26480b     // Catch: java.lang.Throwable -> Lda
            ja.N0 r11 = new ja.N0     // Catch: java.lang.Throwable -> Lda
            r11.<init>(r4, r10)     // Catch: java.lang.Throwable -> Lda
            java.lang.Object r0 = Nj.C1699g.d(r0, r11)     // Catch: java.lang.Throwable -> Lda
            java.lang.Number r0 = (java.lang.Number) r0     // Catch: java.lang.Throwable -> Lda
            long r11 = r0.longValue()     // Catch: java.lang.Throwable -> Lda
            java.lang.Long r0 = java.lang.Long.valueOf(r11)     // Catch: java.lang.Throwable -> Lda
            p202ja.M0.f60531f = r0     // Catch: java.lang.Throwable -> Lda
            monitor-exit(r3)
        Lf6:
            long r6 = r6 - r11
            double r6 = (double) r6
            r11 = 4738356638484791296(0x41c2064200000000, double:6.048E8)
            int r0 = (r6 > r11 ? 1 : (r6 == r11 ? 0 : -1))
            if (r0 < 0) goto L105
            r0 = r8
            goto L106
        L103:
            monitor-exit(r3)
            throw r0
        L105:
            r0 = r9
        L106:
            com.apple.android.music.mediaapi.models.MediaEntity r3 = r5.mSearchUpsell
            if (r3 == 0) goto L135
            if (r0 == 0) goto L135
            Fa.b r0 = new Fa.b
            r0.<init>()
            r0.f4140k = r3
            java.lang.String r3 = "search_non_subscribed_view"
            r0.p(r3)
            r5.addInternal(r0)
            r0.e(r5)
            int r0 = r1.f62967a
            int r0 = r0 + r8
            r1.f62967a = r0
            android.content.Context r0 = r5.mCtx
            if (r0 == 0) goto L135
            android.content.res.Resources r0 = r0.getResources()
            if (r0 == 0) goto L135
            r2 = 2131166146(0x7f0703c2, float:1.794653E38)
            int r0 = r0.getDimensionPixelSize(r2)
            float r2 = (float) r0
        L135:
            r11 = r2
            android.content.Context r0 = r5.mCtx
            if (r0 == 0) goto L144
            android.content.res.Resources r0 = r0.getResources()
            if (r0 == 0) goto L144
            android.content.res.Configuration r0 = r0.getConfiguration()
        L144:
            android.content.Context r0 = r5.mCtx
            if (r0 == 0) goto L152
            android.content.res.Resources r0 = r0.getResources()
            if (r0 == 0) goto L152
            android.content.res.Configuration r0 = r0.getConfiguration()
        L152:
            android.content.Context r0 = r5.mCtx
            if (r0 == 0) goto L163
            android.content.res.Resources r0 = r0.getResources()
            if (r0 == 0) goto L163
            r2 = 2131427364(0x7f0b0024, float:1.8476342E38)
            int r4 = r0.getInteger(r2)
        L163:
            r3 = r4
            android.content.Context r0 = r5.mCtx
            if (r0 == 0) goto L174
            android.content.res.Resources r0 = r0.getResources()
            if (r0 == 0) goto L174
            r2 = 2131165485(0x7f07012d, float:1.7945188E38)
            r0.getDimensionPixelSize(r2)
        L174:
            android.content.Context r0 = r5.mCtx
            if (r0 == 0) goto L182
            android.content.res.Resources r0 = r0.getResources()
            if (r0 == 0) goto L182
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
        L182:
            java.util.ArrayList<com.apple.android.music.mediaapi.models.MediaEntity> r0 = r5.mLandingSearchItems
            if (r0 == 0) goto L360
            boolean r2 = r0.isEmpty()
            if (r2 != 0) goto L360
            android.widget.LinearLayout r12 = new android.widget.LinearLayout
            android.content.Context r2 = r5.mCtx
            r12.<init>(r2)
            java.util.ArrayList r13 = p042bi.v.S(r0, r3)
            boolean r0 = r13.isEmpty()
            if (r0 != 0) goto L1a4
            int r0 = r13.size()
            int r0 = r0 - r8
            r14 = r0
            goto L1a5
        L1a4:
            r14 = r9
        L1a5:
            java.util.Iterator r15 = r13.iterator()
            r2 = r9
        L1aa:
            boolean r0 = r15.hasNext()
            if (r0 == 0) goto L360
            java.lang.Object r0 = r15.next()
            int r16 = r2 + 1
            if (r2 < 0) goto L35a
            r17 = r0
            java.util.List r17 = (java.util.List) r17
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            r7 = r17
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.util.Iterator r18 = r7.iterator()
        L1d3:
            boolean r19 = r18.hasNext()
            if (r19 == 0) goto L1eb
            java.lang.Object r19 = r18.next()
            com.apple.android.music.mediaapi.models.MediaEntity r19 = (com.apple.android.music.mediaapi.models.MediaEntity) r19
            r20 = r8
            java.lang.String r8 = r19.getId()
            r6.append(r8)
            r8 = r20
            goto L1d3
        L1eb:
            r20 = r8
            com.apple.android.music.Y0 r8 = new com.apple.android.music.Y0
            r8.<init>()
            r24 = r10
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r9 = "search-landing-row-"
            r10.<init>(r9)
            r10.append(r6)
            java.lang.String r6 = r10.toString()
            r8.p(r6)
            if (r2 != 0) goto L20c
            r8.t()
            r8.f38258H = r11
        L20c:
            java.util.Iterator r9 = r7.iterator()
            r6 = r4
            r4 = 0
        L212:
            boolean r7 = r9.hasNext()
            if (r7 == 0) goto L2c7
            java.lang.Object r7 = r9.next()
            int r18 = r4 + 1
            if (r4 < 0) goto L2c3
            com.apple.android.music.mediaapi.models.MediaEntity r7 = (com.apple.android.music.mediaapi.models.MediaEntity) r7
            android.content.Context r10 = r5.mCtx
            android.view.LayoutInflater r10 = android.view.LayoutInflater.from(r10)
            r21 = r0
            q8.W2 r0 = androidx.databinding.g.f30585b
            r22 = r1
            r19 = r2
            r1 = 0
            r2 = 2131560213(0x7f0d0715, float:1.8745792E38)
            androidx.databinding.ViewDataBinding r0 = androidx.databinding.g.d(r10, r2, r12, r1, r0)
            q8.jc r0 = (p338q8.AbstractC5963jc) r0
            r0.setPosition(r4)
            int r1 = r3 + (-1)
            r0.s0(r1)
            java.lang.String r1 = com.apple.android.music.search.fragments.viewpager.F.a.b(r7)
            r0.q0(r1)
            r0.p0(r1)
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r7.getAttributes()
            if (r1 == 0) goto L26b
            java.util.Map r1 = r1.getEditorialArtwork()
            if (r1 == 0) goto L26b
            com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor r2 = com.apple.android.music.mediaapi.models.internals.Artwork.EditorialFlavor.SUBSCRIPTION_HERO
            java.lang.String r2 = r2.getTitle()
            java.lang.Object r1 = r1.get(r2)
            com.apple.android.music.mediaapi.models.internals.Artwork r1 = (com.apple.android.music.mediaapi.models.internals.Artwork) r1
            if (r1 == 0) goto L26b
            java.lang.String r1 = r1.getUrl()
            goto L26d
        L26b:
            r1 = r24
        L26d:
            r0.r0(r1)
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r7.getAttributes()
            if (r1 == 0) goto L28f
            java.util.Map r1 = r1.getEditorialArtwork()
            if (r1 == 0) goto L28f
            com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor r2 = com.apple.android.music.mediaapi.models.internals.Artwork.EditorialFlavor.SUBSCRIPTION_HERO
            java.lang.String r2 = r2.getTitle()
            java.lang.Object r1 = r1.get(r2)
            com.apple.android.music.mediaapi.models.internals.Artwork r1 = (com.apple.android.music.mediaapi.models.internals.Artwork) r1
            if (r1 == 0) goto L28f
            java.lang.String r1 = r1.getBgColor()
            goto L291
        L28f:
            r1 = r24
        L291:
            r0.o0(r1)
            android.view.View r0 = r0.f30564d
            java.lang.String r1 = "getRoot(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            r1 = r6
            r6 = r7
            r7 = r0
            com.apple.android.music.search2.g r0 = new com.apple.android.music.search2.g
            r2 = r19
            r10 = r21
            r19 = r9
            r9 = r1
            r1 = r22
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r7.setOnClickListener(r0)
            java.lang.String r0 = r6.getId()
            if (r0 == 0) goto L2b8
            r9.add(r0)
        L2b8:
            r10.add(r7)
            r6 = r9
            r0 = r10
            r4 = r18
            r9 = r19
            goto L212
        L2c3:
            p042bi.o.z()
            throw r24
        L2c7:
            r10 = r0
            r9 = r6
            r17.size()
            int r0 = r3 + (-1)
            boolean r4 = r13.isEmpty()
            if (r4 != 0) goto L31a
            if (r14 != r2) goto L31a
            int r4 = r17.size()
            if (r4 >= r3) goto L31a
            int r4 = r17.size()
            int r4 = r0 - r4
            if (r4 < 0) goto L31a
            r6 = 0
        L2e5:
            android.content.Context r7 = r5.mCtx
            android.view.LayoutInflater r7 = android.view.LayoutInflater.from(r7)
            r22 = r1
            q8.W2 r1 = androidx.databinding.g.f30585b
            r19 = r2
            r18 = r11
            r2 = 2131560213(0x7f0d0715, float:1.8745792E38)
            r11 = 0
            androidx.databinding.ViewDataBinding r1 = androidx.databinding.g.d(r7, r2, r12, r11, r1)
            q8.jc r1 = (p338q8.AbstractC5963jc) r1
            int r7 = r3 - r6
            r1.setPosition(r7)
            r1.s0(r0)
            android.view.View r1 = r1.f30564d
            java.lang.String r7 = "getRoot(...)"
            kotlin.jvm.internal.l.f(r1, r7)
            r10.add(r1)
            if (r6 == r4) goto L321
            int r6 = r6 + 1
            r11 = r18
            r2 = r19
            r1 = r22
            goto L2e5
        L31a:
            r22 = r1
            r19 = r2
            r18 = r11
            r11 = 0
        L321:
            r8.t()
            r8.f38261y = r9
            r8.t()
            r8.f38260x = r10
            com.apple.android.music.search2.h r0 = new com.apple.android.music.search2.h
            r4 = r3
            r1 = r17
            r3 = r19
            r2 = r22
            r0.<init>(r1, r2, r3, r4, r5)
            r3 = r2
            r2 = r0
            r0 = r1
            r1 = r3
            r3 = r4
            r8.t()
            r8.f38259k = r2
            J4.X0 r2 = new J4.X0
            r4 = 3
            r2.<init>(r0, r4, r5)
            r8.t()
            r8.l = r2
            r5.add(r8)
            r10 = r24
            r9 = r11
            r2 = r16
            r11 = r18
            r8 = r20
            goto L1aa
        L35a:
            r24 = r10
            p042bi.o.z()
            throw r24
        L360:
            return
    }

    public final N8.d getImpressionLogger() {
            r0 = this;
            N8.d r0 = r0.impressionLogger
            return r0
    }

    public final int getItemCount() {
            r0 = this;
            java.util.ArrayList<com.apple.android.music.mediaapi.models.MediaEntity> r0 = r0.mLandingSearchItems
            if (r0 == 0) goto L9
            int r0 = r0.size()
            return r0
        L9:
            r0 = 0
            return r0
    }

    public final com.apple.android.music.mediaapi.models.MediaEntity getMSearchUpsell() {
            r0 = this;
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.mSearchUpsell
            return r0
    }

    public final void logDisplayDurationTimes() {
            r2 = this;
            N8.d r2 = r2.impressionLogger
            if (r2 == 0) goto L28
            F.a r2 = r2.f13252a
            java.util.Set r2 = r2.entrySet()
            F.a$a r2 = (F.C1093a.C0045a) r2
            java.util.Iterator r2 = r2.iterator()
        L10:
            r0 = r2
            F.a$d r0 = (F.C1093a.d) r0
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L28
            r0.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r0 = r0.getValue()
            N8.c r0 = (N8.c) r0
            N8.d.n(r0)
            goto L10
        L28:
            return
    }

    public final void logSearchUpsellImpressions(com.apple.android.music.mediaapi.models.MediaEntity r6) {
            r5 = this;
            if (r6 == 0) goto L8a
            N8.c$b r0 = new N8.c$b
            r0.<init>()
            com.apple.android.music.mediaapi.models.internals.Meta r1 = r6.getMeta()
            r2 = 0
            if (r1 == 0) goto L19
            com.apple.android.music.mediaapi.models.internals.Metrics r1 = r1.getMetrics()
            if (r1 == 0) goto L19
            java.lang.String r1 = r1.getMarketingItemId()
            goto L1a
        L19:
            r1 = r2
        L1a:
            r0.f13233a = r1
            java.lang.String r1 = "platter"
            r0.f13234b = r1
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r6.getAttributes()
            if (r1 == 0) goto L31
            com.apple.android.music.mediaapi.models.internals.Title r1 = r1.getTitle()
            if (r1 == 0) goto L31
            java.lang.String r1 = r1.getStringForDisplay()
            goto L32
        L31:
            r1 = r2
        L32:
            r0.f13240h = r1
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r6.getAttributes()
            if (r1 == 0) goto L3f
            java.lang.String r1 = r1.getSubtitle()
            goto L40
        L3f:
            r1 = r2
        L40:
            r0.f13243k = r1
            r1 = 0
            r0.f13236d = r1
            java.lang.String r1 = "upsell"
            r0.f13241i = r1
            long r3 = java.lang.System.currentTimeMillis()
            r0.b(r3)
            N8.c$d r1 = new N8.c$d
            r1.<init>()
            com.apple.android.music.mediaapi.models.internals.Meta r3 = r6.getMeta()
            if (r3 == 0) goto L66
            com.apple.android.music.mediaapi.models.internals.Metrics r3 = r3.getMetrics()
            if (r3 == 0) goto L66
            java.lang.String r3 = r3.getMarketingItemId()
            goto L67
        L66:
            r3 = r2
        L67:
            r1.f13247a = r3
            com.apple.android.music.mediaapi.models.internals.Meta r6 = r6.getMeta()
            if (r6 == 0) goto L79
            com.apple.android.music.mediaapi.models.internals.Metrics r6 = r6.getMetrics()
            if (r6 == 0) goto L79
            java.lang.String r2 = r6.getOfferDecisionId()
        L79:
            r1.f13248b = r2
            r0.f13238f = r1
            N8.c r6 = r0.a()
            N8.d r5 = r5.impressionLogger
            if (r5 == 0) goto L8a
            java.lang.String r0 = "0"
            r5.h(r6, r0)
        L8a:
            return
    }

    @Override // com.airbnb.epoxy.r
    public void onAttachedToRecyclerView(androidx.recyclerview.widget.RecyclerView r2) {
            r1 = this;
            java.lang.String r0 = "recyclerView"
            kotlin.jvm.internal.l.g(r2, r0)
            N8.d r0 = r1.impressionLogger
            if (r0 == 0) goto Ld
            r0.a(r2)
            goto L14
        Ld:
            java.util.Set r0 = r1.getMImpressionRecyclerViews()
            r0.add(r2)
        L14:
            com.apple.android.music.search2.SearchLandingEpoxyController$b r0 = r1.mRecyclerViewAttachStateChangeListener
            r2.addOnAttachStateChangeListener(r0)
            com.airbnb.epoxy.M r1 = r1.visibilityTracker
            r1.a(r2)
            return
    }

    @Override // com.airbnb.epoxy.r
    public void onDetachedFromRecyclerView(androidx.recyclerview.widget.RecyclerView r2) {
            r1 = this;
            java.lang.String r0 = "recyclerView"
            kotlin.jvm.internal.l.g(r2, r0)
            N8.d r0 = r1.impressionLogger
            if (r0 == 0) goto Ld
            r0.m(r2)
            goto L14
        Ld:
            java.util.Set r0 = r1.getMImpressionRecyclerViews()
            r0.remove(r2)
        L14:
            com.apple.android.music.search2.SearchLandingEpoxyController$b r0 = r1.mRecyclerViewAttachStateChangeListener
            r2.removeOnAttachStateChangeListener(r0)
            com.airbnb.epoxy.M r1 = r1.visibilityTracker
            r1.c(r2)
            return
    }

    @Override // com.airbnb.epoxy.r
    public void onModelBound(com.airbnb.epoxy.J r3, com.airbnb.epoxy.AbstractC3245w<?> r4, int r5, com.airbnb.epoxy.AbstractC3245w<?> r6) {
            r2 = this;
            java.lang.String r6 = "holder"
            kotlin.jvm.internal.l.g(r3, r6)
            java.lang.String r6 = "boundModel"
            kotlin.jvm.internal.l.g(r4, r6)
            r3.s()
            com.airbnb.epoxy.u r6 = r3.w
            boolean r6 = r6 instanceof Fa.o.a
            if (r6 == 0) goto L2b
            r3.s()
            com.airbnb.epoxy.u r6 = r3.w
            java.lang.String r0 = "null cannot be cast to non-null type com.apple.android.music.search.model.SingleSearchViewModel.SearchViewBaseHolder"
            kotlin.jvm.internal.l.e(r6, r0)
            Fa.o$a r6 = (Fa.o.a) r6
            com.apple.android.music.common.views.CustomTextView r0 = r6.b()
            com.apple.android.music.search2.i r1 = new com.apple.android.music.search2.i
            r1.<init>(r2, r6, r5)
            r0.setOnClickListener(r1)
        L2b:
            r3.s()
            com.airbnb.epoxy.u r5 = r3.w
            boolean r5 = r5 instanceof Fa.a.C0048a
            if (r5 == 0) goto L86
            r3.s()
            com.airbnb.epoxy.u r3 = r3.w
            java.lang.String r5 = "null cannot be cast to non-null type com.apple.android.music.search.model.NonSubscribedSearchViewModel.NonSubscribedSearchViewBaseHolder"
            kotlin.jvm.internal.l.e(r3, r5)
            Fa.a$a r3 = (Fa.a.C0048a) r3
            com.apple.android.music.common.CustomImageView r5 = r3.f4141a
            r6 = 0
            if (r5 == 0) goto L80
            Ca.a r0 = new Ca.a
            r1 = 1
            r0.<init>(r2, r1)
            r5.setOnClickListener(r0)
            android.widget.ImageView r5 = r3.f4146f
            if (r5 == 0) goto L7a
            com.apple.android.music.search2.j r0 = new com.apple.android.music.search2.j
            r0.<init>(r2, r3)
            r5.setOnClickListener(r0)
            android.widget.TextView r5 = r3.f4144d
            if (r5 == 0) goto L74
            bb.g r6 = new bb.g
            r0 = 1
            r6.<init>(r2, r0)
            r5.setOnClickListener(r6)
            android.widget.TextView r5 = r3.b()
            com.apple.android.music.search2.k r6 = new com.apple.android.music.search2.k
            r6.<init>(r2, r3)
            r5.setOnClickListener(r6)
            goto L86
        L74:
            java.lang.String r2 = "ctaButton"
            kotlin.jvm.internal.l.m(r2)
            throw r6
        L7a:
            java.lang.String r2 = "closeButton"
            kotlin.jvm.internal.l.m(r2)
            throw r6
        L80:
            java.lang.String r2 = "artworkImageView"
            kotlin.jvm.internal.l.m(r2)
            throw r6
        L86:
            r2.logImpressions(r4)
            return
    }

    public final void setImpressionLogger(N8.d r2) {
            r1 = this;
            r1.impressionLogger = r2
            java.util.Set r1 = r1.getMImpressionRecyclerViews()
            java.util.Iterator r1 = r1.iterator()
        La:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L1f
            if (r2 == 0) goto L1b
            java.lang.Object r0 = r1.next()
            androidx.recyclerview.widget.RecyclerView r0 = (androidx.recyclerview.widget.RecyclerView) r0
            r2.a(r0)
        L1b:
            r1.remove()
            goto La
        L1f:
            return
    }

    public final void setMSearchUpsell(com.apple.android.music.mediaapi.models.MediaEntity r1) {
            r0 = this;
            r0.mSearchUpsell = r1
            return
    }
}
