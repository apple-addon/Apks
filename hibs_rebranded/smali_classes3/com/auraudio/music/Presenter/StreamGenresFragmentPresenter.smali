.class public Lcom/auraudio/music/Presenter/StreamGenresFragmentPresenter;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lt5/g0;


# instance fields
.field mActivity:Landroid/app/Activity;

.field mContext:Landroid/content/Context;

.field private mIsFragmentHidden:Z

.field private mIsNeedUpdateUIWhenShow:Z

.field mList_PlaylistName:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field mMediaList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/subsonicapi/entity/Genre;",
            ">;"
        }
    .end annotation
.end field

.field mView:Lt5/g0$a;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/music/Presenter/StreamGenresFragmentPresenter;->mList_PlaylistName:Ljava/util/List;

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    iput-boolean v0, p0, Lcom/auraudio/music/Presenter/StreamGenresFragmentPresenter;->mIsFragmentHidden:Z

    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    iput-boolean v0, p0, Lcom/auraudio/music/Presenter/StreamGenresFragmentPresenter;->mIsNeedUpdateUIWhenShow:Z

    .line 16
    .line 17
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/Presenter/StreamGenresFragmentPresenter;Ljava/util/List;)Ljava/util/List;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/StreamGenresFragmentPresenter;->getStyleNameList(Ljava/util/List;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static convertToAudioInfos(Ljava/util/List;)Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;",
            ">;)",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamPlaylistBean;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamPlaylistBean;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Ljava/lang/StringBuilder;

    .line 7
    .line 8
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 9
    .line 10
    .line 11
    const-string v2, ""

    .line 12
    .line 13
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 17
    .line 18
    .line 19
    move-result-wide v2

    .line 20
    invoke-virtual {v1, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamPlaylistBean;->setId(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamPlaylistBean;->getId()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamPlaylistBean;->setSequence(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    new-instance v1, Ljava/util/ArrayList;

    .line 38
    .line 39
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 40
    .line 41
    .line 42
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 47
    .line 48
    .line 49
    move-result v2

    .line 50
    if-eqz v2, :cond_0

    .line 51
    .line 52
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    check-cast v2, Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;

    .line 57
    .line 58
    invoke-static {v2}, Lcom/auraudio/music/Presenter/StreamGenresFragmentPresenter;->convertToStreamAudioInfoBean(Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;)Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_0
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamPlaylistBean;->setTrackList(Ljava/util/List;)V

    .line 67
    .line 68
    .line 69
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/stream/StreamManager;->getInstance()Lcom/auraudio/music/smartplayer/online/stream/StreamManager;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/online/stream/StreamManager;->createMediaList(Lcom/auraudio/music/smartplayer/online/SimpleOnlinePlaylist;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    new-instance v0, Ljava/util/ArrayList;

    .line 78
    .line 79
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 80
    .line 81
    .line 82
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 83
    .line 84
    .line 85
    move-result v1

    .line 86
    const/4 v2, 0x0

    .line 87
    :goto_1
    if-ge v2, v1, :cond_1

    .line 88
    .line 89
    invoke-virtual {p0, v2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 90
    .line 91
    .line 92
    move-result-object v3

    .line 93
    check-cast v3, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 94
    .line 95
    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 96
    .line 97
    .line 98
    add-int/lit8 v2, v2, 0x1

    .line 99
    .line 100
    goto :goto_1

    .line 101
    :cond_1
    return-object v0
.end method

.method private static convertToStreamAudioInfoBean(Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;)Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;
    .locals 5

    .line 1
    new-instance v0, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;->album:Ljava/lang/String;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setAlbum(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;->artist:Ljava/lang/String;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setArtist(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget-object v1, p0, Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;->albumId:Ljava/lang/String;

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setAlbumId(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    new-instance v1, Ljava/lang/StringBuilder;

    .line 22
    .line 23
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 24
    .line 25
    .line 26
    iget v2, p0, Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;->bitRate:I

    .line 27
    .line 28
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    const-string v2, ""

    .line 32
    .line 33
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setBitrate(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    iget v1, p0, Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;->discNumber:I

    .line 44
    .line 45
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setCdNo(I)V

    .line 46
    .line 47
    .line 48
    iget v1, p0, Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;->duration:I

    .line 49
    .line 50
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setDuration(I)V

    .line 51
    .line 52
    .line 53
    invoke-static {}, LH6/a;->e()LH6/a;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    iget-object v3, p0, Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;->coverArt:Ljava/lang/String;

    .line 58
    .line 59
    invoke-virtual {v1, v3}, LH6/a;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setIcon(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    iget-object v1, p0, Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;->title:Ljava/lang/String;

    .line 67
    .line 68
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setDescription(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    iget-object v1, p0, Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;->id:Ljava/lang/String;

    .line 72
    .line 73
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setId(Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    iget-object v1, p0, Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;->title:Ljava/lang/String;

    .line 77
    .line 78
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setName(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    new-instance v1, Ljava/lang/StringBuilder;

    .line 82
    .line 83
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 84
    .line 85
    .line 86
    iget-wide v3, p0, Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;->size:J

    .line 87
    .line 88
    invoke-virtual {v1, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 92
    .line 93
    .line 94
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setSize(Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    iget v1, p0, Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;->track:I

    .line 102
    .line 103
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setTrackNo(I)V

    .line 104
    .line 105
    .line 106
    const/4 v1, 0x1

    .line 107
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setResourceExists(Z)V

    .line 108
    .line 109
    .line 110
    invoke-static {}, LH6/a;->e()LH6/a;

    .line 111
    .line 112
    .line 113
    move-result-object v1

    .line 114
    invoke-virtual {v1, p0}, LH6/a;->f(Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;)Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object p0

    .line 118
    invoke-virtual {v0, p0}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setUrl(Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    invoke-virtual {v0, v2}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setComposer(Ljava/lang/String;)V

    .line 122
    .line 123
    .line 124
    invoke-virtual {v0, v2}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setFormat(Ljava/lang/String;)V

    .line 125
    .line 126
    .line 127
    invoke-virtual {v0, v2}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setIsrc(Ljava/lang/String;)V

    .line 128
    .line 129
    .line 130
    invoke-virtual {v0, v2}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setWorkName(Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    return-object v0
.end method

.method private fetchData(Lcom/auraudio/subsonicapi/IData;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/subsonicapi/IData<",
            "Lcom/auraudio/subsonicapi/response/GenresResponse;",
            ">;)V"
        }
    .end annotation

    .line 1
    :try_start_0
    invoke-interface {p1}, Lcom/auraudio/subsonicapi/IData;->onStart()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, LH6/a;->e()LH6/a;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, LH6/a;->b()Lcom/auraudio/subsonicapi/SubsonicApiClient;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Lcom/auraudio/subsonicapi/SubsonicApiClient;->getApi()Lcom/auraudio/subsonicapi/ISubsonicApi;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-interface {v0}, Lcom/auraudio/subsonicapi/ISubsonicApi;->getGenres()Lretrofit2/Call;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    new-instance v1, Lcom/auraudio/music/Presenter/StreamGenresFragmentPresenter$2;

    .line 21
    .line 22
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/Presenter/StreamGenresFragmentPresenter$2;-><init>(Lcom/auraudio/music/Presenter/StreamGenresFragmentPresenter;Lcom/auraudio/subsonicapi/IData;)V

    .line 23
    .line 24
    .line 25
    invoke-interface {v0, v1}, Lretrofit2/Call;->enqueue(Lretrofit2/Callback;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :catch_0
    move-exception v0

    .line 30
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 31
    .line 32
    .line 33
    const-string v1, "error"

    .line 34
    .line 35
    invoke-interface {p1, v0, v1}, Lcom/auraudio/subsonicapi/IData;->onFailed(Ljava/lang/Throwable;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    :goto_0
    return-void
.end method

.method private static fetchSongsByGenre(Lcom/auraudio/subsonicapi/entity/Genre;)Ljava/util/List;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/subsonicapi/entity/Genre;",
            ")",
            "Ljava/util/List<",
            "Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    :try_start_0
    invoke-static {}, LH6/a;->e()LH6/a;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v1}, LH6/a;->b()Lcom/auraudio/subsonicapi/SubsonicApiClient;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    if-nez v1, :cond_0

    .line 15
    .line 16
    return-object v0

    .line 17
    :cond_0
    invoke-static {}, LH6/a;->e()LH6/a;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v1}, LH6/a;->b()Lcom/auraudio/subsonicapi/SubsonicApiClient;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {v1}, Lcom/auraudio/subsonicapi/SubsonicApiClient;->getApi()Lcom/auraudio/subsonicapi/ISubsonicApi;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    iget-object p0, p0, Lcom/auraudio/subsonicapi/entity/Genre;->name:Ljava/lang/String;

    .line 30
    .line 31
    const-string v2, ""

    .line 32
    .line 33
    const/16 v3, 0x1e

    .line 34
    .line 35
    const/4 v4, 0x0

    .line 36
    invoke-interface {v1, p0, v3, v4, v2}, Lcom/auraudio/subsonicapi/ISubsonicApi;->getSongsByGenre(Ljava/lang/String;IILjava/lang/String;)Lretrofit2/Call;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    invoke-interface {p0}, Lretrofit2/Call;->execute()Lretrofit2/Response;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    invoke-virtual {p0}, Lretrofit2/Response;->body()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    if-nez v1, :cond_1

    .line 49
    .line 50
    return-object v0

    .line 51
    :cond_1
    invoke-virtual {p0}, Lretrofit2/Response;->body()Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    check-cast p0, Lcom/auraudio/subsonicapi/response/GetSongsByGenreResponse;

    .line 56
    .line 57
    iget-object p0, p0, Lcom/auraudio/subsonicapi/response/GetSongsByGenreResponse;->songsByGenreList:Lcom/auraudio/subsonicapi/response/GetSongsByGenreResponse$SongsByGenreWrapper;

    .line 58
    .line 59
    iget-object p0, p0, Lcom/auraudio/subsonicapi/response/GetSongsByGenreResponse$SongsByGenreWrapper;->songsList:Ljava/util/List;

    .line 60
    .line 61
    invoke-interface {v0, p0}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 62
    .line 63
    .line 64
    goto :goto_0

    .line 65
    :catch_0
    move-exception p0

    .line 66
    invoke-static {p0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 67
    .line 68
    .line 69
    :goto_0
    return-object v0
.end method

.method public static synthetic g(Landroid/app/Activity;Lcom/auraudio/subsonicapi/entity/Genre;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/Presenter/StreamGenresFragmentPresenter;->lambda$showOptionMenu$2(Landroid/app/Activity;Lcom/auraudio/subsonicapi/entity/Genre;)V

    return-void
.end method

.method private getStyleNameList(Ljava/util/List;)Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/subsonicapi/entity/Genre;",
            ">;)",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    if-nez p1, :cond_0

    .line 7
    .line 8
    return-object v0

    .line 9
    :cond_0
    const/4 v1, 0x0

    .line 10
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    if-ge v1, v2, :cond_2

    .line 15
    .line 16
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    if-eqz v2, :cond_1

    .line 21
    .line 22
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    check-cast v2, Lcom/auraudio/subsonicapi/entity/Genre;

    .line 27
    .line 28
    iget-object v2, v2, Lcom/auraudio/subsonicapi/entity/Genre;->name:Ljava/lang/String;

    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_1
    const-string v2, ""

    .line 32
    .line 33
    :goto_1
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    add-int/lit8 v1, v1, 0x1

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_2
    return-object v0
.end method

.method private static synthetic lambda$showOptionMenu$0(Landroid/app/Activity;)V
    .locals 2

    .line 1
    instance-of v0, p0, Lcom/auraudio/music/Activity/BaseActivity;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p0, Lcom/auraudio/music/Activity/BaseActivity;

    .line 6
    .line 7
    const-string v0, "loading..."

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/Activity/BaseActivity;->showLoaddingDialog(Ljava/lang/String;Z)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method private static synthetic lambda$showOptionMenu$1(Landroid/app/Activity;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Ll6/b;->j(Landroid/content/Context;Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    instance-of p1, p0, Lcom/auraudio/music/Activity/BaseActivity;

    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    check-cast p0, Lcom/auraudio/music/Activity/BaseActivity;

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->dismissLoaddingDialog()V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method private static synthetic lambda$showOptionMenu$2(Landroid/app/Activity;Lcom/auraudio/subsonicapi/entity/Genre;)V
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/Presenter/M4;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/M4;-><init>(Landroid/app/Activity;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 7
    .line 8
    .line 9
    invoke-static {p1}, Lcom/auraudio/music/Presenter/StreamGenresFragmentPresenter;->fetchSongsByGenre(Lcom/auraudio/subsonicapi/entity/Genre;)Ljava/util/List;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-static {p1}, Lcom/auraudio/music/Presenter/StreamGenresFragmentPresenter;->convertToAudioInfos(Ljava/util/List;)Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    new-instance v0, Lcom/auraudio/music/Presenter/N4;

    .line 18
    .line 19
    invoke-direct {v0, p0, p1}, Lcom/auraudio/music/Presenter/N4;-><init>(Landroid/app/Activity;Ljava/util/List;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method private static synthetic lambda$showOptionMenu$3(Landroid/app/Activity;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Ll6/b;->e(Landroid/content/Context;Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static synthetic lambda$showOptionMenu$4(Lcom/auraudio/subsonicapi/entity/Genre;Landroid/app/Activity;)V
    .locals 1

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/Presenter/StreamGenresFragmentPresenter;->fetchSongsByGenre(Lcom/auraudio/subsonicapi/entity/Genre;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0}, Lcom/auraudio/music/Presenter/StreamGenresFragmentPresenter;->convertToAudioInfos(Ljava/util/List;)Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    new-instance v0, Lcom/auraudio/music/Presenter/P4;

    .line 10
    .line 11
    invoke-direct {v0, p1, p0}, Lcom/auraudio/music/Presenter/P4;-><init>(Landroid/app/Activity;Ljava/util/List;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method private static synthetic lambda$showOptionMenu$5(Ljava/util/List;Landroid/app/Activity;Lcom/auraudio/subsonicapi/entity/Genre;LP6/A;Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0

    .line 1
    invoke-interface {p0, p6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p4

    .line 5
    check-cast p4, Ljava/lang/String;

    .line 6
    .line 7
    const/4 p5, 0x0

    .line 8
    invoke-interface {p0, p5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p5

    .line 12
    invoke-virtual {p4, p5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result p5

    .line 16
    if-eqz p5, :cond_0

    .line 17
    .line 18
    new-instance p0, Ljava/lang/Thread;

    .line 19
    .line 20
    new-instance p4, Lcom/auraudio/music/Presenter/K4;

    .line 21
    .line 22
    invoke-direct {p4, p1, p2}, Lcom/auraudio/music/Presenter/K4;-><init>(Landroid/app/Activity;Lcom/auraudio/subsonicapi/entity/Genre;)V

    .line 23
    .line 24
    .line 25
    invoke-direct {p0, p4}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0}, Ljava/lang/Thread;->start()V

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    const/4 p5, 0x1

    .line 33
    invoke-interface {p0, p5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    invoke-virtual {p4, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result p0

    .line 41
    if-eqz p0, :cond_1

    .line 42
    .line 43
    new-instance p0, Ljava/lang/Thread;

    .line 44
    .line 45
    new-instance p4, Lcom/auraudio/music/Presenter/L4;

    .line 46
    .line 47
    invoke-direct {p4, p2, p1}, Lcom/auraudio/music/Presenter/L4;-><init>(Lcom/auraudio/subsonicapi/entity/Genre;Landroid/app/Activity;)V

    .line 48
    .line 49
    .line 50
    invoke-direct {p0, p4}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p0}, Ljava/lang/Thread;->start()V

    .line 54
    .line 55
    .line 56
    :cond_1
    :goto_0
    invoke-virtual {p3}, LP6/A;->dismiss()V

    .line 57
    .line 58
    .line 59
    return-void
.end method

.method private registerEventbus()V
    .locals 1

    .line 1
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->isRegistered(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->register(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method private showGenreInfoActivity(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamGenresFragmentPresenter;->mMediaList:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lcom/auraudio/subsonicapi/entity/Genre;

    .line 8
    .line 9
    if-nez p1, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamGenresFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 13
    .line 14
    iget-object p1, p1, Lcom/auraudio/subsonicapi/entity/Genre;->name:Ljava/lang/String;

    .line 15
    .line 16
    invoke-static {v0, p1}, Lcom/auraudio/music/Activity/StreamGenreInfoActivity;->M3(Landroid/content/Context;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method private static showOptionMenu(Landroid/app/Activity;Lcom/auraudio/subsonicapi/entity/Genre;)V
    .locals 6

    .line 1
    new-instance v0, LP6/A;

    .line 2
    .line 3
    const v1, 0x7f14016a

    .line 4
    .line 5
    .line 6
    const/16 v2, 0x62

    .line 7
    .line 8
    invoke-direct {v0, p0, v1, v2}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 9
    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 13
    .line 14
    .line 15
    const v2, 0x7f0d00e5

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, v2}, LP6/A;->m(I)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 22
    .line 23
    .line 24
    new-instance v2, Ljava/util/ArrayList;

    .line 25
    .line 26
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    const v4, 0x7f130054

    .line 34
    .line 35
    .line 36
    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    invoke-interface {v2, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0}, LP6/A;->s()Landroid/view/View;

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    const v4, 0x7f0a0258

    .line 48
    .line 49
    .line 50
    invoke-virtual {v3, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 51
    .line 52
    .line 53
    move-result-object v3

    .line 54
    check-cast v3, Landroid/widget/ListView;

    .line 55
    .line 56
    iget-object v4, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 57
    .line 58
    iget-object v5, p1, Lcom/auraudio/subsonicapi/entity/Genre;->name:Ljava/lang/String;

    .line 59
    .line 60
    invoke-virtual {v4, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 61
    .line 62
    .line 63
    new-instance v4, Lcom/auraudio/music/ui/adapters/DialogAdapter;

    .line 64
    .line 65
    const/4 v5, 0x0

    .line 66
    invoke-direct {v4, p0, v2, v5, v1}, Lcom/auraudio/music/ui/adapters/DialogAdapter;-><init>(Landroid/content/Context;Ljava/util/List;ZZ)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v3, v4}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 70
    .line 71
    .line 72
    new-instance v1, Lcom/auraudio/music/Presenter/O4;

    .line 73
    .line 74
    invoke-direct {v1, v2, p0, p1, v0}, Lcom/auraudio/music/Presenter/O4;-><init>(Ljava/util/List;Landroid/app/Activity;Lcom/auraudio/subsonicapi/entity/Genre;LP6/A;)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v3, v1}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v0}, LP6/A;->show()V

    .line 81
    .line 82
    .line 83
    return-void
.end method

.method private unregisterEventbus()V
    .locals 1

    .line 1
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->isRegistered(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->unregister(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public static synthetic v(Landroid/app/Activity;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/Presenter/StreamGenresFragmentPresenter;->lambda$showOptionMenu$1(Landroid/app/Activity;Ljava/util/List;)V

    return-void
.end method

.method public static synthetic w(Lcom/auraudio/subsonicapi/entity/Genre;Landroid/app/Activity;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/Presenter/StreamGenresFragmentPresenter;->lambda$showOptionMenu$4(Lcom/auraudio/subsonicapi/entity/Genre;Landroid/app/Activity;)V

    return-void
.end method

.method public static synthetic x(Ljava/util/List;Landroid/app/Activity;Lcom/auraudio/subsonicapi/entity/Genre;LP6/A;Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p8}, Lcom/auraudio/music/Presenter/StreamGenresFragmentPresenter;->lambda$showOptionMenu$5(Ljava/util/List;Landroid/app/Activity;Lcom/auraudio/subsonicapi/entity/Genre;LP6/A;Landroid/widget/AdapterView;Landroid/view/View;IJ)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic y(Landroid/app/Activity;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/Presenter/StreamGenresFragmentPresenter;->lambda$showOptionMenu$0(Landroid/app/Activity;)V

    return-void
.end method

.method public static synthetic z(Landroid/app/Activity;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/Presenter/StreamGenresFragmentPresenter;->lambda$showOptionMenu$3(Landroid/app/Activity;Ljava/util/List;)V

    return-void
.end method


# virtual methods
.method public getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/BatchModeTool;->getInstance()Lcom/auraudio/music/tools/BatchModeTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public getView(Lt5/g0$a;Landroid/app/Activity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/StreamGenresFragmentPresenter;->mView:Lt5/g0$a;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Presenter/StreamGenresFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 4
    .line 5
    iput-object p2, p0, Lcom/auraudio/music/Presenter/StreamGenresFragmentPresenter;->mContext:Landroid/content/Context;

    .line 6
    .line 7
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/StreamGenresFragmentPresenter;->registerEventbus()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public moveToPlaySelection(IILcom/auraudio/music/smartplayer/utils/RecorderL$Move_To_Position_Type;)I
    .locals 0

    const/4 p1, -0x1

    return p1
.end method

.method public onClickOptionButton(Landroid/view/View;I)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/StreamGenresFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamGenresFragmentPresenter;->mMediaList:Ljava/util/List;

    .line 4
    .line 5
    invoke-interface {v0, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    check-cast p2, Lcom/auraudio/subsonicapi/entity/Genre;

    .line 10
    .line 11
    invoke-static {p1, p2}, Lcom/auraudio/music/Presenter/StreamGenresFragmentPresenter;->showOptionMenu(Landroid/app/Activity;Lcom/auraudio/subsonicapi/entity/Genre;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public onDestroy()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/StreamGenresFragmentPresenter;->unregisterEventbus()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onEvent(LH4/D;)V
    .locals 1
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        sticky = true
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 2
    iget p1, p1, LH4/D;->b:I

    const/4 v0, -0x1

    if-eq p1, v0, :cond_0

    const/4 v0, 0x2

    if-eq p1, v0, :cond_0

    return-void

    .line 3
    :cond_0
    iget-boolean p1, p0, Lcom/auraudio/music/Presenter/StreamGenresFragmentPresenter;->mIsFragmentHidden:Z

    if-eqz p1, :cond_1

    const/4 p1, 0x1

    .line 4
    iput-boolean p1, p0, Lcom/auraudio/music/Presenter/StreamGenresFragmentPresenter;->mIsNeedUpdateUIWhenShow:Z

    goto :goto_0

    :cond_1
    const/4 p1, 0x0

    .line 5
    iput-boolean p1, p0, Lcom/auraudio/music/Presenter/StreamGenresFragmentPresenter;->mIsNeedUpdateUIWhenShow:Z

    .line 6
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/StreamGenresFragmentPresenter;->updateDatas()V

    :goto_0
    return-void
.end method

.method public onEvent(Lcom/auraudio/music/smartplayer/event/DeleteEvent;)V
    .locals 0
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        sticky = true
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 1
    return-void
.end method

.method public onHiddenChanged(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/Presenter/StreamGenresFragmentPresenter;->mIsFragmentHidden:Z

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    iget-boolean p1, p0, Lcom/auraudio/music/Presenter/StreamGenresFragmentPresenter;->mIsNeedUpdateUIWhenShow:Z

    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/StreamGenresFragmentPresenter;->updateDatas()V

    .line 10
    .line 11
    .line 12
    :cond_0
    invoke-static {}, Lcom/auraudio/music/tools/BatchModeTool;->getInstance()Lcom/auraudio/music/tools/BatchModeTool;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-virtual {p1}, Lcom/auraudio/music/tools/BatchModeTool;->getBatchModeState()Z

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    if-eqz p1, :cond_1

    .line 21
    .line 22
    invoke-static {}, Lcom/auraudio/music/tools/BatchModeTool;->getInstance()Lcom/auraudio/music/tools/BatchModeTool;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {p1}, Lcom/auraudio/music/tools/BatchModeTool;->cancelSelect()V

    .line 27
    .line 28
    .line 29
    :cond_1
    return-void
.end method

.method public onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/widget/AdapterView<",
            "*>;",
            "Landroid/view/View;",
            "IJ)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p3}, Lcom/auraudio/music/Presenter/StreamGenresFragmentPresenter;->showGenreInfoActivity(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onItemLongClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/widget/AdapterView<",
            "*>;",
            "Landroid/view/View;",
            "IJ)V"
        }
    .end annotation

    return-void
.end method

.method public updateDatas()V
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/Presenter/StreamGenresFragmentPresenter$1;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/StreamGenresFragmentPresenter$1;-><init>(Lcom/auraudio/music/Presenter/StreamGenresFragmentPresenter;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, v0}, Lcom/auraudio/music/Presenter/StreamGenresFragmentPresenter;->fetchData(Lcom/auraudio/subsonicapi/IData;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public updateUI()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamGenresFragmentPresenter;->mView:Lt5/g0$a;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/Presenter/StreamGenresFragmentPresenter;->mMediaList:Ljava/util/List;

    .line 4
    .line 5
    invoke-interface {v0, v1}, Lt5/g0$a;->c(Ljava/util/List;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
