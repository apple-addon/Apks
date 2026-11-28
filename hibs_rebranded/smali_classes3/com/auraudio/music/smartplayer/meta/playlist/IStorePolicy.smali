.class public interface abstract Lcom/auraudio/music/smartplayer/meta/playlist/IStorePolicy;
.super Ljava/lang/Object;
.source "SourceFile"


# virtual methods
.method public abstract beginTransaction()V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;
        }
    .end annotation
.end method

.method public abstract delete(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;)V
.end method

.method public abstract delete(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;I)Z
.end method

.method public abstract endTransaction()V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;
        }
    .end annotation
.end method

.method public abstract hasTransactionSupport()Z
.end method

.method public abstract rename(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;Ljava/lang/String;)Z
.end method

.method public abstract restore(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;
        }
    .end annotation
.end method

.method public abstract save(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;)Z
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;
        }
    .end annotation
.end method

.method public abstract saveAudioInfoList(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;Ljava/util/List;)Z
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;)Z"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;
        }
    .end annotation
.end method

.method public abstract saveAudioItemList(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;Ljava/util/List;)Z
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            ">;)Z"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;
        }
    .end annotation
.end method

.method public abstract saveItem(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;Lcom/auraudio/music/smartplayer/meta/AudioItem;)Z
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;
        }
    .end annotation
.end method

.method public abstract saveItem(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;
        }
    .end annotation
.end method

.method public abstract setTransactionSuccessful()V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;
        }
    .end annotation
.end method

.method public abstract timestamp(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;)J
.end method
