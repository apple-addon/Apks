.class public Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean;
.super Lcom/auraudio/music/smartplayer/online/SimpleOnlinePlaylistItem;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "ItemsBean"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean$PerformerBean;,
        Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean$AlbumBean;,
        Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean$ComposerBean;,
        Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean$ArticleIdsBean;
    }
.end annotation


# instance fields
.field private album:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean$AlbumBean;

.field private article_ids:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean$ArticleIdsBean;

.field private audio_info:Ljava/lang/String;

.field private composer:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean$ComposerBean;

.field private copyright:Ljava/lang/String;

.field private created_at:I

.field private displayable:Z

.field private downloadable:Z

.field private duration:I

.field private hires:Z

.field private hires_streamable:Z

.field private id:J

.field private isrc:Ljava/lang/String;

.field private maximum_bit_depth:I

.field private maximum_channel_count:I

.field private maximum_sampling_rate:D

.field private media_number:I

.field private parental_warning:Z

.field private performer:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean$PerformerBean;

.field private performers:Ljava/lang/String;

.field private playlist_track_id:J

.field private position:I

.field private previewable:Z

.field private purchasable:Z

.field private purchasable_at:J

.field private sampleable:Z

.field private streamable:Z

.field private streamable_at:J

.field private title:Ljava/lang/String;

.field private track_number:I

.field private version:Ljava/lang/Object;

.field private work:Ljava/lang/String;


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
.method public getAlbum()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean$AlbumBean;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean;->album:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean$AlbumBean;

    .line 2
    .line 3
    return-object v0
.end method

.method public getAlbumId()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean;->getAlbum()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean$AlbumBean;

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
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean;->getAlbum()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean$AlbumBean;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean$AlbumBean;->getId()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    return-object v0
.end method

.method public getAlbumName()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean;->getAlbum()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean$AlbumBean;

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
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean;->getAlbum()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean$AlbumBean;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean$AlbumBean;->getTitle()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    return-object v0
.end method

.method public getArticle_ids()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean$ArticleIdsBean;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean;->article_ids:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean$ArticleIdsBean;

    .line 2
    .line 3
    return-object v0
.end method

.method public getArtistId()J
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean;->getPerformer()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean$PerformerBean;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean;->getPerformer()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean$PerformerBean;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean$PerformerBean;->getId()J

    .line 12
    .line 13
    .line 14
    move-result-wide v0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean;->getAlbum()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean$AlbumBean;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean;->getAlbum()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean$AlbumBean;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean$AlbumBean;->getArtist()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean$AlbumBean$ArtistBean;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    if-eqz v0, :cond_1

    .line 31
    .line 32
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean;->getAlbum()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean$AlbumBean;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean$AlbumBean;->getArtist()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean$AlbumBean$ArtistBean;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean$AlbumBean$ArtistBean;->getId()J

    .line 41
    .line 42
    .line 43
    move-result-wide v0

    .line 44
    goto :goto_0

    .line 45
    :cond_1
    const-wide/16 v0, 0x0

    .line 46
    .line 47
    :goto_0
    return-wide v0
.end method

.method public getArtistName()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean;->getPerformer()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean$PerformerBean;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean;->getPerformer()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean$PerformerBean;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean$PerformerBean;->getName()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean;->getAlbum()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean$AlbumBean;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean;->getAlbum()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean$AlbumBean;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean$AlbumBean;->getArtist()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean$AlbumBean$ArtistBean;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    if-eqz v0, :cond_1

    .line 31
    .line 32
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean;->getAlbum()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean$AlbumBean;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean$AlbumBean;->getArtist()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean$AlbumBean$ArtistBean;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean$AlbumBean$ArtistBean;->getName()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    goto :goto_0

    .line 45
    :cond_1
    const-string v0, ""

    .line 46
    .line 47
    :goto_0
    return-object v0
.end method

.method public getAudioQuality()Ljava/lang/String;
    .locals 5

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean;->getMaximum_bit_depth()I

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
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean;->getMaximum_sampling_rate()D

    .line 10
    .line 11
    .line 12
    move-result-wide v0

    .line 13
    const-wide/high16 v2, 0x4058000000000000L    # 96.0

    .line 14
    .line 15
    cmpl-double v4, v0, v2

    .line 16
    .line 17
    if-lez v4, :cond_0

    .line 18
    .line 19
    const-string v0, "HIRES_HIGH"

    .line 20
    .line 21
    return-object v0

    .line 22
    :cond_0
    const-string v0, "HIRES_NORMAL"

    .line 23
    .line 24
    return-object v0

    .line 25
    :cond_1
    const-string v0, "LOSSLESS"

    .line 26
    .line 27
    return-object v0
.end method

.method public getBitDepth()D
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean;->getMaximum_bit_depth()I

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
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean;->getMaximum_channel_count()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public getComposer()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean$ComposerBean;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean;->composer:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean$ComposerBean;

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
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean;->getPlaylist_track_id()J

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean;->copyright:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getCover()Ljava/lang/String;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean;->getAlbum()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean$AlbumBean;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, ""

    .line 6
    .line 7
    if-eqz v0, :cond_3

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean;->getAlbum()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean$AlbumBean;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean$AlbumBean;->getImage()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean$AlbumBean$ImageBean;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean;->getAlbum()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean$AlbumBean;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean$AlbumBean;->getImage()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean$AlbumBean$ImageBean;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean$AlbumBean$ImageBean;->getLarge()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    if-eqz v0, :cond_1

    .line 33
    .line 34
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean;->getAlbum()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean$AlbumBean;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean$AlbumBean;->getImage()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean$AlbumBean$ImageBean;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean$AlbumBean$ImageBean;->getLarge()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    goto :goto_0

    .line 47
    :cond_1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean;->getAlbum()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean$AlbumBean;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean$AlbumBean;->getImage()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean$AlbumBean$ImageBean;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean$AlbumBean$ImageBean;->getSmall()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    if-eqz v0, :cond_2

    .line 60
    .line 61
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean;->getAlbum()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean$AlbumBean;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean$AlbumBean;->getImage()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean$AlbumBean$ImageBean;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean$AlbumBean$ImageBean;->getSmall()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    goto :goto_0

    .line 74
    :cond_2
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean;->getAlbum()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean$AlbumBean;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean$AlbumBean;->getImage()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean$AlbumBean$ImageBean;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean$AlbumBean$ImageBean;->getThumbnail()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    if-eqz v0, :cond_3

    .line 87
    .line 88
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean;->getAlbum()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean$AlbumBean;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean$AlbumBean;->getImage()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean$AlbumBean$ImageBean;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean$AlbumBean$ImageBean;->getThumbnail()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v1

    .line 100
    :cond_3
    :goto_0
    return-object v1
.end method

.method public getCreated_at()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean;->created_at:I

    .line 2
    .line 3
    return v0
.end method

.method public getDuration()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean;->duration:I

    .line 2
    .line 3
    return v0
.end method

.method public getId()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean;->id:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getIsrc()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean;->isrc:Ljava/lang/String;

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
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean;->getId()J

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
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean;->maximum_bit_depth:I

    .line 2
    .line 3
    return v0
.end method

.method public getMaximum_channel_count()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean;->maximum_channel_count:I

    .line 2
    .line 3
    return v0
.end method

.method public getMaximum_sampling_rate()D
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean;->maximum_sampling_rate:D

    .line 2
    .line 3
    return-wide v0
.end method

.method public getMedia_number()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean;->media_number:I

    .line 2
    .line 3
    return v0
.end method

.method public getPerformer()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean$PerformerBean;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean;->performer:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean$PerformerBean;

    .line 2
    .line 3
    return-object v0
.end method

.method public getPerformers()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean;->performers:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getPlaylist_track_id()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean;->playlist_track_id:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getPosition()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean;->position:I

    .line 2
    .line 3
    return v0
.end method

.method public getPurchasable_at()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean;->purchasable_at:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getSampleRate()D
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean;->getMaximum_sampling_rate()D

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    return-wide v0
.end method

.method public getStreamable_at()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean;->streamable_at:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getTitle()Ljava/lang/String;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean;->getWork()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean;->title:Ljava/lang/String;

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean;->getWork()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_0

    .line 22
    .line 23
    new-instance v0, Ljava/lang/StringBuilder;

    .line 24
    .line 25
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean;->getWork()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    const-string v1, ": "

    .line 36
    .line 37
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean;->title:Ljava/lang/String;

    .line 41
    .line 42
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean;->title:Ljava/lang/String;

    .line 50
    .line 51
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean;->title:Ljava/lang/String;

    .line 52
    .line 53
    return-object v0
.end method

.method public getTrackNumber()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean;->getTrack_number()I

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
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean;->track_number:I

    .line 2
    .line 3
    return v0
.end method

.method public getType()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "tracks"

    .line 2
    .line 3
    return-object v0
.end method

.method public getUrl()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "http://www.qobuz.com"

    .line 2
    .line 3
    return-object v0
.end method

.method public getVersion()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean;->version:Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method

.method public getWork()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean;->work:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public isDisplayable()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean;->displayable:Z

    .line 2
    .line 3
    return v0
.end method

.method public isDownloadable()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean;->downloadable:Z

    .line 2
    .line 3
    return v0
.end method

.method public isHires()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean;->hires:Z

    .line 2
    .line 3
    return v0
.end method

.method public isHires_streamable()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean;->hires_streamable:Z

    .line 2
    .line 3
    return v0
.end method

.method public isParental_warning()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean;->parental_warning:Z

    .line 2
    .line 3
    return v0
.end method

.method public isPreviewable()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean;->previewable:Z

    .line 2
    .line 3
    return v0
.end method

.method public isPurchasable()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean;->purchasable:Z

    .line 2
    .line 3
    return v0
.end method

.method public isSampleable()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean;->sampleable:Z

    .line 2
    .line 3
    return v0
.end method

.method public isStreamable()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean;->streamable:Z

    .line 2
    .line 3
    return v0
.end method

.method public setAlbum(Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean$AlbumBean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean;->album:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean$AlbumBean;

    .line 2
    .line 3
    return-void
.end method

.method public setArticle_ids(Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean$ArticleIdsBean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean;->article_ids:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean$ArticleIdsBean;

    .line 2
    .line 3
    return-void
.end method

.method public setComposer(Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean$ComposerBean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean;->composer:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean$ComposerBean;

    .line 2
    .line 3
    return-void
.end method

.method public setCopyright(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean;->copyright:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setCreated_at(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean;->created_at:I

    .line 2
    .line 3
    return-void
.end method

.method public setDisplayable(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean;->displayable:Z

    .line 2
    .line 3
    return-void
.end method

.method public setDownloadable(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean;->downloadable:Z

    .line 2
    .line 3
    return-void
.end method

.method public setDuration(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean;->duration:I

    .line 2
    .line 3
    return-void
.end method

.method public setHires(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean;->hires:Z

    .line 2
    .line 3
    return-void
.end method

.method public setHires_streamable(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean;->hires_streamable:Z

    .line 2
    .line 3
    return-void
.end method

.method public setId(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean;->id:J

    .line 2
    .line 3
    return-void
.end method

.method public setIsrc(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean;->isrc:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setMaximum_bit_depth(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean;->maximum_bit_depth:I

    .line 2
    .line 3
    return-void
.end method

.method public setMaximum_channel_count(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean;->maximum_channel_count:I

    .line 2
    .line 3
    return-void
.end method

.method public setMaximum_sampling_rate(D)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean;->maximum_sampling_rate:D

    .line 2
    .line 3
    return-void
.end method

.method public setMedia_number(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean;->media_number:I

    .line 2
    .line 3
    return-void
.end method

.method public setParental_warning(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean;->parental_warning:Z

    .line 2
    .line 3
    return-void
.end method

.method public setPerformer(Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean$PerformerBean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean;->performer:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean$PerformerBean;

    .line 2
    .line 3
    return-void
.end method

.method public setPerformers(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean;->performers:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setPlaylist_track_id(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean;->playlist_track_id:J

    .line 2
    .line 3
    return-void
.end method

.method public setPosition(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean;->position:I

    .line 2
    .line 3
    return-void
.end method

.method public setPreviewable(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean;->previewable:Z

    .line 2
    .line 3
    return-void
.end method

.method public setPurchasable(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean;->purchasable:Z

    .line 2
    .line 3
    return-void
.end method

.method public setPurchasable_at(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean;->purchasable_at:J

    .line 2
    .line 3
    return-void
.end method

.method public setSampleable(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean;->sampleable:Z

    .line 2
    .line 3
    return-void
.end method

.method public setStreamable(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean;->streamable:Z

    .line 2
    .line 3
    return-void
.end method

.method public setStreamable_at(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean;->streamable_at:J

    .line 2
    .line 3
    return-void
.end method

.method public setTitle(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean;->title:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setTrack_number(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean;->track_number:I

    .line 2
    .line 3
    return-void
.end method

.method public setVersion(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean;->version:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public setWork(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$TracksBean$ItemsBean;->work:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
