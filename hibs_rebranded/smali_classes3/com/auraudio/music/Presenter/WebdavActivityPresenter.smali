.class public Lcom/auraudio/music/Presenter/WebdavActivityPresenter;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lt5/p0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/Presenter/WebdavActivityPresenter$TrackMediaList;
    }
.end annotation


# static fields
.field public static final INTENT_WEBDAV_CONFIG_ID:Ljava/lang/String; = "INTENT_WEBDAV_CONFIG_ID"


# instance fields
.field private currentState:I

.field private currentTrackMediaFile:Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

.field private mActivity:Landroid/app/Activity;

.field private mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavMediaExplorer;

.field private mExplorerListener:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$MediaExplorerEventListener;

.field private mMap_OffsetCache:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private mMap_PositionCache:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

.field private mTrackFileIndex:I

.field private mView:Lt5/p0$a;

.field private onActionListener:Lb7/b;

.field private final onPlaylistChangeListener:Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlaylistChangeListener;

.field private playfirstAudioTrackDialog:LP6/r1;

.field private serverTokenConfig:Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$TokenCache$ServerTokenConfig;

.field private tracks:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;",
            ">;"
        }
    .end annotation
.end field

.field private webDavConfig:Lc7/n;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput v0, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->currentState:I

    .line 6
    .line 7
    new-instance v0, Ljava/util/HashMap;

    .line 8
    .line 9
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->mMap_PositionCache:Ljava/util/Map;

    .line 13
    .line 14
    new-instance v0, Ljava/util/HashMap;

    .line 15
    .line 16
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object v0, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->mMap_OffsetCache:Ljava/util/Map;

    .line 20
    .line 21
    new-instance v0, Lcom/auraudio/music/Presenter/J5;

    .line 22
    .line 23
    invoke-direct {v0}, Lcom/auraudio/music/Presenter/J5;-><init>()V

    .line 24
    .line 25
    .line 26
    iput-object v0, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->onPlaylistChangeListener:Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlaylistChangeListener;

    .line 27
    .line 28
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/Presenter/WebdavActivityPresenter;Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->lambda$updateFileList$0(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/Presenter/WebdavActivityPresenter;)Lt5/p0$a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->mView:Lt5/p0$a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$100(Lcom/auraudio/music/Presenter/WebdavActivityPresenter;Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->checkError(Ljava/lang/Throwable;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1000(Lcom/auraudio/music/Presenter/WebdavActivityPresenter;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->updateTrackList(Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1100(Lcom/auraudio/music/Presenter/WebdavActivityPresenter;Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->updateFileList(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$200(Lcom/auraudio/music/Presenter/WebdavActivityPresenter;)Lcom/auraudio/music/tools/BatchModeTool;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic access$300(Lcom/auraudio/music/Presenter/WebdavActivityPresenter;)Landroid/app/Activity;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$400(Lcom/auraudio/music/Presenter/WebdavActivityPresenter;)Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavMediaExplorer;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavMediaExplorer;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$500(Lcom/auraudio/music/Presenter/WebdavActivityPresenter;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->currentTrackMediaFile:Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$602(Lcom/auraudio/music/Presenter/WebdavActivityPresenter;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->currentState:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$700(Lcom/auraudio/music/Presenter/WebdavActivityPresenter;Landroid/util/SparseArray;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->updateTrackList(Landroid/util/SparseArray;Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$800(Lcom/auraudio/music/Presenter/WebdavActivityPresenter;)LP6/r1;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->playfirstAudioTrackDialog:LP6/r1;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$802(Lcom/auraudio/music/Presenter/WebdavActivityPresenter;LP6/r1;)LP6/r1;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->playfirstAudioTrackDialog:LP6/r1;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$900(Lcom/auraudio/music/Presenter/WebdavActivityPresenter;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->mTrackFileIndex:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$902(Lcom/auraudio/music/Presenter/WebdavActivityPresenter;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->mTrackFileIndex:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic b(Lcom/auraudio/music/Presenter/WebdavActivityPresenter;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p6}, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->lambda$doLogin$1(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    return-void
.end method

.method public static synthetic c(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->lambda$new$2(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    return-void
.end method

.method private changeToOtherWebDAVFromIntent()Z
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "INTENT_WEBDAV_CONFIG_ID"

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    const/4 v2, 0x0

    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    return v2

    .line 21
    :cond_0
    invoke-static {}, Lcom/auraudio/music/Presenter/WebdavListActivityPresenter;->loadWebdavConfigs()Ljava/util/List;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    :cond_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    const/4 v4, 0x0

    .line 34
    if-eqz v3, :cond_2

    .line 35
    .line 36
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    check-cast v3, Lc7/n;

    .line 41
    .line 42
    invoke-virtual {v3}, Lc7/n;->c()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v5

    .line 46
    invoke-virtual {v0, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v5

    .line 50
    if-eqz v5, :cond_1

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_2
    move-object v3, v4

    .line 54
    :goto_0
    if-nez v3, :cond_3

    .line 55
    .line 56
    return v2

    .line 57
    :cond_3
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->serverTokenConfig:Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$TokenCache$ServerTokenConfig;

    .line 58
    .line 59
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$TokenCache$ServerTokenConfig;->getServerUrl()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    invoke-virtual {v3}, Lc7/n;->f()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    invoke-virtual {v3}, Lc7/n;->a()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v5

    .line 71
    invoke-virtual {v3}, Lc7/n;->d()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v6

    .line 75
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 76
    .line 77
    .line 78
    move-result v7

    .line 79
    if-nez v7, :cond_5

    .line 80
    .line 81
    iget-object v7, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->serverTokenConfig:Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$TokenCache$ServerTokenConfig;

    .line 82
    .line 83
    invoke-virtual {v7, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$TokenCache$ServerTokenConfig;->setServerUrl(Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    invoke-static {v5}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 87
    .line 88
    .line 89
    move-result v7

    .line 90
    if-eqz v7, :cond_4

    .line 91
    .line 92
    move-object v6, v4

    .line 93
    goto :goto_1

    .line 94
    :cond_4
    move-object v4, v5

    .line 95
    :goto_1
    iget-object v5, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->serverTokenConfig:Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$TokenCache$ServerTokenConfig;

    .line 96
    .line 97
    invoke-virtual {v5, v4}, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$TokenCache$ServerTokenConfig;->setAccount(Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    iget-object v4, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->serverTokenConfig:Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$TokenCache$ServerTokenConfig;

    .line 101
    .line 102
    invoke-virtual {v4, v6}, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$TokenCache$ServerTokenConfig;->setPassword(Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    iget-object v4, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->serverTokenConfig:Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$TokenCache$ServerTokenConfig;

    .line 106
    .line 107
    invoke-virtual {v3}, Lc7/n;->c()Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v5

    .line 111
    invoke-virtual {v4, v5}, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$TokenCache$ServerTokenConfig;->setId(Ljava/lang/String;)V

    .line 112
    .line 113
    .line 114
    iget-object v4, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->serverTokenConfig:Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$TokenCache$ServerTokenConfig;

    .line 115
    .line 116
    invoke-virtual {v3}, Lc7/n;->b()Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v5

    .line 120
    invoke-virtual {v4, v5}, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$TokenCache$ServerTokenConfig;->setAlias(Ljava/lang/String;)V

    .line 121
    .line 122
    .line 123
    iget-object v4, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->serverTokenConfig:Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$TokenCache$ServerTokenConfig;

    .line 124
    .line 125
    invoke-virtual {v3}, Lc7/n;->g()Z

    .line 126
    .line 127
    .line 128
    move-result v3

    .line 129
    invoke-virtual {v4, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$TokenCache$ServerTokenConfig;->setAnonymous(Z)V

    .line 130
    .line 131
    .line 132
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager;

    .line 133
    .line 134
    .line 135
    move-result-object v3

    .line 136
    iget-object v4, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->serverTokenConfig:Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$TokenCache$ServerTokenConfig;

    .line 137
    .line 138
    invoke-virtual {v3, v4}, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager;->saveLastServerTokenConfig(Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$TokenCache$ServerTokenConfig;)V

    .line 139
    .line 140
    .line 141
    :cond_5
    if-eqz v1, :cond_6

    .line 142
    .line 143
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 144
    .line 145
    .line 146
    move-result v0

    .line 147
    if-nez v0, :cond_6

    .line 148
    .line 149
    const/4 v2, 0x1

    .line 150
    :cond_6
    return v2
.end method

.method private checkError(Ljava/lang/Throwable;)V
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    if-eqz v0, :cond_6

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/app/Activity;->isDestroyed()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_6

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    goto/16 :goto_0

    .line 20
    .line 21
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->mView:Lt5/p0$a;

    .line 22
    .line 23
    invoke-interface {v0}, Lt5/p0$a;->A()V

    .line 24
    .line 25
    .line 26
    iget-object v1, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->mView:Lt5/p0$a;

    .line 27
    .line 28
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->serverTokenConfig:Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$TokenCache$ServerTokenConfig;

    .line 29
    .line 30
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$TokenCache$ServerTokenConfig;->getServerUrl()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->serverTokenConfig:Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$TokenCache$ServerTokenConfig;

    .line 35
    .line 36
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$TokenCache$ServerTokenConfig;->getAccount()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->serverTokenConfig:Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$TokenCache$ServerTokenConfig;

    .line 41
    .line 42
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$TokenCache$ServerTokenConfig;->getPassword()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v4

    .line 46
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->serverTokenConfig:Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$TokenCache$ServerTokenConfig;

    .line 47
    .line 48
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$TokenCache$ServerTokenConfig;->getId()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v5

    .line 52
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->serverTokenConfig:Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$TokenCache$ServerTokenConfig;

    .line 53
    .line 54
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$TokenCache$ServerTokenConfig;->getAlias()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v6

    .line 58
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->serverTokenConfig:Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$TokenCache$ServerTokenConfig;

    .line 59
    .line 60
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$TokenCache$ServerTokenConfig;->isAnonymous()Z

    .line 61
    .line 62
    .line 63
    move-result v7

    .line 64
    invoke-interface/range {v1 .. v7}, Lt5/p0$a;->g0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 65
    .line 66
    .line 67
    instance-of v0, p1, Lcom/thegrizzlylabs/sardineandroid/impl/SardineException;

    .line 68
    .line 69
    if-eqz v0, :cond_2

    .line 70
    .line 71
    move-object v0, p1

    .line 72
    check-cast v0, Lcom/thegrizzlylabs/sardineandroid/impl/SardineException;

    .line 73
    .line 74
    const/16 v1, 0x191

    .line 75
    .line 76
    invoke-virtual {v0}, Lcom/thegrizzlylabs/sardineandroid/impl/SardineException;->getStatusCode()I

    .line 77
    .line 78
    .line 79
    move-result v0

    .line 80
    if-ne v1, v0, :cond_1

    .line 81
    .line 82
    iget-object p1, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 83
    .line 84
    const v0, 0x7f130789

    .line 85
    .line 86
    .line 87
    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    return-void

    .line 95
    :cond_1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    invoke-virtual {p1}, Ljava/lang/Throwable;->getLocalizedMessage()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    invoke-static {v0, p1}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    return-void

    .line 107
    :cond_2
    instance-of v0, p1, Ljava/net/ConnectException;

    .line 108
    .line 109
    if-eqz v0, :cond_3

    .line 110
    .line 111
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 116
    .line 117
    const v1, 0x7f1302b0

    .line 118
    .line 119
    .line 120
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 125
    .line 126
    .line 127
    goto :goto_0

    .line 128
    :cond_3
    instance-of v0, p1, Ljava/lang/IllegalArgumentException;

    .line 129
    .line 130
    if-eqz v0, :cond_4

    .line 131
    .line 132
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 133
    .line 134
    .line 135
    move-result-object p1

    .line 136
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 137
    .line 138
    const v1, 0x7f13033f

    .line 139
    .line 140
    .line 141
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 146
    .line 147
    .line 148
    goto :goto_0

    .line 149
    :cond_4
    instance-of p1, p1, Ljava/io/IOException;

    .line 150
    .line 151
    if-eqz p1, :cond_5

    .line 152
    .line 153
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 154
    .line 155
    .line 156
    move-result-object p1

    .line 157
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 158
    .line 159
    const v1, 0x7f1301a9

    .line 160
    .line 161
    .line 162
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object v0

    .line 166
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 167
    .line 168
    .line 169
    goto :goto_0

    .line 170
    :cond_5
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 171
    .line 172
    .line 173
    move-result-object p1

    .line 174
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 175
    .line 176
    const v1, 0x7f130738

    .line 177
    .line 178
    .line 179
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object v0

    .line 183
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 184
    .line 185
    .line 186
    :cond_6
    :goto_0
    return-void
.end method

.method private checkIsFolder(Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;)Z
    .locals 0

    .line 1
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->isDirectory()Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method private checkIsTrackFile(Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;)Z
    .locals 0

    .line 1
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->name()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-static {p1}, Lcom/auraudio/music/tools/Util;->checkIsTrackFile(Ljava/lang/String;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method private doLogin(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)V
    .locals 10

    .line 1
    invoke-static {}, Lc7/a;->b()Lc7/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lc7/a;->a()Ld7/d;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Ld7/d;->forBackgroundTasks()Ljava/util/concurrent/Executor;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    new-instance v9, Lcom/auraudio/music/Presenter/H5;

    .line 14
    .line 15
    move-object v1, v9

    .line 16
    move-object v2, p0

    .line 17
    move-object v3, p1

    .line 18
    move-object v4, p2

    .line 19
    move-object v5, p3

    .line 20
    move-object/from16 v6, p6

    .line 21
    .line 22
    move-object v7, p5

    .line 23
    move v8, p4

    .line 24
    invoke-direct/range {v1 .. v8}, Lcom/auraudio/music/Presenter/H5;-><init>(Lcom/auraudio/music/Presenter/WebdavActivityPresenter;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 25
    .line 26
    .line 27
    invoke-interface {v0, v9}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method private getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;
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

.method private getFirstPositionInCache()I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavMediaExplorer;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->currentPath()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavMediaExplorer;

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->currentPath()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->path()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iget-object v1, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->mMap_PositionCache:Ljava/util/Map;

    .line 20
    .line 21
    invoke-interface {v1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Ljava/lang/Integer;

    .line 26
    .line 27
    if-eqz v0, :cond_0

    .line 28
    .line 29
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    return v0

    .line 34
    :cond_0
    const/4 v0, 0x0

    .line 35
    return v0
.end method

.method private getOffsetInCache()I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavMediaExplorer;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->currentPath()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavMediaExplorer;

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->currentPath()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->path()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iget-object v1, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->mMap_OffsetCache:Ljava/util/Map;

    .line 20
    .line 21
    invoke-interface {v1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Ljava/lang/Integer;

    .line 26
    .line 27
    if-eqz v0, :cond_0

    .line 28
    .line 29
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    return v0

    .line 34
    :cond_0
    const/4 v0, 0x0

    .line 35
    return v0
.end method

.method private initExplorer()V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavMediaProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getProvider(Lcom/auraudio/music/smartplayer/xmodule/Xid;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const-string v1, "media_explorer"

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;->hasFeature(Ljava/lang/String;)Z

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    if-eqz v2, :cond_0

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;->feature(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/Feature;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/Feature;->func()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavMediaExplorer;

    .line 28
    .line 29
    iput-object v0, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavMediaExplorer;

    .line 30
    .line 31
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->registerExplorerListener()V

    .line 32
    .line 33
    .line 34
    :cond_0
    return-void
.end method

.method private isHasEmbeddedCue(Ljava/lang/String;)Z
    .locals 2

    .line 1
    const-string v0, "[common]"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    new-instance v1, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    :cond_0
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {v0, p1}, Lcom/hiby/music/sdk/SmartAv;->native_getEmbeddedCue(Ljava/lang/String;)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    xor-int/lit8 p1, p1, 0x1

    .line 37
    .line 38
    return p1
.end method

.method private synthetic lambda$doLogin$1(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->mView:Lt5/p0$a;

    .line 2
    .line 3
    invoke-interface {v0}, Lt5/p0$a;->l()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->serverTokenConfig:Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$TokenCache$ServerTokenConfig;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$TokenCache$ServerTokenConfig;->setServerUrl(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->serverTokenConfig:Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$TokenCache$ServerTokenConfig;

    .line 12
    .line 13
    invoke-virtual {v0, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$TokenCache$ServerTokenConfig;->setAccount(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->serverTokenConfig:Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$TokenCache$ServerTokenConfig;

    .line 17
    .line 18
    invoke-virtual {v0, p3}, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$TokenCache$ServerTokenConfig;->setPassword(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->serverTokenConfig:Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$TokenCache$ServerTokenConfig;

    .line 22
    .line 23
    invoke-virtual {v0, p4}, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$TokenCache$ServerTokenConfig;->setAlias(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->serverTokenConfig:Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$TokenCache$ServerTokenConfig;

    .line 27
    .line 28
    invoke-virtual {v0, p5}, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$TokenCache$ServerTokenConfig;->setId(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->serverTokenConfig:Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$TokenCache$ServerTokenConfig;

    .line 32
    .line 33
    invoke-virtual {v0, p6}, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$TokenCache$ServerTokenConfig;->setAnonymous(Z)V

    .line 34
    .line 35
    .line 36
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    iget-object v1, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->serverTokenConfig:Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$TokenCache$ServerTokenConfig;

    .line 41
    .line 42
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager;->saveLastServerTokenConfig(Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$TokenCache$ServerTokenConfig;)V

    .line 43
    .line 44
    .line 45
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->webDavConfig:Lc7/n;

    .line 46
    .line 47
    invoke-virtual {v0, p2}, Lc7/n;->i(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->webDavConfig:Lc7/n;

    .line 51
    .line 52
    invoke-virtual {v0, p3}, Lc7/n;->m(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->webDavConfig:Lc7/n;

    .line 56
    .line 57
    invoke-virtual {v0, p6}, Lc7/n;->k(Z)V

    .line 58
    .line 59
    .line 60
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->webDavConfig:Lc7/n;

    .line 61
    .line 62
    invoke-virtual {v0, p1}, Lc7/n;->n(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    iget-object v1, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->webDavConfig:Lc7/n;

    .line 70
    .line 71
    iget-object v2, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->onActionListener:Lb7/b;

    .line 72
    .line 73
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager;->init(Lc7/n;Lb7/b;)V

    .line 74
    .line 75
    .line 76
    move-object v0, p5

    .line 77
    move-object v1, p1

    .line 78
    move-object v2, p2

    .line 79
    move-object v3, p3

    .line 80
    move-object v4, p4

    .line 81
    move v5, p6

    .line 82
    invoke-static/range {v0 .. v5}, Lcom/auraudio/music/Presenter/WebdavListActivityPresenter;->saveWebDavConfigs(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Ljava/util/List;

    .line 83
    .line 84
    .line 85
    iget-object p1, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->mView:Lt5/p0$a;

    .line 86
    .line 87
    invoke-interface {p1}, Lt5/p0$a;->k()V

    .line 88
    .line 89
    .line 90
    iget-object p1, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->mView:Lt5/p0$a;

    .line 91
    .line 92
    invoke-interface {p1}, Lt5/p0$a;->B()V

    .line 93
    .line 94
    .line 95
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->refreshFileExplorerToRoot()V

    .line 96
    .line 97
    .line 98
    return-void
.end method

.method private static synthetic lambda$new$2(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingItem()Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingAudioInfo()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-static {p0, v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavMediaExplorer;->findPlayingPosition(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Lcom/auraudio/music/smartplayer/meta/AudioItem;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->setPosition(I)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method private synthetic lambda$updateFileList$0(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->mView:Lt5/p0$a;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lt5/p0$a;->p(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->mView:Lt5/p0$a;

    .line 7
    .line 8
    invoke-interface {p1}, Lt5/p0$a;->updateUI()V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->resetRecyclerViewPosition()V

    .line 12
    .line 13
    .line 14
    iget-object p1, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->mView:Lt5/p0$a;

    .line 15
    .line 16
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavMediaExplorer;

    .line 17
    .line 18
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->currentPath()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->name()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    const-string v1, "%20"

    .line 27
    .line 28
    const-string v2, " "

    .line 29
    .line 30
    invoke-virtual {v0, v1, v2}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-interface {p1, v0}, Lt5/p0$a;->h(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method private onClickFile(Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;I)V
    .locals 2

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->checkIsTrackFile(Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iput-object p1, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->currentTrackMediaFile:Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavMediaExplorer;

    .line 10
    .line 11
    new-instance v1, Lcom/auraudio/music/Presenter/WebdavActivityPresenter$5;

    .line 12
    .line 13
    invoke-direct {v1, p0, p1, p2}, Lcom/auraudio/music/Presenter/WebdavActivityPresenter$5;-><init>(Lcom/auraudio/music/Presenter/WebdavActivityPresenter;Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;I)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, p1, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavMediaExplorer;->loadAudioInfoAsync(Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;Lcom/auraudio/music/smartplayer/mediaprovider/core/ILoadAudioInfoCallback;)V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavMediaExplorer;

    .line 21
    .line 22
    invoke-virtual {v0, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavMediaExplorer;->play(I)V

    .line 23
    .line 24
    .line 25
    iget-object p2, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->mView:Lt5/p0$a;

    .line 26
    .line 27
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->path()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-interface {p2, p1}, Lt5/p0$a;->o(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 35
    .line 36
    .line 37
    move-result p1

    .line 38
    if-eqz p1, :cond_1

    .line 39
    .line 40
    new-instance p1, Landroid/content/Intent;

    .line 41
    .line 42
    iget-object p2, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 43
    .line 44
    const-class v0, Lcom/auraudio/music/Activity/AudioPlayTVActivity;

    .line 45
    .line 46
    invoke-direct {p1, p2, v0}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 47
    .line 48
    .line 49
    iget-object p2, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 50
    .line 51
    invoke-virtual {p2, p1}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    .line 52
    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 56
    .line 57
    invoke-static {p1}, Lcom/auraudio/music/tools/Util;->startAudioPlayActivityIfAllowed(Landroid/content/Context;)V

    .line 58
    .line 59
    .line 60
    :goto_0
    return-void
.end method

.method private onClickFolder(Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->mediaPath()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->updateDatas(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method private onClickTrackAudio(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->tracks:Landroid/util/SparseArray;

    .line 2
    .line 3
    invoke-direct {p0, v0, p1}, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->playTrack(Landroid/util/SparseArray;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private playTrack(Landroid/util/SparseArray;I)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/util/SparseArray<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;",
            ">;I)V"
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_3

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/util/SparseArray;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_1

    .line 10
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavMediaExplorer;

    .line 11
    .line 12
    if-nez v0, :cond_1

    .line 13
    .line 14
    return-void

    .line 15
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iget-object v1, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->onPlaylistChangeListener:Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlaylistChangeListener;

    .line 20
    .line 21
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->setOnPlaylistChangeListener(Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlaylistChangeListener;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1, p2}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 29
    .line 30
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlayFirst;->play(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-eqz v0, :cond_2

    .line 39
    .line 40
    new-instance v0, Landroid/content/Intent;

    .line 41
    .line 42
    iget-object v1, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 43
    .line 44
    const-class v2, Lcom/auraudio/music/Activity/AudioPlayTVActivity;

    .line 45
    .line 46
    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 47
    .line 48
    .line 49
    iget-object v1, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 50
    .line 51
    invoke-virtual {v1, v0}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    .line 52
    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 56
    .line 57
    invoke-static {v0}, Lcom/auraudio/music/tools/Util;->startAudioPlayActivityIfAllowed(Landroid/content/Context;)V

    .line 58
    .line 59
    .line 60
    :goto_0
    iget-object v6, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavMediaExplorer;

    .line 61
    .line 62
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    new-instance v8, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;

    .line 67
    .line 68
    iget-object v1, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavMediaExplorer;

    .line 69
    .line 70
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->currentPath()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    iget-object v1, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavMediaExplorer;

    .line 75
    .line 76
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavMediaExplorer;->currentFileList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 77
    .line 78
    .line 79
    move-result-object v3

    .line 80
    new-instance v7, Lcom/auraudio/music/Presenter/WebdavActivityPresenter$9;

    .line 81
    .line 82
    invoke-direct {v7, p0, p2, p1}, Lcom/auraudio/music/Presenter/WebdavActivityPresenter$9;-><init>(Lcom/auraudio/music/Presenter/WebdavActivityPresenter;Lcom/auraudio/music/smartplayer/meta/AudioItem;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 83
    .line 84
    .line 85
    const/4 v4, 0x0

    .line 86
    const/4 v5, 0x0

    .line 87
    move-object v1, v8

    .line 88
    invoke-direct/range {v1 .. v7}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/lang/String;ZLcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$ILoadAudioInfos;Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task$ITaskCallback;)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {v0, v8}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->put(Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;)V

    .line 92
    .line 93
    .line 94
    return-void

    .line 95
    :cond_3
    :goto_1
    const-string p1, "###tracks is null or empty"

    .line 96
    .line 97
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    return-void
.end method

.method private playTrackByRandom(Landroid/util/SparseArray;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/util/SparseArray<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;",
            ">;)V"
        }
    .end annotation

    if-eqz p1, :cond_2

    .line 1
    invoke-virtual {p1}, Landroid/util/SparseArray;->size()I

    move-result v0

    if-nez v0, :cond_0

    goto :goto_1

    .line 2
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    move-result-object v0

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    move-result-object v0

    sget-object v1, Lcom/auraudio/music/smartplayer/meta/PlayMode;->RANDOM:Lcom/auraudio/music/smartplayer/meta/PlayMode;

    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/player/IPlayer;->setPlayMode(Lcom/auraudio/music/smartplayer/meta/PlayMode;)V

    .line 3
    invoke-virtual {p1}, Landroid/util/SparseArray;->size()I

    move-result v0

    add-int/lit8 v0, v0, -0x1

    .line 4
    invoke-static {v0}, Lcom/auraudio/music/tools/Util;->getRandomPos(I)I

    move-result v0

    .line 5
    invoke-virtual {p1, v0}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 6
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlayFirst;->play(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 7
    new-instance v0, Ljava/util/ArrayList;

    invoke-virtual {p1}, Landroid/util/SparseArray;->size()I

    move-result v1

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 8
    invoke-virtual {p1}, Landroid/util/SparseArray;->size()I

    move-result v1

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_1

    .line 9
    invoke-virtual {p1, v2}, Landroid/util/SparseArray;->keyAt(I)I

    move-result v3

    invoke-virtual {p1, v3}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 10
    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    .line 11
    :cond_1
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/player/JiShiHouBo;->acquire(Ljava/util/List;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    :cond_2
    :goto_1
    return-void
.end method

.method private playTrackByRandom(Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;)V
    .locals 2

    if-nez p1, :cond_0

    return-void

    .line 12
    :cond_0
    iput-object p1, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->currentTrackMediaFile:Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 13
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavMediaExplorer;

    if-eqz v0, :cond_1

    .line 14
    new-instance v1, Lcom/auraudio/music/Presenter/WebdavActivityPresenter$3;

    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/WebdavActivityPresenter$3;-><init>(Lcom/auraudio/music/Presenter/WebdavActivityPresenter;)V

    invoke-virtual {v0, p1, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavMediaExplorer;->loadAudioInfoAsync(Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;Lcom/auraudio/music/smartplayer/mediaprovider/core/ILoadAudioInfoCallback;)V

    :cond_1
    return-void
.end method

.method private refreshFileExplorerToRoot()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavMediaExplorer;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavMediaPath;

    .line 4
    .line 5
    const-string v2, ""

    .line 6
    .line 7
    invoke-direct {v1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavMediaPath;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavMediaExplorer;->go(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method private registerExplorerListener()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->mExplorerListener:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$MediaExplorerEventListener;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter$8;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/WebdavActivityPresenter$8;-><init>(Lcom/auraudio/music/Presenter/WebdavActivityPresenter;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->mExplorerListener:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$MediaExplorerEventListener;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavMediaExplorer;

    .line 13
    .line 14
    iget-object v1, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->mExplorerListener:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$MediaExplorerEventListener;

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->registerMediaExplorerEventListener(Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$MediaExplorerEventListener;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method private resetRecyclerViewPosition()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->mView:Lt5/p0$a;

    .line 2
    .line 3
    invoke-interface {v0}, Lt5/p0$a;->d()Landroidx/recyclerview/widget/RecyclerView;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$o;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 12
    .line 13
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->getFirstPositionInCache()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->getOffsetInCache()I

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    invoke-virtual {v0, v1, v2}, Landroidx/recyclerview/widget/LinearLayoutManager;->scrollToPositionWithOffset(II)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method private saveRecyclerViewPositionCache(II)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavMediaExplorer;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->currentPath()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavMediaExplorer;

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->currentPath()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->path()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iget-object v1, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->mMap_PositionCache:Ljava/util/Map;

    .line 20
    .line 21
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-interface {v1, v0, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    iget-object p1, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->mMap_OffsetCache:Ljava/util/Map;

    .line 29
    .line 30
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    invoke-interface {p1, v0, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    :cond_0
    return-void
.end method

.method private unregisterExplorerListener()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->mExplorerListener:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$MediaExplorerEventListener;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavMediaExplorer;

    .line 6
    .line 7
    invoke-virtual {v1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->removeMediaExplorerEventListener(Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$MediaExplorerEventListener;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method private updateDatas(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavMediaExplorer;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavMediaExplorer;->go(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private updateFileList(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    new-instance v0, Lcom/auraudio/music/Presenter/I5;

    .line 4
    .line 5
    invoke-direct {v0, p0, p1}, Lcom/auraudio/music/Presenter/I5;-><init>(Lcom/auraudio/music/Presenter/WebdavActivityPresenter;Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 6
    .line 7
    .line 8
    invoke-static {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method private updateTrackList(Landroid/util/SparseArray;Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/util/SparseArray<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;",
            ">;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->tracks:Landroid/util/SparseArray;

    .line 2
    new-instance v0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter$TrackMediaList;

    invoke-direct {v0, p1}, Lcom/auraudio/music/Presenter/WebdavActivityPresenter$TrackMediaList;-><init>(Landroid/util/SparseArray;)V

    iput-object v0, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 3
    iget-object p1, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->mView:Lt5/p0$a;

    invoke-interface {p1, v0}, Lt5/p0$a;->n(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 4
    iget-object p1, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->mView:Lt5/p0$a;

    invoke-interface {p1, p2}, Lt5/p0$a;->h(Ljava/lang/String;)V

    return-void
.end method

.method private updateTrackList(Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/lang/String;)V
    .locals 1

    .line 5
    iput-object p1, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 6
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->mView:Lt5/p0$a;

    invoke-interface {v0, p1}, Lt5/p0$a;->n(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 7
    iget-object p1, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->mView:Lt5/p0$a;

    invoke-interface {p1, p2}, Lt5/p0$a;->h(Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public getSongCount(Lcom/auraudio/music/smartplayer/medialist/MediaList;)I
    .locals 0

    .line 1
    invoke-static {p1}, Lcom/auraudio/music/tools/AudioOptionTool;->getSongCount(Lcom/auraudio/music/smartplayer/medialist/MediaList;)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public moveToPlaySelection(IILcom/auraudio/music/smartplayer/utils/RecorderL$Move_To_Position_Type;)I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-static {v0, v1, p1, p2, p3}, Lcom/auraudio/music/ui/widgets/PlayPositioningView;->k(Lcom/auraudio/music/smartplayer/medialist/MediaList;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;IILcom/auraudio/music/smartplayer/utils/RecorderL$Move_To_Position_Type;)I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    return p1
.end method

.method public onBackPressed()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->onClickBackButton()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onClickBackButton()V
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->currentState:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, v1, :cond_1

    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavMediaExplorer;

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavMediaExplorer;->back()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Lcom/auraudio/music/tools/BatchModeTool;->cancelSelect()V

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 23
    .line 24
    invoke-virtual {v0}, Landroid/app/Activity;->finish()V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavMediaExplorer;

    .line 29
    .line 30
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavMediaExplorer;->refresh()V

    .line 31
    .line 32
    .line 33
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {v0}, Lcom/auraudio/music/tools/BatchModeTool;->cancelSelect()V

    .line 38
    .line 39
    .line 40
    :goto_0
    return-void
.end method

.method public onClickBatchModeButton()V
    .locals 8

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/event/ComeFrom;->WEBDAV:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    .line 2
    .line 3
    iget v1, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->currentState:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-ne v1, v2, :cond_1

    .line 7
    .line 8
    :cond_0
    :goto_0
    move-object v7, v0

    .line 9
    goto :goto_1

    .line 10
    :cond_1
    const/4 v2, 0x2

    .line 11
    if-ne v1, v2, :cond_0

    .line 12
    .line 13
    sget-object v0, Lcom/auraudio/music/smartplayer/event/ComeFrom;->TrackAudio:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :goto_1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    iget-object v2, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 21
    .line 22
    iget-object v3, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 23
    .line 24
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->mView:Lt5/p0$a;

    .line 25
    .line 26
    invoke-interface {v0}, Lt5/p0$a;->e()Landroid/view/View;

    .line 27
    .line 28
    .line 29
    move-result-object v4

    .line 30
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->mView:Lt5/p0$a;

    .line 31
    .line 32
    invoke-interface {v0}, Lt5/p0$a;->g()Landroid/view/View;

    .line 33
    .line 34
    .line 35
    move-result-object v5

    .line 36
    new-instance v6, Lcom/auraudio/music/Presenter/WebdavActivityPresenter$2;

    .line 37
    .line 38
    invoke-direct {v6, p0}, Lcom/auraudio/music/Presenter/WebdavActivityPresenter$2;-><init>(Lcom/auraudio/music/Presenter/WebdavActivityPresenter;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual/range {v1 .. v7}, Lcom/auraudio/music/tools/BatchModeTool;->openBatchMode(Landroid/app/Activity;Lcom/auraudio/music/smartplayer/medialist/MediaList;Landroid/view/View;Landroid/view/View;Lcom/auraudio/music/tools/BatchModeTool$CallbackUpdateUI;Lcom/auraudio/music/smartplayer/event/ComeFrom;)V

    .line 42
    .line 43
    .line 44
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->mView:Lt5/p0$a;

    .line 45
    .line 46
    invoke-interface {v0}, Lt5/p0$a;->updateUI()V

    .line 47
    .line 48
    .line 49
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->mView:Lt5/p0$a;

    .line 50
    .line 51
    const/16 v1, 0x8

    .line 52
    .line 53
    invoke-interface {v0, v1}, Lt5/p0$a;->i(I)V

    .line 54
    .line 55
    .line 56
    return-void
.end method

.method public onClickCloseButton()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/app/Activity;->finish()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onClickOptionButton(Landroid/view/View;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Ljava/lang/Integer;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    invoke-virtual {p0, p1, v0}, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->onItemLongClick(Landroid/view/View;I)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public onClickPlayAllMusicButton()V
    .locals 3

    .line 1
    iget v0, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->currentState:I

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->tracks:Landroid/util/SparseArray;

    .line 7
    .line 8
    invoke-direct {p0, v0}, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->playTrackByRandom(Landroid/util/SparseArray;)V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavMediaExplorer;

    .line 13
    .line 14
    iget-object v2, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 15
    .line 16
    invoke-static {v1, v2, v0}, Lcom/auraudio/music/tools/AudioOptionTool;->playRamdomForFile(Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    const/4 v1, -0x1

    .line 21
    if-ne v0, v1, :cond_2

    .line 22
    .line 23
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 24
    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_1

    .line 32
    .line 33
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 34
    .line 35
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    add-int/lit8 v0, v0, -0x1

    .line 40
    .line 41
    invoke-static {v0}, Lcom/auraudio/music/tools/Util;->getRandomPos(I)I

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    iget-object v1, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 46
    .line 47
    invoke-virtual {v1, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 52
    .line 53
    invoke-direct {p0, v0}, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->checkIsTrackFile(Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;)Z

    .line 54
    .line 55
    .line 56
    move-result v1

    .line 57
    if-eqz v1, :cond_1

    .line 58
    .line 59
    invoke-direct {p0, v0}, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->playTrackByRandom(Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;)V

    .line 60
    .line 61
    .line 62
    return-void

    .line 63
    :cond_1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    iget-object v1, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 68
    .line 69
    const v2, 0x7f13047e

    .line 70
    .line 71
    .line 72
    invoke-static {v1, v2}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    :cond_2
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
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->unregisterExplorerListener()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->unregisterEventBus()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onEvent(LH4/D;)V
    .locals 2
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 6
    iget-object v0, p1, LH4/D;->a:Ljava/lang/String;

    sget-object v1, LH4/D;->C:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 7
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->mView:Lt5/p0$a;

    iget p1, p1, LH4/D;->b:I

    invoke-interface {v0, p1}, Lt5/p0$a;->b(I)V

    :cond_0
    return-void
.end method

.method public onEvent(Lcom/auraudio/music/smartplayer/event/DeleteEvent;)V
    .locals 2
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        sticky = true
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 1
    iget-object v0, p1, Lcom/auraudio/music/smartplayer/event/DeleteEvent;->mComeFrom:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    sget-object v1, Lcom/auraudio/music/smartplayer/event/ComeFrom;->WEBDAV:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    if-ne v0, v1, :cond_1

    .line 2
    iget-boolean p1, p1, Lcom/auraudio/music/smartplayer/event/DeleteEvent;->mIsSuccess:Z

    if-eqz p1, :cond_0

    .line 3
    iget-object p1, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->mActivity:Landroid/app/Activity;

    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const v1, 0x7f1301ec

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 4
    iget-object p1, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavMediaExplorer;

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavMediaExplorer;->refresh()V

    goto :goto_0

    .line 5
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->mActivity:Landroid/app/Activity;

    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const v1, 0x7f1301e8

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    :cond_1
    :goto_0
    return-void
.end method

.method public onItemClick(Landroid/view/View;I)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Lcom/auraudio/music/tools/BatchModeTool;->getBatchModeState()Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p1, p2}, Lcom/auraudio/music/tools/BatchModeTool;->toggleBatchSelec(I)V

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    iget p1, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->currentState:I

    .line 20
    .line 21
    const/4 v0, 0x1

    .line 22
    if-ne p1, v0, :cond_3

    .line 23
    .line 24
    iget-object p1, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 25
    .line 26
    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 31
    .line 32
    if-nez p1, :cond_1

    .line 33
    .line 34
    return-void

    .line 35
    :cond_1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->checkIsFolder(Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;)Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-eqz v0, :cond_2

    .line 40
    .line 41
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->onClickFolder(Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;)V

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_2
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->onClickFile(Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;I)V

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_3
    invoke-direct {p0, p2}, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->onClickTrackAudio(I)V

    .line 50
    .line 51
    .line 52
    :goto_0
    return-void
.end method

.method public onItemLongClick(Landroid/view/View;I)V
    .locals 3

    .line 1
    iget p1, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->currentState:I

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    if-ne p1, v0, :cond_1

    .line 5
    .line 6
    iget-object p1, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 7
    .line 8
    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 13
    .line 14
    if-nez p1, :cond_0

    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->isDirectory()Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 22
    .line 23
    iget-object v1, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 24
    .line 25
    const/16 v2, 0x1d

    .line 26
    .line 27
    invoke-static {v0, v1, p2, v2, p1}, Lcom/auraudio/music/tools/OptionMenuUtils;->showOptionMenuForType(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;IIZ)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 32
    .line 33
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 34
    .line 35
    const/4 v1, 0x7

    .line 36
    const/4 v2, 0x0

    .line 37
    invoke-static {p1, v0, p2, v1, v2}, Lcom/auraudio/music/tools/OptionMenuUtils;->showOptionMenuForType(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;IIZ)V

    .line 38
    .line 39
    .line 40
    :goto_0
    return-void
.end method

.method public onLogin(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p6}, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->doLogin(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onLongClickInInvalidPosition()V
    .locals 0

    return-void
.end method

.method public onScrollStateChanged(Landroidx/recyclerview/widget/RecyclerView;I)V
    .locals 1

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$o;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 8
    .line 9
    const/4 p2, 0x0

    .line 10
    invoke-virtual {p1, p2}, Landroidx/recyclerview/widget/RecyclerView$o;->getChildAt(I)Landroid/view/View;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    if-eqz p2, :cond_0

    .line 15
    .line 16
    invoke-virtual {p2}, Landroid/view/View;->getTop()I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    invoke-virtual {p1, p2}, Landroidx/recyclerview/widget/RecyclerView$o;->getPosition(Landroid/view/View;)I

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    invoke-direct {p0, p1, v0}, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->saveRecyclerViewPositionCache(II)V

    .line 25
    .line 26
    .line 27
    :cond_0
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

.method public refreshFileExplorer()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavMediaExplorer;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavMediaExplorer;->readHistoryPath()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public registerEventBus()V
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

.method public setView(Lt5/p0$a;Landroid/app/Activity;)V
    .locals 2

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->mView:Lt5/p0$a;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 4
    .line 5
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager;->getLastServerTokenConfig()Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$TokenCache$ServerTokenConfig;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    iput-object p1, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->serverTokenConfig:Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$TokenCache$ServerTokenConfig;

    .line 14
    .line 15
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->changeToOtherWebDAVFromIntent()Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    new-instance p2, Lc7/n$a;

    .line 20
    .line 21
    invoke-direct {p2}, Lc7/n$a;-><init>()V

    .line 22
    .line 23
    .line 24
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->serverTokenConfig:Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$TokenCache$ServerTokenConfig;

    .line 25
    .line 26
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$TokenCache$ServerTokenConfig;->getAccount()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-virtual {p2, v0}, Lc7/n$a;->f(Ljava/lang/String;)Lc7/n$a;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->serverTokenConfig:Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$TokenCache$ServerTokenConfig;

    .line 35
    .line 36
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$TokenCache$ServerTokenConfig;->getPassword()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-virtual {p2, v0}, Lc7/n$a;->h(Ljava/lang/String;)Lc7/n$a;

    .line 41
    .line 42
    .line 43
    move-result-object p2

    .line 44
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->serverTokenConfig:Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$TokenCache$ServerTokenConfig;

    .line 45
    .line 46
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$TokenCache$ServerTokenConfig;->getServerUrl()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    invoke-virtual {p2, v0}, Lc7/n$a;->i(Ljava/lang/String;)Lc7/n$a;

    .line 51
    .line 52
    .line 53
    move-result-object p2

    .line 54
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->serverTokenConfig:Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$TokenCache$ServerTokenConfig;

    .line 55
    .line 56
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$TokenCache$ServerTokenConfig;->isAnonymous()Z

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    invoke-virtual {p2, v0}, Lc7/n$a;->g(Z)Lc7/n$a;

    .line 61
    .line 62
    .line 63
    move-result-object p2

    .line 64
    invoke-virtual {p2}, Lc7/n$a;->e()Lc7/n;

    .line 65
    .line 66
    .line 67
    move-result-object p2

    .line 68
    iput-object p2, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->webDavConfig:Lc7/n;

    .line 69
    .line 70
    new-instance p2, Lcom/auraudio/music/Presenter/WebdavActivityPresenter$1;

    .line 71
    .line 72
    invoke-direct {p2, p0}, Lcom/auraudio/music/Presenter/WebdavActivityPresenter$1;-><init>(Lcom/auraudio/music/Presenter/WebdavActivityPresenter;)V

    .line 73
    .line 74
    .line 75
    iput-object p2, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->onActionListener:Lb7/b;

    .line 76
    .line 77
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager;

    .line 78
    .line 79
    .line 80
    move-result-object p2

    .line 81
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->webDavConfig:Lc7/n;

    .line 82
    .line 83
    iget-object v1, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->onActionListener:Lb7/b;

    .line 84
    .line 85
    invoke-virtual {p2, v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager;->init(Lc7/n;Lb7/b;)V

    .line 86
    .line 87
    .line 88
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->initExplorer()V

    .line 89
    .line 90
    .line 91
    iget-object p2, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavMediaExplorer;

    .line 92
    .line 93
    instance-of p2, p2, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavMediaExplorer;

    .line 94
    .line 95
    if-eqz p2, :cond_1

    .line 96
    .line 97
    :try_start_0
    iget-object p2, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->webDavConfig:Lc7/n;

    .line 98
    .line 99
    invoke-virtual {p2}, Lc7/n;->f()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object p2

    .line 103
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->webDavConfig:Lc7/n;

    .line 104
    .line 105
    invoke-virtual {v0}, Lc7/n;->e()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 110
    .line 111
    .line 112
    move-result v0

    .line 113
    invoke-virtual {p2, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object p2

    .line 117
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 118
    .line 119
    .line 120
    move-result v0

    .line 121
    const/4 v1, 0x2

    .line 122
    if-lt v0, v1, :cond_0

    .line 123
    .line 124
    const-string v0, "/"

    .line 125
    .line 126
    invoke-virtual {p2, v0}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 127
    .line 128
    .line 129
    move-result v0

    .line 130
    if-eqz v0, :cond_0

    .line 131
    .line 132
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 133
    .line 134
    .line 135
    move-result v0

    .line 136
    add-int/lit8 v0, v0, -0x1

    .line 137
    .line 138
    const/4 v1, 0x0

    .line 139
    invoke-virtual {p2, v1, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object p2

    .line 143
    goto :goto_0

    .line 144
    :catchall_0
    move-exception p2

    .line 145
    goto :goto_1

    .line 146
    :cond_0
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavMediaExplorer;

    .line 147
    .line 148
    invoke-virtual {v0, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavMediaExplorer;->setRootServerUrlPath(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 149
    .line 150
    .line 151
    goto :goto_2

    .line 152
    :goto_1
    invoke-static {p2}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 153
    .line 154
    .line 155
    :cond_1
    :goto_2
    if-eqz p1, :cond_2

    .line 156
    .line 157
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->refreshFileExplorerToRoot()V

    .line 158
    .line 159
    .line 160
    goto :goto_3

    .line 161
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavMediaExplorer;

    .line 162
    .line 163
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavMediaExplorer;->readHistoryPath()V

    .line 164
    .line 165
    .line 166
    :goto_3
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->registerEventBus()V

    .line 167
    .line 168
    .line 169
    return-void
.end method

.method public showTracksDialog()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavMediaExplorer;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->currentTrackMediaFile:Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 4
    .line 5
    new-instance v2, Lcom/auraudio/music/Presenter/WebdavActivityPresenter$4;

    .line 6
    .line 7
    invoke-direct {v2, p0}, Lcom/auraudio/music/Presenter/WebdavActivityPresenter$4;-><init>(Lcom/auraudio/music/Presenter/WebdavActivityPresenter;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavMediaExplorer;->loadAudioInfoAsync(Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;Lcom/auraudio/music/smartplayer/mediaprovider/core/ILoadAudioInfoCallback;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public unregisterEventBus()V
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
