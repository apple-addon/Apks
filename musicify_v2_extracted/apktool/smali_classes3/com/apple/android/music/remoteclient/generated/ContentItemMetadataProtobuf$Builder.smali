.class public final Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
.super Lcom/google/protobuf/I$b;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobufOrBuilder;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Builder"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/google/protobuf/I$b<",
        "Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;",
        ">;",
        "Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobufOrBuilder;"
    }
.end annotation


# instance fields
.field private activeFormatBuilder_:Lcom/google/protobuf/C0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/C0<",
            "Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobufOrBuilder;",
            ">;"
        }
    .end annotation
.end field

.field private activeFormatJustification_:I

.field private activeFormat_:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

.field private albumArtistName_:Ljava/lang/Object;

.field private albumName_:Ljava/lang/Object;

.field private albumTraits_:I

.field private albumYear_:Ljava/lang/Object;

.field private alternativeFormatsBuilder_:Lcom/google/protobuf/z0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/z0<",
            "Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobufOrBuilder;",
            ">;"
        }
    .end annotation
.end field

.field private alternativeFormats_:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;",
            ">;"
        }
    .end annotation
.end field

.field private appMetricsData_:Lcom/google/protobuf/h;

.field private artworkAvailable_:Z

.field private artworkDataHeightDeprecated_:I

.field private artworkDataWidthDeprecated_:I

.field private artworkFileURL_:Ljava/lang/Object;

.field private artworkIdentifier_:Ljava/lang/Object;

.field private artworkMIMEType_:Ljava/lang/Object;

.field private artworkURLTemplatesData_:Lcom/google/protobuf/h;

.field private artworkURL_:Ljava/lang/Object;

.field private assetURLString_:Ljava/lang/Object;

.field private audioRouteBuilder_:Lcom/google/protobuf/C0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/C0<",
            "Lcom/apple/android/music/remoteclient/generated/AudioRouteProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/AudioRouteProtobuf$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/AudioRouteProtobufOrBuilder;",
            ">;"
        }
    .end annotation
.end field

.field private audioRoute_:Lcom/apple/android/music/remoteclient/generated/AudioRouteProtobuf;

.field private bitField0_:I

.field private bitField1_:I

.field private bitField2_:I

.field private bitField3_:I

.field private brandIdentifier_:Ljava/lang/Object;

.field private chapterCount_:I

.field private classicalWork_:Ljava/lang/Object;

.field private collectionIdentifier_:Ljava/lang/Object;

.field private collectionInfoData_:Lcom/google/protobuf/h;

.field private composer_:Ljava/lang/Object;

.field private contentIdentifier_:Ljava/lang/Object;

.field private currentPlaybackDateData_:Lcom/google/protobuf/h;

.field private defaultPlaybackRate_:F

.field private deviceSpecificUserInfoData_:Lcom/google/protobuf/h;

.field private directorName_:Ljava/lang/Object;

.field private discNumber_:I

.field private downloadProgress_:F

.field private downloadState_:I

.field private durationStringLocalizationKey_:Ljava/lang/Object;

.field private duration_:D

.field private editingStyleFlags_:I

.field private elapsedTimeTimestamp_:D

.field private elapsedTime_:D

.field private episodeNumber_:I

.field private episodeType_:I

.field private formatTierPreference_:I

.field private genre_:Ljava/lang/Object;

.field private hasAlternativeFormats_:Z

.field private iTunesStoreAlbumArtistIdentifier_:J

.field private iTunesStoreAlbumIdentifier_:J

.field private iTunesStoreArtistIdentifier_:J

.field private iTunesStoreIdentifier_:J

.field private iTunesStoreSubscriptionIdentifier_:J

.field private inferredTimestamp_:D

.field private infoAvailable_:Z

.field private internationalStandardRecordingCode_:Ljava/lang/Object;

.field private isAdvertisement_:Z

.field private isAlwaysLive_:Z

.field private isContainer_:Z

.field private isCurrentlyPlaying_:Z

.field private isExplicitItem_:Z

.field private isInWishList_:Z

.field private isLiked_:Z

.field private isLoading_:Z

.field private isPlayable_:Z

.field private isResolvableParticipant_:Z

.field private isSharable_:Z

.field private isSteerable_:Z

.field private isStreamingContent_:Z

.field private languageOptionsAvailable_:Z

.field private legacyUniqueIdentifier_:J

.field private localizedContentRating_:Ljava/lang/Object;

.field private localizedDurationString_:Ljava/lang/Object;

.field private lyricsAdamID_:J

.field private lyricsAvailable_:Z

.field private lyricsURL_:Ljava/lang/Object;

.field private mediaSubType_:I

.field private mediaType_:I

.field private nowPlayingInfoData_:Lcom/google/protobuf/h;

.field private numberOfSections_:I

.field private participantIdentifier_:Ljava/lang/Object;

.field private participantName_:Ljava/lang/Object;

.field private playCount_:I

.field private playbackProgress_:F

.field private playbackRate_:F

.field private playlistTraits_:I

.field private playlistType_:I

.field private preferredFormatBuilder_:Lcom/google/protobuf/C0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/C0<",
            "Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobufOrBuilder;",
            ">;"
        }
    .end annotation
.end field

.field private preferredFormat_:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

.field private profileIdentifier_:Ljava/lang/Object;

.field private purchaseInfoData_:Lcom/google/protobuf/h;

.field private radioStationIdentifier_:J

.field private radioStationName_:Ljava/lang/Object;

.field private radioStationString_:Ljava/lang/Object;

.field private radioStationType_:I

.field private releaseDate_:D

.field private reportingAdamID_:J

.field private seasonNumber_:I

.field private seriesName_:Ljava/lang/Object;

.field private serviceIdentifier_:Ljava/lang/Object;

.field private songTraits_:I

.field private startTime_:D

.field private subtitle_:Ljava/lang/Object;

.field private title_:Ljava/lang/Object;

.field private totalDiscCount_:I

.field private totalTrackCount_:I

.field private trackArtistName_:Ljava/lang/Object;

.field private trackNumber_:I

.field private userInfoData_:Lcom/google/protobuf/h;


# direct methods
.method private constructor <init>()V
    .locals 2

    .line 3
    invoke-direct {p0}, Lcom/google/protobuf/I$b;-><init>()V

    .line 4
    const-string v0, ""

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->title_:Ljava/lang/Object;

    .line 5
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->subtitle_:Ljava/lang/Object;

    .line 6
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->albumName_:Ljava/lang/Object;

    .line 7
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->trackArtistName_:Ljava/lang/Object;

    .line 8
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->albumArtistName_:Ljava/lang/Object;

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->directorName_:Ljava/lang/Object;

    .line 10
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->localizedContentRating_:Ljava/lang/Object;

    .line 11
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->collectionIdentifier_:Ljava/lang/Object;

    .line 12
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->profileIdentifier_:Ljava/lang/Object;

    .line 13
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->artworkMIMEType_:Ljava/lang/Object;

    .line 14
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->assetURLString_:Ljava/lang/Object;

    .line 15
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->composer_:Ljava/lang/Object;

    .line 16
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->genre_:Ljava/lang/Object;

    .line 17
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->contentIdentifier_:Ljava/lang/Object;

    .line 18
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->radioStationName_:Ljava/lang/Object;

    .line 19
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->radioStationString_:Ljava/lang/Object;

    .line 20
    sget-object v1, Lcom/google/protobuf/h;->b:Lcom/google/protobuf/h$h;

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->purchaseInfoData_:Lcom/google/protobuf/h;

    .line 21
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->appMetricsData_:Lcom/google/protobuf/h;

    .line 22
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->seriesName_:Ljava/lang/Object;

    .line 23
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->nowPlayingInfoData_:Lcom/google/protobuf/h;

    .line 24
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->userInfoData_:Lcom/google/protobuf/h;

    .line 25
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->artworkURL_:Ljava/lang/Object;

    .line 26
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->lyricsURL_:Ljava/lang/Object;

    .line 27
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->deviceSpecificUserInfoData_:Lcom/google/protobuf/h;

    .line 28
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->collectionInfoData_:Lcom/google/protobuf/h;

    .line 29
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->serviceIdentifier_:Ljava/lang/Object;

    .line 30
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->currentPlaybackDateData_:Lcom/google/protobuf/h;

    .line 31
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->artworkIdentifier_:Ljava/lang/Object;

    .line 32
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->artworkURLTemplatesData_:Lcom/google/protobuf/h;

    .line 33
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->artworkFileURL_:Ljava/lang/Object;

    .line 34
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->brandIdentifier_:Ljava/lang/Object;

    .line 35
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->localizedDurationString_:Ljava/lang/Object;

    .line 36
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->albumYear_:Ljava/lang/Object;

    const/4 v1, 0x0

    .line 37
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->songTraits_:I

    .line 38
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->albumTraits_:I

    .line 39
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->playlistTraits_:I

    .line 40
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->activeFormatJustification_:I

    const/4 v1, 0x1

    .line 41
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->formatTierPreference_:I

    .line 42
    sget-object v1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->alternativeFormats_:Ljava/util/List;

    .line 43
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->participantName_:Ljava/lang/Object;

    .line 44
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->participantIdentifier_:Ljava/lang/Object;

    .line 45
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->classicalWork_:Ljava/lang/Object;

    .line 46
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->durationStringLocalizationKey_:Ljava/lang/Object;

    .line 47
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->internationalStandardRecordingCode_:Ljava/lang/Object;

    .line 48
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->maybeForceBuilderInitialization()V

    return-void
.end method

.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;-><init>()V

    return-void
.end method

.method private constructor <init>(Lcom/google/protobuf/I$c;)V
    .locals 1

    .line 49
    invoke-direct {p0, p1}, Lcom/google/protobuf/I$b;-><init>(Lcom/google/protobuf/I$c;)V

    .line 50
    const-string p1, ""

    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->title_:Ljava/lang/Object;

    .line 51
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->subtitle_:Ljava/lang/Object;

    .line 52
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->albumName_:Ljava/lang/Object;

    .line 53
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->trackArtistName_:Ljava/lang/Object;

    .line 54
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->albumArtistName_:Ljava/lang/Object;

    .line 55
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->directorName_:Ljava/lang/Object;

    .line 56
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->localizedContentRating_:Ljava/lang/Object;

    .line 57
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->collectionIdentifier_:Ljava/lang/Object;

    .line 58
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->profileIdentifier_:Ljava/lang/Object;

    .line 59
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->artworkMIMEType_:Ljava/lang/Object;

    .line 60
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->assetURLString_:Ljava/lang/Object;

    .line 61
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->composer_:Ljava/lang/Object;

    .line 62
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->genre_:Ljava/lang/Object;

    .line 63
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->contentIdentifier_:Ljava/lang/Object;

    .line 64
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->radioStationName_:Ljava/lang/Object;

    .line 65
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->radioStationString_:Ljava/lang/Object;

    .line 66
    sget-object v0, Lcom/google/protobuf/h;->b:Lcom/google/protobuf/h$h;

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->purchaseInfoData_:Lcom/google/protobuf/h;

    .line 67
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->appMetricsData_:Lcom/google/protobuf/h;

    .line 68
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->seriesName_:Ljava/lang/Object;

    .line 69
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->nowPlayingInfoData_:Lcom/google/protobuf/h;

    .line 70
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->userInfoData_:Lcom/google/protobuf/h;

    .line 71
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->artworkURL_:Ljava/lang/Object;

    .line 72
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->lyricsURL_:Ljava/lang/Object;

    .line 73
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->deviceSpecificUserInfoData_:Lcom/google/protobuf/h;

    .line 74
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->collectionInfoData_:Lcom/google/protobuf/h;

    .line 75
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->serviceIdentifier_:Ljava/lang/Object;

    .line 76
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->currentPlaybackDateData_:Lcom/google/protobuf/h;

    .line 77
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->artworkIdentifier_:Ljava/lang/Object;

    .line 78
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->artworkURLTemplatesData_:Lcom/google/protobuf/h;

    .line 79
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->artworkFileURL_:Ljava/lang/Object;

    .line 80
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->brandIdentifier_:Ljava/lang/Object;

    .line 81
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->localizedDurationString_:Ljava/lang/Object;

    .line 82
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->albumYear_:Ljava/lang/Object;

    const/4 v0, 0x0

    .line 83
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->songTraits_:I

    .line 84
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->albumTraits_:I

    .line 85
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->playlistTraits_:I

    .line 86
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->activeFormatJustification_:I

    const/4 v0, 0x1

    .line 87
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->formatTierPreference_:I

    .line 88
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->alternativeFormats_:Ljava/util/List;

    .line 89
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->participantName_:Ljava/lang/Object;

    .line 90
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->participantIdentifier_:Ljava/lang/Object;

    .line 91
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->classicalWork_:Ljava/lang/Object;

    .line 92
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->durationStringLocalizationKey_:Ljava/lang/Object;

    .line 93
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->internationalStandardRecordingCode_:Ljava/lang/Object;

    .line 94
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->maybeForceBuilderInitialization()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/google/protobuf/I$c;I)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;-><init>(Lcom/google/protobuf/I$c;)V

    return-void
.end method

.method private buildPartial0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)V
    .locals 5

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v1, v0, 0x1

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->title_:Ljava/lang/Object;

    .line 8
    .line 9
    invoke-static {p1, v1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->F1(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v1, 0x0

    .line 15
    :goto_0
    and-int/lit8 v2, v0, 0x2

    .line 16
    .line 17
    if-eqz v2, :cond_1

    .line 18
    .line 19
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->subtitle_:Ljava/lang/Object;

    .line 20
    .line 21
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->E1(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    or-int/lit8 v1, v1, 0x2

    .line 25
    .line 26
    :cond_1
    and-int/lit8 v2, v0, 0x4

    .line 27
    .line 28
    if-eqz v2, :cond_2

    .line 29
    .line 30
    iget-boolean v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->isContainer_:Z

    .line 31
    .line 32
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->N0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Z)V

    .line 33
    .line 34
    .line 35
    or-int/lit8 v1, v1, 0x4

    .line 36
    .line 37
    :cond_2
    and-int/lit8 v2, v0, 0x8

    .line 38
    .line 39
    if-eqz v2, :cond_3

    .line 40
    .line 41
    iget-boolean v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->isPlayable_:Z

    .line 42
    .line 43
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->T0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Z)V

    .line 44
    .line 45
    .line 46
    or-int/lit8 v1, v1, 0x8

    .line 47
    .line 48
    :cond_3
    and-int/lit8 v2, v0, 0x10

    .line 49
    .line 50
    if-eqz v2, :cond_4

    .line 51
    .line 52
    iget v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->playbackProgress_:F

    .line 53
    .line 54
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->m1(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;F)V

    .line 55
    .line 56
    .line 57
    or-int/lit8 v1, v1, 0x10

    .line 58
    .line 59
    :cond_4
    and-int/lit8 v2, v0, 0x20

    .line 60
    .line 61
    if-eqz v2, :cond_5

    .line 62
    .line 63
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->albumName_:Ljava/lang/Object;

    .line 64
    .line 65
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->M(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    or-int/lit8 v1, v1, 0x20

    .line 69
    .line 70
    :cond_5
    and-int/lit8 v2, v0, 0x40

    .line 71
    .line 72
    if-eqz v2, :cond_6

    .line 73
    .line 74
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->trackArtistName_:Ljava/lang/Object;

    .line 75
    .line 76
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->I1(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    or-int/lit8 v1, v1, 0x40

    .line 80
    .line 81
    :cond_6
    and-int/lit16 v2, v0, 0x80

    .line 82
    .line 83
    if-eqz v2, :cond_7

    .line 84
    .line 85
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->albumArtistName_:Ljava/lang/Object;

    .line 86
    .line 87
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->L(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Ljava/lang/Object;)V

    .line 88
    .line 89
    .line 90
    or-int/lit16 v1, v1, 0x80

    .line 91
    .line 92
    :cond_7
    and-int/lit16 v2, v0, 0x100

    .line 93
    .line 94
    if-eqz v2, :cond_8

    .line 95
    .line 96
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->directorName_:Ljava/lang/Object;

    .line 97
    .line 98
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->p0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Ljava/lang/Object;)V

    .line 99
    .line 100
    .line 101
    or-int/lit16 v1, v1, 0x100

    .line 102
    .line 103
    :cond_8
    and-int/lit16 v2, v0, 0x200

    .line 104
    .line 105
    if-eqz v2, :cond_9

    .line 106
    .line 107
    iget v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->seasonNumber_:I

    .line 108
    .line 109
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->z1(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;I)V

    .line 110
    .line 111
    .line 112
    or-int/lit16 v1, v1, 0x200

    .line 113
    .line 114
    :cond_9
    and-int/lit16 v2, v0, 0x400

    .line 115
    .line 116
    if-eqz v2, :cond_a

    .line 117
    .line 118
    iget v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->episodeNumber_:I

    .line 119
    .line 120
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->y0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;I)V

    .line 121
    .line 122
    .line 123
    or-int/lit16 v1, v1, 0x400

    .line 124
    .line 125
    :cond_a
    and-int/lit16 v2, v0, 0x800

    .line 126
    .line 127
    if-eqz v2, :cond_b

    .line 128
    .line 129
    iget-wide v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->releaseDate_:D

    .line 130
    .line 131
    invoke-static {p1, v2, v3}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->x1(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;D)V

    .line 132
    .line 133
    .line 134
    or-int/lit16 v1, v1, 0x800

    .line 135
    .line 136
    :cond_b
    and-int/lit16 v2, v0, 0x1000

    .line 137
    .line 138
    if-eqz v2, :cond_c

    .line 139
    .line 140
    iget v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->playCount_:I

    .line 141
    .line 142
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->l1(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;I)V

    .line 143
    .line 144
    .line 145
    or-int/lit16 v1, v1, 0x1000

    .line 146
    .line 147
    :cond_c
    and-int/lit16 v2, v0, 0x2000

    .line 148
    .line 149
    if-eqz v2, :cond_d

    .line 150
    .line 151
    iget-wide v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->duration_:D

    .line 152
    .line 153
    invoke-static {p1, v2, v3}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->u0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;D)V

    .line 154
    .line 155
    .line 156
    or-int/lit16 v1, v1, 0x2000

    .line 157
    .line 158
    :cond_d
    and-int/lit16 v2, v0, 0x4000

    .line 159
    .line 160
    if-eqz v2, :cond_e

    .line 161
    .line 162
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->localizedContentRating_:Ljava/lang/Object;

    .line 163
    .line 164
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->a1(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Ljava/lang/Object;)V

    .line 165
    .line 166
    .line 167
    or-int/lit16 v1, v1, 0x4000

    .line 168
    .line 169
    :cond_e
    const v2, 0x8000

    .line 170
    .line 171
    .line 172
    and-int v3, v0, v2

    .line 173
    .line 174
    if-eqz v3, :cond_f

    .line 175
    .line 176
    iget-boolean v3, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->isExplicitItem_:Z

    .line 177
    .line 178
    invoke-static {p1, v3}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->P0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Z)V

    .line 179
    .line 180
    .line 181
    or-int/2addr v1, v2

    .line 182
    :cond_f
    const/high16 v2, 0x10000

    .line 183
    .line 184
    and-int v3, v0, v2

    .line 185
    .line 186
    if-eqz v3, :cond_10

    .line 187
    .line 188
    iget v3, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->playlistType_:I

    .line 189
    .line 190
    invoke-static {p1, v3}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->p1(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;I)V

    .line 191
    .line 192
    .line 193
    or-int/2addr v1, v2

    .line 194
    :cond_10
    const/high16 v2, 0x20000

    .line 195
    .line 196
    and-int v3, v0, v2

    .line 197
    .line 198
    if-eqz v3, :cond_11

    .line 199
    .line 200
    iget v3, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->radioStationType_:I

    .line 201
    .line 202
    invoke-static {p1, v3}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->w1(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;I)V

    .line 203
    .line 204
    .line 205
    or-int/2addr v1, v2

    .line 206
    :cond_11
    const/high16 v2, 0x40000

    .line 207
    .line 208
    and-int v3, v0, v2

    .line 209
    .line 210
    if-eqz v3, :cond_12

    .line 211
    .line 212
    iget-boolean v3, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->artworkAvailable_:Z

    .line 213
    .line 214
    invoke-static {p1, v3}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->R(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Z)V

    .line 215
    .line 216
    .line 217
    or-int/2addr v1, v2

    .line 218
    :cond_12
    const/high16 v2, 0x80000

    .line 219
    .line 220
    and-int v3, v0, v2

    .line 221
    .line 222
    if-eqz v3, :cond_13

    .line 223
    .line 224
    iget-boolean v3, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->infoAvailable_:Z

    .line 225
    .line 226
    invoke-static {p1, v3}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->J0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Z)V

    .line 227
    .line 228
    .line 229
    or-int/2addr v1, v2

    .line 230
    :cond_13
    const/high16 v2, 0x100000

    .line 231
    .line 232
    and-int v3, v0, v2

    .line 233
    .line 234
    if-eqz v3, :cond_14

    .line 235
    .line 236
    iget-boolean v3, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->languageOptionsAvailable_:Z

    .line 237
    .line 238
    invoke-static {p1, v3}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->Y0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Z)V

    .line 239
    .line 240
    .line 241
    or-int/2addr v1, v2

    .line 242
    :cond_14
    const/high16 v2, 0x200000

    .line 243
    .line 244
    and-int v3, v0, v2

    .line 245
    .line 246
    if-eqz v3, :cond_15

    .line 247
    .line 248
    iget v3, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->numberOfSections_:I

    .line 249
    .line 250
    invoke-static {p1, v3}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->i1(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;I)V

    .line 251
    .line 252
    .line 253
    or-int/2addr v1, v2

    .line 254
    :cond_15
    const/high16 v2, 0x400000

    .line 255
    .line 256
    and-int v3, v0, v2

    .line 257
    .line 258
    if-eqz v3, :cond_16

    .line 259
    .line 260
    iget-boolean v3, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->lyricsAvailable_:Z

    .line 261
    .line 262
    invoke-static {p1, v3}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->d1(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Z)V

    .line 263
    .line 264
    .line 265
    or-int/2addr v1, v2

    .line 266
    :cond_16
    const/high16 v2, 0x800000

    .line 267
    .line 268
    and-int v3, v0, v2

    .line 269
    .line 270
    if-eqz v3, :cond_17

    .line 271
    .line 272
    iget v3, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->editingStyleFlags_:I

    .line 273
    .line 274
    invoke-static {p1, v3}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->v0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;I)V

    .line 275
    .line 276
    .line 277
    or-int/2addr v1, v2

    .line 278
    :cond_17
    const/high16 v2, 0x1000000

    .line 279
    .line 280
    and-int v3, v0, v2

    .line 281
    .line 282
    if-eqz v3, :cond_18

    .line 283
    .line 284
    iget-boolean v3, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->isStreamingContent_:Z

    .line 285
    .line 286
    invoke-static {p1, v3}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->X0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Z)V

    .line 287
    .line 288
    .line 289
    or-int/2addr v1, v2

    .line 290
    :cond_18
    const/high16 v2, 0x2000000

    .line 291
    .line 292
    and-int v3, v0, v2

    .line 293
    .line 294
    if-eqz v3, :cond_19

    .line 295
    .line 296
    iget-boolean v3, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->isCurrentlyPlaying_:Z

    .line 297
    .line 298
    invoke-static {p1, v3}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->O0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Z)V

    .line 299
    .line 300
    .line 301
    or-int/2addr v1, v2

    .line 302
    :cond_19
    const/high16 v2, 0x4000000

    .line 303
    .line 304
    and-int v3, v0, v2

    .line 305
    .line 306
    if-eqz v3, :cond_1a

    .line 307
    .line 308
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->collectionIdentifier_:Ljava/lang/Object;

    .line 309
    .line 310
    invoke-static {p1, v3}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->i0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Ljava/lang/Object;)V

    .line 311
    .line 312
    .line 313
    or-int/2addr v1, v2

    .line 314
    :cond_1a
    const/high16 v2, 0x8000000

    .line 315
    .line 316
    and-int v3, v0, v2

    .line 317
    .line 318
    if-eqz v3, :cond_1b

    .line 319
    .line 320
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->profileIdentifier_:Ljava/lang/Object;

    .line 321
    .line 322
    invoke-static {p1, v3}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->r1(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Ljava/lang/Object;)V

    .line 323
    .line 324
    .line 325
    or-int/2addr v1, v2

    .line 326
    :cond_1b
    const/high16 v2, 0x10000000

    .line 327
    .line 328
    and-int v3, v0, v2

    .line 329
    .line 330
    if-eqz v3, :cond_1c

    .line 331
    .line 332
    iget-wide v3, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->startTime_:D

    .line 333
    .line 334
    invoke-static {p1, v3, v4}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->D1(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;D)V

    .line 335
    .line 336
    .line 337
    or-int/2addr v1, v2

    .line 338
    :cond_1c
    const/high16 v2, 0x20000000

    .line 339
    .line 340
    and-int/2addr v2, v0

    .line 341
    if-eqz v2, :cond_1d

    .line 342
    .line 343
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->artworkMIMEType_:Ljava/lang/Object;

    .line 344
    .line 345
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->W(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Ljava/lang/Object;)V

    .line 346
    .line 347
    .line 348
    const/high16 v2, 0x20000000

    .line 349
    .line 350
    or-int/2addr v1, v2

    .line 351
    :cond_1d
    const/high16 v2, 0x40000000    # 2.0f

    .line 352
    .line 353
    and-int/2addr v2, v0

    .line 354
    if-eqz v2, :cond_1e

    .line 355
    .line 356
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->assetURLString_:Ljava/lang/Object;

    .line 357
    .line 358
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->Z(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Ljava/lang/Object;)V

    .line 359
    .line 360
    .line 361
    const/high16 v2, 0x40000000    # 2.0f

    .line 362
    .line 363
    or-int/2addr v1, v2

    .line 364
    :cond_1e
    const/high16 v2, -0x80000000

    .line 365
    .line 366
    and-int/2addr v0, v2

    .line 367
    if-eqz v0, :cond_1f

    .line 368
    .line 369
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->composer_:Ljava/lang/Object;

    .line 370
    .line 371
    invoke-static {p1, p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->k0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Ljava/lang/Object;)V

    .line 372
    .line 373
    .line 374
    const/high16 p0, -0x80000000

    .line 375
    .line 376
    or-int/2addr v1, p0

    .line 377
    :cond_1f
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->j(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)I

    .line 378
    .line 379
    .line 380
    move-result p0

    .line 381
    or-int/2addr p0, v1

    .line 382
    invoke-static {p1, p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->b0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;I)V

    .line 383
    .line 384
    .line 385
    return-void
.end method

.method private buildPartial1(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)V
    .locals 5

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    and-int/lit8 v1, v0, 0x1

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->discNumber_:I

    .line 8
    .line 9
    invoke-static {p1, v1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->q0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;I)V

    .line 10
    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v1, 0x0

    .line 15
    :goto_0
    and-int/lit8 v2, v0, 0x2

    .line 16
    .line 17
    if-eqz v2, :cond_1

    .line 18
    .line 19
    iget-wide v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->elapsedTime_:D

    .line 20
    .line 21
    invoke-static {p1, v2, v3}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->x0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;D)V

    .line 22
    .line 23
    .line 24
    or-int/lit8 v1, v1, 0x2

    .line 25
    .line 26
    :cond_1
    and-int/lit8 v2, v0, 0x4

    .line 27
    .line 28
    if-eqz v2, :cond_2

    .line 29
    .line 30
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->genre_:Ljava/lang/Object;

    .line 31
    .line 32
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->B0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    or-int/lit8 v1, v1, 0x4

    .line 36
    .line 37
    :cond_2
    and-int/lit8 v2, v0, 0x8

    .line 38
    .line 39
    if-eqz v2, :cond_3

    .line 40
    .line 41
    iget-boolean v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->isAlwaysLive_:Z

    .line 42
    .line 43
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->M0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Z)V

    .line 44
    .line 45
    .line 46
    or-int/lit8 v1, v1, 0x8

    .line 47
    .line 48
    :cond_3
    and-int/lit8 v2, v0, 0x10

    .line 49
    .line 50
    if-eqz v2, :cond_4

    .line 51
    .line 52
    iget v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->playbackRate_:F

    .line 53
    .line 54
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->n1(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;F)V

    .line 55
    .line 56
    .line 57
    or-int/lit8 v1, v1, 0x10

    .line 58
    .line 59
    :cond_4
    and-int/lit8 v2, v0, 0x20

    .line 60
    .line 61
    if-eqz v2, :cond_5

    .line 62
    .line 63
    iget v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->chapterCount_:I

    .line 64
    .line 65
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->g0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;I)V

    .line 66
    .line 67
    .line 68
    or-int/lit8 v1, v1, 0x20

    .line 69
    .line 70
    :cond_5
    and-int/lit8 v2, v0, 0x40

    .line 71
    .line 72
    if-eqz v2, :cond_6

    .line 73
    .line 74
    iget v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->totalDiscCount_:I

    .line 75
    .line 76
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->G1(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;I)V

    .line 77
    .line 78
    .line 79
    or-int/lit8 v1, v1, 0x40

    .line 80
    .line 81
    :cond_6
    and-int/lit16 v2, v0, 0x80

    .line 82
    .line 83
    if-eqz v2, :cond_7

    .line 84
    .line 85
    iget v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->totalTrackCount_:I

    .line 86
    .line 87
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->H1(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;I)V

    .line 88
    .line 89
    .line 90
    or-int/lit16 v1, v1, 0x80

    .line 91
    .line 92
    :cond_7
    and-int/lit16 v2, v0, 0x100

    .line 93
    .line 94
    if-eqz v2, :cond_8

    .line 95
    .line 96
    iget v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->trackNumber_:I

    .line 97
    .line 98
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->J1(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;I)V

    .line 99
    .line 100
    .line 101
    or-int/lit16 v1, v1, 0x100

    .line 102
    .line 103
    :cond_8
    and-int/lit16 v2, v0, 0x200

    .line 104
    .line 105
    if-eqz v2, :cond_9

    .line 106
    .line 107
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->contentIdentifier_:Ljava/lang/Object;

    .line 108
    .line 109
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->l0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Ljava/lang/Object;)V

    .line 110
    .line 111
    .line 112
    or-int/lit16 v1, v1, 0x200

    .line 113
    .line 114
    :cond_9
    and-int/lit16 v2, v0, 0x400

    .line 115
    .line 116
    if-eqz v2, :cond_a

    .line 117
    .line 118
    iget-boolean v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->isSharable_:Z

    .line 119
    .line 120
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->V0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Z)V

    .line 121
    .line 122
    .line 123
    or-int/lit16 v1, v1, 0x400

    .line 124
    .line 125
    :cond_a
    and-int/lit16 v2, v0, 0x800

    .line 126
    .line 127
    if-eqz v2, :cond_b

    .line 128
    .line 129
    iget-boolean v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->isLiked_:Z

    .line 130
    .line 131
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->R0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Z)V

    .line 132
    .line 133
    .line 134
    or-int/lit16 v1, v1, 0x800

    .line 135
    .line 136
    :cond_b
    and-int/lit16 v2, v0, 0x1000

    .line 137
    .line 138
    if-eqz v2, :cond_c

    .line 139
    .line 140
    iget-boolean v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->isInWishList_:Z

    .line 141
    .line 142
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->Q0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Z)V

    .line 143
    .line 144
    .line 145
    or-int/lit16 v1, v1, 0x1000

    .line 146
    .line 147
    :cond_c
    and-int/lit16 v2, v0, 0x2000

    .line 148
    .line 149
    if-eqz v2, :cond_d

    .line 150
    .line 151
    iget-wide v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->radioStationIdentifier_:J

    .line 152
    .line 153
    invoke-static {p1, v2, v3}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->t1(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;J)V

    .line 154
    .line 155
    .line 156
    or-int/lit16 v1, v1, 0x2000

    .line 157
    .line 158
    :cond_d
    and-int/lit16 v2, v0, 0x4000

    .line 159
    .line 160
    if-eqz v2, :cond_e

    .line 161
    .line 162
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->radioStationName_:Ljava/lang/Object;

    .line 163
    .line 164
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->u1(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Ljava/lang/Object;)V

    .line 165
    .line 166
    .line 167
    or-int/lit16 v1, v1, 0x4000

    .line 168
    .line 169
    :cond_e
    const v2, 0x8000

    .line 170
    .line 171
    .line 172
    and-int v3, v0, v2

    .line 173
    .line 174
    if-eqz v3, :cond_f

    .line 175
    .line 176
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->radioStationString_:Ljava/lang/Object;

    .line 177
    .line 178
    invoke-static {p1, v3}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->v1(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Ljava/lang/Object;)V

    .line 179
    .line 180
    .line 181
    or-int/2addr v1, v2

    .line 182
    :cond_f
    const/high16 v2, 0x10000

    .line 183
    .line 184
    and-int v3, v0, v2

    .line 185
    .line 186
    if-eqz v3, :cond_10

    .line 187
    .line 188
    iget-wide v3, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->iTunesStoreIdentifier_:J

    .line 189
    .line 190
    invoke-static {p1, v3, v4}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->G0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;J)V

    .line 191
    .line 192
    .line 193
    or-int/2addr v1, v2

    .line 194
    :cond_10
    const/high16 v2, 0x20000

    .line 195
    .line 196
    and-int v3, v0, v2

    .line 197
    .line 198
    if-eqz v3, :cond_11

    .line 199
    .line 200
    iget-wide v3, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->iTunesStoreSubscriptionIdentifier_:J

    .line 201
    .line 202
    invoke-static {p1, v3, v4}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->H0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;J)V

    .line 203
    .line 204
    .line 205
    or-int/2addr v1, v2

    .line 206
    :cond_11
    const/high16 v2, 0x40000

    .line 207
    .line 208
    and-int v3, v0, v2

    .line 209
    .line 210
    if-eqz v3, :cond_12

    .line 211
    .line 212
    iget-wide v3, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->iTunesStoreArtistIdentifier_:J

    .line 213
    .line 214
    invoke-static {p1, v3, v4}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->F0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;J)V

    .line 215
    .line 216
    .line 217
    or-int/2addr v1, v2

    .line 218
    :cond_12
    const/high16 v2, 0x80000

    .line 219
    .line 220
    and-int v3, v0, v2

    .line 221
    .line 222
    if-eqz v3, :cond_13

    .line 223
    .line 224
    iget-wide v3, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->iTunesStoreAlbumIdentifier_:J

    .line 225
    .line 226
    invoke-static {p1, v3, v4}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->E0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;J)V

    .line 227
    .line 228
    .line 229
    or-int/2addr v1, v2

    .line 230
    :cond_13
    const/high16 v2, 0x100000

    .line 231
    .line 232
    and-int v3, v0, v2

    .line 233
    .line 234
    if-eqz v3, :cond_14

    .line 235
    .line 236
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->purchaseInfoData_:Lcom/google/protobuf/h;

    .line 237
    .line 238
    invoke-static {p1, v3}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->s1(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Lcom/google/protobuf/h;)V

    .line 239
    .line 240
    .line 241
    or-int/2addr v1, v2

    .line 242
    :cond_14
    const/high16 v2, 0x200000

    .line 243
    .line 244
    and-int v3, v0, v2

    .line 245
    .line 246
    if-eqz v3, :cond_15

    .line 247
    .line 248
    iget v3, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->defaultPlaybackRate_:F

    .line 249
    .line 250
    invoke-static {p1, v3}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->n0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;F)V

    .line 251
    .line 252
    .line 253
    or-int/2addr v1, v2

    .line 254
    :cond_15
    const/high16 v2, 0x400000

    .line 255
    .line 256
    and-int v3, v0, v2

    .line 257
    .line 258
    if-eqz v3, :cond_16

    .line 259
    .line 260
    iget v3, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->downloadState_:I

    .line 261
    .line 262
    invoke-static {p1, v3}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->s0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;I)V

    .line 263
    .line 264
    .line 265
    or-int/2addr v1, v2

    .line 266
    :cond_16
    const/high16 v2, 0x800000

    .line 267
    .line 268
    and-int v3, v0, v2

    .line 269
    .line 270
    if-eqz v3, :cond_17

    .line 271
    .line 272
    iget v3, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->downloadProgress_:F

    .line 273
    .line 274
    invoke-static {p1, v3}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->r0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;F)V

    .line 275
    .line 276
    .line 277
    or-int/2addr v1, v2

    .line 278
    :cond_17
    const/high16 v2, 0x1000000

    .line 279
    .line 280
    and-int v3, v0, v2

    .line 281
    .line 282
    if-eqz v3, :cond_18

    .line 283
    .line 284
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->appMetricsData_:Lcom/google/protobuf/h;

    .line 285
    .line 286
    invoke-static {p1, v3}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->Q(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Lcom/google/protobuf/h;)V

    .line 287
    .line 288
    .line 289
    or-int/2addr v1, v2

    .line 290
    :cond_18
    const/high16 v2, 0x2000000

    .line 291
    .line 292
    and-int v3, v0, v2

    .line 293
    .line 294
    if-eqz v3, :cond_19

    .line 295
    .line 296
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->seriesName_:Ljava/lang/Object;

    .line 297
    .line 298
    invoke-static {p1, v3}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->A1(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Ljava/lang/Object;)V

    .line 299
    .line 300
    .line 301
    or-int/2addr v1, v2

    .line 302
    :cond_19
    const/high16 v2, 0x4000000

    .line 303
    .line 304
    and-int v3, v0, v2

    .line 305
    .line 306
    if-eqz v3, :cond_1a

    .line 307
    .line 308
    iget v3, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->mediaType_:I

    .line 309
    .line 310
    invoke-static {p1, v3}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->g1(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;I)V

    .line 311
    .line 312
    .line 313
    or-int/2addr v1, v2

    .line 314
    :cond_1a
    const/high16 v2, 0x8000000

    .line 315
    .line 316
    and-int v3, v0, v2

    .line 317
    .line 318
    if-eqz v3, :cond_1b

    .line 319
    .line 320
    iget v3, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->mediaSubType_:I

    .line 321
    .line 322
    invoke-static {p1, v3}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->f1(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;I)V

    .line 323
    .line 324
    .line 325
    or-int/2addr v1, v2

    .line 326
    :cond_1b
    const/high16 v2, 0x10000000

    .line 327
    .line 328
    and-int v3, v0, v2

    .line 329
    .line 330
    if-eqz v3, :cond_1c

    .line 331
    .line 332
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->nowPlayingInfoData_:Lcom/google/protobuf/h;

    .line 333
    .line 334
    invoke-static {p1, v3}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->h1(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Lcom/google/protobuf/h;)V

    .line 335
    .line 336
    .line 337
    or-int/2addr v1, v2

    .line 338
    :cond_1c
    const/high16 v2, 0x20000000

    .line 339
    .line 340
    and-int/2addr v2, v0

    .line 341
    if-eqz v2, :cond_1d

    .line 342
    .line 343
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->userInfoData_:Lcom/google/protobuf/h;

    .line 344
    .line 345
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->K1(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Lcom/google/protobuf/h;)V

    .line 346
    .line 347
    .line 348
    const/high16 v2, 0x20000000

    .line 349
    .line 350
    or-int/2addr v1, v2

    .line 351
    :cond_1d
    const/high16 v2, 0x40000000    # 2.0f

    .line 352
    .line 353
    and-int/2addr v2, v0

    .line 354
    if-eqz v2, :cond_1e

    .line 355
    .line 356
    iget-boolean v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->isSteerable_:Z

    .line 357
    .line 358
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->W0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Z)V

    .line 359
    .line 360
    .line 361
    const/high16 v2, 0x40000000    # 2.0f

    .line 362
    .line 363
    or-int/2addr v1, v2

    .line 364
    :cond_1e
    const/high16 v2, -0x80000000

    .line 365
    .line 366
    and-int/2addr v0, v2

    .line 367
    if-eqz v0, :cond_1f

    .line 368
    .line 369
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->artworkURL_:Ljava/lang/Object;

    .line 370
    .line 371
    invoke-static {p1, p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->Y(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Ljava/lang/Object;)V

    .line 372
    .line 373
    .line 374
    const/high16 p0, -0x80000000

    .line 375
    .line 376
    or-int/2addr v1, p0

    .line 377
    :cond_1f
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->k(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)I

    .line 378
    .line 379
    .line 380
    move-result p0

    .line 381
    or-int/2addr p0, v1

    .line 382
    invoke-static {p1, p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->c0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;I)V

    .line 383
    .line 384
    .line 385
    return-void
.end method

.method private buildPartial2(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)V
    .locals 5

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 2
    .line 3
    and-int/lit8 v1, v0, 0x1

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->lyricsURL_:Ljava/lang/Object;

    .line 8
    .line 9
    invoke-static {p1, v1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->e1(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v1, 0x0

    .line 15
    :goto_0
    and-int/lit8 v2, v0, 0x2

    .line 16
    .line 17
    if-eqz v2, :cond_1

    .line 18
    .line 19
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->deviceSpecificUserInfoData_:Lcom/google/protobuf/h;

    .line 20
    .line 21
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->o0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Lcom/google/protobuf/h;)V

    .line 22
    .line 23
    .line 24
    or-int/lit8 v1, v1, 0x2

    .line 25
    .line 26
    :cond_1
    and-int/lit8 v2, v0, 0x4

    .line 27
    .line 28
    if-eqz v2, :cond_2

    .line 29
    .line 30
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->collectionInfoData_:Lcom/google/protobuf/h;

    .line 31
    .line 32
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->j0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Lcom/google/protobuf/h;)V

    .line 33
    .line 34
    .line 35
    or-int/lit8 v1, v1, 0x4

    .line 36
    .line 37
    :cond_2
    and-int/lit8 v2, v0, 0x8

    .line 38
    .line 39
    if-eqz v2, :cond_3

    .line 40
    .line 41
    iget-wide v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->elapsedTimeTimestamp_:D

    .line 42
    .line 43
    invoke-static {p1, v2, v3}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->w0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;D)V

    .line 44
    .line 45
    .line 46
    or-int/lit8 v1, v1, 0x8

    .line 47
    .line 48
    :cond_3
    and-int/lit8 v2, v0, 0x10

    .line 49
    .line 50
    if-eqz v2, :cond_4

    .line 51
    .line 52
    iget-wide v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->inferredTimestamp_:D

    .line 53
    .line 54
    invoke-static {p1, v2, v3}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->I0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;D)V

    .line 55
    .line 56
    .line 57
    or-int/lit8 v1, v1, 0x10

    .line 58
    .line 59
    :cond_4
    and-int/lit8 v2, v0, 0x20

    .line 60
    .line 61
    if-eqz v2, :cond_5

    .line 62
    .line 63
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->serviceIdentifier_:Ljava/lang/Object;

    .line 64
    .line 65
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->B1(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    or-int/lit8 v1, v1, 0x20

    .line 69
    .line 70
    :cond_5
    and-int/lit8 v2, v0, 0x40

    .line 71
    .line 72
    if-eqz v2, :cond_6

    .line 73
    .line 74
    iget v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->artworkDataWidthDeprecated_:I

    .line 75
    .line 76
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->T(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;I)V

    .line 77
    .line 78
    .line 79
    or-int/lit8 v1, v1, 0x40

    .line 80
    .line 81
    :cond_6
    and-int/lit16 v2, v0, 0x80

    .line 82
    .line 83
    if-eqz v2, :cond_7

    .line 84
    .line 85
    iget v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->artworkDataHeightDeprecated_:I

    .line 86
    .line 87
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->S(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;I)V

    .line 88
    .line 89
    .line 90
    or-int/lit16 v1, v1, 0x80

    .line 91
    .line 92
    :cond_7
    and-int/lit16 v2, v0, 0x100

    .line 93
    .line 94
    if-eqz v2, :cond_8

    .line 95
    .line 96
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->currentPlaybackDateData_:Lcom/google/protobuf/h;

    .line 97
    .line 98
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->m0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Lcom/google/protobuf/h;)V

    .line 99
    .line 100
    .line 101
    or-int/lit16 v1, v1, 0x100

    .line 102
    .line 103
    :cond_8
    and-int/lit16 v2, v0, 0x200

    .line 104
    .line 105
    if-eqz v2, :cond_9

    .line 106
    .line 107
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->artworkIdentifier_:Ljava/lang/Object;

    .line 108
    .line 109
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->V(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Ljava/lang/Object;)V

    .line 110
    .line 111
    .line 112
    or-int/lit16 v1, v1, 0x200

    .line 113
    .line 114
    :cond_9
    and-int/lit16 v2, v0, 0x400

    .line 115
    .line 116
    if-eqz v2, :cond_a

    .line 117
    .line 118
    iget-boolean v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->isLoading_:Z

    .line 119
    .line 120
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->S0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Z)V

    .line 121
    .line 122
    .line 123
    or-int/lit16 v1, v1, 0x400

    .line 124
    .line 125
    :cond_a
    and-int/lit16 v2, v0, 0x800

    .line 126
    .line 127
    if-eqz v2, :cond_b

    .line 128
    .line 129
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->artworkURLTemplatesData_:Lcom/google/protobuf/h;

    .line 130
    .line 131
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->X(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Lcom/google/protobuf/h;)V

    .line 132
    .line 133
    .line 134
    or-int/lit16 v1, v1, 0x800

    .line 135
    .line 136
    :cond_b
    and-int/lit16 v2, v0, 0x1000

    .line 137
    .line 138
    if-eqz v2, :cond_c

    .line 139
    .line 140
    iget-wide v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->legacyUniqueIdentifier_:J

    .line 141
    .line 142
    invoke-static {p1, v2, v3}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->Z0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;J)V

    .line 143
    .line 144
    .line 145
    or-int/lit16 v1, v1, 0x1000

    .line 146
    .line 147
    :cond_c
    and-int/lit16 v2, v0, 0x2000

    .line 148
    .line 149
    if-eqz v2, :cond_d

    .line 150
    .line 151
    iget v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->episodeType_:I

    .line 152
    .line 153
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->z0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;I)V

    .line 154
    .line 155
    .line 156
    or-int/lit16 v1, v1, 0x2000

    .line 157
    .line 158
    :cond_d
    and-int/lit16 v2, v0, 0x4000

    .line 159
    .line 160
    if-eqz v2, :cond_e

    .line 161
    .line 162
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->artworkFileURL_:Ljava/lang/Object;

    .line 163
    .line 164
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->U(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Ljava/lang/Object;)V

    .line 165
    .line 166
    .line 167
    or-int/lit16 v1, v1, 0x4000

    .line 168
    .line 169
    :cond_e
    const v2, 0x8000

    .line 170
    .line 171
    .line 172
    and-int v3, v0, v2

    .line 173
    .line 174
    if-eqz v3, :cond_f

    .line 175
    .line 176
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->brandIdentifier_:Ljava/lang/Object;

    .line 177
    .line 178
    invoke-static {p1, v3}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->f0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Ljava/lang/Object;)V

    .line 179
    .line 180
    .line 181
    or-int/2addr v1, v2

    .line 182
    :cond_f
    const/high16 v2, 0x10000

    .line 183
    .line 184
    and-int v3, v0, v2

    .line 185
    .line 186
    if-eqz v3, :cond_10

    .line 187
    .line 188
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->localizedDurationString_:Ljava/lang/Object;

    .line 189
    .line 190
    invoke-static {p1, v3}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->b1(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Ljava/lang/Object;)V

    .line 191
    .line 192
    .line 193
    or-int/2addr v1, v2

    .line 194
    :cond_10
    const/high16 v2, 0x20000

    .line 195
    .line 196
    and-int v3, v0, v2

    .line 197
    .line 198
    if-eqz v3, :cond_11

    .line 199
    .line 200
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->albumYear_:Ljava/lang/Object;

    .line 201
    .line 202
    invoke-static {p1, v3}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->O(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Ljava/lang/Object;)V

    .line 203
    .line 204
    .line 205
    or-int/2addr v1, v2

    .line 206
    :cond_11
    const/high16 v2, 0x40000

    .line 207
    .line 208
    and-int v3, v0, v2

    .line 209
    .line 210
    if-eqz v3, :cond_12

    .line 211
    .line 212
    iget v3, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->songTraits_:I

    .line 213
    .line 214
    invoke-static {p1, v3}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->C1(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;I)V

    .line 215
    .line 216
    .line 217
    or-int/2addr v1, v2

    .line 218
    :cond_12
    const/high16 v2, 0x80000

    .line 219
    .line 220
    and-int v3, v0, v2

    .line 221
    .line 222
    if-eqz v3, :cond_13

    .line 223
    .line 224
    iget v3, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->albumTraits_:I

    .line 225
    .line 226
    invoke-static {p1, v3}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->N(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;I)V

    .line 227
    .line 228
    .line 229
    or-int/2addr v1, v2

    .line 230
    :cond_13
    const/high16 v2, 0x100000

    .line 231
    .line 232
    and-int v3, v0, v2

    .line 233
    .line 234
    if-eqz v3, :cond_14

    .line 235
    .line 236
    iget v3, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->playlistTraits_:I

    .line 237
    .line 238
    invoke-static {p1, v3}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->o1(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;I)V

    .line 239
    .line 240
    .line 241
    or-int/2addr v1, v2

    .line 242
    :cond_14
    const/high16 v2, 0x200000

    .line 243
    .line 244
    and-int v3, v0, v2

    .line 245
    .line 246
    if-eqz v3, :cond_16

    .line 247
    .line 248
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->preferredFormatBuilder_:Lcom/google/protobuf/C0;

    .line 249
    .line 250
    if-nez v3, :cond_15

    .line 251
    .line 252
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->preferredFormat_:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    .line 253
    .line 254
    goto :goto_1

    .line 255
    :cond_15
    invoke-virtual {v3}, Lcom/google/protobuf/C0;->b()Lcom/google/protobuf/a;

    .line 256
    .line 257
    .line 258
    move-result-object v3

    .line 259
    check-cast v3, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    .line 260
    .line 261
    :goto_1
    invoke-static {p1, v3}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->q1(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;)V

    .line 262
    .line 263
    .line 264
    or-int/2addr v1, v2

    .line 265
    :cond_16
    const/high16 v2, 0x400000

    .line 266
    .line 267
    and-int v3, v0, v2

    .line 268
    .line 269
    if-eqz v3, :cond_18

    .line 270
    .line 271
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->activeFormatBuilder_:Lcom/google/protobuf/C0;

    .line 272
    .line 273
    if-nez v3, :cond_17

    .line 274
    .line 275
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->activeFormat_:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    .line 276
    .line 277
    goto :goto_2

    .line 278
    :cond_17
    invoke-virtual {v3}, Lcom/google/protobuf/C0;->b()Lcom/google/protobuf/a;

    .line 279
    .line 280
    .line 281
    move-result-object v3

    .line 282
    check-cast v3, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    .line 283
    .line 284
    :goto_2
    invoke-static {p1, v3}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->K(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;)V

    .line 285
    .line 286
    .line 287
    or-int/2addr v1, v2

    .line 288
    :cond_18
    const/high16 v2, 0x800000

    .line 289
    .line 290
    and-int v3, v0, v2

    .line 291
    .line 292
    if-eqz v3, :cond_19

    .line 293
    .line 294
    iget v3, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->activeFormatJustification_:I

    .line 295
    .line 296
    invoke-static {p1, v3}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->J(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;I)V

    .line 297
    .line 298
    .line 299
    or-int/2addr v1, v2

    .line 300
    :cond_19
    const/high16 v2, 0x1000000

    .line 301
    .line 302
    and-int v3, v0, v2

    .line 303
    .line 304
    if-eqz v3, :cond_1a

    .line 305
    .line 306
    iget v3, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->formatTierPreference_:I

    .line 307
    .line 308
    invoke-static {p1, v3}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->A0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;I)V

    .line 309
    .line 310
    .line 311
    or-int/2addr v1, v2

    .line 312
    :cond_1a
    const/high16 v2, 0x2000000

    .line 313
    .line 314
    and-int v3, v0, v2

    .line 315
    .line 316
    if-eqz v3, :cond_1c

    .line 317
    .line 318
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->audioRouteBuilder_:Lcom/google/protobuf/C0;

    .line 319
    .line 320
    if-nez v3, :cond_1b

    .line 321
    .line 322
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->audioRoute_:Lcom/apple/android/music/remoteclient/generated/AudioRouteProtobuf;

    .line 323
    .line 324
    goto :goto_3

    .line 325
    :cond_1b
    invoke-virtual {v3}, Lcom/google/protobuf/C0;->b()Lcom/google/protobuf/a;

    .line 326
    .line 327
    .line 328
    move-result-object v3

    .line 329
    check-cast v3, Lcom/apple/android/music/remoteclient/generated/AudioRouteProtobuf;

    .line 330
    .line 331
    :goto_3
    invoke-static {p1, v3}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->a0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Lcom/apple/android/music/remoteclient/generated/AudioRouteProtobuf;)V

    .line 332
    .line 333
    .line 334
    or-int/2addr v1, v2

    .line 335
    :cond_1c
    const/high16 v2, 0x8000000

    .line 336
    .line 337
    and-int v3, v0, v2

    .line 338
    .line 339
    if-eqz v3, :cond_1d

    .line 340
    .line 341
    iget-boolean v3, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->isAdvertisement_:Z

    .line 342
    .line 343
    invoke-static {p1, v3}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->L0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Z)V

    .line 344
    .line 345
    .line 346
    const/high16 v3, 0x4000000

    .line 347
    .line 348
    or-int/2addr v1, v3

    .line 349
    :cond_1d
    const/high16 v3, 0x10000000

    .line 350
    .line 351
    and-int v4, v0, v3

    .line 352
    .line 353
    if-eqz v4, :cond_1e

    .line 354
    .line 355
    iget-boolean v4, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->hasAlternativeFormats_:Z

    .line 356
    .line 357
    invoke-static {p1, v4}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->C0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Z)V

    .line 358
    .line 359
    .line 360
    or-int/2addr v1, v2

    .line 361
    :cond_1e
    const/high16 v2, 0x20000000

    .line 362
    .line 363
    and-int v4, v0, v2

    .line 364
    .line 365
    if-eqz v4, :cond_1f

    .line 366
    .line 367
    iget-object v4, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->participantName_:Ljava/lang/Object;

    .line 368
    .line 369
    invoke-static {p1, v4}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->k1(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Ljava/lang/Object;)V

    .line 370
    .line 371
    .line 372
    or-int/2addr v1, v3

    .line 373
    :cond_1f
    const/high16 v3, 0x40000000    # 2.0f

    .line 374
    .line 375
    and-int/2addr v3, v0

    .line 376
    if-eqz v3, :cond_20

    .line 377
    .line 378
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->participantIdentifier_:Ljava/lang/Object;

    .line 379
    .line 380
    invoke-static {p1, v3}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->j1(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Ljava/lang/Object;)V

    .line 381
    .line 382
    .line 383
    or-int/2addr v1, v2

    .line 384
    :cond_20
    const/high16 v2, -0x80000000

    .line 385
    .line 386
    and-int/2addr v0, v2

    .line 387
    if-eqz v0, :cond_21

    .line 388
    .line 389
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->classicalWork_:Ljava/lang/Object;

    .line 390
    .line 391
    invoke-static {p1, p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->h0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Ljava/lang/Object;)V

    .line 392
    .line 393
    .line 394
    const/high16 p0, 0x40000000    # 2.0f

    .line 395
    .line 396
    or-int/2addr v1, p0

    .line 397
    :cond_21
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->l(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)I

    .line 398
    .line 399
    .line 400
    move-result p0

    .line 401
    or-int/2addr p0, v1

    .line 402
    invoke-static {p1, p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->d0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;I)V

    .line 403
    .line 404
    .line 405
    return-void
.end method

.method private buildPartial3(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)V
    .locals 5

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField3_:I

    .line 2
    .line 3
    and-int/lit8 v1, v0, 0x1

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    iget-wide v3, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->reportingAdamID_:J

    .line 9
    .line 10
    invoke-static {p1, v3, v4}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->y1(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;J)V

    .line 11
    .line 12
    .line 13
    const/high16 v1, -0x80000000

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    move v1, v2

    .line 17
    :goto_0
    and-int/lit8 v3, v0, 0x2

    .line 18
    .line 19
    if-eqz v3, :cond_1

    .line 20
    .line 21
    iget-wide v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->lyricsAdamID_:J

    .line 22
    .line 23
    invoke-static {p1, v2, v3}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->c1(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;J)V

    .line 24
    .line 25
    .line 26
    const/4 v2, 0x1

    .line 27
    :cond_1
    and-int/lit8 v3, v0, 0x4

    .line 28
    .line 29
    if-eqz v3, :cond_2

    .line 30
    .line 31
    iget-wide v3, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->iTunesStoreAlbumArtistIdentifier_:J

    .line 32
    .line 33
    invoke-static {p1, v3, v4}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->D0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;J)V

    .line 34
    .line 35
    .line 36
    or-int/lit8 v2, v2, 0x2

    .line 37
    .line 38
    :cond_2
    and-int/lit8 v3, v0, 0x8

    .line 39
    .line 40
    if-eqz v3, :cond_3

    .line 41
    .line 42
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->durationStringLocalizationKey_:Ljava/lang/Object;

    .line 43
    .line 44
    invoke-static {p1, v3}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->t0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    or-int/lit8 v2, v2, 0x4

    .line 48
    .line 49
    :cond_3
    and-int/lit8 v3, v0, 0x10

    .line 50
    .line 51
    if-eqz v3, :cond_4

    .line 52
    .line 53
    iget-boolean v3, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->isResolvableParticipant_:Z

    .line 54
    .line 55
    invoke-static {p1, v3}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->U0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Z)V

    .line 56
    .line 57
    .line 58
    or-int/lit8 v2, v2, 0x8

    .line 59
    .line 60
    :cond_4
    and-int/lit8 v0, v0, 0x20

    .line 61
    .line 62
    if-eqz v0, :cond_5

    .line 63
    .line 64
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->internationalStandardRecordingCode_:Ljava/lang/Object;

    .line 65
    .line 66
    invoke-static {p1, p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->K0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    or-int/lit8 v2, v2, 0x10

    .line 70
    .line 71
    :cond_5
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->l(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)I

    .line 72
    .line 73
    .line 74
    move-result p0

    .line 75
    or-int/2addr p0, v1

    .line 76
    invoke-static {p1, p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->d0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;I)V

    .line 77
    .line 78
    .line 79
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->m(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)I

    .line 80
    .line 81
    .line 82
    move-result p0

    .line 83
    or-int/2addr p0, v2

    .line 84
    invoke-static {p1, p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->e0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;I)V

    .line 85
    .line 86
    .line 87
    return-void
.end method

.method private buildPartialRepeatedFields(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->alternativeFormatsBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 6
    .line 7
    const/high16 v1, 0x4000000

    .line 8
    .line 9
    and-int/2addr v0, v1

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->alternativeFormats_:Ljava/util/List;

    .line 13
    .line 14
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->alternativeFormats_:Ljava/util/List;

    .line 19
    .line 20
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 21
    .line 22
    const v1, -0x4000001

    .line 23
    .line 24
    .line 25
    and-int/2addr v0, v1

    .line 26
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 27
    .line 28
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->alternativeFormats_:Ljava/util/List;

    .line 29
    .line 30
    invoke-static {p1, p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->P(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Ljava/util/List;)V

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    :cond_1
    invoke-virtual {v0}, Lcom/google/protobuf/z0;->g()Ljava/util/List;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    invoke-static {p1, p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->P(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Ljava/util/List;)V

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method private ensureAlternativeFormatsIsMutable()V
    .locals 3

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 2
    .line 3
    const/high16 v1, 0x4000000

    .line 4
    .line 5
    and-int/2addr v0, v1

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    new-instance v0, Ljava/util/ArrayList;

    .line 9
    .line 10
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->alternativeFormats_:Ljava/util/List;

    .line 11
    .line 12
    invoke-direct {v0, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 13
    .line 14
    .line 15
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->alternativeFormats_:Ljava/util/List;

    .line 16
    .line 17
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 18
    .line 19
    or-int/2addr v0, v1

    .line 20
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method private getActiveFormatFieldBuilder()Lcom/google/protobuf/C0;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/C0<",
            "Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobufOrBuilder;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->activeFormatBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/google/protobuf/C0;

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->getActiveFormat()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->getParentForChildren()Lcom/google/protobuf/I$c;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->isClean()Z

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    invoke-direct {v0, v1, v2, v3}, Lcom/google/protobuf/C0;-><init>(Lcom/google/protobuf/a;Lcom/google/protobuf/a$b;Z)V

    .line 20
    .line 21
    .line 22
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->activeFormatBuilder_:Lcom/google/protobuf/C0;

    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->activeFormat_:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    .line 26
    .line 27
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->activeFormatBuilder_:Lcom/google/protobuf/C0;

    .line 28
    .line 29
    return-object p0
.end method

.method private getAlternativeFormatsFieldBuilder()Lcom/google/protobuf/z0;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/z0<",
            "Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobufOrBuilder;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->alternativeFormatsBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    new-instance v0, Lcom/google/protobuf/z0;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->alternativeFormats_:Ljava/util/List;

    .line 8
    .line 9
    iget v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 10
    .line 11
    const/high16 v3, 0x4000000

    .line 12
    .line 13
    and-int/2addr v2, v3

    .line 14
    if-eqz v2, :cond_0

    .line 15
    .line 16
    const/4 v2, 0x1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v2, 0x0

    .line 19
    :goto_0
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->getParentForChildren()Lcom/google/protobuf/I$c;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->isClean()Z

    .line 24
    .line 25
    .line 26
    move-result v4

    .line 27
    invoke-direct {v0, v1, v2, v3, v4}, Lcom/google/protobuf/z0;-><init>(Ljava/util/List;ZLcom/google/protobuf/I$c;Z)V

    .line 28
    .line 29
    .line 30
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->alternativeFormatsBuilder_:Lcom/google/protobuf/z0;

    .line 31
    .line 32
    const/4 v0, 0x0

    .line 33
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->alternativeFormats_:Ljava/util/List;

    .line 34
    .line 35
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->alternativeFormatsBuilder_:Lcom/google/protobuf/z0;

    .line 36
    .line 37
    return-object p0
.end method

.method private getAudioRouteFieldBuilder()Lcom/google/protobuf/C0;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/C0<",
            "Lcom/apple/android/music/remoteclient/generated/AudioRouteProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/AudioRouteProtobuf$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/AudioRouteProtobufOrBuilder;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->audioRouteBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/google/protobuf/C0;

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->getAudioRoute()Lcom/apple/android/music/remoteclient/generated/AudioRouteProtobuf;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->getParentForChildren()Lcom/google/protobuf/I$c;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->isClean()Z

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    invoke-direct {v0, v1, v2, v3}, Lcom/google/protobuf/C0;-><init>(Lcom/google/protobuf/a;Lcom/google/protobuf/a$b;Z)V

    .line 20
    .line 21
    .line 22
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->audioRouteBuilder_:Lcom/google/protobuf/C0;

    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->audioRoute_:Lcom/apple/android/music/remoteclient/generated/AudioRouteProtobuf;

    .line 26
    .line 27
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->audioRouteBuilder_:Lcom/google/protobuf/C0;

    .line 28
    .line 29
    return-object p0
.end method

.method public static final getDescriptor()Lcom/google/protobuf/q$b;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/MRContentItemProto;->internal_static_ContentItemMetadataProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    return-object v0
.end method

.method private getPreferredFormatFieldBuilder()Lcom/google/protobuf/C0;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/C0<",
            "Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobufOrBuilder;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->preferredFormatBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/google/protobuf/C0;

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->getPreferredFormat()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->getParentForChildren()Lcom/google/protobuf/I$c;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->isClean()Z

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    invoke-direct {v0, v1, v2, v3}, Lcom/google/protobuf/C0;-><init>(Lcom/google/protobuf/a;Lcom/google/protobuf/a$b;Z)V

    .line 20
    .line 21
    .line 22
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->preferredFormatBuilder_:Lcom/google/protobuf/C0;

    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->preferredFormat_:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    .line 26
    .line 27
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->preferredFormatBuilder_:Lcom/google/protobuf/C0;

    .line 28
    .line 29
    return-object p0
.end method

.method private maybeForceBuilderInitialization()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->access$000()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->getPreferredFormatFieldBuilder()Lcom/google/protobuf/C0;

    .line 8
    .line 9
    .line 10
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->getActiveFormatFieldBuilder()Lcom/google/protobuf/C0;

    .line 11
    .line 12
    .line 13
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->getAudioRouteFieldBuilder()Lcom/google/protobuf/C0;

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->getAlternativeFormatsFieldBuilder()Lcom/google/protobuf/z0;

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method


# virtual methods
.method public addAllAlternativeFormats(Ljava/lang/Iterable;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Iterable<",
            "+",
            "Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;",
            ">;)",
            "Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->alternativeFormatsBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->ensureAlternativeFormatsIsMutable()V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->alternativeFormats_:Ljava/util/List;

    .line 9
    .line 10
    invoke-static {p1, v0}, Lcom/google/protobuf/b$a;->addAll(Ljava/lang/Iterable;Ljava/util/List;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0

    .line 17
    :cond_0
    invoke-virtual {v0, p1}, Lcom/google/protobuf/z0;->b(Ljava/lang/Iterable;)V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public addAlternativeFormats(ILcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 18
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->alternativeFormatsBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_0

    .line 19
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->ensureAlternativeFormatsIsMutable()V

    .line 20
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->alternativeFormats_:Ljava/util/List;

    invoke-virtual {p2}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    move-result-object p2

    invoke-interface {v0, p1, p2}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 21
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0

    .line 22
    :cond_0
    invoke-virtual {p2}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    move-result-object p2

    invoke-virtual {v0, p1, p2}, Lcom/google/protobuf/z0;->e(ILcom/google/protobuf/a;)V

    return-object p0
.end method

.method public addAlternativeFormats(ILcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->alternativeFormatsBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_0

    .line 8
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->ensureAlternativeFormatsIsMutable()V

    .line 10
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->alternativeFormats_:Ljava/util/List;

    invoke-interface {v0, p1, p2}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0

    .line 12
    :cond_0
    invoke-virtual {v0, p1, p2}, Lcom/google/protobuf/z0;->e(ILcom/google/protobuf/a;)V

    return-object p0
.end method

.method public addAlternativeFormats(Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 13
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->alternativeFormatsBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_0

    .line 14
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->ensureAlternativeFormatsIsMutable()V

    .line 15
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->alternativeFormats_:Ljava/util/List;

    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    move-result-object p1

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 16
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0

    .line 17
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/google/protobuf/z0;->f(Lcom/google/protobuf/a;)V

    return-object p0
.end method

.method public addAlternativeFormats(Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->alternativeFormatsBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_0

    .line 2
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->ensureAlternativeFormatsIsMutable()V

    .line 4
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->alternativeFormats_:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 5
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0

    .line 6
    :cond_0
    invoke-virtual {v0, p1}, Lcom/google/protobuf/z0;->f(Lcom/google/protobuf/a;)V

    return-object p0
.end method

.method public addAlternativeFormatsBuilder()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->getAlternativeFormatsFieldBuilder()Lcom/google/protobuf/z0;

    move-result-object p0

    .line 2
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    move-result-object v0

    .line 3
    invoke-virtual {p0, v0}, Lcom/google/protobuf/z0;->d(Lcom/google/protobuf/I;)Lcom/google/protobuf/a$a;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    return-object p0
.end method

.method public addAlternativeFormatsBuilder(I)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;
    .locals 1

    .line 4
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->getAlternativeFormatsFieldBuilder()Lcom/google/protobuf/z0;

    move-result-object p0

    .line 5
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    move-result-object v0

    .line 6
    invoke-virtual {p0, p1, v0}, Lcom/google/protobuf/z0;->c(ILcom/google/protobuf/I;)Lcom/google/protobuf/a$a;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    return-object p0
.end method

.method public addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1, p2}, Lcom/google/protobuf/I$b;->addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public build()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;
    .locals 1

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->buildPartial()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    move-result-object p0

    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->isInitialized()Z

    move-result v0

    if-eqz v0, :cond_0

    return-object p0

    .line 5
    :cond_0
    invoke-static {p0}, Lcom/google/protobuf/a$a;->newUninitializedMessageException(Lcom/google/protobuf/d0;)Lcom/google/protobuf/K0;

    move-result-object p0

    throw p0
.end method

.method public bridge synthetic build()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic build()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public buildPartial()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;
    .locals 2

    .line 3
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    invoke-direct {v0, p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;-><init>(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;)V

    .line 4
    invoke-direct {p0, v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->buildPartialRepeatedFields(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)V

    .line 5
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    if-eqz v1, :cond_0

    invoke-direct {p0, v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->buildPartial0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)V

    .line 6
    :cond_0
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    if-eqz v1, :cond_1

    invoke-direct {p0, v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->buildPartial1(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)V

    .line 7
    :cond_1
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    if-eqz v1, :cond_2

    invoke-direct {p0, v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->buildPartial2(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)V

    .line 8
    :cond_2
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField3_:I

    if-eqz v1, :cond_3

    invoke-direct {p0, v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->buildPartial3(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)V

    .line 9
    :cond_3
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onBuilt()V

    return-object v0
.end method

.method public bridge synthetic buildPartial()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->buildPartial()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic buildPartial()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->buildPartial()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public clear()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 8

    .line 5
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clear()Lcom/google/protobuf/I$b;

    const/4 v0, 0x0

    .line 6
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 8
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 9
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField3_:I

    .line 10
    const-string v1, ""

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->title_:Ljava/lang/Object;

    .line 11
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->subtitle_:Ljava/lang/Object;

    .line 12
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->isContainer_:Z

    .line 13
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->isPlayable_:Z

    const/4 v2, 0x0

    .line 14
    iput v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->playbackProgress_:F

    .line 15
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->albumName_:Ljava/lang/Object;

    .line 16
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->trackArtistName_:Ljava/lang/Object;

    .line 17
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->albumArtistName_:Ljava/lang/Object;

    .line 18
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->directorName_:Ljava/lang/Object;

    .line 19
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->seasonNumber_:I

    .line 20
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->episodeNumber_:I

    const-wide/16 v3, 0x0

    .line 21
    iput-wide v3, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->releaseDate_:D

    .line 22
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->playCount_:I

    .line 23
    iput-wide v3, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->duration_:D

    .line 24
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->localizedContentRating_:Ljava/lang/Object;

    .line 25
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->isExplicitItem_:Z

    .line 26
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->playlistType_:I

    .line 27
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->radioStationType_:I

    .line 28
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->artworkAvailable_:Z

    .line 29
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->infoAvailable_:Z

    .line 30
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->languageOptionsAvailable_:Z

    .line 31
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->numberOfSections_:I

    .line 32
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->lyricsAvailable_:Z

    .line 33
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->editingStyleFlags_:I

    .line 34
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->isStreamingContent_:Z

    .line 35
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->isCurrentlyPlaying_:Z

    .line 36
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->collectionIdentifier_:Ljava/lang/Object;

    .line 37
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->profileIdentifier_:Ljava/lang/Object;

    .line 38
    iput-wide v3, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->startTime_:D

    .line 39
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->artworkMIMEType_:Ljava/lang/Object;

    .line 40
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->assetURLString_:Ljava/lang/Object;

    .line 41
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->composer_:Ljava/lang/Object;

    .line 42
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->discNumber_:I

    .line 43
    iput-wide v3, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->elapsedTime_:D

    .line 44
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->genre_:Ljava/lang/Object;

    .line 45
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->isAlwaysLive_:Z

    .line 46
    iput v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->playbackRate_:F

    .line 47
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->chapterCount_:I

    .line 48
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->totalDiscCount_:I

    .line 49
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->totalTrackCount_:I

    .line 50
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->trackNumber_:I

    .line 51
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->contentIdentifier_:Ljava/lang/Object;

    .line 52
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->isSharable_:Z

    .line 53
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->isLiked_:Z

    .line 54
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->isInWishList_:Z

    const-wide/16 v5, 0x0

    .line 55
    iput-wide v5, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->radioStationIdentifier_:J

    .line 56
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->radioStationName_:Ljava/lang/Object;

    .line 57
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->radioStationString_:Ljava/lang/Object;

    .line 58
    iput-wide v5, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->iTunesStoreIdentifier_:J

    .line 59
    iput-wide v5, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->iTunesStoreSubscriptionIdentifier_:J

    .line 60
    iput-wide v5, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->iTunesStoreArtistIdentifier_:J

    .line 61
    iput-wide v5, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->iTunesStoreAlbumIdentifier_:J

    .line 62
    sget-object v7, Lcom/google/protobuf/h;->b:Lcom/google/protobuf/h$h;

    iput-object v7, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->purchaseInfoData_:Lcom/google/protobuf/h;

    .line 63
    iput v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->defaultPlaybackRate_:F

    .line 64
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->downloadState_:I

    .line 65
    iput v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->downloadProgress_:F

    .line 66
    iput-object v7, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->appMetricsData_:Lcom/google/protobuf/h;

    .line 67
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->seriesName_:Ljava/lang/Object;

    .line 68
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->mediaType_:I

    .line 69
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->mediaSubType_:I

    .line 70
    iput-object v7, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->nowPlayingInfoData_:Lcom/google/protobuf/h;

    .line 71
    iput-object v7, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->userInfoData_:Lcom/google/protobuf/h;

    .line 72
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->isSteerable_:Z

    .line 73
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->artworkURL_:Ljava/lang/Object;

    .line 74
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->lyricsURL_:Ljava/lang/Object;

    .line 75
    iput-object v7, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->deviceSpecificUserInfoData_:Lcom/google/protobuf/h;

    .line 76
    iput-object v7, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->collectionInfoData_:Lcom/google/protobuf/h;

    .line 77
    iput-wide v3, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->elapsedTimeTimestamp_:D

    .line 78
    iput-wide v3, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->inferredTimestamp_:D

    .line 79
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->serviceIdentifier_:Ljava/lang/Object;

    .line 80
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->artworkDataWidthDeprecated_:I

    .line 81
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->artworkDataHeightDeprecated_:I

    .line 82
    iput-object v7, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->currentPlaybackDateData_:Lcom/google/protobuf/h;

    .line 83
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->artworkIdentifier_:Ljava/lang/Object;

    .line 84
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->isLoading_:Z

    .line 85
    iput-object v7, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->artworkURLTemplatesData_:Lcom/google/protobuf/h;

    .line 86
    iput-wide v5, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->legacyUniqueIdentifier_:J

    .line 87
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->episodeType_:I

    .line 88
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->artworkFileURL_:Ljava/lang/Object;

    .line 89
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->brandIdentifier_:Ljava/lang/Object;

    .line 90
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->localizedDurationString_:Ljava/lang/Object;

    .line 91
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->albumYear_:Ljava/lang/Object;

    .line 92
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->songTraits_:I

    .line 93
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->albumTraits_:I

    .line 94
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->playlistTraits_:I

    const/4 v2, 0x0

    .line 95
    iput-object v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->preferredFormat_:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    .line 96
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->preferredFormatBuilder_:Lcom/google/protobuf/C0;

    if-eqz v3, :cond_0

    .line 97
    iput-object v2, v3, Lcom/google/protobuf/C0;->a:Lcom/google/protobuf/a$b;

    .line 98
    iput-object v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->preferredFormatBuilder_:Lcom/google/protobuf/C0;

    .line 99
    :cond_0
    iput-object v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->activeFormat_:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    .line 100
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->activeFormatBuilder_:Lcom/google/protobuf/C0;

    if-eqz v3, :cond_1

    .line 101
    iput-object v2, v3, Lcom/google/protobuf/C0;->a:Lcom/google/protobuf/a$b;

    .line 102
    iput-object v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->activeFormatBuilder_:Lcom/google/protobuf/C0;

    .line 103
    :cond_1
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->activeFormatJustification_:I

    const/4 v3, 0x1

    .line 104
    iput v3, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->formatTierPreference_:I

    .line 105
    iput-object v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->audioRoute_:Lcom/apple/android/music/remoteclient/generated/AudioRouteProtobuf;

    .line 106
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->audioRouteBuilder_:Lcom/google/protobuf/C0;

    if-eqz v3, :cond_2

    .line 107
    iput-object v2, v3, Lcom/google/protobuf/C0;->a:Lcom/google/protobuf/a$b;

    .line 108
    iput-object v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->audioRouteBuilder_:Lcom/google/protobuf/C0;

    .line 109
    :cond_2
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->alternativeFormatsBuilder_:Lcom/google/protobuf/z0;

    if-nez v3, :cond_3

    .line 110
    sget-object v2, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->alternativeFormats_:Ljava/util/List;

    goto :goto_0

    .line 111
    :cond_3
    iput-object v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->alternativeFormats_:Ljava/util/List;

    .line 112
    invoke-virtual {v3}, Lcom/google/protobuf/z0;->h()V

    .line 113
    :goto_0
    iget v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    const v3, -0x4000001

    and-int/2addr v2, v3

    iput v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 114
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->isAdvertisement_:Z

    .line 115
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->hasAlternativeFormats_:Z

    .line 116
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->participantName_:Ljava/lang/Object;

    .line 117
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->participantIdentifier_:Ljava/lang/Object;

    .line 118
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->classicalWork_:Ljava/lang/Object;

    .line 119
    iput-wide v5, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->reportingAdamID_:J

    .line 120
    iput-wide v5, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->lyricsAdamID_:J

    .line 121
    iput-wide v5, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->iTunesStoreAlbumArtistIdentifier_:J

    .line 122
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->durationStringLocalizationKey_:Ljava/lang/Object;

    .line 123
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->isResolvableParticipant_:Z

    .line 124
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->internationalStandardRecordingCode_:Ljava/lang/Object;

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->clear()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->clear()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->clear()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->clear()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public clearActiveFormat()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 2
    .line 3
    const v1, -0x400001

    .line 4
    .line 5
    .line 6
    and-int/2addr v0, v1

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->activeFormat_:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    .line 11
    .line 12
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->activeFormatBuilder_:Lcom/google/protobuf/C0;

    .line 13
    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    iput-object v0, v1, Lcom/google/protobuf/C0;->a:Lcom/google/protobuf/a$b;

    .line 17
    .line 18
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->activeFormatBuilder_:Lcom/google/protobuf/C0;

    .line 19
    .line 20
    :cond_0
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 21
    .line 22
    .line 23
    return-object p0
.end method

.method public clearActiveFormatJustification()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 2
    .line 3
    const v1, -0x800001

    .line 4
    .line 5
    .line 6
    and-int/2addr v0, v1

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->activeFormatJustification_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public clearAlbumArtistName()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getAlbumArtistName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->albumArtistName_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    and-int/lit16 v0, v0, -0x81

    .line 14
    .line 15
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clearAlbumName()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getAlbumName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->albumName_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    and-int/lit8 v0, v0, -0x21

    .line 14
    .line 15
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clearAlbumTraits()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 2
    .line 3
    const v1, -0x80001

    .line 4
    .line 5
    .line 6
    and-int/2addr v0, v1

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->albumTraits_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public clearAlbumYear()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 2

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getAlbumYear()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->albumYear_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 12
    .line 13
    const v1, -0x20001

    .line 14
    .line 15
    .line 16
    and-int/2addr v0, v1

    .line 17
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 20
    .line 21
    .line 22
    return-object p0
.end method

.method public clearAlternativeFormats()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->alternativeFormatsBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 6
    .line 7
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->alternativeFormats_:Ljava/util/List;

    .line 8
    .line 9
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 10
    .line 11
    const v1, -0x4000001

    .line 12
    .line 13
    .line 14
    and-int/2addr v0, v1

    .line 15
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0

    .line 21
    :cond_0
    invoke-virtual {v0}, Lcom/google/protobuf/z0;->h()V

    .line 22
    .line 23
    .line 24
    return-object p0
.end method

.method public clearAppMetricsData()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    const v1, -0x1000001

    .line 4
    .line 5
    .line 6
    and-int/2addr v0, v1

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 8
    .line 9
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getAppMetricsData()Lcom/google/protobuf/h;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->appMetricsData_:Lcom/google/protobuf/h;

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 20
    .line 21
    .line 22
    return-object p0
.end method

.method public clearArtworkAvailable()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const v1, -0x40001

    .line 4
    .line 5
    .line 6
    and-int/2addr v0, v1

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->artworkAvailable_:Z

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public clearArtworkDataHeightDeprecated()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, -0x81

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->artworkDataHeightDeprecated_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearArtworkDataWidthDeprecated()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x41

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->artworkDataWidthDeprecated_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearArtworkFileURL()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getArtworkFileURL()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->artworkFileURL_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 12
    .line 13
    and-int/lit16 v0, v0, -0x4001

    .line 14
    .line 15
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clearArtworkIdentifier()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getArtworkIdentifier()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->artworkIdentifier_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 12
    .line 13
    and-int/lit16 v0, v0, -0x201

    .line 14
    .line 15
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clearArtworkMIMEType()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 2

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getArtworkMIMEType()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->artworkMIMEType_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    const v1, -0x20000001

    .line 14
    .line 15
    .line 16
    and-int/2addr v0, v1

    .line 17
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 20
    .line 21
    .line 22
    return-object p0
.end method

.method public clearArtworkURL()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 2

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getArtworkURL()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->artworkURL_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 12
    .line 13
    const v1, 0x7fffffff

    .line 14
    .line 15
    .line 16
    and-int/2addr v0, v1

    .line 17
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 20
    .line 21
    .line 22
    return-object p0
.end method

.method public clearArtworkURLTemplatesData()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, -0x801

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 6
    .line 7
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getArtworkURLTemplatesData()Lcom/google/protobuf/h;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->artworkURLTemplatesData_:Lcom/google/protobuf/h;

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clearAssetURLString()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 2

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getAssetURLString()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->assetURLString_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    const v1, -0x40000001    # -1.9999999f

    .line 14
    .line 15
    .line 16
    and-int/2addr v0, v1

    .line 17
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 20
    .line 21
    .line 22
    return-object p0
.end method

.method public clearAudioRoute()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 2
    .line 3
    const v1, -0x2000001

    .line 4
    .line 5
    .line 6
    and-int/2addr v0, v1

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->audioRoute_:Lcom/apple/android/music/remoteclient/generated/AudioRouteProtobuf;

    .line 11
    .line 12
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->audioRouteBuilder_:Lcom/google/protobuf/C0;

    .line 13
    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    iput-object v0, v1, Lcom/google/protobuf/C0;->a:Lcom/google/protobuf/a$b;

    .line 17
    .line 18
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->audioRouteBuilder_:Lcom/google/protobuf/C0;

    .line 19
    .line 20
    :cond_0
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 21
    .line 22
    .line 23
    return-object p0
.end method

.method public clearBrandIdentifier()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 2

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getBrandIdentifier()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->brandIdentifier_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 12
    .line 13
    const v1, -0x8001

    .line 14
    .line 15
    .line 16
    and-int/2addr v0, v1

    .line 17
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 20
    .line 21
    .line 22
    return-object p0
.end method

.method public clearChapterCount()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x21

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->chapterCount_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearClassicalWork()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 2

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getClassicalWork()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->classicalWork_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 12
    .line 13
    const v1, 0x7fffffff

    .line 14
    .line 15
    .line 16
    and-int/2addr v0, v1

    .line 17
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 20
    .line 21
    .line 22
    return-object p0
.end method

.method public clearCollectionIdentifier()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 2

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getCollectionIdentifier()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->collectionIdentifier_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    const v1, -0x4000001

    .line 14
    .line 15
    .line 16
    and-int/2addr v0, v1

    .line 17
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 20
    .line 21
    .line 22
    return-object p0
.end method

.method public clearCollectionInfoData()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x5

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 6
    .line 7
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getCollectionInfoData()Lcom/google/protobuf/h;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->collectionInfoData_:Lcom/google/protobuf/h;

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clearComposer()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 2

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getComposer()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->composer_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    const v1, 0x7fffffff

    .line 14
    .line 15
    .line 16
    and-int/2addr v0, v1

    .line 17
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 20
    .line 21
    .line 22
    return-object p0
.end method

.method public clearContentIdentifier()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getContentIdentifier()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->contentIdentifier_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 12
    .line 13
    and-int/lit16 v0, v0, -0x201

    .line 14
    .line 15
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clearCurrentPlaybackDateData()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, -0x101

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 6
    .line 7
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getCurrentPlaybackDateData()Lcom/google/protobuf/h;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->currentPlaybackDateData_:Lcom/google/protobuf/h;

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clearDefaultPlaybackRate()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    const v1, -0x200001

    .line 4
    .line 5
    .line 6
    and-int/2addr v0, v1

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->defaultPlaybackRate_:F

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public clearDeviceSpecificUserInfoData()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x3

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 6
    .line 7
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getDeviceSpecificUserInfoData()Lcom/google/protobuf/h;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->deviceSpecificUserInfoData_:Lcom/google/protobuf/h;

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clearDirectorName()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getDirectorName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->directorName_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    and-int/lit16 v0, v0, -0x101

    .line 14
    .line 15
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clearDiscNumber()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x2

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->discNumber_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearDownloadProgress()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    const v1, -0x800001

    .line 4
    .line 5
    .line 6
    and-int/2addr v0, v1

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->downloadProgress_:F

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public clearDownloadState()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    const v1, -0x400001

    .line 4
    .line 5
    .line 6
    and-int/2addr v0, v1

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->downloadState_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public clearDuration()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, -0x2001

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const-wide/16 v0, 0x0

    .line 8
    .line 9
    iput-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->duration_:D

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 12
    .line 13
    .line 14
    return-object p0
.end method

.method public clearDurationStringLocalizationKey()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getDurationStringLocalizationKey()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->durationStringLocalizationKey_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField3_:I

    .line 12
    .line 13
    and-int/lit8 v0, v0, -0x9

    .line 14
    .line 15
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField3_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clearEditingStyleFlags()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const v1, -0x800001

    .line 4
    .line 5
    .line 6
    and-int/2addr v0, v1

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->editingStyleFlags_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public clearElapsedTime()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x3

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 6
    .line 7
    const-wide/16 v0, 0x0

    .line 8
    .line 9
    iput-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->elapsedTime_:D

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 12
    .line 13
    .line 14
    return-object p0
.end method

.method public clearElapsedTimeTimestamp()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x9

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 6
    .line 7
    const-wide/16 v0, 0x0

    .line 8
    .line 9
    iput-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->elapsedTimeTimestamp_:D

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 12
    .line 13
    .line 14
    return-object p0
.end method

.method public clearEpisodeNumber()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, -0x401

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->episodeNumber_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearEpisodeType()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, -0x2001

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->episodeType_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearField(Lcom/google/protobuf/q$g;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->clearField(Lcom/google/protobuf/q$g;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->clearField(Lcom/google/protobuf/q$g;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public clearFormatTierPreference()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 2
    .line 3
    const v1, -0x1000001

    .line 4
    .line 5
    .line 6
    and-int/2addr v0, v1

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->formatTierPreference_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public clearGenre()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getGenre()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->genre_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 12
    .line 13
    and-int/lit8 v0, v0, -0x5

    .line 14
    .line 15
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clearHasAlternativeFormats()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 2
    .line 3
    const v1, -0x10000001

    .line 4
    .line 5
    .line 6
    and-int/2addr v0, v1

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->hasAlternativeFormats_:Z

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public clearITunesStoreAlbumArtistIdentifier()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField3_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x5

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField3_:I

    .line 6
    .line 7
    const-wide/16 v0, 0x0

    .line 8
    .line 9
    iput-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->iTunesStoreAlbumArtistIdentifier_:J

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 12
    .line 13
    .line 14
    return-object p0
.end method

.method public clearITunesStoreAlbumIdentifier()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    const v1, -0x80001

    .line 4
    .line 5
    .line 6
    and-int/2addr v0, v1

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 8
    .line 9
    const-wide/16 v0, 0x0

    .line 10
    .line 11
    iput-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->iTunesStoreAlbumIdentifier_:J

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public clearITunesStoreArtistIdentifier()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    const v1, -0x40001

    .line 4
    .line 5
    .line 6
    and-int/2addr v0, v1

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 8
    .line 9
    const-wide/16 v0, 0x0

    .line 10
    .line 11
    iput-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->iTunesStoreArtistIdentifier_:J

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public clearITunesStoreIdentifier()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    const v1, -0x10001

    .line 4
    .line 5
    .line 6
    and-int/2addr v0, v1

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 8
    .line 9
    const-wide/16 v0, 0x0

    .line 10
    .line 11
    iput-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->iTunesStoreIdentifier_:J

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public clearITunesStoreSubscriptionIdentifier()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    const v1, -0x20001

    .line 4
    .line 5
    .line 6
    and-int/2addr v0, v1

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 8
    .line 9
    const-wide/16 v0, 0x0

    .line 10
    .line 11
    iput-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->iTunesStoreSubscriptionIdentifier_:J

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public clearInferredTimestamp()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x11

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 6
    .line 7
    const-wide/16 v0, 0x0

    .line 8
    .line 9
    iput-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->inferredTimestamp_:D

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 12
    .line 13
    .line 14
    return-object p0
.end method

.method public clearInfoAvailable()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const v1, -0x80001

    .line 4
    .line 5
    .line 6
    and-int/2addr v0, v1

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->infoAvailable_:Z

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public clearInternationalStandardRecordingCode()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getInternationalStandardRecordingCode()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->internationalStandardRecordingCode_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField3_:I

    .line 12
    .line 13
    and-int/lit8 v0, v0, -0x21

    .line 14
    .line 15
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField3_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clearIsAdvertisement()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 2
    .line 3
    const v1, -0x8000001

    .line 4
    .line 5
    .line 6
    and-int/2addr v0, v1

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->isAdvertisement_:Z

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public clearIsAlwaysLive()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x9

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->isAlwaysLive_:Z

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearIsContainer()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x5

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->isContainer_:Z

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearIsCurrentlyPlaying()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const v1, -0x2000001

    .line 4
    .line 5
    .line 6
    and-int/2addr v0, v1

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->isCurrentlyPlaying_:Z

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public clearIsExplicitItem()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const v1, -0x8001

    .line 4
    .line 5
    .line 6
    and-int/2addr v0, v1

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->isExplicitItem_:Z

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public clearIsInWishList()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, -0x1001

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->isInWishList_:Z

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearIsLiked()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, -0x801

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->isLiked_:Z

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearIsLoading()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, -0x401

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->isLoading_:Z

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearIsPlayable()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x9

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->isPlayable_:Z

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearIsResolvableParticipant()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField3_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x11

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField3_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->isResolvableParticipant_:Z

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearIsSharable()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, -0x401

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->isSharable_:Z

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearIsSteerable()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    const v1, -0x40000001    # -1.9999999f

    .line 4
    .line 5
    .line 6
    and-int/2addr v0, v1

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->isSteerable_:Z

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public clearIsStreamingContent()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const v1, -0x1000001

    .line 4
    .line 5
    .line 6
    and-int/2addr v0, v1

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->isStreamingContent_:Z

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public clearLanguageOptionsAvailable()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const v1, -0x100001

    .line 4
    .line 5
    .line 6
    and-int/2addr v0, v1

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->languageOptionsAvailable_:Z

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public clearLegacyUniqueIdentifier()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, -0x1001

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 6
    .line 7
    const-wide/16 v0, 0x0

    .line 8
    .line 9
    iput-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->legacyUniqueIdentifier_:J

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 12
    .line 13
    .line 14
    return-object p0
.end method

.method public clearLocalizedContentRating()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getLocalizedContentRating()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->localizedContentRating_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    and-int/lit16 v0, v0, -0x4001

    .line 14
    .line 15
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clearLocalizedDurationString()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 2

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getLocalizedDurationString()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->localizedDurationString_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 12
    .line 13
    const v1, -0x10001

    .line 14
    .line 15
    .line 16
    and-int/2addr v0, v1

    .line 17
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 20
    .line 21
    .line 22
    return-object p0
.end method

.method public clearLyricsAdamID()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField3_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x3

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField3_:I

    .line 6
    .line 7
    const-wide/16 v0, 0x0

    .line 8
    .line 9
    iput-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->lyricsAdamID_:J

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 12
    .line 13
    .line 14
    return-object p0
.end method

.method public clearLyricsAvailable()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const v1, -0x400001

    .line 4
    .line 5
    .line 6
    and-int/2addr v0, v1

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->lyricsAvailable_:Z

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public clearLyricsURL()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getLyricsURL()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->lyricsURL_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 12
    .line 13
    and-int/lit8 v0, v0, -0x2

    .line 14
    .line 15
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clearMediaSubType()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    const v1, -0x8000001

    .line 4
    .line 5
    .line 6
    and-int/2addr v0, v1

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->mediaSubType_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public clearMediaType()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    const v1, -0x4000001

    .line 4
    .line 5
    .line 6
    and-int/2addr v0, v1

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->mediaType_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public clearNowPlayingInfoData()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    const v1, -0x10000001

    .line 4
    .line 5
    .line 6
    and-int/2addr v0, v1

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 8
    .line 9
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getNowPlayingInfoData()Lcom/google/protobuf/h;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->nowPlayingInfoData_:Lcom/google/protobuf/h;

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 20
    .line 21
    .line 22
    return-object p0
.end method

.method public clearNumberOfSections()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const v1, -0x200001

    .line 4
    .line 5
    .line 6
    and-int/2addr v0, v1

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->numberOfSections_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 0

    .line 4
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public clearParticipantIdentifier()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 2

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getParticipantIdentifier()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->participantIdentifier_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 12
    .line 13
    const v1, -0x40000001    # -1.9999999f

    .line 14
    .line 15
    .line 16
    and-int/2addr v0, v1

    .line 17
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 20
    .line 21
    .line 22
    return-object p0
.end method

.method public clearParticipantName()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 2

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getParticipantName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->participantName_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 12
    .line 13
    const v1, -0x20000001

    .line 14
    .line 15
    .line 16
    and-int/2addr v0, v1

    .line 17
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 20
    .line 21
    .line 22
    return-object p0
.end method

.method public clearPlayCount()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, -0x1001

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->playCount_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearPlaybackProgress()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x11

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->playbackProgress_:F

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearPlaybackRate()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x11

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->playbackRate_:F

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearPlaylistTraits()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 2
    .line 3
    const v1, -0x100001

    .line 4
    .line 5
    .line 6
    and-int/2addr v0, v1

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->playlistTraits_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public clearPlaylistType()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const v1, -0x10001

    .line 4
    .line 5
    .line 6
    and-int/2addr v0, v1

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->playlistType_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public clearPreferredFormat()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 2
    .line 3
    const v1, -0x200001

    .line 4
    .line 5
    .line 6
    and-int/2addr v0, v1

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->preferredFormat_:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    .line 11
    .line 12
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->preferredFormatBuilder_:Lcom/google/protobuf/C0;

    .line 13
    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    iput-object v0, v1, Lcom/google/protobuf/C0;->a:Lcom/google/protobuf/a$b;

    .line 17
    .line 18
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->preferredFormatBuilder_:Lcom/google/protobuf/C0;

    .line 19
    .line 20
    :cond_0
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 21
    .line 22
    .line 23
    return-object p0
.end method

.method public clearProfileIdentifier()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 2

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getProfileIdentifier()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->profileIdentifier_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    const v1, -0x8000001

    .line 14
    .line 15
    .line 16
    and-int/2addr v0, v1

    .line 17
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 20
    .line 21
    .line 22
    return-object p0
.end method

.method public clearPurchaseInfoData()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    const v1, -0x100001

    .line 4
    .line 5
    .line 6
    and-int/2addr v0, v1

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 8
    .line 9
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getPurchaseInfoData()Lcom/google/protobuf/h;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->purchaseInfoData_:Lcom/google/protobuf/h;

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 20
    .line 21
    .line 22
    return-object p0
.end method

.method public clearRadioStationIdentifier()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, -0x2001

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 6
    .line 7
    const-wide/16 v0, 0x0

    .line 8
    .line 9
    iput-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->radioStationIdentifier_:J

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 12
    .line 13
    .line 14
    return-object p0
.end method

.method public clearRadioStationName()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getRadioStationName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->radioStationName_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 12
    .line 13
    and-int/lit16 v0, v0, -0x4001

    .line 14
    .line 15
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clearRadioStationString()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 2

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getRadioStationString()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->radioStationString_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 12
    .line 13
    const v1, -0x8001

    .line 14
    .line 15
    .line 16
    and-int/2addr v0, v1

    .line 17
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 20
    .line 21
    .line 22
    return-object p0
.end method

.method public clearRadioStationType()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const v1, -0x20001

    .line 4
    .line 5
    .line 6
    and-int/2addr v0, v1

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->radioStationType_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public clearReleaseDate()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, -0x801

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const-wide/16 v0, 0x0

    .line 8
    .line 9
    iput-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->releaseDate_:D

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 12
    .line 13
    .line 14
    return-object p0
.end method

.method public clearReportingAdamID()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField3_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x2

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField3_:I

    .line 6
    .line 7
    const-wide/16 v0, 0x0

    .line 8
    .line 9
    iput-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->reportingAdamID_:J

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 12
    .line 13
    .line 14
    return-object p0
.end method

.method public clearSeasonNumber()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, -0x201

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->seasonNumber_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearSeriesName()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 2

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getSeriesName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->seriesName_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 12
    .line 13
    const v1, -0x2000001

    .line 14
    .line 15
    .line 16
    and-int/2addr v0, v1

    .line 17
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 20
    .line 21
    .line 22
    return-object p0
.end method

.method public clearServiceIdentifier()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getServiceIdentifier()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->serviceIdentifier_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 12
    .line 13
    and-int/lit8 v0, v0, -0x21

    .line 14
    .line 15
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clearSongTraits()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 2
    .line 3
    const v1, -0x40001

    .line 4
    .line 5
    .line 6
    and-int/2addr v0, v1

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->songTraits_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public clearStartTime()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const v1, -0x10000001

    .line 4
    .line 5
    .line 6
    and-int/2addr v0, v1

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    const-wide/16 v0, 0x0

    .line 10
    .line 11
    iput-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->startTime_:D

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public clearSubtitle()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getSubtitle()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->subtitle_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    and-int/lit8 v0, v0, -0x3

    .line 14
    .line 15
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clearTitle()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getTitle()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->title_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    and-int/lit8 v0, v0, -0x2

    .line 14
    .line 15
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clearTotalDiscCount()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x41

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->totalDiscCount_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearTotalTrackCount()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, -0x81

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->totalTrackCount_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearTrackArtistName()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getTrackArtistName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->trackArtistName_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    and-int/lit8 v0, v0, -0x41

    .line 14
    .line 15
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clearTrackNumber()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, -0x101

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->trackNumber_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearUserInfoData()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    const v1, -0x20000001

    .line 4
    .line 5
    .line 6
    and-int/2addr v0, v1

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 8
    .line 9
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getUserInfoData()Lcom/google/protobuf/h;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->userInfoData_:Lcom/google/protobuf/h;

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 20
    .line 21
    .line 22
    return-object p0
.end method

.method public clone()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 0

    .line 7
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clone()Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/I$b;
    .locals 0

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/b$a;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/CloneNotSupportedException;
        }
    .end annotation

    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public getActiveFormat()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->activeFormatBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->activeFormat_:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    .line 6
    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    :cond_0
    return-object p0

    .line 14
    :cond_1
    invoke-virtual {v0}, Lcom/google/protobuf/C0;->e()Lcom/google/protobuf/a;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    .line 19
    .line 20
    return-object p0
.end method

.method public getActiveFormatBuilder()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 2
    .line 3
    const/high16 v1, 0x400000

    .line 4
    .line 5
    or-int/2addr v0, v1

    .line 6
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->getActiveFormatFieldBuilder()Lcom/google/protobuf/C0;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-virtual {p0}, Lcom/google/protobuf/C0;->d()Lcom/google/protobuf/a$a;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    .line 20
    .line 21
    return-object p0
.end method

.method public getActiveFormatJustification()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->activeFormatJustification_:I

    .line 2
    .line 3
    invoke-static {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;->forNumber(I)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;->AudioFormatJustification_Unknown:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;

    .line 10
    .line 11
    :cond_0
    return-object p0
.end method

.method public getActiveFormatOrBuilder()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobufOrBuilder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->activeFormatBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/google/protobuf/C0;->f()Lcom/google/protobuf/j0;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobufOrBuilder;

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->activeFormat_:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    .line 13
    .line 14
    if-nez p0, :cond_1

    .line 15
    .line 16
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    :cond_1
    return-object p0
.end method

.method public getAlbumArtistName()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->albumArtistName_:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Ljava/lang/String;

    .line 4
    .line 5
    if-nez v1, :cond_1

    .line 6
    .line 7
    check-cast v0, Lcom/google/protobuf/h;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    sget-object v1, Lcom/google/protobuf/K;->a:Ljava/nio/charset/Charset;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lcom/google/protobuf/h;->B(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v0}, Lcom/google/protobuf/h;->r()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->albumArtistName_:Ljava/lang/Object;

    .line 25
    .line 26
    :cond_0
    return-object v1

    .line 27
    :cond_1
    check-cast v0, Ljava/lang/String;

    .line 28
    .line 29
    return-object v0
.end method

.method public getAlbumArtistNameBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->albumArtistName_:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Ljava/lang/String;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Ljava/lang/String;

    .line 8
    .line 9
    invoke-static {v0}, Lcom/google/protobuf/h;->g(Ljava/lang/String;)Lcom/google/protobuf/h$h;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->albumArtistName_:Ljava/lang/Object;

    .line 14
    .line 15
    return-object v0

    .line 16
    :cond_0
    check-cast v0, Lcom/google/protobuf/h;

    .line 17
    .line 18
    return-object v0
.end method

.method public getAlbumName()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->albumName_:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Ljava/lang/String;

    .line 4
    .line 5
    if-nez v1, :cond_1

    .line 6
    .line 7
    check-cast v0, Lcom/google/protobuf/h;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    sget-object v1, Lcom/google/protobuf/K;->a:Ljava/nio/charset/Charset;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lcom/google/protobuf/h;->B(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v0}, Lcom/google/protobuf/h;->r()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->albumName_:Ljava/lang/Object;

    .line 25
    .line 26
    :cond_0
    return-object v1

    .line 27
    :cond_1
    check-cast v0, Ljava/lang/String;

    .line 28
    .line 29
    return-object v0
.end method

.method public getAlbumNameBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->albumName_:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Ljava/lang/String;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Ljava/lang/String;

    .line 8
    .line 9
    invoke-static {v0}, Lcom/google/protobuf/h;->g(Ljava/lang/String;)Lcom/google/protobuf/h$h;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->albumName_:Ljava/lang/Object;

    .line 14
    .line 15
    return-object v0

    .line 16
    :cond_0
    check-cast v0, Lcom/google/protobuf/h;

    .line 17
    .line 18
    return-object v0
.end method

.method public getAlbumTraits()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AlbumTrait;
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->albumTraits_:I

    .line 2
    .line 3
    invoke-static {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AlbumTrait;->forNumber(I)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AlbumTrait;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AlbumTrait;->AlbumTrait_None:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AlbumTrait;

    .line 10
    .line 11
    :cond_0
    return-object p0
.end method

.method public getAlbumYear()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->albumYear_:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Ljava/lang/String;

    .line 4
    .line 5
    if-nez v1, :cond_1

    .line 6
    .line 7
    check-cast v0, Lcom/google/protobuf/h;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    sget-object v1, Lcom/google/protobuf/K;->a:Ljava/nio/charset/Charset;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lcom/google/protobuf/h;->B(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v0}, Lcom/google/protobuf/h;->r()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->albumYear_:Ljava/lang/Object;

    .line 25
    .line 26
    :cond_0
    return-object v1

    .line 27
    :cond_1
    check-cast v0, Ljava/lang/String;

    .line 28
    .line 29
    return-object v0
.end method

.method public getAlbumYearBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->albumYear_:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Ljava/lang/String;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Ljava/lang/String;

    .line 8
    .line 9
    invoke-static {v0}, Lcom/google/protobuf/h;->g(Ljava/lang/String;)Lcom/google/protobuf/h$h;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->albumYear_:Ljava/lang/Object;

    .line 14
    .line 15
    return-object v0

    .line 16
    :cond_0
    check-cast v0, Lcom/google/protobuf/h;

    .line 17
    .line 18
    return-object v0
.end method

.method public getAlternativeFormats(I)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->alternativeFormatsBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->alternativeFormats_:Ljava/util/List;

    .line 6
    .line 7
    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    .line 12
    .line 13
    return-object p0

    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
    invoke-virtual {v0, p1, p0}, Lcom/google/protobuf/z0;->m(IZ)Lcom/google/protobuf/a;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    .line 20
    .line 21
    return-object p0
.end method

.method public getAlternativeFormatsBuilder(I)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->getAlternativeFormatsFieldBuilder()Lcom/google/protobuf/z0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0, p1}, Lcom/google/protobuf/z0;->k(I)Lcom/google/protobuf/a$a;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    .line 10
    .line 11
    return-object p0
.end method

.method public getAlternativeFormatsBuilderList()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->getAlternativeFormatsFieldBuilder()Lcom/google/protobuf/z0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Lcom/google/protobuf/z0;->l()Lcom/google/protobuf/z0$a;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public getAlternativeFormatsCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->alternativeFormatsBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->alternativeFormats_:Ljava/util/List;

    .line 6
    .line 7
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0

    .line 12
    :cond_0
    iget-object p0, v0, Lcom/google/protobuf/z0;->b:Ljava/util/List;

    .line 13
    .line 14
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    return p0
.end method

.method public getAlternativeFormatsList()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->alternativeFormatsBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->alternativeFormats_:Ljava/util/List;

    .line 6
    .line 7
    invoke-static {p0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    invoke-virtual {v0}, Lcom/google/protobuf/z0;->n()Lcom/google/protobuf/z0$b;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public getAlternativeFormatsOrBuilder(I)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobufOrBuilder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->alternativeFormatsBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->alternativeFormats_:Ljava/util/List;

    .line 6
    .line 7
    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobufOrBuilder;

    .line 12
    .line 13
    return-object p0

    .line 14
    :cond_0
    invoke-virtual {v0, p1}, Lcom/google/protobuf/z0;->o(I)Lcom/google/protobuf/j0;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobufOrBuilder;

    .line 19
    .line 20
    return-object p0
.end method

.method public getAlternativeFormatsOrBuilderList()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobufOrBuilder;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->alternativeFormatsBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/google/protobuf/z0;->p()Lcom/google/protobuf/z0$c;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0

    .line 10
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->alternativeFormats_:Ljava/util/List;

    .line 11
    .line 12
    invoke-static {p0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public getAppMetricsData()Lcom/google/protobuf/h;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->appMetricsData_:Lcom/google/protobuf/h;

    .line 2
    .line 3
    return-object p0
.end method

.method public getArtworkAvailable()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->artworkAvailable_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getArtworkDataHeightDeprecated()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->artworkDataHeightDeprecated_:I

    .line 2
    .line 3
    return p0
.end method

.method public getArtworkDataWidthDeprecated()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->artworkDataWidthDeprecated_:I

    .line 2
    .line 3
    return p0
.end method

.method public getArtworkFileURL()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->artworkFileURL_:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Ljava/lang/String;

    .line 4
    .line 5
    if-nez v1, :cond_1

    .line 6
    .line 7
    check-cast v0, Lcom/google/protobuf/h;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    sget-object v1, Lcom/google/protobuf/K;->a:Ljava/nio/charset/Charset;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lcom/google/protobuf/h;->B(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v0}, Lcom/google/protobuf/h;->r()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->artworkFileURL_:Ljava/lang/Object;

    .line 25
    .line 26
    :cond_0
    return-object v1

    .line 27
    :cond_1
    check-cast v0, Ljava/lang/String;

    .line 28
    .line 29
    return-object v0
.end method

.method public getArtworkFileURLBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->artworkFileURL_:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Ljava/lang/String;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Ljava/lang/String;

    .line 8
    .line 9
    invoke-static {v0}, Lcom/google/protobuf/h;->g(Ljava/lang/String;)Lcom/google/protobuf/h$h;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->artworkFileURL_:Ljava/lang/Object;

    .line 14
    .line 15
    return-object v0

    .line 16
    :cond_0
    check-cast v0, Lcom/google/protobuf/h;

    .line 17
    .line 18
    return-object v0
.end method

.method public getArtworkIdentifier()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->artworkIdentifier_:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Ljava/lang/String;

    .line 4
    .line 5
    if-nez v1, :cond_1

    .line 6
    .line 7
    check-cast v0, Lcom/google/protobuf/h;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    sget-object v1, Lcom/google/protobuf/K;->a:Ljava/nio/charset/Charset;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lcom/google/protobuf/h;->B(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v0}, Lcom/google/protobuf/h;->r()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->artworkIdentifier_:Ljava/lang/Object;

    .line 25
    .line 26
    :cond_0
    return-object v1

    .line 27
    :cond_1
    check-cast v0, Ljava/lang/String;

    .line 28
    .line 29
    return-object v0
.end method

.method public getArtworkIdentifierBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->artworkIdentifier_:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Ljava/lang/String;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Ljava/lang/String;

    .line 8
    .line 9
    invoke-static {v0}, Lcom/google/protobuf/h;->g(Ljava/lang/String;)Lcom/google/protobuf/h$h;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->artworkIdentifier_:Ljava/lang/Object;

    .line 14
    .line 15
    return-object v0

    .line 16
    :cond_0
    check-cast v0, Lcom/google/protobuf/h;

    .line 17
    .line 18
    return-object v0
.end method

.method public getArtworkMIMEType()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->artworkMIMEType_:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Ljava/lang/String;

    .line 4
    .line 5
    if-nez v1, :cond_1

    .line 6
    .line 7
    check-cast v0, Lcom/google/protobuf/h;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    sget-object v1, Lcom/google/protobuf/K;->a:Ljava/nio/charset/Charset;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lcom/google/protobuf/h;->B(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v0}, Lcom/google/protobuf/h;->r()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->artworkMIMEType_:Ljava/lang/Object;

    .line 25
    .line 26
    :cond_0
    return-object v1

    .line 27
    :cond_1
    check-cast v0, Ljava/lang/String;

    .line 28
    .line 29
    return-object v0
.end method

.method public getArtworkMIMETypeBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->artworkMIMEType_:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Ljava/lang/String;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Ljava/lang/String;

    .line 8
    .line 9
    invoke-static {v0}, Lcom/google/protobuf/h;->g(Ljava/lang/String;)Lcom/google/protobuf/h$h;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->artworkMIMEType_:Ljava/lang/Object;

    .line 14
    .line 15
    return-object v0

    .line 16
    :cond_0
    check-cast v0, Lcom/google/protobuf/h;

    .line 17
    .line 18
    return-object v0
.end method

.method public getArtworkURL()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->artworkURL_:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Ljava/lang/String;

    .line 4
    .line 5
    if-nez v1, :cond_1

    .line 6
    .line 7
    check-cast v0, Lcom/google/protobuf/h;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    sget-object v1, Lcom/google/protobuf/K;->a:Ljava/nio/charset/Charset;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lcom/google/protobuf/h;->B(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v0}, Lcom/google/protobuf/h;->r()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->artworkURL_:Ljava/lang/Object;

    .line 25
    .line 26
    :cond_0
    return-object v1

    .line 27
    :cond_1
    check-cast v0, Ljava/lang/String;

    .line 28
    .line 29
    return-object v0
.end method

.method public getArtworkURLBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->artworkURL_:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Ljava/lang/String;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Ljava/lang/String;

    .line 8
    .line 9
    invoke-static {v0}, Lcom/google/protobuf/h;->g(Ljava/lang/String;)Lcom/google/protobuf/h$h;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->artworkURL_:Ljava/lang/Object;

    .line 14
    .line 15
    return-object v0

    .line 16
    :cond_0
    check-cast v0, Lcom/google/protobuf/h;

    .line 17
    .line 18
    return-object v0
.end method

.method public getArtworkURLTemplatesData()Lcom/google/protobuf/h;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->artworkURLTemplatesData_:Lcom/google/protobuf/h;

    .line 2
    .line 3
    return-object p0
.end method

.method public getAssetURLString()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->assetURLString_:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Ljava/lang/String;

    .line 4
    .line 5
    if-nez v1, :cond_1

    .line 6
    .line 7
    check-cast v0, Lcom/google/protobuf/h;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    sget-object v1, Lcom/google/protobuf/K;->a:Ljava/nio/charset/Charset;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lcom/google/protobuf/h;->B(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v0}, Lcom/google/protobuf/h;->r()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->assetURLString_:Ljava/lang/Object;

    .line 25
    .line 26
    :cond_0
    return-object v1

    .line 27
    :cond_1
    check-cast v0, Ljava/lang/String;

    .line 28
    .line 29
    return-object v0
.end method

.method public getAssetURLStringBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->assetURLString_:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Ljava/lang/String;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Ljava/lang/String;

    .line 8
    .line 9
    invoke-static {v0}, Lcom/google/protobuf/h;->g(Ljava/lang/String;)Lcom/google/protobuf/h$h;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->assetURLString_:Ljava/lang/Object;

    .line 14
    .line 15
    return-object v0

    .line 16
    :cond_0
    check-cast v0, Lcom/google/protobuf/h;

    .line 17
    .line 18
    return-object v0
.end method

.method public getAudioRoute()Lcom/apple/android/music/remoteclient/generated/AudioRouteProtobuf;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->audioRouteBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->audioRoute_:Lcom/apple/android/music/remoteclient/generated/AudioRouteProtobuf;

    .line 6
    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/AudioRouteProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/AudioRouteProtobuf;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    :cond_0
    return-object p0

    .line 14
    :cond_1
    invoke-virtual {v0}, Lcom/google/protobuf/C0;->e()Lcom/google/protobuf/a;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/AudioRouteProtobuf;

    .line 19
    .line 20
    return-object p0
.end method

.method public getAudioRouteBuilder()Lcom/apple/android/music/remoteclient/generated/AudioRouteProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 2
    .line 3
    const/high16 v1, 0x2000000

    .line 4
    .line 5
    or-int/2addr v0, v1

    .line 6
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->getAudioRouteFieldBuilder()Lcom/google/protobuf/C0;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-virtual {p0}, Lcom/google/protobuf/C0;->d()Lcom/google/protobuf/a$a;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/AudioRouteProtobuf$Builder;

    .line 20
    .line 21
    return-object p0
.end method

.method public getAudioRouteOrBuilder()Lcom/apple/android/music/remoteclient/generated/AudioRouteProtobufOrBuilder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->audioRouteBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/google/protobuf/C0;->f()Lcom/google/protobuf/j0;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/AudioRouteProtobufOrBuilder;

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->audioRoute_:Lcom/apple/android/music/remoteclient/generated/AudioRouteProtobuf;

    .line 13
    .line 14
    if-nez p0, :cond_1

    .line 15
    .line 16
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/AudioRouteProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/AudioRouteProtobuf;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    :cond_1
    return-object p0
.end method

.method public getBrandIdentifier()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->brandIdentifier_:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Ljava/lang/String;

    .line 4
    .line 5
    if-nez v1, :cond_1

    .line 6
    .line 7
    check-cast v0, Lcom/google/protobuf/h;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    sget-object v1, Lcom/google/protobuf/K;->a:Ljava/nio/charset/Charset;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lcom/google/protobuf/h;->B(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v0}, Lcom/google/protobuf/h;->r()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->brandIdentifier_:Ljava/lang/Object;

    .line 25
    .line 26
    :cond_0
    return-object v1

    .line 27
    :cond_1
    check-cast v0, Ljava/lang/String;

    .line 28
    .line 29
    return-object v0
.end method

.method public getBrandIdentifierBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->brandIdentifier_:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Ljava/lang/String;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Ljava/lang/String;

    .line 8
    .line 9
    invoke-static {v0}, Lcom/google/protobuf/h;->g(Ljava/lang/String;)Lcom/google/protobuf/h$h;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->brandIdentifier_:Ljava/lang/Object;

    .line 14
    .line 15
    return-object v0

    .line 16
    :cond_0
    check-cast v0, Lcom/google/protobuf/h;

    .line 17
    .line 18
    return-object v0
.end method

.method public getChapterCount()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->chapterCount_:I

    .line 2
    .line 3
    return p0
.end method

.method public getClassicalWork()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->classicalWork_:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Ljava/lang/String;

    .line 4
    .line 5
    if-nez v1, :cond_1

    .line 6
    .line 7
    check-cast v0, Lcom/google/protobuf/h;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    sget-object v1, Lcom/google/protobuf/K;->a:Ljava/nio/charset/Charset;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lcom/google/protobuf/h;->B(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v0}, Lcom/google/protobuf/h;->r()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->classicalWork_:Ljava/lang/Object;

    .line 25
    .line 26
    :cond_0
    return-object v1

    .line 27
    :cond_1
    check-cast v0, Ljava/lang/String;

    .line 28
    .line 29
    return-object v0
.end method

.method public getClassicalWorkBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->classicalWork_:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Ljava/lang/String;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Ljava/lang/String;

    .line 8
    .line 9
    invoke-static {v0}, Lcom/google/protobuf/h;->g(Ljava/lang/String;)Lcom/google/protobuf/h$h;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->classicalWork_:Ljava/lang/Object;

    .line 14
    .line 15
    return-object v0

    .line 16
    :cond_0
    check-cast v0, Lcom/google/protobuf/h;

    .line 17
    .line 18
    return-object v0
.end method

.method public getCollectionIdentifier()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->collectionIdentifier_:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Ljava/lang/String;

    .line 4
    .line 5
    if-nez v1, :cond_1

    .line 6
    .line 7
    check-cast v0, Lcom/google/protobuf/h;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    sget-object v1, Lcom/google/protobuf/K;->a:Ljava/nio/charset/Charset;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lcom/google/protobuf/h;->B(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v0}, Lcom/google/protobuf/h;->r()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->collectionIdentifier_:Ljava/lang/Object;

    .line 25
    .line 26
    :cond_0
    return-object v1

    .line 27
    :cond_1
    check-cast v0, Ljava/lang/String;

    .line 28
    .line 29
    return-object v0
.end method

.method public getCollectionIdentifierBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->collectionIdentifier_:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Ljava/lang/String;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Ljava/lang/String;

    .line 8
    .line 9
    invoke-static {v0}, Lcom/google/protobuf/h;->g(Ljava/lang/String;)Lcom/google/protobuf/h$h;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->collectionIdentifier_:Ljava/lang/Object;

    .line 14
    .line 15
    return-object v0

    .line 16
    :cond_0
    check-cast v0, Lcom/google/protobuf/h;

    .line 17
    .line 18
    return-object v0
.end method

.method public getCollectionInfoData()Lcom/google/protobuf/h;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->collectionInfoData_:Lcom/google/protobuf/h;

    .line 2
    .line 3
    return-object p0
.end method

.method public getComposer()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->composer_:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Ljava/lang/String;

    .line 4
    .line 5
    if-nez v1, :cond_1

    .line 6
    .line 7
    check-cast v0, Lcom/google/protobuf/h;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    sget-object v1, Lcom/google/protobuf/K;->a:Ljava/nio/charset/Charset;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lcom/google/protobuf/h;->B(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v0}, Lcom/google/protobuf/h;->r()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->composer_:Ljava/lang/Object;

    .line 25
    .line 26
    :cond_0
    return-object v1

    .line 27
    :cond_1
    check-cast v0, Ljava/lang/String;

    .line 28
    .line 29
    return-object v0
.end method

.method public getComposerBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->composer_:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Ljava/lang/String;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Ljava/lang/String;

    .line 8
    .line 9
    invoke-static {v0}, Lcom/google/protobuf/h;->g(Ljava/lang/String;)Lcom/google/protobuf/h$h;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->composer_:Ljava/lang/Object;

    .line 14
    .line 15
    return-object v0

    .line 16
    :cond_0
    check-cast v0, Lcom/google/protobuf/h;

    .line 17
    .line 18
    return-object v0
.end method

.method public getContentIdentifier()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->contentIdentifier_:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Ljava/lang/String;

    .line 4
    .line 5
    if-nez v1, :cond_1

    .line 6
    .line 7
    check-cast v0, Lcom/google/protobuf/h;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    sget-object v1, Lcom/google/protobuf/K;->a:Ljava/nio/charset/Charset;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lcom/google/protobuf/h;->B(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v0}, Lcom/google/protobuf/h;->r()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->contentIdentifier_:Ljava/lang/Object;

    .line 25
    .line 26
    :cond_0
    return-object v1

    .line 27
    :cond_1
    check-cast v0, Ljava/lang/String;

    .line 28
    .line 29
    return-object v0
.end method

.method public getContentIdentifierBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->contentIdentifier_:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Ljava/lang/String;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Ljava/lang/String;

    .line 8
    .line 9
    invoke-static {v0}, Lcom/google/protobuf/h;->g(Ljava/lang/String;)Lcom/google/protobuf/h$h;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->contentIdentifier_:Ljava/lang/Object;

    .line 14
    .line 15
    return-object v0

    .line 16
    :cond_0
    check-cast v0, Lcom/google/protobuf/h;

    .line 17
    .line 18
    return-object v0
.end method

.method public getCurrentPlaybackDateData()Lcom/google/protobuf/h;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->currentPlaybackDateData_:Lcom/google/protobuf/h;

    .line 2
    .line 3
    return-object p0
.end method

.method public getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;
    .locals 0

    .line 3
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic getDefaultInstanceForType()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic getDefaultInstanceForType()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public getDefaultPlaybackRate()F
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->defaultPlaybackRate_:F

    .line 2
    .line 3
    return p0
.end method

.method public getDescriptorForType()Lcom/google/protobuf/q$b;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/MRContentItemProto;->internal_static_ContentItemMetadataProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    return-object p0
.end method

.method public getDeviceSpecificUserInfoData()Lcom/google/protobuf/h;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->deviceSpecificUserInfoData_:Lcom/google/protobuf/h;

    .line 2
    .line 3
    return-object p0
.end method

.method public getDirectorName()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->directorName_:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Ljava/lang/String;

    .line 4
    .line 5
    if-nez v1, :cond_1

    .line 6
    .line 7
    check-cast v0, Lcom/google/protobuf/h;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    sget-object v1, Lcom/google/protobuf/K;->a:Ljava/nio/charset/Charset;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lcom/google/protobuf/h;->B(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v0}, Lcom/google/protobuf/h;->r()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->directorName_:Ljava/lang/Object;

    .line 25
    .line 26
    :cond_0
    return-object v1

    .line 27
    :cond_1
    check-cast v0, Ljava/lang/String;

    .line 28
    .line 29
    return-object v0
.end method

.method public getDirectorNameBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->directorName_:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Ljava/lang/String;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Ljava/lang/String;

    .line 8
    .line 9
    invoke-static {v0}, Lcom/google/protobuf/h;->g(Ljava/lang/String;)Lcom/google/protobuf/h$h;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->directorName_:Ljava/lang/Object;

    .line 14
    .line 15
    return-object v0

    .line 16
    :cond_0
    check-cast v0, Lcom/google/protobuf/h;

    .line 17
    .line 18
    return-object v0
.end method

.method public getDiscNumber()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->discNumber_:I

    .line 2
    .line 3
    return p0
.end method

.method public getDownloadProgress()F
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->downloadProgress_:F

    .line 2
    .line 3
    return p0
.end method

.method public getDownloadState()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->downloadState_:I

    .line 2
    .line 3
    return p0
.end method

.method public getDuration()D
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->duration_:D

    .line 2
    .line 3
    return-wide v0
.end method

.method public getDurationStringLocalizationKey()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->durationStringLocalizationKey_:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Ljava/lang/String;

    .line 4
    .line 5
    if-nez v1, :cond_1

    .line 6
    .line 7
    check-cast v0, Lcom/google/protobuf/h;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    sget-object v1, Lcom/google/protobuf/K;->a:Ljava/nio/charset/Charset;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lcom/google/protobuf/h;->B(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v0}, Lcom/google/protobuf/h;->r()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->durationStringLocalizationKey_:Ljava/lang/Object;

    .line 25
    .line 26
    :cond_0
    return-object v1

    .line 27
    :cond_1
    check-cast v0, Ljava/lang/String;

    .line 28
    .line 29
    return-object v0
.end method

.method public getDurationStringLocalizationKeyBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->durationStringLocalizationKey_:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Ljava/lang/String;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Ljava/lang/String;

    .line 8
    .line 9
    invoke-static {v0}, Lcom/google/protobuf/h;->g(Ljava/lang/String;)Lcom/google/protobuf/h$h;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->durationStringLocalizationKey_:Ljava/lang/Object;

    .line 14
    .line 15
    return-object v0

    .line 16
    :cond_0
    check-cast v0, Lcom/google/protobuf/h;

    .line 17
    .line 18
    return-object v0
.end method

.method public getEditingStyleFlags()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->editingStyleFlags_:I

    .line 2
    .line 3
    return p0
.end method

.method public getElapsedTime()D
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->elapsedTime_:D

    .line 2
    .line 3
    return-wide v0
.end method

.method public getElapsedTimeTimestamp()D
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->elapsedTimeTimestamp_:D

    .line 2
    .line 3
    return-wide v0
.end method

.method public getEpisodeNumber()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->episodeNumber_:I

    .line 2
    .line 3
    return p0
.end method

.method public getEpisodeType()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->episodeType_:I

    .line 2
    .line 3
    return p0
.end method

.method public getFormatTierPreference()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatTierPreference;
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->formatTierPreference_:I

    .line 2
    .line 3
    invoke-static {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatTierPreference;->forNumber(I)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatTierPreference;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatTierPreference;->LowBandwidthStereo:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatTierPreference;

    .line 10
    .line 11
    :cond_0
    return-object p0
.end method

.method public getGenre()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->genre_:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Ljava/lang/String;

    .line 4
    .line 5
    if-nez v1, :cond_1

    .line 6
    .line 7
    check-cast v0, Lcom/google/protobuf/h;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    sget-object v1, Lcom/google/protobuf/K;->a:Ljava/nio/charset/Charset;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lcom/google/protobuf/h;->B(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v0}, Lcom/google/protobuf/h;->r()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->genre_:Ljava/lang/Object;

    .line 25
    .line 26
    :cond_0
    return-object v1

    .line 27
    :cond_1
    check-cast v0, Ljava/lang/String;

    .line 28
    .line 29
    return-object v0
.end method

.method public getGenreBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->genre_:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Ljava/lang/String;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Ljava/lang/String;

    .line 8
    .line 9
    invoke-static {v0}, Lcom/google/protobuf/h;->g(Ljava/lang/String;)Lcom/google/protobuf/h$h;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->genre_:Ljava/lang/Object;

    .line 14
    .line 15
    return-object v0

    .line 16
    :cond_0
    check-cast v0, Lcom/google/protobuf/h;

    .line 17
    .line 18
    return-object v0
.end method

.method public getHasAlternativeFormats()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->hasAlternativeFormats_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getITunesStoreAlbumArtistIdentifier()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->iTunesStoreAlbumArtistIdentifier_:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getITunesStoreAlbumIdentifier()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->iTunesStoreAlbumIdentifier_:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getITunesStoreArtistIdentifier()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->iTunesStoreArtistIdentifier_:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getITunesStoreIdentifier()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->iTunesStoreIdentifier_:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getITunesStoreSubscriptionIdentifier()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->iTunesStoreSubscriptionIdentifier_:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getInferredTimestamp()D
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->inferredTimestamp_:D

    .line 2
    .line 3
    return-wide v0
.end method

.method public getInfoAvailable()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->infoAvailable_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getInternationalStandardRecordingCode()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->internationalStandardRecordingCode_:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Ljava/lang/String;

    .line 4
    .line 5
    if-nez v1, :cond_1

    .line 6
    .line 7
    check-cast v0, Lcom/google/protobuf/h;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    sget-object v1, Lcom/google/protobuf/K;->a:Ljava/nio/charset/Charset;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lcom/google/protobuf/h;->B(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v0}, Lcom/google/protobuf/h;->r()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->internationalStandardRecordingCode_:Ljava/lang/Object;

    .line 25
    .line 26
    :cond_0
    return-object v1

    .line 27
    :cond_1
    check-cast v0, Ljava/lang/String;

    .line 28
    .line 29
    return-object v0
.end method

.method public getInternationalStandardRecordingCodeBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->internationalStandardRecordingCode_:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Ljava/lang/String;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Ljava/lang/String;

    .line 8
    .line 9
    invoke-static {v0}, Lcom/google/protobuf/h;->g(Ljava/lang/String;)Lcom/google/protobuf/h$h;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->internationalStandardRecordingCode_:Ljava/lang/Object;

    .line 14
    .line 15
    return-object v0

    .line 16
    :cond_0
    check-cast v0, Lcom/google/protobuf/h;

    .line 17
    .line 18
    return-object v0
.end method

.method public getIsAdvertisement()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->isAdvertisement_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getIsAlwaysLive()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->isAlwaysLive_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getIsContainer()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->isContainer_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getIsCurrentlyPlaying()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->isCurrentlyPlaying_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getIsExplicitItem()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->isExplicitItem_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getIsInWishList()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->isInWishList_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getIsLiked()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->isLiked_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getIsLoading()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->isLoading_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getIsPlayable()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->isPlayable_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getIsResolvableParticipant()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->isResolvableParticipant_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getIsSharable()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->isSharable_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getIsSteerable()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->isSteerable_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getIsStreamingContent()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->isStreamingContent_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getLanguageOptionsAvailable()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->languageOptionsAvailable_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getLegacyUniqueIdentifier()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->legacyUniqueIdentifier_:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getLocalizedContentRating()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->localizedContentRating_:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Ljava/lang/String;

    .line 4
    .line 5
    if-nez v1, :cond_1

    .line 6
    .line 7
    check-cast v0, Lcom/google/protobuf/h;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    sget-object v1, Lcom/google/protobuf/K;->a:Ljava/nio/charset/Charset;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lcom/google/protobuf/h;->B(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v0}, Lcom/google/protobuf/h;->r()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->localizedContentRating_:Ljava/lang/Object;

    .line 25
    .line 26
    :cond_0
    return-object v1

    .line 27
    :cond_1
    check-cast v0, Ljava/lang/String;

    .line 28
    .line 29
    return-object v0
.end method

.method public getLocalizedContentRatingBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->localizedContentRating_:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Ljava/lang/String;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Ljava/lang/String;

    .line 8
    .line 9
    invoke-static {v0}, Lcom/google/protobuf/h;->g(Ljava/lang/String;)Lcom/google/protobuf/h$h;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->localizedContentRating_:Ljava/lang/Object;

    .line 14
    .line 15
    return-object v0

    .line 16
    :cond_0
    check-cast v0, Lcom/google/protobuf/h;

    .line 17
    .line 18
    return-object v0
.end method

.method public getLocalizedDurationString()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->localizedDurationString_:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Ljava/lang/String;

    .line 4
    .line 5
    if-nez v1, :cond_1

    .line 6
    .line 7
    check-cast v0, Lcom/google/protobuf/h;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    sget-object v1, Lcom/google/protobuf/K;->a:Ljava/nio/charset/Charset;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lcom/google/protobuf/h;->B(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v0}, Lcom/google/protobuf/h;->r()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->localizedDurationString_:Ljava/lang/Object;

    .line 25
    .line 26
    :cond_0
    return-object v1

    .line 27
    :cond_1
    check-cast v0, Ljava/lang/String;

    .line 28
    .line 29
    return-object v0
.end method

.method public getLocalizedDurationStringBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->localizedDurationString_:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Ljava/lang/String;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Ljava/lang/String;

    .line 8
    .line 9
    invoke-static {v0}, Lcom/google/protobuf/h;->g(Ljava/lang/String;)Lcom/google/protobuf/h$h;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->localizedDurationString_:Ljava/lang/Object;

    .line 14
    .line 15
    return-object v0

    .line 16
    :cond_0
    check-cast v0, Lcom/google/protobuf/h;

    .line 17
    .line 18
    return-object v0
.end method

.method public getLyricsAdamID()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->lyricsAdamID_:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getLyricsAvailable()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->lyricsAvailable_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getLyricsURL()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->lyricsURL_:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Ljava/lang/String;

    .line 4
    .line 5
    if-nez v1, :cond_1

    .line 6
    .line 7
    check-cast v0, Lcom/google/protobuf/h;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    sget-object v1, Lcom/google/protobuf/K;->a:Ljava/nio/charset/Charset;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lcom/google/protobuf/h;->B(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v0}, Lcom/google/protobuf/h;->r()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->lyricsURL_:Ljava/lang/Object;

    .line 25
    .line 26
    :cond_0
    return-object v1

    .line 27
    :cond_1
    check-cast v0, Ljava/lang/String;

    .line 28
    .line 29
    return-object v0
.end method

.method public getLyricsURLBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->lyricsURL_:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Ljava/lang/String;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Ljava/lang/String;

    .line 8
    .line 9
    invoke-static {v0}, Lcom/google/protobuf/h;->g(Ljava/lang/String;)Lcom/google/protobuf/h$h;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->lyricsURL_:Ljava/lang/Object;

    .line 14
    .line 15
    return-object v0

    .line 16
    :cond_0
    check-cast v0, Lcom/google/protobuf/h;

    .line 17
    .line 18
    return-object v0
.end method

.method public getMediaSubType()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->mediaSubType_:I

    .line 2
    .line 3
    return p0
.end method

.method public getMediaType()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->mediaType_:I

    .line 2
    .line 3
    return p0
.end method

.method public getNowPlayingInfoData()Lcom/google/protobuf/h;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->nowPlayingInfoData_:Lcom/google/protobuf/h;

    .line 2
    .line 3
    return-object p0
.end method

.method public getNumberOfSections()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->numberOfSections_:I

    .line 2
    .line 3
    return p0
.end method

.method public getParticipantIdentifier()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->participantIdentifier_:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Ljava/lang/String;

    .line 4
    .line 5
    if-nez v1, :cond_1

    .line 6
    .line 7
    check-cast v0, Lcom/google/protobuf/h;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    sget-object v1, Lcom/google/protobuf/K;->a:Ljava/nio/charset/Charset;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lcom/google/protobuf/h;->B(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v0}, Lcom/google/protobuf/h;->r()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->participantIdentifier_:Ljava/lang/Object;

    .line 25
    .line 26
    :cond_0
    return-object v1

    .line 27
    :cond_1
    check-cast v0, Ljava/lang/String;

    .line 28
    .line 29
    return-object v0
.end method

.method public getParticipantIdentifierBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->participantIdentifier_:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Ljava/lang/String;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Ljava/lang/String;

    .line 8
    .line 9
    invoke-static {v0}, Lcom/google/protobuf/h;->g(Ljava/lang/String;)Lcom/google/protobuf/h$h;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->participantIdentifier_:Ljava/lang/Object;

    .line 14
    .line 15
    return-object v0

    .line 16
    :cond_0
    check-cast v0, Lcom/google/protobuf/h;

    .line 17
    .line 18
    return-object v0
.end method

.method public getParticipantName()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->participantName_:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Ljava/lang/String;

    .line 4
    .line 5
    if-nez v1, :cond_1

    .line 6
    .line 7
    check-cast v0, Lcom/google/protobuf/h;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    sget-object v1, Lcom/google/protobuf/K;->a:Ljava/nio/charset/Charset;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lcom/google/protobuf/h;->B(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v0}, Lcom/google/protobuf/h;->r()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->participantName_:Ljava/lang/Object;

    .line 25
    .line 26
    :cond_0
    return-object v1

    .line 27
    :cond_1
    check-cast v0, Ljava/lang/String;

    .line 28
    .line 29
    return-object v0
.end method

.method public getParticipantNameBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->participantName_:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Ljava/lang/String;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Ljava/lang/String;

    .line 8
    .line 9
    invoke-static {v0}, Lcom/google/protobuf/h;->g(Ljava/lang/String;)Lcom/google/protobuf/h$h;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->participantName_:Ljava/lang/Object;

    .line 14
    .line 15
    return-object v0

    .line 16
    :cond_0
    check-cast v0, Lcom/google/protobuf/h;

    .line 17
    .line 18
    return-object v0
.end method

.method public getPlayCount()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->playCount_:I

    .line 2
    .line 3
    return p0
.end method

.method public getPlaybackProgress()F
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->playbackProgress_:F

    .line 2
    .line 3
    return p0
.end method

.method public getPlaybackRate()F
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->playbackRate_:F

    .line 2
    .line 3
    return p0
.end method

.method public getPlaylistTraits()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$PlaylistTrait;
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->playlistTraits_:I

    .line 2
    .line 3
    invoke-static {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$PlaylistTrait;->forNumber(I)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$PlaylistTrait;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$PlaylistTrait;->PlaylistTrait_None:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$PlaylistTrait;

    .line 10
    .line 11
    :cond_0
    return-object p0
.end method

.method public getPlaylistType()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->playlistType_:I

    .line 2
    .line 3
    return p0
.end method

.method public getPreferredFormat()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->preferredFormatBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->preferredFormat_:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    .line 6
    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    :cond_0
    return-object p0

    .line 14
    :cond_1
    invoke-virtual {v0}, Lcom/google/protobuf/C0;->e()Lcom/google/protobuf/a;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    .line 19
    .line 20
    return-object p0
.end method

.method public getPreferredFormatBuilder()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 2
    .line 3
    const/high16 v1, 0x200000

    .line 4
    .line 5
    or-int/2addr v0, v1

    .line 6
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->getPreferredFormatFieldBuilder()Lcom/google/protobuf/C0;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-virtual {p0}, Lcom/google/protobuf/C0;->d()Lcom/google/protobuf/a$a;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    .line 20
    .line 21
    return-object p0
.end method

.method public getPreferredFormatOrBuilder()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobufOrBuilder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->preferredFormatBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/google/protobuf/C0;->f()Lcom/google/protobuf/j0;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobufOrBuilder;

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->preferredFormat_:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    .line 13
    .line 14
    if-nez p0, :cond_1

    .line 15
    .line 16
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    :cond_1
    return-object p0
.end method

.method public getProfileIdentifier()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->profileIdentifier_:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Ljava/lang/String;

    .line 4
    .line 5
    if-nez v1, :cond_1

    .line 6
    .line 7
    check-cast v0, Lcom/google/protobuf/h;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    sget-object v1, Lcom/google/protobuf/K;->a:Ljava/nio/charset/Charset;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lcom/google/protobuf/h;->B(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v0}, Lcom/google/protobuf/h;->r()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->profileIdentifier_:Ljava/lang/Object;

    .line 25
    .line 26
    :cond_0
    return-object v1

    .line 27
    :cond_1
    check-cast v0, Ljava/lang/String;

    .line 28
    .line 29
    return-object v0
.end method

.method public getProfileIdentifierBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->profileIdentifier_:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Ljava/lang/String;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Ljava/lang/String;

    .line 8
    .line 9
    invoke-static {v0}, Lcom/google/protobuf/h;->g(Ljava/lang/String;)Lcom/google/protobuf/h$h;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->profileIdentifier_:Ljava/lang/Object;

    .line 14
    .line 15
    return-object v0

    .line 16
    :cond_0
    check-cast v0, Lcom/google/protobuf/h;

    .line 17
    .line 18
    return-object v0
.end method

.method public getPurchaseInfoData()Lcom/google/protobuf/h;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->purchaseInfoData_:Lcom/google/protobuf/h;

    .line 2
    .line 3
    return-object p0
.end method

.method public getRadioStationIdentifier()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->radioStationIdentifier_:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getRadioStationName()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->radioStationName_:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Ljava/lang/String;

    .line 4
    .line 5
    if-nez v1, :cond_1

    .line 6
    .line 7
    check-cast v0, Lcom/google/protobuf/h;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    sget-object v1, Lcom/google/protobuf/K;->a:Ljava/nio/charset/Charset;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lcom/google/protobuf/h;->B(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v0}, Lcom/google/protobuf/h;->r()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->radioStationName_:Ljava/lang/Object;

    .line 25
    .line 26
    :cond_0
    return-object v1

    .line 27
    :cond_1
    check-cast v0, Ljava/lang/String;

    .line 28
    .line 29
    return-object v0
.end method

.method public getRadioStationNameBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->radioStationName_:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Ljava/lang/String;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Ljava/lang/String;

    .line 8
    .line 9
    invoke-static {v0}, Lcom/google/protobuf/h;->g(Ljava/lang/String;)Lcom/google/protobuf/h$h;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->radioStationName_:Ljava/lang/Object;

    .line 14
    .line 15
    return-object v0

    .line 16
    :cond_0
    check-cast v0, Lcom/google/protobuf/h;

    .line 17
    .line 18
    return-object v0
.end method

.method public getRadioStationString()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->radioStationString_:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Ljava/lang/String;

    .line 4
    .line 5
    if-nez v1, :cond_1

    .line 6
    .line 7
    check-cast v0, Lcom/google/protobuf/h;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    sget-object v1, Lcom/google/protobuf/K;->a:Ljava/nio/charset/Charset;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lcom/google/protobuf/h;->B(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v0}, Lcom/google/protobuf/h;->r()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->radioStationString_:Ljava/lang/Object;

    .line 25
    .line 26
    :cond_0
    return-object v1

    .line 27
    :cond_1
    check-cast v0, Ljava/lang/String;

    .line 28
    .line 29
    return-object v0
.end method

.method public getRadioStationStringBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->radioStationString_:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Ljava/lang/String;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Ljava/lang/String;

    .line 8
    .line 9
    invoke-static {v0}, Lcom/google/protobuf/h;->g(Ljava/lang/String;)Lcom/google/protobuf/h$h;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->radioStationString_:Ljava/lang/Object;

    .line 14
    .line 15
    return-object v0

    .line 16
    :cond_0
    check-cast v0, Lcom/google/protobuf/h;

    .line 17
    .line 18
    return-object v0
.end method

.method public getRadioStationType()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->radioStationType_:I

    .line 2
    .line 3
    return p0
.end method

.method public getReleaseDate()D
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->releaseDate_:D

    .line 2
    .line 3
    return-wide v0
.end method

.method public getReportingAdamID()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->reportingAdamID_:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getSeasonNumber()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->seasonNumber_:I

    .line 2
    .line 3
    return p0
.end method

.method public getSeriesName()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->seriesName_:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Ljava/lang/String;

    .line 4
    .line 5
    if-nez v1, :cond_1

    .line 6
    .line 7
    check-cast v0, Lcom/google/protobuf/h;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    sget-object v1, Lcom/google/protobuf/K;->a:Ljava/nio/charset/Charset;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lcom/google/protobuf/h;->B(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v0}, Lcom/google/protobuf/h;->r()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->seriesName_:Ljava/lang/Object;

    .line 25
    .line 26
    :cond_0
    return-object v1

    .line 27
    :cond_1
    check-cast v0, Ljava/lang/String;

    .line 28
    .line 29
    return-object v0
.end method

.method public getSeriesNameBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->seriesName_:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Ljava/lang/String;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Ljava/lang/String;

    .line 8
    .line 9
    invoke-static {v0}, Lcom/google/protobuf/h;->g(Ljava/lang/String;)Lcom/google/protobuf/h$h;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->seriesName_:Ljava/lang/Object;

    .line 14
    .line 15
    return-object v0

    .line 16
    :cond_0
    check-cast v0, Lcom/google/protobuf/h;

    .line 17
    .line 18
    return-object v0
.end method

.method public getServiceIdentifier()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->serviceIdentifier_:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Ljava/lang/String;

    .line 4
    .line 5
    if-nez v1, :cond_1

    .line 6
    .line 7
    check-cast v0, Lcom/google/protobuf/h;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    sget-object v1, Lcom/google/protobuf/K;->a:Ljava/nio/charset/Charset;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lcom/google/protobuf/h;->B(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v0}, Lcom/google/protobuf/h;->r()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->serviceIdentifier_:Ljava/lang/Object;

    .line 25
    .line 26
    :cond_0
    return-object v1

    .line 27
    :cond_1
    check-cast v0, Ljava/lang/String;

    .line 28
    .line 29
    return-object v0
.end method

.method public getServiceIdentifierBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->serviceIdentifier_:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Ljava/lang/String;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Ljava/lang/String;

    .line 8
    .line 9
    invoke-static {v0}, Lcom/google/protobuf/h;->g(Ljava/lang/String;)Lcom/google/protobuf/h$h;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->serviceIdentifier_:Ljava/lang/Object;

    .line 14
    .line 15
    return-object v0

    .line 16
    :cond_0
    check-cast v0, Lcom/google/protobuf/h;

    .line 17
    .line 18
    return-object v0
.end method

.method public getSongTraits()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->songTraits_:I

    .line 2
    .line 3
    invoke-static {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;->forNumber(I)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;->SongTrait_None:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;

    .line 10
    .line 11
    :cond_0
    return-object p0
.end method

.method public getStartTime()D
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->startTime_:D

    .line 2
    .line 3
    return-wide v0
.end method

.method public getSubtitle()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->subtitle_:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Ljava/lang/String;

    .line 4
    .line 5
    if-nez v1, :cond_1

    .line 6
    .line 7
    check-cast v0, Lcom/google/protobuf/h;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    sget-object v1, Lcom/google/protobuf/K;->a:Ljava/nio/charset/Charset;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lcom/google/protobuf/h;->B(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v0}, Lcom/google/protobuf/h;->r()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->subtitle_:Ljava/lang/Object;

    .line 25
    .line 26
    :cond_0
    return-object v1

    .line 27
    :cond_1
    check-cast v0, Ljava/lang/String;

    .line 28
    .line 29
    return-object v0
.end method

.method public getSubtitleBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->subtitle_:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Ljava/lang/String;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Ljava/lang/String;

    .line 8
    .line 9
    invoke-static {v0}, Lcom/google/protobuf/h;->g(Ljava/lang/String;)Lcom/google/protobuf/h$h;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->subtitle_:Ljava/lang/Object;

    .line 14
    .line 15
    return-object v0

    .line 16
    :cond_0
    check-cast v0, Lcom/google/protobuf/h;

    .line 17
    .line 18
    return-object v0
.end method

.method public getTitle()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->title_:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Ljava/lang/String;

    .line 4
    .line 5
    if-nez v1, :cond_1

    .line 6
    .line 7
    check-cast v0, Lcom/google/protobuf/h;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    sget-object v1, Lcom/google/protobuf/K;->a:Ljava/nio/charset/Charset;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lcom/google/protobuf/h;->B(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v0}, Lcom/google/protobuf/h;->r()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->title_:Ljava/lang/Object;

    .line 25
    .line 26
    :cond_0
    return-object v1

    .line 27
    :cond_1
    check-cast v0, Ljava/lang/String;

    .line 28
    .line 29
    return-object v0
.end method

.method public getTitleBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->title_:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Ljava/lang/String;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Ljava/lang/String;

    .line 8
    .line 9
    invoke-static {v0}, Lcom/google/protobuf/h;->g(Ljava/lang/String;)Lcom/google/protobuf/h$h;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->title_:Ljava/lang/Object;

    .line 14
    .line 15
    return-object v0

    .line 16
    :cond_0
    check-cast v0, Lcom/google/protobuf/h;

    .line 17
    .line 18
    return-object v0
.end method

.method public getTotalDiscCount()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->totalDiscCount_:I

    .line 2
    .line 3
    return p0
.end method

.method public getTotalTrackCount()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->totalTrackCount_:I

    .line 2
    .line 3
    return p0
.end method

.method public getTrackArtistName()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->trackArtistName_:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Ljava/lang/String;

    .line 4
    .line 5
    if-nez v1, :cond_1

    .line 6
    .line 7
    check-cast v0, Lcom/google/protobuf/h;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    sget-object v1, Lcom/google/protobuf/K;->a:Ljava/nio/charset/Charset;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lcom/google/protobuf/h;->B(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v0}, Lcom/google/protobuf/h;->r()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->trackArtistName_:Ljava/lang/Object;

    .line 25
    .line 26
    :cond_0
    return-object v1

    .line 27
    :cond_1
    check-cast v0, Ljava/lang/String;

    .line 28
    .line 29
    return-object v0
.end method

.method public getTrackArtistNameBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->trackArtistName_:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Ljava/lang/String;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Ljava/lang/String;

    .line 8
    .line 9
    invoke-static {v0}, Lcom/google/protobuf/h;->g(Ljava/lang/String;)Lcom/google/protobuf/h$h;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->trackArtistName_:Ljava/lang/Object;

    .line 14
    .line 15
    return-object v0

    .line 16
    :cond_0
    check-cast v0, Lcom/google/protobuf/h;

    .line 17
    .line 18
    return-object v0
.end method

.method public getTrackNumber()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->trackNumber_:I

    .line 2
    .line 3
    return p0
.end method

.method public getUserInfoData()Lcom/google/protobuf/h;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->userInfoData_:Lcom/google/protobuf/h;

    .line 2
    .line 3
    return-object p0
.end method

.method public hasActiveFormat()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 2
    .line 3
    const/high16 v0, 0x400000

    .line 4
    .line 5
    and-int/2addr p0, v0

    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    const/4 p0, 0x1

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public hasActiveFormatJustification()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 2
    .line 3
    const/high16 v0, 0x800000

    .line 4
    .line 5
    and-int/2addr p0, v0

    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    const/4 p0, 0x1

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public hasAlbumArtistName()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit16 p0, p0, 0x80

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public hasAlbumName()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 p0, p0, 0x20

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public hasAlbumTraits()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 2
    .line 3
    const/high16 v0, 0x80000

    .line 4
    .line 5
    and-int/2addr p0, v0

    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    const/4 p0, 0x1

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public hasAlbumYear()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 2
    .line 3
    const/high16 v0, 0x20000

    .line 4
    .line 5
    and-int/2addr p0, v0

    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    const/4 p0, 0x1

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public hasAppMetricsData()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    const/high16 v0, 0x1000000

    .line 4
    .line 5
    and-int/2addr p0, v0

    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    const/4 p0, 0x1

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public hasArtworkAvailable()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const/high16 v0, 0x40000

    .line 4
    .line 5
    and-int/2addr p0, v0

    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    const/4 p0, 0x1

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public hasArtworkDataHeightDeprecated()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 2
    .line 3
    and-int/lit16 p0, p0, 0x80

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public hasArtworkDataWidthDeprecated()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 2
    .line 3
    and-int/lit8 p0, p0, 0x40

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public hasArtworkFileURL()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 2
    .line 3
    and-int/lit16 p0, p0, 0x4000

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public hasArtworkIdentifier()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 2
    .line 3
    and-int/lit16 p0, p0, 0x200

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public hasArtworkMIMEType()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const/high16 v0, 0x20000000

    .line 4
    .line 5
    and-int/2addr p0, v0

    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    const/4 p0, 0x1

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public hasArtworkURL()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    const/high16 v0, -0x80000000

    .line 4
    .line 5
    and-int/2addr p0, v0

    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    const/4 p0, 0x1

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public hasArtworkURLTemplatesData()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 2
    .line 3
    and-int/lit16 p0, p0, 0x800

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public hasAssetURLString()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const/high16 v0, 0x40000000    # 2.0f

    .line 4
    .line 5
    and-int/2addr p0, v0

    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    const/4 p0, 0x1

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public hasAudioRoute()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 2
    .line 3
    const/high16 v0, 0x2000000

    .line 4
    .line 5
    and-int/2addr p0, v0

    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    const/4 p0, 0x1

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public hasBrandIdentifier()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 2
    .line 3
    const v0, 0x8000

    .line 4
    .line 5
    .line 6
    and-int/2addr p0, v0

    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    const/4 p0, 0x1

    .line 10
    return p0

    .line 11
    :cond_0
    const/4 p0, 0x0

    .line 12
    return p0
.end method

.method public hasChapterCount()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    and-int/lit8 p0, p0, 0x20

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public hasClassicalWork()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 2
    .line 3
    const/high16 v0, -0x80000000

    .line 4
    .line 5
    and-int/2addr p0, v0

    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    const/4 p0, 0x1

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public hasCollectionIdentifier()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const/high16 v0, 0x4000000

    .line 4
    .line 5
    and-int/2addr p0, v0

    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    const/4 p0, 0x1

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public hasCollectionInfoData()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 2
    .line 3
    and-int/lit8 p0, p0, 0x4

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public hasComposer()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const/high16 v0, -0x80000000

    .line 4
    .line 5
    and-int/2addr p0, v0

    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    const/4 p0, 0x1

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public hasContentIdentifier()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    and-int/lit16 p0, p0, 0x200

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public hasCurrentPlaybackDateData()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 2
    .line 3
    and-int/lit16 p0, p0, 0x100

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public hasDefaultPlaybackRate()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    const/high16 v0, 0x200000

    .line 4
    .line 5
    and-int/2addr p0, v0

    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    const/4 p0, 0x1

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public hasDeviceSpecificUserInfoData()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 2
    .line 3
    and-int/lit8 p0, p0, 0x2

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public hasDirectorName()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit16 p0, p0, 0x100

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public hasDiscNumber()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    and-int/2addr p0, v0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    return v0

    .line 8
    :cond_0
    const/4 p0, 0x0

    .line 9
    return p0
.end method

.method public hasDownloadProgress()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    const/high16 v0, 0x800000

    .line 4
    .line 5
    and-int/2addr p0, v0

    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    const/4 p0, 0x1

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public hasDownloadState()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    const/high16 v0, 0x400000

    .line 4
    .line 5
    and-int/2addr p0, v0

    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    const/4 p0, 0x1

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public hasDuration()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit16 p0, p0, 0x2000

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public hasDurationStringLocalizationKey()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField3_:I

    .line 2
    .line 3
    and-int/lit8 p0, p0, 0x8

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public hasEditingStyleFlags()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const/high16 v0, 0x800000

    .line 4
    .line 5
    and-int/2addr p0, v0

    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    const/4 p0, 0x1

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public hasElapsedTime()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    and-int/lit8 p0, p0, 0x2

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public hasElapsedTimeTimestamp()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 2
    .line 3
    and-int/lit8 p0, p0, 0x8

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public hasEpisodeNumber()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit16 p0, p0, 0x400

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public hasEpisodeType()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 2
    .line 3
    and-int/lit16 p0, p0, 0x2000

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public hasFormatTierPreference()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 2
    .line 3
    const/high16 v0, 0x1000000

    .line 4
    .line 5
    and-int/2addr p0, v0

    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    const/4 p0, 0x1

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public hasGenre()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    and-int/lit8 p0, p0, 0x4

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public hasHasAlternativeFormats()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 2
    .line 3
    const/high16 v0, 0x10000000

    .line 4
    .line 5
    and-int/2addr p0, v0

    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    const/4 p0, 0x1

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public hasITunesStoreAlbumArtistIdentifier()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField3_:I

    .line 2
    .line 3
    and-int/lit8 p0, p0, 0x4

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public hasITunesStoreAlbumIdentifier()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    const/high16 v0, 0x80000

    .line 4
    .line 5
    and-int/2addr p0, v0

    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    const/4 p0, 0x1

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public hasITunesStoreArtistIdentifier()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    const/high16 v0, 0x40000

    .line 4
    .line 5
    and-int/2addr p0, v0

    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    const/4 p0, 0x1

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public hasITunesStoreIdentifier()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    const/high16 v0, 0x10000

    .line 4
    .line 5
    and-int/2addr p0, v0

    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    const/4 p0, 0x1

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public hasITunesStoreSubscriptionIdentifier()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    const/high16 v0, 0x20000

    .line 4
    .line 5
    and-int/2addr p0, v0

    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    const/4 p0, 0x1

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public hasInferredTimestamp()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 2
    .line 3
    and-int/lit8 p0, p0, 0x10

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public hasInfoAvailable()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const/high16 v0, 0x80000

    .line 4
    .line 5
    and-int/2addr p0, v0

    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    const/4 p0, 0x1

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public hasInternationalStandardRecordingCode()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField3_:I

    .line 2
    .line 3
    and-int/lit8 p0, p0, 0x20

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public hasIsAdvertisement()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 2
    .line 3
    const/high16 v0, 0x8000000

    .line 4
    .line 5
    and-int/2addr p0, v0

    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    const/4 p0, 0x1

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public hasIsAlwaysLive()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    and-int/lit8 p0, p0, 0x8

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public hasIsContainer()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 p0, p0, 0x4

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public hasIsCurrentlyPlaying()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const/high16 v0, 0x2000000

    .line 4
    .line 5
    and-int/2addr p0, v0

    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    const/4 p0, 0x1

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public hasIsExplicitItem()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const v0, 0x8000

    .line 4
    .line 5
    .line 6
    and-int/2addr p0, v0

    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    const/4 p0, 0x1

    .line 10
    return p0

    .line 11
    :cond_0
    const/4 p0, 0x0

    .line 12
    return p0
.end method

.method public hasIsInWishList()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    and-int/lit16 p0, p0, 0x1000

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public hasIsLiked()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    and-int/lit16 p0, p0, 0x800

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public hasIsLoading()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 2
    .line 3
    and-int/lit16 p0, p0, 0x400

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public hasIsPlayable()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 p0, p0, 0x8

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public hasIsResolvableParticipant()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField3_:I

    .line 2
    .line 3
    and-int/lit8 p0, p0, 0x10

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public hasIsSharable()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    and-int/lit16 p0, p0, 0x400

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public hasIsSteerable()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    const/high16 v0, 0x40000000    # 2.0f

    .line 4
    .line 5
    and-int/2addr p0, v0

    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    const/4 p0, 0x1

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public hasIsStreamingContent()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const/high16 v0, 0x1000000

    .line 4
    .line 5
    and-int/2addr p0, v0

    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    const/4 p0, 0x1

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public hasLanguageOptionsAvailable()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const/high16 v0, 0x100000

    .line 4
    .line 5
    and-int/2addr p0, v0

    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    const/4 p0, 0x1

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public hasLegacyUniqueIdentifier()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 2
    .line 3
    and-int/lit16 p0, p0, 0x1000

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public hasLocalizedContentRating()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit16 p0, p0, 0x4000

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public hasLocalizedDurationString()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 2
    .line 3
    const/high16 v0, 0x10000

    .line 4
    .line 5
    and-int/2addr p0, v0

    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    const/4 p0, 0x1

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public hasLyricsAdamID()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField3_:I

    .line 2
    .line 3
    and-int/lit8 p0, p0, 0x2

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public hasLyricsAvailable()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const/high16 v0, 0x400000

    .line 4
    .line 5
    and-int/2addr p0, v0

    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    const/4 p0, 0x1

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public hasLyricsURL()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    and-int/2addr p0, v0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    return v0

    .line 8
    :cond_0
    const/4 p0, 0x0

    .line 9
    return p0
.end method

.method public hasMediaSubType()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    const/high16 v0, 0x8000000

    .line 4
    .line 5
    and-int/2addr p0, v0

    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    const/4 p0, 0x1

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public hasMediaType()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    const/high16 v0, 0x4000000

    .line 4
    .line 5
    and-int/2addr p0, v0

    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    const/4 p0, 0x1

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public hasNowPlayingInfoData()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    const/high16 v0, 0x10000000

    .line 4
    .line 5
    and-int/2addr p0, v0

    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    const/4 p0, 0x1

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public hasNumberOfSections()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const/high16 v0, 0x200000

    .line 4
    .line 5
    and-int/2addr p0, v0

    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    const/4 p0, 0x1

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public hasParticipantIdentifier()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 2
    .line 3
    const/high16 v0, 0x40000000    # 2.0f

    .line 4
    .line 5
    and-int/2addr p0, v0

    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    const/4 p0, 0x1

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public hasParticipantName()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 2
    .line 3
    const/high16 v0, 0x20000000

    .line 4
    .line 5
    and-int/2addr p0, v0

    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    const/4 p0, 0x1

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public hasPlayCount()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit16 p0, p0, 0x1000

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public hasPlaybackProgress()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 p0, p0, 0x10

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public hasPlaybackRate()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    and-int/lit8 p0, p0, 0x10

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public hasPlaylistTraits()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 2
    .line 3
    const/high16 v0, 0x100000

    .line 4
    .line 5
    and-int/2addr p0, v0

    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    const/4 p0, 0x1

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public hasPlaylistType()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const/high16 v0, 0x10000

    .line 4
    .line 5
    and-int/2addr p0, v0

    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    const/4 p0, 0x1

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public hasPreferredFormat()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 2
    .line 3
    const/high16 v0, 0x200000

    .line 4
    .line 5
    and-int/2addr p0, v0

    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    const/4 p0, 0x1

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public hasProfileIdentifier()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const/high16 v0, 0x8000000

    .line 4
    .line 5
    and-int/2addr p0, v0

    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    const/4 p0, 0x1

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public hasPurchaseInfoData()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    const/high16 v0, 0x100000

    .line 4
    .line 5
    and-int/2addr p0, v0

    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    const/4 p0, 0x1

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public hasRadioStationIdentifier()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    and-int/lit16 p0, p0, 0x2000

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public hasRadioStationName()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    and-int/lit16 p0, p0, 0x4000

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public hasRadioStationString()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    const v0, 0x8000

    .line 4
    .line 5
    .line 6
    and-int/2addr p0, v0

    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    const/4 p0, 0x1

    .line 10
    return p0

    .line 11
    :cond_0
    const/4 p0, 0x0

    .line 12
    return p0
.end method

.method public hasRadioStationType()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const/high16 v0, 0x20000

    .line 4
    .line 5
    and-int/2addr p0, v0

    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    const/4 p0, 0x1

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public hasReleaseDate()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit16 p0, p0, 0x800

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public hasReportingAdamID()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField3_:I

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    and-int/2addr p0, v0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    return v0

    .line 8
    :cond_0
    const/4 p0, 0x0

    .line 9
    return p0
.end method

.method public hasSeasonNumber()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit16 p0, p0, 0x200

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public hasSeriesName()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    const/high16 v0, 0x2000000

    .line 4
    .line 5
    and-int/2addr p0, v0

    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    const/4 p0, 0x1

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public hasServiceIdentifier()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 2
    .line 3
    and-int/lit8 p0, p0, 0x20

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public hasSongTraits()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 2
    .line 3
    const/high16 v0, 0x40000

    .line 4
    .line 5
    and-int/2addr p0, v0

    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    const/4 p0, 0x1

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public hasStartTime()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const/high16 v0, 0x10000000

    .line 4
    .line 5
    and-int/2addr p0, v0

    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    const/4 p0, 0x1

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public hasSubtitle()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 p0, p0, 0x2

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public hasTitle()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    and-int/2addr p0, v0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    return v0

    .line 8
    :cond_0
    const/4 p0, 0x0

    .line 9
    return p0
.end method

.method public hasTotalDiscCount()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    and-int/lit8 p0, p0, 0x40

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public hasTotalTrackCount()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    and-int/lit16 p0, p0, 0x80

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public hasTrackArtistName()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 p0, p0, 0x40

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public hasTrackNumber()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    and-int/lit16 p0, p0, 0x100

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public hasUserInfoData()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 2
    .line 3
    const/high16 v0, 0x20000000

    .line 4
    .line 5
    and-int/2addr p0, v0

    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    const/4 p0, 0x1

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public internalGetFieldAccessorTable()Lcom/google/protobuf/I$f;
    .locals 2

    .line 1
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/MRContentItemProto;->internal_static_ContentItemMetadataProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 2
    .line 3
    const-class v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    .line 4
    .line 5
    const-class v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    .line 6
    .line 7
    invoke-virtual {p0, v0, v1}, Lcom/google/protobuf/I$f;->c(Ljava/lang/Class;Ljava/lang/Class;)V

    .line 8
    .line 9
    .line 10
    return-object p0
.end method

.method public final isInitialized()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public mergeActiveFormat(Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->activeFormatBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    const/high16 v1, 0x400000

    .line 4
    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 8
    .line 9
    and-int/2addr v0, v1

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->activeFormat_:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    .line 13
    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    if-eq v0, v2, :cond_0

    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->getActiveFormatBuilder()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {v0, p1}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->mergeFrom(Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->activeFormat_:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    invoke-virtual {v0, p1}, Lcom/google/protobuf/C0;->g(Lcom/google/protobuf/a;)V

    .line 34
    .line 35
    .line 36
    :goto_0
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 37
    .line 38
    or-int/2addr p1, v1

    .line 39
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 40
    .line 41
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 42
    .line 43
    .line 44
    return-object p0
.end method

.method public mergeAudioRoute(Lcom/apple/android/music/remoteclient/generated/AudioRouteProtobuf;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->audioRouteBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    const/high16 v1, 0x2000000

    .line 4
    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 8
    .line 9
    and-int/2addr v0, v1

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->audioRoute_:Lcom/apple/android/music/remoteclient/generated/AudioRouteProtobuf;

    .line 13
    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/AudioRouteProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/AudioRouteProtobuf;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    if-eq v0, v2, :cond_0

    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->getAudioRouteBuilder()Lcom/apple/android/music/remoteclient/generated/AudioRouteProtobuf$Builder;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {v0, p1}, Lcom/apple/android/music/remoteclient/generated/AudioRouteProtobuf$Builder;->mergeFrom(Lcom/apple/android/music/remoteclient/generated/AudioRouteProtobuf;)Lcom/apple/android/music/remoteclient/generated/AudioRouteProtobuf$Builder;

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->audioRoute_:Lcom/apple/android/music/remoteclient/generated/AudioRouteProtobuf;

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    invoke-virtual {v0, p1}, Lcom/google/protobuf/C0;->g(Lcom/google/protobuf/a;)V

    .line 34
    .line 35
    .line 36
    :goto_0
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 37
    .line 38
    or-int/2addr p1, v1

    .line 39
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 40
    .line 41
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 42
    .line 43
    .line 44
    return-object p0
.end method

.method public mergeFrom(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 7

    .line 10
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    move-result-object v0

    if-ne p1, v0, :cond_0

    return-object p0

    .line 11
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasTitle()Z

    move-result v0

    if-eqz v0, :cond_1

    .line 12
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->H(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->title_:Ljava/lang/Object;

    .line 13
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    or-int/lit8 v0, v0, 0x1

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 14
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 15
    :cond_1
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasSubtitle()Z

    move-result v0

    if-eqz v0, :cond_2

    .line 16
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->G(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->subtitle_:Ljava/lang/Object;

    .line 17
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    or-int/lit8 v0, v0, 0x2

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 18
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 19
    :cond_2
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasIsContainer()Z

    move-result v0

    if-eqz v0, :cond_3

    .line 20
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getIsContainer()Z

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->setIsContainer(Z)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    .line 21
    :cond_3
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasIsPlayable()Z

    move-result v0

    if-eqz v0, :cond_4

    .line 22
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getIsPlayable()Z

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->setIsPlayable(Z)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    .line 23
    :cond_4
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasPlaybackProgress()Z

    move-result v0

    if-eqz v0, :cond_5

    .line 24
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getPlaybackProgress()F

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->setPlaybackProgress(F)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    .line 25
    :cond_5
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasAlbumName()Z

    move-result v0

    if-eqz v0, :cond_6

    .line 26
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->b(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->albumName_:Ljava/lang/Object;

    .line 27
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    or-int/lit8 v0, v0, 0x20

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 28
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 29
    :cond_6
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasTrackArtistName()Z

    move-result v0

    if-eqz v0, :cond_7

    .line 30
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->I(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->trackArtistName_:Ljava/lang/Object;

    .line 31
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    or-int/lit8 v0, v0, 0x40

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 32
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 33
    :cond_7
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasAlbumArtistName()Z

    move-result v0

    if-eqz v0, :cond_8

    .line 34
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->a(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->albumArtistName_:Ljava/lang/Object;

    .line 35
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    or-int/lit16 v0, v0, 0x80

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 36
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 37
    :cond_8
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasDirectorName()Z

    move-result v0

    if-eqz v0, :cond_9

    .line 38
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->s(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->directorName_:Ljava/lang/Object;

    .line 39
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    or-int/lit16 v0, v0, 0x100

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 40
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 41
    :cond_9
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasSeasonNumber()Z

    move-result v0

    if-eqz v0, :cond_a

    .line 42
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getSeasonNumber()I

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->setSeasonNumber(I)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    .line 43
    :cond_a
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasEpisodeNumber()Z

    move-result v0

    if-eqz v0, :cond_b

    .line 44
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getEpisodeNumber()I

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->setEpisodeNumber(I)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    .line 45
    :cond_b
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasReleaseDate()Z

    move-result v0

    if-eqz v0, :cond_c

    .line 46
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getReleaseDate()D

    move-result-wide v0

    invoke-virtual {p0, v0, v1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->setReleaseDate(D)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    .line 47
    :cond_c
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasPlayCount()Z

    move-result v0

    if-eqz v0, :cond_d

    .line 48
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getPlayCount()I

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->setPlayCount(I)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    .line 49
    :cond_d
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasDuration()Z

    move-result v0

    if-eqz v0, :cond_e

    .line 50
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getDuration()D

    move-result-wide v0

    invoke-virtual {p0, v0, v1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->setDuration(D)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    .line 51
    :cond_e
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasLocalizedContentRating()Z

    move-result v0

    if-eqz v0, :cond_f

    .line 52
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->w(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->localizedContentRating_:Ljava/lang/Object;

    .line 53
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    or-int/lit16 v0, v0, 0x4000

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 54
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 55
    :cond_f
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasIsExplicitItem()Z

    move-result v0

    if-eqz v0, :cond_10

    .line 56
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getIsExplicitItem()Z

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->setIsExplicitItem(Z)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    .line 57
    :cond_10
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasPlaylistType()Z

    move-result v0

    if-eqz v0, :cond_11

    .line 58
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getPlaylistType()I

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->setPlaylistType(I)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    .line 59
    :cond_11
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasRadioStationType()Z

    move-result v0

    if-eqz v0, :cond_12

    .line 60
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getRadioStationType()I

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->setRadioStationType(I)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    .line 61
    :cond_12
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasArtworkAvailable()Z

    move-result v0

    if-eqz v0, :cond_13

    .line 62
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getArtworkAvailable()Z

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->setArtworkAvailable(Z)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    .line 63
    :cond_13
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasInfoAvailable()Z

    move-result v0

    if-eqz v0, :cond_14

    .line 64
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getInfoAvailable()Z

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->setInfoAvailable(Z)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    .line 65
    :cond_14
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasLanguageOptionsAvailable()Z

    move-result v0

    if-eqz v0, :cond_15

    .line 66
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getLanguageOptionsAvailable()Z

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->setLanguageOptionsAvailable(Z)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    .line 67
    :cond_15
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasNumberOfSections()Z

    move-result v0

    if-eqz v0, :cond_16

    .line 68
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getNumberOfSections()I

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->setNumberOfSections(I)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    .line 69
    :cond_16
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasLyricsAvailable()Z

    move-result v0

    if-eqz v0, :cond_17

    .line 70
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getLyricsAvailable()Z

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->setLyricsAvailable(Z)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    .line 71
    :cond_17
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasEditingStyleFlags()Z

    move-result v0

    if-eqz v0, :cond_18

    .line 72
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getEditingStyleFlags()I

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->setEditingStyleFlags(I)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    .line 73
    :cond_18
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasIsStreamingContent()Z

    move-result v0

    if-eqz v0, :cond_19

    .line 74
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getIsStreamingContent()Z

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->setIsStreamingContent(Z)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    .line 75
    :cond_19
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasIsCurrentlyPlaying()Z

    move-result v0

    if-eqz v0, :cond_1a

    .line 76
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getIsCurrentlyPlaying()Z

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->setIsCurrentlyPlaying(Z)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    .line 77
    :cond_1a
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasCollectionIdentifier()Z

    move-result v0

    if-eqz v0, :cond_1b

    .line 78
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->p(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->collectionIdentifier_:Ljava/lang/Object;

    .line 79
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    const/high16 v1, 0x4000000

    or-int/2addr v0, v1

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 80
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 81
    :cond_1b
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasProfileIdentifier()Z

    move-result v0

    if-eqz v0, :cond_1c

    .line 82
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->B(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->profileIdentifier_:Ljava/lang/Object;

    .line 83
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    const/high16 v1, 0x8000000

    or-int/2addr v0, v1

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 84
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 85
    :cond_1c
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasStartTime()Z

    move-result v0

    if-eqz v0, :cond_1d

    .line 86
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getStartTime()D

    move-result-wide v0

    invoke-virtual {p0, v0, v1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->setStartTime(D)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    .line 87
    :cond_1d
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasArtworkMIMEType()Z

    move-result v0

    const/high16 v1, 0x20000000

    if-eqz v0, :cond_1e

    .line 88
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->g(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->artworkMIMEType_:Ljava/lang/Object;

    .line 89
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    or-int/2addr v0, v1

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 90
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 91
    :cond_1e
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasAssetURLString()Z

    move-result v0

    const/high16 v2, 0x40000000    # 2.0f

    if-eqz v0, :cond_1f

    .line 92
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->i(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->assetURLString_:Ljava/lang/Object;

    .line 93
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    or-int/2addr v0, v2

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 94
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 95
    :cond_1f
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasComposer()Z

    move-result v0

    const/high16 v3, -0x80000000

    if-eqz v0, :cond_20

    .line 96
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->q(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->composer_:Ljava/lang/Object;

    .line 97
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    or-int/2addr v0, v3

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 98
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 99
    :cond_20
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasDiscNumber()Z

    move-result v0

    if-eqz v0, :cond_21

    .line 100
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getDiscNumber()I

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->setDiscNumber(I)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    .line 101
    :cond_21
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasElapsedTime()Z

    move-result v0

    if-eqz v0, :cond_22

    .line 102
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getElapsedTime()D

    move-result-wide v4

    invoke-virtual {p0, v4, v5}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->setElapsedTime(D)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    .line 103
    :cond_22
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasGenre()Z

    move-result v0

    if-eqz v0, :cond_23

    .line 104
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->u(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->genre_:Ljava/lang/Object;

    .line 105
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    or-int/lit8 v0, v0, 0x4

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 106
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 107
    :cond_23
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasIsAlwaysLive()Z

    move-result v0

    if-eqz v0, :cond_24

    .line 108
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getIsAlwaysLive()Z

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->setIsAlwaysLive(Z)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    .line 109
    :cond_24
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasPlaybackRate()Z

    move-result v0

    if-eqz v0, :cond_25

    .line 110
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getPlaybackRate()F

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->setPlaybackRate(F)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    .line 111
    :cond_25
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasChapterCount()Z

    move-result v0

    if-eqz v0, :cond_26

    .line 112
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getChapterCount()I

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->setChapterCount(I)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    .line 113
    :cond_26
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasTotalDiscCount()Z

    move-result v0

    if-eqz v0, :cond_27

    .line 114
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getTotalDiscCount()I

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->setTotalDiscCount(I)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    .line 115
    :cond_27
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasTotalTrackCount()Z

    move-result v0

    if-eqz v0, :cond_28

    .line 116
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getTotalTrackCount()I

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->setTotalTrackCount(I)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    .line 117
    :cond_28
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasTrackNumber()Z

    move-result v0

    if-eqz v0, :cond_29

    .line 118
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getTrackNumber()I

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->setTrackNumber(I)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    .line 119
    :cond_29
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasContentIdentifier()Z

    move-result v0

    if-eqz v0, :cond_2a

    .line 120
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->r(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->contentIdentifier_:Ljava/lang/Object;

    .line 121
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    or-int/lit16 v0, v0, 0x200

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 122
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 123
    :cond_2a
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasIsSharable()Z

    move-result v0

    if-eqz v0, :cond_2b

    .line 124
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getIsSharable()Z

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->setIsSharable(Z)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    .line 125
    :cond_2b
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasIsLiked()Z

    move-result v0

    if-eqz v0, :cond_2c

    .line 126
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getIsLiked()Z

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->setIsLiked(Z)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    .line 127
    :cond_2c
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasIsInWishList()Z

    move-result v0

    if-eqz v0, :cond_2d

    .line 128
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getIsInWishList()Z

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->setIsInWishList(Z)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    .line 129
    :cond_2d
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasRadioStationIdentifier()Z

    move-result v0

    if-eqz v0, :cond_2e

    .line 130
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getRadioStationIdentifier()J

    move-result-wide v4

    invoke-virtual {p0, v4, v5}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->setRadioStationIdentifier(J)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    .line 131
    :cond_2e
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasRadioStationName()Z

    move-result v0

    if-eqz v0, :cond_2f

    .line 132
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->C(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->radioStationName_:Ljava/lang/Object;

    .line 133
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    or-int/lit16 v0, v0, 0x4000

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 134
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 135
    :cond_2f
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasRadioStationString()Z

    move-result v0

    const v4, 0x8000

    if-eqz v0, :cond_30

    .line 136
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->D(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->radioStationString_:Ljava/lang/Object;

    .line 137
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    or-int/2addr v0, v4

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 138
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 139
    :cond_30
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasITunesStoreIdentifier()Z

    move-result v0

    if-eqz v0, :cond_31

    .line 140
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getITunesStoreIdentifier()J

    move-result-wide v5

    invoke-virtual {p0, v5, v6}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->setITunesStoreIdentifier(J)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    .line 141
    :cond_31
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasITunesStoreSubscriptionIdentifier()Z

    move-result v0

    if-eqz v0, :cond_32

    .line 142
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getITunesStoreSubscriptionIdentifier()J

    move-result-wide v5

    invoke-virtual {p0, v5, v6}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->setITunesStoreSubscriptionIdentifier(J)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    .line 143
    :cond_32
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasITunesStoreArtistIdentifier()Z

    move-result v0

    if-eqz v0, :cond_33

    .line 144
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getITunesStoreArtistIdentifier()J

    move-result-wide v5

    invoke-virtual {p0, v5, v6}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->setITunesStoreArtistIdentifier(J)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    .line 145
    :cond_33
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasITunesStoreAlbumIdentifier()Z

    move-result v0

    if-eqz v0, :cond_34

    .line 146
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getITunesStoreAlbumIdentifier()J

    move-result-wide v5

    invoke-virtual {p0, v5, v6}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->setITunesStoreAlbumIdentifier(J)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    .line 147
    :cond_34
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasPurchaseInfoData()Z

    move-result v0

    if-eqz v0, :cond_35

    .line 148
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getPurchaseInfoData()Lcom/google/protobuf/h;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->setPurchaseInfoData(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    .line 149
    :cond_35
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasDefaultPlaybackRate()Z

    move-result v0

    if-eqz v0, :cond_36

    .line 150
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getDefaultPlaybackRate()F

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->setDefaultPlaybackRate(F)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    .line 151
    :cond_36
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasDownloadState()Z

    move-result v0

    if-eqz v0, :cond_37

    .line 152
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getDownloadState()I

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->setDownloadState(I)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    .line 153
    :cond_37
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasDownloadProgress()Z

    move-result v0

    if-eqz v0, :cond_38

    .line 154
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getDownloadProgress()F

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->setDownloadProgress(F)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    .line 155
    :cond_38
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasAppMetricsData()Z

    move-result v0

    if-eqz v0, :cond_39

    .line 156
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getAppMetricsData()Lcom/google/protobuf/h;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->setAppMetricsData(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    .line 157
    :cond_39
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasSeriesName()Z

    move-result v0

    if-eqz v0, :cond_3a

    .line 158
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->E(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->seriesName_:Ljava/lang/Object;

    .line 159
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    const/high16 v5, 0x2000000

    or-int/2addr v0, v5

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 160
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 161
    :cond_3a
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasMediaType()Z

    move-result v0

    if-eqz v0, :cond_3b

    .line 162
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getMediaType()I

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->setMediaType(I)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    .line 163
    :cond_3b
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasMediaSubType()Z

    move-result v0

    if-eqz v0, :cond_3c

    .line 164
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getMediaSubType()I

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->setMediaSubType(I)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    .line 165
    :cond_3c
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasNowPlayingInfoData()Z

    move-result v0

    if-eqz v0, :cond_3d

    .line 166
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getNowPlayingInfoData()Lcom/google/protobuf/h;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->setNowPlayingInfoData(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    .line 167
    :cond_3d
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasUserInfoData()Z

    move-result v0

    if-eqz v0, :cond_3e

    .line 168
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getUserInfoData()Lcom/google/protobuf/h;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->setUserInfoData(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    .line 169
    :cond_3e
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasIsSteerable()Z

    move-result v0

    if-eqz v0, :cond_3f

    .line 170
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getIsSteerable()Z

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->setIsSteerable(Z)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    .line 171
    :cond_3f
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasArtworkURL()Z

    move-result v0

    if-eqz v0, :cond_40

    .line 172
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->h(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->artworkURL_:Ljava/lang/Object;

    .line 173
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    or-int/2addr v0, v3

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 174
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 175
    :cond_40
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasLyricsURL()Z

    move-result v0

    if-eqz v0, :cond_41

    .line 176
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->y(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->lyricsURL_:Ljava/lang/Object;

    .line 177
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    or-int/lit8 v0, v0, 0x1

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 178
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 179
    :cond_41
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasDeviceSpecificUserInfoData()Z

    move-result v0

    if-eqz v0, :cond_42

    .line 180
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getDeviceSpecificUserInfoData()Lcom/google/protobuf/h;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->setDeviceSpecificUserInfoData(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    .line 181
    :cond_42
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasCollectionInfoData()Z

    move-result v0

    if-eqz v0, :cond_43

    .line 182
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getCollectionInfoData()Lcom/google/protobuf/h;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->setCollectionInfoData(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    .line 183
    :cond_43
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasElapsedTimeTimestamp()Z

    move-result v0

    if-eqz v0, :cond_44

    .line 184
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getElapsedTimeTimestamp()D

    move-result-wide v5

    invoke-virtual {p0, v5, v6}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->setElapsedTimeTimestamp(D)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    .line 185
    :cond_44
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasInferredTimestamp()Z

    move-result v0

    if-eqz v0, :cond_45

    .line 186
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getInferredTimestamp()D

    move-result-wide v5

    invoke-virtual {p0, v5, v6}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->setInferredTimestamp(D)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    .line 187
    :cond_45
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasServiceIdentifier()Z

    move-result v0

    if-eqz v0, :cond_46

    .line 188
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->F(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->serviceIdentifier_:Ljava/lang/Object;

    .line 189
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    or-int/lit8 v0, v0, 0x20

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 190
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 191
    :cond_46
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasArtworkDataWidthDeprecated()Z

    move-result v0

    if-eqz v0, :cond_47

    .line 192
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getArtworkDataWidthDeprecated()I

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->setArtworkDataWidthDeprecated(I)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    .line 193
    :cond_47
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasArtworkDataHeightDeprecated()Z

    move-result v0

    if-eqz v0, :cond_48

    .line 194
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getArtworkDataHeightDeprecated()I

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->setArtworkDataHeightDeprecated(I)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    .line 195
    :cond_48
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasCurrentPlaybackDateData()Z

    move-result v0

    if-eqz v0, :cond_49

    .line 196
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getCurrentPlaybackDateData()Lcom/google/protobuf/h;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->setCurrentPlaybackDateData(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    .line 197
    :cond_49
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasArtworkIdentifier()Z

    move-result v0

    if-eqz v0, :cond_4a

    .line 198
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->f(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->artworkIdentifier_:Ljava/lang/Object;

    .line 199
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    or-int/lit16 v0, v0, 0x200

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 200
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 201
    :cond_4a
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasIsLoading()Z

    move-result v0

    if-eqz v0, :cond_4b

    .line 202
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getIsLoading()Z

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->setIsLoading(Z)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    .line 203
    :cond_4b
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasArtworkURLTemplatesData()Z

    move-result v0

    if-eqz v0, :cond_4c

    .line 204
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getArtworkURLTemplatesData()Lcom/google/protobuf/h;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->setArtworkURLTemplatesData(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    .line 205
    :cond_4c
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasLegacyUniqueIdentifier()Z

    move-result v0

    if-eqz v0, :cond_4d

    .line 206
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getLegacyUniqueIdentifier()J

    move-result-wide v5

    invoke-virtual {p0, v5, v6}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->setLegacyUniqueIdentifier(J)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    .line 207
    :cond_4d
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasEpisodeType()Z

    move-result v0

    if-eqz v0, :cond_4e

    .line 208
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getEpisodeType()I

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->setEpisodeType(I)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    .line 209
    :cond_4e
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasArtworkFileURL()Z

    move-result v0

    if-eqz v0, :cond_4f

    .line 210
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->e(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->artworkFileURL_:Ljava/lang/Object;

    .line 211
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    or-int/lit16 v0, v0, 0x4000

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 212
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 213
    :cond_4f
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasBrandIdentifier()Z

    move-result v0

    if-eqz v0, :cond_50

    .line 214
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->n(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->brandIdentifier_:Ljava/lang/Object;

    .line 215
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    or-int/2addr v0, v4

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 216
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 217
    :cond_50
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasLocalizedDurationString()Z

    move-result v0

    if-eqz v0, :cond_51

    .line 218
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->x(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->localizedDurationString_:Ljava/lang/Object;

    .line 219
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    const/high16 v4, 0x10000

    or-int/2addr v0, v4

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 220
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 221
    :cond_51
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasAlbumYear()Z

    move-result v0

    if-eqz v0, :cond_52

    .line 222
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->c(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->albumYear_:Ljava/lang/Object;

    .line 223
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    const/high16 v4, 0x20000

    or-int/2addr v0, v4

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 224
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 225
    :cond_52
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasSongTraits()Z

    move-result v0

    if-eqz v0, :cond_53

    .line 226
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getSongTraits()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->setSongTraits(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    .line 227
    :cond_53
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasAlbumTraits()Z

    move-result v0

    if-eqz v0, :cond_54

    .line 228
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getAlbumTraits()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AlbumTrait;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->setAlbumTraits(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AlbumTrait;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    .line 229
    :cond_54
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasPlaylistTraits()Z

    move-result v0

    if-eqz v0, :cond_55

    .line 230
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getPlaylistTraits()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$PlaylistTrait;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->setPlaylistTraits(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$PlaylistTrait;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    .line 231
    :cond_55
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasPreferredFormat()Z

    move-result v0

    if-eqz v0, :cond_56

    .line 232
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getPreferredFormat()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->mergePreferredFormat(Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    .line 233
    :cond_56
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasActiveFormat()Z

    move-result v0

    if-eqz v0, :cond_57

    .line 234
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getActiveFormat()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->mergeActiveFormat(Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    .line 235
    :cond_57
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasActiveFormatJustification()Z

    move-result v0

    if-eqz v0, :cond_58

    .line 236
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getActiveFormatJustification()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->setActiveFormatJustification(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    .line 237
    :cond_58
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasFormatTierPreference()Z

    move-result v0

    if-eqz v0, :cond_59

    .line 238
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getFormatTierPreference()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatTierPreference;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->setFormatTierPreference(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatTierPreference;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    .line 239
    :cond_59
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasAudioRoute()Z

    move-result v0

    if-eqz v0, :cond_5a

    .line 240
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getAudioRoute()Lcom/apple/android/music/remoteclient/generated/AudioRouteProtobuf;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->mergeAudioRoute(Lcom/apple/android/music/remoteclient/generated/AudioRouteProtobuf;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    .line 241
    :cond_5a
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->alternativeFormatsBuilder_:Lcom/google/protobuf/z0;

    const v4, -0x4000001

    if-nez v0, :cond_5c

    .line 242
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->d(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_5f

    .line 243
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->alternativeFormats_:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_5b

    .line 244
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->d(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->alternativeFormats_:Ljava/util/List;

    .line 245
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    and-int/2addr v0, v4

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    goto :goto_0

    .line 246
    :cond_5b
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->ensureAlternativeFormatsIsMutable()V

    .line 247
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->alternativeFormats_:Ljava/util/List;

    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->d(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)Ljava/util/List;

    move-result-object v4

    invoke-interface {v0, v4}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 248
    :goto_0
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    goto :goto_1

    .line 249
    :cond_5c
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->d(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_5f

    .line 250
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->alternativeFormatsBuilder_:Lcom/google/protobuf/z0;

    .line 251
    iget-object v0, v0, Lcom/google/protobuf/z0;->b:Ljava/util/List;

    .line 252
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_5e

    .line 253
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->alternativeFormatsBuilder_:Lcom/google/protobuf/z0;

    const/4 v5, 0x0

    .line 254
    iput-object v5, v0, Lcom/google/protobuf/z0;->a:Lcom/google/protobuf/I$c;

    .line 255
    iput-object v5, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->alternativeFormatsBuilder_:Lcom/google/protobuf/z0;

    .line 256
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->d(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->alternativeFormats_:Ljava/util/List;

    .line 257
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    and-int/2addr v0, v4

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 258
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->access$100()Z

    move-result v0

    if-eqz v0, :cond_5d

    .line 259
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->getAlternativeFormatsFieldBuilder()Lcom/google/protobuf/z0;

    move-result-object v5

    :cond_5d
    iput-object v5, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->alternativeFormatsBuilder_:Lcom/google/protobuf/z0;

    goto :goto_1

    .line 260
    :cond_5e
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->alternativeFormatsBuilder_:Lcom/google/protobuf/z0;

    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->d(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)Ljava/util/List;

    move-result-object v4

    invoke-virtual {v0, v4}, Lcom/google/protobuf/z0;->b(Ljava/lang/Iterable;)V

    .line 261
    :cond_5f
    :goto_1
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasIsAdvertisement()Z

    move-result v0

    if-eqz v0, :cond_60

    .line 262
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getIsAdvertisement()Z

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->setIsAdvertisement(Z)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    .line 263
    :cond_60
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasHasAlternativeFormats()Z

    move-result v0

    if-eqz v0, :cond_61

    .line 264
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getHasAlternativeFormats()Z

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->setHasAlternativeFormats(Z)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    .line 265
    :cond_61
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasParticipantName()Z

    move-result v0

    if-eqz v0, :cond_62

    .line 266
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->A(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->participantName_:Ljava/lang/Object;

    .line 267
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    or-int/2addr v0, v1

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 268
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 269
    :cond_62
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasParticipantIdentifier()Z

    move-result v0

    if-eqz v0, :cond_63

    .line 270
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->z(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->participantIdentifier_:Ljava/lang/Object;

    .line 271
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    or-int/2addr v0, v2

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 272
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 273
    :cond_63
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasClassicalWork()Z

    move-result v0

    if-eqz v0, :cond_64

    .line 274
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->o(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->classicalWork_:Ljava/lang/Object;

    .line 275
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    or-int/2addr v0, v3

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 276
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 277
    :cond_64
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasReportingAdamID()Z

    move-result v0

    if-eqz v0, :cond_65

    .line 278
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getReportingAdamID()J

    move-result-wide v0

    invoke-virtual {p0, v0, v1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->setReportingAdamID(J)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    .line 279
    :cond_65
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasLyricsAdamID()Z

    move-result v0

    if-eqz v0, :cond_66

    .line 280
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getLyricsAdamID()J

    move-result-wide v0

    invoke-virtual {p0, v0, v1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->setLyricsAdamID(J)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    .line 281
    :cond_66
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasITunesStoreAlbumArtistIdentifier()Z

    move-result v0

    if-eqz v0, :cond_67

    .line 282
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getITunesStoreAlbumArtistIdentifier()J

    move-result-wide v0

    invoke-virtual {p0, v0, v1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->setITunesStoreAlbumArtistIdentifier(J)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    .line 283
    :cond_67
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasDurationStringLocalizationKey()Z

    move-result v0

    if-eqz v0, :cond_68

    .line 284
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->t(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->durationStringLocalizationKey_:Ljava/lang/Object;

    .line 285
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField3_:I

    or-int/lit8 v0, v0, 0x8

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField3_:I

    .line 286
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 287
    :cond_68
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasIsResolvableParticipant()Z

    move-result v0

    if-eqz v0, :cond_69

    .line 288
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getIsResolvableParticipant()Z

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->setIsResolvableParticipant(Z)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    .line 289
    :cond_69
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasInternationalStandardRecordingCode()Z

    move-result v0

    if-eqz v0, :cond_6a

    .line 290
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->v(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->internationalStandardRecordingCode_:Ljava/lang/Object;

    .line 291
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField3_:I

    or-int/lit8 v0, v0, 0x20

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField3_:I

    .line 292
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 293
    :cond_6a
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getUnknownFields()Lcom/google/protobuf/M0;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    .line 294
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public mergeFrom(Lcom/google/protobuf/d0;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 7
    instance-of v0, p1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    if-eqz v0, :cond_0

    .line 8
    check-cast p1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->mergeFrom(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    move-result-object p0

    return-object p0

    .line 9
    :cond_0
    invoke-super {p0, p1}, Lcom/google/protobuf/a$a;->mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/a$a;

    return-object p0
.end method

.method public mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 23
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    move-object/from16 v1, p0

    move-object/from16 v0, p1

    move-object/from16 v2, p2

    .line 295
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v3, 0x0

    :cond_0
    :goto_0
    if-nez v3, :cond_7

    .line 296
    :try_start_0
    invoke-virtual {v0}, Lcom/google/protobuf/i;->F()I

    move-result v4

    const/high16 v5, 0x4000000

    const v6, 0x8000

    const/high16 v7, 0x10000

    const/high16 v8, 0x20000

    const/high16 v9, 0x40000

    const/high16 v10, 0x80000

    const/high16 v11, 0x100000

    const/high16 v12, 0x200000

    const/high16 v13, 0x400000

    const/high16 v14, 0x800000

    const/high16 v15, 0x1000000

    const/high16 v16, 0x2000000

    const/high16 v17, 0x8000000

    const/high16 v18, 0x10000000

    const/high16 v19, 0x20000000

    const/high16 v20, 0x40000000    # 2.0f

    const/high16 v21, -0x80000000

    const/16 v22, 0x1

    sparse-switch v4, :sswitch_data_0

    .line 297
    invoke-super {v1, v0, v2, v4}, Lcom/google/protobuf/I$b;->parseUnknownField(Lcom/google/protobuf/i;Lcom/google/protobuf/x;I)Z

    move-result v4

    if-nez v4, :cond_0

    :sswitch_0
    move/from16 v3, v22

    goto :goto_0

    :catchall_0
    move-exception v0

    goto/16 :goto_2

    :catch_0
    move-exception v0

    goto/16 :goto_1

    .line 298
    :sswitch_1
    invoke-virtual {v0}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v4

    iput-object v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->internationalStandardRecordingCode_:Ljava/lang/Object;

    .line 299
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField3_:I

    or-int/lit8 v4, v4, 0x20

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField3_:I

    goto :goto_0

    .line 300
    :sswitch_2
    invoke-virtual {v0}, Lcom/google/protobuf/i;->l()Z

    move-result v4

    iput-boolean v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->isResolvableParticipant_:Z

    .line 301
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField3_:I

    or-int/lit8 v4, v4, 0x10

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField3_:I

    goto :goto_0

    .line 302
    :sswitch_3
    invoke-virtual {v0}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v4

    iput-object v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->durationStringLocalizationKey_:Ljava/lang/Object;

    .line 303
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField3_:I

    or-int/lit8 v4, v4, 0x8

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField3_:I

    goto :goto_0

    .line 304
    :sswitch_4
    invoke-virtual {v0}, Lcom/google/protobuf/i;->u()J

    move-result-wide v4

    iput-wide v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->iTunesStoreAlbumArtistIdentifier_:J

    .line 305
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField3_:I

    or-int/lit8 v4, v4, 0x4

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField3_:I

    goto :goto_0

    .line 306
    :sswitch_5
    invoke-virtual {v0}, Lcom/google/protobuf/i;->u()J

    move-result-wide v4

    iput-wide v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->lyricsAdamID_:J

    .line 307
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField3_:I

    or-int/lit8 v4, v4, 0x2

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField3_:I

    goto :goto_0

    .line 308
    :sswitch_6
    invoke-virtual {v0}, Lcom/google/protobuf/i;->u()J

    move-result-wide v4

    iput-wide v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->reportingAdamID_:J

    .line 309
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField3_:I

    or-int/lit8 v4, v4, 0x1

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField3_:I

    goto/16 :goto_0

    .line 310
    :sswitch_7
    invoke-virtual {v0}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v4

    iput-object v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->classicalWork_:Ljava/lang/Object;

    .line 311
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    or-int v4, v4, v21

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    goto/16 :goto_0

    .line 312
    :sswitch_8
    invoke-virtual {v0}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v4

    iput-object v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->participantIdentifier_:Ljava/lang/Object;

    .line 313
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    or-int v4, v4, v20

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    goto/16 :goto_0

    .line 314
    :sswitch_9
    invoke-virtual {v0}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v4

    iput-object v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->participantName_:Ljava/lang/Object;

    .line 315
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    or-int v4, v4, v19

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    goto/16 :goto_0

    .line 316
    :sswitch_a
    invoke-virtual {v0}, Lcom/google/protobuf/i;->l()Z

    move-result v4

    iput-boolean v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->hasAlternativeFormats_:Z

    .line 317
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    or-int v4, v4, v18

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    goto/16 :goto_0

    .line 318
    :sswitch_b
    invoke-virtual {v0}, Lcom/google/protobuf/i;->l()Z

    move-result v4

    iput-boolean v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->isAdvertisement_:Z

    .line 319
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    or-int v4, v4, v17

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    goto/16 :goto_0

    .line 320
    :sswitch_c
    sget-object v4, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 321
    invoke-virtual {v0, v4, v2}, Lcom/google/protobuf/i;->v(Lcom/google/protobuf/s0;Lcom/google/protobuf/x;)Lcom/google/protobuf/g0;

    move-result-object v4

    check-cast v4, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    .line 322
    iget-object v5, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->alternativeFormatsBuilder_:Lcom/google/protobuf/z0;

    if-nez v5, :cond_1

    .line 323
    invoke-direct {v1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->ensureAlternativeFormatsIsMutable()V

    .line 324
    iget-object v5, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->alternativeFormats_:Ljava/util/List;

    invoke-interface {v5, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto/16 :goto_0

    .line 325
    :cond_1
    invoke-virtual {v5, v4}, Lcom/google/protobuf/z0;->f(Lcom/google/protobuf/a;)V

    goto/16 :goto_0

    .line 326
    :sswitch_d
    invoke-direct {v1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->getAudioRouteFieldBuilder()Lcom/google/protobuf/C0;

    move-result-object v4

    invoke-virtual {v4}, Lcom/google/protobuf/C0;->d()Lcom/google/protobuf/a$a;

    move-result-object v4

    .line 327
    invoke-virtual {v0, v4, v2}, Lcom/google/protobuf/i;->w(Lcom/google/protobuf/g0$a;Lcom/google/protobuf/x;)V

    .line 328
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    or-int v4, v4, v16

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    goto/16 :goto_0

    .line 329
    :sswitch_e
    invoke-virtual {v0}, Lcom/google/protobuf/i;->o()I

    move-result v4

    .line 330
    invoke-static {v4}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatTierPreference;->forNumber(I)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatTierPreference;

    move-result-object v5

    if-nez v5, :cond_2

    const/16 v5, 0x5f

    .line 331
    invoke-virtual {v1, v5, v4}, Lcom/google/protobuf/I$b;->mergeUnknownVarintField(II)V

    goto/16 :goto_0

    .line 332
    :cond_2
    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->formatTierPreference_:I

    .line 333
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    or-int/2addr v4, v15

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    goto/16 :goto_0

    .line 334
    :sswitch_f
    invoke-virtual {v0}, Lcom/google/protobuf/i;->o()I

    move-result v4

    .line 335
    invoke-static {v4}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;->forNumber(I)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;

    move-result-object v5

    if-nez v5, :cond_3

    const/16 v5, 0x5e

    .line 336
    invoke-virtual {v1, v5, v4}, Lcom/google/protobuf/I$b;->mergeUnknownVarintField(II)V

    goto/16 :goto_0

    .line 337
    :cond_3
    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->activeFormatJustification_:I

    .line 338
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    or-int/2addr v4, v14

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    goto/16 :goto_0

    .line 339
    :sswitch_10
    invoke-direct {v1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->getActiveFormatFieldBuilder()Lcom/google/protobuf/C0;

    move-result-object v4

    invoke-virtual {v4}, Lcom/google/protobuf/C0;->d()Lcom/google/protobuf/a$a;

    move-result-object v4

    .line 340
    invoke-virtual {v0, v4, v2}, Lcom/google/protobuf/i;->w(Lcom/google/protobuf/g0$a;Lcom/google/protobuf/x;)V

    .line 341
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    or-int/2addr v4, v13

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    goto/16 :goto_0

    .line 342
    :sswitch_11
    invoke-direct {v1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->getPreferredFormatFieldBuilder()Lcom/google/protobuf/C0;

    move-result-object v4

    invoke-virtual {v4}, Lcom/google/protobuf/C0;->d()Lcom/google/protobuf/a$a;

    move-result-object v4

    .line 343
    invoke-virtual {v0, v4, v2}, Lcom/google/protobuf/i;->w(Lcom/google/protobuf/g0$a;Lcom/google/protobuf/x;)V

    .line 344
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    or-int/2addr v4, v12

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    goto/16 :goto_0

    .line 345
    :sswitch_12
    invoke-virtual {v0}, Lcom/google/protobuf/i;->o()I

    move-result v4

    .line 346
    invoke-static {v4}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$PlaylistTrait;->forNumber(I)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$PlaylistTrait;

    move-result-object v5

    if-nez v5, :cond_4

    const/16 v5, 0x5b

    .line 347
    invoke-virtual {v1, v5, v4}, Lcom/google/protobuf/I$b;->mergeUnknownVarintField(II)V

    goto/16 :goto_0

    .line 348
    :cond_4
    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->playlistTraits_:I

    .line 349
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    or-int/2addr v4, v11

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    goto/16 :goto_0

    .line 350
    :sswitch_13
    invoke-virtual {v0}, Lcom/google/protobuf/i;->o()I

    move-result v4

    .line 351
    invoke-static {v4}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AlbumTrait;->forNumber(I)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AlbumTrait;

    move-result-object v5

    if-nez v5, :cond_5

    const/16 v5, 0x5a

    .line 352
    invoke-virtual {v1, v5, v4}, Lcom/google/protobuf/I$b;->mergeUnknownVarintField(II)V

    goto/16 :goto_0

    .line 353
    :cond_5
    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->albumTraits_:I

    .line 354
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    or-int/2addr v4, v10

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    goto/16 :goto_0

    .line 355
    :sswitch_14
    invoke-virtual {v0}, Lcom/google/protobuf/i;->o()I

    move-result v4

    .line 356
    invoke-static {v4}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;->forNumber(I)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;

    move-result-object v5

    if-nez v5, :cond_6

    const/16 v5, 0x59

    .line 357
    invoke-virtual {v1, v5, v4}, Lcom/google/protobuf/I$b;->mergeUnknownVarintField(II)V

    goto/16 :goto_0

    .line 358
    :cond_6
    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->songTraits_:I

    .line 359
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    or-int/2addr v4, v9

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    goto/16 :goto_0

    .line 360
    :sswitch_15
    invoke-virtual {v0}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v4

    iput-object v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->albumYear_:Ljava/lang/Object;

    .line 361
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    or-int/2addr v4, v8

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    goto/16 :goto_0

    .line 362
    :sswitch_16
    invoke-virtual {v0}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v4

    iput-object v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->localizedDurationString_:Ljava/lang/Object;

    .line 363
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    or-int/2addr v4, v7

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    goto/16 :goto_0

    .line 364
    :sswitch_17
    invoke-virtual {v0}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v4

    iput-object v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->brandIdentifier_:Ljava/lang/Object;

    .line 365
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    or-int/2addr v4, v6

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    goto/16 :goto_0

    .line 366
    :sswitch_18
    invoke-virtual {v0}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v4

    iput-object v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->artworkFileURL_:Ljava/lang/Object;

    .line 367
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    or-int/lit16 v4, v4, 0x4000

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    goto/16 :goto_0

    .line 368
    :sswitch_19
    invoke-virtual {v0}, Lcom/google/protobuf/i;->t()I

    move-result v4

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->episodeType_:I

    .line 369
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    or-int/lit16 v4, v4, 0x2000

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    goto/16 :goto_0

    .line 370
    :sswitch_1a
    invoke-virtual {v0}, Lcom/google/protobuf/i;->u()J

    move-result-wide v4

    iput-wide v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->legacyUniqueIdentifier_:J

    .line 371
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    or-int/lit16 v4, v4, 0x1000

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    goto/16 :goto_0

    .line 372
    :sswitch_1b
    invoke-virtual {v0}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v4

    iput-object v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->artworkURLTemplatesData_:Lcom/google/protobuf/h;

    .line 373
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    or-int/lit16 v4, v4, 0x800

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    goto/16 :goto_0

    .line 374
    :sswitch_1c
    invoke-virtual {v0}, Lcom/google/protobuf/i;->l()Z

    move-result v4

    iput-boolean v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->isLoading_:Z

    .line 375
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    or-int/lit16 v4, v4, 0x400

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    goto/16 :goto_0

    .line 376
    :sswitch_1d
    invoke-virtual {v0}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v4

    iput-object v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->artworkIdentifier_:Ljava/lang/Object;

    .line 377
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    or-int/lit16 v4, v4, 0x200

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    goto/16 :goto_0

    .line 378
    :sswitch_1e
    invoke-virtual {v0}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v4

    iput-object v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->currentPlaybackDateData_:Lcom/google/protobuf/h;

    .line 379
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    or-int/lit16 v4, v4, 0x100

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    goto/16 :goto_0

    .line 380
    :sswitch_1f
    invoke-virtual {v0}, Lcom/google/protobuf/i;->t()I

    move-result v4

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->artworkDataHeightDeprecated_:I

    .line 381
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    or-int/lit16 v4, v4, 0x80

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    goto/16 :goto_0

    .line 382
    :sswitch_20
    invoke-virtual {v0}, Lcom/google/protobuf/i;->t()I

    move-result v4

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->artworkDataWidthDeprecated_:I

    .line 383
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    or-int/lit8 v4, v4, 0x40

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    goto/16 :goto_0

    .line 384
    :sswitch_21
    invoke-virtual {v0}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v4

    iput-object v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->serviceIdentifier_:Ljava/lang/Object;

    .line 385
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    or-int/lit8 v4, v4, 0x20

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    goto/16 :goto_0

    .line 386
    :sswitch_22
    invoke-virtual {v0}, Lcom/google/protobuf/i;->n()D

    move-result-wide v4

    iput-wide v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->inferredTimestamp_:D

    .line 387
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    or-int/lit8 v4, v4, 0x10

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    goto/16 :goto_0

    .line 388
    :sswitch_23
    invoke-virtual {v0}, Lcom/google/protobuf/i;->n()D

    move-result-wide v4

    iput-wide v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->elapsedTimeTimestamp_:D

    .line 389
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    or-int/lit8 v4, v4, 0x8

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    goto/16 :goto_0

    .line 390
    :sswitch_24
    invoke-virtual {v0}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v4

    iput-object v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->collectionInfoData_:Lcom/google/protobuf/h;

    .line 391
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    or-int/lit8 v4, v4, 0x4

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    goto/16 :goto_0

    .line 392
    :sswitch_25
    invoke-virtual {v0}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v4

    iput-object v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->deviceSpecificUserInfoData_:Lcom/google/protobuf/h;

    .line 393
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    or-int/lit8 v4, v4, 0x2

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    goto/16 :goto_0

    .line 394
    :sswitch_26
    invoke-virtual {v0}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v4

    iput-object v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->lyricsURL_:Ljava/lang/Object;

    .line 395
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    or-int/lit8 v4, v4, 0x1

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    goto/16 :goto_0

    .line 396
    :sswitch_27
    invoke-virtual {v0}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v4

    iput-object v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->artworkURL_:Ljava/lang/Object;

    .line 397
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    or-int v4, v4, v21

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    goto/16 :goto_0

    .line 398
    :sswitch_28
    invoke-virtual {v0}, Lcom/google/protobuf/i;->l()Z

    move-result v4

    iput-boolean v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->isSteerable_:Z

    .line 399
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    or-int v4, v4, v20

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    goto/16 :goto_0

    .line 400
    :sswitch_29
    invoke-virtual {v0}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v4

    iput-object v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->userInfoData_:Lcom/google/protobuf/h;

    .line 401
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    or-int v4, v4, v19

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    goto/16 :goto_0

    .line 402
    :sswitch_2a
    invoke-virtual {v0}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v4

    iput-object v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->nowPlayingInfoData_:Lcom/google/protobuf/h;

    .line 403
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    or-int v4, v4, v18

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    goto/16 :goto_0

    .line 404
    :sswitch_2b
    invoke-virtual {v0}, Lcom/google/protobuf/i;->t()I

    move-result v4

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->mediaSubType_:I

    .line 405
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    or-int v4, v4, v17

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    goto/16 :goto_0

    .line 406
    :sswitch_2c
    invoke-virtual {v0}, Lcom/google/protobuf/i;->t()I

    move-result v4

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->mediaType_:I

    .line 407
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    or-int/2addr v4, v5

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    goto/16 :goto_0

    .line 408
    :sswitch_2d
    invoke-virtual {v0}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v4

    iput-object v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->seriesName_:Ljava/lang/Object;

    .line 409
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    or-int v4, v4, v16

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    goto/16 :goto_0

    .line 410
    :sswitch_2e
    invoke-virtual {v0}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v4

    iput-object v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->appMetricsData_:Lcom/google/protobuf/h;

    .line 411
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    or-int/2addr v4, v15

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    goto/16 :goto_0

    .line 412
    :sswitch_2f
    invoke-virtual {v0}, Lcom/google/protobuf/i;->r()F

    move-result v4

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->downloadProgress_:F

    .line 413
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    or-int/2addr v4, v14

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    goto/16 :goto_0

    .line 414
    :sswitch_30
    invoke-virtual {v0}, Lcom/google/protobuf/i;->t()I

    move-result v4

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->downloadState_:I

    .line 415
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    or-int/2addr v4, v13

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    goto/16 :goto_0

    .line 416
    :sswitch_31
    invoke-virtual {v0}, Lcom/google/protobuf/i;->r()F

    move-result v4

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->defaultPlaybackRate_:F

    .line 417
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    or-int/2addr v4, v12

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    goto/16 :goto_0

    .line 418
    :sswitch_32
    invoke-virtual {v0}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v4

    iput-object v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->purchaseInfoData_:Lcom/google/protobuf/h;

    .line 419
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    or-int/2addr v4, v11

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    goto/16 :goto_0

    .line 420
    :sswitch_33
    invoke-virtual {v0}, Lcom/google/protobuf/i;->u()J

    move-result-wide v4

    iput-wide v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->iTunesStoreAlbumIdentifier_:J

    .line 421
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    or-int/2addr v4, v10

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    goto/16 :goto_0

    .line 422
    :sswitch_34
    invoke-virtual {v0}, Lcom/google/protobuf/i;->u()J

    move-result-wide v4

    iput-wide v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->iTunesStoreArtistIdentifier_:J

    .line 423
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    or-int/2addr v4, v9

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    goto/16 :goto_0

    .line 424
    :sswitch_35
    invoke-virtual {v0}, Lcom/google/protobuf/i;->u()J

    move-result-wide v4

    iput-wide v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->iTunesStoreSubscriptionIdentifier_:J

    .line 425
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    or-int/2addr v4, v8

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    goto/16 :goto_0

    .line 426
    :sswitch_36
    invoke-virtual {v0}, Lcom/google/protobuf/i;->u()J

    move-result-wide v4

    iput-wide v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->iTunesStoreIdentifier_:J

    .line 427
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    or-int/2addr v4, v7

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    goto/16 :goto_0

    .line 428
    :sswitch_37
    invoke-virtual {v0}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v4

    iput-object v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->radioStationString_:Ljava/lang/Object;

    .line 429
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    or-int/2addr v4, v6

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    goto/16 :goto_0

    .line 430
    :sswitch_38
    invoke-virtual {v0}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v4

    iput-object v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->radioStationName_:Ljava/lang/Object;

    .line 431
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    or-int/lit16 v4, v4, 0x4000

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    goto/16 :goto_0

    .line 432
    :sswitch_39
    invoke-virtual {v0}, Lcom/google/protobuf/i;->u()J

    move-result-wide v4

    iput-wide v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->radioStationIdentifier_:J

    .line 433
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    or-int/lit16 v4, v4, 0x2000

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    goto/16 :goto_0

    .line 434
    :sswitch_3a
    invoke-virtual {v0}, Lcom/google/protobuf/i;->l()Z

    move-result v4

    iput-boolean v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->isInWishList_:Z

    .line 435
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    or-int/lit16 v4, v4, 0x1000

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    goto/16 :goto_0

    .line 436
    :sswitch_3b
    invoke-virtual {v0}, Lcom/google/protobuf/i;->l()Z

    move-result v4

    iput-boolean v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->isLiked_:Z

    .line 437
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    or-int/lit16 v4, v4, 0x800

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    goto/16 :goto_0

    .line 438
    :sswitch_3c
    invoke-virtual {v0}, Lcom/google/protobuf/i;->l()Z

    move-result v4

    iput-boolean v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->isSharable_:Z

    .line 439
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    or-int/lit16 v4, v4, 0x400

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    goto/16 :goto_0

    .line 440
    :sswitch_3d
    invoke-virtual {v0}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v4

    iput-object v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->contentIdentifier_:Ljava/lang/Object;

    .line 441
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    or-int/lit16 v4, v4, 0x200

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    goto/16 :goto_0

    .line 442
    :sswitch_3e
    invoke-virtual {v0}, Lcom/google/protobuf/i;->t()I

    move-result v4

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->trackNumber_:I

    .line 443
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    or-int/lit16 v4, v4, 0x100

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    goto/16 :goto_0

    .line 444
    :sswitch_3f
    invoke-virtual {v0}, Lcom/google/protobuf/i;->t()I

    move-result v4

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->totalTrackCount_:I

    .line 445
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    or-int/lit16 v4, v4, 0x80

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    goto/16 :goto_0

    .line 446
    :sswitch_40
    invoke-virtual {v0}, Lcom/google/protobuf/i;->t()I

    move-result v4

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->totalDiscCount_:I

    .line 447
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    or-int/lit8 v4, v4, 0x40

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    goto/16 :goto_0

    .line 448
    :sswitch_41
    invoke-virtual {v0}, Lcom/google/protobuf/i;->t()I

    move-result v4

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->chapterCount_:I

    .line 449
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    or-int/lit8 v4, v4, 0x20

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    goto/16 :goto_0

    .line 450
    :sswitch_42
    invoke-virtual {v0}, Lcom/google/protobuf/i;->r()F

    move-result v4

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->playbackRate_:F

    .line 451
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    or-int/lit8 v4, v4, 0x10

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    goto/16 :goto_0

    .line 452
    :sswitch_43
    invoke-virtual {v0}, Lcom/google/protobuf/i;->l()Z

    move-result v4

    iput-boolean v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->isAlwaysLive_:Z

    .line 453
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    or-int/lit8 v4, v4, 0x8

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    goto/16 :goto_0

    .line 454
    :sswitch_44
    invoke-virtual {v0}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v4

    iput-object v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->genre_:Ljava/lang/Object;

    .line 455
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    or-int/lit8 v4, v4, 0x4

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    goto/16 :goto_0

    .line 456
    :sswitch_45
    invoke-virtual {v0}, Lcom/google/protobuf/i;->n()D

    move-result-wide v4

    iput-wide v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->elapsedTime_:D

    .line 457
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    or-int/lit8 v4, v4, 0x2

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    goto/16 :goto_0

    .line 458
    :sswitch_46
    invoke-virtual {v0}, Lcom/google/protobuf/i;->t()I

    move-result v4

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->discNumber_:I

    .line 459
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    or-int/lit8 v4, v4, 0x1

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    goto/16 :goto_0

    .line 460
    :sswitch_47
    invoke-virtual {v0}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v4

    iput-object v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->composer_:Ljava/lang/Object;

    .line 461
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    or-int v4, v4, v21

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 462
    :sswitch_48
    invoke-virtual {v0}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v4

    iput-object v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->assetURLString_:Ljava/lang/Object;

    .line 463
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    or-int v4, v4, v20

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 464
    :sswitch_49
    invoke-virtual {v0}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v4

    iput-object v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->artworkMIMEType_:Ljava/lang/Object;

    .line 465
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    or-int v4, v4, v19

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 466
    :sswitch_4a
    invoke-virtual {v0}, Lcom/google/protobuf/i;->n()D

    move-result-wide v4

    iput-wide v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->startTime_:D

    .line 467
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    or-int v4, v4, v18

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 468
    :sswitch_4b
    invoke-virtual {v0}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v4

    iput-object v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->profileIdentifier_:Ljava/lang/Object;

    .line 469
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    or-int v4, v4, v17

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 470
    :sswitch_4c
    invoke-virtual {v0}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v4

    iput-object v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->collectionIdentifier_:Ljava/lang/Object;

    .line 471
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    or-int/2addr v4, v5

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 472
    :sswitch_4d
    invoke-virtual {v0}, Lcom/google/protobuf/i;->l()Z

    move-result v4

    iput-boolean v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->isCurrentlyPlaying_:Z

    .line 473
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    or-int v4, v4, v16

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 474
    :sswitch_4e
    invoke-virtual {v0}, Lcom/google/protobuf/i;->l()Z

    move-result v4

    iput-boolean v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->isStreamingContent_:Z

    .line 475
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    or-int/2addr v4, v15

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 476
    :sswitch_4f
    invoke-virtual {v0}, Lcom/google/protobuf/i;->t()I

    move-result v4

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->editingStyleFlags_:I

    .line 477
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    or-int/2addr v4, v14

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 478
    :sswitch_50
    invoke-virtual {v0}, Lcom/google/protobuf/i;->l()Z

    move-result v4

    iput-boolean v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->lyricsAvailable_:Z

    .line 479
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    or-int/2addr v4, v13

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 480
    :sswitch_51
    invoke-virtual {v0}, Lcom/google/protobuf/i;->t()I

    move-result v4

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->numberOfSections_:I

    .line 481
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    or-int/2addr v4, v12

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 482
    :sswitch_52
    invoke-virtual {v0}, Lcom/google/protobuf/i;->l()Z

    move-result v4

    iput-boolean v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->languageOptionsAvailable_:Z

    .line 483
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    or-int/2addr v4, v11

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 484
    :sswitch_53
    invoke-virtual {v0}, Lcom/google/protobuf/i;->l()Z

    move-result v4

    iput-boolean v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->infoAvailable_:Z

    .line 485
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    or-int/2addr v4, v10

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 486
    :sswitch_54
    invoke-virtual {v0}, Lcom/google/protobuf/i;->l()Z

    move-result v4

    iput-boolean v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->artworkAvailable_:Z

    .line 487
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    or-int/2addr v4, v9

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 488
    :sswitch_55
    invoke-virtual {v0}, Lcom/google/protobuf/i;->t()I

    move-result v4

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->radioStationType_:I

    .line 489
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    or-int/2addr v4, v8

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 490
    :sswitch_56
    invoke-virtual {v0}, Lcom/google/protobuf/i;->t()I

    move-result v4

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->playlistType_:I

    .line 491
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    or-int/2addr v4, v7

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 492
    :sswitch_57
    invoke-virtual {v0}, Lcom/google/protobuf/i;->l()Z

    move-result v4

    iput-boolean v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->isExplicitItem_:Z

    .line 493
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    or-int/2addr v4, v6

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 494
    :sswitch_58
    invoke-virtual {v0}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v4

    iput-object v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->localizedContentRating_:Ljava/lang/Object;

    .line 495
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    or-int/lit16 v4, v4, 0x4000

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 496
    :sswitch_59
    invoke-virtual {v0}, Lcom/google/protobuf/i;->n()D

    move-result-wide v4

    iput-wide v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->duration_:D

    .line 497
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    or-int/lit16 v4, v4, 0x2000

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 498
    :sswitch_5a
    invoke-virtual {v0}, Lcom/google/protobuf/i;->t()I

    move-result v4

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->playCount_:I

    .line 499
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    or-int/lit16 v4, v4, 0x1000

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 500
    :sswitch_5b
    invoke-virtual {v0}, Lcom/google/protobuf/i;->n()D

    move-result-wide v4

    iput-wide v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->releaseDate_:D

    .line 501
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    or-int/lit16 v4, v4, 0x800

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 502
    :sswitch_5c
    invoke-virtual {v0}, Lcom/google/protobuf/i;->t()I

    move-result v4

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->episodeNumber_:I

    .line 503
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    or-int/lit16 v4, v4, 0x400

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 504
    :sswitch_5d
    invoke-virtual {v0}, Lcom/google/protobuf/i;->t()I

    move-result v4

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->seasonNumber_:I

    .line 505
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    or-int/lit16 v4, v4, 0x200

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 506
    :sswitch_5e
    invoke-virtual {v0}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v4

    iput-object v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->directorName_:Ljava/lang/Object;

    .line 507
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    or-int/lit16 v4, v4, 0x100

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 508
    :sswitch_5f
    invoke-virtual {v0}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v4

    iput-object v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->albumArtistName_:Ljava/lang/Object;

    .line 509
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    or-int/lit16 v4, v4, 0x80

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 510
    :sswitch_60
    invoke-virtual {v0}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v4

    iput-object v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->trackArtistName_:Ljava/lang/Object;

    .line 511
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    or-int/lit8 v4, v4, 0x40

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 512
    :sswitch_61
    invoke-virtual {v0}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v4

    iput-object v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->albumName_:Ljava/lang/Object;

    .line 513
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    or-int/lit8 v4, v4, 0x20

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 514
    :sswitch_62
    invoke-virtual {v0}, Lcom/google/protobuf/i;->r()F

    move-result v4

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->playbackProgress_:F

    .line 515
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    or-int/lit8 v4, v4, 0x10

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 516
    :sswitch_63
    invoke-virtual {v0}, Lcom/google/protobuf/i;->l()Z

    move-result v4

    iput-boolean v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->isPlayable_:Z

    .line 517
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    or-int/lit8 v4, v4, 0x8

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 518
    :sswitch_64
    invoke-virtual {v0}, Lcom/google/protobuf/i;->l()Z

    move-result v4

    iput-boolean v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->isContainer_:Z

    .line 519
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    or-int/lit8 v4, v4, 0x4

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 520
    :sswitch_65
    invoke-virtual {v0}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v4

    iput-object v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->subtitle_:Ljava/lang/Object;

    .line 521
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    or-int/lit8 v4, v4, 0x2

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 522
    :sswitch_66
    invoke-virtual {v0}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v4

    iput-object v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->title_:Ljava/lang/Object;

    .line 523
    iget v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    or-int/lit8 v4, v4, 0x1

    iput v4, v1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I
    :try_end_0
    .catch Lcom/google/protobuf/L; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto/16 :goto_0

    .line 524
    :goto_1
    :try_start_1
    invoke-virtual {v0}, Lcom/google/protobuf/L;->i()Ljava/io/IOException;

    move-result-object v0

    throw v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 525
    :goto_2
    invoke-virtual {v1}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 526
    throw v0

    .line 527
    :cond_7
    invoke-virtual {v1}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object v1

    :sswitch_data_0
    .sparse-switch
        0x0 -> :sswitch_0
        0xa -> :sswitch_66
        0x12 -> :sswitch_65
        0x18 -> :sswitch_64
        0x20 -> :sswitch_63
        0x2d -> :sswitch_62
        0x32 -> :sswitch_61
        0x3a -> :sswitch_60
        0x42 -> :sswitch_5f
        0x4a -> :sswitch_5e
        0x50 -> :sswitch_5d
        0x58 -> :sswitch_5c
        0x61 -> :sswitch_5b
        0x68 -> :sswitch_5a
        0x71 -> :sswitch_59
        0x7a -> :sswitch_58
        0x80 -> :sswitch_57
        0x88 -> :sswitch_56
        0x90 -> :sswitch_55
        0x98 -> :sswitch_54
        0xa8 -> :sswitch_53
        0xb0 -> :sswitch_52
        0xb8 -> :sswitch_51
        0xc0 -> :sswitch_50
        0xc8 -> :sswitch_4f
        0xd0 -> :sswitch_4e
        0xd8 -> :sswitch_4d
        0xe2 -> :sswitch_4c
        0xea -> :sswitch_4b
        0xf1 -> :sswitch_4a
        0xfa -> :sswitch_49
        0x102 -> :sswitch_48
        0x10a -> :sswitch_47
        0x110 -> :sswitch_46
        0x119 -> :sswitch_45
        0x122 -> :sswitch_44
        0x128 -> :sswitch_43
        0x13d -> :sswitch_42
        0x140 -> :sswitch_41
        0x148 -> :sswitch_40
        0x150 -> :sswitch_3f
        0x158 -> :sswitch_3e
        0x162 -> :sswitch_3d
        0x170 -> :sswitch_3c
        0x180 -> :sswitch_3b
        0x188 -> :sswitch_3a
        0x190 -> :sswitch_39
        0x1a2 -> :sswitch_38
        0x1aa -> :sswitch_37
        0x1b0 -> :sswitch_36
        0x1b8 -> :sswitch_35
        0x1c0 -> :sswitch_34
        0x1c8 -> :sswitch_33
        0x1d2 -> :sswitch_32
        0x1dd -> :sswitch_31
        0x1e0 -> :sswitch_30
        0x1ed -> :sswitch_2f
        0x1f2 -> :sswitch_2e
        0x1fa -> :sswitch_2d
        0x200 -> :sswitch_2c
        0x208 -> :sswitch_2b
        0x21a -> :sswitch_2a
        0x222 -> :sswitch_29
        0x228 -> :sswitch_28
        0x232 -> :sswitch_27
        0x23a -> :sswitch_26
        0x242 -> :sswitch_25
        0x24a -> :sswitch_24
        0x251 -> :sswitch_23
        0x259 -> :sswitch_22
        0x262 -> :sswitch_21
        0x268 -> :sswitch_20
        0x270 -> :sswitch_1f
        0x27a -> :sswitch_1e
        0x282 -> :sswitch_1d
        0x288 -> :sswitch_1c
        0x292 -> :sswitch_1b
        0x298 -> :sswitch_1a
        0x2a0 -> :sswitch_19
        0x2aa -> :sswitch_18
        0x2b2 -> :sswitch_17
        0x2ba -> :sswitch_16
        0x2c2 -> :sswitch_15
        0x2c8 -> :sswitch_14
        0x2d0 -> :sswitch_13
        0x2d8 -> :sswitch_12
        0x2e2 -> :sswitch_11
        0x2ea -> :sswitch_10
        0x2f0 -> :sswitch_f
        0x2f8 -> :sswitch_e
        0x302 -> :sswitch_d
        0x30a -> :sswitch_c
        0x310 -> :sswitch_b
        0x318 -> :sswitch_a
        0x322 -> :sswitch_9
        0x32a -> :sswitch_8
        0x332 -> :sswitch_7
        0x338 -> :sswitch_6
        0x340 -> :sswitch_5
        0x348 -> :sswitch_4
        0x352 -> :sswitch_3
        0x358 -> :sswitch_2
        0x362 -> :sswitch_1
    .end sparse-switch
.end method

.method public bridge synthetic mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/d0;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/google/protobuf/a$a;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/google/protobuf/b$a;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 3
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 5
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/d0;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/google/protobuf/d0$a;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 4
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/google/protobuf/g0$a;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 6
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public mergePreferredFormat(Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->preferredFormatBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    const/high16 v1, 0x200000

    .line 4
    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 8
    .line 9
    and-int/2addr v0, v1

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->preferredFormat_:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    .line 13
    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    if-eq v0, v2, :cond_0

    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->getPreferredFormatBuilder()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {v0, p1}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->mergeFrom(Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->preferredFormat_:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    invoke-virtual {v0, p1}, Lcom/google/protobuf/C0;->g(Lcom/google/protobuf/a;)V

    .line 34
    .line 35
    .line 36
    :goto_0
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 37
    .line 38
    or-int/2addr p1, v1

    .line 39
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 40
    .line 41
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 42
    .line 43
    .line 44
    return-object p0
.end method

.method public final mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 0

    .line 4
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public removeAlternativeFormats(I)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->alternativeFormatsBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->ensureAlternativeFormatsIsMutable()V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->alternativeFormats_:Ljava/util/List;

    .line 9
    .line 10
    invoke-interface {v0, p1}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0

    .line 17
    :cond_0
    invoke-virtual {v0, p1}, Lcom/google/protobuf/z0;->s(I)V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public setActiveFormat(Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->activeFormatBuilder_:Lcom/google/protobuf/C0;

    if-nez v0, :cond_0

    .line 8
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->activeFormat_:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    goto :goto_0

    .line 9
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/google/protobuf/C0;->i(Lcom/google/protobuf/a;)V

    .line 10
    :goto_0
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    const/high16 v0, 0x400000

    or-int/2addr p1, v0

    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public setActiveFormat(Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->activeFormatBuilder_:Lcom/google/protobuf/C0;

    if-nez v0, :cond_0

    .line 2
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->activeFormat_:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    goto :goto_0

    .line 4
    :cond_0
    invoke-virtual {v0, p1}, Lcom/google/protobuf/C0;->i(Lcom/google/protobuf/a;)V

    .line 5
    :goto_0
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    const/high16 v0, 0x400000

    or-int/2addr p1, v0

    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 6
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public setActiveFormatJustification(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 2

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 5
    .line 6
    const/high16 v1, 0x800000

    .line 7
    .line 8
    or-int/2addr v0, v1

    .line 9
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;->getNumber()I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->activeFormatJustification_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public setAlbumArtistName(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->albumArtistName_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit16 p1, p1, 0x80

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setAlbumArtistNameBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->albumArtistName_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit16 p1, p1, 0x80

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setAlbumName(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->albumName_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x20

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setAlbumNameBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->albumName_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x20

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setAlbumTraits(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AlbumTrait;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 2

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 5
    .line 6
    const/high16 v1, 0x80000

    .line 7
    .line 8
    or-int/2addr v0, v1

    .line 9
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AlbumTrait;->getNumber()I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->albumTraits_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public setAlbumYear(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->albumYear_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 7
    .line 8
    const/high16 v0, 0x20000

    .line 9
    .line 10
    or-int/2addr p1, v0

    .line 11
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public setAlbumYearBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->albumYear_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 7
    .line 8
    const/high16 v0, 0x20000

    .line 9
    .line 10
    or-int/2addr p1, v0

    .line 11
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public setAlternativeFormats(ILcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->alternativeFormatsBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_0

    .line 8
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->ensureAlternativeFormatsIsMutable()V

    .line 9
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->alternativeFormats_:Ljava/util/List;

    invoke-virtual {p2}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    move-result-object p2

    invoke-interface {v0, p1, p2}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0

    .line 11
    :cond_0
    invoke-virtual {p2}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    move-result-object p2

    invoke-virtual {v0, p1, p2}, Lcom/google/protobuf/z0;->t(ILcom/google/protobuf/a;)V

    return-object p0
.end method

.method public setAlternativeFormats(ILcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->alternativeFormatsBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_0

    .line 2
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->ensureAlternativeFormatsIsMutable()V

    .line 4
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->alternativeFormats_:Ljava/util/List;

    invoke-interface {v0, p1, p2}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 5
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0

    .line 6
    :cond_0
    invoke-virtual {v0, p1, p2}, Lcom/google/protobuf/z0;->t(ILcom/google/protobuf/a;)V

    return-object p0
.end method

.method public setAppMetricsData(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->appMetricsData_:Lcom/google/protobuf/h;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 7
    .line 8
    const/high16 v0, 0x1000000

    .line 9
    .line 10
    or-int/2addr p1, v0

    .line 11
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public setArtworkAvailable(Z)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->artworkAvailable_:Z

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    const/high16 v0, 0x40000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public setArtworkDataHeightDeprecated(I)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->artworkDataHeightDeprecated_:I

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 4
    .line 5
    or-int/lit16 p1, p1, 0x80

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setArtworkDataWidthDeprecated(I)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->artworkDataWidthDeprecated_:I

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x40

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setArtworkFileURL(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->artworkFileURL_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 7
    .line 8
    or-int/lit16 p1, p1, 0x4000

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setArtworkFileURLBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->artworkFileURL_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 7
    .line 8
    or-int/lit16 p1, p1, 0x4000

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setArtworkIdentifier(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->artworkIdentifier_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 7
    .line 8
    or-int/lit16 p1, p1, 0x200

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setArtworkIdentifierBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->artworkIdentifier_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 7
    .line 8
    or-int/lit16 p1, p1, 0x200

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setArtworkMIMEType(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->artworkMIMEType_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    const/high16 v0, 0x20000000

    .line 9
    .line 10
    or-int/2addr p1, v0

    .line 11
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public setArtworkMIMETypeBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->artworkMIMEType_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    const/high16 v0, 0x20000000

    .line 9
    .line 10
    or-int/2addr p1, v0

    .line 11
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public setArtworkURL(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->artworkURL_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 7
    .line 8
    const/high16 v0, -0x80000000

    .line 9
    .line 10
    or-int/2addr p1, v0

    .line 11
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public setArtworkURLBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->artworkURL_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 7
    .line 8
    const/high16 v0, -0x80000000

    .line 9
    .line 10
    or-int/2addr p1, v0

    .line 11
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public setArtworkURLTemplatesData(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->artworkURLTemplatesData_:Lcom/google/protobuf/h;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 7
    .line 8
    or-int/lit16 p1, p1, 0x800

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setAssetURLString(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->assetURLString_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    const/high16 v0, 0x40000000    # 2.0f

    .line 9
    .line 10
    or-int/2addr p1, v0

    .line 11
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public setAssetURLStringBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->assetURLString_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    const/high16 v0, 0x40000000    # 2.0f

    .line 9
    .line 10
    or-int/2addr p1, v0

    .line 11
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public setAudioRoute(Lcom/apple/android/music/remoteclient/generated/AudioRouteProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->audioRouteBuilder_:Lcom/google/protobuf/C0;

    if-nez v0, :cond_0

    .line 8
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/AudioRouteProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/AudioRouteProtobuf;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->audioRoute_:Lcom/apple/android/music/remoteclient/generated/AudioRouteProtobuf;

    goto :goto_0

    .line 9
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/AudioRouteProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/AudioRouteProtobuf;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/google/protobuf/C0;->i(Lcom/google/protobuf/a;)V

    .line 10
    :goto_0
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    const/high16 v0, 0x2000000

    or-int/2addr p1, v0

    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public setAudioRoute(Lcom/apple/android/music/remoteclient/generated/AudioRouteProtobuf;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->audioRouteBuilder_:Lcom/google/protobuf/C0;

    if-nez v0, :cond_0

    .line 2
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->audioRoute_:Lcom/apple/android/music/remoteclient/generated/AudioRouteProtobuf;

    goto :goto_0

    .line 4
    :cond_0
    invoke-virtual {v0, p1}, Lcom/google/protobuf/C0;->i(Lcom/google/protobuf/a;)V

    .line 5
    :goto_0
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    const/high16 v0, 0x2000000

    or-int/2addr p1, v0

    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 6
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public setBrandIdentifier(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->brandIdentifier_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 7
    .line 8
    const v0, 0x8000

    .line 9
    .line 10
    .line 11
    or-int/2addr p1, v0

    .line 12
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 15
    .line 16
    .line 17
    return-object p0
.end method

.method public setBrandIdentifierBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->brandIdentifier_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 7
    .line 8
    const v0, 0x8000

    .line 9
    .line 10
    .line 11
    or-int/2addr p1, v0

    .line 12
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 15
    .line 16
    .line 17
    return-object p0
.end method

.method public setChapterCount(I)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->chapterCount_:I

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x20

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setClassicalWork(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->classicalWork_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 7
    .line 8
    const/high16 v0, -0x80000000

    .line 9
    .line 10
    or-int/2addr p1, v0

    .line 11
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public setClassicalWorkBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->classicalWork_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 7
    .line 8
    const/high16 v0, -0x80000000

    .line 9
    .line 10
    or-int/2addr p1, v0

    .line 11
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public setCollectionIdentifier(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->collectionIdentifier_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    const/high16 v0, 0x4000000

    .line 9
    .line 10
    or-int/2addr p1, v0

    .line 11
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public setCollectionIdentifierBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->collectionIdentifier_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    const/high16 v0, 0x4000000

    .line 9
    .line 10
    or-int/2addr p1, v0

    .line 11
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public setCollectionInfoData(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->collectionInfoData_:Lcom/google/protobuf/h;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x4

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setComposer(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->composer_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    const/high16 v0, -0x80000000

    .line 9
    .line 10
    or-int/2addr p1, v0

    .line 11
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public setComposerBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->composer_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    const/high16 v0, -0x80000000

    .line 9
    .line 10
    or-int/2addr p1, v0

    .line 11
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public setContentIdentifier(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->contentIdentifier_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 7
    .line 8
    or-int/lit16 p1, p1, 0x200

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setContentIdentifierBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->contentIdentifier_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 7
    .line 8
    or-int/lit16 p1, p1, 0x200

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setCurrentPlaybackDateData(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->currentPlaybackDateData_:Lcom/google/protobuf/h;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 7
    .line 8
    or-int/lit16 p1, p1, 0x100

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setDefaultPlaybackRate(F)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->defaultPlaybackRate_:F

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 4
    .line 5
    const/high16 v0, 0x200000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public setDeviceSpecificUserInfoData(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->deviceSpecificUserInfoData_:Lcom/google/protobuf/h;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x2

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setDirectorName(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->directorName_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit16 p1, p1, 0x100

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setDirectorNameBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->directorName_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit16 p1, p1, 0x100

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setDiscNumber(I)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->discNumber_:I

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x1

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setDownloadProgress(F)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->downloadProgress_:F

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 4
    .line 5
    const/high16 v0, 0x800000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public setDownloadState(I)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->downloadState_:I

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 4
    .line 5
    const/high16 v0, 0x400000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public setDuration(D)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->duration_:D

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    or-int/lit16 p1, p1, 0x2000

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setDurationStringLocalizationKey(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->durationStringLocalizationKey_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField3_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x8

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField3_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setDurationStringLocalizationKeyBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->durationStringLocalizationKey_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField3_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x8

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField3_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setEditingStyleFlags(I)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->editingStyleFlags_:I

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    const/high16 v0, 0x800000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public setElapsedTime(D)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->elapsedTime_:D

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x2

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setElapsedTimeTimestamp(D)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->elapsedTimeTimestamp_:D

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x8

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setEpisodeNumber(I)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->episodeNumber_:I

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    or-int/lit16 p1, p1, 0x400

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setEpisodeType(I)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->episodeType_:I

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 4
    .line 5
    or-int/lit16 p1, p1, 0x2000

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1, p2}, Lcom/google/protobuf/I$b;->setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public setFormatTierPreference(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatTierPreference;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 2

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 5
    .line 6
    const/high16 v1, 0x1000000

    .line 7
    .line 8
    or-int/2addr v0, v1

    .line 9
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatTierPreference;->getNumber()I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->formatTierPreference_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public setGenre(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->genre_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x4

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setGenreBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->genre_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x4

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setHasAlternativeFormats(Z)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->hasAlternativeFormats_:Z

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 4
    .line 5
    const/high16 v0, 0x10000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public setITunesStoreAlbumArtistIdentifier(J)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->iTunesStoreAlbumArtistIdentifier_:J

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField3_:I

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x4

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField3_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setITunesStoreAlbumIdentifier(J)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->iTunesStoreAlbumIdentifier_:J

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 4
    .line 5
    const/high16 p2, 0x80000

    .line 6
    .line 7
    or-int/2addr p1, p2

    .line 8
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public setITunesStoreArtistIdentifier(J)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->iTunesStoreArtistIdentifier_:J

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 4
    .line 5
    const/high16 p2, 0x40000

    .line 6
    .line 7
    or-int/2addr p1, p2

    .line 8
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public setITunesStoreIdentifier(J)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->iTunesStoreIdentifier_:J

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 4
    .line 5
    const/high16 p2, 0x10000

    .line 6
    .line 7
    or-int/2addr p1, p2

    .line 8
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public setITunesStoreSubscriptionIdentifier(J)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->iTunesStoreSubscriptionIdentifier_:J

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 4
    .line 5
    const/high16 p2, 0x20000

    .line 6
    .line 7
    or-int/2addr p1, p2

    .line 8
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public setInferredTimestamp(D)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->inferredTimestamp_:D

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x10

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setInfoAvailable(Z)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->infoAvailable_:Z

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    const/high16 v0, 0x80000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public setInternationalStandardRecordingCode(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->internationalStandardRecordingCode_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField3_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x20

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField3_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setInternationalStandardRecordingCodeBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->internationalStandardRecordingCode_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField3_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x20

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField3_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setIsAdvertisement(Z)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->isAdvertisement_:Z

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 4
    .line 5
    const/high16 v0, 0x8000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public setIsAlwaysLive(Z)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->isAlwaysLive_:Z

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x8

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setIsContainer(Z)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->isContainer_:Z

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x4

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setIsCurrentlyPlaying(Z)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->isCurrentlyPlaying_:Z

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    const/high16 v0, 0x2000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public setIsExplicitItem(Z)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->isExplicitItem_:Z

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    const v0, 0x8000

    .line 6
    .line 7
    .line 8
    or-int/2addr p1, v0

    .line 9
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 12
    .line 13
    .line 14
    return-object p0
.end method

.method public setIsInWishList(Z)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->isInWishList_:Z

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 4
    .line 5
    or-int/lit16 p1, p1, 0x1000

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setIsLiked(Z)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->isLiked_:Z

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 4
    .line 5
    or-int/lit16 p1, p1, 0x800

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setIsLoading(Z)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->isLoading_:Z

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 4
    .line 5
    or-int/lit16 p1, p1, 0x400

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setIsPlayable(Z)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->isPlayable_:Z

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x8

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setIsResolvableParticipant(Z)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->isResolvableParticipant_:Z

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField3_:I

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x10

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField3_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setIsSharable(Z)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->isSharable_:Z

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 4
    .line 5
    or-int/lit16 p1, p1, 0x400

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setIsSteerable(Z)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->isSteerable_:Z

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 4
    .line 5
    const/high16 v0, 0x40000000    # 2.0f

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public setIsStreamingContent(Z)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->isStreamingContent_:Z

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    const/high16 v0, 0x1000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public setLanguageOptionsAvailable(Z)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->languageOptionsAvailable_:Z

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    const/high16 v0, 0x100000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public setLegacyUniqueIdentifier(J)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->legacyUniqueIdentifier_:J

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 4
    .line 5
    or-int/lit16 p1, p1, 0x1000

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setLocalizedContentRating(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->localizedContentRating_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit16 p1, p1, 0x4000

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setLocalizedContentRatingBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->localizedContentRating_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit16 p1, p1, 0x4000

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setLocalizedDurationString(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->localizedDurationString_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 7
    .line 8
    const/high16 v0, 0x10000

    .line 9
    .line 10
    or-int/2addr p1, v0

    .line 11
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public setLocalizedDurationStringBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->localizedDurationString_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 7
    .line 8
    const/high16 v0, 0x10000

    .line 9
    .line 10
    or-int/2addr p1, v0

    .line 11
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public setLyricsAdamID(J)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->lyricsAdamID_:J

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField3_:I

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x2

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField3_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setLyricsAvailable(Z)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->lyricsAvailable_:Z

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    const/high16 v0, 0x400000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public setLyricsURL(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->lyricsURL_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x1

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setLyricsURLBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->lyricsURL_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x1

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setMediaSubType(I)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->mediaSubType_:I

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 4
    .line 5
    const/high16 v0, 0x8000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public setMediaType(I)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->mediaType_:I

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 4
    .line 5
    const/high16 v0, 0x4000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public setNowPlayingInfoData(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->nowPlayingInfoData_:Lcom/google/protobuf/h;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 7
    .line 8
    const/high16 v0, 0x10000000

    .line 9
    .line 10
    or-int/2addr p1, v0

    .line 11
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public setNumberOfSections(I)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->numberOfSections_:I

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    const/high16 v0, 0x200000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public setParticipantIdentifier(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->participantIdentifier_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 7
    .line 8
    const/high16 v0, 0x40000000    # 2.0f

    .line 9
    .line 10
    or-int/2addr p1, v0

    .line 11
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public setParticipantIdentifierBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->participantIdentifier_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 7
    .line 8
    const/high16 v0, 0x40000000    # 2.0f

    .line 9
    .line 10
    or-int/2addr p1, v0

    .line 11
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public setParticipantName(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->participantName_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 7
    .line 8
    const/high16 v0, 0x20000000

    .line 9
    .line 10
    or-int/2addr p1, v0

    .line 11
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public setParticipantNameBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->participantName_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 7
    .line 8
    const/high16 v0, 0x20000000

    .line 9
    .line 10
    or-int/2addr p1, v0

    .line 11
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public setPlayCount(I)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->playCount_:I

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    or-int/lit16 p1, p1, 0x1000

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setPlaybackProgress(F)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->playbackProgress_:F

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x10

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setPlaybackRate(F)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->playbackRate_:F

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x10

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setPlaylistTraits(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$PlaylistTrait;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 2

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 5
    .line 6
    const/high16 v1, 0x100000

    .line 7
    .line 8
    or-int/2addr v0, v1

    .line 9
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$PlaylistTrait;->getNumber()I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->playlistTraits_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public setPlaylistType(I)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->playlistType_:I

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    const/high16 v0, 0x10000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public setPreferredFormat(Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->preferredFormatBuilder_:Lcom/google/protobuf/C0;

    if-nez v0, :cond_0

    .line 8
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->preferredFormat_:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    goto :goto_0

    .line 9
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/google/protobuf/C0;->i(Lcom/google/protobuf/a;)V

    .line 10
    :goto_0
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    const/high16 v0, 0x200000

    or-int/2addr p1, v0

    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public setPreferredFormat(Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->preferredFormatBuilder_:Lcom/google/protobuf/C0;

    if-nez v0, :cond_0

    .line 2
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->preferredFormat_:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    goto :goto_0

    .line 4
    :cond_0
    invoke-virtual {v0, p1}, Lcom/google/protobuf/C0;->i(Lcom/google/protobuf/a;)V

    .line 5
    :goto_0
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    const/high16 v0, 0x200000

    or-int/2addr p1, v0

    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 6
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public setProfileIdentifier(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->profileIdentifier_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    const/high16 v0, 0x8000000

    .line 9
    .line 10
    or-int/2addr p1, v0

    .line 11
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public setProfileIdentifierBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->profileIdentifier_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    const/high16 v0, 0x8000000

    .line 9
    .line 10
    or-int/2addr p1, v0

    .line 11
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public setPurchaseInfoData(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->purchaseInfoData_:Lcom/google/protobuf/h;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 7
    .line 8
    const/high16 v0, 0x100000

    .line 9
    .line 10
    or-int/2addr p1, v0

    .line 11
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public setRadioStationIdentifier(J)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->radioStationIdentifier_:J

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 4
    .line 5
    or-int/lit16 p1, p1, 0x2000

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setRadioStationName(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->radioStationName_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 7
    .line 8
    or-int/lit16 p1, p1, 0x4000

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setRadioStationNameBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->radioStationName_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 7
    .line 8
    or-int/lit16 p1, p1, 0x4000

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setRadioStationString(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->radioStationString_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 7
    .line 8
    const v0, 0x8000

    .line 9
    .line 10
    .line 11
    or-int/2addr p1, v0

    .line 12
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 15
    .line 16
    .line 17
    return-object p0
.end method

.method public setRadioStationStringBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->radioStationString_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 7
    .line 8
    const v0, 0x8000

    .line 9
    .line 10
    .line 11
    or-int/2addr p1, v0

    .line 12
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 15
    .line 16
    .line 17
    return-object p0
.end method

.method public setRadioStationType(I)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->radioStationType_:I

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    const/high16 v0, 0x20000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public setReleaseDate(D)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->releaseDate_:D

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    or-int/lit16 p1, p1, 0x800

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1, p2, p3}, Lcom/google/protobuf/I$b;->setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public setReportingAdamID(J)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->reportingAdamID_:J

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField3_:I

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x1

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField3_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setSeasonNumber(I)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->seasonNumber_:I

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    or-int/lit16 p1, p1, 0x200

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setSeriesName(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->seriesName_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 7
    .line 8
    const/high16 v0, 0x2000000

    .line 9
    .line 10
    or-int/2addr p1, v0

    .line 11
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public setSeriesNameBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->seriesName_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 7
    .line 8
    const/high16 v0, 0x2000000

    .line 9
    .line 10
    or-int/2addr p1, v0

    .line 11
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public setServiceIdentifier(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->serviceIdentifier_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x20

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setServiceIdentifierBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->serviceIdentifier_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x20

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setSongTraits(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 2

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 5
    .line 6
    const/high16 v1, 0x40000

    .line 7
    .line 8
    or-int/2addr v0, v1

    .line 9
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField2_:I

    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;->getNumber()I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->songTraits_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public setStartTime(D)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->startTime_:D

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    const/high16 p2, 0x10000000

    .line 6
    .line 7
    or-int/2addr p1, p2

    .line 8
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public setSubtitle(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->subtitle_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x2

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setSubtitleBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->subtitle_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x2

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setTitle(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->title_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x1

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setTitleBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->title_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x1

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setTotalDiscCount(I)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->totalDiscCount_:I

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x40

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setTotalTrackCount(I)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->totalTrackCount_:I

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 4
    .line 5
    or-int/lit16 p1, p1, 0x80

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setTrackArtistName(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->trackArtistName_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x40

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setTrackArtistNameBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->trackArtistName_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x40

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setTrackNumber(I)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->trackNumber_:I

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 4
    .line 5
    or-int/lit16 p1, p1, 0x100

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final setUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->setUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->setUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public setUserInfoData(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->userInfoData_:Lcom/google/protobuf/h;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 7
    .line 8
    const/high16 v0, 0x20000000

    .line 9
    .line 10
    or-int/2addr p1, v0

    .line 11
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->bitField1_:I

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method
