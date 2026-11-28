.class public interface abstract Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$UpdatedListener;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "UpdatedListener"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0010\u0003\n\u0000\u0008f\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0008\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH&J\u0012\u0010\u000b\u001a\u00020\u00032\u0008\u0010\u000c\u001a\u0004\u0018\u00010\rH&\u00a8\u0006\u000e"
    }
    d2 = {
        "Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$UpdatedListener;",
        "",
        "onMediaAssetCacheUpdated",
        "",
        "mediaAssetInfo",
        "Lcom/apple/android/music/playback/model/MediaAssetInfo;",
        "audioQuality",
        "Lcom/apple/android/music/playback/model/AudioQuality;",
        "cached",
        "",
        "isScan",
        "onMediaAssetCacheScanCompleted",
        "cause",
        "",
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
.method public abstract onMediaAssetCacheScanCompleted(Ljava/lang/Throwable;)V
.end method

.method public abstract onMediaAssetCacheUpdated(Lcom/apple/android/music/playback/model/MediaAssetInfo;Lcom/apple/android/music/playback/model/AudioQuality;ZZ)V
.end method
