.class final Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl$CacheAsset;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "CacheAsset"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000e\n\u0000\u0008\u0082\u0008\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\t\u0010\u000c\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\r\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0002\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0008\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\n\u0010\u000b\u00a8\u0006\u0016"
    }
    d2 = {
        "Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl$CacheAsset;",
        "",
        "sizeInKB",
        "",
        "assetFile",
        "Ljava/io/File;",
        "<init>",
        "(JLjava/io/File;)V",
        "getSizeInKB",
        "()J",
        "getAssetFile",
        "()Ljava/io/File;",
        "component1",
        "component2",
        "copy",
        "equals",
        "",
        "other",
        "hashCode",
        "",
        "toString",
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


# instance fields
.field private final assetFile:Ljava/io/File;

.field private final sizeInKB:J


# direct methods
.method public constructor <init>(JLjava/io/File;)V
    .locals 1

    .line 1
    const-string v0, "assetFile"

    .line 2
    .line 3
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-wide p1, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl$CacheAsset;->sizeInKB:J

    .line 10
    .line 11
    iput-object p3, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl$CacheAsset;->assetFile:Ljava/io/File;

    .line 12
    .line 13
    return-void
.end method

.method public static synthetic copy$default(Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl$CacheAsset;JLjava/io/File;ILjava/lang/Object;)Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl$CacheAsset;
    .locals 0

    .line 1
    and-int/lit8 p5, p4, 0x1

    .line 2
    .line 3
    if-eqz p5, :cond_0

    .line 4
    .line 5
    iget-wide p1, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl$CacheAsset;->sizeInKB:J

    .line 6
    .line 7
    :cond_0
    and-int/lit8 p4, p4, 0x2

    .line 8
    .line 9
    if-eqz p4, :cond_1

    .line 10
    .line 11
    iget-object p3, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl$CacheAsset;->assetFile:Ljava/io/File;

    .line 12
    .line 13
    :cond_1
    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl$CacheAsset;->copy(JLjava/io/File;)Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl$CacheAsset;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method


# virtual methods
.method public final component1()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl$CacheAsset;->sizeInKB:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final component2()Ljava/io/File;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl$CacheAsset;->assetFile:Ljava/io/File;

    .line 2
    .line 3
    return-object p0
.end method

.method public final copy(JLjava/io/File;)Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl$CacheAsset;
    .locals 0

    .line 1
    const-string p0, "assetFile"

    .line 2
    .line 3
    invoke-static {p3, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl$CacheAsset;

    .line 7
    .line 8
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl$CacheAsset;-><init>(JLjava/io/File;)V

    .line 9
    .line 10
    .line 11
    return-object p0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 7

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl$CacheAsset;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 9
    .line 10
    return v2

    .line 11
    :cond_1
    check-cast p1, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl$CacheAsset;

    .line 12
    .line 13
    iget-wide v3, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl$CacheAsset;->sizeInKB:J

    .line 14
    .line 15
    iget-wide v5, p1, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl$CacheAsset;->sizeInKB:J

    .line 16
    .line 17
    cmp-long v1, v3, v5

    .line 18
    .line 19
    if-eqz v1, :cond_2

    .line 20
    .line 21
    return v2

    .line 22
    :cond_2
    iget-object p0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl$CacheAsset;->assetFile:Ljava/io/File;

    .line 23
    .line 24
    iget-object p1, p1, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl$CacheAsset;->assetFile:Ljava/io/File;

    .line 25
    .line 26
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result p0

    .line 30
    if-nez p0, :cond_3

    .line 31
    .line 32
    return v2

    .line 33
    :cond_3
    return v0
.end method

.method public final getAssetFile()Ljava/io/File;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl$CacheAsset;->assetFile:Ljava/io/File;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSizeInKB()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl$CacheAsset;->sizeInKB:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public hashCode()I
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl$CacheAsset;->sizeInKB:J

    .line 2
    .line 3
    invoke-static {v0, v1}, Ljava/lang/Long;->hashCode(J)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    mul-int/lit8 v0, v0, 0x1f

    .line 8
    .line 9
    iget-object p0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl$CacheAsset;->assetFile:Ljava/io/File;

    .line 10
    .line 11
    invoke-virtual {p0}, Ljava/io/File;->hashCode()I

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    add-int/2addr p0, v0

    .line 16
    return p0
.end method

.method public toString()Ljava/lang/String;
    .locals 4

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl$CacheAsset;->sizeInKB:J

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/playback/player/cache/MediaAssetCacheControl$CacheAsset;->assetFile:Ljava/io/File;

    .line 4
    .line 5
    new-instance v2, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    const-string v3, "CacheAsset(sizeInKB="

    .line 8
    .line 9
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v2, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    const-string v0, ", assetFile="

    .line 16
    .line 17
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string p0, ")"

    .line 24
    .line 25
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    return-object p0
.end method
