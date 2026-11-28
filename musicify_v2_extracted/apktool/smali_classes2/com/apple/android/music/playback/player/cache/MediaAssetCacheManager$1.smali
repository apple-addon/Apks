.class public final Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Listener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;-><init>(Lcom/apple/android/music/playback/player/MediaPlayerContext;Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$UpdatedListener;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000A\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\t\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u0008\u0010\u0002\u001a\u00020\u0003H\u0016J\u0008\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0008H\u0016J \u0010\t\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00082\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000c\u001a\u00020\u0005H\u0016J\u0018\u0010\r\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00082\u0006\u0010\n\u001a\u00020\u000bH\u0016J\"\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00102\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u00082\u0006\u0010\u0011\u001a\u00020\u000bH\u0016J\u0018\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u000bH\u0016J\u0018\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u000bH\u0016J(\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u000c\u001a\u00020\u0005H\u0016\u00a8\u0006\u001b"
    }
    d2 = {
        "com/apple/android/music/playback/player/cache/MediaAssetCacheManager$1",
        "Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Listener;",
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


# instance fields
.field final synthetic $updateListener:Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$UpdatedListener;

.field final synthetic this$0:Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$UpdatedListener;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$1;->this$0:Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$1;->$updateListener:Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$UpdatedListener;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public getCachedAssetAudioQuality(Lcom/apple/android/music/playback/model/MediaAssetInfo;Ljava/io/File;)Lcom/apple/android/music/playback/model/AudioQuality;
    .locals 2

    .line 1
    const-string v0, "mediaAssetInfo"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "assetFile"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->getFlavor()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const-string v1, "HLS"

    .line 16
    .line 17
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    iget-object p0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$1;->this$0:Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;

    .line 24
    .line 25
    invoke-static {p0}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;->access$getMediaHlsAssetCache$p(Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;)Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetCache;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    invoke-virtual {p1}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->getStoreId()J

    .line 30
    .line 31
    .line 32
    move-result-wide v0

    .line 33
    invoke-virtual {p0, v0, v1, p2}, Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetCache;->getAssetAudioQuality(JLjava/io/File;)Lcom/apple/android/music/playback/model/AudioQuality;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    return-object p0

    .line 38
    :cond_0
    sget-object p0, Lcom/apple/android/music/playback/model/AudioQuality;->NONE:Lcom/apple/android/music/playback/model/AudioQuality;

    .line 39
    .line 40
    return-object p0
.end method

.method public isCacheAvailable()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$1;->this$0:Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;

    .line 2
    .line 3
    invoke-static {p0}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;->access$getCacheControl$p(Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;)Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;->isCacheable()Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method public isFullyCachedAsset(Lcom/apple/android/music/playback/model/MediaAssetInfo;Ljava/io/File;)Z
    .locals 2

    .line 1
    const-string v0, "mediaAssetInfo"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "assetFile"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->getFlavor()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const-string v1, "HLS"

    .line 16
    .line 17
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    iget-object p0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$1;->this$0:Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;

    .line 24
    .line 25
    invoke-static {p0}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;->access$getMediaHlsAssetCache$p(Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;)Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetCache;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    invoke-virtual {p1}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->getStoreId()J

    .line 30
    .line 31
    .line 32
    move-result-wide v0

    .line 33
    invoke-virtual {p0, v0, v1, p2}, Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetCache;->isFullyCached(JLjava/io/File;)Z

    .line 34
    .line 35
    .line 36
    move-result p0

    .line 37
    return p0

    .line 38
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$1;->this$0:Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;

    .line 39
    .line 40
    invoke-static {p0}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;->access$getMediaAssetCache$p(Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;)Lcom/apple/android/music/playback/player/cache/MediaAssetCache;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    invoke-static {p1}, Lcom/apple/android/music/playback/player/cache/MediaAssetCache;->cacheKey(Lcom/apple/android/music/playback/model/MediaAssetInfo;)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/player/cache/MediaAssetCache;->isFullyCached(Ljava/lang/String;)Z

    .line 49
    .line 50
    .line 51
    move-result p0

    .line 52
    return p0
.end method

.method public onAssetEvicted(JLjava/lang/String;Ljava/io/File;)V
    .locals 0

    .line 1
    const-string p1, "oldFile"

    .line 2
    .line 3
    invoke-static {p4, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$1;->this$0:Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;

    .line 7
    .line 8
    invoke-static {p1}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;->access$getMediaHlsAssetCache$p(Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;)Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetCache;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p1, p4}, Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetCache;->evict(Ljava/io/File;)V

    .line 13
    .line 14
    .line 15
    if-eqz p3, :cond_0

    .line 16
    .line 17
    iget-object p1, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$1;->this$0:Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;

    .line 18
    .line 19
    invoke-static {p1}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;->access$getMediaAssetCache$p(Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;)Lcom/apple/android/music/playback/player/cache/MediaAssetCache;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {p1, p3}, Lcom/apple/android/music/playback/player/cache/MediaAssetCache;->removeInfo(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    iget-object p0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$1;->this$0:Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;

    .line 27
    .line 28
    invoke-static {p0}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;->access$getMediaAssetCache$p(Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;)Lcom/apple/android/music/playback/player/cache/MediaAssetCache;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    invoke-virtual {p0, p3}, Lcom/apple/android/music/playback/player/cache/MediaAssetCache;->removeAsset(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    :cond_0
    return-void
.end method

.method public onCacheDisabled()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$1;->this$0:Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;

    .line 2
    .line 3
    invoke-static {p0}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;->access$getMediaAssetCache$p(Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;)Lcom/apple/android/music/playback/player/cache/MediaAssetCache;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/cache/MediaAssetCache;->clearAssetInfo()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public onMediaAssetCacheUpdated(Lcom/apple/android/music/playback/model/MediaAssetInfo;Lcom/apple/android/music/playback/model/AudioQuality;ZZ)V
    .locals 1

    .line 1
    const-string v0, "mediaAssetInfo"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "audioQuality"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$1;->$updateListener:Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$UpdatedListener;

    .line 12
    .line 13
    invoke-interface {p0, p1, p2, p3, p4}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$UpdatedListener;->onMediaAssetCacheUpdated(Lcom/apple/android/music/playback/model/MediaAssetInfo;Lcom/apple/android/music/playback/model/AudioQuality;ZZ)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public put(Ljava/lang/String;Ljava/io/File;Z)V
    .locals 1

    .line 1
    const-string v0, "key"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "value"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$1;->this$0:Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;

    .line 12
    .line 13
    invoke-static {p0}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;->access$getCacheControl$p(Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;)Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;->put(Ljava/lang/String;Ljava/io/File;Z)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public remove(Ljava/lang/String;Ljava/io/File;)V
    .locals 1

    .line 1
    const-string v0, "key"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "value"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$1;->this$0:Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;

    .line 12
    .line 13
    invoke-static {p0}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;->access$getCacheControl$p(Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;)Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;->remove(Ljava/lang/String;Ljava/io/File;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public touch(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "key"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$1;->this$0:Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;

    .line 7
    .line 8
    invoke-static {p0}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;->access$getCacheControl$p(Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager;)Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;->touch(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
