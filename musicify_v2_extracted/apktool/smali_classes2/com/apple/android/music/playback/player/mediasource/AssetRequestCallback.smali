.class public interface abstract Lcom/apple/android/music/playback/player/mediasource/AssetRequestCallback;
.super Ljava/lang/Object;
.source "MusicApp"


# virtual methods
.method public onAssetRequestCancelled(Lcom/apple/android/music/playback/model/PlayerMediaItem;)V
    .locals 0

    .line 1
    return-void
.end method

.method public abstract onAssetRequestComplete(Lcom/apple/android/music/playback/model/PlayerMediaItem;Lcom/apple/android/music/playback/model/MediaAssetInfo;)V
.end method

.method public abstract onAssetRequestError(Lcom/apple/android/music/playback/model/PlayerMediaItem;Ljava/io/IOException;)V
.end method

.method public onPostAssetRequestComplete(Lcom/apple/android/music/playback/model/PlayerMediaItem;Lcom/apple/android/music/playback/model/MediaAssetInfo;)V
    .locals 0

    .line 1
    return-void
.end method

.method public onPostAssetRequestError(Lcom/apple/android/music/playback/model/PlayerMediaItem;Ljava/lang/Exception;)V
    .locals 0

    .line 1
    return-void
.end method
