.class public Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzArtistListBean$ArtistsBean$ItemsBean;
.super Lcom/auraudio/music/smartplayer/online/SimpleOnlinePlaylistItem;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzArtistListBean$ArtistsBean;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "ItemsBean"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzArtistListBean$ArtistsBean$ItemsBean$ImageBean;
    }
.end annotation


# instance fields
.field private albums_count:I

.field private id:J

.field private image:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzArtistListBean$ArtistsBean$ItemsBean$ImageBean;

.field private name:Ljava/lang/String;

.field private picture:Ljava/lang/String;

.field private slug:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/online/SimpleOnlinePlaylistItem;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public getAlbumId()Ljava/lang/Object;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public getAlbums_count()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzArtistListBean$ArtistsBean$ItemsBean;->albums_count:I

    .line 2
    .line 3
    return v0
.end method

.method public getArtistId()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzArtistListBean$ArtistsBean$ItemsBean;->id:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getArtistName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzArtistListBean$ArtistsBean$ItemsBean;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getContentId()Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-wide v1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzArtistListBean$ArtistsBean$ItemsBean;->id:J

    .line 7
    .line 8
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    const-string v1, ""

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    return-object v0
.end method

.method public getCover()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzArtistListBean$ArtistsBean$ItemsBean;->image:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzArtistListBean$ArtistsBean$ItemsBean$ImageBean;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzArtistListBean$ArtistsBean$ItemsBean$ImageBean;->getMedium()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0

    .line 10
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzArtistListBean$ArtistsBean$ItemsBean;->picture:Ljava/lang/String;

    .line 11
    .line 12
    return-object v0
.end method

.method public getId()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzArtistListBean$ArtistsBean$ItemsBean;->id:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getImage()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzArtistListBean$ArtistsBean$ItemsBean$ImageBean;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzArtistListBean$ArtistsBean$ItemsBean;->image:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzArtistListBean$ArtistsBean$ItemsBean$ImageBean;

    .line 2
    .line 3
    return-object v0
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzArtistListBean$ArtistsBean$ItemsBean;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getPicture()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzArtistListBean$ArtistsBean$ItemsBean;->picture:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getSlug()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzArtistListBean$ArtistsBean$ItemsBean;->slug:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getTitle()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzArtistListBean$ArtistsBean$ItemsBean;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public setAlbums_count(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzArtistListBean$ArtistsBean$ItemsBean;->albums_count:I

    .line 2
    .line 3
    return-void
.end method

.method public setId(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzArtistListBean$ArtistsBean$ItemsBean;->id:J

    .line 2
    .line 3
    return-void
.end method

.method public setImage(Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzArtistListBean$ArtistsBean$ItemsBean$ImageBean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzArtistListBean$ArtistsBean$ItemsBean;->image:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzArtistListBean$ArtistsBean$ItemsBean$ImageBean;

    .line 2
    .line 3
    return-void
.end method

.method public setName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzArtistListBean$ArtistsBean$ItemsBean;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setPicture(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzArtistListBean$ArtistsBean$ItemsBean;->picture:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setSlug(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzArtistListBean$ArtistsBean$ItemsBean;->slug:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
