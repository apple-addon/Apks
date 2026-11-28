package com.apple.android.music.room.epoxy;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u00002\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\u0001B)\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJI\u0010\u0015\u001a\u00020\u00142\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022(\u0010\u0013\u001a$\u0012\u0004\u0012\u00020\n\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00110\u0010\u0018\u00010\u000fH\u0014¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0017R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0018R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0019R\u0016\u0010\u001b\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/apple/android/music/room/epoxy/PathRoomEpoxyController;", "Lcom/apple/android/music/room/epoxy/BaseMediaApiRoomEpoxyController;", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "Landroid/content/Context;", "mCtx", "Lcom/apple/android/music/room/viewmodel/PathRoomViewModel;", "viewModel", "Lya/t;", "mAccumulatorFactory", "", "pageTitle", "<init>", "(Landroid/content/Context;Lcom/apple/android/music/room/viewmodel/PathRoomViewModel;Lya/t;Ljava/lang/String;)V", "entities", "", "", "Lcom/apple/android/music/utils/t0;", "Lcom/apple/android/music/mediaapi/models/SocialProfile;", "badgingMap", "", "buildModels", "([Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;)V", "Landroid/content/Context;", "Lya/t;", "Ljava/lang/String;", "", "mModelIndex", "I", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PathRoomEpoxyController extends com.apple.android.music.room.epoxy.BaseMediaApiRoomEpoxyController<com.apple.android.music.mediaapi.models.MediaEntity[]> {
    public static final int $stable = 8;
    private final ya.t mAccumulatorFactory;
    private final android.content.Context mCtx;
    private int mModelIndex;
    private final java.lang.String pageTitle;

    public PathRoomEpoxyController(android.content.Context r2, com.apple.android.music.room.viewmodel.PathRoomViewModel r3, ya.t r4, java.lang.String r5) {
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

    @Override // com.airbnb.epoxy.Typed2EpoxyController
    public /* bridge */ /* synthetic */ void buildModels(java.lang.Object r1, java.util.Map<java.lang.String, ? extends java.util.List<? extends com.apple.android.music.utils.C4175t0<? extends java.lang.String, com.apple.android.music.mediaapi.models.SocialProfile>>> r2) {
            r0 = this;
            com.apple.android.music.mediaapi.models.MediaEntity[] r1 = (com.apple.android.music.mediaapi.models.MediaEntity[]) r1
            java.util.Map r2 = (java.util.Map) r2
            r0.buildModels(r1, r2)
            return
    }

    public void buildModels(com.apple.android.music.mediaapi.models.MediaEntity[] r14, java.util.Map<java.lang.String, ? extends java.util.List<com.apple.android.music.utils.C4175t0<java.lang.String, com.apple.android.music.mediaapi.models.SocialProfile>>> r15) {
            r13 = this;
            com.apple.android.music.common.t0 r3 = new com.apple.android.music.common.t0
            android.content.Context r0 = r13.mCtx
            p7.a r1 = new p7.a
            r2 = 0
            r1.<init>(r14, r2, r2)
            r3.<init>(r0, r1)
            r8 = 0
            r13.mModelIndex = r8
            java.lang.String r0 = r13.pageTitle
            r9 = 1
            if (r0 == 0) goto L26
            boolean r0 = Gj.A.Q(r0)
            if (r0 == 0) goto L1c
            goto L26
        L1c:
            java.lang.String r0 = r13.pageTitle
            r13.buildTitleModel(r0)
            int r0 = r13.mModelIndex
            int r0 = r0 + r9
            r13.mModelIndex = r0
        L26:
            ya.t r0 = r13.mAccumulatorFactory
            int r1 = r13.getModelCountBuiltSoFar()
            r0.f85155i = r1
            if (r14 == 0) goto La0
            int r10 = r14.length
            r11 = r8
            r12 = r11
        L33:
            if (r11 >= r10) goto L9f
            r2 = r14[r11]
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r2.getAttributes()
            if (r0 == 0) goto L9a
            com.airbnb.epoxy.s r0 = r13.getAdapter()
            int r0 = r0.l
            int r1 = r13.mModelIndex
            if (r0 <= r1) goto L49
            r0 = r9
            goto L4a
        L49:
            r0 = r8
        L4a:
            ya.t r1 = r13.mAccumulatorFactory
            int r4 = r13.getSpanCount()
            if (r4 == r9) goto L65
            if (r0 != 0) goto L55
            goto L65
        L55:
            androidx.recyclerview.widget.GridLayoutManager$c r0 = r13.getSpanSizeLookup()
            int r4 = r13.mModelIndex
            int r5 = r13.getSpanCount()
            int r0 = r0.d(r4, r5)
        L63:
            r6 = r0
            goto L68
        L65:
            int r0 = r13.mModelIndex
            goto L63
        L68:
            com.apple.android.music.room.viewmodel.BaseMediaApiRoomViewModel r0 = r13.getMViewModel()
            boolean r7 = r0.isAddMusicMode()
            com.apple.android.music.room.viewmodel.BaseMediaApiRoomViewModel r0 = r13.getMViewModel()
            java.lang.String r5 = r0.getRecommendationId()
            r1.getClass()
            J9.a r0 = r1.f85185m
            if (r0 == 0) goto L81
            r3.f41695b = r0
        L81:
            ya.m r0 = new ya.m
            r4 = r15
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            java.lang.Object r15 = r0.invoke(r13)
            java.lang.Boolean r15 = (java.lang.Boolean) r15
            boolean r15 = r15.booleanValue()
            if (r15 != 0) goto L94
            r12 = r9
        L94:
            int r15 = r13.mModelIndex
            int r15 = r15 + r9
            r13.mModelIndex = r15
            goto L9b
        L9a:
            r4 = r15
        L9b:
            int r11 = r11 + 1
            r15 = r4
            goto L33
        L9f:
            r8 = r12
        La0:
            if (r8 == 0) goto La5
            r13.listenToMediaLibraryState()
        La5:
            return
    }
}
