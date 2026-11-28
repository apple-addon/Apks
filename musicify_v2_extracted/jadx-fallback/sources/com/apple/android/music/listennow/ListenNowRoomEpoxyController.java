package com.apple.android.music.listennow;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u001a2\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001:\u0001\u001bB)\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJC\u0010\u0014\u001a\u00020\u00132\b\u0010\r\u001a\u0004\u0018\u00010\u00022(\u0010\u0012\u001a$\u0012\u0004\u0012\u00020\t\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u00100\u000f\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0014\u0010\u0015JC\u0010\u0016\u001a\u00020\u00132\b\u0010\r\u001a\u0004\u0018\u00010\u00022(\u0010\u0012\u001a$\u0012\u0004\u0012\u00020\t\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u00100\u000f\u0018\u00010\u000eH\u0014¢\u0006\u0004\b\u0016\u0010\u0015R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0017R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0018R\u0016\u0010\n\u001a\u0004\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0019¨\u0006\u001c"}, d2 = {"Lcom/apple/android/music/listennow/ListenNowRoomEpoxyController;", "Lcom/apple/android/music/room/epoxy/BaseMediaApiRoomEpoxyController;", "Lcom/apple/android/music/mediaapi/models/Recommendation;", "Landroid/content/Context;", "mCtx", "Lcom/apple/android/music/listennow/ListenNowRoomViewModel;", "viewModel", "Lya/k;", "mAccumulatorFactory", "", "pageTitle", "<init>", "(Landroid/content/Context;Lcom/apple/android/music/listennow/ListenNowRoomViewModel;Lya/k;Ljava/lang/String;)V", "reco", "", "", "Lcom/apple/android/music/utils/t0;", "Lcom/apple/android/music/mediaapi/models/SocialProfile;", "badgingMap", "", "buildPageContentModels", "(Lcom/apple/android/music/mediaapi/models/Recommendation;Ljava/util/Map;)V", "buildModels", "Landroid/content/Context;", "Lya/k;", "Ljava/lang/String;", "Companion", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ListenNowRoomEpoxyController extends com.apple.android.music.room.epoxy.BaseMediaApiRoomEpoxyController<com.apple.android.music.mediaapi.models.Recommendation> {
    public static final int $stable = 8;
    private static final java.lang.String BLANK_TITLE = " ";
    public static final com.apple.android.music.listennow.ListenNowRoomEpoxyController.a Companion = null;
    private static final java.lang.String TAG = "ListenNowRoomEpoxyController";
    private final ya.k mAccumulatorFactory;
    private final android.content.Context mCtx;
    private final java.lang.String pageTitle;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements com.airbnb.epoxy.AbstractC3245w.b {
        @Override // com.airbnb.epoxy.AbstractC3245w.b
        public final int b(int r1, int r2, int r3) {
                r0 = this;
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements com.airbnb.epoxy.b0<com.apple.android.music.C3604h0, com.airbnb.epoxy.AbstractC3235l.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.Recommendation f45124a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.C3492t0 f45125b;

        public c(com.apple.android.music.mediaapi.models.Recommendation r1, com.apple.android.music.common.C3492t0 r2) {
                r0 = this;
                r0.<init>()
                r0.f45124a = r1
                r0.f45125b = r2
                return
        }

        @Override // com.airbnb.epoxy.b0
        public final void onModelBound(com.airbnb.epoxy.AbstractC3245w r3, com.airbnb.epoxy.AbstractC3235l.a r4, int r5) {
                r2 = this;
                com.apple.android.music.h0 r3 = (com.apple.android.music.C3604h0) r3
                com.airbnb.epoxy.l$a r4 = (com.airbnb.epoxy.AbstractC3235l.a) r4
                r3 = 0
                if (r4 == 0) goto La
                androidx.databinding.ViewDataBinding r4 = r4.f37500a
                goto Lb
            La:
                r4 = r3
            Lb:
                boolean r5 = r4 instanceof p338q8.N6
                if (r5 == 0) goto L12
                q8.N6 r4 = (p338q8.N6) r4
                goto L13
            L12:
                r4 = r3
            L13:
                if (r4 == 0) goto L30
                com.apple.android.music.mediaapi.models.Recommendation r5 = r2.f45124a
                java.lang.Boolean r0 = r5.hasSeeAll()
                java.lang.Boolean r1 = java.lang.Boolean.TRUE
                boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
                if (r0 == 0) goto L2b
                com.apple.android.music.common.actionsheet.z r3 = new com.apple.android.music.common.actionsheet.z
                com.apple.android.music.common.t0 r2 = r2.f45125b
                r0 = 1
                r3.<init>(r2, r5, r0)
            L2b:
                com.apple.android.music.common.views.CustomTextView r2 = r4.f70644a0
                r2.setOnClickListener(r3)
            L30:
                return
        }
    }

    static {
            com.apple.android.music.listennow.ListenNowRoomEpoxyController$a r0 = new com.apple.android.music.listennow.ListenNowRoomEpoxyController$a
            r0.<init>()
            com.apple.android.music.listennow.ListenNowRoomEpoxyController.Companion = r0
            return
    }

    public ListenNowRoomEpoxyController(android.content.Context r2, com.apple.android.music.listennow.ListenNowRoomViewModel r3, ya.k r4, java.lang.String r5) {
            r1 = this;
            java.lang.String r0 = "mCtx"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "viewModel"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "mAccumulatorFactory"
            kotlin.jvm.internal.l.g(r4, r0)
            r1.<init>(r3, r4)
            r1.mCtx = r2
            r1.mAccumulatorFactory = r4
            r1.pageTitle = r5
            return
    }

    private final void buildPageContentModels(com.apple.android.music.mediaapi.models.Recommendation r18, java.util.Map<java.lang.String, ? extends java.util.List<com.apple.android.music.utils.C4175t0<java.lang.String, com.apple.android.music.mediaapi.models.SocialProfile>>> r19) {
            r17 = this;
            r0 = r17
            r1 = r18
            if (r1 == 0) goto Lfe
            java.util.Map r3 = r1.getRelationships()
            if (r3 == 0) goto Lfe
            java.lang.String r4 = "contents"
            java.lang.Object r3 = r3.get(r4)
            com.apple.android.music.mediaapi.models.internals.Relationship r3 = (com.apple.android.music.mediaapi.models.internals.Relationship) r3
            if (r3 == 0) goto Lfe
            com.apple.android.music.mediaapi.models.MediaEntity[] r3 = r3.getEntities()
            if (r3 == 0) goto Lfe
            com.apple.android.music.common.t0 r8 = new com.apple.android.music.common.t0
            android.content.Context r4 = r0.mCtx
            r5 = 0
            r8.<init>(r4, r5)
            r8.f41771W = r1
            int r11 = r3.length
            r4 = 0
            r12 = r4
            r13 = r12
        L2a:
            if (r12 >= r11) goto Lf9
            r6 = r3[r12]
            boolean r4 = r6 instanceof com.apple.android.music.mediaapi.models.Recommendation
            r10 = 0
            if (r4 == 0) goto Ld3
            r4 = r6
            com.apple.android.music.mediaapi.models.Recommendation r4 = (com.apple.android.music.mediaapi.models.Recommendation) r4
            java.lang.String r5 = r4.getDisplayKind()
            java.lang.String r7 = "MusicCoverGrid"
            boolean r5 = r7.equals(r5)
            if (r5 == 0) goto Lc3
            java.lang.String r5 = r4.getTitle()
            if (r5 != 0) goto L74
            com.apple.android.music.mediaapi.models.internals.Attributes r5 = r6.getAttributes()     // Catch: java.lang.Exception -> L72
            if (r5 == 0) goto L52
            java.lang.String r10 = r5.getNextUpdateDate()     // Catch: java.lang.Exception -> L72
        L52:
            int r5 = com.apple.android.music.utils.J.f51137b     // Catch: java.lang.Exception -> L72
            java.time.Instant r5 = java.time.Instant.parse(r10)     // Catch: java.lang.Exception -> L72
            java.util.Date r5 = java.util.Date.from(r5)     // Catch: java.lang.Exception -> L72
            kotlin.jvm.internal.l.d(r5)     // Catch: java.lang.Exception -> L72
            java.text.SimpleDateFormat r7 = new java.text.SimpleDateFormat     // Catch: java.lang.Exception -> L72
            android.content.Context r9 = r0.mCtx     // Catch: java.lang.Exception -> L72
            r10 = 2132018728(0x7f140628, float:1.967577E38)
            java.lang.String r9 = r9.getString(r10)     // Catch: java.lang.Exception -> L72
            r7.<init>(r9)     // Catch: java.lang.Exception -> L72
            java.lang.String r5 = r7.format(r5)     // Catch: java.lang.Exception -> L72
            goto L74
        L72:
            java.lang.String r5 = " "
        L74:
            com.apple.android.music.h0 r7 = new com.apple.android.music.h0
            r7.<init>()
            java.lang.String r9 = r1.getId()
            java.lang.String r10 = r6.getId()
            java.lang.String r14 = "recommendation:"
            java.lang.String r15 = ":relationship:"
            r16 = 1
            java.lang.String r2 = ":title"
            java.lang.String r2 = J3.C1344j.e(r14, r9, r15, r10, r2)
            r7.p(r2)
            r7.t()
            r7.l = r5
            r7.t()
            java.lang.Boolean r2 = r4.hasSeeAll()
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            boolean r2 = kotlin.jvm.internal.l.c(r2, r5)
            r7.t()
            r7.f43280x = r2
            com.apple.android.music.listennow.ListenNowRoomEpoxyController$b r2 = new com.apple.android.music.listennow.ListenNowRoomEpoxyController$b
            r2.<init>()
            r7.f37599h = r2
            com.apple.android.music.listennow.ListenNowRoomEpoxyController$c r2 = new com.apple.android.music.listennow.ListenNowRoomEpoxyController$c
            com.apple.android.music.mediaapi.models.Recommendation r6 = (com.apple.android.music.mediaapi.models.Recommendation) r6
            r2.<init>(r6, r8)
            r7.t()
            r7.f43279k = r2
            r0.add(r7)
            r9 = r19
            r0.buildPageContentModels(r4, r9)
            goto Lf5
        Lc3:
            r9 = r19
            r16 = 1
            r4.getDisplayKind()
            java.lang.Throwable r2 = new java.lang.Throwable
            r2.<init>()
            r2.fillInStackTrace()
            goto Lf5
        Ld3:
            r9 = r19
            r16 = 1
            ya.k r7 = r0.mAccumulatorFactory
            r7.getClass()
            java.lang.String r2 = "entity"
            kotlin.jvm.internal.l.g(r6, r2)
            Va.r r4 = new Va.r
            r5 = 1
            r4.<init>(r5, r6, r7, r8, r9, r10)
            java.lang.Object r2 = r4.invoke(r0)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 != 0) goto Lf5
            r13 = r16
        Lf5:
            int r12 = r12 + 1
            goto L2a
        Lf9:
            if (r13 == 0) goto Lfe
            r0.listenToMediaLibraryState()
        Lfe:
            return
    }

    public void buildModels(com.apple.android.music.mediaapi.models.Recommendation r2, java.util.Map<java.lang.String, ? extends java.util.List<com.apple.android.music.utils.C4175t0<java.lang.String, com.apple.android.music.mediaapi.models.SocialProfile>>> r3) {
            r1 = this;
            java.lang.String r0 = r1.pageTitle
            if (r0 == 0) goto L10
            boolean r0 = Gj.A.Q(r0)
            if (r0 == 0) goto Lb
            goto L10
        Lb:
            java.lang.String r0 = r1.pageTitle
            r1.buildTitleModel(r0)
        L10:
            r1.buildPageContentModels(r2, r3)
            return
    }

    @Override // com.airbnb.epoxy.Typed2EpoxyController
    public /* bridge */ /* synthetic */ void buildModels(java.lang.Object r1, java.util.Map<java.lang.String, ? extends java.util.List<? extends com.apple.android.music.utils.C4175t0<? extends java.lang.String, com.apple.android.music.mediaapi.models.SocialProfile>>> r2) {
            r0 = this;
            com.apple.android.music.mediaapi.models.Recommendation r1 = (com.apple.android.music.mediaapi.models.Recommendation) r1
            java.util.Map r2 = (java.util.Map) r2
            r0.buildModels(r1, r2)
            return
    }
}
