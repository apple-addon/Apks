.class public interface abstract Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IWriteChannel;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "IWriteChannel"
.end annotation


# virtual methods
.method public abstract add(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z
.end method

.method public abstract addAll(Ljava/util/List;)I
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;)I"
        }
    .end annotation
.end method

.method public abstract addPlayCount(ILcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)I
.end method

.method public abstract beginBatchUpdate()V
.end method

.method public abstract clear()V
.end method

.method public abstract close()V
.end method

.method public abstract endBatchUpdate()V
.end method

.method public abstract flush()V
.end method

.method public abstract insert(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;I)Z
.end method

.method public abstract insertAll(Ljava/util/List;I)I
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;I)I"
        }
    .end annotation
.end method

.method public abstract insertOrMoveAll(Ljava/util/List;I)I
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;I)I"
        }
    .end annotation
.end method

.method public abstract move(II)Z
.end method

.method public abstract remove(I)Z
.end method

.method public abstract remove(Ljava/lang/String;)Z
.end method

.method public abstract removeAll([I)Z
.end method
