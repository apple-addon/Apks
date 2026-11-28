.class public Lcom/apple/android/music/model/Album;
.super Lcom/apple/android/music/model/AlbumCollectionItem;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/model/CollectionChildrenSource;


# instance fields
.field private artistUrl:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "artistUrl"
    .end annotation
.end field

.field private children:Ljava/util/Map;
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

.field private childrenIds:Ljava/util/List;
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

.field private editorialVideos:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field private hasPrimaryArtist:Z

.field private setImageOnChildren:Z


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/model/AlbumCollectionItem;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 5
    .line 6
    iput-object v0, p0, Lcom/apple/android/music/model/Album;->childrenIds:Ljava/util/List;

    .line 7
    .line 8
    sget-object v0, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    .line 9
    .line 10
    iput-object v0, p0, Lcom/apple/android/music/model/Album;->children:Ljava/util/Map;

    .line 11
    .line 12
    iput-object v0, p0, Lcom/apple/android/music/model/Album;->editorialVideos:Ljava/util/Map;

    .line 13
    .line 14
    return-void
.end method

.method public static isRepresentingMediaType(Lcom/apple/android/music/model/CollectionItemView;I)Z
    .locals 2

    .line 1
    instance-of v0, p0, Lcom/apple/android/music/model/extensions/Delegator;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p0, Lcom/apple/android/music/model/extensions/Delegator;

    .line 6
    .line 7
    invoke-interface {p0}, Lcom/apple/android/music/model/extensions/Delegator;->getDelegate()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    instance-of v0, p0, Lcom/apple/android/music/model/CollectionItemView;

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    check-cast p0, Lcom/apple/android/music/model/CollectionItemView;

    .line 16
    .line 17
    invoke-static {p0, p1}, Lcom/apple/android/music/model/Album;->isRepresentingMediaType(Lcom/apple/android/music/model/CollectionItemView;I)Z

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    return p0

    .line 22
    :cond_0
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    const/4 v1, 0x3

    .line 27
    if-ne v0, v1, :cond_1

    .line 28
    .line 29
    instance-of v0, p0, Lcom/apple/android/music/model/AlbumCollectionItem;

    .line 30
    .line 31
    if-eqz v0, :cond_1

    .line 32
    .line 33
    check-cast p0, Lcom/apple/android/music/model/AlbumCollectionItem;

    .line 34
    .line 35
    invoke-virtual {p0}, Lcom/apple/android/music/model/BaseContentItem;->getItemCount()I

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    const/4 v1, 0x1

    .line 40
    if-ne v0, v1, :cond_1

    .line 41
    .line 42
    invoke-virtual {p0}, Lcom/apple/android/music/model/AlbumCollectionItem;->getAlbumMediaType()I

    .line 43
    .line 44
    .line 45
    move-result p0

    .line 46
    if-ne p0, p1, :cond_1

    .line 47
    .line 48
    return v1

    .line 49
    :cond_1
    const/4 p0, 0x0

    .line 50
    return p0
.end method


# virtual methods
.method public getArtistUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/Album;->artistUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getChildren()Ljava/util/Map;
    .locals 3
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
    iget-boolean v0, p0, Lcom/apple/android/music/model/Album;->setImageOnChildren:Z

    .line 2
    .line 3
    if-nez v0, :cond_3

    .line 4
    .line 5
    iget-object v0, p0, Lcom/apple/android/music/model/Album;->children:Ljava/util/Map;

    .line 6
    .line 7
    invoke-interface {v0}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_2

    .line 20
    .line 21
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    check-cast v1, Lcom/apple/android/music/model/CollectionItemView;

    .line 26
    .line 27
    invoke-interface {v1}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrl()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    if-nez v2, :cond_0

    .line 32
    .line 33
    iget-object v2, p0, Lcom/apple/android/music/model/BaseContentItem;->artwork:Lcom/apple/android/music/model/Artwork;

    .line 34
    .line 35
    if-eqz v2, :cond_1

    .line 36
    .line 37
    iget-object v2, v2, Lcom/apple/android/music/model/Artwork;->url:Ljava/lang/String;

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    const/4 v2, 0x0

    .line 41
    :goto_1
    invoke-interface {v1, v2}, Lcom/apple/android/music/model/CollectionItemView;->setImageUrl(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    iget-object v2, p0, Lcom/apple/android/music/model/BaseContentItem;->artwork:Lcom/apple/android/music/model/Artwork;

    .line 45
    .line 46
    iget-object v2, v2, Lcom/apple/android/music/model/Artwork;->bgColor:Ljava/lang/String;

    .line 47
    .line 48
    invoke-interface {v1, v2}, Lcom/apple/android/music/model/CollectionItemView;->setArtworkBGColor(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_2
    const/4 v0, 0x1

    .line 53
    iput-boolean v0, p0, Lcom/apple/android/music/model/Album;->setImageOnChildren:Z

    .line 54
    .line 55
    :cond_3
    iget-object p0, p0, Lcom/apple/android/music/model/Album;->children:Ljava/util/Map;

    .line 56
    .line 57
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
    iget-object p0, p0, Lcom/apple/android/music/model/Album;->childrenIds:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public getDescription()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/model/BaseContentItem;->notes:Lcom/apple/android/music/model/Notes;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/model/Notes;->getStandardNotes()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/model/BaseContentItem;->notes:Lcom/apple/android/music/model/Notes;

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/model/Notes;->getStandardNotes()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0

    .line 18
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/model/BaseContentItem;->notes:Lcom/apple/android/music/model/Notes;

    .line 19
    .line 20
    invoke-virtual {v0}, Lcom/apple/android/music/model/Notes;->getShortNotes()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    iget-object p0, p0, Lcom/apple/android/music/model/BaseContentItem;->notes:Lcom/apple/android/music/model/Notes;

    .line 27
    .line 28
    invoke-virtual {p0}, Lcom/apple/android/music/model/Notes;->getShortNotes()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    return-object p0

    .line 33
    :cond_1
    invoke-super {p0}, Lcom/apple/android/music/model/BaseContentItem;->getDescription()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    return-object p0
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
    iget-object p0, p0, Lcom/apple/android/music/model/Album;->editorialVideos:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public getTrackCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/model/Album;->childrenIds:Ljava/util/List;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/model/Album;->childrenIds:Ljava/util/List;

    .line 12
    .line 13
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    return p0

    .line 18
    :cond_0
    invoke-super {p0}, Lcom/apple/android/music/model/AlbumCollectionItem;->getTrackCount()I

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    return p0
.end method

.method public isHasPrimaryArtist()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/model/Album;->hasPrimaryArtist:Z

    .line 2
    .line 3
    return p0
.end method

.method public setArtistUrl(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/Album;->artistUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setChildren(Ljava/util/Map;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/model/CollectionItemView;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/Album;->children:Ljava/util/Map;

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
    iput-object p1, p0, Lcom/apple/android/music/model/Album;->childrenIds:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method

.method public setEditorialVideos(Ljava/util/Map;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/Album;->editorialVideos:Ljava/util/Map;

    .line 2
    .line 3
    return-void
.end method

.method public setHasPrimaryArtist(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/model/Album;->hasPrimaryArtist:Z

    .line 2
    .line 3
    return-void
.end method
