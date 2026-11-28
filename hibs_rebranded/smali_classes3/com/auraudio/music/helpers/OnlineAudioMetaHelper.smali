.class public Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$MyHandler;,
        Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$UpdateAudioMetaRunnable;,
        Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$OnlineAudioMetaListener;
    }
.end annotation


# static fields
.field private static final logger:Lorg/apache/log4j/Logger;

.field private static mInstance:Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;


# instance fields
.field private final UPDATE_AUDIO_META_REQUEST:I

.field private final UPDATE_AUDIO_META_UI:I

.field private mAlbumName:Ljava/lang/String;

.field private mArtistName:Ljava/lang/String;

.field private mAudioId:Ljava/lang/String;

.field private mAudioName:Ljava/lang/String;

.field private mHandler:Landroid/os/Handler;

.field private mIgnoreCache:Z

.field private mLoadCompleted:Z

.field private mMap_MetaListener:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$OnlineAudioMetaListener;",
            ">;"
        }
    .end annotation
.end field

.field private mMediaInfoCache:Lcom/hiby/music/sdk/MediaInfo;

.field private mPath:Ljava/lang/String;

.field private mSampleSize:J

.field private mUpdateMetaRunnable:Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$UpdateAudioMetaRunnable;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method private constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/16 v0, 0x9

    .line 5
    .line 6
    iput v0, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->UPDATE_AUDIO_META_REQUEST:I

    .line 7
    .line 8
    const/16 v0, 0xa

    .line 9
    .line 10
    iput v0, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->UPDATE_AUDIO_META_UI:I

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    iput-boolean v0, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->mLoadCompleted:Z

    .line 14
    .line 15
    new-instance v1, Ljava/util/HashMap;

    .line 16
    .line 17
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 18
    .line 19
    .line 20
    iput-object v1, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->mMap_MetaListener:Ljava/util/Map;

    .line 21
    .line 22
    iput-boolean v0, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->mIgnoreCache:Z

    .line 23
    .line 24
    new-instance v0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$MyHandler;

    .line 25
    .line 26
    invoke-direct {v0, p0}, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$MyHandler;-><init>(Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;)V

    .line 27
    .line 28
    .line 29
    iput-object v0, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->mHandler:Landroid/os/Handler;

    .line 30
    .line 31
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;)Landroid/os/Handler;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->mHandler:Landroid/os/Handler;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$100(Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->mPath:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$1000(Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;Lcom/hiby/music/sdk/MediaInfo;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->notifyAudioMetaPrepare(Lcom/hiby/music/sdk/MediaInfo;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$102(Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->mPath:Ljava/lang/String;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$1100(Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->updateMetaImpl(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$200(Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->checkReturnCache(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic access$302(Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->mIgnoreCache:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$400(Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->updateMeta(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$500(Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;)Lcom/hiby/music/sdk/MediaInfo;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->mMediaInfoCache:Lcom/hiby/music/sdk/MediaInfo;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$502(Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;Lcom/hiby/music/sdk/MediaInfo;)Lcom/hiby/music/sdk/MediaInfo;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->mMediaInfoCache:Lcom/hiby/music/sdk/MediaInfo;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$602(Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->mAudioName:Ljava/lang/String;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$702(Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->mAlbumName:Ljava/lang/String;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$802(Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->mArtistName:Ljava/lang/String;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$902(Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->mLoadCompleted:Z

    .line 2
    .line 3
    return p1
.end method

.method private checkReturnCache(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;)Z
    .locals 5

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->mIgnoreCache:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    instance-of v0, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;

    .line 8
    .line 9
    const/4 v2, 0x1

    .line 10
    if-eqz v0, :cond_2

    .line 11
    .line 12
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;

    .line 13
    .line 14
    iget-wide v3, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;->id:J

    .line 15
    .line 16
    invoke-static {v3, v4}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    iget-object v0, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->mAudioId:Ljava/lang/String;

    .line 21
    .line 22
    if-ne p1, v0, :cond_1

    .line 23
    .line 24
    iget-object v0, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->mMediaInfoCache:Lcom/hiby/music/sdk/MediaInfo;

    .line 25
    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    iget-object v0, v0, Lcom/hiby/music/sdk/MediaInfo;->name:Ljava/lang/String;

    .line 29
    .line 30
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/model/ItemModel;->toNoNullString(Ljava/lang/String;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    iget-object v3, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->mAudioName:Ljava/lang/String;

    .line 35
    .line 36
    invoke-static {v3}, Lcom/auraudio/music/smartplayer/model/ItemModel;->toNoNullString(Ljava/lang/String;)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    if-eqz v0, :cond_1

    .line 45
    .line 46
    iget-object v0, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->mMediaInfoCache:Lcom/hiby/music/sdk/MediaInfo;

    .line 47
    .line 48
    iget-object v0, v0, Lcom/hiby/music/sdk/MediaInfo;->album:Ljava/lang/String;

    .line 49
    .line 50
    if-eqz v0, :cond_1

    .line 51
    .line 52
    iget-object v3, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->mAlbumName:Ljava/lang/String;

    .line 53
    .line 54
    invoke-virtual {v0, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    if-eqz v0, :cond_1

    .line 59
    .line 60
    return v2

    .line 61
    :cond_1
    iput-object p1, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->mAudioId:Ljava/lang/String;

    .line 62
    .line 63
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->detail()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    iget p1, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->sampleSize:I

    .line 68
    .line 69
    int-to-long p1, p1

    .line 70
    iput-wide p1, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->mSampleSize:J

    .line 71
    .line 72
    goto/16 :goto_0

    .line 73
    .line 74
    :cond_2
    instance-of v0, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingSearchAudioInfo;

    .line 75
    .line 76
    if-eqz v0, :cond_4

    .line 77
    .line 78
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingSearchAudioInfo;

    .line 79
    .line 80
    iget-wide v3, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingSearchAudioInfo;->contentid:J

    .line 81
    .line 82
    invoke-static {v3, v4}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    iget-object v0, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->mAudioId:Ljava/lang/String;

    .line 87
    .line 88
    if-ne p1, v0, :cond_3

    .line 89
    .line 90
    iget-object v0, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->mMediaInfoCache:Lcom/hiby/music/sdk/MediaInfo;

    .line 91
    .line 92
    if-eqz v0, :cond_3

    .line 93
    .line 94
    iget-object v0, v0, Lcom/hiby/music/sdk/MediaInfo;->name:Ljava/lang/String;

    .line 95
    .line 96
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/model/ItemModel;->toNoNullString(Ljava/lang/String;)Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    iget-object v3, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->mAudioName:Ljava/lang/String;

    .line 101
    .line 102
    invoke-static {v3}, Lcom/auraudio/music/smartplayer/model/ItemModel;->toNoNullString(Ljava/lang/String;)Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v3

    .line 106
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 107
    .line 108
    .line 109
    move-result v0

    .line 110
    if-eqz v0, :cond_3

    .line 111
    .line 112
    iget-object v0, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->mMediaInfoCache:Lcom/hiby/music/sdk/MediaInfo;

    .line 113
    .line 114
    iget-object v0, v0, Lcom/hiby/music/sdk/MediaInfo;->album:Ljava/lang/String;

    .line 115
    .line 116
    if-eqz v0, :cond_3

    .line 117
    .line 118
    iget-object v3, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->mAlbumName:Ljava/lang/String;

    .line 119
    .line 120
    invoke-virtual {v0, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 121
    .line 122
    .line 123
    move-result v0

    .line 124
    if-eqz v0, :cond_3

    .line 125
    .line 126
    return v2

    .line 127
    :cond_3
    iput-object p1, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->mAudioId:Ljava/lang/String;

    .line 128
    .line 129
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->detail()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;

    .line 130
    .line 131
    .line 132
    move-result-object p1

    .line 133
    iget p1, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->sampleSize:I

    .line 134
    .line 135
    int-to-long p1, p1

    .line 136
    iput-wide p1, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->mSampleSize:J

    .line 137
    .line 138
    goto/16 :goto_0

    .line 139
    .line 140
    :cond_4
    instance-of v0, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCustomAudioInfo;

    .line 141
    .line 142
    if-eqz v0, :cond_6

    .line 143
    .line 144
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCustomAudioInfo;

    .line 145
    .line 146
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCustomAudioInfo;->trackId:Ljava/lang/Long;

    .line 147
    .line 148
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object p1

    .line 152
    iget-object v0, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->mAudioId:Ljava/lang/String;

    .line 153
    .line 154
    if-ne p1, v0, :cond_5

    .line 155
    .line 156
    iget-object v0, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->mMediaInfoCache:Lcom/hiby/music/sdk/MediaInfo;

    .line 157
    .line 158
    if-eqz v0, :cond_5

    .line 159
    .line 160
    iget-object v0, v0, Lcom/hiby/music/sdk/MediaInfo;->name:Ljava/lang/String;

    .line 161
    .line 162
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/model/ItemModel;->toNoNullString(Ljava/lang/String;)Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object v0

    .line 166
    iget-object v3, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->mAudioName:Ljava/lang/String;

    .line 167
    .line 168
    invoke-static {v3}, Lcom/auraudio/music/smartplayer/model/ItemModel;->toNoNullString(Ljava/lang/String;)Ljava/lang/String;

    .line 169
    .line 170
    .line 171
    move-result-object v3

    .line 172
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 173
    .line 174
    .line 175
    move-result v0

    .line 176
    if-eqz v0, :cond_5

    .line 177
    .line 178
    iget-object v0, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->mMediaInfoCache:Lcom/hiby/music/sdk/MediaInfo;

    .line 179
    .line 180
    iget-object v0, v0, Lcom/hiby/music/sdk/MediaInfo;->album:Ljava/lang/String;

    .line 181
    .line 182
    if-eqz v0, :cond_5

    .line 183
    .line 184
    iget-object v3, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->mAlbumName:Ljava/lang/String;

    .line 185
    .line 186
    invoke-virtual {v0, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 187
    .line 188
    .line 189
    move-result v0

    .line 190
    if-eqz v0, :cond_5

    .line 191
    .line 192
    return v2

    .line 193
    :cond_5
    iput-object p1, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->mAudioId:Ljava/lang/String;

    .line 194
    .line 195
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->detail()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;

    .line 196
    .line 197
    .line 198
    move-result-object p1

    .line 199
    iget p1, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->sampleSize:I

    .line 200
    .line 201
    int-to-long p1, p1

    .line 202
    iput-wide p1, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->mSampleSize:J

    .line 203
    .line 204
    goto/16 :goto_0

    .line 205
    .line 206
    :cond_6
    instance-of v0, p1, Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;

    .line 207
    .line 208
    if-eqz v0, :cond_8

    .line 209
    .line 210
    check-cast p1, Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;

    .line 211
    .line 212
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->id:Ljava/lang/String;

    .line 213
    .line 214
    iget-object v0, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->mAudioId:Ljava/lang/String;

    .line 215
    .line 216
    if-ne p1, v0, :cond_7

    .line 217
    .line 218
    iget-object v0, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->mMediaInfoCache:Lcom/hiby/music/sdk/MediaInfo;

    .line 219
    .line 220
    if-eqz v0, :cond_7

    .line 221
    .line 222
    iget-object v0, v0, Lcom/hiby/music/sdk/MediaInfo;->name:Ljava/lang/String;

    .line 223
    .line 224
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/model/ItemModel;->toNoNullString(Ljava/lang/String;)Ljava/lang/String;

    .line 225
    .line 226
    .line 227
    move-result-object v0

    .line 228
    iget-object v3, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->mAudioName:Ljava/lang/String;

    .line 229
    .line 230
    invoke-static {v3}, Lcom/auraudio/music/smartplayer/model/ItemModel;->toNoNullString(Ljava/lang/String;)Ljava/lang/String;

    .line 231
    .line 232
    .line 233
    move-result-object v3

    .line 234
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 235
    .line 236
    .line 237
    move-result v0

    .line 238
    if-eqz v0, :cond_7

    .line 239
    .line 240
    iget-object v0, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->mMediaInfoCache:Lcom/hiby/music/sdk/MediaInfo;

    .line 241
    .line 242
    iget-object v0, v0, Lcom/hiby/music/sdk/MediaInfo;->album:Ljava/lang/String;

    .line 243
    .line 244
    if-eqz v0, :cond_7

    .line 245
    .line 246
    iget-object v3, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->mAlbumName:Ljava/lang/String;

    .line 247
    .line 248
    invoke-virtual {v0, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 249
    .line 250
    .line 251
    move-result v0

    .line 252
    if-eqz v0, :cond_7

    .line 253
    .line 254
    return v2

    .line 255
    :cond_7
    iput-object p1, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->mAudioId:Ljava/lang/String;

    .line 256
    .line 257
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->detail()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;

    .line 258
    .line 259
    .line 260
    move-result-object p1

    .line 261
    iget p1, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->sampleSize:I

    .line 262
    .line 263
    int-to-long p1, p1

    .line 264
    iput-wide p1, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->mSampleSize:J

    .line 265
    .line 266
    goto/16 :goto_0

    .line 267
    .line 268
    :cond_8
    instance-of v0, p1, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzAudioInfo;

    .line 269
    .line 270
    if-eqz v0, :cond_a

    .line 271
    .line 272
    check-cast p1, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzAudioInfo;

    .line 273
    .line 274
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->id:Ljava/lang/String;

    .line 275
    .line 276
    iget-object v0, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->mAudioId:Ljava/lang/String;

    .line 277
    .line 278
    if-ne p1, v0, :cond_9

    .line 279
    .line 280
    iget-object v0, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->mMediaInfoCache:Lcom/hiby/music/sdk/MediaInfo;

    .line 281
    .line 282
    if-eqz v0, :cond_9

    .line 283
    .line 284
    iget-object v0, v0, Lcom/hiby/music/sdk/MediaInfo;->name:Ljava/lang/String;

    .line 285
    .line 286
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/model/ItemModel;->toNoNullString(Ljava/lang/String;)Ljava/lang/String;

    .line 287
    .line 288
    .line 289
    move-result-object v0

    .line 290
    iget-object v3, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->mAudioName:Ljava/lang/String;

    .line 291
    .line 292
    invoke-static {v3}, Lcom/auraudio/music/smartplayer/model/ItemModel;->toNoNullString(Ljava/lang/String;)Ljava/lang/String;

    .line 293
    .line 294
    .line 295
    move-result-object v3

    .line 296
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 297
    .line 298
    .line 299
    move-result v0

    .line 300
    if-eqz v0, :cond_9

    .line 301
    .line 302
    iget-object v0, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->mMediaInfoCache:Lcom/hiby/music/sdk/MediaInfo;

    .line 303
    .line 304
    iget-object v0, v0, Lcom/hiby/music/sdk/MediaInfo;->album:Ljava/lang/String;

    .line 305
    .line 306
    if-eqz v0, :cond_9

    .line 307
    .line 308
    iget-object v3, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->mAlbumName:Ljava/lang/String;

    .line 309
    .line 310
    invoke-virtual {v0, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 311
    .line 312
    .line 313
    move-result v0

    .line 314
    if-eqz v0, :cond_9

    .line 315
    .line 316
    return v2

    .line 317
    :cond_9
    iput-object p1, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->mAudioId:Ljava/lang/String;

    .line 318
    .line 319
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->detail()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;

    .line 320
    .line 321
    .line 322
    move-result-object p1

    .line 323
    iget p1, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->sampleSize:I

    .line 324
    .line 325
    int-to-long p1, p1

    .line 326
    iput-wide p1, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->mSampleSize:J

    .line 327
    .line 328
    goto/16 :goto_0

    .line 329
    .line 330
    :cond_a
    instance-of v0, p1, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;

    .line 331
    .line 332
    if-eqz v0, :cond_c

    .line 333
    .line 334
    check-cast p1, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;

    .line 335
    .line 336
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->id:Ljava/lang/String;

    .line 337
    .line 338
    iget-object v0, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->mAudioId:Ljava/lang/String;

    .line 339
    .line 340
    if-ne p1, v0, :cond_b

    .line 341
    .line 342
    iget-object v0, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->mMediaInfoCache:Lcom/hiby/music/sdk/MediaInfo;

    .line 343
    .line 344
    if-eqz v0, :cond_b

    .line 345
    .line 346
    iget-object v0, v0, Lcom/hiby/music/sdk/MediaInfo;->name:Ljava/lang/String;

    .line 347
    .line 348
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/model/ItemModel;->toNoNullString(Ljava/lang/String;)Ljava/lang/String;

    .line 349
    .line 350
    .line 351
    move-result-object v0

    .line 352
    iget-object v3, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->mAudioName:Ljava/lang/String;

    .line 353
    .line 354
    invoke-static {v3}, Lcom/auraudio/music/smartplayer/model/ItemModel;->toNoNullString(Ljava/lang/String;)Ljava/lang/String;

    .line 355
    .line 356
    .line 357
    move-result-object v3

    .line 358
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 359
    .line 360
    .line 361
    move-result v0

    .line 362
    if-eqz v0, :cond_b

    .line 363
    .line 364
    iget-object v0, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->mMediaInfoCache:Lcom/hiby/music/sdk/MediaInfo;

    .line 365
    .line 366
    iget-object v0, v0, Lcom/hiby/music/sdk/MediaInfo;->album:Ljava/lang/String;

    .line 367
    .line 368
    if-eqz v0, :cond_b

    .line 369
    .line 370
    iget-object v3, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->mAlbumName:Ljava/lang/String;

    .line 371
    .line 372
    invoke-virtual {v0, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 373
    .line 374
    .line 375
    move-result v0

    .line 376
    if-eqz v0, :cond_b

    .line 377
    .line 378
    return v2

    .line 379
    :cond_b
    iput-object p1, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->mAudioId:Ljava/lang/String;

    .line 380
    .line 381
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->detail()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;

    .line 382
    .line 383
    .line 384
    move-result-object p1

    .line 385
    iget p1, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->sampleSize:I

    .line 386
    .line 387
    int-to-long p1, p1

    .line 388
    iput-wide p1, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->mSampleSize:J

    .line 389
    .line 390
    goto :goto_0

    .line 391
    :cond_c
    instance-of v0, p1, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;

    .line 392
    .line 393
    if-eqz v0, :cond_e

    .line 394
    .line 395
    check-cast p1, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;

    .line 396
    .line 397
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->id:Ljava/lang/String;

    .line 398
    .line 399
    iget-object v0, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->mAudioId:Ljava/lang/String;

    .line 400
    .line 401
    if-ne p1, v0, :cond_d

    .line 402
    .line 403
    iget-object v0, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->mMediaInfoCache:Lcom/hiby/music/sdk/MediaInfo;

    .line 404
    .line 405
    if-eqz v0, :cond_d

    .line 406
    .line 407
    iget-object v0, v0, Lcom/hiby/music/sdk/MediaInfo;->name:Ljava/lang/String;

    .line 408
    .line 409
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/model/ItemModel;->toNoNullString(Ljava/lang/String;)Ljava/lang/String;

    .line 410
    .line 411
    .line 412
    move-result-object v0

    .line 413
    iget-object v3, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->mAudioName:Ljava/lang/String;

    .line 414
    .line 415
    invoke-static {v3}, Lcom/auraudio/music/smartplayer/model/ItemModel;->toNoNullString(Ljava/lang/String;)Ljava/lang/String;

    .line 416
    .line 417
    .line 418
    move-result-object v3

    .line 419
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 420
    .line 421
    .line 422
    move-result v0

    .line 423
    if-eqz v0, :cond_d

    .line 424
    .line 425
    iget-object v0, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->mMediaInfoCache:Lcom/hiby/music/sdk/MediaInfo;

    .line 426
    .line 427
    iget-object v0, v0, Lcom/hiby/music/sdk/MediaInfo;->album:Ljava/lang/String;

    .line 428
    .line 429
    if-eqz v0, :cond_d

    .line 430
    .line 431
    iget-object v3, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->mAlbumName:Ljava/lang/String;

    .line 432
    .line 433
    invoke-virtual {v0, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 434
    .line 435
    .line 436
    move-result v0

    .line 437
    if-eqz v0, :cond_d

    .line 438
    .line 439
    return v2

    .line 440
    :cond_d
    iput-object p1, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->mAudioId:Ljava/lang/String;

    .line 441
    .line 442
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->detail()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;

    .line 443
    .line 444
    .line 445
    move-result-object p1

    .line 446
    iget p1, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->sampleSize:I

    .line 447
    .line 448
    int-to-long p1, p1

    .line 449
    iput-wide p1, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->mSampleSize:J

    .line 450
    .line 451
    :cond_e
    :goto_0
    return v1
.end method

.method public static getInstance()Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->mInstance:Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;

    .line 6
    .line 7
    invoke-direct {v0}, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;-><init>()V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->mInstance:Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;

    .line 11
    .line 12
    :cond_0
    sget-object v0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->mInstance:Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;

    .line 13
    .line 14
    return-object v0
.end method

.method private notifyAudioMetaPrepare(Lcom/hiby/music/sdk/MediaInfo;)V
    .locals 3

    .line 1
    const-class v0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$OnlineAudioMetaListener;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->mMap_MetaListener:Ljava/util/Map;

    .line 5
    .line 6
    invoke-interface {v1}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-interface {v1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    if-eqz v2, :cond_0

    .line 19
    .line 20
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    check-cast v2, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$OnlineAudioMetaListener;

    .line 25
    .line 26
    invoke-interface {v2, p1}, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$OnlineAudioMetaListener;->onlineAudioMetaPrepare(Lcom/hiby/music/sdk/MediaInfo;)V

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :catchall_0
    move-exception p1

    .line 31
    goto :goto_1

    .line 32
    :cond_0
    monitor-exit v0

    .line 33
    return-void

    .line 34
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 35
    throw p1
.end method

.method private updateMeta(Ljava/lang/String;)V
    .locals 3

    .line 1
    const-string v0, "sonyselect.com.cn"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    iput-boolean p1, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->mLoadCompleted:Z

    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    iput-boolean v0, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->mLoadCompleted:Z

    .line 15
    .line 16
    iget-object v0, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->mHandler:Landroid/os/Handler;

    .line 17
    .line 18
    const/16 v1, 0x9

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Landroid/os/Handler;->hasMessages(I)Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    iget-object v0, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->mHandler:Landroid/os/Handler;

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeMessages(I)V

    .line 29
    .line 30
    .line 31
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->mHandler:Landroid/os/Handler;

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    iput-object p1, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 38
    .line 39
    iget-object p1, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->mHandler:Landroid/os/Handler;

    .line 40
    .line 41
    const-wide/16 v1, 0x12c

    .line 42
    .line 43
    invoke-virtual {p1, v0, v1, v2}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 44
    .line 45
    .line 46
    return-void
.end method

.method private updateMetaImpl(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->mUpdateMetaRunnable:Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$UpdateAudioMetaRunnable;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$UpdateAudioMetaRunnable;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$UpdateAudioMetaRunnable;-><init>(Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->mUpdateMetaRunnable:Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$UpdateAudioMetaRunnable;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->mUpdateMetaRunnable:Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$UpdateAudioMetaRunnable;

    .line 13
    .line 14
    invoke-virtual {v0, p1}, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$UpdateAudioMetaRunnable;->setAudioUrl(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    new-instance p1, Ljava/lang/Thread;

    .line 18
    .line 19
    iget-object v0, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->mUpdateMetaRunnable:Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$UpdateAudioMetaRunnable;

    .line 20
    .line 21
    invoke-direct {p1, v0}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1}, Ljava/lang/Thread;->start()V

    .line 25
    .line 26
    .line 27
    return-void
.end method


# virtual methods
.method public getMetaInfo()Lcom/hiby/music/sdk/MediaInfo;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->mMediaInfoCache:Lcom/hiby/music/sdk/MediaInfo;

    .line 2
    .line 3
    return-object v0
.end method

.method public getOnlineAudioMeta(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$OnlineAudioMetaListener;)V
    .locals 3

    .line 1
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->detail()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->path:Ljava/lang/String;

    .line 6
    .line 7
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-nez v1, :cond_2

    .line 12
    .line 13
    const-string v1, "http"

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    if-eqz v2, :cond_2

    .line 20
    .line 21
    invoke-virtual {v0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-eqz v1, :cond_0

    .line 26
    .line 27
    new-instance v1, Ljava/lang/StringBuilder;

    .line 28
    .line 29
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 30
    .line 31
    .line 32
    const-string v2, "[common]"

    .line 33
    .line 34
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    :cond_0
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->checkReturnCache(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;)Z

    .line 45
    .line 46
    .line 47
    move-result p1

    .line 48
    if-eqz p1, :cond_1

    .line 49
    .line 50
    iget-object p1, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->mMediaInfoCache:Lcom/hiby/music/sdk/MediaInfo;

    .line 51
    .line 52
    invoke-interface {p3, p1}, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$OnlineAudioMetaListener;->onlineAudioMetaPrepare(Lcom/hiby/music/sdk/MediaInfo;)V

    .line 53
    .line 54
    .line 55
    return-void

    .line 56
    :cond_1
    new-instance p1, Ljava/lang/Thread;

    .line 57
    .line 58
    new-instance p2, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$2;

    .line 59
    .line 60
    invoke-direct {p2, p0, v0, p3}, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$2;-><init>(Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;Ljava/lang/String;Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$OnlineAudioMetaListener;)V

    .line 61
    .line 62
    .line 63
    invoke-direct {p1, p2}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {p1}, Ljava/lang/Thread;->start()V

    .line 67
    .line 68
    .line 69
    :cond_2
    return-void
.end method

.method public ignoreCache()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->mIgnoreCache:Z

    .line 3
    .line 4
    return-void
.end method

.method public removeOnlineAudioMetaListener(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->mMap_MetaListener:Ljava/util/Map;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->mMap_MetaListener:Ljava/util/Map;

    .line 10
    .line 11
    invoke-interface {v0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public setOnlineAudioMetaListener(Ljava/lang/String;Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$OnlineAudioMetaListener;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->mMap_MetaListener:Ljava/util/Map;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->mMap_MetaListener:Ljava/util/Map;

    .line 10
    .line 11
    invoke-interface {v0, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public updateOnlineAudioInfo()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    new-instance v1, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$1;

    .line 17
    .line 18
    invoke-direct {v1, p0, v0}, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$1;-><init>(Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 19
    .line 20
    .line 21
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoCooker;->cook(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method
