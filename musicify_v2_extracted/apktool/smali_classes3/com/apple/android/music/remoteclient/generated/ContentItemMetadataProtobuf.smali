.class public final Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;
.super Lcom/google/protobuf/I;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobufOrBuilder;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;,
        Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$SongTrait;,
        Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AlbumTrait;,
        Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$PlaylistTrait;,
        Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;,
        Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatTierPreference;
    }
.end annotation


# static fields
.field public static final ACTIVEFORMATJUSTIFICATION_FIELD_NUMBER:I = 0x5e

.field public static final ACTIVEFORMAT_FIELD_NUMBER:I = 0x5d

.field public static final ALBUMARTISTNAME_FIELD_NUMBER:I = 0x8

.field public static final ALBUMNAME_FIELD_NUMBER:I = 0x6

.field public static final ALBUMTRAITS_FIELD_NUMBER:I = 0x5a

.field public static final ALBUMYEAR_FIELD_NUMBER:I = 0x58

.field public static final ALTERNATIVEFORMATS_FIELD_NUMBER:I = 0x61

.field public static final APPMETRICSDATA_FIELD_NUMBER:I = 0x3e

.field public static final ARTWORKAVAILABLE_FIELD_NUMBER:I = 0x13

.field public static final ARTWORKDATAHEIGHTDEPRECATED_FIELD_NUMBER:I = 0x4e

.field public static final ARTWORKDATAWIDTHDEPRECATED_FIELD_NUMBER:I = 0x4d

.field public static final ARTWORKFILEURL_FIELD_NUMBER:I = 0x55

.field public static final ARTWORKIDENTIFIER_FIELD_NUMBER:I = 0x50

.field public static final ARTWORKMIMETYPE_FIELD_NUMBER:I = 0x1f

.field public static final ARTWORKURLTEMPLATESDATA_FIELD_NUMBER:I = 0x52

.field public static final ARTWORKURL_FIELD_NUMBER:I = 0x46

.field public static final ASSETURLSTRING_FIELD_NUMBER:I = 0x20

.field public static final AUDIOROUTE_FIELD_NUMBER:I = 0x60

.field public static final BRANDIDENTIFIER_FIELD_NUMBER:I = 0x56

.field public static final CHAPTERCOUNT_FIELD_NUMBER:I = 0x28

.field public static final CLASSICALWORK_FIELD_NUMBER:I = 0x66

.field public static final COLLECTIONIDENTIFIER_FIELD_NUMBER:I = 0x1c

.field public static final COLLECTIONINFODATA_FIELD_NUMBER:I = 0x49

.field public static final COMPOSER_FIELD_NUMBER:I = 0x21

.field public static final CONTENTIDENTIFIER_FIELD_NUMBER:I = 0x2c

.field public static final CURRENTPLAYBACKDATEDATA_FIELD_NUMBER:I = 0x4f

.field public static final DEFAULTPLAYBACKRATE_FIELD_NUMBER:I = 0x3b

.field private static final DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

.field public static final DEVICESPECIFICUSERINFODATA_FIELD_NUMBER:I = 0x48

.field public static final DIRECTORNAME_FIELD_NUMBER:I = 0x9

.field public static final DISCNUMBER_FIELD_NUMBER:I = 0x22

.field public static final DOWNLOADPROGRESS_FIELD_NUMBER:I = 0x3d

.field public static final DOWNLOADSTATE_FIELD_NUMBER:I = 0x3c

.field public static final DURATIONSTRINGLOCALIZATIONKEY_FIELD_NUMBER:I = 0x6a

.field public static final DURATION_FIELD_NUMBER:I = 0xe

.field public static final EDITINGSTYLEFLAGS_FIELD_NUMBER:I = 0x19

.field public static final ELAPSEDTIMETIMESTAMP_FIELD_NUMBER:I = 0x4a

.field public static final ELAPSEDTIME_FIELD_NUMBER:I = 0x23

.field public static final EPISODENUMBER_FIELD_NUMBER:I = 0xb

.field public static final EPISODETYPE_FIELD_NUMBER:I = 0x54

.field public static final FORMATTIERPREFERENCE_FIELD_NUMBER:I = 0x5f

.field public static final GENRE_FIELD_NUMBER:I = 0x24

.field public static final HASALTERNATIVEFORMATS_FIELD_NUMBER:I = 0x63

.field public static final INFERREDTIMESTAMP_FIELD_NUMBER:I = 0x4b

.field public static final INFOAVAILABLE_FIELD_NUMBER:I = 0x15

.field public static final INTERNATIONALSTANDARDRECORDINGCODE_FIELD_NUMBER:I = 0x6c

.field public static final ISADVERTISEMENT_FIELD_NUMBER:I = 0x62

.field public static final ISALWAYSLIVE_FIELD_NUMBER:I = 0x25

.field public static final ISCONTAINER_FIELD_NUMBER:I = 0x3

.field public static final ISCURRENTLYPLAYING_FIELD_NUMBER:I = 0x1b

.field public static final ISEXPLICITITEM_FIELD_NUMBER:I = 0x10

.field public static final ISINWISHLIST_FIELD_NUMBER:I = 0x31

.field public static final ISLIKED_FIELD_NUMBER:I = 0x30

.field public static final ISLOADING_FIELD_NUMBER:I = 0x51

.field public static final ISPLAYABLE_FIELD_NUMBER:I = 0x4

.field public static final ISRESOLVABLEPARTICIPANT_FIELD_NUMBER:I = 0x6b

.field public static final ISSHARABLE_FIELD_NUMBER:I = 0x2e

.field public static final ISSTEERABLE_FIELD_NUMBER:I = 0x45

.field public static final ISSTREAMINGCONTENT_FIELD_NUMBER:I = 0x1a

.field public static final ITUNESSTOREALBUMARTISTIDENTIFIER_FIELD_NUMBER:I = 0x69

.field public static final ITUNESSTOREALBUMIDENTIFIER_FIELD_NUMBER:I = 0x39

.field public static final ITUNESSTOREARTISTIDENTIFIER_FIELD_NUMBER:I = 0x38

.field public static final ITUNESSTOREIDENTIFIER_FIELD_NUMBER:I = 0x36

.field public static final ITUNESSTORESUBSCRIPTIONIDENTIFIER_FIELD_NUMBER:I = 0x37

.field public static final LANGUAGEOPTIONSAVAILABLE_FIELD_NUMBER:I = 0x16

.field public static final LEGACYUNIQUEIDENTIFIER_FIELD_NUMBER:I = 0x53

.field public static final LOCALIZEDCONTENTRATING_FIELD_NUMBER:I = 0xf

.field public static final LOCALIZEDDURATIONSTRING_FIELD_NUMBER:I = 0x57

.field public static final LYRICSADAMID_FIELD_NUMBER:I = 0x68

.field public static final LYRICSAVAILABLE_FIELD_NUMBER:I = 0x18

.field public static final LYRICSURL_FIELD_NUMBER:I = 0x47

.field public static final MEDIASUBTYPE_FIELD_NUMBER:I = 0x41

.field public static final MEDIATYPE_FIELD_NUMBER:I = 0x40

.field public static final NOWPLAYINGINFODATA_FIELD_NUMBER:I = 0x43

.field public static final NUMBEROFSECTIONS_FIELD_NUMBER:I = 0x17

.field public static final PARSER:Lcom/google/protobuf/s0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/s0<",
            "Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;",
            ">;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final PARTICIPANTIDENTIFIER_FIELD_NUMBER:I = 0x65

.field public static final PARTICIPANTNAME_FIELD_NUMBER:I = 0x64

.field public static final PLAYBACKPROGRESS_FIELD_NUMBER:I = 0x5

.field public static final PLAYBACKRATE_FIELD_NUMBER:I = 0x27

.field public static final PLAYCOUNT_FIELD_NUMBER:I = 0xd

.field public static final PLAYLISTTRAITS_FIELD_NUMBER:I = 0x5b

.field public static final PLAYLISTTYPE_FIELD_NUMBER:I = 0x11

.field public static final PREFERREDFORMAT_FIELD_NUMBER:I = 0x5c

.field public static final PROFILEIDENTIFIER_FIELD_NUMBER:I = 0x1d

.field public static final PURCHASEINFODATA_FIELD_NUMBER:I = 0x3a

.field public static final RADIOSTATIONIDENTIFIER_FIELD_NUMBER:I = 0x32

.field public static final RADIOSTATIONNAME_FIELD_NUMBER:I = 0x34

.field public static final RADIOSTATIONSTRING_FIELD_NUMBER:I = 0x35

.field public static final RADIOSTATIONTYPE_FIELD_NUMBER:I = 0x12

.field public static final RELEASEDATE_FIELD_NUMBER:I = 0xc

.field public static final REPORTINGADAMID_FIELD_NUMBER:I = 0x67

.field public static final SEASONNUMBER_FIELD_NUMBER:I = 0xa

.field public static final SERIESNAME_FIELD_NUMBER:I = 0x3f

.field public static final SERVICEIDENTIFIER_FIELD_NUMBER:I = 0x4c

.field public static final SONGTRAITS_FIELD_NUMBER:I = 0x59

.field public static final STARTTIME_FIELD_NUMBER:I = 0x1e

.field public static final SUBTITLE_FIELD_NUMBER:I = 0x2

.field public static final TITLE_FIELD_NUMBER:I = 0x1

.field public static final TOTALDISCCOUNT_FIELD_NUMBER:I = 0x29

.field public static final TOTALTRACKCOUNT_FIELD_NUMBER:I = 0x2a

.field public static final TRACKARTISTNAME_FIELD_NUMBER:I = 0x7

.field public static final TRACKNUMBER_FIELD_NUMBER:I = 0x2b

.field public static final USERINFODATA_FIELD_NUMBER:I = 0x44

.field private static final serialVersionUID:J


# instance fields
.field private activeFormatJustification_:I

.field private activeFormat_:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

.field private volatile albumArtistName_:Ljava/lang/Object;

.field private volatile albumName_:Ljava/lang/Object;

.field private albumTraits_:I

.field private volatile albumYear_:Ljava/lang/Object;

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

.field private volatile artworkFileURL_:Ljava/lang/Object;

.field private volatile artworkIdentifier_:Ljava/lang/Object;

.field private volatile artworkMIMEType_:Ljava/lang/Object;

.field private artworkURLTemplatesData_:Lcom/google/protobuf/h;

.field private volatile artworkURL_:Ljava/lang/Object;

.field private volatile assetURLString_:Ljava/lang/Object;

.field private audioRoute_:Lcom/apple/android/music/remoteclient/generated/AudioRouteProtobuf;

.field private bitField0_:I

.field private bitField1_:I

.field private bitField2_:I

.field private bitField3_:I

.field private volatile brandIdentifier_:Ljava/lang/Object;

.field private chapterCount_:I

.field private volatile classicalWork_:Ljava/lang/Object;

.field private volatile collectionIdentifier_:Ljava/lang/Object;

.field private collectionInfoData_:Lcom/google/protobuf/h;

.field private volatile composer_:Ljava/lang/Object;

.field private volatile contentIdentifier_:Ljava/lang/Object;

.field private currentPlaybackDateData_:Lcom/google/protobuf/h;

.field private defaultPlaybackRate_:F

.field private deviceSpecificUserInfoData_:Lcom/google/protobuf/h;

.field private volatile directorName_:Ljava/lang/Object;

.field private discNumber_:I

.field private downloadProgress_:F

.field private downloadState_:I

.field private volatile durationStringLocalizationKey_:Ljava/lang/Object;

.field private duration_:D

.field private editingStyleFlags_:I

.field private elapsedTimeTimestamp_:D

.field private elapsedTime_:D

.field private episodeNumber_:I

.field private episodeType_:I

.field private formatTierPreference_:I

.field private volatile genre_:Ljava/lang/Object;

.field private hasAlternativeFormats_:Z

.field private iTunesStoreAlbumArtistIdentifier_:J

.field private iTunesStoreAlbumIdentifier_:J

.field private iTunesStoreArtistIdentifier_:J

.field private iTunesStoreIdentifier_:J

.field private iTunesStoreSubscriptionIdentifier_:J

.field private inferredTimestamp_:D

.field private infoAvailable_:Z

.field private volatile internationalStandardRecordingCode_:Ljava/lang/Object;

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

.field private volatile localizedContentRating_:Ljava/lang/Object;

.field private volatile localizedDurationString_:Ljava/lang/Object;

.field private lyricsAdamID_:J

.field private lyricsAvailable_:Z

.field private volatile lyricsURL_:Ljava/lang/Object;

.field private mediaSubType_:I

.field private mediaType_:I

.field private memoizedIsInitialized:B

.field private nowPlayingInfoData_:Lcom/google/protobuf/h;

.field private numberOfSections_:I

.field private volatile participantIdentifier_:Ljava/lang/Object;

.field private volatile participantName_:Ljava/lang/Object;

.field private playCount_:I

.field private playbackProgress_:F

.field private playbackRate_:F

.field private playlistTraits_:I

.field private playlistType_:I

.field private preferredFormat_:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

.field private volatile profileIdentifier_:Ljava/lang/Object;

.field private purchaseInfoData_:Lcom/google/protobuf/h;

.field private radioStationIdentifier_:J

.field private volatile radioStationName_:Ljava/lang/Object;

.field private volatile radioStationString_:Ljava/lang/Object;

.field private radioStationType_:I

.field private releaseDate_:D

.field private reportingAdamID_:J

.field private seasonNumber_:I

.field private volatile seriesName_:Ljava/lang/Object;

.field private volatile serviceIdentifier_:Ljava/lang/Object;

.field private songTraits_:I

.field private startTime_:D

.field private volatile subtitle_:Ljava/lang/Object;

.field private volatile title_:Ljava/lang/Object;

.field private totalDiscCount_:I

.field private totalTrackCount_:I

.field private volatile trackArtistName_:Ljava/lang/Object;

.field private trackNumber_:I

.field private userInfoData_:Lcom/google/protobuf/h;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    .line 7
    .line 8
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$1;

    .line 9
    .line 10
    invoke-direct {v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$1;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 14
    .line 15
    return-void
.end method

.method private constructor <init>()V
    .locals 8

    .line 102
    invoke-direct {p0}, Lcom/google/protobuf/I;-><init>()V

    .line 103
    const-string v0, ""

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->title_:Ljava/lang/Object;

    .line 104
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->subtitle_:Ljava/lang/Object;

    const/4 v1, 0x0

    .line 105
    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->isContainer_:Z

    .line 106
    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->isPlayable_:Z

    const/4 v2, 0x0

    .line 107
    iput v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->playbackProgress_:F

    .line 108
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->albumName_:Ljava/lang/Object;

    .line 109
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->trackArtistName_:Ljava/lang/Object;

    .line 110
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->albumArtistName_:Ljava/lang/Object;

    .line 111
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->directorName_:Ljava/lang/Object;

    .line 112
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->seasonNumber_:I

    .line 113
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->episodeNumber_:I

    const-wide/16 v3, 0x0

    .line 114
    iput-wide v3, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->releaseDate_:D

    .line 115
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->playCount_:I

    .line 116
    iput-wide v3, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->duration_:D

    .line 117
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->localizedContentRating_:Ljava/lang/Object;

    .line 118
    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->isExplicitItem_:Z

    .line 119
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->playlistType_:I

    .line 120
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->radioStationType_:I

    .line 121
    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->artworkAvailable_:Z

    .line 122
    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->infoAvailable_:Z

    .line 123
    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->languageOptionsAvailable_:Z

    .line 124
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->numberOfSections_:I

    .line 125
    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->lyricsAvailable_:Z

    .line 126
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->editingStyleFlags_:I

    .line 127
    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->isStreamingContent_:Z

    .line 128
    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->isCurrentlyPlaying_:Z

    .line 129
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->collectionIdentifier_:Ljava/lang/Object;

    .line 130
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->profileIdentifier_:Ljava/lang/Object;

    .line 131
    iput-wide v3, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->startTime_:D

    .line 132
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->artworkMIMEType_:Ljava/lang/Object;

    .line 133
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->assetURLString_:Ljava/lang/Object;

    .line 134
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->composer_:Ljava/lang/Object;

    .line 135
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->discNumber_:I

    .line 136
    iput-wide v3, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->elapsedTime_:D

    .line 137
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->genre_:Ljava/lang/Object;

    .line 138
    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->isAlwaysLive_:Z

    .line 139
    iput v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->playbackRate_:F

    .line 140
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->chapterCount_:I

    .line 141
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->totalDiscCount_:I

    .line 142
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->totalTrackCount_:I

    .line 143
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->trackNumber_:I

    .line 144
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->contentIdentifier_:Ljava/lang/Object;

    .line 145
    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->isSharable_:Z

    .line 146
    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->isLiked_:Z

    .line 147
    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->isInWishList_:Z

    const-wide/16 v5, 0x0

    .line 148
    iput-wide v5, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->radioStationIdentifier_:J

    .line 149
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->radioStationName_:Ljava/lang/Object;

    .line 150
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->radioStationString_:Ljava/lang/Object;

    .line 151
    iput-wide v5, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->iTunesStoreIdentifier_:J

    .line 152
    iput-wide v5, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->iTunesStoreSubscriptionIdentifier_:J

    .line 153
    iput-wide v5, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->iTunesStoreArtistIdentifier_:J

    .line 154
    iput-wide v5, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->iTunesStoreAlbumIdentifier_:J

    .line 155
    sget-object v7, Lcom/google/protobuf/h;->b:Lcom/google/protobuf/h$h;

    iput-object v7, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->purchaseInfoData_:Lcom/google/protobuf/h;

    .line 156
    iput v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->defaultPlaybackRate_:F

    .line 157
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->downloadState_:I

    .line 158
    iput v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->downloadProgress_:F

    .line 159
    iput-object v7, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->appMetricsData_:Lcom/google/protobuf/h;

    .line 160
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->seriesName_:Ljava/lang/Object;

    .line 161
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->mediaType_:I

    .line 162
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->mediaSubType_:I

    .line 163
    iput-object v7, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->nowPlayingInfoData_:Lcom/google/protobuf/h;

    .line 164
    iput-object v7, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->userInfoData_:Lcom/google/protobuf/h;

    .line 165
    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->isSteerable_:Z

    .line 166
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->artworkURL_:Ljava/lang/Object;

    .line 167
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->lyricsURL_:Ljava/lang/Object;

    .line 168
    iput-object v7, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->deviceSpecificUserInfoData_:Lcom/google/protobuf/h;

    .line 169
    iput-object v7, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->collectionInfoData_:Lcom/google/protobuf/h;

    .line 170
    iput-wide v3, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->elapsedTimeTimestamp_:D

    .line 171
    iput-wide v3, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->inferredTimestamp_:D

    .line 172
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->serviceIdentifier_:Ljava/lang/Object;

    .line 173
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->artworkDataWidthDeprecated_:I

    .line 174
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->artworkDataHeightDeprecated_:I

    .line 175
    iput-object v7, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->currentPlaybackDateData_:Lcom/google/protobuf/h;

    .line 176
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->artworkIdentifier_:Ljava/lang/Object;

    .line 177
    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->isLoading_:Z

    .line 178
    iput-object v7, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->artworkURLTemplatesData_:Lcom/google/protobuf/h;

    .line 179
    iput-wide v5, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->legacyUniqueIdentifier_:J

    .line 180
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->episodeType_:I

    .line 181
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->artworkFileURL_:Ljava/lang/Object;

    .line 182
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->brandIdentifier_:Ljava/lang/Object;

    .line 183
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->localizedDurationString_:Ljava/lang/Object;

    .line 184
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->albumYear_:Ljava/lang/Object;

    .line 185
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->songTraits_:I

    .line 186
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->albumTraits_:I

    .line 187
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->playlistTraits_:I

    .line 188
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->activeFormatJustification_:I

    const/4 v2, 0x1

    .line 189
    iput v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->formatTierPreference_:I

    .line 190
    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->isAdvertisement_:Z

    .line 191
    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasAlternativeFormats_:Z

    .line 192
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->participantName_:Ljava/lang/Object;

    .line 193
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->participantIdentifier_:Ljava/lang/Object;

    .line 194
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->classicalWork_:Ljava/lang/Object;

    .line 195
    iput-wide v5, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->reportingAdamID_:J

    .line 196
    iput-wide v5, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->lyricsAdamID_:J

    .line 197
    iput-wide v5, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->iTunesStoreAlbumArtistIdentifier_:J

    .line 198
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->durationStringLocalizationKey_:Ljava/lang/Object;

    .line 199
    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->isResolvableParticipant_:Z

    .line 200
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->internationalStandardRecordingCode_:Ljava/lang/Object;

    const/4 v3, -0x1

    .line 201
    iput-byte v3, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->memoizedIsInitialized:B

    .line 202
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->title_:Ljava/lang/Object;

    .line 203
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->subtitle_:Ljava/lang/Object;

    .line 204
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->albumName_:Ljava/lang/Object;

    .line 205
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->trackArtistName_:Ljava/lang/Object;

    .line 206
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->albumArtistName_:Ljava/lang/Object;

    .line 207
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->directorName_:Ljava/lang/Object;

    .line 208
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->localizedContentRating_:Ljava/lang/Object;

    .line 209
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->collectionIdentifier_:Ljava/lang/Object;

    .line 210
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->profileIdentifier_:Ljava/lang/Object;

    .line 211
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->artworkMIMEType_:Ljava/lang/Object;

    .line 212
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->assetURLString_:Ljava/lang/Object;

    .line 213
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->composer_:Ljava/lang/Object;

    .line 214
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->genre_:Ljava/lang/Object;

    .line 215
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->contentIdentifier_:Ljava/lang/Object;

    .line 216
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->radioStationName_:Ljava/lang/Object;

    .line 217
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->radioStationString_:Ljava/lang/Object;

    .line 218
    iput-object v7, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->purchaseInfoData_:Lcom/google/protobuf/h;

    .line 219
    iput-object v7, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->appMetricsData_:Lcom/google/protobuf/h;

    .line 220
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->seriesName_:Ljava/lang/Object;

    .line 221
    iput-object v7, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->nowPlayingInfoData_:Lcom/google/protobuf/h;

    .line 222
    iput-object v7, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->userInfoData_:Lcom/google/protobuf/h;

    .line 223
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->artworkURL_:Ljava/lang/Object;

    .line 224
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->lyricsURL_:Ljava/lang/Object;

    .line 225
    iput-object v7, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->deviceSpecificUserInfoData_:Lcom/google/protobuf/h;

    .line 226
    iput-object v7, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->collectionInfoData_:Lcom/google/protobuf/h;

    .line 227
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->serviceIdentifier_:Ljava/lang/Object;

    .line 228
    iput-object v7, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->currentPlaybackDateData_:Lcom/google/protobuf/h;

    .line 229
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->artworkIdentifier_:Ljava/lang/Object;

    .line 230
    iput-object v7, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->artworkURLTemplatesData_:Lcom/google/protobuf/h;

    .line 231
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->artworkFileURL_:Ljava/lang/Object;

    .line 232
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->brandIdentifier_:Ljava/lang/Object;

    .line 233
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->localizedDurationString_:Ljava/lang/Object;

    .line 234
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->albumYear_:Ljava/lang/Object;

    .line 235
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->songTraits_:I

    .line 236
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->albumTraits_:I

    .line 237
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->playlistTraits_:I

    .line 238
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->activeFormatJustification_:I

    .line 239
    iput v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->formatTierPreference_:I

    .line 240
    sget-object v1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->alternativeFormats_:Ljava/util/List;

    .line 241
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->participantName_:Ljava/lang/Object;

    .line 242
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->participantIdentifier_:Ljava/lang/Object;

    .line 243
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->classicalWork_:Ljava/lang/Object;

    .line 244
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->durationStringLocalizationKey_:Ljava/lang/Object;

    .line 245
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->internationalStandardRecordingCode_:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;-><init>(Lcom/google/protobuf/I$b;)V

    return-void
.end method

.method private constructor <init>(Lcom/google/protobuf/I$b;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/protobuf/I$b<",
            "*>;)V"
        }
    .end annotation

    .line 2
    invoke-direct {p0, p1}, Lcom/google/protobuf/I;-><init>(Lcom/google/protobuf/I$b;)V

    .line 3
    const-string p1, ""

    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->title_:Ljava/lang/Object;

    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->subtitle_:Ljava/lang/Object;

    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->isContainer_:Z

    .line 6
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->isPlayable_:Z

    const/4 v1, 0x0

    .line 7
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->playbackProgress_:F

    .line 8
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->albumName_:Ljava/lang/Object;

    .line 9
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->trackArtistName_:Ljava/lang/Object;

    .line 10
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->albumArtistName_:Ljava/lang/Object;

    .line 11
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->directorName_:Ljava/lang/Object;

    .line 12
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->seasonNumber_:I

    .line 13
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->episodeNumber_:I

    const-wide/16 v2, 0x0

    .line 14
    iput-wide v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->releaseDate_:D

    .line 15
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->playCount_:I

    .line 16
    iput-wide v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->duration_:D

    .line 17
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->localizedContentRating_:Ljava/lang/Object;

    .line 18
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->isExplicitItem_:Z

    .line 19
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->playlistType_:I

    .line 20
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->radioStationType_:I

    .line 21
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->artworkAvailable_:Z

    .line 22
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->infoAvailable_:Z

    .line 23
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->languageOptionsAvailable_:Z

    .line 24
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->numberOfSections_:I

    .line 25
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->lyricsAvailable_:Z

    .line 26
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->editingStyleFlags_:I

    .line 27
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->isStreamingContent_:Z

    .line 28
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->isCurrentlyPlaying_:Z

    .line 29
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->collectionIdentifier_:Ljava/lang/Object;

    .line 30
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->profileIdentifier_:Ljava/lang/Object;

    .line 31
    iput-wide v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->startTime_:D

    .line 32
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->artworkMIMEType_:Ljava/lang/Object;

    .line 33
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->assetURLString_:Ljava/lang/Object;

    .line 34
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->composer_:Ljava/lang/Object;

    .line 35
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->discNumber_:I

    .line 36
    iput-wide v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->elapsedTime_:D

    .line 37
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->genre_:Ljava/lang/Object;

    .line 38
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->isAlwaysLive_:Z

    .line 39
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->playbackRate_:F

    .line 40
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->chapterCount_:I

    .line 41
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->totalDiscCount_:I

    .line 42
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->totalTrackCount_:I

    .line 43
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->trackNumber_:I

    .line 44
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->contentIdentifier_:Ljava/lang/Object;

    .line 45
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->isSharable_:Z

    .line 46
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->isLiked_:Z

    .line 47
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->isInWishList_:Z

    const-wide/16 v4, 0x0

    .line 48
    iput-wide v4, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->radioStationIdentifier_:J

    .line 49
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->radioStationName_:Ljava/lang/Object;

    .line 50
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->radioStationString_:Ljava/lang/Object;

    .line 51
    iput-wide v4, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->iTunesStoreIdentifier_:J

    .line 52
    iput-wide v4, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->iTunesStoreSubscriptionIdentifier_:J

    .line 53
    iput-wide v4, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->iTunesStoreArtistIdentifier_:J

    .line 54
    iput-wide v4, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->iTunesStoreAlbumIdentifier_:J

    .line 55
    sget-object v6, Lcom/google/protobuf/h;->b:Lcom/google/protobuf/h$h;

    iput-object v6, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->purchaseInfoData_:Lcom/google/protobuf/h;

    .line 56
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->defaultPlaybackRate_:F

    .line 57
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->downloadState_:I

    .line 58
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->downloadProgress_:F

    .line 59
    iput-object v6, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->appMetricsData_:Lcom/google/protobuf/h;

    .line 60
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->seriesName_:Ljava/lang/Object;

    .line 61
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->mediaType_:I

    .line 62
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->mediaSubType_:I

    .line 63
    iput-object v6, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->nowPlayingInfoData_:Lcom/google/protobuf/h;

    .line 64
    iput-object v6, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->userInfoData_:Lcom/google/protobuf/h;

    .line 65
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->isSteerable_:Z

    .line 66
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->artworkURL_:Ljava/lang/Object;

    .line 67
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->lyricsURL_:Ljava/lang/Object;

    .line 68
    iput-object v6, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->deviceSpecificUserInfoData_:Lcom/google/protobuf/h;

    .line 69
    iput-object v6, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->collectionInfoData_:Lcom/google/protobuf/h;

    .line 70
    iput-wide v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->elapsedTimeTimestamp_:D

    .line 71
    iput-wide v2, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->inferredTimestamp_:D

    .line 72
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->serviceIdentifier_:Ljava/lang/Object;

    .line 73
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->artworkDataWidthDeprecated_:I

    .line 74
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->artworkDataHeightDeprecated_:I

    .line 75
    iput-object v6, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->currentPlaybackDateData_:Lcom/google/protobuf/h;

    .line 76
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->artworkIdentifier_:Ljava/lang/Object;

    .line 77
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->isLoading_:Z

    .line 78
    iput-object v6, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->artworkURLTemplatesData_:Lcom/google/protobuf/h;

    .line 79
    iput-wide v4, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->legacyUniqueIdentifier_:J

    .line 80
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->episodeType_:I

    .line 81
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->artworkFileURL_:Ljava/lang/Object;

    .line 82
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->brandIdentifier_:Ljava/lang/Object;

    .line 83
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->localizedDurationString_:Ljava/lang/Object;

    .line 84
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->albumYear_:Ljava/lang/Object;

    .line 85
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->songTraits_:I

    .line 86
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->albumTraits_:I

    .line 87
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->playlistTraits_:I

    .line 88
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->activeFormatJustification_:I

    const/4 v1, 0x1

    .line 89
    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->formatTierPreference_:I

    .line 90
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->isAdvertisement_:Z

    .line 91
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasAlternativeFormats_:Z

    .line 92
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->participantName_:Ljava/lang/Object;

    .line 93
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->participantIdentifier_:Ljava/lang/Object;

    .line 94
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->classicalWork_:Ljava/lang/Object;

    .line 95
    iput-wide v4, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->reportingAdamID_:J

    .line 96
    iput-wide v4, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->lyricsAdamID_:J

    .line 97
    iput-wide v4, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->iTunesStoreAlbumArtistIdentifier_:J

    .line 98
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->durationStringLocalizationKey_:Ljava/lang/Object;

    .line 99
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->isResolvableParticipant_:Z

    .line 100
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->internationalStandardRecordingCode_:Ljava/lang/Object;

    const/4 p1, -0x1

    .line 101
    iput-byte p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->memoizedIsInitialized:B

    return-void
.end method

.method public static bridge synthetic A(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->participantName_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic A0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->formatTierPreference_:I

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic A1(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->seriesName_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic B(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->profileIdentifier_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic B0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->genre_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic B1(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->serviceIdentifier_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic C(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->radioStationName_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic C0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasAlternativeFormats_:Z

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic C1(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->songTraits_:I

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic D(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->radioStationString_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic D0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->iTunesStoreAlbumArtistIdentifier_:J

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic D1(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;D)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->startTime_:D

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic E(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->seriesName_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic E0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->iTunesStoreAlbumIdentifier_:J

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic E1(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->subtitle_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic F(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->serviceIdentifier_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic F0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->iTunesStoreArtistIdentifier_:J

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic F1(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->title_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic G(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->subtitle_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic G0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->iTunesStoreIdentifier_:J

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic G1(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->totalDiscCount_:I

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic H(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->title_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic H0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->iTunesStoreSubscriptionIdentifier_:J

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic H1(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->totalTrackCount_:I

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic I(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->trackArtistName_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic I0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;D)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->inferredTimestamp_:D

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic I1(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->trackArtistName_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic J(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->activeFormatJustification_:I

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic J0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->infoAvailable_:Z

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic J1(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->trackNumber_:I

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic K(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->activeFormat_:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic K0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->internationalStandardRecordingCode_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic K1(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Lcom/google/protobuf/h;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->userInfoData_:Lcom/google/protobuf/h;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic L(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->albumArtistName_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic L0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->isAdvertisement_:Z

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic M(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->albumName_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic M0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->isAlwaysLive_:Z

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic N(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->albumTraits_:I

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic N0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->isContainer_:Z

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic O(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->albumYear_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic O0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->isCurrentlyPlaying_:Z

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic P(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Ljava/util/List;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->alternativeFormats_:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic P0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->isExplicitItem_:Z

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic Q(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Lcom/google/protobuf/h;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->appMetricsData_:Lcom/google/protobuf/h;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic Q0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->isInWishList_:Z

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic R(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->artworkAvailable_:Z

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic R0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->isLiked_:Z

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic S(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->artworkDataHeightDeprecated_:I

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic S0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->isLoading_:Z

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic T(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->artworkDataWidthDeprecated_:I

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic T0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->isPlayable_:Z

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic U(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->artworkFileURL_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic U0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->isResolvableParticipant_:Z

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic V(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->artworkIdentifier_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic V0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->isSharable_:Z

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic W(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->artworkMIMEType_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic W0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->isSteerable_:Z

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic X(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Lcom/google/protobuf/h;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->artworkURLTemplatesData_:Lcom/google/protobuf/h;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic X0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->isStreamingContent_:Z

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic Y(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->artworkURL_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic Y0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->languageOptionsAvailable_:Z

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic Z(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->assetURLString_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic Z0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->legacyUniqueIdentifier_:J

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic a(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->albumArtistName_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic a0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Lcom/apple/android/music/remoteclient/generated/AudioRouteProtobuf;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->audioRoute_:Lcom/apple/android/music/remoteclient/generated/AudioRouteProtobuf;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic a1(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->localizedContentRating_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static synthetic access$000()Z
    .locals 1

    .line 1
    sget-boolean v0, Lcom/google/protobuf/I;->alwaysUseFieldBuilders:Z

    .line 2
    .line 3
    return v0
.end method

.method public static synthetic access$100()Z
    .locals 1

    .line 1
    sget-boolean v0, Lcom/google/protobuf/I;->alwaysUseFieldBuilders:Z

    .line 2
    .line 3
    return v0
.end method

.method public static bridge synthetic b(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->albumName_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic b0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField0_:I

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic b1(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->localizedDurationString_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic c(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->albumYear_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic c0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField1_:I

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic c1(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->lyricsAdamID_:J

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic d(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->alternativeFormats_:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic d0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField2_:I

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic d1(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->lyricsAvailable_:Z

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic e(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->artworkFileURL_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic e0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField3_:I

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic e1(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->lyricsURL_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic f(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->artworkIdentifier_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic f0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->brandIdentifier_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic f1(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->mediaSubType_:I

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic g(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->artworkMIMEType_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic g0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->chapterCount_:I

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic g1(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->mediaType_:I

    .line 2
    .line 3
    return-void
.end method

.method public static getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final getDescriptor()Lcom/google/protobuf/q$b;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/MRContentItemProto;->internal_static_ContentItemMetadataProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    return-object v0
.end method

.method public static bridge synthetic h(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->artworkURL_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic h0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->classicalWork_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic h1(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Lcom/google/protobuf/h;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->nowPlayingInfoData_:Lcom/google/protobuf/h;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic i(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->assetURLString_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic i0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->collectionIdentifier_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic i1(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->numberOfSections_:I

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic j(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField0_:I

    .line 2
    .line 3
    return p0
.end method

.method public static bridge synthetic j0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Lcom/google/protobuf/h;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->collectionInfoData_:Lcom/google/protobuf/h;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic j1(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->participantIdentifier_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic k(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField1_:I

    .line 2
    .line 3
    return p0
.end method

.method public static bridge synthetic k0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->composer_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic k1(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->participantName_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic l(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField2_:I

    .line 2
    .line 3
    return p0
.end method

.method public static bridge synthetic l0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->contentIdentifier_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic l1(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->playCount_:I

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic m(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField3_:I

    .line 2
    .line 3
    return p0
.end method

.method public static bridge synthetic m0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Lcom/google/protobuf/h;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->currentPlaybackDateData_:Lcom/google/protobuf/h;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic m1(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->playbackProgress_:F

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic n(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->brandIdentifier_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic n0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->defaultPlaybackRate_:F

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic n1(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->playbackRate_:F

    .line 2
    .line 3
    return-void
.end method

.method public static newBuilder()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->toBuilder()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    move-result-object v0

    return-object v0
.end method

.method public static newBuilder(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 2
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->toBuilder()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    move-result-object v0

    invoke-virtual {v0, p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->mergeFrom(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public static bridge synthetic o(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->classicalWork_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic o0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Lcom/google/protobuf/h;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->deviceSpecificUserInfoData_:Lcom/google/protobuf/h;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic o1(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->playlistTraits_:I

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic p(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->collectionIdentifier_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic p0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->directorName_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic p1(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->playlistType_:I

    .line 2
    .line 3
    return-void
.end method

.method public static parseDelimitedFrom(Ljava/io/InputStream;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 2
    invoke-static {v0, p0}, Lcom/google/protobuf/I;->parseDelimitedWithIOException(Lcom/google/protobuf/s0;Ljava/io/InputStream;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    return-object p0
.end method

.method public static parseDelimitedFrom(Ljava/io/InputStream;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 3
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 4
    invoke-static {v0, p0, p1}, Lcom/google/protobuf/I;->parseDelimitedWithIOException(Lcom/google/protobuf/s0;Ljava/io/InputStream;Lcom/google/protobuf/x;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    return-object p0
.end method

.method public static parseFrom(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 3
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0}, Lcom/google/protobuf/s0;->parseFrom(Lcom/google/protobuf/h;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    return-object p0
.end method

.method public static parseFrom(Lcom/google/protobuf/h;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 4
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0, p1}, Lcom/google/protobuf/s0;->parseFrom(Lcom/google/protobuf/h;Lcom/google/protobuf/x;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    return-object p0
.end method

.method public static parseFrom(Lcom/google/protobuf/i;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 11
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 12
    invoke-static {v0, p0}, Lcom/google/protobuf/I;->parseWithIOException(Lcom/google/protobuf/s0;Lcom/google/protobuf/i;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    return-object p0
.end method

.method public static parseFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 13
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 14
    invoke-static {v0, p0, p1}, Lcom/google/protobuf/I;->parseWithIOException(Lcom/google/protobuf/s0;Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    return-object p0
.end method

.method public static parseFrom(Ljava/io/InputStream;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 7
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 8
    invoke-static {v0, p0}, Lcom/google/protobuf/I;->parseWithIOException(Lcom/google/protobuf/s0;Ljava/io/InputStream;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    return-object p0
.end method

.method public static parseFrom(Ljava/io/InputStream;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 9
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 10
    invoke-static {v0, p0, p1}, Lcom/google/protobuf/I;->parseWithIOException(Lcom/google/protobuf/s0;Ljava/io/InputStream;Lcom/google/protobuf/x;)Lcom/google/protobuf/d0;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    return-object p0
.end method

.method public static parseFrom(Ljava/nio/ByteBuffer;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0}, Lcom/google/protobuf/s0;->parseFrom(Ljava/nio/ByteBuffer;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    return-object p0
.end method

.method public static parseFrom(Ljava/nio/ByteBuffer;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 2
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0, p1}, Lcom/google/protobuf/s0;->parseFrom(Ljava/nio/ByteBuffer;Lcom/google/protobuf/x;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    return-object p0
.end method

.method public static parseFrom([B)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 5
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0}, Lcom/google/protobuf/s0;->parseFrom([B)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    return-object p0
.end method

.method public static parseFrom([BLcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/L;
        }
    .end annotation

    .line 6
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->PARSER:Lcom/google/protobuf/s0;

    invoke-interface {v0, p0, p1}, Lcom/google/protobuf/s0;->parseFrom([BLcom/google/protobuf/x;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    return-object p0
.end method

.method public static parser()Lcom/google/protobuf/s0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/s0<",
            "Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 2
    .line 3
    return-object v0
.end method

.method public static bridge synthetic q(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->composer_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic q0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->discNumber_:I

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic q1(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->preferredFormat_:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic r(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->contentIdentifier_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic r0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->downloadProgress_:F

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic r1(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->profileIdentifier_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic s(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->directorName_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic s0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->downloadState_:I

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic s1(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Lcom/google/protobuf/h;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->purchaseInfoData_:Lcom/google/protobuf/h;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic t(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->durationStringLocalizationKey_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic t0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->durationStringLocalizationKey_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic t1(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->radioStationIdentifier_:J

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic u(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->genre_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic u0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;D)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->duration_:D

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic u1(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->radioStationName_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic v(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->internationalStandardRecordingCode_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic v0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->editingStyleFlags_:I

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic v1(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->radioStationString_:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic w(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->localizedContentRating_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic w0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;D)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->elapsedTimeTimestamp_:D

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic w1(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->radioStationType_:I

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic x(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->localizedDurationString_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic x0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;D)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->elapsedTime_:D

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic x1(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;D)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->releaseDate_:D

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic y(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->lyricsURL_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic y0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->episodeNumber_:I

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic y1(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->reportingAdamID_:J

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic z(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->participantIdentifier_:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic z0(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->episodeType_:I

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic z1(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->seasonNumber_:I

    .line 2
    .line 3
    return-void
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 6

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p1, p0, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    .line 6
    .line 7
    if-nez v1, :cond_1

    .line 8
    .line 9
    invoke-super {p0, p1}, Lcom/google/protobuf/a;->equals(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0

    .line 14
    :cond_1
    check-cast p1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasTitle()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasTitle()Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    const/4 v3, 0x0

    .line 25
    if-eq v1, v2, :cond_2

    .line 26
    .line 27
    return v3

    .line 28
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasTitle()Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_3

    .line 33
    .line 34
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getTitle()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getTitle()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    if-nez v1, :cond_3

    .line 47
    .line 48
    return v3

    .line 49
    :cond_3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasSubtitle()Z

    .line 50
    .line 51
    .line 52
    move-result v1

    .line 53
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasSubtitle()Z

    .line 54
    .line 55
    .line 56
    move-result v2

    .line 57
    if-eq v1, v2, :cond_4

    .line 58
    .line 59
    return v3

    .line 60
    :cond_4
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasSubtitle()Z

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    if-eqz v1, :cond_5

    .line 65
    .line 66
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getSubtitle()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getSubtitle()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result v1

    .line 78
    if-nez v1, :cond_5

    .line 79
    .line 80
    return v3

    .line 81
    :cond_5
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasIsContainer()Z

    .line 82
    .line 83
    .line 84
    move-result v1

    .line 85
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasIsContainer()Z

    .line 86
    .line 87
    .line 88
    move-result v2

    .line 89
    if-eq v1, v2, :cond_6

    .line 90
    .line 91
    return v3

    .line 92
    :cond_6
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasIsContainer()Z

    .line 93
    .line 94
    .line 95
    move-result v1

    .line 96
    if-eqz v1, :cond_7

    .line 97
    .line 98
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getIsContainer()Z

    .line 99
    .line 100
    .line 101
    move-result v1

    .line 102
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getIsContainer()Z

    .line 103
    .line 104
    .line 105
    move-result v2

    .line 106
    if-eq v1, v2, :cond_7

    .line 107
    .line 108
    return v3

    .line 109
    :cond_7
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasIsPlayable()Z

    .line 110
    .line 111
    .line 112
    move-result v1

    .line 113
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasIsPlayable()Z

    .line 114
    .line 115
    .line 116
    move-result v2

    .line 117
    if-eq v1, v2, :cond_8

    .line 118
    .line 119
    return v3

    .line 120
    :cond_8
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasIsPlayable()Z

    .line 121
    .line 122
    .line 123
    move-result v1

    .line 124
    if-eqz v1, :cond_9

    .line 125
    .line 126
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getIsPlayable()Z

    .line 127
    .line 128
    .line 129
    move-result v1

    .line 130
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getIsPlayable()Z

    .line 131
    .line 132
    .line 133
    move-result v2

    .line 134
    if-eq v1, v2, :cond_9

    .line 135
    .line 136
    return v3

    .line 137
    :cond_9
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasPlaybackProgress()Z

    .line 138
    .line 139
    .line 140
    move-result v1

    .line 141
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasPlaybackProgress()Z

    .line 142
    .line 143
    .line 144
    move-result v2

    .line 145
    if-eq v1, v2, :cond_a

    .line 146
    .line 147
    return v3

    .line 148
    :cond_a
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasPlaybackProgress()Z

    .line 149
    .line 150
    .line 151
    move-result v1

    .line 152
    if-eqz v1, :cond_b

    .line 153
    .line 154
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getPlaybackProgress()F

    .line 155
    .line 156
    .line 157
    move-result v1

    .line 158
    invoke-static {v1}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 159
    .line 160
    .line 161
    move-result v1

    .line 162
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getPlaybackProgress()F

    .line 163
    .line 164
    .line 165
    move-result v2

    .line 166
    invoke-static {v2}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 167
    .line 168
    .line 169
    move-result v2

    .line 170
    if-eq v1, v2, :cond_b

    .line 171
    .line 172
    return v3

    .line 173
    :cond_b
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasAlbumName()Z

    .line 174
    .line 175
    .line 176
    move-result v1

    .line 177
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasAlbumName()Z

    .line 178
    .line 179
    .line 180
    move-result v2

    .line 181
    if-eq v1, v2, :cond_c

    .line 182
    .line 183
    return v3

    .line 184
    :cond_c
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasAlbumName()Z

    .line 185
    .line 186
    .line 187
    move-result v1

    .line 188
    if-eqz v1, :cond_d

    .line 189
    .line 190
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getAlbumName()Ljava/lang/String;

    .line 191
    .line 192
    .line 193
    move-result-object v1

    .line 194
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getAlbumName()Ljava/lang/String;

    .line 195
    .line 196
    .line 197
    move-result-object v2

    .line 198
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 199
    .line 200
    .line 201
    move-result v1

    .line 202
    if-nez v1, :cond_d

    .line 203
    .line 204
    return v3

    .line 205
    :cond_d
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasTrackArtistName()Z

    .line 206
    .line 207
    .line 208
    move-result v1

    .line 209
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasTrackArtistName()Z

    .line 210
    .line 211
    .line 212
    move-result v2

    .line 213
    if-eq v1, v2, :cond_e

    .line 214
    .line 215
    return v3

    .line 216
    :cond_e
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasTrackArtistName()Z

    .line 217
    .line 218
    .line 219
    move-result v1

    .line 220
    if-eqz v1, :cond_f

    .line 221
    .line 222
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getTrackArtistName()Ljava/lang/String;

    .line 223
    .line 224
    .line 225
    move-result-object v1

    .line 226
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getTrackArtistName()Ljava/lang/String;

    .line 227
    .line 228
    .line 229
    move-result-object v2

    .line 230
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 231
    .line 232
    .line 233
    move-result v1

    .line 234
    if-nez v1, :cond_f

    .line 235
    .line 236
    return v3

    .line 237
    :cond_f
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasAlbumArtistName()Z

    .line 238
    .line 239
    .line 240
    move-result v1

    .line 241
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasAlbumArtistName()Z

    .line 242
    .line 243
    .line 244
    move-result v2

    .line 245
    if-eq v1, v2, :cond_10

    .line 246
    .line 247
    return v3

    .line 248
    :cond_10
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasAlbumArtistName()Z

    .line 249
    .line 250
    .line 251
    move-result v1

    .line 252
    if-eqz v1, :cond_11

    .line 253
    .line 254
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getAlbumArtistName()Ljava/lang/String;

    .line 255
    .line 256
    .line 257
    move-result-object v1

    .line 258
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getAlbumArtistName()Ljava/lang/String;

    .line 259
    .line 260
    .line 261
    move-result-object v2

    .line 262
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 263
    .line 264
    .line 265
    move-result v1

    .line 266
    if-nez v1, :cond_11

    .line 267
    .line 268
    return v3

    .line 269
    :cond_11
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasDirectorName()Z

    .line 270
    .line 271
    .line 272
    move-result v1

    .line 273
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasDirectorName()Z

    .line 274
    .line 275
    .line 276
    move-result v2

    .line 277
    if-eq v1, v2, :cond_12

    .line 278
    .line 279
    return v3

    .line 280
    :cond_12
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasDirectorName()Z

    .line 281
    .line 282
    .line 283
    move-result v1

    .line 284
    if-eqz v1, :cond_13

    .line 285
    .line 286
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getDirectorName()Ljava/lang/String;

    .line 287
    .line 288
    .line 289
    move-result-object v1

    .line 290
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getDirectorName()Ljava/lang/String;

    .line 291
    .line 292
    .line 293
    move-result-object v2

    .line 294
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 295
    .line 296
    .line 297
    move-result v1

    .line 298
    if-nez v1, :cond_13

    .line 299
    .line 300
    return v3

    .line 301
    :cond_13
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasSeasonNumber()Z

    .line 302
    .line 303
    .line 304
    move-result v1

    .line 305
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasSeasonNumber()Z

    .line 306
    .line 307
    .line 308
    move-result v2

    .line 309
    if-eq v1, v2, :cond_14

    .line 310
    .line 311
    return v3

    .line 312
    :cond_14
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasSeasonNumber()Z

    .line 313
    .line 314
    .line 315
    move-result v1

    .line 316
    if-eqz v1, :cond_15

    .line 317
    .line 318
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getSeasonNumber()I

    .line 319
    .line 320
    .line 321
    move-result v1

    .line 322
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getSeasonNumber()I

    .line 323
    .line 324
    .line 325
    move-result v2

    .line 326
    if-eq v1, v2, :cond_15

    .line 327
    .line 328
    return v3

    .line 329
    :cond_15
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasEpisodeNumber()Z

    .line 330
    .line 331
    .line 332
    move-result v1

    .line 333
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasEpisodeNumber()Z

    .line 334
    .line 335
    .line 336
    move-result v2

    .line 337
    if-eq v1, v2, :cond_16

    .line 338
    .line 339
    return v3

    .line 340
    :cond_16
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasEpisodeNumber()Z

    .line 341
    .line 342
    .line 343
    move-result v1

    .line 344
    if-eqz v1, :cond_17

    .line 345
    .line 346
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getEpisodeNumber()I

    .line 347
    .line 348
    .line 349
    move-result v1

    .line 350
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getEpisodeNumber()I

    .line 351
    .line 352
    .line 353
    move-result v2

    .line 354
    if-eq v1, v2, :cond_17

    .line 355
    .line 356
    return v3

    .line 357
    :cond_17
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasReleaseDate()Z

    .line 358
    .line 359
    .line 360
    move-result v1

    .line 361
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasReleaseDate()Z

    .line 362
    .line 363
    .line 364
    move-result v2

    .line 365
    if-eq v1, v2, :cond_18

    .line 366
    .line 367
    return v3

    .line 368
    :cond_18
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasReleaseDate()Z

    .line 369
    .line 370
    .line 371
    move-result v1

    .line 372
    if-eqz v1, :cond_19

    .line 373
    .line 374
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getReleaseDate()D

    .line 375
    .line 376
    .line 377
    move-result-wide v1

    .line 378
    invoke-static {v1, v2}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 379
    .line 380
    .line 381
    move-result-wide v1

    .line 382
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getReleaseDate()D

    .line 383
    .line 384
    .line 385
    move-result-wide v4

    .line 386
    invoke-static {v4, v5}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 387
    .line 388
    .line 389
    move-result-wide v4

    .line 390
    cmp-long v1, v1, v4

    .line 391
    .line 392
    if-eqz v1, :cond_19

    .line 393
    .line 394
    return v3

    .line 395
    :cond_19
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasPlayCount()Z

    .line 396
    .line 397
    .line 398
    move-result v1

    .line 399
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasPlayCount()Z

    .line 400
    .line 401
    .line 402
    move-result v2

    .line 403
    if-eq v1, v2, :cond_1a

    .line 404
    .line 405
    return v3

    .line 406
    :cond_1a
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasPlayCount()Z

    .line 407
    .line 408
    .line 409
    move-result v1

    .line 410
    if-eqz v1, :cond_1b

    .line 411
    .line 412
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getPlayCount()I

    .line 413
    .line 414
    .line 415
    move-result v1

    .line 416
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getPlayCount()I

    .line 417
    .line 418
    .line 419
    move-result v2

    .line 420
    if-eq v1, v2, :cond_1b

    .line 421
    .line 422
    return v3

    .line 423
    :cond_1b
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasDuration()Z

    .line 424
    .line 425
    .line 426
    move-result v1

    .line 427
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasDuration()Z

    .line 428
    .line 429
    .line 430
    move-result v2

    .line 431
    if-eq v1, v2, :cond_1c

    .line 432
    .line 433
    return v3

    .line 434
    :cond_1c
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasDuration()Z

    .line 435
    .line 436
    .line 437
    move-result v1

    .line 438
    if-eqz v1, :cond_1d

    .line 439
    .line 440
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getDuration()D

    .line 441
    .line 442
    .line 443
    move-result-wide v1

    .line 444
    invoke-static {v1, v2}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 445
    .line 446
    .line 447
    move-result-wide v1

    .line 448
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getDuration()D

    .line 449
    .line 450
    .line 451
    move-result-wide v4

    .line 452
    invoke-static {v4, v5}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 453
    .line 454
    .line 455
    move-result-wide v4

    .line 456
    cmp-long v1, v1, v4

    .line 457
    .line 458
    if-eqz v1, :cond_1d

    .line 459
    .line 460
    return v3

    .line 461
    :cond_1d
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasLocalizedContentRating()Z

    .line 462
    .line 463
    .line 464
    move-result v1

    .line 465
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasLocalizedContentRating()Z

    .line 466
    .line 467
    .line 468
    move-result v2

    .line 469
    if-eq v1, v2, :cond_1e

    .line 470
    .line 471
    return v3

    .line 472
    :cond_1e
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasLocalizedContentRating()Z

    .line 473
    .line 474
    .line 475
    move-result v1

    .line 476
    if-eqz v1, :cond_1f

    .line 477
    .line 478
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getLocalizedContentRating()Ljava/lang/String;

    .line 479
    .line 480
    .line 481
    move-result-object v1

    .line 482
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getLocalizedContentRating()Ljava/lang/String;

    .line 483
    .line 484
    .line 485
    move-result-object v2

    .line 486
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 487
    .line 488
    .line 489
    move-result v1

    .line 490
    if-nez v1, :cond_1f

    .line 491
    .line 492
    return v3

    .line 493
    :cond_1f
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasIsExplicitItem()Z

    .line 494
    .line 495
    .line 496
    move-result v1

    .line 497
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasIsExplicitItem()Z

    .line 498
    .line 499
    .line 500
    move-result v2

    .line 501
    if-eq v1, v2, :cond_20

    .line 502
    .line 503
    return v3

    .line 504
    :cond_20
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasIsExplicitItem()Z

    .line 505
    .line 506
    .line 507
    move-result v1

    .line 508
    if-eqz v1, :cond_21

    .line 509
    .line 510
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getIsExplicitItem()Z

    .line 511
    .line 512
    .line 513
    move-result v1

    .line 514
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getIsExplicitItem()Z

    .line 515
    .line 516
    .line 517
    move-result v2

    .line 518
    if-eq v1, v2, :cond_21

    .line 519
    .line 520
    return v3

    .line 521
    :cond_21
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasPlaylistType()Z

    .line 522
    .line 523
    .line 524
    move-result v1

    .line 525
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasPlaylistType()Z

    .line 526
    .line 527
    .line 528
    move-result v2

    .line 529
    if-eq v1, v2, :cond_22

    .line 530
    .line 531
    return v3

    .line 532
    :cond_22
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasPlaylistType()Z

    .line 533
    .line 534
    .line 535
    move-result v1

    .line 536
    if-eqz v1, :cond_23

    .line 537
    .line 538
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getPlaylistType()I

    .line 539
    .line 540
    .line 541
    move-result v1

    .line 542
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getPlaylistType()I

    .line 543
    .line 544
    .line 545
    move-result v2

    .line 546
    if-eq v1, v2, :cond_23

    .line 547
    .line 548
    return v3

    .line 549
    :cond_23
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasRadioStationType()Z

    .line 550
    .line 551
    .line 552
    move-result v1

    .line 553
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasRadioStationType()Z

    .line 554
    .line 555
    .line 556
    move-result v2

    .line 557
    if-eq v1, v2, :cond_24

    .line 558
    .line 559
    return v3

    .line 560
    :cond_24
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasRadioStationType()Z

    .line 561
    .line 562
    .line 563
    move-result v1

    .line 564
    if-eqz v1, :cond_25

    .line 565
    .line 566
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getRadioStationType()I

    .line 567
    .line 568
    .line 569
    move-result v1

    .line 570
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getRadioStationType()I

    .line 571
    .line 572
    .line 573
    move-result v2

    .line 574
    if-eq v1, v2, :cond_25

    .line 575
    .line 576
    return v3

    .line 577
    :cond_25
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasArtworkAvailable()Z

    .line 578
    .line 579
    .line 580
    move-result v1

    .line 581
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasArtworkAvailable()Z

    .line 582
    .line 583
    .line 584
    move-result v2

    .line 585
    if-eq v1, v2, :cond_26

    .line 586
    .line 587
    return v3

    .line 588
    :cond_26
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasArtworkAvailable()Z

    .line 589
    .line 590
    .line 591
    move-result v1

    .line 592
    if-eqz v1, :cond_27

    .line 593
    .line 594
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getArtworkAvailable()Z

    .line 595
    .line 596
    .line 597
    move-result v1

    .line 598
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getArtworkAvailable()Z

    .line 599
    .line 600
    .line 601
    move-result v2

    .line 602
    if-eq v1, v2, :cond_27

    .line 603
    .line 604
    return v3

    .line 605
    :cond_27
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasInfoAvailable()Z

    .line 606
    .line 607
    .line 608
    move-result v1

    .line 609
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasInfoAvailable()Z

    .line 610
    .line 611
    .line 612
    move-result v2

    .line 613
    if-eq v1, v2, :cond_28

    .line 614
    .line 615
    return v3

    .line 616
    :cond_28
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasInfoAvailable()Z

    .line 617
    .line 618
    .line 619
    move-result v1

    .line 620
    if-eqz v1, :cond_29

    .line 621
    .line 622
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getInfoAvailable()Z

    .line 623
    .line 624
    .line 625
    move-result v1

    .line 626
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getInfoAvailable()Z

    .line 627
    .line 628
    .line 629
    move-result v2

    .line 630
    if-eq v1, v2, :cond_29

    .line 631
    .line 632
    return v3

    .line 633
    :cond_29
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasLanguageOptionsAvailable()Z

    .line 634
    .line 635
    .line 636
    move-result v1

    .line 637
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasLanguageOptionsAvailable()Z

    .line 638
    .line 639
    .line 640
    move-result v2

    .line 641
    if-eq v1, v2, :cond_2a

    .line 642
    .line 643
    return v3

    .line 644
    :cond_2a
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasLanguageOptionsAvailable()Z

    .line 645
    .line 646
    .line 647
    move-result v1

    .line 648
    if-eqz v1, :cond_2b

    .line 649
    .line 650
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getLanguageOptionsAvailable()Z

    .line 651
    .line 652
    .line 653
    move-result v1

    .line 654
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getLanguageOptionsAvailable()Z

    .line 655
    .line 656
    .line 657
    move-result v2

    .line 658
    if-eq v1, v2, :cond_2b

    .line 659
    .line 660
    return v3

    .line 661
    :cond_2b
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasNumberOfSections()Z

    .line 662
    .line 663
    .line 664
    move-result v1

    .line 665
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasNumberOfSections()Z

    .line 666
    .line 667
    .line 668
    move-result v2

    .line 669
    if-eq v1, v2, :cond_2c

    .line 670
    .line 671
    return v3

    .line 672
    :cond_2c
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasNumberOfSections()Z

    .line 673
    .line 674
    .line 675
    move-result v1

    .line 676
    if-eqz v1, :cond_2d

    .line 677
    .line 678
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getNumberOfSections()I

    .line 679
    .line 680
    .line 681
    move-result v1

    .line 682
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getNumberOfSections()I

    .line 683
    .line 684
    .line 685
    move-result v2

    .line 686
    if-eq v1, v2, :cond_2d

    .line 687
    .line 688
    return v3

    .line 689
    :cond_2d
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasLyricsAvailable()Z

    .line 690
    .line 691
    .line 692
    move-result v1

    .line 693
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasLyricsAvailable()Z

    .line 694
    .line 695
    .line 696
    move-result v2

    .line 697
    if-eq v1, v2, :cond_2e

    .line 698
    .line 699
    return v3

    .line 700
    :cond_2e
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasLyricsAvailable()Z

    .line 701
    .line 702
    .line 703
    move-result v1

    .line 704
    if-eqz v1, :cond_2f

    .line 705
    .line 706
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getLyricsAvailable()Z

    .line 707
    .line 708
    .line 709
    move-result v1

    .line 710
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getLyricsAvailable()Z

    .line 711
    .line 712
    .line 713
    move-result v2

    .line 714
    if-eq v1, v2, :cond_2f

    .line 715
    .line 716
    return v3

    .line 717
    :cond_2f
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasEditingStyleFlags()Z

    .line 718
    .line 719
    .line 720
    move-result v1

    .line 721
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasEditingStyleFlags()Z

    .line 722
    .line 723
    .line 724
    move-result v2

    .line 725
    if-eq v1, v2, :cond_30

    .line 726
    .line 727
    return v3

    .line 728
    :cond_30
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasEditingStyleFlags()Z

    .line 729
    .line 730
    .line 731
    move-result v1

    .line 732
    if-eqz v1, :cond_31

    .line 733
    .line 734
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getEditingStyleFlags()I

    .line 735
    .line 736
    .line 737
    move-result v1

    .line 738
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getEditingStyleFlags()I

    .line 739
    .line 740
    .line 741
    move-result v2

    .line 742
    if-eq v1, v2, :cond_31

    .line 743
    .line 744
    return v3

    .line 745
    :cond_31
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasIsStreamingContent()Z

    .line 746
    .line 747
    .line 748
    move-result v1

    .line 749
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasIsStreamingContent()Z

    .line 750
    .line 751
    .line 752
    move-result v2

    .line 753
    if-eq v1, v2, :cond_32

    .line 754
    .line 755
    return v3

    .line 756
    :cond_32
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasIsStreamingContent()Z

    .line 757
    .line 758
    .line 759
    move-result v1

    .line 760
    if-eqz v1, :cond_33

    .line 761
    .line 762
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getIsStreamingContent()Z

    .line 763
    .line 764
    .line 765
    move-result v1

    .line 766
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getIsStreamingContent()Z

    .line 767
    .line 768
    .line 769
    move-result v2

    .line 770
    if-eq v1, v2, :cond_33

    .line 771
    .line 772
    return v3

    .line 773
    :cond_33
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasIsCurrentlyPlaying()Z

    .line 774
    .line 775
    .line 776
    move-result v1

    .line 777
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasIsCurrentlyPlaying()Z

    .line 778
    .line 779
    .line 780
    move-result v2

    .line 781
    if-eq v1, v2, :cond_34

    .line 782
    .line 783
    return v3

    .line 784
    :cond_34
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasIsCurrentlyPlaying()Z

    .line 785
    .line 786
    .line 787
    move-result v1

    .line 788
    if-eqz v1, :cond_35

    .line 789
    .line 790
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getIsCurrentlyPlaying()Z

    .line 791
    .line 792
    .line 793
    move-result v1

    .line 794
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getIsCurrentlyPlaying()Z

    .line 795
    .line 796
    .line 797
    move-result v2

    .line 798
    if-eq v1, v2, :cond_35

    .line 799
    .line 800
    return v3

    .line 801
    :cond_35
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasCollectionIdentifier()Z

    .line 802
    .line 803
    .line 804
    move-result v1

    .line 805
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasCollectionIdentifier()Z

    .line 806
    .line 807
    .line 808
    move-result v2

    .line 809
    if-eq v1, v2, :cond_36

    .line 810
    .line 811
    return v3

    .line 812
    :cond_36
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasCollectionIdentifier()Z

    .line 813
    .line 814
    .line 815
    move-result v1

    .line 816
    if-eqz v1, :cond_37

    .line 817
    .line 818
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getCollectionIdentifier()Ljava/lang/String;

    .line 819
    .line 820
    .line 821
    move-result-object v1

    .line 822
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getCollectionIdentifier()Ljava/lang/String;

    .line 823
    .line 824
    .line 825
    move-result-object v2

    .line 826
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 827
    .line 828
    .line 829
    move-result v1

    .line 830
    if-nez v1, :cond_37

    .line 831
    .line 832
    return v3

    .line 833
    :cond_37
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasProfileIdentifier()Z

    .line 834
    .line 835
    .line 836
    move-result v1

    .line 837
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasProfileIdentifier()Z

    .line 838
    .line 839
    .line 840
    move-result v2

    .line 841
    if-eq v1, v2, :cond_38

    .line 842
    .line 843
    return v3

    .line 844
    :cond_38
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasProfileIdentifier()Z

    .line 845
    .line 846
    .line 847
    move-result v1

    .line 848
    if-eqz v1, :cond_39

    .line 849
    .line 850
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getProfileIdentifier()Ljava/lang/String;

    .line 851
    .line 852
    .line 853
    move-result-object v1

    .line 854
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getProfileIdentifier()Ljava/lang/String;

    .line 855
    .line 856
    .line 857
    move-result-object v2

    .line 858
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 859
    .line 860
    .line 861
    move-result v1

    .line 862
    if-nez v1, :cond_39

    .line 863
    .line 864
    return v3

    .line 865
    :cond_39
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasStartTime()Z

    .line 866
    .line 867
    .line 868
    move-result v1

    .line 869
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasStartTime()Z

    .line 870
    .line 871
    .line 872
    move-result v2

    .line 873
    if-eq v1, v2, :cond_3a

    .line 874
    .line 875
    return v3

    .line 876
    :cond_3a
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasStartTime()Z

    .line 877
    .line 878
    .line 879
    move-result v1

    .line 880
    if-eqz v1, :cond_3b

    .line 881
    .line 882
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getStartTime()D

    .line 883
    .line 884
    .line 885
    move-result-wide v1

    .line 886
    invoke-static {v1, v2}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 887
    .line 888
    .line 889
    move-result-wide v1

    .line 890
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getStartTime()D

    .line 891
    .line 892
    .line 893
    move-result-wide v4

    .line 894
    invoke-static {v4, v5}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 895
    .line 896
    .line 897
    move-result-wide v4

    .line 898
    cmp-long v1, v1, v4

    .line 899
    .line 900
    if-eqz v1, :cond_3b

    .line 901
    .line 902
    return v3

    .line 903
    :cond_3b
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasArtworkMIMEType()Z

    .line 904
    .line 905
    .line 906
    move-result v1

    .line 907
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasArtworkMIMEType()Z

    .line 908
    .line 909
    .line 910
    move-result v2

    .line 911
    if-eq v1, v2, :cond_3c

    .line 912
    .line 913
    return v3

    .line 914
    :cond_3c
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasArtworkMIMEType()Z

    .line 915
    .line 916
    .line 917
    move-result v1

    .line 918
    if-eqz v1, :cond_3d

    .line 919
    .line 920
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getArtworkMIMEType()Ljava/lang/String;

    .line 921
    .line 922
    .line 923
    move-result-object v1

    .line 924
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getArtworkMIMEType()Ljava/lang/String;

    .line 925
    .line 926
    .line 927
    move-result-object v2

    .line 928
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 929
    .line 930
    .line 931
    move-result v1

    .line 932
    if-nez v1, :cond_3d

    .line 933
    .line 934
    return v3

    .line 935
    :cond_3d
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasAssetURLString()Z

    .line 936
    .line 937
    .line 938
    move-result v1

    .line 939
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasAssetURLString()Z

    .line 940
    .line 941
    .line 942
    move-result v2

    .line 943
    if-eq v1, v2, :cond_3e

    .line 944
    .line 945
    return v3

    .line 946
    :cond_3e
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasAssetURLString()Z

    .line 947
    .line 948
    .line 949
    move-result v1

    .line 950
    if-eqz v1, :cond_3f

    .line 951
    .line 952
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getAssetURLString()Ljava/lang/String;

    .line 953
    .line 954
    .line 955
    move-result-object v1

    .line 956
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getAssetURLString()Ljava/lang/String;

    .line 957
    .line 958
    .line 959
    move-result-object v2

    .line 960
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 961
    .line 962
    .line 963
    move-result v1

    .line 964
    if-nez v1, :cond_3f

    .line 965
    .line 966
    return v3

    .line 967
    :cond_3f
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasComposer()Z

    .line 968
    .line 969
    .line 970
    move-result v1

    .line 971
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasComposer()Z

    .line 972
    .line 973
    .line 974
    move-result v2

    .line 975
    if-eq v1, v2, :cond_40

    .line 976
    .line 977
    return v3

    .line 978
    :cond_40
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasComposer()Z

    .line 979
    .line 980
    .line 981
    move-result v1

    .line 982
    if-eqz v1, :cond_41

    .line 983
    .line 984
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getComposer()Ljava/lang/String;

    .line 985
    .line 986
    .line 987
    move-result-object v1

    .line 988
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getComposer()Ljava/lang/String;

    .line 989
    .line 990
    .line 991
    move-result-object v2

    .line 992
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 993
    .line 994
    .line 995
    move-result v1

    .line 996
    if-nez v1, :cond_41

    .line 997
    .line 998
    return v3

    .line 999
    :cond_41
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasDiscNumber()Z

    .line 1000
    .line 1001
    .line 1002
    move-result v1

    .line 1003
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasDiscNumber()Z

    .line 1004
    .line 1005
    .line 1006
    move-result v2

    .line 1007
    if-eq v1, v2, :cond_42

    .line 1008
    .line 1009
    return v3

    .line 1010
    :cond_42
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasDiscNumber()Z

    .line 1011
    .line 1012
    .line 1013
    move-result v1

    .line 1014
    if-eqz v1, :cond_43

    .line 1015
    .line 1016
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getDiscNumber()I

    .line 1017
    .line 1018
    .line 1019
    move-result v1

    .line 1020
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getDiscNumber()I

    .line 1021
    .line 1022
    .line 1023
    move-result v2

    .line 1024
    if-eq v1, v2, :cond_43

    .line 1025
    .line 1026
    return v3

    .line 1027
    :cond_43
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasElapsedTime()Z

    .line 1028
    .line 1029
    .line 1030
    move-result v1

    .line 1031
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasElapsedTime()Z

    .line 1032
    .line 1033
    .line 1034
    move-result v2

    .line 1035
    if-eq v1, v2, :cond_44

    .line 1036
    .line 1037
    return v3

    .line 1038
    :cond_44
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasElapsedTime()Z

    .line 1039
    .line 1040
    .line 1041
    move-result v1

    .line 1042
    if-eqz v1, :cond_45

    .line 1043
    .line 1044
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getElapsedTime()D

    .line 1045
    .line 1046
    .line 1047
    move-result-wide v1

    .line 1048
    invoke-static {v1, v2}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 1049
    .line 1050
    .line 1051
    move-result-wide v1

    .line 1052
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getElapsedTime()D

    .line 1053
    .line 1054
    .line 1055
    move-result-wide v4

    .line 1056
    invoke-static {v4, v5}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 1057
    .line 1058
    .line 1059
    move-result-wide v4

    .line 1060
    cmp-long v1, v1, v4

    .line 1061
    .line 1062
    if-eqz v1, :cond_45

    .line 1063
    .line 1064
    return v3

    .line 1065
    :cond_45
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasGenre()Z

    .line 1066
    .line 1067
    .line 1068
    move-result v1

    .line 1069
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasGenre()Z

    .line 1070
    .line 1071
    .line 1072
    move-result v2

    .line 1073
    if-eq v1, v2, :cond_46

    .line 1074
    .line 1075
    return v3

    .line 1076
    :cond_46
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasGenre()Z

    .line 1077
    .line 1078
    .line 1079
    move-result v1

    .line 1080
    if-eqz v1, :cond_47

    .line 1081
    .line 1082
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getGenre()Ljava/lang/String;

    .line 1083
    .line 1084
    .line 1085
    move-result-object v1

    .line 1086
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getGenre()Ljava/lang/String;

    .line 1087
    .line 1088
    .line 1089
    move-result-object v2

    .line 1090
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1091
    .line 1092
    .line 1093
    move-result v1

    .line 1094
    if-nez v1, :cond_47

    .line 1095
    .line 1096
    return v3

    .line 1097
    :cond_47
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasIsAlwaysLive()Z

    .line 1098
    .line 1099
    .line 1100
    move-result v1

    .line 1101
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasIsAlwaysLive()Z

    .line 1102
    .line 1103
    .line 1104
    move-result v2

    .line 1105
    if-eq v1, v2, :cond_48

    .line 1106
    .line 1107
    return v3

    .line 1108
    :cond_48
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasIsAlwaysLive()Z

    .line 1109
    .line 1110
    .line 1111
    move-result v1

    .line 1112
    if-eqz v1, :cond_49

    .line 1113
    .line 1114
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getIsAlwaysLive()Z

    .line 1115
    .line 1116
    .line 1117
    move-result v1

    .line 1118
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getIsAlwaysLive()Z

    .line 1119
    .line 1120
    .line 1121
    move-result v2

    .line 1122
    if-eq v1, v2, :cond_49

    .line 1123
    .line 1124
    return v3

    .line 1125
    :cond_49
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasPlaybackRate()Z

    .line 1126
    .line 1127
    .line 1128
    move-result v1

    .line 1129
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasPlaybackRate()Z

    .line 1130
    .line 1131
    .line 1132
    move-result v2

    .line 1133
    if-eq v1, v2, :cond_4a

    .line 1134
    .line 1135
    return v3

    .line 1136
    :cond_4a
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasPlaybackRate()Z

    .line 1137
    .line 1138
    .line 1139
    move-result v1

    .line 1140
    if-eqz v1, :cond_4b

    .line 1141
    .line 1142
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getPlaybackRate()F

    .line 1143
    .line 1144
    .line 1145
    move-result v1

    .line 1146
    invoke-static {v1}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 1147
    .line 1148
    .line 1149
    move-result v1

    .line 1150
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getPlaybackRate()F

    .line 1151
    .line 1152
    .line 1153
    move-result v2

    .line 1154
    invoke-static {v2}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 1155
    .line 1156
    .line 1157
    move-result v2

    .line 1158
    if-eq v1, v2, :cond_4b

    .line 1159
    .line 1160
    return v3

    .line 1161
    :cond_4b
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasChapterCount()Z

    .line 1162
    .line 1163
    .line 1164
    move-result v1

    .line 1165
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasChapterCount()Z

    .line 1166
    .line 1167
    .line 1168
    move-result v2

    .line 1169
    if-eq v1, v2, :cond_4c

    .line 1170
    .line 1171
    return v3

    .line 1172
    :cond_4c
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasChapterCount()Z

    .line 1173
    .line 1174
    .line 1175
    move-result v1

    .line 1176
    if-eqz v1, :cond_4d

    .line 1177
    .line 1178
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getChapterCount()I

    .line 1179
    .line 1180
    .line 1181
    move-result v1

    .line 1182
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getChapterCount()I

    .line 1183
    .line 1184
    .line 1185
    move-result v2

    .line 1186
    if-eq v1, v2, :cond_4d

    .line 1187
    .line 1188
    return v3

    .line 1189
    :cond_4d
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasTotalDiscCount()Z

    .line 1190
    .line 1191
    .line 1192
    move-result v1

    .line 1193
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasTotalDiscCount()Z

    .line 1194
    .line 1195
    .line 1196
    move-result v2

    .line 1197
    if-eq v1, v2, :cond_4e

    .line 1198
    .line 1199
    return v3

    .line 1200
    :cond_4e
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasTotalDiscCount()Z

    .line 1201
    .line 1202
    .line 1203
    move-result v1

    .line 1204
    if-eqz v1, :cond_4f

    .line 1205
    .line 1206
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getTotalDiscCount()I

    .line 1207
    .line 1208
    .line 1209
    move-result v1

    .line 1210
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getTotalDiscCount()I

    .line 1211
    .line 1212
    .line 1213
    move-result v2

    .line 1214
    if-eq v1, v2, :cond_4f

    .line 1215
    .line 1216
    return v3

    .line 1217
    :cond_4f
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasTotalTrackCount()Z

    .line 1218
    .line 1219
    .line 1220
    move-result v1

    .line 1221
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasTotalTrackCount()Z

    .line 1222
    .line 1223
    .line 1224
    move-result v2

    .line 1225
    if-eq v1, v2, :cond_50

    .line 1226
    .line 1227
    return v3

    .line 1228
    :cond_50
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasTotalTrackCount()Z

    .line 1229
    .line 1230
    .line 1231
    move-result v1

    .line 1232
    if-eqz v1, :cond_51

    .line 1233
    .line 1234
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getTotalTrackCount()I

    .line 1235
    .line 1236
    .line 1237
    move-result v1

    .line 1238
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getTotalTrackCount()I

    .line 1239
    .line 1240
    .line 1241
    move-result v2

    .line 1242
    if-eq v1, v2, :cond_51

    .line 1243
    .line 1244
    return v3

    .line 1245
    :cond_51
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasTrackNumber()Z

    .line 1246
    .line 1247
    .line 1248
    move-result v1

    .line 1249
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasTrackNumber()Z

    .line 1250
    .line 1251
    .line 1252
    move-result v2

    .line 1253
    if-eq v1, v2, :cond_52

    .line 1254
    .line 1255
    return v3

    .line 1256
    :cond_52
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasTrackNumber()Z

    .line 1257
    .line 1258
    .line 1259
    move-result v1

    .line 1260
    if-eqz v1, :cond_53

    .line 1261
    .line 1262
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getTrackNumber()I

    .line 1263
    .line 1264
    .line 1265
    move-result v1

    .line 1266
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getTrackNumber()I

    .line 1267
    .line 1268
    .line 1269
    move-result v2

    .line 1270
    if-eq v1, v2, :cond_53

    .line 1271
    .line 1272
    return v3

    .line 1273
    :cond_53
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasContentIdentifier()Z

    .line 1274
    .line 1275
    .line 1276
    move-result v1

    .line 1277
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasContentIdentifier()Z

    .line 1278
    .line 1279
    .line 1280
    move-result v2

    .line 1281
    if-eq v1, v2, :cond_54

    .line 1282
    .line 1283
    return v3

    .line 1284
    :cond_54
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasContentIdentifier()Z

    .line 1285
    .line 1286
    .line 1287
    move-result v1

    .line 1288
    if-eqz v1, :cond_55

    .line 1289
    .line 1290
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getContentIdentifier()Ljava/lang/String;

    .line 1291
    .line 1292
    .line 1293
    move-result-object v1

    .line 1294
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getContentIdentifier()Ljava/lang/String;

    .line 1295
    .line 1296
    .line 1297
    move-result-object v2

    .line 1298
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1299
    .line 1300
    .line 1301
    move-result v1

    .line 1302
    if-nez v1, :cond_55

    .line 1303
    .line 1304
    return v3

    .line 1305
    :cond_55
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasIsSharable()Z

    .line 1306
    .line 1307
    .line 1308
    move-result v1

    .line 1309
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasIsSharable()Z

    .line 1310
    .line 1311
    .line 1312
    move-result v2

    .line 1313
    if-eq v1, v2, :cond_56

    .line 1314
    .line 1315
    return v3

    .line 1316
    :cond_56
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasIsSharable()Z

    .line 1317
    .line 1318
    .line 1319
    move-result v1

    .line 1320
    if-eqz v1, :cond_57

    .line 1321
    .line 1322
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getIsSharable()Z

    .line 1323
    .line 1324
    .line 1325
    move-result v1

    .line 1326
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getIsSharable()Z

    .line 1327
    .line 1328
    .line 1329
    move-result v2

    .line 1330
    if-eq v1, v2, :cond_57

    .line 1331
    .line 1332
    return v3

    .line 1333
    :cond_57
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasIsLiked()Z

    .line 1334
    .line 1335
    .line 1336
    move-result v1

    .line 1337
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasIsLiked()Z

    .line 1338
    .line 1339
    .line 1340
    move-result v2

    .line 1341
    if-eq v1, v2, :cond_58

    .line 1342
    .line 1343
    return v3

    .line 1344
    :cond_58
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasIsLiked()Z

    .line 1345
    .line 1346
    .line 1347
    move-result v1

    .line 1348
    if-eqz v1, :cond_59

    .line 1349
    .line 1350
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getIsLiked()Z

    .line 1351
    .line 1352
    .line 1353
    move-result v1

    .line 1354
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getIsLiked()Z

    .line 1355
    .line 1356
    .line 1357
    move-result v2

    .line 1358
    if-eq v1, v2, :cond_59

    .line 1359
    .line 1360
    return v3

    .line 1361
    :cond_59
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasIsInWishList()Z

    .line 1362
    .line 1363
    .line 1364
    move-result v1

    .line 1365
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasIsInWishList()Z

    .line 1366
    .line 1367
    .line 1368
    move-result v2

    .line 1369
    if-eq v1, v2, :cond_5a

    .line 1370
    .line 1371
    return v3

    .line 1372
    :cond_5a
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasIsInWishList()Z

    .line 1373
    .line 1374
    .line 1375
    move-result v1

    .line 1376
    if-eqz v1, :cond_5b

    .line 1377
    .line 1378
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getIsInWishList()Z

    .line 1379
    .line 1380
    .line 1381
    move-result v1

    .line 1382
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getIsInWishList()Z

    .line 1383
    .line 1384
    .line 1385
    move-result v2

    .line 1386
    if-eq v1, v2, :cond_5b

    .line 1387
    .line 1388
    return v3

    .line 1389
    :cond_5b
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasRadioStationIdentifier()Z

    .line 1390
    .line 1391
    .line 1392
    move-result v1

    .line 1393
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasRadioStationIdentifier()Z

    .line 1394
    .line 1395
    .line 1396
    move-result v2

    .line 1397
    if-eq v1, v2, :cond_5c

    .line 1398
    .line 1399
    return v3

    .line 1400
    :cond_5c
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasRadioStationIdentifier()Z

    .line 1401
    .line 1402
    .line 1403
    move-result v1

    .line 1404
    if-eqz v1, :cond_5d

    .line 1405
    .line 1406
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getRadioStationIdentifier()J

    .line 1407
    .line 1408
    .line 1409
    move-result-wide v1

    .line 1410
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getRadioStationIdentifier()J

    .line 1411
    .line 1412
    .line 1413
    move-result-wide v4

    .line 1414
    cmp-long v1, v1, v4

    .line 1415
    .line 1416
    if-eqz v1, :cond_5d

    .line 1417
    .line 1418
    return v3

    .line 1419
    :cond_5d
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasRadioStationName()Z

    .line 1420
    .line 1421
    .line 1422
    move-result v1

    .line 1423
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasRadioStationName()Z

    .line 1424
    .line 1425
    .line 1426
    move-result v2

    .line 1427
    if-eq v1, v2, :cond_5e

    .line 1428
    .line 1429
    return v3

    .line 1430
    :cond_5e
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasRadioStationName()Z

    .line 1431
    .line 1432
    .line 1433
    move-result v1

    .line 1434
    if-eqz v1, :cond_5f

    .line 1435
    .line 1436
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getRadioStationName()Ljava/lang/String;

    .line 1437
    .line 1438
    .line 1439
    move-result-object v1

    .line 1440
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getRadioStationName()Ljava/lang/String;

    .line 1441
    .line 1442
    .line 1443
    move-result-object v2

    .line 1444
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1445
    .line 1446
    .line 1447
    move-result v1

    .line 1448
    if-nez v1, :cond_5f

    .line 1449
    .line 1450
    return v3

    .line 1451
    :cond_5f
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasRadioStationString()Z

    .line 1452
    .line 1453
    .line 1454
    move-result v1

    .line 1455
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasRadioStationString()Z

    .line 1456
    .line 1457
    .line 1458
    move-result v2

    .line 1459
    if-eq v1, v2, :cond_60

    .line 1460
    .line 1461
    return v3

    .line 1462
    :cond_60
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasRadioStationString()Z

    .line 1463
    .line 1464
    .line 1465
    move-result v1

    .line 1466
    if-eqz v1, :cond_61

    .line 1467
    .line 1468
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getRadioStationString()Ljava/lang/String;

    .line 1469
    .line 1470
    .line 1471
    move-result-object v1

    .line 1472
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getRadioStationString()Ljava/lang/String;

    .line 1473
    .line 1474
    .line 1475
    move-result-object v2

    .line 1476
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1477
    .line 1478
    .line 1479
    move-result v1

    .line 1480
    if-nez v1, :cond_61

    .line 1481
    .line 1482
    return v3

    .line 1483
    :cond_61
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasITunesStoreIdentifier()Z

    .line 1484
    .line 1485
    .line 1486
    move-result v1

    .line 1487
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasITunesStoreIdentifier()Z

    .line 1488
    .line 1489
    .line 1490
    move-result v2

    .line 1491
    if-eq v1, v2, :cond_62

    .line 1492
    .line 1493
    return v3

    .line 1494
    :cond_62
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasITunesStoreIdentifier()Z

    .line 1495
    .line 1496
    .line 1497
    move-result v1

    .line 1498
    if-eqz v1, :cond_63

    .line 1499
    .line 1500
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getITunesStoreIdentifier()J

    .line 1501
    .line 1502
    .line 1503
    move-result-wide v1

    .line 1504
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getITunesStoreIdentifier()J

    .line 1505
    .line 1506
    .line 1507
    move-result-wide v4

    .line 1508
    cmp-long v1, v1, v4

    .line 1509
    .line 1510
    if-eqz v1, :cond_63

    .line 1511
    .line 1512
    return v3

    .line 1513
    :cond_63
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasITunesStoreSubscriptionIdentifier()Z

    .line 1514
    .line 1515
    .line 1516
    move-result v1

    .line 1517
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasITunesStoreSubscriptionIdentifier()Z

    .line 1518
    .line 1519
    .line 1520
    move-result v2

    .line 1521
    if-eq v1, v2, :cond_64

    .line 1522
    .line 1523
    return v3

    .line 1524
    :cond_64
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasITunesStoreSubscriptionIdentifier()Z

    .line 1525
    .line 1526
    .line 1527
    move-result v1

    .line 1528
    if-eqz v1, :cond_65

    .line 1529
    .line 1530
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getITunesStoreSubscriptionIdentifier()J

    .line 1531
    .line 1532
    .line 1533
    move-result-wide v1

    .line 1534
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getITunesStoreSubscriptionIdentifier()J

    .line 1535
    .line 1536
    .line 1537
    move-result-wide v4

    .line 1538
    cmp-long v1, v1, v4

    .line 1539
    .line 1540
    if-eqz v1, :cond_65

    .line 1541
    .line 1542
    return v3

    .line 1543
    :cond_65
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasITunesStoreArtistIdentifier()Z

    .line 1544
    .line 1545
    .line 1546
    move-result v1

    .line 1547
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasITunesStoreArtistIdentifier()Z

    .line 1548
    .line 1549
    .line 1550
    move-result v2

    .line 1551
    if-eq v1, v2, :cond_66

    .line 1552
    .line 1553
    return v3

    .line 1554
    :cond_66
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasITunesStoreArtistIdentifier()Z

    .line 1555
    .line 1556
    .line 1557
    move-result v1

    .line 1558
    if-eqz v1, :cond_67

    .line 1559
    .line 1560
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getITunesStoreArtistIdentifier()J

    .line 1561
    .line 1562
    .line 1563
    move-result-wide v1

    .line 1564
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getITunesStoreArtistIdentifier()J

    .line 1565
    .line 1566
    .line 1567
    move-result-wide v4

    .line 1568
    cmp-long v1, v1, v4

    .line 1569
    .line 1570
    if-eqz v1, :cond_67

    .line 1571
    .line 1572
    return v3

    .line 1573
    :cond_67
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasITunesStoreAlbumIdentifier()Z

    .line 1574
    .line 1575
    .line 1576
    move-result v1

    .line 1577
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasITunesStoreAlbumIdentifier()Z

    .line 1578
    .line 1579
    .line 1580
    move-result v2

    .line 1581
    if-eq v1, v2, :cond_68

    .line 1582
    .line 1583
    return v3

    .line 1584
    :cond_68
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasITunesStoreAlbumIdentifier()Z

    .line 1585
    .line 1586
    .line 1587
    move-result v1

    .line 1588
    if-eqz v1, :cond_69

    .line 1589
    .line 1590
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getITunesStoreAlbumIdentifier()J

    .line 1591
    .line 1592
    .line 1593
    move-result-wide v1

    .line 1594
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getITunesStoreAlbumIdentifier()J

    .line 1595
    .line 1596
    .line 1597
    move-result-wide v4

    .line 1598
    cmp-long v1, v1, v4

    .line 1599
    .line 1600
    if-eqz v1, :cond_69

    .line 1601
    .line 1602
    return v3

    .line 1603
    :cond_69
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasPurchaseInfoData()Z

    .line 1604
    .line 1605
    .line 1606
    move-result v1

    .line 1607
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasPurchaseInfoData()Z

    .line 1608
    .line 1609
    .line 1610
    move-result v2

    .line 1611
    if-eq v1, v2, :cond_6a

    .line 1612
    .line 1613
    return v3

    .line 1614
    :cond_6a
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasPurchaseInfoData()Z

    .line 1615
    .line 1616
    .line 1617
    move-result v1

    .line 1618
    if-eqz v1, :cond_6b

    .line 1619
    .line 1620
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getPurchaseInfoData()Lcom/google/protobuf/h;

    .line 1621
    .line 1622
    .line 1623
    move-result-object v1

    .line 1624
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getPurchaseInfoData()Lcom/google/protobuf/h;

    .line 1625
    .line 1626
    .line 1627
    move-result-object v2

    .line 1628
    invoke-virtual {v1, v2}, Lcom/google/protobuf/h;->equals(Ljava/lang/Object;)Z

    .line 1629
    .line 1630
    .line 1631
    move-result v1

    .line 1632
    if-nez v1, :cond_6b

    .line 1633
    .line 1634
    return v3

    .line 1635
    :cond_6b
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasDefaultPlaybackRate()Z

    .line 1636
    .line 1637
    .line 1638
    move-result v1

    .line 1639
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasDefaultPlaybackRate()Z

    .line 1640
    .line 1641
    .line 1642
    move-result v2

    .line 1643
    if-eq v1, v2, :cond_6c

    .line 1644
    .line 1645
    return v3

    .line 1646
    :cond_6c
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasDefaultPlaybackRate()Z

    .line 1647
    .line 1648
    .line 1649
    move-result v1

    .line 1650
    if-eqz v1, :cond_6d

    .line 1651
    .line 1652
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getDefaultPlaybackRate()F

    .line 1653
    .line 1654
    .line 1655
    move-result v1

    .line 1656
    invoke-static {v1}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 1657
    .line 1658
    .line 1659
    move-result v1

    .line 1660
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getDefaultPlaybackRate()F

    .line 1661
    .line 1662
    .line 1663
    move-result v2

    .line 1664
    invoke-static {v2}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 1665
    .line 1666
    .line 1667
    move-result v2

    .line 1668
    if-eq v1, v2, :cond_6d

    .line 1669
    .line 1670
    return v3

    .line 1671
    :cond_6d
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasDownloadState()Z

    .line 1672
    .line 1673
    .line 1674
    move-result v1

    .line 1675
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasDownloadState()Z

    .line 1676
    .line 1677
    .line 1678
    move-result v2

    .line 1679
    if-eq v1, v2, :cond_6e

    .line 1680
    .line 1681
    return v3

    .line 1682
    :cond_6e
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasDownloadState()Z

    .line 1683
    .line 1684
    .line 1685
    move-result v1

    .line 1686
    if-eqz v1, :cond_6f

    .line 1687
    .line 1688
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getDownloadState()I

    .line 1689
    .line 1690
    .line 1691
    move-result v1

    .line 1692
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getDownloadState()I

    .line 1693
    .line 1694
    .line 1695
    move-result v2

    .line 1696
    if-eq v1, v2, :cond_6f

    .line 1697
    .line 1698
    return v3

    .line 1699
    :cond_6f
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasDownloadProgress()Z

    .line 1700
    .line 1701
    .line 1702
    move-result v1

    .line 1703
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasDownloadProgress()Z

    .line 1704
    .line 1705
    .line 1706
    move-result v2

    .line 1707
    if-eq v1, v2, :cond_70

    .line 1708
    .line 1709
    return v3

    .line 1710
    :cond_70
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasDownloadProgress()Z

    .line 1711
    .line 1712
    .line 1713
    move-result v1

    .line 1714
    if-eqz v1, :cond_71

    .line 1715
    .line 1716
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getDownloadProgress()F

    .line 1717
    .line 1718
    .line 1719
    move-result v1

    .line 1720
    invoke-static {v1}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 1721
    .line 1722
    .line 1723
    move-result v1

    .line 1724
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getDownloadProgress()F

    .line 1725
    .line 1726
    .line 1727
    move-result v2

    .line 1728
    invoke-static {v2}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 1729
    .line 1730
    .line 1731
    move-result v2

    .line 1732
    if-eq v1, v2, :cond_71

    .line 1733
    .line 1734
    return v3

    .line 1735
    :cond_71
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasAppMetricsData()Z

    .line 1736
    .line 1737
    .line 1738
    move-result v1

    .line 1739
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasAppMetricsData()Z

    .line 1740
    .line 1741
    .line 1742
    move-result v2

    .line 1743
    if-eq v1, v2, :cond_72

    .line 1744
    .line 1745
    return v3

    .line 1746
    :cond_72
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasAppMetricsData()Z

    .line 1747
    .line 1748
    .line 1749
    move-result v1

    .line 1750
    if-eqz v1, :cond_73

    .line 1751
    .line 1752
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getAppMetricsData()Lcom/google/protobuf/h;

    .line 1753
    .line 1754
    .line 1755
    move-result-object v1

    .line 1756
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getAppMetricsData()Lcom/google/protobuf/h;

    .line 1757
    .line 1758
    .line 1759
    move-result-object v2

    .line 1760
    invoke-virtual {v1, v2}, Lcom/google/protobuf/h;->equals(Ljava/lang/Object;)Z

    .line 1761
    .line 1762
    .line 1763
    move-result v1

    .line 1764
    if-nez v1, :cond_73

    .line 1765
    .line 1766
    return v3

    .line 1767
    :cond_73
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasSeriesName()Z

    .line 1768
    .line 1769
    .line 1770
    move-result v1

    .line 1771
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasSeriesName()Z

    .line 1772
    .line 1773
    .line 1774
    move-result v2

    .line 1775
    if-eq v1, v2, :cond_74

    .line 1776
    .line 1777
    return v3

    .line 1778
    :cond_74
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasSeriesName()Z

    .line 1779
    .line 1780
    .line 1781
    move-result v1

    .line 1782
    if-eqz v1, :cond_75

    .line 1783
    .line 1784
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getSeriesName()Ljava/lang/String;

    .line 1785
    .line 1786
    .line 1787
    move-result-object v1

    .line 1788
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getSeriesName()Ljava/lang/String;

    .line 1789
    .line 1790
    .line 1791
    move-result-object v2

    .line 1792
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1793
    .line 1794
    .line 1795
    move-result v1

    .line 1796
    if-nez v1, :cond_75

    .line 1797
    .line 1798
    return v3

    .line 1799
    :cond_75
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasMediaType()Z

    .line 1800
    .line 1801
    .line 1802
    move-result v1

    .line 1803
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasMediaType()Z

    .line 1804
    .line 1805
    .line 1806
    move-result v2

    .line 1807
    if-eq v1, v2, :cond_76

    .line 1808
    .line 1809
    return v3

    .line 1810
    :cond_76
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasMediaType()Z

    .line 1811
    .line 1812
    .line 1813
    move-result v1

    .line 1814
    if-eqz v1, :cond_77

    .line 1815
    .line 1816
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getMediaType()I

    .line 1817
    .line 1818
    .line 1819
    move-result v1

    .line 1820
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getMediaType()I

    .line 1821
    .line 1822
    .line 1823
    move-result v2

    .line 1824
    if-eq v1, v2, :cond_77

    .line 1825
    .line 1826
    return v3

    .line 1827
    :cond_77
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasMediaSubType()Z

    .line 1828
    .line 1829
    .line 1830
    move-result v1

    .line 1831
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasMediaSubType()Z

    .line 1832
    .line 1833
    .line 1834
    move-result v2

    .line 1835
    if-eq v1, v2, :cond_78

    .line 1836
    .line 1837
    return v3

    .line 1838
    :cond_78
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasMediaSubType()Z

    .line 1839
    .line 1840
    .line 1841
    move-result v1

    .line 1842
    if-eqz v1, :cond_79

    .line 1843
    .line 1844
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getMediaSubType()I

    .line 1845
    .line 1846
    .line 1847
    move-result v1

    .line 1848
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getMediaSubType()I

    .line 1849
    .line 1850
    .line 1851
    move-result v2

    .line 1852
    if-eq v1, v2, :cond_79

    .line 1853
    .line 1854
    return v3

    .line 1855
    :cond_79
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasNowPlayingInfoData()Z

    .line 1856
    .line 1857
    .line 1858
    move-result v1

    .line 1859
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasNowPlayingInfoData()Z

    .line 1860
    .line 1861
    .line 1862
    move-result v2

    .line 1863
    if-eq v1, v2, :cond_7a

    .line 1864
    .line 1865
    return v3

    .line 1866
    :cond_7a
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasNowPlayingInfoData()Z

    .line 1867
    .line 1868
    .line 1869
    move-result v1

    .line 1870
    if-eqz v1, :cond_7b

    .line 1871
    .line 1872
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getNowPlayingInfoData()Lcom/google/protobuf/h;

    .line 1873
    .line 1874
    .line 1875
    move-result-object v1

    .line 1876
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getNowPlayingInfoData()Lcom/google/protobuf/h;

    .line 1877
    .line 1878
    .line 1879
    move-result-object v2

    .line 1880
    invoke-virtual {v1, v2}, Lcom/google/protobuf/h;->equals(Ljava/lang/Object;)Z

    .line 1881
    .line 1882
    .line 1883
    move-result v1

    .line 1884
    if-nez v1, :cond_7b

    .line 1885
    .line 1886
    return v3

    .line 1887
    :cond_7b
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasUserInfoData()Z

    .line 1888
    .line 1889
    .line 1890
    move-result v1

    .line 1891
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasUserInfoData()Z

    .line 1892
    .line 1893
    .line 1894
    move-result v2

    .line 1895
    if-eq v1, v2, :cond_7c

    .line 1896
    .line 1897
    return v3

    .line 1898
    :cond_7c
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasUserInfoData()Z

    .line 1899
    .line 1900
    .line 1901
    move-result v1

    .line 1902
    if-eqz v1, :cond_7d

    .line 1903
    .line 1904
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getUserInfoData()Lcom/google/protobuf/h;

    .line 1905
    .line 1906
    .line 1907
    move-result-object v1

    .line 1908
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getUserInfoData()Lcom/google/protobuf/h;

    .line 1909
    .line 1910
    .line 1911
    move-result-object v2

    .line 1912
    invoke-virtual {v1, v2}, Lcom/google/protobuf/h;->equals(Ljava/lang/Object;)Z

    .line 1913
    .line 1914
    .line 1915
    move-result v1

    .line 1916
    if-nez v1, :cond_7d

    .line 1917
    .line 1918
    return v3

    .line 1919
    :cond_7d
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasIsSteerable()Z

    .line 1920
    .line 1921
    .line 1922
    move-result v1

    .line 1923
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasIsSteerable()Z

    .line 1924
    .line 1925
    .line 1926
    move-result v2

    .line 1927
    if-eq v1, v2, :cond_7e

    .line 1928
    .line 1929
    return v3

    .line 1930
    :cond_7e
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasIsSteerable()Z

    .line 1931
    .line 1932
    .line 1933
    move-result v1

    .line 1934
    if-eqz v1, :cond_7f

    .line 1935
    .line 1936
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getIsSteerable()Z

    .line 1937
    .line 1938
    .line 1939
    move-result v1

    .line 1940
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getIsSteerable()Z

    .line 1941
    .line 1942
    .line 1943
    move-result v2

    .line 1944
    if-eq v1, v2, :cond_7f

    .line 1945
    .line 1946
    return v3

    .line 1947
    :cond_7f
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasArtworkURL()Z

    .line 1948
    .line 1949
    .line 1950
    move-result v1

    .line 1951
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasArtworkURL()Z

    .line 1952
    .line 1953
    .line 1954
    move-result v2

    .line 1955
    if-eq v1, v2, :cond_80

    .line 1956
    .line 1957
    return v3

    .line 1958
    :cond_80
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasArtworkURL()Z

    .line 1959
    .line 1960
    .line 1961
    move-result v1

    .line 1962
    if-eqz v1, :cond_81

    .line 1963
    .line 1964
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getArtworkURL()Ljava/lang/String;

    .line 1965
    .line 1966
    .line 1967
    move-result-object v1

    .line 1968
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getArtworkURL()Ljava/lang/String;

    .line 1969
    .line 1970
    .line 1971
    move-result-object v2

    .line 1972
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1973
    .line 1974
    .line 1975
    move-result v1

    .line 1976
    if-nez v1, :cond_81

    .line 1977
    .line 1978
    return v3

    .line 1979
    :cond_81
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasLyricsURL()Z

    .line 1980
    .line 1981
    .line 1982
    move-result v1

    .line 1983
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasLyricsURL()Z

    .line 1984
    .line 1985
    .line 1986
    move-result v2

    .line 1987
    if-eq v1, v2, :cond_82

    .line 1988
    .line 1989
    return v3

    .line 1990
    :cond_82
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasLyricsURL()Z

    .line 1991
    .line 1992
    .line 1993
    move-result v1

    .line 1994
    if-eqz v1, :cond_83

    .line 1995
    .line 1996
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getLyricsURL()Ljava/lang/String;

    .line 1997
    .line 1998
    .line 1999
    move-result-object v1

    .line 2000
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getLyricsURL()Ljava/lang/String;

    .line 2001
    .line 2002
    .line 2003
    move-result-object v2

    .line 2004
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 2005
    .line 2006
    .line 2007
    move-result v1

    .line 2008
    if-nez v1, :cond_83

    .line 2009
    .line 2010
    return v3

    .line 2011
    :cond_83
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasDeviceSpecificUserInfoData()Z

    .line 2012
    .line 2013
    .line 2014
    move-result v1

    .line 2015
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasDeviceSpecificUserInfoData()Z

    .line 2016
    .line 2017
    .line 2018
    move-result v2

    .line 2019
    if-eq v1, v2, :cond_84

    .line 2020
    .line 2021
    return v3

    .line 2022
    :cond_84
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasDeviceSpecificUserInfoData()Z

    .line 2023
    .line 2024
    .line 2025
    move-result v1

    .line 2026
    if-eqz v1, :cond_85

    .line 2027
    .line 2028
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getDeviceSpecificUserInfoData()Lcom/google/protobuf/h;

    .line 2029
    .line 2030
    .line 2031
    move-result-object v1

    .line 2032
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getDeviceSpecificUserInfoData()Lcom/google/protobuf/h;

    .line 2033
    .line 2034
    .line 2035
    move-result-object v2

    .line 2036
    invoke-virtual {v1, v2}, Lcom/google/protobuf/h;->equals(Ljava/lang/Object;)Z

    .line 2037
    .line 2038
    .line 2039
    move-result v1

    .line 2040
    if-nez v1, :cond_85

    .line 2041
    .line 2042
    return v3

    .line 2043
    :cond_85
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasCollectionInfoData()Z

    .line 2044
    .line 2045
    .line 2046
    move-result v1

    .line 2047
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasCollectionInfoData()Z

    .line 2048
    .line 2049
    .line 2050
    move-result v2

    .line 2051
    if-eq v1, v2, :cond_86

    .line 2052
    .line 2053
    return v3

    .line 2054
    :cond_86
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasCollectionInfoData()Z

    .line 2055
    .line 2056
    .line 2057
    move-result v1

    .line 2058
    if-eqz v1, :cond_87

    .line 2059
    .line 2060
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getCollectionInfoData()Lcom/google/protobuf/h;

    .line 2061
    .line 2062
    .line 2063
    move-result-object v1

    .line 2064
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getCollectionInfoData()Lcom/google/protobuf/h;

    .line 2065
    .line 2066
    .line 2067
    move-result-object v2

    .line 2068
    invoke-virtual {v1, v2}, Lcom/google/protobuf/h;->equals(Ljava/lang/Object;)Z

    .line 2069
    .line 2070
    .line 2071
    move-result v1

    .line 2072
    if-nez v1, :cond_87

    .line 2073
    .line 2074
    return v3

    .line 2075
    :cond_87
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasElapsedTimeTimestamp()Z

    .line 2076
    .line 2077
    .line 2078
    move-result v1

    .line 2079
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasElapsedTimeTimestamp()Z

    .line 2080
    .line 2081
    .line 2082
    move-result v2

    .line 2083
    if-eq v1, v2, :cond_88

    .line 2084
    .line 2085
    return v3

    .line 2086
    :cond_88
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasElapsedTimeTimestamp()Z

    .line 2087
    .line 2088
    .line 2089
    move-result v1

    .line 2090
    if-eqz v1, :cond_89

    .line 2091
    .line 2092
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getElapsedTimeTimestamp()D

    .line 2093
    .line 2094
    .line 2095
    move-result-wide v1

    .line 2096
    invoke-static {v1, v2}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 2097
    .line 2098
    .line 2099
    move-result-wide v1

    .line 2100
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getElapsedTimeTimestamp()D

    .line 2101
    .line 2102
    .line 2103
    move-result-wide v4

    .line 2104
    invoke-static {v4, v5}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 2105
    .line 2106
    .line 2107
    move-result-wide v4

    .line 2108
    cmp-long v1, v1, v4

    .line 2109
    .line 2110
    if-eqz v1, :cond_89

    .line 2111
    .line 2112
    return v3

    .line 2113
    :cond_89
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasInferredTimestamp()Z

    .line 2114
    .line 2115
    .line 2116
    move-result v1

    .line 2117
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasInferredTimestamp()Z

    .line 2118
    .line 2119
    .line 2120
    move-result v2

    .line 2121
    if-eq v1, v2, :cond_8a

    .line 2122
    .line 2123
    return v3

    .line 2124
    :cond_8a
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasInferredTimestamp()Z

    .line 2125
    .line 2126
    .line 2127
    move-result v1

    .line 2128
    if-eqz v1, :cond_8b

    .line 2129
    .line 2130
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getInferredTimestamp()D

    .line 2131
    .line 2132
    .line 2133
    move-result-wide v1

    .line 2134
    invoke-static {v1, v2}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 2135
    .line 2136
    .line 2137
    move-result-wide v1

    .line 2138
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getInferredTimestamp()D

    .line 2139
    .line 2140
    .line 2141
    move-result-wide v4

    .line 2142
    invoke-static {v4, v5}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 2143
    .line 2144
    .line 2145
    move-result-wide v4

    .line 2146
    cmp-long v1, v1, v4

    .line 2147
    .line 2148
    if-eqz v1, :cond_8b

    .line 2149
    .line 2150
    return v3

    .line 2151
    :cond_8b
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasServiceIdentifier()Z

    .line 2152
    .line 2153
    .line 2154
    move-result v1

    .line 2155
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasServiceIdentifier()Z

    .line 2156
    .line 2157
    .line 2158
    move-result v2

    .line 2159
    if-eq v1, v2, :cond_8c

    .line 2160
    .line 2161
    return v3

    .line 2162
    :cond_8c
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasServiceIdentifier()Z

    .line 2163
    .line 2164
    .line 2165
    move-result v1

    .line 2166
    if-eqz v1, :cond_8d

    .line 2167
    .line 2168
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getServiceIdentifier()Ljava/lang/String;

    .line 2169
    .line 2170
    .line 2171
    move-result-object v1

    .line 2172
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getServiceIdentifier()Ljava/lang/String;

    .line 2173
    .line 2174
    .line 2175
    move-result-object v2

    .line 2176
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 2177
    .line 2178
    .line 2179
    move-result v1

    .line 2180
    if-nez v1, :cond_8d

    .line 2181
    .line 2182
    return v3

    .line 2183
    :cond_8d
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasArtworkDataWidthDeprecated()Z

    .line 2184
    .line 2185
    .line 2186
    move-result v1

    .line 2187
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasArtworkDataWidthDeprecated()Z

    .line 2188
    .line 2189
    .line 2190
    move-result v2

    .line 2191
    if-eq v1, v2, :cond_8e

    .line 2192
    .line 2193
    return v3

    .line 2194
    :cond_8e
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasArtworkDataWidthDeprecated()Z

    .line 2195
    .line 2196
    .line 2197
    move-result v1

    .line 2198
    if-eqz v1, :cond_8f

    .line 2199
    .line 2200
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getArtworkDataWidthDeprecated()I

    .line 2201
    .line 2202
    .line 2203
    move-result v1

    .line 2204
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getArtworkDataWidthDeprecated()I

    .line 2205
    .line 2206
    .line 2207
    move-result v2

    .line 2208
    if-eq v1, v2, :cond_8f

    .line 2209
    .line 2210
    return v3

    .line 2211
    :cond_8f
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasArtworkDataHeightDeprecated()Z

    .line 2212
    .line 2213
    .line 2214
    move-result v1

    .line 2215
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasArtworkDataHeightDeprecated()Z

    .line 2216
    .line 2217
    .line 2218
    move-result v2

    .line 2219
    if-eq v1, v2, :cond_90

    .line 2220
    .line 2221
    return v3

    .line 2222
    :cond_90
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasArtworkDataHeightDeprecated()Z

    .line 2223
    .line 2224
    .line 2225
    move-result v1

    .line 2226
    if-eqz v1, :cond_91

    .line 2227
    .line 2228
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getArtworkDataHeightDeprecated()I

    .line 2229
    .line 2230
    .line 2231
    move-result v1

    .line 2232
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getArtworkDataHeightDeprecated()I

    .line 2233
    .line 2234
    .line 2235
    move-result v2

    .line 2236
    if-eq v1, v2, :cond_91

    .line 2237
    .line 2238
    return v3

    .line 2239
    :cond_91
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasCurrentPlaybackDateData()Z

    .line 2240
    .line 2241
    .line 2242
    move-result v1

    .line 2243
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasCurrentPlaybackDateData()Z

    .line 2244
    .line 2245
    .line 2246
    move-result v2

    .line 2247
    if-eq v1, v2, :cond_92

    .line 2248
    .line 2249
    return v3

    .line 2250
    :cond_92
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasCurrentPlaybackDateData()Z

    .line 2251
    .line 2252
    .line 2253
    move-result v1

    .line 2254
    if-eqz v1, :cond_93

    .line 2255
    .line 2256
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getCurrentPlaybackDateData()Lcom/google/protobuf/h;

    .line 2257
    .line 2258
    .line 2259
    move-result-object v1

    .line 2260
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getCurrentPlaybackDateData()Lcom/google/protobuf/h;

    .line 2261
    .line 2262
    .line 2263
    move-result-object v2

    .line 2264
    invoke-virtual {v1, v2}, Lcom/google/protobuf/h;->equals(Ljava/lang/Object;)Z

    .line 2265
    .line 2266
    .line 2267
    move-result v1

    .line 2268
    if-nez v1, :cond_93

    .line 2269
    .line 2270
    return v3

    .line 2271
    :cond_93
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasArtworkIdentifier()Z

    .line 2272
    .line 2273
    .line 2274
    move-result v1

    .line 2275
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasArtworkIdentifier()Z

    .line 2276
    .line 2277
    .line 2278
    move-result v2

    .line 2279
    if-eq v1, v2, :cond_94

    .line 2280
    .line 2281
    return v3

    .line 2282
    :cond_94
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasArtworkIdentifier()Z

    .line 2283
    .line 2284
    .line 2285
    move-result v1

    .line 2286
    if-eqz v1, :cond_95

    .line 2287
    .line 2288
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getArtworkIdentifier()Ljava/lang/String;

    .line 2289
    .line 2290
    .line 2291
    move-result-object v1

    .line 2292
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getArtworkIdentifier()Ljava/lang/String;

    .line 2293
    .line 2294
    .line 2295
    move-result-object v2

    .line 2296
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 2297
    .line 2298
    .line 2299
    move-result v1

    .line 2300
    if-nez v1, :cond_95

    .line 2301
    .line 2302
    return v3

    .line 2303
    :cond_95
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasIsLoading()Z

    .line 2304
    .line 2305
    .line 2306
    move-result v1

    .line 2307
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasIsLoading()Z

    .line 2308
    .line 2309
    .line 2310
    move-result v2

    .line 2311
    if-eq v1, v2, :cond_96

    .line 2312
    .line 2313
    return v3

    .line 2314
    :cond_96
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasIsLoading()Z

    .line 2315
    .line 2316
    .line 2317
    move-result v1

    .line 2318
    if-eqz v1, :cond_97

    .line 2319
    .line 2320
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getIsLoading()Z

    .line 2321
    .line 2322
    .line 2323
    move-result v1

    .line 2324
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getIsLoading()Z

    .line 2325
    .line 2326
    .line 2327
    move-result v2

    .line 2328
    if-eq v1, v2, :cond_97

    .line 2329
    .line 2330
    return v3

    .line 2331
    :cond_97
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasArtworkURLTemplatesData()Z

    .line 2332
    .line 2333
    .line 2334
    move-result v1

    .line 2335
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasArtworkURLTemplatesData()Z

    .line 2336
    .line 2337
    .line 2338
    move-result v2

    .line 2339
    if-eq v1, v2, :cond_98

    .line 2340
    .line 2341
    return v3

    .line 2342
    :cond_98
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasArtworkURLTemplatesData()Z

    .line 2343
    .line 2344
    .line 2345
    move-result v1

    .line 2346
    if-eqz v1, :cond_99

    .line 2347
    .line 2348
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getArtworkURLTemplatesData()Lcom/google/protobuf/h;

    .line 2349
    .line 2350
    .line 2351
    move-result-object v1

    .line 2352
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getArtworkURLTemplatesData()Lcom/google/protobuf/h;

    .line 2353
    .line 2354
    .line 2355
    move-result-object v2

    .line 2356
    invoke-virtual {v1, v2}, Lcom/google/protobuf/h;->equals(Ljava/lang/Object;)Z

    .line 2357
    .line 2358
    .line 2359
    move-result v1

    .line 2360
    if-nez v1, :cond_99

    .line 2361
    .line 2362
    return v3

    .line 2363
    :cond_99
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasLegacyUniqueIdentifier()Z

    .line 2364
    .line 2365
    .line 2366
    move-result v1

    .line 2367
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasLegacyUniqueIdentifier()Z

    .line 2368
    .line 2369
    .line 2370
    move-result v2

    .line 2371
    if-eq v1, v2, :cond_9a

    .line 2372
    .line 2373
    return v3

    .line 2374
    :cond_9a
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasLegacyUniqueIdentifier()Z

    .line 2375
    .line 2376
    .line 2377
    move-result v1

    .line 2378
    if-eqz v1, :cond_9b

    .line 2379
    .line 2380
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getLegacyUniqueIdentifier()J

    .line 2381
    .line 2382
    .line 2383
    move-result-wide v1

    .line 2384
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getLegacyUniqueIdentifier()J

    .line 2385
    .line 2386
    .line 2387
    move-result-wide v4

    .line 2388
    cmp-long v1, v1, v4

    .line 2389
    .line 2390
    if-eqz v1, :cond_9b

    .line 2391
    .line 2392
    return v3

    .line 2393
    :cond_9b
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasEpisodeType()Z

    .line 2394
    .line 2395
    .line 2396
    move-result v1

    .line 2397
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasEpisodeType()Z

    .line 2398
    .line 2399
    .line 2400
    move-result v2

    .line 2401
    if-eq v1, v2, :cond_9c

    .line 2402
    .line 2403
    return v3

    .line 2404
    :cond_9c
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasEpisodeType()Z

    .line 2405
    .line 2406
    .line 2407
    move-result v1

    .line 2408
    if-eqz v1, :cond_9d

    .line 2409
    .line 2410
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getEpisodeType()I

    .line 2411
    .line 2412
    .line 2413
    move-result v1

    .line 2414
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getEpisodeType()I

    .line 2415
    .line 2416
    .line 2417
    move-result v2

    .line 2418
    if-eq v1, v2, :cond_9d

    .line 2419
    .line 2420
    return v3

    .line 2421
    :cond_9d
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasArtworkFileURL()Z

    .line 2422
    .line 2423
    .line 2424
    move-result v1

    .line 2425
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasArtworkFileURL()Z

    .line 2426
    .line 2427
    .line 2428
    move-result v2

    .line 2429
    if-eq v1, v2, :cond_9e

    .line 2430
    .line 2431
    return v3

    .line 2432
    :cond_9e
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasArtworkFileURL()Z

    .line 2433
    .line 2434
    .line 2435
    move-result v1

    .line 2436
    if-eqz v1, :cond_9f

    .line 2437
    .line 2438
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getArtworkFileURL()Ljava/lang/String;

    .line 2439
    .line 2440
    .line 2441
    move-result-object v1

    .line 2442
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getArtworkFileURL()Ljava/lang/String;

    .line 2443
    .line 2444
    .line 2445
    move-result-object v2

    .line 2446
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 2447
    .line 2448
    .line 2449
    move-result v1

    .line 2450
    if-nez v1, :cond_9f

    .line 2451
    .line 2452
    return v3

    .line 2453
    :cond_9f
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasBrandIdentifier()Z

    .line 2454
    .line 2455
    .line 2456
    move-result v1

    .line 2457
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasBrandIdentifier()Z

    .line 2458
    .line 2459
    .line 2460
    move-result v2

    .line 2461
    if-eq v1, v2, :cond_a0

    .line 2462
    .line 2463
    return v3

    .line 2464
    :cond_a0
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasBrandIdentifier()Z

    .line 2465
    .line 2466
    .line 2467
    move-result v1

    .line 2468
    if-eqz v1, :cond_a1

    .line 2469
    .line 2470
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getBrandIdentifier()Ljava/lang/String;

    .line 2471
    .line 2472
    .line 2473
    move-result-object v1

    .line 2474
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getBrandIdentifier()Ljava/lang/String;

    .line 2475
    .line 2476
    .line 2477
    move-result-object v2

    .line 2478
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 2479
    .line 2480
    .line 2481
    move-result v1

    .line 2482
    if-nez v1, :cond_a1

    .line 2483
    .line 2484
    return v3

    .line 2485
    :cond_a1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasLocalizedDurationString()Z

    .line 2486
    .line 2487
    .line 2488
    move-result v1

    .line 2489
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasLocalizedDurationString()Z

    .line 2490
    .line 2491
    .line 2492
    move-result v2

    .line 2493
    if-eq v1, v2, :cond_a2

    .line 2494
    .line 2495
    return v3

    .line 2496
    :cond_a2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasLocalizedDurationString()Z

    .line 2497
    .line 2498
    .line 2499
    move-result v1

    .line 2500
    if-eqz v1, :cond_a3

    .line 2501
    .line 2502
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getLocalizedDurationString()Ljava/lang/String;

    .line 2503
    .line 2504
    .line 2505
    move-result-object v1

    .line 2506
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getLocalizedDurationString()Ljava/lang/String;

    .line 2507
    .line 2508
    .line 2509
    move-result-object v2

    .line 2510
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 2511
    .line 2512
    .line 2513
    move-result v1

    .line 2514
    if-nez v1, :cond_a3

    .line 2515
    .line 2516
    return v3

    .line 2517
    :cond_a3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasAlbumYear()Z

    .line 2518
    .line 2519
    .line 2520
    move-result v1

    .line 2521
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasAlbumYear()Z

    .line 2522
    .line 2523
    .line 2524
    move-result v2

    .line 2525
    if-eq v1, v2, :cond_a4

    .line 2526
    .line 2527
    return v3

    .line 2528
    :cond_a4
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasAlbumYear()Z

    .line 2529
    .line 2530
    .line 2531
    move-result v1

    .line 2532
    if-eqz v1, :cond_a5

    .line 2533
    .line 2534
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getAlbumYear()Ljava/lang/String;

    .line 2535
    .line 2536
    .line 2537
    move-result-object v1

    .line 2538
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getAlbumYear()Ljava/lang/String;

    .line 2539
    .line 2540
    .line 2541
    move-result-object v2

    .line 2542
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 2543
    .line 2544
    .line 2545
    move-result v1

    .line 2546
    if-nez v1, :cond_a5

    .line 2547
    .line 2548
    return v3

    .line 2549
    :cond_a5
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasSongTraits()Z

    .line 2550
    .line 2551
    .line 2552
    move-result v1

    .line 2553
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasSongTraits()Z

    .line 2554
    .line 2555
    .line 2556
    move-result v2

    .line 2557
    if-eq v1, v2, :cond_a6

    .line 2558
    .line 2559
    return v3

    .line 2560
    :cond_a6
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasSongTraits()Z

    .line 2561
    .line 2562
    .line 2563
    move-result v1

    .line 2564
    if-eqz v1, :cond_a7

    .line 2565
    .line 2566
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->songTraits_:I

    .line 2567
    .line 2568
    iget v2, p1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->songTraits_:I

    .line 2569
    .line 2570
    if-eq v1, v2, :cond_a7

    .line 2571
    .line 2572
    return v3

    .line 2573
    :cond_a7
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasAlbumTraits()Z

    .line 2574
    .line 2575
    .line 2576
    move-result v1

    .line 2577
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasAlbumTraits()Z

    .line 2578
    .line 2579
    .line 2580
    move-result v2

    .line 2581
    if-eq v1, v2, :cond_a8

    .line 2582
    .line 2583
    return v3

    .line 2584
    :cond_a8
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasAlbumTraits()Z

    .line 2585
    .line 2586
    .line 2587
    move-result v1

    .line 2588
    if-eqz v1, :cond_a9

    .line 2589
    .line 2590
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->albumTraits_:I

    .line 2591
    .line 2592
    iget v2, p1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->albumTraits_:I

    .line 2593
    .line 2594
    if-eq v1, v2, :cond_a9

    .line 2595
    .line 2596
    return v3

    .line 2597
    :cond_a9
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasPlaylistTraits()Z

    .line 2598
    .line 2599
    .line 2600
    move-result v1

    .line 2601
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasPlaylistTraits()Z

    .line 2602
    .line 2603
    .line 2604
    move-result v2

    .line 2605
    if-eq v1, v2, :cond_aa

    .line 2606
    .line 2607
    return v3

    .line 2608
    :cond_aa
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasPlaylistTraits()Z

    .line 2609
    .line 2610
    .line 2611
    move-result v1

    .line 2612
    if-eqz v1, :cond_ab

    .line 2613
    .line 2614
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->playlistTraits_:I

    .line 2615
    .line 2616
    iget v2, p1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->playlistTraits_:I

    .line 2617
    .line 2618
    if-eq v1, v2, :cond_ab

    .line 2619
    .line 2620
    return v3

    .line 2621
    :cond_ab
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasPreferredFormat()Z

    .line 2622
    .line 2623
    .line 2624
    move-result v1

    .line 2625
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasPreferredFormat()Z

    .line 2626
    .line 2627
    .line 2628
    move-result v2

    .line 2629
    if-eq v1, v2, :cond_ac

    .line 2630
    .line 2631
    return v3

    .line 2632
    :cond_ac
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasPreferredFormat()Z

    .line 2633
    .line 2634
    .line 2635
    move-result v1

    .line 2636
    if-eqz v1, :cond_ad

    .line 2637
    .line 2638
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getPreferredFormat()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    .line 2639
    .line 2640
    .line 2641
    move-result-object v1

    .line 2642
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getPreferredFormat()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    .line 2643
    .line 2644
    .line 2645
    move-result-object v2

    .line 2646
    invoke-virtual {v1, v2}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->equals(Ljava/lang/Object;)Z

    .line 2647
    .line 2648
    .line 2649
    move-result v1

    .line 2650
    if-nez v1, :cond_ad

    .line 2651
    .line 2652
    return v3

    .line 2653
    :cond_ad
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasActiveFormat()Z

    .line 2654
    .line 2655
    .line 2656
    move-result v1

    .line 2657
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasActiveFormat()Z

    .line 2658
    .line 2659
    .line 2660
    move-result v2

    .line 2661
    if-eq v1, v2, :cond_ae

    .line 2662
    .line 2663
    return v3

    .line 2664
    :cond_ae
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasActiveFormat()Z

    .line 2665
    .line 2666
    .line 2667
    move-result v1

    .line 2668
    if-eqz v1, :cond_af

    .line 2669
    .line 2670
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getActiveFormat()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    .line 2671
    .line 2672
    .line 2673
    move-result-object v1

    .line 2674
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getActiveFormat()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    .line 2675
    .line 2676
    .line 2677
    move-result-object v2

    .line 2678
    invoke-virtual {v1, v2}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->equals(Ljava/lang/Object;)Z

    .line 2679
    .line 2680
    .line 2681
    move-result v1

    .line 2682
    if-nez v1, :cond_af

    .line 2683
    .line 2684
    return v3

    .line 2685
    :cond_af
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasActiveFormatJustification()Z

    .line 2686
    .line 2687
    .line 2688
    move-result v1

    .line 2689
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasActiveFormatJustification()Z

    .line 2690
    .line 2691
    .line 2692
    move-result v2

    .line 2693
    if-eq v1, v2, :cond_b0

    .line 2694
    .line 2695
    return v3

    .line 2696
    :cond_b0
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasActiveFormatJustification()Z

    .line 2697
    .line 2698
    .line 2699
    move-result v1

    .line 2700
    if-eqz v1, :cond_b1

    .line 2701
    .line 2702
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->activeFormatJustification_:I

    .line 2703
    .line 2704
    iget v2, p1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->activeFormatJustification_:I

    .line 2705
    .line 2706
    if-eq v1, v2, :cond_b1

    .line 2707
    .line 2708
    return v3

    .line 2709
    :cond_b1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasFormatTierPreference()Z

    .line 2710
    .line 2711
    .line 2712
    move-result v1

    .line 2713
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasFormatTierPreference()Z

    .line 2714
    .line 2715
    .line 2716
    move-result v2

    .line 2717
    if-eq v1, v2, :cond_b2

    .line 2718
    .line 2719
    return v3

    .line 2720
    :cond_b2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasFormatTierPreference()Z

    .line 2721
    .line 2722
    .line 2723
    move-result v1

    .line 2724
    if-eqz v1, :cond_b3

    .line 2725
    .line 2726
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->formatTierPreference_:I

    .line 2727
    .line 2728
    iget v2, p1, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->formatTierPreference_:I

    .line 2729
    .line 2730
    if-eq v1, v2, :cond_b3

    .line 2731
    .line 2732
    return v3

    .line 2733
    :cond_b3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasAudioRoute()Z

    .line 2734
    .line 2735
    .line 2736
    move-result v1

    .line 2737
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasAudioRoute()Z

    .line 2738
    .line 2739
    .line 2740
    move-result v2

    .line 2741
    if-eq v1, v2, :cond_b4

    .line 2742
    .line 2743
    return v3

    .line 2744
    :cond_b4
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasAudioRoute()Z

    .line 2745
    .line 2746
    .line 2747
    move-result v1

    .line 2748
    if-eqz v1, :cond_b5

    .line 2749
    .line 2750
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getAudioRoute()Lcom/apple/android/music/remoteclient/generated/AudioRouteProtobuf;

    .line 2751
    .line 2752
    .line 2753
    move-result-object v1

    .line 2754
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getAudioRoute()Lcom/apple/android/music/remoteclient/generated/AudioRouteProtobuf;

    .line 2755
    .line 2756
    .line 2757
    move-result-object v2

    .line 2758
    invoke-virtual {v1, v2}, Lcom/apple/android/music/remoteclient/generated/AudioRouteProtobuf;->equals(Ljava/lang/Object;)Z

    .line 2759
    .line 2760
    .line 2761
    move-result v1

    .line 2762
    if-nez v1, :cond_b5

    .line 2763
    .line 2764
    return v3

    .line 2765
    :cond_b5
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getAlternativeFormatsList()Ljava/util/List;

    .line 2766
    .line 2767
    .line 2768
    move-result-object v1

    .line 2769
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getAlternativeFormatsList()Ljava/util/List;

    .line 2770
    .line 2771
    .line 2772
    move-result-object v2

    .line 2773
    invoke-interface {v1, v2}, Ljava/util/List;->equals(Ljava/lang/Object;)Z

    .line 2774
    .line 2775
    .line 2776
    move-result v1

    .line 2777
    if-nez v1, :cond_b6

    .line 2778
    .line 2779
    return v3

    .line 2780
    :cond_b6
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasIsAdvertisement()Z

    .line 2781
    .line 2782
    .line 2783
    move-result v1

    .line 2784
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasIsAdvertisement()Z

    .line 2785
    .line 2786
    .line 2787
    move-result v2

    .line 2788
    if-eq v1, v2, :cond_b7

    .line 2789
    .line 2790
    return v3

    .line 2791
    :cond_b7
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasIsAdvertisement()Z

    .line 2792
    .line 2793
    .line 2794
    move-result v1

    .line 2795
    if-eqz v1, :cond_b8

    .line 2796
    .line 2797
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getIsAdvertisement()Z

    .line 2798
    .line 2799
    .line 2800
    move-result v1

    .line 2801
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getIsAdvertisement()Z

    .line 2802
    .line 2803
    .line 2804
    move-result v2

    .line 2805
    if-eq v1, v2, :cond_b8

    .line 2806
    .line 2807
    return v3

    .line 2808
    :cond_b8
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasHasAlternativeFormats()Z

    .line 2809
    .line 2810
    .line 2811
    move-result v1

    .line 2812
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasHasAlternativeFormats()Z

    .line 2813
    .line 2814
    .line 2815
    move-result v2

    .line 2816
    if-eq v1, v2, :cond_b9

    .line 2817
    .line 2818
    return v3

    .line 2819
    :cond_b9
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasHasAlternativeFormats()Z

    .line 2820
    .line 2821
    .line 2822
    move-result v1

    .line 2823
    if-eqz v1, :cond_ba

    .line 2824
    .line 2825
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getHasAlternativeFormats()Z

    .line 2826
    .line 2827
    .line 2828
    move-result v1

    .line 2829
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getHasAlternativeFormats()Z

    .line 2830
    .line 2831
    .line 2832
    move-result v2

    .line 2833
    if-eq v1, v2, :cond_ba

    .line 2834
    .line 2835
    return v3

    .line 2836
    :cond_ba
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasParticipantName()Z

    .line 2837
    .line 2838
    .line 2839
    move-result v1

    .line 2840
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasParticipantName()Z

    .line 2841
    .line 2842
    .line 2843
    move-result v2

    .line 2844
    if-eq v1, v2, :cond_bb

    .line 2845
    .line 2846
    return v3

    .line 2847
    :cond_bb
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasParticipantName()Z

    .line 2848
    .line 2849
    .line 2850
    move-result v1

    .line 2851
    if-eqz v1, :cond_bc

    .line 2852
    .line 2853
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getParticipantName()Ljava/lang/String;

    .line 2854
    .line 2855
    .line 2856
    move-result-object v1

    .line 2857
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getParticipantName()Ljava/lang/String;

    .line 2858
    .line 2859
    .line 2860
    move-result-object v2

    .line 2861
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 2862
    .line 2863
    .line 2864
    move-result v1

    .line 2865
    if-nez v1, :cond_bc

    .line 2866
    .line 2867
    return v3

    .line 2868
    :cond_bc
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasParticipantIdentifier()Z

    .line 2869
    .line 2870
    .line 2871
    move-result v1

    .line 2872
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasParticipantIdentifier()Z

    .line 2873
    .line 2874
    .line 2875
    move-result v2

    .line 2876
    if-eq v1, v2, :cond_bd

    .line 2877
    .line 2878
    return v3

    .line 2879
    :cond_bd
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasParticipantIdentifier()Z

    .line 2880
    .line 2881
    .line 2882
    move-result v1

    .line 2883
    if-eqz v1, :cond_be

    .line 2884
    .line 2885
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getParticipantIdentifier()Ljava/lang/String;

    .line 2886
    .line 2887
    .line 2888
    move-result-object v1

    .line 2889
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getParticipantIdentifier()Ljava/lang/String;

    .line 2890
    .line 2891
    .line 2892
    move-result-object v2

    .line 2893
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 2894
    .line 2895
    .line 2896
    move-result v1

    .line 2897
    if-nez v1, :cond_be

    .line 2898
    .line 2899
    return v3

    .line 2900
    :cond_be
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasClassicalWork()Z

    .line 2901
    .line 2902
    .line 2903
    move-result v1

    .line 2904
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasClassicalWork()Z

    .line 2905
    .line 2906
    .line 2907
    move-result v2

    .line 2908
    if-eq v1, v2, :cond_bf

    .line 2909
    .line 2910
    return v3

    .line 2911
    :cond_bf
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasClassicalWork()Z

    .line 2912
    .line 2913
    .line 2914
    move-result v1

    .line 2915
    if-eqz v1, :cond_c0

    .line 2916
    .line 2917
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getClassicalWork()Ljava/lang/String;

    .line 2918
    .line 2919
    .line 2920
    move-result-object v1

    .line 2921
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getClassicalWork()Ljava/lang/String;

    .line 2922
    .line 2923
    .line 2924
    move-result-object v2

    .line 2925
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 2926
    .line 2927
    .line 2928
    move-result v1

    .line 2929
    if-nez v1, :cond_c0

    .line 2930
    .line 2931
    return v3

    .line 2932
    :cond_c0
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasReportingAdamID()Z

    .line 2933
    .line 2934
    .line 2935
    move-result v1

    .line 2936
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasReportingAdamID()Z

    .line 2937
    .line 2938
    .line 2939
    move-result v2

    .line 2940
    if-eq v1, v2, :cond_c1

    .line 2941
    .line 2942
    return v3

    .line 2943
    :cond_c1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasReportingAdamID()Z

    .line 2944
    .line 2945
    .line 2946
    move-result v1

    .line 2947
    if-eqz v1, :cond_c2

    .line 2948
    .line 2949
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getReportingAdamID()J

    .line 2950
    .line 2951
    .line 2952
    move-result-wide v1

    .line 2953
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getReportingAdamID()J

    .line 2954
    .line 2955
    .line 2956
    move-result-wide v4

    .line 2957
    cmp-long v1, v1, v4

    .line 2958
    .line 2959
    if-eqz v1, :cond_c2

    .line 2960
    .line 2961
    return v3

    .line 2962
    :cond_c2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasLyricsAdamID()Z

    .line 2963
    .line 2964
    .line 2965
    move-result v1

    .line 2966
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasLyricsAdamID()Z

    .line 2967
    .line 2968
    .line 2969
    move-result v2

    .line 2970
    if-eq v1, v2, :cond_c3

    .line 2971
    .line 2972
    return v3

    .line 2973
    :cond_c3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasLyricsAdamID()Z

    .line 2974
    .line 2975
    .line 2976
    move-result v1

    .line 2977
    if-eqz v1, :cond_c4

    .line 2978
    .line 2979
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getLyricsAdamID()J

    .line 2980
    .line 2981
    .line 2982
    move-result-wide v1

    .line 2983
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getLyricsAdamID()J

    .line 2984
    .line 2985
    .line 2986
    move-result-wide v4

    .line 2987
    cmp-long v1, v1, v4

    .line 2988
    .line 2989
    if-eqz v1, :cond_c4

    .line 2990
    .line 2991
    return v3

    .line 2992
    :cond_c4
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasITunesStoreAlbumArtistIdentifier()Z

    .line 2993
    .line 2994
    .line 2995
    move-result v1

    .line 2996
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasITunesStoreAlbumArtistIdentifier()Z

    .line 2997
    .line 2998
    .line 2999
    move-result v2

    .line 3000
    if-eq v1, v2, :cond_c5

    .line 3001
    .line 3002
    return v3

    .line 3003
    :cond_c5
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasITunesStoreAlbumArtistIdentifier()Z

    .line 3004
    .line 3005
    .line 3006
    move-result v1

    .line 3007
    if-eqz v1, :cond_c6

    .line 3008
    .line 3009
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getITunesStoreAlbumArtistIdentifier()J

    .line 3010
    .line 3011
    .line 3012
    move-result-wide v1

    .line 3013
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getITunesStoreAlbumArtistIdentifier()J

    .line 3014
    .line 3015
    .line 3016
    move-result-wide v4

    .line 3017
    cmp-long v1, v1, v4

    .line 3018
    .line 3019
    if-eqz v1, :cond_c6

    .line 3020
    .line 3021
    return v3

    .line 3022
    :cond_c6
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasDurationStringLocalizationKey()Z

    .line 3023
    .line 3024
    .line 3025
    move-result v1

    .line 3026
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasDurationStringLocalizationKey()Z

    .line 3027
    .line 3028
    .line 3029
    move-result v2

    .line 3030
    if-eq v1, v2, :cond_c7

    .line 3031
    .line 3032
    return v3

    .line 3033
    :cond_c7
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasDurationStringLocalizationKey()Z

    .line 3034
    .line 3035
    .line 3036
    move-result v1

    .line 3037
    if-eqz v1, :cond_c8

    .line 3038
    .line 3039
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getDurationStringLocalizationKey()Ljava/lang/String;

    .line 3040
    .line 3041
    .line 3042
    move-result-object v1

    .line 3043
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getDurationStringLocalizationKey()Ljava/lang/String;

    .line 3044
    .line 3045
    .line 3046
    move-result-object v2

    .line 3047
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 3048
    .line 3049
    .line 3050
    move-result v1

    .line 3051
    if-nez v1, :cond_c8

    .line 3052
    .line 3053
    return v3

    .line 3054
    :cond_c8
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasIsResolvableParticipant()Z

    .line 3055
    .line 3056
    .line 3057
    move-result v1

    .line 3058
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasIsResolvableParticipant()Z

    .line 3059
    .line 3060
    .line 3061
    move-result v2

    .line 3062
    if-eq v1, v2, :cond_c9

    .line 3063
    .line 3064
    return v3

    .line 3065
    :cond_c9
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasIsResolvableParticipant()Z

    .line 3066
    .line 3067
    .line 3068
    move-result v1

    .line 3069
    if-eqz v1, :cond_ca

    .line 3070
    .line 3071
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getIsResolvableParticipant()Z

    .line 3072
    .line 3073
    .line 3074
    move-result v1

    .line 3075
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getIsResolvableParticipant()Z

    .line 3076
    .line 3077
    .line 3078
    move-result v2

    .line 3079
    if-eq v1, v2, :cond_ca

    .line 3080
    .line 3081
    return v3

    .line 3082
    :cond_ca
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasInternationalStandardRecordingCode()Z

    .line 3083
    .line 3084
    .line 3085
    move-result v1

    .line 3086
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasInternationalStandardRecordingCode()Z

    .line 3087
    .line 3088
    .line 3089
    move-result v2

    .line 3090
    if-eq v1, v2, :cond_cb

    .line 3091
    .line 3092
    return v3

    .line 3093
    :cond_cb
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasInternationalStandardRecordingCode()Z

    .line 3094
    .line 3095
    .line 3096
    move-result v1

    .line 3097
    if-eqz v1, :cond_cc

    .line 3098
    .line 3099
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getInternationalStandardRecordingCode()Ljava/lang/String;

    .line 3100
    .line 3101
    .line 3102
    move-result-object v1

    .line 3103
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getInternationalStandardRecordingCode()Ljava/lang/String;

    .line 3104
    .line 3105
    .line 3106
    move-result-object v2

    .line 3107
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 3108
    .line 3109
    .line 3110
    move-result v1

    .line 3111
    if-nez v1, :cond_cc

    .line 3112
    .line 3113
    return v3

    .line 3114
    :cond_cc
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getUnknownFields()Lcom/google/protobuf/M0;

    .line 3115
    .line 3116
    .line 3117
    move-result-object p0

    .line 3118
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getUnknownFields()Lcom/google/protobuf/M0;

    .line 3119
    .line 3120
    .line 3121
    move-result-object p1

    .line 3122
    invoke-virtual {p0, p1}, Lcom/google/protobuf/M0;->equals(Ljava/lang/Object;)Z

    .line 3123
    .line 3124
    .line 3125
    move-result p0

    .line 3126
    if-nez p0, :cond_cd

    .line 3127
    .line 3128
    return v3

    .line 3129
    :cond_cd
    return v0
.end method

.method public getActiveFormat()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->activeFormat_:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :cond_0
    return-object p0
.end method

.method public getActiveFormatJustification()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatJustification;
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->activeFormatJustification_:I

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
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->activeFormat_:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :cond_0
    return-object p0
.end method

.method public getAlbumArtistName()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->albumArtistName_:Ljava/lang/Object;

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
    return-object v0

    .line 10
    :cond_0
    check-cast v0, Lcom/google/protobuf/h;

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    sget-object v1, Lcom/google/protobuf/K;->a:Ljava/nio/charset/Charset;

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Lcom/google/protobuf/h;->B(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0}, Lcom/google/protobuf/h;->r()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->albumArtistName_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getAlbumArtistNameBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->albumArtistName_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->albumArtistName_:Ljava/lang/Object;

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
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->albumName_:Ljava/lang/Object;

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
    return-object v0

    .line 10
    :cond_0
    check-cast v0, Lcom/google/protobuf/h;

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    sget-object v1, Lcom/google/protobuf/K;->a:Ljava/nio/charset/Charset;

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Lcom/google/protobuf/h;->B(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0}, Lcom/google/protobuf/h;->r()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->albumName_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getAlbumNameBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->albumName_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->albumName_:Ljava/lang/Object;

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->albumTraits_:I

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
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->albumYear_:Ljava/lang/Object;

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
    return-object v0

    .line 10
    :cond_0
    check-cast v0, Lcom/google/protobuf/h;

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    sget-object v1, Lcom/google/protobuf/K;->a:Ljava/nio/charset/Charset;

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Lcom/google/protobuf/h;->B(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0}, Lcom/google/protobuf/h;->r()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->albumYear_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getAlbumYearBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->albumYear_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->albumYear_:Ljava/lang/Object;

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
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->alternativeFormats_:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    .line 8
    .line 9
    return-object p0
.end method

.method public getAlternativeFormatsCount()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->alternativeFormats_:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public getAlternativeFormatsList()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->alternativeFormats_:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public getAlternativeFormatsOrBuilder(I)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobufOrBuilder;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->alternativeFormats_:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobufOrBuilder;

    .line 8
    .line 9
    return-object p0
.end method

.method public getAlternativeFormatsOrBuilderList()Ljava/util/List;
    .locals 0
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
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->alternativeFormats_:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public getAppMetricsData()Lcom/google/protobuf/h;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->appMetricsData_:Lcom/google/protobuf/h;

    .line 2
    .line 3
    return-object p0
.end method

.method public getArtworkAvailable()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->artworkAvailable_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getArtworkDataHeightDeprecated()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->artworkDataHeightDeprecated_:I

    .line 2
    .line 3
    return p0
.end method

.method public getArtworkDataWidthDeprecated()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->artworkDataWidthDeprecated_:I

    .line 2
    .line 3
    return p0
.end method

.method public getArtworkFileURL()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->artworkFileURL_:Ljava/lang/Object;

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
    return-object v0

    .line 10
    :cond_0
    check-cast v0, Lcom/google/protobuf/h;

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    sget-object v1, Lcom/google/protobuf/K;->a:Ljava/nio/charset/Charset;

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Lcom/google/protobuf/h;->B(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0}, Lcom/google/protobuf/h;->r()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->artworkFileURL_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getArtworkFileURLBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->artworkFileURL_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->artworkFileURL_:Ljava/lang/Object;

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
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->artworkIdentifier_:Ljava/lang/Object;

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
    return-object v0

    .line 10
    :cond_0
    check-cast v0, Lcom/google/protobuf/h;

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    sget-object v1, Lcom/google/protobuf/K;->a:Ljava/nio/charset/Charset;

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Lcom/google/protobuf/h;->B(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0}, Lcom/google/protobuf/h;->r()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->artworkIdentifier_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getArtworkIdentifierBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->artworkIdentifier_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->artworkIdentifier_:Ljava/lang/Object;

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
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->artworkMIMEType_:Ljava/lang/Object;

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
    return-object v0

    .line 10
    :cond_0
    check-cast v0, Lcom/google/protobuf/h;

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    sget-object v1, Lcom/google/protobuf/K;->a:Ljava/nio/charset/Charset;

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Lcom/google/protobuf/h;->B(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0}, Lcom/google/protobuf/h;->r()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->artworkMIMEType_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getArtworkMIMETypeBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->artworkMIMEType_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->artworkMIMEType_:Ljava/lang/Object;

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
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->artworkURL_:Ljava/lang/Object;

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
    return-object v0

    .line 10
    :cond_0
    check-cast v0, Lcom/google/protobuf/h;

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    sget-object v1, Lcom/google/protobuf/K;->a:Ljava/nio/charset/Charset;

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Lcom/google/protobuf/h;->B(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0}, Lcom/google/protobuf/h;->r()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->artworkURL_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getArtworkURLBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->artworkURL_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->artworkURL_:Ljava/lang/Object;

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
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->artworkURLTemplatesData_:Lcom/google/protobuf/h;

    .line 2
    .line 3
    return-object p0
.end method

.method public getAssetURLString()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->assetURLString_:Ljava/lang/Object;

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
    return-object v0

    .line 10
    :cond_0
    check-cast v0, Lcom/google/protobuf/h;

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    sget-object v1, Lcom/google/protobuf/K;->a:Ljava/nio/charset/Charset;

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Lcom/google/protobuf/h;->B(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0}, Lcom/google/protobuf/h;->r()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->assetURLString_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getAssetURLStringBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->assetURLString_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->assetURLString_:Ljava/lang/Object;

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
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->audioRoute_:Lcom/apple/android/music/remoteclient/generated/AudioRouteProtobuf;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/AudioRouteProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/AudioRouteProtobuf;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :cond_0
    return-object p0
.end method

.method public getAudioRouteOrBuilder()Lcom/apple/android/music/remoteclient/generated/AudioRouteProtobufOrBuilder;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->audioRoute_:Lcom/apple/android/music/remoteclient/generated/AudioRouteProtobuf;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/AudioRouteProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/AudioRouteProtobuf;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :cond_0
    return-object p0
.end method

.method public getBrandIdentifier()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->brandIdentifier_:Ljava/lang/Object;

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
    return-object v0

    .line 10
    :cond_0
    check-cast v0, Lcom/google/protobuf/h;

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    sget-object v1, Lcom/google/protobuf/K;->a:Ljava/nio/charset/Charset;

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Lcom/google/protobuf/h;->B(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0}, Lcom/google/protobuf/h;->r()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->brandIdentifier_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getBrandIdentifierBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->brandIdentifier_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->brandIdentifier_:Ljava/lang/Object;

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->chapterCount_:I

    .line 2
    .line 3
    return p0
.end method

.method public getClassicalWork()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->classicalWork_:Ljava/lang/Object;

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
    return-object v0

    .line 10
    :cond_0
    check-cast v0, Lcom/google/protobuf/h;

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    sget-object v1, Lcom/google/protobuf/K;->a:Ljava/nio/charset/Charset;

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Lcom/google/protobuf/h;->B(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0}, Lcom/google/protobuf/h;->r()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->classicalWork_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getClassicalWorkBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->classicalWork_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->classicalWork_:Ljava/lang/Object;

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
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->collectionIdentifier_:Ljava/lang/Object;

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
    return-object v0

    .line 10
    :cond_0
    check-cast v0, Lcom/google/protobuf/h;

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    sget-object v1, Lcom/google/protobuf/K;->a:Ljava/nio/charset/Charset;

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Lcom/google/protobuf/h;->B(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0}, Lcom/google/protobuf/h;->r()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->collectionIdentifier_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getCollectionIdentifierBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->collectionIdentifier_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->collectionIdentifier_:Ljava/lang/Object;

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
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->collectionInfoData_:Lcom/google/protobuf/h;

    .line 2
    .line 3
    return-object p0
.end method

.method public getComposer()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->composer_:Ljava/lang/Object;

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
    return-object v0

    .line 10
    :cond_0
    check-cast v0, Lcom/google/protobuf/h;

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    sget-object v1, Lcom/google/protobuf/K;->a:Ljava/nio/charset/Charset;

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Lcom/google/protobuf/h;->B(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0}, Lcom/google/protobuf/h;->r()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->composer_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getComposerBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->composer_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->composer_:Ljava/lang/Object;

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
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->contentIdentifier_:Ljava/lang/Object;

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
    return-object v0

    .line 10
    :cond_0
    check-cast v0, Lcom/google/protobuf/h;

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    sget-object v1, Lcom/google/protobuf/K;->a:Ljava/nio/charset/Charset;

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Lcom/google/protobuf/h;->B(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0}, Lcom/google/protobuf/h;->r()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->contentIdentifier_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getContentIdentifierBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->contentIdentifier_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->contentIdentifier_:Ljava/lang/Object;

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
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->currentPlaybackDateData_:Lcom/google/protobuf/h;

    .line 2
    .line 3
    return-object p0
.end method

.method public getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;
    .locals 0

    .line 3
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    return-object p0
.end method

.method public bridge synthetic getDefaultInstanceForType()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic getDefaultInstanceForType()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public getDefaultPlaybackRate()F
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->defaultPlaybackRate_:F

    .line 2
    .line 3
    return p0
.end method

.method public getDeviceSpecificUserInfoData()Lcom/google/protobuf/h;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->deviceSpecificUserInfoData_:Lcom/google/protobuf/h;

    .line 2
    .line 3
    return-object p0
.end method

.method public getDirectorName()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->directorName_:Ljava/lang/Object;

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
    return-object v0

    .line 10
    :cond_0
    check-cast v0, Lcom/google/protobuf/h;

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    sget-object v1, Lcom/google/protobuf/K;->a:Ljava/nio/charset/Charset;

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Lcom/google/protobuf/h;->B(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0}, Lcom/google/protobuf/h;->r()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->directorName_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getDirectorNameBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->directorName_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->directorName_:Ljava/lang/Object;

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->discNumber_:I

    .line 2
    .line 3
    return p0
.end method

.method public getDownloadProgress()F
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->downloadProgress_:F

    .line 2
    .line 3
    return p0
.end method

.method public getDownloadState()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->downloadState_:I

    .line 2
    .line 3
    return p0
.end method

.method public getDuration()D
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->duration_:D

    .line 2
    .line 3
    return-wide v0
.end method

.method public getDurationStringLocalizationKey()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->durationStringLocalizationKey_:Ljava/lang/Object;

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
    return-object v0

    .line 10
    :cond_0
    check-cast v0, Lcom/google/protobuf/h;

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    sget-object v1, Lcom/google/protobuf/K;->a:Ljava/nio/charset/Charset;

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Lcom/google/protobuf/h;->B(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0}, Lcom/google/protobuf/h;->r()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->durationStringLocalizationKey_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getDurationStringLocalizationKeyBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->durationStringLocalizationKey_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->durationStringLocalizationKey_:Ljava/lang/Object;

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->editingStyleFlags_:I

    .line 2
    .line 3
    return p0
.end method

.method public getElapsedTime()D
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->elapsedTime_:D

    .line 2
    .line 3
    return-wide v0
.end method

.method public getElapsedTimeTimestamp()D
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->elapsedTimeTimestamp_:D

    .line 2
    .line 3
    return-wide v0
.end method

.method public getEpisodeNumber()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->episodeNumber_:I

    .line 2
    .line 3
    return p0
.end method

.method public getEpisodeType()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->episodeType_:I

    .line 2
    .line 3
    return p0
.end method

.method public getFormatTierPreference()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$AudioFormatTierPreference;
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->formatTierPreference_:I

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
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->genre_:Ljava/lang/Object;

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
    return-object v0

    .line 10
    :cond_0
    check-cast v0, Lcom/google/protobuf/h;

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    sget-object v1, Lcom/google/protobuf/K;->a:Ljava/nio/charset/Charset;

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Lcom/google/protobuf/h;->B(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0}, Lcom/google/protobuf/h;->r()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->genre_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getGenreBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->genre_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->genre_:Ljava/lang/Object;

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
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasAlternativeFormats_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getITunesStoreAlbumArtistIdentifier()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->iTunesStoreAlbumArtistIdentifier_:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getITunesStoreAlbumIdentifier()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->iTunesStoreAlbumIdentifier_:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getITunesStoreArtistIdentifier()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->iTunesStoreArtistIdentifier_:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getITunesStoreIdentifier()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->iTunesStoreIdentifier_:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getITunesStoreSubscriptionIdentifier()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->iTunesStoreSubscriptionIdentifier_:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getInferredTimestamp()D
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->inferredTimestamp_:D

    .line 2
    .line 3
    return-wide v0
.end method

.method public getInfoAvailable()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->infoAvailable_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getInternationalStandardRecordingCode()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->internationalStandardRecordingCode_:Ljava/lang/Object;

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
    return-object v0

    .line 10
    :cond_0
    check-cast v0, Lcom/google/protobuf/h;

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    sget-object v1, Lcom/google/protobuf/K;->a:Ljava/nio/charset/Charset;

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Lcom/google/protobuf/h;->B(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0}, Lcom/google/protobuf/h;->r()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->internationalStandardRecordingCode_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getInternationalStandardRecordingCodeBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->internationalStandardRecordingCode_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->internationalStandardRecordingCode_:Ljava/lang/Object;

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
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->isAdvertisement_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getIsAlwaysLive()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->isAlwaysLive_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getIsContainer()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->isContainer_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getIsCurrentlyPlaying()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->isCurrentlyPlaying_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getIsExplicitItem()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->isExplicitItem_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getIsInWishList()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->isInWishList_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getIsLiked()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->isLiked_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getIsLoading()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->isLoading_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getIsPlayable()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->isPlayable_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getIsResolvableParticipant()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->isResolvableParticipant_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getIsSharable()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->isSharable_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getIsSteerable()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->isSteerable_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getIsStreamingContent()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->isStreamingContent_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getLanguageOptionsAvailable()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->languageOptionsAvailable_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getLegacyUniqueIdentifier()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->legacyUniqueIdentifier_:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getLocalizedContentRating()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->localizedContentRating_:Ljava/lang/Object;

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
    return-object v0

    .line 10
    :cond_0
    check-cast v0, Lcom/google/protobuf/h;

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    sget-object v1, Lcom/google/protobuf/K;->a:Ljava/nio/charset/Charset;

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Lcom/google/protobuf/h;->B(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0}, Lcom/google/protobuf/h;->r()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->localizedContentRating_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getLocalizedContentRatingBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->localizedContentRating_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->localizedContentRating_:Ljava/lang/Object;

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
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->localizedDurationString_:Ljava/lang/Object;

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
    return-object v0

    .line 10
    :cond_0
    check-cast v0, Lcom/google/protobuf/h;

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    sget-object v1, Lcom/google/protobuf/K;->a:Ljava/nio/charset/Charset;

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Lcom/google/protobuf/h;->B(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0}, Lcom/google/protobuf/h;->r()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->localizedDurationString_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getLocalizedDurationStringBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->localizedDurationString_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->localizedDurationString_:Ljava/lang/Object;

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
    iget-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->lyricsAdamID_:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getLyricsAvailable()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->lyricsAvailable_:Z

    .line 2
    .line 3
    return p0
.end method

.method public getLyricsURL()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->lyricsURL_:Ljava/lang/Object;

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
    return-object v0

    .line 10
    :cond_0
    check-cast v0, Lcom/google/protobuf/h;

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    sget-object v1, Lcom/google/protobuf/K;->a:Ljava/nio/charset/Charset;

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Lcom/google/protobuf/h;->B(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0}, Lcom/google/protobuf/h;->r()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->lyricsURL_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getLyricsURLBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->lyricsURL_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->lyricsURL_:Ljava/lang/Object;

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->mediaSubType_:I

    .line 2
    .line 3
    return p0
.end method

.method public getMediaType()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->mediaType_:I

    .line 2
    .line 3
    return p0
.end method

.method public getNowPlayingInfoData()Lcom/google/protobuf/h;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->nowPlayingInfoData_:Lcom/google/protobuf/h;

    .line 2
    .line 3
    return-object p0
.end method

.method public getNumberOfSections()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->numberOfSections_:I

    .line 2
    .line 3
    return p0
.end method

.method public getParserForType()Lcom/google/protobuf/s0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/s0<",
            "Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 2
    .line 3
    return-object p0
.end method

.method public getParticipantIdentifier()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->participantIdentifier_:Ljava/lang/Object;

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
    return-object v0

    .line 10
    :cond_0
    check-cast v0, Lcom/google/protobuf/h;

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    sget-object v1, Lcom/google/protobuf/K;->a:Ljava/nio/charset/Charset;

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Lcom/google/protobuf/h;->B(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0}, Lcom/google/protobuf/h;->r()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->participantIdentifier_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getParticipantIdentifierBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->participantIdentifier_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->participantIdentifier_:Ljava/lang/Object;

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
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->participantName_:Ljava/lang/Object;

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
    return-object v0

    .line 10
    :cond_0
    check-cast v0, Lcom/google/protobuf/h;

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    sget-object v1, Lcom/google/protobuf/K;->a:Ljava/nio/charset/Charset;

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Lcom/google/protobuf/h;->B(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0}, Lcom/google/protobuf/h;->r()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->participantName_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getParticipantNameBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->participantName_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->participantName_:Ljava/lang/Object;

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->playCount_:I

    .line 2
    .line 3
    return p0
.end method

.method public getPlaybackProgress()F
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->playbackProgress_:F

    .line 2
    .line 3
    return p0
.end method

.method public getPlaybackRate()F
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->playbackRate_:F

    .line 2
    .line 3
    return p0
.end method

.method public getPlaylistTraits()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$PlaylistTrait;
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->playlistTraits_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->playlistType_:I

    .line 2
    .line 3
    return p0
.end method

.method public getPreferredFormat()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->preferredFormat_:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :cond_0
    return-object p0
.end method

.method public getPreferredFormatOrBuilder()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobufOrBuilder;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->preferredFormat_:Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :cond_0
    return-object p0
.end method

.method public getProfileIdentifier()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->profileIdentifier_:Ljava/lang/Object;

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
    return-object v0

    .line 10
    :cond_0
    check-cast v0, Lcom/google/protobuf/h;

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    sget-object v1, Lcom/google/protobuf/K;->a:Ljava/nio/charset/Charset;

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Lcom/google/protobuf/h;->B(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0}, Lcom/google/protobuf/h;->r()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->profileIdentifier_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getProfileIdentifierBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->profileIdentifier_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->profileIdentifier_:Ljava/lang/Object;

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
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->purchaseInfoData_:Lcom/google/protobuf/h;

    .line 2
    .line 3
    return-object p0
.end method

.method public getRadioStationIdentifier()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->radioStationIdentifier_:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getRadioStationName()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->radioStationName_:Ljava/lang/Object;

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
    return-object v0

    .line 10
    :cond_0
    check-cast v0, Lcom/google/protobuf/h;

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    sget-object v1, Lcom/google/protobuf/K;->a:Ljava/nio/charset/Charset;

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Lcom/google/protobuf/h;->B(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0}, Lcom/google/protobuf/h;->r()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->radioStationName_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getRadioStationNameBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->radioStationName_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->radioStationName_:Ljava/lang/Object;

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
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->radioStationString_:Ljava/lang/Object;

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
    return-object v0

    .line 10
    :cond_0
    check-cast v0, Lcom/google/protobuf/h;

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    sget-object v1, Lcom/google/protobuf/K;->a:Ljava/nio/charset/Charset;

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Lcom/google/protobuf/h;->B(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0}, Lcom/google/protobuf/h;->r()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->radioStationString_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getRadioStationStringBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->radioStationString_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->radioStationString_:Ljava/lang/Object;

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->radioStationType_:I

    .line 2
    .line 3
    return p0
.end method

.method public getReleaseDate()D
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->releaseDate_:D

    .line 2
    .line 3
    return-wide v0
.end method

.method public getReportingAdamID()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->reportingAdamID_:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getSeasonNumber()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->seasonNumber_:I

    .line 2
    .line 3
    return p0
.end method

.method public getSerializedSize()I
    .locals 29

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget v1, v0, Lcom/google/protobuf/a;->memoizedSize:I

    .line 4
    .line 5
    const/4 v2, -0x1

    .line 6
    if-eq v1, v2, :cond_0

    .line 7
    .line 8
    return v1

    .line 9
    :cond_0
    iget v1, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField0_:I

    .line 10
    .line 11
    const/4 v2, 0x1

    .line 12
    and-int/2addr v1, v2

    .line 13
    if-eqz v1, :cond_1

    .line 14
    .line 15
    iget-object v1, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->title_:Ljava/lang/Object;

    .line 16
    .line 17
    invoke-static {v2, v1}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    goto :goto_0

    .line 22
    :cond_1
    const/4 v1, 0x0

    .line 23
    :goto_0
    iget v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField0_:I

    .line 24
    .line 25
    const/4 v5, 0x2

    .line 26
    and-int/2addr v4, v5

    .line 27
    if-eqz v4, :cond_2

    .line 28
    .line 29
    iget-object v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->subtitle_:Ljava/lang/Object;

    .line 30
    .line 31
    invoke-static {v5, v4}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 32
    .line 33
    .line 34
    move-result v4

    .line 35
    add-int/2addr v1, v4

    .line 36
    :cond_2
    iget v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField0_:I

    .line 37
    .line 38
    const/4 v6, 0x4

    .line 39
    and-int/2addr v4, v6

    .line 40
    if-eqz v4, :cond_3

    .line 41
    .line 42
    const/4 v4, 0x3

    .line 43
    invoke-static {v4}, Lcom/google/protobuf/k;->b(I)I

    .line 44
    .line 45
    .line 46
    move-result v4

    .line 47
    add-int/2addr v1, v4

    .line 48
    :cond_3
    iget v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField0_:I

    .line 49
    .line 50
    const/16 v7, 0x8

    .line 51
    .line 52
    and-int/2addr v4, v7

    .line 53
    if-eqz v4, :cond_4

    .line 54
    .line 55
    invoke-static {v6}, Lcom/google/protobuf/k;->b(I)I

    .line 56
    .line 57
    .line 58
    move-result v4

    .line 59
    add-int/2addr v1, v4

    .line 60
    :cond_4
    iget v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField0_:I

    .line 61
    .line 62
    const/16 v8, 0x10

    .line 63
    .line 64
    and-int/2addr v4, v8

    .line 65
    if-eqz v4, :cond_5

    .line 66
    .line 67
    const/4 v4, 0x5

    .line 68
    invoke-static {v4}, Lcom/google/protobuf/k;->i(I)I

    .line 69
    .line 70
    .line 71
    move-result v4

    .line 72
    add-int/2addr v1, v4

    .line 73
    :cond_5
    iget v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField0_:I

    .line 74
    .line 75
    const/16 v9, 0x20

    .line 76
    .line 77
    and-int/2addr v4, v9

    .line 78
    if-eqz v4, :cond_6

    .line 79
    .line 80
    const/4 v4, 0x6

    .line 81
    iget-object v10, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->albumName_:Ljava/lang/Object;

    .line 82
    .line 83
    invoke-static {v4, v10}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 84
    .line 85
    .line 86
    move-result v4

    .line 87
    add-int/2addr v1, v4

    .line 88
    :cond_6
    iget v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField0_:I

    .line 89
    .line 90
    const/16 v10, 0x40

    .line 91
    .line 92
    and-int/2addr v4, v10

    .line 93
    if-eqz v4, :cond_7

    .line 94
    .line 95
    const/4 v4, 0x7

    .line 96
    iget-object v11, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->trackArtistName_:Ljava/lang/Object;

    .line 97
    .line 98
    invoke-static {v4, v11}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 99
    .line 100
    .line 101
    move-result v4

    .line 102
    add-int/2addr v1, v4

    .line 103
    :cond_7
    iget v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField0_:I

    .line 104
    .line 105
    and-int/lit16 v4, v4, 0x80

    .line 106
    .line 107
    if-eqz v4, :cond_8

    .line 108
    .line 109
    iget-object v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->albumArtistName_:Ljava/lang/Object;

    .line 110
    .line 111
    invoke-static {v7, v4}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 112
    .line 113
    .line 114
    move-result v4

    .line 115
    add-int/2addr v1, v4

    .line 116
    :cond_8
    iget v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField0_:I

    .line 117
    .line 118
    and-int/lit16 v4, v4, 0x100

    .line 119
    .line 120
    if-eqz v4, :cond_9

    .line 121
    .line 122
    const/16 v4, 0x9

    .line 123
    .line 124
    iget-object v11, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->directorName_:Ljava/lang/Object;

    .line 125
    .line 126
    invoke-static {v4, v11}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 127
    .line 128
    .line 129
    move-result v4

    .line 130
    add-int/2addr v1, v4

    .line 131
    :cond_9
    iget v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField0_:I

    .line 132
    .line 133
    and-int/lit16 v4, v4, 0x200

    .line 134
    .line 135
    if-eqz v4, :cond_a

    .line 136
    .line 137
    const/16 v4, 0xa

    .line 138
    .line 139
    iget v11, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->seasonNumber_:I

    .line 140
    .line 141
    invoke-static {v4, v11}, Lcom/google/protobuf/k;->k(II)I

    .line 142
    .line 143
    .line 144
    move-result v4

    .line 145
    add-int/2addr v1, v4

    .line 146
    :cond_a
    iget v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField0_:I

    .line 147
    .line 148
    and-int/lit16 v4, v4, 0x400

    .line 149
    .line 150
    if-eqz v4, :cond_b

    .line 151
    .line 152
    const/16 v4, 0xb

    .line 153
    .line 154
    iget v11, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->episodeNumber_:I

    .line 155
    .line 156
    invoke-static {v4, v11}, Lcom/google/protobuf/k;->k(II)I

    .line 157
    .line 158
    .line 159
    move-result v4

    .line 160
    add-int/2addr v1, v4

    .line 161
    :cond_b
    iget v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField0_:I

    .line 162
    .line 163
    and-int/lit16 v4, v4, 0x800

    .line 164
    .line 165
    if-eqz v4, :cond_c

    .line 166
    .line 167
    const/16 v4, 0xc

    .line 168
    .line 169
    invoke-static {v4}, Lcom/google/protobuf/k;->e(I)I

    .line 170
    .line 171
    .line 172
    move-result v4

    .line 173
    add-int/2addr v1, v4

    .line 174
    :cond_c
    iget v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField0_:I

    .line 175
    .line 176
    and-int/lit16 v4, v4, 0x1000

    .line 177
    .line 178
    if-eqz v4, :cond_d

    .line 179
    .line 180
    const/16 v4, 0xd

    .line 181
    .line 182
    iget v11, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->playCount_:I

    .line 183
    .line 184
    invoke-static {v4, v11}, Lcom/google/protobuf/k;->k(II)I

    .line 185
    .line 186
    .line 187
    move-result v4

    .line 188
    add-int/2addr v1, v4

    .line 189
    :cond_d
    iget v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField0_:I

    .line 190
    .line 191
    and-int/lit16 v4, v4, 0x2000

    .line 192
    .line 193
    if-eqz v4, :cond_e

    .line 194
    .line 195
    const/16 v4, 0xe

    .line 196
    .line 197
    invoke-static {v4}, Lcom/google/protobuf/k;->e(I)I

    .line 198
    .line 199
    .line 200
    move-result v4

    .line 201
    add-int/2addr v1, v4

    .line 202
    :cond_e
    iget v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField0_:I

    .line 203
    .line 204
    and-int/lit16 v4, v4, 0x4000

    .line 205
    .line 206
    if-eqz v4, :cond_f

    .line 207
    .line 208
    const/16 v4, 0xf

    .line 209
    .line 210
    iget-object v11, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->localizedContentRating_:Ljava/lang/Object;

    .line 211
    .line 212
    invoke-static {v4, v11}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 213
    .line 214
    .line 215
    move-result v4

    .line 216
    add-int/2addr v1, v4

    .line 217
    :cond_f
    iget v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField0_:I

    .line 218
    .line 219
    const v11, 0x8000

    .line 220
    .line 221
    .line 222
    and-int/2addr v4, v11

    .line 223
    if-eqz v4, :cond_10

    .line 224
    .line 225
    invoke-static {v8}, Lcom/google/protobuf/k;->b(I)I

    .line 226
    .line 227
    .line 228
    move-result v4

    .line 229
    add-int/2addr v1, v4

    .line 230
    :cond_10
    iget v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField0_:I

    .line 231
    .line 232
    const/high16 v12, 0x10000

    .line 233
    .line 234
    and-int/2addr v4, v12

    .line 235
    if-eqz v4, :cond_11

    .line 236
    .line 237
    const/16 v4, 0x11

    .line 238
    .line 239
    iget v13, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->playlistType_:I

    .line 240
    .line 241
    invoke-static {v4, v13}, Lcom/google/protobuf/k;->k(II)I

    .line 242
    .line 243
    .line 244
    move-result v4

    .line 245
    add-int/2addr v1, v4

    .line 246
    :cond_11
    iget v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField0_:I

    .line 247
    .line 248
    const/high16 v13, 0x20000

    .line 249
    .line 250
    and-int/2addr v4, v13

    .line 251
    if-eqz v4, :cond_12

    .line 252
    .line 253
    const/16 v4, 0x12

    .line 254
    .line 255
    iget v14, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->radioStationType_:I

    .line 256
    .line 257
    invoke-static {v4, v14}, Lcom/google/protobuf/k;->k(II)I

    .line 258
    .line 259
    .line 260
    move-result v4

    .line 261
    add-int/2addr v1, v4

    .line 262
    :cond_12
    iget v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField0_:I

    .line 263
    .line 264
    const/high16 v14, 0x40000

    .line 265
    .line 266
    and-int/2addr v4, v14

    .line 267
    if-eqz v4, :cond_13

    .line 268
    .line 269
    const/16 v4, 0x13

    .line 270
    .line 271
    invoke-static {v4}, Lcom/google/protobuf/k;->b(I)I

    .line 272
    .line 273
    .line 274
    move-result v4

    .line 275
    add-int/2addr v1, v4

    .line 276
    :cond_13
    iget v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField0_:I

    .line 277
    .line 278
    const/high16 v15, 0x80000

    .line 279
    .line 280
    and-int/2addr v4, v15

    .line 281
    if-eqz v4, :cond_14

    .line 282
    .line 283
    const/16 v4, 0x15

    .line 284
    .line 285
    invoke-static {v4}, Lcom/google/protobuf/k;->b(I)I

    .line 286
    .line 287
    .line 288
    move-result v4

    .line 289
    add-int/2addr v1, v4

    .line 290
    :cond_14
    iget v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField0_:I

    .line 291
    .line 292
    const/high16 v16, 0x100000

    .line 293
    .line 294
    and-int v4, v4, v16

    .line 295
    .line 296
    if-eqz v4, :cond_15

    .line 297
    .line 298
    const/16 v4, 0x16

    .line 299
    .line 300
    invoke-static {v4}, Lcom/google/protobuf/k;->b(I)I

    .line 301
    .line 302
    .line 303
    move-result v4

    .line 304
    add-int/2addr v1, v4

    .line 305
    :cond_15
    iget v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField0_:I

    .line 306
    .line 307
    const/high16 v17, 0x200000

    .line 308
    .line 309
    and-int v4, v4, v17

    .line 310
    .line 311
    if-eqz v4, :cond_16

    .line 312
    .line 313
    const/16 v4, 0x17

    .line 314
    .line 315
    move/from16 v18, v2

    .line 316
    .line 317
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->numberOfSections_:I

    .line 318
    .line 319
    invoke-static {v4, v2}, Lcom/google/protobuf/k;->k(II)I

    .line 320
    .line 321
    .line 322
    move-result v2

    .line 323
    add-int/2addr v1, v2

    .line 324
    goto :goto_1

    .line 325
    :cond_16
    move/from16 v18, v2

    .line 326
    .line 327
    :goto_1
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField0_:I

    .line 328
    .line 329
    const/high16 v4, 0x400000

    .line 330
    .line 331
    and-int/2addr v2, v4

    .line 332
    if-eqz v2, :cond_17

    .line 333
    .line 334
    const/16 v2, 0x18

    .line 335
    .line 336
    invoke-static {v2}, Lcom/google/protobuf/k;->b(I)I

    .line 337
    .line 338
    .line 339
    move-result v2

    .line 340
    add-int/2addr v1, v2

    .line 341
    :cond_17
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField0_:I

    .line 342
    .line 343
    const/high16 v19, 0x800000

    .line 344
    .line 345
    and-int v2, v2, v19

    .line 346
    .line 347
    if-eqz v2, :cond_18

    .line 348
    .line 349
    const/16 v2, 0x19

    .line 350
    .line 351
    iget v3, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->editingStyleFlags_:I

    .line 352
    .line 353
    invoke-static {v2, v3}, Lcom/google/protobuf/k;->k(II)I

    .line 354
    .line 355
    .line 356
    move-result v2

    .line 357
    add-int/2addr v1, v2

    .line 358
    :cond_18
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField0_:I

    .line 359
    .line 360
    const/high16 v3, 0x1000000

    .line 361
    .line 362
    and-int/2addr v2, v3

    .line 363
    if-eqz v2, :cond_19

    .line 364
    .line 365
    const/16 v2, 0x1a

    .line 366
    .line 367
    invoke-static {v2}, Lcom/google/protobuf/k;->b(I)I

    .line 368
    .line 369
    .line 370
    move-result v2

    .line 371
    add-int/2addr v1, v2

    .line 372
    :cond_19
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField0_:I

    .line 373
    .line 374
    const/high16 v20, 0x2000000

    .line 375
    .line 376
    and-int v2, v2, v20

    .line 377
    .line 378
    if-eqz v2, :cond_1a

    .line 379
    .line 380
    const/16 v2, 0x1b

    .line 381
    .line 382
    invoke-static {v2}, Lcom/google/protobuf/k;->b(I)I

    .line 383
    .line 384
    .line 385
    move-result v2

    .line 386
    add-int/2addr v1, v2

    .line 387
    :cond_1a
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField0_:I

    .line 388
    .line 389
    const/high16 v21, 0x4000000

    .line 390
    .line 391
    and-int v2, v2, v21

    .line 392
    .line 393
    if-eqz v2, :cond_1b

    .line 394
    .line 395
    const/16 v2, 0x1c

    .line 396
    .line 397
    move/from16 v22, v3

    .line 398
    .line 399
    iget-object v3, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->collectionIdentifier_:Ljava/lang/Object;

    .line 400
    .line 401
    invoke-static {v2, v3}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 402
    .line 403
    .line 404
    move-result v2

    .line 405
    add-int/2addr v1, v2

    .line 406
    goto :goto_2

    .line 407
    :cond_1b
    move/from16 v22, v3

    .line 408
    .line 409
    :goto_2
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField0_:I

    .line 410
    .line 411
    const/high16 v3, 0x8000000

    .line 412
    .line 413
    and-int/2addr v2, v3

    .line 414
    if-eqz v2, :cond_1c

    .line 415
    .line 416
    const/16 v2, 0x1d

    .line 417
    .line 418
    move/from16 v23, v3

    .line 419
    .line 420
    iget-object v3, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->profileIdentifier_:Ljava/lang/Object;

    .line 421
    .line 422
    invoke-static {v2, v3}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 423
    .line 424
    .line 425
    move-result v2

    .line 426
    add-int/2addr v1, v2

    .line 427
    goto :goto_3

    .line 428
    :cond_1c
    move/from16 v23, v3

    .line 429
    .line 430
    :goto_3
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField0_:I

    .line 431
    .line 432
    const/high16 v3, 0x10000000

    .line 433
    .line 434
    and-int/2addr v2, v3

    .line 435
    if-eqz v2, :cond_1d

    .line 436
    .line 437
    const/16 v2, 0x1e

    .line 438
    .line 439
    invoke-static {v2}, Lcom/google/protobuf/k;->e(I)I

    .line 440
    .line 441
    .line 442
    move-result v2

    .line 443
    add-int/2addr v1, v2

    .line 444
    :cond_1d
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField0_:I

    .line 445
    .line 446
    const/high16 v24, 0x20000000

    .line 447
    .line 448
    and-int v2, v2, v24

    .line 449
    .line 450
    if-eqz v2, :cond_1e

    .line 451
    .line 452
    const/16 v2, 0x1f

    .line 453
    .line 454
    move/from16 v25, v3

    .line 455
    .line 456
    iget-object v3, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->artworkMIMEType_:Ljava/lang/Object;

    .line 457
    .line 458
    invoke-static {v2, v3}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 459
    .line 460
    .line 461
    move-result v2

    .line 462
    add-int/2addr v1, v2

    .line 463
    goto :goto_4

    .line 464
    :cond_1e
    move/from16 v25, v3

    .line 465
    .line 466
    :goto_4
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField0_:I

    .line 467
    .line 468
    const/high16 v3, 0x40000000    # 2.0f

    .line 469
    .line 470
    and-int/2addr v2, v3

    .line 471
    if-eqz v2, :cond_1f

    .line 472
    .line 473
    iget-object v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->assetURLString_:Ljava/lang/Object;

    .line 474
    .line 475
    invoke-static {v9, v2}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 476
    .line 477
    .line 478
    move-result v2

    .line 479
    add-int/2addr v1, v2

    .line 480
    :cond_1f
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField0_:I

    .line 481
    .line 482
    const/high16 v26, -0x80000000

    .line 483
    .line 484
    and-int v2, v2, v26

    .line 485
    .line 486
    if-eqz v2, :cond_20

    .line 487
    .line 488
    const/16 v2, 0x21

    .line 489
    .line 490
    move/from16 v27, v3

    .line 491
    .line 492
    iget-object v3, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->composer_:Ljava/lang/Object;

    .line 493
    .line 494
    invoke-static {v2, v3}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 495
    .line 496
    .line 497
    move-result v2

    .line 498
    add-int/2addr v1, v2

    .line 499
    goto :goto_5

    .line 500
    :cond_20
    move/from16 v27, v3

    .line 501
    .line 502
    :goto_5
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField1_:I

    .line 503
    .line 504
    and-int/lit8 v2, v2, 0x1

    .line 505
    .line 506
    if-eqz v2, :cond_21

    .line 507
    .line 508
    const/16 v2, 0x22

    .line 509
    .line 510
    iget v3, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->discNumber_:I

    .line 511
    .line 512
    invoke-static {v2, v3}, Lcom/google/protobuf/k;->k(II)I

    .line 513
    .line 514
    .line 515
    move-result v2

    .line 516
    add-int/2addr v1, v2

    .line 517
    :cond_21
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField1_:I

    .line 518
    .line 519
    and-int/2addr v2, v5

    .line 520
    if-eqz v2, :cond_22

    .line 521
    .line 522
    const/16 v2, 0x23

    .line 523
    .line 524
    invoke-static {v2}, Lcom/google/protobuf/k;->e(I)I

    .line 525
    .line 526
    .line 527
    move-result v2

    .line 528
    add-int/2addr v1, v2

    .line 529
    :cond_22
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField1_:I

    .line 530
    .line 531
    and-int/2addr v2, v6

    .line 532
    if-eqz v2, :cond_23

    .line 533
    .line 534
    const/16 v2, 0x24

    .line 535
    .line 536
    iget-object v3, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->genre_:Ljava/lang/Object;

    .line 537
    .line 538
    invoke-static {v2, v3}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 539
    .line 540
    .line 541
    move-result v2

    .line 542
    add-int/2addr v1, v2

    .line 543
    :cond_23
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField1_:I

    .line 544
    .line 545
    and-int/2addr v2, v7

    .line 546
    if-eqz v2, :cond_24

    .line 547
    .line 548
    const/16 v2, 0x25

    .line 549
    .line 550
    invoke-static {v2}, Lcom/google/protobuf/k;->b(I)I

    .line 551
    .line 552
    .line 553
    move-result v2

    .line 554
    add-int/2addr v1, v2

    .line 555
    :cond_24
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField1_:I

    .line 556
    .line 557
    and-int/2addr v2, v8

    .line 558
    if-eqz v2, :cond_25

    .line 559
    .line 560
    const/16 v2, 0x27

    .line 561
    .line 562
    invoke-static {v2}, Lcom/google/protobuf/k;->i(I)I

    .line 563
    .line 564
    .line 565
    move-result v2

    .line 566
    add-int/2addr v1, v2

    .line 567
    :cond_25
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField1_:I

    .line 568
    .line 569
    and-int/2addr v2, v9

    .line 570
    if-eqz v2, :cond_26

    .line 571
    .line 572
    const/16 v2, 0x28

    .line 573
    .line 574
    iget v3, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->chapterCount_:I

    .line 575
    .line 576
    invoke-static {v2, v3}, Lcom/google/protobuf/k;->k(II)I

    .line 577
    .line 578
    .line 579
    move-result v2

    .line 580
    add-int/2addr v1, v2

    .line 581
    :cond_26
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField1_:I

    .line 582
    .line 583
    and-int/2addr v2, v10

    .line 584
    if-eqz v2, :cond_27

    .line 585
    .line 586
    const/16 v2, 0x29

    .line 587
    .line 588
    iget v3, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->totalDiscCount_:I

    .line 589
    .line 590
    invoke-static {v2, v3}, Lcom/google/protobuf/k;->k(II)I

    .line 591
    .line 592
    .line 593
    move-result v2

    .line 594
    add-int/2addr v1, v2

    .line 595
    :cond_27
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField1_:I

    .line 596
    .line 597
    and-int/lit16 v2, v2, 0x80

    .line 598
    .line 599
    if-eqz v2, :cond_28

    .line 600
    .line 601
    const/16 v2, 0x2a

    .line 602
    .line 603
    iget v3, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->totalTrackCount_:I

    .line 604
    .line 605
    invoke-static {v2, v3}, Lcom/google/protobuf/k;->k(II)I

    .line 606
    .line 607
    .line 608
    move-result v2

    .line 609
    add-int/2addr v1, v2

    .line 610
    :cond_28
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField1_:I

    .line 611
    .line 612
    and-int/lit16 v2, v2, 0x100

    .line 613
    .line 614
    if-eqz v2, :cond_29

    .line 615
    .line 616
    const/16 v2, 0x2b

    .line 617
    .line 618
    iget v3, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->trackNumber_:I

    .line 619
    .line 620
    invoke-static {v2, v3}, Lcom/google/protobuf/k;->k(II)I

    .line 621
    .line 622
    .line 623
    move-result v2

    .line 624
    add-int/2addr v1, v2

    .line 625
    :cond_29
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField1_:I

    .line 626
    .line 627
    and-int/lit16 v2, v2, 0x200

    .line 628
    .line 629
    if-eqz v2, :cond_2a

    .line 630
    .line 631
    const/16 v2, 0x2c

    .line 632
    .line 633
    iget-object v3, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->contentIdentifier_:Ljava/lang/Object;

    .line 634
    .line 635
    invoke-static {v2, v3}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 636
    .line 637
    .line 638
    move-result v2

    .line 639
    add-int/2addr v1, v2

    .line 640
    :cond_2a
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField1_:I

    .line 641
    .line 642
    and-int/lit16 v2, v2, 0x400

    .line 643
    .line 644
    if-eqz v2, :cond_2b

    .line 645
    .line 646
    const/16 v2, 0x2e

    .line 647
    .line 648
    invoke-static {v2}, Lcom/google/protobuf/k;->b(I)I

    .line 649
    .line 650
    .line 651
    move-result v2

    .line 652
    add-int/2addr v1, v2

    .line 653
    :cond_2b
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField1_:I

    .line 654
    .line 655
    and-int/lit16 v2, v2, 0x800

    .line 656
    .line 657
    if-eqz v2, :cond_2c

    .line 658
    .line 659
    const/16 v2, 0x30

    .line 660
    .line 661
    invoke-static {v2}, Lcom/google/protobuf/k;->b(I)I

    .line 662
    .line 663
    .line 664
    move-result v2

    .line 665
    add-int/2addr v1, v2

    .line 666
    :cond_2c
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField1_:I

    .line 667
    .line 668
    and-int/lit16 v2, v2, 0x1000

    .line 669
    .line 670
    if-eqz v2, :cond_2d

    .line 671
    .line 672
    const/16 v2, 0x31

    .line 673
    .line 674
    invoke-static {v2}, Lcom/google/protobuf/k;->b(I)I

    .line 675
    .line 676
    .line 677
    move-result v2

    .line 678
    add-int/2addr v1, v2

    .line 679
    :cond_2d
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField1_:I

    .line 680
    .line 681
    and-int/lit16 v2, v2, 0x2000

    .line 682
    .line 683
    if-eqz v2, :cond_2e

    .line 684
    .line 685
    const/16 v2, 0x32

    .line 686
    .line 687
    move/from16 v28, v4

    .line 688
    .line 689
    move v3, v5

    .line 690
    iget-wide v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->radioStationIdentifier_:J

    .line 691
    .line 692
    invoke-static {v2, v4, v5}, Lcom/google/protobuf/k;->m(IJ)I

    .line 693
    .line 694
    .line 695
    move-result v2

    .line 696
    add-int/2addr v1, v2

    .line 697
    goto :goto_6

    .line 698
    :cond_2e
    move/from16 v28, v4

    .line 699
    .line 700
    move v3, v5

    .line 701
    :goto_6
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField1_:I

    .line 702
    .line 703
    and-int/lit16 v2, v2, 0x4000

    .line 704
    .line 705
    if-eqz v2, :cond_2f

    .line 706
    .line 707
    const/16 v2, 0x34

    .line 708
    .line 709
    iget-object v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->radioStationName_:Ljava/lang/Object;

    .line 710
    .line 711
    invoke-static {v2, v4}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 712
    .line 713
    .line 714
    move-result v2

    .line 715
    add-int/2addr v1, v2

    .line 716
    :cond_2f
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField1_:I

    .line 717
    .line 718
    and-int/2addr v2, v11

    .line 719
    if-eqz v2, :cond_30

    .line 720
    .line 721
    const/16 v2, 0x35

    .line 722
    .line 723
    iget-object v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->radioStationString_:Ljava/lang/Object;

    .line 724
    .line 725
    invoke-static {v2, v4}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 726
    .line 727
    .line 728
    move-result v2

    .line 729
    add-int/2addr v1, v2

    .line 730
    :cond_30
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField1_:I

    .line 731
    .line 732
    and-int/2addr v2, v12

    .line 733
    if-eqz v2, :cond_31

    .line 734
    .line 735
    const/16 v2, 0x36

    .line 736
    .line 737
    iget-wide v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->iTunesStoreIdentifier_:J

    .line 738
    .line 739
    invoke-static {v2, v4, v5}, Lcom/google/protobuf/k;->m(IJ)I

    .line 740
    .line 741
    .line 742
    move-result v2

    .line 743
    add-int/2addr v1, v2

    .line 744
    :cond_31
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField1_:I

    .line 745
    .line 746
    and-int/2addr v2, v13

    .line 747
    if-eqz v2, :cond_32

    .line 748
    .line 749
    const/16 v2, 0x37

    .line 750
    .line 751
    iget-wide v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->iTunesStoreSubscriptionIdentifier_:J

    .line 752
    .line 753
    invoke-static {v2, v4, v5}, Lcom/google/protobuf/k;->m(IJ)I

    .line 754
    .line 755
    .line 756
    move-result v2

    .line 757
    add-int/2addr v1, v2

    .line 758
    :cond_32
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField1_:I

    .line 759
    .line 760
    and-int/2addr v2, v14

    .line 761
    if-eqz v2, :cond_33

    .line 762
    .line 763
    const/16 v2, 0x38

    .line 764
    .line 765
    iget-wide v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->iTunesStoreArtistIdentifier_:J

    .line 766
    .line 767
    invoke-static {v2, v4, v5}, Lcom/google/protobuf/k;->m(IJ)I

    .line 768
    .line 769
    .line 770
    move-result v2

    .line 771
    add-int/2addr v1, v2

    .line 772
    :cond_33
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField1_:I

    .line 773
    .line 774
    and-int/2addr v2, v15

    .line 775
    if-eqz v2, :cond_34

    .line 776
    .line 777
    const/16 v2, 0x39

    .line 778
    .line 779
    iget-wide v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->iTunesStoreAlbumIdentifier_:J

    .line 780
    .line 781
    invoke-static {v2, v4, v5}, Lcom/google/protobuf/k;->m(IJ)I

    .line 782
    .line 783
    .line 784
    move-result v2

    .line 785
    add-int/2addr v1, v2

    .line 786
    :cond_34
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField1_:I

    .line 787
    .line 788
    and-int v2, v2, v16

    .line 789
    .line 790
    if-eqz v2, :cond_35

    .line 791
    .line 792
    const/16 v2, 0x3a

    .line 793
    .line 794
    iget-object v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->purchaseInfoData_:Lcom/google/protobuf/h;

    .line 795
    .line 796
    invoke-static {v2, v4}, Lcom/google/protobuf/k;->c(ILcom/google/protobuf/h;)I

    .line 797
    .line 798
    .line 799
    move-result v2

    .line 800
    add-int/2addr v1, v2

    .line 801
    :cond_35
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField1_:I

    .line 802
    .line 803
    and-int v2, v2, v17

    .line 804
    .line 805
    if-eqz v2, :cond_36

    .line 806
    .line 807
    const/16 v2, 0x3b

    .line 808
    .line 809
    invoke-static {v2}, Lcom/google/protobuf/k;->i(I)I

    .line 810
    .line 811
    .line 812
    move-result v2

    .line 813
    add-int/2addr v1, v2

    .line 814
    :cond_36
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField1_:I

    .line 815
    .line 816
    and-int v2, v2, v28

    .line 817
    .line 818
    if-eqz v2, :cond_37

    .line 819
    .line 820
    const/16 v2, 0x3c

    .line 821
    .line 822
    iget v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->downloadState_:I

    .line 823
    .line 824
    invoke-static {v2, v4}, Lcom/google/protobuf/k;->k(II)I

    .line 825
    .line 826
    .line 827
    move-result v2

    .line 828
    add-int/2addr v1, v2

    .line 829
    :cond_37
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField1_:I

    .line 830
    .line 831
    and-int v2, v2, v19

    .line 832
    .line 833
    if-eqz v2, :cond_38

    .line 834
    .line 835
    const/16 v2, 0x3d

    .line 836
    .line 837
    invoke-static {v2}, Lcom/google/protobuf/k;->i(I)I

    .line 838
    .line 839
    .line 840
    move-result v2

    .line 841
    add-int/2addr v1, v2

    .line 842
    :cond_38
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField1_:I

    .line 843
    .line 844
    and-int v2, v2, v22

    .line 845
    .line 846
    if-eqz v2, :cond_39

    .line 847
    .line 848
    const/16 v2, 0x3e

    .line 849
    .line 850
    iget-object v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->appMetricsData_:Lcom/google/protobuf/h;

    .line 851
    .line 852
    invoke-static {v2, v4}, Lcom/google/protobuf/k;->c(ILcom/google/protobuf/h;)I

    .line 853
    .line 854
    .line 855
    move-result v2

    .line 856
    add-int/2addr v1, v2

    .line 857
    :cond_39
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField1_:I

    .line 858
    .line 859
    and-int v2, v2, v20

    .line 860
    .line 861
    if-eqz v2, :cond_3a

    .line 862
    .line 863
    const/16 v2, 0x3f

    .line 864
    .line 865
    iget-object v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->seriesName_:Ljava/lang/Object;

    .line 866
    .line 867
    invoke-static {v2, v4}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 868
    .line 869
    .line 870
    move-result v2

    .line 871
    add-int/2addr v1, v2

    .line 872
    :cond_3a
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField1_:I

    .line 873
    .line 874
    and-int v2, v2, v21

    .line 875
    .line 876
    if-eqz v2, :cond_3b

    .line 877
    .line 878
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->mediaType_:I

    .line 879
    .line 880
    invoke-static {v10, v2}, Lcom/google/protobuf/k;->k(II)I

    .line 881
    .line 882
    .line 883
    move-result v2

    .line 884
    add-int/2addr v1, v2

    .line 885
    :cond_3b
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField1_:I

    .line 886
    .line 887
    and-int v2, v2, v23

    .line 888
    .line 889
    if-eqz v2, :cond_3c

    .line 890
    .line 891
    const/16 v2, 0x41

    .line 892
    .line 893
    iget v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->mediaSubType_:I

    .line 894
    .line 895
    invoke-static {v2, v4}, Lcom/google/protobuf/k;->k(II)I

    .line 896
    .line 897
    .line 898
    move-result v2

    .line 899
    add-int/2addr v1, v2

    .line 900
    :cond_3c
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField1_:I

    .line 901
    .line 902
    and-int v2, v2, v25

    .line 903
    .line 904
    if-eqz v2, :cond_3d

    .line 905
    .line 906
    const/16 v2, 0x43

    .line 907
    .line 908
    iget-object v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->nowPlayingInfoData_:Lcom/google/protobuf/h;

    .line 909
    .line 910
    invoke-static {v2, v4}, Lcom/google/protobuf/k;->c(ILcom/google/protobuf/h;)I

    .line 911
    .line 912
    .line 913
    move-result v2

    .line 914
    add-int/2addr v1, v2

    .line 915
    :cond_3d
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField1_:I

    .line 916
    .line 917
    and-int v2, v2, v24

    .line 918
    .line 919
    if-eqz v2, :cond_3e

    .line 920
    .line 921
    const/16 v2, 0x44

    .line 922
    .line 923
    iget-object v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->userInfoData_:Lcom/google/protobuf/h;

    .line 924
    .line 925
    invoke-static {v2, v4}, Lcom/google/protobuf/k;->c(ILcom/google/protobuf/h;)I

    .line 926
    .line 927
    .line 928
    move-result v2

    .line 929
    add-int/2addr v1, v2

    .line 930
    :cond_3e
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField1_:I

    .line 931
    .line 932
    and-int v2, v2, v27

    .line 933
    .line 934
    if-eqz v2, :cond_3f

    .line 935
    .line 936
    const/16 v2, 0x45

    .line 937
    .line 938
    invoke-static {v2}, Lcom/google/protobuf/k;->b(I)I

    .line 939
    .line 940
    .line 941
    move-result v2

    .line 942
    add-int/2addr v1, v2

    .line 943
    :cond_3f
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField1_:I

    .line 944
    .line 945
    and-int v2, v2, v26

    .line 946
    .line 947
    if-eqz v2, :cond_40

    .line 948
    .line 949
    const/16 v2, 0x46

    .line 950
    .line 951
    iget-object v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->artworkURL_:Ljava/lang/Object;

    .line 952
    .line 953
    invoke-static {v2, v4}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 954
    .line 955
    .line 956
    move-result v2

    .line 957
    add-int/2addr v1, v2

    .line 958
    :cond_40
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField2_:I

    .line 959
    .line 960
    and-int/lit8 v2, v2, 0x1

    .line 961
    .line 962
    if-eqz v2, :cond_41

    .line 963
    .line 964
    const/16 v2, 0x47

    .line 965
    .line 966
    iget-object v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->lyricsURL_:Ljava/lang/Object;

    .line 967
    .line 968
    invoke-static {v2, v4}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 969
    .line 970
    .line 971
    move-result v2

    .line 972
    add-int/2addr v1, v2

    .line 973
    :cond_41
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField2_:I

    .line 974
    .line 975
    and-int/2addr v2, v3

    .line 976
    if-eqz v2, :cond_42

    .line 977
    .line 978
    const/16 v2, 0x48

    .line 979
    .line 980
    iget-object v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->deviceSpecificUserInfoData_:Lcom/google/protobuf/h;

    .line 981
    .line 982
    invoke-static {v2, v4}, Lcom/google/protobuf/k;->c(ILcom/google/protobuf/h;)I

    .line 983
    .line 984
    .line 985
    move-result v2

    .line 986
    add-int/2addr v1, v2

    .line 987
    :cond_42
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField2_:I

    .line 988
    .line 989
    and-int/2addr v2, v6

    .line 990
    if-eqz v2, :cond_43

    .line 991
    .line 992
    const/16 v2, 0x49

    .line 993
    .line 994
    iget-object v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->collectionInfoData_:Lcom/google/protobuf/h;

    .line 995
    .line 996
    invoke-static {v2, v4}, Lcom/google/protobuf/k;->c(ILcom/google/protobuf/h;)I

    .line 997
    .line 998
    .line 999
    move-result v2

    .line 1000
    add-int/2addr v1, v2

    .line 1001
    :cond_43
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField2_:I

    .line 1002
    .line 1003
    and-int/2addr v2, v7

    .line 1004
    if-eqz v2, :cond_44

    .line 1005
    .line 1006
    const/16 v2, 0x4a

    .line 1007
    .line 1008
    invoke-static {v2}, Lcom/google/protobuf/k;->e(I)I

    .line 1009
    .line 1010
    .line 1011
    move-result v2

    .line 1012
    add-int/2addr v1, v2

    .line 1013
    :cond_44
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField2_:I

    .line 1014
    .line 1015
    and-int/2addr v2, v8

    .line 1016
    if-eqz v2, :cond_45

    .line 1017
    .line 1018
    const/16 v2, 0x4b

    .line 1019
    .line 1020
    invoke-static {v2}, Lcom/google/protobuf/k;->e(I)I

    .line 1021
    .line 1022
    .line 1023
    move-result v2

    .line 1024
    add-int/2addr v1, v2

    .line 1025
    :cond_45
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField2_:I

    .line 1026
    .line 1027
    and-int/2addr v2, v9

    .line 1028
    if-eqz v2, :cond_46

    .line 1029
    .line 1030
    const/16 v2, 0x4c

    .line 1031
    .line 1032
    iget-object v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->serviceIdentifier_:Ljava/lang/Object;

    .line 1033
    .line 1034
    invoke-static {v2, v4}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 1035
    .line 1036
    .line 1037
    move-result v2

    .line 1038
    add-int/2addr v1, v2

    .line 1039
    :cond_46
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField2_:I

    .line 1040
    .line 1041
    and-int/2addr v2, v10

    .line 1042
    if-eqz v2, :cond_47

    .line 1043
    .line 1044
    const/16 v2, 0x4d

    .line 1045
    .line 1046
    iget v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->artworkDataWidthDeprecated_:I

    .line 1047
    .line 1048
    invoke-static {v2, v4}, Lcom/google/protobuf/k;->k(II)I

    .line 1049
    .line 1050
    .line 1051
    move-result v2

    .line 1052
    add-int/2addr v1, v2

    .line 1053
    :cond_47
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField2_:I

    .line 1054
    .line 1055
    and-int/lit16 v2, v2, 0x80

    .line 1056
    .line 1057
    if-eqz v2, :cond_48

    .line 1058
    .line 1059
    const/16 v2, 0x4e

    .line 1060
    .line 1061
    iget v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->artworkDataHeightDeprecated_:I

    .line 1062
    .line 1063
    invoke-static {v2, v4}, Lcom/google/protobuf/k;->k(II)I

    .line 1064
    .line 1065
    .line 1066
    move-result v2

    .line 1067
    add-int/2addr v1, v2

    .line 1068
    :cond_48
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField2_:I

    .line 1069
    .line 1070
    and-int/lit16 v2, v2, 0x100

    .line 1071
    .line 1072
    if-eqz v2, :cond_49

    .line 1073
    .line 1074
    const/16 v2, 0x4f

    .line 1075
    .line 1076
    iget-object v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->currentPlaybackDateData_:Lcom/google/protobuf/h;

    .line 1077
    .line 1078
    invoke-static {v2, v4}, Lcom/google/protobuf/k;->c(ILcom/google/protobuf/h;)I

    .line 1079
    .line 1080
    .line 1081
    move-result v2

    .line 1082
    add-int/2addr v1, v2

    .line 1083
    :cond_49
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField2_:I

    .line 1084
    .line 1085
    and-int/lit16 v2, v2, 0x200

    .line 1086
    .line 1087
    if-eqz v2, :cond_4a

    .line 1088
    .line 1089
    const/16 v2, 0x50

    .line 1090
    .line 1091
    iget-object v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->artworkIdentifier_:Ljava/lang/Object;

    .line 1092
    .line 1093
    invoke-static {v2, v4}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 1094
    .line 1095
    .line 1096
    move-result v2

    .line 1097
    add-int/2addr v1, v2

    .line 1098
    :cond_4a
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField2_:I

    .line 1099
    .line 1100
    and-int/lit16 v2, v2, 0x400

    .line 1101
    .line 1102
    if-eqz v2, :cond_4b

    .line 1103
    .line 1104
    const/16 v2, 0x51

    .line 1105
    .line 1106
    invoke-static {v2}, Lcom/google/protobuf/k;->b(I)I

    .line 1107
    .line 1108
    .line 1109
    move-result v2

    .line 1110
    add-int/2addr v1, v2

    .line 1111
    :cond_4b
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField2_:I

    .line 1112
    .line 1113
    and-int/lit16 v2, v2, 0x800

    .line 1114
    .line 1115
    if-eqz v2, :cond_4c

    .line 1116
    .line 1117
    const/16 v2, 0x52

    .line 1118
    .line 1119
    iget-object v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->artworkURLTemplatesData_:Lcom/google/protobuf/h;

    .line 1120
    .line 1121
    invoke-static {v2, v4}, Lcom/google/protobuf/k;->c(ILcom/google/protobuf/h;)I

    .line 1122
    .line 1123
    .line 1124
    move-result v2

    .line 1125
    add-int/2addr v1, v2

    .line 1126
    :cond_4c
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField2_:I

    .line 1127
    .line 1128
    and-int/lit16 v2, v2, 0x1000

    .line 1129
    .line 1130
    if-eqz v2, :cond_4d

    .line 1131
    .line 1132
    const/16 v2, 0x53

    .line 1133
    .line 1134
    iget-wide v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->legacyUniqueIdentifier_:J

    .line 1135
    .line 1136
    invoke-static {v2, v4, v5}, Lcom/google/protobuf/k;->m(IJ)I

    .line 1137
    .line 1138
    .line 1139
    move-result v2

    .line 1140
    add-int/2addr v1, v2

    .line 1141
    :cond_4d
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField2_:I

    .line 1142
    .line 1143
    and-int/lit16 v2, v2, 0x2000

    .line 1144
    .line 1145
    if-eqz v2, :cond_4e

    .line 1146
    .line 1147
    const/16 v2, 0x54

    .line 1148
    .line 1149
    iget v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->episodeType_:I

    .line 1150
    .line 1151
    invoke-static {v2, v4}, Lcom/google/protobuf/k;->k(II)I

    .line 1152
    .line 1153
    .line 1154
    move-result v2

    .line 1155
    add-int/2addr v1, v2

    .line 1156
    :cond_4e
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField2_:I

    .line 1157
    .line 1158
    and-int/lit16 v2, v2, 0x4000

    .line 1159
    .line 1160
    if-eqz v2, :cond_4f

    .line 1161
    .line 1162
    const/16 v2, 0x55

    .line 1163
    .line 1164
    iget-object v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->artworkFileURL_:Ljava/lang/Object;

    .line 1165
    .line 1166
    invoke-static {v2, v4}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 1167
    .line 1168
    .line 1169
    move-result v2

    .line 1170
    add-int/2addr v1, v2

    .line 1171
    :cond_4f
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField2_:I

    .line 1172
    .line 1173
    and-int/2addr v2, v11

    .line 1174
    if-eqz v2, :cond_50

    .line 1175
    .line 1176
    const/16 v2, 0x56

    .line 1177
    .line 1178
    iget-object v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->brandIdentifier_:Ljava/lang/Object;

    .line 1179
    .line 1180
    invoke-static {v2, v4}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 1181
    .line 1182
    .line 1183
    move-result v2

    .line 1184
    add-int/2addr v1, v2

    .line 1185
    :cond_50
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField2_:I

    .line 1186
    .line 1187
    and-int/2addr v2, v12

    .line 1188
    if-eqz v2, :cond_51

    .line 1189
    .line 1190
    const/16 v2, 0x57

    .line 1191
    .line 1192
    iget-object v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->localizedDurationString_:Ljava/lang/Object;

    .line 1193
    .line 1194
    invoke-static {v2, v4}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 1195
    .line 1196
    .line 1197
    move-result v2

    .line 1198
    add-int/2addr v1, v2

    .line 1199
    :cond_51
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField2_:I

    .line 1200
    .line 1201
    and-int/2addr v2, v13

    .line 1202
    if-eqz v2, :cond_52

    .line 1203
    .line 1204
    const/16 v2, 0x58

    .line 1205
    .line 1206
    iget-object v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->albumYear_:Ljava/lang/Object;

    .line 1207
    .line 1208
    invoke-static {v2, v4}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 1209
    .line 1210
    .line 1211
    move-result v2

    .line 1212
    add-int/2addr v1, v2

    .line 1213
    :cond_52
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField2_:I

    .line 1214
    .line 1215
    and-int/2addr v2, v14

    .line 1216
    if-eqz v2, :cond_53

    .line 1217
    .line 1218
    const/16 v2, 0x59

    .line 1219
    .line 1220
    iget v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->songTraits_:I

    .line 1221
    .line 1222
    invoke-static {v2, v4}, Lcom/google/protobuf/k;->f(II)I

    .line 1223
    .line 1224
    .line 1225
    move-result v2

    .line 1226
    add-int/2addr v1, v2

    .line 1227
    :cond_53
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField2_:I

    .line 1228
    .line 1229
    and-int/2addr v2, v15

    .line 1230
    if-eqz v2, :cond_54

    .line 1231
    .line 1232
    const/16 v2, 0x5a

    .line 1233
    .line 1234
    iget v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->albumTraits_:I

    .line 1235
    .line 1236
    invoke-static {v2, v4}, Lcom/google/protobuf/k;->f(II)I

    .line 1237
    .line 1238
    .line 1239
    move-result v2

    .line 1240
    add-int/2addr v1, v2

    .line 1241
    :cond_54
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField2_:I

    .line 1242
    .line 1243
    and-int v2, v2, v16

    .line 1244
    .line 1245
    if-eqz v2, :cond_55

    .line 1246
    .line 1247
    const/16 v2, 0x5b

    .line 1248
    .line 1249
    iget v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->playlistTraits_:I

    .line 1250
    .line 1251
    invoke-static {v2, v4}, Lcom/google/protobuf/k;->f(II)I

    .line 1252
    .line 1253
    .line 1254
    move-result v2

    .line 1255
    add-int/2addr v1, v2

    .line 1256
    :cond_55
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField2_:I

    .line 1257
    .line 1258
    and-int v2, v2, v17

    .line 1259
    .line 1260
    if-eqz v2, :cond_56

    .line 1261
    .line 1262
    const/16 v2, 0x5c

    .line 1263
    .line 1264
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getPreferredFormat()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    .line 1265
    .line 1266
    .line 1267
    move-result-object v4

    .line 1268
    invoke-static {v2, v4}, Lcom/google/protobuf/k;->o(ILcom/google/protobuf/g0;)I

    .line 1269
    .line 1270
    .line 1271
    move-result v2

    .line 1272
    add-int/2addr v1, v2

    .line 1273
    :cond_56
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField2_:I

    .line 1274
    .line 1275
    and-int v2, v2, v28

    .line 1276
    .line 1277
    if-eqz v2, :cond_57

    .line 1278
    .line 1279
    const/16 v2, 0x5d

    .line 1280
    .line 1281
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getActiveFormat()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    .line 1282
    .line 1283
    .line 1284
    move-result-object v4

    .line 1285
    invoke-static {v2, v4}, Lcom/google/protobuf/k;->o(ILcom/google/protobuf/g0;)I

    .line 1286
    .line 1287
    .line 1288
    move-result v2

    .line 1289
    add-int/2addr v1, v2

    .line 1290
    :cond_57
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField2_:I

    .line 1291
    .line 1292
    and-int v2, v2, v19

    .line 1293
    .line 1294
    if-eqz v2, :cond_58

    .line 1295
    .line 1296
    const/16 v2, 0x5e

    .line 1297
    .line 1298
    iget v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->activeFormatJustification_:I

    .line 1299
    .line 1300
    invoke-static {v2, v4}, Lcom/google/protobuf/k;->f(II)I

    .line 1301
    .line 1302
    .line 1303
    move-result v2

    .line 1304
    add-int/2addr v1, v2

    .line 1305
    :cond_58
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField2_:I

    .line 1306
    .line 1307
    and-int v2, v2, v22

    .line 1308
    .line 1309
    if-eqz v2, :cond_59

    .line 1310
    .line 1311
    const/16 v2, 0x5f

    .line 1312
    .line 1313
    iget v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->formatTierPreference_:I

    .line 1314
    .line 1315
    invoke-static {v2, v4}, Lcom/google/protobuf/k;->f(II)I

    .line 1316
    .line 1317
    .line 1318
    move-result v2

    .line 1319
    add-int/2addr v1, v2

    .line 1320
    :cond_59
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField2_:I

    .line 1321
    .line 1322
    and-int v2, v2, v20

    .line 1323
    .line 1324
    if-eqz v2, :cond_5a

    .line 1325
    .line 1326
    const/16 v2, 0x60

    .line 1327
    .line 1328
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getAudioRoute()Lcom/apple/android/music/remoteclient/generated/AudioRouteProtobuf;

    .line 1329
    .line 1330
    .line 1331
    move-result-object v4

    .line 1332
    invoke-static {v2, v4}, Lcom/google/protobuf/k;->o(ILcom/google/protobuf/g0;)I

    .line 1333
    .line 1334
    .line 1335
    move-result v2

    .line 1336
    add-int/2addr v1, v2

    .line 1337
    :cond_5a
    const/4 v2, 0x0

    .line 1338
    :goto_7
    iget-object v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->alternativeFormats_:Ljava/util/List;

    .line 1339
    .line 1340
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 1341
    .line 1342
    .line 1343
    move-result v4

    .line 1344
    if-ge v2, v4, :cond_5b

    .line 1345
    .line 1346
    iget-object v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->alternativeFormats_:Ljava/util/List;

    .line 1347
    .line 1348
    invoke-interface {v4, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1349
    .line 1350
    .line 1351
    move-result-object v4

    .line 1352
    check-cast v4, Lcom/google/protobuf/g0;

    .line 1353
    .line 1354
    const/16 v5, 0x61

    .line 1355
    .line 1356
    invoke-static {v5, v4}, Lcom/google/protobuf/k;->o(ILcom/google/protobuf/g0;)I

    .line 1357
    .line 1358
    .line 1359
    move-result v4

    .line 1360
    add-int/2addr v1, v4

    .line 1361
    add-int/lit8 v2, v2, 0x1

    .line 1362
    .line 1363
    goto :goto_7

    .line 1364
    :cond_5b
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField2_:I

    .line 1365
    .line 1366
    and-int v2, v2, v21

    .line 1367
    .line 1368
    if-eqz v2, :cond_5c

    .line 1369
    .line 1370
    const/16 v2, 0x62

    .line 1371
    .line 1372
    invoke-static {v2}, Lcom/google/protobuf/k;->b(I)I

    .line 1373
    .line 1374
    .line 1375
    move-result v2

    .line 1376
    add-int/2addr v1, v2

    .line 1377
    :cond_5c
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField2_:I

    .line 1378
    .line 1379
    and-int v2, v2, v23

    .line 1380
    .line 1381
    if-eqz v2, :cond_5d

    .line 1382
    .line 1383
    const/16 v2, 0x63

    .line 1384
    .line 1385
    invoke-static {v2}, Lcom/google/protobuf/k;->b(I)I

    .line 1386
    .line 1387
    .line 1388
    move-result v2

    .line 1389
    add-int/2addr v1, v2

    .line 1390
    :cond_5d
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField2_:I

    .line 1391
    .line 1392
    and-int v2, v2, v25

    .line 1393
    .line 1394
    if-eqz v2, :cond_5e

    .line 1395
    .line 1396
    const/16 v2, 0x64

    .line 1397
    .line 1398
    iget-object v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->participantName_:Ljava/lang/Object;

    .line 1399
    .line 1400
    invoke-static {v2, v4}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 1401
    .line 1402
    .line 1403
    move-result v2

    .line 1404
    add-int/2addr v1, v2

    .line 1405
    :cond_5e
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField2_:I

    .line 1406
    .line 1407
    and-int v2, v2, v24

    .line 1408
    .line 1409
    if-eqz v2, :cond_5f

    .line 1410
    .line 1411
    const/16 v2, 0x65

    .line 1412
    .line 1413
    iget-object v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->participantIdentifier_:Ljava/lang/Object;

    .line 1414
    .line 1415
    invoke-static {v2, v4}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 1416
    .line 1417
    .line 1418
    move-result v2

    .line 1419
    add-int/2addr v1, v2

    .line 1420
    :cond_5f
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField2_:I

    .line 1421
    .line 1422
    and-int v2, v2, v27

    .line 1423
    .line 1424
    if-eqz v2, :cond_60

    .line 1425
    .line 1426
    const/16 v2, 0x66

    .line 1427
    .line 1428
    iget-object v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->classicalWork_:Ljava/lang/Object;

    .line 1429
    .line 1430
    invoke-static {v2, v4}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 1431
    .line 1432
    .line 1433
    move-result v2

    .line 1434
    add-int/2addr v1, v2

    .line 1435
    :cond_60
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField2_:I

    .line 1436
    .line 1437
    and-int v2, v2, v26

    .line 1438
    .line 1439
    if-eqz v2, :cond_61

    .line 1440
    .line 1441
    const/16 v2, 0x67

    .line 1442
    .line 1443
    iget-wide v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->reportingAdamID_:J

    .line 1444
    .line 1445
    invoke-static {v2, v4, v5}, Lcom/google/protobuf/k;->m(IJ)I

    .line 1446
    .line 1447
    .line 1448
    move-result v2

    .line 1449
    add-int/2addr v1, v2

    .line 1450
    :cond_61
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField3_:I

    .line 1451
    .line 1452
    and-int/lit8 v2, v2, 0x1

    .line 1453
    .line 1454
    if-eqz v2, :cond_62

    .line 1455
    .line 1456
    const/16 v2, 0x68

    .line 1457
    .line 1458
    iget-wide v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->lyricsAdamID_:J

    .line 1459
    .line 1460
    invoke-static {v2, v4, v5}, Lcom/google/protobuf/k;->m(IJ)I

    .line 1461
    .line 1462
    .line 1463
    move-result v2

    .line 1464
    add-int/2addr v1, v2

    .line 1465
    :cond_62
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField3_:I

    .line 1466
    .line 1467
    and-int/2addr v2, v3

    .line 1468
    if-eqz v2, :cond_63

    .line 1469
    .line 1470
    const/16 v2, 0x69

    .line 1471
    .line 1472
    iget-wide v3, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->iTunesStoreAlbumArtistIdentifier_:J

    .line 1473
    .line 1474
    invoke-static {v2, v3, v4}, Lcom/google/protobuf/k;->m(IJ)I

    .line 1475
    .line 1476
    .line 1477
    move-result v2

    .line 1478
    add-int/2addr v1, v2

    .line 1479
    :cond_63
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField3_:I

    .line 1480
    .line 1481
    and-int/2addr v2, v6

    .line 1482
    if-eqz v2, :cond_64

    .line 1483
    .line 1484
    const/16 v2, 0x6a

    .line 1485
    .line 1486
    iget-object v3, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->durationStringLocalizationKey_:Ljava/lang/Object;

    .line 1487
    .line 1488
    invoke-static {v2, v3}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 1489
    .line 1490
    .line 1491
    move-result v2

    .line 1492
    add-int/2addr v1, v2

    .line 1493
    :cond_64
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField3_:I

    .line 1494
    .line 1495
    and-int/2addr v2, v7

    .line 1496
    if-eqz v2, :cond_65

    .line 1497
    .line 1498
    const/16 v2, 0x6b

    .line 1499
    .line 1500
    invoke-static {v2}, Lcom/google/protobuf/k;->b(I)I

    .line 1501
    .line 1502
    .line 1503
    move-result v2

    .line 1504
    add-int/2addr v1, v2

    .line 1505
    :cond_65
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField3_:I

    .line 1506
    .line 1507
    and-int/2addr v2, v8

    .line 1508
    if-eqz v2, :cond_66

    .line 1509
    .line 1510
    const/16 v2, 0x6c

    .line 1511
    .line 1512
    iget-object v3, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->internationalStandardRecordingCode_:Ljava/lang/Object;

    .line 1513
    .line 1514
    invoke-static {v2, v3}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 1515
    .line 1516
    .line 1517
    move-result v2

    .line 1518
    add-int/2addr v1, v2

    .line 1519
    :cond_66
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getUnknownFields()Lcom/google/protobuf/M0;

    .line 1520
    .line 1521
    .line 1522
    move-result-object v2

    .line 1523
    invoke-virtual {v2}, Lcom/google/protobuf/M0;->getSerializedSize()I

    .line 1524
    .line 1525
    .line 1526
    move-result v2

    .line 1527
    add-int/2addr v2, v1

    .line 1528
    iput v2, v0, Lcom/google/protobuf/a;->memoizedSize:I

    .line 1529
    .line 1530
    return v2
.end method

.method public getSeriesName()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->seriesName_:Ljava/lang/Object;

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
    return-object v0

    .line 10
    :cond_0
    check-cast v0, Lcom/google/protobuf/h;

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    sget-object v1, Lcom/google/protobuf/K;->a:Ljava/nio/charset/Charset;

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Lcom/google/protobuf/h;->B(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0}, Lcom/google/protobuf/h;->r()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->seriesName_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getSeriesNameBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->seriesName_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->seriesName_:Ljava/lang/Object;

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
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->serviceIdentifier_:Ljava/lang/Object;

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
    return-object v0

    .line 10
    :cond_0
    check-cast v0, Lcom/google/protobuf/h;

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    sget-object v1, Lcom/google/protobuf/K;->a:Ljava/nio/charset/Charset;

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Lcom/google/protobuf/h;->B(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0}, Lcom/google/protobuf/h;->r()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->serviceIdentifier_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getServiceIdentifierBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->serviceIdentifier_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->serviceIdentifier_:Ljava/lang/Object;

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->songTraits_:I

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
    iget-wide v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->startTime_:D

    .line 2
    .line 3
    return-wide v0
.end method

.method public getSubtitle()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->subtitle_:Ljava/lang/Object;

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
    return-object v0

    .line 10
    :cond_0
    check-cast v0, Lcom/google/protobuf/h;

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    sget-object v1, Lcom/google/protobuf/K;->a:Ljava/nio/charset/Charset;

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Lcom/google/protobuf/h;->B(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0}, Lcom/google/protobuf/h;->r()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->subtitle_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getSubtitleBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->subtitle_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->subtitle_:Ljava/lang/Object;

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
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->title_:Ljava/lang/Object;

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
    return-object v0

    .line 10
    :cond_0
    check-cast v0, Lcom/google/protobuf/h;

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    sget-object v1, Lcom/google/protobuf/K;->a:Ljava/nio/charset/Charset;

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Lcom/google/protobuf/h;->B(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0}, Lcom/google/protobuf/h;->r()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->title_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getTitleBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->title_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->title_:Ljava/lang/Object;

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->totalDiscCount_:I

    .line 2
    .line 3
    return p0
.end method

.method public getTotalTrackCount()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->totalTrackCount_:I

    .line 2
    .line 3
    return p0
.end method

.method public getTrackArtistName()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->trackArtistName_:Ljava/lang/Object;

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
    return-object v0

    .line 10
    :cond_0
    check-cast v0, Lcom/google/protobuf/h;

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    sget-object v1, Lcom/google/protobuf/K;->a:Ljava/nio/charset/Charset;

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Lcom/google/protobuf/h;->B(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0}, Lcom/google/protobuf/h;->r()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->trackArtistName_:Ljava/lang/Object;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public getTrackArtistNameBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->trackArtistName_:Ljava/lang/Object;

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
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->trackArtistName_:Ljava/lang/Object;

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->trackNumber_:I

    .line 2
    .line 3
    return p0
.end method

.method public final getUnknownFields()Lcom/google/protobuf/M0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/protobuf/I;->unknownFields:Lcom/google/protobuf/M0;

    .line 2
    .line 3
    return-object p0
.end method

.method public getUserInfoData()Lcom/google/protobuf/h;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->userInfoData_:Lcom/google/protobuf/h;

    .line 2
    .line 3
    return-object p0
.end method

.method public hasActiveFormat()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField2_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField2_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField2_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField2_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField1_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField2_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField2_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField2_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField2_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField1_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField2_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField2_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField2_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField1_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField2_:I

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

.method public hasCollectionIdentifier()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField2_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField1_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField2_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField1_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField2_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField1_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField1_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField1_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField3_:I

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

.method public hasEditingStyleFlags()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField1_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField2_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField2_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField2_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField1_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField2_:I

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

.method public hasITunesStoreAlbumArtistIdentifier()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField3_:I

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

.method public hasITunesStoreAlbumIdentifier()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField1_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField1_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField1_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField1_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField2_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField3_:I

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

.method public hasIsAdvertisement()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField2_:I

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

.method public hasIsAlwaysLive()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField1_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField1_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField1_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField2_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField3_:I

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

.method public hasIsSharable()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField1_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField1_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField2_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField2_:I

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
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField3_:I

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

.method public hasLyricsAvailable()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField2_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField1_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField1_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField1_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField2_:I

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

.method public hasParticipantName()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField2_:I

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

.method public hasPlayCount()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField1_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField2_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField2_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField1_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField1_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField1_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField1_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField2_:I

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

.method public hasSeasonNumber()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField1_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField2_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField2_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField1_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField1_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField0_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField1_:I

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField1_:I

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

.method public hashCode()I
    .locals 6

    .line 1
    iget v0, p0, Lcom/google/protobuf/b;->memoizedHashCode:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return v0

    .line 6
    :cond_0
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getDescriptor()Lcom/google/protobuf/q$b;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    add-int/lit16 v0, v0, 0x30b

    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasTitle()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    const/16 v2, 0x35

    .line 21
    .line 22
    if-eqz v1, :cond_1

    .line 23
    .line 24
    const/16 v1, 0x25

    .line 25
    .line 26
    const/4 v3, 0x1

    .line 27
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getTitle()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    add-int/2addr v0, v1

    .line 40
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasSubtitle()Z

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    if-eqz v1, :cond_2

    .line 45
    .line 46
    const/16 v1, 0x25

    .line 47
    .line 48
    const/4 v3, 0x2

    .line 49
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getSubtitle()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 58
    .line 59
    .line 60
    move-result v1

    .line 61
    add-int/2addr v0, v1

    .line 62
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasIsContainer()Z

    .line 63
    .line 64
    .line 65
    move-result v1

    .line 66
    if-eqz v1, :cond_3

    .line 67
    .line 68
    const/16 v1, 0x25

    .line 69
    .line 70
    const/4 v3, 0x3

    .line 71
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 72
    .line 73
    .line 74
    move-result v0

    .line 75
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getIsContainer()Z

    .line 76
    .line 77
    .line 78
    move-result v1

    .line 79
    invoke-static {v1}, Lcom/google/protobuf/K;->b(Z)I

    .line 80
    .line 81
    .line 82
    move-result v1

    .line 83
    add-int/2addr v0, v1

    .line 84
    :cond_3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasIsPlayable()Z

    .line 85
    .line 86
    .line 87
    move-result v1

    .line 88
    if-eqz v1, :cond_4

    .line 89
    .line 90
    const/16 v1, 0x25

    .line 91
    .line 92
    const/4 v3, 0x4

    .line 93
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 94
    .line 95
    .line 96
    move-result v0

    .line 97
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getIsPlayable()Z

    .line 98
    .line 99
    .line 100
    move-result v1

    .line 101
    invoke-static {v1}, Lcom/google/protobuf/K;->b(Z)I

    .line 102
    .line 103
    .line 104
    move-result v1

    .line 105
    add-int/2addr v0, v1

    .line 106
    :cond_4
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasPlaybackProgress()Z

    .line 107
    .line 108
    .line 109
    move-result v1

    .line 110
    if-eqz v1, :cond_5

    .line 111
    .line 112
    const/16 v1, 0x25

    .line 113
    .line 114
    const/4 v3, 0x5

    .line 115
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 116
    .line 117
    .line 118
    move-result v0

    .line 119
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getPlaybackProgress()F

    .line 120
    .line 121
    .line 122
    move-result v1

    .line 123
    invoke-static {v1}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 124
    .line 125
    .line 126
    move-result v1

    .line 127
    add-int/2addr v0, v1

    .line 128
    :cond_5
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasAlbumName()Z

    .line 129
    .line 130
    .line 131
    move-result v1

    .line 132
    if-eqz v1, :cond_6

    .line 133
    .line 134
    const/16 v1, 0x25

    .line 135
    .line 136
    const/4 v3, 0x6

    .line 137
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 138
    .line 139
    .line 140
    move-result v0

    .line 141
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getAlbumName()Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v1

    .line 145
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 146
    .line 147
    .line 148
    move-result v1

    .line 149
    add-int/2addr v0, v1

    .line 150
    :cond_6
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasTrackArtistName()Z

    .line 151
    .line 152
    .line 153
    move-result v1

    .line 154
    if-eqz v1, :cond_7

    .line 155
    .line 156
    const/16 v1, 0x25

    .line 157
    .line 158
    const/4 v3, 0x7

    .line 159
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 160
    .line 161
    .line 162
    move-result v0

    .line 163
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getTrackArtistName()Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object v1

    .line 167
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 168
    .line 169
    .line 170
    move-result v1

    .line 171
    add-int/2addr v0, v1

    .line 172
    :cond_7
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasAlbumArtistName()Z

    .line 173
    .line 174
    .line 175
    move-result v1

    .line 176
    if-eqz v1, :cond_8

    .line 177
    .line 178
    const/16 v1, 0x25

    .line 179
    .line 180
    const/16 v3, 0x8

    .line 181
    .line 182
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 183
    .line 184
    .line 185
    move-result v0

    .line 186
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getAlbumArtistName()Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object v1

    .line 190
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 191
    .line 192
    .line 193
    move-result v1

    .line 194
    add-int/2addr v0, v1

    .line 195
    :cond_8
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasDirectorName()Z

    .line 196
    .line 197
    .line 198
    move-result v1

    .line 199
    if-eqz v1, :cond_9

    .line 200
    .line 201
    const/16 v1, 0x25

    .line 202
    .line 203
    const/16 v3, 0x9

    .line 204
    .line 205
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 206
    .line 207
    .line 208
    move-result v0

    .line 209
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getDirectorName()Ljava/lang/String;

    .line 210
    .line 211
    .line 212
    move-result-object v1

    .line 213
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 214
    .line 215
    .line 216
    move-result v1

    .line 217
    add-int/2addr v0, v1

    .line 218
    :cond_9
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasSeasonNumber()Z

    .line 219
    .line 220
    .line 221
    move-result v1

    .line 222
    if-eqz v1, :cond_a

    .line 223
    .line 224
    const/16 v1, 0x25

    .line 225
    .line 226
    const/16 v3, 0xa

    .line 227
    .line 228
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 229
    .line 230
    .line 231
    move-result v0

    .line 232
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getSeasonNumber()I

    .line 233
    .line 234
    .line 235
    move-result v1

    .line 236
    add-int/2addr v0, v1

    .line 237
    :cond_a
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasEpisodeNumber()Z

    .line 238
    .line 239
    .line 240
    move-result v1

    .line 241
    if-eqz v1, :cond_b

    .line 242
    .line 243
    const/16 v1, 0x25

    .line 244
    .line 245
    const/16 v3, 0xb

    .line 246
    .line 247
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 248
    .line 249
    .line 250
    move-result v0

    .line 251
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getEpisodeNumber()I

    .line 252
    .line 253
    .line 254
    move-result v1

    .line 255
    add-int/2addr v0, v1

    .line 256
    :cond_b
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasReleaseDate()Z

    .line 257
    .line 258
    .line 259
    move-result v1

    .line 260
    if-eqz v1, :cond_c

    .line 261
    .line 262
    const/16 v1, 0x25

    .line 263
    .line 264
    const/16 v3, 0xc

    .line 265
    .line 266
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 267
    .line 268
    .line 269
    move-result v0

    .line 270
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getReleaseDate()D

    .line 271
    .line 272
    .line 273
    move-result-wide v3

    .line 274
    invoke-static {v3, v4}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 275
    .line 276
    .line 277
    move-result-wide v3

    .line 278
    invoke-static {v3, v4}, Lcom/google/protobuf/K;->c(J)I

    .line 279
    .line 280
    .line 281
    move-result v1

    .line 282
    add-int/2addr v0, v1

    .line 283
    :cond_c
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasPlayCount()Z

    .line 284
    .line 285
    .line 286
    move-result v1

    .line 287
    if-eqz v1, :cond_d

    .line 288
    .line 289
    const/16 v1, 0x25

    .line 290
    .line 291
    const/16 v3, 0xd

    .line 292
    .line 293
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 294
    .line 295
    .line 296
    move-result v0

    .line 297
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getPlayCount()I

    .line 298
    .line 299
    .line 300
    move-result v1

    .line 301
    add-int/2addr v0, v1

    .line 302
    :cond_d
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasDuration()Z

    .line 303
    .line 304
    .line 305
    move-result v1

    .line 306
    if-eqz v1, :cond_e

    .line 307
    .line 308
    const/16 v1, 0x25

    .line 309
    .line 310
    const/16 v3, 0xe

    .line 311
    .line 312
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 313
    .line 314
    .line 315
    move-result v0

    .line 316
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getDuration()D

    .line 317
    .line 318
    .line 319
    move-result-wide v3

    .line 320
    invoke-static {v3, v4}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 321
    .line 322
    .line 323
    move-result-wide v3

    .line 324
    invoke-static {v3, v4}, Lcom/google/protobuf/K;->c(J)I

    .line 325
    .line 326
    .line 327
    move-result v1

    .line 328
    add-int/2addr v0, v1

    .line 329
    :cond_e
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasLocalizedContentRating()Z

    .line 330
    .line 331
    .line 332
    move-result v1

    .line 333
    if-eqz v1, :cond_f

    .line 334
    .line 335
    const/16 v1, 0x25

    .line 336
    .line 337
    const/16 v3, 0xf

    .line 338
    .line 339
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 340
    .line 341
    .line 342
    move-result v0

    .line 343
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getLocalizedContentRating()Ljava/lang/String;

    .line 344
    .line 345
    .line 346
    move-result-object v1

    .line 347
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 348
    .line 349
    .line 350
    move-result v1

    .line 351
    add-int/2addr v0, v1

    .line 352
    :cond_f
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasIsExplicitItem()Z

    .line 353
    .line 354
    .line 355
    move-result v1

    .line 356
    if-eqz v1, :cond_10

    .line 357
    .line 358
    const/16 v1, 0x25

    .line 359
    .line 360
    const/16 v3, 0x10

    .line 361
    .line 362
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 363
    .line 364
    .line 365
    move-result v0

    .line 366
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getIsExplicitItem()Z

    .line 367
    .line 368
    .line 369
    move-result v1

    .line 370
    invoke-static {v1}, Lcom/google/protobuf/K;->b(Z)I

    .line 371
    .line 372
    .line 373
    move-result v1

    .line 374
    add-int/2addr v0, v1

    .line 375
    :cond_10
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasPlaylistType()Z

    .line 376
    .line 377
    .line 378
    move-result v1

    .line 379
    if-eqz v1, :cond_11

    .line 380
    .line 381
    const/16 v1, 0x25

    .line 382
    .line 383
    const/16 v3, 0x11

    .line 384
    .line 385
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 386
    .line 387
    .line 388
    move-result v0

    .line 389
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getPlaylistType()I

    .line 390
    .line 391
    .line 392
    move-result v1

    .line 393
    add-int/2addr v0, v1

    .line 394
    :cond_11
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasRadioStationType()Z

    .line 395
    .line 396
    .line 397
    move-result v1

    .line 398
    if-eqz v1, :cond_12

    .line 399
    .line 400
    const/16 v1, 0x25

    .line 401
    .line 402
    const/16 v3, 0x12

    .line 403
    .line 404
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 405
    .line 406
    .line 407
    move-result v0

    .line 408
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getRadioStationType()I

    .line 409
    .line 410
    .line 411
    move-result v1

    .line 412
    add-int/2addr v0, v1

    .line 413
    :cond_12
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasArtworkAvailable()Z

    .line 414
    .line 415
    .line 416
    move-result v1

    .line 417
    if-eqz v1, :cond_13

    .line 418
    .line 419
    const/16 v1, 0x25

    .line 420
    .line 421
    const/16 v3, 0x13

    .line 422
    .line 423
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 424
    .line 425
    .line 426
    move-result v0

    .line 427
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getArtworkAvailable()Z

    .line 428
    .line 429
    .line 430
    move-result v1

    .line 431
    invoke-static {v1}, Lcom/google/protobuf/K;->b(Z)I

    .line 432
    .line 433
    .line 434
    move-result v1

    .line 435
    add-int/2addr v0, v1

    .line 436
    :cond_13
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasInfoAvailable()Z

    .line 437
    .line 438
    .line 439
    move-result v1

    .line 440
    if-eqz v1, :cond_14

    .line 441
    .line 442
    const/16 v1, 0x25

    .line 443
    .line 444
    const/16 v3, 0x15

    .line 445
    .line 446
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 447
    .line 448
    .line 449
    move-result v0

    .line 450
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getInfoAvailable()Z

    .line 451
    .line 452
    .line 453
    move-result v1

    .line 454
    invoke-static {v1}, Lcom/google/protobuf/K;->b(Z)I

    .line 455
    .line 456
    .line 457
    move-result v1

    .line 458
    add-int/2addr v0, v1

    .line 459
    :cond_14
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasLanguageOptionsAvailable()Z

    .line 460
    .line 461
    .line 462
    move-result v1

    .line 463
    if-eqz v1, :cond_15

    .line 464
    .line 465
    const/16 v1, 0x25

    .line 466
    .line 467
    const/16 v3, 0x16

    .line 468
    .line 469
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 470
    .line 471
    .line 472
    move-result v0

    .line 473
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getLanguageOptionsAvailable()Z

    .line 474
    .line 475
    .line 476
    move-result v1

    .line 477
    invoke-static {v1}, Lcom/google/protobuf/K;->b(Z)I

    .line 478
    .line 479
    .line 480
    move-result v1

    .line 481
    add-int/2addr v0, v1

    .line 482
    :cond_15
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasNumberOfSections()Z

    .line 483
    .line 484
    .line 485
    move-result v1

    .line 486
    if-eqz v1, :cond_16

    .line 487
    .line 488
    const/16 v1, 0x25

    .line 489
    .line 490
    const/16 v3, 0x17

    .line 491
    .line 492
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 493
    .line 494
    .line 495
    move-result v0

    .line 496
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getNumberOfSections()I

    .line 497
    .line 498
    .line 499
    move-result v1

    .line 500
    add-int/2addr v0, v1

    .line 501
    :cond_16
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasLyricsAvailable()Z

    .line 502
    .line 503
    .line 504
    move-result v1

    .line 505
    if-eqz v1, :cond_17

    .line 506
    .line 507
    const/16 v1, 0x25

    .line 508
    .line 509
    const/16 v3, 0x18

    .line 510
    .line 511
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 512
    .line 513
    .line 514
    move-result v0

    .line 515
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getLyricsAvailable()Z

    .line 516
    .line 517
    .line 518
    move-result v1

    .line 519
    invoke-static {v1}, Lcom/google/protobuf/K;->b(Z)I

    .line 520
    .line 521
    .line 522
    move-result v1

    .line 523
    add-int/2addr v0, v1

    .line 524
    :cond_17
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasEditingStyleFlags()Z

    .line 525
    .line 526
    .line 527
    move-result v1

    .line 528
    if-eqz v1, :cond_18

    .line 529
    .line 530
    const/16 v1, 0x25

    .line 531
    .line 532
    const/16 v3, 0x19

    .line 533
    .line 534
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 535
    .line 536
    .line 537
    move-result v0

    .line 538
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getEditingStyleFlags()I

    .line 539
    .line 540
    .line 541
    move-result v1

    .line 542
    add-int/2addr v0, v1

    .line 543
    :cond_18
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasIsStreamingContent()Z

    .line 544
    .line 545
    .line 546
    move-result v1

    .line 547
    if-eqz v1, :cond_19

    .line 548
    .line 549
    const/16 v1, 0x25

    .line 550
    .line 551
    const/16 v3, 0x1a

    .line 552
    .line 553
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 554
    .line 555
    .line 556
    move-result v0

    .line 557
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getIsStreamingContent()Z

    .line 558
    .line 559
    .line 560
    move-result v1

    .line 561
    invoke-static {v1}, Lcom/google/protobuf/K;->b(Z)I

    .line 562
    .line 563
    .line 564
    move-result v1

    .line 565
    add-int/2addr v0, v1

    .line 566
    :cond_19
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasIsCurrentlyPlaying()Z

    .line 567
    .line 568
    .line 569
    move-result v1

    .line 570
    if-eqz v1, :cond_1a

    .line 571
    .line 572
    const/16 v1, 0x25

    .line 573
    .line 574
    const/16 v3, 0x1b

    .line 575
    .line 576
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 577
    .line 578
    .line 579
    move-result v0

    .line 580
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getIsCurrentlyPlaying()Z

    .line 581
    .line 582
    .line 583
    move-result v1

    .line 584
    invoke-static {v1}, Lcom/google/protobuf/K;->b(Z)I

    .line 585
    .line 586
    .line 587
    move-result v1

    .line 588
    add-int/2addr v0, v1

    .line 589
    :cond_1a
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasCollectionIdentifier()Z

    .line 590
    .line 591
    .line 592
    move-result v1

    .line 593
    if-eqz v1, :cond_1b

    .line 594
    .line 595
    const/16 v1, 0x25

    .line 596
    .line 597
    const/16 v3, 0x1c

    .line 598
    .line 599
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 600
    .line 601
    .line 602
    move-result v0

    .line 603
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getCollectionIdentifier()Ljava/lang/String;

    .line 604
    .line 605
    .line 606
    move-result-object v1

    .line 607
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 608
    .line 609
    .line 610
    move-result v1

    .line 611
    add-int/2addr v0, v1

    .line 612
    :cond_1b
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasProfileIdentifier()Z

    .line 613
    .line 614
    .line 615
    move-result v1

    .line 616
    const/16 v3, 0x1d

    .line 617
    .line 618
    if-eqz v1, :cond_1c

    .line 619
    .line 620
    const/16 v1, 0x25

    .line 621
    .line 622
    invoke-static {v0, v1, v3, v2}, LH4/b;->a(IIII)I

    .line 623
    .line 624
    .line 625
    move-result v0

    .line 626
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getProfileIdentifier()Ljava/lang/String;

    .line 627
    .line 628
    .line 629
    move-result-object v1

    .line 630
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 631
    .line 632
    .line 633
    move-result v1

    .line 634
    add-int/2addr v0, v1

    .line 635
    :cond_1c
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasStartTime()Z

    .line 636
    .line 637
    .line 638
    move-result v1

    .line 639
    if-eqz v1, :cond_1d

    .line 640
    .line 641
    const/16 v1, 0x25

    .line 642
    .line 643
    const/16 v4, 0x1e

    .line 644
    .line 645
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 646
    .line 647
    .line 648
    move-result v0

    .line 649
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getStartTime()D

    .line 650
    .line 651
    .line 652
    move-result-wide v4

    .line 653
    invoke-static {v4, v5}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 654
    .line 655
    .line 656
    move-result-wide v4

    .line 657
    invoke-static {v4, v5}, Lcom/google/protobuf/K;->c(J)I

    .line 658
    .line 659
    .line 660
    move-result v1

    .line 661
    add-int/2addr v0, v1

    .line 662
    :cond_1d
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasArtworkMIMEType()Z

    .line 663
    .line 664
    .line 665
    move-result v1

    .line 666
    if-eqz v1, :cond_1e

    .line 667
    .line 668
    const/16 v1, 0x25

    .line 669
    .line 670
    const/16 v4, 0x1f

    .line 671
    .line 672
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 673
    .line 674
    .line 675
    move-result v0

    .line 676
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getArtworkMIMEType()Ljava/lang/String;

    .line 677
    .line 678
    .line 679
    move-result-object v1

    .line 680
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 681
    .line 682
    .line 683
    move-result v1

    .line 684
    add-int/2addr v0, v1

    .line 685
    :cond_1e
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasAssetURLString()Z

    .line 686
    .line 687
    .line 688
    move-result v1

    .line 689
    if-eqz v1, :cond_1f

    .line 690
    .line 691
    const/16 v1, 0x25

    .line 692
    .line 693
    const/16 v4, 0x20

    .line 694
    .line 695
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 696
    .line 697
    .line 698
    move-result v0

    .line 699
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getAssetURLString()Ljava/lang/String;

    .line 700
    .line 701
    .line 702
    move-result-object v1

    .line 703
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 704
    .line 705
    .line 706
    move-result v1

    .line 707
    add-int/2addr v0, v1

    .line 708
    :cond_1f
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasComposer()Z

    .line 709
    .line 710
    .line 711
    move-result v1

    .line 712
    if-eqz v1, :cond_20

    .line 713
    .line 714
    const/16 v1, 0x25

    .line 715
    .line 716
    const/16 v4, 0x21

    .line 717
    .line 718
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 719
    .line 720
    .line 721
    move-result v0

    .line 722
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getComposer()Ljava/lang/String;

    .line 723
    .line 724
    .line 725
    move-result-object v1

    .line 726
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 727
    .line 728
    .line 729
    move-result v1

    .line 730
    add-int/2addr v0, v1

    .line 731
    :cond_20
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasDiscNumber()Z

    .line 732
    .line 733
    .line 734
    move-result v1

    .line 735
    if-eqz v1, :cond_21

    .line 736
    .line 737
    const/16 v1, 0x25

    .line 738
    .line 739
    const/16 v4, 0x22

    .line 740
    .line 741
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 742
    .line 743
    .line 744
    move-result v0

    .line 745
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getDiscNumber()I

    .line 746
    .line 747
    .line 748
    move-result v1

    .line 749
    add-int/2addr v0, v1

    .line 750
    :cond_21
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasElapsedTime()Z

    .line 751
    .line 752
    .line 753
    move-result v1

    .line 754
    if-eqz v1, :cond_22

    .line 755
    .line 756
    const/16 v1, 0x25

    .line 757
    .line 758
    const/16 v4, 0x23

    .line 759
    .line 760
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 761
    .line 762
    .line 763
    move-result v0

    .line 764
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getElapsedTime()D

    .line 765
    .line 766
    .line 767
    move-result-wide v4

    .line 768
    invoke-static {v4, v5}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 769
    .line 770
    .line 771
    move-result-wide v4

    .line 772
    invoke-static {v4, v5}, Lcom/google/protobuf/K;->c(J)I

    .line 773
    .line 774
    .line 775
    move-result v1

    .line 776
    add-int/2addr v0, v1

    .line 777
    :cond_22
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasGenre()Z

    .line 778
    .line 779
    .line 780
    move-result v1

    .line 781
    if-eqz v1, :cond_23

    .line 782
    .line 783
    const/16 v1, 0x25

    .line 784
    .line 785
    const/16 v4, 0x24

    .line 786
    .line 787
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 788
    .line 789
    .line 790
    move-result v0

    .line 791
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getGenre()Ljava/lang/String;

    .line 792
    .line 793
    .line 794
    move-result-object v1

    .line 795
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 796
    .line 797
    .line 798
    move-result v1

    .line 799
    add-int/2addr v0, v1

    .line 800
    :cond_23
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasIsAlwaysLive()Z

    .line 801
    .line 802
    .line 803
    move-result v1

    .line 804
    if-eqz v1, :cond_24

    .line 805
    .line 806
    const/16 v1, 0x25

    .line 807
    .line 808
    const/16 v4, 0x25

    .line 809
    .line 810
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 811
    .line 812
    .line 813
    move-result v0

    .line 814
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getIsAlwaysLive()Z

    .line 815
    .line 816
    .line 817
    move-result v1

    .line 818
    invoke-static {v1}, Lcom/google/protobuf/K;->b(Z)I

    .line 819
    .line 820
    .line 821
    move-result v1

    .line 822
    add-int/2addr v0, v1

    .line 823
    :cond_24
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasPlaybackRate()Z

    .line 824
    .line 825
    .line 826
    move-result v1

    .line 827
    if-eqz v1, :cond_25

    .line 828
    .line 829
    const/16 v1, 0x25

    .line 830
    .line 831
    const/16 v4, 0x27

    .line 832
    .line 833
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 834
    .line 835
    .line 836
    move-result v0

    .line 837
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getPlaybackRate()F

    .line 838
    .line 839
    .line 840
    move-result v1

    .line 841
    invoke-static {v1}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 842
    .line 843
    .line 844
    move-result v1

    .line 845
    add-int/2addr v0, v1

    .line 846
    :cond_25
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasChapterCount()Z

    .line 847
    .line 848
    .line 849
    move-result v1

    .line 850
    if-eqz v1, :cond_26

    .line 851
    .line 852
    const/16 v1, 0x25

    .line 853
    .line 854
    const/16 v4, 0x28

    .line 855
    .line 856
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 857
    .line 858
    .line 859
    move-result v0

    .line 860
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getChapterCount()I

    .line 861
    .line 862
    .line 863
    move-result v1

    .line 864
    add-int/2addr v0, v1

    .line 865
    :cond_26
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasTotalDiscCount()Z

    .line 866
    .line 867
    .line 868
    move-result v1

    .line 869
    if-eqz v1, :cond_27

    .line 870
    .line 871
    const/16 v1, 0x25

    .line 872
    .line 873
    const/16 v4, 0x29

    .line 874
    .line 875
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 876
    .line 877
    .line 878
    move-result v0

    .line 879
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getTotalDiscCount()I

    .line 880
    .line 881
    .line 882
    move-result v1

    .line 883
    add-int/2addr v0, v1

    .line 884
    :cond_27
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasTotalTrackCount()Z

    .line 885
    .line 886
    .line 887
    move-result v1

    .line 888
    if-eqz v1, :cond_28

    .line 889
    .line 890
    const/16 v1, 0x25

    .line 891
    .line 892
    const/16 v4, 0x2a

    .line 893
    .line 894
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 895
    .line 896
    .line 897
    move-result v0

    .line 898
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getTotalTrackCount()I

    .line 899
    .line 900
    .line 901
    move-result v1

    .line 902
    add-int/2addr v0, v1

    .line 903
    :cond_28
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasTrackNumber()Z

    .line 904
    .line 905
    .line 906
    move-result v1

    .line 907
    if-eqz v1, :cond_29

    .line 908
    .line 909
    const/16 v1, 0x25

    .line 910
    .line 911
    const/16 v4, 0x2b

    .line 912
    .line 913
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 914
    .line 915
    .line 916
    move-result v0

    .line 917
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getTrackNumber()I

    .line 918
    .line 919
    .line 920
    move-result v1

    .line 921
    add-int/2addr v0, v1

    .line 922
    :cond_29
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasContentIdentifier()Z

    .line 923
    .line 924
    .line 925
    move-result v1

    .line 926
    if-eqz v1, :cond_2a

    .line 927
    .line 928
    const/16 v1, 0x25

    .line 929
    .line 930
    const/16 v4, 0x2c

    .line 931
    .line 932
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 933
    .line 934
    .line 935
    move-result v0

    .line 936
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getContentIdentifier()Ljava/lang/String;

    .line 937
    .line 938
    .line 939
    move-result-object v1

    .line 940
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 941
    .line 942
    .line 943
    move-result v1

    .line 944
    add-int/2addr v0, v1

    .line 945
    :cond_2a
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasIsSharable()Z

    .line 946
    .line 947
    .line 948
    move-result v1

    .line 949
    if-eqz v1, :cond_2b

    .line 950
    .line 951
    const/16 v1, 0x25

    .line 952
    .line 953
    const/16 v4, 0x2e

    .line 954
    .line 955
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 956
    .line 957
    .line 958
    move-result v0

    .line 959
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getIsSharable()Z

    .line 960
    .line 961
    .line 962
    move-result v1

    .line 963
    invoke-static {v1}, Lcom/google/protobuf/K;->b(Z)I

    .line 964
    .line 965
    .line 966
    move-result v1

    .line 967
    add-int/2addr v0, v1

    .line 968
    :cond_2b
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasIsLiked()Z

    .line 969
    .line 970
    .line 971
    move-result v1

    .line 972
    if-eqz v1, :cond_2c

    .line 973
    .line 974
    const/16 v1, 0x25

    .line 975
    .line 976
    const/16 v4, 0x30

    .line 977
    .line 978
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 979
    .line 980
    .line 981
    move-result v0

    .line 982
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getIsLiked()Z

    .line 983
    .line 984
    .line 985
    move-result v1

    .line 986
    invoke-static {v1}, Lcom/google/protobuf/K;->b(Z)I

    .line 987
    .line 988
    .line 989
    move-result v1

    .line 990
    add-int/2addr v0, v1

    .line 991
    :cond_2c
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasIsInWishList()Z

    .line 992
    .line 993
    .line 994
    move-result v1

    .line 995
    if-eqz v1, :cond_2d

    .line 996
    .line 997
    const/16 v1, 0x25

    .line 998
    .line 999
    const/16 v4, 0x31

    .line 1000
    .line 1001
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 1002
    .line 1003
    .line 1004
    move-result v0

    .line 1005
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getIsInWishList()Z

    .line 1006
    .line 1007
    .line 1008
    move-result v1

    .line 1009
    invoke-static {v1}, Lcom/google/protobuf/K;->b(Z)I

    .line 1010
    .line 1011
    .line 1012
    move-result v1

    .line 1013
    add-int/2addr v0, v1

    .line 1014
    :cond_2d
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasRadioStationIdentifier()Z

    .line 1015
    .line 1016
    .line 1017
    move-result v1

    .line 1018
    if-eqz v1, :cond_2e

    .line 1019
    .line 1020
    const/16 v1, 0x25

    .line 1021
    .line 1022
    const/16 v4, 0x32

    .line 1023
    .line 1024
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 1025
    .line 1026
    .line 1027
    move-result v0

    .line 1028
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getRadioStationIdentifier()J

    .line 1029
    .line 1030
    .line 1031
    move-result-wide v4

    .line 1032
    invoke-static {v4, v5}, Lcom/google/protobuf/K;->c(J)I

    .line 1033
    .line 1034
    .line 1035
    move-result v1

    .line 1036
    add-int/2addr v0, v1

    .line 1037
    :cond_2e
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasRadioStationName()Z

    .line 1038
    .line 1039
    .line 1040
    move-result v1

    .line 1041
    if-eqz v1, :cond_2f

    .line 1042
    .line 1043
    const/16 v1, 0x25

    .line 1044
    .line 1045
    const/16 v4, 0x34

    .line 1046
    .line 1047
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 1048
    .line 1049
    .line 1050
    move-result v0

    .line 1051
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getRadioStationName()Ljava/lang/String;

    .line 1052
    .line 1053
    .line 1054
    move-result-object v1

    .line 1055
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 1056
    .line 1057
    .line 1058
    move-result v1

    .line 1059
    add-int/2addr v0, v1

    .line 1060
    :cond_2f
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasRadioStationString()Z

    .line 1061
    .line 1062
    .line 1063
    move-result v1

    .line 1064
    if-eqz v1, :cond_30

    .line 1065
    .line 1066
    const/16 v1, 0x25

    .line 1067
    .line 1068
    invoke-static {v0, v1, v2, v2}, LH4/b;->a(IIII)I

    .line 1069
    .line 1070
    .line 1071
    move-result v0

    .line 1072
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getRadioStationString()Ljava/lang/String;

    .line 1073
    .line 1074
    .line 1075
    move-result-object v1

    .line 1076
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 1077
    .line 1078
    .line 1079
    move-result v1

    .line 1080
    add-int/2addr v0, v1

    .line 1081
    :cond_30
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasITunesStoreIdentifier()Z

    .line 1082
    .line 1083
    .line 1084
    move-result v1

    .line 1085
    if-eqz v1, :cond_31

    .line 1086
    .line 1087
    const/16 v1, 0x25

    .line 1088
    .line 1089
    const/16 v4, 0x36

    .line 1090
    .line 1091
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 1092
    .line 1093
    .line 1094
    move-result v0

    .line 1095
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getITunesStoreIdentifier()J

    .line 1096
    .line 1097
    .line 1098
    move-result-wide v4

    .line 1099
    invoke-static {v4, v5}, Lcom/google/protobuf/K;->c(J)I

    .line 1100
    .line 1101
    .line 1102
    move-result v1

    .line 1103
    add-int/2addr v0, v1

    .line 1104
    :cond_31
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasITunesStoreSubscriptionIdentifier()Z

    .line 1105
    .line 1106
    .line 1107
    move-result v1

    .line 1108
    if-eqz v1, :cond_32

    .line 1109
    .line 1110
    const/16 v1, 0x25

    .line 1111
    .line 1112
    const/16 v4, 0x37

    .line 1113
    .line 1114
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 1115
    .line 1116
    .line 1117
    move-result v0

    .line 1118
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getITunesStoreSubscriptionIdentifier()J

    .line 1119
    .line 1120
    .line 1121
    move-result-wide v4

    .line 1122
    invoke-static {v4, v5}, Lcom/google/protobuf/K;->c(J)I

    .line 1123
    .line 1124
    .line 1125
    move-result v1

    .line 1126
    add-int/2addr v0, v1

    .line 1127
    :cond_32
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasITunesStoreArtistIdentifier()Z

    .line 1128
    .line 1129
    .line 1130
    move-result v1

    .line 1131
    if-eqz v1, :cond_33

    .line 1132
    .line 1133
    const/16 v1, 0x25

    .line 1134
    .line 1135
    const/16 v4, 0x38

    .line 1136
    .line 1137
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 1138
    .line 1139
    .line 1140
    move-result v0

    .line 1141
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getITunesStoreArtistIdentifier()J

    .line 1142
    .line 1143
    .line 1144
    move-result-wide v4

    .line 1145
    invoke-static {v4, v5}, Lcom/google/protobuf/K;->c(J)I

    .line 1146
    .line 1147
    .line 1148
    move-result v1

    .line 1149
    add-int/2addr v0, v1

    .line 1150
    :cond_33
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasITunesStoreAlbumIdentifier()Z

    .line 1151
    .line 1152
    .line 1153
    move-result v1

    .line 1154
    if-eqz v1, :cond_34

    .line 1155
    .line 1156
    const/16 v1, 0x25

    .line 1157
    .line 1158
    const/16 v4, 0x39

    .line 1159
    .line 1160
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 1161
    .line 1162
    .line 1163
    move-result v0

    .line 1164
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getITunesStoreAlbumIdentifier()J

    .line 1165
    .line 1166
    .line 1167
    move-result-wide v4

    .line 1168
    invoke-static {v4, v5}, Lcom/google/protobuf/K;->c(J)I

    .line 1169
    .line 1170
    .line 1171
    move-result v1

    .line 1172
    add-int/2addr v0, v1

    .line 1173
    :cond_34
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasPurchaseInfoData()Z

    .line 1174
    .line 1175
    .line 1176
    move-result v1

    .line 1177
    if-eqz v1, :cond_35

    .line 1178
    .line 1179
    const/16 v1, 0x25

    .line 1180
    .line 1181
    const/16 v4, 0x3a

    .line 1182
    .line 1183
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 1184
    .line 1185
    .line 1186
    move-result v0

    .line 1187
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getPurchaseInfoData()Lcom/google/protobuf/h;

    .line 1188
    .line 1189
    .line 1190
    move-result-object v1

    .line 1191
    invoke-virtual {v1}, Lcom/google/protobuf/h;->hashCode()I

    .line 1192
    .line 1193
    .line 1194
    move-result v1

    .line 1195
    add-int/2addr v0, v1

    .line 1196
    :cond_35
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasDefaultPlaybackRate()Z

    .line 1197
    .line 1198
    .line 1199
    move-result v1

    .line 1200
    if-eqz v1, :cond_36

    .line 1201
    .line 1202
    const/16 v1, 0x25

    .line 1203
    .line 1204
    const/16 v4, 0x3b

    .line 1205
    .line 1206
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 1207
    .line 1208
    .line 1209
    move-result v0

    .line 1210
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getDefaultPlaybackRate()F

    .line 1211
    .line 1212
    .line 1213
    move-result v1

    .line 1214
    invoke-static {v1}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 1215
    .line 1216
    .line 1217
    move-result v1

    .line 1218
    add-int/2addr v0, v1

    .line 1219
    :cond_36
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasDownloadState()Z

    .line 1220
    .line 1221
    .line 1222
    move-result v1

    .line 1223
    if-eqz v1, :cond_37

    .line 1224
    .line 1225
    const/16 v1, 0x25

    .line 1226
    .line 1227
    const/16 v4, 0x3c

    .line 1228
    .line 1229
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 1230
    .line 1231
    .line 1232
    move-result v0

    .line 1233
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getDownloadState()I

    .line 1234
    .line 1235
    .line 1236
    move-result v1

    .line 1237
    add-int/2addr v0, v1

    .line 1238
    :cond_37
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasDownloadProgress()Z

    .line 1239
    .line 1240
    .line 1241
    move-result v1

    .line 1242
    if-eqz v1, :cond_38

    .line 1243
    .line 1244
    const/16 v1, 0x25

    .line 1245
    .line 1246
    const/16 v4, 0x3d

    .line 1247
    .line 1248
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 1249
    .line 1250
    .line 1251
    move-result v0

    .line 1252
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getDownloadProgress()F

    .line 1253
    .line 1254
    .line 1255
    move-result v1

    .line 1256
    invoke-static {v1}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 1257
    .line 1258
    .line 1259
    move-result v1

    .line 1260
    add-int/2addr v0, v1

    .line 1261
    :cond_38
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasAppMetricsData()Z

    .line 1262
    .line 1263
    .line 1264
    move-result v1

    .line 1265
    if-eqz v1, :cond_39

    .line 1266
    .line 1267
    const/16 v1, 0x25

    .line 1268
    .line 1269
    const/16 v4, 0x3e

    .line 1270
    .line 1271
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 1272
    .line 1273
    .line 1274
    move-result v0

    .line 1275
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getAppMetricsData()Lcom/google/protobuf/h;

    .line 1276
    .line 1277
    .line 1278
    move-result-object v1

    .line 1279
    invoke-virtual {v1}, Lcom/google/protobuf/h;->hashCode()I

    .line 1280
    .line 1281
    .line 1282
    move-result v1

    .line 1283
    add-int/2addr v0, v1

    .line 1284
    :cond_39
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasSeriesName()Z

    .line 1285
    .line 1286
    .line 1287
    move-result v1

    .line 1288
    if-eqz v1, :cond_3a

    .line 1289
    .line 1290
    const/16 v1, 0x25

    .line 1291
    .line 1292
    const/16 v4, 0x3f

    .line 1293
    .line 1294
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 1295
    .line 1296
    .line 1297
    move-result v0

    .line 1298
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getSeriesName()Ljava/lang/String;

    .line 1299
    .line 1300
    .line 1301
    move-result-object v1

    .line 1302
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 1303
    .line 1304
    .line 1305
    move-result v1

    .line 1306
    add-int/2addr v0, v1

    .line 1307
    :cond_3a
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasMediaType()Z

    .line 1308
    .line 1309
    .line 1310
    move-result v1

    .line 1311
    if-eqz v1, :cond_3b

    .line 1312
    .line 1313
    const/16 v1, 0x25

    .line 1314
    .line 1315
    const/16 v4, 0x40

    .line 1316
    .line 1317
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 1318
    .line 1319
    .line 1320
    move-result v0

    .line 1321
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getMediaType()I

    .line 1322
    .line 1323
    .line 1324
    move-result v1

    .line 1325
    add-int/2addr v0, v1

    .line 1326
    :cond_3b
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasMediaSubType()Z

    .line 1327
    .line 1328
    .line 1329
    move-result v1

    .line 1330
    if-eqz v1, :cond_3c

    .line 1331
    .line 1332
    const/16 v1, 0x25

    .line 1333
    .line 1334
    const/16 v4, 0x41

    .line 1335
    .line 1336
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 1337
    .line 1338
    .line 1339
    move-result v0

    .line 1340
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getMediaSubType()I

    .line 1341
    .line 1342
    .line 1343
    move-result v1

    .line 1344
    add-int/2addr v0, v1

    .line 1345
    :cond_3c
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasNowPlayingInfoData()Z

    .line 1346
    .line 1347
    .line 1348
    move-result v1

    .line 1349
    if-eqz v1, :cond_3d

    .line 1350
    .line 1351
    const/16 v1, 0x25

    .line 1352
    .line 1353
    const/16 v4, 0x43

    .line 1354
    .line 1355
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 1356
    .line 1357
    .line 1358
    move-result v0

    .line 1359
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getNowPlayingInfoData()Lcom/google/protobuf/h;

    .line 1360
    .line 1361
    .line 1362
    move-result-object v1

    .line 1363
    invoke-virtual {v1}, Lcom/google/protobuf/h;->hashCode()I

    .line 1364
    .line 1365
    .line 1366
    move-result v1

    .line 1367
    add-int/2addr v0, v1

    .line 1368
    :cond_3d
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasUserInfoData()Z

    .line 1369
    .line 1370
    .line 1371
    move-result v1

    .line 1372
    if-eqz v1, :cond_3e

    .line 1373
    .line 1374
    const/16 v1, 0x25

    .line 1375
    .line 1376
    const/16 v4, 0x44

    .line 1377
    .line 1378
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 1379
    .line 1380
    .line 1381
    move-result v0

    .line 1382
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getUserInfoData()Lcom/google/protobuf/h;

    .line 1383
    .line 1384
    .line 1385
    move-result-object v1

    .line 1386
    invoke-virtual {v1}, Lcom/google/protobuf/h;->hashCode()I

    .line 1387
    .line 1388
    .line 1389
    move-result v1

    .line 1390
    add-int/2addr v0, v1

    .line 1391
    :cond_3e
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasIsSteerable()Z

    .line 1392
    .line 1393
    .line 1394
    move-result v1

    .line 1395
    if-eqz v1, :cond_3f

    .line 1396
    .line 1397
    const/16 v1, 0x25

    .line 1398
    .line 1399
    const/16 v4, 0x45

    .line 1400
    .line 1401
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 1402
    .line 1403
    .line 1404
    move-result v0

    .line 1405
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getIsSteerable()Z

    .line 1406
    .line 1407
    .line 1408
    move-result v1

    .line 1409
    invoke-static {v1}, Lcom/google/protobuf/K;->b(Z)I

    .line 1410
    .line 1411
    .line 1412
    move-result v1

    .line 1413
    add-int/2addr v0, v1

    .line 1414
    :cond_3f
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasArtworkURL()Z

    .line 1415
    .line 1416
    .line 1417
    move-result v1

    .line 1418
    if-eqz v1, :cond_40

    .line 1419
    .line 1420
    const/16 v1, 0x25

    .line 1421
    .line 1422
    const/16 v4, 0x46

    .line 1423
    .line 1424
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 1425
    .line 1426
    .line 1427
    move-result v0

    .line 1428
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getArtworkURL()Ljava/lang/String;

    .line 1429
    .line 1430
    .line 1431
    move-result-object v1

    .line 1432
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 1433
    .line 1434
    .line 1435
    move-result v1

    .line 1436
    add-int/2addr v0, v1

    .line 1437
    :cond_40
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasLyricsURL()Z

    .line 1438
    .line 1439
    .line 1440
    move-result v1

    .line 1441
    if-eqz v1, :cond_41

    .line 1442
    .line 1443
    const/16 v1, 0x25

    .line 1444
    .line 1445
    const/16 v4, 0x47

    .line 1446
    .line 1447
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 1448
    .line 1449
    .line 1450
    move-result v0

    .line 1451
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getLyricsURL()Ljava/lang/String;

    .line 1452
    .line 1453
    .line 1454
    move-result-object v1

    .line 1455
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 1456
    .line 1457
    .line 1458
    move-result v1

    .line 1459
    add-int/2addr v0, v1

    .line 1460
    :cond_41
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasDeviceSpecificUserInfoData()Z

    .line 1461
    .line 1462
    .line 1463
    move-result v1

    .line 1464
    if-eqz v1, :cond_42

    .line 1465
    .line 1466
    const/16 v1, 0x25

    .line 1467
    .line 1468
    const/16 v4, 0x48

    .line 1469
    .line 1470
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 1471
    .line 1472
    .line 1473
    move-result v0

    .line 1474
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getDeviceSpecificUserInfoData()Lcom/google/protobuf/h;

    .line 1475
    .line 1476
    .line 1477
    move-result-object v1

    .line 1478
    invoke-virtual {v1}, Lcom/google/protobuf/h;->hashCode()I

    .line 1479
    .line 1480
    .line 1481
    move-result v1

    .line 1482
    add-int/2addr v0, v1

    .line 1483
    :cond_42
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasCollectionInfoData()Z

    .line 1484
    .line 1485
    .line 1486
    move-result v1

    .line 1487
    if-eqz v1, :cond_43

    .line 1488
    .line 1489
    const/16 v1, 0x25

    .line 1490
    .line 1491
    const/16 v4, 0x49

    .line 1492
    .line 1493
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 1494
    .line 1495
    .line 1496
    move-result v0

    .line 1497
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getCollectionInfoData()Lcom/google/protobuf/h;

    .line 1498
    .line 1499
    .line 1500
    move-result-object v1

    .line 1501
    invoke-virtual {v1}, Lcom/google/protobuf/h;->hashCode()I

    .line 1502
    .line 1503
    .line 1504
    move-result v1

    .line 1505
    add-int/2addr v0, v1

    .line 1506
    :cond_43
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasElapsedTimeTimestamp()Z

    .line 1507
    .line 1508
    .line 1509
    move-result v1

    .line 1510
    if-eqz v1, :cond_44

    .line 1511
    .line 1512
    const/16 v1, 0x25

    .line 1513
    .line 1514
    const/16 v4, 0x4a

    .line 1515
    .line 1516
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 1517
    .line 1518
    .line 1519
    move-result v0

    .line 1520
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getElapsedTimeTimestamp()D

    .line 1521
    .line 1522
    .line 1523
    move-result-wide v4

    .line 1524
    invoke-static {v4, v5}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 1525
    .line 1526
    .line 1527
    move-result-wide v4

    .line 1528
    invoke-static {v4, v5}, Lcom/google/protobuf/K;->c(J)I

    .line 1529
    .line 1530
    .line 1531
    move-result v1

    .line 1532
    add-int/2addr v0, v1

    .line 1533
    :cond_44
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasInferredTimestamp()Z

    .line 1534
    .line 1535
    .line 1536
    move-result v1

    .line 1537
    if-eqz v1, :cond_45

    .line 1538
    .line 1539
    const/16 v1, 0x25

    .line 1540
    .line 1541
    const/16 v4, 0x4b

    .line 1542
    .line 1543
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 1544
    .line 1545
    .line 1546
    move-result v0

    .line 1547
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getInferredTimestamp()D

    .line 1548
    .line 1549
    .line 1550
    move-result-wide v4

    .line 1551
    invoke-static {v4, v5}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 1552
    .line 1553
    .line 1554
    move-result-wide v4

    .line 1555
    invoke-static {v4, v5}, Lcom/google/protobuf/K;->c(J)I

    .line 1556
    .line 1557
    .line 1558
    move-result v1

    .line 1559
    add-int/2addr v0, v1

    .line 1560
    :cond_45
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasServiceIdentifier()Z

    .line 1561
    .line 1562
    .line 1563
    move-result v1

    .line 1564
    if-eqz v1, :cond_46

    .line 1565
    .line 1566
    const/16 v1, 0x25

    .line 1567
    .line 1568
    const/16 v4, 0x4c

    .line 1569
    .line 1570
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 1571
    .line 1572
    .line 1573
    move-result v0

    .line 1574
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getServiceIdentifier()Ljava/lang/String;

    .line 1575
    .line 1576
    .line 1577
    move-result-object v1

    .line 1578
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 1579
    .line 1580
    .line 1581
    move-result v1

    .line 1582
    add-int/2addr v0, v1

    .line 1583
    :cond_46
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasArtworkDataWidthDeprecated()Z

    .line 1584
    .line 1585
    .line 1586
    move-result v1

    .line 1587
    if-eqz v1, :cond_47

    .line 1588
    .line 1589
    const/16 v1, 0x25

    .line 1590
    .line 1591
    const/16 v4, 0x4d

    .line 1592
    .line 1593
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 1594
    .line 1595
    .line 1596
    move-result v0

    .line 1597
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getArtworkDataWidthDeprecated()I

    .line 1598
    .line 1599
    .line 1600
    move-result v1

    .line 1601
    add-int/2addr v0, v1

    .line 1602
    :cond_47
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasArtworkDataHeightDeprecated()Z

    .line 1603
    .line 1604
    .line 1605
    move-result v1

    .line 1606
    if-eqz v1, :cond_48

    .line 1607
    .line 1608
    const/16 v1, 0x25

    .line 1609
    .line 1610
    const/16 v4, 0x4e

    .line 1611
    .line 1612
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 1613
    .line 1614
    .line 1615
    move-result v0

    .line 1616
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getArtworkDataHeightDeprecated()I

    .line 1617
    .line 1618
    .line 1619
    move-result v1

    .line 1620
    add-int/2addr v0, v1

    .line 1621
    :cond_48
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasCurrentPlaybackDateData()Z

    .line 1622
    .line 1623
    .line 1624
    move-result v1

    .line 1625
    if-eqz v1, :cond_49

    .line 1626
    .line 1627
    const/16 v1, 0x25

    .line 1628
    .line 1629
    const/16 v4, 0x4f

    .line 1630
    .line 1631
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 1632
    .line 1633
    .line 1634
    move-result v0

    .line 1635
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getCurrentPlaybackDateData()Lcom/google/protobuf/h;

    .line 1636
    .line 1637
    .line 1638
    move-result-object v1

    .line 1639
    invoke-virtual {v1}, Lcom/google/protobuf/h;->hashCode()I

    .line 1640
    .line 1641
    .line 1642
    move-result v1

    .line 1643
    add-int/2addr v0, v1

    .line 1644
    :cond_49
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasArtworkIdentifier()Z

    .line 1645
    .line 1646
    .line 1647
    move-result v1

    .line 1648
    if-eqz v1, :cond_4a

    .line 1649
    .line 1650
    const/16 v1, 0x25

    .line 1651
    .line 1652
    const/16 v4, 0x50

    .line 1653
    .line 1654
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 1655
    .line 1656
    .line 1657
    move-result v0

    .line 1658
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getArtworkIdentifier()Ljava/lang/String;

    .line 1659
    .line 1660
    .line 1661
    move-result-object v1

    .line 1662
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 1663
    .line 1664
    .line 1665
    move-result v1

    .line 1666
    add-int/2addr v0, v1

    .line 1667
    :cond_4a
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasIsLoading()Z

    .line 1668
    .line 1669
    .line 1670
    move-result v1

    .line 1671
    if-eqz v1, :cond_4b

    .line 1672
    .line 1673
    const/16 v1, 0x25

    .line 1674
    .line 1675
    const/16 v4, 0x51

    .line 1676
    .line 1677
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 1678
    .line 1679
    .line 1680
    move-result v0

    .line 1681
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getIsLoading()Z

    .line 1682
    .line 1683
    .line 1684
    move-result v1

    .line 1685
    invoke-static {v1}, Lcom/google/protobuf/K;->b(Z)I

    .line 1686
    .line 1687
    .line 1688
    move-result v1

    .line 1689
    add-int/2addr v0, v1

    .line 1690
    :cond_4b
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasArtworkURLTemplatesData()Z

    .line 1691
    .line 1692
    .line 1693
    move-result v1

    .line 1694
    if-eqz v1, :cond_4c

    .line 1695
    .line 1696
    const/16 v1, 0x25

    .line 1697
    .line 1698
    const/16 v4, 0x52

    .line 1699
    .line 1700
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 1701
    .line 1702
    .line 1703
    move-result v0

    .line 1704
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getArtworkURLTemplatesData()Lcom/google/protobuf/h;

    .line 1705
    .line 1706
    .line 1707
    move-result-object v1

    .line 1708
    invoke-virtual {v1}, Lcom/google/protobuf/h;->hashCode()I

    .line 1709
    .line 1710
    .line 1711
    move-result v1

    .line 1712
    add-int/2addr v0, v1

    .line 1713
    :cond_4c
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasLegacyUniqueIdentifier()Z

    .line 1714
    .line 1715
    .line 1716
    move-result v1

    .line 1717
    if-eqz v1, :cond_4d

    .line 1718
    .line 1719
    const/16 v1, 0x25

    .line 1720
    .line 1721
    const/16 v4, 0x53

    .line 1722
    .line 1723
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 1724
    .line 1725
    .line 1726
    move-result v0

    .line 1727
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getLegacyUniqueIdentifier()J

    .line 1728
    .line 1729
    .line 1730
    move-result-wide v4

    .line 1731
    invoke-static {v4, v5}, Lcom/google/protobuf/K;->c(J)I

    .line 1732
    .line 1733
    .line 1734
    move-result v1

    .line 1735
    add-int/2addr v0, v1

    .line 1736
    :cond_4d
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasEpisodeType()Z

    .line 1737
    .line 1738
    .line 1739
    move-result v1

    .line 1740
    if-eqz v1, :cond_4e

    .line 1741
    .line 1742
    const/16 v1, 0x25

    .line 1743
    .line 1744
    const/16 v4, 0x54

    .line 1745
    .line 1746
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 1747
    .line 1748
    .line 1749
    move-result v0

    .line 1750
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getEpisodeType()I

    .line 1751
    .line 1752
    .line 1753
    move-result v1

    .line 1754
    add-int/2addr v0, v1

    .line 1755
    :cond_4e
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasArtworkFileURL()Z

    .line 1756
    .line 1757
    .line 1758
    move-result v1

    .line 1759
    if-eqz v1, :cond_4f

    .line 1760
    .line 1761
    const/16 v1, 0x25

    .line 1762
    .line 1763
    const/16 v4, 0x55

    .line 1764
    .line 1765
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 1766
    .line 1767
    .line 1768
    move-result v0

    .line 1769
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getArtworkFileURL()Ljava/lang/String;

    .line 1770
    .line 1771
    .line 1772
    move-result-object v1

    .line 1773
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 1774
    .line 1775
    .line 1776
    move-result v1

    .line 1777
    add-int/2addr v0, v1

    .line 1778
    :cond_4f
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasBrandIdentifier()Z

    .line 1779
    .line 1780
    .line 1781
    move-result v1

    .line 1782
    if-eqz v1, :cond_50

    .line 1783
    .line 1784
    const/16 v1, 0x25

    .line 1785
    .line 1786
    const/16 v4, 0x56

    .line 1787
    .line 1788
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 1789
    .line 1790
    .line 1791
    move-result v0

    .line 1792
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getBrandIdentifier()Ljava/lang/String;

    .line 1793
    .line 1794
    .line 1795
    move-result-object v1

    .line 1796
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 1797
    .line 1798
    .line 1799
    move-result v1

    .line 1800
    add-int/2addr v0, v1

    .line 1801
    :cond_50
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasLocalizedDurationString()Z

    .line 1802
    .line 1803
    .line 1804
    move-result v1

    .line 1805
    if-eqz v1, :cond_51

    .line 1806
    .line 1807
    const/16 v1, 0x25

    .line 1808
    .line 1809
    const/16 v4, 0x57

    .line 1810
    .line 1811
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 1812
    .line 1813
    .line 1814
    move-result v0

    .line 1815
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getLocalizedDurationString()Ljava/lang/String;

    .line 1816
    .line 1817
    .line 1818
    move-result-object v1

    .line 1819
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 1820
    .line 1821
    .line 1822
    move-result v1

    .line 1823
    add-int/2addr v0, v1

    .line 1824
    :cond_51
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasAlbumYear()Z

    .line 1825
    .line 1826
    .line 1827
    move-result v1

    .line 1828
    if-eqz v1, :cond_52

    .line 1829
    .line 1830
    const/16 v1, 0x25

    .line 1831
    .line 1832
    const/16 v4, 0x58

    .line 1833
    .line 1834
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 1835
    .line 1836
    .line 1837
    move-result v0

    .line 1838
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getAlbumYear()Ljava/lang/String;

    .line 1839
    .line 1840
    .line 1841
    move-result-object v1

    .line 1842
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 1843
    .line 1844
    .line 1845
    move-result v1

    .line 1846
    add-int/2addr v0, v1

    .line 1847
    :cond_52
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasSongTraits()Z

    .line 1848
    .line 1849
    .line 1850
    move-result v1

    .line 1851
    if-eqz v1, :cond_53

    .line 1852
    .line 1853
    const/16 v1, 0x25

    .line 1854
    .line 1855
    const/16 v4, 0x59

    .line 1856
    .line 1857
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 1858
    .line 1859
    .line 1860
    move-result v0

    .line 1861
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->songTraits_:I

    .line 1862
    .line 1863
    add-int/2addr v0, v1

    .line 1864
    :cond_53
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasAlbumTraits()Z

    .line 1865
    .line 1866
    .line 1867
    move-result v1

    .line 1868
    if-eqz v1, :cond_54

    .line 1869
    .line 1870
    const/16 v1, 0x25

    .line 1871
    .line 1872
    const/16 v4, 0x5a

    .line 1873
    .line 1874
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 1875
    .line 1876
    .line 1877
    move-result v0

    .line 1878
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->albumTraits_:I

    .line 1879
    .line 1880
    add-int/2addr v0, v1

    .line 1881
    :cond_54
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasPlaylistTraits()Z

    .line 1882
    .line 1883
    .line 1884
    move-result v1

    .line 1885
    if-eqz v1, :cond_55

    .line 1886
    .line 1887
    const/16 v1, 0x25

    .line 1888
    .line 1889
    const/16 v4, 0x5b

    .line 1890
    .line 1891
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 1892
    .line 1893
    .line 1894
    move-result v0

    .line 1895
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->playlistTraits_:I

    .line 1896
    .line 1897
    add-int/2addr v0, v1

    .line 1898
    :cond_55
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasPreferredFormat()Z

    .line 1899
    .line 1900
    .line 1901
    move-result v1

    .line 1902
    if-eqz v1, :cond_56

    .line 1903
    .line 1904
    const/16 v1, 0x25

    .line 1905
    .line 1906
    const/16 v4, 0x5c

    .line 1907
    .line 1908
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 1909
    .line 1910
    .line 1911
    move-result v0

    .line 1912
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getPreferredFormat()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    .line 1913
    .line 1914
    .line 1915
    move-result-object v1

    .line 1916
    invoke-virtual {v1}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->hashCode()I

    .line 1917
    .line 1918
    .line 1919
    move-result v1

    .line 1920
    add-int/2addr v0, v1

    .line 1921
    :cond_56
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasActiveFormat()Z

    .line 1922
    .line 1923
    .line 1924
    move-result v1

    .line 1925
    if-eqz v1, :cond_57

    .line 1926
    .line 1927
    const/16 v1, 0x25

    .line 1928
    .line 1929
    const/16 v4, 0x5d

    .line 1930
    .line 1931
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 1932
    .line 1933
    .line 1934
    move-result v0

    .line 1935
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getActiveFormat()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    .line 1936
    .line 1937
    .line 1938
    move-result-object v1

    .line 1939
    invoke-virtual {v1}, Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;->hashCode()I

    .line 1940
    .line 1941
    .line 1942
    move-result v1

    .line 1943
    add-int/2addr v0, v1

    .line 1944
    :cond_57
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasActiveFormatJustification()Z

    .line 1945
    .line 1946
    .line 1947
    move-result v1

    .line 1948
    if-eqz v1, :cond_58

    .line 1949
    .line 1950
    const/16 v1, 0x25

    .line 1951
    .line 1952
    const/16 v4, 0x5e

    .line 1953
    .line 1954
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 1955
    .line 1956
    .line 1957
    move-result v0

    .line 1958
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->activeFormatJustification_:I

    .line 1959
    .line 1960
    add-int/2addr v0, v1

    .line 1961
    :cond_58
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasFormatTierPreference()Z

    .line 1962
    .line 1963
    .line 1964
    move-result v1

    .line 1965
    if-eqz v1, :cond_59

    .line 1966
    .line 1967
    const/16 v1, 0x25

    .line 1968
    .line 1969
    const/16 v4, 0x5f

    .line 1970
    .line 1971
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 1972
    .line 1973
    .line 1974
    move-result v0

    .line 1975
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->formatTierPreference_:I

    .line 1976
    .line 1977
    add-int/2addr v0, v1

    .line 1978
    :cond_59
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasAudioRoute()Z

    .line 1979
    .line 1980
    .line 1981
    move-result v1

    .line 1982
    if-eqz v1, :cond_5a

    .line 1983
    .line 1984
    const/16 v1, 0x25

    .line 1985
    .line 1986
    const/16 v4, 0x60

    .line 1987
    .line 1988
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 1989
    .line 1990
    .line 1991
    move-result v0

    .line 1992
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getAudioRoute()Lcom/apple/android/music/remoteclient/generated/AudioRouteProtobuf;

    .line 1993
    .line 1994
    .line 1995
    move-result-object v1

    .line 1996
    invoke-virtual {v1}, Lcom/apple/android/music/remoteclient/generated/AudioRouteProtobuf;->hashCode()I

    .line 1997
    .line 1998
    .line 1999
    move-result v1

    .line 2000
    add-int/2addr v0, v1

    .line 2001
    :cond_5a
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getAlternativeFormatsCount()I

    .line 2002
    .line 2003
    .line 2004
    move-result v1

    .line 2005
    if-lez v1, :cond_5b

    .line 2006
    .line 2007
    const/16 v1, 0x25

    .line 2008
    .line 2009
    const/16 v4, 0x61

    .line 2010
    .line 2011
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 2012
    .line 2013
    .line 2014
    move-result v0

    .line 2015
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getAlternativeFormatsList()Ljava/util/List;

    .line 2016
    .line 2017
    .line 2018
    move-result-object v1

    .line 2019
    invoke-interface {v1}, Ljava/util/List;->hashCode()I

    .line 2020
    .line 2021
    .line 2022
    move-result v1

    .line 2023
    add-int/2addr v0, v1

    .line 2024
    :cond_5b
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasIsAdvertisement()Z

    .line 2025
    .line 2026
    .line 2027
    move-result v1

    .line 2028
    if-eqz v1, :cond_5c

    .line 2029
    .line 2030
    const/16 v1, 0x25

    .line 2031
    .line 2032
    const/16 v4, 0x62

    .line 2033
    .line 2034
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 2035
    .line 2036
    .line 2037
    move-result v0

    .line 2038
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getIsAdvertisement()Z

    .line 2039
    .line 2040
    .line 2041
    move-result v1

    .line 2042
    invoke-static {v1}, Lcom/google/protobuf/K;->b(Z)I

    .line 2043
    .line 2044
    .line 2045
    move-result v1

    .line 2046
    add-int/2addr v0, v1

    .line 2047
    :cond_5c
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasHasAlternativeFormats()Z

    .line 2048
    .line 2049
    .line 2050
    move-result v1

    .line 2051
    if-eqz v1, :cond_5d

    .line 2052
    .line 2053
    const/16 v1, 0x25

    .line 2054
    .line 2055
    const/16 v4, 0x63

    .line 2056
    .line 2057
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 2058
    .line 2059
    .line 2060
    move-result v0

    .line 2061
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getHasAlternativeFormats()Z

    .line 2062
    .line 2063
    .line 2064
    move-result v1

    .line 2065
    invoke-static {v1}, Lcom/google/protobuf/K;->b(Z)I

    .line 2066
    .line 2067
    .line 2068
    move-result v1

    .line 2069
    add-int/2addr v0, v1

    .line 2070
    :cond_5d
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasParticipantName()Z

    .line 2071
    .line 2072
    .line 2073
    move-result v1

    .line 2074
    if-eqz v1, :cond_5e

    .line 2075
    .line 2076
    const/16 v1, 0x25

    .line 2077
    .line 2078
    const/16 v4, 0x64

    .line 2079
    .line 2080
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 2081
    .line 2082
    .line 2083
    move-result v0

    .line 2084
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getParticipantName()Ljava/lang/String;

    .line 2085
    .line 2086
    .line 2087
    move-result-object v1

    .line 2088
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 2089
    .line 2090
    .line 2091
    move-result v1

    .line 2092
    add-int/2addr v0, v1

    .line 2093
    :cond_5e
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasParticipantIdentifier()Z

    .line 2094
    .line 2095
    .line 2096
    move-result v1

    .line 2097
    if-eqz v1, :cond_5f

    .line 2098
    .line 2099
    const/16 v1, 0x25

    .line 2100
    .line 2101
    const/16 v4, 0x65

    .line 2102
    .line 2103
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 2104
    .line 2105
    .line 2106
    move-result v0

    .line 2107
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getParticipantIdentifier()Ljava/lang/String;

    .line 2108
    .line 2109
    .line 2110
    move-result-object v1

    .line 2111
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 2112
    .line 2113
    .line 2114
    move-result v1

    .line 2115
    add-int/2addr v0, v1

    .line 2116
    :cond_5f
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasClassicalWork()Z

    .line 2117
    .line 2118
    .line 2119
    move-result v1

    .line 2120
    if-eqz v1, :cond_60

    .line 2121
    .line 2122
    const/16 v1, 0x25

    .line 2123
    .line 2124
    const/16 v4, 0x66

    .line 2125
    .line 2126
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 2127
    .line 2128
    .line 2129
    move-result v0

    .line 2130
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getClassicalWork()Ljava/lang/String;

    .line 2131
    .line 2132
    .line 2133
    move-result-object v1

    .line 2134
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 2135
    .line 2136
    .line 2137
    move-result v1

    .line 2138
    add-int/2addr v0, v1

    .line 2139
    :cond_60
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasReportingAdamID()Z

    .line 2140
    .line 2141
    .line 2142
    move-result v1

    .line 2143
    if-eqz v1, :cond_61

    .line 2144
    .line 2145
    const/16 v1, 0x25

    .line 2146
    .line 2147
    const/16 v4, 0x67

    .line 2148
    .line 2149
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 2150
    .line 2151
    .line 2152
    move-result v0

    .line 2153
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getReportingAdamID()J

    .line 2154
    .line 2155
    .line 2156
    move-result-wide v4

    .line 2157
    invoke-static {v4, v5}, Lcom/google/protobuf/K;->c(J)I

    .line 2158
    .line 2159
    .line 2160
    move-result v1

    .line 2161
    add-int/2addr v0, v1

    .line 2162
    :cond_61
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasLyricsAdamID()Z

    .line 2163
    .line 2164
    .line 2165
    move-result v1

    .line 2166
    if-eqz v1, :cond_62

    .line 2167
    .line 2168
    const/16 v1, 0x25

    .line 2169
    .line 2170
    const/16 v4, 0x68

    .line 2171
    .line 2172
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 2173
    .line 2174
    .line 2175
    move-result v0

    .line 2176
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getLyricsAdamID()J

    .line 2177
    .line 2178
    .line 2179
    move-result-wide v4

    .line 2180
    invoke-static {v4, v5}, Lcom/google/protobuf/K;->c(J)I

    .line 2181
    .line 2182
    .line 2183
    move-result v1

    .line 2184
    add-int/2addr v0, v1

    .line 2185
    :cond_62
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasITunesStoreAlbumArtistIdentifier()Z

    .line 2186
    .line 2187
    .line 2188
    move-result v1

    .line 2189
    if-eqz v1, :cond_63

    .line 2190
    .line 2191
    const/16 v1, 0x25

    .line 2192
    .line 2193
    const/16 v4, 0x69

    .line 2194
    .line 2195
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 2196
    .line 2197
    .line 2198
    move-result v0

    .line 2199
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getITunesStoreAlbumArtistIdentifier()J

    .line 2200
    .line 2201
    .line 2202
    move-result-wide v4

    .line 2203
    invoke-static {v4, v5}, Lcom/google/protobuf/K;->c(J)I

    .line 2204
    .line 2205
    .line 2206
    move-result v1

    .line 2207
    add-int/2addr v0, v1

    .line 2208
    :cond_63
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasDurationStringLocalizationKey()Z

    .line 2209
    .line 2210
    .line 2211
    move-result v1

    .line 2212
    if-eqz v1, :cond_64

    .line 2213
    .line 2214
    const/16 v1, 0x25

    .line 2215
    .line 2216
    const/16 v4, 0x6a

    .line 2217
    .line 2218
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 2219
    .line 2220
    .line 2221
    move-result v0

    .line 2222
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getDurationStringLocalizationKey()Ljava/lang/String;

    .line 2223
    .line 2224
    .line 2225
    move-result-object v1

    .line 2226
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 2227
    .line 2228
    .line 2229
    move-result v1

    .line 2230
    add-int/2addr v0, v1

    .line 2231
    :cond_64
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasIsResolvableParticipant()Z

    .line 2232
    .line 2233
    .line 2234
    move-result v1

    .line 2235
    if-eqz v1, :cond_65

    .line 2236
    .line 2237
    const/16 v1, 0x25

    .line 2238
    .line 2239
    const/16 v4, 0x6b

    .line 2240
    .line 2241
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 2242
    .line 2243
    .line 2244
    move-result v0

    .line 2245
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getIsResolvableParticipant()Z

    .line 2246
    .line 2247
    .line 2248
    move-result v1

    .line 2249
    invoke-static {v1}, Lcom/google/protobuf/K;->b(Z)I

    .line 2250
    .line 2251
    .line 2252
    move-result v1

    .line 2253
    add-int/2addr v0, v1

    .line 2254
    :cond_65
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasInternationalStandardRecordingCode()Z

    .line 2255
    .line 2256
    .line 2257
    move-result v1

    .line 2258
    if-eqz v1, :cond_66

    .line 2259
    .line 2260
    const/16 v1, 0x25

    .line 2261
    .line 2262
    const/16 v4, 0x6c

    .line 2263
    .line 2264
    invoke-static {v0, v1, v4, v2}, LH4/b;->a(IIII)I

    .line 2265
    .line 2266
    .line 2267
    move-result v0

    .line 2268
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getInternationalStandardRecordingCode()Ljava/lang/String;

    .line 2269
    .line 2270
    .line 2271
    move-result-object v1

    .line 2272
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 2273
    .line 2274
    .line 2275
    move-result v1

    .line 2276
    add-int/2addr v0, v1

    .line 2277
    :cond_66
    mul-int/2addr v0, v3

    .line 2278
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getUnknownFields()Lcom/google/protobuf/M0;

    .line 2279
    .line 2280
    .line 2281
    move-result-object v1

    .line 2282
    invoke-virtual {v1}, Lcom/google/protobuf/M0;->hashCode()I

    .line 2283
    .line 2284
    .line 2285
    move-result v1

    .line 2286
    add-int/2addr v1, v0

    .line 2287
    iput v1, p0, Lcom/google/protobuf/b;->memoizedHashCode:I

    .line 2288
    .line 2289
    return v1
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
    .locals 2

    .line 1
    iget-byte v0, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->memoizedIsInitialized:B

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    if-nez v0, :cond_1

    .line 8
    .line 9
    const/4 p0, 0x0

    .line 10
    return p0

    .line 11
    :cond_1
    iput-byte v1, p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->memoizedIsInitialized:B

    .line 12
    .line 13
    return v1
.end method

.method public newBuilderForType()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 0

    .line 4
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->newBuilder()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public newBuilderForType(Lcom/google/protobuf/I$c;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 1

    .line 5
    new-instance p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    const/4 v0, 0x0

    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;-><init>(Lcom/google/protobuf/I$c;I)V

    return-object p0
.end method

.method public bridge synthetic newBuilderForType()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->newBuilderForType()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic newBuilderForType(Lcom/google/protobuf/I$c;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->newBuilderForType(Lcom/google/protobuf/I$c;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic newBuilderForType()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->newBuilderForType()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public newInstance(Lcom/google/protobuf/I$g;)Ljava/lang/Object;
    .locals 0

    .line 1
    new-instance p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public toBuilder()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;
    .locals 2

    .line 3
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->DEFAULT_INSTANCE:Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    const/4 v1, 0x0

    if-ne p0, v0, :cond_0

    .line 4
    new-instance p0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    invoke-direct {p0, v1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;-><init>(I)V

    return-object p0

    :cond_0
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    invoke-direct {v0, v1}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;-><init>(I)V

    invoke-virtual {v0, p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;->mergeFrom(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic toBuilder()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->toBuilder()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic toBuilder()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->toBuilder()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public writeTo(Lcom/google/protobuf/k;)V
    .locals 29
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField0_:I

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    and-int/2addr v2, v3

    .line 9
    if-eqz v2, :cond_0

    .line 10
    .line 11
    iget-object v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->title_:Ljava/lang/Object;

    .line 12
    .line 13
    invoke-static {v1, v3, v2}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField0_:I

    .line 17
    .line 18
    const/4 v4, 0x2

    .line 19
    and-int/2addr v2, v4

    .line 20
    if-eqz v2, :cond_1

    .line 21
    .line 22
    iget-object v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->subtitle_:Ljava/lang/Object;

    .line 23
    .line 24
    invoke-static {v1, v4, v2}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    :cond_1
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField0_:I

    .line 28
    .line 29
    const/4 v5, 0x4

    .line 30
    and-int/2addr v2, v5

    .line 31
    if-eqz v2, :cond_2

    .line 32
    .line 33
    const/4 v2, 0x3

    .line 34
    iget-boolean v6, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->isContainer_:Z

    .line 35
    .line 36
    invoke-virtual {v1, v2, v6}, Lcom/google/protobuf/k;->x(IZ)V

    .line 37
    .line 38
    .line 39
    :cond_2
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField0_:I

    .line 40
    .line 41
    const/16 v6, 0x8

    .line 42
    .line 43
    and-int/2addr v2, v6

    .line 44
    if-eqz v2, :cond_3

    .line 45
    .line 46
    iget-boolean v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->isPlayable_:Z

    .line 47
    .line 48
    invoke-virtual {v1, v5, v2}, Lcom/google/protobuf/k;->x(IZ)V

    .line 49
    .line 50
    .line 51
    :cond_3
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField0_:I

    .line 52
    .line 53
    const/16 v7, 0x10

    .line 54
    .line 55
    and-int/2addr v2, v7

    .line 56
    if-eqz v2, :cond_4

    .line 57
    .line 58
    const/4 v2, 0x5

    .line 59
    iget v8, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->playbackProgress_:F

    .line 60
    .line 61
    invoke-virtual {v1, v8, v2}, Lcom/google/protobuf/k;->G(FI)V

    .line 62
    .line 63
    .line 64
    :cond_4
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField0_:I

    .line 65
    .line 66
    const/16 v8, 0x20

    .line 67
    .line 68
    and-int/2addr v2, v8

    .line 69
    if-eqz v2, :cond_5

    .line 70
    .line 71
    const/4 v2, 0x6

    .line 72
    iget-object v9, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->albumName_:Ljava/lang/Object;

    .line 73
    .line 74
    invoke-static {v1, v2, v9}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 75
    .line 76
    .line 77
    :cond_5
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField0_:I

    .line 78
    .line 79
    const/16 v9, 0x40

    .line 80
    .line 81
    and-int/2addr v2, v9

    .line 82
    if-eqz v2, :cond_6

    .line 83
    .line 84
    const/4 v2, 0x7

    .line 85
    iget-object v10, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->trackArtistName_:Ljava/lang/Object;

    .line 86
    .line 87
    invoke-static {v1, v2, v10}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 88
    .line 89
    .line 90
    :cond_6
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField0_:I

    .line 91
    .line 92
    and-int/lit16 v2, v2, 0x80

    .line 93
    .line 94
    if-eqz v2, :cond_7

    .line 95
    .line 96
    iget-object v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->albumArtistName_:Ljava/lang/Object;

    .line 97
    .line 98
    invoke-static {v1, v6, v2}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 99
    .line 100
    .line 101
    :cond_7
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField0_:I

    .line 102
    .line 103
    and-int/lit16 v2, v2, 0x100

    .line 104
    .line 105
    if-eqz v2, :cond_8

    .line 106
    .line 107
    const/16 v2, 0x9

    .line 108
    .line 109
    iget-object v10, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->directorName_:Ljava/lang/Object;

    .line 110
    .line 111
    invoke-static {v1, v2, v10}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 112
    .line 113
    .line 114
    :cond_8
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField0_:I

    .line 115
    .line 116
    and-int/lit16 v2, v2, 0x200

    .line 117
    .line 118
    if-eqz v2, :cond_9

    .line 119
    .line 120
    const/16 v2, 0xa

    .line 121
    .line 122
    iget v10, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->seasonNumber_:I

    .line 123
    .line 124
    invoke-virtual {v1, v2, v10}, Lcom/google/protobuf/k;->H(II)V

    .line 125
    .line 126
    .line 127
    :cond_9
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField0_:I

    .line 128
    .line 129
    and-int/lit16 v2, v2, 0x400

    .line 130
    .line 131
    if-eqz v2, :cond_a

    .line 132
    .line 133
    const/16 v2, 0xb

    .line 134
    .line 135
    iget v10, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->episodeNumber_:I

    .line 136
    .line 137
    invoke-virtual {v1, v2, v10}, Lcom/google/protobuf/k;->H(II)V

    .line 138
    .line 139
    .line 140
    :cond_a
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField0_:I

    .line 141
    .line 142
    and-int/lit16 v2, v2, 0x800

    .line 143
    .line 144
    if-eqz v2, :cond_b

    .line 145
    .line 146
    const/16 v2, 0xc

    .line 147
    .line 148
    iget-wide v10, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->releaseDate_:D

    .line 149
    .line 150
    invoke-virtual {v1, v2, v10, v11}, Lcom/google/protobuf/k;->B(ID)V

    .line 151
    .line 152
    .line 153
    :cond_b
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField0_:I

    .line 154
    .line 155
    and-int/lit16 v2, v2, 0x1000

    .line 156
    .line 157
    if-eqz v2, :cond_c

    .line 158
    .line 159
    const/16 v2, 0xd

    .line 160
    .line 161
    iget v10, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->playCount_:I

    .line 162
    .line 163
    invoke-virtual {v1, v2, v10}, Lcom/google/protobuf/k;->H(II)V

    .line 164
    .line 165
    .line 166
    :cond_c
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField0_:I

    .line 167
    .line 168
    and-int/lit16 v2, v2, 0x2000

    .line 169
    .line 170
    if-eqz v2, :cond_d

    .line 171
    .line 172
    const/16 v2, 0xe

    .line 173
    .line 174
    iget-wide v10, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->duration_:D

    .line 175
    .line 176
    invoke-virtual {v1, v2, v10, v11}, Lcom/google/protobuf/k;->B(ID)V

    .line 177
    .line 178
    .line 179
    :cond_d
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField0_:I

    .line 180
    .line 181
    and-int/lit16 v2, v2, 0x4000

    .line 182
    .line 183
    if-eqz v2, :cond_e

    .line 184
    .line 185
    const/16 v2, 0xf

    .line 186
    .line 187
    iget-object v10, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->localizedContentRating_:Ljava/lang/Object;

    .line 188
    .line 189
    invoke-static {v1, v2, v10}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 190
    .line 191
    .line 192
    :cond_e
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField0_:I

    .line 193
    .line 194
    const v10, 0x8000

    .line 195
    .line 196
    .line 197
    and-int/2addr v2, v10

    .line 198
    if-eqz v2, :cond_f

    .line 199
    .line 200
    iget-boolean v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->isExplicitItem_:Z

    .line 201
    .line 202
    invoke-virtual {v1, v7, v2}, Lcom/google/protobuf/k;->x(IZ)V

    .line 203
    .line 204
    .line 205
    :cond_f
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField0_:I

    .line 206
    .line 207
    const/high16 v11, 0x10000

    .line 208
    .line 209
    and-int/2addr v2, v11

    .line 210
    if-eqz v2, :cond_10

    .line 211
    .line 212
    const/16 v2, 0x11

    .line 213
    .line 214
    iget v12, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->playlistType_:I

    .line 215
    .line 216
    invoke-virtual {v1, v2, v12}, Lcom/google/protobuf/k;->H(II)V

    .line 217
    .line 218
    .line 219
    :cond_10
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField0_:I

    .line 220
    .line 221
    const/high16 v12, 0x20000

    .line 222
    .line 223
    and-int/2addr v2, v12

    .line 224
    if-eqz v2, :cond_11

    .line 225
    .line 226
    const/16 v2, 0x12

    .line 227
    .line 228
    iget v13, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->radioStationType_:I

    .line 229
    .line 230
    invoke-virtual {v1, v2, v13}, Lcom/google/protobuf/k;->H(II)V

    .line 231
    .line 232
    .line 233
    :cond_11
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField0_:I

    .line 234
    .line 235
    const/high16 v13, 0x40000

    .line 236
    .line 237
    and-int/2addr v2, v13

    .line 238
    if-eqz v2, :cond_12

    .line 239
    .line 240
    const/16 v2, 0x13

    .line 241
    .line 242
    iget-boolean v14, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->artworkAvailable_:Z

    .line 243
    .line 244
    invoke-virtual {v1, v2, v14}, Lcom/google/protobuf/k;->x(IZ)V

    .line 245
    .line 246
    .line 247
    :cond_12
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField0_:I

    .line 248
    .line 249
    const/high16 v14, 0x80000

    .line 250
    .line 251
    and-int/2addr v2, v14

    .line 252
    if-eqz v2, :cond_13

    .line 253
    .line 254
    const/16 v2, 0x15

    .line 255
    .line 256
    iget-boolean v15, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->infoAvailable_:Z

    .line 257
    .line 258
    invoke-virtual {v1, v2, v15}, Lcom/google/protobuf/k;->x(IZ)V

    .line 259
    .line 260
    .line 261
    :cond_13
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField0_:I

    .line 262
    .line 263
    const/high16 v15, 0x100000

    .line 264
    .line 265
    and-int/2addr v2, v15

    .line 266
    if-eqz v2, :cond_14

    .line 267
    .line 268
    const/16 v2, 0x16

    .line 269
    .line 270
    move/from16 v16, v3

    .line 271
    .line 272
    iget-boolean v3, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->languageOptionsAvailable_:Z

    .line 273
    .line 274
    invoke-virtual {v1, v2, v3}, Lcom/google/protobuf/k;->x(IZ)V

    .line 275
    .line 276
    .line 277
    goto :goto_0

    .line 278
    :cond_14
    move/from16 v16, v3

    .line 279
    .line 280
    :goto_0
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField0_:I

    .line 281
    .line 282
    const/high16 v3, 0x200000

    .line 283
    .line 284
    and-int/2addr v2, v3

    .line 285
    if-eqz v2, :cond_15

    .line 286
    .line 287
    const/16 v2, 0x17

    .line 288
    .line 289
    move/from16 v17, v3

    .line 290
    .line 291
    iget v3, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->numberOfSections_:I

    .line 292
    .line 293
    invoke-virtual {v1, v2, v3}, Lcom/google/protobuf/k;->H(II)V

    .line 294
    .line 295
    .line 296
    goto :goto_1

    .line 297
    :cond_15
    move/from16 v17, v3

    .line 298
    .line 299
    :goto_1
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField0_:I

    .line 300
    .line 301
    const/high16 v3, 0x400000

    .line 302
    .line 303
    and-int/2addr v2, v3

    .line 304
    if-eqz v2, :cond_16

    .line 305
    .line 306
    const/16 v2, 0x18

    .line 307
    .line 308
    move/from16 v18, v3

    .line 309
    .line 310
    iget-boolean v3, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->lyricsAvailable_:Z

    .line 311
    .line 312
    invoke-virtual {v1, v2, v3}, Lcom/google/protobuf/k;->x(IZ)V

    .line 313
    .line 314
    .line 315
    goto :goto_2

    .line 316
    :cond_16
    move/from16 v18, v3

    .line 317
    .line 318
    :goto_2
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField0_:I

    .line 319
    .line 320
    const/high16 v3, 0x800000

    .line 321
    .line 322
    and-int/2addr v2, v3

    .line 323
    if-eqz v2, :cond_17

    .line 324
    .line 325
    const/16 v2, 0x19

    .line 326
    .line 327
    move/from16 v19, v3

    .line 328
    .line 329
    iget v3, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->editingStyleFlags_:I

    .line 330
    .line 331
    invoke-virtual {v1, v2, v3}, Lcom/google/protobuf/k;->H(II)V

    .line 332
    .line 333
    .line 334
    goto :goto_3

    .line 335
    :cond_17
    move/from16 v19, v3

    .line 336
    .line 337
    :goto_3
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField0_:I

    .line 338
    .line 339
    const/high16 v3, 0x1000000

    .line 340
    .line 341
    and-int/2addr v2, v3

    .line 342
    if-eqz v2, :cond_18

    .line 343
    .line 344
    const/16 v2, 0x1a

    .line 345
    .line 346
    move/from16 v20, v3

    .line 347
    .line 348
    iget-boolean v3, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->isStreamingContent_:Z

    .line 349
    .line 350
    invoke-virtual {v1, v2, v3}, Lcom/google/protobuf/k;->x(IZ)V

    .line 351
    .line 352
    .line 353
    goto :goto_4

    .line 354
    :cond_18
    move/from16 v20, v3

    .line 355
    .line 356
    :goto_4
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField0_:I

    .line 357
    .line 358
    const/high16 v3, 0x2000000

    .line 359
    .line 360
    and-int/2addr v2, v3

    .line 361
    if-eqz v2, :cond_19

    .line 362
    .line 363
    const/16 v2, 0x1b

    .line 364
    .line 365
    move/from16 v21, v3

    .line 366
    .line 367
    iget-boolean v3, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->isCurrentlyPlaying_:Z

    .line 368
    .line 369
    invoke-virtual {v1, v2, v3}, Lcom/google/protobuf/k;->x(IZ)V

    .line 370
    .line 371
    .line 372
    goto :goto_5

    .line 373
    :cond_19
    move/from16 v21, v3

    .line 374
    .line 375
    :goto_5
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField0_:I

    .line 376
    .line 377
    const/high16 v3, 0x4000000

    .line 378
    .line 379
    and-int/2addr v2, v3

    .line 380
    if-eqz v2, :cond_1a

    .line 381
    .line 382
    const/16 v2, 0x1c

    .line 383
    .line 384
    move/from16 v22, v3

    .line 385
    .line 386
    iget-object v3, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->collectionIdentifier_:Ljava/lang/Object;

    .line 387
    .line 388
    invoke-static {v1, v2, v3}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 389
    .line 390
    .line 391
    goto :goto_6

    .line 392
    :cond_1a
    move/from16 v22, v3

    .line 393
    .line 394
    :goto_6
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField0_:I

    .line 395
    .line 396
    const/high16 v3, 0x8000000

    .line 397
    .line 398
    and-int/2addr v2, v3

    .line 399
    if-eqz v2, :cond_1b

    .line 400
    .line 401
    const/16 v2, 0x1d

    .line 402
    .line 403
    move/from16 v23, v3

    .line 404
    .line 405
    iget-object v3, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->profileIdentifier_:Ljava/lang/Object;

    .line 406
    .line 407
    invoke-static {v1, v2, v3}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 408
    .line 409
    .line 410
    goto :goto_7

    .line 411
    :cond_1b
    move/from16 v23, v3

    .line 412
    .line 413
    :goto_7
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField0_:I

    .line 414
    .line 415
    const/high16 v3, 0x10000000

    .line 416
    .line 417
    and-int/2addr v2, v3

    .line 418
    if-eqz v2, :cond_1c

    .line 419
    .line 420
    const/16 v2, 0x1e

    .line 421
    .line 422
    move/from16 v25, v3

    .line 423
    .line 424
    move/from16 v24, v4

    .line 425
    .line 426
    iget-wide v3, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->startTime_:D

    .line 427
    .line 428
    invoke-virtual {v1, v2, v3, v4}, Lcom/google/protobuf/k;->B(ID)V

    .line 429
    .line 430
    .line 431
    goto :goto_8

    .line 432
    :cond_1c
    move/from16 v25, v3

    .line 433
    .line 434
    move/from16 v24, v4

    .line 435
    .line 436
    :goto_8
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField0_:I

    .line 437
    .line 438
    const/high16 v3, 0x20000000

    .line 439
    .line 440
    and-int/2addr v2, v3

    .line 441
    if-eqz v2, :cond_1d

    .line 442
    .line 443
    const/16 v2, 0x1f

    .line 444
    .line 445
    iget-object v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->artworkMIMEType_:Ljava/lang/Object;

    .line 446
    .line 447
    invoke-static {v1, v2, v4}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 448
    .line 449
    .line 450
    :cond_1d
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField0_:I

    .line 451
    .line 452
    const/high16 v4, 0x40000000    # 2.0f

    .line 453
    .line 454
    and-int/2addr v2, v4

    .line 455
    if-eqz v2, :cond_1e

    .line 456
    .line 457
    iget-object v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->assetURLString_:Ljava/lang/Object;

    .line 458
    .line 459
    invoke-static {v1, v8, v2}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 460
    .line 461
    .line 462
    :cond_1e
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField0_:I

    .line 463
    .line 464
    const/high16 v26, -0x80000000

    .line 465
    .line 466
    and-int v2, v2, v26

    .line 467
    .line 468
    if-eqz v2, :cond_1f

    .line 469
    .line 470
    const/16 v2, 0x21

    .line 471
    .line 472
    move/from16 v27, v3

    .line 473
    .line 474
    iget-object v3, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->composer_:Ljava/lang/Object;

    .line 475
    .line 476
    invoke-static {v1, v2, v3}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 477
    .line 478
    .line 479
    goto :goto_9

    .line 480
    :cond_1f
    move/from16 v27, v3

    .line 481
    .line 482
    :goto_9
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField1_:I

    .line 483
    .line 484
    and-int/lit8 v2, v2, 0x1

    .line 485
    .line 486
    if-eqz v2, :cond_20

    .line 487
    .line 488
    const/16 v2, 0x22

    .line 489
    .line 490
    iget v3, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->discNumber_:I

    .line 491
    .line 492
    invoke-virtual {v1, v2, v3}, Lcom/google/protobuf/k;->H(II)V

    .line 493
    .line 494
    .line 495
    :cond_20
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField1_:I

    .line 496
    .line 497
    and-int/lit8 v2, v2, 0x2

    .line 498
    .line 499
    if-eqz v2, :cond_21

    .line 500
    .line 501
    const/16 v2, 0x23

    .line 502
    .line 503
    move/from16 v28, v4

    .line 504
    .line 505
    move v3, v5

    .line 506
    iget-wide v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->elapsedTime_:D

    .line 507
    .line 508
    invoke-virtual {v1, v2, v4, v5}, Lcom/google/protobuf/k;->B(ID)V

    .line 509
    .line 510
    .line 511
    goto :goto_a

    .line 512
    :cond_21
    move/from16 v28, v4

    .line 513
    .line 514
    move v3, v5

    .line 515
    :goto_a
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField1_:I

    .line 516
    .line 517
    and-int/2addr v2, v3

    .line 518
    if-eqz v2, :cond_22

    .line 519
    .line 520
    const/16 v2, 0x24

    .line 521
    .line 522
    iget-object v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->genre_:Ljava/lang/Object;

    .line 523
    .line 524
    invoke-static {v1, v2, v4}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 525
    .line 526
    .line 527
    :cond_22
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField1_:I

    .line 528
    .line 529
    and-int/2addr v2, v6

    .line 530
    if-eqz v2, :cond_23

    .line 531
    .line 532
    const/16 v2, 0x25

    .line 533
    .line 534
    iget-boolean v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->isAlwaysLive_:Z

    .line 535
    .line 536
    invoke-virtual {v1, v2, v4}, Lcom/google/protobuf/k;->x(IZ)V

    .line 537
    .line 538
    .line 539
    :cond_23
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField1_:I

    .line 540
    .line 541
    and-int/2addr v2, v7

    .line 542
    if-eqz v2, :cond_24

    .line 543
    .line 544
    const/16 v2, 0x27

    .line 545
    .line 546
    iget v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->playbackRate_:F

    .line 547
    .line 548
    invoke-virtual {v1, v4, v2}, Lcom/google/protobuf/k;->G(FI)V

    .line 549
    .line 550
    .line 551
    :cond_24
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField1_:I

    .line 552
    .line 553
    and-int/2addr v2, v8

    .line 554
    if-eqz v2, :cond_25

    .line 555
    .line 556
    const/16 v2, 0x28

    .line 557
    .line 558
    iget v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->chapterCount_:I

    .line 559
    .line 560
    invoke-virtual {v1, v2, v4}, Lcom/google/protobuf/k;->H(II)V

    .line 561
    .line 562
    .line 563
    :cond_25
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField1_:I

    .line 564
    .line 565
    and-int/2addr v2, v9

    .line 566
    if-eqz v2, :cond_26

    .line 567
    .line 568
    const/16 v2, 0x29

    .line 569
    .line 570
    iget v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->totalDiscCount_:I

    .line 571
    .line 572
    invoke-virtual {v1, v2, v4}, Lcom/google/protobuf/k;->H(II)V

    .line 573
    .line 574
    .line 575
    :cond_26
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField1_:I

    .line 576
    .line 577
    and-int/lit16 v2, v2, 0x80

    .line 578
    .line 579
    if-eqz v2, :cond_27

    .line 580
    .line 581
    const/16 v2, 0x2a

    .line 582
    .line 583
    iget v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->totalTrackCount_:I

    .line 584
    .line 585
    invoke-virtual {v1, v2, v4}, Lcom/google/protobuf/k;->H(II)V

    .line 586
    .line 587
    .line 588
    :cond_27
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField1_:I

    .line 589
    .line 590
    and-int/lit16 v2, v2, 0x100

    .line 591
    .line 592
    if-eqz v2, :cond_28

    .line 593
    .line 594
    const/16 v2, 0x2b

    .line 595
    .line 596
    iget v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->trackNumber_:I

    .line 597
    .line 598
    invoke-virtual {v1, v2, v4}, Lcom/google/protobuf/k;->H(II)V

    .line 599
    .line 600
    .line 601
    :cond_28
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField1_:I

    .line 602
    .line 603
    and-int/lit16 v2, v2, 0x200

    .line 604
    .line 605
    if-eqz v2, :cond_29

    .line 606
    .line 607
    const/16 v2, 0x2c

    .line 608
    .line 609
    iget-object v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->contentIdentifier_:Ljava/lang/Object;

    .line 610
    .line 611
    invoke-static {v1, v2, v4}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 612
    .line 613
    .line 614
    :cond_29
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField1_:I

    .line 615
    .line 616
    and-int/lit16 v2, v2, 0x400

    .line 617
    .line 618
    if-eqz v2, :cond_2a

    .line 619
    .line 620
    const/16 v2, 0x2e

    .line 621
    .line 622
    iget-boolean v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->isSharable_:Z

    .line 623
    .line 624
    invoke-virtual {v1, v2, v4}, Lcom/google/protobuf/k;->x(IZ)V

    .line 625
    .line 626
    .line 627
    :cond_2a
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField1_:I

    .line 628
    .line 629
    and-int/lit16 v2, v2, 0x800

    .line 630
    .line 631
    if-eqz v2, :cond_2b

    .line 632
    .line 633
    const/16 v2, 0x30

    .line 634
    .line 635
    iget-boolean v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->isLiked_:Z

    .line 636
    .line 637
    invoke-virtual {v1, v2, v4}, Lcom/google/protobuf/k;->x(IZ)V

    .line 638
    .line 639
    .line 640
    :cond_2b
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField1_:I

    .line 641
    .line 642
    and-int/lit16 v2, v2, 0x1000

    .line 643
    .line 644
    if-eqz v2, :cond_2c

    .line 645
    .line 646
    const/16 v2, 0x31

    .line 647
    .line 648
    iget-boolean v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->isInWishList_:Z

    .line 649
    .line 650
    invoke-virtual {v1, v2, v4}, Lcom/google/protobuf/k;->x(IZ)V

    .line 651
    .line 652
    .line 653
    :cond_2c
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField1_:I

    .line 654
    .line 655
    and-int/lit16 v2, v2, 0x2000

    .line 656
    .line 657
    if-eqz v2, :cond_2d

    .line 658
    .line 659
    iget-wide v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->radioStationIdentifier_:J

    .line 660
    .line 661
    const/16 v2, 0x32

    .line 662
    .line 663
    invoke-virtual {v1, v2, v4, v5}, Lcom/google/protobuf/k;->T(IJ)V

    .line 664
    .line 665
    .line 666
    :cond_2d
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField1_:I

    .line 667
    .line 668
    and-int/lit16 v2, v2, 0x4000

    .line 669
    .line 670
    if-eqz v2, :cond_2e

    .line 671
    .line 672
    const/16 v2, 0x34

    .line 673
    .line 674
    iget-object v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->radioStationName_:Ljava/lang/Object;

    .line 675
    .line 676
    invoke-static {v1, v2, v4}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 677
    .line 678
    .line 679
    :cond_2e
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField1_:I

    .line 680
    .line 681
    and-int/2addr v2, v10

    .line 682
    if-eqz v2, :cond_2f

    .line 683
    .line 684
    const/16 v2, 0x35

    .line 685
    .line 686
    iget-object v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->radioStationString_:Ljava/lang/Object;

    .line 687
    .line 688
    invoke-static {v1, v2, v4}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 689
    .line 690
    .line 691
    :cond_2f
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField1_:I

    .line 692
    .line 693
    and-int/2addr v2, v11

    .line 694
    if-eqz v2, :cond_30

    .line 695
    .line 696
    iget-wide v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->iTunesStoreIdentifier_:J

    .line 697
    .line 698
    const/16 v2, 0x36

    .line 699
    .line 700
    invoke-virtual {v1, v2, v4, v5}, Lcom/google/protobuf/k;->T(IJ)V

    .line 701
    .line 702
    .line 703
    :cond_30
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField1_:I

    .line 704
    .line 705
    and-int/2addr v2, v12

    .line 706
    if-eqz v2, :cond_31

    .line 707
    .line 708
    iget-wide v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->iTunesStoreSubscriptionIdentifier_:J

    .line 709
    .line 710
    const/16 v2, 0x37

    .line 711
    .line 712
    invoke-virtual {v1, v2, v4, v5}, Lcom/google/protobuf/k;->T(IJ)V

    .line 713
    .line 714
    .line 715
    :cond_31
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField1_:I

    .line 716
    .line 717
    and-int/2addr v2, v13

    .line 718
    if-eqz v2, :cond_32

    .line 719
    .line 720
    iget-wide v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->iTunesStoreArtistIdentifier_:J

    .line 721
    .line 722
    const/16 v2, 0x38

    .line 723
    .line 724
    invoke-virtual {v1, v2, v4, v5}, Lcom/google/protobuf/k;->T(IJ)V

    .line 725
    .line 726
    .line 727
    :cond_32
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField1_:I

    .line 728
    .line 729
    and-int/2addr v2, v14

    .line 730
    if-eqz v2, :cond_33

    .line 731
    .line 732
    iget-wide v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->iTunesStoreAlbumIdentifier_:J

    .line 733
    .line 734
    const/16 v2, 0x39

    .line 735
    .line 736
    invoke-virtual {v1, v2, v4, v5}, Lcom/google/protobuf/k;->T(IJ)V

    .line 737
    .line 738
    .line 739
    :cond_33
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField1_:I

    .line 740
    .line 741
    and-int/2addr v2, v15

    .line 742
    if-eqz v2, :cond_34

    .line 743
    .line 744
    const/16 v2, 0x3a

    .line 745
    .line 746
    iget-object v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->purchaseInfoData_:Lcom/google/protobuf/h;

    .line 747
    .line 748
    invoke-virtual {v1, v2, v4}, Lcom/google/protobuf/k;->z(ILcom/google/protobuf/h;)V

    .line 749
    .line 750
    .line 751
    :cond_34
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField1_:I

    .line 752
    .line 753
    and-int v2, v2, v17

    .line 754
    .line 755
    if-eqz v2, :cond_35

    .line 756
    .line 757
    const/16 v2, 0x3b

    .line 758
    .line 759
    iget v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->defaultPlaybackRate_:F

    .line 760
    .line 761
    invoke-virtual {v1, v4, v2}, Lcom/google/protobuf/k;->G(FI)V

    .line 762
    .line 763
    .line 764
    :cond_35
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField1_:I

    .line 765
    .line 766
    and-int v2, v2, v18

    .line 767
    .line 768
    if-eqz v2, :cond_36

    .line 769
    .line 770
    const/16 v2, 0x3c

    .line 771
    .line 772
    iget v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->downloadState_:I

    .line 773
    .line 774
    invoke-virtual {v1, v2, v4}, Lcom/google/protobuf/k;->H(II)V

    .line 775
    .line 776
    .line 777
    :cond_36
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField1_:I

    .line 778
    .line 779
    and-int v2, v2, v19

    .line 780
    .line 781
    if-eqz v2, :cond_37

    .line 782
    .line 783
    const/16 v2, 0x3d

    .line 784
    .line 785
    iget v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->downloadProgress_:F

    .line 786
    .line 787
    invoke-virtual {v1, v4, v2}, Lcom/google/protobuf/k;->G(FI)V

    .line 788
    .line 789
    .line 790
    :cond_37
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField1_:I

    .line 791
    .line 792
    and-int v2, v2, v20

    .line 793
    .line 794
    if-eqz v2, :cond_38

    .line 795
    .line 796
    const/16 v2, 0x3e

    .line 797
    .line 798
    iget-object v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->appMetricsData_:Lcom/google/protobuf/h;

    .line 799
    .line 800
    invoke-virtual {v1, v2, v4}, Lcom/google/protobuf/k;->z(ILcom/google/protobuf/h;)V

    .line 801
    .line 802
    .line 803
    :cond_38
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField1_:I

    .line 804
    .line 805
    and-int v2, v2, v21

    .line 806
    .line 807
    if-eqz v2, :cond_39

    .line 808
    .line 809
    const/16 v2, 0x3f

    .line 810
    .line 811
    iget-object v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->seriesName_:Ljava/lang/Object;

    .line 812
    .line 813
    invoke-static {v1, v2, v4}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 814
    .line 815
    .line 816
    :cond_39
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField1_:I

    .line 817
    .line 818
    and-int v2, v2, v22

    .line 819
    .line 820
    if-eqz v2, :cond_3a

    .line 821
    .line 822
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->mediaType_:I

    .line 823
    .line 824
    invoke-virtual {v1, v9, v2}, Lcom/google/protobuf/k;->H(II)V

    .line 825
    .line 826
    .line 827
    :cond_3a
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField1_:I

    .line 828
    .line 829
    and-int v2, v2, v23

    .line 830
    .line 831
    if-eqz v2, :cond_3b

    .line 832
    .line 833
    const/16 v2, 0x41

    .line 834
    .line 835
    iget v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->mediaSubType_:I

    .line 836
    .line 837
    invoke-virtual {v1, v2, v4}, Lcom/google/protobuf/k;->H(II)V

    .line 838
    .line 839
    .line 840
    :cond_3b
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField1_:I

    .line 841
    .line 842
    and-int v2, v2, v25

    .line 843
    .line 844
    if-eqz v2, :cond_3c

    .line 845
    .line 846
    const/16 v2, 0x43

    .line 847
    .line 848
    iget-object v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->nowPlayingInfoData_:Lcom/google/protobuf/h;

    .line 849
    .line 850
    invoke-virtual {v1, v2, v4}, Lcom/google/protobuf/k;->z(ILcom/google/protobuf/h;)V

    .line 851
    .line 852
    .line 853
    :cond_3c
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField1_:I

    .line 854
    .line 855
    and-int v2, v2, v27

    .line 856
    .line 857
    if-eqz v2, :cond_3d

    .line 858
    .line 859
    const/16 v2, 0x44

    .line 860
    .line 861
    iget-object v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->userInfoData_:Lcom/google/protobuf/h;

    .line 862
    .line 863
    invoke-virtual {v1, v2, v4}, Lcom/google/protobuf/k;->z(ILcom/google/protobuf/h;)V

    .line 864
    .line 865
    .line 866
    :cond_3d
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField1_:I

    .line 867
    .line 868
    and-int v2, v2, v28

    .line 869
    .line 870
    if-eqz v2, :cond_3e

    .line 871
    .line 872
    const/16 v2, 0x45

    .line 873
    .line 874
    iget-boolean v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->isSteerable_:Z

    .line 875
    .line 876
    invoke-virtual {v1, v2, v4}, Lcom/google/protobuf/k;->x(IZ)V

    .line 877
    .line 878
    .line 879
    :cond_3e
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField1_:I

    .line 880
    .line 881
    and-int v2, v2, v26

    .line 882
    .line 883
    if-eqz v2, :cond_3f

    .line 884
    .line 885
    const/16 v2, 0x46

    .line 886
    .line 887
    iget-object v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->artworkURL_:Ljava/lang/Object;

    .line 888
    .line 889
    invoke-static {v1, v2, v4}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 890
    .line 891
    .line 892
    :cond_3f
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField2_:I

    .line 893
    .line 894
    and-int/lit8 v2, v2, 0x1

    .line 895
    .line 896
    if-eqz v2, :cond_40

    .line 897
    .line 898
    const/16 v2, 0x47

    .line 899
    .line 900
    iget-object v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->lyricsURL_:Ljava/lang/Object;

    .line 901
    .line 902
    invoke-static {v1, v2, v4}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 903
    .line 904
    .line 905
    :cond_40
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField2_:I

    .line 906
    .line 907
    and-int/lit8 v2, v2, 0x2

    .line 908
    .line 909
    if-eqz v2, :cond_41

    .line 910
    .line 911
    const/16 v2, 0x48

    .line 912
    .line 913
    iget-object v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->deviceSpecificUserInfoData_:Lcom/google/protobuf/h;

    .line 914
    .line 915
    invoke-virtual {v1, v2, v4}, Lcom/google/protobuf/k;->z(ILcom/google/protobuf/h;)V

    .line 916
    .line 917
    .line 918
    :cond_41
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField2_:I

    .line 919
    .line 920
    and-int/2addr v2, v3

    .line 921
    if-eqz v2, :cond_42

    .line 922
    .line 923
    const/16 v2, 0x49

    .line 924
    .line 925
    iget-object v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->collectionInfoData_:Lcom/google/protobuf/h;

    .line 926
    .line 927
    invoke-virtual {v1, v2, v4}, Lcom/google/protobuf/k;->z(ILcom/google/protobuf/h;)V

    .line 928
    .line 929
    .line 930
    :cond_42
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField2_:I

    .line 931
    .line 932
    and-int/2addr v2, v6

    .line 933
    if-eqz v2, :cond_43

    .line 934
    .line 935
    const/16 v2, 0x4a

    .line 936
    .line 937
    iget-wide v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->elapsedTimeTimestamp_:D

    .line 938
    .line 939
    invoke-virtual {v1, v2, v4, v5}, Lcom/google/protobuf/k;->B(ID)V

    .line 940
    .line 941
    .line 942
    :cond_43
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField2_:I

    .line 943
    .line 944
    and-int/2addr v2, v7

    .line 945
    if-eqz v2, :cond_44

    .line 946
    .line 947
    const/16 v2, 0x4b

    .line 948
    .line 949
    iget-wide v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->inferredTimestamp_:D

    .line 950
    .line 951
    invoke-virtual {v1, v2, v4, v5}, Lcom/google/protobuf/k;->B(ID)V

    .line 952
    .line 953
    .line 954
    :cond_44
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField2_:I

    .line 955
    .line 956
    and-int/2addr v2, v8

    .line 957
    if-eqz v2, :cond_45

    .line 958
    .line 959
    const/16 v2, 0x4c

    .line 960
    .line 961
    iget-object v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->serviceIdentifier_:Ljava/lang/Object;

    .line 962
    .line 963
    invoke-static {v1, v2, v4}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 964
    .line 965
    .line 966
    :cond_45
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField2_:I

    .line 967
    .line 968
    and-int/2addr v2, v9

    .line 969
    if-eqz v2, :cond_46

    .line 970
    .line 971
    const/16 v2, 0x4d

    .line 972
    .line 973
    iget v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->artworkDataWidthDeprecated_:I

    .line 974
    .line 975
    invoke-virtual {v1, v2, v4}, Lcom/google/protobuf/k;->H(II)V

    .line 976
    .line 977
    .line 978
    :cond_46
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField2_:I

    .line 979
    .line 980
    and-int/lit16 v2, v2, 0x80

    .line 981
    .line 982
    if-eqz v2, :cond_47

    .line 983
    .line 984
    const/16 v2, 0x4e

    .line 985
    .line 986
    iget v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->artworkDataHeightDeprecated_:I

    .line 987
    .line 988
    invoke-virtual {v1, v2, v4}, Lcom/google/protobuf/k;->H(II)V

    .line 989
    .line 990
    .line 991
    :cond_47
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField2_:I

    .line 992
    .line 993
    and-int/lit16 v2, v2, 0x100

    .line 994
    .line 995
    if-eqz v2, :cond_48

    .line 996
    .line 997
    const/16 v2, 0x4f

    .line 998
    .line 999
    iget-object v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->currentPlaybackDateData_:Lcom/google/protobuf/h;

    .line 1000
    .line 1001
    invoke-virtual {v1, v2, v4}, Lcom/google/protobuf/k;->z(ILcom/google/protobuf/h;)V

    .line 1002
    .line 1003
    .line 1004
    :cond_48
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField2_:I

    .line 1005
    .line 1006
    and-int/lit16 v2, v2, 0x200

    .line 1007
    .line 1008
    if-eqz v2, :cond_49

    .line 1009
    .line 1010
    const/16 v2, 0x50

    .line 1011
    .line 1012
    iget-object v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->artworkIdentifier_:Ljava/lang/Object;

    .line 1013
    .line 1014
    invoke-static {v1, v2, v4}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 1015
    .line 1016
    .line 1017
    :cond_49
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField2_:I

    .line 1018
    .line 1019
    and-int/lit16 v2, v2, 0x400

    .line 1020
    .line 1021
    if-eqz v2, :cond_4a

    .line 1022
    .line 1023
    const/16 v2, 0x51

    .line 1024
    .line 1025
    iget-boolean v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->isLoading_:Z

    .line 1026
    .line 1027
    invoke-virtual {v1, v2, v4}, Lcom/google/protobuf/k;->x(IZ)V

    .line 1028
    .line 1029
    .line 1030
    :cond_4a
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField2_:I

    .line 1031
    .line 1032
    and-int/lit16 v2, v2, 0x800

    .line 1033
    .line 1034
    if-eqz v2, :cond_4b

    .line 1035
    .line 1036
    const/16 v2, 0x52

    .line 1037
    .line 1038
    iget-object v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->artworkURLTemplatesData_:Lcom/google/protobuf/h;

    .line 1039
    .line 1040
    invoke-virtual {v1, v2, v4}, Lcom/google/protobuf/k;->z(ILcom/google/protobuf/h;)V

    .line 1041
    .line 1042
    .line 1043
    :cond_4b
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField2_:I

    .line 1044
    .line 1045
    and-int/lit16 v2, v2, 0x1000

    .line 1046
    .line 1047
    if-eqz v2, :cond_4c

    .line 1048
    .line 1049
    iget-wide v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->legacyUniqueIdentifier_:J

    .line 1050
    .line 1051
    const/16 v2, 0x53

    .line 1052
    .line 1053
    invoke-virtual {v1, v2, v4, v5}, Lcom/google/protobuf/k;->T(IJ)V

    .line 1054
    .line 1055
    .line 1056
    :cond_4c
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField2_:I

    .line 1057
    .line 1058
    and-int/lit16 v2, v2, 0x2000

    .line 1059
    .line 1060
    if-eqz v2, :cond_4d

    .line 1061
    .line 1062
    const/16 v2, 0x54

    .line 1063
    .line 1064
    iget v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->episodeType_:I

    .line 1065
    .line 1066
    invoke-virtual {v1, v2, v4}, Lcom/google/protobuf/k;->H(II)V

    .line 1067
    .line 1068
    .line 1069
    :cond_4d
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField2_:I

    .line 1070
    .line 1071
    and-int/lit16 v2, v2, 0x4000

    .line 1072
    .line 1073
    if-eqz v2, :cond_4e

    .line 1074
    .line 1075
    const/16 v2, 0x55

    .line 1076
    .line 1077
    iget-object v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->artworkFileURL_:Ljava/lang/Object;

    .line 1078
    .line 1079
    invoke-static {v1, v2, v4}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 1080
    .line 1081
    .line 1082
    :cond_4e
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField2_:I

    .line 1083
    .line 1084
    and-int/2addr v2, v10

    .line 1085
    if-eqz v2, :cond_4f

    .line 1086
    .line 1087
    const/16 v2, 0x56

    .line 1088
    .line 1089
    iget-object v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->brandIdentifier_:Ljava/lang/Object;

    .line 1090
    .line 1091
    invoke-static {v1, v2, v4}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 1092
    .line 1093
    .line 1094
    :cond_4f
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField2_:I

    .line 1095
    .line 1096
    and-int/2addr v2, v11

    .line 1097
    if-eqz v2, :cond_50

    .line 1098
    .line 1099
    const/16 v2, 0x57

    .line 1100
    .line 1101
    iget-object v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->localizedDurationString_:Ljava/lang/Object;

    .line 1102
    .line 1103
    invoke-static {v1, v2, v4}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 1104
    .line 1105
    .line 1106
    :cond_50
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField2_:I

    .line 1107
    .line 1108
    and-int/2addr v2, v12

    .line 1109
    if-eqz v2, :cond_51

    .line 1110
    .line 1111
    const/16 v2, 0x58

    .line 1112
    .line 1113
    iget-object v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->albumYear_:Ljava/lang/Object;

    .line 1114
    .line 1115
    invoke-static {v1, v2, v4}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 1116
    .line 1117
    .line 1118
    :cond_51
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField2_:I

    .line 1119
    .line 1120
    and-int/2addr v2, v13

    .line 1121
    if-eqz v2, :cond_52

    .line 1122
    .line 1123
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->songTraits_:I

    .line 1124
    .line 1125
    const/16 v4, 0x59

    .line 1126
    .line 1127
    invoke-virtual {v1, v4, v2}, Lcom/google/protobuf/k;->H(II)V

    .line 1128
    .line 1129
    .line 1130
    :cond_52
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField2_:I

    .line 1131
    .line 1132
    and-int/2addr v2, v14

    .line 1133
    if-eqz v2, :cond_53

    .line 1134
    .line 1135
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->albumTraits_:I

    .line 1136
    .line 1137
    const/16 v4, 0x5a

    .line 1138
    .line 1139
    invoke-virtual {v1, v4, v2}, Lcom/google/protobuf/k;->H(II)V

    .line 1140
    .line 1141
    .line 1142
    :cond_53
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField2_:I

    .line 1143
    .line 1144
    and-int/2addr v2, v15

    .line 1145
    if-eqz v2, :cond_54

    .line 1146
    .line 1147
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->playlistTraits_:I

    .line 1148
    .line 1149
    const/16 v4, 0x5b

    .line 1150
    .line 1151
    invoke-virtual {v1, v4, v2}, Lcom/google/protobuf/k;->H(II)V

    .line 1152
    .line 1153
    .line 1154
    :cond_54
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField2_:I

    .line 1155
    .line 1156
    and-int v2, v2, v17

    .line 1157
    .line 1158
    if-eqz v2, :cond_55

    .line 1159
    .line 1160
    const/16 v2, 0x5c

    .line 1161
    .line 1162
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getPreferredFormat()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    .line 1163
    .line 1164
    .line 1165
    move-result-object v4

    .line 1166
    invoke-virtual {v1, v2, v4}, Lcom/google/protobuf/k;->J(ILcom/google/protobuf/g0;)V

    .line 1167
    .line 1168
    .line 1169
    :cond_55
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField2_:I

    .line 1170
    .line 1171
    and-int v2, v2, v18

    .line 1172
    .line 1173
    if-eqz v2, :cond_56

    .line 1174
    .line 1175
    const/16 v2, 0x5d

    .line 1176
    .line 1177
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getActiveFormat()Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;

    .line 1178
    .line 1179
    .line 1180
    move-result-object v4

    .line 1181
    invoke-virtual {v1, v2, v4}, Lcom/google/protobuf/k;->J(ILcom/google/protobuf/g0;)V

    .line 1182
    .line 1183
    .line 1184
    :cond_56
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField2_:I

    .line 1185
    .line 1186
    and-int v2, v2, v19

    .line 1187
    .line 1188
    if-eqz v2, :cond_57

    .line 1189
    .line 1190
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->activeFormatJustification_:I

    .line 1191
    .line 1192
    const/16 v4, 0x5e

    .line 1193
    .line 1194
    invoke-virtual {v1, v4, v2}, Lcom/google/protobuf/k;->H(II)V

    .line 1195
    .line 1196
    .line 1197
    :cond_57
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField2_:I

    .line 1198
    .line 1199
    and-int v2, v2, v20

    .line 1200
    .line 1201
    if-eqz v2, :cond_58

    .line 1202
    .line 1203
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->formatTierPreference_:I

    .line 1204
    .line 1205
    const/16 v4, 0x5f

    .line 1206
    .line 1207
    invoke-virtual {v1, v4, v2}, Lcom/google/protobuf/k;->H(II)V

    .line 1208
    .line 1209
    .line 1210
    :cond_58
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField2_:I

    .line 1211
    .line 1212
    and-int v2, v2, v21

    .line 1213
    .line 1214
    if-eqz v2, :cond_59

    .line 1215
    .line 1216
    const/16 v2, 0x60

    .line 1217
    .line 1218
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getAudioRoute()Lcom/apple/android/music/remoteclient/generated/AudioRouteProtobuf;

    .line 1219
    .line 1220
    .line 1221
    move-result-object v4

    .line 1222
    invoke-virtual {v1, v2, v4}, Lcom/google/protobuf/k;->J(ILcom/google/protobuf/g0;)V

    .line 1223
    .line 1224
    .line 1225
    :cond_59
    const/4 v2, 0x0

    .line 1226
    :goto_b
    iget-object v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->alternativeFormats_:Ljava/util/List;

    .line 1227
    .line 1228
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 1229
    .line 1230
    .line 1231
    move-result v4

    .line 1232
    if-ge v2, v4, :cond_5a

    .line 1233
    .line 1234
    iget-object v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->alternativeFormats_:Ljava/util/List;

    .line 1235
    .line 1236
    invoke-interface {v4, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1237
    .line 1238
    .line 1239
    move-result-object v4

    .line 1240
    check-cast v4, Lcom/google/protobuf/g0;

    .line 1241
    .line 1242
    const/16 v5, 0x61

    .line 1243
    .line 1244
    invoke-virtual {v1, v5, v4}, Lcom/google/protobuf/k;->J(ILcom/google/protobuf/g0;)V

    .line 1245
    .line 1246
    .line 1247
    add-int/lit8 v2, v2, 0x1

    .line 1248
    .line 1249
    goto :goto_b

    .line 1250
    :cond_5a
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField2_:I

    .line 1251
    .line 1252
    and-int v2, v2, v22

    .line 1253
    .line 1254
    if-eqz v2, :cond_5b

    .line 1255
    .line 1256
    const/16 v2, 0x62

    .line 1257
    .line 1258
    iget-boolean v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->isAdvertisement_:Z

    .line 1259
    .line 1260
    invoke-virtual {v1, v2, v4}, Lcom/google/protobuf/k;->x(IZ)V

    .line 1261
    .line 1262
    .line 1263
    :cond_5b
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField2_:I

    .line 1264
    .line 1265
    and-int v2, v2, v23

    .line 1266
    .line 1267
    if-eqz v2, :cond_5c

    .line 1268
    .line 1269
    const/16 v2, 0x63

    .line 1270
    .line 1271
    iget-boolean v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasAlternativeFormats_:Z

    .line 1272
    .line 1273
    invoke-virtual {v1, v2, v4}, Lcom/google/protobuf/k;->x(IZ)V

    .line 1274
    .line 1275
    .line 1276
    :cond_5c
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField2_:I

    .line 1277
    .line 1278
    and-int v2, v2, v25

    .line 1279
    .line 1280
    if-eqz v2, :cond_5d

    .line 1281
    .line 1282
    const/16 v2, 0x64

    .line 1283
    .line 1284
    iget-object v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->participantName_:Ljava/lang/Object;

    .line 1285
    .line 1286
    invoke-static {v1, v2, v4}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 1287
    .line 1288
    .line 1289
    :cond_5d
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField2_:I

    .line 1290
    .line 1291
    and-int v2, v2, v27

    .line 1292
    .line 1293
    if-eqz v2, :cond_5e

    .line 1294
    .line 1295
    const/16 v2, 0x65

    .line 1296
    .line 1297
    iget-object v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->participantIdentifier_:Ljava/lang/Object;

    .line 1298
    .line 1299
    invoke-static {v1, v2, v4}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 1300
    .line 1301
    .line 1302
    :cond_5e
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField2_:I

    .line 1303
    .line 1304
    and-int v2, v2, v28

    .line 1305
    .line 1306
    if-eqz v2, :cond_5f

    .line 1307
    .line 1308
    const/16 v2, 0x66

    .line 1309
    .line 1310
    iget-object v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->classicalWork_:Ljava/lang/Object;

    .line 1311
    .line 1312
    invoke-static {v1, v2, v4}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 1313
    .line 1314
    .line 1315
    :cond_5f
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField2_:I

    .line 1316
    .line 1317
    and-int v2, v2, v26

    .line 1318
    .line 1319
    if-eqz v2, :cond_60

    .line 1320
    .line 1321
    iget-wide v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->reportingAdamID_:J

    .line 1322
    .line 1323
    const/16 v2, 0x67

    .line 1324
    .line 1325
    invoke-virtual {v1, v2, v4, v5}, Lcom/google/protobuf/k;->T(IJ)V

    .line 1326
    .line 1327
    .line 1328
    :cond_60
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField3_:I

    .line 1329
    .line 1330
    and-int/lit8 v2, v2, 0x1

    .line 1331
    .line 1332
    if-eqz v2, :cond_61

    .line 1333
    .line 1334
    iget-wide v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->lyricsAdamID_:J

    .line 1335
    .line 1336
    const/16 v2, 0x68

    .line 1337
    .line 1338
    invoke-virtual {v1, v2, v4, v5}, Lcom/google/protobuf/k;->T(IJ)V

    .line 1339
    .line 1340
    .line 1341
    :cond_61
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField3_:I

    .line 1342
    .line 1343
    and-int/lit8 v2, v2, 0x2

    .line 1344
    .line 1345
    if-eqz v2, :cond_62

    .line 1346
    .line 1347
    iget-wide v4, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->iTunesStoreAlbumArtistIdentifier_:J

    .line 1348
    .line 1349
    const/16 v2, 0x69

    .line 1350
    .line 1351
    invoke-virtual {v1, v2, v4, v5}, Lcom/google/protobuf/k;->T(IJ)V

    .line 1352
    .line 1353
    .line 1354
    :cond_62
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField3_:I

    .line 1355
    .line 1356
    and-int/2addr v2, v3

    .line 1357
    if-eqz v2, :cond_63

    .line 1358
    .line 1359
    const/16 v2, 0x6a

    .line 1360
    .line 1361
    iget-object v3, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->durationStringLocalizationKey_:Ljava/lang/Object;

    .line 1362
    .line 1363
    invoke-static {v1, v2, v3}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 1364
    .line 1365
    .line 1366
    :cond_63
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField3_:I

    .line 1367
    .line 1368
    and-int/2addr v2, v6

    .line 1369
    if-eqz v2, :cond_64

    .line 1370
    .line 1371
    const/16 v2, 0x6b

    .line 1372
    .line 1373
    iget-boolean v3, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->isResolvableParticipant_:Z

    .line 1374
    .line 1375
    invoke-virtual {v1, v2, v3}, Lcom/google/protobuf/k;->x(IZ)V

    .line 1376
    .line 1377
    .line 1378
    :cond_64
    iget v2, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->bitField3_:I

    .line 1379
    .line 1380
    and-int/2addr v2, v7

    .line 1381
    if-eqz v2, :cond_65

    .line 1382
    .line 1383
    const/16 v2, 0x6c

    .line 1384
    .line 1385
    iget-object v3, v0, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->internationalStandardRecordingCode_:Ljava/lang/Object;

    .line 1386
    .line 1387
    invoke-static {v1, v2, v3}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 1388
    .line 1389
    .line 1390
    :cond_65
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getUnknownFields()Lcom/google/protobuf/M0;

    .line 1391
    .line 1392
    .line 1393
    move-result-object v0

    .line 1394
    invoke-virtual {v0, v1}, Lcom/google/protobuf/M0;->writeTo(Lcom/google/protobuf/k;)V

    .line 1395
    .line 1396
    .line 1397
    return-void
.end method
