.class public final Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl$createLRUCacheIfNeeded$1;
.super Landroid/util/LruCache;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;->createLRUCacheIfNeeded(I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroid/util/LruCache<",
        "Ljava/lang/String;",
        "Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl$CacheAsset;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0010\u0008\n\u0002\u0008\u0002*\u0001\u0000\u0008\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001J.\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u00022\u0008\u0010\t\u001a\u0004\u0018\u00010\u00032\u0008\u0010\n\u001a\u0004\u0018\u00010\u0003H\u0014J\u001c\u0010\u000b\u001a\u00020\u000c2\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u00022\u0008\u0010\r\u001a\u0004\u0018\u00010\u0003H\u0014\u00a8\u0006\u000e"
    }
    d2 = {
        "com/apple/android/music/playback/player/cache/MediaAssetCacheControl$createLRUCacheIfNeeded$1",
        "Landroid/util/LruCache;",
        "",
        "Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl$CacheAsset;",
        "entryRemoved",
        "",
        "evicted",
        "",
        "key",
        "oldValue",
        "newValue",
        "sizeOf",
        "",
        "value",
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
.field final synthetic $maxCacheSize:I

.field final synthetic this$0:Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;


# direct methods
.method public constructor <init>(ILcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl$createLRUCacheIfNeeded$1;->$maxCacheSize:I

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl$createLRUCacheIfNeeded$1;->this$0:Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;

    .line 4
    .line 5
    invoke-direct {p0, p1}, Landroid/util/LruCache;-><init>(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public bridge synthetic entryRemoved(ZLjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p2, Ljava/lang/String;

    check-cast p3, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl$CacheAsset;

    check-cast p4, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl$CacheAsset;

    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl$createLRUCacheIfNeeded$1;->entryRemoved(ZLjava/lang/String;Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl$CacheAsset;Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl$CacheAsset;)V

    return-void
.end method

.method public entryRemoved(ZLjava/lang/String;Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl$CacheAsset;Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl$CacheAsset;)V
    .locals 2

    const/4 v0, 0x0

    if-eqz p3, :cond_0

    .line 2
    invoke-virtual {p3}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl$CacheAsset;->getAssetFile()Ljava/io/File;

    move-result-object p3

    goto :goto_0

    :cond_0
    move-object p3, v0

    :goto_0
    if-eqz p4, :cond_1

    .line 3
    invoke-virtual {p4}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl$CacheAsset;->getAssetFile()Ljava/io/File;

    move-result-object v0

    :cond_1
    if-eqz p1, :cond_5

    if-eqz p3, :cond_5

    .line 4
    invoke-virtual {p3, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_5

    .line 5
    invoke-virtual {p3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 6
    iget-object p1, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl$createLRUCacheIfNeeded$1;->this$0:Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;

    invoke-static {p1, p3}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;->access$parseMediaAssetInfoFromFile(Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;Ljava/io/File;)Lcom/apple/android/music/playback/model/MediaAssetInfo;

    move-result-object p1

    .line 7
    iget-object p4, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl$createLRUCacheIfNeeded$1;->this$0:Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;

    invoke-static {p4}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;->access$getListener$p(Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;)Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Listener;

    move-result-object p4

    if-eqz p4, :cond_2

    invoke-virtual {p1}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->getStoreId()J

    move-result-wide v0

    invoke-interface {p4, v0, v1, p2, p3}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Listener;->onAssetEvicted(JLjava/lang/String;Ljava/io/File;)V

    .line 8
    :cond_2
    iget-object p2, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl$createLRUCacheIfNeeded$1;->this$0:Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;

    invoke-static {p2, p1}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;->access$removeAssetIdFromCache(Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;Lcom/apple/android/music/playback/model/MediaAssetInfo;)Z

    .line 9
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 10
    invoke-virtual {p1}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->getEndpointType()I

    move-result p2

    if-eqz p2, :cond_5

    .line 11
    iget-object p2, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl$createLRUCacheIfNeeded$1;->this$0:Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;

    invoke-static {p2}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;->access$getListener$p(Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;)Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Listener;

    move-result-object p2

    if-eqz p2, :cond_3

    invoke-interface {p2, p1, p3}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Listener;->getCachedAssetAudioQuality(Lcom/apple/android/music/playback/model/MediaAssetInfo;Ljava/io/File;)Lcom/apple/android/music/playback/model/AudioQuality;

    move-result-object p2

    if-nez p2, :cond_4

    .line 12
    :cond_3
    sget-object p2, Lcom/apple/android/music/playback/model/AudioQuality;->NONE:Lcom/apple/android/music/playback/model/AudioQuality;

    .line 13
    :cond_4
    iget-object p0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl$createLRUCacheIfNeeded$1;->this$0:Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;

    invoke-static {p0}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;->access$getListener$p(Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;)Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Listener;

    move-result-object p0

    if-eqz p0, :cond_5

    const/4 p3, 0x0

    invoke-interface {p0, p1, p2, p3, p3}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheManager$Listener;->onMediaAssetCacheUpdated(Lcom/apple/android/music/playback/model/MediaAssetInfo;Lcom/apple/android/music/playback/model/AudioQuality;ZZ)V

    :cond_5
    return-void
.end method

.method public bridge synthetic sizeOf(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/String;

    check-cast p2, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl$CacheAsset;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl$createLRUCacheIfNeeded$1;->sizeOf(Ljava/lang/String;Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl$CacheAsset;)I

    move-result p0

    return p0
.end method

.method public sizeOf(Ljava/lang/String;Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl$CacheAsset;)I
    .locals 2

    if-eqz p2, :cond_0

    .line 2
    invoke-virtual {p2}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl$CacheAsset;->getAssetFile()Ljava/io/File;

    move-result-object p1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    if-eqz p2, :cond_1

    .line 3
    invoke-virtual {p2}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl$CacheAsset;->getSizeInKB()J

    move-result-wide v0

    goto :goto_1

    :cond_1
    const-wide/16 v0, 0x0

    :goto_1
    if-eqz p1, :cond_2

    .line 4
    invoke-virtual {p1}, Ljava/io/File;->getName()Ljava/lang/String;

    :cond_2
    invoke-virtual {p0}, Landroid/util/LruCache;->size()I

    long-to-int p0, v0

    return p0
.end method
