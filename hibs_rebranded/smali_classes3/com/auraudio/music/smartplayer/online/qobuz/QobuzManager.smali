.class public Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/online/tidal/OnlineServiceManager;


# static fields
.field private static final TAG:Ljava/lang/String; = "QobuzManager"

.field private static mInstance:Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;


# instance fields
.field private mContext:Landroid/content/Context;

.field private mQobuzProvider:Lcom/auraudio/music/online/qobuz/QobuzProvider;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;->mContext:Landroid/content/Context;

    .line 5
    .line 6
    invoke-static {}, Lcom/auraudio/music/online/h;->a()Lcom/auraudio/music/online/h;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    const-string v0, "www.qobuz.com"

    .line 11
    .line 12
    invoke-virtual {p1, v0}, Lcom/auraudio/music/online/h;->b(Ljava/lang/String;)Lcom/auraudio/music/online/k;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    check-cast p1, Lcom/auraudio/music/online/qobuz/QobuzProvider;

    .line 17
    .line 18
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;->mQobuzProvider:Lcom/auraudio/music/online/qobuz/QobuzProvider;

    .line 19
    .line 20
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;Ljava/lang/String;)I
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;->getStatusCode(Ljava/lang/String;)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic access$100(Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$200(Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;Lcom/auraudio/music/online/onlinesource/b;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;->changeAudiolist(Lcom/auraudio/music/online/onlinesource/b;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic access$300(Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;)Lcom/auraudio/music/online/qobuz/QobuzProvider;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;->mQobuzProvider:Lcom/auraudio/music/online/qobuz/QobuzProvider;

    .line 2
    .line 3
    return-object p0
.end method

.method private changeAudiolist(Lcom/auraudio/music/online/onlinesource/b;)Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    :goto_0
    invoke-interface {p1}, Lcom/auraudio/music/online/onlinesource/b;->getSize()I

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    if-ge v1, v2, :cond_1

    .line 12
    .line 13
    invoke-interface {p1, v1}, Lcom/auraudio/music/online/onlinesource/b;->getItem(I)Lcom/auraudio/music/online/onlinesource/a;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-interface {v2}, Lcom/auraudio/music/online/onlinesource/a;->getItemId()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-interface {p1}, Lcom/auraudio/music/online/onlinesource/b;->getSize()I

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    add-int/lit8 v2, v2, -0x1

    .line 29
    .line 30
    if-eq v1, v2, :cond_0

    .line 31
    .line 32
    const-string v2, ","

    .line 33
    .line 34
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    new-instance p1, Ljava/lang/StringBuilder;

    .line 41
    .line 42
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 43
    .line 44
    .line 45
    const-string v1, "changeAudiolist: "

    .line 46
    .line 47
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    const-string v1, "QobuzManager"

    .line 58
    .line 59
    invoke-static {v1, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 60
    .line 61
    .line 62
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    return-object p1
.end method

.method public static getInstance()Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;
    .locals 3

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;->mInstance:Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    const-class v0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;

    .line 6
    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    sget-object v1, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;->mInstance:Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    new-instance v1, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;

    .line 13
    .line 14
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCtxContext()Landroid/content/Context;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    invoke-direct {v1, v2}, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;-><init>(Landroid/content/Context;)V

    .line 23
    .line 24
    .line 25
    sput-object v1, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;->mInstance:Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :catchall_0
    move-exception v1

    .line 29
    goto :goto_1

    .line 30
    :cond_0
    :goto_0
    monitor-exit v0

    .line 31
    goto :goto_2

    .line 32
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 33
    throw v1

    .line 34
    :cond_1
    :goto_2
    sget-object v0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;->mInstance:Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;

    .line 35
    .line 36
    return-object v0
.end method

.method private getStatusCode(Ljava/lang/String;)I
    .locals 3

    .line 1
    :try_start_0
    const-string v0, "QobuzManager"

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    const-string v2, "getStatusCode: "

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-static {v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 21
    .line 22
    .line 23
    new-instance v0, Lorg/json/JSONObject;

    .line 24
    .line 25
    invoke-direct {v0, p1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    const-string p1, "code"

    .line 29
    .line 30
    invoke-virtual {v0, p1}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 31
    .line 32
    .line 33
    move-result p1
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 34
    goto :goto_0

    .line 35
    :catch_0
    move-exception p1

    .line 36
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 37
    .line 38
    .line 39
    const/4 p1, -0x1

    .line 40
    :goto_0
    return p1
.end method

.method public static isLogin(Landroid/content/Context;)Z
    .locals 0

    .line 2
    invoke-static {p0}, Lcom/auraudio/music/online/qobuz/QobuzUserCache;->getAccessToken(Landroid/content/Context;)Ljava/lang/String;

    move-result-object p0

    .line 3
    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result p0

    xor-int/lit8 p0, p0, 0x1

    return p0
.end method


# virtual methods
.method public addFavorite(Ljava/lang/String;Ljava/lang/String;Lc6/a;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lc6/a<",
            "Lc6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p2}, Ljava/lang/String;->hashCode()I

    .line 2
    .line 3
    .line 4
    invoke-virtual {p2}, Ljava/lang/String;->hashCode()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    const/4 v1, -0x1

    .line 9
    sparse-switch v0, :sswitch_data_0

    .line 10
    .line 11
    .line 12
    goto :goto_0

    .line 13
    :sswitch_0
    const-string v0, "artists"

    .line 14
    .line 15
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 v1, 0x3

    .line 23
    goto :goto_0

    .line 24
    :sswitch_1
    const-string v0, "tracks"

    .line 25
    .line 26
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-nez v0, :cond_1

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    const/4 v1, 0x2

    .line 34
    goto :goto_0

    .line 35
    :sswitch_2
    const-string v0, "albums"

    .line 36
    .line 37
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    if-nez v0, :cond_2

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_2
    const/4 v1, 0x1

    .line 45
    goto :goto_0

    .line 46
    :sswitch_3
    const-string v0, "playlists"

    .line 47
    .line 48
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    if-nez v0, :cond_3

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_3
    const/4 v1, 0x0

    .line 56
    :goto_0
    packed-switch v1, :pswitch_data_0

    .line 57
    .line 58
    .line 59
    new-instance p1, Ljava/lang/Exception;

    .line 60
    .line 61
    new-instance v0, Ljava/lang/StringBuilder;

    .line 62
    .line 63
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 64
    .line 65
    .line 66
    const-string v1, "unknow "

    .line 67
    .line 68
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object p2

    .line 78
    invoke-direct {p1, p2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    invoke-interface {p3, p1}, Lc6/a;->onError(Ljava/lang/Throwable;)V

    .line 82
    .line 83
    .line 84
    goto :goto_1

    .line 85
    :pswitch_0
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;->mQobuzProvider:Lcom/auraudio/music/online/qobuz/QobuzProvider;

    .line 86
    .line 87
    const-string v0, "artist_ids"

    .line 88
    .line 89
    invoke-virtual {p2, v0, p1, p3}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->addFavorites(Ljava/lang/String;Ljava/lang/String;Lc6/a;)V

    .line 90
    .line 91
    .line 92
    goto :goto_1

    .line 93
    :pswitch_1
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;->mQobuzProvider:Lcom/auraudio/music/online/qobuz/QobuzProvider;

    .line 94
    .line 95
    const-string v0, "track_ids"

    .line 96
    .line 97
    invoke-virtual {p2, v0, p1, p3}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->addFavorites(Ljava/lang/String;Ljava/lang/String;Lc6/a;)V

    .line 98
    .line 99
    .line 100
    goto :goto_1

    .line 101
    :pswitch_2
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;->mQobuzProvider:Lcom/auraudio/music/online/qobuz/QobuzProvider;

    .line 102
    .line 103
    const-string v0, "album_ids"

    .line 104
    .line 105
    invoke-virtual {p2, v0, p1, p3}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->addFavorites(Ljava/lang/String;Ljava/lang/String;Lc6/a;)V

    .line 106
    .line 107
    .line 108
    goto :goto_1

    .line 109
    :pswitch_3
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;->mQobuzProvider:Lcom/auraudio/music/online/qobuz/QobuzProvider;

    .line 110
    .line 111
    invoke-virtual {p2, p1, p3}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->subscribePlaylist(Ljava/lang/String;Lc6/a;)V

    .line 112
    .line 113
    .line 114
    :goto_1
    return-void

    .line 115
    :sswitch_data_0
    .sparse-switch
        -0x6f36471f -> :sswitch_3
        -0x5459b01c -> :sswitch_2
        -0x3399c778 -> :sswitch_1
        -0x2ba6f5f4 -> :sswitch_0
    .end sparse-switch

    .line 116
    .line 117
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public addItemsToPlaylist(Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$ItemId;Lc6/a;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$ItemId;",
            "Lc6/a<",
            "Lc6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$ItemId;->getType()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "albums"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    new-instance v0, Ljava/lang/StringBuilder;

    .line 14
    .line 15
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 16
    .line 17
    .line 18
    const-string v1, "Qobuz_"

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$ItemId;->getId()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-static {v0}, Lcom/auraudio/music/online/o;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;->mContext:Landroid/content/Context;

    .line 39
    .line 40
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->get(Landroid/content/Context;)Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    invoke-virtual {v1, v0}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->getAsString(Ljava/lang/String;)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 49
    .line 50
    .line 51
    move-result v1

    .line 52
    if-nez v1, :cond_0

    .line 53
    .line 54
    const-class p2, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;

    .line 55
    .line 56
    invoke-static {v0, p2}, Lcom/alibaba/fastjson/JSON;->parseObject(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object p2

    .line 60
    check-cast p2, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumBean;

    .line 61
    .line 62
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;->mQobuzProvider:Lcom/auraudio/music/online/qobuz/QobuzProvider;

    .line 63
    .line 64
    invoke-direct {p0, p2}, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;->changeAudiolist(Lcom/auraudio/music/online/onlinesource/b;)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object p2

    .line 68
    invoke-virtual {v0, p1, p2, p3}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->addTracksToPlaylist(Ljava/lang/String;Ljava/lang/String;Lc6/a;)V

    .line 69
    .line 70
    .line 71
    goto/16 :goto_0

    .line 72
    .line 73
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;->mQobuzProvider:Lcom/auraudio/music/online/qobuz/QobuzProvider;

    .line 74
    .line 75
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$ItemId;->getId()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    new-instance v2, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager$11;

    .line 80
    .line 81
    invoke-direct {v2, p0, p1, p3, p2}, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager$11;-><init>(Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;Ljava/lang/String;Lc6/a;Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$ItemId;)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->getAlbum(Ljava/lang/String;Lc6/a;)V

    .line 85
    .line 86
    .line 87
    goto :goto_0

    .line 88
    :cond_1
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$ItemId;->getType()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    const-string v1, "tracks"

    .line 93
    .line 94
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 95
    .line 96
    .line 97
    move-result v0

    .line 98
    if-eqz v0, :cond_2

    .line 99
    .line 100
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;->mQobuzProvider:Lcom/auraudio/music/online/qobuz/QobuzProvider;

    .line 101
    .line 102
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$ItemId;->getId()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object p2

    .line 106
    invoke-virtual {v0, p1, p2, p3}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->addTracksToPlaylist(Ljava/lang/String;Ljava/lang/String;Lc6/a;)V

    .line 107
    .line 108
    .line 109
    goto :goto_0

    .line 110
    :cond_2
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$ItemId;->getType()Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    const-string v1, "playlists"

    .line 115
    .line 116
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 117
    .line 118
    .line 119
    move-result v0

    .line 120
    if-eqz v0, :cond_3

    .line 121
    .line 122
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;->mQobuzProvider:Lcom/auraudio/music/online/qobuz/QobuzProvider;

    .line 123
    .line 124
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$ItemId;->getId()Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object p2

    .line 128
    new-instance v1, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager$12;

    .line 129
    .line 130
    invoke-direct {v1, p0, p1, p3}, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager$12;-><init>(Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;Ljava/lang/String;Lc6/a;)V

    .line 131
    .line 132
    .line 133
    invoke-virtual {v0, p2, v1}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->getPlaylist(Ljava/lang/String;Lc6/a;)V

    .line 134
    .line 135
    .line 136
    goto :goto_0

    .line 137
    :cond_3
    new-instance p1, Ljava/lang/StringBuilder;

    .line 138
    .line 139
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 140
    .line 141
    .line 142
    const-string v0, "addItemsToPlaylist:unkown type "

    .line 143
    .line 144
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 145
    .line 146
    .line 147
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$ItemId;->getType()Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object v0

    .line 151
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 152
    .line 153
    .line 154
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object p1

    .line 158
    const-string v0, "QobuzManager"

    .line 159
    .line 160
    invoke-static {v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 161
    .line 162
    .line 163
    new-instance p1, Ljava/lang/Exception;

    .line 164
    .line 165
    new-instance v0, Ljava/lang/StringBuilder;

    .line 166
    .line 167
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 168
    .line 169
    .line 170
    const-string v1, "unknow class "

    .line 171
    .line 172
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 173
    .line 174
    .line 175
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$ItemId;->getType()Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object p2

    .line 179
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 180
    .line 181
    .line 182
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    move-result-object p2

    .line 186
    invoke-direct {p1, p2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 187
    .line 188
    .line 189
    invoke-interface {p3, p1}, Lc6/a;->onError(Ljava/lang/Throwable;)V

    .line 190
    .line 191
    .line 192
    :goto_0
    return-void
.end method

.method public createMediaList(Lcom/auraudio/music/online/onlinesource/b;)Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    move-result-object v0

    sget-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/tidal/TidalMediaProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getProvider(Lcom/auraudio/music/smartplayer/xmodule/Xid;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/tidal/TidalMediaProvider;

    .line 2
    const-class v1, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzAudioInfo;

    invoke-virtual {v0, v1, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/tidal/TidalMediaProvider;->query(Ljava/lang/Class;Ljava/lang/Object;)Lcom/auraudio/music/smartplayer/mediaprovider/tidal/TidalQuery;

    move-result-object p1

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/tidal/TidalQuery;->done()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    move-result-object p1

    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/tidal/TidalQueryResult;

    .line 3
    new-instance v0, Lcom/auraudio/music/smartplayer/medialist/MediaList;

    invoke-direct {v0, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;)V

    return-object v0
.end method

.method public createMediaList(Ljava/util/List;)Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/online/onlinesource/a;",
            ">;)",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList;"
        }
    .end annotation

    .line 4
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    move-result-object v0

    sget-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/tidal/TidalMediaProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getProvider(Lcom/auraudio/music/smartplayer/xmodule/Xid;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/tidal/TidalMediaProvider;

    .line 5
    const-class v1, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzAudioInfo;

    invoke-virtual {v0, v1, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/tidal/TidalMediaProvider;->query(Ljava/lang/Class;Ljava/lang/Object;)Lcom/auraudio/music/smartplayer/mediaprovider/tidal/TidalQuery;

    move-result-object p1

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/tidal/TidalQuery;->done()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    move-result-object p1

    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/tidal/TidalQueryResult;

    .line 6
    new-instance v0, Lcom/auraudio/music/smartplayer/medialist/MediaList;

    invoke-direct {v0, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;)V

    return-object v0
.end method

.method public createPlaylist(Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$ItemId;Lc6/a;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$ItemId;",
            "Lc6/a<",
            "Lc6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$ItemId;->getType()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "albums"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const-string v1, ""

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;->mQobuzProvider:Lcom/auraudio/music/online/qobuz/QobuzProvider;

    .line 16
    .line 17
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$ItemId;->getId()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    invoke-virtual {v0, p1, v1, p2, p3}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->createPlaylist(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc6/a;)V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$ItemId;->getType()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    const-string v2, "playlists"

    .line 30
    .line 31
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-eqz v0, :cond_1

    .line 36
    .line 37
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;->mQobuzProvider:Lcom/auraudio/music/online/qobuz/QobuzProvider;

    .line 38
    .line 39
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$ItemId;->getId()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p2

    .line 43
    new-instance v1, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager$15;

    .line 44
    .line 45
    invoke-direct {v1, p0, p1, p3}, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager$15;-><init>(Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;Ljava/lang/String;Lc6/a;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v0, p2, v1}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->getPlaylist(Ljava/lang/String;Lc6/a;)V

    .line 49
    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;->mQobuzProvider:Lcom/auraudio/music/online/qobuz/QobuzProvider;

    .line 53
    .line 54
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$ItemId;->getId()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p2

    .line 58
    invoke-virtual {v0, p1, p2, v1, p3}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->createPlaylist(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc6/a;)V

    .line 59
    .line 60
    .line 61
    :goto_0
    return-void
.end method

.method public getArtistData(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc6/a;)V
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lc6/a<",
            "Lc6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "Qobuz_UserPlaylist"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-static {v0}, Lcom/auraudio/music/online/o;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;->mContext:Landroid/content/Context;

    .line 32
    .line 33
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->get(Landroid/content/Context;)Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-virtual {v1, v0}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->getAsString(Ljava/lang/String;)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    if-nez v2, :cond_0

    .line 46
    .line 47
    new-instance v2, Lc6/b;

    .line 48
    .line 49
    const/4 v3, 0x0

    .line 50
    invoke-direct {v2, v3, v1}, Lc6/b;-><init>(ILjava/lang/String;)V

    .line 51
    .line 52
    .line 53
    invoke-interface {p5, v2}, Lc6/a;->onSuccess(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    :cond_0
    iget-object v4, p0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;->mQobuzProvider:Lcom/auraudio/music/online/qobuz/QobuzProvider;

    .line 57
    .line 58
    new-instance v9, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager$17;

    .line 59
    .line 60
    invoke-direct {v9, p0, v1, p5, v0}, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager$17;-><init>(Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;Ljava/lang/String;Lc6/a;Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    move-object v5, p1

    .line 64
    move-object v6, p2

    .line 65
    move-object v7, p3

    .line 66
    move-object v8, p4

    .line 67
    invoke-virtual/range {v4 .. v9}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->getArtistData(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc6/a;)V

    .line 68
    .line 69
    .line 70
    return-void
.end method

.method public getFeaturedAlbums(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc6/a;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lc6/a<",
            "Lc6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-static {v0}, Lcom/auraudio/music/online/o;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;->mContext:Landroid/content/Context;

    .line 24
    .line 25
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->get(Landroid/content/Context;)Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-virtual {v1, v0}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->getAsString(Ljava/lang/String;)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    if-nez v2, :cond_0

    .line 38
    .line 39
    new-instance v2, Lc6/b;

    .line 40
    .line 41
    const/4 v3, 0x0

    .line 42
    invoke-direct {v2, v3, v1}, Lc6/b;-><init>(ILjava/lang/String;)V

    .line 43
    .line 44
    .line 45
    invoke-interface {p4, v2}, Lc6/a;->onSuccess(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    const-string v2, "40"

    .line 49
    .line 50
    invoke-virtual {p2, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v2

    .line 54
    if-eqz v2, :cond_0

    .line 55
    .line 56
    return-void

    .line 57
    :cond_0
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;->mQobuzProvider:Lcom/auraudio/music/online/qobuz/QobuzProvider;

    .line 58
    .line 59
    new-instance v3, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager$6;

    .line 60
    .line 61
    invoke-direct {v3, p0, v1, p4, v0}, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager$6;-><init>(Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;Ljava/lang/String;Lc6/a;Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v2, p1, p2, p3, v3}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->getFeaturedAlbums(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc6/a;)V

    .line 65
    .line 66
    .line 67
    return-void
.end method

.method public getFeaturedPlaylists(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc6/a;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lc6/a<",
            "Lc6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-static {v0}, Lcom/auraudio/music/online/o;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;->mContext:Landroid/content/Context;

    .line 24
    .line 25
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->get(Landroid/content/Context;)Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-virtual {v1, v0}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->getAsString(Ljava/lang/String;)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    if-nez v2, :cond_0

    .line 38
    .line 39
    new-instance v2, Lc6/b;

    .line 40
    .line 41
    const/4 v3, 0x0

    .line 42
    invoke-direct {v2, v3, v1}, Lc6/b;-><init>(ILjava/lang/String;)V

    .line 43
    .line 44
    .line 45
    invoke-interface {p4, v2}, Lc6/a;->onSuccess(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    const-string v2, "40"

    .line 49
    .line 50
    invoke-virtual {p2, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v2

    .line 54
    if-eqz v2, :cond_0

    .line 55
    .line 56
    return-void

    .line 57
    :cond_0
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;->mQobuzProvider:Lcom/auraudio/music/online/qobuz/QobuzProvider;

    .line 58
    .line 59
    new-instance v3, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager$7;

    .line 60
    .line 61
    invoke-direct {v3, p0, v1, p4, v0}, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager$7;-><init>(Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;Ljava/lang/String;Lc6/a;Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v2, p1, p2, p3, v3}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->getFeaturedPlaylists(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc6/a;)V

    .line 65
    .line 66
    .line 67
    return-void
.end method

.method public getFeaturedTypes(Lc6/a;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc6/a<",
            "Lc6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;->mQobuzProvider:Lcom/auraudio/music/online/qobuz/QobuzProvider;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager$4;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager$4;-><init>(Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;Lc6/a;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->getFeaturedTypes(Lc6/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public getFilterPlaylists(Ljava/lang/String;Lc6/a;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lc6/a<",
            "Lc6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;->mQobuzProvider:Lcom/auraudio/music/online/qobuz/QobuzProvider;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager$14;

    .line 4
    .line 5
    invoke-direct {v1, p0, p2}, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager$14;-><init>(Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;Lc6/a;)V

    .line 6
    .line 7
    .line 8
    const-string p2, "1001"

    .line 9
    .line 10
    const-string v2, "0"

    .line 11
    .line 12
    invoke-virtual {v0, p1, p2, v2, v1}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->getFilterPlaylists(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc6/a;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public getGenres(Lc6/a;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc6/a<",
            "Lc6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->get(Landroid/content/Context;)Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "Qobuz_Genres"

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->getAsString(Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    if-nez v2, :cond_0

    .line 18
    .line 19
    new-instance v1, Lc6/b;

    .line 20
    .line 21
    const/4 v2, 0x0

    .line 22
    invoke-direct {v1, v2, v0}, Lc6/b;-><init>(ILjava/lang/String;)V

    .line 23
    .line 24
    .line 25
    invoke-interface {p1, v1}, Lc6/a;->onSuccess(Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;->mQobuzProvider:Lcom/auraudio/music/online/qobuz/QobuzProvider;

    .line 30
    .line 31
    new-instance v2, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager$5;

    .line 32
    .line 33
    invoke-direct {v2, p0, p1, v1}, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager$5;-><init>(Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;Lc6/a;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0, v2}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->getGenres(Lc6/a;)V

    .line 37
    .line 38
    .line 39
    return-void
.end method

.method public getPlaylist(Ljava/lang/String;Lc6/a;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lc6/a<",
            "Lc6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "Qobuz_"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-static {v0}, Lcom/auraudio/music/online/o;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;->mContext:Landroid/content/Context;

    .line 23
    .line 24
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->get(Landroid/content/Context;)Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {v1, v0}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->getAsString(Ljava/lang/String;)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    if-nez v2, :cond_0

    .line 37
    .line 38
    new-instance v2, Lc6/b;

    .line 39
    .line 40
    const/4 v3, 0x0

    .line 41
    invoke-direct {v2, v3, v1}, Lc6/b;-><init>(ILjava/lang/String;)V

    .line 42
    .line 43
    .line 44
    invoke-interface {p2, v2}, Lc6/a;->onSuccess(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    :cond_0
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;->mQobuzProvider:Lcom/auraudio/music/online/qobuz/QobuzProvider;

    .line 48
    .line 49
    new-instance v3, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager$10;

    .line 50
    .line 51
    invoke-direct {v3, p0, v1, p2, v0}, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager$10;-><init>(Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;Ljava/lang/String;Lc6/a;Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v2, p1, v3}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->getPlaylist(Ljava/lang/String;Lc6/a;)V

    .line 55
    .line 56
    .line 57
    return-void
.end method

.method public getQobuzUserBean()Lcom/auraudio/music/online/qobuz/QobuzUserBean;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;->mQobuzProvider:Lcom/auraudio/music/online/qobuz/QobuzProvider;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->getQobuzUser()Lcom/auraudio/music/online/qobuz/QobuzUserBean;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getSimilarArtists(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc6/a;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lc6/a<",
            "Lc6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "Qobuz_SimilarArtists"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-static {v0}, Lcom/auraudio/music/online/o;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;->mContext:Landroid/content/Context;

    .line 29
    .line 30
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->get(Landroid/content/Context;)Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-virtual {v1, v0}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->getAsString(Ljava/lang/String;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    if-nez v2, :cond_0

    .line 43
    .line 44
    new-instance v2, Lc6/b;

    .line 45
    .line 46
    const/4 v3, 0x0

    .line 47
    invoke-direct {v2, v3, v1}, Lc6/b;-><init>(ILjava/lang/String;)V

    .line 48
    .line 49
    .line 50
    invoke-interface {p4, v2}, Lc6/a;->onSuccess(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    :cond_0
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;->mQobuzProvider:Lcom/auraudio/music/online/qobuz/QobuzProvider;

    .line 54
    .line 55
    new-instance v3, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager$18;

    .line 56
    .line 57
    invoke-direct {v3, p0, v1, p4, v0}, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager$18;-><init>(Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;Ljava/lang/String;Lc6/a;Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v2, p1, p2, p3, v3}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->getSimilarArtists(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc6/a;)V

    .line 61
    .line 62
    .line 63
    return-void
.end method

.method public getToken(Ljava/lang/String;Lc6/a;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;->mQobuzProvider:Lcom/auraudio/music/online/qobuz/QobuzProvider;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager$1;

    .line 4
    .line 5
    invoke-direct {v1, p0, p2}, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager$1;-><init>(Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;Lc6/a;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, p1, v1}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->getToken(Ljava/lang/String;Lc6/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public getTracksAlbum(Ljava/lang/String;Lc6/a;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lc6/a<",
            "Lc6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "Qobuz_"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-static {v0}, Lcom/auraudio/music/online/o;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;->mContext:Landroid/content/Context;

    .line 23
    .line 24
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->get(Landroid/content/Context;)Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {v1, v0}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->getAsString(Ljava/lang/String;)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    if-nez v2, :cond_0

    .line 37
    .line 38
    new-instance v2, Lc6/b;

    .line 39
    .line 40
    const/4 v3, 0x0

    .line 41
    invoke-direct {v2, v3, v1}, Lc6/b;-><init>(ILjava/lang/String;)V

    .line 42
    .line 43
    .line 44
    invoke-interface {p2, v2}, Lc6/a;->onSuccess(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    :cond_0
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;->mQobuzProvider:Lcom/auraudio/music/online/qobuz/QobuzProvider;

    .line 48
    .line 49
    new-instance v3, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager$8;

    .line 50
    .line 51
    invoke-direct {v3, p0, v1, p2, v0}, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager$8;-><init>(Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;Ljava/lang/String;Lc6/a;Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v2, p1, v3}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->getAlbum(Ljava/lang/String;Lc6/a;)V

    .line 55
    .line 56
    .line 57
    return-void
.end method

.method public getUserFavorites(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLc6/a;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Z",
            "Lc6/a<",
            "Lc6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "Qobuz_favorate"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-static {v0}, Lcom/auraudio/music/online/o;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v6

    .line 28
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;->mContext:Landroid/content/Context;

    .line 29
    .line 30
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->get(Landroid/content/Context;)Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-virtual {v0, v6}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->getAsString(Ljava/lang/String;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v4

    .line 38
    if-nez p4, :cond_0

    .line 39
    .line 40
    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    if-nez v0, :cond_0

    .line 45
    .line 46
    new-instance v0, Lc6/b;

    .line 47
    .line 48
    const/4 v1, 0x0

    .line 49
    invoke-direct {v0, v1, v4}, Lc6/b;-><init>(ILjava/lang/String;)V

    .line 50
    .line 51
    .line 52
    invoke-interface {p5, v0}, Lc6/a;->onSuccess(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;->mQobuzProvider:Lcom/auraudio/music/online/qobuz/QobuzProvider;

    .line 56
    .line 57
    new-instance v7, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager$9;

    .line 58
    .line 59
    move-object v1, v7

    .line 60
    move-object v2, p0

    .line 61
    move v3, p4

    .line 62
    move-object v5, p5

    .line 63
    invoke-direct/range {v1 .. v6}, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager$9;-><init>(Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;ZLjava/lang/String;Lc6/a;Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {v0, p1, p2, p3, v7}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->getUserFavorites(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc6/a;)V

    .line 67
    .line 68
    .line 69
    return-void
.end method

.method public getUserInfo(Ljava/lang/String;Lc6/a;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;->mQobuzProvider:Lcom/auraudio/music/online/qobuz/QobuzProvider;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager$3;

    .line 4
    .line 5
    invoke-direct {v1, p0, p2}, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager$3;-><init>(Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;Lc6/a;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, p1, v1}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->getUserInfo(Ljava/lang/String;Lc6/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public getUserPlaylists(Ljava/lang/String;Ljava/lang/String;ZLc6/a;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Z",
            "Lc6/a<",
            "Lc6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "Qobuz_UserPlaylist"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-static {v0}, Lcom/auraudio/music/online/o;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v6

    .line 25
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;->mContext:Landroid/content/Context;

    .line 26
    .line 27
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->get(Landroid/content/Context;)Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-virtual {v0, v6}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->getAsString(Ljava/lang/String;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v4

    .line 35
    if-nez p3, :cond_0

    .line 36
    .line 37
    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    if-nez v0, :cond_0

    .line 42
    .line 43
    new-instance v0, Lc6/b;

    .line 44
    .line 45
    const/4 v1, 0x0

    .line 46
    invoke-direct {v0, v1, v4}, Lc6/b;-><init>(ILjava/lang/String;)V

    .line 47
    .line 48
    .line 49
    invoke-interface {p4, v0}, Lc6/a;->onSuccess(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;->mQobuzProvider:Lcom/auraudio/music/online/qobuz/QobuzProvider;

    .line 53
    .line 54
    new-instance v7, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager$13;

    .line 55
    .line 56
    move-object v1, v7

    .line 57
    move-object v2, p0

    .line 58
    move v3, p3

    .line 59
    move-object v5, p4

    .line 60
    invoke-direct/range {v1 .. v6}, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager$13;-><init>(Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;ZLjava/lang/String;Lc6/a;Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v0, p1, p2, v7}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->getUserPlaylists(Ljava/lang/String;Ljava/lang/String;Lc6/a;)V

    .line 64
    .line 65
    .line 66
    return-void
.end method

.method public isLogin()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;->mContext:Landroid/content/Context;

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;->isLogin(Landroid/content/Context;)Z

    move-result v0

    return v0
.end method

.method public isTokenValid()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;->mQobuzProvider:Lcom/auraudio/music/online/qobuz/QobuzProvider;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->isTokenValid()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public isUserPlaylist(Lcom/auraudio/music/online/onlinesource/b;)Z
    .locals 6

    .line 1
    instance-of v0, p1, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    check-cast p1, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean;

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean;->getOwner()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$OwnerBean;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean;->getOwner()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$OwnerBean;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean$OwnerBean;->getId()J

    .line 19
    .line 20
    .line 21
    move-result-wide v2

    .line 22
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;->getQobuzUserBean()Lcom/auraudio/music/online/qobuz/QobuzUserBean;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {p1}, Lcom/auraudio/music/online/qobuz/QobuzUserBean;->getId()I

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    int-to-long v4, p1

    .line 31
    cmp-long p1, v2, v4

    .line 32
    .line 33
    if-nez p1, :cond_0

    .line 34
    .line 35
    const/4 v1, 0x1

    .line 36
    :cond_0
    return v1
.end method

.method public login(Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/tidal/OnlineServiceManager$OnLoginListener;)V
    .locals 0

    .line 1
    invoke-interface {p3}, Lcom/auraudio/music/smartplayer/online/tidal/OnlineServiceManager$OnLoginListener;->onStart()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public refreshToken(Ljava/lang/String;Lc6/a;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lc6/a<",
            "Lc6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;->mQobuzProvider:Lcom/auraudio/music/online/qobuz/QobuzProvider;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager$2;

    .line 4
    .line 5
    invoke-direct {v1, p0, p2}, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager$2;-><init>(Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;Lc6/a;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, p1, v1}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->refreshToken(Ljava/lang/String;Lc6/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public removeFavorite(Ljava/lang/String;Ljava/lang/String;Lc6/a;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lc6/a<",
            "Lc6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "albums"

    .line 2
    .line 3
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;->mQobuzProvider:Lcom/auraudio/music/online/qobuz/QobuzProvider;

    .line 10
    .line 11
    invoke-virtual {p2, p1, p3}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->deleteAlbumFavorites(Ljava/lang/String;Lc6/a;)V

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const-string v0, "artists"

    .line 16
    .line 17
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;->mQobuzProvider:Lcom/auraudio/music/online/qobuz/QobuzProvider;

    .line 24
    .line 25
    invoke-virtual {p2, p1, p3}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->deleteArtistFavorites(Ljava/lang/String;Lc6/a;)V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    const-string v0, "tracks"

    .line 30
    .line 31
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-eqz v0, :cond_2

    .line 36
    .line 37
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;->mQobuzProvider:Lcom/auraudio/music/online/qobuz/QobuzProvider;

    .line 38
    .line 39
    invoke-virtual {p2, p1, p3}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->deleteTrackFavorites(Ljava/lang/String;Lc6/a;)V

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_2
    new-instance p1, Ljava/lang/Exception;

    .line 44
    .line 45
    new-instance v0, Ljava/lang/StringBuilder;

    .line 46
    .line 47
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 48
    .line 49
    .line 50
    const-string v1, "unknow "

    .line 51
    .line 52
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p2

    .line 62
    invoke-direct {p1, p2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    invoke-interface {p3, p1}, Lc6/a;->onError(Ljava/lang/Throwable;)V

    .line 66
    .line 67
    .line 68
    :goto_0
    return-void
.end method

.method public removePlaylist(Lcom/auraudio/music/online/onlinesource/a;Lc6/a;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/online/onlinesource/a;",
            "Lc6/a<",
            "Lc6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager$20;

    .line 2
    .line 3
    invoke-direct {v0, p0, p2}, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager$20;-><init>(Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;Lc6/a;)V

    .line 4
    .line 5
    .line 6
    move-object p2, p1

    .line 7
    check-cast p2, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean;

    .line 8
    .line 9
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean;->getOwner()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean$OwnerBean;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean$OwnerBean;->getId()I

    .line 14
    .line 15
    .line 16
    move-result p2

    .line 17
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;->getQobuzUserBean()Lcom/auraudio/music/online/qobuz/QobuzUserBean;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v1}, Lcom/auraudio/music/online/qobuz/QobuzUserBean;->getId()I

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-ne p2, v1, :cond_0

    .line 26
    .line 27
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;->mQobuzProvider:Lcom/auraudio/music/online/qobuz/QobuzProvider;

    .line 28
    .line 29
    invoke-interface {p1}, Lcom/auraudio/music/online/onlinesource/a;->getContentId()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-virtual {p2, p1, v0}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->removePlaylist(Ljava/lang/String;Lc6/a;)V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;->mQobuzProvider:Lcom/auraudio/music/online/qobuz/QobuzProvider;

    .line 38
    .line 39
    invoke-interface {p1}, Lcom/auraudio/music/online/onlinesource/a;->getContentId()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    invoke-virtual {p2, p1, v0}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->unSubscribePlaylist(Ljava/lang/String;Lc6/a;)V

    .line 44
    .line 45
    .line 46
    :goto_0
    return-void
.end method

.method public removeTracksFromPlaylist(Ljava/lang/String;Ljava/lang/String;Lc6/a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lc6/a<",
            "Lc6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;->mQobuzProvider:Lcom/auraudio/music/online/qobuz/QobuzProvider;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->removeTracksFromPlaylist(Ljava/lang/String;Ljava/lang/String;Lc6/a;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public search(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc6/a;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lc6/a<",
            "Lc6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "Qobuz_search"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-static {v0}, Lcom/auraudio/music/online/o;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;->mContext:Landroid/content/Context;

    .line 32
    .line 33
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->get(Landroid/content/Context;)Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-virtual {v1, v0}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->getAsString(Ljava/lang/String;)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    const/4 v3, 0x0

    .line 46
    if-nez v2, :cond_0

    .line 47
    .line 48
    new-instance v2, Lc6/b;

    .line 49
    .line 50
    invoke-direct {v2, v3, v1}, Lc6/b;-><init>(ILjava/lang/String;)V

    .line 51
    .line 52
    .line 53
    invoke-interface {p5, v2}, Lc6/a;->onSuccess(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    :cond_0
    new-instance v2, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager$16;

    .line 57
    .line 58
    invoke-direct {v2, p0, v1, p5, v0}, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager$16;-><init>(Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;Ljava/lang/String;Lc6/a;Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {p2}, Ljava/lang/String;->hashCode()I

    .line 62
    .line 63
    .line 64
    invoke-virtual {p2}, Ljava/lang/String;->hashCode()I

    .line 65
    .line 66
    .line 67
    move-result v0

    .line 68
    const/4 v1, -0x1

    .line 69
    sparse-switch v0, :sswitch_data_0

    .line 70
    .line 71
    .line 72
    :goto_0
    const/4 v3, -0x1

    .line 73
    goto :goto_1

    .line 74
    :sswitch_0
    const-string v0, "ALBUMS"

    .line 75
    .line 76
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 77
    .line 78
    .line 79
    move-result v0

    .line 80
    if-nez v0, :cond_1

    .line 81
    .line 82
    goto :goto_0

    .line 83
    :cond_1
    const/4 v3, 0x3

    .line 84
    goto :goto_1

    .line 85
    :sswitch_1
    const-string v0, "PLAYLISTS"

    .line 86
    .line 87
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 88
    .line 89
    .line 90
    move-result v0

    .line 91
    if-nez v0, :cond_2

    .line 92
    .line 93
    goto :goto_0

    .line 94
    :cond_2
    const/4 v3, 0x2

    .line 95
    goto :goto_1

    .line 96
    :sswitch_2
    const-string v0, "ARTISTS"

    .line 97
    .line 98
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 99
    .line 100
    .line 101
    move-result v0

    .line 102
    if-nez v0, :cond_3

    .line 103
    .line 104
    goto :goto_0

    .line 105
    :cond_3
    const/4 v3, 0x1

    .line 106
    goto :goto_1

    .line 107
    :sswitch_3
    const-string v0, "TRACKS"

    .line 108
    .line 109
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 110
    .line 111
    .line 112
    move-result v0

    .line 113
    if-nez v0, :cond_4

    .line 114
    .line 115
    goto :goto_0

    .line 116
    :cond_4
    :goto_1
    packed-switch v3, :pswitch_data_0

    .line 117
    .line 118
    .line 119
    new-instance p1, Ljava/lang/Exception;

    .line 120
    .line 121
    new-instance p3, Ljava/lang/StringBuilder;

    .line 122
    .line 123
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 124
    .line 125
    .line 126
    const-string p4, "unknow "

    .line 127
    .line 128
    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 129
    .line 130
    .line 131
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 132
    .line 133
    .line 134
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object p2

    .line 138
    invoke-direct {p1, p2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 139
    .line 140
    .line 141
    invoke-interface {p5, p1}, Lc6/a;->onError(Ljava/lang/Throwable;)V

    .line 142
    .line 143
    .line 144
    goto :goto_2

    .line 145
    :pswitch_0
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;->mQobuzProvider:Lcom/auraudio/music/online/qobuz/QobuzProvider;

    .line 146
    .line 147
    invoke-virtual {p2, p1, p3, p4, v2}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->searchAlbum(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc6/a;)V

    .line 148
    .line 149
    .line 150
    goto :goto_2

    .line 151
    :pswitch_1
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;->mQobuzProvider:Lcom/auraudio/music/online/qobuz/QobuzProvider;

    .line 152
    .line 153
    invoke-virtual {p2, p1, p3, p4, v2}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->searchPlaylist(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc6/a;)V

    .line 154
    .line 155
    .line 156
    goto :goto_2

    .line 157
    :pswitch_2
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;->mQobuzProvider:Lcom/auraudio/music/online/qobuz/QobuzProvider;

    .line 158
    .line 159
    invoke-virtual {p2, p1, p3, p4, v2}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->searchArtist(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc6/a;)V

    .line 160
    .line 161
    .line 162
    goto :goto_2

    .line 163
    :pswitch_3
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;->mQobuzProvider:Lcom/auraudio/music/online/qobuz/QobuzProvider;

    .line 164
    .line 165
    invoke-virtual {p2, p1, p3, p4, v2}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->searchTrack(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc6/a;)V

    .line 166
    .line 167
    .line 168
    :goto_2
    return-void

    .line 169
    :sswitch_data_0
    .sparse-switch
        -0x6c06d378 -> :sswitch_3
        -0xdb6a14 -> :sswitch_2
        0x36e1c8c1 -> :sswitch_1
        0x733943e4 -> :sswitch_0
    .end sparse-switch

    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
    .line 175
    .line 176
    .line 177
    .line 178
    .line 179
    .line 180
    .line 181
    .line 182
    .line 183
    .line 184
    .line 185
    .line 186
    .line 187
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public updatePlaylist(Ljava/lang/String;Ljava/lang/String;Lc6/a;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lc6/a<",
            "Lc6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;->mQobuzProvider:Lcom/auraudio/music/online/qobuz/QobuzProvider;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager$19;

    .line 4
    .line 5
    invoke-direct {v1, p0, p3}, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager$19;-><init>(Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;Lc6/a;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, p1, p2, v1}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->updatePlaylist(Ljava/lang/String;Ljava/lang/String;Lc6/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
