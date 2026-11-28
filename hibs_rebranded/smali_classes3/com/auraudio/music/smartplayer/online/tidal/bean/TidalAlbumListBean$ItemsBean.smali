.class public Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean;
.super Lcom/auraudio/music/smartplayer/online/SimpleOnlinePlaylistItem;
.source "SourceFile"

# interfaces
.implements Ljava/io/Serializable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "ItemsBean"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean$ArtistBean;,
        Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean$ArtistsBean;,
        Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean$MediaMetadataBean;
    }
.end annotation


# instance fields
.field private allowStreaming:Z

.field private artist:Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean$ArtistBean;

.field private artists:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean$ArtistsBean;",
            ">;"
        }
    .end annotation
.end field

.field private audioModes:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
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

.field private mediaMetadata:Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean$MediaMetadataBean;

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
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/online/SimpleOnlinePlaylistItem;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public getAlbumId()Ljava/lang/Integer;
    .locals 1

    .line 2
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean;->getId()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic getAlbumId()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean;->getAlbumId()Ljava/lang/Integer;

    move-result-object v0

    return-object v0
.end method

.method public getAlbumName()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean;->getTitle()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public getArtist()Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean$ArtistBean;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean;->artist:Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean$ArtistBean;

    .line 2
    .line 3
    return-object v0
.end method

.method public getArtistId()J
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean;->getArtist()Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean$ArtistBean;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const-wide/16 v0, 0x0

    .line 8
    .line 9
    return-wide v0

    .line 10
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean;->getArtist()Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean$ArtistBean;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean$ArtistBean;->getId()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    int-to-long v0, v0

    .line 19
    return-wide v0
.end method

.method public getArtistName()Ljava/lang/String;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean;->getArtist()Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean$ArtistBean;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean;->getArtist()Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean$ArtistBean;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean$ArtistBean;->getName()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    return-object v0

    .line 16
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean;->getArtists()Ljava/util/List;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean;->getArtists()Ljava/util/List;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-lez v0, :cond_1

    .line 31
    .line 32
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean;->getArtists()Ljava/util/List;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    const/4 v1, 0x0

    .line 37
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    check-cast v0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean$ArtistsBean;

    .line 42
    .line 43
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean$ArtistsBean;->getName()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    return-object v0

    .line 48
    :cond_1
    const-string v0, ""

    .line 49
    .line 50
    return-object v0
.end method

.method public getArtists()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean$ArtistsBean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean;->artists:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public getAudioModes()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean;->audioModes:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public getAudioQuality()Ljava/lang/String;
    .locals 2

    .line 1
    const-string v0, "HI_RES"

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean;->audioQuality:Ljava/lang/String;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean;->mediaMetadata:Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean$MediaMetadataBean;

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean$MediaMetadataBean;->access$000(Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean$MediaMetadataBean;)Ljava/util/List;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean;->mediaMetadata:Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean$MediaMetadataBean;

    .line 22
    .line 23
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean$MediaMetadataBean;->access$000(Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean$MediaMetadataBean;)Ljava/util/List;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    const-string v1, "HIRES_LOSSLESS"

    .line 28
    .line 29
    invoke-interface {v0, v1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_0

    .line 34
    .line 35
    return-object v1

    .line 36
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean;->mediaMetadata:Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean$MediaMetadataBean;

    .line 37
    .line 38
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean$MediaMetadataBean;->access$000(Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean$MediaMetadataBean;)Ljava/util/List;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    const-string v1, "MQA"

    .line 43
    .line 44
    invoke-interface {v0, v1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    if-eqz v0, :cond_1

    .line 49
    .line 50
    return-object v1

    .line 51
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean;->audioQuality:Ljava/lang/String;

    .line 52
    .line 53
    return-object v0
.end method

.method public getContentId()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean;->getId()I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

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

.method public getCopyright()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean;->copyright:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getCover()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean;->cover:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getDuration()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean;->duration:I

    .line 2
    .line 3
    return v0
.end method

.method public getId()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean;->id:I

    .line 2
    .line 3
    return v0
.end method

.method public getIsrc()Ljava/lang/String;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public getItemId()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean;->getId()I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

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

.method public getMediaMetadata()Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean$MediaMetadataBean;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean;->mediaMetadata:Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean$MediaMetadataBean;

    .line 2
    .line 3
    return-object v0
.end method

.method public getNumberOfTracks()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean;->numberOfTracks:I

    .line 2
    .line 3
    return v0
.end method

.method public getNumberOfVideos()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean;->numberOfVideos:I

    .line 2
    .line 3
    return v0
.end method

.method public getNumberOfVolumes()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean;->numberOfVolumes:I

    .line 2
    .line 3
    return v0
.end method

.method public getPeak()D
    .locals 2

    const-wide/16 v0, 0x0

    return-wide v0
.end method

.method public getPopularity()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean;->popularity:I

    .line 2
    .line 3
    return v0
.end method

.method public getReleaseDate()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean;->releaseDate:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getReplayGain()D
    .locals 2

    const-wide/16 v0, 0x0

    return-wide v0
.end method

.method public getStreamStartDate()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean;->streamStartDate:Ljava/lang/String;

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean;->surroundTypes:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public getTitle()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean;->title:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getTrackNumber()I
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public getType()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean;->type:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getUpc()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean;->upc:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getUrl()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean;->url:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getVersion()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean;->version:Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method

.method public getVideoCover()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean;->videoCover:Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method

.method public getVolumeNumber()I
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public isAllowStreaming()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean;->allowStreaming:Z

    .line 2
    .line 3
    return v0
.end method

.method public isEditable()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public isExplicit()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean;->explicit:Z

    .line 2
    .line 3
    return v0
.end method

.method public isPremiumStreamingOnly()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean;->premiumStreamingOnly:Z

    .line 2
    .line 3
    return v0
.end method

.method public isStreamReady()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean;->streamReady:Z

    .line 2
    .line 3
    return v0
.end method

.method public setAllowStreaming(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean;->allowStreaming:Z

    .line 2
    .line 3
    return-void
.end method

.method public setArtist(Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean$ArtistBean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean;->artist:Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean$ArtistBean;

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
            "Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean$ArtistsBean;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean;->artists:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method

.method public setAudioModes(Ljava/util/List;)V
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
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean;->audioModes:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method

.method public setAudioQuality(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean;->audioQuality:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setCopyright(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean;->copyright:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setCover(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean;->cover:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setDuration(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean;->duration:I

    .line 2
    .line 3
    return-void
.end method

.method public setExplicit(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean;->explicit:Z

    .line 2
    .line 3
    return-void
.end method

.method public setId(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean;->id:I

    .line 2
    .line 3
    return-void
.end method

.method public setMediaMetadata(Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean$MediaMetadataBean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean;->mediaMetadata:Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean$MediaMetadataBean;

    .line 2
    .line 3
    return-void
.end method

.method public setNumberOfTracks(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean;->numberOfTracks:I

    .line 2
    .line 3
    return-void
.end method

.method public setNumberOfVideos(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean;->numberOfVideos:I

    .line 2
    .line 3
    return-void
.end method

.method public setNumberOfVolumes(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean;->numberOfVolumes:I

    .line 2
    .line 3
    return-void
.end method

.method public setPopularity(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean;->popularity:I

    .line 2
    .line 3
    return-void
.end method

.method public setPremiumStreamingOnly(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean;->premiumStreamingOnly:Z

    .line 2
    .line 3
    return-void
.end method

.method public setReleaseDate(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean;->releaseDate:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setStreamReady(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean;->streamReady:Z

    .line 2
    .line 3
    return-void
.end method

.method public setStreamStartDate(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean;->streamStartDate:Ljava/lang/String;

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
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean;->surroundTypes:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method

.method public setTitle(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean;->title:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setType(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean;->type:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setUpc(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean;->upc:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setUrl(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean;->url:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setVersion(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean;->version:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public setVideoCover(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean;->videoCover:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method
