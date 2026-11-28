.class public Lcom/apple/android/music/model/PlaylistCollectionItem;
.super Lcom/apple/android/music/model/BaseContentItem;
.source "MusicApp"


# static fields
.field public static EDITORIAL:Ljava/lang/String; = "editorial"

.field public static EXTERNAL:Ljava/lang/String; = "external"


# instance fields
.field private artworkTrackIds:[Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "artworkTrackIds"
    .end annotation
.end field

.field private transient artworkTracksUrls:Ljava/util/Map;
    .annotation runtime Lcom/google/gson/annotations/JsonAdapter;
        value = Lcom/apple/android/music/typeadapter/ArtworkTracksTypeAdapter;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "artworkTracks"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private availableSortDescriptors:[I

.field protected children:Ljava/util/Map;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "children"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/model/CollectionItemView;",
            ">;"
        }
    .end annotation
.end field

.field childrenIds:Ljava/util/List;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "childrenIds"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private collaborationInviteExpiry:J

.field private collaborationInviteType:I

.field private collaborationInviteUrl:Ljava/lang/String;

.field private coverArtworkRecipe:Lcom/apple/android/music/model/CoverArtworkRecipe;

.field private curatorId:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "curatorId"
    .end annotation
.end field

.field private curatorName:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "curatorName"
    .end annotation
.end field

.field private curatorUrl:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "curatorUrl"
    .end annotation
.end field

.field private dateCreated:Ljava/util/Date;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "dateCreated"
    .end annotation
.end field

.field private hasCloudArtwork:Z

.field private transient hasTrackBadges:Z
    .annotation runtime Lcom/google/gson/annotations/JsonAdapter;
        value = Lcom/apple/android/music/model/HasTrackBadgesTypeAdapter;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "decorations"
    .end annotation
.end field

.field private imageUrls:[Ljava/lang/String;

.field private isChart:Z
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "isChart"
    .end annotation
.end field

.field private isCollaborative:Z

.field private isCollaborativeInCatalog:Z

.field private isFavoritesPlaylist:Z

.field private isFolder:Z

.field private isOwner:Z

.field private isPartial:Z

.field private isPersonalMix:Z
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "isPersonalMix"
    .end annotation
.end field

.field private isPublic:Z
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation
.end field

.field private isShared:Z

.field private isSmart:Z

.field private isSmartGenius:Z

.field private lastDatePlayed:Ljava/util/Date;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "lastDatePlayed"
    .end annotation
.end field

.field private lastModifiedDate:Ljava/util/Date;
    .annotation runtime Lcom/google/gson/annotations/JsonAdapter;
        value = Lcom/apple/android/music/typeadapter/ReleaseDateTypeAdapter;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "lastModifiedDate"
    .end annotation
.end field

.field private libraryPlaylistId:Ljava/lang/String;

.field private likeState:I

.field private nonCollaborativeTracksCount:J

.field private parentPersistentId:J

.field private personalMixSortKey:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "personalMixSortKey"
    .end annotation
.end field

.field private pinAction:I

.field private playlistCuratorType:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "playlistType"
    .end annotation
.end field

.field private shareable:Z

.field private socialProfileId:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "socialProfileId"
    .end annotation
.end field

.field private sortDescriptor:I

.field private sortOrder:I

.field private subTitle:Ljava/lang/String;

.field private subscribed:Z

.field private versionHash:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "versionHash"
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x4

    .line 2
    invoke-direct {p0, v0}, Lcom/apple/android/music/model/BaseContentItem;-><init>(I)V

    .line 3
    .line 4
    .line 5
    sget-object v0, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    .line 6
    .line 7
    iput-object v0, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->children:Ljava/util/Map;

    .line 8
    .line 9
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 10
    .line 11
    iput-object v0, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->childrenIds:Ljava/util/List;

    .line 12
    .line 13
    const/4 v0, 0x1

    .line 14
    iput-boolean v0, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->shareable:Z

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public getAvailableSortDescriptors()[I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->availableSortDescriptors:[I

    .line 2
    .line 3
    return-object p0
.end method

.method public getCaption()Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public getChildren()Ljava/util/Map;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/model/CollectionItemView;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->children:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public getChildrenIds()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->childrenIds:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public getCollaborationInviteExpiry()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->collaborationInviteExpiry:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getCollaborationInviteType()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->collaborationInviteType:I

    .line 2
    .line 3
    return p0
.end method

.method public getCollaborationInviteUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->collaborationInviteUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getCoverArtworkRecipe()Lcom/apple/android/music/model/CoverArtworkRecipe;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->coverArtworkRecipe:Lcom/apple/android/music/model/CoverArtworkRecipe;

    .line 2
    .line 3
    return-object p0
.end method

.method public getCuratorId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->curatorId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getCuratorName()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->curatorName:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getCuratorUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->curatorUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getDateCreated()Ljava/util/Date;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->dateCreated:Ljava/util/Date;

    .line 2
    .line 3
    return-object p0
.end method

.method public getImageUrls()[Ljava/lang/String;
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->imageUrls:[Ljava/lang/String;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->artworkTrackIds:[Ljava/lang/String;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v1, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->artworkTracksUrls:Ljava/util/Map;

    .line 10
    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    array-length v1, v0

    .line 14
    new-array v1, v1, [Ljava/lang/String;

    .line 15
    .line 16
    iput-object v1, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->imageUrls:[Ljava/lang/String;

    .line 17
    .line 18
    array-length v1, v0

    .line 19
    const/4 v2, 0x0

    .line 20
    move v3, v2

    .line 21
    :goto_0
    if-ge v2, v1, :cond_0

    .line 22
    .line 23
    aget-object v4, v0, v2

    .line 24
    .line 25
    iget-object v5, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->artworkTracksUrls:Ljava/util/Map;

    .line 26
    .line 27
    invoke-interface {v5, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v4

    .line 31
    check-cast v4, Ljava/lang/String;

    .line 32
    .line 33
    iget-object v5, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->imageUrls:[Ljava/lang/String;

    .line 34
    .line 35
    add-int/lit8 v6, v3, 0x1

    .line 36
    .line 37
    aput-object v4, v5, v3

    .line 38
    .line 39
    add-int/lit8 v2, v2, 0x1

    .line 40
    .line 41
    move v3, v6

    .line 42
    goto :goto_0

    .line 43
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->imageUrls:[Ljava/lang/String;

    .line 44
    .line 45
    return-object p0
.end method

.method public getIsCollaborativeInCatalog()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->isCollaborativeInCatalog:Z

    .line 2
    .line 3
    return p0
.end method

.method public getIsPartial()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->isPartial:Z

    .line 2
    .line 3
    return p0
.end method

.method public getLastDatePlayed()Ljava/util/Date;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->lastDatePlayed:Ljava/util/Date;

    .line 2
    .line 3
    return-object p0
.end method

.method public getLastModifiedDate()Ljava/util/Date;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->lastModifiedDate:Ljava/util/Date;

    .line 2
    .line 3
    return-object p0
.end method

.method public getLibraryPlaylistId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->libraryPlaylistId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getLikeState()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->likeState:I

    .line 2
    .line 3
    return p0
.end method

.method public getNonCollaborativeTracksCount()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->nonCollaborativeTracksCount:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getParentPersistentId()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->parentPersistentId:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getPersonalMixSortKey()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->personalMixSortKey:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getPinAction()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->pinAction:I

    .line 2
    .line 3
    return p0
.end method

.method public getPlaylistCuratorType()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->playlistCuratorType:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getShortUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/BaseContentItem;->url:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getSocialProfileId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->socialProfileId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getSortDescriptor()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->sortDescriptor:I

    .line 2
    .line 3
    return p0
.end method

.method public getSortOrder()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->sortOrder:I

    .line 2
    .line 3
    return p0
.end method

.method public getSubTitle()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->subTitle:Ljava/lang/String;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->curatorName:Ljava/lang/String;

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    return-object v0
.end method

.method public getVersionHash()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->versionHash:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public hasTrackBadges()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->hasTrackBadges:Z

    .line 2
    .line 3
    return p0
.end method

.method public isChart()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->isChart:Z

    .line 2
    .line 3
    return p0
.end method

.method public isCollaborative()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->isCollaborative:Z

    .line 2
    .line 3
    return p0
.end method

.method public isExplicit()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public isFavoritesPlaylist()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->isFavoritesPlaylist:Z

    .line 2
    .line 3
    return p0
.end method

.method public isFolder()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->isFolder:Z

    .line 2
    .line 3
    return p0
.end method

.method public isHasCloudArtwork()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->hasCloudArtwork:Z

    .line 2
    .line 3
    return p0
.end method

.method public isOwner()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->isOwner:Z

    .line 2
    .line 3
    return p0
.end method

.method public isPersonalMix()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->isPersonalMix:Z

    .line 2
    .line 3
    return p0
.end method

.method public isPlayableContent()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public isPublic()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->isPublic:Z

    .line 2
    .line 3
    return p0
.end method

.method public isShareable()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->shareable:Z

    .line 2
    .line 3
    return p0
.end method

.method public isSharedPlaylist()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->isShared:Z

    .line 2
    .line 3
    return p0
.end method

.method public isSmart()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->isSmart:Z

    .line 2
    .line 3
    return p0
.end method

.method public isSmartGenius()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->isSmartGenius:Z

    .line 2
    .line 3
    return p0
.end method

.method public isSubscribed()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->subscribed:Z

    .line 2
    .line 3
    return p0
.end method

.method public isUserCreatedPlaylist()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->isSmart:Z

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-boolean v0, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->isFolder:Z

    .line 6
    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    iget-boolean v0, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->isSmartGenius:Z

    .line 10
    .line 11
    if-nez v0, :cond_1

    .line 12
    .line 13
    iget-boolean v0, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->isOwner:Z

    .line 14
    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    iget-boolean v0, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->isCollaborative:Z

    .line 18
    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/model/BaseContentItem;->isEditable()Z

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    if-eqz p0, :cond_1

    .line 26
    .line 27
    const/4 p0, 0x1

    .line 28
    return p0

    .line 29
    :cond_1
    const/4 p0, 0x0

    .line 30
    return p0
.end method

.method public setAvailableSortDescriptors([I)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->availableSortDescriptors:[I

    .line 2
    .line 3
    return-void
.end method

.method public setChart(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->isChart:Z

    .line 2
    .line 3
    return-void
.end method

.method public setChildrenIds(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->childrenIds:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method

.method public setCollaborationInviteExpiry(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->collaborationInviteExpiry:J

    .line 2
    .line 3
    return-void
.end method

.method public setCollaborationInviteType(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->collaborationInviteType:I

    .line 2
    .line 3
    return-void
.end method

.method public setCollaborationInviteUrl(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->collaborationInviteUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setCoverArtworkRecipe(Lcom/apple/android/music/model/CoverArtworkRecipe;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->coverArtworkRecipe:Lcom/apple/android/music/model/CoverArtworkRecipe;

    .line 2
    .line 3
    return-void
.end method

.method public setCuratorId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->curatorId:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setCuratorName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->curatorName:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setCuratorUrl(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->curatorUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setDateCreated(Ljava/util/Date;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->dateCreated:Ljava/util/Date;

    .line 2
    .line 3
    return-void
.end method

.method public setFavoritesPlaylist(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->isFavoritesPlaylist:Z

    .line 2
    .line 3
    return-void
.end method

.method public setHasCloudArtwork(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->hasCloudArtwork:Z

    .line 2
    .line 3
    return-void
.end method

.method public setImageUrls([Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->imageUrls:[Ljava/lang/String;

    .line 2
    .line 3
    const/16 p1, 0xbf

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setIsCollaborative(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->isCollaborative:Z

    .line 2
    .line 3
    return-void
.end method

.method public setIsCollaborativeInCatalog(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->isCollaborativeInCatalog:Z

    .line 2
    .line 3
    return-void
.end method

.method public setIsFolder(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->isFolder:Z

    .line 2
    .line 3
    return-void
.end method

.method public setIsPartial(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->isPartial:Z

    .line 2
    .line 3
    return-void
.end method

.method public setIsPublic(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->isPublic:Z

    .line 2
    .line 3
    return-void
.end method

.method public setIsSmartGenius(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->isSmartGenius:Z

    .line 2
    .line 3
    return-void
.end method

.method public setLastDatePlayed(Ljava/util/Date;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->lastDatePlayed:Ljava/util/Date;

    .line 2
    .line 3
    return-void
.end method

.method public setLastModifiedDate(Ljava/util/Date;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->lastModifiedDate:Ljava/util/Date;

    .line 2
    .line 3
    return-void
.end method

.method public setLikeState(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->likeState:I

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public setNonCollaborativeTracksCount(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->nonCollaborativeTracksCount:J

    .line 2
    .line 3
    return-void
.end method

.method public setOwner(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->isOwner:Z

    .line 2
    .line 3
    return-void
.end method

.method public setParentPersistentId(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->parentPersistentId:J

    .line 2
    .line 3
    return-void
.end method

.method public setPersonalMix(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->isPersonalMix:Z

    .line 2
    .line 3
    return-void
.end method

.method public setPersonalMixSortKey(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->personalMixSortKey:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setPinAction(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->pinAction:I

    .line 2
    .line 3
    return-void
.end method

.method public setPlaylistCuratorType(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->playlistCuratorType:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setShareable(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->shareable:Z

    .line 2
    .line 3
    return-void
.end method

.method public setSharedPlaylist(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->isShared:Z

    .line 2
    .line 3
    const/16 p1, 0x17a

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setSmart(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->isSmart:Z

    .line 2
    .line 3
    return-void
.end method

.method public setSocialProfileId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->socialProfileId:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setSortDescriptor(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->sortDescriptor:I

    .line 2
    .line 3
    return-void
.end method

.method public setSortOrder(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->sortOrder:I

    .line 2
    .line 3
    return-void
.end method

.method public setSubTitle(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->subTitle:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setSubscribed(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->subscribed:Z

    .line 2
    .line 3
    return-void
.end method

.method public setVersionHash(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->versionHash:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public uniteDataFrom(Lcom/apple/android/music/model/BaseContentItem;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/model/BaseContentItem;->uniteDataFrom(Lcom/apple/android/music/model/BaseContentItem;)V

    .line 2
    .line 3
    .line 4
    instance-of v0, p1, Lcom/apple/android/music/model/PlaylistCollectionItem;

    .line 5
    .line 6
    if-eqz v0, :cond_7

    .line 7
    .line 8
    check-cast p1, Lcom/apple/android/music/model/PlaylistCollectionItem;

    .line 9
    .line 10
    invoke-virtual {p1}, Lcom/apple/android/music/model/PlaylistCollectionItem;->getLikeState()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-virtual {p1}, Lcom/apple/android/music/model/PlaylistCollectionItem;->getLikeState()I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    invoke-virtual {p0, v0}, Lcom/apple/android/music/model/PlaylistCollectionItem;->setLikeState(I)V

    .line 21
    .line 22
    .line 23
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/model/PlaylistCollectionItem;->isOwner()Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    invoke-virtual {p1}, Lcom/apple/android/music/model/PlaylistCollectionItem;->isOwner()Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    invoke-virtual {p0, v0}, Lcom/apple/android/music/model/PlaylistCollectionItem;->setOwner(Z)V

    .line 34
    .line 35
    .line 36
    :cond_1
    iget-object v0, p1, Lcom/apple/android/music/model/PlaylistCollectionItem;->artworkTrackIds:[Ljava/lang/String;

    .line 37
    .line 38
    if-eqz v0, :cond_2

    .line 39
    .line 40
    iput-object v0, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->artworkTrackIds:[Ljava/lang/String;

    .line 41
    .line 42
    :cond_2
    iget-object v0, p1, Lcom/apple/android/music/model/PlaylistCollectionItem;->lastModifiedDate:Ljava/util/Date;

    .line 43
    .line 44
    if-eqz v0, :cond_3

    .line 45
    .line 46
    iput-object v0, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->lastModifiedDate:Ljava/util/Date;

    .line 47
    .line 48
    :cond_3
    iget-object v0, p1, Lcom/apple/android/music/model/PlaylistCollectionItem;->playlistCuratorType:Ljava/lang/String;

    .line 49
    .line 50
    if-eqz v0, :cond_4

    .line 51
    .line 52
    iput-object v0, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->playlistCuratorType:Ljava/lang/String;

    .line 53
    .line 54
    :cond_4
    invoke-virtual {p1}, Lcom/apple/android/music/model/PlaylistCollectionItem;->getCuratorUrl()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    if-eqz v0, :cond_5

    .line 59
    .line 60
    invoke-virtual {p1}, Lcom/apple/android/music/model/PlaylistCollectionItem;->getCuratorUrl()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    iput-object v0, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->curatorUrl:Ljava/lang/String;

    .line 65
    .line 66
    :cond_5
    invoke-virtual {p1}, Lcom/apple/android/music/model/PlaylistCollectionItem;->getPlaylistCuratorType()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    if-eqz v0, :cond_6

    .line 71
    .line 72
    invoke-virtual {p1}, Lcom/apple/android/music/model/PlaylistCollectionItem;->getPlaylistCuratorType()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    iput-object v0, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->playlistCuratorType:Ljava/lang/String;

    .line 77
    .line 78
    :cond_6
    invoke-virtual {p1}, Lcom/apple/android/music/model/PlaylistCollectionItem;->isSubscribed()Z

    .line 79
    .line 80
    .line 81
    move-result v0

    .line 82
    invoke-virtual {p0, v0}, Lcom/apple/android/music/model/PlaylistCollectionItem;->setSubscribed(Z)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {p1}, Lcom/apple/android/music/model/PlaylistCollectionItem;->isShareable()Z

    .line 86
    .line 87
    .line 88
    move-result v0

    .line 89
    invoke-virtual {p0, v0}, Lcom/apple/android/music/model/PlaylistCollectionItem;->setShareable(Z)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {p1}, Lcom/apple/android/music/model/PlaylistCollectionItem;->isSharedPlaylist()Z

    .line 93
    .line 94
    .line 95
    move-result v0

    .line 96
    invoke-virtual {p0, v0}, Lcom/apple/android/music/model/PlaylistCollectionItem;->setSharedPlaylist(Z)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {p1}, Lcom/apple/android/music/model/PlaylistCollectionItem;->isPublic()Z

    .line 100
    .line 101
    .line 102
    move-result p1

    .line 103
    invoke-virtual {p0, p1}, Lcom/apple/android/music/model/PlaylistCollectionItem;->setIsPublic(Z)V

    .line 104
    .line 105
    .line 106
    :cond_7
    return-void
.end method
