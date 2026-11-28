.class public interface abstract Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$ILoadAudioInfosFromAll;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "ILoadAudioInfosFromAll"
.end annotation


# virtual methods
.method public abstract loadAudioInfos(Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Cancellable;)Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;",
            "Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Cancellable;",
            ")",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;"
        }
    .end annotation
.end method
