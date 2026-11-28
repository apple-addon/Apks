.class public Lcom/auraudio/music/smartplayer/online/qobuz/QobuzAudioInfoCooker;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker;


# static fields
.field private static FORMAT_24BIT:I

.field private static FORMAT_24BIT_176K:I

.field private static FORMAT_FLAC:I

.field private static FORMAT_MP3:I

.field private static final logger:Lorg/apache/log4j/Logger;

.field private static final sSupportType:[I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzAudioInfoCooker;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzAudioInfoCooker;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    const/16 v0, 0x67

    .line 10
    .line 11
    filled-new-array {v0}, [I

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sput-object v0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzAudioInfoCooker;->sSupportType:[I

    .line 16
    .line 17
    const/4 v0, 0x5

    .line 18
    sput v0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzAudioInfoCooker;->FORMAT_MP3:I

    .line 19
    .line 20
    const/4 v0, 0x6

    .line 21
    sput v0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzAudioInfoCooker;->FORMAT_FLAC:I

    .line 22
    .line 23
    const/4 v0, 0x7

    .line 24
    sput v0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzAudioInfoCooker;->FORMAT_24BIT:I

    .line 25
    .line 26
    const/16 v0, 0x1b

    .line 27
    .line 28
    sput v0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzAudioInfoCooker;->FORMAT_24BIT_176K:I

    .line 29
    .line 30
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

.method private cookAlbumAudio1Impl(Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;Lcom/auraudio/music/smartplayer/online/qobuz/QobuzAudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)V
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/online/h;->a()Lcom/auraudio/music/online/h;

    .line 2
    .line 3
    .line 4
    move-result-object p3

    .line 5
    const-string v0, "www.qobuz.com"

    .line 6
    .line 7
    invoke-virtual {p3, v0}, Lcom/auraudio/music/online/h;->b(Ljava/lang/String;)Lcom/auraudio/music/online/k;

    .line 8
    .line 9
    .line 10
    move-result-object p3

    .line 11
    check-cast p3, Lcom/auraudio/music/online/qobuz/QobuzProvider;

    .line 12
    .line 13
    new-instance v0, Ljava/lang/StringBuilder;

    .line 14
    .line 15
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->quality()I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    const-string v1, ""

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    new-instance v2, Ljava/lang/StringBuilder;

    .line 35
    .line 36
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 37
    .line 38
    .line 39
    iget-object v3, p2, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzAudioInfo;->itemId:Ljava/lang/String;

    .line 40
    .line 41
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    new-instance v2, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzAudioInfoCooker$1;

    .line 52
    .line 53
    invoke-direct {v2, p0, p1, p2}, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzAudioInfoCooker$1;-><init>(Lcom/auraudio/music/smartplayer/online/qobuz/QobuzAudioInfoCooker;Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;Lcom/auraudio/music/smartplayer/online/qobuz/QobuzAudioInfo;)V

    .line 54
    .line 55
    .line 56
    const-string p1, "stream"

    .line 57
    .line 58
    invoke-virtual {p3, v1, v0, p1, v2}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->getFileUrl(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc6/a;)V

    .line 59
    .line 60
    .line 61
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
    invoke-virtual {p0, p1, p2, v0}, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzAudioInfoCooker;->cookAsyn(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)V

    return-void
.end method

.method public cookAsyn(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)V
    .locals 1

    .line 2
    instance-of v0, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;

    if-eqz v0, :cond_0

    .line 3
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;->audio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    move-result-object p1

    .line 4
    :cond_0
    instance-of v0, p1, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzAudioInfo;

    if-eqz v0, :cond_1

    .line 5
    check-cast p1, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzAudioInfo;

    invoke-virtual {p0, p2, p1, p3}, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzAudioInfoCooker;->cookAudioInfo(Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;Lcom/auraudio/music/smartplayer/online/qobuz/QobuzAudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)V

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

.method public cookAudioInfo(Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;Lcom/auraudio/music/smartplayer/online/qobuz/QobuzAudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/Util;->isNetworkNormal(Landroid/content/Context;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    const/4 p3, -0x4

    .line 14
    const/4 v0, 0x0

    .line 15
    invoke-interface {p1, p3, p2, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;->onResult(ILcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;)V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->getCookedAudioInfo()Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    check-cast v0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzCookedAudioInfo;

    .line 24
    .line 25
    if-eqz v0, :cond_2

    .line 26
    .line 27
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzCookedAudioInfo;->getSourceDatas()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    if-eqz v1, :cond_2

    .line 32
    .line 33
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzCookedAudioInfo;->isExpired()Z

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    if-nez v1, :cond_2

    .line 38
    .line 39
    new-instance p3, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzCookedAudioInfo;

    .line 40
    .line 41
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzCookedAudioInfo;->getSourceDatas()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-direct {p3, p0, p2, v0}, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzCookedAudioInfo;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    monitor-enter p0

    .line 49
    if-eqz p1, :cond_1

    .line 50
    .line 51
    const/4 v0, 0x0

    .line 52
    :try_start_0
    invoke-interface {p1, v0, p2, p3}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;->onResult(ILcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;)V

    .line 53
    .line 54
    .line 55
    goto :goto_0

    .line 56
    :catchall_0
    move-exception p1

    .line 57
    goto :goto_1

    .line 58
    :cond_1
    :goto_0
    monitor-exit p0

    .line 59
    return-void

    .line 60
    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 61
    throw p1

    .line 62
    :cond_2
    invoke-direct {p0, p1, p2, p3}, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzAudioInfoCooker;->cookAlbumAudio1Impl(Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;Lcom/auraudio/music/smartplayer/online/qobuz/QobuzAudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)V

    .line 63
    .line 64
    .line 65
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
    sget-object v0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzAudioInfoCooker;->sSupportType:[I

    .line 2
    .line 3
    return-object v0
.end method
