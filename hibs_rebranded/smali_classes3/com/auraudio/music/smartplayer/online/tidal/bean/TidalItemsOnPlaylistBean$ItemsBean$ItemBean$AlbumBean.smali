.class public Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean$AlbumBean;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "AlbumBean"
.end annotation


# instance fields
.field private cover:Ljava/lang/String;

.field private id:I

.field private releaseDate:Ljava/lang/String;

.field private title:Ljava/lang/String;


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
.method public getCover()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean$AlbumBean;->cover:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getId()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean$AlbumBean;->id:I

    .line 2
    .line 3
    return v0
.end method

.method public getReleaseDate()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean$AlbumBean;->releaseDate:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getTitle()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean$AlbumBean;->title:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public setCover(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean$AlbumBean;->cover:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setId(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean$AlbumBean;->id:I

    .line 2
    .line 3
    return-void
.end method

.method public setReleaseDate(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean$AlbumBean;->releaseDate:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setTitle(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean$AlbumBean;->title:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
