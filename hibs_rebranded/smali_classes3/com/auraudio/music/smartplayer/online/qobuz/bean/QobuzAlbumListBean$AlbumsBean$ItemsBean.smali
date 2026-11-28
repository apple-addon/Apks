.class public Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean;
.super Lcom/auraudio/music/smartplayer/online/SimpleOnlinePlaylistItem;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "ItemsBean"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean$ArtistBean;,
        Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean$ImageBean;,
        Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean$GenreBean;,
        Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean$LabelBean;,
        Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean$ArticleIdsBean;
    }
.end annotation


# instance fields
.field private article_ids:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean$ArticleIdsBean;

.field private articles:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "*>;"
        }
    .end annotation
.end field

.field private artist:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean$ArtistBean;

.field private artists:Ljava/lang/String;

.field private displayable:Z

.field private downloadable:Z

.field private duration:I

.field private genre:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean$GenreBean;

.field private hires:Z

.field private hires_streamable:Z

.field private id:Ljava/lang/String;

.field private image:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean$ImageBean;

.field private label:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean$LabelBean;

.field private maximum_bit_depth:I

.field private maximum_channel_count:I

.field private maximum_sampling_rate:F

.field private media_count:I

.field private parental_warning:Z

.field private popularity:I

.field private previewable:Z

.field private purchasable:Z

.field private purchasable_at:J

.field private qobuz_id:J

.field private release_date_download:Ljava/lang/String;

.field private release_date_original:Ljava/lang/String;

.field private release_date_stream:Ljava/lang/String;

.field private released_at:J

.field private sampleable:Z

.field private streamable:Z

.field private streamable_at:J

.field private title:Ljava/lang/String;

.field private tracks_count:I

.field private upc:Ljava/lang/String;

.field private url:Ljava/lang/String;

.field private version:Ljava/lang/String;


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
.method public bridge synthetic getAlbumId()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean;->getAlbumId()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public getAlbumId()Ljava/lang/String;
    .locals 1

    .line 2
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean;->getId()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public getAlbumName()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean;->getTitle()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public getArticle_ids()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean$ArticleIdsBean;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean;->article_ids:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean$ArticleIdsBean;

    .line 2
    .line 3
    return-object v0
.end method

.method public getArticles()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "*>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean;->articles:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public getArtist()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean$ArtistBean;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean;->artist:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean$ArtistBean;

    .line 2
    .line 3
    return-object v0
.end method

.method public getArtistId()J
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean;->getArtist()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean$ArtistBean;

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
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean;->getArtist()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean$ArtistBean;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean$ArtistBean;->getId()I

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
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean;->getArtist()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean$ArtistBean;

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
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean;->getArtist()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean$ArtistBean;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean$ArtistBean;->getName()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    return-object v0
.end method

.method public getArtists()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean;->artists:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getContentId()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean;->getId()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public getCover()Ljava/lang/String;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean;->getImage()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean$ImageBean;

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
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean;->getImage()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean$ImageBean;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean$ImageBean;->getLarge()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-nez v1, :cond_1

    .line 23
    .line 24
    return-object v0

    .line 25
    :cond_1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean;->getImage()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean$ImageBean;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean$ImageBean;->getSmall()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    if-nez v1, :cond_2

    .line 38
    .line 39
    return-object v0

    .line 40
    :cond_2
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean;->getImage()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean$ImageBean;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean$ImageBean;->getThumbnail()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    return-object v0
.end method

.method public getDuration()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean;->duration:I

    .line 2
    .line 3
    return v0
.end method

.method public getGenre()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean$GenreBean;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean;->genre:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean$GenreBean;

    .line 2
    .line 3
    return-object v0
.end method

.method public getId()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean;->id:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getImage()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean$ImageBean;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean;->image:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean$ImageBean;

    .line 2
    .line 3
    return-object v0
.end method

.method public getItemId()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean;->id:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getLabel()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean$LabelBean;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean;->label:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean$LabelBean;

    .line 2
    .line 3
    return-object v0
.end method

.method public getMaximum_bit_depth()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean;->maximum_bit_depth:I

    .line 2
    .line 3
    return v0
.end method

.method public getMaximum_channel_count()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean;->maximum_channel_count:I

    .line 2
    .line 3
    return v0
.end method

.method public getMaximum_sampling_rate()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean;->maximum_sampling_rate:F

    .line 2
    .line 3
    return v0
.end method

.method public getMedia_count()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean;->media_count:I

    .line 2
    .line 3
    return v0
.end method

.method public getPopularity()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean;->popularity:I

    .line 2
    .line 3
    return v0
.end method

.method public getPurchasable_at()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean;->purchasable_at:J

    .line 2
    .line 3
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getQobuz_id()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean;->qobuz_id:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getRelease_date_download()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean;->release_date_download:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getRelease_date_original()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean;->release_date_original:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getRelease_date_stream()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean;->release_date_stream:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getReleased_at()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean;->released_at:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getStreamable_at()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean;->streamable_at:J

    .line 2
    .line 3
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getTitle()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean;->title:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getTracks_count()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean;->tracks_count:I

    .line 2
    .line 3
    return v0
.end method

.method public getType()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "albums"

    .line 2
    .line 3
    return-object v0
.end method

.method public getUpc()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean;->upc:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getUrl()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean;->url:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public bridge synthetic getVersion()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean;->getVersion()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public getVersion()Ljava/lang/String;
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean;->version:Ljava/lang/String;

    return-object v0
.end method

.method public isAllowStreaming()Z
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/smartplayer/online/SimpleOnlinePlaylistItem;->isAllowStreaming()Z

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
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean;->displayable:Z

    .line 2
    .line 3
    return v0
.end method

.method public isDownloadable()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean;->downloadable:Z

    .line 2
    .line 3
    return v0
.end method

.method public isHires()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean;->hires:Z

    .line 2
    .line 3
    return v0
.end method

.method public isHires_streamable()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean;->hires_streamable:Z

    .line 2
    .line 3
    return v0
.end method

.method public isParental_warning()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean;->parental_warning:Z

    .line 2
    .line 3
    return v0
.end method

.method public isPreviewable()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean;->previewable:Z

    .line 2
    .line 3
    return v0
.end method

.method public isPurchasable()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean;->purchasable:Z

    .line 2
    .line 3
    return v0
.end method

.method public isSampleable()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean;->sampleable:Z

    .line 2
    .line 3
    return v0
.end method

.method public isStreamable()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean;->streamable:Z

    .line 2
    .line 3
    return v0
.end method

.method public setArticle_ids(Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean$ArticleIdsBean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean;->article_ids:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean$ArticleIdsBean;

    .line 2
    .line 3
    return-void
.end method

.method public setArticles(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "*>;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean;->articles:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method

.method public setArtist(Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean$ArtistBean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean;->artist:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean$ArtistBean;

    .line 2
    .line 3
    return-void
.end method

.method public setArtists(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean;->artists:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setDisplayable(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean;->displayable:Z

    .line 2
    .line 3
    return-void
.end method

.method public setDownloadable(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean;->downloadable:Z

    .line 2
    .line 3
    return-void
.end method

.method public setDuration(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean;->duration:I

    .line 2
    .line 3
    return-void
.end method

.method public setGenre(Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean$GenreBean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean;->genre:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean$GenreBean;

    .line 2
    .line 3
    return-void
.end method

.method public setHires(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean;->hires:Z

    .line 2
    .line 3
    return-void
.end method

.method public setHires_streamable(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean;->hires_streamable:Z

    .line 2
    .line 3
    return-void
.end method

.method public setId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean;->id:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setImage(Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean$ImageBean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean;->image:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean$ImageBean;

    .line 2
    .line 3
    return-void
.end method

.method public setLabel(Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean$LabelBean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean;->label:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean$LabelBean;

    .line 2
    .line 3
    return-void
.end method

.method public setMaximum_bit_depth(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean;->maximum_bit_depth:I

    .line 2
    .line 3
    return-void
.end method

.method public setMaximum_channel_count(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean;->maximum_channel_count:I

    .line 2
    .line 3
    return-void
.end method

.method public setMaximum_sampling_rate(F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean;->maximum_sampling_rate:F

    .line 2
    .line 3
    return-void
.end method

.method public setMedia_count(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean;->media_count:I

    .line 2
    .line 3
    return-void
.end method

.method public setParental_warning(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean;->parental_warning:Z

    .line 2
    .line 3
    return-void
.end method

.method public setPopularity(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean;->popularity:I

    .line 2
    .line 3
    return-void
.end method

.method public setPreviewable(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean;->previewable:Z

    .line 2
    .line 3
    return-void
.end method

.method public setPurchasable(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean;->purchasable:Z

    .line 2
    .line 3
    return-void
.end method

.method public setPurchasable_at(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean;->purchasable_at:J

    .line 2
    .line 3
    return-void
.end method

.method public setQobuz_id(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean;->qobuz_id:J

    .line 2
    .line 3
    return-void
.end method

.method public setRelease_date_download(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean;->release_date_download:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setRelease_date_original(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean;->release_date_original:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setRelease_date_stream(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean;->release_date_stream:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setReleased_at(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean;->released_at:J

    .line 2
    .line 3
    return-void
.end method

.method public setSampleable(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean;->sampleable:Z

    .line 2
    .line 3
    return-void
.end method

.method public setStreamable(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean;->streamable:Z

    .line 2
    .line 3
    return-void
.end method

.method public setStreamable_at(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean;->streamable_at:J

    .line 2
    .line 3
    return-void
.end method

.method public setTitle(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean;->title:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setTracks_count(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean;->tracks_count:I

    .line 2
    .line 3
    return-void
.end method

.method public setUpc(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean;->upc:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setUrl(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean;->url:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setVersion(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean;->version:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
