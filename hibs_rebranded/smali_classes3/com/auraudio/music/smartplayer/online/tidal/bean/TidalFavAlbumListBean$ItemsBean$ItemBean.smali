.class public Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavAlbumListBean$ItemsBean$ItemBean;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavAlbumListBean$ItemsBean;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "ItemBean"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavAlbumListBean$ItemsBean$ItemBean$ArtistBean;,
        Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavAlbumListBean$ItemsBean$ItemBean$ArtistsBean;
    }
.end annotation


# instance fields
.field private allowStreaming:Z

.field private artist:Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavAlbumListBean$ItemsBean$ItemBean$ArtistBean;

.field private artists:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavAlbumListBean$ItemsBean$ItemBean$ArtistsBean;",
            ">;"
        }
    .end annotation
.end field

.field private audioQuality:Ljava/lang/String;

.field private copyright:Ljava/lang/String;

.field private cover:Ljava/lang/String;

.field private duration:I

.field private explicit:Z

.field private id:I

.field private numberOfTracks:I

.field private numberOfVideos:I

.field private numberOfVolumes:I

.field private popularity:I

.field private premiumStreamingOnly:Z

.field private releaseDate:Ljava/lang/String;

.field private streamReady:Z

.field private streamStartDate:Ljava/lang/String;

.field private surroundTypes:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "*>;"
        }
    .end annotation
.end field

.field private title:Ljava/lang/String;

.field private type:Ljava/lang/String;

.field private upc:Ljava/lang/String;

.field private url:Ljava/lang/String;

.field private version:Ljava/lang/Object;

.field private videoCover:Ljava/lang/Object;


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
.method public getArtist()Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavAlbumListBean$ItemsBean$ItemBean$ArtistBean;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavAlbumListBean$ItemsBean$ItemBean;->artist:Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavAlbumListBean$ItemsBean$ItemBean$ArtistBean;

    .line 2
    .line 3
    return-object v0
.end method

.method public getArtists()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavAlbumListBean$ItemsBean$ItemBean$ArtistsBean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavAlbumListBean$ItemsBean$ItemBean;->artists:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public getAudioQuality()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavAlbumListBean$ItemsBean$ItemBean;->audioQuality:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getCopyright()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavAlbumListBean$ItemsBean$ItemBean;->copyright:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getCover()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavAlbumListBean$ItemsBean$ItemBean;->cover:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getDuration()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavAlbumListBean$ItemsBean$ItemBean;->duration:I

    .line 2
    .line 3
    return v0
.end method

.method public getId()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavAlbumListBean$ItemsBean$ItemBean;->id:I

    .line 2
    .line 3
    return v0
.end method

.method public getNumberOfTracks()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavAlbumListBean$ItemsBean$ItemBean;->numberOfTracks:I

    .line 2
    .line 3
    return v0
.end method

.method public getNumberOfVideos()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavAlbumListBean$ItemsBean$ItemBean;->numberOfVideos:I

    .line 2
    .line 3
    return v0
.end method

.method public getNumberOfVolumes()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavAlbumListBean$ItemsBean$ItemBean;->numberOfVolumes:I

    .line 2
    .line 3
    return v0
.end method

.method public getPopularity()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavAlbumListBean$ItemsBean$ItemBean;->popularity:I

    .line 2
    .line 3
    return v0
.end method

.method public getReleaseDate()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavAlbumListBean$ItemsBean$ItemBean;->releaseDate:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getStreamStartDate()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavAlbumListBean$ItemsBean$ItemBean;->streamStartDate:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getSurroundTypes()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "*>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavAlbumListBean$ItemsBean$ItemBean;->surroundTypes:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public getTitle()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavAlbumListBean$ItemsBean$ItemBean;->title:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getType()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavAlbumListBean$ItemsBean$ItemBean;->type:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getUpc()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavAlbumListBean$ItemsBean$ItemBean;->upc:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getUrl()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavAlbumListBean$ItemsBean$ItemBean;->url:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getVersion()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavAlbumListBean$ItemsBean$ItemBean;->version:Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method

.method public getVideoCover()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavAlbumListBean$ItemsBean$ItemBean;->videoCover:Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method

.method public isAllowStreaming()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavAlbumListBean$ItemsBean$ItemBean;->allowStreaming:Z

    .line 2
    .line 3
    return v0
.end method

.method public isExplicit()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavAlbumListBean$ItemsBean$ItemBean;->explicit:Z

    .line 2
    .line 3
    return v0
.end method

.method public isPremiumStreamingOnly()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavAlbumListBean$ItemsBean$ItemBean;->premiumStreamingOnly:Z

    .line 2
    .line 3
    return v0
.end method

.method public isStreamReady()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavAlbumListBean$ItemsBean$ItemBean;->streamReady:Z

    .line 2
    .line 3
    return v0
.end method

.method public setAllowStreaming(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavAlbumListBean$ItemsBean$ItemBean;->allowStreaming:Z

    .line 2
    .line 3
    return-void
.end method

.method public setArtist(Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavAlbumListBean$ItemsBean$ItemBean$ArtistBean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavAlbumListBean$ItemsBean$ItemBean;->artist:Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavAlbumListBean$ItemsBean$ItemBean$ArtistBean;

    .line 2
    .line 3
    return-void
.end method

.method public setArtists(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavAlbumListBean$ItemsBean$ItemBean$ArtistsBean;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavAlbumListBean$ItemsBean$ItemBean;->artists:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method

.method public setAudioQuality(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavAlbumListBean$ItemsBean$ItemBean;->audioQuality:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setCopyright(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavAlbumListBean$ItemsBean$ItemBean;->copyright:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setCover(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavAlbumListBean$ItemsBean$ItemBean;->cover:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setDuration(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavAlbumListBean$ItemsBean$ItemBean;->duration:I

    .line 2
    .line 3
    return-void
.end method

.method public setExplicit(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavAlbumListBean$ItemsBean$ItemBean;->explicit:Z

    .line 2
    .line 3
    return-void
.end method

.method public setId(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavAlbumListBean$ItemsBean$ItemBean;->id:I

    .line 2
    .line 3
    return-void
.end method

.method public setNumberOfTracks(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavAlbumListBean$ItemsBean$ItemBean;->numberOfTracks:I

    .line 2
    .line 3
    return-void
.end method

.method public setNumberOfVideos(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavAlbumListBean$ItemsBean$ItemBean;->numberOfVideos:I

    .line 2
    .line 3
    return-void
.end method

.method public setNumberOfVolumes(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavAlbumListBean$ItemsBean$ItemBean;->numberOfVolumes:I

    .line 2
    .line 3
    return-void
.end method

.method public setPopularity(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavAlbumListBean$ItemsBean$ItemBean;->popularity:I

    .line 2
    .line 3
    return-void
.end method

.method public setPremiumStreamingOnly(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavAlbumListBean$ItemsBean$ItemBean;->premiumStreamingOnly:Z

    .line 2
    .line 3
    return-void
.end method

.method public setReleaseDate(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavAlbumListBean$ItemsBean$ItemBean;->releaseDate:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setStreamReady(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavAlbumListBean$ItemsBean$ItemBean;->streamReady:Z

    .line 2
    .line 3
    return-void
.end method

.method public setStreamStartDate(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavAlbumListBean$ItemsBean$ItemBean;->streamStartDate:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setSurroundTypes(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "*>;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavAlbumListBean$ItemsBean$ItemBean;->surroundTypes:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method

.method public setTitle(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavAlbumListBean$ItemsBean$ItemBean;->title:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setType(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavAlbumListBean$ItemsBean$ItemBean;->type:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setUpc(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavAlbumListBean$ItemsBean$ItemBean;->upc:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setUrl(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavAlbumListBean$ItemsBean$ItemBean;->url:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setVersion(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavAlbumListBean$ItemsBean$ItemBean;->version:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public setVideoCover(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavAlbumListBean$ItemsBean$ItemBean;->videoCover:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method
