.class public Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "ItemBean"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean$MediaMetadataBean;,
        Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean$ArtistBean;,
        Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean$AlbumBean;,
        Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean$ArtistsBean;
    }
.end annotation


# instance fields
.field private album:Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean$AlbumBean;

.field private allowStreaming:Z

.field private artist:Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean$ArtistBean;

.field private artists:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean$ArtistsBean;",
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

.field private dateAdded:Ljava/lang/String;

.field private description:Ljava/lang/Object;

.field private duration:I

.field private editable:Z

.field private explicit:Z

.field private id:I

.field private index:I

.field private isrc:Ljava/lang/String;

.field private itemUuid:Ljava/lang/String;

.field private mediaMetadata:Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean$MediaMetadataBean;

.field private peak:D

.field private popularity:I

.field private premiumStreamingOnly:Z

.field private replayGain:D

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

.field private trackNumber:I

.field private url:Ljava/lang/String;

.field private version:Ljava/lang/Object;

.field private volumeNumber:I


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
.method public getAlbum()Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean$AlbumBean;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean;->album:Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean$AlbumBean;

    .line 2
    .line 3
    return-object v0
.end method

.method public getArtist()Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean$ArtistBean;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean;->artist:Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean$ArtistBean;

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
            "Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean$ArtistsBean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean;->artists:Ljava/util/List;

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean;->audioModes:Ljava/util/List;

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
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean;->audioQuality:Ljava/lang/String;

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean;->mediaMetadata:Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean$MediaMetadataBean;

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean$MediaMetadataBean;->access$000(Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean$MediaMetadataBean;)Ljava/util/List;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean;->mediaMetadata:Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean$MediaMetadataBean;

    .line 22
    .line 23
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean$MediaMetadataBean;->access$000(Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean$MediaMetadataBean;)Ljava/util/List;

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean;->mediaMetadata:Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean$MediaMetadataBean;

    .line 37
    .line 38
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean$MediaMetadataBean;->access$000(Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean$MediaMetadataBean;)Ljava/util/List;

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean;->audioQuality:Ljava/lang/String;

    .line 52
    .line 53
    return-object v0
.end method

.method public getCopyright()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean;->copyright:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getDateAdded()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean;->dateAdded:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getDescription()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean;->description:Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method

.method public getDuration()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean;->duration:I

    .line 2
    .line 3
    return v0
.end method

.method public getId()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean;->id:I

    .line 2
    .line 3
    return v0
.end method

.method public getIndex()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean;->index:I

    .line 2
    .line 3
    return v0
.end method

.method public getIsrc()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean;->isrc:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getItemUuid()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean;->itemUuid:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getMediaMetadata()Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean$MediaMetadataBean;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean;->mediaMetadata:Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean$MediaMetadataBean;

    .line 2
    .line 3
    return-object v0
.end method

.method public getPeak()D
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean;->peak:D

    .line 2
    .line 3
    return-wide v0
.end method

.method public getPopularity()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean;->popularity:I

    .line 2
    .line 3
    return v0
.end method

.method public getReplayGain()D
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean;->replayGain:D

    .line 2
    .line 3
    return-wide v0
.end method

.method public getStreamStartDate()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean;->streamStartDate:Ljava/lang/String;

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean;->surroundTypes:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public getTitle()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean;->title:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getTrackNumber()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean;->trackNumber:I

    .line 2
    .line 3
    return v0
.end method

.method public getUrl()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean;->url:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getVersion()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean;->version:Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method

.method public getVolumeNumber()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean;->volumeNumber:I

    .line 2
    .line 3
    return v0
.end method

.method public isAllowStreaming()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean;->allowStreaming:Z

    .line 2
    .line 3
    return v0
.end method

.method public isEditable()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean;->editable:Z

    .line 2
    .line 3
    return v0
.end method

.method public isExplicit()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean;->explicit:Z

    .line 2
    .line 3
    return v0
.end method

.method public isPremiumStreamingOnly()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean;->premiumStreamingOnly:Z

    .line 2
    .line 3
    return v0
.end method

.method public isStreamReady()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean;->streamReady:Z

    .line 2
    .line 3
    return v0
.end method

.method public setAlbum(Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean$AlbumBean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean;->album:Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean$AlbumBean;

    .line 2
    .line 3
    return-void
.end method

.method public setAllowStreaming(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean;->allowStreaming:Z

    .line 2
    .line 3
    return-void
.end method

.method public setArtist(Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean$ArtistBean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean;->artist:Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean$ArtistBean;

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
            "Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean$ArtistsBean;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean;->artists:Ljava/util/List;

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
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean;->audioModes:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method

.method public setAudioQuality(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean;->audioQuality:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setCopyright(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean;->copyright:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setDateAdded(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean;->dateAdded:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setDescription(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean;->description:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public setDuration(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean;->duration:I

    .line 2
    .line 3
    return-void
.end method

.method public setEditable(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean;->editable:Z

    .line 2
    .line 3
    return-void
.end method

.method public setExplicit(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean;->explicit:Z

    .line 2
    .line 3
    return-void
.end method

.method public setId(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean;->id:I

    .line 2
    .line 3
    return-void
.end method

.method public setIndex(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean;->index:I

    .line 2
    .line 3
    return-void
.end method

.method public setIsrc(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean;->isrc:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setItemUuid(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean;->itemUuid:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setMediaMetadata(Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean$MediaMetadataBean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean;->mediaMetadata:Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean$MediaMetadataBean;

    .line 2
    .line 3
    return-void
.end method

.method public setPeak(D)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean;->peak:D

    .line 2
    .line 3
    return-void
.end method

.method public setPopularity(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean;->popularity:I

    .line 2
    .line 3
    return-void
.end method

.method public setPremiumStreamingOnly(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean;->premiumStreamingOnly:Z

    .line 2
    .line 3
    return-void
.end method

.method public setReplayGain(D)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean;->replayGain:D

    .line 2
    .line 3
    return-void
.end method

.method public setStreamReady(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean;->streamReady:Z

    .line 2
    .line 3
    return-void
.end method

.method public setStreamStartDate(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean;->streamStartDate:Ljava/lang/String;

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
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean;->surroundTypes:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method

.method public setTitle(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean;->title:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setTrackNumber(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean;->trackNumber:I

    .line 2
    .line 3
    return-void
.end method

.method public setUrl(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean;->url:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setVersion(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean;->version:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public setVolumeNumber(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean$ItemBean;->volumeNumber:I

    .line 2
    .line 3
    return-void
.end method
