.class public Lcom/auraudio/music/smartplayer/online/stream/StreamCookedAudioInfo;
.super Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/online/stream/StreamCookedAudioInfo$StreamAudioEntry;
    }
.end annotation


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
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/online/stream/StreamCookedAudioInfo;->sourceData:Ljava/lang/String;

    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/stream/StreamCookedAudioInfo;->generateExpireEndTime()V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public audioEntry()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioEntry;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/stream/StreamCookedAudioInfo;->sourceData:Ljava/lang/String;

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/stream/StreamCookedAudioInfo;->sourceData:Ljava/lang/String;

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->origin()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Lcom/auraudio/music/smartplayer/online/stream/StreamAudioInfo;

    .line 17
    .line 18
    const-string v0, ""

    .line 19
    .line 20
    :goto_0
    new-instance v1, Lcom/auraudio/music/smartplayer/online/stream/StreamCookedAudioInfo$StreamAudioEntry;

    .line 21
    .line 22
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/online/stream/StreamCookedAudioInfo;->sourceData:Ljava/lang/String;

    .line 23
    .line 24
    invoke-direct {v1, v0, v2}, Lcom/auraudio/music/smartplayer/online/stream/StreamCookedAudioInfo$StreamAudioEntry;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    return-object v1
.end method

.method public detail()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/stream/StreamCookedAudioInfo;->toAudioItem()Lcom/auraudio/music/smartplayer/meta/AudioItem;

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
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/stream/StreamCookedAudioInfo;->getExpireTime()J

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/stream/StreamCookedAudioInfo;->sourceData:Ljava/lang/String;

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
    check-cast v0, Lcom/auraudio/music/smartplayer/online/stream/StreamAudioInfo;

    .line 11
    .line 12
    new-instance v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 13
    .line 14
    invoke-direct {v1}, Lcom/auraudio/music/smartplayer/meta/AudioItem;-><init>()V

    .line 15
    .line 16
    .line 17
    iget-object v2, v0, Lcom/auraudio/music/smartplayer/online/stream/StreamAudioInfo;->name:Ljava/lang/String;

    .line 18
    .line 19
    iput-object v2, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->name:Ljava/lang/String;

    .line 20
    .line 21
    iget v2, v0, Lcom/auraudio/music/smartplayer/online/stream/StreamAudioInfo;->duration:I

    .line 22
    .line 23
    iput v2, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->length:I

    .line 24
    .line 25
    iget v2, v0, Lcom/auraudio/music/smartplayer/online/stream/StreamAudioInfo;->trackNumber:I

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
    iget-object v3, v0, Lcom/auraudio/music/smartplayer/online/stream/StreamAudioInfo;->size:Ljava/lang/Long;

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
    iget-object v4, v0, Lcom/auraudio/music/smartplayer/online/stream/StreamAudioInfo;->album:Ljava/lang/String;

    .line 44
    .line 45
    iput-object v4, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->album:Ljava/lang/String;

    .line 46
    .line 47
    iget-object v4, v0, Lcom/auraudio/music/smartplayer/online/stream/StreamAudioInfo;->artist:Ljava/lang/String;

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
    iget v4, v0, Lcom/auraudio/music/smartplayer/online/stream/StreamAudioInfo;->duration:I

    .line 56
    .line 57
    if-eqz v4, :cond_1

    .line 58
    .line 59
    :try_start_0
    iget-object v4, v0, Lcom/auraudio/music/smartplayer/online/stream/StreamAudioInfo;->size:Ljava/lang/Long;

    .line 60
    .line 61
    invoke-virtual {v4}, Ljava/lang/Long;->longValue()J

    .line 62
    .line 63
    .line 64
    move-result-wide v4

    .line 65
    const-wide/16 v6, 0x8

    .line 66
    .line 67
    mul-long v4, v4, v6

    .line 68
    .line 69
    iget v6, v0, Lcom/auraudio/music/smartplayer/online/stream/StreamAudioInfo;->duration:I

    .line 70
    .line 71
    div-int/lit16 v6, v6, 0x3e8

    .line 72
    .line 73
    int-to-long v6, v6

    .line 74
    div-long/2addr v4, v6

    .line 75
    iput-wide v4, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->bitRate:J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 76
    .line 77
    :catchall_0
    :cond_1
    iget-wide v4, v0, Lcom/auraudio/music/smartplayer/online/stream/StreamAudioInfo;->sampleRate:J

    .line 78
    .line 79
    iput-wide v4, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->sampleRate:J

    .line 80
    .line 81
    iget v4, v0, Lcom/auraudio/music/smartplayer/online/stream/StreamAudioInfo;->sampleSize:I

    .line 82
    .line 83
    iput v4, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->sampleSize:I

    .line 84
    .line 85
    const/4 v4, 0x2

    .line 86
    iput v4, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->channel:I

    .line 87
    .line 88
    sget-object v4, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->AUDIO_PATH:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    .line 89
    .line 90
    invoke-virtual {v0, v4}, Lcom/auraudio/music/smartplayer/online/stream/StreamAudioInfo;->getMeta(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    check-cast v0, Ljava/lang/String;

    .line 95
    .line 96
    iput-object v0, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->path:Ljava/lang/String;

    .line 97
    .line 98
    iput v2, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->source:I

    .line 99
    .line 100
    iput v2, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->diskno:I

    .line 101
    .line 102
    iput v2, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->audiotype:I

    .line 103
    .line 104
    iput-object v3, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->cuename:Ljava/lang/String;

    .line 105
    .line 106
    const-wide/16 v4, 0x0

    .line 107
    .line 108
    iput-wide v4, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->asciiname:J

    .line 109
    .line 110
    iput-wide v4, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->asciifilename:J

    .line 111
    .line 112
    iput-wide v4, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->lastmodified:J

    .line 113
    .line 114
    iput v2, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->playCount:I

    .line 115
    .line 116
    iput-wide v4, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->firstPlayTime:J

    .line 117
    .line 118
    iput-wide v4, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->lastPlayTime:J

    .line 119
    .line 120
    iput v2, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->quality:I

    .line 121
    .line 122
    iput v2, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->userScore:I

    .line 123
    .line 124
    iput-object v3, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->codec:Ljava/lang/String;

    .line 125
    .line 126
    iput v2, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->index:I

    .line 127
    .line 128
    iput-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->mAudio:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 129
    .line 130
    return-object v1
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "StreamCookedAudioInfo{sourceData=\'"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/stream/StreamCookedAudioInfo;->sourceData:Ljava/lang/String;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const/16 v1, 0x27

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    const/16 v1, 0x7d

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    return-object v0
.end method

.method public uri()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/stream/StreamCookedAudioInfo;->sourceData:Ljava/lang/String;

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/stream/StreamCookedAudioInfo;->sourceData:Ljava/lang/String;

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    :goto_0
    return-object v0
.end method
