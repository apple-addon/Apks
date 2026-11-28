.class public Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lt5/d0;


# static fields
.field private static final PAGE_SIZE:I = 0xbb8


# instance fields
.field private mActivity:Landroid/app/Activity;

.field private mAllSongFragmentView:Lt5/d0$a;

.field private mContext:Landroid/app/Activity;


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

.method public static synthetic access$000(Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter;)Landroid/app/Activity;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$100(Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter;)Lt5/d0$a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter;->mAllSongFragmentView:Lt5/d0$a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static convertToStreamAudioInfoBean(Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;)Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;
    .locals 3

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
    iget v1, p0, Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;->bitRate:I

    .line 22
    .line 23
    invoke-static {v1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setBitrate(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    iget v1, p0, Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;->discNumber:I

    .line 31
    .line 32
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setCdNo(I)V

    .line 33
    .line 34
    .line 35
    iget v1, p0, Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;->duration:I

    .line 36
    .line 37
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setDuration(I)V

    .line 38
    .line 39
    .line 40
    invoke-static {}, LH6/a;->e()LH6/a;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    iget-object v2, p0, Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;->coverArt:Ljava/lang/String;

    .line 45
    .line 46
    invoke-virtual {v1, v2}, LH6/a;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setIcon(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    iget-object v1, p0, Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;->title:Ljava/lang/String;

    .line 54
    .line 55
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setDescription(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    iget-object v1, p0, Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;->id:Ljava/lang/String;

    .line 59
    .line 60
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setId(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    iget-object v1, p0, Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;->title:Ljava/lang/String;

    .line 64
    .line 65
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setName(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    iget-wide v1, p0, Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;->size:J

    .line 69
    .line 70
    invoke-static {v1, v2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setSize(Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    iget v1, p0, Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;->track:I

    .line 78
    .line 79
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setTrackNo(I)V

    .line 80
    .line 81
    .line 82
    const/4 v1, 0x1

    .line 83
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setResourceExists(Z)V

    .line 84
    .line 85
    .line 86
    invoke-static {}, LH6/a;->e()LH6/a;

    .line 87
    .line 88
    .line 89
    move-result-object v1

    .line 90
    invoke-virtual {v1, p0}, LH6/a;->f(Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;)Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object p0

    .line 94
    invoke-virtual {v0, p0}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setUrl(Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    const-string p0, ""

    .line 98
    .line 99
    invoke-virtual {v0, p0}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setComposer(Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    invoke-virtual {v0, p0}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setFormat(Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {v0, p0}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setIsrc(Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {v0, p0}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setWorkName(Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    return-object v0
.end method

.method public static downloadSong(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V
    .locals 4

    .line 1
    instance-of v0, p0, Landroid/app/Activity;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance p1, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    .line 9
    .line 10
    const-string p2, "error! context : "

    .line 11
    .line 12
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    const-string p2, "downloadSong"

    .line 23
    .line 24
    invoke-static {p2, p1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 25
    .line 26
    .line 27
    new-instance p1, Ljava/lang/StringBuilder;

    .line 28
    .line 29
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 30
    .line 31
    .line 32
    const-string p2, "error! context :"

    .line 33
    .line 34
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-static {p0, p1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    return-void

    .line 48
    :cond_0
    new-instance v0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;

    .line 49
    .line 50
    move-object v1, p0

    .line 51
    check-cast v1, Landroid/app/Activity;

    .line 52
    .line 53
    invoke-direct {v0, v1}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;-><init>(Landroid/app/Activity;)V

    .line 54
    .line 55
    .line 56
    const v1, 0x7f130502

    .line 57
    .line 58
    .line 59
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    const v2, 0x7f1305b2

    .line 64
    .line 65
    .line 66
    invoke-static {p0, v2}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v2

    .line 70
    new-instance v3, Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter$6;

    .line 71
    .line 72
    invoke-direct {v3, p0, p1, p2}, Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter$6;-><init>(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {v0, v1, v2, v3}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->checkPermissionsAndAcquire(Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/helpers/AcquirePermissionsHelper$PermissionsCallBack;)V

    .line 76
    .line 77
    .line 78
    return-void
.end method

.method private fetchData(Lcom/auraudio/subsonicapi/IData;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/subsonicapi/IData<",
            "Lcom/auraudio/subsonicapi/response/GetRandomSongsResponse;",
            ">;)V"
        }
    .end annotation

    .line 1
    :try_start_0
    invoke-static {}, LH6/a;->e()LH6/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, LH6/a;->b()Lcom/auraudio/subsonicapi/SubsonicApiClient;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    invoke-interface {p1}, Lcom/auraudio/subsonicapi/IData;->onStart()V

    .line 13
    .line 14
    .line 15
    invoke-static {}, LH6/a;->e()LH6/a;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, LH6/a;->b()Lcom/auraudio/subsonicapi/SubsonicApiClient;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v0}, Lcom/auraudio/subsonicapi/SubsonicApiClient;->getApi()Lcom/auraudio/subsonicapi/ISubsonicApi;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    const-string v6, ""

    .line 28
    .line 29
    const/16 v2, 0xbb8

    .line 30
    .line 31
    const/4 v3, 0x0

    .line 32
    const/4 v4, 0x0

    .line 33
    const/4 v5, 0x0

    .line 34
    invoke-interface/range {v1 .. v6}, Lcom/auraudio/subsonicapi/ISubsonicApi;->getRandomSongs(ILjava/lang/String;IILjava/lang/String;)Lretrofit2/Call;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    new-instance v1, Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter$4;

    .line 39
    .line 40
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter$4;-><init>(Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter;Lcom/auraudio/subsonicapi/IData;)V

    .line 41
    .line 42
    .line 43
    invoke-interface {v0, v1}, Lretrofit2/Call;->enqueue(Lretrofit2/Callback;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 44
    .line 45
    .line 46
    goto :goto_0

    .line 47
    :catch_0
    move-exception v0

    .line 48
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 49
    .line 50
    .line 51
    const-string v1, "error"

    .line 52
    .line 53
    invoke-interface {p1, v0, v1}, Lcom/auraudio/subsonicapi/IData;->onFailed(Ljava/lang/Throwable;Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    :goto_0
    return-void
.end method

.method private fetchData2(Lcom/auraudio/subsonicapi/IData;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/subsonicapi/IData<",
            "Lcom/auraudio/subsonicapi/response/GetSongsResponse;",
            ">;)V"
        }
    .end annotation

    .line 1
    :try_start_0
    invoke-static {}, LH6/a;->e()LH6/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, LH6/a;->b()Lcom/auraudio/subsonicapi/SubsonicApiClient;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    invoke-interface {p1}, Lcom/auraudio/subsonicapi/IData;->onStart()V

    .line 13
    .line 14
    .line 15
    invoke-static {}, LH6/a;->e()LH6/a;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, LH6/a;->b()Lcom/auraudio/subsonicapi/SubsonicApiClient;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v0}, Lcom/auraudio/subsonicapi/SubsonicApiClient;->getApi()Lcom/auraudio/subsonicapi/ISubsonicApi;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    const-string v1, ""

    .line 28
    .line 29
    const/16 v2, 0xbb8

    .line 30
    .line 31
    invoke-interface {v0, v2, v1}, Lcom/auraudio/subsonicapi/ISubsonicApi;->getSongs(ILjava/lang/String;)Lretrofit2/Call;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    new-instance v1, Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter$5;

    .line 36
    .line 37
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter$5;-><init>(Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter;Lcom/auraudio/subsonicapi/IData;)V

    .line 38
    .line 39
    .line 40
    invoke-interface {v0, v1}, Lretrofit2/Call;->enqueue(Lretrofit2/Callback;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :catch_0
    move-exception v0

    .line 45
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 46
    .line 47
    .line 48
    const-string v1, "error"

    .line 49
    .line 50
    invoke-interface {p1, v0, v1}, Lcom/auraudio/subsonicapi/IData;->onFailed(Ljava/lang/Throwable;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    :goto_0
    return-void
.end method

.method public static synthetic g(Ljava/util/List;Landroid/content/Context;Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;LP6/A;Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p8}, Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter;->lambda$showOptionMenu$2(Ljava/util/List;Landroid/content/Context;Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;LP6/A;Landroid/widget/AdapterView;Landroid/view/View;IJ)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static getMediaList(Ljava/util/List;)Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;",
            ">;)",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;"
        }
    .end annotation

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    return-object p0

    .line 5
    :cond_0
    new-instance v0, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamPlaylistBean;

    .line 6
    .line 7
    invoke-direct {v0}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamPlaylistBean;-><init>()V

    .line 8
    .line 9
    .line 10
    new-instance v1, Ljava/lang/StringBuilder;

    .line 11
    .line 12
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 13
    .line 14
    .line 15
    const-string v2, ""

    .line 16
    .line 17
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 21
    .line 22
    .line 23
    move-result-wide v2

    .line 24
    invoke-virtual {v1, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamPlaylistBean;->setId(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamPlaylistBean;->getId()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamPlaylistBean;->setSequence(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    new-instance v1, Ljava/util/ArrayList;

    .line 42
    .line 43
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 44
    .line 45
    .line 46
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 51
    .line 52
    .line 53
    move-result v2

    .line 54
    if-eqz v2, :cond_1

    .line 55
    .line 56
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    check-cast v2, Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;

    .line 61
    .line 62
    invoke-static {v2}, Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter;->convertToStreamAudioInfoBean(Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;)Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_1
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamPlaylistBean;->setTrackList(Ljava/util/List;)V

    .line 71
    .line 72
    .line 73
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/stream/StreamManager;->getInstance()Lcom/auraudio/music/smartplayer/online/stream/StreamManager;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/online/stream/StreamManager;->createMediaList(Lcom/auraudio/music/smartplayer/online/SimpleOnlinePlaylist;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    return-object p0
.end method

.method private static synthetic lambda$showOptionMenu$0(Landroid/content/Context;)V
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

.method private static synthetic lambda$showOptionMenu$1(Landroid/content/Context;Ljava/util/List;)V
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

.method private static synthetic lambda$showOptionMenu$2(Ljava/util/List;Landroid/content/Context;Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;LP6/A;Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0

    .line 1
    invoke-interface {p0, p6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 8
    .line 9
    .line 10
    move-result-object p4

    .line 11
    const p5, 0x7f130054

    .line 12
    .line 13
    .line 14
    invoke-virtual {p4, p5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p4

    .line 18
    invoke-virtual {p0, p4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result p4

    .line 22
    const/4 p5, 0x0

    .line 23
    if-eqz p4, :cond_1

    .line 24
    .line 25
    const-string p0, "add to next play"

    .line 26
    .line 27
    invoke-static {p0}, Lcom/hiby/music/sdk/util/LogPlus;->d(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    move-object p0, p1

    .line 31
    check-cast p0, Landroid/app/Activity;

    .line 32
    .line 33
    new-instance p4, Lcom/auraudio/music/Presenter/m4;

    .line 34
    .line 35
    invoke-direct {p4, p1}, Lcom/auraudio/music/Presenter/m4;-><init>(Landroid/content/Context;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0, p4}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 39
    .line 40
    .line 41
    new-instance p4, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamPlaylistBean;

    .line 42
    .line 43
    invoke-direct {p4}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamPlaylistBean;-><init>()V

    .line 44
    .line 45
    .line 46
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 47
    .line 48
    .line 49
    move-result-wide p6

    .line 50
    invoke-static {p6, p7}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p6

    .line 54
    invoke-virtual {p4, p6}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamPlaylistBean;->setId(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {p4}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamPlaylistBean;->getId()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p6

    .line 61
    invoke-virtual {p4, p6}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamPlaylistBean;->setSequence(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    new-instance p6, Ljava/util/ArrayList;

    .line 65
    .line 66
    invoke-direct {p6}, Ljava/util/ArrayList;-><init>()V

    .line 67
    .line 68
    .line 69
    invoke-static {p2}, Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter;->convertToStreamAudioInfoBean(Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;)Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;

    .line 70
    .line 71
    .line 72
    move-result-object p2

    .line 73
    invoke-interface {p6, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    invoke-virtual {p4, p6}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamPlaylistBean;->setTrackList(Ljava/util/List;)V

    .line 77
    .line 78
    .line 79
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/stream/StreamManager;->getInstance()Lcom/auraudio/music/smartplayer/online/stream/StreamManager;

    .line 80
    .line 81
    .line 82
    move-result-object p2

    .line 83
    invoke-virtual {p2, p4}, Lcom/auraudio/music/smartplayer/online/stream/StreamManager;->createMediaList(Lcom/auraudio/music/smartplayer/online/SimpleOnlinePlaylist;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 84
    .line 85
    .line 86
    move-result-object p2

    .line 87
    new-instance p4, Ljava/util/ArrayList;

    .line 88
    .line 89
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 90
    .line 91
    .line 92
    move-result p6

    .line 93
    invoke-direct {p4, p6}, Ljava/util/ArrayList;-><init>(I)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 97
    .line 98
    .line 99
    move-result p6

    .line 100
    :goto_0
    if-ge p5, p6, :cond_0

    .line 101
    .line 102
    invoke-virtual {p2, p5}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 103
    .line 104
    .line 105
    move-result-object p7

    .line 106
    check-cast p7, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 107
    .line 108
    invoke-interface {p4, p7}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 109
    .line 110
    .line 111
    add-int/lit8 p5, p5, 0x1

    .line 112
    .line 113
    goto :goto_0

    .line 114
    :cond_0
    new-instance p2, Lcom/auraudio/music/Presenter/n4;

    .line 115
    .line 116
    invoke-direct {p2, p1, p4}, Lcom/auraudio/music/Presenter/n4;-><init>(Landroid/content/Context;Ljava/util/List;)V

    .line 117
    .line 118
    .line 119
    invoke-virtual {p0, p2}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 120
    .line 121
    .line 122
    goto/16 :goto_2

    .line 123
    .line 124
    :cond_1
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 125
    .line 126
    .line 127
    move-result-object p4

    .line 128
    const p6, 0x7f130057

    .line 129
    .line 130
    .line 131
    invoke-virtual {p4, p6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object p4

    .line 135
    invoke-virtual {p0, p4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 136
    .line 137
    .line 138
    move-result p4

    .line 139
    if-eqz p4, :cond_3

    .line 140
    .line 141
    new-instance p0, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamPlaylistBean;

    .line 142
    .line 143
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamPlaylistBean;-><init>()V

    .line 144
    .line 145
    .line 146
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 147
    .line 148
    .line 149
    move-result-wide p6

    .line 150
    invoke-static {p6, p7}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object p4

    .line 154
    invoke-virtual {p0, p4}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamPlaylistBean;->setId(Ljava/lang/String;)V

    .line 155
    .line 156
    .line 157
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamPlaylistBean;->getId()Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object p4

    .line 161
    invoke-virtual {p0, p4}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamPlaylistBean;->setSequence(Ljava/lang/String;)V

    .line 162
    .line 163
    .line 164
    new-instance p4, Ljava/util/ArrayList;

    .line 165
    .line 166
    invoke-direct {p4}, Ljava/util/ArrayList;-><init>()V

    .line 167
    .line 168
    .line 169
    invoke-static {p2}, Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter;->convertToStreamAudioInfoBean(Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;)Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;

    .line 170
    .line 171
    .line 172
    move-result-object p2

    .line 173
    invoke-interface {p4, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 174
    .line 175
    .line 176
    invoke-virtual {p0, p4}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamPlaylistBean;->setTrackList(Ljava/util/List;)V

    .line 177
    .line 178
    .line 179
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/stream/StreamManager;->getInstance()Lcom/auraudio/music/smartplayer/online/stream/StreamManager;

    .line 180
    .line 181
    .line 182
    move-result-object p2

    .line 183
    invoke-virtual {p2, p0}, Lcom/auraudio/music/smartplayer/online/stream/StreamManager;->createMediaList(Lcom/auraudio/music/smartplayer/online/SimpleOnlinePlaylist;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 184
    .line 185
    .line 186
    move-result-object p0

    .line 187
    new-instance p2, Ljava/util/ArrayList;

    .line 188
    .line 189
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 190
    .line 191
    .line 192
    move-result p4

    .line 193
    invoke-direct {p2, p4}, Ljava/util/ArrayList;-><init>(I)V

    .line 194
    .line 195
    .line 196
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 197
    .line 198
    .line 199
    move-result p4

    .line 200
    :goto_1
    if-ge p5, p4, :cond_2

    .line 201
    .line 202
    invoke-virtual {p0, p5}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 203
    .line 204
    .line 205
    move-result-object p6

    .line 206
    check-cast p6, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 207
    .line 208
    invoke-interface {p2, p6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 209
    .line 210
    .line 211
    add-int/lit8 p5, p5, 0x1

    .line 212
    .line 213
    goto :goto_1

    .line 214
    :cond_2
    invoke-static {p1, p2}, Ll6/b;->e(Landroid/content/Context;Ljava/util/List;)V

    .line 215
    .line 216
    .line 217
    goto :goto_2

    .line 218
    :cond_3
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 219
    .line 220
    .line 221
    move-result-object p4

    .line 222
    const p6, 0x7f130631

    .line 223
    .line 224
    .line 225
    invoke-virtual {p4, p6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 226
    .line 227
    .line 228
    move-result-object p4

    .line 229
    invoke-virtual {p0, p4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 230
    .line 231
    .line 232
    move-result p4

    .line 233
    if-eqz p4, :cond_4

    .line 234
    .line 235
    new-instance p0, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamPlaylistBean;

    .line 236
    .line 237
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamPlaylistBean;-><init>()V

    .line 238
    .line 239
    .line 240
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 241
    .line 242
    .line 243
    move-result-wide p6

    .line 244
    invoke-static {p6, p7}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 245
    .line 246
    .line 247
    move-result-object p4

    .line 248
    invoke-virtual {p0, p4}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamPlaylistBean;->setId(Ljava/lang/String;)V

    .line 249
    .line 250
    .line 251
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamPlaylistBean;->getId()Ljava/lang/String;

    .line 252
    .line 253
    .line 254
    move-result-object p4

    .line 255
    invoke-virtual {p0, p4}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamPlaylistBean;->setSequence(Ljava/lang/String;)V

    .line 256
    .line 257
    .line 258
    new-instance p4, Ljava/util/ArrayList;

    .line 259
    .line 260
    invoke-direct {p4}, Ljava/util/ArrayList;-><init>()V

    .line 261
    .line 262
    .line 263
    invoke-static {p2}, Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter;->convertToStreamAudioInfoBean(Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;)Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;

    .line 264
    .line 265
    .line 266
    move-result-object p2

    .line 267
    invoke-interface {p4, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 268
    .line 269
    .line 270
    invoke-virtual {p0, p4}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamPlaylistBean;->setTrackList(Ljava/util/List;)V

    .line 271
    .line 272
    .line 273
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/stream/StreamManager;->getInstance()Lcom/auraudio/music/smartplayer/online/stream/StreamManager;

    .line 274
    .line 275
    .line 276
    move-result-object p2

    .line 277
    invoke-virtual {p2, p0}, Lcom/auraudio/music/smartplayer/online/stream/StreamManager;->createMediaList(Lcom/auraudio/music/smartplayer/online/SimpleOnlinePlaylist;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 278
    .line 279
    .line 280
    move-result-object p0

    .line 281
    invoke-virtual {p0, p5}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 282
    .line 283
    .line 284
    move-result-object p0

    .line 285
    check-cast p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 286
    .line 287
    invoke-static {p5, p1, p0}, Lcom/auraudio/music/tools/AudioOptionTool;->showSongInfo(ILandroid/content/Context;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 288
    .line 289
    .line 290
    goto :goto_2

    .line 291
    :cond_4
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 292
    .line 293
    .line 294
    move-result-object p4

    .line 295
    const p5, 0x7f130227

    .line 296
    .line 297
    .line 298
    invoke-virtual {p4, p5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 299
    .line 300
    .line 301
    move-result-object p4

    .line 302
    invoke-virtual {p0, p4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 303
    .line 304
    .line 305
    move-result p0

    .line 306
    if-eqz p0, :cond_5

    .line 307
    .line 308
    iget-object p0, p2, Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;->url:Ljava/lang/String;

    .line 309
    .line 310
    new-instance p4, Ljava/lang/StringBuilder;

    .line 311
    .line 312
    invoke-direct {p4}, Ljava/lang/StringBuilder;-><init>()V

    .line 313
    .line 314
    .line 315
    iget-object p5, p2, Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;->title:Ljava/lang/String;

    .line 316
    .line 317
    invoke-virtual {p4, p5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 318
    .line 319
    .line 320
    const-string p5, "."

    .line 321
    .line 322
    invoke-virtual {p4, p5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 323
    .line 324
    .line 325
    iget-object p2, p2, Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;->suffix:Ljava/lang/String;

    .line 326
    .line 327
    invoke-virtual {p4, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 328
    .line 329
    .line 330
    invoke-virtual {p4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 331
    .line 332
    .line 333
    move-result-object p2

    .line 334
    invoke-static {p1, p0, p2}, Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter;->downloadSong(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    .line 335
    .line 336
    .line 337
    :cond_5
    :goto_2
    invoke-virtual {p3}, LP6/A;->dismiss()V

    .line 338
    .line 339
    .line 340
    return-void
.end method

.method private playSongWhenItemClick(Ljava/util/List;I)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;",
            ">;I)V"
        }
    .end annotation

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    if-ltz p2, :cond_5

    .line 5
    .line 6
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    goto :goto_1

    .line 13
    :cond_1
    invoke-interface {p1, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;

    .line 18
    .line 19
    if-nez v0, :cond_2

    .line 20
    .line 21
    return-void

    .line 22
    :cond_2
    invoke-static {p1}, Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter;->getMediaList(Ljava/util/List;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    if-nez p1, :cond_3

    .line 27
    .line 28
    return-void

    .line 29
    :cond_3
    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 34
    .line 35
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;->play()V

    .line 36
    .line 37
    .line 38
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 39
    .line 40
    .line 41
    move-result p2

    .line 42
    if-eqz p2, :cond_4

    .line 43
    .line 44
    new-instance p2, Landroid/content/Intent;

    .line 45
    .line 46
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter;->mContext:Landroid/app/Activity;

    .line 47
    .line 48
    const-class v1, Lcom/auraudio/music/Activity/AudioPlayTVActivity;

    .line 49
    .line 50
    invoke-direct {p2, v0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 51
    .line 52
    .line 53
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter;->mContext:Landroid/app/Activity;

    .line 54
    .line 55
    invoke-virtual {v0, p2}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    .line 56
    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_4
    iget-object p2, p0, Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 60
    .line 61
    invoke-static {p2}, Lcom/auraudio/music/tools/Util;->startAudioPlayActivityIfAllowed(Landroid/content/Context;)V

    .line 62
    .line 63
    .line 64
    :goto_0
    iget-object p2, p0, Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter;->mAllSongFragmentView:Lt5/d0$a;

    .line 65
    .line 66
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->uuid()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    invoke-interface {p2, p1}, Lt5/d0$a;->m(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    :cond_5
    :goto_1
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

.method public static showOptionMenu(Landroid/content/Context;Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;)V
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
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    const v4, 0x7f130631

    .line 48
    .line 49
    .line 50
    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v3

    .line 54
    invoke-interface {v2, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 58
    .line 59
    .line 60
    move-result-object v3

    .line 61
    const v4, 0x7f130227

    .line 62
    .line 63
    .line 64
    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v3

    .line 68
    invoke-interface {v2, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    invoke-virtual {v0}, LP6/A;->s()Landroid/view/View;

    .line 72
    .line 73
    .line 74
    move-result-object v3

    .line 75
    const v4, 0x7f0a0258

    .line 76
    .line 77
    .line 78
    invoke-virtual {v3, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 79
    .line 80
    .line 81
    move-result-object v3

    .line 82
    check-cast v3, Landroid/widget/ListView;

    .line 83
    .line 84
    iget-object v4, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 85
    .line 86
    iget-object v5, p1, Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;->title:Ljava/lang/String;

    .line 87
    .line 88
    invoke-virtual {v4, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 89
    .line 90
    .line 91
    new-instance v4, Lcom/auraudio/music/ui/adapters/DialogAdapter;

    .line 92
    .line 93
    const/4 v5, 0x0

    .line 94
    invoke-direct {v4, p0, v2, v5, v1}, Lcom/auraudio/music/ui/adapters/DialogAdapter;-><init>(Landroid/content/Context;Ljava/util/List;ZZ)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {v3, v4}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 98
    .line 99
    .line 100
    new-instance v1, Lcom/auraudio/music/Presenter/l4;

    .line 101
    .line 102
    invoke-direct {v1, v2, p0, p1, v0}, Lcom/auraudio/music/Presenter/l4;-><init>(Ljava/util/List;Landroid/content/Context;Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;LP6/A;)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {v3, v1}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {v0}, LP6/A;->show()V

    .line 109
    .line 110
    .line 111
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

.method public static synthetic v(Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter;->lambda$showOptionMenu$0(Landroid/content/Context;)V

    return-void
.end method

.method public static synthetic w(Landroid/content/Context;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter;->lambda$showOptionMenu$1(Landroid/content/Context;Ljava/util/List;)V

    return-void
.end method


# virtual methods
.method public getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public getView(Lt5/d0$a;Landroid/app/Activity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter;->mAllSongFragmentView:Lt5/d0$a;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 4
    .line 5
    iput-object p2, p0, Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter;->mContext:Landroid/app/Activity;

    .line 6
    .line 7
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter;->registerEventbus()V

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

.method public onClickBatchModelButton()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter;->mAllSongFragmentView:Lt5/d0$a;

    .line 2
    .line 3
    invoke-interface {v0}, Lt5/d0$a;->s()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onClickOptionButton(Landroid/view/View;I)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter;->mAllSongFragmentView:Lt5/d0$a;

    .line 4
    .line 5
    invoke-interface {v0}, Lt5/d0$a;->q()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    check-cast p2, Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;

    .line 14
    .line 15
    invoke-static {p1, p2}, Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter;->showOptionMenu(Landroid/content/Context;Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public onClickPlayAllMusicButton()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter;->mAllSongFragmentView:Lt5/d0$a;

    .line 2
    .line 3
    invoke-interface {v0}, Lt5/d0$a;->q()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter;->getMediaList(Ljava/util/List;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {v0}, Lcom/auraudio/music/tools/AudioOptionTool;->playRandomAllSongs(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public onClickPlayRandomButton()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->nextPlayMode()V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public onDestroy()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter;->unregisterEventbus()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onEvent(LH4/D;)V
    .locals 2
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 1
    iget-object v0, p1, LH4/D;->a:Ljava/lang/String;

    sget-object v1, LH4/D;->C:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 2
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter;->mAllSongFragmentView:Lt5/d0$a;

    iget p1, p1, LH4/D;->b:I

    invoke-interface {v0, p1}, Lt5/d0$a;->b(I)V

    :cond_0
    return-void
.end method

.method public onEvent(Lcom/auraudio/music/smartplayer/event/DeleteEvent;)V
    .locals 3
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        sticky = true
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 4
    iget-object v0, p1, Lcom/auraudio/music/smartplayer/event/DeleteEvent;->mComeFrom:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    sget-object v1, Lcom/auraudio/music/smartplayer/event/ComeFrom;->LocalAudio:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    if-ne v0, v1, :cond_1

    .line 5
    iget-boolean p1, p1, Lcom/auraudio/music/smartplayer/event/DeleteEvent;->mIsSuccess:Z

    if-eqz p1, :cond_0

    .line 6
    iget-object p1, p0, Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter;->mContext:Landroid/app/Activity;

    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const v1, 0x7f1301ec

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    goto :goto_0

    .line 7
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter;->mContext:Landroid/app/Activity;

    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const v1, 0x7f1301e8

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 8
    :goto_0
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    move-result-object p1

    new-instance v0, LH4/D;

    sget-object v1, LH4/D;->c:Ljava/lang/String;

    const/4 v2, -0x1

    invoke-direct {v0, v1, v2}, LH4/D;-><init>(Ljava/lang/String;I)V

    invoke-virtual {p1, v0}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    :cond_1
    return-void
.end method

.method public onEvent(Lw6/a;)V
    .locals 1
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 3
    invoke-virtual {p1}, Lw6/a;->a()Z

    move-result v0

    if-nez v0, :cond_0

    invoke-virtual {p1}, Lw6/a;->b()Z

    move-result p1

    if-eqz p1, :cond_1

    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter;->mAllSongFragmentView:Lt5/d0$a;

    invoke-interface {p1}, Lt5/d0$a;->v()V

    :cond_1
    return-void
.end method

.method public onHiddenChanged(Z)V
    .locals 0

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
    iget-object p1, p0, Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter;->mAllSongFragmentView:Lt5/d0$a;

    .line 2
    .line 3
    invoke-interface {p1}, Lt5/d0$a;->q()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-direct {p0, p1, p3}, Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter;->playSongWhenItemClick(Ljava/util/List;I)V

    .line 8
    .line 9
    .line 10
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

.method public onListViewScrolledBottom()V
    .locals 1

    .line 1
    const-string v0, "onListViewScrolledBottom"

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onStart()V
    .locals 0

    return-void
.end method

.method public updateDatas()V
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter$1;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter$1;-><init>(Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, v0}, Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter;->fetchData(Lcom/auraudio/subsonicapi/IData;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public updateUI()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamAllSongFragmentPresenter;->mAllSongFragmentView:Lt5/d0$a;

    .line 2
    .line 3
    invoke-interface {v0}, Lt5/o;->updateUI()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
