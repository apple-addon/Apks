package com.apple.android.music.browse;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class TopChartRoomViewModel extends com.apple.android.music.room.BaseRoomViewModel<com.apple.android.music.model.TopChartRoomResponse> {
    private java.util.List<com.apple.android.music.model.Link> chartGenreList;
    private com.apple.android.music.model.Link selectedChartGenre;

    public TopChartRoomViewModel(com.apple.android.music.figarometrics.events.PageRenderEvent r1) {
            r0 = this;
            r0.<init>(r1)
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

    @Override // com.apple.android.music.room.BaseRoomViewModel
    public /* bridge */ /* synthetic */ com.apple.android.music.common.w0 getPageSectionDataSource(com.apple.android.music.model.BaseResponse r1) {
            r0 = this;
            com.apple.android.music.model.TopChartRoomResponse r1 = (com.apple.android.music.model.TopChartRoomResponse) r1
            com.apple.android.music.common.w0 r0 = r0.getPageSectionDataSource(r1)
            return r0
    }

    public com.apple.android.music.common.w0 getPageSectionDataSource(com.apple.android.music.model.TopChartRoomResponse r3) {
            r2 = this;
            com.apple.android.music.model.TopChartRoomData r0 = r3.pageData
            com.apple.android.music.model.Link r0 = r0.selectedTopChartGenre
            r2.setSelectedChartGenre(r0)
            java.util.List r0 = r2.getChartGenreList()
            com.apple.android.music.model.TopChartRoomData r1 = r3.pageData
            com.apple.android.music.model.Link r1 = r1.topChartGenreLinks
            if (r0 != 0) goto L31
            if (r1 == 0) goto L31
            java.util.List r0 = r1.getChildren()
            if (r0 == 0) goto L31
            java.util.ArrayList r0 = new java.util.ArrayList
            java.util.List r1 = r1.getChildren()
            r0.<init>(r1)
            r2.setChartGenreList(r0)
            java.util.List r2 = r2.getChartGenreList()
            com.apple.android.music.model.TopChartRoomData r0 = r3.pageData
            com.apple.android.music.model.Link r0 = r0.topChartGenreLinks
            r1 = 0
            r2.add(r1, r0)
        L31:
            com.apple.android.music.browse.r r2 = new com.apple.android.music.browse.r
            r2.<init>()
            com.apple.android.music.browse.e r0 = new com.apple.android.music.browse.e
            com.apple.android.music.model.PageModule r1 = r3.getRootPageModule()
            java.util.List r1 = r1.getContentIds()
            com.apple.android.music.model.PageModule r3 = r3.getRootPageModule()
            java.util.List r3 = r3.getContentItems()
            r0.<init>(r1, r3)
            r2.f38394c = r0
            return r2
    }

    @Override // com.apple.android.music.room.BaseRoomViewModel
    public java.lang.Class<com.apple.android.music.model.TopChartRoomResponse> getResponseType() {
            r0 = this;
            java.lang.Class<com.apple.android.music.model.TopChartRoomResponse> r0 = com.apple.android.music.model.TopChartRoomResponse.class
            return r0
    }

    public com.apple.android.music.model.Link getSelectedChartGenre() {
            r0 = this;
            com.apple.android.music.model.Link r0 = r0.selectedChartGenre
            return r0
    }

    public void setSelectedChartGenre(com.apple.android.music.model.Link r1) {
            r0 = this;
            r0.selectedChartGenre = r1
            return
    }

    @Override // com.apple.android.music.room.BaseRoomViewModel
    public /* bridge */ /* synthetic */ void updateDataSourceWithNextPageData(com.apple.android.music.model.BaseResponse r1) {
            r0 = this;
            com.apple.android.music.model.TopChartRoomResponse r1 = (com.apple.android.music.model.TopChartRoomResponse) r1
            r0.updateDataSourceWithNextPageData(r1)
            return
    }

    public void updateDataSourceWithNextPageData(com.apple.android.music.model.TopChartRoomResponse r1) {
            r0 = this;
            return
    }
}
