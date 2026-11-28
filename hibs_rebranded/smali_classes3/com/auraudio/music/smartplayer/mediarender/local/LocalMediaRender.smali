.class public Lcom/auraudio/music/smartplayer/mediarender/local/LocalMediaRender;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/mediarender/IMediaRender;


# static fields
.field private static final TAG:Ljava/lang/String; = "LocalMediaRender"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public currentOutputBits()I
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer;->getOutputBits()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public currentOutputFormat()I
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer;->getOutputFormat()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public currentOutputSampleRate()F
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer;->getOutputSampleRate()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    int-to-float v0, v0

    .line 10
    return v0
.end method

.method public onMoveToBackground()V
    .locals 0

    return-void
.end method

.method public onMoveToForeground()V
    .locals 0

    return-void
.end method

.method public render(Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;)V
    .locals 2

    const/4 v0, 0x0

    const/4 v1, 0x0

    .line 68
    invoke-virtual {p0, p1, v0, v1}, Lcom/auraudio/music/smartplayer/mediarender/local/LocalMediaRender;->render(Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;ILjava/lang/String;)V

    return-void
.end method

.method public render(Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;ILjava/lang/String;)V
    .locals 10

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    move-result-object v7

    .line 2
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->audioEntry()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioEntry;

    move-result-object v0

    if-nez v0, :cond_0

    return-void

    .line 3
    :cond_0
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioEntry;->getUri()Ljava/lang/String;

    move-result-object v1

    if-nez v1, :cond_1

    return-void

    .line 4
    :cond_1
    const-string v2, "smb"

    invoke-virtual {v1, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v2

    const-string v3, "http"

    const-string v4, "[common]"

    if-nez v2, :cond_2

    invoke-virtual {v1, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_3

    .line 5
    :cond_2
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    .line 6
    :cond_3
    instance-of v2, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFanAudioEntry;

    const-string v5, "initVector"

    if-eqz v2, :cond_4

    .line 7
    move-object v2, v0

    check-cast v2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFanAudioEntry;

    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFanAudioEntry;->needRequestToken()Z

    move-result v2

    if-eqz v2, :cond_9

    .line 8
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->uri()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    goto/16 :goto_2

    .line 9
    :cond_4
    instance-of v2, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/sony/SonyAudioEntry;

    const-string v6, "securityKey"

    const-string v8, "sony_select"

    if-eqz v2, :cond_8

    .line 10
    :try_start_0
    move-object v2, v0

    check-cast v2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/sony/SonyAudioEntry;

    .line 11
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioEntry;->getExtra()Ljava/lang/String;

    move-result-object v9

    invoke-static {v9}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v9

    if-nez v9, :cond_6

    .line 12
    invoke-static {p3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v3

    if-eqz v3, :cond_5

    .line 13
    new-instance v3, Lorg/json/JSONObject;

    invoke-direct {v3}, Lorg/json/JSONObject;-><init>()V

    goto :goto_0

    :catch_0
    move-exception v2

    goto :goto_1

    :catch_1
    move-exception v2

    goto :goto_1

    .line 14
    :cond_5
    new-instance v3, Lorg/json/JSONObject;

    invoke-direct {v3, p3}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 15
    :goto_0
    invoke-virtual {v3, v8, v8}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 16
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/sony/SonyAudioEntry;->getSecurityKey()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v3, v6, v8}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 17
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/sony/SonyAudioEntry;->getInitVector()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v3, v5, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 18
    invoke-virtual {v3}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object p3

    .line 19
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/sony/SonyAudioEntry;->getUrl()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    goto :goto_2

    .line 20
    :cond_6
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioEntry;->getUri()Ljava/lang/String;

    move-result-object v6

    .line 21
    invoke-virtual {v6, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_7

    .line 22
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioEntry;->getUri()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    goto :goto_2

    .line 23
    :cond_7
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioEntry;->getUri()Ljava/lang/String;

    move-result-object v1
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    .line 24
    :goto_1
    invoke-static {v2}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    goto :goto_2

    .line 25
    :cond_8
    instance-of v2, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/sony/SonyLocalAudioEntry;

    if-eqz v2, :cond_9

    .line 26
    move-object v2, v0

    check-cast v2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/sony/SonyLocalAudioEntry;

    .line 27
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioEntry;->getExtra()Ljava/lang/String;

    move-result-object v3

    .line 28
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v4

    if-nez v4, :cond_9

    .line 29
    :try_start_1
    new-instance v4, Lorg/json/JSONObject;

    invoke-direct {v4, v3}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 30
    invoke-virtual {v4, v8, v8}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 31
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/sony/SonyLocalAudioEntry;->getSecurityKey()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v4, v6, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 32
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/sony/SonyLocalAudioEntry;->getInitVector()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v4, v5, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 33
    invoke-virtual {v4}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object p3

    .line 34
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/sony/SonyLocalAudioEntry;->getUrl()Ljava/lang/String;

    move-result-object v1
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_2

    goto :goto_2

    :catch_2
    move-exception v2

    .line 35
    invoke-static {v2}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 36
    :cond_9
    :goto_2
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->origin()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    move-result-object v2

    .line 37
    invoke-virtual {v7, v2}, Lcom/auraudio/music/smartplayer/SmartPlayer;->setCurrentPlayingAudioInfo(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 38
    instance-of v3, v2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    const/4 v4, 0x0

    const/4 v6, -0x1

    if-eqz v3, :cond_11

    .line 39
    check-cast v2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->fromWhere()Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    move-result-object v3

    .line 40
    sget-object v8, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->ISO:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    if-ne v3, v8, :cond_a

    .line 41
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->index()I

    move-result v4

    goto :goto_6

    .line 42
    :cond_a
    sget-object v8, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->CUE:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    if-ne v3, v8, :cond_c

    .line 43
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->startLocation()I

    move-result v3

    if-ge p2, v3, :cond_b

    move p2, v3

    .line 44
    :cond_b
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->length()I

    move-result v2

    if-lez v2, :cond_10

    :goto_3
    add-int v6, v2, v3

    goto :goto_6

    .line 45
    :cond_c
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->startLocation()I

    move-result v3

    if-eqz v3, :cond_e

    .line 46
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->length()I

    move-result p2

    if-lez p2, :cond_d

    add-int v6, p2, v3

    :cond_d
    move p2, v3

    .line 47
    :cond_e
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->uri()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    move-result-object v2

    const-string v3, ".hsc"

    invoke-virtual {v2, v3}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_10

    .line 48
    :try_start_2
    invoke-static {p3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v2

    if-eqz v2, :cond_f

    .line 49
    new-instance v2, Lorg/json/JSONObject;

    invoke-direct {v2}, Lorg/json/JSONObject;-><init>()V

    goto :goto_4

    :catch_3
    move-exception v2

    goto :goto_5

    .line 50
    :cond_f
    new-instance v2, Lorg/json/JSONObject;

    invoke-direct {v2, p3}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 51
    :goto_4
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;->getInstance()Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;

    move-result-object v3

    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;->getIvValue()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v5, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 52
    invoke-virtual {v2}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object p3
    :try_end_2
    .catch Lorg/json/JSONException; {:try_start_2 .. :try_end_2} :catch_3

    goto :goto_6

    .line 53
    :goto_5
    invoke-static {v2}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    :cond_10
    :goto_6
    move v2, p2

    move v3, v6

    move-object v6, p3

    goto/16 :goto_8

    .line 54
    :cond_11
    instance-of v3, v2, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;

    if-eqz v3, :cond_13

    .line 55
    check-cast v2, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;

    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->startLocation()I

    move-result v3

    if-eqz v3, :cond_10

    .line 56
    iget p2, v2, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->duration:I

    if-lez p2, :cond_12

    add-int v6, p2, v3

    :cond_12
    move p2, v3

    goto :goto_6

    .line 57
    :cond_13
    instance-of v3, v2, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;

    if-eqz v3, :cond_18

    .line 58
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->fromWhere()Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    move-result-object v3

    .line 59
    sget-object v5, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->ISO:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    if-ne v3, v5, :cond_14

    .line 60
    check-cast v2, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;

    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->index()I

    move-result v2

    move-object v6, p3

    move v4, v2

    const/4 v3, -0x1

    move v2, p2

    goto :goto_8

    .line 61
    :cond_14
    sget-object v5, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->CUE:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    if-ne v3, v5, :cond_16

    .line 62
    check-cast v2, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;

    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->getStartLocation()I

    move-result v3

    if-ge p2, v3, :cond_15

    move p2, v3

    .line 63
    :cond_15
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->length()I

    move-result v2

    if-lez v2, :cond_10

    goto/16 :goto_3

    .line 64
    :cond_16
    check-cast v2, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;

    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->getStartLocation()I

    move-result v3

    if-eqz v3, :cond_18

    .line 65
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->length()I

    move-result p2

    if-lez p2, :cond_17

    add-int/2addr p2, v3

    move-object v6, p3

    move v2, v3

    move v3, p2

    goto :goto_8

    :cond_17
    move-object v6, p3

    move v2, v3

    :goto_7
    const/4 v3, -0x1

    goto :goto_8

    :cond_18
    move v2, p2

    move-object v6, p3

    goto :goto_7

    .line 66
    :goto_8
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioEntry;->getExtra()Ljava/lang/String;

    move-result-object v5

    move-object v0, v7

    invoke-virtual/range {v0 .. v6}, Lcom/auraudio/music/smartplayer/SmartPlayer;->play(Ljava/lang/String;IIILjava/lang/String;Ljava/lang/String;)Z

    .line 67
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->toAudioItem()Lcom/auraudio/music/smartplayer/meta/AudioItem;

    move-result-object p1

    invoke-virtual {v7, p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->notifyMeta(Lcom/auraudio/music/smartplayer/meta/AudioItem;)V

    return-void
.end method
