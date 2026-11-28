.class public Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;
.super Lcom/auraudio/music/smartplayer/online/SimpleOnlinePlaylistItem;
.source "SourceFile"


# instance fields
.field private album:Ljava/lang/String;

.field private albumId:Ljava/lang/String;

.field private artist:Ljava/lang/String;

.field private bitrate:Ljava/lang/String;

.field private cdNo:I

.field private composer:Ljava/lang/String;

.field private createTime:J

.field private create_time:J

.field private deleted:Z

.field private description:Ljava/lang/String;

.field private duration:I

.field private format:Ljava/lang/String;

.field private icon:Ljava/lang/String;

.field private id:Ljava/lang/String;

.field private isrc:Ljava/lang/String;

.field private labelList:Ljava/lang/String;

.field private localPath:Ljava/lang/String;

.field private name:Ljava/lang/String;

.field private resourceExists:Z

.field private size:Ljava/lang/String;

.field private trackNo:I

.field private update_time:J

.field private url:Ljava/lang/String;

.field private workName:Ljava/lang/String;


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
.method public equals(Ljava/lang/Object;)Z
    .locals 1
    .param p1    # Ljava/lang/Object;
        .annotation build Lf/Q;
        .end annotation
    .end param

    .line 1
    instance-of v0, p1, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->id:Ljava/lang/String;

    .line 6
    .line 7
    check-cast p1, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;

    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->getId()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    return p1

    .line 18
    :cond_0
    invoke-super {p0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    return p1
.end method

.method public getAlbum()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->album:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getAlbumId()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->albumId:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getArtist()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->artist:Ljava/lang/String;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const-string v0, "unknow"

    .line 6
    .line 7
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->artist:Ljava/lang/String;

    .line 8
    .line 9
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->artist:Ljava/lang/String;

    .line 10
    .line 11
    return-object v0
.end method

.method public getBitrate()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->bitrate:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getCdNo()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->cdNo:I

    .line 2
    .line 3
    return v0
.end method

.method public getComposer()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->composer:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getCreateTime()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->createTime:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getCreate_time()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->create_time:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getDeleted()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->deleted:Z

    .line 2
    .line 3
    return v0
.end method

.method public getDescription()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->description:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getDuration()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->duration:I

    .line 2
    .line 3
    return v0
.end method

.method public getFormat()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->format:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getIcon()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->icon:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getId()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->id:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getIsrc()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->isrc:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getLabelList()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->labelList:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getLocalPath()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->localPath:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getResourceExists()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->resourceExists:Z

    .line 2
    .line 3
    return v0
.end method

.method public getSize()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->size:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getTrackNo()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->trackNo:I

    .line 2
    .line 3
    return v0
.end method

.method public getUpdate_time()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->update_time:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getUrl()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->url:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getWorkName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->workName:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public hashCode()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->id:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public isDeleted()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->deleted:Z

    .line 2
    .line 3
    return v0
.end method

.method public isResourceExists()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->resourceExists:Z

    .line 2
    .line 3
    return v0
.end method

.method public setAlbum(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->album:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setAlbumId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->albumId:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setArtist(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->artist:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setBitrate(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->bitrate:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setCdNo(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->cdNo:I

    .line 2
    .line 3
    return-void
.end method

.method public setComposer(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->composer:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setCreateTime(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->createTime:J

    .line 2
    .line 3
    return-void
.end method

.method public setCreate_time(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->create_time:J

    .line 2
    .line 3
    return-void
.end method

.method public setDeleted(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->deleted:Z

    .line 2
    .line 3
    return-void
.end method

.method public setDescription(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->description:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setDuration(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->duration:I

    .line 2
    .line 3
    return-void
.end method

.method public setFormat(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->format:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setIcon(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->icon:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->id:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setIsrc(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->isrc:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setLabelList(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->labelList:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setLocalPath(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->localPath:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setResourceExists(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->resourceExists:Z

    .line 2
    .line 3
    return-void
.end method

.method public setSize(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->size:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setTrackNo(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->trackNo:I

    .line 2
    .line 3
    return-void
.end method

.method public setUpdate_time(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->update_time:J

    .line 2
    .line 3
    return-void
.end method

.method public setUrl(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->url:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setWorkName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->workName:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
