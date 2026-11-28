.class public final Lcom/apple/android/music/playback/model/StoreMediaItem;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/playback/model/PlayerMediaItem;
.implements Ljava/io/Externalizable;


# annotations
.annotation runtime Lbk/h;
.end annotation


# static fields
.field private static final ARTWORK_URL_GROUP_CROP_TYPE:I = 0x3

.field private static final ARTWORK_URL_GROUP_FORMAT:I = 0x4

.field private static final ARTWORK_URL_GROUP_HEIGHT:I = 0x2

.field private static final ARTWORK_URL_GROUP_WIDTH:I = 0x1

.field private static final ARTWORK_URL_PATTERN:Ljava/util/regex/Pattern;

.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Lcom/apple/android/music/playback/model/StoreMediaItem;",
            ">;"
        }
    .end annotation
.end field

.field private static final DEFAULT_ARTWORK_CROP_TYPE:Ljava/lang/String; = "bb"

.field private static final DEFAULT_ARTWORK_FORMAT:Ljava/lang/String; = "jpg"

.field private static final DEFAULT_ARTWORK_HEIGHT:I = 0x200

.field private static final DEFAULT_ARTWORK_WIDTH:I = 0x200

.field static final RIAA_CONTENT_RATING_CLEAN:I = 0x64

.field static final RIAA_CONTENT_RATING_EXPLICIT:I = 0x1f4

.field private static final TAG:Ljava/lang/String; = "StoreMediaItem"

.field private static final serialVersionUID:J = 0x3L


# instance fields
.field albumArtistName:Ljava/lang/String;

.field albumDiscCount:I

.field albumDiscNumber:I

.field albumId:Ljava/lang/String;

.field albumTitle:Ljava/lang/String;

.field albumTrackCount:I

.field albumTrackNumber:I

.field artistId:Ljava/lang/String;

.field artistName:Ljava/lang/String;

.field artworkBgColor:I

.field artworkJoeColors:[Ljava/lang/String;

.field artworkUrl:Ljava/lang/String;

.field assetUrl:Ljava/lang/String;

.field assetsRootDir:Ljava/lang/String;

.field attribution:Ljava/lang/String;

.field audioTraits:I

.field available:Z

.field cloudLibraryUniversalId:Ljava/lang/String;

.field composerName:Ljava/lang/String;

.field downloadParams:Ljava/lang/String;

.field duration:J

.field editorialVideos:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field explicitContentRating:I

.field genreName:Ljava/lang/String;

.field id:Ljava/lang/String;

.field isFromContinuousPlayback:Z

.field isVocalAttenuationAllowed:Z

.field lyricsAvailable:Z

.field persistentId:J

.field playbackEndpointType:I

.field playbackQueryParams:Ljava/lang/String;

.field playlistId:Ljava/lang/String;

.field radioStationId:Ljava/lang/String;

.field releaseDate:Ljava/util/Date;

.field reportingAdamId:J

.field shouldBookmarkPlayPosition:Z

.field shouldShowComposerAsArtist:Z

.field socialProfile:Lcom/apple/android/music/model/SocialProfile;

.field stationProviderName:Ljava/lang/String;

.field subscriptionStoreId:Ljava/lang/String;

.field title:Ljava/lang/String;

.field type:I

.field url:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/model/StoreMediaItem$1;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/playback/model/StoreMediaItem$1;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/playback/model/StoreMediaItem;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 7
    .line 8
    const-string v0, "(\\{w\\})|(\\{h\\})|(\\{c\\})|(\\{f\\})"

    .line 9
    .line 10
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    sput-object v0, Lcom/apple/android/music/playback/model/StoreMediaItem;->ARTWORK_URL_PATTERN:Ljava/util/regex/Pattern;

    .line 15
    .line 16
    return-void
.end method

.method public constructor <init>()V
    .locals 6

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->editorialVideos:Ljava/util/Map;

    const/4 v0, 0x0

    .line 4
    iput-object v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->id:Ljava/lang/String;

    const-wide/16 v1, 0x0

    .line 5
    iput-wide v1, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->persistentId:J

    const/4 v3, 0x0

    .line 6
    iput v3, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->type:I

    .line 7
    iput-object v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->title:Ljava/lang/String;

    const/4 v4, 0x3

    .line 8
    iput v4, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->playbackEndpointType:I

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->downloadParams:Ljava/lang/String;

    .line 10
    iput-object v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->albumId:Ljava/lang/String;

    .line 11
    iput-object v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->albumTitle:Ljava/lang/String;

    .line 12
    iput-object v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->artistId:Ljava/lang/String;

    .line 13
    iput-object v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->artistName:Ljava/lang/String;

    .line 14
    iput-object v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->albumArtistName:Ljava/lang/String;

    .line 15
    iput-object v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->url:Ljava/lang/String;

    .line 16
    iput-object v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->artworkUrl:Ljava/lang/String;

    .line 17
    iput-object v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->assetUrl:Ljava/lang/String;

    .line 18
    iput-object v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->genreName:Ljava/lang/String;

    .line 19
    iput-object v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->composerName:Ljava/lang/String;

    .line 20
    iput-boolean v3, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->available:Z

    const-wide/16 v4, -0x1

    .line 21
    iput-wide v4, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->duration:J

    .line 22
    iput-boolean v3, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->isVocalAttenuationAllowed:Z

    .line 23
    iput-object v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->releaseDate:Ljava/util/Date;

    .line 24
    iput v3, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->albumTrackNumber:I

    .line 25
    iput v3, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->albumTrackCount:I

    .line 26
    iput v3, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->albumDiscNumber:I

    .line 27
    iput v3, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->albumDiscCount:I

    const/16 v4, 0x64

    .line 28
    iput v4, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->explicitContentRating:I

    .line 29
    iput-boolean v3, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->lyricsAvailable:Z

    .line 30
    iput-boolean v3, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->shouldBookmarkPlayPosition:Z

    const/4 v4, -0x1

    .line 31
    iput v4, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->artworkBgColor:I

    .line 32
    iput-boolean v3, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->shouldShowComposerAsArtist:Z

    .line 33
    iput-boolean v3, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->isFromContinuousPlayback:Z

    .line 34
    iput v3, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->audioTraits:I

    .line 35
    iput-object v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->attribution:Ljava/lang/String;

    .line 36
    iput-object v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->playbackQueryParams:Ljava/lang/String;

    .line 37
    iput-object v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->cloudLibraryUniversalId:Ljava/lang/String;

    .line 38
    iput-object v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->subscriptionStoreId:Ljava/lang/String;

    .line 39
    iput-wide v1, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->reportingAdamId:J

    .line 40
    iput-object v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->playlistId:Ljava/lang/String;

    .line 41
    iput-object v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->artworkJoeColors:[Ljava/lang/String;

    .line 42
    iput-object v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->radioStationId:Ljava/lang/String;

    return-void
.end method

.method private constructor <init>(Landroid/os/Parcel;)V
    .locals 5

    .line 43
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 44
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->editorialVideos:Ljava/util/Map;

    .line 45
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->id:Ljava/lang/String;

    .line 46
    invoke-virtual {p1}, Landroid/os/Parcel;->readLong()J

    move-result-wide v0

    iput-wide v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->persistentId:J

    .line 47
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v0

    iput v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->type:I

    .line 48
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->title:Ljava/lang/String;

    .line 49
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v0

    iput v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->playbackEndpointType:I

    .line 50
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->downloadParams:Ljava/lang/String;

    .line 51
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->albumId:Ljava/lang/String;

    .line 52
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->albumTitle:Ljava/lang/String;

    .line 53
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->artistId:Ljava/lang/String;

    .line 54
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->artistName:Ljava/lang/String;

    .line 55
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->albumArtistName:Ljava/lang/String;

    .line 56
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->url:Ljava/lang/String;

    .line 57
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->artworkUrl:Ljava/lang/String;

    .line 58
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->assetUrl:Ljava/lang/String;

    .line 59
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->genreName:Ljava/lang/String;

    .line 60
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->composerName:Ljava/lang/String;

    .line 61
    invoke-virtual {p1}, Landroid/os/Parcel;->readByte()B

    move-result v0

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-ne v0, v2, :cond_0

    move v0, v2

    goto :goto_0

    :cond_0
    move v0, v1

    :goto_0
    iput-boolean v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->available:Z

    .line 62
    invoke-virtual {p1}, Landroid/os/Parcel;->readLong()J

    move-result-wide v3

    iput-wide v3, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->duration:J

    .line 63
    invoke-virtual {p1}, Landroid/os/Parcel;->readByte()B

    move-result v0

    if-ne v0, v2, :cond_1

    move v0, v2

    goto :goto_1

    :cond_1
    move v0, v1

    :goto_1
    iput-boolean v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->isVocalAttenuationAllowed:Z

    .line 64
    invoke-virtual {p1}, Landroid/os/Parcel;->readSerializable()Ljava/io/Serializable;

    move-result-object v0

    check-cast v0, Ljava/util/Date;

    iput-object v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->releaseDate:Ljava/util/Date;

    .line 65
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v0

    iput v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->albumTrackNumber:I

    .line 66
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v0

    iput v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->albumTrackCount:I

    .line 67
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v0

    iput v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->albumDiscNumber:I

    .line 68
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v0

    iput v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->albumDiscCount:I

    .line 69
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v0

    iput v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->explicitContentRating:I

    .line 70
    invoke-virtual {p1}, Landroid/os/Parcel;->readByte()B

    move-result v0

    if-ne v0, v2, :cond_2

    move v0, v2

    goto :goto_2

    :cond_2
    move v0, v1

    :goto_2
    iput-boolean v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->lyricsAvailable:Z

    .line 71
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v0

    if-ne v0, v2, :cond_3

    move v0, v2

    goto :goto_3

    :cond_3
    move v0, v1

    :goto_3
    iput-boolean v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->shouldBookmarkPlayPosition:Z

    .line 72
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v0

    iput v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->artworkBgColor:I

    .line 73
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v0

    if-ne v0, v2, :cond_4

    move v0, v2

    goto :goto_4

    :cond_4
    move v0, v1

    :goto_4
    iput-boolean v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->shouldShowComposerAsArtist:Z

    .line 74
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v0

    if-ne v0, v2, :cond_5

    move v1, v2

    :cond_5
    iput-boolean v1, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->isFromContinuousPlayback:Z

    .line 75
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v0

    iput v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->audioTraits:I

    .line 76
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->assetsRootDir:Ljava/lang/String;

    .line 77
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->attribution:Ljava/lang/String;

    .line 78
    iget-object v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->editorialVideos:Ljava/util/Map;

    const-class v1, Lcom/apple/android/music/playback/model/StoreMediaItem;

    invoke-virtual {v1}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v1

    invoke-virtual {p1, v0, v1}, Landroid/os/Parcel;->readMap(Ljava/util/Map;Ljava/lang/ClassLoader;)V

    .line 79
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->playbackQueryParams:Ljava/lang/String;

    .line 80
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->cloudLibraryUniversalId:Ljava/lang/String;

    .line 81
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->subscriptionStoreId:Ljava/lang/String;

    .line 82
    invoke-virtual {p1}, Landroid/os/Parcel;->readLong()J

    move-result-wide v0

    iput-wide v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->reportingAdamId:J

    .line 83
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->playlistId:Ljava/lang/String;

    .line 84
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_6

    .line 85
    invoke-static {v0}, Lcom/apple/android/music/playback/util/SerializationUtils;->deserializeArtworkJoeColors(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->artworkJoeColors:[Ljava/lang/String;

    .line 86
    :cond_6
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->radioStationId:Ljava/lang/String;

    return-void
.end method

.method public synthetic constructor <init>(Landroid/os/Parcel;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/model/StoreMediaItem;-><init>(Landroid/os/Parcel;)V

    return-void
.end method

.method private getAssetRootDir()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->assetUrl:Ljava/lang/String;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-nez p0, :cond_0

    .line 5
    .line 6
    return-object v0

    .line 7
    :cond_0
    invoke-static {p0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-static {p0}, Lcom/apple/android/music/playback/util/PlaybackUtil;->isFileUri(Landroid/net/Uri;)Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-nez v1, :cond_1

    .line 16
    .line 17
    return-object v0

    .line 18
    :cond_1
    invoke-virtual {p0}, Landroid/net/Uri;->getPath()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    if-nez p0, :cond_2

    .line 23
    .line 24
    return-object v0

    .line 25
    :cond_2
    new-instance v0, Ljava/io/File;

    .line 26
    .line 27
    invoke-direct {v0, p0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0}, Ljava/io/File;->getParent()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    return-object p0
.end method

.method private getHlsAssetDir(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    invoke-static {p1}, LG3/f;->c(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    sget-object v0, Ljava/io/File;->separator:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 8
    .line 9
    .line 10
    const-string v1, "HLS"

    .line 11
    .line 12
    invoke-virtual {v1}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    iget-object p0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->id:Ljava/lang/String;

    .line 23
    .line 24
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    return-object p0
.end method


# virtual methods
.method public addAssetForFlavor(Ljava/lang/String;Lcom/apple/android/music/playback/model/MediaItemAsset;)V
    .locals 0

    .line 1
    return-void
.end method

.method public assetsRootDir()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->assetsRootDir:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public containerCollaboratorStatus()I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public describeContents()I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public getAlbumArtistName()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->albumArtistName:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getAlbumDiscCount()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->albumDiscCount:I

    .line 2
    .line 3
    return p0
.end method

.method public getAlbumDiscNumber()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->albumDiscNumber:I

    .line 2
    .line 3
    return p0
.end method

.method public getAlbumSubscriptionStoreId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->albumId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getAlbumTitle()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->albumTitle:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getAlbumTrackCount()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->albumTrackCount:I

    .line 2
    .line 3
    return p0
.end method

.method public getAlbumTrackNumber()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->albumTrackNumber:I

    .line 2
    .line 3
    return p0
.end method

.method public getArtistName()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->artistName:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getArtistSubscriptionStoreId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->artistId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getArtworkBackgroundColor()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->artworkBgColor:I

    .line 2
    .line 3
    return p0
.end method

.method public getArtworkJoeColors()[Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->artworkJoeColors:[Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getArtworkUrl()Ljava/lang/String;
    .locals 1

    const/16 v0, 0x200

    .line 1
    invoke-virtual {p0, v0, v0}, Lcom/apple/android/music/playback/model/StoreMediaItem;->getArtworkUrl(II)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public getArtworkUrl(II)Ljava/lang/String;
    .locals 1

    .line 2
    iget-object p0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->artworkUrl:Ljava/lang/String;

    if-nez p0, :cond_0

    const/4 p0, 0x0

    return-object p0

    .line 3
    :cond_0
    const-string v0, "bb"

    invoke-static {p0, p1, p2, v0}, Lcom/apple/android/music/playback/util/MetadataUtil;->replaceArtworkUrlDimensions(Ljava/lang/String;IILjava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public getAssetUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->assetUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getAssetUrlForPreferredFlavor([Ljava/lang/String;)Landroid/util/Pair;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Ljava/lang/String;",
            ")",
            "Landroid/util/Pair<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Landroid/util/Pair;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->assetUrl:Ljava/lang/String;

    .line 4
    .line 5
    array-length v1, p1

    .line 6
    if-lez v1, :cond_0

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    aget-object p1, p1, v1

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p1, 0x0

    .line 13
    :goto_0
    invoke-direct {v0, p0, p1}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    return-object v0
.end method

.method public getAttribution()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->attribution:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getAudioTraits()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->audioTraits:I

    .line 2
    .line 3
    return p0
.end method

.method public getCloudLibraryUniversalId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->cloudLibraryUniversalId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getCollectionPersistentId()J
    .locals 2

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    return-wide v0
.end method

.method public getComposerName()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->composerName:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getCustomLyrics()Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public getDownloadMediaAssetType()I
    .locals 4

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/playback/model/StoreMediaItem;->getAssetRootDir()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    return v1

    .line 9
    :cond_0
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/model/StoreMediaItem;->getHlsAssetDir(Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    sget-object v2, Lcom/apple/android/music/playback/util/HlsDownloadInfo;->Companion:Lcom/apple/android/music/playback/util/HlsDownloadInfo$Companion;

    .line 14
    .line 15
    new-instance v3, Ljava/io/File;

    .line 16
    .line 17
    invoke-direct {v3, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v2, v3}, Lcom/apple/android/music/playback/util/HlsDownloadInfo$Companion;->deserializing(Ljava/io/File;)Lcom/apple/android/music/playback/util/HlsDownloadInfo;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {v0}, Lcom/apple/android/music/playback/util/HlsDownloadInfo;->isValid()Z

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    invoke-virtual {v0}, Lcom/apple/android/music/playback/util/HlsDownloadInfo;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    if-nez v2, :cond_2

    .line 32
    .line 33
    iget-object p0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->assetUrl:Ljava/lang/String;

    .line 34
    .line 35
    invoke-static {p0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    invoke-static {p0}, Lcom/apple/android/music/playback/util/PlaybackUtil;->isFileUri(Landroid/net/Uri;)Z

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-eqz v0, :cond_1

    .line 44
    .line 45
    invoke-virtual {p0}, Landroid/net/Uri;->getPath()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    if-eqz p0, :cond_1

    .line 50
    .line 51
    new-instance v0, Ljava/io/File;

    .line 52
    .line 53
    invoke-direct {v0, p0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 57
    .line 58
    .line 59
    move-result p0

    .line 60
    if-eqz p0, :cond_1

    .line 61
    .line 62
    const/4 p0, 0x1

    .line 63
    return p0

    .line 64
    :cond_1
    return v1

    .line 65
    :cond_2
    const/4 p0, 0x2

    .line 66
    return p0
.end method

.method public getDownloadMediaAssetUrl()Ljava/lang/String;
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/playback/model/StoreMediaItem;->getDownloadMediaAssetType()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    return-object v1

    .line 9
    :cond_0
    invoke-direct {p0}, Lcom/apple/android/music/playback/model/StoreMediaItem;->getAssetRootDir()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    if-eqz v2, :cond_1

    .line 14
    .line 15
    const/4 v3, 0x2

    .line 16
    if-ne v0, v3, :cond_1

    .line 17
    .line 18
    invoke-direct {p0, v2}, Lcom/apple/android/music/playback/model/StoreMediaItem;->getHlsAssetDir(Ljava/lang/String;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    sget-object v0, Lcom/apple/android/music/playback/util/HlsDownloadInfo;->Companion:Lcom/apple/android/music/playback/util/HlsDownloadInfo$Companion;

    .line 23
    .line 24
    new-instance v2, Ljava/io/File;

    .line 25
    .line 26
    invoke-direct {v2, p0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, v2}, Lcom/apple/android/music/playback/util/HlsDownloadInfo$Companion;->deserializing(Ljava/io/File;)Lcom/apple/android/music/playback/util/HlsDownloadInfo;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v0}, Lcom/apple/android/music/playback/util/HlsDownloadInfo;->isValid()Z

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0}, Lcom/apple/android/music/playback/util/HlsDownloadInfo;->isValid()Z

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    if-eqz v2, :cond_2

    .line 41
    .line 42
    invoke-virtual {v0}, Lcom/apple/android/music/playback/util/HlsDownloadInfo;->getMasterManifest()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    new-instance v1, Ljava/io/File;

    .line 47
    .line 48
    invoke-direct {v1, p0, v0}, Ljava/io/File;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    invoke-static {v1}, Landroid/net/Uri;->fromFile(Ljava/io/File;)Landroid/net/Uri;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    invoke-virtual {p0}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    goto :goto_0

    .line 60
    :cond_1
    const/4 v2, 0x1

    .line 61
    if-ne v0, v2, :cond_2

    .line 62
    .line 63
    iget-object p0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->assetUrl:Ljava/lang/String;

    .line 64
    .line 65
    invoke-static {p0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    invoke-virtual {p0}, Landroid/net/Uri;->getPath()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    if-eqz p0, :cond_2

    .line 74
    .line 75
    new-instance v0, Ljava/io/File;

    .line 76
    .line 77
    invoke-direct {v0, p0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    invoke-static {v0}, Landroid/net/Uri;->fromFile(Ljava/io/File;)Landroid/net/Uri;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    invoke-virtual {p0}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    :cond_2
    :goto_0
    return-object v1
.end method

.method public getDownloadMediaAssetVariant()I
    .locals 0

    .line 1
    const/4 p0, -0x1

    .line 2
    return p0
.end method

.method public getDuration()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->duration:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getEditorialVideos()Ljava/util/Map;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->editorialVideos:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public getExplicitContentRating()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->explicitContentRating:I

    .line 2
    .line 3
    return p0
.end method

.method public getGenreName()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->genreName:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getLikeState()I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public getPersistentId()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->persistentId:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getPlaybackEndpointParams()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->downloadParams:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getPlaybackEndpointType()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->playbackEndpointType:I

    .line 2
    .line 3
    return p0
.end method

.method public getPlaybackQueryParams()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->playbackQueryParams:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getPlaybackSource()Ljava/lang/String;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/playback/model/StoreMediaItem;->getDownloadMediaAssetType()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const-string p0, "downloaded"

    .line 8
    .line 9
    return-object p0

    .line 10
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/playback/model/StoreMediaItem;->getAssetUrl()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    const-string v1, "file:"

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    invoke-virtual {p0}, Lcom/apple/android/music/playback/model/StoreMediaItem;->isCacheable()Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    const-string p0, "cached"

    .line 31
    .line 32
    return-object p0

    .line 33
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/playback/model/StoreMediaItem;->isCacheable()Z

    .line 34
    .line 35
    .line 36
    move-result p0

    .line 37
    if-eqz p0, :cond_2

    .line 38
    .line 39
    const-string p0, "progressive-download"

    .line 40
    .line 41
    return-object p0

    .line 42
    :cond_2
    const-string p0, "url-streaming"

    .line 43
    .line 44
    return-object p0
.end method

.method public getPlaybackStoreId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->id:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getPlaylistItemPersistentId()J
    .locals 2

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    return-wide v0
.end method

.method public getPlaylistSubscriptionStoreId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->playlistId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getRadioLikeState()I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public getRadioStationId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->radioStationId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getReleaseDate()Ljava/util/Date;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->releaseDate:Ljava/util/Date;

    .line 2
    .line 3
    return-object p0
.end method

.method public getReportingAdamId()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->reportingAdamId:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getSocialProfile()Lcom/apple/android/music/model/SocialProfile;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->socialProfile:Lcom/apple/android/music/model/SocialProfile;

    .line 2
    .line 3
    return-object p0
.end method

.method public getStationProviderName()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->stationProviderName:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getStreamType()Lcom/apple/android/music/playback/model/PlayerRadioMediaItem$StreamType;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/android/music/playback/model/PlayerRadioMediaItem$StreamType;->Other:Lcom/apple/android/music/playback/model/PlayerRadioMediaItem$StreamType;

    .line 2
    .line 3
    return-object p0
.end method

.method public getSubscriptionStoreId()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->subscriptionStoreId:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->subscriptionStoreId:Ljava/lang/String;

    .line 13
    .line 14
    return-object p0

    .line 15
    :cond_1
    :goto_0
    iget-object p0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->id:Ljava/lang/String;

    .line 16
    .line 17
    return-object p0
.end method

.method public getTitle()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->title:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getType()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->type:I

    .line 2
    .line 3
    return p0
.end method

.method public getUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->url:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public hasCustomLyrics()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public hasDynamicMetadata()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public hasLyricsAvailable()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->lyricsAvailable:Z

    .line 2
    .line 3
    return p0
.end method

.method public inLibrary()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public isCacheable()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->type:I

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    if-ne p0, v0, :cond_0

    .line 5
    .line 6
    return v0

    .line 7
    :cond_0
    const/4 p0, 0x0

    .line 8
    return p0
.end method

.method public isDownloadedAsset()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public isExplicitContent()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->explicitContentRating:I

    .line 2
    .line 3
    const/16 v0, 0x1f4

    .line 4
    .line 5
    if-lt p0, v0, :cond_0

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

.method public isFromCollaborativeContainer()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public isFromContinuousPlayback()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->isFromContinuousPlayback:Z

    .line 2
    .line 3
    return p0
.end method

.method public isLiveRadio()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public isMediaKindVideo()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public isPlayableContent()Z
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->type:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    const/4 p0, 0x0

    .line 7
    return p0

    .line 8
    :pswitch_0
    const/4 p0, 0x1

    .line 9
    return p0

    .line 10
    :pswitch_1
    iget-boolean p0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->available:Z

    .line 11
    .line 12
    return p0

    .line 13
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public isRadioEpisode()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public isVocalAttenuationAllowed()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->isVocalAttenuationAllowed:Z

    .line 2
    .line 3
    return p0
.end method

.method public reactionCount()J
    .locals 2

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    return-wide v0
.end method

.method public readExternal(Ljava/io/ObjectInput;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Ljava/lang/ClassNotFoundException;
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Ljava/io/ObjectInput;->readObject()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Ljava/lang/String;

    .line 6
    .line 7
    iput-object v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->id:Ljava/lang/String;

    .line 8
    .line 9
    invoke-interface {p1}, Ljava/io/DataInput;->readLong()J

    .line 10
    .line 11
    .line 12
    move-result-wide v0

    .line 13
    iput-wide v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->persistentId:J

    .line 14
    .line 15
    invoke-interface {p1}, Ljava/io/DataInput;->readInt()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    iput v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->type:I

    .line 20
    .line 21
    invoke-interface {p1}, Ljava/io/ObjectInput;->readObject()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Ljava/lang/String;

    .line 26
    .line 27
    iput-object v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->title:Ljava/lang/String;

    .line 28
    .line 29
    invoke-interface {p1}, Ljava/io/DataInput;->readInt()I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    iput v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->playbackEndpointType:I

    .line 34
    .line 35
    invoke-interface {p1}, Ljava/io/ObjectInput;->readObject()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    check-cast v0, Ljava/lang/String;

    .line 40
    .line 41
    iput-object v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->downloadParams:Ljava/lang/String;

    .line 42
    .line 43
    invoke-interface {p1}, Ljava/io/ObjectInput;->readObject()Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    check-cast v0, Ljava/lang/String;

    .line 48
    .line 49
    iput-object v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->albumId:Ljava/lang/String;

    .line 50
    .line 51
    invoke-interface {p1}, Ljava/io/ObjectInput;->readObject()Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    check-cast v0, Ljava/lang/String;

    .line 56
    .line 57
    iput-object v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->albumTitle:Ljava/lang/String;

    .line 58
    .line 59
    invoke-interface {p1}, Ljava/io/ObjectInput;->readObject()Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    check-cast v0, Ljava/lang/String;

    .line 64
    .line 65
    iput-object v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->artistId:Ljava/lang/String;

    .line 66
    .line 67
    invoke-interface {p1}, Ljava/io/ObjectInput;->readObject()Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    check-cast v0, Ljava/lang/String;

    .line 72
    .line 73
    iput-object v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->artistName:Ljava/lang/String;

    .line 74
    .line 75
    invoke-interface {p1}, Ljava/io/ObjectInput;->readObject()Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    check-cast v0, Ljava/lang/String;

    .line 80
    .line 81
    iput-object v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->albumArtistName:Ljava/lang/String;

    .line 82
    .line 83
    invoke-interface {p1}, Ljava/io/ObjectInput;->readObject()Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    check-cast v0, Ljava/lang/String;

    .line 88
    .line 89
    iput-object v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->url:Ljava/lang/String;

    .line 90
    .line 91
    invoke-interface {p1}, Ljava/io/ObjectInput;->readObject()Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    check-cast v0, Ljava/lang/String;

    .line 96
    .line 97
    iput-object v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->artworkUrl:Ljava/lang/String;

    .line 98
    .line 99
    invoke-interface {p1}, Ljava/io/ObjectInput;->readObject()Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    check-cast v0, Ljava/lang/String;

    .line 104
    .line 105
    iput-object v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->assetUrl:Ljava/lang/String;

    .line 106
    .line 107
    invoke-interface {p1}, Ljava/io/ObjectInput;->readObject()Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    check-cast v0, Ljava/lang/String;

    .line 112
    .line 113
    iput-object v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->genreName:Ljava/lang/String;

    .line 114
    .line 115
    invoke-interface {p1}, Ljava/io/ObjectInput;->readObject()Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    check-cast v0, Ljava/lang/String;

    .line 120
    .line 121
    iput-object v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->composerName:Ljava/lang/String;

    .line 122
    .line 123
    invoke-interface {p1}, Ljava/io/DataInput;->readBoolean()Z

    .line 124
    .line 125
    .line 126
    move-result v0

    .line 127
    iput-boolean v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->available:Z

    .line 128
    .line 129
    invoke-interface {p1}, Ljava/io/DataInput;->readLong()J

    .line 130
    .line 131
    .line 132
    move-result-wide v0

    .line 133
    iput-wide v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->duration:J

    .line 134
    .line 135
    invoke-interface {p1}, Ljava/io/DataInput;->readBoolean()Z

    .line 136
    .line 137
    .line 138
    move-result v0

    .line 139
    iput-boolean v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->isVocalAttenuationAllowed:Z

    .line 140
    .line 141
    invoke-interface {p1}, Ljava/io/ObjectInput;->readObject()Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    check-cast v0, Ljava/util/Date;

    .line 146
    .line 147
    iput-object v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->releaseDate:Ljava/util/Date;

    .line 148
    .line 149
    invoke-interface {p1}, Ljava/io/DataInput;->readInt()I

    .line 150
    .line 151
    .line 152
    move-result v0

    .line 153
    iput v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->albumTrackNumber:I

    .line 154
    .line 155
    invoke-interface {p1}, Ljava/io/DataInput;->readInt()I

    .line 156
    .line 157
    .line 158
    move-result v0

    .line 159
    iput v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->albumTrackCount:I

    .line 160
    .line 161
    invoke-interface {p1}, Ljava/io/DataInput;->readInt()I

    .line 162
    .line 163
    .line 164
    move-result v0

    .line 165
    iput v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->albumDiscNumber:I

    .line 166
    .line 167
    invoke-interface {p1}, Ljava/io/DataInput;->readInt()I

    .line 168
    .line 169
    .line 170
    move-result v0

    .line 171
    iput v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->albumDiscCount:I

    .line 172
    .line 173
    invoke-interface {p1}, Ljava/io/DataInput;->readInt()I

    .line 174
    .line 175
    .line 176
    move-result v0

    .line 177
    iput v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->explicitContentRating:I

    .line 178
    .line 179
    invoke-interface {p1}, Ljava/io/DataInput;->readBoolean()Z

    .line 180
    .line 181
    .line 182
    move-result v0

    .line 183
    iput-boolean v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->lyricsAvailable:Z

    .line 184
    .line 185
    invoke-interface {p1}, Ljava/io/DataInput;->readBoolean()Z

    .line 186
    .line 187
    .line 188
    move-result v0

    .line 189
    iput-boolean v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->shouldBookmarkPlayPosition:Z

    .line 190
    .line 191
    invoke-interface {p1}, Ljava/io/DataInput;->readInt()I

    .line 192
    .line 193
    .line 194
    move-result v0

    .line 195
    iput v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->artworkBgColor:I

    .line 196
    .line 197
    invoke-interface {p1}, Ljava/io/DataInput;->readBoolean()Z

    .line 198
    .line 199
    .line 200
    move-result v0

    .line 201
    iput-boolean v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->shouldShowComposerAsArtist:Z

    .line 202
    .line 203
    invoke-interface {p1}, Ljava/io/DataInput;->readBoolean()Z

    .line 204
    .line 205
    .line 206
    move-result v0

    .line 207
    iput-boolean v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->isFromContinuousPlayback:Z

    .line 208
    .line 209
    invoke-interface {p1}, Ljava/io/DataInput;->readInt()I

    .line 210
    .line 211
    .line 212
    move-result v0

    .line 213
    iput v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->audioTraits:I

    .line 214
    .line 215
    invoke-interface {p1}, Ljava/io/ObjectInput;->readObject()Ljava/lang/Object;

    .line 216
    .line 217
    .line 218
    move-result-object v0

    .line 219
    check-cast v0, Ljava/lang/String;

    .line 220
    .line 221
    iput-object v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->assetsRootDir:Ljava/lang/String;

    .line 222
    .line 223
    invoke-interface {p1}, Ljava/io/ObjectInput;->readObject()Ljava/lang/Object;

    .line 224
    .line 225
    .line 226
    move-result-object v0

    .line 227
    check-cast v0, Ljava/lang/String;

    .line 228
    .line 229
    iput-object v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->attribution:Ljava/lang/String;

    .line 230
    .line 231
    invoke-interface {p1}, Ljava/io/ObjectInput;->readObject()Ljava/lang/Object;

    .line 232
    .line 233
    .line 234
    move-result-object v0

    .line 235
    check-cast v0, Ljava/util/Map;

    .line 236
    .line 237
    iput-object v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->editorialVideos:Ljava/util/Map;

    .line 238
    .line 239
    invoke-interface {p1}, Ljava/io/ObjectInput;->readObject()Ljava/lang/Object;

    .line 240
    .line 241
    .line 242
    move-result-object v0

    .line 243
    check-cast v0, Ljava/lang/String;

    .line 244
    .line 245
    iput-object v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->playbackQueryParams:Ljava/lang/String;

    .line 246
    .line 247
    invoke-interface {p1}, Ljava/io/ObjectInput;->readObject()Ljava/lang/Object;

    .line 248
    .line 249
    .line 250
    move-result-object v0

    .line 251
    check-cast v0, Ljava/lang/String;

    .line 252
    .line 253
    iput-object v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->cloudLibraryUniversalId:Ljava/lang/String;

    .line 254
    .line 255
    invoke-interface {p1}, Ljava/io/ObjectInput;->readObject()Ljava/lang/Object;

    .line 256
    .line 257
    .line 258
    move-result-object v0

    .line 259
    check-cast v0, Ljava/lang/String;

    .line 260
    .line 261
    iput-object v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->subscriptionStoreId:Ljava/lang/String;

    .line 262
    .line 263
    invoke-interface {p1}, Ljava/io/DataInput;->readLong()J

    .line 264
    .line 265
    .line 266
    move-result-wide v0

    .line 267
    iput-wide v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->reportingAdamId:J

    .line 268
    .line 269
    invoke-interface {p1}, Ljava/io/ObjectInput;->readObject()Ljava/lang/Object;

    .line 270
    .line 271
    .line 272
    move-result-object v0

    .line 273
    check-cast v0, Ljava/lang/String;

    .line 274
    .line 275
    iput-object v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->playlistId:Ljava/lang/String;

    .line 276
    .line 277
    invoke-interface {p1}, Ljava/io/ObjectInput;->readObject()Ljava/lang/Object;

    .line 278
    .line 279
    .line 280
    move-result-object v0

    .line 281
    check-cast v0, [Ljava/lang/String;

    .line 282
    .line 283
    iput-object v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->artworkJoeColors:[Ljava/lang/String;

    .line 284
    .line 285
    invoke-interface {p1}, Ljava/io/ObjectInput;->readObject()Ljava/lang/Object;

    .line 286
    .line 287
    .line 288
    move-result-object p1

    .line 289
    check-cast p1, Ljava/lang/String;

    .line 290
    .line 291
    iput-object p1, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->radioStationId:Ljava/lang/String;

    .line 292
    .line 293
    return-void
.end method

.method public setIsFromContinuousPlayback(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->isFromContinuousPlayback:Z

    .line 2
    .line 3
    return-void
.end method

.method public setStationProviderName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->stationProviderName:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public shouldBookmarkPlayPosition()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->shouldBookmarkPlayPosition:Z

    .line 2
    .line 3
    return p0
.end method

.method public shouldShowComposerAsArtist()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->attribution:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    iput-boolean v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->shouldShowComposerAsArtist:Z

    .line 13
    .line 14
    :cond_0
    iget-boolean p0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->shouldShowComposerAsArtist:Z

    .line 15
    .line 16
    return p0
.end method

.method public writeExternal(Ljava/io/ObjectOutput;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->id:Ljava/lang/String;

    .line 2
    .line 3
    invoke-interface {p1, v0}, Ljava/io/ObjectOutput;->writeObject(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-wide v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->persistentId:J

    .line 7
    .line 8
    invoke-interface {p1, v0, v1}, Ljava/io/DataOutput;->writeLong(J)V

    .line 9
    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->type:I

    .line 12
    .line 13
    invoke-interface {p1, v0}, Ljava/io/DataOutput;->writeInt(I)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->title:Ljava/lang/String;

    .line 17
    .line 18
    invoke-interface {p1, v0}, Ljava/io/ObjectOutput;->writeObject(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    iget v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->playbackEndpointType:I

    .line 22
    .line 23
    invoke-interface {p1, v0}, Ljava/io/DataOutput;->writeInt(I)V

    .line 24
    .line 25
    .line 26
    iget-object v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->downloadParams:Ljava/lang/String;

    .line 27
    .line 28
    invoke-interface {p1, v0}, Ljava/io/ObjectOutput;->writeObject(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    iget-object v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->albumId:Ljava/lang/String;

    .line 32
    .line 33
    invoke-interface {p1, v0}, Ljava/io/ObjectOutput;->writeObject(Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    iget-object v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->albumTitle:Ljava/lang/String;

    .line 37
    .line 38
    invoke-interface {p1, v0}, Ljava/io/ObjectOutput;->writeObject(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    iget-object v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->artistId:Ljava/lang/String;

    .line 42
    .line 43
    invoke-interface {p1, v0}, Ljava/io/ObjectOutput;->writeObject(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    iget-object v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->artistName:Ljava/lang/String;

    .line 47
    .line 48
    invoke-interface {p1, v0}, Ljava/io/ObjectOutput;->writeObject(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    iget-object v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->albumArtistName:Ljava/lang/String;

    .line 52
    .line 53
    invoke-interface {p1, v0}, Ljava/io/ObjectOutput;->writeObject(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    iget-object v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->url:Ljava/lang/String;

    .line 57
    .line 58
    invoke-interface {p1, v0}, Ljava/io/ObjectOutput;->writeObject(Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    iget-object v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->artworkUrl:Ljava/lang/String;

    .line 62
    .line 63
    invoke-interface {p1, v0}, Ljava/io/ObjectOutput;->writeObject(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    iget-object v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->assetUrl:Ljava/lang/String;

    .line 67
    .line 68
    invoke-interface {p1, v0}, Ljava/io/ObjectOutput;->writeObject(Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    iget-object v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->genreName:Ljava/lang/String;

    .line 72
    .line 73
    invoke-interface {p1, v0}, Ljava/io/ObjectOutput;->writeObject(Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    iget-object v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->composerName:Ljava/lang/String;

    .line 77
    .line 78
    invoke-interface {p1, v0}, Ljava/io/ObjectOutput;->writeObject(Ljava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    iget-boolean v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->available:Z

    .line 82
    .line 83
    invoke-interface {p1, v0}, Ljava/io/DataOutput;->writeBoolean(Z)V

    .line 84
    .line 85
    .line 86
    iget-wide v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->duration:J

    .line 87
    .line 88
    invoke-interface {p1, v0, v1}, Ljava/io/DataOutput;->writeLong(J)V

    .line 89
    .line 90
    .line 91
    iget-boolean v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->isVocalAttenuationAllowed:Z

    .line 92
    .line 93
    invoke-interface {p1, v0}, Ljava/io/DataOutput;->writeBoolean(Z)V

    .line 94
    .line 95
    .line 96
    iget-object v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->releaseDate:Ljava/util/Date;

    .line 97
    .line 98
    invoke-interface {p1, v0}, Ljava/io/ObjectOutput;->writeObject(Ljava/lang/Object;)V

    .line 99
    .line 100
    .line 101
    iget v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->albumTrackNumber:I

    .line 102
    .line 103
    invoke-interface {p1, v0}, Ljava/io/DataOutput;->writeInt(I)V

    .line 104
    .line 105
    .line 106
    iget v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->albumTrackCount:I

    .line 107
    .line 108
    invoke-interface {p1, v0}, Ljava/io/DataOutput;->writeInt(I)V

    .line 109
    .line 110
    .line 111
    iget v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->albumDiscNumber:I

    .line 112
    .line 113
    invoke-interface {p1, v0}, Ljava/io/DataOutput;->writeInt(I)V

    .line 114
    .line 115
    .line 116
    iget v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->albumDiscCount:I

    .line 117
    .line 118
    invoke-interface {p1, v0}, Ljava/io/DataOutput;->writeInt(I)V

    .line 119
    .line 120
    .line 121
    iget v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->explicitContentRating:I

    .line 122
    .line 123
    invoke-interface {p1, v0}, Ljava/io/DataOutput;->writeInt(I)V

    .line 124
    .line 125
    .line 126
    iget-boolean v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->lyricsAvailable:Z

    .line 127
    .line 128
    invoke-interface {p1, v0}, Ljava/io/DataOutput;->writeBoolean(Z)V

    .line 129
    .line 130
    .line 131
    iget-boolean v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->shouldBookmarkPlayPosition:Z

    .line 132
    .line 133
    invoke-interface {p1, v0}, Ljava/io/DataOutput;->writeBoolean(Z)V

    .line 134
    .line 135
    .line 136
    iget v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->artworkBgColor:I

    .line 137
    .line 138
    invoke-interface {p1, v0}, Ljava/io/DataOutput;->writeInt(I)V

    .line 139
    .line 140
    .line 141
    iget-boolean v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->shouldShowComposerAsArtist:Z

    .line 142
    .line 143
    invoke-interface {p1, v0}, Ljava/io/DataOutput;->writeBoolean(Z)V

    .line 144
    .line 145
    .line 146
    iget-boolean v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->isFromContinuousPlayback:Z

    .line 147
    .line 148
    invoke-interface {p1, v0}, Ljava/io/DataOutput;->writeBoolean(Z)V

    .line 149
    .line 150
    .line 151
    iget v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->audioTraits:I

    .line 152
    .line 153
    invoke-interface {p1, v0}, Ljava/io/DataOutput;->writeInt(I)V

    .line 154
    .line 155
    .line 156
    iget-object v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->assetsRootDir:Ljava/lang/String;

    .line 157
    .line 158
    invoke-interface {p1, v0}, Ljava/io/ObjectOutput;->writeObject(Ljava/lang/Object;)V

    .line 159
    .line 160
    .line 161
    iget-object v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->attribution:Ljava/lang/String;

    .line 162
    .line 163
    invoke-interface {p1, v0}, Ljava/io/ObjectOutput;->writeObject(Ljava/lang/Object;)V

    .line 164
    .line 165
    .line 166
    iget-object v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->editorialVideos:Ljava/util/Map;

    .line 167
    .line 168
    invoke-interface {p1, v0}, Ljava/io/ObjectOutput;->writeObject(Ljava/lang/Object;)V

    .line 169
    .line 170
    .line 171
    iget-object v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->playbackQueryParams:Ljava/lang/String;

    .line 172
    .line 173
    invoke-interface {p1, v0}, Ljava/io/ObjectOutput;->writeObject(Ljava/lang/Object;)V

    .line 174
    .line 175
    .line 176
    iget-object v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->cloudLibraryUniversalId:Ljava/lang/String;

    .line 177
    .line 178
    invoke-interface {p1, v0}, Ljava/io/ObjectOutput;->writeObject(Ljava/lang/Object;)V

    .line 179
    .line 180
    .line 181
    iget-object v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->subscriptionStoreId:Ljava/lang/String;

    .line 182
    .line 183
    invoke-interface {p1, v0}, Ljava/io/ObjectOutput;->writeObject(Ljava/lang/Object;)V

    .line 184
    .line 185
    .line 186
    iget-wide v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->reportingAdamId:J

    .line 187
    .line 188
    invoke-interface {p1, v0, v1}, Ljava/io/DataOutput;->writeLong(J)V

    .line 189
    .line 190
    .line 191
    iget-object v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->playlistId:Ljava/lang/String;

    .line 192
    .line 193
    invoke-interface {p1, v0}, Ljava/io/ObjectOutput;->writeObject(Ljava/lang/Object;)V

    .line 194
    .line 195
    .line 196
    iget-object v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->artworkJoeColors:[Ljava/lang/String;

    .line 197
    .line 198
    invoke-interface {p1, v0}, Ljava/io/ObjectOutput;->writeObject(Ljava/lang/Object;)V

    .line 199
    .line 200
    .line 201
    iget-object p0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->radioStationId:Ljava/lang/String;

    .line 202
    .line 203
    invoke-interface {p1, p0}, Ljava/io/ObjectOutput;->writeObject(Ljava/lang/Object;)V

    .line 204
    .line 205
    .line 206
    return-void
.end method

.method public writeToParcel(Landroid/os/Parcel;I)V
    .locals 2

    .line 1
    iget-object p2, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->id:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-wide v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->persistentId:J

    .line 7
    .line 8
    invoke-virtual {p1, v0, v1}, Landroid/os/Parcel;->writeLong(J)V

    .line 9
    .line 10
    .line 11
    iget p2, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->type:I

    .line 12
    .line 13
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 14
    .line 15
    .line 16
    iget-object p2, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->title:Ljava/lang/String;

    .line 17
    .line 18
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    iget p2, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->playbackEndpointType:I

    .line 22
    .line 23
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 24
    .line 25
    .line 26
    iget-object p2, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->downloadParams:Ljava/lang/String;

    .line 27
    .line 28
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    iget-object p2, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->albumId:Ljava/lang/String;

    .line 32
    .line 33
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    iget-object p2, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->albumTitle:Ljava/lang/String;

    .line 37
    .line 38
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    iget-object p2, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->artistId:Ljava/lang/String;

    .line 42
    .line 43
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    iget-object p2, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->artistName:Ljava/lang/String;

    .line 47
    .line 48
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    iget-object p2, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->albumArtistName:Ljava/lang/String;

    .line 52
    .line 53
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    iget-object p2, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->url:Ljava/lang/String;

    .line 57
    .line 58
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    iget-object p2, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->artworkUrl:Ljava/lang/String;

    .line 62
    .line 63
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    iget-object p2, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->assetUrl:Ljava/lang/String;

    .line 67
    .line 68
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    iget-object p2, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->genreName:Ljava/lang/String;

    .line 72
    .line 73
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    iget-object p2, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->composerName:Ljava/lang/String;

    .line 77
    .line 78
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    iget-boolean p2, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->available:Z

    .line 82
    .line 83
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeByte(B)V

    .line 84
    .line 85
    .line 86
    iget-wide v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->duration:J

    .line 87
    .line 88
    invoke-virtual {p1, v0, v1}, Landroid/os/Parcel;->writeLong(J)V

    .line 89
    .line 90
    .line 91
    iget-boolean p2, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->isVocalAttenuationAllowed:Z

    .line 92
    .line 93
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeByte(B)V

    .line 94
    .line 95
    .line 96
    iget-object p2, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->releaseDate:Ljava/util/Date;

    .line 97
    .line 98
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeSerializable(Ljava/io/Serializable;)V

    .line 99
    .line 100
    .line 101
    iget p2, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->albumTrackNumber:I

    .line 102
    .line 103
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 104
    .line 105
    .line 106
    iget p2, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->albumTrackCount:I

    .line 107
    .line 108
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 109
    .line 110
    .line 111
    iget p2, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->albumDiscNumber:I

    .line 112
    .line 113
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 114
    .line 115
    .line 116
    iget p2, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->albumDiscCount:I

    .line 117
    .line 118
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 119
    .line 120
    .line 121
    iget p2, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->explicitContentRating:I

    .line 122
    .line 123
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 124
    .line 125
    .line 126
    iget-boolean p2, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->lyricsAvailable:Z

    .line 127
    .line 128
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeByte(B)V

    .line 129
    .line 130
    .line 131
    iget-boolean p2, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->shouldBookmarkPlayPosition:Z

    .line 132
    .line 133
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 134
    .line 135
    .line 136
    iget p2, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->artworkBgColor:I

    .line 137
    .line 138
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 139
    .line 140
    .line 141
    iget-boolean p2, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->shouldShowComposerAsArtist:Z

    .line 142
    .line 143
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 144
    .line 145
    .line 146
    iget-boolean p2, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->isFromContinuousPlayback:Z

    .line 147
    .line 148
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 149
    .line 150
    .line 151
    iget p2, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->audioTraits:I

    .line 152
    .line 153
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 154
    .line 155
    .line 156
    iget-object p2, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->assetsRootDir:Ljava/lang/String;

    .line 157
    .line 158
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 159
    .line 160
    .line 161
    iget-object p2, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->attribution:Ljava/lang/String;

    .line 162
    .line 163
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 164
    .line 165
    .line 166
    iget-object p2, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->editorialVideos:Ljava/util/Map;

    .line 167
    .line 168
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeMap(Ljava/util/Map;)V

    .line 169
    .line 170
    .line 171
    iget-object p2, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->playbackQueryParams:Ljava/lang/String;

    .line 172
    .line 173
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 174
    .line 175
    .line 176
    iget-object p2, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->cloudLibraryUniversalId:Ljava/lang/String;

    .line 177
    .line 178
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 179
    .line 180
    .line 181
    iget-object p2, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->subscriptionStoreId:Ljava/lang/String;

    .line 182
    .line 183
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 184
    .line 185
    .line 186
    iget-wide v0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->reportingAdamId:J

    .line 187
    .line 188
    invoke-virtual {p1, v0, v1}, Landroid/os/Parcel;->writeLong(J)V

    .line 189
    .line 190
    .line 191
    iget-object p2, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->playlistId:Ljava/lang/String;

    .line 192
    .line 193
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 194
    .line 195
    .line 196
    iget-object p2, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->artworkJoeColors:[Ljava/lang/String;

    .line 197
    .line 198
    invoke-static {p2}, Lcom/apple/android/music/playback/util/SerializationUtils;->serializeArtworkJoeColors([Ljava/lang/String;)Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    move-result-object p2

    .line 202
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 203
    .line 204
    .line 205
    iget-object p0, p0, Lcom/apple/android/music/playback/model/StoreMediaItem;->radioStationId:Ljava/lang/String;

    .line 206
    .line 207
    invoke-virtual {p1, p0}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 208
    .line 209
    .line 210
    return-void
.end method
