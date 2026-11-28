package com.apple.android.music.model;

import com.apple.android.music.typeadapter.RecommendationsTypeAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class ForYouPageResponse extends BaseStorePlatformResponse {
    public static final int PAGE_SHELF_ITEM_SIZE = 16;

    @SerializedName("timestamp")
    private Date date;

    @SerializedName("recommendations")
    @JsonAdapter(RecommendationsTypeAdapter.class)
    private PageModule pageData;

    @SerializedName("socialNetworkData")
    public List<SocialNetwork> socialNetworks;

    private static void collectItemIds(PageModule pageModule, Set<String> set) {
        set.addAll(pageModule.getContentIds().subList(0, Math.min(16, pageModule.getContentIds().size())));
        Iterator<PageModule> it = pageModule.getChildren().iterator();
        while (it.hasNext()) {
            collectItemIds(it.next(), set);
        }
    }

    @Override // com.apple.android.music.model.BaseStorePlatformResponse, com.apple.android.music.model.PageModuleResponse
    public Map<String, CollectionItemView> getContentItems() {
        return getStorePlatformData();
    }

    public Date getDate() {
        return this.date;
    }

    @Override // com.apple.android.music.model.BaseStorePlatformResponse, com.apple.android.music.model.PageModuleResponse
    public Collection<String> getItemIds() {
        if (this.pageData == null) {
            return Collections.EMPTY_LIST;
        }
        HashSet hashSet = new HashSet();
        collectItemIds(this.pageData, hashSet);
        return hashSet;
    }

    @Override // com.apple.android.music.model.BaseStorePlatformResponse, com.apple.android.music.model.PageModuleResponse
    public PageModule getRootPageModule() {
        return this.pageData;
    }

    @Override // com.apple.android.music.model.BaseStorePlatformResponse, com.apple.android.music.model.PageModuleResponse
    public boolean queryForLibraryPlaylistInfo() {
        return true;
    }

    @Override // com.apple.android.music.model.BaseStorePlatformResponse, com.apple.android.music.model.PageModuleResponse
    public boolean queryForMatchedAlbumInfo() {
        return true;
    }

    public void removeSocialContent() {
        PageModule pageModule = this.pageData;
        if (pageModule == null || pageModule.getChildren() == null) {
            return;
        }
        Iterator<PageModule> it = this.pageData.getChildren().iterator();
        while (it.hasNext()) {
            PageModule next = it.next();
            if (next.getKind() == 111 || next.getKind() == 113) {
                it.remove();
            }
        }
    }

    public void removeSocialUpsell() {
        PageModule pageModule = this.pageData;
        if (pageModule == null || pageModule.getChildren() == null) {
            return;
        }
        Iterator<PageModule> it = this.pageData.getChildren().iterator();
        while (it.hasNext()) {
            if (it.next().getKind() == 112) {
                it.remove();
                return;
            }
        }
    }

    public void replaceSocialFriendRecommendation(RecommendedFriendsResponse recommendedFriendsResponse) {
        boolean z10 = true;
        boolean z11 = recommendedFriendsResponse.recommendedFriends.getContentIds() == null || recommendedFriendsResponse.recommendedFriends.getContentIds().isEmpty();
        if (recommendedFriendsResponse.recommendedFriends.getContentItems() != null && !recommendedFriendsResponse.recommendedFriends.getContentItems().isEmpty()) {
            z10 = false;
        }
        PageModule pageModule = this.pageData;
        if (pageModule == null || pageModule.getChildren() == null || z11 || z10) {
            return;
        }
        for (PageModule pageModule2 : this.pageData.getChildren()) {
            if (pageModule2.getKind() == 111) {
                pageModule2.setContentIds(recommendedFriendsResponse.recommendedFriends.getContentIds());
                pageModule2.setContentItems(recommendedFriendsResponse.recommendedFriends.getContentItems());
            }
        }
    }
}
