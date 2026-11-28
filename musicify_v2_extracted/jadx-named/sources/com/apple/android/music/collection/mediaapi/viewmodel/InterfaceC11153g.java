package com.apple.android.music.collection.mediaapi.viewmodel;

import com.apple.android.music.figarometrics.events.PageRenderEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p763m7.C20587f;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC11153g {
    void addItemToEntities(MediaEntity mediaEntity, int i10);

    C11148b getActionButtonState(MediaEntity mediaEntity);

    /* JADX INFO: renamed from: getArtworkColorScheme */
    C20587f get_artworkColorScheme();

    C20587f getColorScheme();

    MediaEntity getData();

    int getFilteredOutItemCount();

    String getHighlightedTrackId();

    MediaEntity getItemAtPos(int i10);

    MediaEntity getItemById(String str);

    Set<Integer> getItemIndexesById(String str);

    int getLaunchMode();

    Long getPersistentId();

    MediaEntity getPreviewPlaybackItem();

    int getSearchItemPos(MediaEntity mediaEntity);

    List<MediaEntity> getSearchResultItems();

    Set<String> getSelectedItemIds();

    /* JADX INFO: renamed from: getSuggestedSongsImpressionData */
    PlaylistSuggestionData getSuggestionsDataImpressions();

    void invalidateOptionsMenu();

    /* JADX INFO: renamed from: isContainerSelected */
    boolean getIsContainerSelected();

    boolean isCurrentCollection(long j10);

    boolean isCurrentCollection(String str);

    Boolean isDirectlyRelatedContent(String str);

    /* JADX INFO: renamed from: isShowOfflineContentOnly */
    boolean getIsShowOfflineContentOnly();

    boolean isUserCreatedPlaylist();

    /* JADX INFO: renamed from: metricsPageRenderEvent */
    PageRenderEvent getMetricsPageRenderEvent();

    void onCollectionAddedToMediaLibrary();

    Object onTrackAddedToLibrary(MediaEntity mediaEntity, int i10, Continuation<? super Unit> continuation);

    void postError(C11155i c11155i);

    void refreshData();

    void refreshState();

    void reloadData(boolean z10);

    void removeItemFromEntities(MediaEntity mediaEntity, int i10, boolean z10);

    void setContainerSelected(boolean z10);

    void setFilteredOutItemCount(int i10);

    void setForceCacheReload(boolean z10);

    void setLaunchMode(int i10);

    void setOfflineBannerVisible(boolean z10);

    void setShouldSyncPlaylistToCloud(boolean z10);

    void setShowOfflineContentOnly(boolean z10);

    void updateCollectionPageExtraSection();

    void updateItemAtPosition(MediaEntity mediaEntity, int i10);

    boolean updateItemInViewModel(MediaEntity mediaEntity);

    void updateItemInViewModelWhenRemovedFromLibrary(MediaEntity mediaEntity, int i10);

    void updateItemWithDownloadStateInViewModel(MediaEntity mediaEntity, int i10);

    void updatePreviewPlaybackItem(MediaEntity mediaEntity);
}
