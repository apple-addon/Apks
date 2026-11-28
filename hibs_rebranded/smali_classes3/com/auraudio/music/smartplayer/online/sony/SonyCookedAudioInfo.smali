.class public Lcom/auraudio/music/smartplayer/online/sony/SonyCookedAudioInfo;
.super Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;
.source "SourceFile"


# instance fields
.field private sourceData:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyCookedAudioInfo;->sourceData:Ljava/lang/String;

    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/sony/SonyCookedAudioInfo;->generateExpireEndTime()V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public audioEntry()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioEntry;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyCookedAudioInfo;->sourceData:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    :try_start_0
    new-instance v0, Lorg/json/JSONObject;

    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyCookedAudioInfo;->sourceData:Ljava/lang/String;

    .line 12
    .line 13
    invoke-direct {v0, v1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v1, "url"

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 22
    goto :goto_0

    .line 23
    :catch_0
    move-exception v0

    .line 24
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 25
    .line 26
    .line 27
    const-string v0, ""

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->origin()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    check-cast v0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;

    .line 35
    .line 36
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->auditionUrl:Ljava/lang/String;

    .line 37
    .line 38
    :goto_0
    new-instance v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/sony/SonyAudioEntry;

    .line 39
    .line 40
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyCookedAudioInfo;->sourceData:Ljava/lang/String;

    .line 41
    .line 42
    invoke-direct {v1, v0, v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/sony/SonyAudioEntry;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    return-object v1
.end method

.method public detail()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/sony/SonyCookedAudioInfo;->toAudioItem()Lcom/auraudio/music/smartplayer/meta/AudioItem;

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
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/sony/SonyCookedAudioInfo;->getExpireTime()J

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

    const-wide/32 v0, 0xdbba0

    return-wide v0
.end method

.method public getSourceDatas()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyCookedAudioInfo;->sourceData:Ljava/lang/String;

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
    check-cast v0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;

    .line 11
    .line 12
    new-instance v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 13
    .line 14
    invoke-direct {v1}, Lcom/auraudio/music/smartplayer/meta/AudioItem;-><init>()V

    .line 15
    .line 16
    .line 17
    iget-object v2, v0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->name:Ljava/lang/String;

    .line 18
    .line 19
    iput-object v2, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->name:Ljava/lang/String;

    .line 20
    .line 21
    iget v2, v0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->duration:I

    .line 22
    .line 23
    iput v2, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->length:I

    .line 24
    .line 25
    iget v2, v0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->trackNumber:I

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
    iget-object v3, v0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->size:Ljava/lang/Long;

    .line 33
    .line 34
    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    .line 35
    .line 36
    .line 37
    move-result-wide v3

    .line 38
    iput-wide v3, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->size:J

    .line 39
    .line 40
    const/4 v3, 0x0

    .line 41
    iput-object v3, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->comment:Ljava/lang/String;

    .line 42
    .line 43
    iget-object v4, v0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->album:Ljava/lang/String;

    .line 44
    .line 45
    iput-object v4, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->album:Ljava/lang/String;

    .line 46
    .line 47
    iget-object v4, v0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->artist:Ljava/lang/String;

    .line 48
    .line 49
    iput-object v4, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->artist:Ljava/lang/String;

    .line 50
    .line 51
    iput-object v3, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->style:Ljava/lang/String;

    .line 52
    .line 53
    iput-object v3, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->year:Ljava/lang/String;

    .line 54
    .line 55
    iget-object v4, v0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->size:Ljava/lang/Long;

    .line 56
    .line 57
    invoke-virtual {v4}, Ljava/lang/Long;->longValue()J

    .line 58
    .line 59
    .line 60
    move-result-wide v4

    .line 61
    const-wide/16 v6, 0x8

    .line 62
    .line 63
    mul-long v4, v4, v6

    .line 64
    .line 65
    iget v6, v0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->duration:I

    .line 66
    .line 67
    div-int/lit16 v6, v6, 0x3e8

    .line 68
    .line 69
    int-to-long v6, v6

    .line 70
    div-long/2addr v4, v6

    .line 71
    iput-wide v4, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->bitRate:J

    .line 72
    .line 73
    iget-wide v4, v0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->sampleRate:J

    .line 74
    .line 75
    iput-wide v4, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->sampleRate:J

    .line 76
    .line 77
    iget v4, v0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->sampleSize:I

    .line 78
    .line 79
    iput v4, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->sampleSize:I

    .line 80
    .line 81
    const/4 v4, 0x2

    .line 82
    iput v4, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->channel:I

    .line 83
    .line 84
    iget-object v4, v0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->auditionUrl:Ljava/lang/String;

    .line 85
    .line 86
    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 87
    .line 88
    .line 89
    move-result v4

    .line 90
    if-nez v4, :cond_1

    .line 91
    .line 92
    iget-object v4, v0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->auditionUrl:Ljava/lang/String;

    .line 93
    .line 94
    const-string v5, "http"

    .line 95
    .line 96
    invoke-virtual {v4, v5}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 97
    .line 98
    .line 99
    move-result v4

    .line 100
    if-eqz v4, :cond_2

    .line 101
    .line 102
    :cond_1
    iget-object v4, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyCookedAudioInfo;->sourceData:Ljava/lang/String;

    .line 103
    .line 104
    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 105
    .line 106
    .line 107
    move-result v4

    .line 108
    if-eqz v4, :cond_3

    .line 109
    .line 110
    :cond_2
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->auditionUrl:Ljava/lang/String;

    .line 111
    .line 112
    goto :goto_0

    .line 113
    :cond_3
    :try_start_0
    new-instance v0, Lorg/json/JSONObject;

    .line 114
    .line 115
    iget-object v4, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyCookedAudioInfo;->sourceData:Ljava/lang/String;

    .line 116
    .line 117
    invoke-direct {v0, v4}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    const-string v4, "url"

    .line 121
    .line 122
    invoke-virtual {v0, v4}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object v0
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 126
    goto :goto_0

    .line 127
    :catch_0
    move-exception v0

    .line 128
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 129
    .line 130
    .line 131
    const-string v0, ""

    .line 132
    .line 133
    :goto_0
    iput-object v0, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->path:Ljava/lang/String;

    .line 134
    .line 135
    iput v2, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->source:I

    .line 136
    .line 137
    iput v2, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->diskno:I

    .line 138
    .line 139
    iput v2, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->audiotype:I

    .line 140
    .line 141
    iput-object v3, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->cuename:Ljava/lang/String;

    .line 142
    .line 143
    const-wide/16 v4, 0x0

    .line 144
    .line 145
    iput-wide v4, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->asciiname:J

    .line 146
    .line 147
    iput-wide v4, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->asciifilename:J

    .line 148
    .line 149
    iput-wide v4, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->lastmodified:J

    .line 150
    .line 151
    iput v2, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->playCount:I

    .line 152
    .line 153
    iput-wide v4, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->firstPlayTime:J

    .line 154
    .line 155
    iput-wide v4, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->lastPlayTime:J

    .line 156
    .line 157
    iput v2, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->quality:I

    .line 158
    .line 159
    iput v2, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->userScore:I

    .line 160
    .line 161
    iput-object v3, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->codec:Ljava/lang/String;

    .line 162
    .line 163
    iput v2, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->index:I

    .line 164
    .line 165
    iput-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->mAudio:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 166
    .line 167
    return-object v1
.end method

.method public uri()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyCookedAudioInfo;->sourceData:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    :try_start_0
    new-instance v0, Lorg/json/JSONObject;

    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyCookedAudioInfo;->sourceData:Ljava/lang/String;

    .line 12
    .line 13
    invoke-direct {v0, v1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v1, "url"

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 22
    goto :goto_0

    .line 23
    :catch_0
    move-exception v0

    .line 24
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 25
    .line 26
    .line 27
    :cond_0
    const/4 v0, 0x0

    .line 28
    :goto_0
    return-object v0
.end method
