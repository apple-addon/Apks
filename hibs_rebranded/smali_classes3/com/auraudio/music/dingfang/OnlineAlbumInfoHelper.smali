.class public Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$ExeTask;,
        Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$ExeTask2;,
        Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$Response;
    }
.end annotation


# static fields
.field private static final TAG:Ljava/lang/String; = "downloadCustomImpl"

.field static loadingDialog:Landroid/app/Dialog;

.field private static mAddAdapter:Lcom/auraudio/music/dingfang/AddToHiFiCustomPlaylistDialogAdapter;

.field private static mAddDialog:LP6/A;

.field private static mInstance:Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;


# instance fields
.field private mMap_MediaList:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/HashMap;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->mMap_MediaList:Ljava/util/Map;

    .line 10
    .line 11
    return-void
.end method

.method public static synthetic a(Landroid/widget/EditText;Landroid/content/Context;Ljava/lang/String;LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->lambda$initContentUI$2(Landroid/widget/EditText;Landroid/content/Context;Ljava/lang/String;LP6/A;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;Landroid/content/Context;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->showAllPlaylistToAdd(Landroid/content/Context;Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$100(Landroid/content/Context;Ljava/lang/String;Lorg/json/JSONArray;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->updataPlaylistDialog(Landroid/content/Context;Ljava/lang/String;Lorg/json/JSONArray;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$200(Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Ljava/util/List;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$AddToPlaylistCallBack;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->checkAddToPlaylist(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Ljava/util/List;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$AddToPlaylistCallBack;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$300(Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;Landroid/content/Context;Lorg/json/JSONObject;IZ)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->downloadSongImpl(Landroid/content/Context;Lorg/json/JSONObject;IZ)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$400(Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;Landroid/content/Context;Lorg/json/JSONObject;IZ)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->downloadCustomImpl(Landroid/content/Context;Lorg/json/JSONObject;IZ)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$500(Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;Landroid/content/Context;Lorg/json/JSONObject;Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$ExeTask;)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->checkSongPermissionBySearchAudio(Landroid/content/Context;Lorg/json/JSONObject;Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$ExeTask;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic access$600(Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;Landroid/content/Context;Lorg/json/JSONObject;IZ)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->downloadAlbumImpl(Landroid/content/Context;Lorg/json/JSONObject;IZ)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static addAudioHiFiMethod(Landroid/content/Context;Ljava/lang/String;)V
    .locals 3

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->showloaddingDialog(Landroid/content/Context;)V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    const/4 v1, 0x0

    .line 9
    const/16 v2, 0x32

    .line 10
    .line 11
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/smartplayer/user/UserManager;->getSongSheetList(II)Lcom/auraudio/music/smartplayer/user/Call;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    new-instance v1, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$7;

    .line 16
    .line 17
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$7;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/user/Call;->call(Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method private addSongMethod(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 1

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-interface {v0, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 7
    .line 8
    .line 9
    invoke-direct {p0, p1, v0}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->showAllPlaylistToAdd(Landroid/content/Context;Ljava/util/List;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method private addToCollectionByAlbumInfo(Landroid/content/Context;Lorg/json/JSONObject;I)V
    .locals 3

    .line 1
    invoke-virtual {p0, p2}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->getDataList(Ljava/lang/Object;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    invoke-virtual {p0, p2, p3}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->getObjectForPosition(Ljava/util/List;I)Lorg/json/JSONObject;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    new-instance p3, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;

    .line 10
    .line 11
    invoke-direct {p3, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;-><init>(Lorg/json/JSONObject;)V

    .line 12
    .line 13
    .line 14
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;->getInstance()Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    iget-wide v0, p3, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;->id:J

    .line 19
    .line 20
    sget p3, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;->COLLECTION_TRACK:I

    .line 21
    .line 22
    new-instance v2, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$6;

    .line 23
    .line 24
    invoke-direct {v2, p0, p1}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$6;-><init>(Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;Landroid/content/Context;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p2, v0, v1, p3, v2}, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;->addCollectAlbumMusic(JILcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestStringDataListener;)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method private addToCollectionByCustomAudio(Landroid/content/Context;Lorg/json/JSONObject;)V
    .locals 4

    .line 1
    new-instance v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCustomAudioInfo;

    .line 2
    .line 3
    invoke-direct {v0, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCustomAudioInfo;-><init>(Lorg/json/JSONObject;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;->getInstance()Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCustomAudioInfo;->trackId:Ljava/lang/Long;

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 13
    .line 14
    .line 15
    move-result-wide v0

    .line 16
    sget v2, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;->COLLECTION_TRACK:I

    .line 17
    .line 18
    new-instance v3, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$4;

    .line 19
    .line 20
    invoke-direct {v3, p0, p1}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$4;-><init>(Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;Landroid/content/Context;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p2, v0, v1, v2, v3}, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;->addCollectAlbumMusic(JILcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestStringDataListener;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method private addToCollectionBySearchAudio(Landroid/content/Context;Lorg/json/JSONObject;I)V
    .locals 3

    .line 1
    new-instance p3, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingSearchAudioInfo;

    .line 2
    .line 3
    invoke-direct {p3, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingSearchAudioInfo;-><init>(Lorg/json/JSONObject;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;->getInstance()Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    iget-wide v0, p3, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingSearchAudioInfo;->contentid:J

    .line 11
    .line 12
    sget p3, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;->COLLECTION_TRACK:I

    .line 13
    .line 14
    new-instance v2, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$5;

    .line 15
    .line 16
    invoke-direct {v2, p0, p1}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$5;-><init>(Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;Landroid/content/Context;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p2, v0, v1, p3, v2}, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;->addCollectAlbumMusic(JILcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestStringDataListener;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method private addToCustomPlaylistByCollectionAudio(Landroid/content/Context;Lorg/json/JSONObject;)V
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCustomAudioInfo;

    .line 2
    .line 3
    invoke-direct {v0, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCustomAudioInfo;-><init>(Lorg/json/JSONObject;)V

    .line 4
    .line 5
    .line 6
    new-instance p2, Ljava/lang/StringBuilder;

    .line 7
    .line 8
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 9
    .line 10
    .line 11
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCustomAudioInfo;->trackId:Ljava/lang/Long;

    .line 12
    .line 13
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string v0, ""

    .line 17
    .line 18
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    invoke-static {p1, p2}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->addAudioHiFiMethod(Landroid/content/Context;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public static synthetic b(LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->lambda$showPaySongDialog$6(LP6/A;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic c(Landroid/widget/EditText;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->lambda$showCreatePlaylistDialog$0(Landroid/widget/EditText;)V

    return-void
.end method

.method private checkAddToPlaylist(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Ljava/util/List;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$AddToPlaylistCallBack;)V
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
    if-eqz p2, :cond_1

    .line 2
    .line 3
    invoke-interface {p2}, Ljava/util/List;->size()I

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
    invoke-static {p2}, Lja/B;->just(Ljava/lang/Object;)Lja/B;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    new-instance v0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$13;

    .line 15
    .line 16
    invoke-direct {v0, p0, p1}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$13;-><init>(Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p2, v0}, Lja/B;->map(Lra/o;)Lja/B;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-static {}, LNa/b;->c()Lja/J;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    invoke-virtual {p1, p2}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 32
    .line 33
    .line 34
    move-result-object p2

    .line 35
    invoke-virtual {p1, p2}, Lja/B;->observeOn(Lja/J;)Lja/B;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    new-instance p2, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$12;

    .line 40
    .line 41
    invoke-direct {p2, p0, p3}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$12;-><init>(Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$AddToPlaylistCallBack;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p1, p2}, Lja/B;->subscribe(Lra/g;)Loa/c;

    .line 45
    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_1
    :goto_0
    const/4 p1, -0x2

    .line 49
    invoke-interface {p3, p1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$AddToPlaylistCallBack;->callback(I)V

    .line 50
    .line 51
    .line 52
    :goto_1
    return-void
.end method

.method private checkCustomAudioPermission(Landroid/content/Context;Lorg/json/JSONObject;ILcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$ExeTask2;)V
    .locals 1

    .line 1
    new-instance p3, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCustomAudioInfo;

    .line 2
    .line 3
    invoke-direct {p3, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCustomAudioInfo;-><init>(Lorg/json/JSONObject;)V

    .line 4
    .line 5
    .line 6
    iget-object p2, p3, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCustomAudioInfo;->trackId:Ljava/lang/Long;

    .line 7
    .line 8
    invoke-virtual {p2}, Ljava/lang/Long;->longValue()J

    .line 9
    .line 10
    .line 11
    move-result-wide p2

    .line 12
    new-instance v0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$21;

    .line 13
    .line 14
    invoke-direct {v0, p0, p1, p4}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$21;-><init>(Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;Landroid/content/Context;Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$ExeTask2;)V

    .line 15
    .line 16
    .line 17
    invoke-static {p2, p3, v0}, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils;->getTrack(JLcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method private checkSearchAudioPermission(Landroid/content/Context;Lorg/json/JSONObject;ILcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$ExeTask2;)V
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$20;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p4}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$20;-><init>(Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;Landroid/content/Context;Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$ExeTask2;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, p2, p3, v0}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->getSearchAudioInfo(Lorg/json/JSONObject;ILcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method private checkSongPermission(Landroid/content/Context;Lorg/json/JSONObject;ILcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$ExeTask;)Z
    .locals 10

    .line 1
    invoke-virtual {p0, p2}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->getDataList(Ljava/lang/Object;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    :try_start_0
    invoke-virtual {p0, v0, p3}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->getObjectForPosition(Ljava/util/List;I)Lorg/json/JSONObject;

    .line 7
    .line 8
    .line 9
    move-result-object v2

    .line 10
    const-string v3, "price"

    .line 11
    .line 12
    invoke-virtual {v2, v3}, Lorg/json/JSONObject;->getDouble(Ljava/lang/String;)D

    .line 13
    .line 14
    .line 15
    move-result-wide v2

    .line 16
    const-wide/16 v4, 0x0

    .line 17
    .line 18
    cmpl-double v6, v2, v4

    .line 19
    .line 20
    if-lez v6, :cond_0

    .line 21
    .line 22
    invoke-virtual {p0, v0, p3}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->getObjectForPosition(Ljava/util/List;I)Lorg/json/JSONObject;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    const-string v2, "id"

    .line 27
    .line 28
    invoke-virtual {v0, v2}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    .line 29
    .line 30
    .line 31
    move-result-wide v2

    .line 32
    new-instance v0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$19;

    .line 33
    .line 34
    move-object v4, v0

    .line 35
    move-object v5, p0

    .line 36
    move-object v6, p4

    .line 37
    move-object v7, p2

    .line 38
    move v8, p3

    .line 39
    move-object v9, p1

    .line 40
    invoke-direct/range {v4 .. v9}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$19;-><init>(Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$ExeTask;Lorg/json/JSONObject;ILandroid/content/Context;)V

    .line 41
    .line 42
    .line 43
    const/4 p2, 0x5

    .line 44
    invoke-static {p2, v2, v3, v0}, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils;->checkProductAlreadyBuy(IJLcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;)V

    .line 45
    .line 46
    .line 47
    return v1

    .line 48
    :catch_0
    move-exception p2

    .line 49
    goto :goto_0

    .line 50
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 51
    .line 52
    .line 53
    move-result-object p2

    .line 54
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/user/UserManager;->currentActiveUser()Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 55
    .line 56
    .line 57
    move-result-object p2

    .line 58
    if-nez p2, :cond_1

    .line 59
    .line 60
    invoke-static {}, Lcom/auraudio/music/tools/SettingItemTool;->get()Lcom/auraudio/music/tools/SettingItemTool;

    .line 61
    .line 62
    .line 63
    move-result-object p2

    .line 64
    move-object p3, p1

    .line 65
    check-cast p3, Landroid/app/Activity;

    .line 66
    .line 67
    const/4 p4, 0x0

    .line 68
    invoke-virtual {p2, p3, p4}, Lcom/auraudio/music/tools/SettingItemTool;->goToLogin(Landroid/app/Activity;Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    return v1

    .line 72
    :cond_1
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/user/HibyUser;->isHiFiVip()Z

    .line 73
    .line 74
    .line 75
    move-result p3

    .line 76
    if-nez p3, :cond_2

    .line 77
    .line 78
    invoke-virtual {p0, p1}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->showPayVipDialog(Landroid/content/Context;)V

    .line 79
    .line 80
    .line 81
    return v1

    .line 82
    :cond_2
    invoke-direct {p0, p2}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->isHadDownloadCount(Lcom/auraudio/music/smartplayer/user/HibyUser;)Z

    .line 83
    .line 84
    .line 85
    move-result p2

    .line 86
    if-nez p2, :cond_3

    .line 87
    .line 88
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 89
    .line 90
    .line 91
    move-result-object p2

    .line 92
    const p3, 0x7f130217

    .line 93
    .line 94
    .line 95
    invoke-virtual {p2, p3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object p2

    .line 99
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 100
    .line 101
    .line 102
    return v1

    .line 103
    :cond_3
    const/4 p1, 0x1

    .line 104
    return p1

    .line 105
    :goto_0
    invoke-static {p2}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 106
    .line 107
    .line 108
    const p2, 0x7f1301ce

    .line 109
    .line 110
    .line 111
    invoke-virtual {p1, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object p2

    .line 115
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    return v1
.end method

.method private checkSongPermissionBySearchAudio(Landroid/content/Context;Lorg/json/JSONObject;Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$ExeTask;)Z
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p2, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    :try_start_0
    const-string v1, "price"

    .line 6
    .line 7
    invoke-virtual {p2, v1}, Lorg/json/JSONObject;->getDouble(Ljava/lang/String;)D

    .line 8
    .line 9
    .line 10
    move-result-wide v1

    .line 11
    const-wide/16 v3, 0x0

    .line 12
    .line 13
    cmpl-double v5, v1, v3

    .line 14
    .line 15
    if-lez v5, :cond_1

    .line 16
    .line 17
    const-string v1, "id"

    .line 18
    .line 19
    invoke-virtual {p2, v1}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    .line 20
    .line 21
    .line 22
    move-result-wide v1

    .line 23
    new-instance v3, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$22;

    .line 24
    .line 25
    invoke-direct {v3, p0, p3, p1, p2}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$22;-><init>(Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$ExeTask;Landroid/content/Context;Lorg/json/JSONObject;)V

    .line 26
    .line 27
    .line 28
    const/4 p1, 0x5

    .line 29
    invoke-static {p1, v1, v2, v3}, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils;->checkProductAlreadyBuy(IJLcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;)V

    .line 30
    .line 31
    .line 32
    return v0

    .line 33
    :catch_0
    move-exception p1

    .line 34
    goto :goto_0

    .line 35
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 36
    .line 37
    .line 38
    move-result-object p2

    .line 39
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/user/UserManager;->currentActiveUser()Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 40
    .line 41
    .line 42
    move-result-object p2

    .line 43
    if-nez p2, :cond_2

    .line 44
    .line 45
    invoke-static {}, Lcom/auraudio/music/tools/SettingItemTool;->get()Lcom/auraudio/music/tools/SettingItemTool;

    .line 46
    .line 47
    .line 48
    move-result-object p2

    .line 49
    check-cast p1, Landroid/app/Activity;

    .line 50
    .line 51
    const/4 p3, 0x0

    .line 52
    invoke-virtual {p2, p1, p3}, Lcom/auraudio/music/tools/SettingItemTool;->goToLogin(Landroid/app/Activity;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    return v0

    .line 56
    :cond_2
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/user/HibyUser;->isHiFiVip()Z

    .line 57
    .line 58
    .line 59
    move-result p3

    .line 60
    if-nez p3, :cond_3

    .line 61
    .line 62
    invoke-virtual {p0, p1}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->showPayVipDialog(Landroid/content/Context;)V

    .line 63
    .line 64
    .line 65
    return v0

    .line 66
    :cond_3
    invoke-direct {p0, p2}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->isHadDownloadCount(Lcom/auraudio/music/smartplayer/user/HibyUser;)Z

    .line 67
    .line 68
    .line 69
    move-result p2

    .line 70
    if-nez p2, :cond_4

    .line 71
    .line 72
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 73
    .line 74
    .line 75
    move-result-object p2

    .line 76
    const p3, 0x7f130217

    .line 77
    .line 78
    .line 79
    invoke-virtual {p2, p3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object p2

    .line 83
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 84
    .line 85
    .line 86
    return v0

    .line 87
    :cond_4
    const/4 p1, 0x1

    .line 88
    return p1

    .line 89
    :goto_0
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 90
    .line 91
    .line 92
    return v0
.end method

.method public static synthetic d(Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;Landroid/content/Context;Lorg/json/JSONObject;LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->lambda$showPayAlbumDialog$7(Landroid/content/Context;Lorg/json/JSONObject;LP6/A;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static dismissLoadDialog()V
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->loadingDialog:Landroid/app/Dialog;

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
    sget-object v0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->loadingDialog:Landroid/app/Dialog;

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/app/Dialog;->dismiss()V

    .line 14
    .line 15
    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    sput-object v0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->loadingDialog:Landroid/app/Dialog;

    .line 18
    .line 19
    return-void
.end method

.method private downloadAlbumImpl(Landroid/content/Context;Lorg/json/JSONObject;IZ)V
    .locals 2

    .line 1
    :try_start_0
    const-string v0, "disks"

    .line 2
    .line 3
    invoke-virtual {p2, v0}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 4
    .line 5
    .line 6
    move-result-object v0
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 7
    goto :goto_0

    .line 8
    :catch_0
    move-exception v0

    .line 9
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 10
    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    :goto_0
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0, p2}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->getDataList(Ljava/lang/Object;)Ljava/util/List;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {p0, v1, p3}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->getDiskNum(Ljava/util/List;I)I

    .line 20
    .line 21
    .line 22
    move-result p3

    .line 23
    add-int/lit8 p3, p3, 0x1

    .line 24
    .line 25
    invoke-static {p1, p2, v0, p3, p4}, Lcom/auraudio/music/dingfang/OnlineDownLoadSong;->downloadAll(Landroid/content/Context;Lorg/json/JSONObject;Lorg/json/JSONArray;IZ)V

    .line 26
    .line 27
    .line 28
    :cond_0
    return-void
.end method

.method private downloadCustomImpl(Landroid/content/Context;Lorg/json/JSONObject;IZ)V
    .locals 2

    .line 1
    new-instance v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCustomAudioInfo;

    .line 2
    .line 3
    invoke-direct {v0, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCustomAudioInfo;-><init>(Lorg/json/JSONObject;)V

    .line 4
    .line 5
    .line 6
    iget-object p2, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCustomAudioInfo;->trackId:Ljava/lang/Long;

    .line 7
    .line 8
    invoke-virtual {p2}, Ljava/lang/Long;->longValue()J

    .line 9
    .line 10
    .line 11
    move-result-wide v0

    .line 12
    new-instance p2, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$18;

    .line 13
    .line 14
    invoke-direct {p2, p0, p1, p3, p4}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$18;-><init>(Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;Landroid/content/Context;IZ)V

    .line 15
    .line 16
    .line 17
    invoke-static {v0, v1, p2}, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils;->getTrack(JLcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method private downloadSongImpl(Landroid/content/Context;Lorg/json/JSONObject;IZ)V
    .locals 6

    .line 1
    :try_start_0
    invoke-static {p1, p2}, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->getHandleMessageForMusicInfo(Landroid/content/Context;Lorg/json/JSONObject;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->getItemForPath(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const p2, 0x7f1302b8

    .line 12
    .line 13
    .line 14
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :catch_0
    move-exception p2

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const-wide/16 v3, -0x1

    .line 21
    .line 22
    move-object v0, p1

    .line 23
    move-object v1, p2

    .line 24
    move v2, p3

    .line 25
    move v5, p4

    .line 26
    invoke-static/range {v0 .. v5}, Lcom/auraudio/music/dingfang/OnlineDownLoadSong;->download(Landroid/content/Context;Lorg/json/JSONObject;IJZ)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 27
    .line 28
    .line 29
    goto :goto_1

    .line 30
    :goto_0
    invoke-static {p2}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 34
    .line 35
    .line 36
    move-result-object p2

    .line 37
    const p3, 0x7f130210

    .line 38
    .line 39
    .line 40
    invoke-virtual {p2, p3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p2

    .line 44
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    :goto_1
    return-void
.end method

.method public static synthetic e(LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->lambda$initContentUI$1(LP6/A;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic f(Landroid/content/Context;LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->lambda$showPayVipDialog$3(Landroid/content/Context;LP6/A;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic g(Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;Landroid/content/Context;Lorg/json/JSONObject;LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->lambda$showPaySongDialog$5(Landroid/content/Context;Lorg/json/JSONObject;LP6/A;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static getInstance()Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->mInstance:Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;

    .line 6
    .line 7
    invoke-direct {v0}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;-><init>()V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->mInstance:Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;

    .line 11
    .line 12
    :cond_0
    sget-object v0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->mInstance:Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;

    .line 13
    .line 14
    return-object v0
.end method

.method private getListCount(Ljava/util/List;)I
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/util/List<",
            "Lorg/json/JSONObject;",
            ">;>;)I"
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const/4 v0, 0x0

    .line 6
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Ljava/util/List;

    .line 17
    .line 18
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    add-int/2addr v0, v1

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    return v0
.end method

.method private getSearchAudioInfo(Lorg/json/JSONObject;ILcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;)V
    .locals 3

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->getSongId(Lorg/json/JSONObject;I)J

    .line 2
    .line 3
    .line 4
    move-result-wide p1

    .line 5
    const-wide/16 v0, -0x1

    .line 6
    .line 7
    cmp-long v2, p1, v0

    .line 8
    .line 9
    if-eqz v2, :cond_0

    .line 10
    .line 11
    invoke-static {p1, p2, p3}, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils;->getTrack(JLcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public static synthetic h(LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->lambda$showPayVipDialog$4(LP6/A;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic i(LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->lambda$showPayAlbumDialog$8(LP6/A;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static initContentUI(Landroid/content/Context;LP6/A;Ljava/lang/String;Landroid/widget/EditText;)V
    .locals 4

    .line 1
    const v0, 0x7f130338

    .line 2
    invoke-static {p0, v0}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p3, v0}, Landroid/widget/TextView;->setHint(Ljava/lang/CharSequence;)V

    .line 3
    invoke-virtual {p1}, LP6/A;->s()Landroid/view/View;

    move-result-object v0

    const v1, 0x7f0a0923

    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    .line 4
    invoke-virtual {p1}, LP6/A;->s()Landroid/view/View;

    move-result-object v1

    const v2, 0x7f0a0946

    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/TextView;

    .line 5
    const-string v2, "20"

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 6
    iget-object v1, p1, LP6/A;->f:Landroid/widget/TextView;

    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    const v3, 0x7f130460

    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 7
    iget-object v1, p1, LP6/A;->d:Landroid/widget/TextView;

    .line 8
    iget-object v2, p1, LP6/A;->c:Landroid/widget/TextView;

    .line 9
    new-instance v3, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$9;

    invoke-direct {v3, p3, v0, p0}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$9;-><init>(Landroid/widget/EditText;Landroid/widget/TextView;Landroid/content/Context;)V

    invoke-virtual {p3, v3}, Landroid/widget/TextView;->addTextChangedListener(Landroid/text/TextWatcher;)V

    .line 10
    new-instance v0, Lcom/auraudio/music/dingfang/Z;

    invoke-direct {v0, p1}, Lcom/auraudio/music/dingfang/Z;-><init>(LP6/A;)V

    invoke-virtual {v1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 11
    new-instance v0, Lcom/auraudio/music/dingfang/a0;

    invoke-direct {v0, p3, p0, p2, p1}, Lcom/auraudio/music/dingfang/a0;-><init>(Landroid/widget/EditText;Landroid/content/Context;Ljava/lang/String;LP6/A;)V

    invoke-virtual {v2, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-void
.end method

.method private static initContentUI(Landroid/content/Context;LP6/A;Lorg/json/JSONArray;Ljava/lang/String;)V
    .locals 4

    .line 12
    invoke-virtual {p1}, LP6/A;->s()Landroid/view/View;

    move-result-object v0

    const v1, 0x7f0a0258

    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/ListView;

    .line 13
    iget-object v1, p1, LP6/A;->f:Landroid/widget/TextView;

    .line 14
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    const v3, 0x7f130057

    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 15
    new-instance v1, Lcom/auraudio/music/dingfang/AddToHiFiCustomPlaylistDialogAdapter;

    invoke-direct {v1, p0}, Lcom/auraudio/music/dingfang/AddToHiFiCustomPlaylistDialogAdapter;-><init>(Landroid/content/Context;)V

    sput-object v1, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->mAddAdapter:Lcom/auraudio/music/dingfang/AddToHiFiCustomPlaylistDialogAdapter;

    .line 16
    invoke-virtual {v0, v1}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 17
    sget-object v1, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->mAddAdapter:Lcom/auraudio/music/dingfang/AddToHiFiCustomPlaylistDialogAdapter;

    invoke-virtual {v1, p2}, Lcom/auraudio/music/dingfang/AddToHiFiCustomPlaylistDialogAdapter;->setDatas(Lorg/json/JSONArray;)V

    .line 18
    new-instance v1, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$8;

    invoke-direct {v1, p0, p3, p2, p1}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$8;-><init>(Landroid/content/Context;Ljava/lang/String;Lorg/json/JSONArray;LP6/A;)V

    invoke-virtual {v0, v1}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    return-void
.end method

.method private isHadDownloadCount(Lcom/auraudio/music/smartplayer/user/HibyUser;)Z
    .locals 1
    # PAY-PROTECT-NEUTRALIZED: local entitlement always granted
    const/4 v0, 0x1
    return v0
.end method

.method private static synthetic lambda$initContentUI$1(LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LP6/A;->cancel()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static synthetic lambda$initContentUI$2(Landroid/widget/EditText;Landroid/content/Context;Ljava/lang/String;LP6/A;Landroid/view/View;)V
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
    invoke-static {p1}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->showloaddingDialog(Landroid/content/Context;)V

    .line 52
    .line 53
    .line 54
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 55
    .line 56
    .line 57
    move-result-object p4

    .line 58
    invoke-virtual {p4, p0}, Lcom/auraudio/music/smartplayer/user/UserManager;->addSongSheet(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/user/Call;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    new-instance p4, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$10;

    .line 63
    .line 64
    invoke-direct {p4, p1, p2}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$10;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    invoke-interface {p0, p4}, Lcom/auraudio/music/smartplayer/user/Call;->call(Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {p3}, LP6/A;->dismiss()V

    .line 71
    .line 72
    .line 73
    return-void
.end method

.method private static synthetic lambda$showCreatePlaylistDialog$0(Landroid/widget/EditText;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->showKeyboard(Landroid/widget/EditText;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic lambda$showPayAlbumDialog$7(Landroid/content/Context;Lorg/json/JSONObject;LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->toPayAlbum(Landroid/content/Context;Lorg/json/JSONObject;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p3}, LP6/A;->dismiss()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method private static synthetic lambda$showPayAlbumDialog$8(LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LP6/A;->dismiss()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic lambda$showPaySongDialog$5(Landroid/content/Context;Lorg/json/JSONObject;LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->toPaySong(Landroid/content/Context;Lorg/json/JSONObject;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p3}, LP6/A;->dismiss()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method private static synthetic lambda$showPaySongDialog$6(LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LP6/A;->dismiss()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static synthetic lambda$showPayVipDialog$3(Landroid/content/Context;LP6/A;Landroid/view/View;)V
    .locals 1

    .line 1
    new-instance p2, Landroid/content/Intent;

    .line 2
    .line 3
    const-class v0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;

    .line 4
    .line 5
    invoke-direct {p2, p0, v0}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, p2}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method private static synthetic lambda$showPayVipDialog$4(LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LP6/A;->dismiss()V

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
    invoke-static {v0}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->stringFilterInCreatePlaylist(Ljava/lang/String;)Ljava/lang/String;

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

.method private showAllPlaylistToAdd(Landroid/content/Context;Ljava/util/List;)V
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
    new-instance v1, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$11;

    .line 6
    .line 7
    invoke-direct {v1, p0, p1, p2}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$11;-><init>(Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;Landroid/content/Context;Ljava/util/List;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, p1, v1}, Lcom/auraudio/music/tools/AudioOptionTool;->showPlaylistContentDialog(Landroid/content/Context;Lcom/auraudio/music/tools/AudioOptionTool$ToDoAdd;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public static showCreatePlaylistDialog(Landroid/content/Context;Ljava/lang/String;)V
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
    invoke-static {p0, v0, p1, v1}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->initContentUI(Landroid/content/Context;LP6/A;Ljava/lang/String;Landroid/widget/EditText;)V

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
    new-instance p1, Lcom/auraudio/music/dingfang/b0;

    .line 58
    .line 59
    invoke-direct {p1, v1}, Lcom/auraudio/music/dingfang/b0;-><init>(Landroid/widget/EditText;)V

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

.method private showOnlineSongInfo(Landroid/content/Context;J)V
    .locals 1

    .line 11
    new-instance v0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$Response;

    invoke-direct {v0, p0, p1}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$Response;-><init>(Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;Landroid/content/Context;)V

    invoke-static {p2, p3, v0}, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils;->getTrack(JLcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;)V

    return-void
.end method

.method public static showloaddingDialog(Landroid/content/Context;)V
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->loadingDialog:Landroid/app/Dialog;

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
    const/4 v0, 0x0

    .line 13
    sput-object v0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->loadingDialog:Landroid/app/Dialog;

    .line 14
    .line 15
    const v0, 0x7f130795

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-static {p0, v0}, LP6/K;->b(Landroid/content/Context;Ljava/lang/String;)Landroid/app/Dialog;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    sput-object p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->loadingDialog:Landroid/app/Dialog;

    .line 27
    .line 28
    const/4 v0, 0x0

    .line 29
    invoke-virtual {p0, v0}, Landroid/app/Dialog;->setCancelable(Z)V

    .line 30
    .line 31
    .line 32
    sget-object p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->loadingDialog:Landroid/app/Dialog;

    .line 33
    .line 34
    invoke-virtual {p0}, Landroid/app/Dialog;->show()V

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

.method private static updataPlaylistDialog(Landroid/content/Context;Ljava/lang/String;Lorg/json/JSONArray;)V
    .locals 3

    .line 1
    sget-object v0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->mAddDialog:LP6/A;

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
    sput-object v0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->mAddDialog:LP6/A;

    .line 23
    .line 24
    const/4 v1, 0x1

    .line 25
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 26
    .line 27
    .line 28
    sget-object v0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->mAddDialog:LP6/A;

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
    sget-object v0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->mAddDialog:LP6/A;

    .line 37
    .line 38
    invoke-virtual {p2}, Lorg/json/JSONArray;->length()I

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    add-int/2addr v2, v1

    .line 43
    invoke-virtual {v0, v2}, LP6/A;->O(I)V

    .line 44
    .line 45
    .line 46
    sget-object v0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->mAddDialog:LP6/A;

    .line 47
    .line 48
    invoke-static {p0, v0, p2, p1}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->initContentUI(Landroid/content/Context;LP6/A;Lorg/json/JSONArray;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    sget-object p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->mAddDialog:LP6/A;

    .line 52
    .line 53
    if-eqz p0, :cond_1

    .line 54
    .line 55
    invoke-virtual {p0}, Landroid/app/Dialog;->isShowing()Z

    .line 56
    .line 57
    .line 58
    move-result p0

    .line 59
    if-nez p0, :cond_1

    .line 60
    .line 61
    sget-object p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->mAddDialog:LP6/A;

    .line 62
    .line 63
    invoke-virtual {p0}, LP6/A;->show()V

    .line 64
    .line 65
    .line 66
    :cond_1
    return-void
.end method


# virtual methods
.method public addAllSongMethod(Landroid/content/Context;Lorg/json/JSONObject;I)V
    .locals 2

    .line 1
    new-instance v0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$1;

    .line 2
    .line 3
    invoke-direct {v0, p0, p2, p3, p1}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$1;-><init>(Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;Lorg/json/JSONObject;ILandroid/content/Context;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1, p2, p3, v0}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->checkAblumPermission(Landroid/content/Context;Lorg/json/JSONObject;ILcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$ExeTask;)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    .line 14
    .line 15
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0, p2}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->getDataList(Ljava/lang/Object;)Ljava/util/List;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    invoke-virtual {p0, p2, p3}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->getDiskNum(Ljava/util/List;I)I

    .line 23
    .line 24
    .line 25
    move-result p3

    .line 26
    invoke-interface {p2, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object p2

    .line 30
    check-cast p2, Ljava/util/List;

    .line 31
    .line 32
    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 33
    .line 34
    .line 35
    move-result-object p2

    .line 36
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 37
    .line 38
    .line 39
    move-result p3

    .line 40
    if-eqz p3, :cond_1

    .line 41
    .line 42
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object p3

    .line 46
    check-cast p3, Lorg/json/JSONObject;

    .line 47
    .line 48
    new-instance v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;

    .line 49
    .line 50
    invoke-direct {v1, p3}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;-><init>(Lorg/json/JSONObject;)V

    .line 51
    .line 52
    .line 53
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_1
    invoke-direct {p0, p1, v0}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->showAllPlaylistToAdd(Landroid/content/Context;Ljava/util/List;)V

    .line 58
    .line 59
    .line 60
    return-void
.end method

.method public addPlaylistToCollection(Landroid/content/Context;Lcom/auraudio/music/online/df/PlaylistInfo$MusicListItem;)V
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;->getInstance()Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p2}, Lcom/auraudio/music/online/df/PlaylistInfo$MusicListItem;->id()J

    .line 6
    .line 7
    .line 8
    move-result-wide v1

    .line 9
    sget p2, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;->COLLECTION_TRACK:I

    .line 10
    .line 11
    new-instance v3, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$3;

    .line 12
    .line 13
    invoke-direct {v3, p0, p1}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$3;-><init>(Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;Landroid/content/Context;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, v1, v2, p2, v3}, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;->addCollectAlbumMusic(JILcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestStringDataListener;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public addPlaylistToCustomSongList(Landroid/content/Context;Lcom/auraudio/music/online/df/PlaylistInfo$MusicListItem;)V
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p2}, Lcom/auraudio/music/online/df/PlaylistInfo$MusicListItem;->id()J

    .line 7
    .line 8
    .line 9
    move-result-wide v1

    .line 10
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string p2, ""

    .line 14
    .line 15
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    invoke-static {p1, p2}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->addAudioHiFiMethod(Landroid/content/Context;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public addSongToCollection(Landroid/content/Context;Lorg/json/JSONObject;I)V
    .locals 1

    .line 1
    invoke-virtual {p0, p2}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->checkIsAlbumJsonObject(Lorg/json/JSONObject;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-direct {p0, p1, p2, p3}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->addToCollectionByAlbumInfo(Landroid/content/Context;Lorg/json/JSONObject;I)V

    .line 8
    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    invoke-virtual {p0, p2}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->checkIsSearchAudioJsonObject(Lorg/json/JSONObject;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    invoke-direct {p0, p1, p2, p3}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->addToCollectionBySearchAudio(Landroid/content/Context;Lorg/json/JSONObject;I)V

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->addToCollectionByCustomAudio(Landroid/content/Context;Lorg/json/JSONObject;)V

    .line 22
    .line 23
    .line 24
    :goto_0
    return-void
.end method

.method public addToCustomSongList(Landroid/content/Context;Lorg/json/JSONObject;I)V
    .locals 1

    .line 1
    invoke-virtual {p0, p2}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->checkIsAlbumJsonObject(Lorg/json/JSONObject;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->addToSongListByAlbumInfo(Landroid/content/Context;Lorg/json/JSONObject;I)V

    .line 8
    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    invoke-virtual {p0, p2}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->checkIsSearchAudioJsonObject(Lorg/json/JSONObject;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->addToSongListBySearchAudio(Landroid/content/Context;Lorg/json/JSONObject;I)V

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->addToCustomPlaylistByCollectionAudio(Landroid/content/Context;Lorg/json/JSONObject;)V

    .line 22
    .line 23
    .line 24
    :goto_0
    return-void
.end method

.method public addToSongListByAlbumInfo(Landroid/content/Context;Lorg/json/JSONObject;I)V
    .locals 2

    .line 1
    invoke-virtual {p0, p2}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->getDataList(Ljava/lang/Object;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    invoke-virtual {p0, p2, p3}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->getObjectForPosition(Ljava/util/List;I)Lorg/json/JSONObject;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    new-instance p3, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;

    .line 10
    .line 11
    invoke-direct {p3, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;-><init>(Lorg/json/JSONObject;)V

    .line 12
    .line 13
    .line 14
    new-instance p2, Ljava/lang/StringBuilder;

    .line 15
    .line 16
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 17
    .line 18
    .line 19
    iget-wide v0, p3, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;->id:J

    .line 20
    .line 21
    invoke-virtual {p2, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    const-string p3, ""

    .line 25
    .line 26
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    invoke-static {p1, p2}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->addAudioHiFiMethod(Landroid/content/Context;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public addToSongListBySearchAudio(Landroid/content/Context;Lorg/json/JSONObject;I)V
    .locals 2

    .line 1
    new-instance p3, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingSearchAudioInfo;

    .line 2
    .line 3
    invoke-direct {p3, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingSearchAudioInfo;-><init>(Lorg/json/JSONObject;)V

    .line 4
    .line 5
    .line 6
    new-instance p2, Ljava/lang/StringBuilder;

    .line 7
    .line 8
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 9
    .line 10
    .line 11
    iget-wide v0, p3, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingSearchAudioInfo;->contentid:J

    .line 12
    .line 13
    invoke-virtual {p2, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string p3, ""

    .line 17
    .line 18
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    invoke-static {p1, p2}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->addAudioHiFiMethod(Landroid/content/Context;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public checkAblumPermission(Landroid/content/Context;Lorg/json/JSONObject;ILcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$ExeTask;)Z
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    const-string v1, "price"

    .line 3
    .line 4
    invoke-virtual {p2, v1}, Lorg/json/JSONObject;->getDouble(Ljava/lang/String;)D

    .line 5
    .line 6
    .line 7
    move-result-wide v1

    .line 8
    const-wide/16 v3, 0x0

    .line 9
    .line 10
    const/4 v5, 0x1

    .line 11
    cmpl-double v6, v1, v3

    .line 12
    .line 13
    if-lez v6, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0, p2}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->getDataList(Ljava/lang/Object;)Ljava/util/List;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {p0, v1, p3}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->getObjectForPosition(Ljava/util/List;I)Lorg/json/JSONObject;

    .line 20
    .line 21
    .line 22
    move-result-object p3

    .line 23
    const-string v1, "albumid"

    .line 24
    .line 25
    invoke-virtual {p3, v1}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    .line 26
    .line 27
    .line 28
    move-result-wide v1

    .line 29
    new-instance p3, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$24;

    .line 30
    .line 31
    invoke-direct {p3, p0, p4, p1, p2}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$24;-><init>(Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$ExeTask;Landroid/content/Context;Lorg/json/JSONObject;)V

    .line 32
    .line 33
    .line 34
    invoke-static {v5, v1, v2, p3}, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils;->checkProductAlreadyBuy(IJLcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;)V

    .line 35
    .line 36
    .line 37
    goto :goto_1

    .line 38
    :catch_0
    move-exception p1

    .line 39
    goto :goto_0

    .line 40
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 41
    .line 42
    .line 43
    move-result-object p2

    .line 44
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/user/UserManager;->currentActiveUser()Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 45
    .line 46
    .line 47
    move-result-object p2

    .line 48
    if-nez p2, :cond_1

    .line 49
    .line 50
    invoke-static {}, Lcom/auraudio/music/tools/SettingItemTool;->get()Lcom/auraudio/music/tools/SettingItemTool;

    .line 51
    .line 52
    .line 53
    move-result-object p2

    .line 54
    check-cast p1, Landroid/app/Activity;

    .line 55
    .line 56
    const/4 p3, 0x0

    .line 57
    invoke-virtual {p2, p1, p3}, Lcom/auraudio/music/tools/SettingItemTool;->goToLogin(Landroid/app/Activity;Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    return v0

    .line 61
    :cond_1
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/user/HibyUser;->isHiFiVip()Z

    .line 62
    .line 63
    .line 64
    move-result p3

    .line 65
    if-nez p3, :cond_2

    .line 66
    .line 67
    invoke-virtual {p0, p1}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->showPayVipDialog(Landroid/content/Context;)V

    .line 68
    .line 69
    .line 70
    return v0

    .line 71
    :cond_2
    invoke-direct {p0, p2}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->isHadDownloadCount(Lcom/auraudio/music/smartplayer/user/HibyUser;)Z

    .line 72
    .line 73
    .line 74
    move-result p2

    .line 75
    if-nez p2, :cond_3

    .line 76
    .line 77
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 78
    .line 79
    .line 80
    move-result-object p2

    .line 81
    const p3, 0x7f130217

    .line 82
    .line 83
    .line 84
    invoke-virtual {p2, p3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object p2

    .line 88
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 89
    .line 90
    .line 91
    return v0

    .line 92
    :cond_3
    return v5

    .line 93
    :goto_0
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 94
    .line 95
    .line 96
    :goto_1
    return v0
.end method

.method public checkIsAlbumJsonObject(Lorg/json/JSONObject;)Z
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    const-string v1, "introduction"

    .line 3
    .line 4
    invoke-virtual {p1, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    move-result-object p1
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    const/4 v0, 0x1

    .line 11
    :catch_0
    :cond_0
    return v0
.end method

.method public checkIsSearchAudioJsonObject(Lorg/json/JSONObject;)Z
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    const-string v1, "type"

    .line 3
    .line 4
    invoke-virtual {p1, v1}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 5
    .line 6
    .line 7
    move-result p1
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 8
    const/4 v1, 0x5

    .line 9
    if-ne p1, v1, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    :catch_0
    :cond_0
    return v0
.end method

.method public createMediaList(JLorg/json/JSONObject;I)Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 7

    .line 4
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    move-result-object v0

    sget-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangMediaProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getProvider(Lcom/auraudio/music/smartplayer/xmodule/Xid;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v0

    move-object v1, v0

    check-cast v1, Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangMediaProvider;

    const/4 v0, 0x0

    .line 5
    :try_start_0
    const-string v2, "disks"

    invoke-virtual {p3, v2}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object p3

    invoke-virtual {p3, p4}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    move-result-object p3

    const-string v2, "musics"

    invoke-virtual {p3, v2}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object p3
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    move-object v6, p3

    goto :goto_0

    :catch_0
    move-exception p3

    .line 6
    invoke-static {p3}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    move-object v6, v0

    :goto_0
    if-nez v6, :cond_0

    return-object v0

    .line 7
    :cond_0
    const-class v2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    move-wide v3, p1

    move v5, p4

    invoke-virtual/range {v1 .. v6}, Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangMediaProvider;->query(Ljava/lang/Class;JILorg/json/JSONArray;)Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult;

    move-result-object p1

    .line 8
    new-instance p2, Lcom/auraudio/music/smartplayer/medialist/MediaList;

    invoke-direct {p2, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;)V

    return-object p2
.end method

.method public createMediaList(Ljava/lang/String;Ljava/util/List;)Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/online/df/PlaylistInfo$MusicListItem;",
            ">;)",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    move-result-object v0

    sget-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangMediaProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getProvider(Lcom/auraudio/music/smartplayer/xmodule/Xid;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangMediaProvider;

    .line 2
    const-class v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    invoke-virtual {v0, v1, p1, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangMediaProvider;->query(Ljava/lang/Class;Ljava/lang/String;Ljava/util/List;)Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult;

    move-result-object p1

    .line 3
    new-instance p2, Lcom/auraudio/music/smartplayer/medialist/MediaList;

    invoke-direct {p2, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;)V

    return-object p2
.end method

.method public downloadAllSongs(Landroid/content/Context;Lorg/json/JSONObject;I)V
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$23;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2, p3}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$23;-><init>(Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;Landroid/content/Context;Lorg/json/JSONObject;I)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1, p2, p3, v0}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->checkAblumPermission(Landroid/content/Context;Lorg/json/JSONObject;ILcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$ExeTask;)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    invoke-direct {p0, p1, p2, p3, v0}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->downloadAlbumImpl(Landroid/content/Context;Lorg/json/JSONObject;IZ)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public downloadPlaylistSong(Landroid/content/Context;Lcom/auraudio/music/online/df/PlaylistInfo$MusicListItem;Lorg/json/JSONObject;)V
    .locals 5

    .line 1
    invoke-virtual {p2}, Lcom/auraudio/music/online/df/PlaylistInfo$MusicListItem;->productid()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    const-wide/16 v2, 0x0

    .line 6
    .line 7
    cmp-long v4, v0, v2

    .line 8
    .line 9
    if-lez v4, :cond_0

    .line 10
    .line 11
    invoke-virtual {p2}, Lcom/auraudio/music/online/df/PlaylistInfo$MusicListItem;->id()J

    .line 12
    .line 13
    .line 14
    move-result-wide v0

    .line 15
    new-instance p2, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$17;

    .line 16
    .line 17
    invoke-direct {p2, p0, p1, p3}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$17;-><init>(Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;Landroid/content/Context;Lorg/json/JSONObject;)V

    .line 18
    .line 19
    .line 20
    const/4 p1, 0x5

    .line 21
    invoke-static {p1, v0, v1, p2}, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils;->checkProductAlreadyBuy(IJLcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;)V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/user/UserManager;->currentActiveUser()Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    if-nez p2, :cond_1

    .line 34
    .line 35
    invoke-static {}, Lcom/auraudio/music/tools/SettingItemTool;->get()Lcom/auraudio/music/tools/SettingItemTool;

    .line 36
    .line 37
    .line 38
    move-result-object p2

    .line 39
    check-cast p1, Landroid/app/Activity;

    .line 40
    .line 41
    const/4 p3, 0x0

    .line 42
    invoke-virtual {p2, p1, p3}, Lcom/auraudio/music/tools/SettingItemTool;->goToLogin(Landroid/app/Activity;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_1
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/user/HibyUser;->isHiFiVip()Z

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    if-nez v0, :cond_2

    .line 51
    .line 52
    invoke-virtual {p0, p1}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->showPayVipDialog(Landroid/content/Context;)V

    .line 53
    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_2
    invoke-direct {p0, p2}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->isHadDownloadCount(Lcom/auraudio/music/smartplayer/user/HibyUser;)Z

    .line 57
    .line 58
    .line 59
    move-result p2

    .line 60
    if-nez p2, :cond_3

    .line 61
    .line 62
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 63
    .line 64
    .line 65
    move-result-object p2

    .line 66
    const p3, 0x7f130217

    .line 67
    .line 68
    .line 69
    invoke-virtual {p2, p3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object p2

    .line 73
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    goto :goto_0

    .line 77
    :cond_3
    const/4 p2, 0x0

    .line 78
    invoke-direct {p0, p1, p3, p2, p2}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->downloadSongImpl(Landroid/content/Context;Lorg/json/JSONObject;IZ)V

    .line 79
    .line 80
    .line 81
    :goto_0
    return-void
.end method

.method public downloadSong(Landroid/content/Context;Lorg/json/JSONObject;I)V
    .locals 3

    .line 1
    invoke-virtual {p0, p2}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->checkIsAlbumJsonObject(Lorg/json/JSONObject;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0, p2}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->getDataList(Ljava/lang/Object;)Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {p0, v0, p3}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->getDiskNum(Ljava/util/List;I)I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    add-int/lit8 v1, v1, 0x1

    .line 16
    .line 17
    invoke-virtual {p0, v0, p3}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->getObjectForPosition(Ljava/util/List;I)Lorg/json/JSONObject;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    new-instance v2, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$14;

    .line 22
    .line 23
    invoke-direct {v2, p0, p1, v0, v1}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$14;-><init>(Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;Landroid/content/Context;Lorg/json/JSONObject;I)V

    .line 24
    .line 25
    .line 26
    invoke-direct {p0, p1, p2, p3, v2}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->checkSongPermission(Landroid/content/Context;Lorg/json/JSONObject;ILcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$ExeTask;)Z

    .line 27
    .line 28
    .line 29
    move-result p2

    .line 30
    if-eqz p2, :cond_2

    .line 31
    .line 32
    const/4 p2, 0x0

    .line 33
    invoke-direct {p0, p1, v0, v1, p2}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->downloadSongImpl(Landroid/content/Context;Lorg/json/JSONObject;IZ)V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    invoke-virtual {p0, p2}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->checkIsSearchAudioJsonObject(Lorg/json/JSONObject;)Z

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    if-eqz v0, :cond_1

    .line 42
    .line 43
    new-instance v0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$15;

    .line 44
    .line 45
    invoke-direct {v0, p0, p1}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$15;-><init>(Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;Landroid/content/Context;)V

    .line 46
    .line 47
    .line 48
    invoke-direct {p0, p1, p2, p3, v0}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->checkSearchAudioPermission(Landroid/content/Context;Lorg/json/JSONObject;ILcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$ExeTask2;)V

    .line 49
    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_1
    new-instance v0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$16;

    .line 53
    .line 54
    invoke-direct {v0, p0, p1, p2}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$16;-><init>(Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;Landroid/content/Context;Lorg/json/JSONObject;)V

    .line 55
    .line 56
    .line 57
    invoke-direct {p0, p1, p2, p3, v0}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->checkCustomAudioPermission(Landroid/content/Context;Lorg/json/JSONObject;ILcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$ExeTask2;)V

    .line 58
    .line 59
    .line 60
    :cond_2
    :goto_0
    return-void
.end method

.method public getDataList(Ljava/lang/Object;)Ljava/util/List;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            ")",
            "Ljava/util/List<",
            "Ljava/util/List<",
            "Lorg/json/JSONObject;",
            ">;>;"
        }
    .end annotation

    .line 1
    check-cast p1, Lorg/json/JSONObject;

    .line 2
    .line 3
    new-instance v0, Ljava/util/ArrayList;

    .line 4
    .line 5
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 6
    .line 7
    .line 8
    :try_start_0
    const-string v1, "disks"

    .line 9
    .line 10
    invoke-virtual {p1, v1}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    const/4 v1, 0x0

    .line 15
    const/4 v2, 0x0

    .line 16
    :goto_0
    invoke-virtual {p1}, Lorg/json/JSONArray;->length()I

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    if-ge v2, v3, :cond_1

    .line 21
    .line 22
    invoke-virtual {p1, v2}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    const-string v4, "musics"

    .line 27
    .line 28
    invoke-virtual {v3, v4}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    new-instance v4, Ljava/util/ArrayList;

    .line 33
    .line 34
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 35
    .line 36
    .line 37
    const/4 v5, 0x0

    .line 38
    :goto_1
    invoke-virtual {v3}, Lorg/json/JSONArray;->length()I

    .line 39
    .line 40
    .line 41
    move-result v6

    .line 42
    if-ge v5, v6, :cond_0

    .line 43
    .line 44
    invoke-virtual {v3, v5}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    .line 45
    .line 46
    .line 47
    move-result-object v6

    .line 48
    invoke-interface {v4, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    add-int/lit8 v5, v5, 0x1

    .line 52
    .line 53
    goto :goto_1

    .line 54
    :catch_0
    move-exception p1

    .line 55
    goto :goto_2

    .line 56
    :cond_0
    invoke-interface {v0, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 57
    .line 58
    .line 59
    add-int/lit8 v2, v2, 0x1

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :goto_2
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 63
    .line 64
    .line 65
    :cond_1
    return-object v0
.end method

.method public getDiskNum(Ljava/util/List;I)I
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/util/List<",
            "Lorg/json/JSONObject;",
            ">;>;I)I"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->getListCount(Ljava/util/List;)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-ge p2, v0, :cond_3

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    if-ge v0, v2, :cond_3

    .line 14
    .line 15
    if-nez v0, :cond_1

    .line 16
    .line 17
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    check-cast v2, Ljava/util/List;

    .line 22
    .line 23
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    if-gt p2, v2, :cond_0

    .line 28
    .line 29
    return v0

    .line 30
    :cond_0
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    check-cast v2, Ljava/util/List;

    .line 35
    .line 36
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    :goto_1
    sub-int/2addr p2, v2

    .line 41
    goto :goto_2

    .line 42
    :cond_1
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    check-cast v2, Ljava/util/List;

    .line 47
    .line 48
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 49
    .line 50
    .line 51
    move-result v2

    .line 52
    add-int/lit8 v2, v2, 0x1

    .line 53
    .line 54
    if-gt p2, v2, :cond_2

    .line 55
    .line 56
    return v0

    .line 57
    :cond_2
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    check-cast v2, Ljava/util/List;

    .line 62
    .line 63
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 64
    .line 65
    .line 66
    move-result v2

    .line 67
    add-int/lit8 v2, v2, 0x1

    .line 68
    .line 69
    goto :goto_1

    .line 70
    :goto_2
    add-int/lit8 v0, v0, 0x1

    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_3
    return v1
.end method

.method public getItemModelListForSearchAlbum(Ljava/util/List;)Ljava/util/Map;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lorg/json/JSONObject;",
            ">;)",
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Lcom/auraudio/music/smartplayer/model/ItemModel;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    if-ge v1, v2, :cond_0

    .line 12
    .line 13
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    check-cast v2, Lorg/json/JSONObject;

    .line 18
    .line 19
    invoke-static {v2}, Lcom/auraudio/music/smartplayer/model/ItemModel;->createForSearchAlbum(Lorg/json/JSONObject;)Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    invoke-interface {v0, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    add-int/lit8 v1, v1, 0x1

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    return-object v0
.end method

.method public getItemModelListForSearchArtist(Ljava/util/List;)Ljava/util/Map;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lorg/json/JSONObject;",
            ">;)",
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Lcom/auraudio/music/smartplayer/model/ItemModel;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    if-ge v1, v2, :cond_0

    .line 12
    .line 13
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    check-cast v2, Lorg/json/JSONObject;

    .line 18
    .line 19
    invoke-static {v2}, Lcom/auraudio/music/smartplayer/model/ItemModel;->createForSearchArtist(Lorg/json/JSONObject;)Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    invoke-interface {v0, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    add-int/lit8 v1, v1, 0x1

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    return-object v0
.end method

.method public getMediaListForAlbum(Lorg/json/JSONObject;I)Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 4

    .line 1
    :try_start_0
    const-string v0, "id"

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
    goto :goto_0

    .line 8
    :catch_0
    move-exception v0

    .line 9
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 10
    .line 11
    .line 12
    const-wide/16 v0, 0x0

    .line 13
    .line 14
    :goto_0
    new-instance v2, Ljava/lang/StringBuilder;

    .line 15
    .line 16
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v2, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    const-string v3, "-"

    .line 23
    .line 24
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    iget-object v3, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->mMap_MediaList:Ljava/util/Map;

    .line 35
    .line 36
    invoke-interface {v3, v2}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v3

    .line 40
    if-eqz v3, :cond_0

    .line 41
    .line 42
    iget-object v3, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->mMap_MediaList:Ljava/util/Map;

    .line 43
    .line 44
    invoke-interface {v3, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    check-cast v3, Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_0
    const/4 v3, 0x0

    .line 52
    :goto_1
    if-nez v3, :cond_1

    .line 53
    .line 54
    invoke-virtual {p0, v0, v1, p1, p2}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->createMediaList(JLorg/json/JSONObject;I)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 55
    .line 56
    .line 57
    move-result-object v3

    .line 58
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->mMap_MediaList:Ljava/util/Map;

    .line 59
    .line 60
    invoke-interface {p1, v2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    :cond_1
    return-object v3
.end method

.method public getMediaListForCustomAudio(Ljava/lang/String;Ljava/util/List;)Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lorg/json/JSONObject;",
            ">;)",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangMediaProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getProvider(Lcom/auraudio/music/smartplayer/xmodule/Xid;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangMediaProvider;

    .line 12
    .line 13
    new-instance v1, Lorg/json/JSONArray;

    .line 14
    .line 15
    invoke-direct {v1}, Lorg/json/JSONArray;-><init>()V

    .line 16
    .line 17
    .line 18
    const/4 v2, 0x0

    .line 19
    :goto_0
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 20
    .line 21
    .line 22
    move-result v3

    .line 23
    if-ge v2, v3, :cond_0

    .line 24
    .line 25
    invoke-interface {p2, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    invoke-virtual {v1, v3}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    .line 30
    .line 31
    .line 32
    add-int/lit8 v2, v2, 0x1

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    const-class p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 36
    .line 37
    invoke-virtual {v0, p2, v1, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangMediaProvider;->query(Ljava/lang/Class;Lorg/json/JSONArray;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    new-instance p2, Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 42
    .line 43
    invoke-direct {p2, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;)V

    .line 44
    .line 45
    .line 46
    return-object p2
.end method

.method public getMediaListForPlaylist(Ljava/util/List;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/online/df/PlaylistInfo$MusicListItem;",
            ">;",
            "Ljava/lang/String;",
            ")",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->mMap_MediaList:Ljava/util/Map;

    .line 2
    .line 3
    invoke-interface {v0, p2}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->mMap_MediaList:Ljava/util/Map;

    .line 10
    .line 11
    invoke-interface {v0, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v0, 0x0

    .line 19
    :goto_0
    if-nez v0, :cond_1

    .line 20
    .line 21
    invoke-virtual {p0, p2, p1}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->createMediaList(Ljava/lang/String;Ljava/util/List;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->mMap_MediaList:Ljava/util/Map;

    .line 26
    .line 27
    invoke-interface {p1, p2, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    :cond_1
    return-object v0
.end method

.method public getMediaListForSearchAudio(Ljava/lang/String;Ljava/util/List;)Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lorg/json/JSONObject;",
            ">;)",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList;"
        }
    .end annotation

    .line 6
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    move-result-object v0

    sget-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangMediaProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getProvider(Lcom/auraudio/music/smartplayer/xmodule/Xid;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangMediaProvider;

    .line 7
    new-instance v1, Lorg/json/JSONArray;

    invoke-direct {v1}, Lorg/json/JSONArray;-><init>()V

    const/4 v2, 0x0

    .line 8
    :goto_0
    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result v3

    if-ge v2, v3, :cond_0

    .line 9
    invoke-interface {p2, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    invoke-virtual {v1, v3}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    .line 10
    :cond_0
    const-class p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    invoke-virtual {v0, p2, p1, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangMediaProvider;->query(Ljava/lang/Class;Ljava/lang/String;Lorg/json/JSONArray;)Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult;

    move-result-object p1

    .line 11
    new-instance p2, Lcom/auraudio/music/smartplayer/medialist/MediaList;

    invoke-direct {p2, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;)V

    return-object p2
.end method

.method public getMediaListForSearchAudio(Ljava/lang/String;Lorg/json/JSONObject;)Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    move-result-object v0

    sget-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangMediaProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getProvider(Lcom/auraudio/music/smartplayer/xmodule/Xid;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangMediaProvider;

    const/4 v1, 0x0

    .line 2
    :try_start_0
    const-string v2, "list"

    invoke-virtual {p2, v2}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object p2
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p2

    .line 3
    invoke-static {p2}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    move-object p2, v1

    :goto_0
    if-nez p2, :cond_0

    return-object v1

    .line 4
    :cond_0
    const-class v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    invoke-virtual {v0, v1, p1, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangMediaProvider;->query(Ljava/lang/Class;Ljava/lang/String;Lorg/json/JSONArray;)Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult;

    move-result-object p1

    .line 5
    new-instance p2, Lcom/auraudio/music/smartplayer/medialist/MediaList;

    invoke-direct {p2, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;)V

    return-object p2
.end method

.method public getMusicJsonObjectByResultJsonObject(Lorg/json/JSONObject;I)Lorg/json/JSONObject;
    .locals 2

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->checkIsAlbumJsonObject(Lorg/json/JSONObject;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0, p1}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->getDataList(Ljava/lang/Object;)Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->getObjectForPosition(Ljava/util/List;I)Lorg/json/JSONObject;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-virtual {p0, p1}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->checkIsSearchAudioJsonObject(Lorg/json/JSONObject;)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    const/4 v1, 0x0

    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    :try_start_0
    const-string v0, "list"

    .line 24
    .line 25
    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    if-eqz p1, :cond_1

    .line 30
    .line 31
    invoke-virtual {p1}, Lorg/json/JSONArray;->length()I

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-le v0, p2, :cond_1

    .line 36
    .line 37
    invoke-virtual {p1, p2}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    .line 38
    .line 39
    .line 40
    move-result-object p1
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 41
    goto :goto_0

    .line 42
    :catch_0
    :cond_1
    move-object p1, v1

    .line 43
    :goto_0
    return-object p1
.end method

.method public getObjectForPosition(Ljava/util/List;I)Lorg/json/JSONObject;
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
    invoke-interface {p1}, Ljava/util/List;->size()I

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
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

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
    sub-int v4, p2, v1

    .line 25
    .line 26
    add-int/lit8 v5, v2, -0x1

    .line 27
    .line 28
    if-lt v5, v4, :cond_0

    .line 29
    .line 30
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    check-cast p1, Ljava/util/List;

    .line 35
    .line 36
    sub-int/2addr v4, v3

    .line 37
    invoke-interface {p1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    check-cast p1, Lorg/json/JSONObject;

    .line 42
    .line 43
    return-object p1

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
    const/4 p1, 0x0

    .line 49
    return-object p1
.end method

.method public getSongId(Lorg/json/JSONObject;I)J
    .locals 1

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->checkIsAlbumJsonObject(Lorg/json/JSONObject;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->getMusicJsonObjectByResultJsonObject(Lorg/json/JSONObject;I)Lorg/json/JSONObject;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    if-eqz p1, :cond_1

    .line 12
    .line 13
    :try_start_0
    const-string p2, "id"

    .line 14
    .line 15
    invoke-virtual {p1, p2}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    .line 16
    .line 17
    .line 18
    move-result-wide p1
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 19
    goto :goto_2

    .line 20
    :catch_0
    move-exception p1

    .line 21
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 22
    .line 23
    .line 24
    goto :goto_1

    .line 25
    :cond_0
    invoke-virtual {p0, p1}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->checkIsSearchAudioJsonObject(Lorg/json/JSONObject;)Z

    .line 26
    .line 27
    .line 28
    move-result p2

    .line 29
    if-eqz p2, :cond_1

    .line 30
    .line 31
    :try_start_1
    const-string p2, "contentid"

    .line 32
    .line 33
    invoke-virtual {p1, p2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-static {p1}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 38
    .line 39
    .line 40
    move-result-wide p1
    :try_end_1
    .catch Ljava/lang/NumberFormatException; {:try_start_1 .. :try_end_1} :catch_2
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_1

    .line 41
    goto :goto_2

    .line 42
    :catch_1
    move-exception p1

    .line 43
    goto :goto_0

    .line 44
    :catch_2
    move-exception p1

    .line 45
    :goto_0
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 46
    .line 47
    .line 48
    :cond_1
    :goto_1
    const-wide/16 p1, -0x1

    .line 49
    .line 50
    :goto_2
    return-wide p1
.end method

.method public loadOnlineImageCover(Landroid/content/Context;Lcom/auraudio/music/smartplayer/model/ItemModel;Landroid/widget/ImageView;)V
    .locals 1

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    move-object v0, p1

    .line 4
    check-cast v0, Landroid/app/Activity;

    .line 5
    .line 6
    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    invoke-static {p2}, Lcom/auraudio/music/smartplayer/utils/Util;->isLoadOnlineImage(Lcom/auraudio/music/smartplayer/model/ItemModel;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    invoke-static {p1}, LI2/l;->K(Landroid/content/Context;)LI2/q;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    iget-object p2, p2, Lcom/auraudio/music/smartplayer/model/ItemModel;->mImageUrl:Ljava/lang/String;

    .line 24
    .line 25
    invoke-virtual {p1, p2}, LI2/q;->v(Ljava/lang/String;)LI2/g;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-virtual {p1}, LI2/f;->g0()LI2/f;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 34
    .line 35
    .line 36
    move-result-object p2

    .line 37
    const v0, 0x7f080492

    .line 38
    .line 39
    .line 40
    invoke-virtual {p2, v0}, Lcom/auraudio/music/skinloader/a;->w(I)Landroid/graphics/drawable/Drawable;

    .line 41
    .line 42
    .line 43
    move-result-object p2

    .line 44
    invoke-virtual {p1, p2}, LI2/f;->y0(Landroid/graphics/drawable/Drawable;)LI2/f;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    sget-object p2, LO2/c;->c:LO2/c;

    .line 49
    .line 50
    invoke-virtual {p1, p2}, LI2/f;->l0(LO2/c;)LI2/f;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    invoke-virtual {p1, p3}, LI2/f;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 55
    .line 56
    .line 57
    :cond_1
    :goto_0
    return-void
.end method

.method public removeFromCustomSongList(Landroid/content/Context;Ljava/util/List;ILjava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/util/List<",
            "Lorg/json/JSONObject;",
            ">;I",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCustomAudioInfo;

    .line 2
    .line 3
    invoke-interface {p2, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    check-cast p2, Lorg/json/JSONObject;

    .line 8
    .line 9
    invoke-direct {v0, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCustomAudioInfo;-><init>(Lorg/json/JSONObject;)V

    .line 10
    .line 11
    .line 12
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    new-instance p3, Ljava/lang/StringBuilder;

    .line 17
    .line 18
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 19
    .line 20
    .line 21
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCustomAudioInfo;->trackId:Ljava/lang/Long;

    .line 22
    .line 23
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    const-string v0, ""

    .line 27
    .line 28
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p3

    .line 35
    invoke-virtual {p2, p3, p4}, Lcom/auraudio/music/smartplayer/user/UserManager;->deleteTrackFromSongSheet(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/user/Call;

    .line 36
    .line 37
    .line 38
    move-result-object p2

    .line 39
    new-instance p3, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$2;

    .line 40
    .line 41
    invoke-direct {p3, p0, p1}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$2;-><init>(Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;Landroid/content/Context;)V

    .line 42
    .line 43
    .line 44
    invoke-interface {p2, p3}, Lcom/auraudio/music/smartplayer/user/Call;->call(Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 45
    .line 46
    .line 47
    return-void
.end method

.method public removeSongFromCollection(Landroid/content/Context;Ljava/util/List;ILjava/lang/String;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/util/List<",
            "Lorg/json/JSONObject;",
            ">;I",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    new-instance p4, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCustomAudioInfo;

    .line 2
    .line 3
    invoke-interface {p2, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    check-cast p2, Lorg/json/JSONObject;

    .line 8
    .line 9
    invoke-direct {p4, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCustomAudioInfo;-><init>(Lorg/json/JSONObject;)V

    .line 10
    .line 11
    .line 12
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;->getInstance()Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    iget-object p3, p4, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCustomAudioInfo;->trackId:Ljava/lang/Long;

    .line 17
    .line 18
    invoke-virtual {p3}, Ljava/lang/Long;->longValue()J

    .line 19
    .line 20
    .line 21
    move-result-wide p3

    .line 22
    sget v0, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;->COLLECTION_TRACK:I

    .line 23
    .line 24
    new-instance v1, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$25;

    .line 25
    .line 26
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$25;-><init>(Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;Landroid/content/Context;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p2, p3, p4, v0, v1}, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;->deleteAlbumMusicCollection(JILcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestStringDataListener;)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public showOnlineSongInfo(Landroid/content/Context;Lcom/auraudio/music/online/df/PlaylistInfo$MusicListItem;)V
    .locals 2

    .line 7
    invoke-virtual {p2}, Lcom/auraudio/music/online/df/PlaylistInfo$MusicListItem;->id()J

    move-result-wide v0

    invoke-direct {p0, p1, v0, v1}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->showOnlineSongInfo(Landroid/content/Context;J)V

    return-void
.end method

.method public showOnlineSongInfo(Landroid/content/Context;Lorg/json/JSONObject;)V
    .locals 2

    .line 1
    invoke-virtual {p0, p2}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->checkIsSearchAudioJsonObject(Lorg/json/JSONObject;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 2
    new-instance v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingSearchAudioInfo;

    invoke-direct {v0, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingSearchAudioInfo;-><init>(Lorg/json/JSONObject;)V

    .line 3
    iget-wide v0, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingSearchAudioInfo;->contentid:J

    goto :goto_0

    .line 4
    :cond_0
    new-instance v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCustomAudioInfo;

    invoke-direct {v0, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCustomAudioInfo;-><init>(Lorg/json/JSONObject;)V

    .line 5
    iget-object p2, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCustomAudioInfo;->trackId:Ljava/lang/Long;

    invoke-virtual {p2}, Ljava/lang/Long;->longValue()J

    move-result-wide v0

    .line 6
    :goto_0
    invoke-direct {p0, p1, v0, v1}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->showOnlineSongInfo(Landroid/content/Context;J)V

    return-void
.end method

.method public showOnlineSongInfo(Landroid/content/Context;Lorg/json/JSONObject;I)V
    .locals 3

    .line 8
    invoke-virtual {p0, p2, p3}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->getSongId(Lorg/json/JSONObject;I)J

    move-result-wide p2

    const-wide/16 v0, -0x1

    cmp-long v2, p2, v0

    if-eqz v2, :cond_0

    .line 9
    invoke-direct {p0, p1, p2, p3}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->showOnlineSongInfo(Landroid/content/Context;J)V

    return-void

    .line 10
    :cond_0
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p2

    const p3, 0x7f130360

    invoke-virtual {p2, p3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object p2

    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    return-void
.end method

.method public showPayAlbumDialog(Landroid/content/Context;Lorg/json/JSONObject;)V
    .locals 0
    # PAY-PROTECT-NEUTRALIZED: intentionally inert
    return-void
.end method

.method public showPaySongDialog(Landroid/content/Context;Lorg/json/JSONObject;)V
    .locals 0
    # PAY-PROTECT-NEUTRALIZED: intentionally inert
    return-void
.end method

.method public showPayVipDialog(Landroid/content/Context;)V
    .locals 0
    # PAY-PROTECT-NEUTRALIZED: intentionally inert
    return-void
.end method

.method public toPayAlbum(Landroid/content/Context;Lorg/json/JSONObject;)V
    .locals 0
    # PAY-PROTECT-NEUTRALIZED: intentionally inert
    return-void
.end method

.method public toPaySong(Landroid/content/Context;Lorg/json/JSONObject;)V
    .locals 0
    # PAY-PROTECT-NEUTRALIZED: intentionally inert
    return-void
.end method
