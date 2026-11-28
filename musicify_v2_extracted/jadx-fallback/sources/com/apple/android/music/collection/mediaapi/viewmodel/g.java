package com.apple.android.music.collection.mediaapi.viewmodel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface g {
    void addItemToEntities(com.apple.android.music.mediaapi.models.MediaEntity r1, int r2);

    com.apple.android.music.collection.mediaapi.viewmodel.C3348b getActionButtonState(com.apple.android.music.mediaapi.models.MediaEntity r1);

    p258m7.f getArtworkColorScheme();

    p258m7.f getColorScheme();

    com.apple.android.music.mediaapi.models.MediaEntity getData();

    int getFilteredOutItemCount();

    java.lang.String getHighlightedTrackId();

    com.apple.android.music.mediaapi.models.MediaEntity getItemAtPos(int r1);

    com.apple.android.music.mediaapi.models.MediaEntity getItemById(java.lang.String r1);

    java.util.Set<java.lang.Integer> getItemIndexesById(java.lang.String r1);

    int getLaunchMode();

    java.lang.Long getPersistentId();

    com.apple.android.music.mediaapi.models.MediaEntity getPreviewPlaybackItem();

    int getSearchItemPos(com.apple.android.music.mediaapi.models.MediaEntity r1);

    java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> getSearchResultItems();

    java.util.Set<java.lang.String> getSelectedItemIds();

    com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData getSuggestedSongsImpressionData();

    void invalidateOptionsMenu();

    boolean isContainerSelected();

    boolean isCurrentCollection(long r1);

    boolean isCurrentCollection(java.lang.String r1);

    java.lang.Boolean isDirectlyRelatedContent(java.lang.String r1);

    boolean isShowOfflineContentOnly();

    boolean isUserCreatedPlaylist();

    com.apple.android.music.figarometrics.events.PageRenderEvent metricsPageRenderEvent();

    void onCollectionAddedToMediaLibrary();

    java.lang.Object onTrackAddedToLibrary(com.apple.android.music.mediaapi.models.MediaEntity r1, int r2, kotlin.coroutines.Continuation<? super kotlin.Unit> r3);

    void postError(com.apple.android.music.collection.mediaapi.viewmodel.i r1);

    void refreshData();

    void refreshState();

    void reloadData(boolean r1);

    void removeItemFromEntities(com.apple.android.music.mediaapi.models.MediaEntity r1, int r2, boolean r3);

    void setContainerSelected(boolean r1);

    void setFilteredOutItemCount(int r1);

    void setForceCacheReload(boolean r1);

    void setLaunchMode(int r1);

    void setOfflineBannerVisible(boolean r1);

    void setShouldSyncPlaylistToCloud(boolean r1);

    void setShowOfflineContentOnly(boolean r1);

    void updateCollectionPageExtraSection();

    void updateItemAtPosition(com.apple.android.music.mediaapi.models.MediaEntity r1, int r2);

    boolean updateItemInViewModel(com.apple.android.music.mediaapi.models.MediaEntity r1);

    void updateItemInViewModelWhenRemovedFromLibrary(com.apple.android.music.mediaapi.models.MediaEntity r1, int r2);

    void updateItemWithDownloadStateInViewModel(com.apple.android.music.mediaapi.models.MediaEntity r1, int r2);

    void updatePreviewPlaybackItem(com.apple.android.music.mediaapi.models.MediaEntity r1);
}
