.class public interface abstract Lcom/apple/android/music/collection/mediaapi/viewmodel/g;
.super Ljava/lang/Object;
.source "MusicApp"


# virtual methods
.method public abstract addItemToEntities(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V
.end method

.method public abstract getActionButtonState(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/collection/mediaapi/viewmodel/b;
.end method

.method public abstract getArtworkColorScheme()Lm7/f;
.end method

.method public abstract getColorScheme()Lm7/f;
.end method

.method public abstract getData()Lcom/apple/android/music/mediaapi/models/MediaEntity;
.end method

.method public abstract getFilteredOutItemCount()I
.end method

.method public abstract getHighlightedTrackId()Ljava/lang/String;
.end method

.method public abstract getItemAtPos(I)Lcom/apple/android/music/mediaapi/models/MediaEntity;
.end method

.method public abstract getItemById(Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/MediaEntity;
.end method

.method public abstract getItemIndexesById(Ljava/lang/String;)Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/Set<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end method

.method public abstract getLaunchMode()I
.end method

.method public abstract getPersistentId()Ljava/lang/Long;
.end method

.method public abstract getPreviewPlaybackItem()Lcom/apple/android/music/mediaapi/models/MediaEntity;
.end method

.method public abstract getSearchItemPos(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I
.end method

.method public abstract getSearchResultItems()Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;"
        }
    .end annotation
.end method

.method public abstract getSelectedItemIds()Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end method

.method public abstract getSuggestedSongsImpressionData()Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;
.end method

.method public abstract invalidateOptionsMenu()V
.end method

.method public abstract isContainerSelected()Z
.end method

.method public abstract isCurrentCollection(J)Z
.end method

.method public abstract isCurrentCollection(Ljava/lang/String;)Z
.end method

.method public abstract isDirectlyRelatedContent(Ljava/lang/String;)Ljava/lang/Boolean;
.end method

.method public abstract isShowOfflineContentOnly()Z
.end method

.method public abstract isUserCreatedPlaylist()Z
.end method

.method public abstract metricsPageRenderEvent()Lcom/apple/android/music/figarometrics/events/PageRenderEvent;
.end method

.method public abstract onCollectionAddedToMediaLibrary()V
.end method

.method public abstract onTrackAddedToLibrary(Lcom/apple/android/music/mediaapi/models/MediaEntity;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "I",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation
.end method

.method public abstract postError(Lcom/apple/android/music/collection/mediaapi/viewmodel/i;)V
.end method

.method public abstract refreshData()V
.end method

.method public abstract refreshState()V
.end method

.method public abstract reloadData(Z)V
.end method

.method public abstract removeItemFromEntities(Lcom/apple/android/music/mediaapi/models/MediaEntity;IZ)V
.end method

.method public abstract setContainerSelected(Z)V
.end method

.method public abstract setFilteredOutItemCount(I)V
.end method

.method public abstract setForceCacheReload(Z)V
.end method

.method public abstract setLaunchMode(I)V
.end method

.method public abstract setOfflineBannerVisible(Z)V
.end method

.method public abstract setShouldSyncPlaylistToCloud(Z)V
.end method

.method public abstract setShowOfflineContentOnly(Z)V
.end method

.method public abstract updateCollectionPageExtraSection()V
.end method

.method public abstract updateItemAtPosition(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V
.end method

.method public abstract updateItemInViewModel(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z
.end method

.method public abstract updateItemInViewModelWhenRemovedFromLibrary(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V
.end method

.method public abstract updateItemWithDownloadStateInViewModel(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V
.end method

.method public abstract updatePreviewPlaybackItem(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
.end method
