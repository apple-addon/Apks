.class public Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavAlbumListBean$AlbumsBean$ItemBean$GenreBean;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavAlbumListBean$AlbumsBean$ItemBean;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "GenreBean"
.end annotation


# instance fields
.field private color:Ljava/lang/String;

.field private id:I

.field private name:Ljava/lang/String;

.field private path:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private slug:Ljava/lang/String;

.field final synthetic this$1:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavAlbumListBean$AlbumsBean$ItemBean;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavAlbumListBean$AlbumsBean$ItemBean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavAlbumListBean$AlbumsBean$ItemBean$GenreBean;->this$1:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavAlbumListBean$AlbumsBean$ItemBean;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public getColor()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavAlbumListBean$AlbumsBean$ItemBean$GenreBean;->color:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getId()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavAlbumListBean$AlbumsBean$ItemBean$GenreBean;->id:I

    .line 2
    .line 3
    return v0
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavAlbumListBean$AlbumsBean$ItemBean$GenreBean;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getPath()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavAlbumListBean$AlbumsBean$ItemBean$GenreBean;->path:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public getSlug()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavAlbumListBean$AlbumsBean$ItemBean$GenreBean;->slug:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public setColor(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavAlbumListBean$AlbumsBean$ItemBean$GenreBean;->color:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setId(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavAlbumListBean$AlbumsBean$ItemBean$GenreBean;->id:I

    .line 2
    .line 3
    return-void
.end method

.method public setName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavAlbumListBean$AlbumsBean$ItemBean$GenreBean;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setPath(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavAlbumListBean$AlbumsBean$ItemBean$GenreBean;->path:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method

.method public setSlug(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavAlbumListBean$AlbumsBean$ItemBean$GenreBean;->slug:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
