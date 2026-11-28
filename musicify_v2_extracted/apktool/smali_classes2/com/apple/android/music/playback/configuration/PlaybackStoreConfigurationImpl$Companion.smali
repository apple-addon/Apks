.class public final Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0008\u0010\u0006\u001a\u00020\u0005H\u0007J\u0012\u0010\u0007\u001a\u00020\u00052\u0008\u0010\u0008\u001a\u0004\u0018\u00010\tH\u0007R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\n"
    }
    d2 = {
        "Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl$Companion;",
        "",
        "<init>",
        "()V",
        "playbackStoreConfiguration",
        "Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;",
        "getInstance",
        "with",
        "mediaPlaybackPreferences",
        "Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;",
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
    invoke-direct {p0}, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl$Companion;-><init>()V

    return-void
.end method


# virtual methods
.method public final getInstance()Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;->access$getPlaybackStoreConfiguration$cp()Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    invoke-virtual {p0, v0}, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl$Companion;->with(Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;)Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0

    .line 13
    :cond_0
    return-object v0
.end method

.method public final with(Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;)Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;
    .locals 2

    .line 1
    invoke-static {}, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;->access$getPlaybackStoreConfiguration$cp()Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_2

    .line 6
    .line 7
    monitor-enter p0

    .line 8
    :try_start_0
    invoke-static {}, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;->access$getPlaybackStoreConfiguration$cp()Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-nez v0, :cond_1

    .line 13
    .line 14
    if-nez p1, :cond_0

    .line 15
    .line 16
    invoke-static {}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getInstance()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    const-string v0, "getInstance(...)"

    .line 21
    .line 22
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :catchall_0
    move-exception p1

    .line 27
    goto :goto_1

    .line 28
    :cond_0
    :goto_0
    new-instance v0, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;

    .line 29
    .line 30
    const/4 v1, 0x0

    .line 31
    invoke-direct {v0, p1, v1}, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;-><init>(Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;Lkotlin/jvm/internal/g;)V

    .line 32
    .line 33
    .line 34
    invoke-static {v0}, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;->access$setPlaybackStoreConfiguration$cp(Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;)V

    .line 35
    .line 36
    .line 37
    :cond_1
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 38
    .line 39
    monitor-exit p0

    .line 40
    goto :goto_2

    .line 41
    :goto_1
    monitor-exit p0

    .line 42
    throw p1

    .line 43
    :cond_2
    :goto_2
    invoke-static {}, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;->access$getPlaybackStoreConfiguration$cp()Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    if-eqz p0, :cond_3

    .line 48
    .line 49
    return-object p0

    .line 50
    :cond_3
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 51
    .line 52
    const-string p1, "Playback Store Configuration is unexpectedly null"

    .line 53
    .line 54
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    throw p0
.end method
