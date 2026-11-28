package com.apple.android.music.room;

import com.apple.android.music.model.BaseResponse;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public abstract class BaseRoomViewModel<T extends com.apple.android.music.model.BaseResponse> extends com.apple.android.music.common.StoreResponseViewModel<com.apple.android.music.common.w0> {
    private static final java.lang.String BUNDLE_RECYCLER_LAYOUT = null;
    private java.util.Map<java.lang.String, T> additionalRequests;
    private java.util.List<com.apple.android.music.model.CollectionItemView> cache;
    public com.apple.android.music.common.w0 dataSource;
    protected boolean isFromCache;
    private boolean isNextPageUrlInitialized;
    private java.util.List<java.lang.String> itemIds;
    private final android.os.Bundle mInstanceState;
    private boolean mIsHomogeneous;
    private com.apple.android.music.model.MetricsBase metrics;
    private java.lang.String nextPageUrl;
    T response;
    private java.util.List<com.apple.android.music.model.CollectionItemView> results;
    private java.lang.String roomUrl;
    private java.lang.String title;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements Dh.e<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.room.BaseRoomViewModel f48571a;

        public a(com.apple.android.music.room.BaseRoomViewModel r1) {
                r0 = this;
                r0.<init>()
                r0.f48571a = r1
                return
        }

        @Override // Dh.e
        public final void accept(java.lang.Object r1) throws java.lang.Throwable {
                r0 = this;
                com.apple.android.music.model.BaseResponse r1 = (com.apple.android.music.model.BaseResponse) r1
                com.apple.android.music.room.BaseRoomViewModel r0 = r0.f48571a
                com.apple.android.music.room.BaseRoomViewModel.e(r0, r1)
                com.apple.android.music.room.BaseRoomViewModel.d(r0, r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements Dh.e<java.util.Map<java.lang.String, com.apple.android.music.model.CollectionItemView>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.util.List f48572a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.room.BaseRoomViewModel f48573b;

        public b(com.apple.android.music.room.BaseRoomViewModel r1, java.util.List r2) {
                r0 = this;
                r0.<init>()
                r0.f48573b = r1
                r0.f48572a = r2
                return
        }

        @Override // Dh.e
        public final void accept(java.util.Map<java.lang.String, com.apple.android.music.model.CollectionItemView> r4) throws java.lang.Throwable {
                r3 = this;
                java.util.Map r4 = (java.util.Map) r4
                java.util.ArrayList r0 = new java.util.ArrayList
                java.util.List r1 = r3.f48572a
                int r2 = r1.size()
                r0.<init>(r2)
                java.util.Iterator r1 = r1.iterator()
            L11:
                boolean r2 = r1.hasNext()
                if (r2 == 0) goto L29
                java.lang.Object r2 = r1.next()
                java.lang.String r2 = (java.lang.String) r2
                java.lang.Object r2 = r4.get(r2)
                com.apple.android.music.model.CollectionItemView r2 = (com.apple.android.music.model.CollectionItemView) r2
                if (r2 == 0) goto L11
                r0.add(r2)
                goto L11
            L29:
                com.apple.android.music.room.BaseRoomViewModel r3 = r3.f48573b
                com.apple.android.music.room.BaseRoomViewModel.f(r3, r0)
                com.apple.android.music.common.w0 r4 = com.apple.android.music.room.BaseRoomViewModel.c(r3, r0)
                com.apple.android.music.room.BaseRoomViewModel.g(r3, r4)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c extends com.apple.android.music.common.w0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public java.util.List<com.apple.android.music.model.CollectionItemView> f48574c;

        @Override // com.apple.android.music.common.w0, com.apple.android.music.L1
        public final int f(int r1) {
                r0 = this;
                com.apple.android.music.model.CollectionItemView r0 = r0.getItemAtIndex(r1)
                int r0 = r0.getContentType()
                r1 = 1
                if (r0 == r1) goto Lf
                r0 = 2131559319(0x7f0d0397, float:1.8743979E38)
                return r0
            Lf:
                r0 = 2131560253(0x7f0d073d, float:1.8745873E38)
                return r0
        }

        @Override // com.apple.android.music.common.w0
        public final java.util.List<java.lang.String> getContentIds() {
                r2 = this;
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                java.util.List<com.apple.android.music.model.CollectionItemView> r2 = r2.f48574c
                java.util.Iterator r2 = r2.iterator()
            Lb:
                boolean r1 = r2.hasNext()
                if (r1 == 0) goto L1f
                java.lang.Object r1 = r2.next()
                com.apple.android.music.model.CollectionItemView r1 = (com.apple.android.music.model.CollectionItemView) r1
                java.lang.String r1 = r1.getId()
                r0.add(r1)
                goto Lb
            L1f:
                return r0
        }

        @Override // com.apple.android.music.common.w0, Z6.f
        public final com.apple.android.music.model.CollectionItemView getItemAtIndex(int r1) {
                r0 = this;
                java.util.List<com.apple.android.music.model.CollectionItemView> r0 = r0.f48574c
                java.lang.Object r0 = r0.get(r1)
                com.apple.android.music.model.CollectionItemView r0 = (com.apple.android.music.model.CollectionItemView) r0
                return r0
        }

        @Override // com.apple.android.music.common.w0, Z6.f
        public final int getItemCount() {
                r0 = this;
                java.util.List<com.apple.android.music.model.CollectionItemView> r0 = r0.f48574c
                int r0 = r0.size()
                return r0
        }
    }

    static {
            java.lang.Class<com.apple.android.music.room.BaseRoomViewModel> r0 = com.apple.android.music.room.BaseRoomViewModel.class
            java.lang.String r0 = r0.getName()
            java.lang.String r1 = ".BUNDLE_RECYCLER_LAYOUT"
            java.lang.String r0 = r0.concat(r1)
            com.apple.android.music.room.BaseRoomViewModel.BUNDLE_RECYCLER_LAYOUT = r0
            return
    }

    public BaseRoomViewModel(com.apple.android.music.figarometrics.events.PageRenderEvent r2) {
            r1 = this;
            r1.<init>(r2)
            android.os.Bundle r2 = new android.os.Bundle
            r2.<init>()
            r1.mInstanceState = r2
            r2 = 0
            r1.isFromCache = r2
            r0 = 1
            r1.mIsHomogeneous = r0
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r1.additionalRequests = r0
            r1.isNextPageUrlInitialized = r2
            return
    }

    private boolean areContentsHomogeneous(com.apple.android.music.common.w0 r5) {
            r4 = this;
            int r4 = r5.getItemCount()
            r0 = 0
            r1 = r0
            r2 = r1
        L7:
            if (r1 >= r4) goto L1e
            com.apple.android.music.model.CollectionItemView r3 = r5.getItemAtIndex(r1)
            if (r2 != 0) goto L14
            int r2 = r3.getContentType()
            goto L1b
        L14:
            int r3 = r3.getContentType()
            if (r2 == r3) goto L1b
            return r0
        L1b:
            int r1 = r1 + 1
            goto L7
        L1e:
            r4 = 1
            return r4
    }

    public static /* synthetic */ void b(com.apple.android.music.room.BaseRoomViewModel r0, java.lang.Throwable r1) {
            r0.lambda$loadRoomData$0(r1)
            return
    }

    public static /* bridge */ /* synthetic */ com.apple.android.music.common.w0 c(com.apple.android.music.room.BaseRoomViewModel r0, java.util.ArrayList r1) {
            com.apple.android.music.common.w0 r0 = r0.getPageSectionDataSource(r1)
            return r0
    }

    public static final boolean canLaunchFragment(android.os.Bundle r2) {
            java.lang.String r0 = extractUrlFromBundle(r2)
            r1 = 1
            if (r0 == 0) goto L8
            return r1
        L8:
            java.util.List r0 = extractItemIds(r2)
            if (r0 == 0) goto L15
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L15
            return r1
        L15:
            java.util.List r2 = extractCache(r2)
            if (r2 == 0) goto L1c
            return r1
        L1c:
            r2 = 0
            return r2
    }

    public static /* bridge */ /* synthetic */ void d(com.apple.android.music.room.BaseRoomViewModel r0, com.apple.android.music.model.BaseResponse r1) {
            r0.onResponse(r1)
            return
    }

    public static /* bridge */ /* synthetic */ void e(com.apple.android.music.room.BaseRoomViewModel r0, com.apple.android.music.model.BaseResponse r1) {
            r0.setResponse(r1)
            return
    }

    private static java.util.List<com.apple.android.music.model.CollectionItemView> extractCache(android.os.Bundle r1) {
            java.lang.String r0 = "cachedLockupResults"
            java.io.Serializable r1 = r1.getSerializable(r0)
            java.util.List r1 = (java.util.List) r1
            return r1
    }

    private static java.util.List<java.lang.String> extractItemIds(android.os.Bundle r1) {
            java.lang.String r0 = "arrayListOfIds"
            java.io.Serializable r1 = r1.getSerializable(r0)
            java.util.List r1 = (java.util.List) r1
            return r1
    }

    private static java.lang.String extractUrlFromBundle(android.os.Bundle r1) {
            java.lang.String r0 = "url"
            java.lang.String r1 = r1.getString(r0)
            java.lang.String r1 = processRoomUrl(r1)
            return r1
    }

    public static /* bridge */ /* synthetic */ void f(com.apple.android.music.room.BaseRoomViewModel r0, java.util.ArrayList r1) {
            r0.setResults(r1)
            return
    }

    public static /* bridge */ /* synthetic */ void g(com.apple.android.music.room.BaseRoomViewModel r1, com.apple.android.music.common.w0 r2) {
            r0 = 1
            r1.showPage(r2, r0)
            return
    }

    private java.util.Collection<T> getAllAdditionalRequests() {
            r0 = this;
            java.util.Map<java.lang.String, T extends com.apple.android.music.model.BaseResponse> r0 = r0.additionalRequests
            java.util.Collection r0 = r0.values()
            return r0
    }

    private com.apple.android.music.common.w0 getPageSectionDataSource(java.util.List<com.apple.android.music.model.CollectionItemView> r1) {
            r0 = this;
            com.apple.android.music.room.BaseRoomViewModel$c r0 = new com.apple.android.music.room.BaseRoomViewModel$c
            r0.<init>()
            r0.f48574c = r1
            return r0
    }

    private T getResponse() {
            r0 = this;
            T extends com.apple.android.music.model.BaseResponse r0 = r0.response
            return r0
    }

    private java.util.List<com.apple.android.music.model.CollectionItemView> getResults() {
            r0 = this;
            java.util.List<com.apple.android.music.model.CollectionItemView> r0 = r0.results
            return r0
    }

    private /* synthetic */ void lambda$loadRoomData$0(java.lang.Throwable r4) throws java.lang.Throwable {
            r3 = this;
            java.util.List<com.apple.android.music.model.CollectionItemView> r0 = r3.cache
            if (r0 == 0) goto L8
            r3.loadRoomData(r0)
            return
        L8:
            androidx.lifecycle.MutableLiveData r3 = r3.getPageResponse()
            com.apple.android.music.common.T0 r0 = new com.apple.android.music.common.T0
            com.apple.android.music.common.U0 r1 = com.apple.android.music.common.U0.FAIL
            r2 = 0
            r0.<init>(r1, r2, r4)
            r3.postValue(r0)
            return
    }

    private void loadRoomData(java.lang.String r6) {
            r5 = this;
            com.apple.android.music.model.BaseResponse r0 = r5.getResponse()
            if (r0 != 0) goto L7f
            r0 = 1
            r5.showLoader(r0)
            android.net.Uri r6 = android.net.Uri.parse(r6)
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            java.util.Set r1 = r6.getQueryParameterNames()
            java.util.Iterator r1 = r1.iterator()
        L1b:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L2f
            java.lang.Object r2 = r1.next()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r3 = r6.getQueryParameter(r2)
            r0.put(r2, r3)
            goto L1b
        L2f:
            android.net.Uri$Builder r1 = new android.net.Uri$Builder
            r1.<init>()
            java.lang.String r2 = r6.getScheme()
            android.net.Uri$Builder r1 = r1.scheme(r2)
            java.lang.String r2 = r6.getAuthority()
            android.net.Uri$Builder r1 = r1.authority(r2)
            java.lang.String r6 = r6.getPath()
            android.net.Uri$Builder r6 = r1.path(r6)
            android.net.Uri r6 = r6.build()
            Ah.a r1 = r5.getCompositeDisposable()
            java.lang.String r6 = r6.toString()
            r2 = 0
            java.lang.Class r3 = r5.getResponseType()
            Mh.m r6 = p224kb.C5252f.a(r6, r0, r2, r3)
            com.apple.android.music.room.BaseRoomViewModel$a r0 = new com.apple.android.music.room.BaseRoomViewModel$a
            r0.<init>(r5)
            com.apple.android.music.common.D0 r2 = new com.apple.android.music.common.D0
            r2.<init>()
            J4.o3 r3 = new J4.o3
            r4 = 3
            r3.<init>(r5, r4)
            r2.f40435a = r3
            com.apple.android.music.common.D0$a r5 = r2.a()
            Hh.f r5 = r6.j(r0, r5)
            r1.c(r5)
            return
        L7f:
            r5.onResponse(r0)
            return
    }

    private void loadRoomData(java.util.List<com.apple.android.music.model.CollectionItemView> r2) {
            r1 = this;
            r0 = 1
            r1.showLoader(r0)
            com.apple.android.music.common.w0 r2 = r1.getPageSectionDataSource(r2)
            r1.showPage(r2, r0)
            return
    }

    private void loadRoomDataByIds(java.util.List<java.lang.String> r4) {
            r3 = this;
            java.util.List r0 = r3.getResults()
            r1 = 1
            if (r0 != 0) goto L28
            r3.showLoader(r1)
            Mh.a r0 = p224kb.l.b(r4)
            Ah.a r1 = r3.getCompositeDisposable()
            com.apple.android.music.room.BaseRoomViewModel$b r2 = new com.apple.android.music.room.BaseRoomViewModel$b
            r2.<init>(r3, r4)
            com.apple.android.music.common.D0 r3 = new com.apple.android.music.common.D0
            r3.<init>()
            com.apple.android.music.common.D0$a r3 = r3.a()
            Hh.f r3 = r0.j(r2, r3)
            r1.c(r3)
            return
        L28:
            com.apple.android.music.common.w0 r4 = r3.getPageSectionDataSource(r0)
            r3.showPage(r4, r1)
            return
    }

    private void onResponse(T r3) {
            r2 = this;
            r2.onResponseLoaded(r3)
            com.apple.android.music.common.w0 r3 = r2.getPageSectionDataSource(r3)
            java.util.List r0 = r3.getContentIds()
            int r0 = r0.size()
            r1 = 0
            if (r0 != 0) goto L4a
            int r0 = r3.getItemCount()
            if (r0 != 0) goto L4a
            java.util.List<java.lang.String> r0 = r2.itemIds
            if (r0 == 0) goto L3e
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L3e
            java.util.List<com.apple.android.music.model.CollectionItemView> r3 = r2.cache
            if (r3 == 0) goto L38
            int r3 = r3.size()
            java.util.List<java.lang.String> r0 = r2.itemIds
            int r0 = r0.size()
            if (r3 != r0) goto L38
            java.util.List<com.apple.android.music.model.CollectionItemView> r3 = r2.cache
            r2.loadRoomData(r3)
            return
        L38:
            java.util.List<java.lang.String> r3 = r2.itemIds
            r2.loadRoomDataByIds(r3)
            return
        L3e:
            java.util.List<com.apple.android.music.model.CollectionItemView> r0 = r2.cache
            if (r0 == 0) goto L46
            r2.loadRoomData(r0)
            return
        L46:
            r2.showPage(r3, r1)
            return
        L4a:
            r2.showPage(r3, r1)
            return
    }

    private static java.lang.String processRoomUrl(java.lang.String r0) {
            return r0
    }

    private void setResponse(T r1) {
            r0 = this;
            r0.response = r1
            return
    }

    private void setResults(java.util.List<com.apple.android.music.model.CollectionItemView> r1) {
            r0 = this;
            r0.results = r1
            return
    }

    private void showLoader(boolean r3) {
            r2 = this;
            if (r3 == 0) goto L11
            androidx.lifecycle.MutableLiveData r2 = r2.getPageResponse()
            com.apple.android.music.common.T0 r3 = new com.apple.android.music.common.T0
            com.apple.android.music.common.U0 r0 = com.apple.android.music.common.U0.LOADING
            r1 = 0
            r3.<init>(r0, r1, r1)
            r2.postValue(r3)
        L11:
            return
    }

    private void showPage(com.apple.android.music.common.w0 r2, boolean r3) {
            r1 = this;
            r1.dataSource = r2
            r1.isFromCache = r3
            boolean r3 = r1.areContentsHomogeneous(r2)
            r1.mIsHomogeneous = r3
            java.util.Collection r3 = r1.getAllAdditionalRequests()
            java.util.Iterator r3 = r3.iterator()
        L12:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L22
            java.lang.Object r0 = r3.next()
            com.apple.android.music.model.BaseResponse r0 = (com.apple.android.music.model.BaseResponse) r0
            r1.updateDataSourceWithNextPageData(r0)
            goto L12
        L22:
            r1.notifyPageChanged(r2)
            return
    }

    public void extractFromBundle(android.os.Bundle r3) {
            r2 = this;
            if (r3 == 0) goto L29
            java.lang.String r0 = "url"
            java.lang.String r0 = r3.getString(r0)
            java.lang.String r0 = processRoomUrl(r0)
            java.lang.String r1 = r2.getRoomUrl()
            if (r1 != 0) goto L15
            r2.setRoomUrl(r0)
        L15:
            java.lang.String r0 = "titleOfPage"
            java.lang.String r0 = r3.getString(r0)
            r2.title = r0
            java.util.List r0 = extractCache(r3)
            r2.cache = r0
            java.util.List r3 = extractItemIds(r3)
            r2.itemIds = r3
        L29:
            return
    }

    public java.lang.String getContentId(android.os.Bundle r1) {
            r0 = this;
            java.lang.String r0 = "adamId"
            java.lang.String r0 = r1.getString(r0)
            return r0
    }

    public int getContentType() {
            r2 = this;
            com.apple.android.music.common.w0 r0 = r2.dataSource
            r1 = 0
            if (r0 == 0) goto L24
            int r0 = r0.getItemCount()
            if (r0 == 0) goto L24
            com.apple.android.music.common.w0 r0 = r2.dataSource
            com.apple.android.music.model.CollectionItemView r0 = r0.getItemAtIndex(r1)
            if (r0 == 0) goto L24
            boolean r0 = r2.isHomogeneous()
            if (r0 == 0) goto L24
            com.apple.android.music.common.w0 r2 = r2.dataSource
            com.apple.android.music.model.CollectionItemView r2 = r2.getItemAtIndex(r1)
            int r2 = r2.getContentType()
            return r2
        L24:
            return r1
    }

    public com.apple.android.music.model.MetricsBase getMetricsBase() {
            r0 = this;
            com.apple.android.music.model.MetricsBase r0 = r0.metrics
            return r0
    }

    public java.lang.String getNextPageUrl() {
            r0 = this;
            java.lang.String r0 = r0.nextPageUrl
            return r0
    }

    public abstract com.apple.android.music.common.w0 getPageSectionDataSource(T r1);

    @Override // com.apple.android.music.common.StoreResponseViewModel
    public android.content.res.Resources getResources() {
            r0 = this;
            android.content.Context r0 = com.apple.android.music.common.StoreResponseViewModel.getContext()
            android.content.res.Resources r0 = r0.getResources()
            return r0
    }

    public abstract java.lang.Class<T> getResponseType();

    public java.lang.String getRoomUrl() {
            r0 = this;
            java.lang.String r0 = r0.roomUrl
            return r0
    }

    @Override // com.apple.android.music.common.StoreResponseViewModel
    public java.lang.String getString(int r1) {
            r0 = this;
            android.content.Context r0 = com.apple.android.music.common.StoreResponseViewModel.getContext()
            java.lang.String r0 = r0.getString(r1)
            return r0
    }

    @Override // com.apple.android.music.common.StoreResponseViewModel
    public java.lang.String getString(int r1, java.lang.Object... r2) {
            r0 = this;
            android.content.Context r0 = com.apple.android.music.common.StoreResponseViewModel.getContext()
            java.lang.String r0 = r0.getString(r1, r2)
            return r0
    }

    public java.lang.String getTitle() {
            r0 = this;
            java.lang.String r0 = r0.title
            return r0
    }

    @Override // com.apple.android.music.common.StoreResponseViewModel
    public void invalidate() {
            r1 = this;
            r0 = 0
            r1.response = r0
            r1.results = r0
            return
    }

    public boolean isHomogeneous() {
            r0 = this;
            boolean r0 = r0.mIsHomogeneous
            return r0
    }

    public boolean isNextPageUrlInitialized() {
            r0 = this;
            boolean r0 = r0.isNextPageUrlInitialized
            return r0
    }

    public boolean isShouldShowAsTracklist() {
            r1 = this;
            T extends com.apple.android.music.model.BaseResponse r1 = r1.response
            boolean r0 = r1 instanceof com.apple.android.music.model.rooms.RoomResponse
            if (r0 == 0) goto Ld
            com.apple.android.music.model.rooms.RoomResponse r1 = (com.apple.android.music.model.rooms.RoomResponse) r1
            boolean r1 = r1.shouldShowAsTracklist()
            return r1
        Ld:
            r1 = 1
            return r1
    }

    public void notifyPageChanged(com.apple.android.music.common.w0 r4) {
            r3 = this;
            androidx.lifecycle.MutableLiveData r3 = r3.getPageResponse()
            com.apple.android.music.common.T0 r0 = new com.apple.android.music.common.T0
            com.apple.android.music.common.U0 r1 = com.apple.android.music.common.U0.SUCCESS
            r2 = 0
            r0.<init>(r1, r4, r2)
            r3.postValue(r0)
            return
    }

    public void onResponseLoaded(T r2) {
            r1 = this;
            boolean r0 = r2 instanceof com.apple.android.music.model.MetricsBaseResponse
            if (r0 == 0) goto Lc
            com.apple.android.music.model.MetricsBaseResponse r2 = (com.apple.android.music.model.MetricsBaseResponse) r2
            com.apple.android.music.model.MetricsBase r2 = r2.getResponseMetricBase()
            r1.metrics = r2
        Lc:
            return
    }

    public void onRestoreInstaceState(androidx.recyclerview.widget.LinearLayoutManager r3) {
            r2 = this;
            if (r3 == 0) goto L1a
            android.os.Bundle r0 = r2.mInstanceState
            java.lang.String r1 = com.apple.android.music.room.BaseRoomViewModel.BUNDLE_RECYCLER_LAYOUT
            boolean r0 = r0.containsKey(r1)
            if (r0 == 0) goto L1a
            android.os.Bundle r0 = r2.mInstanceState
            android.os.Parcelable r0 = r0.getParcelable(r1)
            r3.v0(r0)
            android.os.Bundle r2 = r2.mInstanceState
            r2.remove(r1)
        L1a:
            return
    }

    public void onSaveInstanceState(androidx.recyclerview.widget.LinearLayoutManager r2) {
            r1 = this;
            if (r2 == 0) goto Ld
            android.os.Bundle r1 = r1.mInstanceState
            java.lang.String r0 = com.apple.android.music.room.BaseRoomViewModel.BUNDLE_RECYCLER_LAYOUT
            android.os.Parcelable r2 = r2.w0()
            r1.putParcelable(r0, r2)
        Ld:
            return
    }

    public void onViewCreated() {
            r0 = this;
            r0.reload()
            return
    }

    @Override // com.apple.android.music.common.StoreResponseViewModel
    public void reload() {
            r2 = this;
            java.lang.String r0 = r2.getRoomUrl()
            if (r0 == 0) goto Le
            java.lang.String r0 = r2.getRoomUrl()
            r2.loadRoomData(r0)
            return
        Le:
            java.util.List<java.lang.String> r0 = r2.itemIds
            if (r0 == 0) goto L34
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L34
            java.util.List<com.apple.android.music.model.CollectionItemView> r0 = r2.cache
            if (r0 == 0) goto L2e
            int r0 = r0.size()
            java.util.List<java.lang.String> r1 = r2.itemIds
            int r1 = r1.size()
            if (r0 != r1) goto L2e
            java.util.List<com.apple.android.music.model.CollectionItemView> r0 = r2.cache
            r2.loadRoomData(r0)
            return
        L2e:
            java.util.List<java.lang.String> r0 = r2.itemIds
            r2.loadRoomDataByIds(r0)
            return
        L34:
            java.util.List<com.apple.android.music.model.CollectionItemView> r0 = r2.cache
            if (r0 == 0) goto L3b
            r2.loadRoomData(r0)
        L3b:
            return
    }

    public void setNextPageUrl(java.lang.String r1) {
            r0 = this;
            r0.nextPageUrl = r1
            return
    }

    public void setNextPageUrlInitialized(boolean r1) {
            r0 = this;
            r0.isNextPageUrlInitialized = r1
            return
    }

    public void setRoomUrl(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = r1.roomUrl
            if (r2 == r0) goto L7
            r0 = 0
            r1.response = r0
        L7:
            r1.roomUrl = r2
            return
    }

    public abstract void updateDataSourceWithNextPageData(T r1);
}
