.class public final Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder$PlayActivityAutoPlayMode;,
        Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder$PlayActivityRepeatMode;,
        Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder$PlayActivityShuffleMode;
    }
.end annotation


# static fields
.field private static final KEY_AUDIO_BIT_DEPTH:Ljava/lang/String; = "audio-bit-depth"

.field private static final KEY_AUDIO_CHANNEL_TYPE:Ljava/lang/String; = "audio-channel-type"

.field private static final KEY_AUDIO_SAMPLE_RATE_HZ:Ljava/lang/String; = "audio-sample-rate-in-hz"

.field private static final KEY_BIT_RATE_BPS:Ljava/lang/String; = "bit-rate-in-bps"

.field private static final KEY_CODEC:Ljava/lang/String; = "codec"

.field private static final KEY_PLAYBACK_FORMAT:Ljava/lang/String; = "playback-format"

.field private static final TAG:Ljava/lang/String; = "PlayActivityEventBuilder"


# instance fields
.field attenuationAvailable:I

.field audioQualityProvided:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field audioQualityTargeted:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field audioVariantIndex:I

.field clientAppPackageName:Ljava/lang/String;

.field clientAppVersion:Ljava/lang/String;

.field containerAdamId:J

.field containerCloudAlbumId:Ljava/lang/String;

.field containerType:I

.field debugInformation:Ljava/lang/String;

.field displayTranslation:Z

.field displayTransliteration:Z

.field displayType:J

.field eventEndReasonType:I

.field eventReasonHintType:I

.field public eventType:I

.field featureName:Ljava/lang/String;

.field isCollaborative:Z

.field itemCloudId:J

.field itemCloudLibraryUniversalId:Ljava/lang/String;

.field itemDuration:J

.field itemEndPosition:J

.field itemLyricsId:Ljava/lang/String;

.field itemMediaType:I

.field itemPurchaseId:J

.field itemStartPosition:J

.field itemSubscriptionId:J

.field itemType:I

.field lyricsLanguage:Ljava/lang/String;

.field offline:Z

.field persistentId:J

.field playMode:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field playlistCloudId:J

.field playlistCloudLibraryUniversalId:Ljava/lang/String;

.field playlistGlobalId:Ljava/lang/String;

.field playlistVersionHash:Ljava/lang/String;

.field privateEnabled:Z

.field recommendationId:Ljava/lang/String;

.field reportingAdamId:J

.field stationHash:Ljava/lang/String;

.field stationId:Ljava/lang/String;

.field storeFrontId:Ljava/lang/String;

.field subscriptionEnabled:Z

.field timeZoneOffset:I

.field timedMetadata:[B

.field timestamp:J

.field trackInfo:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "**>;"
        }
    .end annotation
.end field

.field universalId:Ljava/util/UUID;

.field userPreferenceLyricsSyllable:I

.field vocalAttenuationDurationMs:I


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->containerType:I

    .line 6
    .line 7
    iput v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->itemType:I

    .line 8
    .line 9
    iput v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->itemMediaType:I

    .line 10
    .line 11
    iput v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->eventType:I

    .line 12
    .line 13
    iput v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->eventEndReasonType:I

    .line 14
    .line 15
    iput v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->eventReasonHintType:I

    .line 16
    .line 17
    const-wide/16 v0, 0x0

    .line 18
    .line 19
    iput-wide v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->displayType:J

    .line 20
    .line 21
    new-instance v0, Ljava/util/HashMap;

    .line 22
    .line 23
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 24
    .line 25
    .line 26
    iput-object v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->playMode:Ljava/util/Map;

    .line 27
    .line 28
    new-instance v0, Ljava/util/HashMap;

    .line 29
    .line 30
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 31
    .line 32
    .line 33
    iput-object v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->audioQualityProvided:Ljava/util/Map;

    .line 34
    .line 35
    new-instance v0, Ljava/util/HashMap;

    .line 36
    .line 37
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 38
    .line 39
    .line 40
    iput-object v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->audioQualityTargeted:Ljava/util/Map;

    .line 41
    .line 42
    return-void
.end method

.method private updateAudioQuality(Ljava/util/Map;Lcom/apple/android/music/playback/player/PlaybackFormat;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Lcom/apple/android/music/playback/player/PlaybackFormat;",
            ")V"
        }
    .end annotation

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    invoke-virtual {p2}, Lcom/apple/android/music/playback/player/PlaybackFormat;->getCodecMimeType()Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    if-nez p0, :cond_1

    .line 9
    .line 10
    return-void

    .line 11
    :cond_1
    const-string v0, "ac3"

    .line 12
    .line 13
    invoke-virtual {p0, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    const-string v1, "alac"

    .line 18
    .line 19
    invoke-virtual {p0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 20
    .line 21
    .line 22
    move-result p0

    .line 23
    const/4 v1, 0x1

    .line 24
    const-string v2, "playback-format"

    .line 25
    .line 26
    const-string v3, "audio-bit-depth"

    .line 27
    .line 28
    const-string v4, "audio-sample-rate-in-hz"

    .line 29
    .line 30
    const-string v5, "bit-rate-in-bps"

    .line 31
    .line 32
    const/4 v6, 0x0

    .line 33
    if-nez p0, :cond_3

    .line 34
    .line 35
    if-eqz v0, :cond_2

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_2
    invoke-virtual {p2}, Lcom/apple/android/music/playback/player/PlaybackFormat;->getBitRate()I

    .line 39
    .line 40
    .line 41
    move-result p0

    .line 42
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    invoke-interface {p1, v5, p0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    invoke-interface {p1, v4, p0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    invoke-interface {p1, v3, p0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    invoke-interface {p1, v2, p0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    goto :goto_3

    .line 71
    :cond_3
    :goto_0
    if-eqz v0, :cond_4

    .line 72
    .line 73
    move v7, v6

    .line 74
    goto :goto_1

    .line 75
    :cond_4
    invoke-virtual {p2}, Lcom/apple/android/music/playback/player/PlaybackFormat;->getSampleRate()I

    .line 76
    .line 77
    .line 78
    move-result v7

    .line 79
    :goto_1
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 80
    .line 81
    .line 82
    move-result-object v7

    .line 83
    invoke-interface {p1, v4, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    invoke-virtual {p2}, Lcom/apple/android/music/playback/player/PlaybackFormat;->getBitDepth()I

    .line 87
    .line 88
    .line 89
    move-result v4

    .line 90
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 91
    .line 92
    .line 93
    move-result-object v4

    .line 94
    invoke-interface {p1, v3, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    if-eqz p0, :cond_5

    .line 98
    .line 99
    goto :goto_2

    .line 100
    :cond_5
    const/4 v1, 0x2

    .line 101
    :goto_2
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 102
    .line 103
    .line 104
    move-result-object p0

    .line 105
    invoke-interface {p1, v2, p0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    if-eqz v0, :cond_6

    .line 109
    .line 110
    invoke-virtual {p2}, Lcom/apple/android/music/playback/player/PlaybackFormat;->getBitRate()I

    .line 111
    .line 112
    .line 113
    move-result v6

    .line 114
    :cond_6
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 115
    .line 116
    .line 117
    move-result-object p0

    .line 118
    invoke-interface {p1, v5, p0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    :goto_3
    const-string p0, "codec"

    .line 122
    .line 123
    invoke-virtual {p2}, Lcom/apple/android/music/playback/player/PlaybackFormat;->getCodecs()Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v0

    .line 127
    invoke-interface {p1, p0, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 128
    .line 129
    .line 130
    const-string p0, "audio-channel-type"

    .line 131
    .line 132
    invoke-virtual {p2}, Lcom/apple/android/music/playback/player/PlaybackFormat;->getChannelConfig()Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object p2

    .line 136
    invoke-interface {p1, p0, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 137
    .line 138
    .line 139
    return-void
.end method


# virtual methods
.method public attenuationAvailable(I)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->attenuationAvailable:I

    .line 2
    .line 3
    return-object p0
.end method

.method public audioVariantIndex(I)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->audioVariantIndex:I

    .line 2
    .line 3
    return-object p0
.end method

.method public build()Lcom/apple/android/music/playback/reporting/PlayActivityEvent;
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;-><init>(Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public clientAppPackageName(Ljava/lang/String;)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->clientAppPackageName:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public clientAppVersion(Ljava/lang/String;)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->clientAppVersion:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public cloudLibraryUniversalId(Ljava/lang/String;)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->playlistCloudLibraryUniversalId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public containerAdamId(J)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->containerAdamId:J

    .line 2
    .line 3
    return-object p0
.end method

.method public containerCloudAlbumId(Ljava/lang/String;)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->containerCloudAlbumId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public containerType(I)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->containerType:I

    .line 2
    .line 3
    return-object p0
.end method

.method public debugInformation(Ljava/lang/String;)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->debugInformation:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public displayTranslation(Z)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->displayTranslation:Z

    .line 2
    .line 3
    return-object p0
.end method

.method public displayTransliteration(Z)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->displayTransliteration:Z

    .line 2
    .line 3
    return-object p0
.end method

.method public displayType(J)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->displayType:J

    .line 2
    .line 3
    return-object p0
.end method

.method public eventEndReasonType(I)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->eventEndReasonType:I

    .line 2
    .line 3
    return-object p0
.end method

.method public eventReasonHintType(I)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->eventReasonHintType:I

    .line 2
    .line 3
    return-object p0
.end method

.method public eventType(I)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->eventType:I

    .line 2
    .line 3
    return-object p0
.end method

.method public featureName(Ljava/lang/String;)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->featureName:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public isCollaborative(Z)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->isCollaborative:Z

    .line 2
    .line 3
    return-object p0
.end method

.method public itemCloudId(J)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->itemCloudId:J

    .line 2
    .line 3
    return-object p0
.end method

.method public itemCloudLibraryUniversalId(Ljava/lang/String;)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->itemCloudLibraryUniversalId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public itemDuration(J)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->itemDuration:J

    .line 2
    .line 3
    return-object p0
.end method

.method public itemEndPosition(J)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->itemEndPosition:J

    .line 2
    .line 3
    return-object p0
.end method

.method public itemLyricsId(Ljava/lang/String;)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->itemLyricsId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public itemMediaType(I)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->itemMediaType:I

    .line 2
    .line 3
    return-object p0
.end method

.method public itemPurchaseId(J)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->itemPurchaseId:J

    .line 2
    .line 3
    return-object p0
.end method

.method public itemStartPosition(J)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;
    .locals 3

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    cmp-long v2, p1, v0

    .line 4
    .line 5
    if-gez v2, :cond_0

    .line 6
    .line 7
    move-wide p1, v0

    .line 8
    :cond_0
    iput-wide p1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->itemStartPosition:J

    .line 9
    .line 10
    return-object p0
.end method

.method public itemSubscriptionId(J)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->itemSubscriptionId:J

    .line 2
    .line 3
    return-object p0
.end method

.method public itemType(I)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->itemType:I

    .line 2
    .line 3
    return-object p0
.end method

.method public lyricsLanguage(Ljava/lang/String;)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->lyricsLanguage:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public offline(Z)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->offline:Z

    .line 2
    .line 3
    return-object p0
.end method

.method public persistentId(J)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->persistentId:J

    .line 2
    .line 3
    return-object p0
.end method

.method public playlistCloudId(J)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->playlistCloudId:J

    .line 2
    .line 3
    return-object p0
.end method

.method public playlistGlobalId(Ljava/lang/String;)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->playlistGlobalId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public playlistVersionHash(Ljava/lang/String;)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->playlistVersionHash:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public privateEnabled(Z)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->privateEnabled:Z

    .line 2
    .line 3
    return-object p0
.end method

.method public recommendationId(Ljava/lang/String;)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->recommendationId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public reportingAdamId(J)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->reportingAdamId:J

    .line 2
    .line 3
    return-object p0
.end method

.method public setAudioQualityProvided(Lcom/apple/android/music/playback/player/PlaybackFormat;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->audioQualityProvided:Ljava/util/Map;

    .line 2
    .line 3
    invoke-direct {p0, v0, p1}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->updateAudioQuality(Ljava/util/Map;Lcom/apple/android/music/playback/player/PlaybackFormat;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->audioQualityProvided:Ljava/util/Map;

    .line 7
    .line 8
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public setAudioQualityTargeted(Lcom/apple/android/music/playback/player/PlaybackFormat;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->audioQualityTargeted:Ljava/util/Map;

    .line 2
    .line 3
    invoke-direct {p0, v0, p1}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->updateAudioQuality(Ljava/util/Map;Lcom/apple/android/music/playback/player/PlaybackFormat;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->audioQualityTargeted:Ljava/util/Map;

    .line 7
    .line 8
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public setPlayModeForContinuousPlayback(I)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->playMode:Ljava/util/Map;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const-string v0, "auto-play-mode"

    .line 8
    .line 9
    invoke-interface {p0, v0, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public setPlayModeForRepeat(I)V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder$2;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder$2;-><init>(Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    iget-object p0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->playMode:Ljava/util/Map;

    .line 17
    .line 18
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    check-cast p1, Ljava/lang/Integer;

    .line 27
    .line 28
    const-string v0, "repeat-play-mode"

    .line 29
    .line 30
    invoke-interface {p0, v0, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    :cond_0
    return-void
.end method

.method public setPlayModeForShuffle(I)V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder$1;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder$1;-><init>(Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    iget-object p0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->playMode:Ljava/util/Map;

    .line 17
    .line 18
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    check-cast p1, Ljava/lang/Integer;

    .line 27
    .line 28
    const-string v0, "shuffle-play-mode"

    .line 29
    .line 30
    invoke-interface {p0, v0, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    :cond_0
    return-void
.end method

.method public stationHash(Ljava/lang/String;)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->stationHash:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public stationId(Ljava/lang/String;)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->stationId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public storeFrontId(Ljava/lang/String;)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->storeFrontId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public subscriptionEnabled(Z)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->subscriptionEnabled:Z

    .line 2
    .line 3
    return-object p0
.end method

.method public timeMetadata([B)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->timedMetadata:[B

    .line 2
    .line 3
    return-object p0
.end method

.method public timeZoneOffset(I)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->timeZoneOffset:I

    .line 2
    .line 3
    return-object p0
.end method

.method public timestamp(J)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->timestamp:J

    .line 2
    .line 3
    return-object p0
.end method

.method public trackInfo(Ljava/util/Map;)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "**>;)",
            "Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->trackInfo:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public userPreferenceLyricsSyllable(I)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->userPreferenceLyricsSyllable:I

    .line 2
    .line 3
    return-object p0
.end method

.method public vocalAttenuationDurationMs(I)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->vocalAttenuationDurationMs:I

    .line 2
    .line 3
    return-object p0
.end method
