.class public Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalPlaylistInfoBean;
.super Lcom/auraudio/music/smartplayer/online/SimpleOnlinePlaylistItem;
.source "SourceFile"

# interfaces
.implements Ljava/io/Serializable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalPlaylistInfoBean$CreatorBean;
    }
.end annotation


# instance fields
.field private created:Ljava/lang/String;

.field private creator:Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalPlaylistInfoBean$CreatorBean;

.field private description:Ljava/lang/String;

.field private duration:I

.field private image:Ljava/lang/String;

.field private lastUpdated:Ljava/lang/String;

.field private numberOfTracks:I

.field private numberOfVideos:I

.field private popularity:I

.field private publicPlaylist:Z

.field private squareImage:Ljava/lang/String;

.field private title:Ljava/lang/String;

.field private type:Ljava/lang/String;

.field private url:Ljava/lang/String;

.field private uuid:Ljava/lang/String;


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

    const/4 v0, 0x0

    .line 2
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic getAlbumId()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalPlaylistInfoBean;->getAlbumId()Ljava/lang/Integer;

    move-result-object v0

    return-object v0
.end method

.method public getAlbumName()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, ""

    .line 2
    .line 3
    return-object v0
.end method

.method public getArtistId()J
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalPlaylistInfoBean;->getCreator()Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalPlaylistInfoBean$CreatorBean;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalPlaylistInfoBean$CreatorBean;->getId()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    int-to-long v0, v0

    .line 10
    return-wide v0
.end method

.method public getArtistName()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalPlaylistInfoBean;->getCreator()Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalPlaylistInfoBean$CreatorBean;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const-string v0, ""

    .line 8
    .line 9
    return-object v0

    .line 10
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalPlaylistInfoBean;->getCreator()Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalPlaylistInfoBean$CreatorBean;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalPlaylistInfoBean$CreatorBean;->getName()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    return-object v0
.end method

.method public getAudioQuality()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, ""

    .line 2
    .line 3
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
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalPlaylistInfoBean;->getUuid()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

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
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalPlaylistInfoBean;->getSquareImage()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalPlaylistInfoBean;->getImage()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_0
    return-object v0
.end method

.method public getCreated()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalPlaylistInfoBean;->created:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getCreator()Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalPlaylistInfoBean$CreatorBean;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalPlaylistInfoBean;->creator:Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalPlaylistInfoBean$CreatorBean;

    .line 2
    .line 3
    return-object v0
.end method

.method public getDescription()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalPlaylistInfoBean;->description:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getDuration()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalPlaylistInfoBean;->duration:I

    .line 2
    .line 3
    return v0
.end method

.method public getImage()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalPlaylistInfoBean;->image:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getIsrc()Ljava/lang/String;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public getItemId()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalPlaylistInfoBean;->getUuid()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public getLastUpdated()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalPlaylistInfoBean;->lastUpdated:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getNumberOfTracks()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalPlaylistInfoBean;->numberOfTracks:I

    .line 2
    .line 3
    return v0
.end method

.method public getNumberOfVideos()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalPlaylistInfoBean;->numberOfVideos:I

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
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalPlaylistInfoBean;->popularity:I

    .line 2
    .line 3
    return v0
.end method

.method public getReplayGain()D
    .locals 2

    const-wide/16 v0, 0x0

    return-wide v0
.end method

.method public getSquareImage()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalPlaylistInfoBean;->squareImage:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getTitle()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalPlaylistInfoBean;->title:Ljava/lang/String;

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalPlaylistInfoBean;->type:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getUrl()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalPlaylistInfoBean;->url:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getUuid()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalPlaylistInfoBean;->uuid:Ljava/lang/String;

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

    const/4 v0, 0x0

    return v0
.end method

.method public isEditable()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public isExplicit()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public isPremiumStreamingOnly()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public isPublicPlaylist()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalPlaylistInfoBean;->publicPlaylist:Z

    .line 2
    .line 3
    return v0
.end method

.method public isStreamReady()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public setCreated(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalPlaylistInfoBean;->created:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setCreator(Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalPlaylistInfoBean$CreatorBean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalPlaylistInfoBean;->creator:Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalPlaylistInfoBean$CreatorBean;

    .line 2
    .line 3
    return-void
.end method

.method public setDescription(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalPlaylistInfoBean;->description:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setDuration(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalPlaylistInfoBean;->duration:I

    .line 2
    .line 3
    return-void
.end method

.method public setImage(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalPlaylistInfoBean;->image:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setLastUpdated(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalPlaylistInfoBean;->lastUpdated:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setNumberOfTracks(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalPlaylistInfoBean;->numberOfTracks:I

    .line 2
    .line 3
    return-void
.end method

.method public setNumberOfVideos(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalPlaylistInfoBean;->numberOfVideos:I

    .line 2
    .line 3
    return-void
.end method

.method public setPopularity(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalPlaylistInfoBean;->popularity:I

    .line 2
    .line 3
    return-void
.end method

.method public setPublicPlaylist(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalPlaylistInfoBean;->publicPlaylist:Z

    .line 2
    .line 3
    return-void
.end method

.method public setSquareImage(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalPlaylistInfoBean;->squareImage:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setTitle(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalPlaylistInfoBean;->title:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setType(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalPlaylistInfoBean;->type:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setUrl(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalPlaylistInfoBean;->url:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setUuid(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalPlaylistInfoBean;->uuid:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
