.class public Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final FAILED_TYPE_INSUFFICIENT_SPACE:I = -0x3e9

.field private static final TAG:Ljava/lang/String; = "showKeyboard"

.field public static final TYPE_COLLECTION_TRACK_LIST:I = 0x5

.field public static final TYPE_CUSTOM_PLAYLIST:I = 0x3

.field public static final TYPE_CUSTOM_TRACK_LIST:I = 0x4

.field public static final TYPE_NORMAL:I = 0x1

.field public static final TYPE_PLAYLIST_TRACK_LIST:I = 0x6

.field public static final TYPE_SEARCH_AUDIO:I = 0x2

.field private static dialog:LP6/A;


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

.method public static synthetic a(Ljava/util/List;Landroid/content/Context;Ljava/util/List;ILP6/A;Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p9}, Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil;->lambda$initPlaylistDialogContentUI$2(Ljava/util/List;Landroid/content/Context;Ljava/util/List;ILP6/A;Landroid/widget/AdapterView;Landroid/view/View;IJ)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Ljava/util/List;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$AddToPlaylistCallBack;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil;->checkAddToPlaylist(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Ljava/util/List;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$AddToPlaylistCallBack;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static addToPlaylist(Landroid/content/Context;Lcom/auraudio/music/online/df/PlaylistInfo$MusicListItem;)V
    .locals 1

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;->musicListItemToAudioInfo(Lcom/auraudio/music/online/df/PlaylistInfo$MusicListItem;)Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    invoke-static {p0, v0}, Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil;->showAllPlaylistToAdd(Landroid/content/Context;Ljava/util/List;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public static synthetic b(Landroid/widget/EditText;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil;->lambda$showUpdatePlaylistDialog$5(Landroid/widget/EditText;)V

    return-void
.end method

.method public static synthetic c(Ljava/util/List;Landroid/content/Context;Ljava/util/List;ILjava/lang/String;LP6/A;Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p10}, Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil;->lambda$initDialogContentUI$4(Ljava/util/List;Landroid/content/Context;Ljava/util/List;ILjava/lang/String;LP6/A;Landroid/widget/AdapterView;Landroid/view/View;IJ)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static checkAddToPlaylist(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Ljava/util/List;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$AddToPlaylistCallBack;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;",
            "Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$AddToPlaylistCallBack;",
            ")V"
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    invoke-static {p1}, Lja/B;->just(Ljava/lang/Object;)Lja/B;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    new-instance v0, Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil$8;

    .line 15
    .line 16
    invoke-direct {v0, p0}, Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil$8;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p1, v0}, Lja/B;->map(Lra/o;)Lja/B;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    invoke-static {}, LNa/b;->c()Lja/J;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {p0, p1}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-virtual {p0, p1}, Lja/B;->observeOn(Lja/J;)Lja/B;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    new-instance p1, Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil$7;

    .line 40
    .line 41
    invoke-direct {p1, p2}, Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil$7;-><init>(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$AddToPlaylistCallBack;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0, p1}, Lja/B;->subscribe(Lra/g;)Loa/c;

    .line 45
    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_1
    :goto_0
    const/4 p0, -0x2

    .line 49
    invoke-interface {p2, p0}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$AddToPlaylistCallBack;->callback(I)V

    .line 50
    .line 51
    .line 52
    :goto_1
    return-void
.end method

.method private static checkFreeSpaceForAlbum(Ljava/io/File;Lorg/json/JSONObject;)Z
    .locals 4

    .line 1
    :try_start_0
    const-string v0, "size"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    .line 4
    .line 5
    .line 6
    move-result-wide v0
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 7
    const-wide/32 v2, 0x100000

    .line 8
    .line 9
    .line 10
    mul-long v0, v0, v2

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :catch_0
    move-exception p1

    .line 14
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 15
    .line 16
    .line 17
    const-wide/16 v0, 0x0

    .line 18
    .line 19
    :goto_0
    invoke-virtual {p0}, Ljava/io/File;->getFreeSpace()J

    .line 20
    .line 21
    .line 22
    move-result-wide p0

    .line 23
    new-instance v2, Ljava/lang/StringBuilder;

    .line 24
    .line 25
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 26
    .line 27
    .line 28
    const-string v3, "checkFreeSpzce albumSize : "

    .line 29
    .line 30
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v2, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    const-string v3, " bytes - freeSpace : "

    .line 37
    .line 38
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {v2, p0, p1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    const-string v3, " bytes"

    .line 45
    .line 46
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    const-string v3, "DingFanOptionMenuUtil"

    .line 54
    .line 55
    invoke-static {v3, v2}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 56
    .line 57
    .line 58
    cmp-long v2, p0, v0

    .line 59
    .line 60
    if-lez v2, :cond_0

    .line 61
    .line 62
    const/4 p0, 0x1

    .line 63
    goto :goto_1

    .line 64
    :cond_0
    const/4 p0, 0x0

    .line 65
    :goto_1
    return p0
.end method

.method private static checkFreeSpaceForAudio(Ljava/io/File;Lorg/json/JSONObject;ILcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;)V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->getInstance()Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->checkIsAlbumJsonObject(Lorg/json/JSONObject;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const-wide/16 v1, -0x1

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-static {}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->getInstance()Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0, p1}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->getDataList(Ljava/lang/Object;)Ljava/util/List;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-static {}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->getInstance()Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0, p1, p2}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->getObjectForPosition(Ljava/util/List;I)Lorg/json/JSONObject;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    :try_start_0
    const-string p2, "id"

    .line 30
    .line 31
    invoke-virtual {p1, p2}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    .line 32
    .line 33
    .line 34
    move-result-wide p1
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 35
    goto :goto_1

    .line 36
    :catch_0
    move-exception p1

    .line 37
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    invoke-static {}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->getInstance()Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-virtual {v0, p1}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->checkIsSearchAudioJsonObject(Lorg/json/JSONObject;)Z

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    if-eqz v0, :cond_1

    .line 50
    .line 51
    invoke-static {}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->getInstance()Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-virtual {v0, p1, p2}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->getSongId(Lorg/json/JSONObject;I)J

    .line 56
    .line 57
    .line 58
    move-result-wide p1

    .line 59
    goto :goto_1

    .line 60
    :cond_1
    :goto_0
    move-wide p1, v1

    .line 61
    :goto_1
    cmp-long v0, p1, v1

    .line 62
    .line 63
    if-eqz v0, :cond_2

    .line 64
    .line 65
    new-instance v0, Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil$11;

    .line 66
    .line 67
    invoke-direct {v0, p3, p0}, Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil$11;-><init>(Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;Ljava/io/File;)V

    .line 68
    .line 69
    .line 70
    invoke-static {p1, p2, v0}, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils;->getTrack(JLcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;)V

    .line 71
    .line 72
    .line 73
    goto :goto_2

    .line 74
    :cond_2
    const-string p0, "DingFanOptionMenuUtil"

    .line 75
    .line 76
    const-string p1, "tranck id cannot be -1"

    .line 77
    .line 78
    invoke-static {p0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 79
    .line 80
    .line 81
    :goto_2
    return-void
.end method

.method private static checkFreeSpaceForCustomAudio(Ljava/io/File;Ljava/util/List;ILcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/io/File;",
            "Ljava/util/List<",
            "Lorg/json/JSONObject;",
            ">;I",
            "Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;",
            ")V"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCustomAudioInfo;

    .line 2
    .line 3
    invoke-interface {p1, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lorg/json/JSONObject;

    .line 8
    .line 9
    invoke-direct {v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCustomAudioInfo;-><init>(Lorg/json/JSONObject;)V

    .line 10
    .line 11
    .line 12
    iget-object p1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCustomAudioInfo;->trackId:Ljava/lang/Long;

    .line 13
    .line 14
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 15
    .line 16
    .line 17
    move-result-wide p1

    .line 18
    new-instance v0, Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil$9;

    .line 19
    .line 20
    invoke-direct {v0, p3, p0}, Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil$9;-><init>(Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;Ljava/io/File;)V

    .line 21
    .line 22
    .line 23
    invoke-static {p1, p2, v0}, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils;->getTrack(JLcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method private static checkFreeSpaceForPlaylistAudio(Ljava/io/File;Lcom/auraudio/music/online/df/PlaylistInfo$MusicListItem;ILcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Lcom/auraudio/music/online/df/PlaylistInfo$MusicListItem;->id()J

    .line 2
    .line 3
    .line 4
    move-result-wide p1

    .line 5
    new-instance v0, Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil$10;

    .line 6
    .line 7
    invoke-direct {v0, p3, p0}, Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil$10;-><init>(Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;Ljava/io/File;)V

    .line 8
    .line 9
    .line 10
    invoke-static {p1, p2, v0}, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils;->getTrack(JLcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public static synthetic d(LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil;->lambda$initContentUI$6(LP6/A;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic e(Ljava/util/List;Landroid/content/Context;Lorg/json/JSONObject;ILP6/A;Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p9}, Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil;->lambda$initDialogContentUI$1(Ljava/util/List;Landroid/content/Context;Lorg/json/JSONObject;ILP6/A;Landroid/widget/AdapterView;Landroid/view/View;IJ)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic f(Landroid/widget/EditText;Landroid/content/Context;Lcom/auraudio/music/dingfang/CustomPlaylistInfo;LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil;->lambda$initContentUI$7(Landroid/widget/EditText;Landroid/content/Context;Lcom/auraudio/music/dingfang/CustomPlaylistInfo;LP6/A;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic g(Ljava/util/List;Landroid/content/Context;Ljava/util/List;ILP6/A;Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p9}, Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil;->lambda$initDialogContentUI$3(Ljava/util/List;Landroid/content/Context;Ljava/util/List;ILP6/A;Landroid/widget/AdapterView;Landroid/view/View;IJ)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static getItemList(Landroid/content/Context;I)Ljava/util/List;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "I)",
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
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    invoke-interface {v1}, Lcom/auraudio/music/smartplayer/xmodule/IXModule;->myId()Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    sget-object v2, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 21
    .line 22
    invoke-virtual {v1, v2}, Lcom/auraudio/music/smartplayer/xmodule/Xid;->equals(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    :cond_0
    const v1, 0x7f130047

    .line 26
    .line 27
    .line 28
    const v2, 0x7f13060b

    .line 29
    .line 30
    .line 31
    const v3, 0x7f13004d

    .line 32
    .line 33
    .line 34
    const v4, 0x7f130631

    .line 35
    .line 36
    .line 37
    const v5, 0x7f130057

    .line 38
    .line 39
    .line 40
    const v6, 0x7f130227

    .line 41
    .line 42
    .line 43
    packed-switch p1, :pswitch_data_0

    .line 44
    .line 45
    .line 46
    goto/16 :goto_0

    .line 47
    .line 48
    :pswitch_0
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    invoke-virtual {p1, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    invoke-virtual {p1, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    invoke-virtual {p1, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    const v1, 0x7f1301e9

    .line 86
    .line 87
    .line 88
    invoke-virtual {p1, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 93
    .line 94
    .line 95
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    invoke-virtual {p1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 107
    .line 108
    .line 109
    move-result-object p0

    .line 110
    invoke-virtual {p0, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object p0

    .line 114
    invoke-interface {v0, p0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 115
    .line 116
    .line 117
    goto/16 :goto_0

    .line 118
    .line 119
    :pswitch_1
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 120
    .line 121
    .line 122
    move-result-object p1

    .line 123
    invoke-virtual {p1, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object p1

    .line 127
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 128
    .line 129
    .line 130
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 131
    .line 132
    .line 133
    move-result-object p1

    .line 134
    invoke-virtual {p1, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object p1

    .line 138
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 139
    .line 140
    .line 141
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 142
    .line 143
    .line 144
    move-result-object p1

    .line 145
    invoke-virtual {p1, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object p1

    .line 149
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 150
    .line 151
    .line 152
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 153
    .line 154
    .line 155
    move-result-object p1

    .line 156
    const v1, 0x7f1301ea

    .line 157
    .line 158
    .line 159
    invoke-virtual {p1, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object p1

    .line 163
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 164
    .line 165
    .line 166
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 167
    .line 168
    .line 169
    move-result-object p1

    .line 170
    invoke-virtual {p1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 171
    .line 172
    .line 173
    move-result-object p1

    .line 174
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 175
    .line 176
    .line 177
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 178
    .line 179
    .line 180
    move-result-object p0

    .line 181
    invoke-virtual {p0, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object p0

    .line 185
    invoke-interface {v0, p0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 186
    .line 187
    .line 188
    goto/16 :goto_0

    .line 189
    .line 190
    :pswitch_2
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 191
    .line 192
    .line 193
    move-result-object p1

    .line 194
    const v1, 0x7f1301e7

    .line 195
    .line 196
    .line 197
    invoke-virtual {p1, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 198
    .line 199
    .line 200
    move-result-object p1

    .line 201
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 202
    .line 203
    .line 204
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 205
    .line 206
    .line 207
    move-result-object p0

    .line 208
    const p1, 0x7f130740

    .line 209
    .line 210
    .line 211
    invoke-virtual {p0, p1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 212
    .line 213
    .line 214
    move-result-object p0

    .line 215
    invoke-interface {v0, p0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 216
    .line 217
    .line 218
    goto/16 :goto_0

    .line 219
    .line 220
    :pswitch_3
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 221
    .line 222
    .line 223
    move-result-object p1

    .line 224
    invoke-virtual {p1, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 225
    .line 226
    .line 227
    move-result-object p1

    .line 228
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 229
    .line 230
    .line 231
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 232
    .line 233
    .line 234
    move-result-object p1

    .line 235
    invoke-virtual {p1, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 236
    .line 237
    .line 238
    move-result-object p1

    .line 239
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 240
    .line 241
    .line 242
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 243
    .line 244
    .line 245
    move-result-object p1

    .line 246
    invoke-virtual {p1, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 247
    .line 248
    .line 249
    move-result-object p1

    .line 250
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 251
    .line 252
    .line 253
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 254
    .line 255
    .line 256
    move-result-object p1

    .line 257
    invoke-virtual {p1, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 258
    .line 259
    .line 260
    move-result-object p1

    .line 261
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 262
    .line 263
    .line 264
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 265
    .line 266
    .line 267
    move-result-object p1

    .line 268
    invoke-virtual {p1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 269
    .line 270
    .line 271
    move-result-object p1

    .line 272
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 273
    .line 274
    .line 275
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 276
    .line 277
    .line 278
    move-result-object p0

    .line 279
    invoke-virtual {p0, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 280
    .line 281
    .line 282
    move-result-object p0

    .line 283
    invoke-interface {v0, p0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 284
    .line 285
    .line 286
    goto :goto_0

    .line 287
    :pswitch_4
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 288
    .line 289
    .line 290
    move-result-object p1

    .line 291
    invoke-virtual {p1, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 292
    .line 293
    .line 294
    move-result-object p1

    .line 295
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 296
    .line 297
    .line 298
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 299
    .line 300
    .line 301
    move-result-object p1

    .line 302
    const v2, 0x7f13020e

    .line 303
    .line 304
    .line 305
    invoke-virtual {p1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 306
    .line 307
    .line 308
    move-result-object p1

    .line 309
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 310
    .line 311
    .line 312
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 313
    .line 314
    .line 315
    move-result-object p1

    .line 316
    invoke-virtual {p1, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 317
    .line 318
    .line 319
    move-result-object p1

    .line 320
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 321
    .line 322
    .line 323
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 324
    .line 325
    .line 326
    move-result-object p1

    .line 327
    invoke-virtual {p1, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 328
    .line 329
    .line 330
    move-result-object p1

    .line 331
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 332
    .line 333
    .line 334
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 335
    .line 336
    .line 337
    move-result-object p1

    .line 338
    invoke-virtual {p1, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 339
    .line 340
    .line 341
    move-result-object p1

    .line 342
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 343
    .line 344
    .line 345
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 346
    .line 347
    .line 348
    move-result-object p0

    .line 349
    invoke-virtual {p0, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 350
    .line 351
    .line 352
    move-result-object p0

    .line 353
    invoke-interface {v0, p0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 354
    .line 355
    .line 356
    :goto_0
    return-object v0

    .line 357
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_3
    .end packed-switch
.end method

.method private static getJsonStringValue(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    :try_start_0
    invoke-virtual {p0, p1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 5
    goto :goto_0

    .line 6
    :catch_0
    move-exception p0

    .line 7
    invoke-static {p0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 8
    .line 9
    .line 10
    const/4 p0, 0x0

    .line 11
    :goto_0
    return-object p0
.end method

.method private static getObjectForPosition(Ljava/util/List;I)Lorg/json/JSONObject;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/util/List<",
            "Lorg/json/JSONObject;",
            ">;>;I)",
            "Lorg/json/JSONObject;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x0

    .line 4
    const/4 v3, 0x0

    .line 5
    :goto_0
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 6
    .line 7
    .line 8
    move-result v4

    .line 9
    if-ge v0, v4, :cond_1

    .line 10
    .line 11
    add-int/lit8 v1, v1, 0x1

    .line 12
    .line 13
    invoke-interface {p0, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v4

    .line 17
    check-cast v4, Ljava/util/List;

    .line 18
    .line 19
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 20
    .line 21
    .line 22
    move-result v4

    .line 23
    add-int/2addr v2, v4

    .line 24
    sub-int v4, p1, v1

    .line 25
    .line 26
    add-int/lit8 v5, v2, -0x1

    .line 27
    .line 28
    if-lt v5, v4, :cond_0

    .line 29
    .line 30
    invoke-interface {p0, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    check-cast p0, Ljava/util/List;

    .line 35
    .line 36
    sub-int/2addr v4, v3

    .line 37
    invoke-interface {p0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    check-cast p0, Lorg/json/JSONObject;

    .line 42
    .line 43
    return-object p0

    .line 44
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 45
    .line 46
    move v3, v2

    .line 47
    goto :goto_0

    .line 48
    :cond_1
    const/4 p0, 0x0

    .line 49
    return-object p0
.end method

.method private static getOptionTitle(Landroid/content/Context;Lorg/json/JSONObject;I)Ljava/lang/String;
    .locals 1

    .line 1
    const v0, 0x7f130737

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    invoke-static {}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->getInstance()Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0, p1, p2}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->getMusicJsonObjectByResultJsonObject(Lorg/json/JSONObject;I)Lorg/json/JSONObject;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    :try_start_0
    const-string p2, "name"

    .line 17
    .line 18
    invoke-virtual {p1, p2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p0
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 22
    goto :goto_0

    .line 23
    :catch_0
    move-exception p1

    .line 24
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 25
    .line 26
    .line 27
    :goto_0
    return-object p0
.end method

.method public static synthetic h(Ljava/util/List;Landroid/content/Context;Lcom/auraudio/music/dingfang/CustomPlaylistInfo;LP6/A;Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p8}, Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil;->lambda$initDialogContentUI$0(Ljava/util/List;Landroid/content/Context;Lcom/auraudio/music/dingfang/CustomPlaylistInfo;LP6/A;Landroid/widget/AdapterView;Landroid/view/View;IJ)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static initContentUI(Landroid/content/Context;LP6/A;Landroid/widget/EditText;Lcom/auraudio/music/dingfang/CustomPlaylistInfo;)V
    .locals 4

    .line 1
    const v0, 0x7f130338

    .line 2
    .line 3
    .line 4
    invoke-static {p0, v0}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {p2, v0}, Landroid/widget/TextView;->setHint(Ljava/lang/CharSequence;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, LP6/A;->s()Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const v1, 0x7f0a0923

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Landroid/widget/TextView;

    .line 23
    .line 24
    invoke-virtual {p1}, LP6/A;->s()Landroid/view/View;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    const v2, 0x7f0a0946

    .line 29
    .line 30
    .line 31
    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    check-cast v1, Landroid/widget/TextView;

    .line 36
    .line 37
    const-string v2, "20"

    .line 38
    .line 39
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 40
    .line 41
    .line 42
    iget-object v1, p1, LP6/A;->f:Landroid/widget/TextView;

    .line 43
    .line 44
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    const v3, 0x7f130740

    .line 49
    .line 50
    .line 51
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 56
    .line 57
    .line 58
    iget-object v1, p1, LP6/A;->d:Landroid/widget/TextView;

    .line 59
    .line 60
    iget-object v2, p1, LP6/A;->c:Landroid/widget/TextView;

    .line 61
    .line 62
    new-instance v3, Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil$12;

    .line 63
    .line 64
    invoke-direct {v3, p2, v0, p0}, Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil$12;-><init>(Landroid/widget/EditText;Landroid/widget/TextView;Landroid/content/Context;)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {p2, v3}, Landroid/widget/TextView;->addTextChangedListener(Landroid/text/TextWatcher;)V

    .line 68
    .line 69
    .line 70
    new-instance v0, Lcom/auraudio/music/dingfang/g;

    .line 71
    .line 72
    invoke-direct {v0, p1}, Lcom/auraudio/music/dingfang/g;-><init>(LP6/A;)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {v1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 76
    .line 77
    .line 78
    new-instance v0, Lcom/auraudio/music/dingfang/h;

    .line 79
    .line 80
    invoke-direct {v0, p2, p0, p3, p1}, Lcom/auraudio/music/dingfang/h;-><init>(Landroid/widget/EditText;Landroid/content/Context;Lcom/auraudio/music/dingfang/CustomPlaylistInfo;LP6/A;)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {v2, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 84
    .line 85
    .line 86
    return-void
.end method

.method private static initDialogContentUI(Landroid/content/Context;LP6/A;ILcom/auraudio/music/dingfang/CustomPlaylistInfo;)V
    .locals 4

    .line 1
    invoke-static {p0, p2}, Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil;->getItemList(Landroid/content/Context;I)Ljava/util/List;

    move-result-object p2

    .line 2
    invoke-virtual {p1}, LP6/A;->s()Landroid/view/View;

    move-result-object v0

    const v1, 0x7f0a0258

    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/ListView;

    .line 3
    iget-object v1, p1, LP6/A;->f:Landroid/widget/TextView;

    .line 4
    invoke-virtual {p3}, Lcom/auraudio/music/dingfang/CustomPlaylistInfo;->name()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 5
    new-instance v1, Lcom/auraudio/music/ui/adapters/DialogAdapter;

    const/4 v2, 0x0

    const/4 v3, 0x1

    invoke-direct {v1, p0, p2, v2, v3}, Lcom/auraudio/music/ui/adapters/DialogAdapter;-><init>(Landroid/content/Context;Ljava/util/List;ZZ)V

    .line 6
    invoke-virtual {v0, v1}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 7
    new-instance v1, Lcom/auraudio/music/dingfang/e;

    invoke-direct {v1, p2, p0, p3, p1}, Lcom/auraudio/music/dingfang/e;-><init>(Ljava/util/List;Landroid/content/Context;Lcom/auraudio/music/dingfang/CustomPlaylistInfo;LP6/A;)V

    invoke-virtual {v0, v1}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    return-void
.end method

.method private static initDialogContentUI(Landroid/content/Context;LP6/A;ILjava/util/List;I)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "LP6/A;",
            "I",
            "Ljava/util/List<",
            "Lorg/json/JSONObject;",
            ">;I)V"
        }
    .end annotation

    .line 15
    invoke-static {p0, p2}, Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil;->getItemList(Landroid/content/Context;I)Ljava/util/List;

    move-result-object v1

    .line 16
    invoke-virtual {p1}, LP6/A;->s()Landroid/view/View;

    move-result-object p2

    const v0, 0x7f0a0258

    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p2

    check-cast p2, Landroid/widget/ListView;

    .line 17
    invoke-interface {p3, p4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lorg/json/JSONObject;

    .line 18
    iget-object v2, p1, LP6/A;->f:Landroid/widget/TextView;

    .line 19
    const-string v3, "name"

    invoke-static {v0, v3}, Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil;->getJsonStringValue(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 20
    new-instance v0, Lcom/auraudio/music/ui/adapters/DialogAdapter;

    const/4 v2, 0x0

    const/4 v3, 0x1

    invoke-direct {v0, p0, v1, v2, v3}, Lcom/auraudio/music/ui/adapters/DialogAdapter;-><init>(Landroid/content/Context;Ljava/util/List;ZZ)V

    .line 21
    invoke-virtual {p2, v0}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 22
    new-instance v6, Lcom/auraudio/music/dingfang/c;

    move-object v0, v6

    move-object v2, p0

    move-object v3, p3

    move v4, p4

    move-object v5, p1

    invoke-direct/range {v0 .. v5}, Lcom/auraudio/music/dingfang/c;-><init>(Ljava/util/List;Landroid/content/Context;Ljava/util/List;ILP6/A;)V

    invoke-virtual {p2, v6}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    return-void
.end method

.method private static initDialogContentUI(Landroid/content/Context;LP6/A;ILjava/util/List;ILjava/lang/String;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "LP6/A;",
            "I",
            "Ljava/util/List<",
            "Lorg/json/JSONObject;",
            ">;I",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 23
    invoke-static {p0, p2}, Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil;->getItemList(Landroid/content/Context;I)Ljava/util/List;

    move-result-object v1

    .line 24
    invoke-virtual {p1}, LP6/A;->s()Landroid/view/View;

    move-result-object p2

    const v0, 0x7f0a0258

    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p2

    check-cast p2, Landroid/widget/ListView;

    .line 25
    new-instance v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCustomAudioInfo;

    invoke-interface {p3, p4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lorg/json/JSONObject;

    invoke-direct {v0, v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCustomAudioInfo;-><init>(Lorg/json/JSONObject;)V

    .line 26
    iget-object v2, p1, LP6/A;->f:Landroid/widget/TextView;

    .line 27
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCustomAudioInfo;->name:Ljava/lang/String;

    invoke-virtual {v2, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 28
    new-instance v0, Lcom/auraudio/music/ui/adapters/DialogAdapter;

    const/4 v2, 0x0

    const/4 v3, 0x1

    invoke-direct {v0, p0, v1, v2, v3}, Lcom/auraudio/music/ui/adapters/DialogAdapter;-><init>(Landroid/content/Context;Ljava/util/List;ZZ)V

    .line 29
    invoke-virtual {p2, v0}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 30
    new-instance v7, Lcom/auraudio/music/dingfang/i;

    move-object v0, v7

    move-object v2, p0

    move-object v3, p3

    move v4, p4

    move-object v5, p5

    move-object v6, p1

    invoke-direct/range {v0 .. v6}, Lcom/auraudio/music/dingfang/i;-><init>(Ljava/util/List;Landroid/content/Context;Ljava/util/List;ILjava/lang/String;LP6/A;)V

    invoke-virtual {p2, v7}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    return-void
.end method

.method private static initDialogContentUI(Landroid/content/Context;LP6/A;ILorg/json/JSONObject;I)V
    .locals 7

    .line 8
    invoke-static {p0, p2}, Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil;->getItemList(Landroid/content/Context;I)Ljava/util/List;

    move-result-object v1

    .line 9
    invoke-virtual {p1}, LP6/A;->s()Landroid/view/View;

    move-result-object p2

    const v0, 0x7f0a0258

    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p2

    check-cast p2, Landroid/widget/ListView;

    .line 10
    iget-object v0, p1, LP6/A;->f:Landroid/widget/TextView;

    .line 11
    invoke-static {p0, p3, p4}, Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil;->getOptionTitle(Landroid/content/Context;Lorg/json/JSONObject;I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 12
    new-instance v0, Lcom/auraudio/music/ui/adapters/DialogAdapter;

    const/4 v2, 0x0

    const/4 v3, 0x1

    invoke-direct {v0, p0, v1, v2, v3}, Lcom/auraudio/music/ui/adapters/DialogAdapter;-><init>(Landroid/content/Context;Ljava/util/List;ZZ)V

    .line 13
    invoke-virtual {p2, v0}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 14
    new-instance v6, Lcom/auraudio/music/dingfang/f;

    move-object v0, v6

    move-object v2, p0

    move-object v3, p3

    move v4, p4

    move-object v5, p1

    invoke-direct/range {v0 .. v5}, Lcom/auraudio/music/dingfang/f;-><init>(Ljava/util/List;Landroid/content/Context;Lorg/json/JSONObject;ILP6/A;)V

    invoke-virtual {p2, v6}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    return-void
.end method

.method private static initPlaylistDialogContentUI(Landroid/content/Context;LP6/A;ILjava/util/List;I)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "LP6/A;",
            "I",
            "Ljava/util/List<",
            "Lcom/auraudio/music/online/df/PlaylistInfo$MusicListItem;",
            ">;I)V"
        }
    .end annotation

    .line 1
    invoke-static {p0, p2}, Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil;->getItemList(Landroid/content/Context;I)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v1

    .line 5
    invoke-virtual {p1}, LP6/A;->s()Landroid/view/View;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    const v0, 0x7f0a0258

    .line 10
    .line 11
    .line 12
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    check-cast p2, Landroid/widget/ListView;

    .line 17
    .line 18
    invoke-interface {p3, p4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Lcom/auraudio/music/online/df/PlaylistInfo$MusicListItem;

    .line 23
    .line 24
    iget-object v2, p1, LP6/A;->f:Landroid/widget/TextView;

    .line 25
    .line 26
    invoke-virtual {v0}, Lcom/auraudio/music/online/df/PlaylistInfo$MusicListItem;->name()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-virtual {v2, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 31
    .line 32
    .line 33
    new-instance v0, Lcom/auraudio/music/ui/adapters/DialogAdapter;

    .line 34
    .line 35
    const/4 v2, 0x0

    .line 36
    const/4 v3, 0x1

    .line 37
    invoke-direct {v0, p0, v1, v2, v3}, Lcom/auraudio/music/ui/adapters/DialogAdapter;-><init>(Landroid/content/Context;Ljava/util/List;ZZ)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p2, v0}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 41
    .line 42
    .line 43
    new-instance v6, Lcom/auraudio/music/dingfang/j;

    .line 44
    .line 45
    move-object v0, v6

    .line 46
    move-object v2, p0

    .line 47
    move-object v3, p3

    .line 48
    move v4, p4

    .line 49
    move-object v5, p1

    .line 50
    invoke-direct/range {v0 .. v5}, Lcom/auraudio/music/dingfang/j;-><init>(Ljava/util/List;Landroid/content/Context;Ljava/util/List;ILP6/A;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p2, v6}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 54
    .line 55
    .line 56
    return-void
.end method

.method private static synthetic lambda$initContentUI$6(LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LP6/A;->cancel()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static synthetic lambda$initContentUI$7(Landroid/widget/EditText;Landroid/content/Context;Lcom/auraudio/music/dingfang/CustomPlaylistInfo;LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 10
    .line 11
    .line 12
    move-result p4

    .line 13
    if-eqz p4, :cond_0

    .line 14
    .line 15
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    const p2, 0x7f130338

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0, p2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    invoke-static {p1, p0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :cond_0
    invoke-static {p0}, Lcom/auraudio/music/tools/StringUtilities;->containsEmoji(Ljava/lang/String;)Z

    .line 31
    .line 32
    .line 33
    move-result p4

    .line 34
    if-eqz p4, :cond_1

    .line 35
    .line 36
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    const p2, 0x7f130518

    .line 41
    .line 42
    .line 43
    invoke-virtual {p0, p2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    invoke-static {p1, p0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    return-void

    .line 51
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 52
    .line 53
    .line 54
    move-result-object p4

    .line 55
    invoke-virtual {p2}, Lcom/auraudio/music/dingfang/CustomPlaylistInfo;->playlistId()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object p2

    .line 59
    invoke-virtual {p4, p2, p0}, Lcom/auraudio/music/smartplayer/user/UserManager;->updateSongSheetName(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/user/Call;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    new-instance p2, Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil$13;

    .line 64
    .line 65
    invoke-direct {p2, p1, p3}, Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil$13;-><init>(Landroid/content/Context;LP6/A;)V

    .line 66
    .line 67
    .line 68
    invoke-interface {p0, p2}, Lcom/auraudio/music/smartplayer/user/Call;->call(Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 69
    .line 70
    .line 71
    return-void
.end method

.method private static synthetic lambda$initDialogContentUI$0(Ljava/util/List;Landroid/content/Context;Lcom/auraudio/music/dingfang/CustomPlaylistInfo;LP6/A;Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0

    .line 1
    :try_start_0
    invoke-interface {p0, p6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Ljava/lang/String;

    .line 6
    .line 7
    invoke-static {p1, p0, p2}, Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil;->optionMenuUtilsHandled(Landroid/content/Context;Ljava/lang/String;Lcom/auraudio/music/dingfang/CustomPlaylistInfo;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    .line 9
    .line 10
    goto :goto_0

    .line 11
    :catchall_0
    move-exception p0

    .line 12
    invoke-static {p0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 13
    .line 14
    .line 15
    :goto_0
    invoke-virtual {p3}, LP6/A;->dismiss()V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method private static synthetic lambda$initDialogContentUI$1(Ljava/util/List;Landroid/content/Context;Lorg/json/JSONObject;ILP6/A;Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0

    .line 1
    :try_start_0
    invoke-interface {p0, p7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Ljava/lang/String;

    .line 6
    .line 7
    invoke-static {p1, p0, p2, p3}, Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil;->optionMenuUtilsHandled(Landroid/content/Context;Ljava/lang/String;Lorg/json/JSONObject;I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    .line 9
    .line 10
    goto :goto_0

    .line 11
    :catchall_0
    move-exception p0

    .line 12
    invoke-static {p0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 13
    .line 14
    .line 15
    :goto_0
    invoke-virtual {p4}, LP6/A;->dismiss()V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method private static synthetic lambda$initDialogContentUI$3(Ljava/util/List;Landroid/content/Context;Ljava/util/List;ILP6/A;Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0

    .line 1
    :try_start_0
    invoke-interface {p0, p7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Ljava/lang/String;

    .line 6
    .line 7
    invoke-static {p1, p0, p2, p3}, Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil;->optionMenuUtilsHandled(Landroid/content/Context;Ljava/lang/String;Ljava/util/List;I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    .line 9
    .line 10
    goto :goto_0

    .line 11
    :catchall_0
    move-exception p0

    .line 12
    invoke-static {p0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 13
    .line 14
    .line 15
    :goto_0
    invoke-virtual {p4}, LP6/A;->dismiss()V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method private static synthetic lambda$initDialogContentUI$4(Ljava/util/List;Landroid/content/Context;Ljava/util/List;ILjava/lang/String;LP6/A;Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0

    .line 1
    :try_start_0
    invoke-interface {p0, p8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Ljava/lang/String;

    .line 6
    .line 7
    invoke-static {p1, p0, p2, p3, p4}, Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil;->optionMenuUtilsHandled(Landroid/content/Context;Ljava/lang/String;Ljava/util/List;ILjava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    .line 9
    .line 10
    goto :goto_0

    .line 11
    :catchall_0
    move-exception p0

    .line 12
    invoke-static {p0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 13
    .line 14
    .line 15
    :goto_0
    invoke-virtual {p5}, LP6/A;->dismiss()V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method private static synthetic lambda$initPlaylistDialogContentUI$2(Ljava/util/List;Landroid/content/Context;Ljava/util/List;ILP6/A;Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0

    .line 1
    :try_start_0
    invoke-interface {p0, p7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Ljava/lang/String;

    .line 6
    .line 7
    invoke-static {p1, p0, p2, p3}, Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil;->optionPlaylistMenuUtilsHandled(Landroid/content/Context;Ljava/lang/String;Ljava/util/List;I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    .line 9
    .line 10
    goto :goto_0

    .line 11
    :catchall_0
    move-exception p0

    .line 12
    invoke-static {p0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 13
    .line 14
    .line 15
    :goto_0
    invoke-virtual {p4}, LP6/A;->dismiss()V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method private static synthetic lambda$showUpdatePlaylistDialog$5(Landroid/widget/EditText;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil;->showKeyboard(Landroid/widget/EditText;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static onEditTextTextChangeInCreatePlaylist(Landroid/widget/EditText;I)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0}, Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil;->stringFilterInCreatePlaylist(Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    if-le v2, p1, :cond_0

    .line 18
    .line 19
    const/4 v2, 0x0

    .line 20
    invoke-virtual {v1, v2, p1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    :cond_0
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-nez v0, :cond_3

    .line 29
    .line 30
    invoke-virtual {p0}, Landroid/widget/TextView;->getSelectionEnd()I

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    add-int/lit8 v0, v0, -0x1

    .line 35
    .line 36
    if-le v0, p1, :cond_1

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    move p1, v0

    .line 40
    :goto_0
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    if-le p1, v0, :cond_2

    .line 45
    .line 46
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 47
    .line 48
    .line 49
    move-result p1

    .line 50
    :cond_2
    invoke-virtual {p0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p0, p1}, Landroid/widget/EditText;->setSelection(I)V

    .line 54
    .line 55
    .line 56
    :cond_3
    return-void
.end method

.method private static optionMenuUtilsHandled(Landroid/content/Context;Ljava/lang/String;Lcom/auraudio/music/dingfang/CustomPlaylistInfo;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const v1, 0x7f1301e7

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 2
    invoke-static {p0, p2}, Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil;->removeCustomSongList(Landroid/content/Context;Lcom/auraudio/music/dingfang/CustomPlaylistInfo;)V

    goto :goto_0

    .line 3
    :cond_0
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const v1, 0x7f130740

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1

    .line 4
    invoke-static {p0, p2}, Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil;->updateCustomSongList(Landroid/content/Context;Lcom/auraudio/music/dingfang/CustomPlaylistInfo;)V

    :cond_1
    :goto_0
    return-void
.end method

.method private static optionMenuUtilsHandled(Landroid/content/Context;Ljava/lang/String;Ljava/util/List;I)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lorg/json/JSONObject;",
            ">;I)V"
        }
    .end annotation

    .line 5
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const v1, 0x7f130227

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    .line 6
    new-instance p1, Ljava/io/File;

    invoke-static {p0}, Lcom/auraudio/music/dingfang/OnlineDownLoadSong;->getDownloadPath(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 7
    invoke-virtual {p1}, Ljava/io/File;->exists()Z

    move-result v0

    if-nez v0, :cond_0

    const p1, 0x7f130224

    .line 8
    invoke-static {p0, p1}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    move-result-object p1

    invoke-static {p0, p1}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    return-void

    .line 9
    :cond_0
    invoke-interface {p2, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lorg/json/JSONObject;

    new-instance v1, Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil$2;

    invoke-direct {v1, p0, p2, p3}, Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil$2;-><init>(Landroid/content/Context;Ljava/util/List;I)V

    invoke-static {p1, v0, p3, v1}, Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil;->checkFreeSpaceForAudio(Ljava/io/File;Lorg/json/JSONObject;ILcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;)V

    goto/16 :goto_0

    .line 10
    :cond_1
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const v1, 0x7f130047

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    .line 11
    invoke-static {}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->getInstance()Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;

    move-result-object p1

    invoke-interface {p2, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lorg/json/JSONObject;

    invoke-virtual {p1, p0, p2, p3}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->addSongToCollection(Landroid/content/Context;Lorg/json/JSONObject;I)V

    goto/16 :goto_0

    .line 12
    :cond_2
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const v1, 0x7f130631

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_3

    .line 13
    invoke-static {}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->getInstance()Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;

    move-result-object p1

    invoke-interface {p2, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lorg/json/JSONObject;

    invoke-virtual {p1, p0, p2}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->showOnlineSongInfo(Landroid/content/Context;Lorg/json/JSONObject;)V

    goto :goto_0

    .line 14
    :cond_3
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const v1, 0x7f130057

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_4

    .line 15
    new-instance p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingSearchAudioInfo;

    invoke-interface {p2, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lorg/json/JSONObject;

    invoke-direct {p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingSearchAudioInfo;-><init>(Lorg/json/JSONObject;)V

    .line 16
    new-instance p2, Ljava/util/ArrayList;

    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    .line 17
    invoke-interface {p2, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 18
    invoke-static {p0, p2}, Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil;->showAllPlaylistToAdd(Landroid/content/Context;Ljava/util/List;)V

    goto :goto_0

    .line 19
    :cond_4
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const v1, 0x7f13004d

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_5

    .line 20
    invoke-static {}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->getInstance()Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;

    move-result-object p1

    invoke-interface {p2, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lorg/json/JSONObject;

    invoke-virtual {p1, p0, p2, p3}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->addToCustomSongList(Landroid/content/Context;Lorg/json/JSONObject;I)V

    goto :goto_0

    .line 21
    :cond_5
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const v1, 0x7f13060b

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_6

    .line 22
    new-instance p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingSearchAudioInfo;

    invoke-interface {p2, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lorg/json/JSONObject;

    invoke-direct {p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingSearchAudioInfo;-><init>(Lorg/json/JSONObject;)V

    .line 23
    invoke-static {p0, p1}, Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil;->startOnlineSearchAlbumActivity(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingSearchAudioInfo;)V

    :cond_6
    :goto_0
    return-void
.end method

.method private static optionMenuUtilsHandled(Landroid/content/Context;Ljava/lang/String;Ljava/util/List;ILjava/lang/String;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lorg/json/JSONObject;",
            ">;I",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 24
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const v1, 0x7f130227

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    .line 25
    new-instance p1, Ljava/io/File;

    invoke-static {p0}, Lcom/auraudio/music/dingfang/OnlineDownLoadSong;->getDownloadPath(Landroid/content/Context;)Ljava/lang/String;

    move-result-object p4

    invoke-direct {p1, p4}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 26
    invoke-virtual {p1}, Ljava/io/File;->exists()Z

    move-result p4

    if-nez p4, :cond_0

    const p1, 0x7f130224

    .line 27
    invoke-static {p0, p1}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    move-result-object p1

    invoke-static {p0, p1}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    return-void

    .line 28
    :cond_0
    new-instance p4, Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil$4;

    invoke-direct {p4, p0, p2, p3}, Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil$4;-><init>(Landroid/content/Context;Ljava/util/List;I)V

    invoke-static {p1, p2, p3, p4}, Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil;->checkFreeSpaceForCustomAudio(Ljava/io/File;Ljava/util/List;ILcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;)V

    goto/16 :goto_0

    .line 29
    :cond_1
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const v1, 0x7f1301ea

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    .line 30
    invoke-static {}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->getInstance()Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;

    move-result-object p1

    invoke-virtual {p1, p0, p2, p3, p4}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->removeFromCustomSongList(Landroid/content/Context;Ljava/util/List;ILjava/lang/String;)V

    goto/16 :goto_0

    .line 31
    :cond_2
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const v1, 0x7f130047

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_3

    .line 32
    invoke-static {}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->getInstance()Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;

    move-result-object p1

    invoke-interface {p2, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lorg/json/JSONObject;

    invoke-virtual {p1, p0, p2, p3}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->addSongToCollection(Landroid/content/Context;Lorg/json/JSONObject;I)V

    goto/16 :goto_0

    .line 33
    :cond_3
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const v1, 0x7f130631

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_4

    .line 34
    invoke-static {}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->getInstance()Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;

    move-result-object p1

    invoke-interface {p2, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lorg/json/JSONObject;

    invoke-virtual {p1, p0, p2}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->showOnlineSongInfo(Landroid/content/Context;Lorg/json/JSONObject;)V

    goto/16 :goto_0

    .line 35
    :cond_4
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const v1, 0x7f130057

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_5

    .line 36
    new-instance p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCustomAudioInfo;

    invoke-interface {p2, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lorg/json/JSONObject;

    invoke-direct {p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCustomAudioInfo;-><init>(Lorg/json/JSONObject;)V

    .line 37
    new-instance p2, Ljava/util/ArrayList;

    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    .line 38
    invoke-interface {p2, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 39
    invoke-static {p0, p2}, Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil;->showAllPlaylistToAdd(Landroid/content/Context;Ljava/util/List;)V

    goto :goto_0

    .line 40
    :cond_5
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const v1, 0x7f13004d

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_6

    .line 41
    invoke-static {}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->getInstance()Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;

    move-result-object p1

    invoke-interface {p2, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lorg/json/JSONObject;

    invoke-virtual {p1, p0, p2, p3}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->addToCustomSongList(Landroid/content/Context;Lorg/json/JSONObject;I)V

    goto :goto_0

    .line 42
    :cond_6
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const v1, 0x7f1301e9

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_7

    .line 43
    invoke-static {}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->getInstance()Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;

    move-result-object p1

    invoke-virtual {p1, p0, p2, p3, p4}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->removeSongFromCollection(Landroid/content/Context;Ljava/util/List;ILjava/lang/String;)V

    goto :goto_0

    .line 44
    :cond_7
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p4

    const v0, 0x7f13060b

    invoke-virtual {p4, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object p4

    invoke-virtual {p1, p4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_8

    .line 45
    new-instance p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCustomAudioInfo;

    invoke-interface {p2, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lorg/json/JSONObject;

    invoke-direct {p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCustomAudioInfo;-><init>(Lorg/json/JSONObject;)V

    .line 46
    invoke-static {p0, p1}, Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil;->startOnlineAlbumInfoActivity(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCustomAudioInfo;)V

    :cond_8
    :goto_0
    return-void
.end method

.method private static optionMenuUtilsHandled(Landroid/content/Context;Ljava/lang/String;Lorg/json/JSONObject;I)V
    .locals 3

    .line 47
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const v1, 0x7f130227

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    const v1, 0x7f130224

    if-eqz v0, :cond_1

    .line 48
    new-instance p1, Ljava/io/File;

    invoke-static {p0}, Lcom/auraudio/music/dingfang/OnlineDownLoadSong;->getDownloadPath(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 49
    invoke-virtual {p1}, Ljava/io/File;->exists()Z

    move-result v0

    if-nez v0, :cond_0

    .line 50
    invoke-static {p0, v1}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    move-result-object p1

    invoke-static {p0, p1}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    return-void

    .line 51
    :cond_0
    new-instance v0, Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil$5;

    invoke-direct {v0, p0, p2, p3}, Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil$5;-><init>(Landroid/content/Context;Lorg/json/JSONObject;I)V

    invoke-static {p1, p2, p3, v0}, Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil;->checkFreeSpaceForAudio(Ljava/io/File;Lorg/json/JSONObject;ILcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;)V

    goto/16 :goto_0

    .line 52
    :cond_1
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const v2, 0x7f13020e

    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_4

    .line 53
    new-instance p1, Ljava/io/File;

    invoke-static {p0}, Lcom/auraudio/music/dingfang/OnlineDownLoadSong;->getDownloadPath(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 54
    invoke-virtual {p1}, Ljava/io/File;->exists()Z

    move-result v0

    if-nez v0, :cond_2

    .line 55
    invoke-static {p0, v1}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    move-result-object p1

    invoke-static {p0, p1}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    return-void

    .line 56
    :cond_2
    invoke-static {p1, p2}, Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil;->checkFreeSpaceForAlbum(Ljava/io/File;Lorg/json/JSONObject;)Z

    move-result p1

    if-nez p1, :cond_3

    const p1, 0x7f130655

    .line 57
    invoke-static {p0, p1}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    move-result-object p1

    invoke-static {p0, p1}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    return-void

    .line 58
    :cond_3
    invoke-static {}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->getInstance()Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;

    move-result-object p1

    invoke-virtual {p1, p0, p2, p3}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->downloadAllSongs(Landroid/content/Context;Lorg/json/JSONObject;I)V

    goto/16 :goto_0

    .line 59
    :cond_4
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const v1, 0x7f130057

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_6

    .line 60
    invoke-static {}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->getInstance()Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;

    move-result-object p1

    invoke-virtual {p1, p2}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->getDataList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    .line 61
    invoke-static {p1, p3}, Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil;->getObjectForPosition(Ljava/util/List;I)Lorg/json/JSONObject;

    move-result-object p1

    if-nez p1, :cond_5

    return-void

    .line 62
    :cond_5
    new-instance p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;

    invoke-direct {p2, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;-><init>(Lorg/json/JSONObject;)V

    .line 63
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 64
    invoke-interface {p1, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 65
    invoke-static {p0, p1}, Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil;->showAllPlaylistToAdd(Landroid/content/Context;Ljava/util/List;)V

    goto :goto_0

    .line 66
    :cond_6
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const v1, 0x7f13004d

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_7

    .line 67
    invoke-static {}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->getInstance()Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;

    move-result-object p1

    invoke-virtual {p1, p0, p2, p3}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->addToCustomSongList(Landroid/content/Context;Lorg/json/JSONObject;I)V

    goto :goto_0

    .line 68
    :cond_7
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const v1, 0x7f130045

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_8

    .line 69
    invoke-static {}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->getInstance()Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;

    move-result-object p1

    invoke-virtual {p1, p0, p2, p3}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->addAllSongMethod(Landroid/content/Context;Lorg/json/JSONObject;I)V

    goto :goto_0

    .line 70
    :cond_8
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const v1, 0x7f130631

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_9

    .line 71
    invoke-static {}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->getInstance()Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;

    move-result-object p1

    invoke-virtual {p1, p0, p2, p3}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->showOnlineSongInfo(Landroid/content/Context;Lorg/json/JSONObject;I)V

    goto :goto_0

    .line 72
    :cond_9
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const v1, 0x7f130047

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_a

    .line 73
    invoke-static {}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->getInstance()Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;

    move-result-object p1

    invoke-virtual {p1, p0, p2, p3}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->addSongToCollection(Landroid/content/Context;Lorg/json/JSONObject;I)V

    :cond_a
    :goto_0
    return-void
.end method

.method private static optionPlaylistMenuUtilsHandled(Landroid/content/Context;Ljava/lang/String;Ljava/util/List;I)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/online/df/PlaylistInfo$MusicListItem;",
            ">;I)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const v1, 0x7f130227

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    new-instance p1, Ljava/io/File;

    .line 19
    .line 20
    invoke-static {p0}, Lcom/auraudio/music/dingfang/OnlineDownLoadSong;->getDownloadPath(Landroid/content/Context;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-direct {p1, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p1}, Ljava/io/File;->exists()Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-nez v0, :cond_0

    .line 32
    .line 33
    const p1, 0x7f130224

    .line 34
    .line 35
    .line 36
    invoke-static {p0, p1}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-static {p0, p1}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    return-void

    .line 44
    :cond_0
    invoke-interface {p2, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    check-cast v0, Lcom/auraudio/music/online/df/PlaylistInfo$MusicListItem;

    .line 49
    .line 50
    new-instance v1, Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil$1;

    .line 51
    .line 52
    invoke-direct {v1, p0, p2, p3}, Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil$1;-><init>(Landroid/content/Context;Ljava/util/List;I)V

    .line 53
    .line 54
    .line 55
    invoke-static {p1, v0, p3, v1}, Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil;->checkFreeSpaceForPlaylistAudio(Ljava/io/File;Lcom/auraudio/music/online/df/PlaylistInfo$MusicListItem;ILcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;)V

    .line 56
    .line 57
    .line 58
    goto/16 :goto_0

    .line 59
    .line 60
    :cond_1
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    const v1, 0x7f130047

    .line 65
    .line 66
    .line 67
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    move-result v0

    .line 75
    if-eqz v0, :cond_2

    .line 76
    .line 77
    invoke-static {}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->getInstance()Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    invoke-interface {p2, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object p2

    .line 85
    check-cast p2, Lcom/auraudio/music/online/df/PlaylistInfo$MusicListItem;

    .line 86
    .line 87
    invoke-virtual {p1, p0, p2}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->addPlaylistToCollection(Landroid/content/Context;Lcom/auraudio/music/online/df/PlaylistInfo$MusicListItem;)V

    .line 88
    .line 89
    .line 90
    goto/16 :goto_0

    .line 91
    .line 92
    :cond_2
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    const v1, 0x7f130631

    .line 97
    .line 98
    .line 99
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    move-result v0

    .line 107
    if-eqz v0, :cond_3

    .line 108
    .line 109
    invoke-static {}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->getInstance()Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;

    .line 110
    .line 111
    .line 112
    move-result-object p1

    .line 113
    invoke-interface {p2, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object p2

    .line 117
    check-cast p2, Lcom/auraudio/music/online/df/PlaylistInfo$MusicListItem;

    .line 118
    .line 119
    invoke-virtual {p1, p0, p2}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->showOnlineSongInfo(Landroid/content/Context;Lcom/auraudio/music/online/df/PlaylistInfo$MusicListItem;)V

    .line 120
    .line 121
    .line 122
    goto :goto_0

    .line 123
    :cond_3
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 124
    .line 125
    .line 126
    move-result-object v0

    .line 127
    const v1, 0x7f130057

    .line 128
    .line 129
    .line 130
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v0

    .line 134
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 135
    .line 136
    .line 137
    move-result v0

    .line 138
    if-eqz v0, :cond_4

    .line 139
    .line 140
    invoke-interface {p2, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    move-result-object p1

    .line 144
    check-cast p1, Lcom/auraudio/music/online/df/PlaylistInfo$MusicListItem;

    .line 145
    .line 146
    invoke-static {p0, p1}, Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil;->addToPlaylist(Landroid/content/Context;Lcom/auraudio/music/online/df/PlaylistInfo$MusicListItem;)V

    .line 147
    .line 148
    .line 149
    goto :goto_0

    .line 150
    :cond_4
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 151
    .line 152
    .line 153
    move-result-object v0

    .line 154
    const v1, 0x7f13004d

    .line 155
    .line 156
    .line 157
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object v0

    .line 161
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 162
    .line 163
    .line 164
    move-result v0

    .line 165
    if-eqz v0, :cond_5

    .line 166
    .line 167
    invoke-static {}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->getInstance()Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;

    .line 168
    .line 169
    .line 170
    move-result-object p1

    .line 171
    invoke-interface {p2, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 172
    .line 173
    .line 174
    move-result-object p2

    .line 175
    check-cast p2, Lcom/auraudio/music/online/df/PlaylistInfo$MusicListItem;

    .line 176
    .line 177
    invoke-virtual {p1, p0, p2}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->addPlaylistToCustomSongList(Landroid/content/Context;Lcom/auraudio/music/online/df/PlaylistInfo$MusicListItem;)V

    .line 178
    .line 179
    .line 180
    goto :goto_0

    .line 181
    :cond_5
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 182
    .line 183
    .line 184
    move-result-object v0

    .line 185
    const v1, 0x7f13060b

    .line 186
    .line 187
    .line 188
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    move-result-object v0

    .line 192
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 193
    .line 194
    .line 195
    move-result p1

    .line 196
    if-eqz p1, :cond_6

    .line 197
    .line 198
    invoke-interface {p2, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 199
    .line 200
    .line 201
    move-result-object p1

    .line 202
    check-cast p1, Lcom/auraudio/music/online/df/PlaylistInfo$MusicListItem;

    .line 203
    .line 204
    invoke-static {p0, p1}, Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil;->startPlaylistAlbumActivity(Landroid/content/Context;Lcom/auraudio/music/online/df/PlaylistInfo$MusicListItem;)V

    .line 205
    .line 206
    .line 207
    :cond_6
    :goto_0
    return-void
.end method

.method private static removeCustomSongList(Landroid/content/Context;Lcom/auraudio/music/dingfang/CustomPlaylistInfo;)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p1}, Lcom/auraudio/music/dingfang/CustomPlaylistInfo;->playlistId()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/user/UserManager;->deleteSongSheet(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/user/Call;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    new-instance v0, Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil$3;

    .line 14
    .line 15
    invoke-direct {v0, p0}, Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil$3;-><init>(Landroid/content/Context;)V

    .line 16
    .line 17
    .line 18
    invoke-interface {p1, v0}, Lcom/auraudio/music/smartplayer/user/Call;->call(Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method private static showAllPlaylistToAdd(Landroid/content/Context;Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/AudioOptionTool;->getInstance()Lcom/auraudio/music/tools/AudioOptionTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil$6;

    .line 6
    .line 7
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil$6;-><init>(Landroid/content/Context;Ljava/util/List;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, p0, v1}, Lcom/auraudio/music/tools/AudioOptionTool;->showPlaylistContentDialog(Landroid/content/Context;Lcom/auraudio/music/tools/AudioOptionTool$ToDoAdd;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method private static showKeyboard(Landroid/widget/EditText;)V
    .locals 2

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    invoke-virtual {p0, v0}, Landroid/view/View;->setFocusable(Z)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, v0}, Landroid/view/View;->setFocusableInTouchMode(Z)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Landroid/view/View;->requestFocus()Z

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    const-string v1, "input_method"

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    check-cast v0, Landroid/view/inputmethod/InputMethodManager;

    .line 24
    .line 25
    const/4 v1, 0x0

    .line 26
    invoke-virtual {v0, p0, v1}, Landroid/view/inputmethod/InputMethodManager;->showSoftInput(Landroid/view/View;I)Z

    .line 27
    .line 28
    .line 29
    :cond_0
    return-void
.end method

.method public static showOptionMenu(Landroid/content/Context;ILorg/json/JSONObject;I)V
    .locals 3

    .line 1
    sget-object v0, Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil;->dialog:LP6/A;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    new-instance v0, LP6/A;

    .line 13
    .line 14
    const v1, 0x7f14016a

    .line 15
    .line 16
    .line 17
    const/16 v2, 0x62

    .line 18
    .line 19
    invoke-direct {v0, p0, v1, v2}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 20
    .line 21
    .line 22
    sput-object v0, Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil;->dialog:LP6/A;

    .line 23
    .line 24
    const/4 v1, 0x1

    .line 25
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 26
    .line 27
    .line 28
    sget-object v0, Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil;->dialog:LP6/A;

    .line 29
    .line 30
    const v2, 0x7f0d00e5

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0, v2}, LP6/A;->m(I)V

    .line 34
    .line 35
    .line 36
    sget-object v0, Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil;->dialog:LP6/A;

    .line 37
    .line 38
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 39
    .line 40
    .line 41
    sget-object v0, Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil;->dialog:LP6/A;

    .line 42
    .line 43
    invoke-static {p0, v0, p1, p2, p3}, Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil;->initDialogContentUI(Landroid/content/Context;LP6/A;ILorg/json/JSONObject;I)V

    .line 44
    .line 45
    .line 46
    sget-object p0, Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil;->dialog:LP6/A;

    .line 47
    .line 48
    invoke-virtual {p0}, LP6/A;->show()V

    .line 49
    .line 50
    .line 51
    return-void
.end method

.method public static showOptionMenuForCustomPlaylist(Landroid/content/Context;Lcom/auraudio/music/dingfang/CustomPlaylistInfo;)V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/BatchModeTool;->getInstance()Lcom/auraudio/music/tools/BatchModeTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/tools/BatchModeTool;->getBatchModeState()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    new-instance v0, LP6/A;

    .line 13
    .line 14
    const v1, 0x7f14016a

    .line 15
    .line 16
    .line 17
    const/16 v2, 0x62

    .line 18
    .line 19
    invoke-direct {v0, p0, v1, v2}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 20
    .line 21
    .line 22
    const/4 v1, 0x1

    .line 23
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 24
    .line 25
    .line 26
    const v2, 0x7f0d00e5

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, v2}, LP6/A;->m(I)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 33
    .line 34
    .line 35
    const/4 v1, 0x3

    .line 36
    invoke-static {p0, v0, v1, p1}, Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil;->initDialogContentUI(Landroid/content/Context;LP6/A;ILcom/auraudio/music/dingfang/CustomPlaylistInfo;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0}, LP6/A;->show()V

    .line 40
    .line 41
    .line 42
    return-void
.end method

.method public static showOptionMenuForCustomTrackList(Landroid/content/Context;ILjava/util/List;ILjava/lang/String;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "I",
            "Ljava/util/List<",
            "Lorg/json/JSONObject;",
            ">;I",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/BatchModeTool;->getInstance()Lcom/auraudio/music/tools/BatchModeTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/tools/BatchModeTool;->getBatchModeState()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    new-instance v0, LP6/A;

    .line 13
    .line 14
    const v1, 0x7f14016a

    .line 15
    .line 16
    .line 17
    const/16 v2, 0x62

    .line 18
    .line 19
    invoke-direct {v0, p0, v1, v2}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 20
    .line 21
    .line 22
    const/4 v1, 0x1

    .line 23
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 24
    .line 25
    .line 26
    const v2, 0x7f0d00e5

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, v2}, LP6/A;->m(I)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 33
    .line 34
    .line 35
    move-object v1, p0

    .line 36
    move-object v2, v0

    .line 37
    move v3, p1

    .line 38
    move-object v4, p2

    .line 39
    move v5, p3

    .line 40
    move-object v6, p4

    .line 41
    invoke-static/range {v1 .. v6}, Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil;->initDialogContentUI(Landroid/content/Context;LP6/A;ILjava/util/List;ILjava/lang/String;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0}, LP6/A;->show()V

    .line 45
    .line 46
    .line 47
    return-void
.end method

.method public static showOptionMenuForOnlineAlbumInfo(Landroid/content/Context;Lorg/json/JSONObject;I)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-static {p0, v0, p1, p2}, Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil;->showOptionMenu(Landroid/content/Context;ILorg/json/JSONObject;I)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public static showOptionMenuForPlaylistInfo(Landroid/content/Context;Ljava/util/List;I)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/online/df/PlaylistInfo$MusicListItem;",
            ">;I)V"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/BatchModeTool;->getInstance()Lcom/auraudio/music/tools/BatchModeTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/tools/BatchModeTool;->getBatchModeState()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    new-instance v0, LP6/A;

    .line 13
    .line 14
    const v1, 0x7f14016a

    .line 15
    .line 16
    .line 17
    const/16 v2, 0x62

    .line 18
    .line 19
    invoke-direct {v0, p0, v1, v2}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 20
    .line 21
    .line 22
    const/4 v1, 0x1

    .line 23
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 24
    .line 25
    .line 26
    const v2, 0x7f0d00e5

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, v2}, LP6/A;->m(I)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 33
    .line 34
    .line 35
    const/4 v1, 0x6

    .line 36
    invoke-static {p0, v0, v1, p1, p2}, Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil;->initPlaylistDialogContentUI(Landroid/content/Context;LP6/A;ILjava/util/List;I)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0}, LP6/A;->show()V

    .line 40
    .line 41
    .line 42
    return-void
.end method

.method public static showOptionMenuForSearchAudio(Landroid/content/Context;Ljava/util/List;I)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/util/List<",
            "Lorg/json/JSONObject;",
            ">;I)V"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/BatchModeTool;->getInstance()Lcom/auraudio/music/tools/BatchModeTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/tools/BatchModeTool;->getBatchModeState()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    new-instance v0, LP6/A;

    .line 13
    .line 14
    const v1, 0x7f14016a

    .line 15
    .line 16
    .line 17
    const/16 v2, 0x62

    .line 18
    .line 19
    invoke-direct {v0, p0, v1, v2}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 20
    .line 21
    .line 22
    const/4 v1, 0x1

    .line 23
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 24
    .line 25
    .line 26
    const v2, 0x7f0d00e5

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, v2}, LP6/A;->m(I)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 33
    .line 34
    .line 35
    const/4 v1, 0x2

    .line 36
    :try_start_0
    invoke-static {p0, v0, v1, p1, p2}, Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil;->initDialogContentUI(Landroid/content/Context;LP6/A;ILjava/util/List;I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0}, LP6/A;->show()V

    .line 40
    .line 41
    .line 42
    return-void

    .line 43
    :catchall_0
    move-exception p0

    .line 44
    invoke-static {p0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 45
    .line 46
    .line 47
    return-void
.end method

.method public static showUpdatePlaylistDialog(Landroid/content/Context;Lcom/auraudio/music/dingfang/CustomPlaylistInfo;)V
    .locals 3

    .line 1
    new-instance v0, LP6/A;

    .line 2
    .line 3
    const v1, 0x7f140154

    .line 4
    .line 5
    .line 6
    const/16 v2, 0x60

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
    const v1, 0x7f0d00c9

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, v1}, LP6/A;->o(I)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0}, LP6/A;->s()Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    const v2, 0x7f0a02bf

    .line 26
    .line 27
    .line 28
    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    check-cast v1, Landroid/widget/EditText;

    .line 33
    .line 34
    invoke-static {p0, v0, v1, p1}, Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil;->initContentUI(Landroid/content/Context;LP6/A;Landroid/widget/EditText;Lcom/auraudio/music/dingfang/CustomPlaylistInfo;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    const/4 p1, 0x5

    .line 42
    invoke-virtual {p0, p1}, Landroid/view/Window;->setSoftInputMode(I)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0}, LP6/A;->show()V

    .line 46
    .line 47
    .line 48
    new-instance p0, Landroid/os/Handler;

    .line 49
    .line 50
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    invoke-direct {p0, p1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 55
    .line 56
    .line 57
    new-instance p1, Lcom/auraudio/music/dingfang/d;

    .line 58
    .line 59
    invoke-direct {p1, v1}, Lcom/auraudio/music/dingfang/d;-><init>(Landroid/widget/EditText;)V

    .line 60
    .line 61
    .line 62
    const-wide/16 v0, 0x1f4

    .line 63
    .line 64
    invoke-virtual {p0, p1, v0, v1}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 65
    .line 66
    .line 67
    return-void
.end method

.method private static startOnlineAlbumInfoActivity(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCustomAudioInfo;)V
    .locals 4

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    const-class v1, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Ljava/lang/StringBuilder;

    .line 9
    .line 10
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 11
    .line 12
    .line 13
    iget-wide v2, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCustomAudioInfo;->albumId:J

    .line 14
    .line 15
    invoke-virtual {v1, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    const-string p1, ""

    .line 19
    .line 20
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    const-string v1, "contentid"

    .line 28
    .line 29
    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method private static startOnlineSearchAlbumActivity(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingSearchAudioInfo;)V
    .locals 4

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    const-class v1, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Ljava/lang/StringBuilder;

    .line 9
    .line 10
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 11
    .line 12
    .line 13
    iget-wide v2, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingSearchAudioInfo;->albumid:J

    .line 14
    .line 15
    invoke-virtual {v1, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    const-string p1, ""

    .line 19
    .line 20
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    const-string v1, "contentid"

    .line 28
    .line 29
    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method private static startPlaylistAlbumActivity(Landroid/content/Context;Lcom/auraudio/music/online/df/PlaylistInfo$MusicListItem;)V
    .locals 4

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    const-class v1, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Ljava/lang/StringBuilder;

    .line 9
    .line 10
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p1}, Lcom/auraudio/music/online/df/PlaylistInfo$MusicListItem;->albumid()J

    .line 14
    .line 15
    .line 16
    move-result-wide v2

    .line 17
    invoke-virtual {v1, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    const-string p1, ""

    .line 21
    .line 22
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    const-string v1, "contentid"

    .line 30
    .line 31
    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method public static stringFilterInCreatePlaylist(Ljava/lang/String;)Ljava/lang/String;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/util/regex/PatternSyntaxException;
        }
    .end annotation

    .line 1
    const-string v0, "[`~!$%^&*()+=|{}\':;\',\\[\\].<>/?~\uff01#\uffe5%\u2026\u2026&*\uff08\uff09\u2014\u2014+|{}\u3010\u3011\u2018\uff1b\uff1a\u201d\u201c\u2019\u3002\uff0c\u3001\uff1f]"

    .line 2
    .line 3
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    const-string v0, ""

    .line 12
    .line 13
    invoke-virtual {p0, v0}, Ljava/util/regex/Matcher;->replaceAll(Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method private static updateCustomSongList(Landroid/content/Context;Lcom/auraudio/music/dingfang/CustomPlaylistInfo;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil;->showUpdatePlaylistDialog(Landroid/content/Context;Lcom/auraudio/music/dingfang/CustomPlaylistInfo;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method
