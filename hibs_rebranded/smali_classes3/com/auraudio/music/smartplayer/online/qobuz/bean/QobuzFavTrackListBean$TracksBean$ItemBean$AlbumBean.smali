.class public Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavTrackListBean$TracksBean$ItemBean$AlbumBean;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavTrackListBean$TracksBean$ItemBean;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "AlbumBean"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavTrackListBean$TracksBean$ItemBean$AlbumBean$GenreBean;,
        Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavTrackListBean$TracksBean$ItemBean$AlbumBean$ImageBean;,
        Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavTrackListBean$TracksBean$ItemBean$AlbumBean$LabelBean;
    }
.end annotation


# instance fields
.field private artist:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavTrackListBean$TracksBean$ItemBean$ArtistBean;

.field private displayable:Z

.field private downloadable:Z

.field private duration:I

.field private genre:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavTrackListBean$TracksBean$ItemBean$AlbumBean$GenreBean;

.field private hires:Z

.field private hires_streamable:Z

.field private id:Ljava/lang/String;

.field private image:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavTrackListBean$TracksBean$ItemBean$AlbumBean$ImageBean;

.field private label:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavTrackListBean$TracksBean$ItemBean$AlbumBean$LabelBean;

.field private maximum_bit_depth:I

.field private maximum_channel_count:I

.field private maximum_sampling_rate:D

.field private media_count:I

.field private parental_warning:Z

.field private popularity:I

.field private previewable:Z

.field private purchasable:Z

.field private purchasable_at:Ljava/lang/String;

.field private qobuz_id:J

.field private released_at:J

.field private sampleable:Z

.field private streamable:Z

.field private streamable_at:J

.field private title:Ljava/lang/String;

.field private tracks_count:I

.field private upc:Ljava/lang/String;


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
.method public getArtist()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavTrackListBean$TracksBean$ItemBean$ArtistBean;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavTrackListBean$TracksBean$ItemBean$AlbumBean;->artist:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavTrackListBean$TracksBean$ItemBean$ArtistBean;

    .line 2
    .line 3
    return-object v0
.end method

.method public getDuration()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavTrackListBean$TracksBean$ItemBean$AlbumBean;->duration:I

    .line 2
    .line 3
    return v0
.end method

.method public getGenre()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavTrackListBean$TracksBean$ItemBean$AlbumBean$GenreBean;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavTrackListBean$TracksBean$ItemBean$AlbumBean;->genre:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavTrackListBean$TracksBean$ItemBean$AlbumBean$GenreBean;

    .line 2
    .line 3
    return-object v0
.end method

.method public getId()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavTrackListBean$TracksBean$ItemBean$AlbumBean;->id:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getImage()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavTrackListBean$TracksBean$ItemBean$AlbumBean$ImageBean;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavTrackListBean$TracksBean$ItemBean$AlbumBean;->image:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavTrackListBean$TracksBean$ItemBean$AlbumBean$ImageBean;

    .line 2
    .line 3
    return-object v0
.end method

.method public getLabel()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavTrackListBean$TracksBean$ItemBean$AlbumBean$LabelBean;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavTrackListBean$TracksBean$ItemBean$AlbumBean;->label:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavTrackListBean$TracksBean$ItemBean$AlbumBean$LabelBean;

    .line 2
    .line 3
    return-object v0
.end method

.method public getMaximum_bit_depth()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavTrackListBean$TracksBean$ItemBean$AlbumBean;->maximum_bit_depth:I

    .line 2
    .line 3
    return v0
.end method

.method public getMaximum_channel_count()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavTrackListBean$TracksBean$ItemBean$AlbumBean;->maximum_channel_count:I

    .line 2
    .line 3
    return v0
.end method

.method public getMaximum_sampling_rate()D
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavTrackListBean$TracksBean$ItemBean$AlbumBean;->maximum_sampling_rate:D

    .line 2
    .line 3
    return-wide v0
.end method

.method public getMedia_count()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavTrackListBean$TracksBean$ItemBean$AlbumBean;->media_count:I

    .line 2
    .line 3
    return v0
.end method

.method public getPopularity()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavTrackListBean$TracksBean$ItemBean$AlbumBean;->popularity:I

    .line 2
    .line 3
    return v0
.end method

.method public getPurchasable_at()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavTrackListBean$TracksBean$ItemBean$AlbumBean;->purchasable_at:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getQobuz_id()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavTrackListBean$TracksBean$ItemBean$AlbumBean;->qobuz_id:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getReleased_at()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavTrackListBean$TracksBean$ItemBean$AlbumBean;->released_at:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getStreamable_at()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavTrackListBean$TracksBean$ItemBean$AlbumBean;->streamable_at:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getTitle()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavTrackListBean$TracksBean$ItemBean$AlbumBean;->title:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getTracks_count()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavTrackListBean$TracksBean$ItemBean$AlbumBean;->tracks_count:I

    .line 2
    .line 3
    return v0
.end method

.method public getUpc()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavTrackListBean$TracksBean$ItemBean$AlbumBean;->upc:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public isDisplayable()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavTrackListBean$TracksBean$ItemBean$AlbumBean;->displayable:Z

    .line 2
    .line 3
    return v0
.end method

.method public isDownloadable()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavTrackListBean$TracksBean$ItemBean$AlbumBean;->downloadable:Z

    .line 2
    .line 3
    return v0
.end method

.method public isHires()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavTrackListBean$TracksBean$ItemBean$AlbumBean;->hires:Z

    .line 2
    .line 3
    return v0
.end method

.method public isHires_streamable()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavTrackListBean$TracksBean$ItemBean$AlbumBean;->hires_streamable:Z

    .line 2
    .line 3
    return v0
.end method

.method public isParental_warning()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavTrackListBean$TracksBean$ItemBean$AlbumBean;->parental_warning:Z

    .line 2
    .line 3
    return v0
.end method

.method public isPreviewable()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavTrackListBean$TracksBean$ItemBean$AlbumBean;->previewable:Z

    .line 2
    .line 3
    return v0
.end method

.method public isPurchasable()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavTrackListBean$TracksBean$ItemBean$AlbumBean;->purchasable:Z

    .line 2
    .line 3
    return v0
.end method

.method public isSampleable()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavTrackListBean$TracksBean$ItemBean$AlbumBean;->sampleable:Z

    .line 2
    .line 3
    return v0
.end method

.method public isStreamable()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavTrackListBean$TracksBean$ItemBean$AlbumBean;->streamable:Z

    .line 2
    .line 3
    return v0
.end method

.method public setArtist(Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavTrackListBean$TracksBean$ItemBean$ArtistBean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavTrackListBean$TracksBean$ItemBean$AlbumBean;->artist:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavTrackListBean$TracksBean$ItemBean$ArtistBean;

    .line 2
    .line 3
    return-void
.end method

.method public setDisplayable(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavTrackListBean$TracksBean$ItemBean$AlbumBean;->displayable:Z

    .line 2
    .line 3
    return-void
.end method

.method public setDownloadable(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavTrackListBean$TracksBean$ItemBean$AlbumBean;->downloadable:Z

    .line 2
    .line 3
    return-void
.end method

.method public setDuration(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavTrackListBean$TracksBean$ItemBean$AlbumBean;->duration:I

    .line 2
    .line 3
    return-void
.end method

.method public setGenre(Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavTrackListBean$TracksBean$ItemBean$AlbumBean$GenreBean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavTrackListBean$TracksBean$ItemBean$AlbumBean;->genre:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavTrackListBean$TracksBean$ItemBean$AlbumBean$GenreBean;

    .line 2
    .line 3
    return-void
.end method

.method public setHires(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavTrackListBean$TracksBean$ItemBean$AlbumBean;->hires:Z

    .line 2
    .line 3
    return-void
.end method

.method public setHires_streamable(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavTrackListBean$TracksBean$ItemBean$AlbumBean;->hires_streamable:Z

    .line 2
    .line 3
    return-void
.end method

.method public setId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavTrackListBean$TracksBean$ItemBean$AlbumBean;->id:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setImage(Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavTrackListBean$TracksBean$ItemBean$AlbumBean$ImageBean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavTrackListBean$TracksBean$ItemBean$AlbumBean;->image:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavTrackListBean$TracksBean$ItemBean$AlbumBean$ImageBean;

    .line 2
    .line 3
    return-void
.end method

.method public setLabel(Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavTrackListBean$TracksBean$ItemBean$AlbumBean$LabelBean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavTrackListBean$TracksBean$ItemBean$AlbumBean;->label:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavTrackListBean$TracksBean$ItemBean$AlbumBean$LabelBean;

    .line 2
    .line 3
    return-void
.end method

.method public setMaximum_bit_depth(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavTrackListBean$TracksBean$ItemBean$AlbumBean;->maximum_bit_depth:I

    .line 2
    .line 3
    return-void
.end method

.method public setMaximum_channel_count(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavTrackListBean$TracksBean$ItemBean$AlbumBean;->maximum_channel_count:I

    .line 2
    .line 3
    return-void
.end method

.method public setMaximum_sampling_rate(D)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavTrackListBean$TracksBean$ItemBean$AlbumBean;->maximum_sampling_rate:D

    .line 2
    .line 3
    return-void
.end method

.method public setMedia_count(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavTrackListBean$TracksBean$ItemBean$AlbumBean;->media_count:I

    .line 2
    .line 3
    return-void
.end method

.method public setParental_warning(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavTrackListBean$TracksBean$ItemBean$AlbumBean;->parental_warning:Z

    .line 2
    .line 3
    return-void
.end method

.method public setPopularity(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavTrackListBean$TracksBean$ItemBean$AlbumBean;->popularity:I

    .line 2
    .line 3
    return-void
.end method

.method public setPreviewable(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavTrackListBean$TracksBean$ItemBean$AlbumBean;->previewable:Z

    .line 2
    .line 3
    return-void
.end method

.method public setPurchasable(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavTrackListBean$TracksBean$ItemBean$AlbumBean;->purchasable:Z

    .line 2
    .line 3
    return-void
.end method

.method public setPurchasable_at(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavTrackListBean$TracksBean$ItemBean$AlbumBean;->purchasable_at:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setQobuz_id(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavTrackListBean$TracksBean$ItemBean$AlbumBean;->qobuz_id:J

    .line 2
    .line 3
    return-void
.end method

.method public setReleased_at(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavTrackListBean$TracksBean$ItemBean$AlbumBean;->released_at:J

    .line 2
    .line 3
    return-void
.end method

.method public setSampleable(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavTrackListBean$TracksBean$ItemBean$AlbumBean;->sampleable:Z

    .line 2
    .line 3
    return-void
.end method

.method public setStreamable(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavTrackListBean$TracksBean$ItemBean$AlbumBean;->streamable:Z

    .line 2
    .line 3
    return-void
.end method

.method public setStreamable_at(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavTrackListBean$TracksBean$ItemBean$AlbumBean;->streamable_at:J

    .line 2
    .line 3
    return-void
.end method

.method public setTitle(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavTrackListBean$TracksBean$ItemBean$AlbumBean;->title:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setTracks_count(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavTrackListBean$TracksBean$ItemBean$AlbumBean;->tracks_count:I

    .line 2
    .line 3
    return-void
.end method

.method public setUpc(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzFavTrackListBean$TracksBean$ItemBean$AlbumBean;->upc:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
