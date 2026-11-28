.class public Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavAlbumListBean$AlbumsBean$ItemBean$ArtistBean;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavAlbumListBean$AlbumsBean$ItemBean;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "ArtistBean"
.end annotation


# instance fields
.field private albums_count:I

.field private id:I

.field private image:Ljava/lang/Object;

.field private name:Ljava/lang/String;

.field private picture:Ljava/lang/Object;

.field private slug:Ljava/lang/String;

.field final synthetic this$1:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavAlbumListBean$AlbumsBean$ItemBean;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavAlbumListBean$AlbumsBean$ItemBean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavAlbumListBean$AlbumsBean$ItemBean$ArtistBean;->this$1:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavAlbumListBean$AlbumsBean$ItemBean;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public getAlbums_count()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavAlbumListBean$AlbumsBean$ItemBean$ArtistBean;->albums_count:I

    .line 2
    .line 3
    return v0
.end method

.method public getId()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavAlbumListBean$AlbumsBean$ItemBean$ArtistBean;->id:I

    .line 2
    .line 3
    return v0
.end method

.method public getImage()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavAlbumListBean$AlbumsBean$ItemBean$ArtistBean;->image:Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavAlbumListBean$AlbumsBean$ItemBean$ArtistBean;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getPicture()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavAlbumListBean$AlbumsBean$ItemBean$ArtistBean;->picture:Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method

.method public getSlug()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavAlbumListBean$AlbumsBean$ItemBean$ArtistBean;->slug:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public setAlbums_count(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavAlbumListBean$AlbumsBean$ItemBean$ArtistBean;->albums_count:I

    .line 2
    .line 3
    return-void
.end method

.method public setId(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavAlbumListBean$AlbumsBean$ItemBean$ArtistBean;->id:I

    .line 2
    .line 3
    return-void
.end method

.method public setImage(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavAlbumListBean$AlbumsBean$ItemBean$ArtistBean;->image:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public setName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavAlbumListBean$AlbumsBean$ItemBean$ArtistBean;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setPicture(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavAlbumListBean$AlbumsBean$ItemBean$ArtistBean;->picture:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public setSlug(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavAlbumListBean$AlbumsBean$ItemBean$ArtistBean;->slug:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
