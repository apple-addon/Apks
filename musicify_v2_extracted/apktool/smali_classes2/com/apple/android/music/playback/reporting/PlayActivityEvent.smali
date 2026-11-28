.class public final Lcom/apple/android/music/playback/reporting/PlayActivityEvent;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/os/Parcelable;


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Lcom/apple/android/music/playback/reporting/PlayActivityEvent;",
            ">;"
        }
    .end annotation
.end field

.field private static final TAG:Ljava/lang/String;

.field private static final idGenerator:Lcom/apple/android/music/playback/util/IdGenerator;


# instance fields
.field final attenuationAvailable:I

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

.field final audioVariantIndex:I

.field final clientAppPackageName:Ljava/lang/String;

.field final clientAppVersion:Ljava/lang/String;

.field final containerAdamId:J

.field final containerCloudAlbumId:Ljava/lang/String;

.field final containerType:I

.field final debugInformation:Ljava/lang/String;

.field displayTranslation:Z

.field displayTransliteration:Z

.field final displayType:J

.field final eventEndReasonType:I

.field final eventReasonHintType:I

.field final eventType:I

.field final featureName:Ljava/lang/String;

.field isCollaborative:Z

.field final itemCloudId:J

.field final itemDuration:J

.field final itemEndPosition:J

.field final itemLyricsId:Ljava/lang/String;

.field final itemMediaType:I

.field final itemPurchaseId:J

.field final itemStartPosition:J

.field final itemSubscriptionId:J

.field final itemType:I

.field final lyricsLanguage:Ljava/lang/String;

.field final offline:Z

.field final persistentId:J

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

.field final playlistCloudId:J

.field final playlistCloudLibraryUniversalId:Ljava/lang/String;

.field final playlistGlobalId:Ljava/lang/String;

.field final playlistVersionHash:Ljava/lang/String;

.field final privateEnabled:Z

.field final recommendationId:Ljava/lang/String;

.field final reportingAdamId:J

.field final stationHash:Ljava/lang/String;

.field final stationId:Ljava/lang/String;

.field final storeFrontId:Ljava/lang/String;

.field final subscriptionEnabled:Z

.field final timeZoneOffset:I

.field final timedMetadata:[B

.field final timestamp:J

.field final trackInfo:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "**>;"
        }
    .end annotation
.end field

.field final universalId:Ljava/util/UUID;

.field final userPreferenceLyricsSyllable:I

.field final vocalAttenuationDurationMs:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent$1;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/playback/reporting/PlayActivityEvent$1;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 7
    .line 8
    const-string v0, "PlayActivityEvent"

    .line 9
    .line 10
    sput-object v0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->TAG:Ljava/lang/String;

    .line 11
    .line 12
    new-instance v0, Lcom/apple/android/music/playback/util/IdGenerator;

    .line 13
    .line 14
    invoke-direct {v0}, Lcom/apple/android/music/playback/util/IdGenerator;-><init>()V

    .line 15
    .line 16
    .line 17
    sput-object v0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->idGenerator:Lcom/apple/android/music/playback/util/IdGenerator;

    .line 18
    .line 19
    return-void
.end method

.method private constructor <init>(Landroid/os/Parcel;)V
    .locals 7

    .line 55
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 56
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->playMode:Ljava/util/Map;

    .line 57
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->audioQualityProvided:Ljava/util/Map;

    .line 58
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->audioQualityTargeted:Ljava/util/Map;

    .line 59
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v0

    iput v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->containerType:I

    .line 60
    invoke-virtual {p1}, Landroid/os/Parcel;->readLong()J

    move-result-wide v0

    iput-wide v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->containerAdamId:J

    .line 61
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->containerCloudAlbumId:Ljava/lang/String;

    .line 62
    invoke-virtual {p1}, Landroid/os/Parcel;->readLong()J

    move-result-wide v0

    iput-wide v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->playlistCloudId:J

    .line 63
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->playlistCloudLibraryUniversalId:Ljava/lang/String;

    .line 64
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->playlistGlobalId:Ljava/lang/String;

    .line 65
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->playlistVersionHash:Ljava/lang/String;

    .line 66
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->stationId:Ljava/lang/String;

    .line 67
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->stationHash:Ljava/lang/String;

    .line 68
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v0

    iput v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->itemType:I

    .line 69
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v0

    iput v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->itemMediaType:I

    .line 70
    invoke-virtual {p1}, Landroid/os/Parcel;->readLong()J

    move-result-wide v0

    iput-wide v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->itemCloudId:J

    .line 71
    invoke-virtual {p1}, Landroid/os/Parcel;->readLong()J

    move-result-wide v0

    iput-wide v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->itemPurchaseId:J

    .line 72
    invoke-virtual {p1}, Landroid/os/Parcel;->readLong()J

    move-result-wide v0

    iput-wide v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->itemSubscriptionId:J

    .line 73
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->itemLyricsId:Ljava/lang/String;

    .line 74
    invoke-virtual {p1}, Landroid/os/Parcel;->readLong()J

    move-result-wide v0

    iput-wide v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->itemDuration:J

    .line 75
    invoke-virtual {p1}, Landroid/os/Parcel;->readLong()J

    move-result-wide v0

    iput-wide v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->itemStartPosition:J

    .line 76
    invoke-virtual {p1}, Landroid/os/Parcel;->readLong()J

    move-result-wide v0

    iput-wide v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->itemEndPosition:J

    .line 77
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v0

    iput v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->eventType:I

    .line 78
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v0

    iput v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->eventEndReasonType:I

    .line 79
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v0

    iput v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->eventReasonHintType:I

    .line 80
    invoke-virtual {p1}, Landroid/os/Parcel;->readByte()B

    move-result v0

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-eqz v0, :cond_0

    move v0, v2

    goto :goto_0

    :cond_0
    move v0, v1

    :goto_0
    iput-boolean v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->offline:Z

    .line 81
    invoke-virtual {p1}, Landroid/os/Parcel;->readByte()B

    move-result v0

    if-eqz v0, :cond_1

    move v0, v2

    goto :goto_1

    :cond_1
    move v0, v1

    :goto_1
    iput-boolean v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->subscriptionEnabled:Z

    .line 82
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->featureName:Ljava/lang/String;

    .line 83
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->storeFrontId:Ljava/lang/String;

    .line 84
    invoke-virtual {p1}, Landroid/os/Parcel;->readLong()J

    move-result-wide v3

    iput-wide v3, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->persistentId:J

    .line 85
    new-instance v0, Ljava/util/UUID;

    invoke-virtual {p1}, Landroid/os/Parcel;->readLong()J

    move-result-wide v3

    invoke-virtual {p1}, Landroid/os/Parcel;->readLong()J

    move-result-wide v5

    invoke-direct {v0, v3, v4, v5, v6}, Ljava/util/UUID;-><init>(JJ)V

    iput-object v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->universalId:Ljava/util/UUID;

    .line 86
    invoke-virtual {p1}, Landroid/os/Parcel;->readLong()J

    move-result-wide v3

    iput-wide v3, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->timestamp:J

    .line 87
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v0

    iput v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->timeZoneOffset:I

    .line 88
    invoke-virtual {p1}, Landroid/os/Parcel;->readByte()B

    move-result v0

    if-eqz v0, :cond_2

    move v0, v2

    goto :goto_2

    :cond_2
    move v0, v1

    :goto_2
    iput-boolean v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->privateEnabled:Z

    .line 89
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->recommendationId:Ljava/lang/String;

    .line 90
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v0

    const/4 v3, 0x0

    const-class v4, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;

    if-ne v0, v2, :cond_3

    .line 91
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 92
    invoke-virtual {v4}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v5

    invoke-virtual {p1, v0, v5}, Landroid/os/Parcel;->readMap(Ljava/util/Map;Ljava/lang/ClassLoader;)V

    .line 93
    iput-object v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->trackInfo:Ljava/util/Map;

    goto :goto_3

    .line 94
    :cond_3
    iput-object v3, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->trackInfo:Ljava/util/Map;

    .line 95
    :goto_3
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v0

    if-lez v0, :cond_4

    .line 96
    new-array v0, v0, [B

    iput-object v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->timedMetadata:[B

    .line 97
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->readByteArray([B)V

    goto :goto_4

    .line 98
    :cond_4
    iput-object v3, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->timedMetadata:[B

    .line 99
    :goto_4
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->clientAppPackageName:Ljava/lang/String;

    .line 100
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->clientAppVersion:Ljava/lang/String;

    .line 101
    invoke-virtual {p1}, Landroid/os/Parcel;->readLong()J

    move-result-wide v5

    iput-wide v5, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->displayType:J

    .line 102
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->lyricsLanguage:Ljava/lang/String;

    .line 103
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v0

    iput v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->audioVariantIndex:I

    .line 104
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 105
    invoke-virtual {v4}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v3

    invoke-virtual {p1, v0, v3}, Landroid/os/Parcel;->readMap(Ljava/util/Map;Ljava/lang/ClassLoader;)V

    .line 106
    iput-object v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->playMode:Ljava/util/Map;

    .line 107
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 108
    invoke-virtual {v4}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v3

    invoke-virtual {p1, v0, v3}, Landroid/os/Parcel;->readMap(Ljava/util/Map;Ljava/lang/ClassLoader;)V

    .line 109
    iput-object v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->audioQualityProvided:Ljava/util/Map;

    .line 110
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 111
    invoke-virtual {v4}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v3

    invoke-virtual {p1, v0, v3}, Landroid/os/Parcel;->readMap(Ljava/util/Map;Ljava/lang/ClassLoader;)V

    .line 112
    iput-object v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->audioQualityTargeted:Ljava/util/Map;

    .line 113
    invoke-virtual {p1}, Landroid/os/Parcel;->readLong()J

    move-result-wide v3

    iput-wide v3, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->reportingAdamId:J

    .line 114
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->debugInformation:Ljava/lang/String;

    .line 115
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v0

    iput v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->userPreferenceLyricsSyllable:I

    .line 116
    invoke-virtual {p1}, Landroid/os/Parcel;->readByte()B

    move-result v0

    if-ne v0, v2, :cond_5

    move v0, v2

    goto :goto_5

    :cond_5
    move v0, v1

    :goto_5
    iput-boolean v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->displayTransliteration:Z

    .line 117
    invoke-virtual {p1}, Landroid/os/Parcel;->readByte()B

    move-result v0

    if-ne v0, v2, :cond_6

    move v0, v2

    goto :goto_6

    :cond_6
    move v0, v1

    :goto_6
    iput-boolean v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->displayTranslation:Z

    .line 118
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v0

    iput v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->attenuationAvailable:I

    .line 119
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v0

    iput v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->vocalAttenuationDurationMs:I

    .line 120
    invoke-virtual {p1}, Landroid/os/Parcel;->readByte()B

    move-result p1

    if-eqz p1, :cond_7

    move v1, v2

    :cond_7
    iput-boolean v1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->isCollaborative:Z

    return-void
.end method

.method public synthetic constructor <init>(Landroid/os/Parcel;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;-><init>(Landroid/os/Parcel;)V

    return-void
.end method

.method public constructor <init>(Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;)V
    .locals 5

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->playMode:Ljava/util/Map;

    .line 4
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->audioQualityProvided:Ljava/util/Map;

    .line 5
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->audioQualityTargeted:Ljava/util/Map;

    .line 6
    iget v0, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->containerType:I

    iput v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->containerType:I

    .line 7
    iget-wide v0, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->containerAdamId:J

    iput-wide v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->containerAdamId:J

    .line 8
    iget-object v0, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->containerCloudAlbumId:Ljava/lang/String;

    iput-object v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->containerCloudAlbumId:Ljava/lang/String;

    .line 9
    iget-wide v0, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->playlistCloudId:J

    iput-wide v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->playlistCloudId:J

    .line 10
    iget-object v0, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->playlistCloudLibraryUniversalId:Ljava/lang/String;

    iput-object v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->playlistCloudLibraryUniversalId:Ljava/lang/String;

    .line 11
    iget-object v0, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->playlistGlobalId:Ljava/lang/String;

    iput-object v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->playlistGlobalId:Ljava/lang/String;

    .line 12
    iget-object v0, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->playlistVersionHash:Ljava/lang/String;

    iput-object v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->playlistVersionHash:Ljava/lang/String;

    .line 13
    iget-object v0, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->stationId:Ljava/lang/String;

    iput-object v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->stationId:Ljava/lang/String;

    .line 14
    iget-object v0, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->stationHash:Ljava/lang/String;

    iput-object v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->stationHash:Ljava/lang/String;

    .line 15
    iget v0, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->itemType:I

    iput v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->itemType:I

    .line 16
    iget v0, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->itemMediaType:I

    iput v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->itemMediaType:I

    .line 17
    iget-wide v0, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->itemCloudId:J

    iput-wide v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->itemCloudId:J

    .line 18
    iget-wide v0, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->itemPurchaseId:J

    iput-wide v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->itemPurchaseId:J

    .line 19
    iget-wide v0, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->itemSubscriptionId:J

    iput-wide v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->itemSubscriptionId:J

    .line 20
    iget-object v0, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->itemLyricsId:Ljava/lang/String;

    iput-object v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->itemLyricsId:Ljava/lang/String;

    .line 21
    iget-wide v0, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->itemDuration:J

    iput-wide v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->itemDuration:J

    .line 22
    iget-wide v0, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->itemStartPosition:J

    iput-wide v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->itemStartPosition:J

    .line 23
    iget-wide v0, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->itemEndPosition:J

    iput-wide v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->itemEndPosition:J

    .line 24
    iget v0, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->eventType:I

    iput v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->eventType:I

    .line 25
    iget v0, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->eventEndReasonType:I

    iput v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->eventEndReasonType:I

    .line 26
    iget v0, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->eventReasonHintType:I

    iput v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->eventReasonHintType:I

    .line 27
    iget-boolean v0, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->offline:Z

    iput-boolean v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->offline:Z

    .line 28
    iget-boolean v0, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->subscriptionEnabled:Z

    iput-boolean v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->subscriptionEnabled:Z

    .line 29
    iget-object v0, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->featureName:Ljava/lang/String;

    iput-object v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->featureName:Ljava/lang/String;

    .line 30
    iget-object v0, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->storeFrontId:Ljava/lang/String;

    iput-object v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->storeFrontId:Ljava/lang/String;

    .line 31
    iget-wide v0, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->persistentId:J

    const-wide/16 v2, 0x0

    cmp-long v4, v0, v2

    if-eqz v4, :cond_0

    goto :goto_0

    :cond_0
    sget-object v0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->idGenerator:Lcom/apple/android/music/playback/util/IdGenerator;

    invoke-virtual {v0}, Lcom/apple/android/music/playback/util/IdGenerator;->generateId()J

    move-result-wide v0

    :goto_0
    iput-wide v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->persistentId:J

    .line 32
    iget-object v0, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->universalId:Ljava/util/UUID;

    if-eqz v0, :cond_1

    goto :goto_1

    :cond_1
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    move-result-object v0

    :goto_1
    iput-object v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->universalId:Ljava/util/UUID;

    .line 33
    iget-wide v0, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->timestamp:J

    cmp-long v2, v0, v2

    if-eqz v2, :cond_2

    goto :goto_2

    :cond_2
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    :goto_2
    iput-wide v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->timestamp:J

    .line 34
    iget v0, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->timeZoneOffset:I

    if-eqz v0, :cond_3

    goto :goto_3

    :cond_3
    invoke-static {}, Ljava/util/TimeZone;->getDefault()Ljava/util/TimeZone;

    move-result-object v0

    new-instance v1, Ljava/util/Date;

    invoke-direct {v1}, Ljava/util/Date;-><init>()V

    invoke-virtual {v1}, Ljava/util/Date;->getTime()J

    move-result-wide v1

    invoke-virtual {v0, v1, v2}, Ljava/util/TimeZone;->getOffset(J)I

    move-result v0

    div-int/lit16 v0, v0, 0x3e8

    :goto_3
    iput v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->timeZoneOffset:I

    .line 35
    iget-boolean v0, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->privateEnabled:Z

    iput-boolean v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->privateEnabled:Z

    .line 36
    iget-object v0, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->recommendationId:Ljava/lang/String;

    iput-object v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->recommendationId:Ljava/lang/String;

    .line 37
    iget-object v0, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->trackInfo:Ljava/util/Map;

    iput-object v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->trackInfo:Ljava/util/Map;

    .line 38
    iget-object v0, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->timedMetadata:[B

    iput-object v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->timedMetadata:[B

    .line 39
    iget-object v0, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->clientAppPackageName:Ljava/lang/String;

    iput-object v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->clientAppPackageName:Ljava/lang/String;

    .line 40
    iget-object v0, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->clientAppVersion:Ljava/lang/String;

    iput-object v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->clientAppVersion:Ljava/lang/String;

    .line 41
    iget-wide v0, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->displayType:J

    iput-wide v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->displayType:J

    .line 42
    iget-object v0, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->lyricsLanguage:Ljava/lang/String;

    iput-object v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->lyricsLanguage:Ljava/lang/String;

    .line 43
    iget v0, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->audioVariantIndex:I

    iput v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->audioVariantIndex:I

    .line 44
    iget-object v0, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->playMode:Ljava/util/Map;

    iput-object v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->playMode:Ljava/util/Map;

    .line 45
    iget-object v0, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->audioQualityProvided:Ljava/util/Map;

    iput-object v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->audioQualityProvided:Ljava/util/Map;

    .line 46
    iget-object v0, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->audioQualityTargeted:Ljava/util/Map;

    iput-object v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->audioQualityTargeted:Ljava/util/Map;

    .line 47
    iget-wide v0, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->reportingAdamId:J

    iput-wide v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->reportingAdamId:J

    .line 48
    iget-object v0, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->debugInformation:Ljava/lang/String;

    iput-object v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->debugInformation:Ljava/lang/String;

    .line 49
    iget v0, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->userPreferenceLyricsSyllable:I

    iput v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->userPreferenceLyricsSyllable:I

    .line 50
    iget-boolean v0, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->displayTransliteration:Z

    iput-boolean v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->displayTransliteration:Z

    .line 51
    iget-boolean v0, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->displayTranslation:Z

    iput-boolean v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->displayTranslation:Z

    .line 52
    iget v0, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->attenuationAvailable:I

    iput v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->attenuationAvailable:I

    .line 53
    iget v0, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->vocalAttenuationDurationMs:I

    iput v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->vocalAttenuationDurationMs:I

    .line 54
    iget-boolean p1, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->isCollaborative:Z

    iput-boolean p1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->isCollaborative:Z

    return-void
.end method


# virtual methods
.method public describeContents()I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 5

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 9
    .line 10
    return v2

    .line 11
    :cond_1
    check-cast p1, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;

    .line 12
    .line 13
    iget-wide v3, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->persistentId:J

    .line 14
    .line 15
    iget-wide p0, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->persistentId:J

    .line 16
    .line 17
    cmp-long p0, v3, p0

    .line 18
    .line 19
    if-nez p0, :cond_2

    .line 20
    .line 21
    return v0

    .line 22
    :cond_2
    return v2
.end method

.method public getAttenuationAvailable()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->attenuationAvailable:I

    .line 2
    .line 3
    return p0
.end method

.method public getAudioVariantIndex()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->audioVariantIndex:I

    .line 2
    .line 3
    return p0
.end method

.method public getClientAppPackageName()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->clientAppPackageName:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getClientAppVersion()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->clientAppVersion:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getContainerAdamId()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->containerAdamId:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getContainerCloudAlbumId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->containerCloudAlbumId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getContainerType()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->containerType:I

    .line 2
    .line 3
    return p0
.end method

.method public getDebugInformation()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->debugInformation:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getDisplayTranslation()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->displayTranslation:Z

    .line 2
    .line 3
    return p0
.end method

.method public getDisplayTransliteration()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->displayTransliteration:Z

    .line 2
    .line 3
    return p0
.end method

.method public getDisplayType()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->displayType:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getEventEndReasonType()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->eventEndReasonType:I

    .line 2
    .line 3
    return p0
.end method

.method public getEventReasonHintType()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->eventReasonHintType:I

    .line 2
    .line 3
    return p0
.end method

.method public getEventType()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->eventType:I

    .line 2
    .line 3
    return p0
.end method

.method public getFeatureName()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->featureName:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getItemCloudId()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->itemCloudId:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getItemDuration()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->itemDuration:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getItemEndPosition()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->itemEndPosition:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getItemLyricsId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->itemLyricsId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getItemMediaType()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->itemMediaType:I

    .line 2
    .line 3
    return p0
.end method

.method public getItemPurchaseId()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->itemPurchaseId:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getItemStartPosition()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->itemStartPosition:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getItemSubscriptionId()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->itemSubscriptionId:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getItemType()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->itemType:I

    .line 2
    .line 3
    return p0
.end method

.method public getLyricsLanguage()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->lyricsLanguage:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getPersistentId()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->persistentId:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getPlayMode()Ljava/util/Map;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->playMode:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public getPlaylistCloudId()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->playlistCloudId:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getPlaylistCloudLibraryUniversalId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->playlistCloudLibraryUniversalId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getPlaylistGlobalId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->playlistGlobalId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getPlaylistVersionHash()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->playlistVersionHash:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getRecommendationId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->recommendationId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getReportingAdamId()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->reportingAdamId:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getStationHash()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->stationHash:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getStationId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->stationId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getStoreFrontId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->storeFrontId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getTimeZoneOffset()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->timeZoneOffset:I

    .line 2
    .line 3
    return p0
.end method

.method public getTimedMetadata()[B
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->timedMetadata:[B

    .line 2
    .line 3
    return-object p0
.end method

.method public getTimestamp()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->timestamp:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getTrackInfo()Ljava/util/Map;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "**>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->trackInfo:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public getUniversalId()Ljava/util/UUID;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->universalId:Ljava/util/UUID;

    .line 2
    .line 3
    return-object p0
.end method

.method public getUserPreferenceLyricsSyllable()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->userPreferenceLyricsSyllable:I

    .line 2
    .line 3
    return p0
.end method

.method public getVocalAttenuationDurationMs()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->vocalAttenuationDurationMs:I

    .line 2
    .line 3
    return p0
.end method

.method public hashCode()I
    .locals 4

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->persistentId:J

    .line 2
    .line 3
    const/16 p0, 0x20

    .line 4
    .line 5
    ushr-long v2, v0, p0

    .line 6
    .line 7
    xor-long/2addr v0, v2

    .line 8
    long-to-int p0, v0

    .line 9
    return p0
.end method

.method public isCollaborative()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->isCollaborative:Z

    .line 2
    .line 3
    return p0
.end method

.method public isOffline()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->offline:Z

    .line 2
    .line 3
    return p0
.end method

.method public isPrivateEnabled()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->privateEnabled:Z

    .line 2
    .line 3
    return p0
.end method

.method public isSubscriptionEnabled()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->subscriptionEnabled:Z

    .line 2
    .line 3
    return p0
.end method

.method public toString()Ljava/lang/String;
    .locals 7

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "PlayActivityEvent{"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget v1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->containerType:I

    .line 9
    .line 10
    const-string v2, ", "

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    const-string v1, "containerType="

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    iget v1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->containerType:I

    .line 20
    .line 21
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    :cond_0
    iget-wide v3, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->containerAdamId:J

    .line 28
    .line 29
    const-wide/16 v5, 0x0

    .line 30
    .line 31
    cmp-long v1, v3, v5

    .line 32
    .line 33
    if-eqz v1, :cond_1

    .line 34
    .line 35
    const-string v1, "containerAdamId="

    .line 36
    .line 37
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    iget-wide v3, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->containerAdamId:J

    .line 41
    .line 42
    invoke-virtual {v0, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    :cond_1
    iget-object v1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->containerCloudAlbumId:Ljava/lang/String;

    .line 49
    .line 50
    if-eqz v1, :cond_2

    .line 51
    .line 52
    const-string v1, "containerCloudAlbumId="

    .line 53
    .line 54
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    iget-object v1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->containerCloudAlbumId:Ljava/lang/String;

    .line 58
    .line 59
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    :cond_2
    iget-wide v3, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->playlistCloudId:J

    .line 66
    .line 67
    cmp-long v1, v3, v5

    .line 68
    .line 69
    if-eqz v1, :cond_3

    .line 70
    .line 71
    const-string v1, "playlistCloudId="

    .line 72
    .line 73
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    iget-wide v3, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->playlistCloudId:J

    .line 77
    .line 78
    invoke-virtual {v0, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    :cond_3
    iget-object v1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->playlistCloudLibraryUniversalId:Ljava/lang/String;

    .line 85
    .line 86
    if-eqz v1, :cond_4

    .line 87
    .line 88
    const-string v1, "playlistCloudLibraryUniversalId="

    .line 89
    .line 90
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    iget-object v1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->playlistCloudLibraryUniversalId:Ljava/lang/String;

    .line 94
    .line 95
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    :cond_4
    iget-object v1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->playlistGlobalId:Ljava/lang/String;

    .line 102
    .line 103
    if-eqz v1, :cond_5

    .line 104
    .line 105
    const-string v1, "playlistGlobalId="

    .line 106
    .line 107
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 108
    .line 109
    .line 110
    iget-object v1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->playlistGlobalId:Ljava/lang/String;

    .line 111
    .line 112
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 113
    .line 114
    .line 115
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 116
    .line 117
    .line 118
    :cond_5
    iget-object v1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->playlistVersionHash:Ljava/lang/String;

    .line 119
    .line 120
    if-eqz v1, :cond_6

    .line 121
    .line 122
    const-string v1, "playlistVersionHash="

    .line 123
    .line 124
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 125
    .line 126
    .line 127
    iget-object v1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->playlistVersionHash:Ljava/lang/String;

    .line 128
    .line 129
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 130
    .line 131
    .line 132
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 133
    .line 134
    .line 135
    :cond_6
    iget-object v1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->stationId:Ljava/lang/String;

    .line 136
    .line 137
    if-eqz v1, :cond_7

    .line 138
    .line 139
    const-string v1, "stationId="

    .line 140
    .line 141
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 142
    .line 143
    .line 144
    iget-object v1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->stationId:Ljava/lang/String;

    .line 145
    .line 146
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 147
    .line 148
    .line 149
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 150
    .line 151
    .line 152
    :cond_7
    iget-object v1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->stationHash:Ljava/lang/String;

    .line 153
    .line 154
    if-eqz v1, :cond_8

    .line 155
    .line 156
    const-string v1, "stationHash="

    .line 157
    .line 158
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 159
    .line 160
    .line 161
    iget-object v1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->stationHash:Ljava/lang/String;

    .line 162
    .line 163
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 164
    .line 165
    .line 166
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 167
    .line 168
    .line 169
    :cond_8
    iget v1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->itemType:I

    .line 170
    .line 171
    if-eqz v1, :cond_9

    .line 172
    .line 173
    const-string v1, "itemType="

    .line 174
    .line 175
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 176
    .line 177
    .line 178
    iget v1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->itemType:I

    .line 179
    .line 180
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 181
    .line 182
    .line 183
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 184
    .line 185
    .line 186
    :cond_9
    const-string v1, "itemMediaType="

    .line 187
    .line 188
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 189
    .line 190
    .line 191
    iget v1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->itemMediaType:I

    .line 192
    .line 193
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 194
    .line 195
    .line 196
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 197
    .line 198
    .line 199
    iget-wide v3, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->itemCloudId:J

    .line 200
    .line 201
    cmp-long v1, v3, v5

    .line 202
    .line 203
    if-eqz v1, :cond_a

    .line 204
    .line 205
    const-string v1, "itemCloudId="

    .line 206
    .line 207
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 208
    .line 209
    .line 210
    iget-wide v3, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->itemCloudId:J

    .line 211
    .line 212
    invoke-virtual {v0, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 213
    .line 214
    .line 215
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 216
    .line 217
    .line 218
    :cond_a
    iget-wide v3, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->itemPurchaseId:J

    .line 219
    .line 220
    cmp-long v1, v3, v5

    .line 221
    .line 222
    if-eqz v1, :cond_b

    .line 223
    .line 224
    const-string v1, "itemPurchaseId="

    .line 225
    .line 226
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 227
    .line 228
    .line 229
    iget-wide v3, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->itemPurchaseId:J

    .line 230
    .line 231
    invoke-virtual {v0, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 232
    .line 233
    .line 234
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 235
    .line 236
    .line 237
    :cond_b
    iget-wide v3, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->itemSubscriptionId:J

    .line 238
    .line 239
    cmp-long v1, v3, v5

    .line 240
    .line 241
    if-eqz v1, :cond_c

    .line 242
    .line 243
    const-string v1, "itemSubscriptionId="

    .line 244
    .line 245
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 246
    .line 247
    .line 248
    iget-wide v3, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->itemSubscriptionId:J

    .line 249
    .line 250
    invoke-virtual {v0, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 251
    .line 252
    .line 253
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 254
    .line 255
    .line 256
    :cond_c
    iget-object v1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->itemLyricsId:Ljava/lang/String;

    .line 257
    .line 258
    if-eqz v1, :cond_d

    .line 259
    .line 260
    const-string v1, "itemLyricsId="

    .line 261
    .line 262
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 263
    .line 264
    .line 265
    iget-object v1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->itemLyricsId:Ljava/lang/String;

    .line 266
    .line 267
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 268
    .line 269
    .line 270
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 271
    .line 272
    .line 273
    :cond_d
    const-string v1, "itemDuration="

    .line 274
    .line 275
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 276
    .line 277
    .line 278
    iget-wide v3, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->itemDuration:J

    .line 279
    .line 280
    invoke-virtual {v0, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 281
    .line 282
    .line 283
    const-string v1, ", itemStartPosition="

    .line 284
    .line 285
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 286
    .line 287
    .line 288
    iget-wide v3, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->itemStartPosition:J

    .line 289
    .line 290
    invoke-virtual {v0, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 291
    .line 292
    .line 293
    const-string v1, ", itemEndPosition="

    .line 294
    .line 295
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 296
    .line 297
    .line 298
    iget-wide v3, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->itemEndPosition:J

    .line 299
    .line 300
    invoke-virtual {v0, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 301
    .line 302
    .line 303
    const-string v1, ", offline="

    .line 304
    .line 305
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 306
    .line 307
    .line 308
    iget-boolean v1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->offline:Z

    .line 309
    .line 310
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 311
    .line 312
    .line 313
    const-string v1, ", subscriptionEnabled="

    .line 314
    .line 315
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 316
    .line 317
    .line 318
    iget-boolean v1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->subscriptionEnabled:Z

    .line 319
    .line 320
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 321
    .line 322
    .line 323
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 324
    .line 325
    .line 326
    iget-object v1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->featureName:Ljava/lang/String;

    .line 327
    .line 328
    if-eqz v1, :cond_e

    .line 329
    .line 330
    const-string v1, "featureName="

    .line 331
    .line 332
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 333
    .line 334
    .line 335
    iget-object v1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->featureName:Ljava/lang/String;

    .line 336
    .line 337
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 338
    .line 339
    .line 340
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 341
    .line 342
    .line 343
    :cond_e
    iget-object v1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->storeFrontId:Ljava/lang/String;

    .line 344
    .line 345
    if-eqz v1, :cond_f

    .line 346
    .line 347
    const-string v1, "storeFrontId="

    .line 348
    .line 349
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 350
    .line 351
    .line 352
    iget-object v1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->storeFrontId:Ljava/lang/String;

    .line 353
    .line 354
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 355
    .line 356
    .line 357
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 358
    .line 359
    .line 360
    :cond_f
    const-string v1, "persistentId="

    .line 361
    .line 362
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 363
    .line 364
    .line 365
    iget-wide v3, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->persistentId:J

    .line 366
    .line 367
    invoke-virtual {v0, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 368
    .line 369
    .line 370
    const-string v1, ", timestamp="

    .line 371
    .line 372
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 373
    .line 374
    .line 375
    iget-wide v3, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->timestamp:J

    .line 376
    .line 377
    invoke-virtual {v0, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 378
    .line 379
    .line 380
    const-string v1, ", timeZoneOffset="

    .line 381
    .line 382
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 383
    .line 384
    .line 385
    iget v1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->timeZoneOffset:I

    .line 386
    .line 387
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 388
    .line 389
    .line 390
    const-string v1, ", displayType="

    .line 391
    .line 392
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 393
    .line 394
    .line 395
    iget-wide v3, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->displayType:J

    .line 396
    .line 397
    invoke-virtual {v0, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 398
    .line 399
    .line 400
    const-string v1, ", lyricsLanguage="

    .line 401
    .line 402
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 403
    .line 404
    .line 405
    iget-object v1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->lyricsLanguage:Ljava/lang/String;

    .line 406
    .line 407
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 408
    .line 409
    .line 410
    const-string v1, ", userPreferenceLyricsSyllable="

    .line 411
    .line 412
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 413
    .line 414
    .line 415
    iget v1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->userPreferenceLyricsSyllable:I

    .line 416
    .line 417
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 418
    .line 419
    .line 420
    const-string v1, ", display-transliteration="

    .line 421
    .line 422
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 423
    .line 424
    .line 425
    iget-boolean v1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->displayTransliteration:Z

    .line 426
    .line 427
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 428
    .line 429
    .line 430
    const-string v1, ", display-translation="

    .line 431
    .line 432
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 433
    .line 434
    .line 435
    iget-boolean v1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->displayTranslation:Z

    .line 436
    .line 437
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 438
    .line 439
    .line 440
    const-string v1, ", attenuation-available="

    .line 441
    .line 442
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 443
    .line 444
    .line 445
    iget v1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->attenuationAvailable:I

    .line 446
    .line 447
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 448
    .line 449
    .line 450
    const-string v1, ", vocal-attenuation-duration-in-milliseconds="

    .line 451
    .line 452
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 453
    .line 454
    .line 455
    iget v1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->vocalAttenuationDurationMs:I

    .line 456
    .line 457
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 458
    .line 459
    .line 460
    const-string v1, ", audioVariantIndex="

    .line 461
    .line 462
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 463
    .line 464
    .line 465
    iget v1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->audioVariantIndex:I

    .line 466
    .line 467
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 468
    .line 469
    .line 470
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 471
    .line 472
    .line 473
    iget-wide v3, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->reportingAdamId:J

    .line 474
    .line 475
    cmp-long v1, v3, v5

    .line 476
    .line 477
    if-eqz v1, :cond_10

    .line 478
    .line 479
    const-string v1, "reportingAdamId="

    .line 480
    .line 481
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 482
    .line 483
    .line 484
    iget-wide v3, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->reportingAdamId:J

    .line 485
    .line 486
    invoke-virtual {v0, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 487
    .line 488
    .line 489
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 490
    .line 491
    .line 492
    :cond_10
    const-string v1, "debug="

    .line 493
    .line 494
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 495
    .line 496
    .line 497
    iget-object v1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->debugInformation:Ljava/lang/String;

    .line 498
    .line 499
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 500
    .line 501
    .line 502
    const-string v1, ", play-mode={"

    .line 503
    .line 504
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 505
    .line 506
    .line 507
    iget-object v1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->playMode:Ljava/util/Map;

    .line 508
    .line 509
    invoke-interface {v1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 510
    .line 511
    .line 512
    move-result-object v1

    .line 513
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 514
    .line 515
    .line 516
    move-result-object v1

    .line 517
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 518
    .line 519
    .line 520
    move-result v2

    .line 521
    const-string v3, "="

    .line 522
    .line 523
    if-eqz v2, :cond_11

    .line 524
    .line 525
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 526
    .line 527
    .line 528
    move-result-object v2

    .line 529
    check-cast v2, Ljava/util/Map$Entry;

    .line 530
    .line 531
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 532
    .line 533
    .line 534
    move-result-object v4

    .line 535
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 536
    .line 537
    .line 538
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 539
    .line 540
    .line 541
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 542
    .line 543
    .line 544
    move-result-object v2

    .line 545
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 546
    .line 547
    .line 548
    goto :goto_0

    .line 549
    :cond_11
    const-string v1, "}audio-quality-provided={"

    .line 550
    .line 551
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 552
    .line 553
    .line 554
    iget-object v1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->audioQualityProvided:Ljava/util/Map;

    .line 555
    .line 556
    invoke-interface {v1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 557
    .line 558
    .line 559
    move-result-object v1

    .line 560
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 561
    .line 562
    .line 563
    move-result-object v1

    .line 564
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 565
    .line 566
    .line 567
    move-result v2

    .line 568
    if-eqz v2, :cond_12

    .line 569
    .line 570
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 571
    .line 572
    .line 573
    move-result-object v2

    .line 574
    check-cast v2, Ljava/util/Map$Entry;

    .line 575
    .line 576
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 577
    .line 578
    .line 579
    move-result-object v4

    .line 580
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 581
    .line 582
    .line 583
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 584
    .line 585
    .line 586
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 587
    .line 588
    .line 589
    move-result-object v2

    .line 590
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 591
    .line 592
    .line 593
    goto :goto_1

    .line 594
    :cond_12
    const-string v1, "}audio-quality-targeted={"

    .line 595
    .line 596
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 597
    .line 598
    .line 599
    iget-object p0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->audioQualityTargeted:Ljava/util/Map;

    .line 600
    .line 601
    invoke-interface {p0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 602
    .line 603
    .line 604
    move-result-object p0

    .line 605
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 606
    .line 607
    .line 608
    move-result-object p0

    .line 609
    :goto_2
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 610
    .line 611
    .line 612
    move-result v1

    .line 613
    if-eqz v1, :cond_13

    .line 614
    .line 615
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 616
    .line 617
    .line 618
    move-result-object v1

    .line 619
    check-cast v1, Ljava/util/Map$Entry;

    .line 620
    .line 621
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 622
    .line 623
    .line 624
    move-result-object v2

    .line 625
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 626
    .line 627
    .line 628
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 629
    .line 630
    .line 631
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 632
    .line 633
    .line 634
    move-result-object v1

    .line 635
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 636
    .line 637
    .line 638
    goto :goto_2

    .line 639
    :cond_13
    const-string p0, "}}"

    .line 640
    .line 641
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 642
    .line 643
    .line 644
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 645
    .line 646
    .line 647
    move-result-object p0

    .line 648
    return-object p0
.end method

.method public writeToParcel(Landroid/os/Parcel;I)V
    .locals 9

    .line 1
    iget p2, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->containerType:I

    .line 2
    .line 3
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 4
    .line 5
    .line 6
    iget-wide v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->containerAdamId:J

    .line 7
    .line 8
    invoke-virtual {p1, v0, v1}, Landroid/os/Parcel;->writeLong(J)V

    .line 9
    .line 10
    .line 11
    iget-object p2, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->containerCloudAlbumId:Ljava/lang/String;

    .line 12
    .line 13
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget-wide v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->playlistCloudId:J

    .line 17
    .line 18
    invoke-virtual {p1, v0, v1}, Landroid/os/Parcel;->writeLong(J)V

    .line 19
    .line 20
    .line 21
    iget-object p2, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->playlistCloudLibraryUniversalId:Ljava/lang/String;

    .line 22
    .line 23
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    iget-object p2, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->playlistGlobalId:Ljava/lang/String;

    .line 27
    .line 28
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    iget-object p2, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->playlistVersionHash:Ljava/lang/String;

    .line 32
    .line 33
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    iget-object p2, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->stationId:Ljava/lang/String;

    .line 37
    .line 38
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    iget-object p2, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->stationHash:Ljava/lang/String;

    .line 42
    .line 43
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    iget p2, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->itemType:I

    .line 47
    .line 48
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 49
    .line 50
    .line 51
    iget p2, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->itemMediaType:I

    .line 52
    .line 53
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 54
    .line 55
    .line 56
    iget-wide v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->itemCloudId:J

    .line 57
    .line 58
    invoke-virtual {p1, v0, v1}, Landroid/os/Parcel;->writeLong(J)V

    .line 59
    .line 60
    .line 61
    iget-wide v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->itemPurchaseId:J

    .line 62
    .line 63
    invoke-virtual {p1, v0, v1}, Landroid/os/Parcel;->writeLong(J)V

    .line 64
    .line 65
    .line 66
    iget-wide v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->itemSubscriptionId:J

    .line 67
    .line 68
    invoke-virtual {p1, v0, v1}, Landroid/os/Parcel;->writeLong(J)V

    .line 69
    .line 70
    .line 71
    iget-object p2, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->itemLyricsId:Ljava/lang/String;

    .line 72
    .line 73
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    iget-wide v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->itemDuration:J

    .line 77
    .line 78
    invoke-virtual {p1, v0, v1}, Landroid/os/Parcel;->writeLong(J)V

    .line 79
    .line 80
    .line 81
    iget-wide v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->itemStartPosition:J

    .line 82
    .line 83
    invoke-virtual {p1, v0, v1}, Landroid/os/Parcel;->writeLong(J)V

    .line 84
    .line 85
    .line 86
    iget-wide v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->itemEndPosition:J

    .line 87
    .line 88
    invoke-virtual {p1, v0, v1}, Landroid/os/Parcel;->writeLong(J)V

    .line 89
    .line 90
    .line 91
    iget p2, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->eventType:I

    .line 92
    .line 93
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 94
    .line 95
    .line 96
    iget p2, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->eventEndReasonType:I

    .line 97
    .line 98
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 99
    .line 100
    .line 101
    iget p2, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->eventReasonHintType:I

    .line 102
    .line 103
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 104
    .line 105
    .line 106
    iget-boolean p2, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->offline:Z

    .line 107
    .line 108
    int-to-byte p2, p2

    .line 109
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeByte(B)V

    .line 110
    .line 111
    .line 112
    iget-boolean p2, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->subscriptionEnabled:Z

    .line 113
    .line 114
    int-to-byte p2, p2

    .line 115
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeByte(B)V

    .line 116
    .line 117
    .line 118
    iget-object p2, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->featureName:Ljava/lang/String;

    .line 119
    .line 120
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 121
    .line 122
    .line 123
    iget-object p2, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->storeFrontId:Ljava/lang/String;

    .line 124
    .line 125
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    iget-wide v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->persistentId:J

    .line 129
    .line 130
    invoke-virtual {p1, v0, v1}, Landroid/os/Parcel;->writeLong(J)V

    .line 131
    .line 132
    .line 133
    iget-object p2, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->universalId:Ljava/util/UUID;

    .line 134
    .line 135
    invoke-virtual {p2}, Ljava/util/UUID;->getMostSignificantBits()J

    .line 136
    .line 137
    .line 138
    move-result-wide v0

    .line 139
    invoke-virtual {p1, v0, v1}, Landroid/os/Parcel;->writeLong(J)V

    .line 140
    .line 141
    .line 142
    iget-object p2, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->universalId:Ljava/util/UUID;

    .line 143
    .line 144
    invoke-virtual {p2}, Ljava/util/UUID;->getLeastSignificantBits()J

    .line 145
    .line 146
    .line 147
    move-result-wide v0

    .line 148
    invoke-virtual {p1, v0, v1}, Landroid/os/Parcel;->writeLong(J)V

    .line 149
    .line 150
    .line 151
    iget-wide v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->timestamp:J

    .line 152
    .line 153
    invoke-virtual {p1, v0, v1}, Landroid/os/Parcel;->writeLong(J)V

    .line 154
    .line 155
    .line 156
    iget p2, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->timeZoneOffset:I

    .line 157
    .line 158
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 159
    .line 160
    .line 161
    iget-boolean p2, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->privateEnabled:Z

    .line 162
    .line 163
    int-to-byte p2, p2

    .line 164
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeByte(B)V

    .line 165
    .line 166
    .line 167
    iget-object p2, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->recommendationId:Ljava/lang/String;

    .line 168
    .line 169
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 170
    .line 171
    .line 172
    new-instance p2, Ljava/lang/StringBuilder;

    .line 173
    .line 174
    const-string v0, "trackInfo entry {"

    .line 175
    .line 176
    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 177
    .line 178
    .line 179
    new-instance v0, Ljava/util/HashMap;

    .line 180
    .line 181
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 182
    .line 183
    .line 184
    iget-object v1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->trackInfo:Ljava/util/Map;

    .line 185
    .line 186
    const/4 v2, 0x1

    .line 187
    const/4 v3, 0x0

    .line 188
    if-eqz v1, :cond_1

    .line 189
    .line 190
    invoke-interface {v1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 191
    .line 192
    .line 193
    move-result-object v1

    .line 194
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 195
    .line 196
    .line 197
    move-result-object v1

    .line 198
    move v4, v3

    .line 199
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 200
    .line 201
    .line 202
    move-result v5

    .line 203
    if-eqz v5, :cond_2

    .line 204
    .line 205
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 206
    .line 207
    .line 208
    move-result-object v5

    .line 209
    check-cast v5, Ljava/util/Map$Entry;

    .line 210
    .line 211
    invoke-interface {v5}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 212
    .line 213
    .line 214
    move-result-object v6

    .line 215
    invoke-interface {v5}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 216
    .line 217
    .line 218
    move-result-object v5

    .line 219
    instance-of v7, v6, Ljava/lang/String;

    .line 220
    .line 221
    if-eqz v7, :cond_0

    .line 222
    .line 223
    move-object v7, v6

    .line 224
    check-cast v7, Ljava/lang/String;

    .line 225
    .line 226
    invoke-virtual {v0, v7, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 227
    .line 228
    .line 229
    goto :goto_1

    .line 230
    :cond_0
    move v4, v2

    .line 231
    :goto_1
    const-string v7, "("

    .line 232
    .line 233
    invoke-virtual {p2, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 234
    .line 235
    .line 236
    invoke-virtual {p2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 237
    .line 238
    .line 239
    invoke-virtual {p2, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 240
    .line 241
    .line 242
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 243
    .line 244
    .line 245
    move-result-object v8

    .line 246
    invoke-virtual {p2, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 247
    .line 248
    .line 249
    const-string v8, ")="

    .line 250
    .line 251
    invoke-virtual {p2, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 252
    .line 253
    .line 254
    invoke-virtual {p2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 255
    .line 256
    .line 257
    invoke-virtual {p2, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 258
    .line 259
    .line 260
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 261
    .line 262
    .line 263
    move-result-object v5

    .line 264
    invoke-virtual {p2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 265
    .line 266
    .line 267
    const-string v5, "))"

    .line 268
    .line 269
    invoke-virtual {p2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 270
    .line 271
    .line 272
    goto :goto_0

    .line 273
    :cond_1
    move v4, v3

    .line 274
    :cond_2
    const-string v1, "}"

    .line 275
    .line 276
    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 277
    .line 278
    .line 279
    invoke-virtual {v0}, Ljava/util/HashMap;->isEmpty()Z

    .line 280
    .line 281
    .line 282
    move-result v1

    .line 283
    if-nez v1, :cond_3

    .line 284
    .line 285
    invoke-virtual {p1, v2}, Landroid/os/Parcel;->writeInt(I)V

    .line 286
    .line 287
    .line 288
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeMap(Ljava/util/Map;)V

    .line 289
    .line 290
    .line 291
    goto :goto_2

    .line 292
    :cond_3
    invoke-virtual {p1, v3}, Landroid/os/Parcel;->writeInt(I)V

    .line 293
    .line 294
    .line 295
    :goto_2
    if-eqz v4, :cond_4

    .line 296
    .line 297
    new-instance v0, Ljava/lang/StringBuilder;

    .line 298
    .line 299
    const-string v1, "TrackInfo has invalid data: "

    .line 300
    .line 301
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 302
    .line 303
    .line 304
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/StringBuilder;

    .line 305
    .line 306
    .line 307
    const-string p2, "; extra info: "

    .line 308
    .line 309
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 310
    .line 311
    .line 312
    invoke-virtual {p0}, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->toString()Ljava/lang/String;

    .line 313
    .line 314
    .line 315
    move-result-object p2

    .line 316
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 317
    .line 318
    .line 319
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 320
    .line 321
    .line 322
    move-result-object p2

    .line 323
    invoke-static {p2}, Ldc/c;->b(Ljava/lang/String;)V

    .line 324
    .line 325
    .line 326
    :cond_4
    iget-object p2, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->timedMetadata:[B

    .line 327
    .line 328
    if-nez p2, :cond_5

    .line 329
    .line 330
    goto :goto_3

    .line 331
    :cond_5
    array-length v3, p2

    .line 332
    :goto_3
    invoke-virtual {p1, v3}, Landroid/os/Parcel;->writeInt(I)V

    .line 333
    .line 334
    .line 335
    if-lez v3, :cond_6

    .line 336
    .line 337
    iget-object p2, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->timedMetadata:[B

    .line 338
    .line 339
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeByteArray([B)V

    .line 340
    .line 341
    .line 342
    :cond_6
    iget-object p2, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->clientAppPackageName:Ljava/lang/String;

    .line 343
    .line 344
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 345
    .line 346
    .line 347
    iget-object p2, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->clientAppVersion:Ljava/lang/String;

    .line 348
    .line 349
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 350
    .line 351
    .line 352
    iget-wide v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->displayType:J

    .line 353
    .line 354
    invoke-virtual {p1, v0, v1}, Landroid/os/Parcel;->writeLong(J)V

    .line 355
    .line 356
    .line 357
    iget-object p2, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->lyricsLanguage:Ljava/lang/String;

    .line 358
    .line 359
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 360
    .line 361
    .line 362
    iget p2, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->audioVariantIndex:I

    .line 363
    .line 364
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 365
    .line 366
    .line 367
    iget-object p2, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->playMode:Ljava/util/Map;

    .line 368
    .line 369
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeMap(Ljava/util/Map;)V

    .line 370
    .line 371
    .line 372
    iget-object p2, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->audioQualityProvided:Ljava/util/Map;

    .line 373
    .line 374
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeMap(Ljava/util/Map;)V

    .line 375
    .line 376
    .line 377
    iget-object p2, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->audioQualityTargeted:Ljava/util/Map;

    .line 378
    .line 379
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeMap(Ljava/util/Map;)V

    .line 380
    .line 381
    .line 382
    iget-wide v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->reportingAdamId:J

    .line 383
    .line 384
    invoke-virtual {p1, v0, v1}, Landroid/os/Parcel;->writeLong(J)V

    .line 385
    .line 386
    .line 387
    iget-object p2, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->debugInformation:Ljava/lang/String;

    .line 388
    .line 389
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 390
    .line 391
    .line 392
    iget p2, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->userPreferenceLyricsSyllable:I

    .line 393
    .line 394
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 395
    .line 396
    .line 397
    iget-boolean p2, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->displayTransliteration:Z

    .line 398
    .line 399
    int-to-byte p2, p2

    .line 400
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeByte(B)V

    .line 401
    .line 402
    .line 403
    iget-boolean p2, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->displayTranslation:Z

    .line 404
    .line 405
    int-to-byte p2, p2

    .line 406
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeByte(B)V

    .line 407
    .line 408
    .line 409
    iget p2, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->attenuationAvailable:I

    .line 410
    .line 411
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 412
    .line 413
    .line 414
    iget p2, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->vocalAttenuationDurationMs:I

    .line 415
    .line 416
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 417
    .line 418
    .line 419
    iget-boolean p0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->isCollaborative:Z

    .line 420
    .line 421
    int-to-byte p0, p0

    .line 422
    invoke-virtual {p1, p0}, Landroid/os/Parcel;->writeByte(B)V

    .line 423
    .line 424
    .line 425
    return-void
.end method
