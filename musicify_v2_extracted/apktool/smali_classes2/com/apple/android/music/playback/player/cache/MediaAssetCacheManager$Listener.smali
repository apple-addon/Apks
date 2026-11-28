.class public interface abstract Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Listener;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "Listener"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\t\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008f\u0018\u00002\u00020\u0001J\u0008\u0010\u0002\u001a\u00020\u0003H&J\u0008\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0008H&J \u0010\t\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00082\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000c\u001a\u00020\u0005H&J\u0018\u0010\r\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00082\u0006\u0010\n\u001a\u00020\u000bH&J\"\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00102\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u00082\u0006\u0010\u0011\u001a\u00020\u000bH&J\u0018\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u000bH&J\u0018\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u000bH&J(\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u000c\u001a\u00020\u0005H&\u00a8\u0006\u001b"
    }
    d2 = {
        "Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Listener;",
        "",
        "onCacheDisabled",
        "",
        "isCacheAvailable",
        "",
        "touch",
        "key",
        "",
        "put",
        "value",
        "Ljava/io/File;",
        "isScan",
        "remove",
        "onAssetEvicted",
        "playbackStoreId",
        "",
        "oldFile",
        "isFullyCachedAsset",
        "mediaAssetInfo",
        "Lcom/apple/android/music/playback/model/MediaAssetInfo;",
        "assetFile",
        "getCachedAssetAudioQuality",
        "Lcom/apple/android/music/playback/model/AudioQuality;",
        "onMediaAssetCacheUpdated",
        "audioQuality",
        "cached",
        "SV_MediaPlayback_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# virtual methods
.method public abstract getCachedAssetAudioQuality(Lcom/apple/android/music/playback/model/MediaAssetInfo;Ljava/io/File;)Lcom/apple/android/music/playback/model/AudioQuality;
.end method

.method public abstract isCacheAvailable()Z
.end method

.method public abstract isFullyCachedAsset(Lcom/apple/android/music/playback/model/MediaAssetInfo;Ljava/io/File;)Z
.end method

.method public abstract onAssetEvicted(JLjava/lang/String;Ljava/io/File;)V
.end method

.method public abstract onCacheDisabled()V
.end method

.method public abstract onMediaAssetCacheUpdated(Lcom/apple/android/music/playback/model/MediaAssetInfo;Lcom/apple/android/music/playback/model/AudioQuality;ZZ)V
.end method

.method public abstract put(Ljava/lang/String;Ljava/io/File;Z)V
.end method

.method public abstract remove(Ljava/lang/String;Ljava/io/File;)V
.end method

.method public abstract touch(Ljava/lang/String;)V
.end method
