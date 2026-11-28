package com.apple.android.music.model;

import com.google.gson.annotations.SerializedName;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class GroupingPageResponse extends BaseStorePlatformResponse implements GroupingPageDataInterface {
    public static final int PAGE_SHELF_ITEM_SIZE = 28;

    @SerializedName("pageData")
    private GroupingPageData pageData = new GroupingPageData();

    private static void collectItemIds(PageModule pageModule, Set<String> set) {
        if (pageModule != null) {
            set.addAll(pageModule.getContentIds().subList(0, Math.min(28, pageModule.getContentIds().size())));
            Iterator<PageModule> it = pageModule.getChildren().iterator();
            while (it.hasNext()) {
                collectItemIds(it.next(), set);
            }
        }
    }

    private void collectPlaylistIds(Set<String> set) {
        CollectionItemView collectionItemView = getStorePlatformData().get(getPageData().getId());
        if (collectionItemView != null) {
            if ((collectionItemView instanceof Editor) && (((Editor) collectionItemView).getBrandType() == Editor.BrandType.SHOW || this.pageData.getRootPageModule() == null)) {
                Editor editor = (Editor) getStorePlatformData().get(getPageData().getId());
                set.addAll(editor.getPlaylistIds().subList(0, Math.min(28, editor.getPlaylistIds().size())));
            } else if ((collectionItemView instanceof Curator) && this.pageData.getRootPageModule() == null) {
                Curator curator = (Curator) getStorePlatformData().get(getPageData().getId());
                set.addAll(curator.getPlaylistIds().subList(0, Math.min(28, curator.getPlaylistIds().size())));
            }
        }
    }

    @Override // com.apple.android.music.model.BaseStorePlatformResponse, com.apple.android.music.model.PageModuleResponse
    public Map<String, CollectionItemView> getContentItems() {
        return getStorePlatformData();
    }

    @Override // com.apple.android.music.model.BaseStorePlatformResponse, com.apple.android.music.model.PageModuleResponse
    public Collection<String> getItemIds() {
        HashSet hashSet = new HashSet();
        if (this.pageData.getRootPageModule() != null) {
            collectItemIds(this.pageData.getRootPageModule(), hashSet);
        }
        collectPlaylistIds(hashSet);
        return hashSet;
    }

    public Link getLinkForPath(String str) {
        GroupingPageData groupingPageData = this.pageData;
        if (groupingPageData == null) {
            return null;
        }
        for (Link link : groupingPageData.getLinksPageModule()) {
            if (str.equals(link.getPath())) {
                return link;
            }
        }
        for (Link link2 : this.pageData.getRadioLinks()) {
            if (str.equals(link2.getPath())) {
                return link2;
            }
        }
        return null;
    }

    public MetricsBase getMetricBase() {
        return this.pageData.metricsBase;
    }

    @Override // com.apple.android.music.model.GroupingPageDataInterface
    public GroupingPageData getPageData() {
        return this.pageData;
    }

    @Override // com.apple.android.music.model.BaseStorePlatformResponse, com.apple.android.music.model.PageModuleResponse
    public PageModule getRootPageModule() {
        if (this.pageData.getRootPageModule() == null || this.pageData.getRootPageModule().getItemCount() <= 0) {
            return null;
        }
        return this.pageData.getRootPageModule();
    }

    @Override // com.apple.android.music.model.BaseStorePlatformResponse, com.apple.android.music.model.PageModuleResponse
    public boolean queryForLibrarySongInfo() {
        return true;
    }
}
