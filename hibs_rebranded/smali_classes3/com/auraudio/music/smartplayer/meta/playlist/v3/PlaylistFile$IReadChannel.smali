.class public interface abstract Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "IReadChannel"
.end annotation


# virtual methods
.method public abstract close()V
.end method

.method public abstract find(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;
        }
    .end annotation
.end method

.method public abstract getRealSize()I
.end method

.method public abstract invalidate()V
.end method

.method public abstract pauseGetItems()V
.end method

.method public abstract playIndex(II)Z
.end method

.method public abstract position(Ljava/lang/String;)J
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;
        }
    .end annotation
.end method

.method public abstract read(I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;
.end method

.method public abstract resumeGetItems()V
.end method

.method public abstract setRealSize(I)V
.end method

.method public abstract setSizeChangeCallBack(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$SizeChangeCallBack;)V
.end method

.method public abstract size()I
.end method
