.class public Lcom/auraudio/music/Presenter/StreamAlbumInfoActivityPresenter;
.super Lcom/auraudio/music/Presenter/BasePresenter;
.source "SourceFile"

# interfaces
.implements Lt5/c0;


# instance fields
.field private mActivity:Landroid/app/Activity;

.field private mView:Lt5/c0$a;

.field private mediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/BasePresenter;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic A(Landroid/app/Activity;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/Presenter/StreamAlbumInfoActivityPresenter;->lambda$showOptionMenu$3(Landroid/app/Activity;Ljava/util/List;)V

    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/Presenter/StreamAlbumInfoActivityPresenter;)Landroid/app/Activity;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/StreamAlbumInfoActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$100(Lcom/auraudio/music/Presenter/StreamAlbumInfoActivityPresenter;)Lt5/c0$a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/StreamAlbumInfoActivityPresenter;->mView:Lt5/c0$a;

    .line 2
    .line 3
    return-object p0
.end method

.method private fetchAlbum(Lcom/auraudio/subsonicapi/entity/Album;Lcom/auraudio/subsonicapi/IData;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/subsonicapi/entity/Album;",
            "Lcom/auraudio/subsonicapi/IData<",
            "Lcom/auraudio/subsonicapi/response/GetAlbumResponse;",
            ">;)V"
        }
    .end annotation

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamAlbumInfoActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 5
    .line 6
    instance-of v0, v0, Lcom/auraudio/music/Activity/StreamAlbumInfoActivity;

    .line 7
    .line 8
    if-nez v0, :cond_1

    .line 9
    .line 10
    return-void

    .line 11
    :cond_1
    :try_start_0
    invoke-interface {p2}, Lcom/auraudio/subsonicapi/IData;->onStart()V

    .line 12
    .line 13
    .line 14
    invoke-static {}, LH6/a;->e()LH6/a;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, LH6/a;->b()Lcom/auraudio/subsonicapi/SubsonicApiClient;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0}, Lcom/auraudio/subsonicapi/SubsonicApiClient;->getApi()Lcom/auraudio/subsonicapi/ISubsonicApi;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    iget-object p1, p1, Lcom/auraudio/subsonicapi/entity/Album;->id:Ljava/lang/String;

    .line 27
    .line 28
    invoke-interface {v0, p1}, Lcom/auraudio/subsonicapi/ISubsonicApi;->getAlbum(Ljava/lang/String;)Lretrofit2/Call;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    new-instance v0, Lcom/auraudio/music/Presenter/StreamAlbumInfoActivityPresenter$2;

    .line 33
    .line 34
    invoke-direct {v0, p0, p2}, Lcom/auraudio/music/Presenter/StreamAlbumInfoActivityPresenter$2;-><init>(Lcom/auraudio/music/Presenter/StreamAlbumInfoActivityPresenter;Lcom/auraudio/subsonicapi/IData;)V

    .line 35
    .line 36
    .line 37
    invoke-interface {p1, v0}, Lretrofit2/Call;->enqueue(Lretrofit2/Callback;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :catch_0
    move-exception p1

    .line 42
    const-string v0, ""

    .line 43
    .line 44
    invoke-interface {p2, p1, v0}, Lcom/auraudio/subsonicapi/IData;->onFailed(Ljava/lang/Throwable;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    :goto_0
    return-void
.end method

.method private getMediaList(Ljava/util/List;)Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 7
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
    if-eqz p1, :cond_2

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamAlbumInfoActivityPresenter;->mediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eq v0, v1, :cond_2

    .line 16
    .line 17
    :cond_0
    new-instance v0, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamPlaylistBean;

    .line 18
    .line 19
    invoke-direct {v0}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamPlaylistBean;-><init>()V

    .line 20
    .line 21
    .line 22
    iget-object v1, p0, Lcom/auraudio/music/Presenter/StreamAlbumInfoActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 23
    .line 24
    check-cast v1, Lcom/auraudio/music/Activity/StreamAlbumInfoActivity;

    .line 25
    .line 26
    invoke-virtual {v1}, Lcom/auraudio/music/Activity/StreamAlbumInfoActivity;->B3()Lcom/auraudio/subsonicapi/entity/Album;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    iget-object v1, v1, Lcom/auraudio/subsonicapi/entity/Album;->id:Ljava/lang/String;

    .line 31
    .line 32
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamPlaylistBean;->setId(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    new-instance v1, Ljava/util/ArrayList;

    .line 36
    .line 37
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 38
    .line 39
    .line 40
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 45
    .line 46
    .line 47
    move-result v2

    .line 48
    if-eqz v2, :cond_1

    .line 49
    .line 50
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    check-cast v2, Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;

    .line 55
    .line 56
    new-instance v3, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;

    .line 57
    .line 58
    invoke-direct {v3}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;-><init>()V

    .line 59
    .line 60
    .line 61
    invoke-interface {v1, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    iget-object v4, v2, Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;->album:Ljava/lang/String;

    .line 65
    .line 66
    invoke-virtual {v3, v4}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setAlbum(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    iget-object v4, v2, Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;->artist:Ljava/lang/String;

    .line 70
    .line 71
    invoke-virtual {v3, v4}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setArtist(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    iget-object v4, v2, Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;->albumId:Ljava/lang/String;

    .line 75
    .line 76
    invoke-virtual {v3, v4}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setAlbumId(Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    const-string v4, "1"

    .line 80
    .line 81
    invoke-virtual {v3, v4}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setBitrate(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    iget v4, v2, Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;->discNumber:I

    .line 85
    .line 86
    invoke-virtual {v3, v4}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setCdNo(I)V

    .line 87
    .line 88
    .line 89
    iget v4, v2, Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;->duration:I

    .line 90
    .line 91
    invoke-virtual {v3, v4}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setDuration(I)V

    .line 92
    .line 93
    .line 94
    iget-object v4, v2, Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;->coverArt:Ljava/lang/String;

    .line 95
    .line 96
    invoke-virtual {v3, v4}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setIcon(Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    iget-object v4, v2, Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;->title:Ljava/lang/String;

    .line 100
    .line 101
    invoke-virtual {v3, v4}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setDescription(Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    iget-object v4, v2, Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;->id:Ljava/lang/String;

    .line 105
    .line 106
    invoke-virtual {v3, v4}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setId(Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    iget-object v4, v2, Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;->title:Ljava/lang/String;

    .line 110
    .line 111
    invoke-virtual {v3, v4}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setName(Ljava/lang/String;)V

    .line 112
    .line 113
    .line 114
    new-instance v4, Ljava/lang/StringBuilder;

    .line 115
    .line 116
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 117
    .line 118
    .line 119
    iget-wide v5, v2, Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;->size:J

    .line 120
    .line 121
    invoke-virtual {v4, v5, v6}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 122
    .line 123
    .line 124
    const-string v5, ""

    .line 125
    .line 126
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 127
    .line 128
    .line 129
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v4

    .line 133
    invoke-virtual {v3, v4}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setSize(Ljava/lang/String;)V

    .line 134
    .line 135
    .line 136
    iget v4, v2, Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;->track:I

    .line 137
    .line 138
    invoke-virtual {v3, v4}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setTrackNo(I)V

    .line 139
    .line 140
    .line 141
    const/4 v4, 0x1

    .line 142
    invoke-virtual {v3, v4}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setResourceExists(Z)V

    .line 143
    .line 144
    .line 145
    invoke-static {}, LH6/a;->e()LH6/a;

    .line 146
    .line 147
    .line 148
    move-result-object v4

    .line 149
    invoke-virtual {v4, v2}, LH6/a;->f(Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;)Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object v2

    .line 153
    invoke-virtual {v3, v2}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setUrl(Ljava/lang/String;)V

    .line 154
    .line 155
    .line 156
    goto :goto_0

    .line 157
    :cond_1
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamPlaylistBean;->setTrackList(Ljava/util/List;)V

    .line 158
    .line 159
    .line 160
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/stream/StreamManager;->getInstance()Lcom/auraudio/music/smartplayer/online/stream/StreamManager;

    .line 161
    .line 162
    .line 163
    move-result-object p1

    .line 164
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/online/stream/StreamManager;->createMediaList(Lcom/auraudio/music/smartplayer/online/SimpleOnlinePlaylist;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 165
    .line 166
    .line 167
    move-result-object p1

    .line 168
    iput-object p1, p0, Lcom/auraudio/music/Presenter/StreamAlbumInfoActivityPresenter;->mediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 169
    .line 170
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/Presenter/StreamAlbumInfoActivityPresenter;->mediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 171
    .line 172
    return-object p1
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

.method private static synthetic lambda$showOptionMenu$2(Landroid/app/Activity;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/Presenter/e4;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/e4;-><init>(Landroid/app/Activity;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 7
    .line 8
    .line 9
    new-instance v0, Ljava/util/ArrayList;

    .line 10
    .line 11
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 12
    .line 13
    .line 14
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    new-instance p1, Lcom/auraudio/music/Presenter/f4;

    .line 18
    .line 19
    invoke-direct {p1, p0, v0}, Lcom/auraudio/music/Presenter/f4;-><init>(Landroid/app/Activity;Ljava/util/List;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0, p1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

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

.method private static synthetic lambda$showOptionMenu$4(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Landroid/app/Activity;)V
    .locals 1

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-interface {v0, p0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 7
    .line 8
    .line 9
    new-instance p0, Lcom/auraudio/music/Presenter/c4;

    .line 10
    .line 11
    invoke-direct {p0, p1, v0}, Lcom/auraudio/music/Presenter/c4;-><init>(Landroid/app/Activity;Ljava/util/List;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1, p0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method private static synthetic lambda$showOptionMenu$5(Ljava/util/List;Landroid/app/Activity;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;LP6/A;Landroid/widget/AdapterView;Landroid/view/View;IJ)V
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
    new-instance p4, Lcom/auraudio/music/Presenter/a4;

    .line 21
    .line 22
    invoke-direct {p4, p1, p2}, Lcom/auraudio/music/Presenter/a4;-><init>(Landroid/app/Activity;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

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
    new-instance p4, Lcom/auraudio/music/Presenter/b4;

    .line 46
    .line 47
    invoke-direct {p4, p2, p1}, Lcom/auraudio/music/Presenter/b4;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Landroid/app/Activity;)V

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
    const/4 v0, -0x1

    .line 5
    if-ne v0, p2, :cond_1

    .line 6
    .line 7
    return-void

    .line 8
    :cond_1
    invoke-interface {p1, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;

    .line 13
    .line 14
    if-nez v0, :cond_2

    .line 15
    .line 16
    return-void

    .line 17
    :cond_2
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/StreamAlbumInfoActivityPresenter;->getMediaList(Ljava/util/List;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    if-nez p1, :cond_3

    .line 22
    .line 23
    return-void

    .line 24
    :cond_3
    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 29
    .line 30
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;->play()V

    .line 31
    .line 32
    .line 33
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 34
    .line 35
    .line 36
    move-result p2

    .line 37
    if-eqz p2, :cond_4

    .line 38
    .line 39
    new-instance p2, Landroid/content/Intent;

    .line 40
    .line 41
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamAlbumInfoActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 42
    .line 43
    const-class v1, Lcom/auraudio/music/Activity/AudioPlayTVActivity;

    .line 44
    .line 45
    invoke-direct {p2, v0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 46
    .line 47
    .line 48
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamAlbumInfoActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 49
    .line 50
    invoke-virtual {v0, p2}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    .line 51
    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_4
    iget-object p2, p0, Lcom/auraudio/music/Presenter/StreamAlbumInfoActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 55
    .line 56
    invoke-static {p2}, Lcom/auraudio/music/tools/Util;->startAudioPlayActivityIfAllowed(Landroid/content/Context;)V

    .line 57
    .line 58
    .line 59
    :goto_0
    iget-object p2, p0, Lcom/auraudio/music/Presenter/StreamAlbumInfoActivityPresenter;->mView:Lt5/c0$a;

    .line 60
    .line 61
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->uuid()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    invoke-interface {p2, p1}, Lt5/c0$a;->m(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    return-void
.end method

.method private static showOptionMenu(Landroid/app/Activity;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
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
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->displayName()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v5

    .line 62
    invoke-virtual {v4, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 63
    .line 64
    .line 65
    new-instance v4, Lcom/auraudio/music/ui/adapters/DialogAdapter;

    .line 66
    .line 67
    const/4 v5, 0x0

    .line 68
    invoke-direct {v4, p0, v2, v5, v1}, Lcom/auraudio/music/ui/adapters/DialogAdapter;-><init>(Landroid/content/Context;Ljava/util/List;ZZ)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {v3, v4}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 72
    .line 73
    .line 74
    new-instance v1, Lcom/auraudio/music/Presenter/d4;

    .line 75
    .line 76
    invoke-direct {v1, v2, p0, p1, v0}, Lcom/auraudio/music/Presenter/d4;-><init>(Ljava/util/List;Landroid/app/Activity;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;LP6/A;)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {v3, v1}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {v0}, LP6/A;->show()V

    .line 83
    .line 84
    .line 85
    return-void
.end method

.method public static synthetic v(Landroid/app/Activity;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/Presenter/StreamAlbumInfoActivityPresenter;->lambda$showOptionMenu$0(Landroid/app/Activity;)V

    return-void
.end method

.method public static synthetic w(Landroid/app/Activity;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/Presenter/StreamAlbumInfoActivityPresenter;->lambda$showOptionMenu$2(Landroid/app/Activity;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    return-void
.end method

.method public static synthetic x(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Landroid/app/Activity;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/Presenter/StreamAlbumInfoActivityPresenter;->lambda$showOptionMenu$4(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Landroid/app/Activity;)V

    return-void
.end method

.method public static synthetic y(Ljava/util/List;Landroid/app/Activity;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;LP6/A;Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p8}, Lcom/auraudio/music/Presenter/StreamAlbumInfoActivityPresenter;->lambda$showOptionMenu$5(Ljava/util/List;Landroid/app/Activity;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;LP6/A;Landroid/widget/AdapterView;Landroid/view/View;IJ)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic z(Landroid/app/Activity;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/Presenter/StreamAlbumInfoActivityPresenter;->lambda$showOptionMenu$1(Landroid/app/Activity;Ljava/util/List;)V

    return-void
.end method


# virtual methods
.method public getView(Lt5/c0$a;Landroid/app/Activity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/StreamAlbumInfoActivityPresenter;->mView:Lt5/c0$a;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Presenter/StreamAlbumInfoActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/BasePresenter;->registerEventbus()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public moveToPlaySelection(IILcom/auraudio/music/smartplayer/utils/RecorderL$Move_To_Position_Type;)I
    .locals 0

    const/4 p1, -0x1

    return p1
.end method

.method public onClickBackButton()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamAlbumInfoActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/app/Activity;->finish()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onClickBatchModeButton()V
    .locals 0

    return-void
.end method

.method public onClickChangeSortButton()V
    .locals 0

    return-void
.end method

.method public onClickOptionButton(Landroid/view/View;I)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/StreamAlbumInfoActivityPresenter;->mView:Lt5/c0$a;

    .line 2
    .line 3
    invoke-interface {p1}, Lt5/c0$a;->q()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/StreamAlbumInfoActivityPresenter;->getMediaList(Ljava/util/List;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamAlbumInfoActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 14
    .line 15
    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 20
    .line 21
    invoke-static {v0, p1}, Lcom/auraudio/music/Presenter/StreamAlbumInfoActivityPresenter;->showOptionMenu(Landroid/app/Activity;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
.end method

.method public onClickPlayAllMusicButton()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamAlbumInfoActivityPresenter;->mView:Lt5/c0$a;

    .line 2
    .line 3
    invoke-interface {v0}, Lt5/c0$a;->q()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-direct {p0, v0}, Lcom/auraudio/music/Presenter/StreamAlbumInfoActivityPresenter;->getMediaList(Ljava/util/List;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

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
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/BasePresenter;->unregisterEventbus()V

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

    .line 3
    iget-object v0, p1, LH4/D;->a:Ljava/lang/String;

    sget-object v1, LH4/D;->C:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 4
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamAlbumInfoActivityPresenter;->mView:Lt5/c0$a;

    iget p1, p1, LH4/D;->b:I

    invoke-interface {v0, p1}, Lt5/c0$a;->b(I)V

    :cond_0
    return-void
.end method

.method public onEvent(LH4/h;)V
    .locals 0
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        sticky = true
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 1
    return-void
.end method

.method public onEvent(Lcom/auraudio/music/smartplayer/event/DeleteEvent;)V
    .locals 0
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        sticky = true
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 2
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
    iget-object p1, p0, Lcom/auraudio/music/Presenter/StreamAlbumInfoActivityPresenter;->mView:Lt5/c0$a;

    .line 2
    .line 3
    invoke-interface {p1}, Lt5/c0$a;->q()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-direct {p0, p1, p3}, Lcom/auraudio/music/Presenter/StreamAlbumInfoActivityPresenter;->playSongWhenItemClick(Ljava/util/List;I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public onPause()V
    .locals 0

    return-void
.end method

.method public onResume()V
    .locals 0

    return-void
.end method

.method public onStart()V
    .locals 0

    return-void
.end method

.method public onStop()V
    .locals 0

    return-void
.end method

.method public updateDatas()V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamAlbumInfoActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    instance-of v1, v0, Lcom/auraudio/music/Activity/StreamAlbumInfoActivity;

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    check-cast v0, Lcom/auraudio/music/Activity/StreamAlbumInfoActivity;

    .line 9
    .line 10
    invoke-virtual {v0}, Lcom/auraudio/music/Activity/StreamAlbumInfoActivity;->B3()Lcom/auraudio/subsonicapi/entity/Album;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    iget-object v1, p0, Lcom/auraudio/music/Presenter/StreamAlbumInfoActivityPresenter;->mView:Lt5/c0$a;

    .line 17
    .line 18
    iget-object v2, v0, Lcom/auraudio/subsonicapi/entity/Album;->name:Ljava/lang/String;

    .line 19
    .line 20
    iget-object v3, v0, Lcom/auraudio/subsonicapi/entity/Album;->artist:Ljava/lang/String;

    .line 21
    .line 22
    iget-object v4, v0, Lcom/auraudio/subsonicapi/entity/Album;->genre:Ljava/lang/String;

    .line 23
    .line 24
    new-instance v5, Ljava/lang/StringBuilder;

    .line 25
    .line 26
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 27
    .line 28
    .line 29
    iget v0, v0, Lcom/auraudio/subsonicapi/entity/Album;->year:I

    .line 30
    .line 31
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    const-string v0, ""

    .line 35
    .line 36
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-interface {v1, v2, v3, v4, v0}, Lt5/c0$a;->v(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamAlbumInfoActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 47
    .line 48
    check-cast v0, Lcom/auraudio/music/Activity/StreamAlbumInfoActivity;

    .line 49
    .line 50
    invoke-virtual {v0}, Lcom/auraudio/music/Activity/StreamAlbumInfoActivity;->B3()Lcom/auraudio/subsonicapi/entity/Album;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    new-instance v1, Lcom/auraudio/music/Presenter/StreamAlbumInfoActivityPresenter$1;

    .line 55
    .line 56
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/StreamAlbumInfoActivityPresenter$1;-><init>(Lcom/auraudio/music/Presenter/StreamAlbumInfoActivityPresenter;)V

    .line 57
    .line 58
    .line 59
    invoke-direct {p0, v0, v1}, Lcom/auraudio/music/Presenter/StreamAlbumInfoActivityPresenter;->fetchAlbum(Lcom/auraudio/subsonicapi/entity/Album;Lcom/auraudio/subsonicapi/IData;)V

    .line 60
    .line 61
    .line 62
    return-void
.end method

.method public updateUI()V
    .locals 0

    return-void
.end method
