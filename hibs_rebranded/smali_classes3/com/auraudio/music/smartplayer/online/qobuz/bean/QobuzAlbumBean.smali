.class public Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/online/onlinesource/b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean;,
        Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$ImageBean;,
        Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$GenreBean;,
        Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$ComposerBean;,
        Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$ArticleIdsBean;,
        Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$ArtistBean;,
        Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$LabelBean;,
        Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$ArticlesBean;
    }
.end annotation


# instance fields
.field private area:Ljava/lang/String;

.field private article_ids:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$ArticleIdsBean;

.field private articles:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$ArticlesBean;",
            ">;"
        }
    .end annotation
.end field

.field private artist:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$ArtistBean;

.field private artists:Ljava/lang/String;

.field private awards:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "*>;"
        }
    .end annotation
.end field

.field private catchline:Ljava/lang/String;

.field private composer:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$ComposerBean;

.field private copyright:Ljava/lang/String;

.field private created_at:J

.field private description:Ljava/lang/String;

.field private description_language:Ljava/lang/String;

.field private displayable:Z

.field private downloadable:Z

.field private duration:I

.field private genre:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$GenreBean;

.field private genres_list:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private goodies:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "*>;"
        }
    .end annotation
.end field

.field private hires:Z

.field private hires_streamable:Z

.field private id:Ljava/lang/String;

.field private image:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$ImageBean;

.field private is_official:Z

.field private label:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$LabelBean;

.field private maximum_bit_depth:I

.field private maximum_channel_count:I

.field private maximum_sampling_rate:F

.field private maximum_technical_specifications:Ljava/lang/String;

.field private media_count:I

.field private parental_warning:Z

.field private period:Ljava/lang/String;

.field private popularity:I

.field private previewable:Z

.field private product_sales_factors_monthly:F

.field private product_sales_factors_weekly:F

.field private product_sales_factors_yearly:F

.field private product_type:Ljava/lang/String;

.field private product_url:Ljava/lang/String;

.field private purchasable:Z

.field private purchasable_at:J

.field private qobuz_id:J

.field private recording_information:Ljava/lang/String;

.field private relative_url:Ljava/lang/String;

.field private release_date_download:Ljava/lang/String;

.field private release_date_original:Ljava/lang/String;

.field private release_date_stream:Ljava/lang/String;

.field private release_tags:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "*>;"
        }
    .end annotation
.end field

.field private release_type:Ljava/lang/String;

.field private released_at:J

.field private sampleable:Z

.field private slug:Ljava/lang/String;

.field private streamable:Z

.field private streamable_at:J

.field private subtitle:Ljava/lang/String;

.field private title:Ljava/lang/String;

.field private tracks:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean;

.field private tracks_count:I

.field private upc:Ljava/lang/String;

.field private url:Ljava/lang/String;

.field private version:Ljava/lang/String;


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
.method public getArticle_ids()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$ArticleIdsBean;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->article_ids:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$ArticleIdsBean;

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
            "Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$ArticlesBean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->articles:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public getArtist()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$ArtistBean;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->artist:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$ArtistBean;

    .line 2
    .line 3
    return-object v0
.end method

.method public getCatchline()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->catchline:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getComposer()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$ComposerBean;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->composer:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$ComposerBean;

    .line 2
    .line 3
    return-object v0
.end method

.method public getCopyright()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->copyright:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getCreated_at()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->created_at:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getDescription()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->description:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getDuration()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->duration:I

    .line 2
    .line 3
    return v0
.end method

.method public getGenre()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$GenreBean;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->genre:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$GenreBean;

    .line 2
    .line 3
    return-object v0
.end method

.method public getGenres_list()Ljava/util/List;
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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->genres_list:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public getId()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->id:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getImage()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$ImageBean;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->image:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$ImageBean;

    .line 2
    .line 3
    return-object v0
.end method

.method public getItem(I)Lcom/auraudio/music/online/onlinesource/a;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->getTracks()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean;->getItems()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean;

    .line 14
    .line 15
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean;->getAlbumName()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-eqz v1, :cond_2

    .line 24
    .line 25
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->getTitle()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean;->setAlbumName(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->getId()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean;->setAlbumId(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->getImage()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$ImageBean;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$ImageBean;->getLarge()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    if-nez v1, :cond_0

    .line 52
    .line 53
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->getImage()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$ImageBean;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$ImageBean;->getLarge()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean;->setCover(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->getImage()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$ImageBean;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$ImageBean;->getSmall()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 74
    .line 75
    .line 76
    move-result v1

    .line 77
    if-nez v1, :cond_1

    .line 78
    .line 79
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->getImage()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$ImageBean;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$ImageBean;->getSmall()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean;->setCover(Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    goto :goto_0

    .line 91
    :cond_1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->getImage()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$ImageBean;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$ImageBean;->getThumbnail()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v1

    .line 99
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean$ItemsBean;->setCover(Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    :cond_2
    :goto_0
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->getTracks()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean;->getItems()Ljava/util/List;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    check-cast p1, Lcom/auraudio/music/online/onlinesource/a;

    .line 115
    .line 116
    return-object p1
.end method

.method public getLabel()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$LabelBean;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->label:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$LabelBean;

    .line 2
    .line 3
    return-object v0
.end method

.method public getMaximum_bit_depth()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->maximum_bit_depth:I

    .line 2
    .line 3
    return v0
.end method

.method public getMaximum_channel_count()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->maximum_channel_count:I

    .line 2
    .line 3
    return v0
.end method

.method public getMaximum_sampling_rate()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->maximum_sampling_rate:F

    .line 2
    .line 3
    return v0
.end method

.method public getMaximum_technical_specifications()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->maximum_technical_specifications:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getMedia_count()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->media_count:I

    .line 2
    .line 3
    return v0
.end method

.method public getPopularity()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->popularity:I

    .line 2
    .line 3
    return v0
.end method

.method public getProduct_sales_factors_monthly()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->product_sales_factors_monthly:F

    .line 2
    .line 3
    return v0
.end method

.method public getProduct_sales_factors_weekly()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->product_sales_factors_weekly:F

    .line 2
    .line 3
    return v0
.end method

.method public getProduct_sales_factors_yearly()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->product_sales_factors_yearly:F

    .line 2
    .line 3
    return v0
.end method

.method public getProduct_type()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->product_type:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getProduct_url()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->product_url:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getPurchasable_at()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->purchasable_at:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getQobuz_id()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->qobuz_id:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getRelative_url()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->relative_url:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getRelease_date_download()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->release_date_download:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getRelease_date_original()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->release_date_original:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getRelease_date_stream()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->release_date_stream:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getReleased_at()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->released_at:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getSize()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->getTracks()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->getTracks()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean;->getItems()Ljava/util/List;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->getTracks()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean;->getItems()Ljava/util/List;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    return v0

    .line 30
    :cond_0
    const/4 v0, 0x0

    .line 31
    return v0
.end method

.method public getSlug()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->slug:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getStreamable_at()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->streamable_at:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getSubtitle()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->subtitle:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getTitle()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->title:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getTotalNumberOfItems()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->getTracks_count()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public getTracks()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->tracks:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean;

    .line 2
    .line 3
    return-object v0
.end method

.method public getTracks_count()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->tracks_count:I

    .line 2
    .line 3
    return v0
.end method

.method public getUpc()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->upc:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getUrl()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->url:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public isDisplayable()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->displayable:Z

    .line 2
    .line 3
    return v0
.end method

.method public isDownloadable()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->downloadable:Z

    .line 2
    .line 3
    return v0
.end method

.method public isHires()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->hires:Z

    .line 2
    .line 3
    return v0
.end method

.method public isHires_streamable()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->hires_streamable:Z

    .line 2
    .line 3
    return v0
.end method

.method public isParental_warning()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->parental_warning:Z

    .line 2
    .line 3
    return v0
.end method

.method public isPreviewable()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->previewable:Z

    .line 2
    .line 3
    return v0
.end method

.method public isPurchasable()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->purchasable:Z

    .line 2
    .line 3
    return v0
.end method

.method public isSampleable()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->sampleable:Z

    .line 2
    .line 3
    return v0
.end method

.method public isStreamable()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->streamable:Z

    .line 2
    .line 3
    return v0
.end method

.method public setArticle_ids(Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$ArticleIdsBean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->article_ids:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$ArticleIdsBean;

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
            "Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$ArticlesBean;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->articles:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method

.method public setArtist(Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$ArtistBean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->artist:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$ArtistBean;

    .line 2
    .line 3
    return-void
.end method

.method public setCatchline(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->catchline:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setComposer(Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$ComposerBean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->composer:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$ComposerBean;

    .line 2
    .line 3
    return-void
.end method

.method public setCopyright(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->copyright:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setCreated_at(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->created_at:J

    .line 2
    .line 3
    return-void
.end method

.method public setDescription(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->description:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setDisplayable(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->displayable:Z

    .line 2
    .line 3
    return-void
.end method

.method public setDownloadable(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->downloadable:Z

    .line 2
    .line 3
    return-void
.end method

.method public setDuration(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->duration:I

    .line 2
    .line 3
    return-void
.end method

.method public setGenre(Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$GenreBean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->genre:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$GenreBean;

    .line 2
    .line 3
    return-void
.end method

.method public setGenres_list(Ljava/util/List;)V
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
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->genres_list:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method

.method public setHires(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->hires:Z

    .line 2
    .line 3
    return-void
.end method

.method public setHires_streamable(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->hires_streamable:Z

    .line 2
    .line 3
    return-void
.end method

.method public setId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->id:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setImage(Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$ImageBean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->image:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$ImageBean;

    .line 2
    .line 3
    return-void
.end method

.method public setLabel(Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$LabelBean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->label:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$LabelBean;

    .line 2
    .line 3
    return-void
.end method

.method public setMaximum_bit_depth(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->maximum_bit_depth:I

    .line 2
    .line 3
    return-void
.end method

.method public setMaximum_channel_count(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->maximum_channel_count:I

    .line 2
    .line 3
    return-void
.end method

.method public setMaximum_sampling_rate(F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->maximum_sampling_rate:F

    .line 2
    .line 3
    return-void
.end method

.method public setMaximum_technical_specifications(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->maximum_technical_specifications:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setMedia_count(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->media_count:I

    .line 2
    .line 3
    return-void
.end method

.method public setParental_warning(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->parental_warning:Z

    .line 2
    .line 3
    return-void
.end method

.method public setPopularity(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->popularity:I

    .line 2
    .line 3
    return-void
.end method

.method public setPreviewable(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->previewable:Z

    .line 2
    .line 3
    return-void
.end method

.method public setProduct_sales_factors_monthly(F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->product_sales_factors_monthly:F

    .line 2
    .line 3
    return-void
.end method

.method public setProduct_sales_factors_weekly(F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->product_sales_factors_weekly:F

    .line 2
    .line 3
    return-void
.end method

.method public setProduct_sales_factors_yearly(F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->product_sales_factors_yearly:F

    .line 2
    .line 3
    return-void
.end method

.method public setProduct_type(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->product_type:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setProduct_url(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->product_url:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setPurchasable(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->purchasable:Z

    .line 2
    .line 3
    return-void
.end method

.method public setPurchasable_at(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->purchasable_at:J

    .line 2
    .line 3
    return-void
.end method

.method public setQobuz_id(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->qobuz_id:J

    .line 2
    .line 3
    return-void
.end method

.method public setRelative_url(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->relative_url:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setRelease_date_download(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->release_date_download:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setRelease_date_original(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->release_date_original:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setRelease_date_stream(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->release_date_stream:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setReleased_at(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->released_at:J

    .line 2
    .line 3
    return-void
.end method

.method public setSampleable(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->sampleable:Z

    .line 2
    .line 3
    return-void
.end method

.method public setSlug(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->slug:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setStreamable(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->streamable:Z

    .line 2
    .line 3
    return-void
.end method

.method public setStreamable_at(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->streamable_at:J

    .line 2
    .line 3
    return-void
.end method

.method public setSubtitle(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->subtitle:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setTitle(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->title:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setTracks(Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->tracks:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean$TracksBean;

    .line 2
    .line 3
    return-void
.end method

.method public setTracks_count(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->tracks_count:I

    .line 2
    .line 3
    return-void
.end method

.method public setUpc(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->upc:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setUrl(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;->url:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
