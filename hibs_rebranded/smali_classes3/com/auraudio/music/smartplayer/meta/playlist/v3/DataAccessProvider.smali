.class public interface abstract Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;
.super Ljava/lang/Object;
.source "SourceFile"


# virtual methods
.method public abstract add(Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z
.end method

.method public abstract addAll(Ljava/lang/String;Ljava/util/List;)I
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;)I"
        }
    .end annotation
.end method

.method public abstract addPlayCount(ILjava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)I
.end method

.method public abstract beginBatchUpdate(Ljava/lang/String;)V
.end method

.method public abstract clear(Ljava/lang/String;)V
.end method

.method public abstract endBatchUpdate(Ljava/lang/String;)V
.end method

.method public abstract find(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;
        }
    .end annotation
.end method

.method public abstract insert(Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;I)Z
.end method

.method public abstract insertAll(Ljava/lang/String;Ljava/util/List;I)I
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;I)I"
        }
    .end annotation
.end method

.method public abstract insertOrMoveAll(Ljava/lang/String;Ljava/util/List;I)I
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;I)I"
        }
    .end annotation
.end method

.method public abstract load(Ljava/lang/String;I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;
.end method

.method public abstract loadToList(Ljava/lang/String;II)Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "II)",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;"
        }
    .end annotation
.end method

.method public abstract move(Ljava/lang/String;II)Z
.end method

.method public abstract pauseGetItems(Ljava/lang/String;)V
.end method

.method public abstract playIndex(Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;II)Z
.end method

.method public abstract position(Ljava/lang/String;Ljava/lang/String;)J
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;
        }
    .end annotation
.end method

.method public abstract realSize(Ljava/lang/String;)I
.end method

.method public abstract remove(Ljava/lang/String;I)Z
.end method

.method public abstract remove(Ljava/lang/String;Ljava/lang/String;)Z
.end method

.method public abstract removeAll(Ljava/lang/String;[I)Z
.end method

.method public abstract resumeGetItems(Ljava/lang/String;)V
.end method

.method public abstract setPlaylistSize(Ljava/lang/String;ZIII)V
.end method

.method public abstract setRealSize(Ljava/lang/String;I)V
.end method

.method public abstract size(Ljava/lang/String;)I
.end method
