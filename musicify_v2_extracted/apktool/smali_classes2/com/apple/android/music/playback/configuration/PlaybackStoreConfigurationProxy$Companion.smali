.class public final Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationProxy$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationProxy;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0008R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\t"
    }
    d2 = {
        "Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationProxy$Companion;",
        "",
        "<init>",
        "()V",
        "playbackStoreConfigurationProxy",
        "Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationProxy;",
        "with",
        "playerContext",
        "Lcom/apple/android/music/playback/player/MediaPlayerContext;",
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
    invoke-direct {p0}, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationProxy$Companion;-><init>()V

    return-void
.end method


# virtual methods
.method public final with(Lcom/apple/android/music/playback/player/MediaPlayerContext;)Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationProxy;
    .locals 2

    .line 1
    const-string v0, "playerContext"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationProxy;->access$getPlaybackStoreConfigurationProxy$cp()Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationProxy;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-static {}, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationProxy;->access$getPlaybackStoreConfigurationProxy$cp()Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationProxy;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    return-object p0

    .line 20
    :cond_0
    monitor-enter p0

    .line 21
    :try_start_0
    invoke-static {}, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationProxy;->access$getPlaybackStoreConfigurationProxy$cp()Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationProxy;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    if-nez v0, :cond_1

    .line 26
    .line 27
    new-instance v0, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationProxy;

    .line 28
    .line 29
    const/4 v1, 0x0

    .line 30
    invoke-direct {v0, p1, v1}, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationProxy;-><init>(Lcom/apple/android/music/playback/player/MediaPlayerContext;Lkotlin/jvm/internal/g;)V

    .line 31
    .line 32
    .line 33
    invoke-static {v0}, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationProxy;->access$setPlaybackStoreConfigurationProxy$cp(Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationProxy;)V

    .line 34
    .line 35
    .line 36
    invoke-static {}, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationProxy;->access$getPlaybackStoreConfigurationProxy$cp()Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationProxy;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :catchall_0
    move-exception p1

    .line 45
    goto :goto_1

    .line 46
    :cond_1
    invoke-static {}, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationProxy;->access$getPlaybackStoreConfigurationProxy$cp()Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationProxy;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 51
    .line 52
    .line 53
    :goto_0
    monitor-exit p0

    .line 54
    return-object p1

    .line 55
    :goto_1
    monitor-exit p0

    .line 56
    throw p1
.end method
