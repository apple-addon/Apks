.class public final Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u000e\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u001f\u0010\u0008\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u001d\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u0015\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u0013\u0010\u0011\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u0010\u00a2\u0006\u0004\u0008\u0011\u0010\u0012R\u0017\u0010\u0013\u001a\u00020\u00078\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0013\u0010\u0014\u001a\u0004\u0008\u0015\u0010\u0016R\u001c\u0010\u0019\u001a\n \u0018*\u0004\u0018\u00010\u00170\u00178\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\u00178\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u001b\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u00178\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u001c\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001e\u0010\u001f\u00a8\u0006 "
    }
    d2 = {
        "Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData$Companion;",
        "",
        "<init>",
        "()V",
        "Ljava/io/File;",
        "assetInfoFile",
        "cacheDir",
        "Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData;",
        "deserializeHlsAssetData",
        "(Ljava/io/File;Ljava/io/File;)Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData;",
        "assetInfo",
        "",
        "serializing",
        "(Ljava/io/File;Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData;)V",
        "deserializing",
        "(Ljava/io/File;)Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData;",
        "Lbk/c;",
        "serializer",
        "()Lbk/c;",
        "INVALID_ASSET_DATA",
        "Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData;",
        "getINVALID_ASSET_DATA",
        "()Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData;",
        "",
        "kotlin.jvm.PlatformType",
        "TAG",
        "Ljava/lang/String;",
        "FILE_SCHEME",
        "ASSET_INFO_FILENAME",
        "Lgk/c;",
        "json",
        "Lgk/c;",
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


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData$Companion;-><init>()V

    return-void
.end method

.method private final deserializeHlsAssetData(Ljava/io/File;Ljava/io/File;)Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData;
    .locals 4

    .line 1
    const-string v0, "Invalid cache asset "

    .line 2
    .line 3
    :try_start_0
    sget-object v1, LGj/b;->b:Ljava/nio/charset/Charset;

    .line 4
    .line 5
    invoke-static {p1, v1}, Lli/d;->j(Ljava/io/File;Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    monitor-enter p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 10
    :try_start_1
    invoke-static {}, Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData;->access$getJson$cp()Lgk/c;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    sget-object v2, Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData;->Companion:Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData$Companion;

    .line 18
    .line 19
    invoke-virtual {v2}, Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData$Companion;->serializer()Lbk/c;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    invoke-virtual {v1, v3, p1}, Lgk/c;->b(Lbk/c;Ljava/lang/String;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    move-object v1, p1

    .line 28
    check-cast v1, Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData;

    .line 29
    .line 30
    invoke-virtual {v1}, Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData;->isValid()Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-nez v1, :cond_0

    .line 35
    .line 36
    invoke-virtual {v2}, Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData$Companion;->getINVALID_ASSET_DATA()Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData;

    .line 37
    .line 38
    .line 39
    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 40
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 41
    return-object p1

    .line 42
    :catch_0
    move-exception p1

    .line 43
    goto :goto_2

    .line 44
    :catchall_0
    move-exception p1

    .line 45
    goto :goto_1

    .line 46
    :cond_0
    :try_start_3
    move-object v1, p1

    .line 47
    check-cast v1, Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData;

    .line 48
    .line 49
    invoke-virtual {v1}, Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData;->getManifest()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    invoke-static {v1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    invoke-static {}, Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData;->access$getTAG$cp()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    invoke-virtual {v1}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    invoke-virtual {v1}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    const-string v2, "file"

    .line 68
    .line 69
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    move-result v1

    .line 73
    if-eqz v1, :cond_2

    .line 74
    .line 75
    new-instance v1, Ljava/io/File;

    .line 76
    .line 77
    move-object v2, p1

    .line 78
    check-cast v2, Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData;

    .line 79
    .line 80
    invoke-virtual {v2}, Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData;->getManifest()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v2

    .line 84
    invoke-direct {v1, v2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v1}, Ljava/io/File;->exists()Z

    .line 88
    .line 89
    .line 90
    move-result v1

    .line 91
    if-eqz v1, :cond_1

    .line 92
    .line 93
    goto :goto_0

    .line 94
    :cond_1
    invoke-static {p2}, Lli/d;->h(Ljava/io/File;)Z

    .line 95
    .line 96
    .line 97
    invoke-static {}, Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData;->access$getTAG$cp()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    check-cast p1, Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData;

    .line 101
    .line 102
    invoke-virtual {p1}, Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData;->getManifest()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    invoke-virtual {p2}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    new-instance p1, Ljava/lang/RuntimeException;

    .line 109
    .line 110
    invoke-virtual {p2}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object p2

    .line 114
    new-instance v1, Ljava/lang/StringBuilder;

    .line 115
    .line 116
    invoke-direct {v1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 120
    .line 121
    .line 122
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object p2

    .line 126
    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 127
    .line 128
    .line 129
    throw p1

    .line 130
    :cond_2
    :goto_0
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 131
    .line 132
    :try_start_4
    monitor-exit p0

    .line 133
    goto :goto_3

    .line 134
    :goto_1
    monitor-exit p0

    .line 135
    throw p1
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    .line 136
    :goto_2
    invoke-static {}, Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData;->access$getTAG$cp()Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData$Companion;->getINVALID_ASSET_DATA()Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData;

    .line 143
    .line 144
    .line 145
    move-result-object p0

    .line 146
    instance-of p2, p1, Ljava/util/concurrent/CancellationException;

    .line 147
    .line 148
    if-nez p2, :cond_3

    .line 149
    .line 150
    move-object p1, p0

    .line 151
    :goto_3
    check-cast p1, Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData;

    .line 152
    .line 153
    return-object p1

    .line 154
    :cond_3
    throw p1
.end method


# virtual methods
.method public final declared-synchronized deserializing(Ljava/io/File;)Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData;
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    const-string v0, "cacheDir"

    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    invoke-static {}, Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData;->access$getTAG$cp()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    new-instance v0, Ljava/io/File;

    .line 14
    .line 15
    const-string v1, "asset.nfo"

    .line 16
    .line 17
    invoke-direct {v0, p1, v1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-nez v1, :cond_0

    .line 25
    .line 26
    invoke-static {}, Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData;->access$getTAG$cp()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData$Companion;->getINVALID_ASSET_DATA()Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData;

    .line 33
    .line 34
    .line 35
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 36
    monitor-exit p0

    .line 37
    return-object p1

    .line 38
    :catchall_0
    move-exception p1

    .line 39
    goto :goto_0

    .line 40
    :cond_0
    :try_start_1
    invoke-static {}, Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData;->access$getTAG$cp()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    invoke-direct {p0, v0, p1}, Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData$Companion;->deserializeHlsAssetData(Ljava/io/File;Ljava/io/File;)Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    invoke-static {}, Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData;->access$getTAG$cp()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 54
    .line 55
    .line 56
    monitor-exit p0

    .line 57
    return-object p1

    .line 58
    :goto_0
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 59
    throw p1
.end method

.method public final getINVALID_ASSET_DATA()Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData;
    .locals 0

    .line 1
    invoke-static {}, Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData;->access$getINVALID_ASSET_DATA$cp()Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final serializer()Lbk/c;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lbk/c<",
            "Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object p0, Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData$$serializer;->INSTANCE:Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData$$serializer;

    .line 2
    .line 3
    return-object p0
.end method

.method public final serializing(Ljava/io/File;Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData;)V
    .locals 2

    .line 1
    const-string v0, "cacheDir"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "assetInfo"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Ljava/io/File;

    .line 12
    .line 13
    const-string v1, "asset.nfo"

    .line 14
    .line 15
    invoke-direct {v0, p1, v1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    monitor-enter p0

    .line 19
    :try_start_0
    invoke-static {}, Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData;->access$getJson$cp()Lgk/c;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    .line 25
    .line 26
    sget-object v1, Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData;->Companion:Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData$Companion;

    .line 27
    .line 28
    invoke-virtual {v1}, Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData$Companion;->serializer()Lbk/c;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    invoke-virtual {p1, v1, p2}, Lgk/c;->d(Lbk/c;Ljava/lang/Object;)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 36
    monitor-exit p0

    .line 37
    invoke-static {v0, p1}, Lli/d;->l(Ljava/io/File;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    return-void

    .line 41
    :catchall_0
    move-exception p1

    .line 42
    monitor-exit p0

    .line 43
    throw p1
.end method
