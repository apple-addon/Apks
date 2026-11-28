.class public Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter;
.super Lcom/auraudio/music/Presenter/BasePresenter;
.source "SourceFile"

# interfaces
.implements Lt5/m0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter$HisKeyword;
    }
.end annotation


# static fields
.field private static final HISTORY_ITEMS_MAX:I = 0x14

.field private static final SEARCH_HISTORY_KEYWORDS:Ljava/lang/String; = "Stream_SEARCH_HISTORY_KEYWORDS"


# instance fields
.field private keyword:Ljava/lang/String;

.field private keywordsMap:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter$HisKeyword;",
            ">;"
        }
    .end annotation
.end field

.field private mActivity:Landroid/app/Activity;

.field private mView:Lt5/m0$a;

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

.method public static synthetic access$000(Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter;)Landroid/app/Activity;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$100(Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter;)Lt5/m0$a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter;->mView:Lt5/m0$a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$200(Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter;->addKeywordToSearchHistory(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private addKeywordToSearchHistory(Ljava/lang/String;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter;->keywordsMap:Ljava/util/Map;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/util/HashMap;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter;->keywordsMap:Ljava/util/Map;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter;->keywordsMap:Ljava/util/Map;

    .line 13
    .line 14
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    check-cast v0, Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter$HisKeyword;

    .line 19
    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    invoke-static {v0}, Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter$HisKeyword;->access$400(Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter$HisKeyword;)I

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    const v1, 0x7fffffff

    .line 27
    .line 28
    .line 29
    if-ge p1, v1, :cond_2

    .line 30
    .line 31
    invoke-static {v0}, Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter$HisKeyword;->access$408(Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter$HisKeyword;)I

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter;->keywordsMap:Ljava/util/Map;

    .line 36
    .line 37
    new-instance v1, Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter$HisKeyword;

    .line 38
    .line 39
    invoke-direct {v1, p1}, Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter$HisKeyword;-><init>(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    invoke-interface {v0, p1, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    :cond_2
    :goto_0
    new-instance p1, Ljava/util/ArrayList;

    .line 46
    .line 47
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter;->keywordsMap:Ljava/util/Map;

    .line 48
    .line 49
    invoke-interface {v0}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-direct {p1, v0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 54
    .line 55
    .line 56
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    const/16 v1, 0x14

    .line 61
    .line 62
    if-le v0, v1, :cond_3

    .line 63
    .line 64
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter;->sortKeywords(Ljava/util/List;)V

    .line 65
    .line 66
    .line 67
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 68
    .line 69
    .line 70
    move-result v0

    .line 71
    add-int/lit8 v0, v0, -0x1

    .line 72
    .line 73
    invoke-interface {p1, v0}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    check-cast v0, Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter$HisKeyword;

    .line 78
    .line 79
    if-eqz v0, :cond_3

    .line 80
    .line 81
    iget-object v1, p0, Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter;->keywordsMap:Ljava/util/Map;

    .line 82
    .line 83
    invoke-static {v0}, Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter$HisKeyword;->access$300(Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter$HisKeyword;)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    invoke-interface {v1, v0}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    :cond_3
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    new-instance v1, Lcom/google/gson/Gson;

    .line 95
    .line 96
    invoke-direct {v1}, Lcom/google/gson/Gson;-><init>()V

    .line 97
    .line 98
    .line 99
    invoke-virtual {v1, p1}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 104
    .line 105
    .line 106
    move-result-object v2

    .line 107
    const-string v3, "Stream_SEARCH_HISTORY_KEYWORDS"

    .line 108
    .line 109
    invoke-virtual {v0, v3, v1, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setStringSharedPreference(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V

    .line 110
    .line 111
    .line 112
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter;->sortKeywords(Ljava/util/List;)V

    .line 113
    .line 114
    .line 115
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter;->mView:Lt5/m0$a;

    .line 116
    .line 117
    invoke-interface {v0, p1}, Lt5/m0$a;->H(Ljava/util/List;)V

    .line 118
    .line 119
    .line 120
    return-void
.end method

.method private fetchData(Ljava/lang/String;Lcom/auraudio/subsonicapi/IData;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lcom/auraudio/subsonicapi/IData<",
            "Lcom/auraudio/subsonicapi/response/SearchThreeResponse;",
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
    invoke-interface {p2}, Lcom/auraudio/subsonicapi/IData;->onStart()V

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
    const-string v8, ""

    .line 28
    .line 29
    const/16 v3, 0x32

    .line 30
    .line 31
    const/4 v4, 0x0

    .line 32
    const/16 v5, 0x32

    .line 33
    .line 34
    const/4 v6, 0x0

    .line 35
    const/16 v7, 0x64

    .line 36
    .line 37
    move-object v2, p1

    .line 38
    invoke-interface/range {v1 .. v8}, Lcom/auraudio/subsonicapi/ISubsonicApi;->search3(Ljava/lang/String;IIIIILjava/lang/String;)Lretrofit2/Call;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    new-instance v0, Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter$2;

    .line 43
    .line 44
    invoke-direct {v0, p0, p2}, Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter$2;-><init>(Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter;Lcom/auraudio/subsonicapi/IData;)V

    .line 45
    .line 46
    .line 47
    invoke-interface {p1, v0}, Lretrofit2/Call;->enqueue(Lretrofit2/Callback;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 48
    .line 49
    .line 50
    goto :goto_0

    .line 51
    :catch_0
    move-exception p1

    .line 52
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 53
    .line 54
    .line 55
    const-string v0, "err"

    .line 56
    .line 57
    invoke-interface {p2, p1, v0}, Lcom/auraudio/subsonicapi/IData;->onFailed(Ljava/lang/Throwable;Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    :goto_0
    return-void
.end method

.method private getMediaList(Ljava/util/List;)Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 8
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
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter;->mediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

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
    new-instance v1, Ljava/lang/StringBuilder;

    .line 23
    .line 24
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 25
    .line 26
    .line 27
    const-string v2, ""

    .line 28
    .line 29
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 33
    .line 34
    .line 35
    move-result-wide v3

    .line 36
    invoke-virtual {v1, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamPlaylistBean;->setId(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    new-instance v1, Ljava/util/ArrayList;

    .line 47
    .line 48
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 49
    .line 50
    .line 51
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 56
    .line 57
    .line 58
    move-result v3

    .line 59
    if-eqz v3, :cond_1

    .line 60
    .line 61
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v3

    .line 65
    check-cast v3, Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;

    .line 66
    .line 67
    new-instance v4, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;

    .line 68
    .line 69
    invoke-direct {v4}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;-><init>()V

    .line 70
    .line 71
    .line 72
    invoke-interface {v1, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    iget-object v5, v3, Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;->album:Ljava/lang/String;

    .line 76
    .line 77
    invoke-virtual {v4, v5}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setAlbum(Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    iget-object v5, v3, Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;->artist:Ljava/lang/String;

    .line 81
    .line 82
    invoke-virtual {v4, v5}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setArtist(Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    iget-object v5, v3, Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;->albumId:Ljava/lang/String;

    .line 86
    .line 87
    invoke-virtual {v4, v5}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setAlbumId(Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    const-string v5, "1"

    .line 91
    .line 92
    invoke-virtual {v4, v5}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setBitrate(Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    iget v5, v3, Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;->discNumber:I

    .line 96
    .line 97
    invoke-virtual {v4, v5}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setCdNo(I)V

    .line 98
    .line 99
    .line 100
    iget v5, v3, Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;->duration:I

    .line 101
    .line 102
    invoke-virtual {v4, v5}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setDuration(I)V

    .line 103
    .line 104
    .line 105
    iget-object v5, v3, Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;->coverArt:Ljava/lang/String;

    .line 106
    .line 107
    invoke-virtual {v4, v5}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setIcon(Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    iget-object v5, v3, Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;->title:Ljava/lang/String;

    .line 111
    .line 112
    invoke-virtual {v4, v5}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setDescription(Ljava/lang/String;)V

    .line 113
    .line 114
    .line 115
    iget-object v5, v3, Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;->id:Ljava/lang/String;

    .line 116
    .line 117
    invoke-virtual {v4, v5}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setId(Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    iget-object v5, v3, Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;->title:Ljava/lang/String;

    .line 121
    .line 122
    invoke-virtual {v4, v5}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setName(Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    new-instance v5, Ljava/lang/StringBuilder;

    .line 126
    .line 127
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 128
    .line 129
    .line 130
    iget-wide v6, v3, Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;->size:J

    .line 131
    .line 132
    invoke-virtual {v5, v6, v7}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 133
    .line 134
    .line 135
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 136
    .line 137
    .line 138
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object v5

    .line 142
    invoke-virtual {v4, v5}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setSize(Ljava/lang/String;)V

    .line 143
    .line 144
    .line 145
    iget v5, v3, Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;->track:I

    .line 146
    .line 147
    invoke-virtual {v4, v5}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setTrackNo(I)V

    .line 148
    .line 149
    .line 150
    const/4 v5, 0x1

    .line 151
    invoke-virtual {v4, v5}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setResourceExists(Z)V

    .line 152
    .line 153
    .line 154
    invoke-static {}, LH6/a;->e()LH6/a;

    .line 155
    .line 156
    .line 157
    move-result-object v5

    .line 158
    invoke-virtual {v5, v3}, LH6/a;->f(Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;)Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object v3

    .line 162
    invoke-virtual {v4, v3}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamAudioInfoBean;->setUrl(Ljava/lang/String;)V

    .line 163
    .line 164
    .line 165
    goto :goto_0

    .line 166
    :cond_1
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/stream/bean/StreamPlaylistBean;->setTrackList(Ljava/util/List;)V

    .line 167
    .line 168
    .line 169
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/stream/StreamManager;->getInstance()Lcom/auraudio/music/smartplayer/online/stream/StreamManager;

    .line 170
    .line 171
    .line 172
    move-result-object p1

    .line 173
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/online/stream/StreamManager;->createMediaList(Lcom/auraudio/music/smartplayer/online/SimpleOnlinePlaylist;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 174
    .line 175
    .line 176
    move-result-object p1

    .line 177
    iput-object p1, p0, Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter;->mediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 178
    .line 179
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter;->mediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 180
    .line 181
    return-object p1
.end method

.method private static synthetic lambda$sortKeywords$0(Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter$HisKeyword;Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter$HisKeyword;)I
    .locals 2

    .line 1
    invoke-static {p1}, Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter$HisKeyword;->access$500(Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter$HisKeyword;)J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    invoke-static {p0}, Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter$HisKeyword;->access$500(Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter$HisKeyword;)J

    .line 6
    .line 7
    .line 8
    move-result-wide p0

    .line 9
    sub-long/2addr v0, p0

    .line 10
    invoke-static {v0, v1}, Lcom/auraudio/music/Presenter/i5;->a(J)I

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    return p0
.end method

.method private loadSearchHistory()V
    .locals 6

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const-string v2, "[]"

    .line 10
    .line 11
    const-string v3, "Stream_SEARCH_HISTORY_KEYWORDS"

    .line 12
    .line 13
    invoke-virtual {v0, v3, v1, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getStringShareprefence(Ljava/lang/String;Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-nez v1, :cond_3

    .line 22
    .line 23
    :try_start_0
    new-instance v1, Lcom/google/gson/Gson;

    .line 24
    .line 25
    invoke-direct {v1}, Lcom/google/gson/Gson;-><init>()V

    .line 26
    .line 27
    .line 28
    new-instance v2, Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter$3;

    .line 29
    .line 30
    invoke-direct {v2, p0}, Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter$3;-><init>(Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v2}, Lcom/google/common/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    invoke-virtual {v1, v0, v2}, Lcom/google/gson/Gson;->fromJson(Ljava/lang/String;Ljava/lang/reflect/Type;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    check-cast v0, Ljava/util/List;

    .line 42
    .line 43
    if-nez v0, :cond_0

    .line 44
    .line 45
    new-instance v0, Ljava/util/ArrayList;

    .line 46
    .line 47
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 48
    .line 49
    .line 50
    goto :goto_0

    .line 51
    :catchall_0
    move-exception v0

    .line 52
    goto :goto_2

    .line 53
    :cond_0
    :goto_0
    iget-object v1, p0, Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter;->keywordsMap:Ljava/util/Map;

    .line 54
    .line 55
    if-nez v1, :cond_1

    .line 56
    .line 57
    new-instance v1, Ljava/util/HashMap;

    .line 58
    .line 59
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 60
    .line 61
    .line 62
    iput-object v1, p0, Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter;->keywordsMap:Ljava/util/Map;

    .line 63
    .line 64
    :cond_1
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 69
    .line 70
    .line 71
    move-result v2

    .line 72
    if-eqz v2, :cond_2

    .line 73
    .line 74
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object v2

    .line 78
    check-cast v2, Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter$HisKeyword;

    .line 79
    .line 80
    iget-object v4, p0, Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter;->keywordsMap:Ljava/util/Map;

    .line 81
    .line 82
    invoke-static {v2}, Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter$HisKeyword;->access$300(Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter$HisKeyword;)Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v5

    .line 86
    invoke-interface {v4, v5, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    goto :goto_1

    .line 90
    :cond_2
    invoke-direct {p0, v0}, Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter;->sortKeywords(Ljava/util/List;)V

    .line 91
    .line 92
    .line 93
    iget-object v1, p0, Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter;->mView:Lt5/m0$a;

    .line 94
    .line 95
    invoke-interface {v1, v0}, Lt5/m0$a;->H(Ljava/util/List;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 96
    .line 97
    .line 98
    goto :goto_3

    .line 99
    :goto_2
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 100
    .line 101
    .line 102
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    const-string v1, ""

    .line 107
    .line 108
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 109
    .line 110
    .line 111
    move-result-object v2

    .line 112
    invoke-virtual {v0, v3, v1, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setStringSharedPreference(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V

    .line 113
    .line 114
    .line 115
    :cond_3
    :goto_3
    return-void
.end method

.method private playSongWhenItemClick(Ljava/util/List;I)V
    .locals 1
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
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter;->getMediaList(Ljava/util/List;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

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
    move-result p1

    .line 37
    if-eqz p1, :cond_4

    .line 38
    .line 39
    new-instance p1, Landroid/content/Intent;

    .line 40
    .line 41
    iget-object p2, p0, Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 42
    .line 43
    const-class v0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;

    .line 44
    .line 45
    invoke-direct {p1, p2, v0}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 46
    .line 47
    .line 48
    iget-object p2, p0, Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 49
    .line 50
    invoke-virtual {p2, p1}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    .line 51
    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_4
    iget-object p1, p0, Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 55
    .line 56
    invoke-static {p1}, Lcom/auraudio/music/tools/Util;->startAudioPlayActivityIfAllowed(Landroid/content/Context;)V

    .line 57
    .line 58
    .line 59
    :goto_0
    return-void
.end method

.method private sortKeywords(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter$HisKeyword;",
            ">;)V"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/auraudio/music/Presenter/j5;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/auraudio/music/Presenter/j5;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {p1, v0}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public static synthetic v(Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter$HisKeyword;Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter$HisKeyword;)I
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter;->lambda$sortKeywords$0(Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter$HisKeyword;Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter$HisKeyword;)I

    move-result p0

    return p0
.end method


# virtual methods
.method public clearSearchHistory()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter;->keywordsMap:Ljava/util/Map;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Ljava/util/Map;->clear()V

    .line 6
    .line 7
    .line 8
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const-string v1, ""

    .line 13
    .line 14
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    const-string v3, "Stream_SEARCH_HISTORY_KEYWORDS"

    .line 19
    .line 20
    invoke-virtual {v0, v3, v1, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setStringSharedPreference(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter;->mView:Lt5/m0$a;

    .line 24
    .line 25
    const/4 v1, 0x0

    .line 26
    invoke-interface {v0, v1}, Lt5/m0$a;->H(Ljava/util/List;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public getView(Lt5/m0$a;Landroid/app/Activity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter;->mView:Lt5/m0$a;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/BasePresenter;->registerEventbus()V

    .line 6
    .line 7
    .line 8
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
    .locals 1
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 2
    iget-object p1, p1, LH4/D;->a:Ljava/lang/String;

    sget-object v0, LH4/D;->C:Ljava/lang/String;

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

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
    const/4 p1, 0x0

    .line 2
    invoke-direct {p0, p1, p3}, Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter;->playSongWhenItemClick(Ljava/util/List;I)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public onListViewScrolledBottom()V
    .locals 0

    return-void
.end method

.method public onPause()V
    .locals 0

    return-void
.end method

.method public onResume()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter;->loadSearchHistory()V

    .line 2
    .line 3
    .line 4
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

.method public refreshData()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter;->keyword:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter;->keyword:Ljava/lang/String;

    .line 11
    .line 12
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter;->search(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public search(Ljava/lang/String;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter;->keyword:Ljava/lang/String;

    .line 2
    .line 3
    new-instance v0, Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter$1;

    .line 4
    .line 5
    invoke-direct {v0, p0, p1}, Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter$1;-><init>(Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-direct {p0, p1, v0}, Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter;->fetchData(Ljava/lang/String;Lcom/auraudio/subsonicapi/IData;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public updateDatas()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter;->loadSearchHistory()V

    .line 2
    .line 3
    .line 4
    return-void
.end method
