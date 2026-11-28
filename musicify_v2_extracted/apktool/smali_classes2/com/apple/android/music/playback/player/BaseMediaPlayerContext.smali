.class abstract Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/playback/player/MediaPlayerContext;
.implements Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences$Listener;


# static fields
.field private static final ASSET_CACHE_DIRECTORY_NAME:Ljava/lang/String; = "playback_assets"

.field private static final FOOTHILL_CACHE_DIRECTORY_NAME:Ljava/lang/String; = "foothill"

.field private static final PLAYBACK_QUEUE_STORAGE_DIRECTORY_NAME:Ljava/lang/String; = "playback_queue"

.field private static final PLAYER_STORAGE_DIRECTORY_NAME:Ljava/lang/String; = "player"

.field private static final TAG:Ljava/lang/String; = "BaseContext"


# instance fields
.field final applicationContext:Landroid/content/Context;

.field private assetInfoRefreshListener:Lcom/apple/android/music/playback/player/MediaPlayerContext$AssetInfoRefreshListener;

.field private final connectivityChecker:Lcom/apple/android/music/playback/connectivity/ConnectivityChecker;

.field private final connectivityManager:Landroid/net/ConnectivityManager;

.field private final displayRect:Landroid/graphics/Rect;

.field private final listeners:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Lcom/apple/android/music/playback/player/MediaPlayerContext$Listener;",
            ">;"
        }
    .end annotation
.end field

.field protected playbackAudioConfiguration:Lcom/apple/android/music/playback/configurations/PlaybackAudioConfiguration;

.field protected playbackStoreConfiguration:Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;

.field private final preferences:Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

.field private shouldSuppressDrc:Z

.field private final windowManager:Landroid/view/WindowManager;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/playback/connectivity/ConnectivityChecker;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->connectivityChecker:Lcom/apple/android/music/playback/connectivity/ConnectivityChecker;

    .line 5
    .line 6
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Llb/a;->a()LCk/b0;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iget-object v0, v0, LCk/b0;->a:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v0, Landroid/content/Context;

    .line 17
    .line 18
    iput-object v0, p0, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->applicationContext:Landroid/content/Context;

    .line 19
    .line 20
    const-string v1, "connectivity"

    .line 21
    .line 22
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    check-cast v1, Landroid/net/ConnectivityManager;

    .line 27
    .line 28
    iput-object v1, p0, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->connectivityManager:Landroid/net/ConnectivityManager;

    .line 29
    .line 30
    const-string v1, "window"

    .line 31
    .line 32
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    check-cast v0, Landroid/view/WindowManager;

    .line 37
    .line 38
    iput-object v0, p0, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->windowManager:Landroid/view/WindowManager;

    .line 39
    .line 40
    new-instance v0, Landroid/graphics/Rect;

    .line 41
    .line 42
    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    .line 43
    .line 44
    .line 45
    iput-object v0, p0, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->displayRect:Landroid/graphics/Rect;

    .line 46
    .line 47
    new-instance v0, Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 48
    .line 49
    invoke-direct {v0}, Ljava/util/concurrent/CopyOnWriteArraySet;-><init>()V

    .line 50
    .line 51
    .line 52
    iput-object v0, p0, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->listeners:Ljava/util/Set;

    .line 53
    .line 54
    invoke-static {}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getInstance()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    iput-object v0, p0, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->preferences:Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 59
    .line 60
    invoke-virtual {v0, p1}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->setConnectivityChecker(Lcom/apple/android/music/playback/connectivity/ConnectivityChecker;)V

    .line 61
    .line 62
    .line 63
    invoke-static {v0}, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;->with(Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;)Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    iput-object p1, p0, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->playbackStoreConfiguration:Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;

    .line 68
    .line 69
    new-instance p1, Lcom/apple/android/music/playback/configuration/PlaybackAudioConfigurationImpl;

    .line 70
    .line 71
    invoke-direct {p1}, Lcom/apple/android/music/playback/configuration/PlaybackAudioConfigurationImpl;-><init>()V

    .line 72
    .line 73
    .line 74
    iput-object p1, p0, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->playbackAudioConfiguration:Lcom/apple/android/music/playback/configurations/PlaybackAudioConfiguration;

    .line 75
    .line 76
    invoke-virtual {v0, p0}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->addListener(Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences$Listener;)V

    .line 77
    .line 78
    .line 79
    return-void
.end method

.method private static deleteFile(Ljava/io/File;)Z
    .locals 4

    .line 1
    invoke-virtual {p0}, Ljava/io/File;->isDirectory()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/io/File;->listFiles()[Ljava/io/File;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    array-length v1, v0

    .line 14
    const/4 v2, 0x0

    .line 15
    :goto_0
    if-ge v2, v1, :cond_1

    .line 16
    .line 17
    aget-object v3, v0, v2

    .line 18
    .line 19
    invoke-static {v3}, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->deleteFile(Ljava/io/File;)Z

    .line 20
    .line 21
    .line 22
    move-result v3

    .line 23
    if-nez v3, :cond_0

    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    :goto_1
    invoke-virtual {p0}, Ljava/io/File;->delete()Z

    .line 30
    .line 31
    .line 32
    move-result p0

    .line 33
    return p0
.end method


# virtual methods
.method public addListener(Lcom/apple/android/music/playback/player/MediaPlayerContext$Listener;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->listeners:Ljava/util/Set;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public canMakeNetworkRequestWithCurrentConditions()Z
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->connectivityChecker:Lcom/apple/android/music/playback/connectivity/ConnectivityChecker;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/apple/android/music/playback/connectivity/ConnectivityChecker;->isConnectedToInternet()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->connectivityChecker:Lcom/apple/android/music/playback/connectivity/ConnectivityChecker;

    .line 8
    .line 9
    invoke-interface {v1}, Lcom/apple/android/music/playback/connectivity/ConnectivityChecker;->isMobileConnected()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->isConnectedToWifi()Z

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    if-nez v2, :cond_0

    .line 18
    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    iget-object p0, p0, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->preferences:Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->isCellularDataEnabled()Z

    .line 24
    .line 25
    .line 26
    move-result p0

    .line 27
    if-nez p0, :cond_0

    .line 28
    .line 29
    const/4 p0, 0x0

    .line 30
    return p0

    .line 31
    :cond_0
    return v0
.end method

.method public canPlayItemWithCurrentRestrictions(Lcom/apple/android/music/playback/model/PlayerMediaItem;)Z
    .locals 5

    .line 1
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->isExplicitContent()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    instance-of v1, p1, Lcom/apple/android/music/playback/model/PlayerRadioMediaItem;

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    const/4 v3, 0x0

    .line 9
    if-eqz v1, :cond_2

    .line 10
    .line 11
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->isExplicitContent()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_1

    .line 16
    .line 17
    move-object v0, p1

    .line 18
    check-cast v0, Lcom/apple/android/music/playback/model/PlayerRadioMediaItem;

    .line 19
    .line 20
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerRadioMediaItem;->isExplicitStation()Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    move v0, v3

    .line 28
    goto :goto_1

    .line 29
    :cond_1
    :goto_0
    move v0, v2

    .line 30
    :cond_2
    :goto_1
    if-eqz v0, :cond_3

    .line 31
    .line 32
    iget-object v0, p0, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->preferences:Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 33
    .line 34
    invoke-virtual {v0}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->isExplicitContentAllowed()Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-nez v0, :cond_3

    .line 39
    .line 40
    return v3

    .line 41
    :cond_3
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getExplicitContentRating()I

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getType()I

    .line 46
    .line 47
    .line 48
    move-result v1

    .line 49
    const/4 v4, 0x2

    .line 50
    if-eq v1, v4, :cond_a

    .line 51
    .line 52
    const/4 v4, 0x3

    .line 53
    if-eq v1, v4, :cond_8

    .line 54
    .line 55
    const/4 v4, 0x4

    .line 56
    if-eq v1, v4, :cond_6

    .line 57
    .line 58
    const/4 v0, 0x6

    .line 59
    if-eq v1, v0, :cond_a

    .line 60
    .line 61
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->isExplicitContent()Z

    .line 62
    .line 63
    .line 64
    move-result p1

    .line 65
    if-eqz p1, :cond_5

    .line 66
    .line 67
    iget-object p0, p0, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->preferences:Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 68
    .line 69
    invoke-virtual {p0}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->isExplicitContentAllowed()Z

    .line 70
    .line 71
    .line 72
    move-result p0

    .line 73
    if-eqz p0, :cond_4

    .line 74
    .line 75
    goto :goto_2

    .line 76
    :cond_4
    return v3

    .line 77
    :cond_5
    :goto_2
    return v2

    .line 78
    :cond_6
    iget-object p0, p0, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->preferences:Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 79
    .line 80
    invoke-virtual {p0}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getTvShowMaxRatingAllowed()I

    .line 81
    .line 82
    .line 83
    move-result p0

    .line 84
    if-gt v0, p0, :cond_7

    .line 85
    .line 86
    return v2

    .line 87
    :cond_7
    return v3

    .line 88
    :cond_8
    iget-object p0, p0, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->preferences:Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 89
    .line 90
    invoke-virtual {p0}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getMovieMaxRatingAllowed()I

    .line 91
    .line 92
    .line 93
    move-result p0

    .line 94
    if-gt v0, p0, :cond_9

    .line 95
    .line 96
    return v2

    .line 97
    :cond_9
    return v3

    .line 98
    :cond_a
    iget-object p0, p0, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->playbackStoreConfiguration:Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;

    .line 99
    .line 100
    invoke-interface {p0}, Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;->areMusicVideosAllowed()Z

    .line 101
    .line 102
    .line 103
    move-result p0

    .line 104
    return p0
.end method

.method public canPlayVideoFlavorType(Ljava/lang/String;)Z
    .locals 4

    .line 1
    const-string v0, "480p"

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    if-nez v0, :cond_6

    .line 9
    .line 10
    const-string v0, "sdmv"

    .line 11
    .line 12
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    goto :goto_1

    .line 19
    :cond_0
    const-string v0, "720p"

    .line 20
    .line 21
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    const/4 v2, 0x0

    .line 26
    if-nez v0, :cond_2

    .line 27
    .line 28
    const-string v0, "hdmv"

    .line 29
    .line 30
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    if-eqz p1, :cond_1

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    return v2

    .line 38
    :cond_2
    :goto_0
    iget-object p1, p0, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->windowManager:Landroid/view/WindowManager;

    .line 39
    .line 40
    invoke-interface {p1}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    iget-object v0, p0, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->displayRect:Landroid/graphics/Rect;

    .line 45
    .line 46
    invoke-virtual {p1, v0}, Landroid/view/Display;->getRectSize(Landroid/graphics/Rect;)V

    .line 47
    .line 48
    .line 49
    iget-object p1, p0, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->displayRect:Landroid/graphics/Rect;

    .line 50
    .line 51
    invoke-virtual {p1}, Landroid/graphics/Rect;->width()I

    .line 52
    .line 53
    .line 54
    move-result p1

    .line 55
    iget-object p0, p0, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->displayRect:Landroid/graphics/Rect;

    .line 56
    .line 57
    invoke-virtual {p0}, Landroid/graphics/Rect;->height()I

    .line 58
    .line 59
    .line 60
    move-result p0

    .line 61
    const/16 v0, 0x2d0

    .line 62
    .line 63
    const/16 v3, 0x500

    .line 64
    .line 65
    if-le p1, p0, :cond_4

    .line 66
    .line 67
    if-lt p1, v3, :cond_3

    .line 68
    .line 69
    if-lt p0, v0, :cond_3

    .line 70
    .line 71
    return v1

    .line 72
    :cond_3
    return v2

    .line 73
    :cond_4
    if-lt p0, v3, :cond_5

    .line 74
    .line 75
    if-lt p1, v0, :cond_5

    .line 76
    .line 77
    return v1

    .line 78
    :cond_5
    return v2

    .line 79
    :cond_6
    :goto_1
    return v1
.end method

.method public canWriteToPlaybackCache()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->preferences:Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->isPlaybackCacheWritable()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public clearData()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->getAssetCacheDirectory()Ljava/io/File;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-static {v0}, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->deleteFile(Ljava/io/File;)Z

    .line 8
    .line 9
    .line 10
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->getPlaybackQueueStorageDirectory()Ljava/io/File;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    invoke-static {v0}, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->deleteFile(Ljava/io/File;)Z

    .line 17
    .line 18
    .line 19
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->applicationContext:Landroid/content/Context;

    .line 20
    .line 21
    invoke-interface {p0}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->getPlaybackQueueDatabaseName()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {v0, v1}, Landroid/content/Context;->deleteDatabase(Ljava/lang/String;)Z

    .line 26
    .line 27
    .line 28
    iget-object p0, p0, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->preferences:Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 29
    .line 30
    invoke-virtual {p0}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->clear()V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public getAcceptLanguage()Ljava/lang/String;
    .locals 2

    .line 1
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p0}, Ljava/util/Locale;->getCountry()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-virtual {p0}, Ljava/lang/String;->isEmpty()Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    return-object v0

    .line 20
    :cond_0
    const-string v1, "-"

    .line 21
    .line 22
    invoke-static {v0, v1, p0}, LJ3/e;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    return-object p0
.end method

.method public getAgeVerificationExpirationDate()J
    .locals 2

    .line 1
    const-wide/16 v0, -0x1

    .line 2
    .line 3
    return-wide v0
.end method

.method public getApplicationContext()Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->applicationContext:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public getAssetCacheDirectory()Ljava/io/File;
    .locals 2

    .line 1
    new-instance v0, Ljava/io/File;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->getCacheRootDirectory()Ljava/io/File;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v1, "playback_assets"

    .line 8
    .line 9
    invoke-direct {v0, p0, v1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    if-nez p0, :cond_1

    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/io/File;->mkdirs()Z

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    if-eqz p0, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const/4 p0, 0x0

    .line 26
    return-object p0

    .line 27
    :cond_1
    :goto_0
    return-object v0
.end method

.method public getAssetCacheSize()J
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->preferences:Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getAssetCacheSize()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public getAssetInfoRefreshListener()Lcom/apple/android/music/playback/player/MediaPlayerContext$AssetInfoRefreshListener;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->assetInfoRefreshListener:Lcom/apple/android/music/playback/player/MediaPlayerContext$AssetInfoRefreshListener;

    .line 2
    .line 3
    return-object p0
.end method

.method public getAudioQualitySetting()Lcom/apple/android/music/playback/model/AudioQuality;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->canMakeNetworkRequestWithCurrentConditions()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->preferences:Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getWifiAudioQuality()Lcom/apple/android/music/playback/model/AudioQuality;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->connectivityChecker:Lcom/apple/android/music/playback/connectivity/ConnectivityChecker;

    .line 15
    .line 16
    invoke-interface {v0}, Lcom/apple/android/music/playback/connectivity/ConnectivityChecker;->isWifiConnected()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    iget-object p0, p0, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->preferences:Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 23
    .line 24
    invoke-virtual {p0}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getWifiAudioQuality()Lcom/apple/android/music/playback/model/AudioQuality;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    return-object p0

    .line 29
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->connectivityChecker:Lcom/apple/android/music/playback/connectivity/ConnectivityChecker;

    .line 30
    .line 31
    invoke-interface {v0}, Lcom/apple/android/music/playback/connectivity/ConnectivityChecker;->isMobileConnected()Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-eqz v0, :cond_2

    .line 36
    .line 37
    iget-object p0, p0, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->preferences:Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 38
    .line 39
    invoke-virtual {p0}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getCellularAudioQuality()Lcom/apple/android/music/playback/model/AudioQuality;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    return-object p0

    .line 44
    :cond_2
    sget-object p0, Lcom/apple/android/music/playback/model/AudioQuality;->HIGH_QUALITY:Lcom/apple/android/music/playback/model/AudioQuality;

    .line 45
    .line 46
    return-object p0
.end method

.method public abstract getCacheRootDirectory()Ljava/io/File;
.end method

.method public getConnectivityChecker()Lcom/apple/android/music/playback/connectivity/ConnectivityChecker;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->connectivityChecker:Lcom/apple/android/music/playback/connectivity/ConnectivityChecker;

    .line 2
    .line 3
    return-object p0
.end method

.method public getCrossFadeDuration()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->preferences:Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getCrossFadeDuration()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public getCrossFadeState()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->preferences:Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getCrossFadeState()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public getDolbyAtmosState()Lcom/apple/android/music/playback/model/DolbyAtmosState;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->preferences:Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getDolbyAtmosState()Lcom/apple/android/music/playback/model/DolbyAtmosState;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getFairPlaySubscriptionInformation()Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public abstract getFileRootDirectory()Ljava/io/File;
.end method

.method public getFootHillCacheDirectory()Ljava/io/File;
    .locals 2

    .line 1
    new-instance v0, Ljava/io/File;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->getCacheRootDirectory()Ljava/io/File;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v1, "foothill"

    .line 8
    .line 9
    invoke-direct {v0, p0, v1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    if-nez p0, :cond_1

    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/io/File;->mkdirs()Z

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    if-eqz p0, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const/4 p0, 0x0

    .line 26
    return-object p0

    .line 27
    :cond_1
    :goto_0
    return-object v0
.end method

.method public getForceSelectedTrackVariants()Ljava/util/Set;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->preferences:Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getForcedTrackSelectionVariants()Ljava/util/Set;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getHlsVariant(Z)I
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->getAudioQualitySetting()Lcom/apple/android/music/playback/model/AudioQuality;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object p0, p0, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->preferences:Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getDolbyAtmosState()Lcom/apple/android/music/playback/model/DolbyAtmosState;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-virtual {p0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    invoke-static {p0}, Lcom/apple/android/music/playback/model/DolbyAtmosState;->valueOf(Ljava/lang/String;)Lcom/apple/android/music/playback/model/DolbyAtmosState;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    invoke-static {}, Lcom/apple/android/music/util/AudioDeviceCapabilities;->isDolbyAtmosAvailable()Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    invoke-virtual {p0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    if-nez p1, :cond_1

    .line 31
    .line 32
    sget-object p1, Lcom/apple/android/music/playback/model/DolbyAtmosState;->ALWAYS_ON:Lcom/apple/android/music/playback/model/DolbyAtmosState;

    .line 33
    .line 34
    if-eq p0, p1, :cond_0

    .line 35
    .line 36
    sget-object p1, Lcom/apple/android/music/playback/model/DolbyAtmosState;->AUTOMATIC:Lcom/apple/android/music/playback/model/DolbyAtmosState;

    .line 37
    .line 38
    if-ne p0, p1, :cond_1

    .line 39
    .line 40
    if-eqz v1, :cond_1

    .line 41
    .line 42
    :cond_0
    const/4 p0, 0x4

    .line 43
    goto :goto_0

    .line 44
    :cond_1
    sget-object p0, Lcom/apple/android/music/playback/model/AudioQuality;->HIGH_QUALITY:Lcom/apple/android/music/playback/model/AudioQuality;

    .line 45
    .line 46
    invoke-virtual {p0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result p0

    .line 54
    if-eqz p0, :cond_2

    .line 55
    .line 56
    const/4 p0, 0x1

    .line 57
    goto :goto_0

    .line 58
    :cond_2
    sget-object p0, Lcom/apple/android/music/playback/model/AudioQuality;->LOSSLESS:Lcom/apple/android/music/playback/model/AudioQuality;

    .line 59
    .line 60
    invoke-virtual {p0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result p0

    .line 68
    if-eqz p0, :cond_3

    .line 69
    .line 70
    const/4 p0, 0x2

    .line 71
    goto :goto_0

    .line 72
    :cond_3
    sget-object p0, Lcom/apple/android/music/playback/model/AudioQuality;->HIGH_RES_LOSSLESS:Lcom/apple/android/music/playback/model/AudioQuality;

    .line 73
    .line 74
    invoke-virtual {p0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    move-result p0

    .line 82
    if-eqz p0, :cond_4

    .line 83
    .line 84
    const/4 p0, 0x3

    .line 85
    goto :goto_0

    .line 86
    :cond_4
    const/4 p0, 0x0

    .line 87
    :goto_0
    return p0
.end method

.method public getPlaybackAudioConfiguration()Lcom/apple/android/music/playback/configurations/PlaybackAudioConfiguration;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->playbackAudioConfiguration:Lcom/apple/android/music/playback/configurations/PlaybackAudioConfiguration;

    .line 2
    .line 3
    return-object p0
.end method

.method public getPlaybackQueueStorageDirectory()Ljava/io/File;
    .locals 2

    .line 1
    new-instance v0, Ljava/io/File;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->getCacheRootDirectory()Ljava/io/File;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v1, "playback_queue"

    .line 8
    .line 9
    invoke-direct {v0, p0, v1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    if-nez p0, :cond_1

    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/io/File;->mkdirs()Z

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    if-eqz p0, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const/4 p0, 0x0

    .line 26
    return-object p0

    .line 27
    :cond_1
    :goto_0
    return-object v0
.end method

.method public getPlaybackStoreConfiguration()Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->playbackStoreConfiguration:Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;

    .line 2
    .line 3
    return-object p0
.end method

.method public getPlaybackStoreConfigurationProxy()Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationProxy;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationProxy;->Companion:Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationProxy$Companion;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationProxy$Companion;->with(Lcom/apple/android/music/playback/player/MediaPlayerContext;)Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationProxy;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getPlayerStorageDirectory()Ljava/io/File;
    .locals 2

    .line 1
    new-instance v0, Ljava/io/File;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->applicationContext:Landroid/content/Context;

    .line 4
    .line 5
    invoke-virtual {p0}, Landroid/content/Context;->getCacheDir()Ljava/io/File;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const-string v1, "player"

    .line 10
    .line 11
    invoke-direct {v0, p0, v1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    if-nez p0, :cond_1

    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/io/File;->mkdirs()Z

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    if-eqz p0, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/4 p0, 0x0

    .line 28
    return-object p0

    .line 29
    :cond_1
    :goto_0
    return-object v0
.end method

.method public getPreferredVariant(Z)I
    .locals 6

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->getAudioQualitySetting()Lcom/apple/android/music/playback/model/AudioQuality;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object p0, p0, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->preferences:Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getDolbyAtmosState()Lcom/apple/android/music/playback/model/DolbyAtmosState;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-static {}, Lcom/apple/android/music/util/AudioDeviceCapabilities;->isDolbyAtmosAvailable()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    const-string v2, "audio/eac3"

    .line 16
    .line 17
    const/4 v3, 0x0

    .line 18
    invoke-static {v2, v3}, Lcom/apple/android/music/util/AudioDeviceCapabilities;->b(Ljava/lang/String;Lcom/google/android/exoplayer2/audio/AudioCapabilities;)Z

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    const-string v4, "audio/ac3"

    .line 23
    .line 24
    invoke-static {v4, v3}, Lcom/apple/android/music/util/AudioDeviceCapabilities;->b(Ljava/lang/String;Lcom/google/android/exoplayer2/audio/AudioCapabilities;)Z

    .line 25
    .line 26
    .line 27
    move-result v3

    .line 28
    const/4 v4, 0x0

    .line 29
    const/4 v5, 0x1

    .line 30
    if-eqz v3, :cond_0

    .line 31
    .line 32
    if-eqz v2, :cond_0

    .line 33
    .line 34
    move v2, v5

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    move v2, v4

    .line 37
    :goto_0
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    if-eqz p1, :cond_4

    .line 44
    .line 45
    sget-object p1, Lcom/apple/android/music/playback/model/DolbyAtmosState;->OFF:Lcom/apple/android/music/playback/model/DolbyAtmosState;

    .line 46
    .line 47
    if-eq p0, p1, :cond_1

    .line 48
    .line 49
    if-eqz v1, :cond_1

    .line 50
    .line 51
    move v1, v5

    .line 52
    goto :goto_1

    .line 53
    :cond_1
    move v1, v4

    .line 54
    :goto_1
    if-eq p0, p1, :cond_2

    .line 55
    .line 56
    if-eqz v2, :cond_2

    .line 57
    .line 58
    move p0, v5

    .line 59
    goto :goto_2

    .line 60
    :cond_2
    move p0, v4

    .line 61
    :goto_2
    if-eqz v1, :cond_3

    .line 62
    .line 63
    const/4 p0, 0x4

    .line 64
    return p0

    .line 65
    :cond_3
    if-eqz p0, :cond_4

    .line 66
    .line 67
    const/4 p0, 0x5

    .line 68
    return p0

    .line 69
    :cond_4
    sget-object p0, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext$1;->$SwitchMap$com$apple$android$music$playback$model$AudioQuality:[I

    .line 70
    .line 71
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 72
    .line 73
    .line 74
    move-result p1

    .line 75
    aget p0, p0, p1

    .line 76
    .line 77
    if-eq p0, v5, :cond_6

    .line 78
    .line 79
    const/4 p1, 0x2

    .line 80
    if-eq p0, p1, :cond_5

    .line 81
    .line 82
    const/4 p1, 0x3

    .line 83
    if-eq p0, p1, :cond_5

    .line 84
    .line 85
    return v4

    .line 86
    :cond_5
    return p1

    .line 87
    :cond_6
    return v5
.end method

.method public getShouldSuppressDrc()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->shouldSuppressDrc:Z

    .line 2
    .line 3
    return p0
.end method

.method public isAssetCacheEnabled()Z
    .locals 4

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->preferences:Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getAssetCacheSize()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    const-wide/16 v2, 0x0

    .line 8
    .line 9
    cmp-long p0, v0, v2

    .line 10
    .line 11
    if-lez p0, :cond_0

    .line 12
    .line 13
    const/4 p0, 0x1

    .line 14
    return p0

    .line 15
    :cond_0
    const/4 p0, 0x0

    .line 16
    return p0
.end method

.method public isAtmosEnabled()Z
    .locals 4

    .line 1
    sget-object v0, Lcom/apple/android/music/playback/model/DolbyAtmosState;->ALWAYS_ON:Lcom/apple/android/music/playback/model/DolbyAtmosState;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->getDolbyAtmosState()Lcom/apple/android/music/playback/model/DolbyAtmosState;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, 0x1

    .line 9
    if-ne v0, v1, :cond_0

    .line 10
    .line 11
    move v0, v3

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move v0, v2

    .line 14
    :goto_0
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->isEnhancedAudioEnabled()Z

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    if-eqz p0, :cond_1

    .line 19
    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    return v3

    .line 23
    :cond_1
    return v2
.end method

.method public isBitStreamSwitchingEnabled()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->preferences:Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->isBitStreamSwitchingEnabled()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public isConnectedToWifi()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->connectivityChecker:Lcom/apple/android/music/playback/connectivity/ConnectivityChecker;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/connectivity/ConnectivityChecker;->isWifiConnected()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public isEnhancedAudioEnabled()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->playbackStoreConfiguration:Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;->isEnhancedAudioEnabled()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public isExplicitContentAllowed()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->preferences:Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->isExplicitContentAllowed()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public isForceTrackSelectionEnabled()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->preferences:Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->isForceTrackSelectionEnabled()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public isHighBitrateAtmosEnabled()Z
    .locals 3

    .line 1
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Llb/a;->c()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    sget-object v0, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 10
    .line 11
    invoke-virtual {p0, v0}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    const-string v1, "toLowerCase(...)"

    .line 16
    .line 17
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    const-string v2, "GM"

    .line 21
    .line 22
    invoke-virtual {v2, v0}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    const/4 v1, 0x0

    .line 30
    invoke-static {p0, v0, v1}, LGj/A;->F(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 31
    .line 32
    .line 33
    move-result p0

    .line 34
    xor-int/lit8 p0, p0, 0x1

    .line 35
    .line 36
    return p0
.end method

.method public isHlsStreamingEnabled()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->isLosslessEnabled()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->isAtmosEnabled()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_1

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->shouldStreamHlsAlways()Z

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    if-eqz p0, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 p0, 0x0

    .line 21
    return p0

    .line 22
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 23
    return p0
.end method

.method public isHostReachable(Ljava/lang/String;)Z
    .locals 5

    .line 1
    const/4 p0, 0x0

    .line 2
    const/4 v0, 0x0

    .line 3
    :try_start_0
    new-instance v1, Ljava/net/URL;

    .line 4
    .line 5
    const-string v2, "^http:"

    .line 6
    .line 7
    const-string v3, "https:"

    .line 8
    .line 9
    invoke-virtual {p1, v2, v3}, Ljava/lang/String;->replaceFirst(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-direct {v1, p1}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v1}, Ljava/net/URL;->openConnection()Ljava/net/URLConnection;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    check-cast p1, Ljavax/net/ssl/HttpsURLConnection;
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 21
    .line 22
    :try_start_1
    invoke-virtual {p1, p0}, Ljava/net/HttpURLConnection;->setInstanceFollowRedirects(Z)V

    .line 23
    .line 24
    .line 25
    const/16 v0, 0x3e8

    .line 26
    .line 27
    invoke-virtual {p1, v0}, Ljava/net/URLConnection;->setConnectTimeout(I)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p1, v0}, Ljava/net/URLConnection;->setReadTimeout(I)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p1, p0}, Ljava/net/URLConnection;->setUseCaches(Z)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p1}, Ljava/net/URLConnection;->getInputStream()Ljava/io/InputStream;

    .line 37
    .line 38
    .line 39
    invoke-virtual {p1}, Ljava/net/HttpURLConnection;->getResponseCode()I

    .line 40
    .line 41
    .line 42
    move-result v0
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 43
    const/16 v1, 0xc8

    .line 44
    .line 45
    if-ne v0, v1, :cond_0

    .line 46
    .line 47
    const/4 p0, 0x1

    .line 48
    :cond_0
    invoke-virtual {p1}, Ljava/net/HttpURLConnection;->disconnect()V

    .line 49
    .line 50
    .line 51
    return p0

    .line 52
    :catchall_0
    move-exception p0

    .line 53
    move-object v0, p1

    .line 54
    goto :goto_1

    .line 55
    :catch_0
    move-exception v0

    .line 56
    goto :goto_0

    .line 57
    :catchall_1
    move-exception p0

    .line 58
    goto :goto_1

    .line 59
    :catch_1
    move-exception p1

    .line 60
    move-object v4, v0

    .line 61
    move-object v0, p1

    .line 62
    move-object p1, v4

    .line 63
    :goto_0
    :try_start_2
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 64
    .line 65
    .line 66
    if-eqz p1, :cond_1

    .line 67
    .line 68
    invoke-virtual {p1}, Ljava/net/HttpURLConnection;->disconnect()V

    .line 69
    .line 70
    .line 71
    :cond_1
    return p0

    .line 72
    :goto_1
    if-eqz v0, :cond_2

    .line 73
    .line 74
    invoke-virtual {v0}, Ljava/net/HttpURLConnection;->disconnect()V

    .line 75
    .line 76
    .line 77
    :cond_2
    throw p0
.end method

.method public isLosslessEnabled()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->preferences:Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->isLosslessEnabled()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->isEnhancedAudioEnabled()Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    const/4 p0, 0x1

    .line 16
    return p0

    .line 17
    :cond_0
    const/4 p0, 0x0

    .line 18
    return p0
.end method

.method public isSubscriptionEnabled()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->preferences:Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getSubscriptionStatus()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    const/4 p0, 0x1

    .line 10
    return p0

    .line 11
    :cond_0
    const/4 p0, 0x0

    .line 12
    return p0
.end method

.method public isVolumeNormalizationEnabled()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->preferences:Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->isVolumeNormalizationEnabled()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public onAssetCacheSizeChanged()V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->listeners:Ljava/util/Set;

    .line 2
    .line 3
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Lcom/apple/android/music/playback/player/MediaPlayerContext$Listener;

    .line 18
    .line 19
    invoke-interface {v0}, Lcom/apple/android/music/playback/player/MediaPlayerContext$Listener;->onAssetCacheSizeChanged()V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    return-void
.end method

.method public onAudioQualityChanged()V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->listeners:Ljava/util/Set;

    .line 2
    .line 3
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Lcom/apple/android/music/playback/player/MediaPlayerContext$Listener;

    .line 18
    .line 19
    invoke-interface {v0}, Lcom/apple/android/music/playback/player/MediaPlayerContext$Listener;->onAudioQualityChanged()V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    return-void
.end method

.method public onContentRestrictionPreferencesChanged()V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->listeners:Ljava/util/Set;

    .line 2
    .line 3
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Lcom/apple/android/music/playback/player/MediaPlayerContext$Listener;

    .line 18
    .line 19
    invoke-interface {v0}, Lcom/apple/android/music/playback/player/MediaPlayerContext$Listener;->onContentRestrictionsChanged()V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    return-void
.end method

.method public onVolumeNormalizationChanged()V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->listeners:Ljava/util/Set;

    .line 2
    .line 3
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Lcom/apple/android/music/playback/player/MediaPlayerContext$Listener;

    .line 18
    .line 19
    invoke-interface {v0}, Lcom/apple/android/music/playback/player/MediaPlayerContext$Listener;->onVolumeNormalizationChanged()V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    return-void
.end method

.method public pingAppleCaptivePortal()Z
    .locals 2

    .line 1
    invoke-static {}, Ljava/lang/Runtime;->getRuntime()Ljava/lang/Runtime;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const/4 v0, 0x0

    .line 6
    :try_start_0
    const-string v1, "/system/bin/ping -c 1 captive.apple.com"

    .line 7
    .line 8
    invoke-virtual {p0, v1}, Ljava/lang/Runtime;->exec(Ljava/lang/String;)Ljava/lang/Process;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-virtual {p0}, Ljava/lang/Process;->waitFor()I

    .line 13
    .line 14
    .line 15
    move-result p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 16
    if-nez p0, :cond_0

    .line 17
    .line 18
    const/4 v0, 0x1

    .line 19
    :cond_0
    return v0

    .line 20
    :catch_0
    move-exception p0

    .line 21
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    return v0
.end method

.method public removeListener(Lcom/apple/android/music/playback/player/MediaPlayerContext$Listener;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->listeners:Ljava/util/Set;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setAssetInfoRefreshListener(Lcom/apple/android/music/playback/player/MediaPlayerContext$AssetInfoRefreshListener;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->assetInfoRefreshListener:Lcom/apple/android/music/playback/player/MediaPlayerContext$AssetInfoRefreshListener;

    .line 2
    .line 3
    return-void
.end method

.method public setBitStreamSwitching(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->preferences:Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->setBitStreamSwitching(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setShouldSuppressDrc(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->shouldSuppressDrc:Z

    .line 2
    .line 3
    return-void
.end method

.method public setUseDefaultBandwidthMeter(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->preferences:Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->setUseDefaultBandwidthMeter(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public shouldPlayHighQualityAssetOnCellular()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->preferences:Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->isHighQualityOnCellularEnabled()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public shouldStreamHlsAlways()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->preferences:Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->shouldAlwaysPlayHLS()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public shouldUseLeaseForSubscriptionPlayback()Z
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->preferences:Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getSubscriptionStatus()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    const/4 v0, 0x1

    .line 8
    if-ne p0, v0, :cond_0

    .line 9
    .line 10
    return v0

    .line 11
    :cond_0
    const/4 p0, 0x0

    .line 12
    return p0
.end method

.method public useDefaultBandwidthMeter()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/BaseMediaPlayerContext;->preferences:Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->useDefaultBandwidthMeter()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method
