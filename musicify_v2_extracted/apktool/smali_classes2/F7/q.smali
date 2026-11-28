.class public interface abstract LF7/q;
.super Ljava/lang/Object;
.source "MusicApp"


# virtual methods
.method public abstract currentContainer()Lcom/apple/android/music/mediaapi/models/MediaEntity;
.end method

.method public abstract fetchLibraryAttributesFromSource(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation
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

.method public abstract getLibraryItemCounts()Lkotlin/Pair;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/Pair<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end method

.method public abstract hasNetworkConnection()Z
.end method

.method public abstract isCurrentCollection(J)Z
.end method

.method public abstract isCurrentCollection(Ljava/lang/String;)Z
.end method

.method public abstract launchMode()I
.end method

.method public abstract onContainerDownloadsSettled()V
.end method

.method public onContainerFavoriteUpdated(I)V
    .locals 0

    .line 1
    return-void
.end method

.method public abstract onContainerOfflineRemoved()V
.end method

.method public abstract onContainerRemovedFromLibrary(Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;)V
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

.method public abstract onTracksOfflineRemoved(Lcom/apple/android/music/medialibrary/events/RemoveOfflineAvailableSuccessMLEvent;)V
.end method

.method public abstract onTracksRemovedFromLibrary(Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;)V
.end method

.method public abstract reloadData()V
.end method
