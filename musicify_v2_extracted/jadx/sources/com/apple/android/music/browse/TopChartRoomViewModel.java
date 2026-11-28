package com.apple.android.music.browse;

import com.apple.android.music.common.w0;
import com.apple.android.music.figarometrics.events.PageRenderEvent;
import com.apple.android.music.model.Link;
import com.apple.android.music.model.TopChartRoomResponse;
import com.apple.android.music.room.BaseRoomViewModel;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class TopChartRoomViewModel extends BaseRoomViewModel<TopChartRoomResponse> {
    private List<Link> chartGenreList;
    private Link selectedChartGenre;

    public TopChartRoomViewModel(PageRenderEvent pageRenderEvent) {
        super(pageRenderEvent);
    }

    private void setChartGenreList(List<Link> list) {
        this.chartGenreList = list;
    }

    public List<Link> getChartGenreList() {
        return this.chartGenreList;
    }

    @Override // com.apple.android.music.room.BaseRoomViewModel
    public Class<TopChartRoomResponse> getResponseType() {
        return TopChartRoomResponse.class;
    }

    public Link getSelectedChartGenre() {
        return this.selectedChartGenre;
    }

    public void setSelectedChartGenre(Link link) {
        this.selectedChartGenre = link;
    }

    @Override // com.apple.android.music.room.BaseRoomViewModel
    public void updateDataSourceWithNextPageData(TopChartRoomResponse topChartRoomResponse) {
    }

    @Override // com.apple.android.music.room.BaseRoomViewModel
    public w0 getPageSectionDataSource(TopChartRoomResponse topChartRoomResponse) {
        setSelectedChartGenre(topChartRoomResponse.pageData.selectedTopChartGenre);
        List<Link> chartGenreList = getChartGenreList();
        Link link = topChartRoomResponse.pageData.topChartGenreLinks;
        if (chartGenreList == null && link != null && link.getChildren() != null) {
            setChartGenreList(new ArrayList(link.getChildren()));
            getChartGenreList().add(0, topChartRoomResponse.pageData.topChartGenreLinks);
        }
        r rVar = new r();
        rVar.f38394c = new e(topChartRoomResponse.getRootPageModule().getContentIds(), topChartRoomResponse.getRootPageModule().getContentItems());
        return rVar;
    }
}
