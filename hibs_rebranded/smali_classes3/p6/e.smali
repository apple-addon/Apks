.class public Lp6/e;
.super Lp6/b;
.source "SourceFile"


# static fields
.field public static final j:Ljava/lang/String; = "TidalCardUIBean"


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p5}, Lp6/b;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V
    .locals 0

    .line 2
    invoke-direct/range {p0 .. p8}, Lp6/b;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V

    return-void
.end method

.method public static j(Lcom/auraudio/music/online/onlinesource/a;I)Lp6/e;
    .locals 10

    .line 1
    invoke-interface {p0}, Lcom/auraudio/music/online/onlinesource/a;->getType()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v6

    .line 5
    invoke-interface {p0}, Lcom/auraudio/music/online/onlinesource/a;->getContentId()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-interface {p0}, Lcom/auraudio/music/online/onlinesource/a;->getTitle()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    instance-of v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalPlaylistInfoBean;

    .line 14
    .line 15
    const-string v3, ""

    .line 16
    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    move-object v0, p0

    .line 20
    check-cast v0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalPlaylistInfoBean;

    .line 21
    .line 22
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalPlaylistInfoBean;->isPublicPlaylist()Z

    .line 23
    .line 24
    .line 25
    move-result v4

    .line 26
    if-eqz v4, :cond_0

    .line 27
    .line 28
    const-string v3, "by TIDAL"

    .line 29
    .line 30
    :cond_0
    new-instance v4, Ljava/lang/StringBuilder;

    .line 31
    .line 32
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalPlaylistInfoBean;->getNumberOfTracks()I

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    const-string v0, " "

    .line 43
    .line 44
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    const v5, 0x7f1306ee

    .line 56
    .line 57
    .line 58
    invoke-virtual {v0, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    :goto_0
    move-object v4, v0

    .line 70
    goto :goto_2

    .line 71
    :cond_1
    instance-of v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean;

    .line 72
    .line 73
    if-eqz v0, :cond_3

    .line 74
    .line 75
    move-object v0, p0

    .line 76
    check-cast v0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean;

    .line 77
    .line 78
    invoke-interface {p0}, Lcom/auraudio/music/online/onlinesource/a;->getArtistName()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v3

    .line 82
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean;->getReleaseDate()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v4

    .line 86
    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 87
    .line 88
    .line 89
    move-result v4

    .line 90
    if-nez v4, :cond_2

    .line 91
    .line 92
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean$ItemsBean;->getReleaseDate()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    const/4 v4, 0x0

    .line 97
    const/4 v5, 0x4

    .line 98
    invoke-virtual {v0, v4, v5}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    goto :goto_0

    .line 103
    :cond_2
    const-string v0, "2021"

    .line 104
    .line 105
    goto :goto_0

    .line 106
    :cond_3
    instance-of v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean;

    .line 107
    .line 108
    if-eqz v0, :cond_4

    .line 109
    .line 110
    move-object v0, p0

    .line 111
    check-cast v0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean;

    .line 112
    .line 113
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean;->getArtist()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean$ArtistBean;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean$ArtistBean;->getName()Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    :goto_1
    move-object v4, v3

    .line 122
    move-object v3, v0

    .line 123
    goto :goto_2

    .line 124
    :cond_4
    invoke-interface {p0}, Lcom/auraudio/music/online/onlinesource/a;->getDescription()Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 129
    .line 130
    .line 131
    move-result v0

    .line 132
    if-nez v0, :cond_5

    .line 133
    .line 134
    invoke-interface {p0}, Lcom/auraudio/music/online/onlinesource/a;->getDescription()Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v0

    .line 138
    goto :goto_1

    .line 139
    :cond_5
    move-object v4, v3

    .line 140
    :goto_2
    invoke-interface {p0}, Lcom/auraudio/music/online/onlinesource/a;->getCover()Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v0

    .line 144
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->getPlaylistImageUrl(Ljava/lang/String;)Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object v5

    .line 148
    new-instance v9, Lp6/e;

    .line 149
    .line 150
    invoke-static {p0}, Lcom/alibaba/fastjson/JSON;->toJSONString(Ljava/lang/Object;)Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object v7

    .line 154
    move-object v0, v9

    .line 155
    move v8, p1

    .line 156
    invoke-direct/range {v0 .. v8}, Lp6/e;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V

    .line 157
    .line 158
    .line 159
    return-object v9
.end method

.method public static k(Ljava/lang/String;)Lp6/e;
    .locals 8

    .line 1
    const-string v0, "null"

    .line 2
    .line 3
    :try_start_0
    new-instance v1, Lorg/json/JSONObject;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const-string v2, "type"

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v1
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 14
    move-object v6, v1

    .line 15
    goto :goto_0

    .line 16
    :catch_0
    move-exception v1

    .line 17
    invoke-static {v1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 18
    .line 19
    .line 20
    move-object v6, v0

    .line 21
    :goto_0
    const-string v1, "ALBUM"

    .line 22
    .line 23
    invoke-virtual {v6, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    const-class v2, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalPlaylistInfoBean;

    .line 28
    .line 29
    if-eqz v1, :cond_0

    .line 30
    .line 31
    invoke-static {p0, v2}, Lcom/alibaba/fastjson/JSON;->parseObject(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    check-cast v0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalPlaylistInfoBean;

    .line 36
    .line 37
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalPlaylistInfoBean;->getContentId()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalPlaylistInfoBean;->getTitle()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalPlaylistInfoBean;->getSquareImage()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->getPlaylistImageUrl(Ljava/lang/String;)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    :goto_1
    move-object v5, v0

    .line 54
    move-object v3, v1

    .line 55
    move-object v4, v2

    .line 56
    goto :goto_2

    .line 57
    :cond_0
    const-string v1, "EDITORIAL"

    .line 58
    .line 59
    invoke-virtual {v6, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result v1

    .line 63
    if-eqz v1, :cond_1

    .line 64
    .line 65
    invoke-static {p0, v2}, Lcom/alibaba/fastjson/JSON;->parseObject(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    check-cast v0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalPlaylistInfoBean;

    .line 70
    .line 71
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalPlaylistInfoBean;->getContentId()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalPlaylistInfoBean;->getTitle()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalPlaylistInfoBean;->getSquareImage()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->getPlaylistImageUrl(Ljava/lang/String;)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    goto :goto_1

    .line 88
    :cond_1
    const-string v1, "tracks"

    .line 89
    .line 90
    invoke-virtual {v6, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    move-result v1

    .line 94
    if-eqz v1, :cond_2

    .line 95
    .line 96
    const-class v0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavTrackListBean$ItemsBean;

    .line 97
    .line 98
    invoke-static {p0, v0}, Lcom/alibaba/fastjson/JSON;->parseObject(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    check-cast v0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavTrackListBean$ItemsBean;

    .line 103
    .line 104
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavTrackListBean$ItemsBean;->getItem()Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavTrackListBean$ItemsBean$ItemBean;

    .line 105
    .line 106
    .line 107
    move-result-object v1

    .line 108
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavTrackListBean$ItemsBean$ItemBean;->getContentId()Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v1

    .line 112
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavTrackListBean$ItemsBean;->getItem()Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavTrackListBean$ItemsBean$ItemBean;

    .line 113
    .line 114
    .line 115
    move-result-object v2

    .line 116
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavTrackListBean$ItemsBean$ItemBean;->getTitle()Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v2

    .line 120
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavTrackListBean$ItemsBean;->getItem()Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavTrackListBean$ItemsBean$ItemBean;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalFavTrackListBean$ItemsBean$ItemBean;->getCover()Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->getPlaylistImageUrl(Ljava/lang/String;)Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v0

    .line 132
    goto :goto_1

    .line 133
    :cond_2
    move-object v3, v0

    .line 134
    move-object v4, v3

    .line 135
    move-object v5, v4

    .line 136
    :goto_2
    new-instance v0, Lp6/e;

    .line 137
    .line 138
    move-object v2, v0

    .line 139
    move-object v7, p0

    .line 140
    invoke-direct/range {v2 .. v7}, Lp6/e;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 141
    .line 142
    .line 143
    return-object v0
.end method
