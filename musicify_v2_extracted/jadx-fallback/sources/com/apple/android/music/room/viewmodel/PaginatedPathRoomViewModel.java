package com.apple.android.music.room.viewmodel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 >2\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001:\u0001?B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\f0\u0007¢\u0006\u0004\b\r\u0010\u000bJ\u000f\u0010\u000e\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0011\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00100\u0007H\u0016¢\u0006\u0004\b\u0011\u0010\u000bJ\u001d\u0010\u0012\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00100\u0007H\u0016¢\u0006\u0004\b\u0012\u0010\u000bR$\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R.\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010\"\u001a\u00020!8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u0010)\u001a\u00020(8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b)\u0010+\"\u0004\b,\u0010-R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020\t0.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R \u00102\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\f018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u001b\u00109\u001a\u0002048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R)\u0010=\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0010018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b:\u00106\u001a\u0004\b;\u0010<¨\u0006@"}, d2 = {"Lcom/apple/android/music/room/viewmodel/PaginatedPathRoomViewModel;", "Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel;", "", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "Landroidx/lifecycle/H;", "Landroidx/paging/T;", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "loadInitial", "()Landroidx/lifecycle/H;", "", "getLoadedItemsResult", "onCleared", "()V", "Lcom/apple/android/music/common/T0;", "getLiveResult", "load", "", "path", "Ljava/lang/String;", "getPath", "()Ljava/lang/String;", "setPath", "(Ljava/lang/String;)V", "", "pathQueryParams", "Ljava/util/Map;", "getPathQueryParams", "()Ljava/util/Map;", "setPathQueryParams", "(Ljava/util/Map;)V", "", "paginationSize", "I", "getPaginationSize", "()I", "setPaginationSize", "(I)V", "", "isFromCanvasPage", "Z", "()Z", "setFromCanvasPage", "(Z)V", "", "mLoadedItems", "Ljava/util/List;", "Landroidx/lifecycle/MutableLiveData;", "mLoadedItemsResult", "Landroidx/lifecycle/MutableLiveData;", "Landroidx/paging/T$d;", "mPageConfig$delegate", "Lai/k;", "getMPageConfig", "()Landroidx/paging/T$d;", "mPageConfig", "mStatusResult$delegate", "getMStatusResult", "()Landroidx/lifecycle/MutableLiveData;", "mStatusResult", "Companion", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaginatedPathRoomViewModel extends com.apple.android.music.room.viewmodel.BaseMediaApiRoomViewModel<kotlin.Unit> {
    public static final int $stable = 8;
    public static final com.apple.android.music.room.viewmodel.PaginatedPathRoomViewModel.a Companion = null;
    public static final int DEFAULT_PAGINATION_SIZE = 10;
    private static final java.lang.String TAG = "PaginatedPathRoomViewModel";
    private boolean isFromCanvasPage;
    private final java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> mLoadedItems;
    private final androidx.lifecycle.MutableLiveData<java.util.List<com.apple.android.music.mediaapi.models.MediaEntity>> mLoadedItemsResult;
    private final p020ai.k mPageConfig$delegate;
    private final p020ai.k mStatusResult$delegate;
    private int paginationSize;
    private java.lang.String path;
    private java.util.Map<java.lang.String, java.lang.String> pathQueryParams;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    static {
            com.apple.android.music.room.viewmodel.PaginatedPathRoomViewModel$a r0 = new com.apple.android.music.room.viewmodel.PaginatedPathRoomViewModel$a
            r0.<init>()
            com.apple.android.music.room.viewmodel.PaginatedPathRoomViewModel.Companion = r0
            return
    }

    public PaginatedPathRoomViewModel(android.app.Application r2) {
            r1 = this;
            java.lang.String r0 = "application"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>(r2)
            java.util.Map r2 = C9.G.l()
            r1.pathQueryParams = r2
            r2 = 10
            r1.paginationSize = r2
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1.mLoadedItems = r2
            androidx.lifecycle.MutableLiveData r2 = new androidx.lifecycle.MutableLiveData
            r2.<init>()
            r1.mLoadedItemsResult = r2
            Fj.m r2 = new Fj.m
            r0 = 17
            r2.<init>(r1, r0)
            ai.t r2 = p020ai.l.b(r2)
            r1.mPageConfig$delegate = r2
            Qa.a r2 = new Qa.a
            r0 = 7
            r2.<init>(r0)
            ai.t r2 = p020ai.l.b(r2)
            r1.mStatusResult$delegate = r2
            return
    }

    public static /* synthetic */ androidx.paging.T.d b(com.apple.android.music.room.viewmodel.PaginatedPathRoomViewModel r0) {
            androidx.paging.T$d r0 = mPageConfig_delegate$lambda$0(r0)
            return r0
    }

    public static /* synthetic */ androidx.lifecycle.MutableLiveData c() {
            androidx.lifecycle.MutableLiveData r0 = mStatusResult_delegate$lambda$1()
            return r0
    }

    public static /* synthetic */ java.util.List d(com.apple.android.music.room.viewmodel.PaginatedPathRoomViewModel r0, java.util.List r1) {
            java.util.List r0 = loadInitial$lambda$2(r0, r1)
            return r0
    }

    private final androidx.paging.T.d getMPageConfig() {
            r0 = this;
            ai.k r0 = r0.mPageConfig$delegate
            java.lang.Object r0 = r0.getValue()
            androidx.paging.T$d r0 = (androidx.paging.T.d) r0
            return r0
    }

    private final androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<kotlin.Unit>> getMStatusResult() {
            r0 = this;
            ai.k r0 = r0.mStatusResult$delegate
            java.lang.Object r0 = r0.getValue()
            androidx.lifecycle.MutableLiveData r0 = (androidx.lifecycle.MutableLiveData) r0
            return r0
    }

    private static final java.util.List loadInitial$lambda$2(com.apple.android.music.room.viewmodel.PaginatedPathRoomViewModel r2, java.util.List r3) {
            java.lang.String r0 = "loadedPage"
            kotlin.jvm.internal.l.g(r3, r0)
            r0 = r3
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto L33
            r3.size()
            java.lang.Object r1 = p042bi.v.d0(r3)
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            if (r1 == 0) goto L1c
            r1.getTitle()
        L1c:
            java.lang.Object r1 = p042bi.v.m0(r3)
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            if (r1 == 0) goto L27
            r1.getTitle()
        L27:
            java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r1 = r2.mLoadedItems
            r1.addAll(r0)
            androidx.lifecycle.MutableLiveData<java.util.List<com.apple.android.music.mediaapi.models.MediaEntity>> r0 = r2.mLoadedItemsResult
            java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r2 = r2.mLoadedItems
            r0.postValue(r2)
        L33:
            return r3
    }

    private static final androidx.paging.T.d mPageConfig_delegate$lambda$0(com.apple.android.music.room.viewmodel.PaginatedPathRoomViewModel r2) {
            androidx.paging.T$d$a r0 = new androidx.paging.T$d$a
            r0.<init>()
            r1 = 0
            r0.f32621d = r1
            int r2 = r2.paginationSize
            r0.b(r2)
            androidx.paging.T$d r2 = r0.a()
            return r2
    }

    private static final androidx.lifecycle.MutableLiveData mStatusResult_delegate$lambda$1() {
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            return r0
    }

    @Override // com.apple.android.music.room.viewmodel.BaseMediaApiRoomViewModel
    public androidx.lifecycle.H<com.apple.android.music.common.T0<kotlin.Unit>> getLiveResult() {
            r0 = this;
            androidx.lifecycle.MutableLiveData r0 = r0.getMStatusResult()
            return r0
    }

    public final androidx.lifecycle.H<java.util.List<com.apple.android.music.mediaapi.models.MediaEntity>> getLoadedItemsResult() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.util.List<com.apple.android.music.mediaapi.models.MediaEntity>> r0 = r0.mLoadedItemsResult
            return r0
    }

    public final int getPaginationSize() {
            r0 = this;
            int r0 = r0.paginationSize
            return r0
    }

    public final java.lang.String getPath() {
            r0 = this;
            java.lang.String r0 = r0.path
            return r0
    }

    public final java.util.Map<java.lang.String, java.lang.String> getPathQueryParams() {
            r0 = this;
            java.util.Map<java.lang.String, java.lang.String> r0 = r0.pathQueryParams
            return r0
    }

    public final boolean isFromCanvasPage() {
            r0 = this;
            boolean r0 = r0.isFromCanvasPage
            return r0
    }

    @Override // com.apple.android.music.room.viewmodel.BaseMediaApiRoomViewModel
    public androidx.lifecycle.H<com.apple.android.music.common.T0<kotlin.Unit>> load() {
            r0 = this;
            androidx.lifecycle.H r0 = r0.getLiveResult()
            return r0
    }

    public final androidx.lifecycle.H<androidx.paging.T<com.apple.android.music.mediaapi.models.MediaEntity>> loadInitial() {
            r11 = this;
            java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r0 = r11.mLoadedItems
            r0.clear()
            androidx.lifecycle.MutableLiveData<java.util.List<com.apple.android.music.mediaapi.models.MediaEntity>> r0 = r11.mLoadedItemsResult
            java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r1 = r11.mLoadedItems
            r0.postValue(r1)
            xa.a r2 = new xa.a
            java.lang.String r3 = r11.path
            java.util.Map<java.lang.String, java.lang.String> r4 = r11.pathQueryParams
            androidx.lifecycle.MutableLiveData r5 = r11.getMStatusResult()
            u3.a r6 = androidx.lifecycle.c0.a(r11)
            boolean r7 = r11.isFromCanvasPage
            r2.<init>(r3, r4, r5, r6, r7)
            U5.e r0 = new U5.e
            r1 = 11
            r0.<init>(r11, r1)
            J4.Y r1 = new J4.Y
            r3 = 2
            r1.<init>(r0, r3)
            androidx.paging.j r0 = new androidx.paging.j
            r0.<init>(r2, r1)
            androidx.paging.T$d r6 = r11.getMPageConfig()
            java.lang.String r11 = "config"
            kotlin.jvm.internal.l.g(r6, r11)
            Nj.k0 r4 = Nj.C1708k0.f13636a
            r.b r11 = p349r.c.f74651e
            Nj.C r10 = Ei.N.d(r11)
            T4.x0 r8 = new T4.x0
            androidx.paging.i r11 = new androidx.paging.i
            r11.<init>(r10, r0)
            r8.<init>(r10, r11)
            androidx.paging.LivePagedList r3 = new androidx.paging.LivePagedList
            r.a r11 = p349r.c.f74650d
            Nj.C r9 = Ei.N.d(r11)
            r5 = 0
            r7 = 0
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
            return r3
    }

    @Override // androidx.lifecycle.b0
    public void onCleared() {
            r1 = this;
            java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r0 = r1.mLoadedItems
            r0.clear()
            androidx.lifecycle.MutableLiveData<java.util.List<com.apple.android.music.mediaapi.models.MediaEntity>> r0 = r1.mLoadedItemsResult
            java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r1 = r1.mLoadedItems
            r0.postValue(r1)
            return
    }

    public final void setFromCanvasPage(boolean r1) {
            r0 = this;
            r0.isFromCanvasPage = r1
            return
    }

    public final void setPaginationSize(int r1) {
            r0 = this;
            r0.paginationSize = r1
            return
    }

    public final void setPath(java.lang.String r1) {
            r0 = this;
            r0.path = r1
            return
    }

    public final void setPathQueryParams(java.util.Map<java.lang.String, java.lang.String> r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.pathQueryParams = r2
            return
    }
}
