.class public Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavArtistListBean$ArtistsBean$ItemBean;
.super Lcom/auraudio/music/smartplayer/online/SimpleOnlinePlaylistItem;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavArtistListBean$ArtistsBean;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "ItemBean"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavArtistListBean$ArtistsBean$ItemBean$ImageBean;
    }
.end annotation


# instance fields
.field private albums_count:I

.field private favorited_at:J

.field private id:J

.field private image:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavArtistListBean$ArtistsBean$ItemBean$ImageBean;

.field private name:Ljava/lang/String;

.field private picture:Ljava/lang/String;

.field private slug:Ljava/lang/String;

.field final synthetic this$0:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavArtistListBean$ArtistsBean;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavArtistListBean$ArtistsBean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavArtistListBean$ArtistsBean$ItemBean;->this$0:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavArtistListBean$ArtistsBean;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/online/SimpleOnlinePlaylistItem;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public getAlbums_count()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavArtistListBean$ArtistsBean$ItemBean;->albums_count:I

    .line 2
    .line 3
    return v0
.end method

.method public getArtistId()J
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavArtistListBean$ArtistsBean$ItemBean;->getId()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    return-wide v0
.end method

.method public getArtistName()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavArtistListBean$ArtistsBean$ItemBean;->getName()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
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
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavArtistListBean$ArtistsBean$ItemBean;->getId()J

    .line 7
    .line 8
    .line 9
    move-result-wide v1

    .line 10
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, ""

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    return-object v0
.end method

.method public getCover()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavArtistListBean$ArtistsBean$ItemBean;->getPicture()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public getFavorited_at()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavArtistListBean$ArtistsBean$ItemBean;->favorited_at:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getId()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavArtistListBean$ArtistsBean$ItemBean;->id:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getImage()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavArtistListBean$ArtistsBean$ItemBean$ImageBean;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavArtistListBean$ArtistsBean$ItemBean;->image:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavArtistListBean$ArtistsBean$ItemBean$ImageBean;

    .line 2
    .line 3
    return-object v0
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavArtistListBean$ArtistsBean$ItemBean;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getPicture()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavArtistListBean$ArtistsBean$ItemBean;->image:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavArtistListBean$ArtistsBean$ItemBean$ImageBean;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavArtistListBean$ArtistsBean$ItemBean$ImageBean;->getMedium()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavArtistListBean$ArtistsBean$ItemBean;->picture:Ljava/lang/String;

    .line 10
    .line 11
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavArtistListBean$ArtistsBean$ItemBean;->picture:Ljava/lang/String;

    .line 12
    .line 13
    return-object v0
.end method

.method public getSlug()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavArtistListBean$ArtistsBean$ItemBean;->slug:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getTitle()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavArtistListBean$ArtistsBean$ItemBean;->getArtistName()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public setAlbums_count(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavArtistListBean$ArtistsBean$ItemBean;->albums_count:I

    .line 2
    .line 3
    return-void
.end method

.method public setFavorited_at(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavArtistListBean$ArtistsBean$ItemBean;->favorited_at:J

    .line 2
    .line 3
    return-void
.end method

.method public setId(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavArtistListBean$ArtistsBean$ItemBean;->id:J

    .line 2
    .line 3
    return-void
.end method

.method public setImage(Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavArtistListBean$ArtistsBean$ItemBean$ImageBean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavArtistListBean$ArtistsBean$ItemBean;->image:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavArtistListBean$ArtistsBean$ItemBean$ImageBean;

    .line 2
    .line 3
    return-void
.end method

.method public setName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavArtistListBean$ArtistsBean$ItemBean;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setPicture(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavArtistListBean$ArtistsBean$ItemBean;->picture:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setSlug(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavArtistListBean$ArtistsBean$ItemBean;->slug:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
