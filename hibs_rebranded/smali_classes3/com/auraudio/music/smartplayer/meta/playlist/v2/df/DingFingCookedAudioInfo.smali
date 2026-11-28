.class public Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCookedAudioInfo;
.super Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;
.source "SourceFile"


# static fields
.field private static final logger:Lorg/apache/log4j/Logger;


# instance fields
.field public extra:Ljava/lang/String;

.field public mDetail:Lcom/auraudio/music/online/df/MusicInfo;

.field public mEntryList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioEntry;",
            ">;"
        }
    .end annotation
.end field

.field public mUri:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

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
    sput-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCookedAudioInfo;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Lcom/auraudio/music/online/df/MusicInfo;Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker;)V
    .locals 0

    .line 1
    invoke-direct {p0, p5, p3}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCookedAudioInfo;->mUri:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p4, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCookedAudioInfo;->extra:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCookedAudioInfo;->mDetail:Lcom/auraudio/music/online/df/MusicInfo;

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCookedAudioInfo;->generateExpireEndTime()V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public audioEntry()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioEntry;
    .locals 7

    .line 1
    new-instance v6, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFanAudioEntry;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCookedAudioInfo;->mUri:Ljava/lang/String;

    .line 4
    .line 5
    const/4 v4, 0x1

    .line 6
    const/4 v5, 0x0

    .line 7
    const/4 v2, 0x0

    .line 8
    const/16 v3, 0x10

    .line 9
    .line 10
    move-object v0, v6

    .line 11
    invoke-direct/range {v0 .. v5}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFanAudioEntry;-><init>(Ljava/lang/String;Ljava/lang/String;IIZ)V

    .line 12
    .line 13
    .line 14
    return-object v6
.end method

.method public detail()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCookedAudioInfo;->toAudioItem()Lcom/auraudio/music/smartplayer/meta/AudioItem;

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

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCookedAudioInfo;->extra:Ljava/lang/String;

    .line 2
    .line 3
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
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCookedAudioInfo;->getExpireTime()J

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

    const-wide/32 v0, 0x36ee80

    return-wide v0
.end method

.method public getMusicInfo()Lcom/auraudio/music/online/df/MusicInfo;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCookedAudioInfo;->mDetail:Lcom/auraudio/music/online/df/MusicInfo;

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
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioEntry;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCookedAudioInfo;->mEntryList:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public toAudioItem()Lcom/auraudio/music/smartplayer/meta/AudioItem;
    .locals 9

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
    new-instance v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 7
    .line 8
    invoke-direct {v0}, Lcom/auraudio/music/smartplayer/meta/AudioItem;-><init>()V

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCookedAudioInfo;->mDetail:Lcom/auraudio/music/online/df/MusicInfo;

    .line 12
    .line 13
    if-eqz v1, :cond_1

    .line 14
    .line 15
    invoke-virtual {v1}, Lcom/auraudio/music/online/df/MusicInfo;->name()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    goto :goto_0

    .line 20
    :cond_1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->origin()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->displayName()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    :goto_0
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->name:Ljava/lang/String;

    .line 29
    .line 30
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCookedAudioInfo;->mDetail:Lcom/auraudio/music/online/df/MusicInfo;

    .line 31
    .line 32
    const/4 v2, 0x0

    .line 33
    if-eqz v1, :cond_2

    .line 34
    .line 35
    invoke-virtual {v1}, Lcom/auraudio/music/online/df/MusicInfo;->playtimes()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    if-eqz v1, :cond_2

    .line 40
    .line 41
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCookedAudioInfo;->mDetail:Lcom/auraudio/music/online/df/MusicInfo;

    .line 42
    .line 43
    invoke-virtual {v1}, Lcom/auraudio/music/online/df/MusicInfo;->playtimes()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/model/ItemModel;->date2millisecond(Ljava/lang/String;)I

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->length:I

    .line 52
    .line 53
    goto :goto_1

    .line 54
    :cond_2
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->origin()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    sget-object v3, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->DURATION:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    .line 59
    .line 60
    invoke-virtual {v1, v3}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->getMeta(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    check-cast v1, Ljava/lang/Long;

    .line 65
    .line 66
    if-eqz v1, :cond_3

    .line 67
    .line 68
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    .line 69
    .line 70
    .line 71
    move-result-wide v3

    .line 72
    long-to-int v1, v3

    .line 73
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->length:I

    .line 74
    .line 75
    goto :goto_1

    .line 76
    :cond_3
    iput v2, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->length:I

    .line 77
    .line 78
    :goto_1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->origin()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    instance-of v1, v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;

    .line 83
    .line 84
    if-eqz v1, :cond_4

    .line 85
    .line 86
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->origin()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 87
    .line 88
    .line 89
    move-result-object v1

    .line 90
    check-cast v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;

    .line 91
    .line 92
    iget v1, v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;->trackno:I

    .line 93
    .line 94
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->trackno:I

    .line 95
    .line 96
    goto :goto_2

    .line 97
    :cond_4
    iput v2, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->trackno:I

    .line 98
    .line 99
    :goto_2
    iput v2, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->startLocation:I

    .line 100
    .line 101
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCookedAudioInfo;->mDetail:Lcom/auraudio/music/online/df/MusicInfo;

    .line 102
    .line 103
    const-wide/16 v3, 0x0

    .line 104
    .line 105
    if-eqz v1, :cond_5

    .line 106
    .line 107
    invoke-virtual {v1}, Lcom/auraudio/music/online/df/MusicInfo;->size()J

    .line 108
    .line 109
    .line 110
    move-result-wide v5

    .line 111
    const-wide/32 v7, 0x100000

    .line 112
    .line 113
    .line 114
    mul-long v5, v5, v7

    .line 115
    .line 116
    goto :goto_3

    .line 117
    :cond_5
    move-wide v5, v3

    .line 118
    :goto_3
    iput-wide v5, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->size:J

    .line 119
    .line 120
    const/4 v1, 0x0

    .line 121
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->comment:Ljava/lang/String;

    .line 122
    .line 123
    iget-object v5, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCookedAudioInfo;->mDetail:Lcom/auraudio/music/online/df/MusicInfo;

    .line 124
    .line 125
    if-eqz v5, :cond_6

    .line 126
    .line 127
    invoke-virtual {v5}, Lcom/auraudio/music/online/df/MusicInfo;->albumname()Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object v5

    .line 131
    goto :goto_4

    .line 132
    :cond_6
    move-object v5, v1

    .line 133
    :goto_4
    iput-object v5, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->album:Ljava/lang/String;

    .line 134
    .line 135
    iget-object v5, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCookedAudioInfo;->mDetail:Lcom/auraudio/music/online/df/MusicInfo;

    .line 136
    .line 137
    if-eqz v5, :cond_7

    .line 138
    .line 139
    invoke-virtual {v5}, Lcom/auraudio/music/online/df/MusicInfo;->artistname()Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v5

    .line 143
    goto :goto_5

    .line 144
    :cond_7
    move-object v5, v1

    .line 145
    :goto_5
    iput-object v5, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->artist:Ljava/lang/String;

    .line 146
    .line 147
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->style:Ljava/lang/String;

    .line 148
    .line 149
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->year:Ljava/lang/String;

    .line 150
    .line 151
    iput-wide v3, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->bitRate:J

    .line 152
    .line 153
    const-wide/32 v5, 0xac44

    .line 154
    .line 155
    .line 156
    iput-wide v5, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->sampleRate:J

    .line 157
    .line 158
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->origin()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 159
    .line 160
    .line 161
    move-result-object v5

    .line 162
    invoke-virtual {v5}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->sampleSize()I

    .line 163
    .line 164
    .line 165
    move-result v5

    .line 166
    iput v5, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->sampleSize:I

    .line 167
    .line 168
    const/4 v5, 0x2

    .line 169
    iput v5, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->channel:I

    .line 170
    .line 171
    iget-object v5, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCookedAudioInfo;->mUri:Ljava/lang/String;

    .line 172
    .line 173
    iput-object v5, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->path:Ljava/lang/String;

    .line 174
    .line 175
    iput v2, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->source:I

    .line 176
    .line 177
    iput v2, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->diskno:I

    .line 178
    .line 179
    iput v2, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->audiotype:I

    .line 180
    .line 181
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->cuename:Ljava/lang/String;

    .line 182
    .line 183
    iput-wide v3, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->asciiname:J

    .line 184
    .line 185
    iput-wide v3, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->asciifilename:J

    .line 186
    .line 187
    iput-wide v3, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->lastmodified:J

    .line 188
    .line 189
    iput v2, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->playCount:I

    .line 190
    .line 191
    iput-wide v3, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->firstPlayTime:J

    .line 192
    .line 193
    iput-wide v3, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->lastPlayTime:J

    .line 194
    .line 195
    iput v2, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->quality:I

    .line 196
    .line 197
    iput v2, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->userScore:I

    .line 198
    .line 199
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->codec:Ljava/lang/String;

    .line 200
    .line 201
    iput v2, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->index:I

    .line 202
    .line 203
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->mAudio:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 204
    .line 205
    return-object v0
.end method

.method public uri()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCookedAudioInfo;->mUri:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method
