.class public Lcom/auraudio/music/Presenter/SmbActivityPresenter;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lt5/X;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/Presenter/SmbActivityPresenter$TrackMediaList;
    }
.end annotation


# instance fields
.field private currentState:I

.field private currentTrackMediaFile:Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

.field private mActivity:Landroid/app/Activity;

.field private mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbMediaExplorer;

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

.field private mView:Lt5/X$a;

.field private final onPlaylistChangeListener:Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlaylistChangeListener;

.field private playfirstAudioTrackDialog:LP6/r1;

.field private tracks:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;",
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
    const/4 v0, 0x1

    .line 5
    iput v0, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->currentState:I

    .line 6
    .line 7
    new-instance v0, Ljava/util/HashMap;

    .line 8
    .line 9
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->mMap_PositionCache:Ljava/util/Map;

    .line 13
    .line 14
    new-instance v0, Ljava/util/HashMap;

    .line 15
    .line 16
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object v0, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->mMap_OffsetCache:Ljava/util/Map;

    .line 20
    .line 21
    new-instance v0, Lcom/auraudio/music/Presenter/f3;

    .line 22
    .line 23
    invoke-direct {v0}, Lcom/auraudio/music/Presenter/f3;-><init>()V

    .line 24
    .line 25
    .line 26
    iput-object v0, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->onPlaylistChangeListener:Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlaylistChangeListener;

    .line 27
    .line 28
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->lambda$new$0(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/Presenter/SmbActivityPresenter;)Lt5/X$a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->mView:Lt5/X$a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$100(Lcom/auraudio/music/Presenter/SmbActivityPresenter;)Lcom/auraudio/music/tools/BatchModeTool;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic access$1000(Lcom/auraudio/music/Presenter/SmbActivityPresenter;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->updateTrackList(Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1100(Lcom/auraudio/music/Presenter/SmbActivityPresenter;Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->updateFileList(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1200(Lcom/auraudio/music/Presenter/SmbActivityPresenter;Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->getFavorited(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic access$200(Lcom/auraudio/music/Presenter/SmbActivityPresenter;)Landroid/app/Activity;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$300(Lcom/auraudio/music/Presenter/SmbActivityPresenter;)Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbMediaExplorer;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbMediaExplorer;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$400(Lcom/auraudio/music/Presenter/SmbActivityPresenter;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->currentTrackMediaFile:Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$502(Lcom/auraudio/music/Presenter/SmbActivityPresenter;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->currentState:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$600(Lcom/auraudio/music/Presenter/SmbActivityPresenter;Landroid/util/SparseArray;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->updateTrackList(Landroid/util/SparseArray;Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$700(Lcom/auraudio/music/Presenter/SmbActivityPresenter;)LP6/r1;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->playfirstAudioTrackDialog:LP6/r1;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$702(Lcom/auraudio/music/Presenter/SmbActivityPresenter;LP6/r1;)LP6/r1;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->playfirstAudioTrackDialog:LP6/r1;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$802(Lcom/auraudio/music/Presenter/SmbActivityPresenter;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->mTrackFileIndex:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$900(Lcom/auraudio/music/Presenter/SmbActivityPresenter;)Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$902(Lcom/auraudio/music/Presenter/SmbActivityPresenter;Lcom/auraudio/music/smartplayer/medialist/MediaList;)Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    return-object p1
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

.method private checkIsHasEmbeddedCue(Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;)Z
    .locals 1

    .line 1
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->mediaPath()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    instance-of v0, v0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbMediaPath;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->mediaPath()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    const-string v0, "meta_embedded_cue_string"

    .line 14
    .line 15
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->meta(Ljava/lang/String;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    check-cast p1, Ljava/lang/String;

    .line 20
    .line 21
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    xor-int/lit8 p1, p1, 0x1

    .line 26
    .line 27
    return p1

    .line 28
    :cond_0
    const/4 p1, 0x0

    .line 29
    return p1
.end method

.method private checkIsTrackFile(Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;)Z
    .locals 1

    .line 1
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->name()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lcom/auraudio/music/tools/Util;->checkIsTrackFile(Ljava/lang/String;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_1

    .line 10
    .line 11
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->checkIsHasEmbeddedCue(Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;)Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p1, 0x0

    .line 19
    goto :goto_1

    .line 20
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 21
    :goto_1
    return p1
.end method

.method private createMediaList(Landroid/util/SparseArray;)Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/util/SparseArray<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;",
            ">;)",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/auraudio/music/Presenter/SmbActivityPresenter$TrackMediaList;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Lcom/auraudio/music/Presenter/SmbActivityPresenter$TrackMediaList;-><init>(Landroid/util/SparseArray;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method private deleteFromSmbDevices(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->getCurrentSmbDevice()Lcom/hiby/music/sdk/net/smb/SmbDevice;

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
    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbMediaPath;

    .line 13
    .line 14
    invoke-static {p1}, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->parseSubPath(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbMediaPath;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    iget-object v1, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 19
    .line 20
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->loadSmbDevices(Landroid/content/Context;)Ljava/util/List;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-static {p1, v0, v1}, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->findTargetSmbDevice(Ljava/lang/String;Lcom/hiby/music/sdk/net/smb/SmbDevice;Ljava/util/List;)Lcom/hiby/music/sdk/net/smb/SmbDevice;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    if-eqz p1, :cond_1

    .line 29
    .line 30
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 31
    .line 32
    invoke-static {v0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->deleteSmbDevice(Landroid/content/Context;Lcom/hiby/music/sdk/net/smb/SmbDevice;)Z

    .line 33
    .line 34
    .line 35
    :cond_1
    return-void
.end method

.method private static findTargetSmbDevice(Ljava/lang/String;Lcom/hiby/music/sdk/net/smb/SmbDevice;Ljava/util/List;)Lcom/hiby/music/sdk/net/smb/SmbDevice;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lcom/hiby/music/sdk/net/smb/SmbDevice;",
            "Ljava/util/List<",
            "Lcom/hiby/music/sdk/net/smb/SmbDevice;",
            ">;)",
            "Lcom/hiby/music/sdk/net/smb/SmbDevice;"
        }
    .end annotation

    .line 1
    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    :cond_0
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_5

    .line 10
    .line 11
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Lcom/hiby/music/sdk/net/smb/SmbDevice;

    .line 16
    .line 17
    if-nez v0, :cond_1

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_1
    const-string v1, "/"

    .line 21
    .line 22
    invoke-virtual {p0, v1}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    const/4 v3, 0x0

    .line 27
    if-eqz v2, :cond_2

    .line 28
    .line 29
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    add-int/lit8 v2, v2, -0x1

    .line 34
    .line 35
    invoke-virtual {p0, v3, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    goto :goto_1

    .line 40
    :cond_2
    move-object v2, p0

    .line 41
    :goto_1
    iget-object v4, v0, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mPath:Ljava/lang/String;

    .line 42
    .line 43
    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 44
    .line 45
    .line 46
    move-result v4

    .line 47
    if-eqz v4, :cond_3

    .line 48
    .line 49
    const-string v4, ""

    .line 50
    .line 51
    goto :goto_2

    .line 52
    :cond_3
    iget-object v4, v0, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mPath:Ljava/lang/String;

    .line 53
    .line 54
    :goto_2
    if-eqz v4, :cond_4

    .line 55
    .line 56
    invoke-virtual {v4, v1}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    if-eqz v1, :cond_4

    .line 61
    .line 62
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 63
    .line 64
    .line 65
    move-result v1

    .line 66
    add-int/lit8 v1, v1, -0x1

    .line 67
    .line 68
    invoke-virtual {v4, v3, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v4

    .line 72
    :cond_4
    iget-object v1, p1, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mIpAddress:Ljava/lang/String;

    .line 73
    .line 74
    iget-object v3, v0, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mIpAddress:Ljava/lang/String;

    .line 75
    .line 76
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 77
    .line 78
    .line 79
    move-result v1

    .line 80
    if-eqz v1, :cond_0

    .line 81
    .line 82
    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    move-result v1

    .line 86
    if-eqz v1, :cond_0

    .line 87
    .line 88
    goto :goto_3

    .line 89
    :cond_5
    const/4 v0, 0x0

    .line 90
    :goto_3
    return-object v0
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

.method private getFavorited(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)Z
    .locals 3

    .line 1
    instance-of v0, p1, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbMediaPath;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbMediaPath;

    .line 8
    .line 9
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->getCurrentSmbDevice()Lcom/hiby/music/sdk/net/smb/SmbDevice;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    if-nez v0, :cond_1

    .line 18
    .line 19
    return v1

    .line 20
    :cond_1
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbMediaPath;->getSmbFileInfo()Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;->getPath()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    invoke-static {p1}, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->parseSubPath(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbMediaPath;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    iget-object v2, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 32
    .line 33
    invoke-static {v2}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->loadSmbDevices(Landroid/content/Context;)Ljava/util/List;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    invoke-static {p1, v0, v2}, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->findTargetSmbDevice(Ljava/lang/String;Lcom/hiby/music/sdk/net/smb/SmbDevice;Ljava/util/List;)Lcom/hiby/music/sdk/net/smb/SmbDevice;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    if-eqz p1, :cond_2

    .line 42
    .line 43
    const/4 v1, 0x1

    .line 44
    :cond_2
    return v1
.end method

.method private getFirstPositionInCache()I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbMediaExplorer;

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
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbMediaExplorer;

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
    iget-object v1, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->mMap_PositionCache:Ljava/util/Map;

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
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbMediaExplorer;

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
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbMediaExplorer;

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
    iget-object v1, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->mMap_OffsetCache:Ljava/util/Map;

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
    sget-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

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
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbMediaExplorer;

    .line 28
    .line 29
    iput-object v0, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbMediaExplorer;

    .line 30
    .line 31
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->registerExplorerListener()V

    .line 32
    .line 33
    .line 34
    :cond_0
    return-void
.end method

.method private initSmbData()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbMediaExplorer;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbMediaExplorer;->readRootPath()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private static synthetic lambda$new$0(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V
    .locals 1

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbMediaExplorer;->findPlayingPosition(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->setPosition(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method private onClickFile(Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;I)V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "###onClickFile position:"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    const-string v1, ",mediaFile:"

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->checkIsTrackFile(Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_0

    .line 34
    .line 35
    new-instance v0, Ljava/lang/StringBuilder;

    .line 36
    .line 37
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 38
    .line 39
    .line 40
    const-string v1, "###isTrackFile:"

    .line 41
    .line 42
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    iput-object p1, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->currentTrackMediaFile:Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 56
    .line 57
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbMediaExplorer;

    .line 58
    .line 59
    new-instance v1, Lcom/auraudio/music/Presenter/SmbActivityPresenter$4;

    .line 60
    .line 61
    invoke-direct {v1, p0, p1, p2}, Lcom/auraudio/music/Presenter/SmbActivityPresenter$4;-><init>(Lcom/auraudio/music/Presenter/SmbActivityPresenter;Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;I)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v0, p1, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbMediaExplorer;->loadAudioInfoAsync(Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;Lcom/auraudio/music/smartplayer/mediaprovider/core/ILoadAudioInfoCallback;)V

    .line 65
    .line 66
    .line 67
    return-void

    .line 68
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 69
    .line 70
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 71
    .line 72
    .line 73
    const-string v1, "###isAudioFile->"

    .line 74
    .line 75
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    const-string v1, ",play..."

    .line 82
    .line 83
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbMediaExplorer;

    .line 94
    .line 95
    invoke-virtual {v0, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbMediaExplorer;->play(I)V

    .line 96
    .line 97
    .line 98
    iget-object p2, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->mView:Lt5/X$a;

    .line 99
    .line 100
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->path()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    invoke-interface {p2, v0}, Lt5/X$a;->o(Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 108
    .line 109
    .line 110
    move-result p2

    .line 111
    if-eqz p2, :cond_1

    .line 112
    .line 113
    iget-object p1, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 114
    .line 115
    new-instance p2, Landroid/content/Intent;

    .line 116
    .line 117
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 118
    .line 119
    const-class v1, Lcom/auraudio/music/Activity/AudioPlayTVActivity;

    .line 120
    .line 121
    invoke-direct {p2, v0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 122
    .line 123
    .line 124
    invoke-virtual {p1, p2}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    .line 125
    .line 126
    .line 127
    goto :goto_0

    .line 128
    :cond_1
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->name()Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object p1

    .line 132
    invoke-static {p1}, Lcom/auraudio/music/tools/Util;->checkIsTrackFile(Ljava/lang/String;)Z

    .line 133
    .line 134
    .line 135
    move-result p1

    .line 136
    if-nez p1, :cond_2

    .line 137
    .line 138
    iget-object p1, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 139
    .line 140
    invoke-static {p1}, Lcom/auraudio/music/tools/Util;->startAudioPlayActivityIfAllowed(Landroid/content/Context;)V

    .line 141
    .line 142
    .line 143
    :cond_2
    :goto_0
    return-void
.end method

.method private onClickFolder(Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;)V
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    new-instance v0, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    const-string v1, "###onClickFolder mediaFile->"

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->mediaPath()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->updateDatas(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)V

    .line 28
    .line 29
    .line 30
    :cond_0
    return-void
.end method

.method private onClickTrackAudio(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->tracks:Landroid/util/SparseArray;

    .line 2
    .line 3
    invoke-direct {p0, v0, p1}, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->playTrack(Landroid/util/SparseArray;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private static parseSubPath(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbMediaPath;)Ljava/lang/String;
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbMediaPath;->getSmbFileInfo()Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;->getPath()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :try_start_0
    const-string v0, "/"

    .line 10
    .line 11
    const/4 v1, 0x6

    .line 12
    invoke-virtual {p0, v0, v1}, Ljava/lang/String;->indexOf(Ljava/lang/String;I)I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    const-string v1, "[Domain"

    .line 17
    .line 18
    invoke-virtual {p0, v1}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    const/4 v2, -0x1

    .line 23
    if-ne v0, v2, :cond_0

    .line 24
    .line 25
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    goto :goto_0

    .line 30
    :catch_0
    move-exception p0

    .line 31
    goto :goto_1

    .line 32
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 33
    .line 34
    :goto_0
    if-ne v1, v2, :cond_1

    .line 35
    .line 36
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    :cond_1
    invoke-virtual {p0, v0, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 44
    return-object p0

    .line 45
    :goto_1
    invoke-static {p0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 46
    .line 47
    .line 48
    const-string p0, ""

    .line 49
    .line 50
    return-object p0
.end method

.method private persistToSmbDevices(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)V
    .locals 5

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->getCurrentSmbDevice()Lcom/hiby/music/sdk/net/smb/SmbDevice;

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
    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbMediaPath;

    .line 13
    .line 14
    invoke-static {p1}, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->parseSubPath(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbMediaPath;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    iput-object p1, v0, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mPath:Ljava/lang/String;

    .line 19
    .line 20
    new-instance p1, Ljava/lang/StringBuilder;

    .line 21
    .line 22
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 23
    .line 24
    .line 25
    iget-object v1, v0, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mIpAddress:Ljava/lang/String;

    .line 26
    .line 27
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string v1, "["

    .line 31
    .line 32
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    iget-object v1, v0, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mPath:Ljava/lang/String;

    .line 36
    .line 37
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    const-string v1, "]"

    .line 41
    .line 42
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    iput-object p1, v0, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mIpName:Ljava/lang/String;

    .line 50
    .line 51
    iget-object p1, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 52
    .line 53
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->loadSmbDevices(Landroid/content/Context;)Ljava/util/List;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    :cond_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 62
    .line 63
    .line 64
    move-result v1

    .line 65
    if-eqz v1, :cond_2

    .line 66
    .line 67
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    check-cast v1, Lcom/hiby/music/sdk/net/smb/SmbDevice;

    .line 72
    .line 73
    iget-object v1, v1, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mIpName:Ljava/lang/String;

    .line 74
    .line 75
    iget-object v2, v0, Lcom/hiby/music/sdk/net/smb/SmbDevice;->mIpName:Ljava/lang/String;

    .line 76
    .line 77
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    move-result v1

    .line 81
    if-eqz v1, :cond_1

    .line 82
    .line 83
    iget-object p1, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 84
    .line 85
    const v0, 0x7f13061f

    .line 86
    .line 87
    .line 88
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 89
    .line 90
    .line 91
    return-void

    .line 92
    :cond_2
    invoke-static {}, La5/h;->g()La5/h;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    invoke-virtual {p1}, La5/h;->c()J

    .line 97
    .line 98
    .line 99
    move-result-wide v1

    .line 100
    const-wide/16 v3, 0x32

    .line 101
    .line 102
    cmp-long p1, v1, v3

    .line 103
    .line 104
    if-ltz p1, :cond_3

    .line 105
    .line 106
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 111
    .line 112
    const v1, 0x7f1306ec

    .line 113
    .line 114
    .line 115
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 120
    .line 121
    .line 122
    return-void

    .line 123
    :cond_3
    const-wide/16 v1, 0x0

    .line 124
    .line 125
    invoke-static {v1, v2, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbManager;->saveSmbDevice(JLcom/hiby/music/sdk/net/smb/SmbDevice;)V

    .line 126
    .line 127
    .line 128
    return-void
.end method

.method private playTrack(Landroid/util/SparseArray;I)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/util/SparseArray<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;",
            ">;I)V"
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_2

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
    goto :goto_0

    .line 10
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbMediaExplorer;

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
    iget-object v1, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->onPlaylistChangeListener:Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlaylistChangeListener;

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
    iget-object v5, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbMediaExplorer;

    .line 34
    .line 35
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    new-instance p2, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;

    .line 40
    .line 41
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbMediaExplorer;

    .line 42
    .line 43
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->currentPath()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbMediaExplorer;

    .line 48
    .line 49
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbMediaExplorer;->currentFileList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    new-instance v6, Lcom/auraudio/music/Presenter/SmbActivityPresenter$7;

    .line 54
    .line 55
    invoke-direct {v6, p0}, Lcom/auraudio/music/Presenter/SmbActivityPresenter$7;-><init>(Lcom/auraudio/music/Presenter/SmbActivityPresenter;)V

    .line 56
    .line 57
    .line 58
    const/4 v3, 0x0

    .line 59
    const/4 v4, 0x0

    .line 60
    move-object v0, p2

    .line 61
    invoke-direct/range {v0 .. v6}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/lang/String;ZLcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$ILoadAudioInfos;Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task$ITaskCallback;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->put(Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;)V

    .line 65
    .line 66
    .line 67
    return-void

    .line 68
    :cond_2
    :goto_0
    const-string p1, "###tracks is null or empty"

    .line 69
    .line 70
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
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
    iput-object p1, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->currentTrackMediaFile:Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 13
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbMediaExplorer;

    if-eqz v0, :cond_1

    .line 14
    new-instance v1, Lcom/auraudio/music/Presenter/SmbActivityPresenter$2;

    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/SmbActivityPresenter$2;-><init>(Lcom/auraudio/music/Presenter/SmbActivityPresenter;)V

    invoke-virtual {v0, p1, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbMediaExplorer;->loadAudioInfoAsync(Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;Lcom/auraudio/music/smartplayer/mediaprovider/core/ILoadAudioInfoCallback;)V

    :cond_1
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

.method private registerExplorerListener()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->mExplorerListener:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$MediaExplorerEventListener;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/Presenter/SmbActivityPresenter$6;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/SmbActivityPresenter$6;-><init>(Lcom/auraudio/music/Presenter/SmbActivityPresenter;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->mExplorerListener:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$MediaExplorerEventListener;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbMediaExplorer;

    .line 13
    .line 14
    iget-object v1, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->mExplorerListener:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$MediaExplorerEventListener;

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
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->mView:Lt5/X$a;

    .line 2
    .line 3
    invoke-interface {v0}, Lt5/X$a;->d()Landroidx/recyclerview/widget/RecyclerView;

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
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->getFirstPositionInCache()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->getOffsetInCache()I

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
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbMediaExplorer;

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
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbMediaExplorer;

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
    iget-object v1, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->mMap_PositionCache:Ljava/util/Map;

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
    iget-object p1, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->mMap_OffsetCache:Ljava/util/Map;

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

.method private unregisterExplorerListener()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->mExplorerListener:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$MediaExplorerEventListener;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbMediaExplorer;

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
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbMediaExplorer;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbMediaExplorer;->go(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)V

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
    iput-object p1, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->mView:Lt5/X$a;

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lt5/X$a;->p(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 6
    .line 7
    .line 8
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->resetRecyclerViewPosition()V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->mView:Lt5/X$a;

    .line 12
    .line 13
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbMediaExplorer;

    .line 14
    .line 15
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->currentPath()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->name()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-interface {p1, v0}, Lt5/X$a;->h(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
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
    iput-object p1, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->tracks:Landroid/util/SparseArray;

    .line 2
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->createMediaList(Landroid/util/SparseArray;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    move-result-object p1

    iput-object p1, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 3
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->mView:Lt5/X$a;

    invoke-interface {v0, p1}, Lt5/X$a;->n(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 4
    iget-object p1, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->mView:Lt5/X$a;

    invoke-interface {p1, p2}, Lt5/X$a;->h(Ljava/lang/String;)V

    return-void
.end method

.method private updateTrackList(Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/lang/String;)V
    .locals 1

    .line 5
    iput-object p1, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 6
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->mView:Lt5/X$a;

    invoke-interface {v0, p1}, Lt5/X$a;->n(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 7
    iget-object p1, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->mView:Lt5/X$a;

    invoke-interface {p1, p2}, Lt5/X$a;->h(Ljava/lang/String;)V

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
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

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
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->onClickBackButton()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onClickBackButton()V
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->currentState:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, v1, :cond_1

    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbMediaExplorer;

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbMediaExplorer;->back()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;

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
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 23
    .line 24
    invoke-virtual {v0}, Landroid/app/Activity;->finish()V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbMediaExplorer;

    .line 29
    .line 30
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbMediaExplorer;->refresh()V

    .line 31
    .line 32
    .line 33
    :goto_0
    return-void
.end method

.method public onClickBatchModeButton()V
    .locals 8

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/event/ComeFrom;->File:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    .line 2
    .line 3
    iget v1, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->currentState:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-ne v1, v2, :cond_1

    .line 7
    .line 8
    sget-object v0, Lcom/auraudio/music/smartplayer/event/ComeFrom;->Smb:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    .line 9
    .line 10
    :cond_0
    :goto_0
    move-object v7, v0

    .line 11
    goto :goto_1

    .line 12
    :cond_1
    const/4 v2, 0x2

    .line 13
    if-ne v1, v2, :cond_0

    .line 14
    .line 15
    sget-object v0, Lcom/auraudio/music/smartplayer/event/ComeFrom;->TrackAudio:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :goto_1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    iget-object v2, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 23
    .line 24
    iget-object v3, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 25
    .line 26
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->mView:Lt5/X$a;

    .line 27
    .line 28
    invoke-interface {v0}, Lt5/X$a;->e()Landroid/view/View;

    .line 29
    .line 30
    .line 31
    move-result-object v4

    .line 32
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->mView:Lt5/X$a;

    .line 33
    .line 34
    invoke-interface {v0}, Lt5/X$a;->g()Landroid/view/View;

    .line 35
    .line 36
    .line 37
    move-result-object v5

    .line 38
    new-instance v6, Lcom/auraudio/music/Presenter/SmbActivityPresenter$1;

    .line 39
    .line 40
    invoke-direct {v6, p0}, Lcom/auraudio/music/Presenter/SmbActivityPresenter$1;-><init>(Lcom/auraudio/music/Presenter/SmbActivityPresenter;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual/range {v1 .. v7}, Lcom/auraudio/music/tools/BatchModeTool;->openBatchMode(Landroid/app/Activity;Lcom/auraudio/music/smartplayer/medialist/MediaList;Landroid/view/View;Landroid/view/View;Lcom/auraudio/music/tools/BatchModeTool$CallbackUpdateUI;Lcom/auraudio/music/smartplayer/event/ComeFrom;)V

    .line 44
    .line 45
    .line 46
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->mView:Lt5/X$a;

    .line 47
    .line 48
    invoke-interface {v0}, Lt5/X$a;->updateUI()V

    .line 49
    .line 50
    .line 51
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->mView:Lt5/X$a;

    .line 52
    .line 53
    const/16 v1, 0x8

    .line 54
    .line 55
    invoke-interface {v0, v1}, Lt5/X$a;->i(I)V

    .line 56
    .line 57
    .line 58
    return-void
.end method

.method public onClickCloseButton()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/app/Activity;->finish()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onClickFavButton(Z)V
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->mView:Lt5/X$a;

    .line 4
    .line 5
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbMediaExplorer;

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->currentPath()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-interface {p1, v0, v1}, Lt5/X$a;->r0(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Z)V

    .line 13
    .line 14
    .line 15
    iget-object p1, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbMediaExplorer;

    .line 16
    .line 17
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->currentPath()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->deleteFromSmbDevices(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbMediaExplorer;

    .line 26
    .line 27
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->currentPath()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->mView:Lt5/X$a;

    .line 32
    .line 33
    const/4 v1, 0x1

    .line 34
    invoke-interface {v0, p1, v1}, Lt5/X$a;->r0(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Z)V

    .line 35
    .line 36
    .line 37
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->persistToSmbDevices(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)V

    .line 38
    .line 39
    .line 40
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
    invoke-virtual {p0, p1, v0}, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->onItemLongClick(Landroid/view/View;I)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public onClickPlayAllMusicButton()V
    .locals 3

    .line 1
    iget v0, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->currentState:I

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->tracks:Landroid/util/SparseArray;

    .line 7
    .line 8
    invoke-direct {p0, v0}, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->playTrackByRandom(Landroid/util/SparseArray;)V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbMediaExplorer;

    .line 13
    .line 14
    iget-object v2, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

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
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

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
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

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
    iget-object v1, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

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
    invoke-direct {p0, v0}, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->checkIsTrackFile(Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;)Z

    .line 54
    .line 55
    .line 56
    move-result v1

    .line 57
    if-eqz v1, :cond_1

    .line 58
    .line 59
    invoke-direct {p0, v0}, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->playTrackByRandom(Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;)V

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
    iget-object v1, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->mActivity:Landroid/app/Activity;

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
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->unregisterExplorerListener()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->unregisterEventbus()V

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

    .line 1
    iget-object v0, p1, LH4/D;->a:Ljava/lang/String;

    .line 2
    .line 3
    sget-object v1, LH4/D;->C:Ljava/lang/String;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->mView:Lt5/X$a;

    .line 12
    .line 13
    iget p1, p1, LH4/D;->b:I

    .line 14
    .line 15
    invoke-interface {v0, p1}, Lt5/X$a;->b(I)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public onItemClick(Landroid/view/View;I)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;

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
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;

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
    iget p1, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->currentState:I

    .line 20
    .line 21
    const/4 v0, 0x1

    .line 22
    if-ne p1, v0, :cond_3

    .line 23
    .line 24
    iget-object p1, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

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
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->checkIsFolder(Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;)Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-eqz v0, :cond_2

    .line 40
    .line 41
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->onClickFolder(Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;)V

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_2
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->onClickFile(Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;I)V

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_3
    invoke-direct {p0, p2}, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->onClickTrackAudio(I)V

    .line 50
    .line 51
    .line 52
    :goto_0
    return-void
.end method

.method public onItemLongClick(Landroid/view/View;I)V
    .locals 3

    .line 1
    iget p1, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->currentState:I

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    if-ne p1, v0, :cond_1

    .line 5
    .line 6
    iget-object p1, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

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
    if-nez p1, :cond_2

    .line 22
    .line 23
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 24
    .line 25
    iget-object v1, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 26
    .line 27
    const/16 v2, 0xb

    .line 28
    .line 29
    invoke-static {v0, v1, p2, v2, p1}, Lcom/auraudio/music/tools/OptionMenuUtils;->showOptionMenuForType(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;IIZ)V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 34
    .line 35
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 36
    .line 37
    const/4 v1, 0x7

    .line 38
    const/4 v2, 0x0

    .line 39
    invoke-static {p1, v0, p2, v1, v2}, Lcom/auraudio/music/tools/OptionMenuUtils;->showOptionMenuForType(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;IIZ)V

    .line 40
    .line 41
    .line 42
    :cond_2
    :goto_0
    return-void
.end method

.method public onLoadFailedEvent(Lcom/auraudio/music/smartplayer/event/LoadFailedEvent;)V
    .locals 3
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 1
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/event/LoadFailedEvent;->getThrowable()Ljava/lang/Throwable;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    instance-of v0, v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$LoadException;

    .line 6
    .line 7
    const v1, 0x7f130738

    .line 8
    .line 9
    .line 10
    if-eqz v0, :cond_2

    .line 11
    .line 12
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/event/LoadFailedEvent;->getThrowable()Ljava/lang/Throwable;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$LoadException;

    .line 17
    .line 18
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    instance-of v0, v0, Ljava/io/FileNotFoundException;

    .line 23
    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->mView:Lt5/X$a;

    .line 27
    .line 28
    new-instance v1, Ljava/lang/StringBuilder;

    .line 29
    .line 30
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$LoadException;->getExtra()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    iget-object p1, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 45
    .line 46
    const v2, 0x7f1302bc

    .line 47
    .line 48
    .line 49
    invoke-virtual {p1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    invoke-interface {v0, p1}, Lt5/X$a;->E0(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_0
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    instance-of v0, v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$ParseException;

    .line 69
    .line 70
    if-eqz v0, :cond_1

    .line 71
    .line 72
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->mView:Lt5/X$a;

    .line 73
    .line 74
    new-instance v1, Ljava/lang/StringBuilder;

    .line 75
    .line 76
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 77
    .line 78
    .line 79
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$LoadException;->getExtra()Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    const-string p1, " parse failed!"

    .line 91
    .line 92
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    invoke-interface {v0, p1}, Lt5/X$a;->E0(Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    goto :goto_0

    .line 103
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->mView:Lt5/X$a;

    .line 104
    .line 105
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 106
    .line 107
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    invoke-interface {p1, v0}, Lt5/X$a;->E0(Ljava/lang/String;)V

    .line 112
    .line 113
    .line 114
    :goto_0
    return-void

    .line 115
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->mView:Lt5/X$a;

    .line 116
    .line 117
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 118
    .line 119
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    invoke-interface {p1, v0}, Lt5/X$a;->E0(Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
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
    invoke-direct {p0, p1, v0}, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->saveRecyclerViewPositionCache(II)V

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

.method public setView(Lt5/X$a;Landroid/app/Activity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->mView:Lt5/X$a;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->initExplorer()V

    .line 6
    .line 7
    .line 8
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->initSmbData()V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->registerEventbus()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public showTracksDialog()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbMediaExplorer;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->currentTrackMediaFile:Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 4
    .line 5
    new-instance v2, Lcom/auraudio/music/Presenter/SmbActivityPresenter$3;

    .line 6
    .line 7
    invoke-direct {v2, p0}, Lcom/auraudio/music/Presenter/SmbActivityPresenter$3;-><init>(Lcom/auraudio/music/Presenter/SmbActivityPresenter;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbMediaExplorer;->loadAudioInfoAsync(Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;Lcom/auraudio/music/smartplayer/mediaprovider/core/ILoadAudioInfoCallback;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method
