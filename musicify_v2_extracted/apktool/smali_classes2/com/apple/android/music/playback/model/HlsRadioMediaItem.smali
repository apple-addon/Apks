.class public final Lcom/apple/android/music/playback/model/HlsRadioMediaItem;
.super Lcom/apple/android/music/playback/model/RadioMediaItem;
.source "MusicApp"

# interfaces
.implements Ljava/io/Externalizable;
.implements Lcom/apple/android/music/playback/model/PlayerHlsMediaItem;


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Lcom/apple/android/music/playback/model/HlsRadioMediaItem;",
            ">;"
        }
    .end annotation
.end field

.field private static final IMAGE_URL_DIMENSION_PATTERN:Ljava/util/regex/Pattern;

.field public static final KEY_CERT_URL:Ljava/lang/String;

.field public static final KEY_SERVER_URL:Ljava/lang/String;

.field private static final METADATA_ARTWORK_DESCRIPTION_PREFIX:Ljava/lang/String; = "artworkURL_"

.field private static final TAG:Ljava/lang/String;

.field private static final serialVersionUID:J = 0x1L


# instance fields
.field private id:Ljava/lang/String;

.field private itemAlbumTitle:Ljava/lang/String;

.field private itemArtistName:Ljava/lang/String;

.field private itemImageUrls:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private itemTitle:Ljava/lang/String;

.field private url:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/model/HlsRadioMediaItem$1;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/playback/model/HlsRadioMediaItem$1;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/playback/model/HlsRadioMediaItem;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 7
    .line 8
    new-instance v0, Ljava/lang/StringBuilder;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 11
    .line 12
    .line 13
    const-class v1, Lcom/apple/android/music/playback/model/HlsRadioMediaItem;

    .line 14
    .line 15
    invoke-virtual {v1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    const-string v2, ".key_server_url"

    .line 23
    .line 24
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    sput-object v0, Lcom/apple/android/music/playback/model/HlsRadioMediaItem;->KEY_SERVER_URL:Ljava/lang/String;

    .line 32
    .line 33
    new-instance v0, Ljava/lang/StringBuilder;

    .line 34
    .line 35
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    const-string v1, ".key_cert_url"

    .line 46
    .line 47
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    sput-object v0, Lcom/apple/android/music/playback/model/HlsRadioMediaItem;->KEY_CERT_URL:Ljava/lang/String;

    .line 55
    .line 56
    const-string v0, "HlsRadioMediaItem"

    .line 57
    .line 58
    sput-object v0, Lcom/apple/android/music/playback/model/HlsRadioMediaItem;->TAG:Ljava/lang/String;

    .line 59
    .line 60
    const-string v0, "([0-9]+)x([0-9]+)"

    .line 61
    .line 62
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    sput-object v0, Lcom/apple/android/music/playback/model/HlsRadioMediaItem;->IMAGE_URL_DIMENSION_PATTERN:Ljava/util/regex/Pattern;

    .line 67
    .line 68
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 15
    invoke-direct {p0}, Lcom/apple/android/music/playback/model/RadioMediaItem;-><init>()V

    .line 16
    new-instance v0, Landroid/util/SparseArray;

    const/4 v1, 0x4

    invoke-direct {v0, v1}, Landroid/util/SparseArray;-><init>(I)V

    iput-object v0, p0, Lcom/apple/android/music/playback/model/HlsRadioMediaItem;->itemImageUrls:Landroid/util/SparseArray;

    return-void
.end method

.method private constructor <init>(Landroid/os/Parcel;)V
    .locals 1

    .line 7
    invoke-direct {p0}, Lcom/apple/android/music/playback/model/RadioMediaItem;-><init>()V

    .line 8
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/playback/model/RadioMediaItem;->mStationTitle:Ljava/lang/String;

    .line 9
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/playback/model/RadioMediaItem;->mStationUrl:Ljava/lang/String;

    .line 10
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/music/playback/model/RadioMediaItem;->mStationImageUrl:Ljava/lang/String;

    const/4 p1, 0x0

    .line 11
    iput-object p1, p0, Lcom/apple/android/music/playback/model/HlsRadioMediaItem;->itemTitle:Ljava/lang/String;

    .line 12
    iput-object p1, p0, Lcom/apple/android/music/playback/model/HlsRadioMediaItem;->itemAlbumTitle:Ljava/lang/String;

    .line 13
    iput-object p1, p0, Lcom/apple/android/music/playback/model/HlsRadioMediaItem;->itemArtistName:Ljava/lang/String;

    .line 14
    new-instance p1, Landroid/util/SparseArray;

    const/4 v0, 0x4

    invoke-direct {p1, v0}, Landroid/util/SparseArray;-><init>(I)V

    iput-object p1, p0, Lcom/apple/android/music/playback/model/HlsRadioMediaItem;->itemImageUrls:Landroid/util/SparseArray;

    return-void
.end method

.method public synthetic constructor <init>(Landroid/os/Parcel;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/model/HlsRadioMediaItem;-><init>(Landroid/os/Parcel;)V

    return-void
.end method

.method public constructor <init>(Lcom/apple/android/music/playback/model/PlayerRadioStation;)V
    .locals 2

    .line 2
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/model/RadioMediaItem;-><init>(Lcom/apple/android/music/playback/model/PlayerRadioStation;)V

    .line 3
    sget-object v0, Lcom/apple/android/music/playback/model/PlayerRadioMediaItem$StreamType;->HLS:Lcom/apple/android/music/playback/model/PlayerRadioMediaItem$StreamType;

    invoke-virtual {p0, v0}, Lcom/apple/android/music/playback/model/RadioMediaItem;->setStreamType(Lcom/apple/android/music/playback/model/PlayerRadioMediaItem$StreamType;)V

    .line 4
    new-instance v0, Landroid/util/SparseArray;

    const/4 v1, 0x4

    invoke-direct {v0, v1}, Landroid/util/SparseArray;-><init>(I)V

    iput-object v0, p0, Lcom/apple/android/music/playback/model/HlsRadioMediaItem;->itemImageUrls:Landroid/util/SparseArray;

    .line 5
    invoke-virtual {p1}, Lcom/apple/android/music/playback/model/PlayerRadioStation;->getId()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/playback/model/HlsRadioMediaItem;->id:Ljava/lang/String;

    .line 6
    invoke-virtual {p1}, Lcom/apple/android/music/playback/model/PlayerRadioStation;->getUrl()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/music/playback/model/HlsRadioMediaItem;->url:Ljava/lang/String;

    return-void
.end method

.method private assetForFlavors([Ljava/lang/String;)Lcom/apple/android/music/playback/model/MediaItemAsset;
    .locals 6

    .line 1
    array-length v0, p1

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x0

    .line 4
    :goto_0
    if-ge v2, v0, :cond_2

    .line 5
    .line 6
    aget-object v3, p1, v2

    .line 7
    .line 8
    iget-object v4, p0, Lcom/apple/android/music/playback/model/RadioMediaItem;->mFlavorToAssetMap:Ljava/util/HashMap;

    .line 9
    .line 10
    invoke-virtual {v4}, Ljava/util/HashMap;->entrySet()Ljava/util/Set;

    .line 11
    .line 12
    .line 13
    move-result-object v4

    .line 14
    invoke-interface {v4}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 15
    .line 16
    .line 17
    move-result-object v4

    .line 18
    :cond_0
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 19
    .line 20
    .line 21
    move-result v5

    .line 22
    if-eqz v5, :cond_1

    .line 23
    .line 24
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    check-cast v1, Ljava/util/Map$Entry;

    .line 29
    .line 30
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v5

    .line 34
    check-cast v5, Ljava/lang/String;

    .line 35
    .line 36
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    check-cast v1, Lcom/apple/android/music/playback/model/MediaItemAsset;

    .line 41
    .line 42
    invoke-virtual {v5, v3}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 43
    .line 44
    .line 45
    move-result v5

    .line 46
    if-eqz v5, :cond_0

    .line 47
    .line 48
    return-object v1

    .line 49
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_2
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    iget-object p0, p0, Lcom/apple/android/music/playback/model/RadioMediaItem;->mFlavorToAssetMap:Ljava/util/HashMap;

    .line 56
    .line 57
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    return-object v1
.end method

.method private static sparseArrayEquals(Landroid/util/SparseArray;Landroid/util/SparseArray;)Z
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/util/SparseArray<",
            "Ljava/lang/String;",
            ">;",
            "Landroid/util/SparseArray<",
            "Ljava/lang/String;",
            ">;)Z"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroid/util/SparseArray;->size()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p1}, Landroid/util/SparseArray;->size()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x0

    .line 10
    if-eq v0, v1, :cond_0

    .line 11
    .line 12
    return v2

    .line 13
    :cond_0
    move v1, v2

    .line 14
    :goto_0
    if-ge v1, v0, :cond_4

    .line 15
    .line 16
    invoke-virtual {p0, v1}, Landroid/util/SparseArray;->keyAt(I)I

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    invoke-virtual {p0, v3}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v4

    .line 24
    check-cast v4, Ljava/lang/String;

    .line 25
    .line 26
    invoke-virtual {p1, v3}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    check-cast v3, Ljava/lang/String;

    .line 31
    .line 32
    if-eqz v4, :cond_1

    .line 33
    .line 34
    invoke-virtual {v4, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v5

    .line 38
    if-eqz v5, :cond_2

    .line 39
    .line 40
    :cond_1
    if-nez v4, :cond_3

    .line 41
    .line 42
    if-eqz v3, :cond_3

    .line 43
    .line 44
    :cond_2
    return v2

    .line 45
    :cond_3
    add-int/lit8 v1, v1, 0x1

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_4
    const/4 p0, 0x1

    .line 49
    return p0
.end method


# virtual methods
.method public getAlbumTitle()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/playback/model/RadioMediaItem;->getAlbumTitle()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/playback/model/HlsRadioMediaItem;->itemAlbumTitle:Ljava/lang/String;

    .line 8
    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    return-object v0
.end method

.method public getArtistName()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/playback/model/RadioMediaItem;->getArtistName()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/playback/model/HlsRadioMediaItem;->itemArtistName:Ljava/lang/String;

    .line 8
    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    return-object v0
.end method

.method public getArtworkUrl(II)Ljava/lang/String;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/model/RadioMediaItem;->mStoreItem:Lcom/apple/android/music/playback/model/StoreMediaItem;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1, p2}, Lcom/apple/android/music/playback/model/StoreMediaItem;->getArtworkUrl(II)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0

    .line 10
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/playback/model/HlsRadioMediaItem;->itemImageUrls:Landroid/util/SparseArray;

    .line 11
    .line 12
    invoke-virtual {v0}, Landroid/util/SparseArray;->size()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-lez v0, :cond_4

    .line 17
    .line 18
    iget-object p2, p0, Lcom/apple/android/music/playback/model/HlsRadioMediaItem;->itemImageUrls:Landroid/util/SparseArray;

    .line 19
    .line 20
    const/4 v1, 0x0

    .line 21
    invoke-virtual {p2, v1}, Landroid/util/SparseArray;->keyAt(I)I

    .line 22
    .line 23
    .line 24
    move-result p2

    .line 25
    const/4 v1, 0x1

    .line 26
    :goto_0
    if-ge v1, v0, :cond_3

    .line 27
    .line 28
    iget-object v2, p0, Lcom/apple/android/music/playback/model/HlsRadioMediaItem;->itemImageUrls:Landroid/util/SparseArray;

    .line 29
    .line 30
    invoke-virtual {v2, v1}, Landroid/util/SparseArray;->keyAt(I)I

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    if-lt v2, p1, :cond_2

    .line 35
    .line 36
    if-lt v2, p2, :cond_1

    .line 37
    .line 38
    if-ge p2, p1, :cond_2

    .line 39
    .line 40
    :cond_1
    move p2, v2

    .line 41
    :cond_2
    add-int/lit8 v1, v1, 0x1

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_3
    iget-object p0, p0, Lcom/apple/android/music/playback/model/HlsRadioMediaItem;->itemImageUrls:Landroid/util/SparseArray;

    .line 45
    .line 46
    invoke-virtual {p0, p2}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    check-cast p0, Ljava/lang/String;

    .line 51
    .line 52
    return-object p0

    .line 53
    :cond_4
    iget-object p0, p0, Lcom/apple/android/music/playback/model/RadioMediaItem;->mStationImageUrl:Ljava/lang/String;

    .line 54
    .line 55
    if-nez p0, :cond_5

    .line 56
    .line 57
    const/4 p0, 0x0

    .line 58
    return-object p0

    .line 59
    :cond_5
    const-string v0, "cc"

    .line 60
    .line 61
    invoke-static {p0, p1, p2, v0}, Lcom/apple/android/music/playback/util/MetadataUtil;->replaceArtworkUrlDimensions(Ljava/lang/String;IILjava/lang/String;)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    return-object p0
.end method

.method public getKeyCertUrl([Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/model/HlsRadioMediaItem;->assetForFlavors([Ljava/lang/String;)Lcom/apple/android/music/playback/model/MediaItemAsset;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    sget-object p1, Lcom/apple/android/music/playback/model/HlsRadioMediaItem;->KEY_CERT_URL:Ljava/lang/String;

    .line 8
    .line 9
    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/model/MediaItemAsset;->getExtra(Ljava/lang/String;)Ljava/lang/String;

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

.method public getKeyServerUrl([Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/model/HlsRadioMediaItem;->assetForFlavors([Ljava/lang/String;)Lcom/apple/android/music/playback/model/MediaItemAsset;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    sget-object p1, Lcom/apple/android/music/playback/model/HlsRadioMediaItem;->KEY_SERVER_URL:Ljava/lang/String;

    .line 8
    .line 9
    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/model/MediaItemAsset;->getExtra(Ljava/lang/String;)Ljava/lang/String;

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

.method public getPlaybackSource()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "hls-streaming"

    .line 2
    .line 3
    return-object p0
.end method

.method public getTitle()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/model/RadioMediaItem;->mStoreItem:Lcom/apple/android/music/playback/model/StoreMediaItem;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/playback/model/StoreMediaItem;->getTitle()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0

    .line 10
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/playback/model/HlsRadioMediaItem;->itemTitle:Ljava/lang/String;

    .line 11
    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-nez v0, :cond_1

    .line 19
    .line 20
    iget-object p0, p0, Lcom/apple/android/music/playback/model/HlsRadioMediaItem;->itemTitle:Ljava/lang/String;

    .line 21
    .line 22
    return-object p0

    .line 23
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/RadioMediaItem;->mStationTitle:Ljava/lang/String;

    .line 24
    .line 25
    return-object p0
.end method

.method public id()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/HlsRadioMediaItem;->id:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public isDownloadedAsset()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public updatePlaybackMetadata(Ljava/util/List;)Z
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/player/metadata/MetadataItem;",
            ">;)Z"
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x0

    .line 10
    if-eqz v1, :cond_f

    .line 11
    .line 12
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Lcom/apple/android/music/playback/player/metadata/MetadataItem;

    .line 17
    .line 18
    const-string v3, "PRIV"

    .line 19
    .line 20
    invoke-interface {v1}, Lcom/apple/android/music/playback/player/metadata/MetadataItem;->getId()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {v3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-nez v1, :cond_0

    .line 29
    .line 30
    new-instance v0, Landroid/util/SparseArray;

    .line 31
    .line 32
    const/4 v1, 0x4

    .line 33
    invoke-direct {v0, v1}, Landroid/util/SparseArray;-><init>(I)V

    .line 34
    .line 35
    .line 36
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    const/4 v1, 0x0

    .line 41
    move-object v3, v1

    .line 42
    move-object v4, v3

    .line 43
    :cond_1
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 44
    .line 45
    .line 46
    move-result v5

    .line 47
    const/4 v6, 0x1

    .line 48
    if-eqz v5, :cond_5

    .line 49
    .line 50
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v5

    .line 54
    check-cast v5, Lcom/apple/android/music/playback/player/metadata/MetadataItem;

    .line 55
    .line 56
    invoke-interface {v5}, Lcom/apple/android/music/playback/player/metadata/MetadataItem;->getId()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v7

    .line 60
    const-string v8, "TIT2"

    .line 61
    .line 62
    invoke-virtual {v8, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result v8

    .line 66
    if-eqz v8, :cond_2

    .line 67
    .line 68
    invoke-interface {v5}, Lcom/apple/android/music/playback/player/metadata/MetadataItem;->valueAsString()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    goto :goto_0

    .line 73
    :cond_2
    const-string v8, "TALB"

    .line 74
    .line 75
    invoke-virtual {v8, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    move-result v8

    .line 79
    if-eqz v8, :cond_3

    .line 80
    .line 81
    invoke-interface {v5}, Lcom/apple/android/music/playback/player/metadata/MetadataItem;->valueAsString()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v3

    .line 85
    goto :goto_0

    .line 86
    :cond_3
    const-string v8, "TPE1"

    .line 87
    .line 88
    invoke-virtual {v8, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 89
    .line 90
    .line 91
    move-result v8

    .line 92
    if-eqz v8, :cond_4

    .line 93
    .line 94
    invoke-interface {v5}, Lcom/apple/android/music/playback/player/metadata/MetadataItem;->valueAsString()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v4

    .line 98
    goto :goto_0

    .line 99
    :cond_4
    const-string v8, "WXXX"

    .line 100
    .line 101
    invoke-virtual {v8, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 102
    .line 103
    .line 104
    move-result v7

    .line 105
    if-eqz v7, :cond_1

    .line 106
    .line 107
    invoke-interface {v5}, Lcom/apple/android/music/playback/player/metadata/MetadataItem;->getInfo()Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v7

    .line 111
    invoke-interface {v5}, Lcom/apple/android/music/playback/player/metadata/MetadataItem;->valueAsString()Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v5

    .line 115
    if-eqz v7, :cond_1

    .line 116
    .line 117
    const-string v8, "artworkURL_"

    .line 118
    .line 119
    invoke-virtual {v7, v8}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 120
    .line 121
    .line 122
    move-result v7

    .line 123
    if-eqz v7, :cond_1

    .line 124
    .line 125
    if-eqz v5, :cond_1

    .line 126
    .line 127
    sget-object v7, Lcom/apple/android/music/playback/model/HlsRadioMediaItem;->IMAGE_URL_DIMENSION_PATTERN:Ljava/util/regex/Pattern;

    .line 128
    .line 129
    invoke-virtual {v7, v5}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 130
    .line 131
    .line 132
    move-result-object v7

    .line 133
    invoke-virtual {v7}, Ljava/util/regex/Matcher;->find()Z

    .line 134
    .line 135
    .line 136
    move-result v8

    .line 137
    if-eqz v8, :cond_1

    .line 138
    .line 139
    invoke-virtual {v7, v6}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v6

    .line 143
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(Ljava/lang/String;)Ljava/lang/Integer;

    .line 144
    .line 145
    .line 146
    move-result-object v6

    .line 147
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    .line 148
    .line 149
    .line 150
    move-result v6

    .line 151
    invoke-virtual {v0, v6, v5}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 152
    .line 153
    .line 154
    goto :goto_0

    .line 155
    :cond_5
    iget-object p1, p0, Lcom/apple/android/music/playback/model/HlsRadioMediaItem;->itemTitle:Ljava/lang/String;

    .line 156
    .line 157
    if-eqz p1, :cond_6

    .line 158
    .line 159
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 160
    .line 161
    .line 162
    move-result p1

    .line 163
    if-eqz p1, :cond_7

    .line 164
    .line 165
    :cond_6
    iget-object p1, p0, Lcom/apple/android/music/playback/model/HlsRadioMediaItem;->itemTitle:Ljava/lang/String;

    .line 166
    .line 167
    if-nez p1, :cond_8

    .line 168
    .line 169
    if-eqz v1, :cond_8

    .line 170
    .line 171
    :cond_7
    iput-object v1, p0, Lcom/apple/android/music/playback/model/HlsRadioMediaItem;->itemTitle:Ljava/lang/String;

    .line 172
    .line 173
    move v2, v6

    .line 174
    :cond_8
    iget-object p1, p0, Lcom/apple/android/music/playback/model/HlsRadioMediaItem;->itemAlbumTitle:Ljava/lang/String;

    .line 175
    .line 176
    if-eqz p1, :cond_9

    .line 177
    .line 178
    invoke-virtual {p1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 179
    .line 180
    .line 181
    move-result p1

    .line 182
    if-eqz p1, :cond_a

    .line 183
    .line 184
    :cond_9
    iget-object p1, p0, Lcom/apple/android/music/playback/model/HlsRadioMediaItem;->itemAlbumTitle:Ljava/lang/String;

    .line 185
    .line 186
    if-nez p1, :cond_b

    .line 187
    .line 188
    if-eqz v3, :cond_b

    .line 189
    .line 190
    :cond_a
    iput-object v3, p0, Lcom/apple/android/music/playback/model/HlsRadioMediaItem;->itemAlbumTitle:Ljava/lang/String;

    .line 191
    .line 192
    move v2, v6

    .line 193
    :cond_b
    iget-object p1, p0, Lcom/apple/android/music/playback/model/HlsRadioMediaItem;->itemArtistName:Ljava/lang/String;

    .line 194
    .line 195
    if-eqz p1, :cond_c

    .line 196
    .line 197
    invoke-virtual {p1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 198
    .line 199
    .line 200
    move-result p1

    .line 201
    if-eqz p1, :cond_d

    .line 202
    .line 203
    :cond_c
    iget-object p1, p0, Lcom/apple/android/music/playback/model/HlsRadioMediaItem;->itemArtistName:Ljava/lang/String;

    .line 204
    .line 205
    if-nez p1, :cond_e

    .line 206
    .line 207
    if-eqz v4, :cond_e

    .line 208
    .line 209
    :cond_d
    iput-object v4, p0, Lcom/apple/android/music/playback/model/HlsRadioMediaItem;->itemArtistName:Ljava/lang/String;

    .line 210
    .line 211
    move v2, v6

    .line 212
    :cond_e
    iget-object p1, p0, Lcom/apple/android/music/playback/model/HlsRadioMediaItem;->itemImageUrls:Landroid/util/SparseArray;

    .line 213
    .line 214
    invoke-static {p1, v0}, Lcom/apple/android/music/playback/model/HlsRadioMediaItem;->sparseArrayEquals(Landroid/util/SparseArray;Landroid/util/SparseArray;)Z

    .line 215
    .line 216
    .line 217
    move-result p1

    .line 218
    if-nez p1, :cond_f

    .line 219
    .line 220
    iput-object v0, p0, Lcom/apple/android/music/playback/model/HlsRadioMediaItem;->itemImageUrls:Landroid/util/SparseArray;

    .line 221
    .line 222
    return v6

    .line 223
    :cond_f
    return v2
.end method

.method public url()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/HlsRadioMediaItem;->url:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method
