.class public final Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0010\t\n\u0002\u0008\u0007\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0017\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002\u00a2\u0006\u0004\u0008\u000c\u0010\rR\u001c\u0010\u0010\u001a\n \u000f*\u0004\u0018\u00010\u000e0\u000e8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u0013\u0010\u0014R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0015\u0010\u0016R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0017\u0010\u0018\u00a8\u0006\u0019"
    }
    d2 = {
        "Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController$Companion;",
        "",
        "<init>",
        "()V",
        "Landroid/content/Context;",
        "context",
        "LE3/b;",
        "getDatabaseProvider",
        "(Landroid/content/Context;)LE3/b;",
        "Lcom/apple/android/music/playback/player/MediaPlayerContext;",
        "playerContext",
        "LG3/r;",
        "getCache",
        "(Lcom/apple/android/music/playback/player/MediaPlayerContext;)LG3/r;",
        "",
        "kotlin.jvm.PlatformType",
        "TAG",
        "Ljava/lang/String;",
        "",
        "MAX_CACHE_SIZE",
        "J",
        "databaseProvider",
        "LE3/b;",
        "cache",
        "LG3/r;",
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
    invoke-direct {p0}, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController$Companion;-><init>()V

    return-void
.end method

.method public static final synthetic access$getCache(Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController$Companion;Lcom/apple/android/music/playback/player/MediaPlayerContext;)LG3/r;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController$Companion;->getCache(Lcom/apple/android/music/playback/player/MediaPlayerContext;)LG3/r;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final getCache(Lcom/apple/android/music/playback/player/MediaPlayerContext;)LG3/r;
    .locals 5

    .line 1
    invoke-static {}, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->access$getCache$cp()LG3/r;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_4

    .line 6
    .line 7
    monitor-enter p0

    .line 8
    :try_start_0
    invoke-static {}, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->access$getCache$cp()LG3/r;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-nez v0, :cond_3

    .line 13
    .line 14
    sget-object v0, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->Companion:Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController$Companion;

    .line 15
    .line 16
    invoke-interface {p1}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->getAssetCacheDirectory()Ljava/io/File;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    const/4 v2, 0x0

    .line 21
    if-eqz v1, :cond_0

    .line 22
    .line 23
    invoke-virtual {v1}, Ljava/io/File;->getParent()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    goto :goto_0

    .line 28
    :catchall_0
    move-exception p1

    .line 29
    goto :goto_2

    .line 30
    :cond_0
    move-object v1, v2

    .line 31
    :goto_0
    if-eqz v1, :cond_2

    .line 32
    .line 33
    new-instance v1, Ljava/io/File;

    .line 34
    .line 35
    invoke-interface {p1}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->getAssetCacheDirectory()Ljava/io/File;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    if-eqz v3, :cond_1

    .line 40
    .line 41
    invoke-virtual {v3}, Ljava/io/File;->getParent()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    :cond_1
    sget-object v3, Ljava/io/File;->separator:Ljava/lang/String;

    .line 46
    .line 47
    new-instance v4, Ljava/lang/StringBuilder;

    .line 48
    .line 49
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    const-string v2, "simple_playback_cache"

    .line 59
    .line 60
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    invoke-direct {v1, v2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    invoke-interface {p1}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->getApplicationContext()Landroid/content/Context;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    const-string v2, "getApplicationContext(...)"

    .line 75
    .line 76
    invoke-static {p1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    invoke-direct {v0, p1}, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController$Companion;->getDatabaseProvider(Landroid/content/Context;)LE3/b;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    new-instance v0, LG3/r;

    .line 84
    .line 85
    new-instance v2, LG3/o;

    .line 86
    .line 87
    invoke-direct {v2}, LG3/o;-><init>()V

    .line 88
    .line 89
    .line 90
    invoke-direct {v0, v1, v2, p1}, LG3/r;-><init>(Ljava/io/File;LG3/o;LE3/b;)V

    .line 91
    .line 92
    .line 93
    invoke-static {v0}, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->access$setCache$cp(LG3/r;)V

    .line 94
    .line 95
    .line 96
    goto :goto_1

    .line 97
    :cond_2
    invoke-static {}, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->access$getTAG$cp()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 101
    .line 102
    const-string v0, "context cache directory is null or has no parent, cannot create playback cache."

    .line 103
    .line 104
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    throw p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 108
    :cond_3
    :goto_1
    monitor-exit p0

    .line 109
    return-object v0

    .line 110
    :goto_2
    monitor-exit p0

    .line 111
    throw p1

    .line 112
    :cond_4
    return-object v0
.end method

.method private final getDatabaseProvider(Landroid/content/Context;)LE3/b;
    .locals 4

    .line 1
    invoke-static {}, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->access$getDatabaseProvider$cp()LE3/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    monitor-enter p0

    .line 8
    :try_start_0
    invoke-static {}, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->access$getDatabaseProvider$cp()LE3/b;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    new-instance v0, LE3/b;

    .line 15
    .line 16
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    const-string v1, "exoplayer_internal.db"

    .line 21
    .line 22
    const/4 v2, 0x0

    .line 23
    const/4 v3, 0x1

    .line 24
    invoke-direct {v0, p1, v1, v2, v3}, Landroid/database/sqlite/SQLiteOpenHelper;-><init>(Landroid/content/Context;Ljava/lang/String;Landroid/database/sqlite/SQLiteDatabase$CursorFactory;I)V

    .line 25
    .line 26
    .line 27
    invoke-static {v0}, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->access$setDatabaseProvider$cp(LE3/b;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :catchall_0
    move-exception p1

    .line 32
    goto :goto_1

    .line 33
    :cond_0
    :goto_0
    monitor-exit p0

    .line 34
    return-object v0

    .line 35
    :goto_1
    monitor-exit p0

    .line 36
    throw p1

    .line 37
    :cond_1
    return-object v0
.end method
