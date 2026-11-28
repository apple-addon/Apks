.class public Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzTrackListBean$TracksBean$ItemsBean$AlbumBean$ArtistBean;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzTrackListBean$TracksBean$ItemsBean$AlbumBean;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "ArtistBean"
.end annotation


# instance fields
.field private albums_count:I

.field private id:J

.field private image:Ljava/lang/Object;

.field private name:Ljava/lang/String;

.field private picture:Ljava/lang/Object;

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
.method public getAlbums_count()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzTrackListBean$TracksBean$ItemsBean$AlbumBean$ArtistBean;->albums_count:I

    .line 2
    .line 3
    return v0
.end method

.method public getId()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzTrackListBean$TracksBean$ItemsBean$AlbumBean$ArtistBean;->id:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getImage()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzTrackListBean$TracksBean$ItemsBean$AlbumBean$ArtistBean;->image:Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzTrackListBean$TracksBean$ItemsBean$AlbumBean$ArtistBean;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getPicture()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzTrackListBean$TracksBean$ItemsBean$AlbumBean$ArtistBean;->picture:Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method

.method public getSlug()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzTrackListBean$TracksBean$ItemsBean$AlbumBean$ArtistBean;->slug:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public setAlbums_count(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzTrackListBean$TracksBean$ItemsBean$AlbumBean$ArtistBean;->albums_count:I

    .line 2
    .line 3
    return-void
.end method

.method public setId(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzTrackListBean$TracksBean$ItemsBean$AlbumBean$ArtistBean;->id:J

    .line 2
    .line 3
    return-void
.end method

.method public setImage(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzTrackListBean$TracksBean$ItemsBean$AlbumBean$ArtistBean;->image:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public setName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzTrackListBean$TracksBean$ItemsBean$AlbumBean$ArtistBean;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setPicture(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzTrackListBean$TracksBean$ItemsBean$AlbumBean$ArtistBean;->picture:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public setSlug(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzTrackListBean$TracksBean$ItemsBean$AlbumBean$ArtistBean;->slug:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
