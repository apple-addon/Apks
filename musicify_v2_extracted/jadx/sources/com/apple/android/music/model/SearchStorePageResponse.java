package com.apple.android.music.model;

import com.apple.android.music.model.search.Result;
import com.apple.android.music.model.search.StoreResults;
import com.apple.android.music.typeadapter.SearchStoreTypeAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.google.gson.internal.LinkedTreeMap;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class SearchStorePageResponse extends BaseStorePlatformResponse implements PageModuleResponse {
    public static final String FIELDS = "fields";
    public static final int MAX_RESULTS = 3;
    public static final String SEARCH_TERM = "searchTerm";

    @SerializedName("pageData")
    @JsonAdapter(SearchStoreTypeAdapter.class)
    private SearchStorePageData searchStorePageData = new SearchStorePageData();

    @Override // com.apple.android.music.model.BaseStorePlatformResponse, com.apple.android.music.model.PageModuleResponse
    public Map<String, CollectionItemView> getContentItems() {
        return getStorePlatformData();
    }

    public int getMaxResults() {
        return 3;
    }

    public LinkedTreeMap getMetrics() {
        com.apple.android.music.model.search.PageData pageData;
        LinkedTreeMap<String, Object> linkedTreeMap;
        SearchStorePageData searchStorePageData = this.searchStorePageData;
        if (searchStorePageData == null || (pageData = searchStorePageData.pageData) == null || (linkedTreeMap = pageData.metrics) == null || linkedTreeMap.get(FIELDS) == null) {
            return null;
        }
        return (LinkedTreeMap) linkedTreeMap.get(FIELDS);
    }

    public MetricsBase getMetricsBase() {
        com.apple.android.music.model.search.PageData pageData;
        SearchStorePageData searchStorePageData = this.searchStorePageData;
        if (searchStorePageData == null || (pageData = searchStorePageData.pageData) == null) {
            return null;
        }
        return pageData.getMetricsBase();
    }

    @Override // com.apple.android.music.model.BaseStorePlatformResponse, com.apple.android.music.model.PageModuleResponse
    public int getPageContentType() {
        return 0;
    }

    public String getSearchTermFromMetrics() {
        LinkedTreeMap metrics = getMetrics();
        if (metrics == null || metrics.get("searchTerm") == null) {
            return null;
        }
        return (String) metrics.get("searchTerm");
    }

    public List<StoreResults> getStoreResults() {
        com.apple.android.music.model.search.PageData pageData;
        List<StoreResults> list = Collections.EMPTY_LIST;
        SearchStorePageData searchStorePageData = this.searchStorePageData;
        return (searchStorePageData == null || (pageData = searchStorePageData.pageData) == null) ? list : pageData.getBubbles();
    }

    @Override // com.apple.android.music.model.BaseStorePlatformResponse, com.apple.android.music.model.PageModuleResponse
    public boolean queryForEpisodeInfo() {
        return true;
    }

    @Override // com.apple.android.music.model.BaseStorePlatformResponse, com.apple.android.music.model.PageModuleResponse
    public boolean queryForLibraryAlbumInfo() {
        return true;
    }

    @Override // com.apple.android.music.model.BaseStorePlatformResponse, com.apple.android.music.model.PageModuleResponse
    public boolean queryForLibraryPlaylistInfo() {
        return true;
    }

    @Override // com.apple.android.music.model.BaseStorePlatformResponse, com.apple.android.music.model.PageModuleResponse
    public boolean queryForLibraryVideoInfo() {
        return true;
    }

    @Override // com.apple.android.music.model.BaseStorePlatformResponse, com.apple.android.music.model.PageModuleResponse
    public boolean queryForMoviesInfo() {
        return true;
    }

    @Override // com.apple.android.music.model.BaseStorePlatformResponse, com.apple.android.music.model.PageModuleResponse
    public LinkedHashSet<String> getItemIds() {
        LinkedHashSet<String> linkedHashSet = new LinkedHashSet<>();
        Iterator<StoreResults> it = getStoreResults().iterator();
        while (it.hasNext()) {
            List<Result> results = it.next().getResults();
            int iMin = Math.min(results.size(), getMaxResults());
            for (int i10 = 0; i10 < iMin; i10++) {
                linkedHashSet.add(results.get(i10).getId());
            }
        }
        return linkedHashSet;
    }

    @Override // com.apple.android.music.model.BaseStorePlatformResponse, com.apple.android.music.model.PageModuleResponse
    public SearchStorePageData getRootPageModule() {
        return this.searchStorePageData;
    }
}
