.class public Lcom/apple/android/music/model/BaseContentItem;
.super Lcom/apple/android/music/model/BaseCollectionItemView;
.source "MusicApp"


# static fields
.field private static final serialVersionUID:J = 0x1L


# instance fields
.field private final allArtworkTokens:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Lcom/apple/android/music/model/ArtworkVariantType;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final alternateImageUrlCacheKeys:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Lcom/apple/android/music/model/ArtworkVariantType;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final alternateImageUrls:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Lcom/apple/android/music/model/ArtworkVariantType;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private artistId:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "artistId"
    .end annotation
.end field

.field protected artistName:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "artistName"
    .end annotation
.end field

.field private artistPersistentId:J

.field public artwork:Lcom/apple/android/music/model/Artwork;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        alternate = {
            "avatarArtwork"
        }
        value = "artwork"
    .end annotation
.end field

.field private artworkVariantsInfo:Lcom/apple/android/music/model/ArtworkVariantsInfo;

.field private assetAdamId:J

.field protected assetRootDir:Ljava/lang/String;

.field private associatedSocialProfiles:Ljava/util/Collection;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Collection<",
            "Lcom/apple/android/music/model/CollectionItemView;",
            ">;"
        }
    .end annotation
.end field

.field private audioTraits:I
    .annotation runtime Lcom/google/gson/annotations/JsonAdapter;
        value = Lcom/apple/android/music/typeadapter/AudioTraitsAdapterFactory;
    .end annotation
.end field

.field private cachedAudioTraits:I

.field private collectionPersistentId:J

.field private containerCollaboratorStatus:I

.field protected contentType:I
    .annotation runtime Lcom/google/gson/annotations/Expose;
        deserialize = false
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/JsonAdapter;
        value = Lcom/apple/android/music/typeadapter/ContentTypeAdapter;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "kind"
    .end annotation
.end field

.field private copyright:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "copyright"
    .end annotation
.end field

.field private cropCode:Ljava/lang/String;

.field private dateAdded:Ljava/util/Date;

.field private dateDownloaded:Ljava/util/Date;

.field private datePlayed:Ljava/util/Date;

.field private downloadedAudioTrait:I

.field private downloadedItemCount:I

.field protected transient editorialImageUrls:Lw2/b;
    .annotation runtime Lcom/google/gson/annotations/JsonAdapter;
        value = Lcom/apple/android/music/typeadapter/EditorialArtworkTypeAdapter;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "editorialArtwork"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lw2/b<",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            ">;>;"
        }
    .end annotation
.end field

.field private fcKind:I

.field private formerIds:[Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "formerIds"
    .end annotation
.end field

.field private hasSparkle:Z

.field protected id:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "id"
    .end annotation
.end field

.field protected imageUrlCacheKey:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "imageUrlCacheKey"
    .end annotation
.end field

.field private isDownloaded:Z

.field private isDownloading:Z

.field private isEditable:Z

.field private isFromCollaborativeContainer:Z

.field private isHiddenFromProfile:Z

.field private isInLibrary:Z

.field private isLinkExternal:Z

.field private isLoading:Z

.field private isMasteredForItunes:Z

.field private isStrictLibraryInstance:Z

.field private itemCount:I

.field private itemUUID:Ljava/lang/String;

.field private libraryItemCount:I

.field protected name:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "name"
    .end annotation
.end field

.field private needsRepair:Z

.field protected notes:Lcom/apple/android/music/model/Notes;
    .annotation runtime Lcom/google/gson/annotations/JsonAdapter;
        value = Lcom/apple/android/music/typeadapter/NotesTypeAdapter;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "itunesNotes"
    .end annotation
.end field

.field public offer:Lcom/apple/android/music/model/Offer;
    .annotation runtime Lcom/google/gson/annotations/JsonAdapter;
        value = Lcom/apple/android/music/typeadapter/OffersTypeAdapter;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "offers"
    .end annotation
.end field

.field private persistentId:J

.field private playCount:J

.field private playlistItemPersistentId:J

.field private position:I

.field private positionInPlaylist:I

.field private positionUUID:Ljava/lang/String;

.field private progress:F

.field protected radioStationId:Ljava/lang/String;

.field private reactionCount:J

.field protected releaseDate:Ljava/util/Date;
    .annotation runtime Lcom/google/gson/annotations/JsonAdapter;
        value = Lcom/apple/android/music/typeadapter/ReleaseDateTypeAdapter;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "releaseDate"
    .end annotation
.end field

.field private reportingAdamId:J

.field private secondarySubTitle:Ljava/lang/String;

.field private sectionName:Ljava/lang/String;

.field private sectionTitle:Ljava/lang/String;

.field private updatedWithLibrary:Z

.field protected url:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "url"
    .end annotation
.end field


# direct methods
.method public constructor <init>(I)V
    .locals 3

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/model/BaseCollectionItemView;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/HashMap;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/apple/android/music/model/BaseContentItem;->allArtworkTokens:Ljava/util/Map;

    .line 10
    .line 11
    new-instance v0, Ljava/util/HashMap;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/apple/android/music/model/BaseContentItem;->alternateImageUrls:Ljava/util/Map;

    .line 17
    .line 18
    new-instance v0, Ljava/util/HashMap;

    .line 19
    .line 20
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lcom/apple/android/music/model/BaseContentItem;->alternateImageUrlCacheKeys:Ljava/util/Map;

    .line 24
    .line 25
    new-instance v0, Lcom/apple/android/music/model/Offer;

    .line 26
    .line 27
    invoke-direct {v0}, Lcom/apple/android/music/model/Offer;-><init>()V

    .line 28
    .line 29
    .line 30
    iput-object v0, p0, Lcom/apple/android/music/model/BaseContentItem;->offer:Lcom/apple/android/music/model/Offer;

    .line 31
    .line 32
    const/high16 v0, -0x40800000    # -1.0f

    .line 33
    .line 34
    iput v0, p0, Lcom/apple/android/music/model/BaseContentItem;->progress:F

    .line 35
    .line 36
    new-instance v0, Lw2/b;

    .line 37
    .line 38
    new-instance v1, LF/a;

    .line 39
    .line 40
    invoke-direct {v1}, LF/a;-><init>()V

    .line 41
    .line 42
    .line 43
    new-instance v2, LF/a;

    .line 44
    .line 45
    invoke-direct {v2}, LF/a;-><init>()V

    .line 46
    .line 47
    .line 48
    invoke-direct {v0, v1, v2}, Lw2/b;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    iput-object v0, p0, Lcom/apple/android/music/model/BaseContentItem;->editorialImageUrls:Lw2/b;

    .line 52
    .line 53
    const/4 v0, 0x0

    .line 54
    iput-boolean v0, p0, Lcom/apple/android/music/model/BaseContentItem;->isHiddenFromProfile:Z

    .line 55
    .line 56
    iput v0, p0, Lcom/apple/android/music/model/BaseContentItem;->audioTraits:I

    .line 57
    .line 58
    const/4 v0, 0x0

    .line 59
    iput-object v0, p0, Lcom/apple/android/music/model/BaseContentItem;->artworkVariantsInfo:Lcom/apple/android/music/model/ArtworkVariantsInfo;

    .line 60
    .line 61
    iput p1, p0, Lcom/apple/android/music/model/BaseContentItem;->contentType:I

    .line 62
    .line 63
    return-void
.end method


# virtual methods
.method public addSocialProfile(Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/model/BaseContentItem;->associatedSocialProfiles:Ljava/util/Collection;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/util/LinkedHashSet;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/util/LinkedHashSet;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/apple/android/music/model/BaseContentItem;->associatedSocialProfiles:Ljava/util/Collection;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/model/BaseContentItem;->associatedSocialProfiles:Ljava/util/Collection;

    .line 13
    .line 14
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    const/4 v1, 0x3

    .line 19
    if-gt v0, v1, :cond_1

    .line 20
    .line 21
    iget-object v0, p0, Lcom/apple/android/music/model/BaseContentItem;->associatedSocialProfiles:Ljava/util/Collection;

    .line 22
    .line 23
    invoke-interface {v0, p1}, Ljava/util/Collection;->contains(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-nez v0, :cond_1

    .line 28
    .line 29
    iget-object p0, p0, Lcom/apple/android/music/model/BaseContentItem;->associatedSocialProfiles:Ljava/util/Collection;

    .line 30
    .line 31
    invoke-interface {p0, p1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    :cond_1
    return-void
.end method

.method public containerCollaboratorStatus()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/model/BaseContentItem;->containerCollaboratorStatus:I

    .line 2
    .line 3
    return p0
.end method

.method public getAllArtworkTokens()Ljava/util/Map;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Lcom/apple/android/music/model/ArtworkVariantType;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/BaseContentItem;->allArtworkTokens:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public getArtistId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/BaseContentItem;->artistId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getArtistName()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/BaseContentItem;->artistName:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getArtistPersistentId()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/model/BaseContentItem;->artistPersistentId:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getArtworkBGColor()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/BaseContentItem;->artwork:Lcom/apple/android/music/model/Artwork;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/model/Artwork;->bgColor:Ljava/lang/String;

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    const/4 p0, 0x0

    .line 9
    return-object p0
.end method

.method public getArtworkJoeColors()[Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/BaseContentItem;->artwork:Lcom/apple/android/music/model/Artwork;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/model/Artwork;->getJoeColors()[Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return-object p0
.end method

.method public getArtworkToken()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/BaseContentItem;->allArtworkTokens:Ljava/util/Map;

    .line 2
    .line 3
    sget-object v0, Lcom/apple/android/music/model/ArtworkVariantType;->DEFAULT:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 4
    .line 5
    invoke-interface {p0, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Ljava/lang/String;

    .line 10
    .line 11
    return-object p0
.end method

.method public getArtworkVariantsInfo()Lcom/apple/android/music/model/ArtworkVariantsInfo;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/BaseContentItem;->artworkVariantsInfo:Lcom/apple/android/music/model/ArtworkVariantsInfo;

    .line 2
    .line 3
    return-object p0
.end method

.method public getAssetAdamId()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/model/BaseContentItem;->assetAdamId:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getAssetRootDir()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/BaseContentItem;->assetRootDir:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getAudioTraits()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/model/BaseContentItem;->audioTraits:I

    .line 2
    .line 3
    return p0
.end method

.method public getBackgroundColor()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/BaseContentItem;->artwork:Lcom/apple/android/music/model/Artwork;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/model/Artwork;->getBgColor()I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public getCachedAudioTraits()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/model/BaseContentItem;->cachedAudioTraits:I

    .line 2
    .line 3
    return p0
.end method

.method public getCollectionId()Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public getCollectionPersistentId()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/model/BaseContentItem;->collectionPersistentId:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getContentType()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/model/BaseContentItem;->contentType:I

    .line 2
    .line 3
    return p0
.end method

.method public getCopyright()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/BaseContentItem;->copyright:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getCropCode()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/BaseContentItem;->cropCode:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getDateAdded()Ljava/util/Date;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/BaseContentItem;->dateAdded:Ljava/util/Date;

    .line 2
    .line 3
    return-object p0
.end method

.method public getDateDownloaded()Ljava/util/Date;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/BaseContentItem;->dateDownloaded:Ljava/util/Date;

    .line 2
    .line 3
    return-object p0
.end method

.method public getDatePlayed()Ljava/util/Date;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/BaseContentItem;->datePlayed:Ljava/util/Date;

    .line 2
    .line 3
    return-object p0
.end method

.method public getDescription()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/BaseContentItem;->notes:Lcom/apple/android/music/model/Notes;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/model/Notes;->getStandardNotes()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return-object p0
.end method

.method public getDownloadedAudioTrait()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/model/BaseContentItem;->downloadedAudioTrait:I

    .line 2
    .line 3
    return p0
.end method

.method public getDownloadedItemCount()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/model/BaseContentItem;->downloadedItemCount:I

    .line 2
    .line 3
    return p0
.end method

.method public getExpectedReleaseDate()Ljava/util/Date;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/BaseContentItem;->offer:Lcom/apple/android/music/model/Offer;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/model/Offer;->expectedReleaseDate:Ljava/util/Date;

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    const/4 p0, 0x0

    .line 9
    return-object p0
.end method

.method public getFormerIds()[Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/BaseContentItem;->formerIds:[Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getIconDrawable()Landroid/graphics/drawable/Drawable;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public getId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/BaseContentItem;->id:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getImageAspectRatio()F
    .locals 0

    .line 1
    const/high16 p0, 0x3f800000    # 1.0f

    .line 2
    .line 3
    return p0
.end method

.method public varargs getImageBgColorWithEditorialType([Ljava/lang/String;)I
    .locals 5

    .line 1
    array-length v0, p1

    .line 2
    const/4 v1, 0x0

    .line 3
    move v2, v1

    .line 4
    :goto_0
    if-ge v2, v0, :cond_1

    .line 5
    .line 6
    aget-object v3, p1, v2

    .line 7
    .line 8
    iget-object v4, p0, Lcom/apple/android/music/model/BaseContentItem;->editorialImageUrls:Lw2/b;

    .line 9
    .line 10
    if-eqz v4, :cond_0

    .line 11
    .line 12
    iget-object v4, v4, Lw2/b;->a:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v4, Ljava/util/Map;

    .line 15
    .line 16
    invoke-interface {v4, v3}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v4

    .line 20
    if-eqz v4, :cond_0

    .line 21
    .line 22
    iget-object p0, p0, Lcom/apple/android/music/model/BaseContentItem;->editorialImageUrls:Lw2/b;

    .line 23
    .line 24
    iget-object p0, p0, Lw2/b;->b:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast p0, Ljava/util/Map;

    .line 27
    .line 28
    invoke-interface {p0, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    check-cast p0, Ljava/lang/Integer;

    .line 33
    .line 34
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 35
    .line 36
    .line 37
    move-result p0

    .line 38
    return p0

    .line 39
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_1
    return v1
.end method

.method public getImageUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/BaseContentItem;->artwork:Lcom/apple/android/music/model/Artwork;

    if-eqz p0, :cond_0

    iget-object p0, p0, Lcom/apple/android/music/model/Artwork;->url:Ljava/lang/String;

    return-object p0

    :cond_0
    const/4 p0, 0x0

    return-object p0
.end method

.method public getImageUrl(Lcom/apple/android/music/model/ArtworkVariantType;)Ljava/lang/String;
    .locals 1

    .line 2
    sget-object v0, Lcom/apple/android/music/model/ArtworkVariantType;->DEFAULT:Lcom/apple/android/music/model/ArtworkVariantType;

    if-ne p1, v0, :cond_0

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/model/BaseContentItem;->getImageUrl()Ljava/lang/String;

    move-result-object p0

    return-object p0

    .line 4
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/model/BaseContentItem;->alternateImageUrls:Ljava/util/Map;

    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/String;

    return-object p0
.end method

.method public getImageUrlCacheKey()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/BaseContentItem;->imageUrlCacheKey:Ljava/lang/String;

    return-object p0
.end method

.method public getImageUrlCacheKey(Lcom/apple/android/music/model/ArtworkVariantType;)Ljava/lang/String;
    .locals 1

    .line 2
    sget-object v0, Lcom/apple/android/music/model/ArtworkVariantType;->DEFAULT:Lcom/apple/android/music/model/ArtworkVariantType;

    if-ne p1, v0, :cond_0

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/model/BaseContentItem;->getImageUrlCacheKey()Ljava/lang/String;

    move-result-object p0

    return-object p0

    .line 4
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/model/BaseContentItem;->alternateImageUrlCacheKeys:Ljava/util/Map;

    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/String;

    return-object p0
.end method

.method public varargs getImageUrlWithEditorialType([Ljava/lang/String;)Ljava/lang/String;
    .locals 4

    .line 1
    array-length v0, p1

    .line 2
    const/4 v1, 0x0

    .line 3
    :goto_0
    if-ge v1, v0, :cond_1

    .line 4
    .line 5
    aget-object v2, p1, v1

    .line 6
    .line 7
    iget-object v3, p0, Lcom/apple/android/music/model/BaseContentItem;->editorialImageUrls:Lw2/b;

    .line 8
    .line 9
    if-eqz v3, :cond_0

    .line 10
    .line 11
    iget-object v3, v3, Lw2/b;->a:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v3, Ljava/util/Map;

    .line 14
    .line 15
    invoke-interface {v3, v2}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    if-eqz v3, :cond_0

    .line 20
    .line 21
    iget-object p0, p0, Lcom/apple/android/music/model/BaseContentItem;->editorialImageUrls:Lw2/b;

    .line 22
    .line 23
    iget-object p0, p0, Lw2/b;->a:Ljava/lang/Object;

    .line 24
    .line 25
    check-cast p0, Ljava/util/Map;

    .line 26
    .line 27
    invoke-interface {p0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    check-cast p0, Ljava/lang/String;

    .line 32
    .line 33
    return-object p0

    .line 34
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/model/BaseContentItem;->getImageUrl()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    return-object p0
.end method

.method public getImageUrlWithExactEditorialType(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/model/BaseContentItem;->editorialImageUrls:Lw2/b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, v0, Lw2/b;->a:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v0, Ljava/util/Map;

    .line 8
    .line 9
    invoke-interface {v0, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    iget-object p0, p0, Lcom/apple/android/music/model/BaseContentItem;->editorialImageUrls:Lw2/b;

    .line 16
    .line 17
    iget-object p0, p0, Lw2/b;->a:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast p0, Ljava/util/Map;

    .line 20
    .line 21
    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    check-cast p0, Ljava/lang/String;

    .line 26
    .line 27
    return-object p0

    .line 28
    :cond_0
    const/4 p0, 0x0

    .line 29
    return-object p0
.end method

.method public getImageUrls()[Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/BaseContentItem;->artwork:Lcom/apple/android/music/model/Artwork;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/model/Artwork;->url:Ljava/lang/String;

    .line 6
    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    filled-new-array {p0}, [Ljava/lang/String;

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
    new-array p0, p0, [Ljava/lang/String;

    .line 16
    .line 17
    return-object p0
.end method

.method public getIsMasteredForItunes()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/model/BaseContentItem;->isMasteredForItunes:Z

    .line 2
    .line 3
    return p0
.end method

.method public getItemCount()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/model/BaseContentItem;->itemCount:I

    .line 2
    .line 3
    return p0
.end method

.method public getItemUUID()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/BaseContentItem;->itemUUID:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getLabel()Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public getLibraryContainerState()I
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/model/BaseContentItem;->isInLibrary:Z

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x3

    .line 6
    return p0

    .line 7
    :cond_0
    const/4 p0, 0x1

    .line 8
    return p0
.end method

.method public getLibraryItemCount()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/model/BaseContentItem;->libraryItemCount:I

    .line 2
    .line 3
    return p0
.end method

.method public getLikeState()I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public getNeedsRepair()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/model/BaseContentItem;->needsRepair:Z

    .line 2
    .line 3
    return p0
.end method

.method public getNotes()Lcom/apple/android/music/model/Notes;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/BaseContentItem;->notes:Lcom/apple/android/music/model/Notes;

    .line 2
    .line 3
    return-object p0
.end method

.method public getParentPersistentId()J
    .locals 2

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    return-wide v0
.end method

.method public getPersistentId()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/model/BaseContentItem;->persistentId:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getPinAction()I
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/model/BaseCollectionItemView;->getPinAction()I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public getPlayCount()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/model/BaseContentItem;->playCount:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getPlaylistItemPersistentId()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/model/BaseContentItem;->playlistItemPersistentId:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getPosition()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/model/BaseContentItem;->position:I

    .line 2
    .line 3
    return p0
.end method

.method public getPositionInPlaylist()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/model/BaseContentItem;->positionInPlaylist:I

    .line 2
    .line 3
    return p0
.end method

.method public getPositionUUID()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/BaseContentItem;->positionUUID:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getProgress()F
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/model/BaseContentItem;->progress:F

    .line 2
    .line 3
    return p0
.end method

.method public getRadioStationId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/BaseContentItem;->radioStationId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getReportingAdamId()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/model/BaseContentItem;->reportingAdamId:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getRoomUrl()Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public getSecondarySubTitle()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/BaseContentItem;->secondarySubTitle:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getSectionName()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/BaseContentItem;->sectionName:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getSectionTitle()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/BaseContentItem;->sectionTitle:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getShortDescription()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/model/BaseContentItem;->notes:Lcom/apple/android/music/model/Notes;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/model/Notes;->getShortNotes()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0

    .line 10
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/model/BaseContentItem;->getDescription()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method

.method public getSocialProfileId()Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public getSocialProfiles()Ljava/util/Collection;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Collection<",
            "Lcom/apple/android/music/model/CollectionItemView;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/BaseContentItem;->associatedSocialProfiles:Ljava/util/Collection;

    .line 2
    .line 3
    return-object p0
.end method

.method public getTitle()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/BaseContentItem;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getTrackCount()I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public getUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/BaseContentItem;->url:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public hasSparkle()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/model/BaseContentItem;->hasSparkle:Z

    .line 2
    .line 3
    return p0
.end method

.method public isAvailable()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public isDownloaded()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/model/BaseContentItem;->isDownloaded:Z

    .line 2
    .line 3
    return p0
.end method

.method public isDownloading()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/model/BaseContentItem;->isDownloading:Z

    .line 2
    .line 3
    return p0
.end method

.method public isEditable()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/model/BaseContentItem;->isEditable:Z

    .line 2
    .line 3
    return p0
.end method

.method public isFolder()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public isFollowing()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public isFromCollaborativeContainer()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/model/BaseContentItem;->isFromCollaborativeContainer:Z

    .line 2
    .line 3
    return p0
.end method

.method public isHiddenOnSocialProfile()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/model/BaseContentItem;->isHiddenFromProfile:Z

    .line 2
    .line 3
    return p0
.end method

.method public isInLibrary()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/model/BaseContentItem;->isInLibrary:Z

    .line 2
    .line 3
    return p0
.end method

.method public isLinkExternal()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/model/BaseContentItem;->isLinkExternal:Z

    .line 2
    .line 3
    return p0
.end method

.method public isLoading()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/model/BaseContentItem;->isLoading:Z

    .line 2
    .line 3
    return p0
.end method

.method public isPlayableContent()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public isSmart()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public isStrictLibraryInstance()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/model/BaseContentItem;->isStrictLibraryInstance:Z

    .line 2
    .line 3
    return p0
.end method

.method public isUpdatedWithLibrary()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/model/BaseContentItem;->updatedWithLibrary:Z

    .line 2
    .line 3
    return p0
.end method

.method public overwriteLibraryDataFrom(Lcom/apple/android/music/model/BaseContentItem;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getPersistentId()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    invoke-virtual {p0, v0, v1}, Lcom/apple/android/music/model/BaseContentItem;->setPersistentId(J)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getCollectionPersistentId()J

    .line 9
    .line 10
    .line 11
    move-result-wide v0

    .line 12
    invoke-virtual {p0, v0, v1}, Lcom/apple/android/music/model/BaseContentItem;->setCollectionPersistentId(J)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getArtistPersistentId()J

    .line 16
    .line 17
    .line 18
    move-result-wide v0

    .line 19
    invoke-virtual {p0, v0, v1}, Lcom/apple/android/music/model/BaseContentItem;->setArtistPersistentId(J)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->isInLibrary()Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    invoke-virtual {p0, v0}, Lcom/apple/android/music/model/BaseContentItem;->setInLibrary(Z)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->isDownloaded()Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    invoke-virtual {p0, v0}, Lcom/apple/android/music/model/BaseContentItem;->setDownloaded(Z)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->isDownloading()Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    invoke-virtual {p0, v0}, Lcom/apple/android/music/model/BaseContentItem;->setDownloading(Z)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->isEditable()Z

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    invoke-virtual {p0, v0}, Lcom/apple/android/music/model/BaseContentItem;->setEditable(Z)V

    .line 48
    .line 49
    .line 50
    iget-object p1, p1, Lcom/apple/android/music/model/BaseContentItem;->id:Ljava/lang/String;

    .line 51
    .line 52
    invoke-virtual {p0, p1}, Lcom/apple/android/music/model/BaseContentItem;->setId(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    return-void
.end method

.method public reactionCount()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/model/BaseContentItem;->reactionCount:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public setArtistId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/BaseContentItem;->artistId:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setArtistName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/BaseContentItem;->artistName:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setArtistPersistentId(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/model/BaseContentItem;->artistPersistentId:J

    .line 2
    .line 3
    return-void
.end method

.method public setArtworkBGColor(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/model/BaseContentItem;->artwork:Lcom/apple/android/music/model/Artwork;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/apple/android/music/model/Artwork;

    .line 6
    .line 7
    invoke-direct {v0}, Lcom/apple/android/music/model/Artwork;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/apple/android/music/model/BaseContentItem;->artwork:Lcom/apple/android/music/model/Artwork;

    .line 11
    .line 12
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/model/BaseContentItem;->artwork:Lcom/apple/android/music/model/Artwork;

    .line 13
    .line 14
    iput-object p1, p0, Lcom/apple/android/music/model/Artwork;->bgColor:Ljava/lang/String;

    .line 15
    .line 16
    return-void
.end method

.method public setArtworkJoeColors([Ljava/lang/String;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/BaseContentItem;->artwork:Lcom/apple/android/music/model/Artwork;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Lcom/apple/android/music/model/Artwork;->setJoeColors([Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public setArtworkToken(Lcom/apple/android/music/model/ArtworkVariantType;Ljava/lang/String;)V
    .locals 0

    .line 2
    iget-object p0, p0, Lcom/apple/android/music/model/BaseContentItem;->allArtworkTokens:Ljava/util/Map;

    invoke-interface {p0, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public setArtworkToken(Ljava/lang/String;)V
    .locals 1

    if-eqz p1, :cond_0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/BaseContentItem;->allArtworkTokens:Ljava/util/Map;

    sget-object v0, Lcom/apple/android/music/model/ArtworkVariantType;->DEFAULT:Lcom/apple/android/music/model/ArtworkVariantType;

    invoke-interface {p0, v0, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    return-void
.end method

.method public setArtworkVariantsInfo(Ljava/lang/String;)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    sget-object v0, Lcom/apple/android/music/model/ArtworkVariantsInfo;->Companion:Lcom/apple/android/music/model/ArtworkVariantsInfo$Companion;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, Lcom/apple/android/music/model/ArtworkVariantsInfo$Companion;->fromJsonString(Ljava/lang/String;)Lcom/apple/android/music/model/ArtworkVariantsInfo;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    iput-object p1, p0, Lcom/apple/android/music/model/BaseContentItem;->artworkVariantsInfo:Lcom/apple/android/music/model/ArtworkVariantsInfo;

    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public setAssetAdamId(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/model/BaseContentItem;->assetAdamId:J

    .line 2
    .line 3
    return-void
.end method

.method public setAudioTraits(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/model/BaseContentItem;->audioTraits:I

    .line 2
    .line 3
    return-void
.end method

.method public setCachedAudioTraits(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/model/BaseContentItem;->cachedAudioTraits:I

    .line 2
    .line 3
    return-void
.end method

.method public setCollectionPersistentId(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/model/BaseContentItem;->collectionPersistentId:J

    .line 2
    .line 3
    return-void
.end method

.method public setContainerCollaboratorStatus(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/model/BaseContentItem;->containerCollaboratorStatus:I

    .line 2
    .line 3
    return-void
.end method

.method public setCopyright(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/BaseContentItem;->copyright:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setCropCode(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/BaseContentItem;->cropCode:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setDateAdded(Ljava/util/Date;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/BaseContentItem;->dateAdded:Ljava/util/Date;

    .line 2
    .line 3
    return-void
.end method

.method public setDateDownloaded(Ljava/util/Date;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/BaseContentItem;->dateDownloaded:Ljava/util/Date;

    .line 2
    .line 3
    return-void
.end method

.method public setDatePlayed(Ljava/util/Date;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/BaseContentItem;->datePlayed:Ljava/util/Date;

    .line 2
    .line 3
    return-void
.end method

.method public setDescription(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/model/BaseContentItem;->notes:Lcom/apple/android/music/model/Notes;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/apple/android/music/model/Notes;

    .line 6
    .line 7
    invoke-direct {v0}, Lcom/apple/android/music/model/Notes;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/apple/android/music/model/BaseContentItem;->notes:Lcom/apple/android/music/model/Notes;

    .line 11
    .line 12
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/model/BaseContentItem;->notes:Lcom/apple/android/music/model/Notes;

    .line 13
    .line 14
    invoke-virtual {p0, p1}, Lcom/apple/android/music/model/Notes;->setStandardNotes(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public setDownloaded(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/model/BaseContentItem;->isDownloaded:Z

    .line 2
    .line 3
    const/16 p1, 0x75

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setDownloadedAudioTrait(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/model/BaseContentItem;->downloadedAudioTrait:I

    .line 2
    .line 3
    return-void
.end method

.method public setDownloadedItemCount(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/model/BaseContentItem;->downloadedItemCount:I

    .line 2
    .line 3
    return-void
.end method

.method public setDownloading(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/model/BaseContentItem;->isDownloading:Z

    .line 2
    .line 3
    const/16 p1, 0xda

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setEditable(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/model/BaseContentItem;->isEditable:Z

    .line 2
    .line 3
    const/16 p1, 0x79

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setFollowing(Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public setFormerIds([Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/BaseContentItem;->formerIds:[Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setHiddenOnSocialProfile(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/model/BaseContentItem;->isHiddenFromProfile:Z

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/databinding/a;->notifyChange()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/BaseContentItem;->id:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setImageUrl(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/model/BaseContentItem;->artwork:Lcom/apple/android/music/model/Artwork;

    if-nez v0, :cond_0

    .line 2
    new-instance v0, Lcom/apple/android/music/model/Artwork;

    invoke-direct {v0}, Lcom/apple/android/music/model/Artwork;-><init>()V

    iput-object v0, p0, Lcom/apple/android/music/model/BaseContentItem;->artwork:Lcom/apple/android/music/model/Artwork;

    .line 3
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/model/BaseContentItem;->artwork:Lcom/apple/android/music/model/Artwork;

    iget-object v0, v0, Lcom/apple/android/music/model/Artwork;->url:Ljava/lang/String;

    if-eqz v0, :cond_2

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    goto :goto_0

    :cond_1
    return-void

    .line 4
    :cond_2
    :goto_0
    iget-object v0, p0, Lcom/apple/android/music/model/BaseContentItem;->artwork:Lcom/apple/android/music/model/Artwork;

    iput-object p1, v0, Lcom/apple/android/music/model/Artwork;->url:Ljava/lang/String;

    const/16 p1, 0xbe

    .line 5
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    return-void
.end method

.method public setImageUrl(Ljava/lang/String;Lcom/apple/android/music/model/ArtworkVariantType;)V
    .locals 1

    .line 6
    sget-object v0, Lcom/apple/android/music/model/ArtworkVariantType;->DEFAULT:Lcom/apple/android/music/model/ArtworkVariantType;

    if-ne p2, v0, :cond_0

    .line 7
    invoke-virtual {p0, p1}, Lcom/apple/android/music/model/BaseContentItem;->setImageUrl(Ljava/lang/String;)V

    return-void

    .line 8
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/model/BaseContentItem;->getImageUrl()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_1

    sget-object v0, Lcom/apple/android/music/model/ArtworkVariantType;->PORTRAIT:Lcom/apple/android/music/model/ArtworkVariantType;

    if-ne p2, v0, :cond_1

    .line 9
    invoke-virtual {p0, p1}, Lcom/apple/android/music/model/BaseContentItem;->setImageUrl(Ljava/lang/String;)V

    .line 10
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/model/BaseContentItem;->alternateImageUrls:Ljava/util/Map;

    invoke-interface {p0, p2, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public setImageUrlCacheKey(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/BaseContentItem;->imageUrlCacheKey:Ljava/lang/String;

    return-void
.end method

.method public setImageUrlCacheKey(Ljava/lang/String;Lcom/apple/android/music/model/ArtworkVariantType;)V
    .locals 1

    .line 2
    sget-object v0, Lcom/apple/android/music/model/ArtworkVariantType;->DEFAULT:Lcom/apple/android/music/model/ArtworkVariantType;

    if-ne p2, v0, :cond_0

    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/model/BaseContentItem;->setImageUrlCacheKey(Ljava/lang/String;)V

    return-void

    .line 4
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/model/BaseContentItem;->alternateImageUrlCacheKeys:Ljava/util/Map;

    invoke-interface {p0, p2, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public setImageUrlWithEditorialType(Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/model/BaseContentItem;->editorialImageUrls:Lw2/b;

    .line 4
    .line 5
    iget-object p0, p0, Lw2/b;->a:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast p0, Ljava/util/Map;

    .line 8
    .line 9
    invoke-interface {p0, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public setInLibrary(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/model/BaseContentItem;->isInLibrary:Z

    .line 2
    .line 3
    const/16 p1, 0xc3

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setIsFromCollaborativeContainer(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/model/BaseContentItem;->isFromCollaborativeContainer:Z

    .line 2
    .line 3
    return-void
.end method

.method public setIsMasteredForItunes(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/model/BaseContentItem;->isMasteredForItunes:Z

    .line 2
    .line 3
    return-void
.end method

.method public setItemCount(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/model/BaseContentItem;->itemCount:I

    .line 2
    .line 3
    return-void
.end method

.method public setItemUUID(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/BaseContentItem;->itemUUID:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setLibraryItemCount(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/model/BaseContentItem;->libraryItemCount:I

    .line 2
    .line 3
    return-void
.end method

.method public setLikeState(I)V
    .locals 0

    .line 1
    return-void
.end method

.method public setLinkExternal(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/model/BaseContentItem;->isLinkExternal:Z

    .line 2
    .line 3
    return-void
.end method

.method public setLoading(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/model/BaseContentItem;->isLoading:Z

    .line 2
    .line 3
    const/16 p1, 0x115

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setNeedsRepair(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/model/BaseContentItem;->needsRepair:Z

    .line 2
    .line 3
    return-void
.end method

.method public setNotes(Lcom/apple/android/music/model/Notes;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/BaseContentItem;->notes:Lcom/apple/android/music/model/Notes;

    .line 2
    .line 3
    return-void
.end method

.method public setPersistentId(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/model/BaseContentItem;->persistentId:J

    .line 2
    .line 3
    return-void
.end method

.method public setPinAction(I)V
    .locals 0

    .line 1
    return-void
.end method

.method public setPlayCount(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/model/BaseContentItem;->playCount:J

    .line 2
    .line 3
    return-void
.end method

.method public setPlaylistItemPersistentId(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/model/BaseContentItem;->playlistItemPersistentId:J

    .line 2
    .line 3
    return-void
.end method

.method public setPosition(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/model/BaseContentItem;->position:I

    .line 2
    .line 3
    return-void
.end method

.method public setPositionInPlaylist(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/model/BaseContentItem;->positionInPlaylist:I

    .line 2
    .line 3
    return-void
.end method

.method public setPositionUUID(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/BaseContentItem;->positionUUID:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setProgress(F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/model/BaseContentItem;->progress:F

    .line 2
    .line 3
    const/16 p1, 0x157

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setRadioStationId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/BaseContentItem;->radioStationId:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setReactionCount(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/model/BaseContentItem;->reactionCount:J

    .line 2
    .line 3
    return-void
.end method

.method public setReportingAdamId(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/model/BaseContentItem;->reportingAdamId:J

    .line 2
    .line 3
    return-void
.end method

.method public setSecondarySubTitle(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/BaseContentItem;->secondarySubTitle:Ljava/lang/String;

    .line 2
    .line 3
    const/16 p1, 0x172

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setSectionName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/BaseContentItem;->sectionName:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setSectionTitle(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/BaseContentItem;->sectionTitle:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setSocialProfileFollowStatus(Lcom/apple/android/music/model/SocialProfileStatus;)V
    .locals 0

    .line 1
    return-void
.end method

.method public setSocialProfileId(Ljava/lang/String;)V
    .locals 0

    .line 1
    return-void
.end method

.method public setSparkle(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/model/BaseContentItem;->hasSparkle:Z

    .line 2
    .line 3
    return-void
.end method

.method public setStrictLibraryInstance(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/model/BaseContentItem;->isStrictLibraryInstance:Z

    .line 2
    .line 3
    return-void
.end method

.method public setSubTitle(Ljava/lang/String;)V
    .locals 0

    .line 1
    return-void
.end method

.method public setTitle(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/BaseContentItem;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setUpdatedWithLibrary(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/model/BaseContentItem;->updatedWithLibrary:Z

    .line 2
    .line 3
    return-void
.end method

.method public setUrl(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/BaseContentItem;->url:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public uniteDataFrom(Lcom/apple/android/music/model/BaseContentItem;)V
    .locals 4

    .line 1
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getPersistentId()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    const-wide/16 v2, 0x0

    .line 6
    .line 7
    cmp-long v0, v0, v2

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getPersistentId()J

    .line 12
    .line 13
    .line 14
    move-result-wide v0

    .line 15
    invoke-virtual {p0, v0, v1}, Lcom/apple/android/music/model/BaseContentItem;->setPersistentId(J)V

    .line 16
    .line 17
    .line 18
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getCollectionPersistentId()J

    .line 19
    .line 20
    .line 21
    move-result-wide v0

    .line 22
    cmp-long v0, v0, v2

    .line 23
    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getCollectionPersistentId()J

    .line 27
    .line 28
    .line 29
    move-result-wide v0

    .line 30
    invoke-virtual {p0, v0, v1}, Lcom/apple/android/music/model/BaseContentItem;->setCollectionPersistentId(J)V

    .line 31
    .line 32
    .line 33
    :cond_1
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getArtistPersistentId()J

    .line 34
    .line 35
    .line 36
    move-result-wide v0

    .line 37
    cmp-long v0, v0, v2

    .line 38
    .line 39
    if-eqz v0, :cond_2

    .line 40
    .line 41
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getArtistPersistentId()J

    .line 42
    .line 43
    .line 44
    move-result-wide v0

    .line 45
    invoke-virtual {p0, v0, v1}, Lcom/apple/android/music/model/BaseContentItem;->setArtistPersistentId(J)V

    .line 46
    .line 47
    .line 48
    :cond_2
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->isInLibrary()Z

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    if-eqz v0, :cond_3

    .line 53
    .line 54
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->isInLibrary()Z

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    invoke-virtual {p0, v0}, Lcom/apple/android/music/model/BaseContentItem;->setInLibrary(Z)V

    .line 59
    .line 60
    .line 61
    :cond_3
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->isDownloaded()Z

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    if-eqz v0, :cond_4

    .line 66
    .line 67
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->isDownloaded()Z

    .line 68
    .line 69
    .line 70
    move-result v0

    .line 71
    invoke-virtual {p0, v0}, Lcom/apple/android/music/model/BaseContentItem;->setDownloaded(Z)V

    .line 72
    .line 73
    .line 74
    :cond_4
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->isDownloading()Z

    .line 75
    .line 76
    .line 77
    move-result v0

    .line 78
    if-eqz v0, :cond_5

    .line 79
    .line 80
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->isDownloading()Z

    .line 81
    .line 82
    .line 83
    move-result v0

    .line 84
    invoke-virtual {p0, v0}, Lcom/apple/android/music/model/BaseContentItem;->setDownloading(Z)V

    .line 85
    .line 86
    .line 87
    :cond_5
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->isEditable()Z

    .line 88
    .line 89
    .line 90
    move-result v0

    .line 91
    if-eqz v0, :cond_6

    .line 92
    .line 93
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->isEditable()Z

    .line 94
    .line 95
    .line 96
    move-result v0

    .line 97
    invoke-virtual {p0, v0}, Lcom/apple/android/music/model/BaseContentItem;->setEditable(Z)V

    .line 98
    .line 99
    .line 100
    :cond_6
    iget-object v0, p1, Lcom/apple/android/music/model/BaseContentItem;->id:Ljava/lang/String;

    .line 101
    .line 102
    if-eqz v0, :cond_7

    .line 103
    .line 104
    invoke-virtual {p0, v0}, Lcom/apple/android/music/model/BaseContentItem;->setId(Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    :cond_7
    iget-object v0, p1, Lcom/apple/android/music/model/BaseContentItem;->url:Ljava/lang/String;

    .line 108
    .line 109
    if-eqz v0, :cond_8

    .line 110
    .line 111
    invoke-virtual {p0, v0}, Lcom/apple/android/music/model/BaseContentItem;->setUrl(Ljava/lang/String;)V

    .line 112
    .line 113
    .line 114
    :cond_8
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseCollectionItemView;->isImpressionEnabled()Z

    .line 115
    .line 116
    .line 117
    move-result v0

    .line 118
    if-eqz v0, :cond_9

    .line 119
    .line 120
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseCollectionItemView;->isImpressionEnabled()Z

    .line 121
    .line 122
    .line 123
    move-result v0

    .line 124
    invoke-virtual {p0, v0}, Lcom/apple/android/music/model/BaseCollectionItemView;->setImpressionEnabled(Z)V

    .line 125
    .line 126
    .line 127
    :cond_9
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getSocialProfileId()Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    if-eqz v0, :cond_a

    .line 132
    .line 133
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getSocialProfileId()Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v0

    .line 137
    invoke-virtual {p0, v0}, Lcom/apple/android/music/model/BaseContentItem;->setSocialProfileId(Ljava/lang/String;)V

    .line 138
    .line 139
    .line 140
    :cond_a
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getNotes()Lcom/apple/android/music/model/Notes;

    .line 141
    .line 142
    .line 143
    move-result-object v0

    .line 144
    if-eqz v0, :cond_b

    .line 145
    .line 146
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getNotes()Lcom/apple/android/music/model/Notes;

    .line 147
    .line 148
    .line 149
    move-result-object v0

    .line 150
    invoke-virtual {p0, v0}, Lcom/apple/android/music/model/BaseContentItem;->setNotes(Lcom/apple/android/music/model/Notes;)V

    .line 151
    .line 152
    .line 153
    :cond_b
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseCollectionItemView;->isSharedPlaylist()Z

    .line 154
    .line 155
    .line 156
    move-result v0

    .line 157
    invoke-virtual {p0, v0}, Lcom/apple/android/music/model/BaseCollectionItemView;->setSharedPlaylist(Z)V

    .line 158
    .line 159
    .line 160
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getPinAction()I

    .line 161
    .line 162
    .line 163
    move-result p1

    .line 164
    invoke-virtual {p0, p1}, Lcom/apple/android/music/model/BaseContentItem;->setPinAction(I)V

    .line 165
    .line 166
    .line 167
    return-void
.end method
