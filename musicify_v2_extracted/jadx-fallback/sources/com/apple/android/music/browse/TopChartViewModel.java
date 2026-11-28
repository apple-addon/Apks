package com.apple.android.music.browse;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class TopChartViewModel extends com.apple.android.music.common.StoreResponseViewModel<com.apple.android.music.browse.q> {
    private java.util.List<com.apple.android.music.model.Link> chartGenreList;
    private com.apple.android.music.model.Link selectedChartGenre;
    private java.lang.String title;
    private com.apple.android.music.model.TopChartsPageResponse topChartsPageResponse;
    private java.lang.String url;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements Dh.e<com.apple.android.music.model.TopChartsPageResponse> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.browse.TopChartViewModel f38347a;

        public a(com.apple.android.music.browse.TopChartViewModel r1) {
                r0 = this;
                r0.<init>()
                r0.f38347a = r1
                return
        }

        @Override // Dh.e
        public final void accept(com.apple.android.music.model.TopChartsPageResponse r4) throws java.lang.Throwable {
                r3 = this;
                com.apple.android.music.model.TopChartsPageResponse r4 = (com.apple.android.music.model.TopChartsPageResponse) r4
                com.apple.android.music.model.TopChartsPageData r0 = r4.getPageData()
                java.util.Objects.toString(r0)
                com.apple.android.music.model.TopChartsPageData r0 = r4.getPageData()
                if (r0 == 0) goto L18
                com.apple.android.music.model.TopChartsPageData r0 = r4.getPageData()
                java.util.List r0 = r0.getTopCharts()
                goto L1a
            L18:
                java.lang.String r0 = "null pageData"
            L1a:
                java.util.Objects.toString(r0)
                com.apple.android.music.model.TopChartsPageData r0 = r4.getPageData()
                if (r0 == 0) goto L3e
                com.apple.android.music.model.TopChartsPageData r0 = r4.getPageData()
                java.util.List r0 = r0.getTopCharts()
                if (r0 == 0) goto L3e
                com.apple.android.music.model.TopChartsPageData r0 = r4.getPageData()
                java.util.List r0 = r0.getTopCharts()
                int r0 = r0.size()
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                goto L40
            L3e:
                java.lang.String r0 = "null"
            L40:
                r0.toString()
                com.apple.android.music.model.PageModule r0 = r4.getRootPageModule()
                com.apple.android.music.browse.TopChartViewModel.f(r0)
                com.apple.android.music.browse.TopChartViewModel r3 = r3.f38347a
                com.apple.android.music.browse.TopChartViewModel.d(r3, r4)
                com.apple.android.music.browse.q r4 = new com.apple.android.music.browse.q
                java.lang.String r0 = r3.getTitle()
                com.apple.android.music.model.TopChartsPageResponse r1 = com.apple.android.music.browse.TopChartViewModel.c(r3)
                r4.<init>(r0, r1)
                com.apple.android.music.model.TopChartsPageResponse r0 = com.apple.android.music.browse.TopChartViewModel.c(r3)
                com.apple.android.music.model.TopChartsPageData r0 = r0.getPageData()
                com.apple.android.music.model.Link r0 = r0.selectedTopChartGenre
                r3.setSelectedChartGenre(r0)
                com.apple.android.music.model.TopChartsPageResponse r0 = com.apple.android.music.browse.TopChartViewModel.c(r3)
                com.apple.android.music.model.TopChartsPageData r0 = r0.getPageData()
                com.apple.android.music.model.Link r0 = r0.topChartGenreLinks
                if (r0 == 0) goto Lad
                com.apple.android.music.model.TopChartsPageResponse r0 = com.apple.android.music.browse.TopChartViewModel.c(r3)
                com.apple.android.music.model.TopChartsPageData r0 = r0.getPageData()
                com.apple.android.music.model.Link r0 = r0.topChartGenreLinks
                java.util.List r0 = r0.getChildren()
                if (r0 == 0) goto Lad
                java.util.ArrayList r0 = new java.util.ArrayList
                com.apple.android.music.model.TopChartsPageResponse r1 = com.apple.android.music.browse.TopChartViewModel.c(r3)
                com.apple.android.music.model.TopChartsPageData r1 = r1.getPageData()
                com.apple.android.music.model.Link r1 = r1.topChartGenreLinks
                java.util.List r1 = r1.getChildren()
                r0.<init>(r1)
                com.apple.android.music.browse.TopChartViewModel.e(r3, r0)
                java.util.List r0 = r3.getChartGenreList()
                com.apple.android.music.model.TopChartsPageResponse r1 = com.apple.android.music.browse.TopChartViewModel.c(r3)
                com.apple.android.music.model.TopChartsPageData r1 = r1.getPageData()
                com.apple.android.music.model.Link r1 = r1.topChartGenreLinks
                r2 = 0
                r0.add(r2, r1)
            Lad:
                androidx.lifecycle.MutableLiveData r3 = r3.getPageResponse()
                com.apple.android.music.common.T0 r0 = new com.apple.android.music.common.T0
                com.apple.android.music.common.U0 r1 = com.apple.android.music.common.U0.SUCCESS
                r2 = 0
                r0.<init>(r1, r4, r2)
                r3.postValue(r0)
                return
        }
    }

    public TopChartViewModel(com.apple.android.music.figarometrics.events.PageRenderEvent r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    private static void augmentPageResponse(com.apple.android.music.model.PageModule r4) {
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            if (r4 == 0) goto L49
            r1 = 0
        L8:
            java.util.List r2 = r4.getChildren()
            int r2 = r2.size()
            if (r1 >= r2) goto L42
            java.util.List r2 = r4.getChildren()
            java.lang.Object r2 = r2.get(r1)
            com.apple.android.music.model.PageModule r2 = (com.apple.android.music.model.PageModule) r2
            if (r2 == 0) goto L3f
            java.util.List r3 = r2.getLinks()
            boolean r3 = r3.isEmpty()
            if (r3 == 0) goto L3f
            java.util.List r3 = r2.getContentItems()
            boolean r3 = r3.isEmpty()
            if (r3 == 0) goto L3f
            java.util.List r3 = r2.getChildren()
            boolean r3 = r3.isEmpty()
            if (r3 == 0) goto L3f
            r0.add(r2)
        L3f:
            int r1 = r1 + 1
            goto L8
        L42:
            java.util.List r4 = r4.getChildren()
            r4.removeAll(r0)
        L49:
            return
    }

    public static /* synthetic */ void b(com.apple.android.music.browse.TopChartViewModel r0, java.lang.Throwable r1) {
            r0.lambda$prepareStoreData$0(r1)
            return
    }

    public static /* bridge */ /* synthetic */ com.apple.android.music.model.TopChartsPageResponse c(com.apple.android.music.browse.TopChartViewModel r0) {
            com.apple.android.music.model.TopChartsPageResponse r0 = r0.topChartsPageResponse
            return r0
    }

    public static /* bridge */ /* synthetic */ void d(com.apple.android.music.browse.TopChartViewModel r0, com.apple.android.music.model.TopChartsPageResponse r1) {
            r0.topChartsPageResponse = r1
            return
    }

    public static /* bridge */ /* synthetic */ void e(com.apple.android.music.browse.TopChartViewModel r0, java.util.ArrayList r1) {
            r0.setChartGenreList(r1)
            return
    }

    public static /* bridge */ /* synthetic */ void f(com.apple.android.music.model.PageModule r0) {
            augmentPageResponse(r0)
            return
    }

    private /* synthetic */ void lambda$prepareStoreData$0(java.lang.Throwable r4) throws java.lang.Throwable {
            r3 = this;
            androidx.lifecycle.MutableLiveData r3 = r3.getPageResponse()
            com.apple.android.music.common.T0 r0 = new com.apple.android.music.common.T0
            com.apple.android.music.common.U0 r1 = com.apple.android.music.common.U0.FAIL
            r2 = 0
            r0.<init>(r1, r2, r4)
            r3.postValue(r0)
            return
    }

    private void setChartGenreList(java.util.List<com.apple.android.music.model.Link> r1) {
            r0 = this;
            r0.chartGenreList = r1
            return
    }

    public java.util.List<com.apple.android.music.model.Link> getChartGenreList() {
            r0 = this;
            java.util.List<com.apple.android.music.model.Link> r0 = r0.chartGenreList
            return r0
    }

    public com.apple.android.music.model.Link getSelectedChartGenre() {
            r0 = this;
            com.apple.android.music.model.Link r0 = r0.selectedChartGenre
            return r0
    }

    public java.lang.String getTitle() {
            r0 = this;
            java.lang.String r0 = r0.title
            return r0
    }

    public java.lang.String getUrl() {
            r0 = this;
            java.lang.String r0 = r0.url
            return r0
    }

    public void init(java.lang.String r1, java.lang.String r2) {
            r0 = this;
            r0.url = r1
            r0.title = r2
            return
    }

    @Override // com.apple.android.music.common.StoreResponseViewModel
    public void invalidate() {
            r1 = this;
            r0 = 0
            r1.topChartsPageResponse = r0
            return
    }

    @Override // com.apple.android.music.common.StoreResponseViewModel
    public void prepareStoreData() {
            r4 = this;
            com.apple.android.music.model.TopChartsPageResponse r0 = r4.topChartsPageResponse
            r1 = 0
            if (r0 == 0) goto L1f
            com.apple.android.music.browse.q r0 = new com.apple.android.music.browse.q
            java.lang.String r2 = r4.getTitle()
            com.apple.android.music.model.TopChartsPageResponse r3 = r4.topChartsPageResponse
            r0.<init>(r2, r3)
            androidx.lifecycle.MutableLiveData r4 = r4.getPageResponse()
            com.apple.android.music.common.T0 r2 = new com.apple.android.music.common.T0
            com.apple.android.music.common.U0 r3 = com.apple.android.music.common.U0.SUCCESS
            r2.<init>(r3, r0, r1)
            r4.postValue(r2)
            return
        L1f:
            androidx.lifecycle.MutableLiveData r0 = r4.getPageResponse()
            com.apple.android.music.common.T0 r2 = new com.apple.android.music.common.T0
            com.apple.android.music.common.U0 r3 = com.apple.android.music.common.U0.LOADING
            r2.<init>(r3, r1, r1)
            r0.setValue(r2)
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            java.lang.String r2 = "with"
            java.lang.String r3 = "cityCharts"
            r0.put(r2, r3)
            java.lang.String r2 = r4.url
            java.lang.Class<com.apple.android.music.model.TopChartsPageResponse> r3 = com.apple.android.music.model.TopChartsPageResponse.class
            Mh.m r0 = p224kb.C5252f.a(r2, r0, r1, r3)
            com.apple.android.music.browse.TopChartViewModel$a r1 = new com.apple.android.music.browse.TopChartViewModel$a
            r1.<init>(r4)
            C2.d r2 = new C2.d
            r2.<init>(r4)
            Hh.f r0 = r0.j(r1, r2)
            Ah.a r4 = r4.getCompositeDisposable()
            r4.c(r0)
            return
    }

    public void setSelectedChartGenre(com.apple.android.music.model.Link r1) {
            r0 = this;
            r0.selectedChartGenre = r1
            return
    }

    public void setUrl(java.lang.String r1) {
            r0 = this;
            r0.url = r1
            return
    }
}
