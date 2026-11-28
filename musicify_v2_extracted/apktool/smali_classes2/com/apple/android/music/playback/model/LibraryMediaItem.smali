.class public final Lcom/apple/android/music/playback/model/LibraryMediaItem;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/playback/model/PlayerMediaItem;
.implements Ljava/io/Serializable;


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Lcom/apple/android/music/playback/model/LibraryMediaItem;",
            ">;"
        }
    .end annotation
.end field

.field public static final IMAGE_URI_PREFIX:Ljava/lang/String; = "library:///"


# instance fields
.field private downloadMediaAssetUrl:Ljava/lang/String;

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

.field private playbackItem:Lcom/apple/android/music/model/PlaybackItem;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/model/LibraryMediaItem$1;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/playback/model/LibraryMediaItem$1;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/playback/model/LibraryMediaItem;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 7
    .line 8
    return-void
.end method

.method private constructor <init>(Landroid/os/Parcel;)V
    .locals 1

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lcom/apple/android/music/playback/model/LibraryMediaItem;->editorialVideos:Ljava/util/Map;

    const/4 v0, 0x0

    .line 8
    iput-object v0, p0, Lcom/apple/android/music/playback/model/LibraryMediaItem;->downloadMediaAssetUrl:Ljava/lang/String;

    .line 9
    invoke-virtual {p1}, Landroid/os/Parcel;->readSerializable()Ljava/io/Serializable;

    move-result-object p1

    check-cast p1, Lcom/apple/android/music/model/PlaybackItem;

    iput-object p1, p0, Lcom/apple/android/music/playback/model/LibraryMediaItem;->playbackItem:Lcom/apple/android/music/model/PlaybackItem;

    return-void
.end method

.method public synthetic constructor <init>(Landroid/os/Parcel;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/model/LibraryMediaItem;-><init>(Landroid/os/Parcel;)V

    return-void
.end method

.method public constructor <init>(Lcom/apple/android/music/model/PlaybackItem;)V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lcom/apple/android/music/playback/model/LibraryMediaItem;->editorialVideos:Ljava/util/Map;

    const/4 v0, 0x0

    .line 4
    iput-object v0, p0, Lcom/apple/android/music/playback/model/LibraryMediaItem;->downloadMediaAssetUrl:Ljava/lang/String;

    .line 5
    iput-object p1, p0, Lcom/apple/android/music/playback/model/LibraryMediaItem;->playbackItem:Lcom/apple/android/music/model/PlaybackItem;

    return-void
.end method

.method private placeholderImageId()I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/model/LibraryMediaItem;->playbackItem:Lcom/apple/android/music/model/PlaybackItem;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x2

    .line 8
    if-eq v0, v1, :cond_5

    .line 9
    .line 10
    const/4 v1, 0x4

    .line 11
    if-eq v0, v1, :cond_2

    .line 12
    .line 13
    const/4 p0, 0x6

    .line 14
    if-eq v0, p0, :cond_1

    .line 15
    .line 16
    const/16 p0, 0xe

    .line 17
    .line 18
    if-eq v0, p0, :cond_5

    .line 19
    .line 20
    const/16 p0, 0x1e

    .line 21
    .line 22
    if-eq v0, p0, :cond_0

    .line 23
    .line 24
    const/16 p0, 0x21

    .line 25
    .line 26
    if-eq v0, p0, :cond_5

    .line 27
    .line 28
    const/16 p0, 0x1a

    .line 29
    .line 30
    if-eq v0, p0, :cond_5

    .line 31
    .line 32
    const/16 p0, 0x1b

    .line 33
    .line 34
    if-eq v0, p0, :cond_5

    .line 35
    .line 36
    const p0, 0x7f08078a

    .line 37
    .line 38
    .line 39
    return p0

    .line 40
    :cond_0
    const p0, 0x7f080789

    .line 41
    .line 42
    .line 43
    return p0

    .line 44
    :cond_1
    const p0, 0x7f080785

    .line 45
    .line 46
    .line 47
    return p0

    .line 48
    :cond_2
    iget-object v0, p0, Lcom/apple/android/music/playback/model/LibraryMediaItem;->playbackItem:Lcom/apple/android/music/model/PlaybackItem;

    .line 49
    .line 50
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->isSmart()Z

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    if-eqz v0, :cond_3

    .line 55
    .line 56
    const p0, 0x7f08078d

    .line 57
    .line 58
    .line 59
    return p0

    .line 60
    :cond_3
    iget-object p0, p0, Lcom/apple/android/music/playback/model/LibraryMediaItem;->playbackItem:Lcom/apple/android/music/model/PlaybackItem;

    .line 61
    .line 62
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->isSmartGenius()Z

    .line 63
    .line 64
    .line 65
    move-result p0

    .line 66
    if-eqz p0, :cond_4

    .line 67
    .line 68
    const p0, 0x7f08078b

    .line 69
    .line 70
    .line 71
    return p0

    .line 72
    :cond_4
    const p0, 0x7f080787

    .line 73
    .line 74
    .line 75
    return p0

    .line 76
    :cond_5
    const p0, 0x7f08078e

    .line 77
    .line 78
    .line 79
    return p0
.end method


# virtual methods
.method public addAssetForFlavor(Ljava/lang/String;Lcom/apple/android/music/playback/model/MediaItemAsset;)V
    .locals 0

    .line 1
    new-instance p0, Ljava/lang/RuntimeException;

    .line 2
    .line 3
    const-string p1, "Not implemented"

    .line 4
    .line 5
    invoke-direct {p0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p0
.end method

.method public assetsRootDir()Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public containerCollaboratorStatus()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/LibraryMediaItem;->playbackItem:Lcom/apple/android/music/model/PlaybackItem;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->containerCollaboratorStatus()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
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
    iget-object p0, p0, Lcom/apple/android/music/playback/model/LibraryMediaItem;->playbackItem:Lcom/apple/android/music/model/PlaybackItem;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/PlaybackItem;->getArtistName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getAlbumDiscCount()I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public getAlbumDiscNumber()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/LibraryMediaItem;->playbackItem:Lcom/apple/android/music/model/PlaybackItem;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/PlaybackItem;->getAlbumDiscNumber()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public getAlbumSubscriptionStoreId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/LibraryMediaItem;->playbackItem:Lcom/apple/android/music/model/PlaybackItem;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getCollectionId()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getAlbumTitle()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/LibraryMediaItem;->playbackItem:Lcom/apple/android/music/model/PlaybackItem;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/PlaybackItem;->getCollectionName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getAlbumTrackCount()I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public getAlbumTrackNumber()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/LibraryMediaItem;->playbackItem:Lcom/apple/android/music/model/PlaybackItem;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/PlaybackItem;->getTrackNumber()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public getArtistName()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/LibraryMediaItem;->playbackItem:Lcom/apple/android/music/model/PlaybackItem;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/PlaybackItem;->getArtistName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getArtistSubscriptionStoreId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/LibraryMediaItem;->playbackItem:Lcom/apple/android/music/model/PlaybackItem;

    .line 2
    .line 3
    check-cast p0, Lcom/apple/android/music/model/BasePlaybackItem;

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/model/BaseContentItem;->getArtistId()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public getArtworkBackgroundColor()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/LibraryMediaItem;->playbackItem:Lcom/apple/android/music/model/PlaybackItem;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getArtworkBGColor()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-static {p0}, Lcom/apple/android/music/utils/F;->o(Ljava/lang/String;)I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method public getArtworkJoeColors()[Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/LibraryMediaItem;->playbackItem:Lcom/apple/android/music/model/PlaybackItem;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getArtworkJoeColors()[Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getArtworkUrl()Ljava/lang/String;
    .locals 1

    const/16 v0, 0x258

    .line 1
    invoke-virtual {p0, v0, v0}, Lcom/apple/android/music/playback/model/LibraryMediaItem;->getArtworkUrl(II)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public getArtworkUrl(II)Ljava/lang/String;
    .locals 6

    .line 2
    iget-object p1, p0, Lcom/apple/android/music/playback/model/LibraryMediaItem;->playbackItem:Lcom/apple/android/music/model/PlaybackItem;

    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    move-result p1

    const/4 p2, 0x2

    if-eq p1, p2, :cond_0

    const/16 p2, 0x1b

    if-eq p1, p2, :cond_0

    const/16 p2, 0x1e

    if-eq p1, p2, :cond_0

    .line 3
    iget-object p1, p0, Lcom/apple/android/music/playback/model/LibraryMediaItem;->playbackItem:Lcom/apple/android/music/model/PlaybackItem;

    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getCollectionPersistentId()J

    move-result-wide p1

    const/4 v0, 0x3

    goto :goto_0

    .line 4
    :cond_0
    iget-object p1, p0, Lcom/apple/android/music/playback/model/LibraryMediaItem;->playbackItem:Lcom/apple/android/music/model/PlaybackItem;

    invoke-interface {p1}, Lcom/apple/android/music/model/PlaybackItem;->getPersistentId()J

    move-result-wide p1

    .line 5
    iget-object v0, p0, Lcom/apple/android/music/playback/model/LibraryMediaItem;->playbackItem:Lcom/apple/android/music/model/PlaybackItem;

    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    move-result v0

    :goto_0
    const-wide/16 v1, 0x0

    cmp-long v3, p1, v1

    if-nez v3, :cond_1

    const/4 p0, 0x0

    return-object p0

    .line 6
    :cond_1
    new-instance v3, Landroid/net/Uri$Builder;

    invoke-direct {v3}, Landroid/net/Uri$Builder;-><init>()V

    .line 7
    const-string v4, "content"

    invoke-virtual {v3, v4}, Landroid/net/Uri$Builder;->scheme(Ljava/lang/String;)Landroid/net/Uri$Builder;

    move-result-object v4

    const-string v5, "com.apple.android.music.provider.ArtworkProvider"

    .line 8
    invoke-virtual {v4, v5}, Landroid/net/Uri$Builder;->authority(Ljava/lang/String;)Landroid/net/Uri$Builder;

    move-result-object v4

    const-string v5, "library"

    .line 9
    invoke-virtual {v4, v5}, Landroid/net/Uri$Builder;->appendPath(Ljava/lang/String;)Landroid/net/Uri$Builder;

    move-result-object v4

    .line 10
    invoke-static {v0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v4, v0}, Landroid/net/Uri$Builder;->appendPath(Ljava/lang/String;)Landroid/net/Uri$Builder;

    move-result-object v0

    .line 11
    invoke-static {p1, p2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v0, v4}, Landroid/net/Uri$Builder;->appendPath(Ljava/lang/String;)Landroid/net/Uri$Builder;

    move-result-object v0

    .line 12
    invoke-direct {p0}, Lcom/apple/android/music/playback/model/LibraryMediaItem;->placeholderImageId()I

    move-result v4

    invoke-static {v4}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v0, v4}, Landroid/net/Uri$Builder;->appendPath(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 13
    iget-object v0, p0, Lcom/apple/android/music/playback/model/LibraryMediaItem;->playbackItem:Lcom/apple/android/music/model/PlaybackItem;

    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getAllArtworkTokens()Ljava/util/Map;

    move-result-object v0

    .line 14
    sget-object v4, Lcom/apple/android/music/model/ArtworkVariantType;->DEFAULT:Lcom/apple/android/music/model/ArtworkVariantType;

    invoke-interface {v0, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    if-eqz v0, :cond_2

    .line 15
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    move-result v4

    if-nez v4, :cond_2

    .line 16
    const-string v4, "token"

    invoke-virtual {v3, v4, v0}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 17
    :cond_2
    iget-object p0, p0, Lcom/apple/android/music/playback/model/LibraryMediaItem;->playbackItem:Lcom/apple/android/music/model/PlaybackItem;

    invoke-interface {p0}, Lcom/apple/android/music/model/PlaybackItem;->getPersistentId()J

    move-result-wide v4

    cmp-long p0, v4, v1

    if-eqz p0, :cond_3

    cmp-long p0, v4, p1

    if-eqz p0, :cond_3

    .line 18
    const-string p0, "trackPid"

    invoke-static {v4, v5}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v3, p0, p1}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 19
    :cond_3
    invoke-virtual {v3}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    move-result-object p0

    invoke-virtual {p0}, Landroid/net/Uri;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public getAssetUrl()Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/playback/model/LibraryMediaItem;->getDownloadMediaAssetUrl()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public getAssetUrlForPreferredFlavor([Ljava/lang/String;)Landroid/util/Pair;
    .locals 0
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
    new-instance p0, Ljava/lang/RuntimeException;

    .line 2
    .line 3
    const-string p1, "Not implemented"

    .line 4
    .line 5
    invoke-direct {p0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p0
.end method

.method public getAttribution()Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/playback/model/LibraryMediaItem;->getComposerName()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public getAudioTraits()I
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/LibraryMediaItem;->playbackItem:Lcom/apple/android/music/model/PlaybackItem;

    .line 2
    .line 3
    instance-of v0, p0, Lcom/apple/android/music/model/Song;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    check-cast p0, Lcom/apple/android/music/model/Song;

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/model/BaseContentItem;->getAudioTraits()I

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0

    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
    return p0
.end method

.method public getCloudId()J
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/LibraryMediaItem;->playbackItem:Lcom/apple/android/music/model/PlaybackItem;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/PlaybackItem;->getCloudId()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public getCloudLibraryUniversalId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/LibraryMediaItem;->playbackItem:Lcom/apple/android/music/model/PlaybackItem;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/PlaybackItem;->getCloudLibraryUniversalId()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getCollectionPersistentId()J
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/LibraryMediaItem;->playbackItem:Lcom/apple/android/music/model/PlaybackItem;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getCollectionPersistentId()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public getComposerName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/LibraryMediaItem;->playbackItem:Lcom/apple/android/music/model/PlaybackItem;

    .line 2
    .line 3
    instance-of v0, p0, Lcom/apple/android/music/model/Song;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    check-cast p0, Lcom/apple/android/music/model/Song;

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/model/Song;->getComposerName()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
    return-object p0
.end method

.method public getCustomLyrics()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/LibraryMediaItem;->playbackItem:Lcom/apple/android/music/model/PlaybackItem;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/PlaybackItem;->customLyrics()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getDownloadMediaAssetType()I
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/model/LibraryMediaItem;->playbackItem:Lcom/apple/android/music/model/PlaybackItem;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/apple/android/music/model/PlaybackItem;->getDownloadLocation()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    sget-object v1, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 10
    .line 11
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-static {v1}, Lcom/apple/android/music/download/a;->b(Landroid/content/Context;)Ljava/io/File;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    new-instance v2, Ljava/lang/StringBuilder;

    .line 20
    .line 21
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 22
    .line 23
    .line 24
    const-string v3, "HLS"

    .line 25
    .line 26
    invoke-virtual {v3}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    sget-object v3, Ljava/io/File;->separator:Ljava/lang/String;

    .line 34
    .line 35
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    iget-object p0, p0, Lcom/apple/android/music/playback/model/LibraryMediaItem;->playbackItem:Lcom/apple/android/music/model/PlaybackItem;

    .line 39
    .line 40
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    new-instance v2, Ljava/io/File;

    .line 58
    .line 59
    invoke-direct {v2, v1, p0}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v2}, Ljava/io/File;->exists()Z

    .line 63
    .line 64
    .line 65
    move-result p0

    .line 66
    if-eqz p0, :cond_0

    .line 67
    .line 68
    const/4 p0, 0x2

    .line 69
    return p0

    .line 70
    :cond_0
    new-instance p0, Ljava/io/File;

    .line 71
    .line 72
    invoke-direct {p0, v1, v0}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {p0}, Ljava/io/File;->exists()Z

    .line 76
    .line 77
    .line 78
    move-result p0

    .line 79
    if-eqz p0, :cond_1

    .line 80
    .line 81
    const/4 p0, 0x1

    .line 82
    return p0

    .line 83
    :cond_1
    const/4 p0, 0x0

    .line 84
    return p0
.end method

.method public getDownloadMediaAssetUrl()Ljava/lang/String;
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/model/LibraryMediaItem;->downloadMediaAssetUrl:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/playback/model/LibraryMediaItem;->getDownloadMediaAssetType()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_1

    .line 11
    .line 12
    const/4 p0, 0x0

    .line 13
    return-object p0

    .line 14
    :cond_1
    iget-object v1, p0, Lcom/apple/android/music/playback/model/LibraryMediaItem;->playbackItem:Lcom/apple/android/music/model/PlaybackItem;

    .line 15
    .line 16
    invoke-interface {v1}, Lcom/apple/android/music/model/PlaybackItem;->getDownloadLocation()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    if-eqz v1, :cond_3

    .line 21
    .line 22
    sget-object v2, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 23
    .line 24
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    invoke-static {v2}, Lcom/apple/android/music/download/a;->b(Landroid/content/Context;)Ljava/io/File;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    const/4 v3, 0x2

    .line 33
    if-ne v0, v3, :cond_2

    .line 34
    .line 35
    new-instance v0, Ljava/lang/StringBuilder;

    .line 36
    .line 37
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 38
    .line 39
    .line 40
    const-string v3, "HLS"

    .line 41
    .line 42
    invoke-virtual {v3}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    sget-object v3, Ljava/io/File;->separator:Ljava/lang/String;

    .line 50
    .line 51
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    iget-object v4, p0, Lcom/apple/android/music/playback/model/LibraryMediaItem;->playbackItem:Lcom/apple/android/music/model/PlaybackItem;

    .line 55
    .line 56
    invoke-interface {v4}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v4

    .line 60
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    new-instance v1, Ljava/io/File;

    .line 74
    .line 75
    invoke-direct {v1, v2, v0}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    invoke-static {v1}, Landroid/net/Uri;->fromFile(Ljava/io/File;)Landroid/net/Uri;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    invoke-virtual {v0}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    iput-object v0, p0, Lcom/apple/android/music/playback/model/LibraryMediaItem;->downloadMediaAssetUrl:Ljava/lang/String;

    .line 87
    .line 88
    goto :goto_0

    .line 89
    :cond_2
    const/4 v3, 0x1

    .line 90
    if-ne v0, v3, :cond_3

    .line 91
    .line 92
    new-instance v0, Ljava/io/File;

    .line 93
    .line 94
    invoke-direct {v0, v2, v1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    invoke-static {v0}, Landroid/net/Uri;->fromFile(Ljava/io/File;)Landroid/net/Uri;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    invoke-virtual {v0}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    iput-object v0, p0, Lcom/apple/android/music/playback/model/LibraryMediaItem;->downloadMediaAssetUrl:Ljava/lang/String;

    .line 106
    .line 107
    :cond_3
    :goto_0
    iget-object p0, p0, Lcom/apple/android/music/playback/model/LibraryMediaItem;->downloadMediaAssetUrl:Ljava/lang/String;

    .line 108
    .line 109
    return-object p0
.end method

.method public getDownloadMediaAssetVariant()I
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/model/LibraryMediaItem;->playbackItem:Lcom/apple/android/music/model/PlaybackItem;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/apple/android/music/model/PlaybackItem;->getDownloadLocation()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 10
    .line 11
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-static {v0}, Lcom/apple/android/music/download/a;->b(Landroid/content/Context;)Ljava/io/File;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    new-instance v1, Ljava/io/File;

    .line 20
    .line 21
    new-instance v2, Ljava/lang/StringBuilder;

    .line 22
    .line 23
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 24
    .line 25
    .line 26
    const-string v3, "HLS"

    .line 27
    .line 28
    invoke-virtual {v3}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    sget-object v3, Ljava/io/File;->separator:Ljava/lang/String;

    .line 36
    .line 37
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    iget-object p0, p0, Lcom/apple/android/music/playback/model/LibraryMediaItem;->playbackItem:Lcom/apple/android/music/model/PlaybackItem;

    .line 41
    .line 42
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    invoke-direct {v1, v0, p0}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    sget-object p0, Lcom/apple/android/music/playback/util/HlsDownloadInfo;->Companion:Lcom/apple/android/music/playback/util/HlsDownloadInfo$Companion;

    .line 57
    .line 58
    invoke-virtual {p0, v1}, Lcom/apple/android/music/playback/util/HlsDownloadInfo$Companion;->deserializing(Ljava/io/File;)Lcom/apple/android/music/playback/util/HlsDownloadInfo;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    invoke-virtual {p0}, Lcom/apple/android/music/playback/util/HlsDownloadInfo;->isValid()Z

    .line 63
    .line 64
    .line 65
    move-result v0

    .line 66
    if-eqz v0, :cond_0

    .line 67
    .line 68
    invoke-virtual {p0}, Lcom/apple/android/music/playback/util/HlsDownloadInfo;->getVariantIndex()I

    .line 69
    .line 70
    .line 71
    move-result p0

    .line 72
    return p0

    .line 73
    :cond_0
    const/4 p0, -0x1

    .line 74
    return p0
.end method

.method public getDuration()J
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/model/LibraryMediaItem;->playbackItem:Lcom/apple/android/music/model/PlaybackItem;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/apple/android/music/model/PlaybackItem;->getPlaybackDuration()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    const-wide/16 v2, 0x0

    .line 8
    .line 9
    cmp-long v2, v0, v2

    .line 10
    .line 11
    if-lez v2, :cond_1

    .line 12
    .line 13
    iget-object v2, p0, Lcom/apple/android/music/playback/model/LibraryMediaItem;->playbackItem:Lcom/apple/android/music/model/PlaybackItem;

    .line 14
    .line 15
    invoke-interface {v2}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    const/16 v3, 0x1b

    .line 20
    .line 21
    if-eq v2, v3, :cond_0

    .line 22
    .line 23
    iget-object p0, p0, Lcom/apple/android/music/playback/model/LibraryMediaItem;->playbackItem:Lcom/apple/android/music/model/PlaybackItem;

    .line 24
    .line 25
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 26
    .line 27
    .line 28
    move-result p0

    .line 29
    const/16 v2, 0x1e

    .line 30
    .line 31
    if-eq p0, v2, :cond_0

    .line 32
    .line 33
    const-wide/16 v2, 0x3e8

    .line 34
    .line 35
    mul-long/2addr v0, v2

    .line 36
    :cond_0
    return-wide v0

    .line 37
    :cond_1
    const-wide/16 v0, -0x1

    .line 38
    .line 39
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
    iget-object p0, p0, Lcom/apple/android/music/playback/model/LibraryMediaItem;->editorialVideos:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public getExplicitContentRating()I
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/LibraryMediaItem;->playbackItem:Lcom/apple/android/music/model/PlaybackItem;

    .line 2
    .line 3
    check-cast p0, Lcom/apple/android/music/model/BasePlaybackItem;

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/model/BasePlaybackItem;->getContentRating()Lcom/apple/android/music/model/ContentRating;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/apple/android/music/model/ContentRating;->getValue()Ljava/lang/Integer;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/apple/android/music/model/ContentRating;->getValue()Ljava/lang/Integer;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    return p0

    .line 26
    :cond_0
    const/4 p0, 0x0

    .line 27
    return p0
.end method

.method public getGenreName()Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public getLikeState()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/LibraryMediaItem;->playbackItem:Lcom/apple/android/music/model/PlaybackItem;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getLikeState()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public getPersistentId()J
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/LibraryMediaItem;->playbackItem:Lcom/apple/android/music/model/PlaybackItem;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/PlaybackItem;->getPersistentId()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public getPlaybackEndpointParams()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/LibraryMediaItem;->playbackItem:Lcom/apple/android/music/model/PlaybackItem;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/PlaybackItem;->getDownloadParams()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getPlaybackEndpointType()I
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/LibraryMediaItem;->playbackItem:Lcom/apple/android/music/model/PlaybackItem;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/PlaybackItem;->getPlaybackEndpointType()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    const/4 v0, 0x1

    .line 8
    if-eq p0, v0, :cond_0

    .line 9
    .line 10
    const/4 v0, 0x2

    .line 11
    if-eq p0, v0, :cond_0

    .line 12
    .line 13
    const/4 v0, 0x3

    .line 14
    if-eq p0, v0, :cond_0

    .line 15
    .line 16
    const/4 p0, 0x0

    .line 17
    return p0

    .line 18
    :cond_0
    return v0
.end method

.method public getPlaybackQueryParams()Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public getPlaybackSource()Ljava/lang/String;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/playback/model/LibraryMediaItem;->isDownloadedAsset()Z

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
    invoke-virtual {p0}, Lcom/apple/android/music/playback/model/LibraryMediaItem;->getAssetUrl()Ljava/lang/String;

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
    invoke-virtual {p0}, Lcom/apple/android/music/playback/model/LibraryMediaItem;->isCacheable()Z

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
    invoke-virtual {p0}, Lcom/apple/android/music/playback/model/LibraryMediaItem;->isCacheable()Z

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
    iget-object p0, p0, Lcom/apple/android/music/playback/model/LibraryMediaItem;->playbackItem:Lcom/apple/android/music/model/PlaybackItem;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getPlaylistItemPersistentId()J
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/LibraryMediaItem;->playbackItem:Lcom/apple/android/music/model/PlaybackItem;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getPlaylistItemPersistentId()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public getPlaylistSubscriptionStoreId()Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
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
    iget-object p0, p0, Lcom/apple/android/music/playback/model/LibraryMediaItem;->playbackItem:Lcom/apple/android/music/model/PlaybackItem;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/PlaybackItem;->getRadioStationId()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getReleaseDate()Ljava/util/Date;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public getReportingAdamId()J
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/LibraryMediaItem;->playbackItem:Lcom/apple/android/music/model/PlaybackItem;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getReportingAdamId()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public getSocialProfile()Lcom/apple/android/music/model/SocialProfile;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/model/LibraryMediaItem;->playbackItem:Lcom/apple/android/music/model/PlaybackItem;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getSocialProfiles()Ljava/util/Collection;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object p0, p0, Lcom/apple/android/music/playback/model/LibraryMediaItem;->playbackItem:Lcom/apple/android/music/model/PlaybackItem;

    .line 10
    .line 11
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getSocialProfiles()Ljava/util/Collection;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-interface {p0}, Ljava/util/Collection;->isEmpty()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_0

    .line 20
    .line 21
    invoke-interface {p0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    check-cast p0, Lcom/apple/android/music/model/SocialProfile;

    .line 30
    .line 31
    return-object p0

    .line 32
    :cond_0
    const/4 p0, 0x0

    .line 33
    return-object p0
.end method

.method public getStationProviderName()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/LibraryMediaItem;->playbackItem:Lcom/apple/android/music/model/PlaybackItem;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/PlaybackItem;->getStationProviderName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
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
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/LibraryMediaItem;->playbackItem:Lcom/apple/android/music/model/PlaybackItem;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/PlaybackItem;->getSubscriptionStoreId()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getTitle()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/model/LibraryMediaItem;->playbackItem:Lcom/apple/android/music/model/PlaybackItem;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getShowWorkAsDisplayName()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    if-ne v0, v1, :cond_0

    .line 9
    .line 10
    iget-object v0, p0, Lcom/apple/android/music/playback/model/LibraryMediaItem;->playbackItem:Lcom/apple/android/music/model/PlaybackItem;

    .line 11
    .line 12
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getWorkName()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    iget-object v0, p0, Lcom/apple/android/music/playback/model/LibraryMediaItem;->playbackItem:Lcom/apple/android/music/model/PlaybackItem;

    .line 19
    .line 20
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getMovementName()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    iget-object v0, p0, Lcom/apple/android/music/playback/model/LibraryMediaItem;->playbackItem:Lcom/apple/android/music/model/PlaybackItem;

    .line 27
    .line 28
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getWorkName()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    const-string v1, ": "

    .line 33
    .line 34
    invoke-virtual {v0, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    iget-object p0, p0, Lcom/apple/android/music/playback/model/LibraryMediaItem;->playbackItem:Lcom/apple/android/music/model/PlaybackItem;

    .line 39
    .line 40
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getMovementName()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    invoke-virtual {v0, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    return-object p0

    .line 49
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/playback/model/LibraryMediaItem;->playbackItem:Lcom/apple/android/music/model/PlaybackItem;

    .line 50
    .line 51
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    return-object p0
.end method

.method public getType()I
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/LibraryMediaItem;->playbackItem:Lcom/apple/android/music/model/PlaybackItem;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    const/4 v0, 0x1

    .line 8
    if-eq p0, v0, :cond_5

    .line 9
    .line 10
    const/4 v1, 0x2

    .line 11
    if-eq p0, v1, :cond_4

    .line 12
    .line 13
    const/16 v1, 0xe

    .line 14
    .line 15
    if-eq p0, v1, :cond_3

    .line 16
    .line 17
    const/16 v1, 0x1b

    .line 18
    .line 19
    if-eq p0, v1, :cond_2

    .line 20
    .line 21
    const/16 v1, 0x1e

    .line 22
    .line 23
    if-eq p0, v1, :cond_1

    .line 24
    .line 25
    const/16 v1, 0x24

    .line 26
    .line 27
    if-eq p0, v1, :cond_5

    .line 28
    .line 29
    const/16 v0, 0x2a

    .line 30
    .line 31
    if-eq p0, v0, :cond_0

    .line 32
    .line 33
    const/4 p0, 0x0

    .line 34
    return p0

    .line 35
    :cond_0
    const/4 p0, 0x5

    .line 36
    return p0

    .line 37
    :cond_1
    const/4 p0, 0x3

    .line 38
    return p0

    .line 39
    :cond_2
    const/4 p0, 0x4

    .line 40
    return p0

    .line 41
    :cond_3
    const/4 p0, 0x6

    .line 42
    return p0

    .line 43
    :cond_4
    return v1

    .line 44
    :cond_5
    return v0
.end method

.method public getUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/LibraryMediaItem;->playbackItem:Lcom/apple/android/music/model/PlaybackItem;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getUrl()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public hasCustomLyrics()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/LibraryMediaItem;->playbackItem:Lcom/apple/android/music/model/PlaybackItem;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/PlaybackItem;->hasCustomLyrics()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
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
    iget-object p0, p0, Lcom/apple/android/music/playback/model/LibraryMediaItem;->playbackItem:Lcom/apple/android/music/model/PlaybackItem;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/PlaybackItem;->hasLyrics()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public hasOfflineLyrics()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/LibraryMediaItem;->playbackItem:Lcom/apple/android/music/model/PlaybackItem;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/PlaybackItem;->hasOfflineLyrics()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public inLibrary()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/LibraryMediaItem;->playbackItem:Lcom/apple/android/music/model/PlaybackItem;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->isInLibrary()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public isAvailable()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/LibraryMediaItem;->playbackItem:Lcom/apple/android/music/model/PlaybackItem;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/PlaybackItem;->isAvailable()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public isCacheable()Z
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/LibraryMediaItem;->playbackItem:Lcom/apple/android/music/model/PlaybackItem;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    const/4 v0, 0x1

    .line 8
    if-eq p0, v0, :cond_0

    .line 9
    .line 10
    const/16 v1, 0x24

    .line 11
    .line 12
    if-eq p0, v1, :cond_0

    .line 13
    .line 14
    const/4 p0, 0x0

    .line 15
    return p0

    .line 16
    :cond_0
    return v0
.end method

.method public isDownloaded()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/LibraryMediaItem;->playbackItem:Lcom/apple/android/music/model/PlaybackItem;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->isDownloaded()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public isDownloadedAsset()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/LibraryMediaItem;->playbackItem:Lcom/apple/android/music/model/PlaybackItem;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/PlaybackItem;->getDownloadLocation()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/String;->isEmpty()Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    if-nez p0, :cond_0

    .line 14
    .line 15
    const/4 p0, 0x1

    .line 16
    return p0

    .line 17
    :cond_0
    const/4 p0, 0x0

    .line 18
    return p0
.end method

.method public isExplicitContent()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/LibraryMediaItem;->playbackItem:Lcom/apple/android/music/model/PlaybackItem;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->isExplicit()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public isFromCollaborativeContainer()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/LibraryMediaItem;->playbackItem:Lcom/apple/android/music/model/PlaybackItem;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->isFromCollaborativeContainer()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public isFromContinuousPlayback()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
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
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/LibraryMediaItem;->playbackItem:Lcom/apple/android/music/model/PlaybackItem;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/PlaybackItem;->isAvailable()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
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
    iget-object p0, p0, Lcom/apple/android/music/playback/model/LibraryMediaItem;->playbackItem:Lcom/apple/android/music/model/PlaybackItem;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/PlaybackItem;->isVocalAttenuationAllowed()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public offlineLyricsFilePath()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/LibraryMediaItem;->playbackItem:Lcom/apple/android/music/model/PlaybackItem;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/PlaybackItem;->offlineLyricsFilePath()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public reactionCount()J
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/LibraryMediaItem;->playbackItem:Lcom/apple/android/music/model/PlaybackItem;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->reactionCount()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public shouldBookmarkPlayPosition()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/LibraryMediaItem;->playbackItem:Lcom/apple/android/music/model/PlaybackItem;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/PlaybackItem;->shouldBookmarkPlayPosition()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public shouldReportPlayActivity()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/LibraryMediaItem;->playbackItem:Lcom/apple/android/music/model/PlaybackItem;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/model/PlaybackItem;->shouldReportPlayActivity()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public shouldShowComposerAsArtist()Z
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/LibraryMediaItem;->playbackItem:Lcom/apple/android/music/model/PlaybackItem;

    .line 2
    .line 3
    instance-of v0, p0, Lcom/apple/android/music/model/Song;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    check-cast p0, Lcom/apple/android/music/model/Song;

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/model/Song;->isShowComposer()Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0

    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
    return p0
.end method

.method public writeToParcel(Landroid/os/Parcel;I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/LibraryMediaItem;->playbackItem:Lcom/apple/android/music/model/PlaybackItem;

    .line 2
    .line 3
    invoke-virtual {p1, p0}, Landroid/os/Parcel;->writeSerializable(Ljava/io/Serializable;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
