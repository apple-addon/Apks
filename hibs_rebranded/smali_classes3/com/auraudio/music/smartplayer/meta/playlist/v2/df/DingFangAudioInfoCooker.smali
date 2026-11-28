.class public Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker$ResolveUrlCommand;,
        Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker$ResolveUrlCallback;
    }
.end annotation


# static fields
.field private static final COMMAND_RESOLVE_URL:Ljava/lang/String; = "resolve_url"

.field public static final NO_PAY_SONG:I = -0x9

.field private static final TAG:Ljava/lang/String; = "cookAlbumAudio1"

.field private static final logger:Lorg/apache/log4j/Logger;

.field private static final sSupportType:[I


# instance fields
.field private mUserId:J


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    const-class v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCookedAudioInfo;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    const/16 v0, 0x65

    .line 10
    .line 11
    const/16 v1, 0x6f

    .line 12
    .line 13
    const/16 v2, 0x64

    .line 14
    .line 15
    filled-new-array {v2, v0, v1}, [I

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    sput-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker;->sSupportType:[I

    .line 20
    .line 21
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-wide/16 v0, 0x0

    .line 5
    .line 6
    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker;->mUserId:J

    .line 7
    .line 8
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker;Ljava/lang/Throwable;Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker;->onFailCallback(Ljava/lang/Throwable;Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$100(Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker;Lcom/auraudio/music/online/df/MusicInfo;Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestUrlListener;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker;->getMusicUrl(Lcom/auraudio/music/online/df/MusicInfo;Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestUrlListener;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private cookAlbumAudio1Impl(Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;Ljava/lang/String;)V
    .locals 4

    .line 1
    const-string v0, "hiby://hibymusic/content/track"

    .line 2
    .line 3
    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {}, Lcom/auraudio/music/online/h;->a()Lcom/auraudio/music/online/h;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    const-string v2, "www.dfim.com"

    .line 12
    .line 13
    invoke-virtual {v1, v2}, Lcom/auraudio/music/online/h;->b(Ljava/lang/String;)Lcom/auraudio/music/online/k;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    iget-wide v2, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;->id:J

    .line 20
    .line 21
    invoke-static {v0, v2, v3}, Landroid/content/ContentUris;->withAppendedId(Landroid/net/Uri;J)Landroid/net/Uri;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    new-instance v2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker$7;

    .line 26
    .line 27
    invoke-direct {v2, p0, p1, p2, p3}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker$7;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker;Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    const/4 p1, 0x0

    .line 31
    invoke-interface {v1, v0, p1, p1, v2}, Lcom/auraudio/music/online/k;->query(Landroid/net/Uri;Ljava/util/Map;Ljava/lang/String;Lcom/auraudio/music/online/e;)V

    .line 32
    .line 33
    .line 34
    :cond_0
    return-void
.end method

.method private cookCustomAudio(Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCustomAudioInfo;)V
    .locals 9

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
    const/4 v0, -0x4

    .line 14
    const/4 v1, 0x0

    .line 15
    invoke-interface {p1, v0, p2, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;->onResult(ILcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;)V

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
    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCookedAudioInfo;

    .line 24
    .line 25
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/user/UserManager;->currentActiveUser()Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    if-eqz v1, :cond_1

    .line 34
    .line 35
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/user/HibyUser;->isHiFiVip()Z

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    if-eqz v2, :cond_1

    .line 40
    .line 41
    const-string v2, "type=2"

    .line 42
    .line 43
    :goto_0
    move-object v8, v2

    .line 44
    goto :goto_1

    .line 45
    :cond_1
    const-string v2, "type=1"

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :goto_1
    if-eqz v0, :cond_3

    .line 49
    .line 50
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCookedAudioInfo;->getMusicInfo()Lcom/auraudio/music/online/df/MusicInfo;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    if-eqz v2, :cond_3

    .line 55
    .line 56
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCookedAudioInfo;->isExpired()Z

    .line 57
    .line 58
    .line 59
    move-result v2

    .line 60
    if-nez v2, :cond_2

    .line 61
    .line 62
    if-eqz v1, :cond_2

    .line 63
    .line 64
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCookedAudioInfo;->extra()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    invoke-virtual {v8, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    move-result v1

    .line 72
    if-eqz v1, :cond_2

    .line 73
    .line 74
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCookedAudioInfo;->uri()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 79
    .line 80
    .line 81
    move-result v1

    .line 82
    if-nez v1, :cond_2

    .line 83
    .line 84
    const/4 v1, 0x0

    .line 85
    invoke-interface {p1, v1, p2, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;->onResult(ILcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;)V

    .line 86
    .line 87
    .line 88
    goto :goto_2

    .line 89
    :cond_2
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCookedAudioInfo;->getMusicInfo()Lcom/auraudio/music/online/df/MusicInfo;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    new-instance v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker$1;

    .line 94
    .line 95
    move-object v3, v1

    .line 96
    move-object v4, p0

    .line 97
    move-object v5, p1

    .line 98
    move-object v6, p2

    .line 99
    move-object v7, v0

    .line 100
    invoke-direct/range {v3 .. v8}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker$1;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker;Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCustomAudioInfo;Lcom/auraudio/music/online/df/MusicInfo;Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    invoke-direct {p0, v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker;->getMusicUrl(Lcom/auraudio/music/online/df/MusicInfo;Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestUrlListener;)V

    .line 104
    .line 105
    .line 106
    :goto_2
    return-void

    .line 107
    :cond_3
    invoke-virtual {p0, p1, p2, v8}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker;->cookCustomAudio1Impl(Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCustomAudioInfo;Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    return-void
.end method

.method private getMusicUrl(Lcom/auraudio/music/online/df/MusicInfo;Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestUrlListener;)V
    .locals 6

    .line 1
    invoke-virtual {p1}, Lcom/auraudio/music/online/df/MusicInfo;->listenurl()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p1}, Lcom/auraudio/music/online/df/MusicInfo;->productid()J

    .line 6
    .line 7
    .line 8
    move-result-wide v1

    .line 9
    const-wide/16 v3, 0x0

    .line 10
    .line 11
    cmp-long v5, v1, v3

    .line 12
    .line 13
    if-eqz v5, :cond_0

    .line 14
    .line 15
    invoke-virtual {p1}, Lcom/auraudio/music/online/df/MusicInfo;->price()D

    .line 16
    .line 17
    .line 18
    move-result-wide v1

    .line 19
    const-wide/16 v3, 0x0

    .line 20
    .line 21
    cmpl-double v5, v1, v3

    .line 22
    .line 23
    if-lez v5, :cond_0

    .line 24
    .line 25
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;->getInstance()Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-virtual {p1}, Lcom/auraudio/music/online/df/MusicInfo;->id()J

    .line 30
    .line 31
    .line 32
    move-result-wide v2

    .line 33
    sget-object v4, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;->TRACK_ORDER_TYPE:Ljava/lang/String;

    .line 34
    .line 35
    new-instance v5, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker$6;

    .line 36
    .line 37
    invoke-direct {v5, p0, p1, p2, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker$6;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker;Lcom/auraudio/music/online/df/MusicInfo;Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestUrlListener;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v1, v2, v3, v4, v5}, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;->buyAlbumMusicStatus(JLjava/lang/String;Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestJSONObjectDataListener;)V

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/user/UserManager;->currentActiveUser()Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    const/4 v2, 0x1

    .line 53
    if-eqz v1, :cond_1

    .line 54
    .line 55
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/user/HibyUser;->isHiFiVip()Z

    .line 56
    .line 57
    .line 58
    move-result v1

    .line 59
    if-eqz v1, :cond_1

    .line 60
    .line 61
    invoke-virtual {p1}, Lcom/auraudio/music/online/df/MusicInfo;->playurl()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 66
    .line 67
    .line 68
    move-result v1

    .line 69
    if-nez v1, :cond_1

    .line 70
    .line 71
    invoke-virtual {p1}, Lcom/auraudio/music/online/df/MusicInfo;->playurl()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    invoke-interface {p2, p1, v2}, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestUrlListener;->onSuccess(Ljava/lang/String;Z)V

    .line 76
    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_1
    invoke-virtual {p1}, Lcom/auraudio/music/online/df/MusicInfo;->mp3Avail()I

    .line 80
    .line 81
    .line 82
    move-result p1

    .line 83
    if-ne p1, v2, :cond_2

    .line 84
    .line 85
    const/4 p1, 0x0

    .line 86
    invoke-interface {p2, v0, p1}, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestUrlListener;->onSuccess(Ljava/lang/String;Z)V

    .line 87
    .line 88
    .line 89
    goto :goto_0

    .line 90
    :cond_2
    new-instance p1, Ljava/lang/Throwable;

    .line 91
    .line 92
    const-string v0, "not url"

    .line 93
    .line 94
    invoke-direct {p1, v0}, Ljava/lang/Throwable;-><init>(Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    invoke-interface {p2, p1}, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestUrlListener;->onFail(Ljava/lang/Throwable;)V

    .line 98
    .line 99
    .line 100
    :goto_0
    return-void
.end method

.method private onFailCallback(Ljava/lang/Throwable;Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 4

    .line 1
    const/4 v0, -0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    if-eqz p1, :cond_3

    .line 4
    .line 5
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    if-nez v2, :cond_0

    .line 10
    .line 11
    goto :goto_1

    .line 12
    :cond_0
    :try_start_0
    new-instance v2, Lorg/json/JSONObject;

    .line 13
    .line 14
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    invoke-direct {v2, v3}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v3, "resultCode"

    .line 22
    .line 23
    invoke-virtual {v2, v3}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    const/16 v3, -0xd0

    .line 28
    .line 29
    if-eq v2, v3, :cond_2

    .line 30
    .line 31
    if-eq v2, v0, :cond_1

    .line 32
    .line 33
    const/16 v3, 0xd0

    .line 34
    .line 35
    if-eq v2, v3, :cond_2

    .line 36
    .line 37
    invoke-interface {p2, v0, p3, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;->onResult(ILcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;)V

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_1
    const/16 v2, -0xf

    .line 42
    .line 43
    invoke-interface {p2, v2, p3, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;->onResult(ILcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;)V

    .line 44
    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_2
    const/16 v2, -0xe

    .line 48
    .line 49
    invoke-interface {p2, v2, p3, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;->onResult(ILcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 50
    .line 51
    .line 52
    goto :goto_0

    .line 53
    :catch_0
    invoke-interface {p2, v0, p3, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;->onResult(ILcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;)V

    .line 54
    .line 55
    .line 56
    :goto_0
    invoke-static {}, Lcom/hiby/music/sdk/util/LogWriter;->getInstance()Lcom/hiby/music/sdk/util/LogWriter;

    .line 57
    .line 58
    .line 59
    move-result-object p2

    .line 60
    new-instance v0, Ljava/lang/StringBuilder;

    .line 61
    .line 62
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 63
    .line 64
    .line 65
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 66
    .line 67
    .line 68
    move-result-object p3

    .line 69
    invoke-virtual {p3}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object p3

    .line 73
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    const-string p3, "->"

    .line 77
    .line 78
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    invoke-virtual {p2, p1}, Lcom/hiby/music/sdk/util/LogWriter;->recordErrorLog(Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    return-void

    .line 96
    :cond_3
    :goto_1
    invoke-interface {p2, v0, p3, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;->onResult(ILcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;)V

    .line 97
    .line 98
    .line 99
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

.method public cookAlbumAudio1(Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;)V
    .locals 9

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
    const/4 v0, -0x4

    .line 14
    const/4 v1, 0x0

    .line 15
    invoke-interface {p1, v0, p2, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;->onResult(ILcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;)V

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
    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCookedAudioInfo;

    .line 24
    .line 25
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/user/UserManager;->currentActiveUser()Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    if-eqz v1, :cond_1

    .line 34
    .line 35
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/user/HibyUser;->isHiFiVip()Z

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    if-eqz v2, :cond_1

    .line 40
    .line 41
    const-string v2, "type=2"

    .line 42
    .line 43
    :goto_0
    move-object v8, v2

    .line 44
    goto :goto_1

    .line 45
    :cond_1
    const-string v2, "type=1"

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :goto_1
    if-eqz v0, :cond_3

    .line 49
    .line 50
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCookedAudioInfo;->getMusicInfo()Lcom/auraudio/music/online/df/MusicInfo;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    if-eqz v2, :cond_3

    .line 55
    .line 56
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCookedAudioInfo;->isExpired()Z

    .line 57
    .line 58
    .line 59
    move-result v2

    .line 60
    if-nez v2, :cond_2

    .line 61
    .line 62
    if-eqz v1, :cond_2

    .line 63
    .line 64
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCookedAudioInfo;->extra()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    invoke-virtual {v8, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    move-result v1

    .line 72
    if-eqz v1, :cond_2

    .line 73
    .line 74
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCookedAudioInfo;->uri()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 79
    .line 80
    .line 81
    move-result v1

    .line 82
    if-nez v1, :cond_2

    .line 83
    .line 84
    const/4 v1, 0x0

    .line 85
    invoke-interface {p1, v1, p2, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;->onResult(ILcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;)V

    .line 86
    .line 87
    .line 88
    goto :goto_2

    .line 89
    :cond_2
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCookedAudioInfo;->getMusicInfo()Lcom/auraudio/music/online/df/MusicInfo;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    new-instance v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker$5;

    .line 94
    .line 95
    move-object v3, v1

    .line 96
    move-object v4, p0

    .line 97
    move-object v5, p1

    .line 98
    move-object v6, p2

    .line 99
    move-object v7, v0

    .line 100
    invoke-direct/range {v3 .. v8}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker$5;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker;Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;Lcom/auraudio/music/online/df/MusicInfo;Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    invoke-direct {p0, v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker;->getMusicUrl(Lcom/auraudio/music/online/df/MusicInfo;Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestUrlListener;)V

    .line 104
    .line 105
    .line 106
    :goto_2
    return-void

    .line 107
    :cond_3
    invoke-direct {p0, p1, p2, v8}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker;->cookAlbumAudio1Impl(Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    return-void
.end method

.method public cookAsyn(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Landroid/os/Handler;)V
    .locals 0

    .line 11
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string p2, "Don\'t support this op"

    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public cookAsyn(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, p1, p2, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker;->cookAsyn(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)V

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
    instance-of p3, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;

    if-eqz p3, :cond_1

    .line 5
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;

    invoke-virtual {p0, p2, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker;->cookAlbumAudio1(Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;)V

    goto :goto_0

    .line 6
    :cond_1
    instance-of p3, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingSearchAudioInfo;

    if-eqz p3, :cond_2

    .line 7
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingSearchAudioInfo;

    invoke-virtual {p0, p2, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker;->cookSearchAudio1(Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingSearchAudioInfo;)V

    goto :goto_0

    .line 8
    :cond_2
    instance-of p3, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCustomAudioInfo;

    if-eqz p3, :cond_3

    .line 9
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCustomAudioInfo;

    invoke-direct {p0, p2, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker;->cookCustomAudio(Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCustomAudioInfo;)V

    goto :goto_0

    :cond_3
    if-eqz p2, :cond_4

    const/4 p3, -0x1

    const/4 v0, 0x0

    .line 10
    invoke-interface {p2, p3, p1, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;->onResult(ILcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;)V

    :cond_4
    :goto_0
    return-void
.end method

.method public cookCustomAudio1Impl(Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCustomAudioInfo;Ljava/lang/String;)V
    .locals 4

    .line 1
    const-string v0, "hiby://hibymusic/content/track"

    .line 2
    .line 3
    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {}, Lcom/auraudio/music/online/h;->a()Lcom/auraudio/music/online/h;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    const-string v2, "www.dfim.com"

    .line 12
    .line 13
    invoke-virtual {v1, v2}, Lcom/auraudio/music/online/h;->b(Ljava/lang/String;)Lcom/auraudio/music/online/k;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    iget-object v2, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCustomAudioInfo;->trackId:Ljava/lang/Long;

    .line 20
    .line 21
    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    .line 22
    .line 23
    .line 24
    move-result-wide v2

    .line 25
    invoke-static {v0, v2, v3}, Landroid/content/ContentUris;->withAppendedId(Landroid/net/Uri;J)Landroid/net/Uri;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    new-instance v2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker$4;

    .line 30
    .line 31
    invoke-direct {v2, p0, p1, p2, p3}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker$4;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker;Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCustomAudioInfo;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    const/4 p1, 0x0

    .line 35
    invoke-interface {v1, v0, p1, p1, v2}, Lcom/auraudio/music/online/k;->query(Landroid/net/Uri;Ljava/util/Map;Ljava/lang/String;Lcom/auraudio/music/online/e;)V

    .line 36
    .line 37
    .line 38
    :cond_0
    return-void
.end method

.method public cookMode(I)I
    .locals 0

    const/4 p1, 0x2

    return p1
.end method

.method public cookSearchAudio1(Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingSearchAudioInfo;)V
    .locals 9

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
    const/4 v0, -0x4

    .line 14
    const/4 v1, 0x0

    .line 15
    invoke-interface {p1, v0, p2, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;->onResult(ILcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;)V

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
    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCookedAudioInfo;

    .line 24
    .line 25
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/user/UserManager;->currentActiveUser()Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    if-eqz v1, :cond_1

    .line 34
    .line 35
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/user/HibyUser;->isHiFiVip()Z

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    if-eqz v2, :cond_1

    .line 40
    .line 41
    const-string v2, "type=2"

    .line 42
    .line 43
    :goto_0
    move-object v8, v2

    .line 44
    goto :goto_1

    .line 45
    :cond_1
    const-string v2, "type=1"

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :goto_1
    if-eqz v0, :cond_3

    .line 49
    .line 50
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCookedAudioInfo;->getMusicInfo()Lcom/auraudio/music/online/df/MusicInfo;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    if-eqz v2, :cond_3

    .line 55
    .line 56
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCookedAudioInfo;->isExpired()Z

    .line 57
    .line 58
    .line 59
    move-result v2

    .line 60
    if-nez v2, :cond_2

    .line 61
    .line 62
    if-eqz v1, :cond_2

    .line 63
    .line 64
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCookedAudioInfo;->extra()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    invoke-virtual {v8, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    move-result v1

    .line 72
    if-eqz v1, :cond_2

    .line 73
    .line 74
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCookedAudioInfo;->uri()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 79
    .line 80
    .line 81
    move-result v1

    .line 82
    if-nez v1, :cond_2

    .line 83
    .line 84
    const/4 v1, 0x0

    .line 85
    invoke-interface {p1, v1, p2, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;->onResult(ILcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;)V

    .line 86
    .line 87
    .line 88
    goto :goto_2

    .line 89
    :cond_2
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCookedAudioInfo;->getMusicInfo()Lcom/auraudio/music/online/df/MusicInfo;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    new-instance v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker$2;

    .line 94
    .line 95
    move-object v3, v1

    .line 96
    move-object v4, p0

    .line 97
    move-object v5, p1

    .line 98
    move-object v6, p2

    .line 99
    move-object v7, v0

    .line 100
    invoke-direct/range {v3 .. v8}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker$2;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker;Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingSearchAudioInfo;Lcom/auraudio/music/online/df/MusicInfo;Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    invoke-direct {p0, v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker;->getMusicUrl(Lcom/auraudio/music/online/df/MusicInfo;Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestUrlListener;)V

    .line 104
    .line 105
    .line 106
    :goto_2
    return-void

    .line 107
    :cond_3
    invoke-virtual {p0, p1, p2, v8}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker;->cookSearchAudio1Impl(Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingSearchAudioInfo;Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    return-void
.end method

.method public cookSearchAudio1Impl(Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingSearchAudioInfo;Ljava/lang/String;)V
    .locals 4

    .line 1
    const-string v0, "hiby://hibymusic/content/track"

    .line 2
    .line 3
    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {}, Lcom/auraudio/music/online/h;->a()Lcom/auraudio/music/online/h;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    const-string v2, "www.dfim.com"

    .line 12
    .line 13
    invoke-virtual {v1, v2}, Lcom/auraudio/music/online/h;->b(Ljava/lang/String;)Lcom/auraudio/music/online/k;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    iget-wide v2, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingSearchAudioInfo;->contentid:J

    .line 20
    .line 21
    invoke-static {v0, v2, v3}, Landroid/content/ContentUris;->withAppendedId(Landroid/net/Uri;J)Landroid/net/Uri;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    new-instance v2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker$3;

    .line 26
    .line 27
    invoke-direct {v2, p0, p1, p2, p3}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker$3;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker;Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingSearchAudioInfo;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    const/4 p1, 0x0

    .line 31
    invoke-interface {v1, v0, p1, p1, v2}, Lcom/auraudio/music/online/k;->query(Landroid/net/Uri;Ljava/util/Map;Ljava/lang/String;Lcom/auraudio/music/online/e;)V

    .line 32
    .line 33
    .line 34
    :cond_0
    return-void
.end method

.method public getUserId()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker;->mUserId:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public supportCookMode()I
    .locals 1

    const/4 v0, 0x2

    return v0
.end method

.method public supportType()[I
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker;->sSupportType:[I

    .line 2
    .line 3
    return-object v0
.end method
