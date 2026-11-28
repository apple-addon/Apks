.class public Lcom/auraudio/music/smartplayer/online/tidal/TidalCookedAudioInfo;
.super Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;
.source "SourceFile"


# instance fields
.field private mEntryList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioEntry;",
            ">;"
        }
    .end annotation
.end field

.field private sourceDatas:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalCookedAudioInfo;->sourceDatas:Ljava/lang/String;

    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/tidal/TidalCookedAudioInfo;->generateExpireEndTime()V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public detail()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/tidal/TidalCookedAudioInfo;->toAudioItem()Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    new-instance v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;

    .line 8
    .line 9
    invoke-direct {v1, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;-><init>(Lcom/auraudio/music/smartplayer/meta/AudioItem;)V

    .line 10
    .line 11
    .line 12
    iput-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->mAudioDetail:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;

    .line 13
    .line 14
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->mAudioDetail:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;

    .line 15
    .line 16
    return-object v0
.end method

.method public extra()Ljava/lang/String;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public generateExpireEndTime()V
    .locals 4

    .line 1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/tidal/TidalCookedAudioInfo;->getExpireTime()J

    .line 6
    .line 7
    .line 8
    move-result-wide v2

    .line 9
    add-long/2addr v0, v2

    .line 10
    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->mExpriedEndTime:J

    .line 11
    .line 12
    return-void
.end method

.method public getExpireTime()J
    .locals 2

    const-wide/16 v0, 0x0

    return-wide v0
.end method

.method public getSourceDatas()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalCookedAudioInfo;->sourceDatas:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public isExpired()Z
    .locals 5

    .line 1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    iget-wide v2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->mExpriedEndTime:J

    .line 6
    .line 7
    cmp-long v4, v0, v2

    .line 8
    .line 9
    if-ltz v4, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    :goto_0
    return v0
.end method

.method public sourceList()Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioEntry;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalCookedAudioInfo;->mEntryList:Ljava/util/List;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_2

    .line 10
    .line 11
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalCookedAudioInfo;->mEntryList:Ljava/util/List;

    .line 17
    .line 18
    :try_start_0
    new-instance v0, Lorg/json/JSONObject;

    .line 19
    .line 20
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalCookedAudioInfo;->sourceDatas:Ljava/lang/String;

    .line 21
    .line 22
    invoke-direct {v0, v1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    const-string v1, "url"

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v0
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 31
    goto :goto_0

    .line 32
    :catch_0
    move-exception v0

    .line 33
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 34
    .line 35
    .line 36
    const-string v0, ""

    .line 37
    .line 38
    :goto_0
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    if-eqz v1, :cond_1

    .line 43
    .line 44
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalCookedAudioInfo;->mEntryList:Ljava/util/List;

    .line 45
    .line 46
    return-object v0

    .line 47
    :cond_1
    new-instance v1, Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioEntry;

    .line 48
    .line 49
    const/4 v2, 0x0

    .line 50
    invoke-direct {v1, v0, v2}, Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioEntry;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalCookedAudioInfo;->mEntryList:Ljava/util/List;

    .line 54
    .line 55
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalCookedAudioInfo;->mEntryList:Ljava/util/List;

    .line 59
    .line 60
    return-object v0
.end method

.method public toAudioItem()Lcom/auraudio/music/smartplayer/meta/AudioItem;
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->mAudio:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->origin()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;

    .line 11
    .line 12
    new-instance v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 13
    .line 14
    invoke-direct {v1}, Lcom/auraudio/music/smartplayer/meta/AudioItem;-><init>()V

    .line 15
    .line 16
    .line 17
    iget-object v2, v0, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->name:Ljava/lang/String;

    .line 18
    .line 19
    iput-object v2, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->name:Ljava/lang/String;

    .line 20
    .line 21
    iget v2, v0, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->duration:I

    .line 22
    .line 23
    iput v2, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->length:I

    .line 24
    .line 25
    iget v2, v0, Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;->trackNumber:I

    .line 26
    .line 27
    iput v2, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->trackno:I

    .line 28
    .line 29
    const/4 v2, 0x0

    .line 30
    iput v2, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->startLocation:I

    .line 31
    .line 32
    const-wide/16 v3, 0x0

    .line 33
    .line 34
    iput-wide v3, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->size:J

    .line 35
    .line 36
    const/4 v5, 0x0

    .line 37
    iput-object v5, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->comment:Ljava/lang/String;

    .line 38
    .line 39
    iget-object v6, v0, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->album:Ljava/lang/String;

    .line 40
    .line 41
    iput-object v6, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->album:Ljava/lang/String;

    .line 42
    .line 43
    iget-object v6, v0, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->artist:Ljava/lang/String;

    .line 44
    .line 45
    iput-object v6, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->artist:Ljava/lang/String;

    .line 46
    .line 47
    iput-object v5, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->style:Ljava/lang/String;

    .line 48
    .line 49
    iput-object v5, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->year:Ljava/lang/String;

    .line 50
    .line 51
    iput-wide v3, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->bitRate:J

    .line 52
    .line 53
    const-wide/32 v6, 0xac44

    .line 54
    .line 55
    .line 56
    iput-wide v6, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->sampleRate:J

    .line 57
    .line 58
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->origin()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 59
    .line 60
    .line 61
    move-result-object v6

    .line 62
    invoke-virtual {v6}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->sampleSize()I

    .line 63
    .line 64
    .line 65
    move-result v6

    .line 66
    iput v6, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->sampleSize:I

    .line 67
    .line 68
    const/4 v6, 0x2

    .line 69
    iput v6, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->channel:I

    .line 70
    .line 71
    :try_start_0
    new-instance v6, Lorg/json/JSONObject;

    .line 72
    .line 73
    iget-object v7, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalCookedAudioInfo;->sourceDatas:Ljava/lang/String;

    .line 74
    .line 75
    invoke-direct {v6, v7}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    const-string v7, "url"

    .line 79
    .line 80
    invoke-virtual {v6, v7}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v6
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 84
    goto :goto_0

    .line 85
    :catch_0
    move-exception v6

    .line 86
    invoke-static {v6}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 87
    .line 88
    .line 89
    const-string v6, ""

    .line 90
    .line 91
    :goto_0
    invoke-static {v6}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 92
    .line 93
    .line 94
    move-result v7

    .line 95
    if-eqz v7, :cond_1

    .line 96
    .line 97
    iget-object v6, v0, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->url:Ljava/lang/String;

    .line 98
    .line 99
    :cond_1
    iput-object v6, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->path:Ljava/lang/String;

    .line 100
    .line 101
    iput v2, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->source:I

    .line 102
    .line 103
    iput v2, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->diskno:I

    .line 104
    .line 105
    iput v2, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->audiotype:I

    .line 106
    .line 107
    iput-object v5, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->cuename:Ljava/lang/String;

    .line 108
    .line 109
    iput-wide v3, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->asciiname:J

    .line 110
    .line 111
    iput-wide v3, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->asciifilename:J

    .line 112
    .line 113
    iput-wide v3, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->lastmodified:J

    .line 114
    .line 115
    iput v2, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->playCount:I

    .line 116
    .line 117
    iput-wide v3, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->firstPlayTime:J

    .line 118
    .line 119
    iput-wide v3, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->lastPlayTime:J

    .line 120
    .line 121
    iput v2, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->quality:I

    .line 122
    .line 123
    iput v2, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->userScore:I

    .line 124
    .line 125
    iput-object v5, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->codec:Ljava/lang/String;

    .line 126
    .line 127
    iput v2, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->index:I

    .line 128
    .line 129
    iput-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->mAudio:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 130
    .line 131
    return-object v1
.end method

.method public uri()Ljava/lang/String;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method
