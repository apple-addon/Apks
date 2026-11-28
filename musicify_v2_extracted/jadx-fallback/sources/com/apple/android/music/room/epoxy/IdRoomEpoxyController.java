package com.apple.android.music.room.epoxy;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u00002\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\u0001B)\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJI\u0010\u0015\u001a\u00020\u00142\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022(\u0010\u0013\u001a$\u0012\u0004\u0012\u00020\n\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00110\u0010\u0018\u00010\u000fH\u0014¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0017R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0018R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0019R\u0016\u0010\u001b\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/apple/android/music/room/epoxy/IdRoomEpoxyController;", "Lcom/apple/android/music/room/epoxy/BaseMediaApiRoomEpoxyController;", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "Landroid/content/Context;", "mCtx", "Lcom/apple/android/music/room/viewmodel/IdRoomViewModel;", "viewModel", "Lya/t;", "mAccumulatorFactory", "", "pageTitle", "<init>", "(Landroid/content/Context;Lcom/apple/android/music/room/viewmodel/IdRoomViewModel;Lya/t;Ljava/lang/String;)V", "entities", "", "", "Lcom/apple/android/music/utils/t0;", "Lcom/apple/android/music/mediaapi/models/SocialProfile;", "badgingMap", "", "buildModels", "([Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;)V", "Landroid/content/Context;", "Lya/t;", "Ljava/lang/String;", "", "mModelIndex", "I", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class IdRoomEpoxyController extends com.apple.android.music.room.epoxy.BaseMediaApiRoomEpoxyController<com.apple.android.music.mediaapi.models.MediaEntity[]> {
    public static final int $stable = 8;
    private final ya.t mAccumulatorFactory;
    private final android.content.Context mCtx;
    private int mModelIndex;
    private final java.lang.String pageTitle;

    public IdRoomEpoxyController(android.content.Context r2, com.apple.android.music.room.viewmodel.IdRoomViewModel r3, ya.t r4, java.lang.String r5) {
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
            r0 = 1
            com.apple.android.music.common.t0 r4 = new com.apple.android.music.common.t0
            android.content.Context r1 = r13.mCtx
            p7.a r2 = new p7.a
            r3 = 0
            r2.<init>(r14, r3, r3)
            r4.<init>(r1, r2)
            r9 = 0
            r13.mModelIndex = r9
            java.lang.String r1 = r13.pageTitle
            if (r1 == 0) goto L26
            boolean r1 = Gj.A.Q(r1)
            if (r1 == 0) goto L1c
            goto L26
        L1c:
            java.lang.String r1 = r13.pageTitle
            r13.buildTitleModel(r1)
            int r1 = r13.mModelIndex
            int r1 = r1 + r0
            r13.mModelIndex = r1
        L26:
            ya.t r1 = r13.mAccumulatorFactory
            int r2 = r13.getModelCountBuiltSoFar()
            r1.f85155i = r2
            if (r14 == 0) goto L98
            int r10 = r14.length
            r11 = r9
            r12 = r11
        L33:
            if (r11 >= r10) goto L97
            r3 = r14[r11]
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r3.getAttributes()
            if (r1 == 0) goto L93
            com.airbnb.epoxy.s r1 = r13.getAdapter()
            int r1 = r1.l
            int r2 = r13.mModelIndex
            if (r1 <= r2) goto L49
            r1 = r0
            goto L4a
        L49:
            r1 = r9
        L4a:
            ya.t r2 = r13.mAccumulatorFactory
            int r5 = r13.getSpanCount()
            if (r5 == r0) goto L65
            if (r1 != 0) goto L55
            goto L65
        L55:
            androidx.recyclerview.widget.GridLayoutManager$c r1 = r13.getSpanSizeLookup()
            int r5 = r13.mModelIndex
            int r6 = r13.getSpanCount()
            int r1 = r1.d(r5, r6)
        L63:
            r7 = r1
            goto L68
        L65:
            int r1 = r13.mModelIndex
            goto L63
        L68:
            com.apple.android.music.room.viewmodel.BaseMediaApiRoomViewModel r1 = r13.getMViewModel()
            boolean r8 = r1.isAddMusicMode()
            r2.getClass()
            J9.a r1 = r2.f85185m
            if (r1 == 0) goto L79
            r4.f41695b = r1
        L79:
            ya.m r1 = new ya.m
            r6 = 0
            r5 = r15
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            java.lang.Object r15 = r1.invoke(r13)
            java.lang.Boolean r15 = (java.lang.Boolean) r15
            boolean r15 = r15.booleanValue()
            if (r15 != 0) goto L8d
            r12 = r0
        L8d:
            int r15 = r13.mModelIndex
            int r15 = r15 + r0
            r13.mModelIndex = r15
            goto L94
        L93:
            r5 = r15
        L94:
            int r11 = r11 + r0
            r15 = r5
            goto L33
        L97:
            r9 = r12
        L98:
            if (r9 == 0) goto L9d
            r13.listenToMediaLibraryState()
        L9d:
            return
    }
}
