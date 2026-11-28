.class public Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean;
.super Lcom/auraudio/music/smartplayer/online/SimpleOnlinePlaylistItem;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "ItemsBean"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean$PerformerBean;,
        Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean$ComposerBeanX;,
        Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean$ArticleIdsBeanX;
    }
.end annotation


# instance fields
.field private albumId:Ljava/lang/String;

.field private albumName:Ljava/lang/String;

.field private article_ids:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean$ArticleIdsBeanX;

.field private audio_info:Ljava/lang/Object;

.field private composer:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean$ComposerBeanX;

.field private copyright:Ljava/lang/String;

.field private cover:Ljava/lang/String;

.field private displayable:Z

.field private downloadable:Z

.field private duration:I

.field private hires:Z

.field private hires_streamable:Z

.field private id:J

.field private isrc:Ljava/lang/String;

.field private maximum_bit_depth:I

.field private maximum_channel_count:I

.field private maximum_sampling_rate:Ljava/lang/Double;

.field private media_number:I

.field private parental_warning:Z

.field private performer:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean$PerformerBean;

.field private performers:Ljava/lang/String;

.field private previewable:Z

.field private purchasable:Z

.field private purchasable_at:J

.field private sampleable:Z

.field private streamable:Z

.field private streamable_at:J

.field private title:Ljava/lang/String;

.field private track_number:I

.field private version:Ljava/lang/String;

.field private work:Ljava/lang/Object;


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
.method public getAlbumId()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean;->albumId:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getAlbumName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean;->albumName:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getArticle_ids()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean$ArticleIdsBeanX;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean;->article_ids:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean$ArticleIdsBeanX;

    .line 2
    .line 3
    return-object v0
.end method

.method public getArtistId()J
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean;->getPerformer()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean$PerformerBean;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean;->getPerformer()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean$PerformerBean;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean$PerformerBean;->getId()J

    .line 12
    .line 13
    .line 14
    move-result-wide v0

    .line 15
    return-wide v0

    .line 16
    :cond_0
    const-wide/16 v0, 0x0

    .line 17
    .line 18
    return-wide v0
.end method

.method public getArtistName()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean;->getPerformer()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean$PerformerBean;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean;->getPerformer()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean$PerformerBean;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean$PerformerBean;->getName()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    return-object v0

    .line 16
    :cond_0
    const-string v0, "unknow"

    .line 17
    .line 18
    return-object v0
.end method

.method public getAudioQuality()Ljava/lang/String;
    .locals 5

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean;->getMaximum_bit_depth()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/16 v1, 0x18

    .line 6
    .line 7
    if-lt v0, v1, :cond_1

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean;->getMaximum_sampling_rate()Ljava/lang/Double;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Ljava/lang/Double;->doubleValue()D

    .line 14
    .line 15
    .line 16
    move-result-wide v0

    .line 17
    const-wide/high16 v2, 0x4058000000000000L    # 96.0

    .line 18
    .line 19
    cmpl-double v4, v0, v2

    .line 20
    .line 21
    if-lez v4, :cond_0

    .line 22
    .line 23
    const-string v0, "HIRES_HIGH"

    .line 24
    .line 25
    return-object v0

    .line 26
    :cond_0
    const-string v0, "HIRES_NORMAL"

    .line 27
    .line 28
    return-object v0

    .line 29
    :cond_1
    const-string v0, "LOSSLESS"

    .line 30
    .line 31
    return-object v0
.end method

.method public getAudio_info()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean;->audio_info:Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method

.method public getBitDepth()D
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean;->getMaximum_bit_depth()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    int-to-double v0, v0

    .line 6
    return-wide v0
.end method

.method public getChannelCount()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean;->getMaximum_channel_count()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public getComposer()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean$ComposerBeanX;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean;->composer:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean$ComposerBeanX;

    .line 2
    .line 3
    return-object v0
.end method

.method public getContentId()Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean;->getId()J

    .line 7
    .line 8
    .line 9
    move-result-wide v1

    .line 10
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean;->copyright:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getCover()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean;->cover:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getDuration()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean;->duration:I

    .line 2
    .line 3
    return v0
.end method

.method public getId()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean;->id:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getIsrc()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean;->isrc:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getItemId()Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean;->getId()J

    .line 7
    .line 8
    .line 9
    move-result-wide v1

    .line 10
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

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

.method public getMaximum_bit_depth()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean;->maximum_bit_depth:I

    .line 2
    .line 3
    return v0
.end method

.method public getMaximum_channel_count()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean;->maximum_channel_count:I

    .line 2
    .line 3
    return v0
.end method

.method public getMaximum_sampling_rate()Ljava/lang/Double;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean;->maximum_sampling_rate:Ljava/lang/Double;

    .line 2
    .line 3
    return-object v0
.end method

.method public getMedia_number()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean;->media_number:I

    .line 2
    .line 3
    return v0
.end method

.method public getPerformer()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean$PerformerBean;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean;->performer:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean$PerformerBean;

    .line 2
    .line 3
    return-object v0
.end method

.method public getPerformers()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean;->performers:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getPurchasable_at()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean;->purchasable_at:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getSampleRate()D
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean;->getMaximum_sampling_rate()Ljava/lang/Double;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/lang/Double;->doubleValue()D

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    return-wide v0
.end method

.method public getStreamable_at()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean;->streamable_at:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getTitle()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean;->title:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getTrackNumber()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean;->getTrack_number()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public getTrack_number()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean;->track_number:I

    .line 2
    .line 3
    return v0
.end method

.method public getUrl()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "http://www.qobuz.com"

    .line 2
    .line 3
    return-object v0
.end method

.method public bridge synthetic getVersion()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean;->getVersion()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public getVersion()Ljava/lang/String;
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean;->version:Ljava/lang/String;

    return-object v0
.end method

.method public getWork()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean;->work:Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method

.method public isAllowStreaming()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean;->isHires_streamable()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public isDisplayable()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean;->displayable:Z

    .line 2
    .line 3
    return v0
.end method

.method public isDownloadable()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean;->downloadable:Z

    .line 2
    .line 3
    return v0
.end method

.method public isHires()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean;->hires:Z

    .line 2
    .line 3
    return v0
.end method

.method public isHires_streamable()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean;->hires_streamable:Z

    .line 2
    .line 3
    return v0
.end method

.method public isParental_warning()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean;->parental_warning:Z

    .line 2
    .line 3
    return v0
.end method

.method public isPreviewable()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean;->previewable:Z

    .line 2
    .line 3
    return v0
.end method

.method public isPurchasable()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean;->purchasable:Z

    .line 2
    .line 3
    return v0
.end method

.method public isSampleable()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean;->sampleable:Z

    .line 2
    .line 3
    return v0
.end method

.method public isStreamable()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean;->streamable:Z

    .line 2
    .line 3
    return v0
.end method

.method public setAlbumId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean;->albumId:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setAlbumName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean;->albumName:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setArticle_ids(Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean$ArticleIdsBeanX;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean;->article_ids:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean$ArticleIdsBeanX;

    .line 2
    .line 3
    return-void
.end method

.method public setAudio_info(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean;->audio_info:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public setComposer(Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean$ComposerBeanX;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean;->composer:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean$ComposerBeanX;

    .line 2
    .line 3
    return-void
.end method

.method public setCopyright(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean;->copyright:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setCover(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean;->cover:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setDisplayable(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean;->displayable:Z

    .line 2
    .line 3
    return-void
.end method

.method public setDownloadable(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean;->downloadable:Z

    .line 2
    .line 3
    return-void
.end method

.method public setDuration(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean;->duration:I

    .line 2
    .line 3
    return-void
.end method

.method public setHires(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean;->hires:Z

    .line 2
    .line 3
    return-void
.end method

.method public setHires_streamable(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean;->hires_streamable:Z

    .line 2
    .line 3
    return-void
.end method

.method public setId(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean;->id:J

    .line 2
    .line 3
    return-void
.end method

.method public setIsrc(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean;->isrc:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setMaximum_bit_depth(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean;->maximum_bit_depth:I

    .line 2
    .line 3
    return-void
.end method

.method public setMaximum_channel_count(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean;->maximum_channel_count:I

    .line 2
    .line 3
    return-void
.end method

.method public setMaximum_sampling_rate(Ljava/lang/Double;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean;->maximum_sampling_rate:Ljava/lang/Double;

    .line 2
    .line 3
    return-void
.end method

.method public setMedia_number(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean;->media_number:I

    .line 2
    .line 3
    return-void
.end method

.method public setParental_warning(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean;->parental_warning:Z

    .line 2
    .line 3
    return-void
.end method

.method public setPerformer(Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean$PerformerBean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean;->performer:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean$PerformerBean;

    .line 2
    .line 3
    return-void
.end method

.method public setPerformers(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean;->performers:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setPreviewable(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean;->previewable:Z

    .line 2
    .line 3
    return-void
.end method

.method public setPurchasable(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean;->purchasable:Z

    .line 2
    .line 3
    return-void
.end method

.method public setPurchasable_at(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean;->purchasable_at:J

    .line 2
    .line 3
    return-void
.end method

.method public setSampleable(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean;->sampleable:Z

    .line 2
    .line 3
    return-void
.end method

.method public setStreamable(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean;->streamable:Z

    .line 2
    .line 3
    return-void
.end method

.method public setStreamable_at(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean;->streamable_at:J

    .line 2
    .line 3
    return-void
.end method

.method public setTitle(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean;->title:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setTrack_number(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean;->track_number:I

    .line 2
    .line 3
    return-void
.end method

.method public setVersion(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean;->version:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setWork(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean;->work:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method
