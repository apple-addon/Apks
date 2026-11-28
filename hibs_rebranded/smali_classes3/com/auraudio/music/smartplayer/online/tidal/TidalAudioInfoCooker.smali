.class public Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfoCooker;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker;


# static fields
.field private static final TAG:Ljava/lang/String; = "TidalAudioInfoCooker"

.field private static final logger:Lorg/apache/log4j/Logger;

.field private static final sSupportType:[I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfoCooker;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfoCooker;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    const/16 v0, 0x66

    .line 10
    .line 11
    filled-new-array {v0}, [I

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sput-object v0, Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfoCooker;->sSupportType:[I

    .line 16
    .line 17
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfoCooker;Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfoCooker;->cookAlbumAudio1Impl(Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private cookAlbumAudio1Impl(Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;)V
    .locals 5

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "tidal"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-object v1, p2, Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;->itemId:Ljava/lang/String;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    iget-object v1, p2, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->audioQuality:Ljava/lang/String;

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->get(Landroid/content/Context;)Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-virtual {v1, v0}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->getAsString(Ljava/lang/String;)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    if-nez v2, :cond_0

    .line 42
    .line 43
    new-instance v2, Lcom/auraudio/music/smartplayer/online/tidal/TidalCookedAudioInfo;

    .line 44
    .line 45
    invoke-direct {v2, p0, p2, v1}, Lcom/auraudio/music/smartplayer/online/tidal/TidalCookedAudioInfo;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    if-eqz p1, :cond_0

    .line 49
    .line 50
    const/4 v0, 0x0

    .line 51
    invoke-interface {p1, v0, p2, v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;->onResult(ILcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;)V

    .line 52
    .line 53
    .line 54
    return-void

    .line 55
    :cond_0
    iget-object v1, p2, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->audioQuality:Ljava/lang/String;

    .line 56
    .line 57
    const-string v2, "MQA"

    .line 58
    .line 59
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result v2

    .line 63
    if-nez v2, :cond_1

    .line 64
    .line 65
    const-string v2, "HIRES_LOSSLESS"

    .line 66
    .line 67
    iget-object v3, p2, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->audioQuality:Ljava/lang/String;

    .line 68
    .line 69
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    move-result v2

    .line 73
    if-eqz v2, :cond_2

    .line 74
    .line 75
    :cond_1
    const-string v1, "HI_RES"

    .line 76
    .line 77
    :cond_2
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->getInstance()Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    iget-object v3, p2, Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;->itemId:Ljava/lang/String;

    .line 82
    .line 83
    new-instance v4, Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfoCooker$2;

    .line 84
    .line 85
    invoke-direct {v4, p0, p1, p2, v0}, Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfoCooker$2;-><init>(Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfoCooker;Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {v2, v3, v1, v4}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->getTrackStreamUrl(Ljava/lang/String;Ljava/lang/String;Lc6/a;)V

    .line 89
    .line 90
    .line 91
    return-void
.end method


# virtual methods
.method public cook(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;
    .locals 1

    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    const-string v0, "Don\'t support this op"

    .line 4
    .line 5
    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p1
.end method

.method public cookAsyn(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Landroid/os/Handler;)V
    .locals 0

    .line 7
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string p2, "Don\'t support this op"

    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public cookAsyn(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, p1, p2, v0}, Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfoCooker;->cookAsyn(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)V

    return-void
.end method

.method public cookAsyn(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)V
    .locals 1

    .line 2
    instance-of p3, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;

    if-eqz p3, :cond_0

    .line 3
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;->audio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    move-result-object p1

    .line 4
    :cond_0
    instance-of p3, p1, Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;

    if-eqz p3, :cond_1

    .line 5
    check-cast p1, Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;

    invoke-virtual {p0, p2, p1}, Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfoCooker;->cookAudioInfo(Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;)V

    goto :goto_0

    :cond_1
    if-eqz p2, :cond_2

    const/4 p3, -0x1

    const/4 v0, 0x0

    .line 6
    invoke-interface {p2, p3, p1, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;->onResult(ILcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;)V

    :cond_2
    :goto_0
    return-void
.end method

.method public cookAudioInfo(Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;)V
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/Util;->isNetworkNormal(Landroid/content/Context;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const/4 v1, 0x0

    .line 13
    if-nez v0, :cond_1

    .line 14
    .line 15
    const/4 v0, -0x4

    .line 16
    invoke-interface {p1, v0, p2, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;->onResult(ILcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;)V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :cond_1
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->isLogin(Landroid/content/Context;)Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-nez v0, :cond_2

    .line 29
    .line 30
    const/16 v0, -0xc

    .line 31
    .line 32
    invoke-interface {p1, v0, p2, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;->onResult(ILcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;)V

    .line 33
    .line 34
    .line 35
    return-void

    .line 36
    :cond_2
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->getCookedAudioInfo()Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    check-cast v0, Lcom/auraudio/music/smartplayer/online/tidal/TidalCookedAudioInfo;

    .line 41
    .line 42
    if-eqz v0, :cond_3

    .line 43
    .line 44
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/tidal/TidalCookedAudioInfo;->getSourceDatas()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    if-eqz v1, :cond_3

    .line 49
    .line 50
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/tidal/TidalCookedAudioInfo;->isExpired()Z

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    if-nez v1, :cond_3

    .line 55
    .line 56
    new-instance v1, Lcom/auraudio/music/smartplayer/online/tidal/TidalCookedAudioInfo;

    .line 57
    .line 58
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/tidal/TidalCookedAudioInfo;->getSourceDatas()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    invoke-direct {v1, p0, p2, v0}, Lcom/auraudio/music/smartplayer/online/tidal/TidalCookedAudioInfo;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    monitor-enter p0

    .line 66
    const/4 v0, 0x0

    .line 67
    :try_start_0
    invoke-interface {p1, v0, p2, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;->onResult(ILcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;)V

    .line 68
    .line 69
    .line 70
    monitor-exit p0

    .line 71
    return-void

    .line 72
    :catchall_0
    move-exception p1

    .line 73
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 74
    throw p1

    .line 75
    :cond_3
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->getInstance()Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    new-instance v1, Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfoCooker$1;

    .line 80
    .line 81
    invoke-direct {v1, p0, p1, p2}, Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfoCooker$1;-><init>(Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfoCooker;Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->isSubscriptionHiFi(Lc6/a;)V

    .line 85
    .line 86
    .line 87
    return-void
.end method

.method public cookMode(I)I
    .locals 0

    const/4 p1, 0x2

    return p1
.end method

.method public supportCookMode()I
    .locals 1

    const/4 v0, 0x2

    return v0
.end method

.method public supportType()[I
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfoCooker;->sSupportType:[I

    .line 2
    .line 3
    return-object v0
.end method
