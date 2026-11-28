.class public Lcom/apple/android/music/model/Playlist;
.super Lcom/apple/android/music/model/PlaylistCollectionItem;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/model/CollectionChildrenSource;


# instance fields
.field private cloudId:Ljava/lang/String;

.field private cloudLibraryUniversalId:Ljava/lang/String;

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

.field private globalId:Ljava/lang/String;

.field private libraryTrackCount:I

.field public playlistId:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "playlistId"
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/model/PlaylistCollectionItem;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    .line 5
    .line 6
    iput-object v0, p0, Lcom/apple/android/music/model/Playlist;->editorialVideos:Ljava/util/Map;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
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

.method public getCloudId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/Playlist;->cloudId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getCloudLibraryUniversalId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/Playlist;->cloudLibraryUniversalId:Ljava/lang/String;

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
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/model/Notes;->getStandardNotes()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0

    .line 10
    :cond_0
    invoke-super {p0}, Lcom/apple/android/music/model/BaseContentItem;->getDescription()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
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
    iget-object p0, p0, Lcom/apple/android/music/model/Playlist;->editorialVideos:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public getGlobalId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/Playlist;->globalId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getLibraryTrackCount()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/model/Playlist;->libraryTrackCount:I

    .line 2
    .line 3
    return p0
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
    invoke-super {p0}, Lcom/apple/android/music/model/BaseContentItem;->getDescription()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method

.method public getTitle()Ljava/lang/String;
    .locals 2

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/model/BaseContentItem;->getTitle()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-super {p0}, Lcom/apple/android/music/model/BaseContentItem;->getTitle()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    const/16 v0, 0x3f

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-static {p0, v0, v1, v1}, Landroid/text/Html;->fromHtml(Ljava/lang/String;ILandroid/text/Html$ImageGetter;Landroid/text/Html$TagHandler;)Landroid/text/Spanned;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0

    .line 23
    :cond_0
    invoke-super {p0}, Lcom/apple/android/music/model/BaseContentItem;->getTitle()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    return-object p0
.end method

.method public getTrackCount()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->childrenIds:Ljava/util/List;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-interface {p0}, Ljava/util/List;->size()I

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
    iput-object p1, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;->children:Ljava/util/Map;

    .line 2
    .line 3
    return-void
.end method

.method public setCloudId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/Playlist;->cloudId:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setCloudLibraryUniversalId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/Playlist;->cloudLibraryUniversalId:Ljava/lang/String;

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
    iput-object p1, p0, Lcom/apple/android/music/model/Playlist;->editorialVideos:Ljava/util/Map;

    .line 2
    .line 3
    return-void
.end method

.method public setGlobalId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/Playlist;->globalId:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setLibraryTrackCount(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/model/Playlist;->libraryTrackCount:I

    .line 2
    .line 3
    return-void
.end method

.method public uniteDataFrom(Lcom/apple/android/music/model/BaseContentItem;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/model/PlaylistCollectionItem;->uniteDataFrom(Lcom/apple/android/music/model/BaseContentItem;)V

    .line 2
    .line 3
    .line 4
    instance-of v0, p1, Lcom/apple/android/music/model/Playlist;

    .line 5
    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    check-cast p1, Lcom/apple/android/music/model/Playlist;

    .line 9
    .line 10
    iget-object v0, p1, Lcom/apple/android/music/model/Playlist;->playlistId:Ljava/lang/String;

    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    iput-object v0, p0, Lcom/apple/android/music/model/Playlist;->playlistId:Ljava/lang/String;

    .line 15
    .line 16
    :cond_0
    iget-object p1, p1, Lcom/apple/android/music/model/Playlist;->cloudId:Ljava/lang/String;

    .line 17
    .line 18
    if-eqz p1, :cond_1

    .line 19
    .line 20
    iput-object p1, p0, Lcom/apple/android/music/model/Playlist;->cloudId:Ljava/lang/String;

    .line 21
    .line 22
    :cond_1
    return-void
.end method
