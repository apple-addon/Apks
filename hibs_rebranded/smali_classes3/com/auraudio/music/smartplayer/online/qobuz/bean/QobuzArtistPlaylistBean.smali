.class public Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzArtistPlaylistBean;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/online/onlinesource/b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzArtistPlaylistBean$ImageBean;,
        Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzArtistPlaylistBean$ItemsBean;
    }
.end annotation


# instance fields
.field private albums_as_primary_artist_count:I

.field private albums_as_primary_composer_count:I

.field private albums_count:I

.field private biography:Ljava/lang/Object;

.field private id:J

.field private image:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzArtistPlaylistBean$ImageBean;

.field private information:Ljava/lang/String;

.field private name:Ljava/lang/String;

.field private picture:Ljava/lang/String;

.field private playlists:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzArtistPlaylistBean$ItemsBean;",
            ">;"
        }
    .end annotation
.end field

.field private similar_artist_ids:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation
.end field

.field private slug:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public getAlbums_as_primary_artist_count()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzArtistPlaylistBean;->albums_as_primary_artist_count:I

    .line 2
    .line 3
    return v0
.end method

.method public getAlbums_as_primary_composer_count()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzArtistPlaylistBean;->albums_as_primary_composer_count:I

    .line 2
    .line 3
    return v0
.end method

.method public getAlbums_count()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzArtistPlaylistBean;->albums_count:I

    .line 2
    .line 3
    return v0
.end method

.method public getBiography()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzArtistPlaylistBean;->biography:Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method

.method public getId()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzArtistPlaylistBean;->id:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getImage()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzArtistPlaylistBean$ImageBean;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzArtistPlaylistBean;->image:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzArtistPlaylistBean$ImageBean;

    .line 2
    .line 3
    return-object v0
.end method

.method public getInformation()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzArtistPlaylistBean;->information:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getItem(I)Lcom/auraudio/music/online/onlinesource/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzArtistPlaylistBean;->playlists:Ljava/util/List;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Lcom/auraudio/music/online/onlinesource/a;

    .line 10
    .line 11
    return-object p1

    .line 12
    :cond_0
    const/4 p1, 0x0

    .line 13
    return-object p1
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzArtistPlaylistBean;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getPicture()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzArtistPlaylistBean;->picture:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getPlaylists()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzArtistPlaylistBean$ItemsBean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzArtistPlaylistBean;->playlists:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public getSimilar_artist_ids()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzArtistPlaylistBean;->similar_artist_ids:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public getSize()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzArtistPlaylistBean;->playlists:Ljava/util/List;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    return v0
.end method

.method public getSlug()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzArtistPlaylistBean;->slug:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getTotalNumberOfItems()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzArtistPlaylistBean;->playlists:Ljava/util/List;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    return v0
.end method

.method public setAlbums_as_primary_artist_count(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzArtistPlaylistBean;->albums_as_primary_artist_count:I

    .line 2
    .line 3
    return-void
.end method

.method public setAlbums_as_primary_composer_count(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzArtistPlaylistBean;->albums_as_primary_composer_count:I

    .line 2
    .line 3
    return-void
.end method

.method public setAlbums_count(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzArtistPlaylistBean;->albums_count:I

    .line 2
    .line 3
    return-void
.end method

.method public setBiography(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzArtistPlaylistBean;->biography:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public setId(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzArtistPlaylistBean;->id:J

    .line 2
    .line 3
    return-void
.end method

.method public setImage(Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzArtistPlaylistBean$ImageBean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzArtistPlaylistBean;->image:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzArtistPlaylistBean$ImageBean;

    .line 2
    .line 3
    return-void
.end method

.method public setInformation(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzArtistPlaylistBean;->information:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzArtistPlaylistBean;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setPicture(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzArtistPlaylistBean;->picture:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setPlaylists(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzArtistPlaylistBean$ItemsBean;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzArtistPlaylistBean;->playlists:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method

.method public setSimilar_artist_ids(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Long;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzArtistPlaylistBean;->similar_artist_ids:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method

.method public setSlug(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzArtistPlaylistBean;->slug:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
