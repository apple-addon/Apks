package com.apple.android.music.browse;

import com.apple.android.music.common.C11590T0;
import com.apple.android.music.common.EnumC11592U0;
import com.apple.android.music.common.StoreResponseViewModel;
import com.apple.android.music.figarometrics.events.PageRenderEvent;
import com.apple.android.music.model.Link;
import com.apple.android.music.model.PageModule;
import com.apple.android.music.model.TopChartsPageResponse;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import p046C2.C0478d;
import p083Dh.InterfaceC0873e;
import p734kb.C19892f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class TopChartViewModel extends StoreResponseViewModel<C10653q> {
    private List<Link> chartGenreList;
    private Link selectedChartGenre;
    private String title;
    private TopChartsPageResponse topChartsPageResponse;
    private String url;

    /* JADX INFO: renamed from: com.apple.android.music.browse.TopChartViewModel$a */
    /* JADX INFO: compiled from: MusicApp */
    public class C10634a implements InterfaceC0873e<TopChartsPageResponse> {
        public C10634a() {
        }

        @Override // p083Dh.InterfaceC0873e
        public final void accept(TopChartsPageResponse topChartsPageResponse) throws Throwable {
            TopChartsPageResponse topChartsPageResponse2 = topChartsPageResponse;
            Objects.toString(topChartsPageResponse2.getPageData());
            Objects.toString(topChartsPageResponse2.getPageData() != null ? topChartsPageResponse2.getPageData().getTopCharts() : "null pageData");
            ((topChartsPageResponse2.getPageData() == null || topChartsPageResponse2.getPageData().getTopCharts() == null) ? "null" : Integer.valueOf(topChartsPageResponse2.getPageData().getTopCharts().size())).toString();
            TopChartViewModel.augmentPageResponse(topChartsPageResponse2.getRootPageModule());
            TopChartViewModel topChartViewModel = TopChartViewModel.this;
            topChartViewModel.topChartsPageResponse = topChartsPageResponse2;
            C10653q c10653q = new C10653q(topChartViewModel.getTitle(), topChartViewModel.topChartsPageResponse);
            topChartViewModel.setSelectedChartGenre(topChartViewModel.topChartsPageResponse.getPageData().selectedTopChartGenre);
            if (topChartViewModel.topChartsPageResponse.getPageData().topChartGenreLinks != null && topChartViewModel.topChartsPageResponse.getPageData().topChartGenreLinks.getChildren() != null) {
                topChartViewModel.setChartGenreList(new ArrayList(topChartViewModel.topChartsPageResponse.getPageData().topChartGenreLinks.getChildren()));
                topChartViewModel.getChartGenreList().add(0, topChartViewModel.topChartsPageResponse.getPageData().topChartGenreLinks);
            }
            topChartViewModel.getPageResponse().postValue(new C11590T0<>(EnumC11592U0.SUCCESS, c10653q, null));
        }
    }

    public TopChartViewModel(PageRenderEvent pageRenderEvent) {
        super(pageRenderEvent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void augmentPageResponse(PageModule pageModule) {
        ArrayList arrayList = new ArrayList();
        if (pageModule != null) {
            for (int i10 = 0; i10 < pageModule.getChildren().size(); i10++) {
                PageModule pageModule2 = pageModule.getChildren().get(i10);
                if (pageModule2 != null && pageModule2.getLinks().isEmpty() && pageModule2.getContentItems().isEmpty() && pageModule2.getChildren().isEmpty()) {
                    arrayList.add(pageModule2);
                }
            }
            pageModule.getChildren().removeAll(arrayList);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$prepareStoreData$0(Throwable th2) throws Throwable {
        getPageResponse().postValue(new C11590T0<>(EnumC11592U0.FAIL, null, th2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setChartGenreList(List<Link> list) {
        this.chartGenreList = list;
    }

    public List<Link> getChartGenreList() {
        return this.chartGenreList;
    }

    public Link getSelectedChartGenre() {
        return this.selectedChartGenre;
    }

    public String getTitle() {
        return this.title;
    }

    public String getUrl() {
        return this.url;
    }

    public void init(String str, String str2) {
        this.url = str;
        this.title = str2;
    }

    @Override // com.apple.android.music.common.StoreResponseViewModel
    public void invalidate() {
        this.topChartsPageResponse = null;
    }

    @Override // com.apple.android.music.common.StoreResponseViewModel
    public void prepareStoreData() {
        if (this.topChartsPageResponse != null) {
            getPageResponse().postValue(new C11590T0<>(EnumC11592U0.SUCCESS, new C10653q(getTitle(), this.topChartsPageResponse), null));
            return;
        }
        getPageResponse().setValue(new C11590T0<>(EnumC11592U0.LOADING, null, null));
        HashMap map = new HashMap();
        map.put("with", "cityCharts");
        getCompositeDisposable().mo316c(C19892f.m26350a(this.url, map, null, TopChartsPageResponse.class).m32295j(new C10634a(), new C0478d(this)));
    }

    public void setSelectedChartGenre(Link link) {
        this.selectedChartGenre = link;
    }

    public void setUrl(String str) {
        this.url = str;
    }
}
